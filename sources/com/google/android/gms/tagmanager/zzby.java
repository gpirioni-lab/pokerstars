package com.google.android.gms.tagmanager;

import android.util.Log;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

final class zzby extends zzbt {
    private static final String zza = zza.HASH.toString();
    private static final String zzb = zzb.ARG0.toString();
    private static final String zzc = zzb.ALGORITHM.toString();
    private static final String zzd = zzb.INPUT_FORMAT.toString();

    public zzby() {
        super(zza, zzb);
    }

    public final zzam zza(Map map) {
        String str;
        String str2;
        byte[] bArr;
        zzam zzam = (zzam) map.get(zzb);
        if (zzam == null || zzam == zzfu.zza()) {
            return zzfu.zza();
        }
        String zzm = zzfu.zzm(zzfu.zzk(zzam));
        zzam zzam2 = (zzam) map.get(zzc);
        if (zzam2 == null) {
            str = "MD5";
        } else {
            str = zzfu.zzm(zzfu.zzk(zzam2));
        }
        zzam zzam3 = (zzam) map.get(zzd);
        if (zzam3 == null) {
            str2 = "text";
        } else {
            str2 = zzfu.zzm(zzfu.zzk(zzam3));
        }
        if ("text".equals(str2)) {
            bArr = zzm.getBytes();
        } else if ("base16".equals(str2)) {
            bArr = zzp.zzb(zzm);
        } else {
            Log.e("GoogleTagManager", "Hash: unknown input format: ".concat(String.valueOf(str2)));
            return zzfu.zza();
        }
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            instance.update(bArr);
            return zzfu.zzb(zzp.zza(instance.digest()));
        } catch (NoSuchAlgorithmException unused) {
            Log.e("GoogleTagManager", "Hash: unknown algorithm: ".concat(String.valueOf(str)));
            return zzfu.zza();
        }
    }

    public final boolean zzb() {
        return true;
    }
}
