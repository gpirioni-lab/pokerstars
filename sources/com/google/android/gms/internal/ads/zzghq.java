package com.google.android.gms.internal.ads;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.nio.charset.Charset;

public final class zzghq {
    public static final Charset zza = Charset.forName(WebComponentsConstants.UTF_8);

    public static final zzgpo zza(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt < '!' || charAt > '~') {
                throw new zzghp("Not a printable ASCII character: " + charAt);
            }
            bArr[i10] = (byte) charAt;
        }
        return zzgpo.zzb(bArr);
    }
}
