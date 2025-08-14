package com.google.android.exoplayer2.ui;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.ui.TrackSelectionDialogBuilder;
import java.util.Map;

public final /* synthetic */ class j0 implements TrackSelectionDialogBuilder.DialogCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Player f16999a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f17000b;

    public /* synthetic */ j0(Player player, int i10) {
        this.f16999a = player;
        this.f17000b = i10;
    }

    public final void onTracksSelected(boolean z10, Map map) {
        TrackSelectionDialogBuilder.lambda$new$0(this.f16999a, this.f17000b, z10, map);
    }
}
