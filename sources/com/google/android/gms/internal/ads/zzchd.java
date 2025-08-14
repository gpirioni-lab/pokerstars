package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzcd;
import com.google.android.gms.ads.internal.util.zzd;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.ads.nonagon.signalgeneration.zzaa;
import com.google.android.gms.ads.nonagon.signalgeneration.zzc;
import com.google.android.gms.ads.nonagon.signalgeneration.zzg;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

public abstract class zzchd implements zzcmp {
    private static zzchd zza;

    private static synchronized zzchd zzD(Context context, zzbof zzbof, int i10, boolean z10, int i11, zzcih zzcih) {
        synchronized (zzchd.class) {
            zzchd zzchd = zza;
            if (zzchd != null) {
                return zzchd;
            }
            zzbbr.zza(context);
            zzfcu zzd = zzfcu.zzd(context);
            zzcag zzc = zzd.zzc(233012000, false, i11);
            zzd.zzf(zzbof);
            zzcjv zzcjv = new zzcjv((zzcju) null);
            zzche zzche = new zzche();
            zzche.zzd(zzc);
            zzche.zzc(context);
            zzcjv.zzb(new zzchg(zzche, (zzchf) null));
            zzcjv.zzc(new zzcli(zzcih));
            zzchd zza2 = zzcjv.zza();
            zzt.zzo().zzs(context, zzc);
            zzt.zzc().zzi(context);
            zzt.zzp().zzj(context);
            zzt.zzp().zzi(context);
            zzd.zza(context);
            zzt.zzb().zzd(context);
            zzt.zzv().zzb(context);
            zza2.zza().zzc();
            zzbyg.zzd(context);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzgb)).booleanValue()) {
                if (!((Boolean) zzba.zzc().zzb(zzbbr.zzav)).booleanValue()) {
                    zzaxe zzaxe = new zzaxe(new zzaxk(context));
                    zzeba zzeba = new zzeba(new zzeaw(context), zza2.zzA());
                    zzt.zzp();
                    new zzebw(context, zzc, zzaxe, zzeba, UUID.randomUUID().toString(), zza2.zzy()).zzb(zzt.zzo().zzh().zzQ());
                }
            }
            zza = zza2;
            return zza2;
        }
    }

    public static zzchd zzb(Context context, zzbof zzbof, int i10) {
        return zzD(context, zzbof, 233012000, false, i10, new zzcih());
    }

    public abstract zzfyo zzA();

    public abstract Executor zzB();

    public abstract ScheduledExecutorService zzC();

    public abstract zzcd zza();

    public abstract zzcls zzc();

    public abstract zzcpp zzd();

    public abstract zzcqy zze();

    public abstract zzcyx zzf();

    public abstract zzdfp zzg();

    public abstract zzdgl zzh();

    public abstract zzdnu zzi();

    public abstract zzdsp zzj();

    public abstract zzdue zzk();

    public abstract zzduy zzl();

    public abstract zzecs zzm();

    public abstract zzc zzn();

    public abstract zzg zzo();

    public abstract zzaa zzp();

    public final zzeth zzq(zzbun zzbun, int i10) {
        return zzr(new zzevj(zzbun, i10));
    }

    /* access modifiers changed from: protected */
    public abstract zzeth zzr(zzevj zzevj);

    public abstract zzewe zzs();

    public abstract zzexs zzt();

    public abstract zzezj zzu();

    public abstract zzfax zzv();

    public abstract zzfcn zzw();

    public abstract zzfcx zzx();

    public abstract zzfgo zzy();

    public abstract zzfhu zzz();
}
