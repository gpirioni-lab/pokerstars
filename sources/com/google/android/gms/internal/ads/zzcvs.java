package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;

public final class zzcvs {
    private final Context zza;
    private final zzfca zzb;
    private final Bundle zzc;
    @Nullable
    private final zzfbs zzd;
    @Nullable
    private final zzcvk zze;
    @Nullable
    private final zzeds zzf;

    /* synthetic */ zzcvs(zzcvq zzcvq, zzcvr zzcvr) {
        this.zza = zzcvq.zza;
        this.zzb = zzcvq.zzb;
        this.zzc = zzcvq.zzc;
        this.zzd = zzcvq.zzd;
        this.zze = zzcvq.zze;
        this.zzf = zzcvq.zzf;
    }

    /* access modifiers changed from: package-private */
    public final Context zza(Context context) {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final Bundle zzb() {
        return this.zzc;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final zzcvk zzc() {
        return this.zze;
    }

    /* access modifiers changed from: package-private */
    public final zzcvq zzd() {
        zzcvq zzcvq = new zzcvq();
        zzcvq.zze(this.zza);
        zzcvq.zzi(this.zzb);
        zzcvq.zzf(this.zzc);
        zzcvq.zzg(this.zze);
        zzcvq.zzd(this.zzf);
        return zzcvq;
    }

    /* access modifiers changed from: package-private */
    public final zzeds zze(String str) {
        zzeds zzeds = this.zzf;
        return zzeds != null ? zzeds : new zzeds(str);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final zzfbs zzf() {
        return this.zzd;
    }

    /* access modifiers changed from: package-private */
    public final zzfca zzg() {
        return this.zzb;
    }
}
