package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzbu;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;

final class zzcqf extends zzcqc {
    private final Context zzc;
    private final View zzd;
    @Nullable
    private final zzcfi zze;
    private final zzfbf zzf;
    private final zzcsc zzg;
    private final zzdin zzh;
    private final zzddy zzi;
    private final zzgyn zzj;
    private final Executor zzk;
    private zzq zzl;

    zzcqf(zzcsd zzcsd, Context context, zzfbf zzfbf, View view, @Nullable zzcfi zzcfi, zzcsc zzcsc, zzdin zzdin, zzddy zzddy, zzgyn zzgyn, Executor executor) {
        super(zzcsd);
        this.zzc = context;
        this.zzd = view;
        this.zze = zzcfi;
        this.zzf = zzfbf;
        this.zzg = zzcsc;
        this.zzh = zzdin;
        this.zzi = zzddy;
        this.zzj = zzgyn;
        this.zzk = executor;
    }

    public static /* synthetic */ void zzi(zzcqf zzcqf) {
        zzdin zzdin = zzcqf.zzh;
        if (zzdin.zze() != null) {
            try {
                zzdin.zze().zze((zzbu) zzcqf.zzj.zzb(), ObjectWrapper.wrap(zzcqf.zzc));
            } catch (RemoteException e10) {
                zzcaa.zzh("RemoteException when notifyAdLoad is called", e10);
            }
        }
    }

    public final int zza() {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzhx)).booleanValue() && this.zzb.zzah) {
            if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhy)).booleanValue()) {
                return 0;
            }
        }
        return this.zza.zzb.zzb.zzc;
    }

    public final View zzc() {
        return this.zzd;
    }

    @Nullable
    public final zzdq zzd() {
        try {
            return this.zzg.zza();
        } catch (zzfcf unused) {
            return null;
        }
    }

    public final zzfbf zze() {
        zzq zzq = this.zzl;
        if (zzq != null) {
            return zzfce.zzb(zzq);
        }
        zzfbe zzfbe = this.zzb;
        if (zzfbe.zzad) {
            for (String str : zzfbe.zza) {
                if (str == null || !str.contains("FirstParty")) {
                }
            }
            return new zzfbf(this.zzd.getWidth(), this.zzd.getHeight(), false);
        }
        return (zzfbf) this.zzb.zzs.get(0);
    }

    public final zzfbf zzf() {
        return this.zzf;
    }

    public final void zzg() {
        this.zzi.zza();
    }

    public final void zzh(ViewGroup viewGroup, zzq zzq) {
        zzcfi zzcfi;
        if (viewGroup != null && (zzcfi = this.zze) != null) {
            zzcfi.zzag(zzcgx.zzc(zzq));
            viewGroup.setMinimumHeight(zzq.zzc);
            viewGroup.setMinimumWidth(zzq.zzf);
            this.zzl = zzq;
        }
    }

    public final void zzj() {
        this.zzk.execute(new zzcqe(this));
        super.zzj();
    }
}
