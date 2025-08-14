package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final /* synthetic */ class zzwe implements Comparator {
    public static final /* synthetic */ zzwe zza = new zzwe();

    private /* synthetic */ zzwe() {
    }

    public final int compare(Object obj, Object obj2) {
        return ((zzwl) Collections.max((List) obj)).compareTo((zzwl) Collections.max((List) obj2));
    }
}
