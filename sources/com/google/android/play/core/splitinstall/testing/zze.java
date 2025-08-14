package com.google.android.play.core.splitinstall.testing;

import java.util.List;

public final /* synthetic */ class zze implements Runnable {
    public final /* synthetic */ FakeSplitInstallManager zza;
    public final /* synthetic */ List zzb;
    public final /* synthetic */ List zzc;
    public final /* synthetic */ List zzd;
    public final /* synthetic */ long zze;

    public /* synthetic */ zze(FakeSplitInstallManager fakeSplitInstallManager, List list, List list2, List list3, long j10) {
        this.zza = fakeSplitInstallManager;
        this.zzb = list;
        this.zzc = list2;
        this.zzd = list3;
        this.zze = j10;
    }

    public final void run() {
        this.zza.zzh(this.zzb, this.zzc, this.zzd, this.zze);
    }
}
