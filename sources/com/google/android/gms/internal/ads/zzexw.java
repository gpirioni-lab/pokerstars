package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzexw implements zzeyv {
    private zzcvp zza;
    private final Executor zzb = zzfyu.zzb();

    public final zzcvp zza() {
        return this.zza;
    }

    public final ListenableFuture zzb(zzeyw zzeyw, zzeyu zzeyu, @Nullable zzcvp zzcvp) {
        zzcvo zza2 = zzeyu.zza(zzeyw.zzb);
        zza2.zzb(new zzeyz(true));
        zzcvp zzcvp2 = (zzcvp) zza2.zzh();
        this.zza = zzcvp2;
        zzctl zzb2 = zzcvp2.zzb();
        zzfdw zzfdw = new zzfdw();
        return zzfye.zzm(zzfye.zzn(zzfxv.zzu(zzb2.zzj()), new zzexu(this, zzfdw, zzb2), this.zzb), new zzexv(zzfdw), this.zzb);
    }

    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzeyw zzeyw, zzeyu zzeyu, @Nullable Object obj) {
        return zzb(zzeyw, zzeyu, (zzcvp) null);
    }

    public final /* synthetic */ Object zzd() {
        return this.zza;
    }
}
