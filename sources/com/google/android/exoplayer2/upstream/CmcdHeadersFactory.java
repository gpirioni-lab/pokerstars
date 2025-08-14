package com.google.android.exoplayer2.upstream;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Deprecated
public final class CmcdHeadersFactory {
    public static final String OBJECT_TYPE_AUDIO_ONLY = "a";
    public static final String OBJECT_TYPE_INIT_SEGMENT = "i";
    public static final String OBJECT_TYPE_MUXED_AUDIO_AND_VIDEO = "av";
    public static final String OBJECT_TYPE_VIDEO_ONLY = "v";
    public static final String STREAMING_FORMAT_DASH = "d";
    public static final String STREAMING_FORMAT_HLS = "h";
    public static final String STREAMING_FORMAT_SS = "s";
    public static final String STREAM_TYPE_LIVE = "l";
    public static final String STREAM_TYPE_VOD = "v";
    private final long bufferedDurationUs;
    private long chunkDurationUs;
    private final CmcdConfiguration cmcdConfiguration;
    private final boolean isLive;
    @Nullable
    private String objectType;
    private final String streamingFormat;
    private final ExoTrackSelection trackSelection;

    private static final class CmcdObject {
        public final int bitrateKbps;
        @Nullable
        public final String customData;
        public final long objectDurationMs;
        @Nullable
        public final String objectType;
        public final int topBitrateKbps;

        public static final class Builder {
            /* access modifiers changed from: private */
            public int bitrateKbps = C.RATE_UNSET_INT;
            /* access modifiers changed from: private */
            @Nullable
            public String customData;
            /* access modifiers changed from: private */
            public long objectDurationMs = C.TIME_UNSET;
            /* access modifiers changed from: private */
            @Nullable
            public String objectType;
            /* access modifiers changed from: private */
            public int topBitrateKbps = C.RATE_UNSET_INT;

            public CmcdObject build() {
                return new CmcdObject(this);
            }

