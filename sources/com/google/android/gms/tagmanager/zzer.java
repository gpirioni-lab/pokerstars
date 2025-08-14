package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zzam;

final class zzer {
    private final zzdr zza;
    private final zzam zzb;

    public zzer(zzdr zzdr, zzam zzam) {
        this.zza = zzdr;
        this.zzb = zzam;
    }

    public final int zza() {
        int i10;
        int zzX = ((zzam) this.zza.zza()).zzX();
        zzam zzam = this.zzb;
        if (zzam == null) {
            i10 = 0;
        } else {
            i10 = zzam.zzX();
        }
        return zzX + i10;
    }

    public final zzam zzb() {
        return this.zzb;
    }

    public final zzdr zzc() {
        return this.zza;
    }
}
