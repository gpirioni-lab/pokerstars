package com.google.android.exoplayer2.ui;

import android.content.DialogInterface;

public final /* synthetic */ class i0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrackSelectionDialogBuilder f16997a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TrackSelectionView f16998b;

    public /* synthetic */ i0(TrackSelectionDialogBuilder trackSelectionDialogBuilder, TrackSelectionView trackSelectionView) {
        this.f16997a = trackSelectionDialogBuilder;
        this.f16998b = trackSelectionView;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f16997a.lambda$setUpDialogView$1(this.f16998b, dialogInterface, i10);
    }
}
