package com.google.android.gms.tagmanager;

import com.google.android.gms.tagmanager.Container;
import java.util.Map;

final class zzu implements zzap {
    final /* synthetic */ Container zza;

    /* synthetic */ zzu(Container container, zzt zzt) {
        this.zza = container;
    }

    public final Object zza(String str, Map map) {
        Container.FunctionCallMacroCallback zza2 = this.zza.zza(str);
        if (zza2 == null) {
            return null;
        }
        return zza2.getValue(str, map);
    }
}
