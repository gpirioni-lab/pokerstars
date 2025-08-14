package com.google.android.gms.internal.ads;

import java.util.List;

public final /* synthetic */ class zzwd implements zzwy {
    public final /* synthetic */ zzxd zza;
    public final /* synthetic */ zzwr zzb;
    public final /* synthetic */ boolean zzc;

    public /* synthetic */ zzwd(zzxd zzxd, zzwr zzwr, boolean z10) {
        this.zza = zzxd;
        this.zzb = zzwr;
        this.zzc = z10;
    }

    public final List zza(int i10, zzcy zzcy, int[] iArr) {
        zzxd zzxd = this.zza;
        zzwr zzwr = this.zzb;
        boolean z10 = this.zzc;
        zzwc zzwc = new zzwc(zzxd);
        zzfua zzfua = new zzfua();
        zzcy zzcy2 = zzcy;
        int i11 = 0;
        while (true) {
            int i12 = zzcy2.zzb;
            if (i11 > 0) {
                return zzfua.zzi();
            }
            zzfua.zzf(new zzwl(i10, zzcy, i11, zzwr, iArr[i11], z10, zzwc));
            i11++;
        }
    }
}
