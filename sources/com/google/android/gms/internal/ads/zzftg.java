package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

final class zzftg extends AbstractSet {
    final /* synthetic */ zzftm zza;

    zzftg(zzftm zzftm) {
        this.zza = zzftm;
    }

    public final void clear() {
        this.zza.clear();
    }

    public final boolean contains(Object obj) {
        Map zzj = this.zza.zzj();
        if (zzj != null) {
            return zzj.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int zzd = this.zza.zzq(entry.getKey());
            if (zzd != -1) {
                Object[] objArr = this.zza.zzc;
                objArr.getClass();
                if (zzfrd.zza(objArr[zzd], entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Iterator iterator() {
        zzftm zzftm = this.zza;
        Map zzj = zzftm.zzj();
        if (zzj != null) {
            return zzj.entrySet().iterator();
        }
        return new zzfte(zzftm);
    }

    public final boolean remove(Object obj) {
        Map zzj = this.zza.zzj();
        if (zzj != null) {
            return zzj.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        zzftm zzftm = this.zza;
        if (zzftm.zzo()) {
            return false;
        }
        int zzc = zzftm.zzp();
        Object key = entry.getKey();
        Object value = entry.getValue();
        Object zzh = zzftm.zzh(this.zza);
        zzftm zzftm2 = this.zza;
        int[] iArr = zzftm2.zza;
        iArr.getClass();
        Object[] objArr = zzftm2.zzb;
        objArr.getClass();
        Object[] objArr2 = zzftm2.zzc;
        objArr2.getClass();
        int zzb = zzftn.zzb(key, value, zzc, zzh, iArr, objArr, objArr2);
        if (zzb == -1) {
            return false;
        }
        this.zza.zzn(zzb, zzc);
        zzftm zzftm3 = this.zza;
        zzftm3.zzg = zzftm3.zzg - 1;
        this.zza.zzl();
        return true;
    }

    public final int size() {
        return this.zza.size();
    }
}
