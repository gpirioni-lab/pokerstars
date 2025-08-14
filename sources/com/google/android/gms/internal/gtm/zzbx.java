package com.google.android.gms.internal.gtm;

import android.annotation.SuppressLint;
import android.content.Context;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.zzr;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;

@SuppressLint({"StaticFieldLeak"})
public final class zzbx {
    private static volatile zzbx zza;
    private final Context zzb;
    private final Context zzc;
    private final Clock zzd = DefaultClock.getInstance();
    private final zzcv zze = new zzcv(this);
    private final zzfd zzf;
    private final zzr zzg;
    private final zzbs zzh;
    private final zzda zzi;
    private final zzfv zzj;
    private final zzfj zzk;
    private final GoogleAnalytics zzl;
    private final zzcp zzm;
    private final zzbk zzn;
    private final zzch zzo;
    private final zzcz zzp;

    protected zzbx(zzby zzby) {
        Context zza2 = zzby.zza();
        Preconditions.checkNotNull(zza2, "Application context can't be null");
        Context zzb2 = zzby.zzb();
        Preconditions.checkNotNull(zzb2);
        this.zzb = zza2;
        this.zzc = zzb2;
        zzfd zzfd = new zzfd(this);
        zzfd.zzW();
        this.zzf = zzfd;
        zzfd zzm2 = zzm();
        String str = zzbv.zza;
        zzm2.zzL("Google Analytics " + str + " is starting up. To enable debug logging on a device run:\n  adb shell setprop log.tag.GAv4 DEBUG\n  adb logcat -s GAv4");
        zzfj zzfj = new zzfj(this);
        zzfj.zzW();
        this.zzk = zzfj;
        zzfv zzfv = new zzfv(this);
        zzfv.zzW();
        this.zzj = zzfv;
        zzbs zzbs = new zzbs(this, zzby);
        zzcp zzcp = new zzcp(this);
        zzbk zzbk = new zzbk(this);
        zzch zzch = new zzch(this);
        zzcz zzcz = new zzcz(this);
        zzr zzb3 = zzr.zzb(zza2);
        zzb3.zzj(new zzbw(this));
        this.zzg = zzb3;
        GoogleAnalytics googleAnalytics = new GoogleAnalytics(this);
        zzcp.zzW();
        this.zzm = zzcp;
        zzbk.zzW();
        this.zzn = zzbk;
        zzch.zzW();
        this.zzo = zzch;
        zzcz.zzW();
        this.zzp = zzcz;
        zzda zzda = new zzda(this);
        zzda.zzW();
        this.zzi = zzda;
        zzbs.zzW();
        this.zzh = zzbs;
        googleAnalytics.zzg();
        this.zzl = googleAnalytics;
        zzbs.zzm();
    }

    public static zzbx zzg(Context context) {
        Preconditions.checkNotNull(context);
        if (zza == null) {
            synchronized (zzbx.class) {
                if (zza == null) {
                    Clock instance = DefaultClock.getInstance();
                    long elapsedRealtime = instance.elapsedRealtime();
                    zzbx zzbx = new zzbx(new zzby(context));
                    zza = zzbx;
                    GoogleAnalytics.zzf();
                    long elapsedRealtime2 = instance.elapsedRealtime() - elapsedRealtime;
                    long longValue = ((Long) zzew.zzQ.zzb()).longValue();
                    if (elapsedRealtime2 > longValue) {
                        zzbx.zzm().zzS("Slow initialization (ms)", Long.valueOf(elapsedRealtime2), Long.valueOf(longValue));
                    }
                }
            }
        }
        return zza;
    }

    private static final void zzs(zzbu zzbu) {
        Preconditions.checkNotNull(zzbu, "Analytics service not created/initialized");
        Preconditions.checkArgument(zzbu.zzX(), "Analytics service not initialized");
    }

    public final Context zza() {
        return this.zzb;
    }

    public final Context zzb() {
        return this.zzc;
    }

    public final GoogleAnalytics zzc() {
        Preconditions.checkNotNull(this.zzl);
        Preconditions.checkArgument(this.zzl.zzj(), "Analytics instance not initialized");
        return this.zzl;
    }

    public final zzr zzd() {
        Preconditions.checkNotNull(this.zzg);
        return this.zzg;
    }

    public final zzbk zze() {
        zzs(this.zzn);
        return this.zzn;
    }

    public final zzbs zzf() {
        zzs(this.zzh);
        return this.zzh;
    }

    public final zzch zzh() {
        zzs(this.zzo);
        return this.zzo;
    }

    public final zzcp zzi() {
        zzs(this.zzm);
        return this.zzm;
    }

    public final zzcv zzj() {
        return this.zze;
    }

    public final zzcz zzk() {
        return this.zzp;
    }

    public final zzda zzl() {
        zzs(this.zzi);
        return this.zzi;
    }

    public final zzfd zzm() {
        zzs(this.zzf);
        return this.zzf;
    }

    public final zzfd zzn() {
        return this.zzf;
    }

    public final zzfj zzo() {
        zzs(this.zzk);
        return this.zzk;
    }

    public final zzfj zzp() {
        zzfj zzfj = this.zzk;
        if (zzfj == null || !zzfj.zzX()) {
            return null;
        }
        return zzfj;
    }

    public final zzfv zzq() {
        zzs(this.zzj);
        return this.zzj;
    }

    public final Clock zzr() {
        return this.zzd;
    }
}
