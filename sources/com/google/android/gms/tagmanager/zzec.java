package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

final class zzec extends zzbt {
    private static final String zza = zza.REGEX_GROUP.toString();
    private static final String zzb = zzb.ARG0.toString();
    private static final String zzc = zzb.ARG1.toString();
    private static final String zzd = zzb.IGNORE_CASE.toString();
    private static final String zze = zzb.GROUP.toString();

    public zzec() {
        super(zza, zzb, zzc);
    }

    public final zzam zza(Map map) {
        int i10;
        zzam zzam = (zzam) map.get(zzb);
        zzam zzam2 = (zzam) map.get(zzc);
        if (zzam == null || zzam == zzfu.zza() || zzam2 == null || zzam2 == zzfu.zza()) {
            return zzfu.zza();
        }
        int i11 = 1;
        if (true != zzfu.zzf(zzfu.zzk((zzam) map.get(zzd))).booleanValue()) {
            i10 = 64;
        } else {
            i10 = 66;
        }
        zzam zzam3 = (zzam) map.get(zze);
        if (zzam3 != null) {
            Long zzj = zzfu.zzj(zzfu.zzk(zzam3));
            if (zzj == zzfu.zzi()) {
                return zzfu.zza();
            }
            i11 = zzj.intValue();
            if (i11 < 0) {
                return zzfu.zza();
            }
        }
        try {
            Matcher matcher = Pattern.compile(zzfu.zzm(zzfu.zzk(zzam2)), i10).matcher(zzfu.zzm(zzfu.zzk(zzam)));
            String str = null;
            if (matcher.find() && matcher.groupCount() >= i11) {
                str = matcher.group(i11);
            }
            if (str == null) {
                return zzfu.zza();
            }
            return zzfu.zzb(str);
        } catch (PatternSyntaxException unused) {
            return zzfu.zza();
        }
    }

    public final boolean zzb() {
        return true;
    }
}
