package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzenr implements zzesj {
    private static final Object zza = new Object();
    private final String zzb;
    private final String zzc;
    private final zzctv zzd;
    private final zzfdh zze;
    private final zzfca zzf;
    private final zzg zzg = zzt.zzo().zzh();
    private final zzdrc zzh;

    public zzenr(String str, String str2, zzctv zzctv, zzfdh zzfdh, zzfca zzfca, zzdrc zzdrc) {
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzctv;
        this.zze = zzfdh;
        this.zzf = zzfca;
        this.zzh = zzdrc;
    }

    public final int zza() {
        return 12;
    }

    public final ListenableFuture zzb() {
        Bundle bundle = new Bundle();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzhq)).booleanValue()) {
            this.zzh.zza().put("seq_num", this.zzb);
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzfu)).booleanValue()) {
            this.zzd.zzk(this.zzf.zzd);
            bundle.putAll(this.zze.zzb());
        }
        return zzfye.zzh(new zzenq(this, bundle));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(Bundle bundle, Bundle bundle2) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzfu)).booleanValue()) {
            bundle2.putBundle("quality_signals", bundle);
        } else {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzft)).booleanValue()) {
                synchronized (zza) {
                    this.zzd.zzk(this.zzf.zzd);
                    bundle2.putBundle("quality_signals", this.zze.zzb());
                }
            } else {
                this.zzd.zzk(this.zzf.zzd);
                bundle2.putBundle("quality_signals", this.zze.zzb());
            }
        }
        bundle2.putString("seq_num", this.zzb);
        if (!this.zzg.zzQ()) {
            bundle2.putString("session_id", this.zzc);
        }
        bundle2.putBoolean("client_purpose_one", !this.zzg.zzQ());
    }
}
