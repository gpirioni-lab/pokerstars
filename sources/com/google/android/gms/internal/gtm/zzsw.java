package com.google.android.gms.internal.gtm;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

public abstract class zzsw implements Map, Serializable {
    private transient zzsx zza;
    private transient zzsx zzb;
    private transient zzsq zzc;

    zzsw() {
    }

    public static zzsw zzc(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        zzso.zza(obj, obj2);
        zzso.zza(obj3, obj4);
        zzso.zza(obj5, obj6);
        zzso.zza(obj7, obj8);
        zzso.zza(obj9, obj10);
        zzso.zza(obj11, "&cu");
        return zzte.zzg(6, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, "&cu"}, (zzsv) null);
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
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return entrySet().equals(((Map) obj).entrySet());
    }

    public abstract Object get(Object obj);

    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    public final int hashCode() {
        return zztg.zza(entrySet());
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final /* bridge */ /* synthetic */ Set keySet() {
        zzsx zzsx = this.zzb;
        if (zzsx != null) {
            return zzsx;
        }
        zzsx zze = zze();
        this.zzb = zze;
        return zze;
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
        if (size >= 0) {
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
        throw new IllegalArgumentException("size cannot be negative but was: " + size);
    }

    /* access modifiers changed from: package-private */
    public abstract zzsq zza();

    /* renamed from: zzb */
    public final zzsq values() {
        zzsq zzsq = this.zzc;
        if (zzsq != null) {
            return zzsq;
        }
        zzsq zza2 = zza();
        this.zzc = zza2;
        return zza2;
    }

    /* access modifiers changed from: package-private */
    public abstract zzsx zzd();

    /* access modifiers changed from: package-private */
    public abstract zzsx zze();

    /* renamed from: zzf */
    public final zzsx entrySet() {
        zzsx zzsx = this.zza;
        if (zzsx != null) {
            return zzsx;
        }
        zzsx zzd = zzd();
        this.zza = zzd;
        return zzd;
    }
}
