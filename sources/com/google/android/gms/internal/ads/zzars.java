package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

final class zzars implements zzfnb {
    private final zzfle zza;
    private final zzflv zzb;
    private final zzasf zzc;
    private final zzarr zzd;
    private final zzarb zze;
    private final zzash zzf;
    private final zzarz zzg;
    private final zzarq zzh;

    zzars(@NonNull zzfle zzfle, @NonNull zzflv zzflv, @NonNull zzasf zzasf, @NonNull zzarr zzarr, @Nullable zzarb zzarb, @Nullable zzash zzash, @Nullable zzarz zzarz, @Nullable zzarq zzarq) {
        this.zza = zzfle;
        this.zzb = zzflv;
        this.zzc = zzasf;
        this.zzd = zzarr;
        this.zze = zzarb;
        this.zzf = zzash;
        this.zzg = zzarz;
        this.zzh = zzarq;
    }

    private final Map zze() {
        HashMap hashMap = new HashMap();
        zzaos zzb2 = this.zzb.zzb();
        hashMap.put("v", this.zza.zzb());
        hashMap.put("gms", Boolean.valueOf(this.zza.zzc()));
        hashMap.put("int", zzb2.zzh());
        hashMap.put("up", Boolean.valueOf(this.zzd.zza()));
        hashMap.put("t", new Throwable());
        zzarz zzarz = this.zzg;
        if (zzarz != null) {
            hashMap.put("tcq", Long.valueOf(zzarz.zzc()));
            hashMap.put("tpq", Long.valueOf(this.zzg.zzg()));
            hashMap.put("tcv", Long.valueOf(this.zzg.zzd()));
            hashMap.put("tpv", Long.valueOf(this.zzg.zzh()));
            hashMap.put("tchv", Long.valueOf(this.zzg.zzb()));
            hashMap.put("tphv", Long.valueOf(this.zzg.zzf()));
            hashMap.put("tcc", Long.valueOf(this.zzg.zza()));
            hashMap.put("tpc", Long.valueOf(this.zzg.zze()));
        }
        return hashMap;
    }

    public final Map zza() {
        Map zze2 = zze();
        zze2.put("lts", Long.valueOf(this.zzc.zza()));
        return zze2;
    }

    public final Map zzb() {
        Map zze2 = zze();
        zzaos zza2 = this.zzb.zza();
        zze2.put("gai", Boolean.valueOf(this.zza.zzd()));
        zze2.put("did", zza2.zzg());
        zze2.put("dst", Integer.valueOf(zza2.zzal() - 1));
        zze2.put("doo", Boolean.valueOf(zza2.zzai()));
        zzarb zzarb = this.zze;
        if (zzarb != null) {
            zze2.put("nt", Long.valueOf(zzarb.zza()));
        }
        zzash zzash = this.zzf;
        if (zzash != null) {
            zze2.put("vs", Long.valueOf(zzash.zzc()));
            zze2.put("vf", Long.valueOf(this.zzf.zzb()));
        }
        return zze2;
    }

    public final Map zzc() {
        Map zze2 = zze();
        zzarq zzarq = this.zzh;
        if (zzarq != null) {
            zze2.put("vst", zzarq.zza());
        }
        return zze2;
    }

    /* access modifiers changed from: package-private */
    public final void zzd(View view) {
        this.zzc.zzd(view);
    }
}
