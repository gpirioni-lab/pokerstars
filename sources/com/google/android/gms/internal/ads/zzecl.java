package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import com.google.android.gms.ads.internal.overlay.zzl;

public final /* synthetic */ class zzecl implements DialogInterface.OnClickListener {
    public final /* synthetic */ zzecs zza;
    public final /* synthetic */ zzl zzb;

    public /* synthetic */ zzecl(zzecs zzecs, zzl zzl) {
        this.zza = zzecs;
        this.zzb = zzl;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.zza.zzj(this.zzb, dialogInterface, i10);
    }
}
