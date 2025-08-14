package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import org.json.JSONObject;

final class zzdjb implements zzbej {
    final /* synthetic */ zzdjy zza;
    final /* synthetic */ ViewGroup zzb;

    zzdjb(zzdjy zzdjy, ViewGroup viewGroup) {
        this.zza = zzdjy;
        this.zzb = viewGroup;
    }

    public final JSONObject zza() {
        return this.zza.zzo();
    }

    public final JSONObject zzb() {
        return this.zza.zzp();
    }

    public final void zzc() {
        zzdjy zzdjy = this.zza;
        zzfud zzfud = zzdiy.zza;
        Map zzm = zzdjy.zzm();
        if (zzm != null) {
            int size = zzfud.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = zzm.get((String) zzfud.get(i10));
                i10++;
                if (obj != null) {
                    this.zza.onClick(this.zzb);
                    return;
                }
            }
        }
    }

    public final void zzd(MotionEvent motionEvent) {
        this.zza.onTouch((View) null, motionEvent);
    }
}
