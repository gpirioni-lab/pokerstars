package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzeyk implements zzeyv {
    @Nullable
    private zzcvp zza;

    /* renamed from: zza */
    public final synchronized zzcvp zzd() {
        return this.zza;
    }

    public final synchronized ListenableFuture zzb(zzeyw zzeyw, zzeyu zzeyu, @Nullable zzcvp zzcvp) {
        zzctl zzb;
        if (zzcvp != null) {
            this.zza = zzcvp;
        } else {
            this.zza = (zzcvp) zzeyu.zza(zzeyw.zzb).zzh();
        }
        zzb = this.zza.zzb();
        return zzb.zzi(zzb.zzj());
    }

    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzeyw zzeyw, zzeyu zzeyu, @Nullable Object obj) {
        return zzb(zzeyw, zzeyu, (zzcvp) null);
    }
}
