package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

public final class zzgcu {
    private Integer zza;
    private Integer zzb;
    private Integer zzc;
    private zzgcv zzd;

    private zzgcu() {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        throw null;
    }

    /* synthetic */ zzgcu(zzgct zzgct) {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        this.zzd = zzgcv.zzc;
    }

    public final zzgcu zza(int i10) throws GeneralSecurityException {
        this.zzb = 12;
        return this;
    }

    public final zzgcu zzb(int i10) throws GeneralSecurityException {
        if (i10 == 16 || i10 == 24 || i10 == 32) {
            this.zza = Integer.valueOf(i10);
            return this;
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(i10)}));
    }

    public final zzgcu zzc(int i10) throws GeneralSecurityException {
        this.zzc = 16;
        return this;
    }

    public final zzgcu zzd(zzgcv zzgcv) {
        this.zzd = zzgcv;
        return this;
    }

    public final zzgcx zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        } else if (this.zzd == null) {
            throw new GeneralSecurityException("Variant is not set");
        } else if (this.zzb == null) {
            throw new GeneralSecurityException("IV size is not set");
        } else if (this.zzc != null) {
            int intValue = num.intValue();
            this.zzb.intValue();
            this.zzc.intValue();
            return new zzgcx(intValue, 12, 16, this.zzd, (zzgcw) null);
        } else {
            throw new GeneralSecurityException("Tag size is not set");
        }
    }
}
