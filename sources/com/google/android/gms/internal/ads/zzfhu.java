package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class zzfhu implements Runnable {
    @VisibleForTesting
    public static final Object zza = new Object();
    @VisibleForTesting
    public static Boolean zzb;
    private static final Object zzc = new Object();
    private static final Object zzd = new Object();
    private final Context zze;
    private final zzcag zzf;
    private final zzfhz zzg = zzfic.zzc();
    private String zzh = "";
    private int zzi;
    private final zzdoz zzj;
    private final List zzk;
    private boolean zzl = false;
    private final zzead zzm;
    private final zzbuz zzn;

    public zzfhu(Context context, zzcag zzcag, zzdoz zzdoz, zzead zzead, zzbuz zzbuz) {
        this.zze = context;
        this.zzf = zzcag;
        this.zzj = zzdoz;
        this.zzm = zzead;
        this.zzn = zzbuz;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zziv)).booleanValue()) {
            this.zzk = zzs.zzd();
        } else {
            this.zzk = zzfud.zzl();
        }
    }

    public static boolean zza() {
        boolean booleanValue;
        boolean z10;
        synchronized (zza) {
            if (zzb == null) {
                if (!((Boolean) zzbdd.zzb.zze()).booleanValue()) {
                    zzb = Boolean.FALSE;
                } else {
                    if (Math.random() < ((Double) zzbdd.zza.zze()).doubleValue()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zzb = Boolean.valueOf(z10);
                }
            }
            booleanValue = zzb.booleanValue();
        }
        return booleanValue;
    }

    public final void run() {
        byte[] zzax;
        if (zza()) {
            Object obj = zzc;
            synchronized (obj) {
                if (this.zzg.zza() != 0) {
                    try {
                        synchronized (obj) {
                            zzax = ((zzfic) this.zzg.zzal()).zzax();
                            this.zzg.zzc();
                        }
                        new zzeac(this.zze, this.zzf.zza, this.zzn, Binder.getCallingUid()).zza(new zzeaa((String) zzba.zzc().zzb(zzbbr.zzip), SrvAppDelegateImpl.MILLIS_IN_MINUTE, new HashMap(), zzax, "application/x-protobuf", false));
                    } catch (Exception e10) {
                        if (!(e10 instanceof zzdve) || ((zzdve) e10).zza() != 3) {
                            zzt.zzo().zzt(e10, "CuiMonitor.sendCuiPing");
                        }
                    }
                }
            }
        }
    }

    public final void zzb(@Nullable zzfhk zzfhk) {
        zzcan.zza.zza(new zzfht(this, zzfhk));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzfhk zzfhk) {
        synchronized (zzd) {
            if (!this.zzl) {
                this.zzl = true;
                if (zza()) {
                    zzt.zzp();
                    this.zzh = zzs.zzn(this.zze);
                    this.zzi = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zze);
                    long intValue = (long) ((Integer) zzba.zzc().zzb(zzbbr.zziq)).intValue();
                    zzcan.zzd.scheduleAtFixedRate(this, intValue, intValue, TimeUnit.MILLISECONDS);
                }
            }
        }
        if (zza() && zzfhk != null) {
            synchronized (zzc) {
                if (this.zzg.zza() < ((Integer) zzba.zzc().zzb(zzbbr.zzir)).intValue()) {
                    zzfhw zza2 = zzfhx.zza();
                    zza2.zzt(zzfhk.zzl());
                    zza2.zzp(zzfhk.zzk());
                    zza2.zzg(zzfhk.zzb());
                    zza2.zzv(3);
                    zza2.zzm(this.zzf.zza);
                    zza2.zzb(this.zzh);
                    zza2.zzk(Build.VERSION.RELEASE);
                    zza2.zzq(Build.VERSION.SDK_INT);
                    zza2.zzu(zzfhk.zzn());
                    zza2.zzj(zzfhk.zza());
                    zza2.zze((long) this.zzi);
                    zza2.zzs(zzfhk.zzm());
                    zza2.zzc(zzfhk.zzd());
                    zza2.zzf(zzfhk.zzf());
                    zza2.zzh(zzfhk.zzg());
                    zza2.zzi(this.zzj.zzc(zzfhk.zzg()));
                    zza2.zzl(zzfhk.zzh());
                    zza2.zzd(zzfhk.zze());
                    zza2.zzr(zzfhk.zzj());
                    zza2.zzn(zzfhk.zzi());
                    zza2.zzo(zzfhk.zzc());
                    if (((Boolean) zzba.zzc().zzb(zzbbr.zziv)).booleanValue()) {
                        zza2.zza(this.zzk);
                    }
                    zzfhz zzfhz = this.zzg;
                    zzfia zza3 = zzfib.zza();
                    zza3.zza(zza2);
                    zzfhz.zzb(zza3);
                }
            }
        }
    }
}
