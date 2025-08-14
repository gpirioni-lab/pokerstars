package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import v2.a;

public final class zzedj {
    @Nullable
    private a zza;
    private final Context zzb;

    zzedj(Context context) {
        this.zzb = context;
    }

    public final ListenableFuture zza() {
        a a10 = a.a(this.zzb);
        this.zza = a10;
        if (a10 == null) {
            return zzfye.zzg(new IllegalStateException("MeasurementManagerFutures is null"));
        }
        return a10.b();
    }

    public final ListenableFuture zzb(Uri uri, InputEvent inputEvent) {
        a aVar = this.zza;
        aVar.getClass();
        return aVar.c(uri, inputEvent);
    }
}
