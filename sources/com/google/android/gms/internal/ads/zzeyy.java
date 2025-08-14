package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;

public final class zzeyy implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;

    public zzeyy(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
    }

    /* renamed from: zza */
    public final zzeyv zzb() {
        zzbzd zzbzd;
        Context context = (Context) this.zza.zzb();
        zzfdj zzfdj = (zzfdj) this.zzb.zzb();
        zzfeb zzfeb = (zzfeb) this.zzc.zzb();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgj)).booleanValue()) {
            zzbzd = zzt.zzo().zzh().zzh();
        } else {
            zzbzd = zzt.zzo().zzh().zzi();
        }
        boolean z10 = false;
        if (zzbzd != null && zzbzd.zzh()) {
            z10 = true;
        }
        if (((Integer) zzba.zzc().zzb(zzbbr.zzgl)).intValue() > 0) {
            if (!((Boolean) zzba.zzc().zzb(zzbbr.zzgi)).booleanValue() || z10) {
                zzfea zza2 = zzfeb.zza(zzfdr.Rewarded, context, zzfdj, new zzexz(new zzexw()));
                zzeyl zzeyl = new zzeyl(new zzeyk());
                zzfdn zzfdn = zza2.zza;
                zzfyo zzfyo = zzcan.zza;
                return new zzeyb(zzeyl, new zzeyh(zzfdn, zzfyo), zza2.zzb, zza2.zza.zza().zzf, zzfyo);
            }
        }
        return new zzeyk();
    }
}
