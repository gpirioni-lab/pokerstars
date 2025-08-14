package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.s;

public final /* synthetic */ class d implements TrackSelector.InvalidationListener {
    public /* synthetic */ void onRendererCapabilitiesChanged(Renderer renderer) {
        s.a(this, renderer);
    }

    public final void onTrackSelectionsInvalidated() {
        DownloadHelper.lambda$new$2();
    }
}
