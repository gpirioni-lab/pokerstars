package com.google.android.gms.internal.ads;

import android.util.SparseArray;

public final class zzlz {
    private final zzah zza;
    private final SparseArray zzb;

    public zzlz(zzah zzah, SparseArray sparseArray) {
        this.zza = zzah;
        SparseArray sparseArray2 = new SparseArray(zzah.zzb());
        for (int i10 = 0; i10 < zzah.zzb(); i10++) {
            int zza2 = zzah.zza(i10);
            zzly zzly = (zzly) sparseArray.get(zza2);
            zzly.getClass();
            sparseArray2.append(zza2, zzly);
        }
        this.zzb = sparseArray2;
    }

    public final int zza(int i10) {
        return this.zza.zza(i10);
    }

    public final int zzb() {
        return this.zza.zzb();
    }

    public final zzly zzc(int i10) {
        zzly zzly = (zzly) this.zzb.get(i10);
        zzly.getClass();
        return zzly;
    }

    public final boolean zzd(int i10) {
        return this.zza.zzc(i10);
    }
}
