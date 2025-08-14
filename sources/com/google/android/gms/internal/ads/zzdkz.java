package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzdkz implements zzcgt {
    public final /* synthetic */ zzcar zza;

    public /* synthetic */ zzdkz(zzcar zzcar) {
        this.zza = zzcar;
    }

    public final void zza(boolean z10, int i10, String str, String str2) {
        zzcar zzcar = this.zza;
        if (z10) {
            zzcar.zzb();
            return;
        }
        zzcar.zzd(new zzehf(1, "Image Web View failed to load. Error code: " + i10 + ", Description: " + str + ", Failing URL: " + str2));
    }
}
