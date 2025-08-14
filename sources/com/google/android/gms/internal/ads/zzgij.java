package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

final class zzgij {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpo zzb;
    private static final zzggq zzc;
    private static final zzggm zzd;
    private static final zzgft zze;
    private static final zzgfp zzf;

    static {
        Class<zzghc> cls = zzghc.class;
        Class<zzghd> cls2 = zzghd.class;
        zzgpo zza2 = zzghq.zza("type.googleapis.com/google.crypto.tink.AesCmacKey");
        zzb = zza2;
        zzc = zzggq.zzb(zzgif.zza, zzgie.class, cls2);
        zzd = zzggm.zzb(zzgig.zza, zza2, cls2);
        zze = zzgft.zza(zzgih.zza, zzghu.class, cls);
        zzf = zzgfp.zzb(zzgii.zza, zza2, cls);
    }

    public static /* synthetic */ zzghu zza(zzghc zzghc, zzgas zzgas) {
        if (zzghc.zzg().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            try {
                zzgke zze2 = zzgke.zze(zzghc.zze(), zzgrc.zza());
                if (zze2.zza() == 0) {
                    zzgib zzgib = new zzgib((zzgia) null);
                    zzgib.zza(zze2.zzg().zzd());
                    zzgib.zzb(zze2.zzf().zza());
                    zzgib.zzc(zzd(zzghc.zzc()));
                    zzgie zzd2 = zzgib.zzd();
                    zzghs zzghs = new zzghs((zzghr) null);
                    zzghs.zzc(zzd2);
                    zzghs.zza(zzgpp.zzb(zze2.zzg().zzA(), zzgas));
                    zzghs.zzb(zzghc.zzf());
                    return zzghs.zzd();
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (zzgsc | IllegalArgumentException unused) {
                throw new GeneralSecurityException("Parsing AesCmacKey failed");
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
    }

    public static /* synthetic */ zzgie zzb(zzghd zzghd) {
        if (zzghd.zzc().zzh().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            try {
                zzgkh zze2 = zzgkh.zze(zzghd.zzc().zzg(), zzgrc.zza());
                zzgib zzgib = new zzgib((zzgia) null);
                zzgib.zza(zze2.zza());
                zzgib.zzb(zze2.zzf().zza());
                zzgib.zzc(zzd(zzghd.zzc().zzf()));
                return zzgib.zzd();
            } catch (zzgsc e10) {
                throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e10);
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters: ".concat(String.valueOf(zzghd.zzc().zzh())));
        }
    }

    public static void zzc(zzggi zzggi) throws GeneralSecurityException {
        zzggi.zzh(zzc);
        zzggi.zzg(zzd);
        zzggi.zzf(zze);
        zzggi.zze(zzf);
    }

    private static zzgic zzd(zzgnw zzgnw) throws GeneralSecurityException {
        zzgnw zzgnw2 = zzgnw.UNKNOWN_PREFIX;
        int ordinal = zzgnw.ordinal();
        if (ordinal == 1) {
            return zzgic.zza;
        }
        if (ordinal == 2) {
            return zzgic.zzc;
        }
        if (ordinal == 3) {
            return zzgic.zzd;
        }
        if (ordinal == 4) {
            return zzgic.zzb;
        }
        int zza2 = zzgnw.zza();
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zza2);
    }
}
