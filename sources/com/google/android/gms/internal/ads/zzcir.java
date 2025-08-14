package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;

final class zzcir extends zzetw {
    private final zzevc zza;
    private final zzciz zzb;
    private final zzcir zzc = this;
    private final zzgzg zzd;
    private final zzgzg zze;
    private final zzgzg zzf;
    private final zzgzg zzg;
    private final zzgzg zzh;
    private final zzgzg zzi;
    private final zzgzg zzj;
    private final zzgzg zzk;
    private final zzgzg zzl;
    private final zzgzg zzm;
    private final zzgzg zzn;

    /* synthetic */ zzcir(zzciz zzciz, zzevc zzevc, zzciq zzciq) {
        this.zzb = zzciz;
        this.zza = zzevc;
        zzeve zzeve = new zzeve(zzevc);
        this.zzd = zzeve;
        zzgzg zzc2 = zzgys.zzc(zzdqg.zza());
        this.zze = zzc2;
        zzgzg zzc3 = zzgys.zzc(zzdqe.zza());
        this.zzf = zzc3;
        zzgzg zzc4 = zzgys.zzc(zzdqi.zza());
        this.zzg = zzc4;
        zzgzg zzc5 = zzgys.zzc(zzdqk.zza());
        this.zzh = zzc5;
        zzgyw zzc6 = zzgyx.zzc(4);
        zzc6.zzb(zzffy.GMS_SIGNALS, zzc2);
        zzc6.zzb(zzffy.BUILD_URL, zzc3);
        zzc6.zzb(zzffy.HTTP, zzc4);
        zzc6.zzb(zzffy.PRE_PROCESS, zzc5);
        zzgyx zzc7 = zzc6.zzc();
        this.zzi = zzc7;
        zzgzg zzc8 = zzgys.zzc(new zzdql(zzeve, zzciz.zzg, zzfez.zza(), zzc7));
        this.zzj = zzc8;
        zzgzd zza2 = zzgze.zza(0, 1);
        zza2.zza(zzc8);
        zzgze zzc9 = zza2.zzc();
        this.zzk = zzc9;
        zzfgh zzfgh = new zzfgh(zzc9);
        this.zzl = zzfgh;
        this.zzm = zzgys.zzc(new zzfgg(zzfez.zza(), zzciz.zzm, zzfgh));
        this.zzn = zzgys.zzc(new zzfhs(zzciz.zzG));
    }

    public final zzesm zza() {
        Context zza2 = this.zzb.zza.zza();
        zzgzb.zzb(zza2);
        zzbyx zzbyx = new zzbyx();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        zzeuw zzeuw = new zzeuw(zzbyx, zzfyo, zzevd.zza(this.zza));
        zzgzb.zzb(zzfyo);
        HashSet hashSet = new HashSet();
        hashSet.add(new zzeqr(zzeuw, 0, (ScheduledExecutorService) this.zzb.zzm.zzb()));
        return new zzesm(zza2, zzfyo, hashSet, (zzfhr) this.zzn.zzb(), (zzdrh) this.zzb.zzZ.zzb());
    }

    public final zzfge zzb() {
        return (zzfge) this.zzm.zzb();
    }
}
