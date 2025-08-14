package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.List;

public final /* synthetic */ class zzerg implements Runnable {
    public final /* synthetic */ zzerk zza;
    public final /* synthetic */ zzbqc zzb;
    public final /* synthetic */ Bundle zzc;
    public final /* synthetic */ List zzd;
    public final /* synthetic */ zzejw zze;
    public final /* synthetic */ zzcas zzf;

    public /* synthetic */ zzerg(zzerk zzerk, zzbqc zzbqc, Bundle bundle, List list, zzejw zzejw, zzcas zzcas) {
        this.zza = zzerk;
        this.zzb = zzbqc;
        this.zzc = bundle;
        this.zzd = list;
        this.zze = zzejw;
        this.zzf = zzcas;
    }

    public final void run() {
        this.zza.zze(this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
