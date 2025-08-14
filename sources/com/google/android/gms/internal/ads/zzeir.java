package com.google.android.gms.internal.ads;

import android.os.IBinder;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;

final class zzeir implements zzcxr {
    boolean zza = false;
    final /* synthetic */ zzedq zzb;
    final /* synthetic */ zzcas zzc;
    final /* synthetic */ zzeis zzd;

    zzeir(zzeis zzeis, zzedq zzedq, zzcas zzcas) {
        this.zzd = zzeis;
        this.zzb = zzedq;
        this.zzc = zzcas;
    }

    private final synchronized void zze(zze zze) {
        int i10 = 1;
        if (true == ((Boolean) zzba.zzc().zzb(zzbbr.zzfn)).booleanValue()) {
            i10 = 3;
        }
        this.zzc.zzd(new zzedr(i10, zze));
    }

    public final synchronized void zza(int i10) {
        if (!this.zza) {
            this.zza = true;
            zze(new zze(i10, zzeis.zze(this.zzb.zza, i10), AdError.UNDEFINED_DOMAIN, (zze) null, (IBinder) null));
        }
    }

    public final synchronized void zzb(zze zze) {
        if (!this.zza) {
            this.zza = true;
            zze(zze);
        }
    }

    public final synchronized void zzc(int i10, @Nullable String str) {
        if (!this.zza) {
            this.zza = true;
            if (str == null) {
                str = zzeis.zze(this.zzb.zza, i10);
            }
            zze(new zze(i10, str, AdError.UNDEFINED_DOMAIN, (zze) null, (IBinder) null));
        }
    }

    public final synchronized void zzd() {
        this.zzc.zzc((Object) null);
    }
}
