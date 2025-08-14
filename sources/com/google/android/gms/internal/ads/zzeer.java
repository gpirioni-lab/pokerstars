package com.google.android.gms.internal.ads;

import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzeer implements zzfxl {
    public final /* synthetic */ zzees zza;
    public final /* synthetic */ View zzb;
    public final /* synthetic */ zzfbe zzc;

    public /* synthetic */ zzeer(zzees zzees, View view, zzfbe zzfbe) {
        this.zza = zzees;
        this.zzb = view;
        this.zzc = zzfbe;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzc(this.zzb, this.zzc, obj);
    }
}
