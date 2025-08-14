package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.DialogInterface;
import com.google.android.gms.ads.internal.overlay.zzl;

public final /* synthetic */ class zzeck implements DialogInterface.OnClickListener {
    public final /* synthetic */ zzecs zza;
    public final /* synthetic */ Activity zzb;
    public final /* synthetic */ zzl zzc;

    public /* synthetic */ zzeck(zzecs zzecs, Activity activity, zzl zzl) {
        this.zza = zzecs;
        this.zzb = activity;
        this.zzc = zzl;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.zza.zzd(this.zzb, this.zzc, dialogInterface, i10);
    }
}
