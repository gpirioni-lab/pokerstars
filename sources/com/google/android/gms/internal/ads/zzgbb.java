package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

public final class zzgbb {
    private zzgbm zza = null;
    private zzgpp zzb = null;
    private zzgpp zzc = null;
    private Integer zzd = null;

    private zzgbb() {
    }

    /* synthetic */ zzgbb(zzgba zzgba) {
    }

    public final zzgbb zza(zzgpp zzgpp) {
        this.zzb = zzgpp;
        return this;
    }

    public final zzgbb zzb(zzgpp zzgpp) {
        this.zzc = zzgpp;
        return this;
    }

    public final zzgbb zzc(Integer num) {
        this.zzd = num;
        return this;
    }

    public final zzgbb zzd(zzgbm zzgbm) {
        this.zza = zzgbm;
        return this;
    }

    public final zzgbd zze() throws GeneralSecurityException {
        zzgpo zzb2;
        zzgbm zzgbm = this.zza;
        if (zzgbm != null) {
            zzgpp zzgpp = this.zzb;
            if (zzgpp == null || this.zzc == null) {
                throw new GeneralSecurityException("Cannot build without key material");
            } else if (zzgbm.zza() != zzgpp.zza()) {
                throw new GeneralSecurityException("AES key size mismatch");
            } else if (zzgbm.zzb() != this.zzc.zza()) {
                throw new GeneralSecurityException("HMAC key size mismatch");
            } else if (this.zza.zzg() && this.zzd == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            } else if (this.zza.zzg() || this.zzd == null) {
                if (this.zza.zzf() == zzgbk.zzc) {
                    zzb2 = zzgpo.zzb(new byte[0]);
                } else if (this.zza.zzf() == zzgbk.zzb) {
                    zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzd.intValue()).array());
                } else if (this.zza.zzf() == zzgbk.zza) {
                    zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzd.intValue()).array());
                } else {
                    throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(this.zza.zzf())));
                }
                return new zzgbd(this.zza, this.zzb, this.zzc, zzb2, this.zzd, (zzgbc) null);
            } else {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
        } else {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
    }
}
