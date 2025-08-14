package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;

public final class zzdvq implements zzgyt {
    private final zzgzg zza;

    public zzdvq(zzgzg zzgzg) {
        this.zza = zzgzg;
    }

    /* renamed from: zza */
    public final ApplicationInfo zzb() {
        ApplicationInfo applicationInfo = ((Context) this.zza.zzb()).getApplicationInfo();
        zzgzb.zzb(applicationInfo);
        return applicationInfo;
    }
}
