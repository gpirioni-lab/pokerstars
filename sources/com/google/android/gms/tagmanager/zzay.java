package com.google.android.gms.tagmanager;

import java.util.List;

final class zzay implements Runnable {
    final /* synthetic */ List zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzbd zzc;

    zzay(zzbd zzbd, List list, long j10) {
        this.zzc = zzbd;
        this.zza = list;
        this.zzb = j10;
    }

    public final void run() {
        this.zzc.zzl(this.zza, this.zzb);
    }
}
