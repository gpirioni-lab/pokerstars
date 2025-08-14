package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import java.lang.ref.WeakReference;

public final class zzdnq extends zzcse {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzdfy zze;
    private final zzdde zzf;
    private final zzcwv zzg;
    private final zzcyc zzh;
    private final zzcsy zzi;
    private final zzbvt zzj;
    private final zzfln zzk;
    private final zzfbt zzl;
    private boolean zzm = false;

    zzdnq(zzcsd zzcsd, Context context, @Nullable zzcfi zzcfi, zzdfy zzdfy, zzdde zzdde, zzcwv zzcwv, zzcyc zzcyc, zzcsy zzcsy, zzfbe zzfbe, zzfln zzfln, zzfbt zzfbt) {
        super(zzcsd);
        String str;
        int i10;
        this.zzc = context;
        this.zze = zzdfy;
        this.zzd = new WeakReference(zzcfi);
        this.zzf = zzdde;
        this.zzg = zzcwv;
        this.zzh = zzcyc;
        this.zzi = zzcsy;
        this.zzk = zzfln;
        zzbvp zzbvp = zzfbe.zzm;
        if (zzbvp != null) {
            str = zzbvp.zza;
        } else {
            str = "";
        }
        if (zzbvp != null) {
            i10 = zzbvp.zzb;
        } else {
            i10 = 1;
        }
        this.zzj = new zzbwn(str, i10);
        this.zzl = zzfbt;
    }

    public final void finalize() throws Throwable {
        try {
            zzcfi zzcfi = (zzcfi) this.zzd.get();
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzgD)).booleanValue()) {
                if (!this.zzm && zzcfi != null) {
                    zzcan.zze.execute(new zzdnp(zzcfi));
                }
            } else if (zzcfi != null) {
                zzcfi.destroy();
            }
        } finally {
            super.finalize();
        }
    }

    public final Bundle zza() {
        return this.zzh.zzb();
    }

    public final zzbvt zzc() {
        return this.zzj;
    }

    public final zzfbt zzd() {
        return this.zzl;
    }

    public final boolean zze() {
        return this.zzi.zzg();
    }

    public final boolean zzf() {
        return this.zzm;
    }

    public final boolean zzg() {
        zzcfi zzcfi = (zzcfi) this.zzd.get();
        if (zzcfi == null || zzcfi.zzaB()) {
            return false;
        }
        return true;
    }

    public final boolean zzh(boolean z10, @Nullable Activity activity) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzaB)).booleanValue()) {
            zzt.zzp();
            if (zzs.zzD(this.zzc)) {
                zzcaa.zzj("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://googlemobileadssdk.page.link/admob-interstitial-policies");
                this.zzg.zzb();
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzaC)).booleanValue()) {
                    this.zzk.zza(this.zza.zzb.zzb.zzb);
                }
                return false;
            }
        }
        if (this.zzm) {
            zzcaa.zzj("The rewarded ad have been showed.");
            this.zzg.zza(zzfdb.zzd(10, (String) null, (zze) null));
            return false;
        }
        this.zzm = true;
        this.zzf.zzb();
        Context context = activity;
        if (activity == null) {
            context = this.zzc;
        }
        try {
            this.zze.zza(z10, context, this.zzg);
            this.zzf.zza();
            return true;
        } catch (zzdfx e10) {
            this.zzg.zzc(e10);
            return false;
        }
    }
}
