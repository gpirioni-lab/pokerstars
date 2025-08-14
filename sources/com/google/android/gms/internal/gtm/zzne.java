package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

public final class zzne extends zzjy {
    static String zzb(String str, String str2) throws UnsupportedEncodingException {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        Charset forName = Charset.forName(WebComponentsConstants.UTF_8);
        int i11 = 0;
        while (i11 < str.length()) {
            char charAt = str.charAt(i11);
            if (str2.indexOf(charAt) != -1) {
                sb2.append(charAt);
                i11++;
            } else {
                if (Character.isHighSurrogate(charAt)) {
                    int i12 = i11 + 1;
                    if (i12 >= str.length()) {
                        throw new UnsupportedEncodingException();
                    } else if (Character.isLowSurrogate(str.charAt(i12))) {
                        i10 = 2;
                    } else {
                        throw new UnsupportedEncodingException();
                    }
                } else {
                    i10 = 1;
                }
                int i13 = i10 + i11;
                byte[] bytes = str.substring(i11, i13).getBytes(forName);
                for (int i14 = 0; i14 < bytes.length; i14++) {
                    sb2.append("%");
                    sb2.append(Character.toUpperCase(Character.forDigit((bytes[i14] >> 4) & 15, 16)));
                    sb2.append(Character.toUpperCase(Character.forDigit(bytes[i14] & 15, 16)));
                }
                i11 = i13;
            }
        }
        return sb2.toString().replaceAll(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, "%20");
    }

    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        zzqz zzqz;
        Preconditions.checkArgument(true);
        if (zzqzArr.length > 0) {
            zzqz = (zzqz) Preconditions.checkNotNull(zzqzArr[0]);
        } else {
            zzqz = zzrd.zze;
        }
        try {
            return new zzrk(zzb(zzjx.zzd(zzqz), "#;/?:@&=+$,abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_.!~*'()0123456789"));
        } catch (UnsupportedEncodingException unused) {
            return zzrd.zze;
        }
    }
}
