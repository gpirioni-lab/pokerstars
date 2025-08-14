package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class zzgt extends zzftt {
    private final Map zza;

    public zzgt(Map map) {
        this.zza = map;
    }

    public final boolean containsKey(@Nullable Object obj) {
        return obj != null && super.containsKey(obj);
    }

    public final boolean containsValue(@Nullable Object obj) {
        return super.zzd(obj);
    }

    public final Set entrySet() {
        return zzfvz.zzb(this.zza.entrySet(), zzgr.zza);
    }

    public final boolean equals(@Nullable Object obj) {
        return obj != null && super.zze(obj);
    }

    @Nullable
    public final /* synthetic */ Object get(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.zza.get(obj);
    }

    public final int hashCode() {
        return super.zzc();
    }

    public final boolean isEmpty() {
        if (this.zza.isEmpty() || (super.size() == 1 && super.containsKey((Object) null))) {
            return true;
        }
        return false;
    }

    public final Set keySet() {
        return zzfvz.zzb(this.zza.keySet(), zzgs.zza);
    }

    public final int size() {
        return super.size() - (super.containsKey((Object) null) ? 1 : 0);
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ Object zza() {
        return this.zza;
    }

    /* access modifiers changed from: protected */
    public final Map zzb() {
        return this.zza;
    }
}
