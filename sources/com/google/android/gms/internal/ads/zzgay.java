package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Level;

final class zzgay implements zzfzi {
    private final zzgao zza;
    private final zzgju zzb;
    private final zzgju zzc;

    /* synthetic */ zzgay(zzgao zzgao, zzgax zzgax) {
        zzgju zzgju;
        this.zza = zzgao;
        if (zzgao.zzf()) {
            zzgjv zzb2 = zzggf.zza().zzb();
            zzgka zza2 = zzggc.zza(zzgao);
            this.zzb = zzb2.zza(zza2, "aead", "encrypt");
            zzgju = zzb2.zza(zza2, "aead", "decrypt");
        } else {
            zzgju = zzggc.zza;
            this.zzb = zzgju;
        }
        this.zzc = zzgju;
    }

    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length > 5) {
            byte[] copyOf = Arrays.copyOf(bArr, 5);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, length);
            for (zzgak zzgak : this.zza.zze(copyOf)) {
                try {
                    byte[] zza2 = ((zzfzi) zzgak.zze()).zza(copyOfRange, bArr2);
                    zzgak.zza();
                    int length2 = copyOfRange.length;
                    return zza2;
                } catch (GeneralSecurityException e10) {
                    zzgaz.zza.logp(Level.INFO, "com.google.crypto.tink.aead.AeadWrapper$WrappedAead", "decrypt", "ciphertext prefix matches a key, but cannot decrypt: ".concat(e10.toString()));
                }
            }
        }
        for (zzgak zzgak2 : this.zza.zze(zzfzn.zza)) {
            try {
                byte[] zza3 = ((zzfzi) zzgak2.zze()).zza(bArr, bArr2);
                zzgak2.zza();
                return zza3;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
