package com.google.android.gms.internal.gtm;

import android.util.Base64;
import com.google.android.gms.common.internal.Preconditions;

public final class zzob extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        String str;
        String str2;
        byte[] bArr;
        String str3;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        String zzd = zzjx.zzd(zzqzArr[0]);
        if (length > 1) {
            str = zzjx.zzd(zzqzArr[1]);
        } else {
            str = "text";
        }
        int i10 = 2;
        if (length > 2) {
            str2 = zzjx.zzd(zzqzArr[2]);
        } else {
            str2 = "base16";
        }
        if (length > 3 && zzjx.zzg(zzqzArr[3])) {
            i10 = 3;
        }
        try {
            if ("text".equals(str)) {
                bArr = zzd.getBytes();
            } else if ("base16".equals(str)) {
                bArr = zzgh.zzb(zzd);
            } else if ("base64".equals(str)) {
                bArr = Base64.decode(zzd, i10);
            } else if ("base64url".equals(str)) {
                bArr = Base64.decode(zzd, i10 | 8);
            } else {
                throw new UnsupportedOperationException("Encode: unknown input format: " + str);
            }
            if ("base16".equals(str2)) {
                str3 = zzgh.zza(bArr);
            } else if ("base64".equals(str2)) {
                str3 = Base64.encodeToString(bArr, i10);
            } else if ("base64url".equals(str2)) {
                str3 = Base64.encodeToString(bArr, i10 | 8);
            } else {
                throw new RuntimeException("Encode: unknown output format: ".concat(String.valueOf(str2)));
            }
            return new zzrk(str3);
        } catch (IllegalArgumentException unused) {
            throw new RuntimeException("Encode: invalid input:".concat(String.valueOf(str)));
        }
    }
}
