package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

final class zzfzr implements zzfzq {
    private final zzgfw zza;
    private final Class zzb;

    public zzfzr(zzgfw zzgfw, Class cls) {
        if (zzgfw.zzl().contains(cls) || Void.class.equals(cls)) {
            this.zza = zzgfw;
            this.zzb = cls;
            return;
        }
        throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", new Object[]{zzgfw.toString(), cls.getName()}));
    }

    public final zzgmq zza(zzgqi zzgqi) throws GeneralSecurityException {
        try {
            zzgfv zza2 = this.zza.zza();
            zzgta zzb2 = zza2.zzb(zzgqi);
            zza2.zzd(zzb2);
            zzgta zza3 = zza2.zza(zzb2);
            zzgmn zza4 = zzgmq.zza();
            zza4.zzb(this.zza.zzd());
            zza4.zzc(zza3.zzau());
            zza4.zza(this.zza.zzb());
            return (zzgmq) zza4.zzal();
        } catch (zzgsc e10) {
            throw new GeneralSecurityException("Unexpected proto", e10);
        }
    }

    public final Object zzb(zzgqi zzgqi) throws GeneralSecurityException {
        try {
            zzgta zzc = this.zza.zzc(zzgqi);
            if (!Void.class.equals(this.zzb)) {
                this.zza.zze(zzc);
                return this.zza.zzk(zzc, this.zzb);
            }
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        } catch (zzgsc e10) {
            throw new GeneralSecurityException("Failures parsing proto of type ".concat(this.zza.zzj().getName()), e10);
        }
    }

    public final String zzc() {
        return this.zza.zzd();
    }
}
