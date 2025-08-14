package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;

public final /* synthetic */ class zzexu implements zzfxl {
    public final /* synthetic */ zzexw zza;
    public final /* synthetic */ zzfdw zzb;
    public final /* synthetic */ zzctl zzc;

    public /* synthetic */ zzexu(zzexw zzexw, zzfdw zzfdw, zzctl zzctl) {
        this.zza = zzexw;
        this.zzb = zzfdw;
        this.zzc = zzctl;
    }

    public final ListenableFuture zza(Object obj) {
        zzfdw zzfdw = this.zzb;
        zzctl zzctl = this.zzc;
        zzfbr zzfbr = (zzfbr) obj;
        zzfdw.zzb = zzfbr;
        Iterator it = zzfbr.zzb.zza.iterator();
        boolean z10 = false;
        loop0:
        while (true) {
            if (it.hasNext()) {
                Iterator it2 = ((zzfbe) it.next()).zza.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!((String) it2.next()).contains("FirstPartyRenderer")) {
                            break loop0;
                        }
                        z10 = true;
                    }
                }
            } else if (z10) {
                return zzctl.zzi(zzfye.zzh(zzfbr));
            }
        }
        return zzfye.zzh((Object) null);
    }
}
