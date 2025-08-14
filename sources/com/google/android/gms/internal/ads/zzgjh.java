package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Level;

final class zzgjh implements zzgag {
    private final zzgao zza;
    private final zzgju zzb;
    private final zzgju zzc;

    /* synthetic */ zzgjh(zzgao zzgao, zzgjg zzgjg) {
        zzgju zzgju;
        this.zza = zzgao;
        if (zzgao.zzf()) {
            zzgjv zzb2 = zzggf.zza().zzb();
            zzgka zza2 = zzggc.zza(zzgao);
            this.zzb = zzb2.zza(zza2, "mac", "compute");
            zzgju = zzb2.zza(zza2, "mac", "verify");
        } else {
            zzgju = zzggc.zza;
            this.zzb = zzgju;
        }
        this.zzc = zzgju;
    }

    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3;
        int length = bArr.length;
        if (length > 5) {
            byte[] copyOf = Arrays.copyOf(bArr, 5);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, length);
            for (zzgak zzgak : this.zza.zze(copyOf)) {
                if (zzgak.zzc().equals(zzgnw.LEGACY)) {
                    bArr3 = zzgom.zzb(bArr2, zzgji.zzb);
                } else {
                    bArr3 = bArr2;
                }
                try {
                    ((zzgag) zzgak.zze()).zza(copyOfRange, bArr3);
                    zzgak.zza();
                    return;
                } catch (GeneralSecurityException e10) {
                    zzgji.zza.logp(Level.INFO, "com.google.crypto.tink.mac.MacWrapper$WrappedMac", "verifyMac", "tag prefix matches a key, but cannot verify: ".concat(e10.toString()));
                }
            }
            for (zzgak zzgak2 : this.zza.zze(zzfzn.zza)) {
                try {
                    ((zzgag) zzgak2.zze()).zza(bArr, bArr2);
                    zzgak2.zza();
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("invalid MAC");
        }
        throw new GeneralSecurityException("tag too short");
    }
}
