package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;

final class zzgiu extends zzggv {
    zzgiu(Class cls) {
        super(cls);
    }

    public final /* bridge */ /* synthetic */ Object zza(zzgta zzgta) throws GeneralSecurityException {
        zzgmf zzgmf = (zzgmf) zzgta;
        int zzg = zzgmf.zzg().zzg();
        SecretKeySpec secretKeySpec = new SecretKeySpec(zzgmf.zzh().zzA(), "HMAC");
        int zza = zzgmf.zzg().zza();
        int i10 = zzg - 2;
        if (i10 == 1) {
            return new zzgpk(new zzgpj("HMACSHA1", secretKeySpec), zza);
        }
        if (i10 == 2) {
            return new zzgpk(new zzgpj("HMACSHA384", secretKeySpec), zza);
        }
        if (i10 == 3) {
            return new zzgpk(new zzgpj("HMACSHA256", secretKeySpec), zza);
        }
        if (i10 == 4) {
            return new zzgpk(new zzgpj("HMACSHA512", secretKeySpec), zza);
        }
        if (i10 == 5) {
            return new zzgpk(new zzgpj("HMACSHA224", secretKeySpec), zza);
        }
        throw new GeneralSecurityException("unknown hash");
    }
}
