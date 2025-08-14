package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zze;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

public class zzdro {
    protected final String zza = ((String) zzbde.zzb.zze());
    protected final Map zzb = new HashMap();
    protected final Executor zzc;
    protected final zzcaf zzd;
    protected final boolean zze;
    private final zzfgy zzf;
    private final boolean zzg;
    private final boolean zzh;

    protected zzdro(Executor executor, zzcaf zzcaf, zzfgy zzfgy) {
        this.zzc = executor;
        this.zzd = zzcaf;
        this.zze = ((Boolean) zzba.zzc().zzb(zzbbr.zzbU)).booleanValue();
        this.zzf = zzfgy;
        this.zzg = ((Boolean) zzba.zzc().zzb(zzbbr.zzbX)).booleanValue();
        this.zzh = ((Boolean) zzba.zzc().zzb(zzbbr.zzgT)).booleanValue();
    }

    private final void zza(Map map, boolean z10) {
        if (!map.isEmpty()) {
            String zza2 = this.zzf.zza(map);
            zze.zza(zza2);
            boolean parseBoolean = Boolean.parseBoolean((String) map.get("scar"));
            if (!this.zze) {
                return;
            }
            if (z10 && !this.zzg) {
                return;
            }
            if (!parseBoolean || this.zzh) {
                this.zzc.execute(new zzdrn(this, zza2));
                return;
            }
            return;
        }
        zzcaa.zze("Empty paramMap.");
    }

    /* access modifiers changed from: protected */
    public final String zzb(Map map) {
        return this.zzf.zza(map);
    }

    public final ConcurrentHashMap zzc() {
        return new ConcurrentHashMap(this.zzb);
    }

    public final void zzd(Map map) {
        zza(map, true);
    }

    public final void zze(Map map) {
        zza(map, false);
    }
}
