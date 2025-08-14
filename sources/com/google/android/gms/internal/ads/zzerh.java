package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

public final /* synthetic */ class zzerh implements zzfxk {
    public final /* synthetic */ zzerk zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ List zzc;
    public final /* synthetic */ Bundle zzd;
    public final /* synthetic */ boolean zze;
    public final /* synthetic */ boolean zzf;

    public /* synthetic */ zzerh(zzerk zzerk, String str, List list, Bundle bundle, boolean z10, boolean z11) {
        this.zza = zzerk;
        this.zzb = str;
        this.zzc = list;
        this.zzd = bundle;
        this.zze = z10;
        this.zzf = z11;
    }

    public final ListenableFuture zza() {
        return this.zza.zzd(this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
