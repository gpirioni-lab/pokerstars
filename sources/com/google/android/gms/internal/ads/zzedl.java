package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.topics.b;
import com.google.android.gms.ads.MobileAds;
import com.google.common.util.concurrent.ListenableFuture;
import w2.a;

public final class zzedl {
    private final Context zza;

    zzedl(Context context) {
        this.zza = context;
    }

    public final ListenableFuture zza(boolean z10) {
        b a10 = new b.a().b(MobileAds.ERROR_DOMAIN).c(z10).a();
        a a11 = a.a(this.zza);
        if (a11 != null) {
            return a11.b(a10);
        }
        return zzfye.zzg(new IllegalStateException());
    }
}
