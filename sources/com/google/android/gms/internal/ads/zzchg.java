package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzi;
import com.google.android.gms.ads.internal.zzt;
import java.lang.ref.WeakReference;

public final class zzchg {
    private final zzcag zza;
    private final Context zzb;
    private final WeakReference zzc;

    /* synthetic */ zzchg(zzche zzche, zzchf zzchf) {
        this.zza = zzche.zza;
        this.zzb = zzche.zzb;
        this.zzc = zzche.zzc;
    }

    /* access modifiers changed from: package-private */
    public final Context zza() {
        return this.zzb;
    }

    public final zzaqx zzb() {
        return new zzaqx(new zzi(this.zzb, this.zza));
    }

    /* access modifiers changed from: package-private */
    public final zzbed zzc() {
        return new zzbed(this.zzb);
    }

    /* access modifiers changed from: package-private */
    public final zzcag zzd() {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    public final String zze() {
        return zzt.zzp().zzc(this.zzb, this.zza.zza);
    }

    /* access modifiers changed from: package-private */
    public final WeakReference zzf() {
        return this.zzc;
    }
}
