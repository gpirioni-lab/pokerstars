package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzba;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public final class zzddq extends zzdbs implements zzauf {
    private final Map zzb = new WeakHashMap(1);
    private final Context zzc;
    private final zzfbe zzd;

    public zzddq(Context context, Set set, zzfbe zzfbe) {
        super(set);
        this.zzc = context;
        this.zzd = zzfbe;
    }

    public final synchronized void zza(View view) {
        zzaug zzaug = (zzaug) this.zzb.get(view);
        if (zzaug == null) {
            zzaug = new zzaug(this.zzc, view);
            zzaug.zzc(this);
            this.zzb.put(view, zzaug);
        }
        if (this.zzd.zzY) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzbl)).booleanValue()) {
                zzaug.zzg(((Long) zzba.zzc().zzb(zzbbr.zzbk)).longValue());
                return;
            }
        }
        zzaug.zzf();
    }

    public final synchronized void zzb(View view) {
        if (this.zzb.containsKey(view)) {
            ((zzaug) this.zzb.get(view)).zze(this);
            this.zzb.remove(view);
        }
    }

    public final synchronized void zzbt(zzaue zzaue) {
        zzt(new zzddp(zzaue));
    }
}
