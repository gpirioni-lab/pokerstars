package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.Executor;

public final class zzcot {
    private final String zza;
    private final zzbnr zzb;
    /* access modifiers changed from: private */
    public final Executor zzc;
    /* access modifiers changed from: private */
    public zzcoy zzd;
    private final zzbir zze = new zzcoq(this);
    private final zzbir zzf = new zzcos(this);

    public zzcot(String str, zzbnr zzbnr, Executor executor) {
        this.zza = str;
        this.zzb = zzbnr;
        this.zzc = executor;
    }

    static /* bridge */ /* synthetic */ boolean zzg(zzcot zzcot, Map map) {
        if (map == null) {
            return false;
        }
        String str = (String) map.get("hashCode");
        if (TextUtils.isEmpty(str) || !str.equals(zzcot.zza)) {
            return false;
        }
        return true;
    }

    public final void zzc(zzcoy zzcoy) {
        this.zzb.zzb("/updateActiveView", this.zze);
        this.zzb.zzb("/untrackActiveViewUnit", this.zzf);
        this.zzd = zzcoy;
    }

    public final void zzd(zzcfi zzcfi) {
        zzcfi.zzad("/updateActiveView", this.zze);
        zzcfi.zzad("/untrackActiveViewUnit", this.zzf);
    }

    public final void zze() {
        this.zzb.zzc("/updateActiveView", this.zze);
        this.zzb.zzc("/untrackActiveViewUnit", this.zzf);
    }

    public final void zzf(zzcfi zzcfi) {
        zzcfi.zzau("/updateActiveView", this.zze);
        zzcfi.zzau("/untrackActiveViewUnit", this.zzf);
    }
}
