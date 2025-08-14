package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public abstract class zzfug implements Map, Serializable {
    private transient zzfui zza;
    private transient zzfui zzb;
    private transient zzfty zzc;

    zzfug() {
    }

    public static zzfug zzc(Map map) {
        int i10;
        Set entrySet = map.entrySet();
        if (entrySet instanceof Collection) {
            i10 = entrySet.size();
        } else {
            i10 = 4;
        }
        zzfuf zzfuf = new zzfuf(i10);
        zzfuf.zzb(entrySet);
        return zzfuf.zzc();
    }

    public static zzfug zzd() {
        return zzfvs.zza;
    }

    public static zzfug zze(Object obj, Object obj2) {
        zzfta.zzb("dialog_not_shown_reason", obj2);
        return zzfvs.zzj(1, new Object[]{"dialog_not_shown_reason", obj2}, (zzfuf) null);
    }

    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public final boolean equals(Object obj) {
        return zzfuy.zzb(this, obj);
    }

    public abstract Object get(Object obj);

    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    public final int hashCode() {
        return zzfvz.zza(entrySet());
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        zzfta.zza(size, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    public abstract zzfty zza();

    /* renamed from: zzb */
    public final zzfty values() {
        zzfty zzfty = this.zzc;
        if (zzfty != null) {
            return zzfty;
        }
        zzfty zza2 = zza();
        this.zzc = zza2;
        return zza2;
    }

    /* access modifiers changed from: package-private */
    public abstract zzfui zzf();

    /* access modifiers changed from: package-private */
    public abstract zzfui zzg();

    /* renamed from: zzh */
    public final zzfui entrySet() {
        zzfui zzfui = this.zza;
        if (zzfui != null) {
            return zzfui;
        }
        zzfui zzf = zzf();
        this.zza = zzf;
        return zzf;
    }

    /* renamed from: zzi */
    public final zzfui keySet() {
        zzfui zzfui = this.zzb;
        if (zzfui != null) {
            return zzfui;
        }
        zzfui zzg = zzg();
        this.zzb = zzg;
        return zzg;
    }
}
