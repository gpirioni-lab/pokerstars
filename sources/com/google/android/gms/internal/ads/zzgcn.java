package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

public final class zzgcn {
    private zzgcx zza = null;
    private zzgpp zzb = null;
    private Integer zzc = null;

    private zzgcn() {
    }

    /* synthetic */ zzgcn(zzgcm zzgcm) {
    }

    public final zzgcn zza(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzgcn zzb(zzgpp zzgpp) {
        this.zzb = zzgpp;
        return this;
    }

    public final zzgcn zzc(zzgcx zzgcx) {
        this.zza = zzgcx;
        return this;
    }

    public final zzgcp zzd() throws GeneralSecurityException {
        zzgpp zzgpp;
        zzgpo zzb2;
        zzgcx zzgcx = this.zza;
        if (zzgcx == null || (zzgpp = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        } else if (zzgcx.zza() != zzgpp.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (zzgcx.zzc() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (this.zza.zzc() || this.zzc == null) {
            if (this.zza.zzb() == zzgcv.zzc) {
                zzb2 = zzgpo.zzb(new byte[0]);
            } else if (this.zza.zzb() == zzgcv.zzb) {
                zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
            } else if (this.zza.zzb() == zzgcv.zza) {
                zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
            } else {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(this.zza.zzb())));
            }
            return new zzgcp(this.zza, this.zzb, zzb2, this.zzc, (zzgco) null);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }
}
