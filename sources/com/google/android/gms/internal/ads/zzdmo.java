package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.overlay.zzo;
import com.google.android.gms.ads.internal.overlay.zzz;

public class zzdmo implements zza, zzbhh, zzo, zzbhj, zzz {
    private zza zza;
    private zzbhh zzb;
    private zzo zzc;
    private zzbhj zzd;
    private zzz zze;

    public final synchronized void onAdClicked() {
        zza zza2 = this.zza;
        if (zza2 != null) {
            zza2.onAdClicked();
        }
    }

    public final synchronized void zza(String str, Bundle bundle) {
        zzbhh zzbhh = this.zzb;
        if (zzbhh != null) {
            zzbhh.zza(str, bundle);
        }
    }

    public final synchronized void zzb(String str, @Nullable String str2) {
        zzbhj zzbhj = this.zzd;
        if (zzbhj != null) {
            zzbhj.zzb(str, str2);
        }
    }

    public final synchronized void zzbL() {
        zzo zzo = this.zzc;
        if (zzo != null) {
            zzo.zzbL();
        }
    }

    public final synchronized void zzbo() {
        zzo zzo = this.zzc;
        if (zzo != null) {
            zzo.zzbo();
        }
    }

    public final synchronized void zzbu() {
        zzo zzo = this.zzc;
        if (zzo != null) {
            zzo.zzbu();
        }
    }

    public final synchronized void zzbv() {
        zzo zzo = this.zzc;
        if (zzo != null) {
            zzo.zzbv();
        }
    }

    public final synchronized void zzbx() {
        zzo zzo = this.zzc;
        if (zzo != null) {
            zzo.zzbx();
        }
    }

    public final synchronized void zzby(int i10) {
        zzo zzo = this.zzc;
        if (zzo != null) {
            zzo.zzby(i10);
        }
    }

    public final synchronized void zzg() {
        zzz zzz = this.zze;
        if (zzz != null) {
            zzz.zzg();
        }
    }

    /* access modifiers changed from: protected */
    public final synchronized void zzh(zza zza2, zzbhh zzbhh, zzo zzo, zzbhj zzbhj, zzz zzz) {
        this.zza = zza2;
        this.zzb = zzbhh;
        this.zzc = zzo;
        this.zzd = zzbhj;
        this.zze = zzz;
    }
}
