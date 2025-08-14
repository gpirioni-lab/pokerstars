package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

final class zzgbr {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpo zzb;
    private static final zzggq zzc;
    private static final zzggm zzd;
    private static final zzgft zze;
    private static final zzgfp zzf;

    static {
        Class<zzghc> cls = zzghc.class;
        Class<zzghd> cls2 = zzghd.class;
        zzgpo zza2 = zzghq.zza("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        zzb = zza2;
        zzc = zzggq.zzb(zzgbn.zza, zzgbm.class, cls2);
        zzd = zzggm.zzb(zzgbo.zza, zza2, cls2);
        zze = zzgft.zza(zzgbp.zza, zzgbd.class, cls);
        zzf = zzgfp.zzb(zzgbq.zza, zza2, cls);
    }

    public static /* synthetic */ zzgbd zza(zzghc zzghc, zzgas zzgas) {
        if (zzghc.zzg().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            try {
                zzgkn zze2 = zzgkn.zze(zzghc.zze(), zzgrc.zza());
                if (zze2.zza() != 0) {
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } else if (zze2.zzf().zza() != 0) {
                    throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
                } else if (zze2.zzg().zza() == 0) {
                    zzgbi zzgbi = new zzgbi((zzgbh) null);
                    zzgbi.zza(zze2.zzf().zzh().zzd());
                    zzgbi.zzc(zze2.zzg().zzh().zzd());
                    zzgbi.zzd(zze2.zzf().zzg().zza());
                    zzgbi.zze(zze2.zzg().zzg().zza());
                    zzgbi.zzb(zze(zze2.zzg().zzg().zzg()));
                    zzgbi.zzf(zzd(zzghc.zzc()));
                    zzgbm zzg = zzgbi.zzg();
                    zzgbb zzgbb = new zzgbb((zzgba) null);
                    zzgbb.zzd(zzg);
                    zzgbb.zza(zzgpp.zzb(zze2.zzf().zzh().zzA(), zzgas));
                    zzgbb.zzb(zzgpp.zzb(zze2.zzg().zzh().zzA(), zzgas));
                    zzgbb.zzc(zzghc.zzf());
                    return zzgbb.zze();
                } else {
                    throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
                }
            } catch (zzgsc unused) {
                throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
        }
    }

    public static /* synthetic */ zzgbm zzb(zzghd zzghd) {
        if (zzghd.zzc().zzh().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            try {
                zzgkq zzd2 = zzgkq.zzd(zzghd.zzc().zzg(), zzgrc.zza());
                if (zzd2.zzf().zzc() == 0) {
                    zzgbi zzgbi = new zzgbi((zzgbh) null);
                    zzgbi.zza(zzd2.zze().zza());
                    zzgbi.zzc(zzd2.zzf().zza());
                    zzgbi.zzd(zzd2.zze().zzg().zza());
                    zzgbi.zze(zzd2.zzf().zzh().zza());
                    zzgbi.zzb(zze(zzd2.zzf().zzh().zzg()));
                    zzgbi.zzf(zzd(zzghd.zzc().zzf()));
                    return zzgbi.zzg();
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (zzgsc e10) {
                throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e10);
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzghd.zzc().zzh())));
        }
    }

    public static void zzc(zzggi zzggi) throws GeneralSecurityException {
        zzggi.zzh(zzc);
        zzggi.zzg(zzd);
        zzggi.zzf(zze);
        zzggi.zze(zzf);
    }

    private static zzgbk zzd(zzgnw zzgnw) throws GeneralSecurityException {
        zzgnw zzgnw2 = zzgnw.UNKNOWN_PREFIX;
        int ordinal = zzgnw.ordinal();
        if (ordinal == 1) {
            return zzgbk.zza;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return zzgbk.zzc;
            }
            if (ordinal != 4) {
                int zza2 = zzgnw.zza();
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zza2);
            }
        }
        return zzgbk.zzb;
    }

    private static zzgbj zze(int i10) throws GeneralSecurityException {
        zzgnw zzgnw = zzgnw.UNKNOWN_PREFIX;
        int i11 = i10 - 2;
        if (i11 == 1) {
            return zzgbj.zza;
        }
        if (i11 == 2) {
            return zzgbj.zzd;
        }
        if (i11 == 3) {
            return zzgbj.zzc;
        }
        if (i11 == 4) {
            return zzgbj.zze;
        }
        if (i11 == 5) {
            return zzgbj.zzb;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + zzgmc.zza(i10));
    }
}
