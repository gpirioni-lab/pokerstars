package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

public final class zzghs {
    private zzgie zza = null;
    private zzgpp zzb = null;
    private Integer zzc = null;

    private zzghs() {
    }

    /* synthetic */ zzghs(zzghr zzghr) {
    }

    public final zzghs zza(zzgpp zzgpp) throws GeneralSecurityException {
        this.zzb = zzgpp;
        return this;
    }

    public final zzghs zzb(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzghs zzc(zzgie zzgie) {
        this.zza = zzgie;
        return this;
    }

    public final zzghu zzd() throws GeneralSecurityException {
        zzgpp zzgpp;
        zzgpo zzb2;
        zzgie zzgie = this.zza;
        if (zzgie == null || (zzgpp = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        } else if (zzgie.zzb() != zzgpp.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (zzgie.zze() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (this.zza.zze() || this.zzc == null) {
            if (this.zza.zzd() == zzgic.zzd) {
                zzb2 = zzgpo.zzb(new byte[0]);
            } else if (this.zza.zzd() == zzgic.zzc || this.zza.zzd() == zzgic.zzb) {
                zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
            } else if (this.zza.zzd() == zzgic.zza) {
                zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
            } else {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(this.zza.zzd())));
            }
            return new zzghu(this.zza, this.zzb, zzb2, this.zzc, (zzght) null);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }
}
