package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzetk implements zzesj {
    private final Executor zza;
    private final String zzb;
    @Nullable
    private final PackageInfo zzc;
    private final zzbza zzd;

    public zzetk(zzbza zzbza, Executor executor, String str, @Nullable PackageInfo packageInfo, int i10) {
        this.zzd = zzbza;
        this.zza = executor;
        this.zzb = str;
        this.zzc = packageInfo;
    }

    public final int zza() {
        return 41;
    }

    public final ListenableFuture zzb() {
        return zzfye.zzf(zzfye.zzm(zzfye.zzh(this.zzb), zzeti.zza, this.zza), Throwable.class, new zzetj(this), this.zza);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(Throwable th2) throws Exception {
        return zzfye.zzh(new zzetl(this.zzb));
    }
}
