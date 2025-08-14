package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

public final class zzfik {
    private final Context zza;
    private final Executor zzb;
    private final zzcaf zzc;
    private final zzfhu zzd;

    zzfik(Context context, Executor executor, zzcaf zzcaf, zzfhu zzfhu) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcaf;
        this.zzd = zzfhu;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zza(String str) {
        this.zzc.zza(str);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(String str, zzfhr zzfhr) {
        zzfhg zza2 = zzfhf.zza(this.zza, 14);
        zza2.zzh();
        zza2.zzf(this.zzc.zza(str));
        if (zzfhr == null) {
            this.zzd.zzb(zza2.zzl());
            return;
        }
        zzfhr.zza(zza2);
        zzfhr.zzg();
    }

    public final void zzc(String str, @Nullable zzfhr zzfhr) {
        if (!zzfhu.zza() || !((Boolean) zzbdd.zzd.zze()).booleanValue()) {
            this.zzb.execute(new zzfii(this, str));
        } else {
            this.zzb.execute(new zzfij(this, str, zzfhr));
        }
    }

    public final void zzd(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzc((String) it.next(), (zzfhr) null);
        }
    }
}
