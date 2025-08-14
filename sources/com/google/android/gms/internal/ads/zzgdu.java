package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

public final class zzgdu extends zzgav {
    private final zzgdz zza;
    private final zzgpp zzb;
    private final zzgpo zzc;
    private final Integer zzd;

    private zzgdu(zzgdz zzgdz, zzgpp zzgpp, zzgpo zzgpo, Integer num) {
        this.zza = zzgdz;
        this.zzb = zzgpp;
        this.zzc = zzgpo;
        this.zzd = num;
    }

    public static zzgdu zza(zzgdy zzgdy, zzgpp zzgpp, Integer num) throws GeneralSecurityException {
        zzgpo zzgpo;
        zzgdy zzgdy2 = zzgdy.zzc;
        if (zzgdy != zzgdy2 && num == null) {
            String obj = zzgdy.toString();
            throw new GeneralSecurityException("For given Variant " + obj + " the value of idRequirement must be non-null");
        } else if (zzgdy == zzgdy2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        } else if (zzgpp.zza() == 32) {
            zzgdz zzb2 = zzgdz.zzb(zzgdy);
            if (zzb2.zza() == zzgdy2) {
                zzgpo = zzgpo.zzb(new byte[0]);
            } else if (zzb2.zza() == zzgdy.zzb) {
                zzgpo = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
            } else if (zzb2.zza() == zzgdy.zza) {
                zzgpo = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
            } else {
                throw new IllegalStateException("Unknown Variant: ".concat(zzb2.zza().toString()));
            }
            return new zzgdu(zzb2, zzgpp, zzgpo, num);
        } else {
            int zza2 = zzgpp.zza();
            throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + zza2);
        }
    }
}
