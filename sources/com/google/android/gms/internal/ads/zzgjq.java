package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgjq {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpo zzb;
    private static final zzggq zzc;
    private static final zzggm zzd;
    private static final zzgft zze;
    private static final zzgfp zzf;

    static {
        Class<zzghc> cls = zzghc.class;
        Class<zzghd> cls2 = zzghd.class;
        zzgpo zza2 = zzghq.zza("type.googleapis.com/google.crypto.tink.HmacKey");
        zzb = zza2;
        zzc = zzggq.zzb(zzgjm.zza, zzgjc.class, cls2);
        zzd = zzggm.zzb(zzgjn.zza, zza2, cls2);
        zze = zzgft.zza(zzgjo.zza, zzgir.class, cls);
        zzf = zzgfp.zzb(zzgjp.zza, zza2, cls);
    }

    public static /* synthetic */ zzgir zza(zzghc zzghc, zzgas zzgas) {
        if (zzghc.zzg().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            try {
                zzgmf zzf2 = zzgmf.zzf(zzghc.zze(), zzgrc.zza());
                if (zzf2.zza() == 0) {
                    zzgiy zzd2 = zzgjc.zzd();
                    zzd2.zzb(zzf2.zzh().zzd());
                    zzd2.zzc(zzf2.zzg().zza());
                    zzd2.zza(zze(zzf2.zzg().zzg()));
                    zzd2.zzd(zzd(zzghc.zzc()));
                    zzgjc zze2 = zzd2.zze();
                    zzgip zza2 = zzgir.zza();
                    zza2.zzc(zze2);
                    zza2.zzb(zzgpp.zzb(zzf2.zzh().zzA(), zzgas));
                    zza2.zza(zzghc.zzf());
                    return zza2.zzd();
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (zzgsc | IllegalArgumentException unused) {
                throw new GeneralSecurityException("Parsing HmacKey failed");
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
    }

    public static /* synthetic */ zzgjc zzb(zzghd zzghd) {
        if (zzghd.zzc().zzh().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            try {
                zzgmi zzg = zzgmi.zzg(zzghd.zzc().zzg(), zzgrc.zza());
                if (zzg.zzc() == 0) {
                    zzgiy zzd2 = zzgjc.zzd();
                    zzd2.zzb(zzg.zza());
                    zzd2.zzc(zzg.zzh().zza());
                    zzd2.zza(zze(zzg.zzh().zzg()));
                    zzd2.zzd(zzd(zzghd.zzc().zzf()));
                    return zzd2.zze();
                }
                int zzc2 = zzg.zzc();
                throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + zzc2);
            } catch (zzgsc e10) {
                throw new GeneralSecurityException("Parsing HmacParameters failed: ", e10);
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(zzghd.zzc().zzh())));
        }
    }

    public static void zzc(zzggi zzggi) throws GeneralSecurityException {
        zzggi.zzh(zzc);
        zzggi.zzg(zzd);
        zzggi.zzf(zze);
        zzggi.zze(zzf);
    }

    private static zzgja zzd(zzgnw zzgnw) throws GeneralSecurityException {
        zzgnw zzgnw2 = zzgnw.UNKNOWN_PREFIX;
        int ordinal = zzgnw.ordinal();
        if (ordinal == 1) {
            return zzgja.zza;
        }
        if (ordinal == 2) {
            return zzgja.zzc;
        }
        if (ordinal == 3) {
            return zzgja.zzd;
        }
        if (ordinal == 4) {
            return zzgja.zzb;
        }
        int zza2 = zzgnw.zza();
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zza2);
    }

    private static zzgiz zze(int i10) throws GeneralSecurityException {
        zzgnw zzgnw = zzgnw.UNKNOWN_PREFIX;
        int i11 = i10 - 2;
        if (i11 == 1) {
            return zzgiz.zza;
        }
        if (i11 == 2) {
            return zzgiz.zzd;
        }
        if (i11 == 3) {
            return zzgiz.zzc;
        }
        if (i11 == 4) {
            return zzgiz.zze;
        }
        if (i11 == 5) {
            return zzgiz.zzb;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + zzgmc.zza(i10));
    }
}
