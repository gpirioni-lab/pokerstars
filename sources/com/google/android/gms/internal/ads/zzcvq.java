package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;

public final class zzcvq {
    /* access modifiers changed from: private */
    public Context zza;
    /* access modifiers changed from: private */
    public zzfca zzb;
    /* access modifiers changed from: private */
    public Bundle zzc;
    /* access modifiers changed from: private */
    @Nullable
    public zzfbs zzd;
    /* access modifiers changed from: private */
    @Nullable
    public zzcvk zze;
    /* access modifiers changed from: private */
    @Nullable
    public zzeds zzf;

    public final zzcvq zzd(@Nullable zzeds zzeds) {
        this.zzf = zzeds;
        return this;
    }

    public final zzcvq zze(Context context) {
        this.zza = context;
        return this;
    }

    public final zzcvq zzf(Bundle bundle) {
        this.zzc = bundle;
        return this;
    }

    public final zzcvq zzg(@Nullable zzcvk zzcvk) {
        this.zze = zzcvk;
        return this;
    }

    public final zzcvq zzh(zzfbs zzfbs) {
        this.zzd = zzfbs;
        return this;
    }

    public final zzcvq zzi(zzfca zzfca) {
        this.zzb = zzfca;
        return this;
    }

    public final zzcvs zzj() {
        return new zzcvs(this, (zzcvr) null);
    }
}
