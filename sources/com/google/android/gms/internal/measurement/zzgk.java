package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import androidx.collection.a;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public final class zzgk {
    private static final a<String, Uri> zza = new a<>();

    public static synchronized Uri zza(String str) {
        Uri uri;
        synchronized (zzgk.class) {
            a<String, Uri> aVar = zza;
            uri = aVar.get(str);
            if (uri == null) {
                String encode = Uri.encode(str);
                uri = Uri.parse("content://com.google.android.gms.phenotype/" + encode);
                aVar.put(str, uri);
            }
        }
        return uri;
    }

    public static String zza(Context context, String str) {
        if (!str.contains(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX)) {
            String packageName = context.getPackageName();
            return str + StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + "" + packageName;
        }
        throw new IllegalArgumentException("The passed in package cannot already have a subpackage: " + str);
    }
}
