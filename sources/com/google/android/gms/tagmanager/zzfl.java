package com.google.android.gms.tagmanager;

import java.util.Map;

final class zzfl implements zzau {
    final /* synthetic */ TagManager zza;

    zzfl(TagManager tagManager) {
        this.zza = tagManager;
    }

    public final void zza(Map map) {
        Object obj = map.get(DataLayer.EVENT_KEY);
        if (obj != null) {
            TagManager.zzb(this.zza, obj.toString());
        }
    }
}
