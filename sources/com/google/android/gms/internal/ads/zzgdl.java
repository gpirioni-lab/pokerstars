package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

public final class zzgdl {
    private Integer zza;
    private zzgdm zzb;

    private zzgdl() {
        this.zza = null;
        throw null;
    }

    /* synthetic */ zzgdl(zzgdk zzgdk) {
        this.zza = null;
        this.zzb = zzgdm.zzc;
    }

    public final zzgdl zza(int i10) throws GeneralSecurityException {
        if (i10 == 16 || i10 == 32) {
            this.zza = Integer.valueOf(i10);
            return this;
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(i10)}));
    }

    public final zzgdl zzb(zzgdm zzgdm) {
        this.zzb = zzgdm;
        return this;
    }

    public final zzgdo zzc() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        } else if (this.zzb != null) {
            return new zzgdo(num.intValue(), this.zzb, (zzgdn) null);
        } else {
            throw new GeneralSecurityException("Variant is not set");
        }
    }
}
