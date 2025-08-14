package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import com.google.android.gms.ads.internal.overlay.zzl;

public final /* synthetic */ class zzecq implements DialogInterface.OnCancelListener {
    public final /* synthetic */ zzecs zza;
    public final /* synthetic */ zzl zzb;

    public /* synthetic */ zzecq(zzecs zzecs, zzl zzl) {
        this.zza = zzecs;
        this.zzb = zzl;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        this.zza.zzn(this.zzb, dialogInterface);
    }
}
