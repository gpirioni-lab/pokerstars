package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzghz extends zzgfw {
    private static final zzggu zza;
    private static final zzggu zzb;

    static {
        Class<zzghu> cls = zzghu.class;
        zza = zzggu.zzb(zzghv.zza, cls, zzgik.class);
        zzb = zzggu.zzb(zzghw.zza, cls, zzgag.class);
    }

    zzghz() {
        super(zzgke.class, new zzghx(zzgag.class));
    }

    public static void zzm(boolean z10) throws GeneralSecurityException {
        zzgar.zze(new zzghz(), true);
        int i10 = zzgij.zza;
        zzgij.zzc(zzggi.zzc());
        zzggg.zza().zze(zza);
        zzggg.zza().zze(zzb);
    }

    /* access modifiers changed from: private */
    public static void zzn(zzgkk zzgkk) throws GeneralSecurityException {
        if (zzgkk.zza() < 10) {
            throw new GeneralSecurityException("tag size too short");
        } else if (zzgkk.zza() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* access modifiers changed from: private */
    public static void zzo(int i10) throws GeneralSecurityException {
        if (i10 != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    public final zzgfv zza() {
        return new zzghy(this, zzgkh.class);
    }

    public final zzgmp zzb() {
        return zzgmp.SYMMETRIC;
    }

    public final /* synthetic */ zzgta zzc(zzgqi zzgqi) throws zzgsc {
        return zzgke.zze(zzgqi, zzgrc.zza());
    }

    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    public final /* bridge */ /* synthetic */ void zze(zzgta zzgta) throws GeneralSecurityException {
        zzgke zzgke = (zzgke) zzgta;
        zzgpm.zzb(zzgke.zza(), 0);
        zzo(zzgke.zzg().zzd());
        zzn(zzgke.zzf());
    }
}
