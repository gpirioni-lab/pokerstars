package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class zzof extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        String str;
        byte[] bArr;
        zzrd zzrd;
        zzrd zzrd2;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        zzrd zzrd3 = zzqzArr[0];
        zzrd zzrd4 = zzrd.zze;
        if (zzrd3 == zzrd4) {
            return zzrd4;
        }
        String zzd = zzjx.zzd(zzrd3);
        String str2 = "MD5";
        if (length > 1 && (zzrd2 = zzqzArr[1]) != zzrd4) {
            str2 = zzjx.zzd(zzrd2);
        }
        if (length <= 2 || (zzrd = zzqzArr[2]) == zzrd4) {
            str = "text";
        } else {
            str = zzjx.zzd(zzrd);
        }
        if ("text".equals(str)) {
            bArr = zzd.getBytes();
        } else if ("base16".equals(str)) {
            bArr = zzgh.zzb(zzd);
        } else {
            throw new RuntimeException("Hash: Unknown input format: ".concat(String.valueOf(str)));
        }
        try {
            MessageDigest instance = MessageDigest.getInstance(str2);
            instance.update(bArr);
            return new zzrk(zzgh.zza(instance.digest()));
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException("Hash: Unknown algorithm: ".concat(String.valueOf(str2)), e10);
        }
    }
}
