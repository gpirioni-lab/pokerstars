package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class zzamp extends zzamd {
    @VisibleForTesting
    static List zza(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                for (String zzalh : (List) entry.getValue()) {
                    arrayList.add(new zzalh((String) entry.getKey(), zzalh));
                }
            }
        }
        return arrayList;
    }
}
