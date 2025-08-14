package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

public final class zzgem extends zzgav {
    private final zzger zza;
    private final zzgpp zzb;
    private final zzgpo zzc;
    private final Integer zzd;

    private zzgem(zzger zzger, zzgpp zzgpp, zzgpo zzgpo, Integer num) {
        this.zza = zzger;
        this.zzb = zzgpp;
        this.zzc = zzgpo;
        this.zzd = num;
    }

    public static zzgem zza(zzgeq zzgeq, zzgpp zzgpp, Integer num) throws GeneralSecurityException {
        zzgpo zzgpo;
        zzgeq zzgeq2 = zzgeq.zzc;
        if (zzgeq != zzgeq2 && num == null) {
            String obj = zzgeq.toString();
            throw new GeneralSecurityException("For given Variant " + obj + " the value of idRequirement must be non-null");
        } else if (zzgeq == zzgeq2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        } else if (zzgpp.zza() == 32) {
            zzger zzb2 = zzger.zzb(zzgeq);
            if (zzb2.zza() == zzgeq2) {
                zzgpo = zzgpo.zzb(new byte[0]);
            } else if (zzb2.zza() == zzgeq.zzb) {
                zzgpo = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
            } else if (zzb2.zza() == zzgeq.zza) {
                zzgpo = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
            } else {
                throw new IllegalStateException("Unknown Variant: ".concat(zzb2.zza().toString()));
            }
            return new zzgem(zzb2, zzgpp, zzgpo, num);
        } else {
            int zza2 = zzgpp.zza();
            throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + zza2);
        }
    }
}
