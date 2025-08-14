package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

public final class zzgde {
    private zzgdo zza = null;
    private zzgpp zzb = null;
    private Integer zzc = null;

    private zzgde() {
    }

    /* synthetic */ zzgde(zzgdd zzgdd) {
    }

    public final zzgde zza(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzgde zzb(zzgpp zzgpp) {
        this.zzb = zzgpp;
        return this;
    }

    public final zzgde zzc(zzgdo zzgdo) {
        this.zza = zzgdo;
        return this;
    }

    public final zzgdg zzd() throws GeneralSecurityException {
        zzgpp zzgpp;
        zzgpo zzb2;
        zzgdo zzgdo = this.zza;
        if (zzgdo == null || (zzgpp = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        } else if (zzgdo.zza() != zzgpp.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (zzgdo.zzc() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (this.zza.zzc() || this.zzc == null) {
            if (this.zza.zzb() == zzgdm.zzc) {
                zzb2 = zzgpo.zzb(new byte[0]);
            } else if (this.zza.zzb() == zzgdm.zzb) {
                zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
            } else if (this.zza.zzb() == zzgdm.zza) {
                zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
            } else {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(this.zza.zzb())));
            }
            return new zzgdg(this.zza, this.zzb, zzb2, this.zzc, (zzgdf) null);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }
}
