package com.google.android.exoplayer2.source.ads;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.util.Assertions;

@VisibleForTesting
@Deprecated
public final class SinglePeriodAdTimeline extends ForwardingTimeline {
    private final AdPlaybackState adPlaybackState;

    public SinglePeriodAdTimeline(Timeline timeline, AdPlaybackState adPlaybackState2) {
        super(timeline);
        boolean z10;
        boolean z11 = false;
        if (timeline.getPeriodCount() == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        Assertions.checkState(z10);
        Assertions.checkState(timeline.getWindowCount() == 1 ? true : z11);
        this.adPlaybackState = adPlaybackState2;
    }

    public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
        this.timeline.getPeriod(i10, period, z10);
        long j10 = period.durationUs;
        if (j10 == C.TIME_UNSET) {
            j10 = this.adPlaybackState.contentDurationUs;
        }
        Timeline.Period period2 = period;
        period2.set(period.f16431id, period.uid, period.windowIndex, j10, period.getPositionInWindowUs(), this.adPlaybackState, period.isPlaceholder);
        return period;
    }
}
