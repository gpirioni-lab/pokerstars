package com.google.android.gms.internal.ads;

import java.util.Comparator;

final class zzavh implements Comparator {
    zzavh(zzavj zzavj) {
    }

    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzavn zzavn = (zzavn) obj;
        zzavn zzavn2 = (zzavn) obj2;
        int i10 = zzavn.zzc - zzavn2.zzc;
        if (i10 != 0) {
            return i10;
        }
        return (zzavn.zza > zzavn2.zza ? 1 : (zzavn.zza == zzavn2.zza ? 0 : -1));
    }
}
