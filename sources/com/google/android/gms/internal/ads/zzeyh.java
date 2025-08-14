package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzeyh implements zzeyv {
    private final zzfdn zza;
    private final Executor zzb;
    private final zzfya zzc = new zzeyf(this);

    public zzeyh(zzfdn zzfdn, Executor executor) {
        this.zza = zzfdn;
        this.zzb = executor;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zza(zzcvp zzcvp, zzeyq zzeyq) throws Exception {
        zzfdx zzfdx = zzeyq.zzb;
        zzbun zzbun = zzeyq.zza;
        zzfdw zzb2 = this.zza.zzb(zzfdx);
        if (!(zzb2 == null || zzbun == null)) {
            zzfye.zzr(zzcvp.zzb().zzh(zzbun), this.zzc, this.zzb);
        }
        return zzfye.zzh(new zzeyg(zzfdx, zzbun, zzb2));
    }

    public final ListenableFuture zzb(zzeyw zzeyw, zzeyu zzeyu, zzcvp zzcvp) {
        return zzfye.zze(zzfye.zzn(zzfxv.zzu(new zzeyr(this.zza, zzcvp, this.zzb).zzc()), new zzeyd(this, zzcvp), this.zzb), Exception.class, new zzeye(this), this.zzb);
    }

    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzeyw zzeyw, zzeyu zzeyu, Object obj) {
        return zzb(zzeyw, zzeyu, (zzcvp) null);
    }

    public final /* bridge */ /* synthetic */ Object zzd() {
        return null;
    }
}
