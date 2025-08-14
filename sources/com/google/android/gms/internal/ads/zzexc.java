package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.zzdg;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzs;
import com.google.android.gms.ads.internal.overlay.zzo;
import java.util.concurrent.atomic.AtomicReference;

public final class zzexc implements zzcwl, zzcyh, zzeys, zzo, zzcyt, zzcwy, zzddw {
    private final zzfdj zza;
    private final AtomicReference zzb = new AtomicReference();
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicReference zzg = new AtomicReference();
    private zzexc zzh = null;

    public zzexc(zzfdj zzfdj) {
        this.zza = zzfdj;
    }

    public static zzexc zzi(zzexc zzexc) {
        zzexc zzexc2 = new zzexc(zzexc.zza);
        zzexc2.zzh = zzexc;
        return zzexc2;
    }

    public final void zzbF(zze zze2) {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzbF(zze2);
            return;
        }
        zzeyj.zza(this.zzb, new zzewn(zze2));
        zzeyj.zza(this.zzb, new zzewt(zze2));
    }

    public final void zzbK() {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzbK();
        } else {
            zzeyj.zza(this.zzd, zzexa.zza);
        }
    }

    public final void zzbL() {
    }

    public final void zzbo() {
    }

    public final void zzbu() {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzbu();
        } else {
            zzeyj.zza(this.zzf, zzews.zza);
        }
    }

    public final void zzbv() {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzbv();
            return;
        }
        zzeyj.zza(this.zzf, zzewv.zza);
        zzeyj.zza(this.zzd, zzeww.zza);
        zzeyj.zza(this.zzd, zzewx.zza);
    }

    public final void zzbx() {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzbx();
        } else {
            zzeyj.zza(this.zzf, zzewz.zza);
        }
    }

    public final void zzby(int i10) {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzby(i10);
        } else {
            zzeyj.zza(this.zzf, new zzewr(i10));
        }
    }

    public final void zzg() {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzg();
        } else {
            zzeyj.zza(this.zze, zzexb.zza);
        }
    }

    public final void zzh(@NonNull zzs zzs) {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzh(zzs);
        } else {
            zzeyj.zza(this.zzg, new zzewq(zzs));
        }
    }

    public final void zzj() {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzj();
            return;
        }
        this.zza.zza();
        zzeyj.zza(this.zzc, zzewo.zza);
        zzeyj.zza(this.zzd, zzewp.zza);
    }

    public final void zzk(zzavy zzavy) {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzk(zzavy);
        } else {
            zzeyj.zza(this.zzb, new zzewu(zzavy));
        }
    }

    public final void zzl(zzeys zzeys) {
        this.zzh = (zzexc) zzeys;
    }

    public final void zzm(zzo zzo) {
        this.zzf.set(zzo);
    }

    public final void zzn(zzdg zzdg) {
        this.zzg.set(zzdg);
    }

    public final void zzo(zzawb zzawb) {
        this.zzb.set(zzawb);
    }

    public final void zzp(zze zze2) {
        zzexc zzexc = this.zzh;
        if (zzexc != null) {
            zzexc.zzp(zze2);
        } else {
            zzeyj.zza(this.zzd, new zzewy(zze2));
        }
    }

    public final void zzq(zzawf zzawf) {
        this.zzd.set(zzawf);
    }

    public final void zzs() {
    }
}