            @CanIgnoreReturnValue
            public Builder setBitrateKbps(int i10) {
                this.bitrateKbps = i10;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setCustomData(@Nullable String str) {
                this.customData = str;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setObjectDurationMs(long j10) {
                boolean z10;
                if (j10 >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Assertions.checkArgument(z10);
                this.objectDurationMs = j10;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setObjectType(@Nullable String str) {
                this.objectType = str;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setTopBitrateKbps(int i10) {
                this.topBitrateKbps = i10;
                return this;
            }
        }

        public void populateHttpRequestHeaders(ImmutableMap.Builder<String, String> builder) {
            StringBuilder sb2 = new StringBuilder();
            int i10 = this.bitrateKbps;
            if (i10 != -2147483647) {
                sb2.append(Util.formatInvariant("%s=%d,", "br", Integer.valueOf(i10)));
            }
            int i11 = this.topBitrateKbps;
            if (i11 != -2147483647) {
                sb2.append(Util.formatInvariant("%s=%d,", "tb", Integer.valueOf(i11)));
            }
            long j10 = this.objectDurationMs;
            if (j10 != C.TIME_UNSET) {
                sb2.append(Util.formatInvariant("%s=%d,", "d", Long.valueOf(j10)));
            }
            if (!TextUtils.isEmpty(this.objectType)) {
                sb2.append(Util.formatInvariant("%s=%s,", CmcdConfiguration.KEY_OBJECT_TYPE, this.objectType));
            }
            if (!TextUtils.isEmpty(this.customData)) {
                sb2.append(Util.formatInvariant("%s,", this.customData));
            }
            if (sb2.length() != 0) {
                sb2.setLength(sb2.length() - 1);
                builder.put(CmcdConfiguration.KEY_CMCD_OBJECT, sb2.toString());
            }
        }

        private CmcdObject(Builder builder) {
            this.bitrateKbps = builder.bitrateKbps;
            this.topBitrateKbps = builder.topBitrateKbps;
            this.objectDurationMs = builder.objectDurationMs;
            this.objectType = builder.objectType;
            this.customData = builder.customData;
        }
    }

    private static final class CmcdRequest {
        public final long bufferLengthMs;
        @Nullable
        public final String customData;
        public final long measuredThroughputInKbps;

        public static final class Builder {
            /* access modifiers changed from: private */
            public long bufferLengthMs = C.TIME_UNSET;
            /* access modifiers changed from: private */
            @Nullable
            public String customData;
            /* access modifiers changed from: private */
            public long measuredThroughputInKbps = Long.MIN_VALUE;

            public CmcdRequest build() {
                return new CmcdRequest(this);
            }

            @CanIgnoreReturnValue
            public Builder setBufferLengthMs(long j10) {
                boolean z10;
                if (j10 >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Assertions.checkArgument(z10);
                this.bufferLengthMs = ((j10 + 50) / 100) * 100;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setCustomData(@Nullable String str) {
                this.customData = str;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setMeasuredThroughputInKbps(long j10) {
                boolean z10;
                if (j10 >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Assertions.checkArgument(z10);
                this.measuredThroughputInKbps = ((j10 + 50) / 100) * 100;
                return this;
            }
        }

        public void populateHttpRequestHeaders(ImmutableMap.Builder<String, String> builder) {
            StringBuilder sb2 = new StringBuilder();
            long j10 = this.bufferLengthMs;
            if (j10 != C.TIME_UNSET) {
                sb2.append(Util.formatInvariant("%s=%d,", CmcdConfiguration.KEY_BUFFER_LENGTH, Long.valueOf(j10)));
            }
            long j11 = this.measuredThroughputInKbps;
            if (j11 != Long.MIN_VALUE) {
                sb2.append(Util.formatInvariant("%s=%d,", CmcdConfiguration.KEY_MEASURED_THROUGHPUT, Long.valueOf(j11)));
            }
            if (!TextUtils.isEmpty(this.customData)) {
                sb2.append(Util.formatInvariant("%s,", this.customData));
            }
            if (sb2.length() != 0) {
                sb2.setLength(sb2.length() - 1);
                builder.put(CmcdConfiguration.KEY_CMCD_REQUEST, sb2.toString());
            }
        }

        private CmcdRequest(Builder builder) {
            this.bufferLengthMs = builder.bufferLengthMs;
            this.measuredThroughputInKbps = builder.measuredThroughputInKbps;
            this.customData = builder.customData;
        }
    }

    private static final class CmcdSession {
        public static final int VERSION = 1;
        @Nullable
        public final String contentId;
        @Nullable
        public final String customData;
        @Nullable
        public final String sessionId;
        @Nullable
        public final String streamType;
        @Nullable
        public final String streamingFormat;

        public static final class Builder {
            /* access modifiers changed from: private */
            @Nullable
            public String contentId;
            /* access modifiers changed from: private */
            @Nullable
            public String customData;
            /* access modifiers changed from: private */
            @Nullable
            public String sessionId;
            /* access modifiers changed from: private */
            @Nullable
            public String streamType;
            /* access modifiers changed from: private */
            @Nullable
            public String streamingFormat;

            public CmcdSession build() {
                return new CmcdSession(this);
            }

            @CanIgnoreReturnValue
            public Builder setContentId(@Nullable String str) {
                boolean z10;
                if (str == null || str.length() <= 64) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Assertions.checkArgument(z10);
                this.contentId = str;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setCustomData(@Nullable String str) {
                this.customData = str;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setSessionId(@Nullable String str) {
                boolean z10;
                if (str == null || str.length() <= 64) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Assertions.checkArgument(z10);
                this.sessionId = str;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setStreamType(@Nullable String str) {
                this.streamType = str;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setStreamingFormat(@Nullable String str) {
                this.streamingFormat = str;
                return this;
            }
        }

        public void populateHttpRequestHeaders(ImmutableMap.Builder<String, String> builder) {
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(this.contentId)) {
                sb2.append(Util.formatInvariant("%s=\"%s\",", CmcdConfiguration.KEY_CONTENT_ID, this.contentId));
            }
            if (!TextUtils.isEmpty(this.sessionId)) {
                sb2.append(Util.formatInvariant("%s=\"%s\",", CmcdConfiguration.KEY_SESSION_ID, this.sessionId));
            }
            if (!TextUtils.isEmpty(this.streamingFormat)) {
                sb2.append(Util.formatInvariant("%s=%s,", CmcdConfiguration.KEY_STREAMING_FORMAT, this.streamingFormat));
            }
            if (!TextUtils.isEmpty(this.streamType)) {
                sb2.append(Util.formatInvariant("%s=%s,", CmcdConfiguration.KEY_STREAM_TYPE, this.streamType));
            }
            if (!TextUtils.isEmpty(this.customData)) {
                sb2.append(Util.formatInvariant("%s,", this.customData));
            }
            if (sb2.length() != 0) {
                sb2.setLength(sb2.length() - 1);
                builder.put(CmcdConfiguration.KEY_CMCD_SESSION, sb2.toString());
            }
        }

        private CmcdSession(Builder builder) {
            this.contentId = builder.contentId;
            this.sessionId = builder.sessionId;
            this.streamingFormat = builder.streamingFormat;
            this.streamType = builder.streamType;
            this.customData = builder.customData;
        }
    }

    private static final class CmcdStatus {
        @Nullable
        public final String customData;
        public final int maximumRequestedThroughputKbps;

        public static final class Builder {
            /* access modifiers changed from: private */
            @Nullable
            public String customData;
            /* access modifiers changed from: private */
            public int maximumRequestedThroughputKbps = C.RATE_UNSET_INT;

            public CmcdStatus build() {
                return new CmcdStatus(this);
            }

            @CanIgnoreReturnValue
            public Builder setCustomData(@Nullable String str) {
                this.customData = str;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setMaximumRequestedThroughputKbps(int i10) {
                boolean z10;
                if (i10 == -2147483647 || i10 >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Assertions.checkArgument(z10);
                if (i10 != -2147483647) {
                    i10 = ((i10 + 50) / 100) * 100;
                }
                this.maximumRequestedThroughputKbps = i10;
                return this;
            }
        }

        public void populateHttpRequestHeaders(ImmutableMap.Builder<String, String> builder) {
            StringBuilder sb2 = new StringBuilder();
            int i10 = this.maximumRequestedThroughputKbps;
            if (i10 != -2147483647) {
                sb2.append(Util.formatInvariant("%s=%d,", CmcdConfiguration.KEY_MAXIMUM_REQUESTED_BITRATE, Integer.valueOf(i10)));
            }
            if (!TextUtils.isEmpty(this.customData)) {
                sb2.append(Util.formatInvariant("%s,", this.customData));
            }
            if (sb2.length() != 0) {
                sb2.setLength(sb2.length() - 1);
                builder.put(CmcdConfiguration.KEY_CMCD_STATUS, sb2.toString());
            }
        }

        private CmcdStatus(Builder builder) {
            this.maximumRequestedThroughputKbps = builder.maximumRequestedThroughputKbps;
            this.customData = builder.customData;
        }
    }

    @Documented
    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ObjectType {
    }

    @Documented
    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamType {
    }

    @Documented
    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamingFormat {
    }

    public CmcdHeadersFactory(CmcdConfiguration cmcdConfiguration2, ExoTrackSelection exoTrackSelection, long j10, String str, boolean z10) {
        boolean z11;
        if (j10 >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        Assertions.checkArgument(z11);
        this.cmcdConfiguration = cmcdConfiguration2;
        this.trackSelection = exoTrackSelection;
        this.bufferedDurationUs = j10;
        this.streamingFormat = str;
        this.isLive = z10;
        this.chunkDurationUs = C.TIME_UNSET;
    }

    private boolean getIsInitSegment() {
        String str = this.objectType;
        return str != null && str.equals(OBJECT_TYPE_INIT_SEGMENT);
    }

    @Nullable
    public static String getObjectType(ExoTrackSelection exoTrackSelection) {
        boolean z10;
        if (exoTrackSelection != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Assertions.checkArgument(z10);
        int trackType = MimeTypes.getTrackType(exoTrackSelection.getSelectedFormat().sampleMimeType);
        if (trackType == -1) {
            trackType = MimeTypes.getTrackType(exoTrackSelection.getSelectedFormat().containerMimeType);
        }
        if (trackType == 1) {
            return OBJECT_TYPE_AUDIO_ONLY;
        }
        if (trackType == 2) {
            return "v";
        }
        return null;
    }

    public ImmutableMap<String, String> createHttpRequestHeaders() {
        String str;
        ImmutableMap<String, String> customData = this.cmcdConfiguration.requestConfig.getCustomData();
        int ceilDivide = Util.ceilDivide(this.trackSelection.getSelectedFormat().bitrate, 1000);
        CmcdObject.Builder customData2 = new CmcdObject.Builder().setCustomData(customData.get(CmcdConfiguration.KEY_CMCD_OBJECT));
        if (!getIsInitSegment()) {
            if (this.cmcdConfiguration.isBitrateLoggingAllowed()) {
                customData2.setBitrateKbps(ceilDivide);
            }
            if (this.cmcdConfiguration.isTopBitrateLoggingAllowed()) {
                TrackGroup trackGroup = this.trackSelection.getTrackGroup();
                int i10 = this.trackSelection.getSelectedFormat().bitrate;
                for (int i11 = 0; i11 < trackGroup.length; i11++) {
                    i10 = Math.max(i10, trackGroup.getFormat(i11).bitrate);
                }
                customData2.setTopBitrateKbps(Util.ceilDivide(i10, 1000));
            }
            if (this.cmcdConfiguration.isObjectDurationLoggingAllowed()) {
                long j10 = this.chunkDurationUs;
                if (j10 != C.TIME_UNSET) {
                    customData2.setObjectDurationMs(j10 / 1000);
                }
            }
        }
        if (this.cmcdConfiguration.isObjectTypeLoggingAllowed()) {
            customData2.setObjectType(this.objectType);
        }
        CmcdRequest.Builder customData3 = new CmcdRequest.Builder().setCustomData(customData.get(CmcdConfiguration.KEY_CMCD_REQUEST));
        if (!getIsInitSegment() && this.cmcdConfiguration.isBufferLengthLoggingAllowed()) {
            customData3.setBufferLengthMs(this.bufferedDurationUs / 1000);
        }
        if (this.cmcdConfiguration.isMeasuredThroughputLoggingAllowed() && this.trackSelection.getLatestBitrateEstimate() != Long.MIN_VALUE) {
            customData3.setMeasuredThroughputInKbps(Util.ceilDivide(this.trackSelection.getLatestBitrateEstimate(), 1000));
        }
        CmcdSession.Builder customData4 = new CmcdSession.Builder().setCustomData(customData.get(CmcdConfiguration.KEY_CMCD_SESSION));
        if (this.cmcdConfiguration.isContentIdLoggingAllowed()) {
            customData4.setContentId(this.cmcdConfiguration.contentId);
        }
        if (this.cmcdConfiguration.isSessionIdLoggingAllowed()) {
            customData4.setSessionId(this.cmcdConfiguration.sessionId);
        }
        if (this.cmcdConfiguration.isStreamingFormatLoggingAllowed()) {
            customData4.setStreamingFormat(this.streamingFormat);
        }
        if (this.cmcdConfiguration.isStreamTypeLoggingAllowed()) {
            if (this.isLive) {
                str = STREAM_TYPE_LIVE;
            } else {
                str = "v";
            }
            customData4.setStreamType(str);
        }
        CmcdStatus.Builder customData5 = new CmcdStatus.Builder().setCustomData(customData.get(CmcdConfiguration.KEY_CMCD_STATUS));
        if (this.cmcdConfiguration.isMaximumRequestThroughputLoggingAllowed()) {
            customData5.setMaximumRequestedThroughputKbps(this.cmcdConfiguration.requestConfig.getRequestedMaximumThroughputKbps(ceilDivide));
        }
        ImmutableMap.Builder builder = ImmutableMap.builder();
        customData2.build().populateHttpRequestHeaders(builder);
        customData3.build().populateHttpRequestHeaders(builder);
        customData4.build().populateHttpRequestHeaders(builder);
        customData5.build().populateHttpRequestHeaders(builder);
        return builder.buildOrThrow();
    }

    @CanIgnoreReturnValue
    public CmcdHeadersFactory setChunkDurationUs(long j10) {
        boolean z10;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Assertions.checkArgument(z10);
        this.chunkDurationUs = j10;
        return this;
    }

    @CanIgnoreReturnValue
    public CmcdHeadersFactory setObjectType(@Nullable String str) {
        this.objectType = str;
        return this;
    }
}
