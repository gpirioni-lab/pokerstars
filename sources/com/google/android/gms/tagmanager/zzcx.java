package com.google.android.gms.tagmanager;

import android.util.Log;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzat;
import com.google.android.gms.internal.gtm.zzb;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

final class zzcx extends zzbt {
    private static final String zza = zza.JOINER.toString();
    private static final String zzb = zzb.ARG0.toString();
    private static final String zzc = zzb.ITEM_SEPARATOR.toString();
    private static final String zzd = zzb.KEY_VALUE_SEPARATOR.toString();
    private static final String zze = zzb.ESCAPE.toString();

    public zzcx() {
        super(zza, zzb);
    }

    private static final void zzc(Set set, String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            set.add(Character.valueOf(str.charAt(i10)));
        }
    }

    private static final String zzd(String str, int i10, Set set) {
        int i11 = i10 - 1;
        if (i11 == 1) {
            try {
                return zzfx.zza(str);
            } catch (UnsupportedEncodingException e10) {
                Log.e("GoogleTagManager", "Joiner: unsupported encoding", e10);
                return str;
            }
        } else if (i11 != 2) {
            return str;
        } else {
            String replace = str.replace("\\", "\\\\");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String ch2 = ((Character) it.next()).toString();
                replace = replace.replace(ch2, "\\".concat(String.valueOf(ch2)));
            }
            return replace;
        }
    }

    public final zzam zza(Map map) {
        String str;
        String str2;
        int i10;
        zzam zzam = (zzam) map.get(zzb);
        if (zzam == null) {
            return zzfu.zza();
        }
        zzam zzam2 = (zzam) map.get(zzc);
        if (zzam2 != null) {
            str = zzfu.zzm(zzfu.zzk(zzam2));
        } else {
            str = "";
        }
        zzam zzam3 = (zzam) map.get(zzd);
        if (zzam3 != null) {
            str2 = zzfu.zzm(zzfu.zzk(zzam3));
        } else {
            str2 = "=";
        }
        zzam zzam4 = (zzam) map.get(zze);
        HashSet hashSet = null;
        boolean z10 = true;
        if (zzam4 != null) {
            String zzm = zzfu.zzm(zzfu.zzk(zzam4));
            if (ImagesContract.URL.equals(zzm)) {
                i10 = 2;
            } else if ("backslash".equals(zzm)) {
                hashSet = new HashSet();
                zzc(hashSet, str);
                zzc(hashSet, str2);
                hashSet.remove('\\');
                i10 = 3;
            } else {
                Log.e("GoogleTagManager", "Joiner: unsupported escape type: ".concat(String.valueOf(zzm)));
                return zzfu.zza();
            }
        } else {
            i10 = 1;
        }
        StringBuilder sb2 = new StringBuilder();
        zzat zzat = zzat.STRING;
        int ordinal = zzam.zzh().ordinal();
        if (ordinal == 1) {
            for (zzam zzam5 : zzam.zzs()) {
                if (!z10) {
                    sb2.append(str);
                }
                sb2.append(zzd(zzfu.zzm(zzfu.zzk(zzam5)), i10, hashSet));
                z10 = false;
            }
        } else if (ordinal != 2) {
            sb2.append(zzd(zzfu.zzm(zzfu.zzk(zzam)), i10, hashSet));
        } else {
            for (int i11 = 0; i11 < zzam.zzc(); i11++) {
                if (i11 > 0) {
                    sb2.append(str);
                }
                String zzm2 = zzfu.zzm(zzfu.zzk(zzam.zzl(i11)));
                String zzm3 = zzfu.zzm(zzfu.zzk(zzam.zzm(i11)));
                sb2.append(zzd(zzm2, i10, hashSet));
                sb2.append(str2);
                sb2.append(zzd(zzm3, i10, hashSet));
            }
        }
        return zzfu.zzb(sb2.toString());
    }

    public final boolean zzb() {
        return true;
    }
}
