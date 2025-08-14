package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public final class zzpb extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        int i10;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length != 2) {
            if (length == 3) {
                length = 3;
            } else {
                z10 = false;
                Preconditions.checkArgument(z10);
                String zzd = zzjx.zzd(zzqzArr[0]);
                String zzd2 = zzjx.zzd(zzqzArr[1]);
                i10 = 64;
                if (length >= 3 && mpsrvConstants.PYRC2LTrue.equalsIgnoreCase(zzjx.zzd(zzqzArr[2]))) {
                    i10 = 66;
                }
                return new zzra(Boolean.valueOf(Pattern.compile(zzd2, i10).matcher(zzd).find()));
            }
        }
        z10 = true;
        Preconditions.checkArgument(z10);
        String zzd3 = zzjx.zzd(zzqzArr[0]);
        String zzd22 = zzjx.zzd(zzqzArr[1]);
        i10 = 64;
        i10 = 66;
        try {
            return new zzra(Boolean.valueOf(Pattern.compile(zzd22, i10).matcher(zzd3).find()));
        } catch (PatternSyntaxException unused) {
            return new zzra(Boolean.FALSE);
        }
    }
}
