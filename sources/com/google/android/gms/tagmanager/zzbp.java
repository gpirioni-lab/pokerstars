package com.google.android.gms.tagmanager;

import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;

final class zzbp extends zzbt {
    private static final String zza = zza.ENCODE.toString();
    private static final String zzb = zzb.ARG0.toString();
    private static final String zzc = zzb.NO_PADDING.toString();
    private static final String zzd = zzb.INPUT_FORMAT.toString();
    private static final String zze = zzb.OUTPUT_FORMAT.toString();

    public zzbp() {
        super(zza, zzb);
    }

    public final zzam zza(Map map) {
        String str;
        String str2;
        byte[] bArr;
        String str3;
        zzam zzam = (zzam) map.get(zzb);
        if (zzam == null || zzam == zzfu.zza()) {
            return zzfu.zza();
        }
        String zzm = zzfu.zzm(zzfu.zzk(zzam));
        zzam zzam2 = (zzam) map.get(zzd);
        if (zzam2 == null) {
            str = "text";
        } else {
            str = zzfu.zzm(zzfu.zzk(zzam2));
        }
        zzam zzam3 = (zzam) map.get(zze);
        if (zzam3 == null) {
            str2 = "base16";
        } else {
            str2 = zzfu.zzm(zzfu.zzk(zzam3));
        }
        zzam zzam4 = (zzam) map.get(zzc);
        int i10 = 2;
        if (zzam4 != null && zzfu.zzf(zzfu.zzk(zzam4)).booleanValue()) {
            i10 = 3;
        }
        try {
            if ("text".equals(str)) {
                bArr = zzm.getBytes();
            } else if ("base16".equals(str)) {
                bArr = zzp.zzb(zzm);
            } else if ("base64".equals(str)) {
                bArr = Base64.decode(zzm, i10);
            } else if ("base64url".equals(str)) {
                bArr = Base64.decode(zzm, i10 | 8);
            } else {
                Log.e("GoogleTagManager", "Encode: unknown input format: " + str);
                return zzfu.zza();
            }
            if ("base16".equals(str2)) {
                str3 = zzp.zza(bArr);
            } else if ("base64".equals(str2)) {
                str3 = Base64.encodeToString(bArr, i10);
            } else if ("base64url".equals(str2)) {
                str3 = Base64.encodeToString(bArr, i10 | 8);
            } else {
                Log.e("GoogleTagManager", "Encode: unknown output format: ".concat(String.valueOf(str2)));
                return zzfu.zza();
            }
            return zzfu.zzb(str3);
        } catch (IllegalArgumentException unused) {
            Log.e("GoogleTagManager", "Encode: invalid input:");
            return zzfu.zza();
        }
    }

    public final boolean zzb() {
        return true;
    }
}
