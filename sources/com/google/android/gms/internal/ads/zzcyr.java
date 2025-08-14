package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzs;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public final class zzcyr extends zzdbs implements zzcxc, zzcyh {
    private final zzfbe zzb;
    private final AtomicBoolean zzc = new AtomicBoolean();

    public zzcyr(Set set, zzfbe zzfbe) {
        super(set);
        this.zzb = zzfbe;
    }

    private final void zzb() {
        zzs zzs;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzhw)).booleanValue() && this.zzc.compareAndSet(false, true) && (zzs = this.zzb.zzaf) != null && zzs.zza == 3) {
            zzt(new zzcyq(this));
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zza(zzcyt zzcyt) throws Exception {
        zzcyt.zzh(this.zzb.zzaf);
    }

    public final void zzg() {
        if (this.zzb.zzb == 1) {
            zzb();
        }
    }

    public final void zzq() {
        int i10 = this.zzb.zzb;
        if (i10 == 2 || i10 == 5 || i10 == 4 || i10 == 6 || i10 == 7) {
            zzb();
        }
    }
}
