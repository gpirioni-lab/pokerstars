package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

final class zzgdt {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpo zzb;
    private static final zzggq zzc;
    private static final zzggm zzd;
    private static final zzgft zze;
    private static final zzgfp zzf;

    static {
        Class<zzghc> cls = zzghc.class;
        Class<zzghd> cls2 = zzghd.class;
        zzgpo zza2 = zzghq.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        zzb = zza2;
        zzc = zzggq.zzb(zzgdp.zza, zzgdo.class, cls2);
        zzd = zzggm.zzb(zzgdq.zza, zza2, cls2);
        zze = zzgft.zza(zzgdr.zza, zzgdg.class, cls);
        zzf = zzgfp.zzb(zzgds.zza, zza2, cls);
    }

    public static /* synthetic */ zzgdg zza(zzghc zzghc, zzgas zzgas) {
        if (zzghc.zzg().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            try {
                zzglr zze2 = zzglr.zze(zzghc.zze(), zzgrc.zza());
                if (zze2.zza() == 0) {
                    zzgdl zzgdl = new zzgdl((zzgdk) null);
                    zzgdl.zza(zze2.zzf().zzd());
                    zzgdl.zzb(zzd(zzghc.zzc()));
                    zzgdo zzc2 = zzgdl.zzc();
                    zzgde zzgde = new zzgde((zzgdd) null);
                    zzgde.zzc(zzc2);
                    zzgde.zzb(zzgpp.zzb(zze2.zzf().zzA(), zzgas));
                    zzgde.zza(zzghc.zzf());
                    return zzgde.zzd();
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (zzgsc unused) {
                throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
        }
    }

    public static /* synthetic */ zzgdo zzb(zzghd zzghd) {
        if (zzghd.zzc().zzh().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            try {
                zzglu zzf2 = zzglu.zzf(zzghd.zzc().zzg(), zzgrc.zza());
                if (zzf2.zzc() == 0) {
                    zzgdl zzgdl = new zzgdl((zzgdk) null);
                    zzgdl.zza(zzf2.zza());
                    zzgdl.zzb(zzd(zzghd.zzc().zzf()));
                    return zzgdl.zzc();
                }
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            } catch (zzgsc e10) {
                throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e10);
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters: ".concat(String.valueOf(zzghd.zzc().zzh())));
        }
    }

    public static void zzc(zzggi zzggi) throws GeneralSecurityException {
        zzggi.zzh(zzc);
        zzggi.zzg(zzd);
        zzggi.zzf(zze);
        zzggi.zze(zzf);
    }

    private static zzgdm zzd(zzgnw zzgnw) throws GeneralSecurityException {
        zzgnw zzgnw2 = zzgnw.UNKNOWN_PREFIX;
        int ordinal = zzgnw.ordinal();
        if (ordinal == 1) {
            return zzgdm.zza;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return zzgdm.zzc;
            }
            if (ordinal != 4) {
                int zza2 = zzgnw.zza();
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zza2);
            }
        }
        return zzgdm.zzb;
    }
}
