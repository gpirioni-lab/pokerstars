package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import com.google.firebase.messaging.Constants;

final class zzdti extends zzbkr {
    final /* synthetic */ Object zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfhg zzd;
    final /* synthetic */ zzcas zze;
    final /* synthetic */ zzdtj zzf;

    zzdti(zzdtj zzdtj, Object obj, String str, long j10, zzfhg zzfhg, zzcas zzcas) {
        this.zzf = zzdtj;
        this.zza = obj;
        this.zzb = str;
        this.zzc = j10;
        this.zzd = zzfhg;
        this.zze = zzcas;
    }

    public final void zze(String str) {
        synchronized (this.zza) {
            this.zzf.zzv(this.zzb, false, str, (int) (zzt.zzB().elapsedRealtime() - this.zzc));
            this.zzf.zzl.zzb(this.zzb, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            this.zzf.zzo.zzb(this.zzb, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            zzfhu zze2 = this.zzf.zzp;
            zzfhg zzfhg = this.zzd;
            zzfhg.zzc(str);
            zzfhg.zzf(false);
            zze2.zzb(zzfhg.zzl());
            this.zze.zzc(Boolean.FALSE);
        }
    }

    public final void zzf() {
        synchronized (this.zza) {
            this.zzf.zzv(this.zzb, true, "", (int) (zzt.zzB().elapsedRealtime() - this.zzc));
            this.zzf.zzl.zzd(this.zzb);
            this.zzf.zzo.zzd(this.zzb);
            zzfhu zze2 = this.zzf.zzp;
            zzfhg zzfhg = this.zzd;
            zzfhg.zzf(true);
            zze2.zzb(zzfhg.zzl());
            this.zze.zzc(Boolean.TRUE);
        }
    }
}
