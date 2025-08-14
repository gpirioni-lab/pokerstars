package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final /* synthetic */ class zzwg implements Comparator {
    public static final /* synthetic */ zzwg zza = new zzwg();

    private /* synthetic */ zzwg() {
    }

    public final int compare(Object obj, Object obj2) {
        List list = (List) obj;
        List list2 = (List) obj2;
        zzfts zzj = zzfts.zzj();
        zzxa zzxa = zzxa.zza;
        zzfts zzb = zzj.zzc((zzxc) Collections.max(list, zzxa), (zzxc) Collections.max(list2, zzxa), zzxa).zzb(list.size(), list2.size());
        zzxb zzxb = zzxb.zza;
        return zzb.zzc((zzxc) Collections.max(list, zzxb), (zzxc) Collections.max(list2, zzxb), zzxb).zza();
    }
}
