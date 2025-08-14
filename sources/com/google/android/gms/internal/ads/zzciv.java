package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

final class zzciv extends zzety {
    private final zzetm zza;
    private final zzciz zzb;
    private final zzciv zzc = this;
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

    /* synthetic */ zzciv(zzciz zzciz, zzetm zzetm, zzciu zzciu) {
        this.zzb = zzciz;
        this.zza = zzetm;
        this.zzd = zzgys.zzc(new zzfhs(zzciz.zzG));
        zzetu zzetu = new zzetu(zzetm);
        this.zze = zzetu;
        zzgzg zzc2 = zzgys.zzc(zzdqg.zza());
        this.zzf = zzc2;
        zzgzg zzc3 = zzgys.zzc(zzdqe.zza());
        this.zzg = zzc3;
        zzgzg zzc4 = zzgys.zzc(zzdqi.zza());
        this.zzh = zzc4;
        zzgzg zzc5 = zzgys.zzc(zzdqk.zza());
        this.zzi = zzc5;
        zzgyw zzc6 = zzgyx.zzc(4);
        zzc6.zzb(zzffy.GMS_SIGNALS, zzc2);
        zzc6.zzb(zzffy.BUILD_URL, zzc3);
        zzc6.zzb(zzffy.HTTP, zzc4);
        zzc6.zzb(zzffy.PRE_PROCESS, zzc5);
        zzgyx zzc7 = zzc6.zzc();
        this.zzj = zzc7;
        zzgzg zzc8 = zzgys.zzc(new zzdql(zzetu, zzciz.zzg, zzfez.zza(), zzc7));
        this.zzk = zzc8;
        zzgzd zza2 = zzgze.zza(0, 1);
        zza2.zza(zzc8);
        zzgze zzc9 = zza2.zzc();
        this.zzl = zzc9;
        zzfgh zzfgh = new zzfgh(zzc9);
        this.zzm = zzfgh;
        this.zzn = zzgys.zzc(new zzfgg(zzfez.zza(), zzciz.zzm, zzfgh));
    }

    public final zzesm zza() {
        Context zza2 = this.zzb.zza.zza();
        zzgzb.zzb(zza2);
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        zzbyx zzbyx = new zzbyx();
        zzgzb.zzb(zzfyo);
        zzesj zza3 = zzevs.zza(new zzeuw(zzbyx, zzfyo, zzetn.zza(this.zza)), zzeql.zza(), (ScheduledExecutorService) this.zzb.zzm.zzb(), 0);
        Context zza4 = this.zzb.zza.zza();
        zzgzb.zzb(zza4);
        zzesj zzb2 = zzevs.zzb(new zzevg(new zzbsg(), (ScheduledExecutorService) this.zzb.zzm.zzb(), zza4), (ScheduledExecutorService) this.zzb.zzm.zzb());
        zzbza zzbza = new zzbza();
        Context zza5 = this.zzb.zza.zza();
        zzgzb.zzb(zza5);
        zzgzb.zzb(zzfyo);
        zzesj zza6 = zzevt.zza(zzetg.zza(zzbza, zza5, (ScheduledExecutorService) this.zzb.zzm.zzb(), zzfyo, zzeto.zza(this.zza), zzetq.zza(this.zza), zzetr.zza(this.zza)), (ScheduledExecutorService) this.zzb.zzm.zzb());
        zzgzb.zzb(zzfyo);
        zzesj zzc2 = zzevs.zzc(new zzewb(zzfyo), (ScheduledExecutorService) this.zzb.zzm.zzb());
        zzevq zzevq = zzevq.zza;
        Context zza7 = this.zzb.zza.zza();
        zzgzb.zzb(zza7);
        String zza8 = zzetn.zza(this.zza);
        zzgzb.zzb(zzfyo);
        zzeua zzeua = new zzeua((zzbup) null, zza7, zza8, zzfyo);
        Object[] objArr = new zzesj[6];
        zzawt zzawt = new zzawt();
        zzgzb.zzb(zzfyo);
        Context zza9 = this.zzb.zza.zza();
        zzgzb.zzb(zza9);
        objArr[0] = new zzeup(zzawt, zzfyo, zza9);
        zzbbc zzbbc = new zzbbc();
        zzgzb.zzb(zzfyo);
        objArr[1] = new zzeva(zzbbc, zzfyo, zzetp.zza(this.zza));
        zzbza zzbza2 = new zzbza();
        zzgzb.zzb(zzfyo);
        objArr[2] = new zzetk(zzbza2, zzfyo, zzets.zza(this.zza), zzett.zza(this.zza), zzeto.zza(this.zza));
        zzbza zzbza3 = new zzbza();
        int zza10 = zzeto.zza(this.zza);
        Context zza11 = this.zzb.zza.zza();
        zzgzb.zzb(zza11);
        zzgzb.zzb(zzfyo);
        Object[] objArr2 = objArr;
        zzeua zzeua2 = zzeua;
        objArr2[3] = new zzeul(zzbza3, zza10, zza11, (zzbzj) this.zzb.zzah.zzb(), (ScheduledExecutorService) this.zzb.zzm.zzb(), zzfyo, zzetn.zza(this.zza));
        objArr2[4] = (zzesj) this.zzb.zzaJ.zzb();
        zzgzb.zzb(zzfyo);
        objArr2[5] = zzeuh.zza(zzetn.zza(this.zza), new zzawh(), (zzbzj) this.zzb.zzah.zzb(), (ScheduledExecutorService) this.zzb.zzm.zzb(), zzfyo);
        return new zzesm(zza2, zzfyo, zzfui.zzp(zza3, zzb2, zza6, zzc2, zzevq, zzeua2, objArr2), (zzfhr) this.zzd.zzb(), (zzdrh) this.zzb.zzZ.zzb());
    }

    public final zzfge zzb() {
        return (zzfge) this.zzn.zzb();
    }
}
