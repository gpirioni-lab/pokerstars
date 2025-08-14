package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.Preconditions;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class zzoh extends zzjy {
    private static final void zzb(Set set, String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            set.add(Character.valueOf(str.charAt(i10)));
        }
    }

    private static final String zzc(String str, int i10, Set set) {
        if (i10 == 1) {
            try {
                return URLEncoder.encode(str, WebComponentsConstants.UTF_8).replaceAll("\\+", "%20");
            } catch (UnsupportedEncodingException unused) {
                return str;
            }
        } else if (i10 != 2) {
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

    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        zzrd zzrd;
        String str;
        zzrd zzrd2;
        zzrd zzrd3;
        boolean z11 = true;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        zzrg zzrg = zzqzArr[0];
        if (length > 1) {
            zzrd = zzqzArr[1];
        } else {
            zzrd = zzrd.zze;
        }
        int i10 = 2;
        if (length <= 2 || (zzrd3 = zzqzArr[2]) == zzrd.zze) {
            str = "";
        } else {
            str = zzjx.zzd(zzrd3);
        }
        String str2 = "=";
        if (length > 3 && (zzrd2 = zzqzArr[3]) != zzrd.zze) {
            str2 = zzjx.zzd(zzrd2);
        }
        HashSet hashSet = null;
        if (zzrd != zzrd.zze) {
            Preconditions.checkArgument(zzrd instanceof zzrk);
            if (ImagesContract.URL.equals(zzrd.zzc())) {
                i10 = 1;
            } else if (!"backslash".equals(zzrd.zzc())) {
                return new zzrk("");
            } else {
                hashSet = new HashSet();
                zzb(hashSet, str);
                zzb(hashSet, str2);
                hashSet.remove('\\');
            }
        } else {
            i10 = 0;
        }
        StringBuilder sb2 = new StringBuilder();
        if (zzrg instanceof zzrg) {
            for (zzqz zzqz : zzrg.zzk()) {
                if (!z11) {
                    sb2.append(str);
                }
                sb2.append(zzc(zzjx.zzd(zzqz), i10, hashSet));
                z11 = false;
            }
        } else if (zzrg instanceof zzrh) {
            Map zzi = ((zzrh) zzrg).zzi();
            for (String str3 : zzi.keySet()) {
                if (!z11) {
                    sb2.append(str);
                }
                String zzd = zzjx.zzd((zzqz) zzi.get(str3));
                sb2.append(zzc(str3, i10, hashSet));
                sb2.append(str2);
                sb2.append(zzc(zzd, i10, hashSet));
                z11 = false;
            }
        } else {
            sb2.append(zzc(zzjx.zzd(zzrg), i10, hashSet));
        }
        return new zzrk(sb2.toString());
    }
}
