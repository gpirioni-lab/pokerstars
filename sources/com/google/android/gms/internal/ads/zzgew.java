package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

final class zzgew {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpo zzb;
    private static final zzggq zzc;
    private static final zzggm zzd;
    private static final zzgft zze;
    private static final zzgfp zzf;

    static {
        Class<zzghc> cls = zzghc.class;
        Class<zzghd> cls2 = zzghd.class;
        zzgpo zza2 = zzghq.zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        zzb = zza2;
        zzc = zzggq.zzb(zzges.zza, zzger.class, cls2);
        zzd = zzggm.zzb(zzget.zza, zza2, cls2);
        zze = zzgft.zza(zzgeu.zza, zzgem.class, cls);
        zzf = zzgfp.zzb(zzgev.zza, zza2, cls);
    }

    public static /* synthetic */ zzgem zza(zzghc zzghc, zzgas zzgas) {
        if (zzghc.zzg().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            try {
                zzgoc zze2 = zzgoc.zze(zzghc.zze(), zzgrc.zza());
                if (zze2.zza() == 0) {
                    return zzgem.zza(zzd(zzghc.zzc()), zzgpp.zzb(zze2.zzf().zzA(), zzgas), zzghc.zzf());
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (zzgsc unused) {
                throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
        }
    }

    public static /* synthetic */ zzger zzb(zzghd zzghd) {
        if (zzghd.zzc().zzh().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            try {
                if (zzgof.zze(zzghd.zzc().zzg(), zzgrc.zza()).zza() == 0) {
                    return zzger.zzb(zzd(zzghd.zzc().zzf()));
                }
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            } catch (zzgsc e10) {
                throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e10);
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters: ".concat(String.valueOf(zzghd.zzc().zzh())));
        }
    }

    public static void zzc(zzggi zzggi) throws GeneralSecurityException {
        zzggi.zzh(zzc);
        zzggi.zzg(zzd);
        zzggi.zzf(zze);
        zzggi.zze(zzf);
    }

    private static zzgeq zzd(zzgnw zzgnw) throws GeneralSecurityException {
        zzgnw zzgnw2 = zzgnw.UNKNOWN_PREFIX;
        int ordinal = zzgnw.ordinal();
        if (ordinal == 1) {
            return zzgeq.zza;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return zzgeq.zzc;
            }
            if (ordinal != 4) {
                int zza2 = zzgnw.zza();
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zza2);
            }
        }
        return zzgeq.zzb;
    }
}
