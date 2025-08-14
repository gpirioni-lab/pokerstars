package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public final class zzop extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        zzrd zzrd;
        zzrd zzrd2;
        int i10 = 1;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length >= 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        zzrd zzrd3 = zzqzArr[0];
        zzrd zzrd4 = zzrd.zze;
        if (zzrd3 == zzrd4 || zzqzArr[1] == zzrd4) {
            return zzrd4;
        }
        String zzd = zzjx.zzd(zzrd3);
        String zzd2 = zzjx.zzd(zzqzArr[1]);
        int i11 = 64;
        if (length > 2 && (zzrd2 = zzqzArr[2]) != zzrd4 && zzjx.zzg(zzrd2)) {
            i11 = 66;
        }
        if (length > 3 && (zzrd = zzqzArr[3]) != zzrd4) {
            if (!(zzrd instanceof zzrb)) {
                return zzrd4;
            }
            double zza = zzjx.zza(zzrd);
            if (Double.isInfinite(zza) || zza < 0.0d) {
                return zzrd4;
            }
            i10 = (int) zza;
        }
        try {
            Matcher matcher = Pattern.compile(zzd2, i11).matcher(zzd);
            String str = null;
            if (matcher.find() && matcher.groupCount() >= i10) {
                str = matcher.group(i10);
            }
            if (str == null) {
                return zzrd4;
            }
            return new zzrk(str);
        } catch (PatternSyntaxException unused) {
            return zzrd.zze;
        }
    }
}
