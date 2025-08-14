package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.zzas;

public final /* synthetic */ class zzcvb implements zzfqw {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ zzcag zzb;
    public final /* synthetic */ zzfca zzc;

    public /* synthetic */ zzcvb(Context context, zzcag zzcag, zzfca zzfca) {
        this.zza = context;
        this.zzb = zzcag;
        this.zzc = zzfca;
    }

    public final Object apply(Object obj) {
        Context context = this.zza;
        zzcag zzcag = this.zzb;
        zzfca zzfca = this.zzc;
        zzfbe zzfbe = (zzfbe) obj;
        zzas zzas = new zzas(context);
        zzas.zzp(zzfbe.zzC);
        zzas.zzq(zzfbe.zzD.toString());
        zzas.zzo(zzcag.zza);
        zzas.zzn(zzfca.zzf);
        return zzas;
    }
}
