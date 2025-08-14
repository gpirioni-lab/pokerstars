package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzaxe;
import com.google.android.gms.internal.ads.zzcaa;
import com.google.android.gms.internal.ads.zzcfi;
import com.google.android.gms.internal.ads.zzcfp;
import com.google.android.gms.internal.ads.zzcgm;
import com.google.android.gms.internal.ads.zzecs;
import java.io.InputStream;
import java.util.Map;

@TargetApi(21)
public class zzt extends zzaa {
    public zzt() {
        super((zzz) null);
    }

    public final int zza() {
        return 16974374;
    }

    @Nullable
    public final CookieManager zzb(Context context) {
        com.google.android.gms.ads.internal.zzt.zzp();
        if (zzs.zzC()) {
            return null;
        }
        try {
            return CookieManager.getInstance();
        } catch (Throwable th2) {
            zzcaa.zzh("Failed to obtain CookieManager.", th2);
            com.google.android.gms.ads.internal.zzt.zzo().zzt(th2, "ApiLevelUtil.getCookieManager");
            return null;
        }
    }

    public final WebResourceResponse zzc(String str, String str2, int i10, String str3, Map map, InputStream inputStream) {
        return new WebResourceResponse(str, str2, i10, str3, map, inputStream);
    }

    public final zzcfp zzd(zzcfi zzcfi, zzaxe zzaxe, boolean z10, @Nullable zzecs zzecs) {
        return new zzcgm(zzcfi, zzaxe, z10, zzecs);
    }
}
