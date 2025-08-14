package com.google.android.gms.internal.gtm;

import java.util.Map;

final class zzxx implements Map.Entry {
    private final Map.Entry zza;

    /* synthetic */ zzxx(Map.Entry entry, zzxw zzxw) {
        this.zza = entry;
    }

    public final Object getKey() {
        return this.zza.getKey();
    }

    public final Object getValue() {
        if (((zzxz) this.zza.getValue()) == null) {
            return null;
        }
        throw null;
    }

    public final Object setValue(Object obj) {
        if (obj instanceof zzyu) {
            return ((zzxz) this.zza.getValue()).zzc((zzyu) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public final zzxz zza() {
        return (zzxz) this.zza.getValue();
    }
}
