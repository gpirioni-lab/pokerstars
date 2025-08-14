package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.RandomTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;

public final /* synthetic */ class p implements TrackSelectionUtil.AdaptiveTrackSelectionFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RandomTrackSelection.Factory f16977a;

    public /* synthetic */ p(RandomTrackSelection.Factory factory) {
        this.f16977a = factory;
    }

    public final ExoTrackSelection createAdaptiveTrackSelection(ExoTrackSelection.Definition definition) {
        return this.f16977a.lambda$createTrackSelections$0(definition);
    }
}
