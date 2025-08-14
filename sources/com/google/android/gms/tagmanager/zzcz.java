package com.google.android.gms.tagmanager;

import android.util.LruCache;

final class zzcz extends LruCache {
    final /* synthetic */ zzq zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzcz(zzda zzda, int i10, zzq zzq) {
        super(1048576);
        this.zza = zzq;
    }

    /* access modifiers changed from: protected */
    public final int sizeOf(Object obj, Object obj2) {
        return this.zza.zza(obj, obj2);
    }
}
