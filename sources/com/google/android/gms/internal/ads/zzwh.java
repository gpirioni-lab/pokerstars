package com.google.android.gms.internal.ads;

import java.util.List;

public final /* synthetic */ class zzwh implements zzwy {
    public final /* synthetic */ zzwr zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzwh(zzwr zzwr, String str) {
        this.zza = zzwr;
        this.zzb = str;
    }

    public final List zza(int i10, zzcy zzcy, int[] iArr) {
        zzwr zzwr = this.zza;
        String str = this.zzb;
        int i11 = zzxd.zzb;
        zzfua zzfua = new zzfua();
        int i12 = 0;
        while (true) {
            int i13 = zzcy.zzb;
            if (i12 > 0) {
                return zzfua.zzi();
            }
            zzfua.zzf(new zzwx(i10, zzcy, i12, zzwr, iArr[i12], str));
            i12++;
        }
    }
}
