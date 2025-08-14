package com.google.android.gms.internal.ads;

public final class zzxe {
    public final zzcy zza;
    public final int[] zzb;

    public zzxe(zzcy zzcy, int[] iArr, int i10) {
        if (iArr.length == 0) {
            zzes.zzd("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.zza = zzcy;
        this.zzb = iArr;
    }
}
