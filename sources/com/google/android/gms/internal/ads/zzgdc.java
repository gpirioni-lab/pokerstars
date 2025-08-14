package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

final class zzgdc {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpo zzb;
    private static final zzggq zzc;
    private static final zzggm zzd;
    private static final zzgft zze;
    private static final zzgfp zzf;

    static {
        Class<zzghc> cls = zzghc.class;
        Class<zzghd> cls2 = zzghd.class;
        zzgpo zza2 = zzghq.zza("type.googleapis.com/google.crypto.tink.AesGcmKey");
        zzb = zza2;
        zzc = zzggq.zzb(zzgcy.zza, zzgcx.class, cls2);
        zzd = zzggm.zzb(zzgcz.zza, zza2, cls2);
        zze = zzgft.zza(zzgda.zza, zzgcp.class, cls);
        zzf = zzgfp.zzb(zzgdb.zza, zza2, cls);
    }

    public static /* synthetic */ zzgcp zza(zzghc zzghc, zzgas zzgas) {
        if (zzghc.zzg().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            try {
                zzgll zze2 = zzgll.zze(zzghc.zze(), zzgrc.zza());
                if (zze2.zza() == 0) {
                    zzgcu zzgcu = new zzgcu((zzgct) null);
                    zzgcu.zzb(zze2.zzf().zzd());
                    zzgcu.zza(12);
                    zzgcu.zzc(16);
                    zzgcu.zzd(zzd(zzghc.zzc()));
                    zzgcx zze3 = zzgcu.zze();
                    zzgcn zzgcn = new zzgcn((zzgcm) null);
                    zzgcn.zzc(zze3);
                    zzgcn.zzb(zzgpp.zzb(zze2.zzf().zzA(), zzgas));
                    zzgcn.zza(zzghc.zzf());
                    return zzgcn.zzd();
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (zzgsc unused) {
                throw new GeneralSecurityException("Parsing AesGcmKey failed");
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters");
        }
    }

    public static /* synthetic */ zzgcx zzb(zzghd zzghd) {
        if (zzghd.zzc().zzh().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            try {
                zzglo zzf2 = zzglo.zzf(zzghd.zzc().zzg(), zzgrc.zza());
                if (zzf2.zzc() == 0) {
                    zzgcu zzgcu = new zzgcu((zzgct) null);
                    zzgcu.zzb(zzf2.zza());
                    zzgcu.zza(12);
                    zzgcu.zzc(16);
                    zzgcu.zzd(zzd(zzghd.zzc().zzf()));
                    return zzgcu.zze();
                }
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            } catch (zzgsc e10) {
                throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e10);
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters: ".concat(String.valueOf(zzghd.zzc().zzh())));
        }
    }

    public static void zzc(zzggi zzggi) throws GeneralSecurityException {
        zzggi.zzh(zzc);
        zzggi.zzg(zzd);
        zzggi.zzf(zze);
        zzggi.zze(zzf);
    }

    private static zzgcv zzd(zzgnw zzgnw) throws GeneralSecurityException {
        zzgnw zzgnw2 = zzgnw.UNKNOWN_PREFIX;
        int ordinal = zzgnw.ordinal();
        if (ordinal == 1) {
            return zzgcv.zza;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return zzgcv.zzc;
            }
            if (ordinal != 4) {
                int zza2 = zzgnw.zza();
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zza2);
            }
        }
        return zzgcv.zzb;
    }
}
