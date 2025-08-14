package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import net.sf.scuba.smartcards.ISO7816;

public final class zznc extends zzjy {
    static String zzb(String str, String str2) throws UnsupportedEncodingException {
        Charset forName = Charset.forName(WebComponentsConstants.UTF_8);
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < str.length()) {
            char charAt = str.charAt(i10);
            if (charAt != '%') {
                sb2.append(charAt);
                i10++;
            } else {
                byte zzc = zzc(str, i10);
                int i11 = i10 + 3;
                if ((zzc & 128) != 0) {
                    int i12 = 0;
                    while (((zzc << i12) & 128) != 0) {
                        i12++;
                    }
                    if (i12 < 2 || i12 > 4) {
                        throw new UnsupportedEncodingException();
                    }
                    byte[] bArr = new byte[i12];
                    bArr[0] = zzc;
                    int i13 = 1;
                    while (i13 < i12) {
                        byte zzc2 = zzc(str, i11);
                        i11 += 3;
                        if ((zzc2 & ISO7816.INS_GET_RESPONSE) == 128) {
                            bArr[i13] = zzc2;
                            i13++;
                        } else {
                            throw new UnsupportedEncodingException();
                        }
                    }
                    CharBuffer decode = forName.decode(ByteBuffer.wrap(bArr));
                    if (decode.length() != 1 || str2.indexOf(decode.charAt(0)) == -1) {
                        sb2.append(decode);
                    } else {
                        sb2.append(str.substring(i10, i11));
                    }
                } else if (str2.indexOf(zzc) == -1) {
                    sb2.append((char) zzc);
                } else {
                    sb2.append(str.substring(i11 - 3, i11));
                }
                i10 = i11;
            }
        }
        return sb2.toString();
    }

    private static byte zzc(String str, int i10) throws UnsupportedEncodingException {
        int i11 = i10 + 3;
        if (i11 > str.length() || str.charAt(i10) != '%') {
            throw new UnsupportedEncodingException();
        }
        String substring = str.substring(i10 + 1, i11);
        if (substring.charAt(0) == '+' || substring.charAt(0) == '-') {
            throw new UnsupportedEncodingException();
        }
        try {
            return (byte) Integer.parseInt(substring, 16);
        } catch (NumberFormatException unused) {
            throw new UnsupportedEncodingException();
        }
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
            return new zzrk(zzb(zzjx.zzd(zzqz), "#;/?:@&=+$,"));
        } catch (UnsupportedEncodingException unused) {
            return zzrd.zze;
        }
    }
}
