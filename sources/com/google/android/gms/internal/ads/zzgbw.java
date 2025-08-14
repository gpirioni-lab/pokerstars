package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

public final class zzgbw {
    private zzgcg zza = null;
    private zzgpp zzb = null;
    private Integer zzc = null;

    private zzgbw() {
    }

    /* synthetic */ zzgbw(zzgbv zzgbv) {
    }

    public final zzgbw zza(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzgbw zzb(zzgpp zzgpp) {
        this.zzb = zzgpp;
        return this;
    }

    public final zzgbw zzc(zzgcg zzgcg) {
        this.zza = zzgcg;
        return this;
    }

    public final zzgby zzd() throws GeneralSecurityException {
        zzgpp zzgpp;
        zzgpo zzb2;
        zzgcg zzgcg = this.zza;
        if (zzgcg == null || (zzgpp = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        } else if (zzgcg.zzb() != zzgpp.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (zzgcg.zzd() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (this.zza.zzd() || this.zzc == null) {
            if (this.zza.zzc() == zzgce.zzc) {
                zzb2 = zzgpo.zzb(new byte[0]);
            } else if (this.zza.zzc() == zzgce.zzb) {
                zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
            } else if (this.zza.zzc() == zzgce.zza) {
                zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
            } else {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(this.zza.zzc())));
            }
            return new zzgby(this.zza, this.zzb, zzb2, this.zzc, (zzgbx) null);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }
}
