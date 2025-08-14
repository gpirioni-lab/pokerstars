package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

public final class zzgpk implements zzgag {
    private static final byte[] zza = {0};
    private final zzgkb zzb;
    private final int zzc;
    private final byte[] zzd;
    private final byte[] zze;

    private zzgpk(zzghu zzghu) throws GeneralSecurityException {
        this.zzb = new zzgph(zzghu.zzd().zzc(zzfzo.zza()));
        this.zzc = zzghu.zza().zza();
        this.zzd = zzghu.zzc().zzc();
        if (zzghu.zza().zzd().equals(zzgic.zzc)) {
            this.zze = Arrays.copyOf(zza, 1);
        } else {
            this.zze = new byte[0];
        }
    }

    public static zzgag zzb(zzghu zzghu) throws GeneralSecurityException {
        return new zzgpk(zzghu);
    }

    public static zzgag zzc(zzgir zzgir) throws GeneralSecurityException {
        return new zzgpk(zzgir);
    }

    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3;
        byte[] bArr4 = this.zze;
        if (bArr4.length > 0) {
            bArr3 = zzgom.zzb(this.zzd, this.zzb.zza(zzgom.zzb(bArr2, bArr4), this.zzc));
        } else {
            bArr3 = zzgom.zzb(this.zzd, this.zzb.zza(bArr2, this.zzc));
        }
        if (!MessageDigest.isEqual(bArr3, bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    private zzgpk(zzgir zzgir) throws GeneralSecurityException {
        String valueOf = String.valueOf(zzgir.zzd().zze());
        this.zzb = new zzgpj("HMAC".concat(valueOf), new SecretKeySpec(zzgir.zze().zzc(zzfzo.zza()), "HMAC"));
        this.zzc = zzgir.zzd().zza();
        this.zzd = zzgir.zzc().zzc();
        if (zzgir.zzd().zzf().equals(zzgja.zzc)) {
            this.zze = Arrays.copyOf(zza, 1);
        } else {
            this.zze = new byte[0];
        }
    }

    public zzgpk(zzgkb zzgkb, int i10) throws GeneralSecurityException {
        this.zzb = zzgkb;
        this.zzc = i10;
        this.zzd = new byte[0];
        this.zze = new byte[0];
        if (i10 >= 10) {
            zzgkb.zza(new byte[0], i10);
            return;
        }
        throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
    }
}
