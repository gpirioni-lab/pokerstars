package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.MimeTypes;

public final /* synthetic */ class zzgz implements zzfrj {
    public static final /* synthetic */ zzgz zza = new zzgz();

    private /* synthetic */ zzgz() {
    }

    public final boolean zza(Object obj) {
        String str = (String) obj;
        if (str == null) {
            return false;
        }
        String zza2 = zzfqo.zza(str);
        if (TextUtils.isEmpty(zza2)) {
            return false;
        }
        if ((!zza2.contains("text") || zza2.contains(MimeTypes.TEXT_VTT)) && !zza2.contains("html") && !zza2.contains("xml")) {
            return true;
        }
        return false;
    }
}
