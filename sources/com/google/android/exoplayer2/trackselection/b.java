package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import java.util.List;

public final /* synthetic */ class b implements DefaultTrackSelector.TrackInfo.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultTrackSelector.Parameters f16969a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f16970b;

    public /* synthetic */ b(DefaultTrackSelector.Parameters parameters, String str) {
        this.f16969a = parameters;
        this.f16970b = str;
    }

    public final List create(int i10, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.TextTrackInfo.createForTrackGroup(i10, trackGroup, this.f16969a, iArr, this.f16970b);
    }
}
