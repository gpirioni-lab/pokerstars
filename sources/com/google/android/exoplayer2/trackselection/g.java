package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import java.util.List;

public final /* synthetic */ class g implements DefaultTrackSelector.TrackInfo.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultTrackSelector.Parameters f16972a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f16973b;

    public /* synthetic */ g(DefaultTrackSelector.Parameters parameters, int[] iArr) {
        this.f16972a = parameters;
        this.f16973b = iArr;
    }

    public final List create(int i10, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.VideoTrackInfo.createForTrackGroup(i10, trackGroup, this.f16972a, iArr, this.f16973b[i10]);
    }
}
