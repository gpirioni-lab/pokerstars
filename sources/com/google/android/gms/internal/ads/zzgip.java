package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

public final class zzgip {
    private zzgjc zza = null;
    private zzgpp zzb = null;
    private Integer zzc = null;

    private zzgip() {
    }

    /* synthetic */ zzgip(zzgio zzgio) {
    }

    public final zzgip zza(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzgip zzb(zzgpp zzgpp) {
        this.zzb = zzgpp;
        return this;
    }

    public final zzgip zzc(zzgjc zzgjc) {
        this.zza = zzgjc;
        return this;
    }

    public final zzgir zzd() throws GeneralSecurityException {
        zzgpp zzgpp;
        zzgpo zzb2;
        zzgjc zzgjc = this.zza;
        if (zzgjc == null || (zzgpp = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        } else if (zzgjc.zzb() != zzgpp.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (zzgjc.zzg() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (this.zza.zzg() || this.zzc == null) {
            if (this.zza.zzf() == zzgja.zzd) {
                zzb2 = zzgpo.zzb(new byte[0]);
            } else if (this.zza.zzf() == zzgja.zzc || this.zza.zzf() == zzgja.zzb) {
                zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
            } else if (this.zza.zzf() == zzgja.zza) {
                zzb2 = zzgpo.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
            } else {
                throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(this.zza.zzf())));
            }
            return new zzgir(this.zza, this.zzb, zzb2, this.zzc, (zzgiq) null);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }
}
