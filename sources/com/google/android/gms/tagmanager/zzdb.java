package com.google.android.gms.tagmanager;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import java.util.Locale;
import java.util.Map;

@VisibleForTesting
@ShowFirstParty
public final class zzdb extends zzbt {
    private static final String zza = zza.LANGUAGE.toString();

    public zzdb() {
        super(zza, new String[0]);
    }

    public final zzam zza(Map map) {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            return zzfu.zza();
        }
        String language = locale.getLanguage();
        if (language == null) {
            return zzfu.zza();
        }
        return zzfu.zzb(language.toLowerCase());
    }

    public final boolean zzb() {
        return false;
    }
}
