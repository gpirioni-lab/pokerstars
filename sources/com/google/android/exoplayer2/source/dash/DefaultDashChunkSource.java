package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ContainerMediaChunk;
import com.google.android.exoplayer2.source.chunk.InitializationChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.SingleSampleMediaChunk;
import com.google.android.exoplayer2.source.dash.DashChunkSource;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.BaseUrl;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public class DefaultDashChunkSource implements DashChunkSource {
    private final int[] adaptationSetIndices;
    private final BaseUrlExclusionList baseUrlExclusionList;
    @Nullable
    private final CmcdConfiguration cmcdConfiguration;
    private final DataSource dataSource;
    private final long elapsedRealtimeOffsetMs;
    @Nullable
    private IOException fatalError;
    private DashManifest manifest;
    private final LoaderErrorThrower manifestLoaderErrorThrower;
    private final int maxSegmentsPerLoad;
    private boolean missingLastSegment;
    private int periodIndex;
    @Nullable
    private final PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler;
    protected final RepresentationHolder[] representationHolders;
    private ExoTrackSelection trackSelection;
    private final int trackType;

    public static final class Factory implements DashChunkSource.Factory {
        private final ChunkExtractor.Factory chunkExtractorFactory;
        private final DataSource.Factory dataSourceFactory;
        private final int maxSegmentsPerLoad;

        public Factory(DataSource.Factory factory) {
            this(factory, 1);
        }

        public DashChunkSource createDashChunkSource(LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, BaseUrlExclusionList baseUrlExclusionList, int i10, int[] iArr, ExoTrackSelection exoTrackSelection, int i11, long j10, boolean z10, List<Format> list, @Nullable PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler, @Nullable TransferListener transferListener, PlayerId playerId, @Nullable CmcdConfiguration cmcdConfiguration) {
            TransferListener transferListener2 = transferListener;
            DataSource createDataSource = this.dataSourceFactory.createDataSource();
            if (transferListener2 != null) {
                createDataSource.addTransferListener(transferListener2);
            }
            return new DefaultDashChunkSource(this.chunkExtractorFactory, loaderErrorThrower, dashManifest, baseUrlExclusionList, i10, iArr, exoTrackSelection, i11, createDataSource, j10, this.maxSegmentsPerLoad, z10, list, playerTrackEmsgHandler, playerId, cmcdConfiguration);
        }

        public Factory(DataSource.Factory factory, int i10) {
            this(BundledChunkExtractor.FACTORY, factory, i10);
        }

        public Factory(ChunkExtractor.Factory factory, DataSource.Factory factory2, int i10) {
            this.chunkExtractorFactory = factory;
            this.dataSourceFactory = factory2;
            this.maxSegmentsPerLoad = i10;
        }
    }

    protected static final class RepresentationHolder {
        @Nullable
        final ChunkExtractor chunkExtractor;
        /* access modifiers changed from: private */
        public final long periodDurationUs;
        public final Representation representation;
        @Nullable
        public final DashSegmentIndex segmentIndex;
        private final long segmentNumShift;
        public final BaseUrl selectedBaseUrl;

        RepresentationHolder(long j10, Representation representation2, BaseUrl baseUrl, @Nullable ChunkExtractor chunkExtractor2, long j11, @Nullable DashSegmentIndex dashSegmentIndex) {
            this.periodDurationUs = j10;
            this.representation = representation2;
            this.selectedBaseUrl = baseUrl;
            this.segmentNumShift = j11;
            this.chunkExtractor = chunkExtractor2;
            this.segmentIndex = dashSegmentIndex;
        }

        /* access modifiers changed from: package-private */
        public RepresentationHolder copyWithNewRepresentation(long j10, Representation representation2) throws BehindLiveWindowException {
            long segmentNum;
            long segmentNum2;
            long j11 = j10;
            DashSegmentIndex index = this.representation.getIndex();
            DashSegmentIndex index2 = representation2.getIndex();
            if (index == null) {
                return new RepresentationHolder(j10, representation2, this.selectedBaseUrl, this.chunkExtractor, this.segmentNumShift, index);
            } else if (!index.isExplicit()) {
                return new RepresentationHolder(j10, representation2, this.selectedBaseUrl, this.chunkExtractor, this.segmentNumShift, index2);
            } else {
                long segmentCount = index.getSegmentCount(j11);
                if (segmentCount == 0) {
                    return new RepresentationHolder(j10, representation2, this.selectedBaseUrl, this.chunkExtractor, this.segmentNumShift, index2);
                }
                long firstSegmentNum = index.getFirstSegmentNum();
                long timeUs = index.getTimeUs(firstSegmentNum);
                long j12 = (segmentCount + firstSegmentNum) - 1;
                long firstSegmentNum2 = index2.getFirstSegmentNum();
                DashSegmentIndex dashSegmentIndex = index;
                long timeUs2 = index2.getTimeUs(firstSegmentNum2);
                long j13 = firstSegmentNum;
                long j14 = this.segmentNumShift;
                int i10 = ((index.getTimeUs(j12) + index.getDurationUs(j12, j11)) > timeUs2 ? 1 : ((index.getTimeUs(j12) + index.getDurationUs(j12, j11)) == timeUs2 ? 0 : -1));
                if (i10 == 0) {
                    segmentNum = j12 + 1;
                } else if (i10 < 0) {
                    throw new BehindLiveWindowException();
                } else if (timeUs2 < timeUs) {
                    segmentNum2 = j14 - (index2.getSegmentNum(timeUs, j11) - j13);
                    return new RepresentationHolder(j10, representation2, this.selectedBaseUrl, this.chunkExtractor, segmentNum2, index2);
                } else {
                    segmentNum = dashSegmentIndex.getSegmentNum(timeUs2, j11);
                }
                segmentNum2 = j14 + (segmentNum - firstSegmentNum2);
                return new RepresentationHolder(j10, representation2, this.selectedBaseUrl, this.chunkExtractor, segmentNum2, index2);
            }
        }

        /* access modifiers changed from: package-private */
        public RepresentationHolder copyWithNewSegmentIndex(DashSegmentIndex dashSegmentIndex) {
            return new RepresentationHolder(this.periodDurationUs, this.representation, this.selectedBaseUrl, this.chunkExtractor, this.segmentNumShift, dashSegmentIndex);
        }

        /* access modifiers changed from: package-private */
        public RepresentationHolder copyWithNewSelectedBaseUrl(BaseUrl baseUrl) {
            return new RepresentationHolder(this.periodDurationUs, this.representation, baseUrl, this.chunkExtractor, this.segmentNumShift, this.segmentIndex);
        }

        public long getFirstAvailableSegmentNum(long j10) {
            return this.segmentIndex.getFirstAvailableSegmentNum(this.periodDurationUs, j10) + this.segmentNumShift;
        }

        public long getFirstSegmentNum() {
            return this.segmentIndex.getFirstSegmentNum() + this.segmentNumShift;
        }

        public long getLastAvailableSegmentNum(long j10) {
            return (getFirstAvailableSegmentNum(j10) + this.segmentIndex.getAvailableSegmentCount(this.periodDurationUs, j10)) - 1;
        }

        public long getSegmentCount() {
            return this.segmentIndex.getSegmentCount(this.periodDurationUs);
        }

        public long getSegmentEndTimeUs(long j10) {
            return getSegmentStartTimeUs(j10) + this.segmentIndex.getDurationUs(j10 - this.segmentNumShift, this.periodDurationUs);
        }

        public long getSegmentNum(long j10) {
            return this.segmentIndex.getSegmentNum(j10, this.periodDurationUs) + this.segmentNumShift;
        }

        public long getSegmentStartTimeUs(long j10) {
            return this.segmentIndex.getTimeUs(j10 - this.segmentNumShift);
        }

        public RangedUri getSegmentUrl(long j10) {
            return this.segmentIndex.getSegmentUrl(j10 - this.segmentNumShift);
        }

        public boolean isSegmentAvailableAtFullNetworkSpeed(long j10, long j11) {
            if (!this.segmentIndex.isExplicit() && j11 != C.TIME_UNSET && getSegmentEndTimeUs(j10) > j11) {
                return false;
            }
            return true;
        }
    }

    protected static final class RepresentationSegmentIterator extends BaseMediaChunkIterator {
        private final long nowPeriodTimeUs;
        private final RepresentationHolder representationHolder;

        public RepresentationSegmentIterator(RepresentationHolder representationHolder2, long j10, long j11, long j12) {
            super(j10, j11);
            this.representationHolder = representationHolder2;
            this.nowPeriodTimeUs = j12;
        }

        public long getChunkEndTimeUs() {
            checkInBounds();
            return this.representationHolder.getSegmentEndTimeUs(getCurrentIndex());
        }

        public long getChunkStartTimeUs() {
            checkInBounds();
            return this.representationHolder.getSegmentStartTimeUs(getCurrentIndex());
        }

        public DataSpec getDataSpec() {
            int i10;
            checkInBounds();
            long currentIndex = getCurrentIndex();
            RangedUri segmentUrl = this.representationHolder.getSegmentUrl(currentIndex);
            if (this.representationHolder.isSegmentAvailableAtFullNetworkSpeed(currentIndex, this.nowPeriodTimeUs)) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            RepresentationHolder representationHolder2 = this.representationHolder;
            return DashUtil.buildDataSpec(representationHolder2.representation, representationHolder2.selectedBaseUrl.url, segmentUrl, i10, ImmutableMap.of());
        }
    }

    public DefaultDashChunkSource(ChunkExtractor.Factory factory, LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, BaseUrlExclusionList baseUrlExclusionList2, int i10, int[] iArr, ExoTrackSelection exoTrackSelection, int i11, DataSource dataSource2, long j10, int i12, boolean z10, List<Format> list, @Nullable PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler2, PlayerId playerId, @Nullable CmcdConfiguration cmcdConfiguration2) {
        DashManifest dashManifest2 = dashManifest;
        BaseUrlExclusionList baseUrlExclusionList3 = baseUrlExclusionList2;
        int i13 = i10;
        ExoTrackSelection exoTrackSelection2 = exoTrackSelection;
        this.manifestLoaderErrorThrower = loaderErrorThrower;
        this.manifest = dashManifest2;
        this.baseUrlExclusionList = baseUrlExclusionList3;
        this.adaptationSetIndices = iArr;
        this.trackSelection = exoTrackSelection2;
        this.trackType = i11;
        this.dataSource = dataSource2;
        this.periodIndex = i13;
        this.elapsedRealtimeOffsetMs = j10;
        this.maxSegmentsPerLoad = i12;
        this.playerTrackEmsgHandler = playerTrackEmsgHandler2;
        this.cmcdConfiguration = cmcdConfiguration2;
        long periodDurationUs = dashManifest2.getPeriodDurationUs(i13);
        ArrayList<Representation> representations = getRepresentations();
        this.representationHolders = new RepresentationHolder[exoTrackSelection.length()];
        int i14 = 0;
        while (i14 < this.representationHolders.length) {
            Representation representation = representations.get(exoTrackSelection2.getIndexInTrackGroup(i14));
            BaseUrl selectBaseUrl = baseUrlExclusionList3.selectBaseUrl(representation.baseUrls);
            RepresentationHolder[] representationHolderArr = this.representationHolders;
            if (selectBaseUrl == null) {
                selectBaseUrl = representation.baseUrls.get(0);
            }
            int i15 = i14;
            long j11 = periodDurationUs;
            Representation representation2 = representation;
            representationHolderArr[i15] = new RepresentationHolder(j11, representation2, selectBaseUrl, factory.createProgressiveMediaExtractor(i11, representation.format, z10, list, playerTrackEmsgHandler2, playerId), 0, representation.getIndex());
            i14 = i15 + 1;
        }
    }

    private LoadErrorHandlingPolicy.FallbackOptions createFallbackOptions(ExoTrackSelection exoTrackSelection, List<BaseUrl> list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int length = exoTrackSelection.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (exoTrackSelection.isTrackExcluded(i11, elapsedRealtime)) {
                i10++;
            }
        }
        int priorityCount = BaseUrlExclusionList.getPriorityCount(list);
        return new LoadErrorHandlingPolicy.FallbackOptions(priorityCount, priorityCount - this.baseUrlExclusionList.getPriorityCountAfterExclusion(list), length, i10);
    }

    private long getAvailableLiveDurationUs(long j10, long j11) {
        if (!this.manifest.dynamic || this.representationHolders[0].getSegmentCount() == 0) {
            return C.TIME_UNSET;
        }
        return Math.max(0, Math.min(getNowPeriodTimeUs(j10), this.representationHolders[0].getSegmentEndTimeUs(this.representationHolders[0].getLastAvailableSegmentNum(j10))) - j11);
    }

    private long getNowPeriodTimeUs(long j10) {
        DashManifest dashManifest = this.manifest;
        long j11 = dashManifest.availabilityStartTimeMs;
        if (j11 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        return j10 - Util.msToUs(j11 + dashManifest.getPeriod(this.periodIndex).startMs);
    }

    private ArrayList<Representation> getRepresentations() {
        List<AdaptationSet> list = this.manifest.getPeriod(this.periodIndex).adaptationSets;
        ArrayList<Representation> arrayList = new ArrayList<>();
        for (int i10 : this.adaptationSetIndices) {
            arrayList.addAll(list.get(i10).representations);
        }
        return arrayList;
    }

    private long getSegmentNum(RepresentationHolder representationHolder, @Nullable MediaChunk mediaChunk, long j10, long j11, long j12) {
        if (mediaChunk != null) {
            return mediaChunk.getNextChunkIndex();
        }
        return Util.constrainValue(representationHolder.getSegmentNum(j10), j11, j12);
    }

    private RepresentationHolder updateSelectedBaseUrl(int i10) {
        RepresentationHolder representationHolder = this.representationHolders[i10];
        BaseUrl selectBaseUrl = this.baseUrlExclusionList.selectBaseUrl(representationHolder.representation.baseUrls);
        if (selectBaseUrl == null || selectBaseUrl.equals(representationHolder.selectedBaseUrl)) {
            return representationHolder;
        }
        RepresentationHolder copyWithNewSelectedBaseUrl = representationHolder.copyWithNewSelectedBaseUrl(selectBaseUrl);
        this.representationHolders[i10] = copyWithNewSelectedBaseUrl;
        return copyWithNewSelectedBaseUrl;
    }

    public long getAdjustedSeekPositionUs(long j10, SeekParameters seekParameters) {
        long j11;
        long j12 = j10;
        for (RepresentationHolder representationHolder : this.representationHolders) {
            if (representationHolder.segmentIndex != null) {
                long segmentCount = representationHolder.getSegmentCount();
                if (segmentCount != 0) {
                    long segmentNum = representationHolder.getSegmentNum(j12);
                    long segmentStartTimeUs = representationHolder.getSegmentStartTimeUs(segmentNum);
                    if (segmentStartTimeUs >= j12 || (segmentCount != -1 && segmentNum >= (representationHolder.getFirstSegmentNum() + segmentCount) - 1)) {
                        j11 = segmentStartTimeUs;
                    } else {
                        j11 = representationHolder.getSegmentStartTimeUs(segmentNum + 1);
                    }
                    return seekParameters.resolveSeekPositionUs(j10, segmentStartTimeUs, j11);
                }
            }
        }
        return j12;
    }

    /* JADX WARNING: type inference failed for: r10v0, types: [boolean] */
    /* JADX WARNING: type inference failed for: r10v3 */
    /* JADX WARNING: type inference failed for: r10v4 */
    /* JADX WARNING: type inference failed for: r10v5 */
    /* JADX WARNING: type inference failed for: r10v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x016e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void getNextChunk(long r33, long r35, java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r37, com.google.android.exoplayer2.source.chunk.ChunkHolder r38) {
        /*
            r32 = this;
            r15 = r32
            r9 = r33
            r14 = r38
            java.io.IOException r0 = r15.fatalError
            if (r0 == 0) goto L_0x000b
            return
        L_0x000b:
            long r11 = r35 - r9
            com.google.android.exoplayer2.source.dash.manifest.DashManifest r0 = r15.manifest
            long r0 = r0.availabilityStartTimeMs
            long r0 = com.google.android.exoplayer2.util.Util.msToUs(r0)
            com.google.android.exoplayer2.source.dash.manifest.DashManifest r2 = r15.manifest
            int r3 = r15.periodIndex
            com.google.android.exoplayer2.source.dash.manifest.Period r2 = r2.getPeriod(r3)
            long r2 = r2.startMs
            long r2 = com.google.android.exoplayer2.util.Util.msToUs(r2)
            long r0 = r0 + r2
            long r0 = r0 + r35
            com.google.android.exoplayer2.source.dash.PlayerEmsgHandler$PlayerTrackEmsgHandler r2 = r15.playerTrackEmsgHandler
            if (r2 == 0) goto L_0x0031
            boolean r0 = r2.maybeRefreshManifestBeforeLoadingNextChunk(r0)
            if (r0 == 0) goto L_0x0031
            return
        L_0x0031:
            long r0 = r15.elapsedRealtimeOffsetMs
            long r0 = com.google.android.exoplayer2.util.Util.getNowUnixTimeMs(r0)
            long r7 = com.google.android.exoplayer2.util.Util.msToUs(r0)
            long r24 = r15.getNowPeriodTimeUs(r7)
            boolean r0 = r37.isEmpty()
            r5 = 1
            if (r0 == 0) goto L_0x004b
            r6 = r37
            r26 = 0
            goto L_0x005a
        L_0x004b:
            int r0 = r37.size()
            int r0 = r0 - r5
            r6 = r37
            java.lang.Object r0 = r6.get(r0)
            com.google.android.exoplayer2.source.chunk.MediaChunk r0 = (com.google.android.exoplayer2.source.chunk.MediaChunk) r0
            r26 = r0
        L_0x005a:
            com.google.android.exoplayer2.trackselection.ExoTrackSelection r0 = r15.trackSelection
            int r3 = r0.length()
            com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] r4 = new com.google.android.exoplayer2.source.chunk.MediaChunkIterator[r3]
            r27 = 0
            r2 = 0
        L_0x0065:
            if (r2 >= r3) goto L_0x00bf
            com.google.android.exoplayer2.source.dash.DefaultDashChunkSource$RepresentationHolder[] r0 = r15.representationHolders
            r1 = r0[r2]
            com.google.android.exoplayer2.source.dash.DashSegmentIndex r0 = r1.segmentIndex
            if (r0 != 0) goto L_0x007c
            com.google.android.exoplayer2.source.chunk.MediaChunkIterator r0 = com.google.android.exoplayer2.source.chunk.MediaChunkIterator.EMPTY
            r4[r2] = r0
            r13 = r2
            r29 = r3
            r28 = r4
            r30 = r11
            r11 = r7
            goto L_0x00b2
        L_0x007c:
            long r16 = r1.getFirstAvailableSegmentNum(r7)
            long r20 = r1.getLastAvailableSegmentNum(r7)
            r0 = r32
            r13 = r2
            r2 = r26
            r29 = r3
            r28 = r4
            r3 = r35
            r5 = r16
            r30 = r11
            r11 = r7
            r7 = r20
            long r18 = r0.getSegmentNum(r1, r2, r3, r5, r7)
            int r0 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r0 >= 0) goto L_0x00a3
            com.google.android.exoplayer2.source.chunk.MediaChunkIterator r0 = com.google.android.exoplayer2.source.chunk.MediaChunkIterator.EMPTY
            r28[r13] = r0
            goto L_0x00b2
        L_0x00a3:
            com.google.android.exoplayer2.source.dash.DefaultDashChunkSource$RepresentationHolder r17 = r15.updateSelectedBaseUrl(r13)
            com.google.android.exoplayer2.source.dash.DefaultDashChunkSource$RepresentationSegmentIterator r0 = new com.google.android.exoplayer2.source.dash.DefaultDashChunkSource$RepresentationSegmentIterator
            r16 = r0
            r22 = r24
            r16.<init>(r17, r18, r20, r22)
            r28[r13] = r0
        L_0x00b2:
            int r2 = r13 + 1
            r6 = r37
            r7 = r11
            r4 = r28
            r3 = r29
            r11 = r30
            r5 = 1
            goto L_0x0065
        L_0x00bf:
            r28 = r4
            r30 = r11
            r11 = r7
            long r5 = r15.getAvailableLiveDurationUs(r11, r9)
            com.google.android.exoplayer2.trackselection.ExoTrackSelection r0 = r15.trackSelection
            r1 = r33
            r3 = r30
            r7 = r37
            r8 = r28
            r0.updateSelectedTrack(r1, r3, r5, r7, r8)
            com.google.android.exoplayer2.trackselection.ExoTrackSelection r0 = r15.trackSelection
            int r0 = r0.getSelectedIndex()
            com.google.android.exoplayer2.upstream.CmcdConfiguration r2 = r15.cmcdConfiguration
            if (r2 != 0) goto L_0x00e2
            r16 = 0
            goto L_0x00f4
        L_0x00e2:
            com.google.android.exoplayer2.upstream.CmcdHeadersFactory r8 = new com.google.android.exoplayer2.upstream.CmcdHeadersFactory
            com.google.android.exoplayer2.trackselection.ExoTrackSelection r3 = r15.trackSelection
            com.google.android.exoplayer2.source.dash.manifest.DashManifest r1 = r15.manifest
            boolean r7 = r1.dynamic
            java.lang.String r6 = "d"
            r1 = r8
            r4 = r30
            r1.<init>(r2, r3, r4, r6, r7)
            r16 = r8
        L_0x00f4:
            com.google.android.exoplayer2.source.dash.DefaultDashChunkSource$RepresentationHolder r9 = r15.updateSelectedBaseUrl(r0)
            com.google.android.exoplayer2.source.chunk.ChunkExtractor r0 = r9.chunkExtractor
            if (r0 == 0) goto L_0x013a
            com.google.android.exoplayer2.source.dash.manifest.Representation r1 = r9.representation
            com.google.android.exoplayer2.Format[] r0 = r0.getSampleFormats()
            if (r0 != 0) goto L_0x010a
            com.google.android.exoplayer2.source.dash.manifest.RangedUri r0 = r1.getInitializationUri()
            r6 = r0
            goto L_0x010b
        L_0x010a:
            r6 = 0
        L_0x010b:
            com.google.android.exoplayer2.source.dash.DashSegmentIndex r0 = r9.segmentIndex
            if (r0 != 0) goto L_0x0115
            com.google.android.exoplayer2.source.dash.manifest.RangedUri r0 = r1.getIndexUri()
            r7 = r0
            goto L_0x0116
        L_0x0115:
            r7 = 0
        L_0x0116:
            if (r6 != 0) goto L_0x011a
            if (r7 == 0) goto L_0x013a
        L_0x011a:
            com.google.android.exoplayer2.upstream.DataSource r2 = r15.dataSource
            com.google.android.exoplayer2.trackselection.ExoTrackSelection r0 = r15.trackSelection
            com.google.android.exoplayer2.Format r3 = r0.getSelectedFormat()
            com.google.android.exoplayer2.trackselection.ExoTrackSelection r0 = r15.trackSelection
            int r4 = r0.getSelectionReason()
            com.google.android.exoplayer2.trackselection.ExoTrackSelection r0 = r15.trackSelection
            java.lang.Object r5 = r0.getSelectionData()
            r0 = r32
            r1 = r9
            r8 = r16
            com.google.android.exoplayer2.source.chunk.Chunk r0 = r0.newInitializationChunk(r1, r2, r3, r4, r5, r6, r7, r8)
            r14.chunk = r0
            return
        L_0x013a:
            long r17 = r9.periodDurationUs
            com.google.android.exoplayer2.source.dash.manifest.DashManifest r0 = r15.manifest
            boolean r1 = r0.dynamic
            if (r1 == 0) goto L_0x0150
            int r1 = r15.periodIndex
            int r0 = r0.getPeriodCount()
            r10 = 1
            int r0 = r0 - r10
            if (r1 != r0) goto L_0x0151
            r5 = 1
            goto L_0x0152
        L_0x0150:
            r10 = 1
        L_0x0151:
            r5 = 0
        L_0x0152:
            r19 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 == 0) goto L_0x0160
            int r0 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r0 == 0) goto L_0x015e
            goto L_0x0160
        L_0x015e:
            r0 = 0
            goto L_0x0161
        L_0x0160:
            r0 = 1
        L_0x0161:
            long r1 = r9.getSegmentCount()
            r3 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 != 0) goto L_0x016e
            r14.endOfStream = r0
            return
        L_0x016e:
            long r21 = r9.getFirstAvailableSegmentNum(r11)
            long r11 = r9.getLastAvailableSegmentNum(r11)
            if (r5 == 0) goto L_0x018b
            long r1 = r9.getSegmentEndTimeUs(r11)
            long r3 = r9.getSegmentStartTimeUs(r11)
            long r3 = r1 - r3
            long r1 = r1 + r3
            int r3 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r3 < 0) goto L_0x0189
            r5 = 1
            goto L_0x018a
        L_0x0189:
            r5 = 0
        L_0x018a:
            r0 = r0 & r5
        L_0x018b:
            r13 = r0
            r0 = r32
            r1 = r9
            r2 = r26
            r3 = r35
            r5 = r21
            r7 = r11
            long r7 = r0.getSegmentNum(r1, r2, r3, r5, r7)
            int r0 = (r7 > r21 ? 1 : (r7 == r21 ? 0 : -1))
            if (r0 >= 0) goto L_0x01a6
            com.google.android.exoplayer2.source.BehindLiveWindowException r0 = new com.google.android.exoplayer2.source.BehindLiveWindowException
            r0.<init>()
            r15.fatalError = r0
            return
        L_0x01a6:
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 > 0) goto L_0x020f
            boolean r1 = r15.missingLastSegment
            if (r1 == 0) goto L_0x01b1
            if (r0 < 0) goto L_0x01b1
            goto L_0x020f
        L_0x01b1:
            if (r13 == 0) goto L_0x01be
            long r0 = r9.getSegmentStartTimeUs(r7)
            int r2 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r2 < 0) goto L_0x01be
            r14.endOfStream = r10
            return
        L_0x01be:
            int r0 = r15.maxSegmentsPerLoad
            long r0 = (long) r0
            long r11 = r11 - r7
            r2 = 1
            long r11 = r11 + r2
            long r0 = java.lang.Math.min(r0, r11)
            int r1 = (int) r0
            int r0 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r0 == 0) goto L_0x01de
        L_0x01ce:
            if (r1 <= r10) goto L_0x01de
            long r4 = (long) r1
            long r4 = r4 + r7
            long r4 = r4 - r2
            long r4 = r9.getSegmentStartTimeUs(r4)
            int r0 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r0 < 0) goto L_0x01de
            int r1 = r1 + -1
            goto L_0x01ce
        L_0x01de:
            r10 = r1
            boolean r0 = r37.isEmpty()
            if (r0 == 0) goto L_0x01e7
            r19 = r35
        L_0x01e7:
            com.google.android.exoplayer2.upstream.DataSource r2 = r15.dataSource
            int r3 = r15.trackType
            com.google.android.exoplayer2.trackselection.ExoTrackSelection r0 = r15.trackSelection
            com.google.android.exoplayer2.Format r4 = r0.getSelectedFormat()
            com.google.android.exoplayer2.trackselection.ExoTrackSelection r0 = r15.trackSelection
            int r5 = r0.getSelectionReason()
            com.google.android.exoplayer2.trackselection.ExoTrackSelection r0 = r15.trackSelection
            java.lang.Object r6 = r0.getSelectionData()
            r0 = r32
            r1 = r9
            r9 = r10
            r10 = r19
            r12 = r24
            r15 = r14
            r14 = r16
            com.google.android.exoplayer2.source.chunk.Chunk r0 = r0.newMediaChunk(r1, r2, r3, r4, r5, r6, r7, r9, r10, r12, r14)
            r15.chunk = r0
            return
        L_0x020f:
            r15 = r14
            r15.endOfStream = r13
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.DefaultDashChunkSource.getNextChunk(long, long, java.util.List, com.google.android.exoplayer2.source.chunk.ChunkHolder):void");
    }

    public int getPreferredQueueSize(long j10, List<? extends MediaChunk> list) {
        if (this.fatalError != null || this.trackSelection.length() < 2) {
            return list.size();
        }
        return this.trackSelection.evaluateQueueSize(j10, list);
    }

    public void maybeThrowError() throws IOException {
        IOException iOException = this.fatalError;
        if (iOException == null) {
            this.manifestLoaderErrorThrower.maybeThrowError();
            return;
        }
        throw iOException;
    }

    /* access modifiers changed from: protected */
    public Chunk newInitializationChunk(RepresentationHolder representationHolder, DataSource dataSource2, Format format, int i10, @Nullable Object obj, @Nullable RangedUri rangedUri, @Nullable RangedUri rangedUri2, @Nullable CmcdHeadersFactory cmcdHeadersFactory) {
        ImmutableMap<String, String> immutableMap;
        RepresentationHolder representationHolder2 = representationHolder;
        RangedUri rangedUri3 = rangedUri;
        CmcdHeadersFactory cmcdHeadersFactory2 = cmcdHeadersFactory;
        Representation representation = representationHolder2.representation;
        if (rangedUri3 != null) {
            RangedUri attemptMerge = rangedUri3.attemptMerge(rangedUri2, representationHolder2.selectedBaseUrl.url);
            if (attemptMerge != null) {
                rangedUri3 = attemptMerge;
            }
        } else {
            rangedUri3 = rangedUri2;
        }
        if (cmcdHeadersFactory2 == null) {
            immutableMap = ImmutableMap.of();
        } else {
            immutableMap = cmcdHeadersFactory2.setObjectType(CmcdHeadersFactory.OBJECT_TYPE_INIT_SEGMENT).createHttpRequestHeaders();
        }
        return new InitializationChunk(dataSource2, DashUtil.buildDataSpec(representation, representationHolder2.selectedBaseUrl.url, rangedUri3, 0, immutableMap), format, i10, obj, representationHolder2.chunkExtractor);
    }

    /* access modifiers changed from: protected */
    public Chunk newMediaChunk(RepresentationHolder representationHolder, DataSource dataSource2, int i10, Format format, int i11, Object obj, long j10, int i12, long j11, long j12, @Nullable CmcdHeadersFactory cmcdHeadersFactory) {
        long j13;
        int i13;
        ImmutableMap<String, String> immutableMap;
        int i14;
        ImmutableMap<String, String> immutableMap2;
        RepresentationHolder representationHolder2 = representationHolder;
        long j14 = j10;
        long j15 = j12;
        CmcdHeadersFactory cmcdHeadersFactory2 = cmcdHeadersFactory;
        Representation representation = representationHolder2.representation;
        long segmentStartTimeUs = representationHolder2.getSegmentStartTimeUs(j14);
        RangedUri segmentUrl = representationHolder2.getSegmentUrl(j14);
        if (representationHolder2.chunkExtractor == null) {
            long segmentEndTimeUs = representationHolder2.getSegmentEndTimeUs(j14);
            if (representationHolder2.isSegmentAvailableAtFullNetworkSpeed(j14, j15)) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            if (cmcdHeadersFactory2 == null) {
                immutableMap2 = ImmutableMap.of();
            } else {
                immutableMap2 = cmcdHeadersFactory2.setChunkDurationUs(segmentEndTimeUs - segmentStartTimeUs).setObjectType(CmcdHeadersFactory.getObjectType(this.trackSelection)).createHttpRequestHeaders();
            }
            return new SingleSampleMediaChunk(dataSource2, DashUtil.buildDataSpec(representation, representationHolder2.selectedBaseUrl.url, segmentUrl, i14, immutableMap2), format, i11, obj, segmentStartTimeUs, segmentEndTimeUs, j10, i10, format);
        }
        int i15 = 1;
        int i16 = i12;
        int i17 = 1;
        while (i15 < i16) {
            RangedUri attemptMerge = segmentUrl.attemptMerge(representationHolder2.getSegmentUrl(((long) i15) + j14), representationHolder2.selectedBaseUrl.url);
            if (attemptMerge == null) {
                break;
            }
            i17++;
            i15++;
            segmentUrl = attemptMerge;
        }
        long j16 = (((long) i17) + j14) - 1;
        long segmentEndTimeUs2 = representationHolder2.getSegmentEndTimeUs(j16);
        long access$000 = representationHolder.periodDurationUs;
        if (access$000 == C.TIME_UNSET || access$000 > segmentEndTimeUs2) {
            j13 = -9223372036854775807L;
        } else {
            j13 = access$000;
        }
        if (representationHolder2.isSegmentAvailableAtFullNetworkSpeed(j16, j15)) {
            i13 = 0;
        } else {
            i13 = 8;
        }
        if (cmcdHeadersFactory2 == null) {
            immutableMap = ImmutableMap.of();
        } else {
            immutableMap = cmcdHeadersFactory2.setChunkDurationUs(segmentEndTimeUs2 - segmentStartTimeUs).setObjectType(CmcdHeadersFactory.getObjectType(this.trackSelection)).createHttpRequestHeaders();
        }
        ChunkExtractor chunkExtractor = representationHolder2.chunkExtractor;
        return new ContainerMediaChunk(dataSource2, DashUtil.buildDataSpec(representation, representationHolder2.selectedBaseUrl.url, segmentUrl, i13, immutableMap), format, i11, obj, segmentStartTimeUs, segmentEndTimeUs2, j11, j13, j10, i17, -representation.presentationTimeOffsetUs, chunkExtractor);
    }

    public void onChunkLoadCompleted(Chunk chunk) {
        ChunkIndex chunkIndex;
        if (chunk instanceof InitializationChunk) {
            int indexOf = this.trackSelection.indexOf(((InitializationChunk) chunk).trackFormat);
            RepresentationHolder representationHolder = this.representationHolders[indexOf];
            if (representationHolder.segmentIndex == null && (chunkIndex = representationHolder.chunkExtractor.getChunkIndex()) != null) {
                this.representationHolders[indexOf] = representationHolder.copyWithNewSegmentIndex(new DashWrappingSegmentIndex(chunkIndex, representationHolder.representation.presentationTimeOffsetUs));
            }
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler2 = this.playerTrackEmsgHandler;
        if (playerTrackEmsgHandler2 != null) {
            playerTrackEmsgHandler2.onChunkLoadCompleted(chunk);
        }
    }

    public boolean onChunkLoadError(Chunk chunk, boolean z10, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionFor;
        if (!z10) {
            return false;
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler2 = this.playerTrackEmsgHandler;
        if (playerTrackEmsgHandler2 != null && playerTrackEmsgHandler2.onChunkLoadError(chunk)) {
            return true;
        }
        if (!this.manifest.dynamic && (chunk instanceof MediaChunk)) {
            IOException iOException = loadErrorInfo.exception;
            if ((iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode == 404) {
                RepresentationHolder representationHolder = this.representationHolders[this.trackSelection.indexOf(chunk.trackFormat)];
                long segmentCount = representationHolder.getSegmentCount();
                if (!(segmentCount == -1 || segmentCount == 0)) {
                    if (((MediaChunk) chunk).getNextChunkIndex() > (representationHolder.getFirstSegmentNum() + segmentCount) - 1) {
                        this.missingLastSegment = true;
                        return true;
                    }
                }
            }
        }
        RepresentationHolder representationHolder2 = this.representationHolders[this.trackSelection.indexOf(chunk.trackFormat)];
        BaseUrl selectBaseUrl = this.baseUrlExclusionList.selectBaseUrl(representationHolder2.representation.baseUrls);
        if (selectBaseUrl != null && !representationHolder2.selectedBaseUrl.equals(selectBaseUrl)) {
            return true;
        }
        LoadErrorHandlingPolicy.FallbackOptions createFallbackOptions = createFallbackOptions(this.trackSelection, representationHolder2.representation.baseUrls);
        if ((!createFallbackOptions.isFallbackAvailable(2) && !createFallbackOptions.isFallbackAvailable(1)) || (fallbackSelectionFor = loadErrorHandlingPolicy.getFallbackSelectionFor(createFallbackOptions, loadErrorInfo)) == null || !createFallbackOptions.isFallbackAvailable(fallbackSelectionFor.type)) {
            return false;
        }
        int i10 = fallbackSelectionFor.type;
        if (i10 == 2) {
            ExoTrackSelection exoTrackSelection = this.trackSelection;
            return exoTrackSelection.excludeTrack(exoTrackSelection.indexOf(chunk.trackFormat), fallbackSelectionFor.exclusionDurationMs);
        } else if (i10 != 1) {
            return false;
        } else {
            this.baseUrlExclusionList.exclude(representationHolder2.selectedBaseUrl, fallbackSelectionFor.exclusionDurationMs);
            return true;
        }
    }

    public void release() {
        for (RepresentationHolder representationHolder : this.representationHolders) {
            ChunkExtractor chunkExtractor = representationHolder.chunkExtractor;
            if (chunkExtractor != null) {
                chunkExtractor.release();
            }
        }
    }

    public boolean shouldCancelLoad(long j10, Chunk chunk, List<? extends MediaChunk> list) {
        if (this.fatalError != null) {
            return false;
        }
        return this.trackSelection.shouldCancelChunkLoad(j10, chunk, list);
    }

    public void updateManifest(DashManifest dashManifest, int i10) {
        try {
            this.manifest = dashManifest;
            this.periodIndex = i10;
            long periodDurationUs = dashManifest.getPeriodDurationUs(i10);
            ArrayList<Representation> representations = getRepresentations();
            for (int i11 = 0; i11 < this.representationHolders.length; i11++) {
                RepresentationHolder[] representationHolderArr = this.representationHolders;
                representationHolderArr[i11] = representationHolderArr[i11].copyWithNewRepresentation(periodDurationUs, representations.get(this.trackSelection.getIndexInTrackGroup(i11)));
            }
        } catch (BehindLiveWindowException e10) {
            this.fatalError = e10;
        }
    }

    public void updateTrackSelection(ExoTrackSelection exoTrackSelection) {
        this.trackSelection = exoTrackSelection;
    }
}
