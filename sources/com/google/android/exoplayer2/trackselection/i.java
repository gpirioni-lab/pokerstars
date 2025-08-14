package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import java.util.List;

public final /* synthetic */ class i implements DefaultTrackSelector.TrackInfo.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultTrackSelector f16974a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DefaultTrackSelector.Parameters f16975b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f16976c;

    public /* synthetic */ i(DefaultTrackSelector defaultTrackSelector, DefaultTrackSelector.Parameters parameters, boolean z10) {
        this.f16974a = defaultTrackSelector;
        this.f16975b = parameters;
        this.f16976c = z10;
    }

    public final List create(int i10, TrackGroup trackGroup, int[] iArr) {
        return this.f16974a.lambda$selectAudioTrack$3(this.f16975b, this.f16976c, i10, trackGroup, iArr);
    }
}
