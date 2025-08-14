package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;

@Deprecated
final class SingleSegmentIndex implements DashSegmentIndex {
    private final RangedUri uri;

    public SingleSegmentIndex(RangedUri rangedUri) {
        this.uri = rangedUri;
    }

    public long getAvailableSegmentCount(long j10, long j11) {
        return 1;
    }

    public long getDurationUs(long j10, long j11) {
        return j11;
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
        return 1;
    }

    public long getSegmentNum(long j10, long j11) {
        return 0;
    }

    public RangedUri getSegmentUrl(long j10) {
        return this.uri;
    }

    public long getTimeUs(long j10) {
        return 0;
    }

    public boolean isExplicit() {
        return true;
    }
}
