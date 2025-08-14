package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzeyl implements zzeyv {
    private final zzeyv zza;
    @Nullable
    private zzcvp zzb;

    public zzeyl(zzeyv zzeyv) {
        this.zza = zzeyv;
    }

    /* renamed from: zza */
    public final synchronized zzcvp zzd() {
        return this.zzb;
    }

    public final synchronized ListenableFuture zzb(zzeyw zzeyw, zzeyu zzeyu, @Nullable zzcvp zzcvp) {
        this.zzb = zzcvp;
        if (zzeyw.zza != null) {
            zzctl zzb2 = zzcvp.zzb();
            return zzb2.zzi(zzb2.zzk(zzfye.zzh(zzeyw.zza)));
        }
        return ((zzeyk) this.zza).zzb(zzeyw, zzeyu, zzcvp);
    }

    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzeyw zzeyw, zzeyu zzeyu, @Nullable Object obj) {
        return zzb(zzeyw, zzeyu, (zzcvp) null);
    }
}
