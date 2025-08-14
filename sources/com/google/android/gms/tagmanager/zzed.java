package com.google.android.gms.tagmanager;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

@VisibleForTesting
final class zzed extends zzfk {
    private static final String zza = zza.REGEX.toString();
    private static final String zzb = zzb.IGNORE_CASE.toString();

    public zzed() {
        super(zza);
    }

    /* access modifiers changed from: protected */
    public final boolean zzc(String str, String str2, Map map) {
        int i10;
        if (true != zzfu.zzf(zzfu.zzk((zzam) map.get(zzb))).booleanValue()) {
            i10 = 64;
        } else {
            i10 = 66;
        }
        try {
            return Pattern.compile(str2, i10).matcher(str).find();
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }
}
