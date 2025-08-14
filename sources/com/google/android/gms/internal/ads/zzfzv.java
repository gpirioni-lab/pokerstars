package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.security.GeneralSecurityException;

public final class zzfzv {
    private final zzgmv zza;

    private zzfzv(zzgmv zzgmv) {
        this.zza = zzgmv;
    }

    public static zzfzv zzc(String str, byte[] bArr, int i10) {
        zzgnw zzgnw;
        zzgmu zza2 = zzgmv.zza();
        zza2.zzb(str);
        zza2.zzc(zzgqi.zzv(bArr, 0, bArr.length));
        int i11 = i10 - 1;
        if (i11 == 0) {
            zzgnw = zzgnw.TINK;
        } else if (i11 != 1) {
            zzgnw = zzgnw.RAW;
        } else {
            zzgnw = zzgnw.LEGACY;
        }
        zza2.zza(zzgnw);
        return new zzfzv((zzgmv) zza2.zzal());
    }

    public final zzgah zza() throws GeneralSecurityException {
        try {
            zzgmv zze = zzgmv.zze(zzb().zzax(), zzgrc.zza());
            zzggi zzc = zzggi.zzc();
            zzghd zza2 = zzghd.zza(zze);
            if (!zzc.zzi(zza2)) {
                return new zzgfz(zza2);
            }
            return zzc.zzb(zza2);
        } catch (IOException e10) {
            throw new GeneralSecurityException("Failed to parse proto", e10);
        }
    }

    /* access modifiers changed from: package-private */
    public final zzgmv zzb() {
        try {
            zzgmv zzgmv = this.zza;
            if (zzgmv == null) {
                return ((zzghd) zzggi.zzc().zzd((zzgah) null, zzghd.class)).zzc();
            }
            return zzgmv;
        } catch (GeneralSecurityException e10) {
            throw new zzghp("Parsing parameters failed in getProto(). You probably want to call some Tink register function for null", e10);
        }
    }
}
