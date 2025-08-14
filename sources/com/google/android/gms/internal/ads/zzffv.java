package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public final class zzffv {
    final /* synthetic */ zzffw zza;
    private final Object zzb;
    @Nullable
    private final String zzc;
    private final ListenableFuture zzd;
    private final List zze;
    private final ListenableFuture zzf;

    private zzffv(zzffw zzffw, Object obj, String str, ListenableFuture listenableFuture, List list, ListenableFuture listenableFuture2) {
        this.zza = zzffw;
        this.zzb = obj;
        this.zzc = str;
        this.zzd = listenableFuture;
        this.zze = list;
        this.zzf = listenableFuture2;
    }

    /* synthetic */ zzffv(zzffw zzffw, Object obj, String str, ListenableFuture listenableFuture, List list, ListenableFuture listenableFuture2, zzffu zzffu) {
        this(zzffw, obj, (String) null, listenableFuture, list, listenableFuture2);
    }

    public final zzffj zza() {
        Object obj = this.zzb;
        String str = this.zzc;
        if (str == null) {
            str = this.zza.zzf(obj);
        }
        zzffj zzffj = new zzffj(obj, str, this.zzf);
        this.zza.zzd.zza(zzffj);
        ListenableFuture listenableFuture = this.zzd;
        zzffp zzffp = new zzffp(this, zzffj);
        zzfyo zzfyo = zzcan.zzf;
        listenableFuture.addListener(zzffp, zzfyo);
        zzfye.zzr(zzffj, new zzfft(this, zzffj), zzfyo);
        return zzffj;
    }

    public final zzffv zzb(Object obj) {
        return this.zza.zzb(obj, zza());
    }

    public final zzffv zzc(Class cls, zzfxl zzfxl) {
        zzffw zzffw = this.zza;
        return new zzffv(zzffw, this.zzb, this.zzc, this.zzd, this.zze, zzfye.zzf(this.zzf, cls, zzfxl, zzffw.zzb));
    }

    public final zzffv zzd(ListenableFuture listenableFuture) {
        return zzg(new zzffq(listenableFuture), zzcan.zzf);
    }

    public final zzffv zze(zzffh zzffh) {
        return zzf(new zzffs(zzffh));
    }

    public final zzffv zzf(zzfxl zzfxl) {
        return zzg(zzfxl, this.zza.zzb);
    }

    public final zzffv zzg(zzfxl zzfxl, Executor executor) {
        return new zzffv(this.zza, this.zzb, this.zzc, this.zzd, this.zze, zzfye.zzn(this.zzf, zzfxl, executor));
    }

    public final zzffv zzh(String str) {
        return new zzffv(this.zza, this.zzb, str, this.zzd, this.zze, this.zzf);
    }

    public final zzffv zzi(long j10, TimeUnit timeUnit) {
        zzffw zzffw = this.zza;
        return new zzffv(zzffw, this.zzb, this.zzc, this.zzd, this.zze, zzfye.zzo(this.zzf, j10, timeUnit, zzffw.zzc));
    }
}
