package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;

@Deprecated
public final class DashWrappingSegmentIndex implements DashSegmentIndex {
    private final ChunkIndex chunkIndex;
    private final long timeOffsetUs;

    public DashWrappingSegmentIndex(ChunkIndex chunkIndex2, long j10) {
        this.chunkIndex = chunkIndex2;
        this.timeOffsetUs = j10;
    }

    public long getAvailableSegmentCount(long j10, long j11) {
        return (long) this.chunkIndex.length;
    }

    public long getDurationUs(long j10, long j11) {
        return this.chunkIndex.durationsUs[(int) j10];
    }

    public long getFirstAvailableSegmentNum(long j10, long j11) {
        return 0;
    }

    public long getFirstSegmentNum() {
        return 0;
    }

    public long getNextSegmentAvailableTimeUs(long j10, long j11) {
        return C.TIME_UNSET;
    }

    public long getSegmentCount(long j10) {
        return (long) this.chunkIndex.length;
    }

    public long getSegmentNum(long j10, long j11) {
        return (long) this.chunkIndex.getChunkIndex(j10 + this.timeOffsetUs);
    }

    public RangedUri getSegmentUrl(long j10) {
        ChunkIndex chunkIndex2 = this.chunkIndex;
        int i10 = (int) j10;
        return new RangedUri((String) null, chunkIndex2.offsets[i10], (long) chunkIndex2.sizes[i10]);
    }

    public long getTimeUs(long j10) {
        return this.chunkIndex.timesUs[(int) j10] - this.timeOffsetUs;
    }

    public boolean isExplicit() {
        return true;
    }
}
