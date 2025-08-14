package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

final class zzgbt extends zzgfv {
    final /* synthetic */ zzgbu zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzgbt(zzgbu zzgbu, Class cls) {
        super(cls);
        this.zza = zzgbu;
    }

    public static final zzgkt zzf(zzgkw zzgkw) throws GeneralSecurityException {
        zzgks zzc = zzgkt.zzc();
        zzc.zzb(zzgkw.zzg());
        byte[] zzb = zzghf.zzb(zzgkw.zza());
        zzc.zza(zzgqi.zzv(zzb, 0, zzb.length));
        zzc.zzc(0);
        return (zzgkt) zzc.zzal();
    }

    public final /* bridge */ /* synthetic */ zzgta zza(zzgta zzgta) throws GeneralSecurityException {
        return zzf((zzgkw) zzgta);
    }

    public final /* synthetic */ zzgta zzb(zzgqi zzgqi) throws zzgsc {
        return zzgkw.zzf(zzgqi, zzgrc.zza());
    }

    /* renamed from: zze */
    public final void zzd(zzgkw zzgkw) throws GeneralSecurityException {
        zzgpm.zza(zzgkw.zza());
        zzgbu.zzm(zzgkw.zzg());
    }
}
