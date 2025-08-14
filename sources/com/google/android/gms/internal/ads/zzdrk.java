package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class zzdrk implements zzfgf {
    private final Map zza = new HashMap();
    private final zzdrc zzb;
    private final Clock zzc;
    private final Map zzd = new HashMap();

    public zzdrk(zzdrc zzdrc, Set set, Clock clock) {
        this.zzb = zzdrc;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzdrj zzdrj = (zzdrj) it.next();
            this.zzd.put(zzdrj.zzc, zzdrj);
        }
        this.zzc = clock;
    }

    private final void zze(zzffy zzffy, boolean z10) {
        String str;
        zzffy zzb2 = ((zzdrj) this.zzd.get(zzffy)).zzb;
        if (this.zza.containsKey(zzb2)) {
            if (true != z10) {
                str = "f.";
            } else {
                str = "s.";
            }
            long elapsedRealtime = this.zzc.elapsedRealtime() - ((Long) this.zza.get(zzb2)).longValue();
            this.zzb.zza().put("label.".concat(((zzdrj) this.zzd.get(zzffy)).zza), str.concat(String.valueOf(Long.toString(elapsedRealtime))));
        }
    }

    public final void zzbG(zzffy zzffy, String str) {
    }

    public final void zzbH(zzffy zzffy, String str, Throwable th2) {
        if (this.zza.containsKey(zzffy)) {
            this.zzb.zza().put("task.".concat(String.valueOf(str)), "f.".concat(String.valueOf(Long.toString(this.zzc.elapsedRealtime() - ((Long) this.zza.get(zzffy)).longValue()))));
        }
        if (this.zzd.containsKey(zzffy)) {
            zze(zzffy, false);
        }
    }

    public final void zzbI(zzffy zzffy, String str) {
        this.zza.put(zzffy, Long.valueOf(this.zzc.elapsedRealtime()));
    }

    public final void zzd(zzffy zzffy, String str) {
        if (this.zza.containsKey(zzffy)) {
            long elapsedRealtime = this.zzc.elapsedRealtime() - ((Long) this.zza.get(zzffy)).longValue();
            this.zzb.zza().put("task.".concat(String.valueOf(str)), "s.".concat(String.valueOf(Long.toString(elapsedRealtime))));
        }
        if (this.zzd.containsKey(zzffy)) {
            zze(zzffy, true);
        }
    }
}
