package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzdoj implements zzcgt {
    public final /* synthetic */ zzcas zza;

    public /* synthetic */ zzdoj(zzcas zzcas) {
        this.zza = zzcas;
    }

    public final void zza(boolean z10, int i10, String str, String str2) {
        zzcas zzcas = this.zza;
        if (z10) {
            zzcas.zzc((Object) null);
            return;
        }
        zzcas.zzd(new Exception("Ad Web View failed to load. Error code: " + i10 + ", Description: " + str + ", Failing URL: " + str2));
    }
}
