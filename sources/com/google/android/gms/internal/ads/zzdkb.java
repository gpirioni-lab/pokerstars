package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzdkb implements zzcxc {
    private final zzdic zza;
    private final zzdih zzb;
    private final Executor zzc;
    private final Executor zzd;

    public zzdkb(zzdic zzdic, zzdih zzdih, Executor executor, Executor executor2) {
        this.zza = zzdic;
        this.zzb = zzdih;
        this.zzc = executor;
        this.zzd = executor2;
    }

    /* access modifiers changed from: private */
    public final void zzb(zzcfi zzcfi) {
        this.zzc.execute(new zzdjz(zzcfi));
    }

    public final void zzq() {
        if (this.zzb.zzd()) {
            zzdic zzdic = this.zza;
            zzfip zzu = zzdic.zzu();
            if (zzu == null && zzdic.zzw() != null) {
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzeX)).booleanValue()) {
                    zzdic zzdic2 = this.zza;
                    ListenableFuture zzw = zzdic2.zzw();
                    zzcas zzp = zzdic2.zzp();
                    if (zzw != null && zzp != null) {
                        zzfye.zzr(zzfye.zzl(zzw, zzp), new zzdka(this), this.zzd);
                        return;
                    }
                    return;
                }
            }
            if (zzu != null) {
                zzdic zzdic3 = this.zza;
                zzcfi zzr = zzdic3.zzr();
                zzcfi zzs = zzdic3.zzs();
                if (zzr == null) {
                    if (zzs != null) {
                        zzr = zzs;
                    } else {
                        zzr = null;
                    }
                }
                if (zzr != null) {
                    zzb(zzr);
                }
            }
        }
    }
}
