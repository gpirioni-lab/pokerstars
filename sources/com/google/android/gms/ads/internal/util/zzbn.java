package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzall;
import com.google.android.gms.internal.ads.zzalp;
import com.google.android.gms.internal.ads.zzalv;
import com.google.android.gms.internal.ads.zzamm;
import com.google.android.gms.internal.ads.zzbzz;
import com.google.android.gms.internal.ads.zzcas;
import com.google.firebase.perf.FirebasePerformance;
import java.util.Map;

public final class zzbn extends zzalp {
    private final zzcas zza;
    private final zzbzz zzb;

    public zzbn(String str, Map map, zzcas zzcas) {
        super(0, str, new zzbm(zzcas));
        this.zza = zzcas;
        zzbzz zzbzz = new zzbzz((String) null);
        this.zzb = zzbzz;
        zzbzz.zzd(str, FirebasePerformance.HttpMethod.GET, (Map) null, (byte[]) null);
    }

    /* access modifiers changed from: protected */
    public final zzalv zzh(zzall zzall) {
        return zzalv.zzb(zzall, zzamm.zzb(zzall));
    }

    /* access modifiers changed from: protected */
    public final /* bridge */ /* synthetic */ void zzo(Object obj) {
        zzall zzall = (zzall) obj;
        this.zzb.zzf(zzall.zzc, zzall.zza);
        zzbzz zzbzz = this.zzb;
        byte[] bArr = zzall.zzb;
        if (zzbzz.zzk() && bArr != null) {
            zzbzz.zzh(bArr);
        }
        this.zza.zzc(zzall);
    }
}
