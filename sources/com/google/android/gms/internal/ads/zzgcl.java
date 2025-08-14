package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

final class zzgcl {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpo zzb;
    private static final zzggq zzc;
    private static final zzggm zzd;
    private static final zzgft zze;
    private static final zzgfp zzf;

    static {
        Class<zzghc> cls = zzghc.class;
        Class<zzghd> cls2 = zzghd.class;
        zzgpo zza2 = zzghq.zza("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzb = zza2;
        zzc = zzggq.zzb(zzgch.zza, zzgcg.class, cls2);
        zzd = zzggm.zzb(zzgci.zza, zza2, cls2);
        zze = zzgft.zza(zzgcj.zza, zzgby.class, cls);
        zzf = zzgfp.zzb(zzgck.zza, zza2, cls);
    }

    public static /* synthetic */ zzgby zza(zzghc zzghc, zzgas zzgas) {
        if (zzghc.zzg().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            try {
                zzglc zze2 = zzglc.zze(zzghc.zze(), zzgrc.zza());
                if (zze2.zza() == 0) {
                    zzgcd zzgcd = new zzgcd((zzgcc) null);
                    zzgcd.zzb(zze2.zzg().zzd());
                    zzgcd.zza(zze2.zzf().zza());
                    zzgcd.zzc(16);
                    zzgcd.zzd(zzd(zzghc.zzc()));
                    zzgcg zze3 = zzgcd.zze();
                    zzgbw zzgbw = new zzgbw((zzgbv) null);
                    zzgbw.zzc(zze3);
                    zzgbw.zzb(zzgpp.zzb(zze2.zzg().zzA(), zzgas));
                    zzgbw.zza(zzghc.zzf());
                    return zzgbw.zzd();
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (zzgsc unused) {
                throw new GeneralSecurityException("Parsing AesEaxcKey failed");
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
        }
    }

    public static /* synthetic */ zzgcg zzb(zzghd zzghd) {
        if (zzghd.zzc().zzh().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            try {
                zzglf zze2 = zzglf.zze(zzghd.zzc().zzg(), zzgrc.zza());
                zzgcd zzgcd = new zzgcd((zzgcc) null);
                zzgcd.zzb(zze2.zza());
                zzgcd.zza(zze2.zzf().zza());
                zzgcd.zzc(16);
                zzgcd.zzd(zzd(zzghd.zzc().zzf()));
                return zzgcd.zze();
            } catch (zzgsc e10) {
                throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e10);
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters: ".concat(String.valueOf(zzghd.zzc().zzh())));
        }
    }

    public static void zzc(zzggi zzggi) throws GeneralSecurityException {
        zzggi.zzh(zzc);
        zzggi.zzg(zzd);
        zzggi.zzf(zze);
        zzggi.zze(zzf);
    }

    private static zzgce zzd(zzgnw zzgnw) throws GeneralSecurityException {
        zzgnw zzgnw2 = zzgnw.UNKNOWN_PREFIX;
        int ordinal = zzgnw.ordinal();
        if (ordinal == 1) {
            return zzgce.zza;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return zzgce.zzc;
            }
            if (ordinal != 4) {
                int zza2 = zzgnw.zza();
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zza2);
            }
        }
        return zzgce.zzb;
    }
}
