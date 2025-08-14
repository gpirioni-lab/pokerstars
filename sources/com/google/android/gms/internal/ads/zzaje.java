package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;

public final class zzaje implements zzajn {
    private zzam zza;
    private zzfi zzb;
    private zzace zzc;

    public zzaje(String str) {
        zzak zzak = new zzak();
        zzak.zzS(str);
        this.zza = zzak.zzY();
    }

    public final void zza(zzfb zzfb) {
        zzdy.zzb(this.zzb);
        int i10 = zzfk.zza;
        long zzd = this.zzb.zzd();
        long zze = this.zzb.zze();
        if (zzd != C.TIME_UNSET && zze != C.TIME_UNSET) {
            zzam zzam = this.zza;
            if (zze != zzam.zzq) {
                zzak zzb2 = zzam.zzb();
                zzb2.zzW(zze);
                zzam zzY = zzb2.zzY();
                this.zza = zzY;
                this.zzc.zzk(zzY);
            }
            int zza2 = zzfb.zza();
            this.zzc.zzq(zzfb, zza2);
            this.zzc.zzs(zzd, 1, zza2, 0, (zzacd) null);
        }
    }

    public final void zzb(zzfi zzfi, zzabe zzabe, zzaka zzaka) {
        this.zzb = zzfi;
        zzaka.zzc();
        zzace zzv = zzabe.zzv(zzaka.zza(), 5);
        this.zzc = zzv;
        zzv.zzk(this.zza);
    }
}
