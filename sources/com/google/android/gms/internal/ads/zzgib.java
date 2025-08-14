package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

public final class zzgib {
    private Integer zza;
    private Integer zzb;
    private zzgic zzc;

    private zzgib() {
        this.zza = null;
        this.zzb = null;
        throw null;
    }

    /* synthetic */ zzgib(zzgia zzgia) {
        this.zza = null;
        this.zzb = null;
        this.zzc = zzgic.zzd;
    }

    public final zzgib zza(int i10) throws GeneralSecurityException {
        if (i10 == 16 || i10 == 32) {
            this.zza = Integer.valueOf(i10);
            return this;
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", new Object[]{Integer.valueOf(i10 * 8)}));
    }

    public final zzgib zzb(int i10) throws GeneralSecurityException {
        if (i10 < 10 || i10 > 16) {
            throw new GeneralSecurityException("Invalid tag size for AesCmacParameters: " + i10);
        }
        this.zzb = Integer.valueOf(i10);
        return this;
    }

    public final zzgib zzc(zzgic zzgic) {
        this.zzc = zzgic;
        return this;
    }

    public final zzgie zzd() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            throw new GeneralSecurityException("key size not set");
        } else if (this.zzb == null) {
            throw new GeneralSecurityException("tag size not set");
        } else if (this.zzc != null) {
            return new zzgie(num.intValue(), this.zzb.intValue(), this.zzc, (zzgid) null);
        } else {
            throw new GeneralSecurityException("variant not set");
        }
    }
}
