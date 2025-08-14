package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

final class zzcin extends zzeth {
    private final zzgzg zzA;
    private final zzgzg zzB;
    private final zzevj zza;
    private final zzciz zzb;
    private final zzcin zzc = this;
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
    private final zzgzg zzo;
    private final zzgzg zzp;
    private final zzgzg zzq;
    private final zzgzg zzr;
    private final zzgzg zzs;
    private final zzgzg zzt;
    private final zzgzg zzu;
    private final zzgzg zzv;
    private final zzgzg zzw;
    private final zzgzg zzx;
    private final zzgzg zzy;
    private final zzgzg zzz;

    /* synthetic */ zzcin(zzciz zzciz, zzevj zzevj, zzcim zzcim) {
        zzevj zzevj2 = zzevj;
        this.zzb = zzciz;
        this.zza = zzevj2;
        this.zzd = zzgys.zzc(new zzfhs(zzciz.zzG));
        zzevl zzevl = new zzevl(zzevj2);
        this.zze = zzevl;
        zzevm zzevm = new zzevm(zzevj2);
        this.zzf = zzevm;
        zzevo zzevo = new zzevo(zzevj2);
        this.zzg = zzevo;
        this.zzh = new zzetg(zzcmk.zza, zzciz.zzg, zzciz.zzm, zzfez.zza(), zzevl, zzevm, zzevo);
        zzevk zzevk = new zzevk(zzevj2);
        this.zzi = zzevk;
        this.zzj = new zzeuc(zzchy.zza, zzciz.zzg, zzevk, zzfez.zza());
        this.zzk = new zzeun(zzcmk.zza, zzevl, zzciz.zzg, zzciz.zzah, zzciz.zzm, zzfez.zza(), zzevk);
        this.zzl = new zzeur(zzcme.zza, zzfez.zza(), zzciz.zzg);
        this.zzm = new zzeuy(zzcmg.zza, zzfez.zza(), zzevk);
        this.zzn = new zzevi(zzcmi.zza, zzciz.zzm, zzciz.zzg);
        this.zzo = new zzewd(zzfez.zza());
        zzevn zzevn = new zzevn(zzevj2);
        this.zzp = zzevn;
        zzevk zzevk2 = zzevk;
        this.zzq = new zzevz(zzciz.zzah, zzevn, zzevo, zzcmm.zza, zzfez.zza(), zzevk2, zzciz.zzm);
        this.zzr = new zzeuh(zzevk2, zzcmc.zza, zzciz.zzah, zzciz.zzm, zzfez.zza());
        zzevp zzevp = new zzevp(zzevj2);
        this.zzs = zzevp;
        zzgzg zzc2 = zzgys.zzc(zzdqg.zza());
        this.zzt = zzc2;
        zzgzg zzc3 = zzgys.zzc(zzdqe.zza());
        this.zzu = zzc3;
        zzgzg zzc4 = zzgys.zzc(zzdqi.zza());
        this.zzv = zzc4;
        zzgzg zzc5 = zzgys.zzc(zzdqk.zza());
        this.zzw = zzc5;
        zzgyw zzc6 = zzgyx.zzc(4);
        zzc6.zzb(zzffy.GMS_SIGNALS, zzc2);
        zzc6.zzb(zzffy.BUILD_URL, zzc3);
        zzc6.zzb(zzffy.HTTP, zzc4);
        zzc6.zzb(zzffy.PRE_PROCESS, zzc5);
        zzgyx zzc7 = zzc6.zzc();
        this.zzx = zzc7;
        zzgzg zzc8 = zzgys.zzc(new zzdql(zzevp, zzciz.zzg, zzfez.zza(), zzc7));
        this.zzy = zzc8;
        zzgzd zza2 = zzgze.zza(0, 1);
        zza2.zza(zzc8);
        zzgze zzc9 = zza2.zzc();
        this.zzz = zzc9;
        zzfgh zzfgh = new zzfgh(zzc9);
        this.zzA = zzfgh;
        this.zzB = zzgys.zzc(new zzfgg(zzfez.zza(), zzciz.zzm, zzfgh));
    }

    private final zzetk zze() {
        zzbza zzbza = new zzbza();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        return new zzetk(zzbza, zzfyo, this.zza.zzd(), this.zza.zzb(), this.zza.zza());
    }

    private final zzeva zzf() {
        zzbbc zzbbc = new zzbbc();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        List zzf2 = this.zza.zzf();
        zzgzb.zzb(zzf2);
        return new zzeva(zzbbc, zzfyo, zzf2);
    }

    public final zzesm zza() {
        Context zza2 = this.zzb.zza.zza();
        Context context = zza2;
        zzgzb.zzb(zza2);
        zzbyx zzbyx = r1;
        zzbyx zzbyx2 = new zzbyx();
        zzbyy zzbyy = r1;
        zzbyy zzbyy2 = new zzbyy();
        Object zzb2 = this.zzb.zzaJ.zzb();
        zzetk zze2 = zze();
        zzeva zzf2 = zzf();
        zzgyn zza3 = zzgys.zza(this.zzh);
        zzgyn zza4 = zzgys.zza(this.zzj);
        zzgyn zza5 = zzgys.zza(this.zzk);
        zzgyn zza6 = zzgys.zza(this.zzl);
        zzgyn zza7 = zzgys.zza(this.zzm);
        zzgyn zza8 = zzgys.zza(this.zzn);
        zzgyn zza9 = zzgys.zza(this.zzo);
        zzgyn zza10 = zzgys.zza(this.zzq);
        zzgyn zza11 = zzgys.zza(this.zzr);
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        return zzevu.zza(context, zzbyx, zzbyy, zzb2, zze2, zzf2, zza3, zza4, zza5, zza6, zza7, zza8, zza9, zza10, zza11, zzfyo, (zzfhr) this.zzd.zzb(), (zzdrh) this.zzb.zzZ.zzb());
    }

    public final zzesm zzb() {
        Context zza2 = this.zzb.zza.zza();
        zzgzb.zzb(zza2);
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        zzbyx zzbyx = new zzbyx();
        zzgzb.zzb(zzfyo);
        String zzc2 = this.zza.zzc();
        zzgzb.zzb(zzc2);
        zzesj zza3 = zzevs.zza(new zzeuw(zzbyx, zzfyo, zzc2), zzeql.zza(), (ScheduledExecutorService) this.zzb.zzm.zzb(), -1);
        Context zza4 = this.zzb.zza.zza();
        zzgzb.zzb(zza4);
        zzesj zzb2 = zzevs.zzb(new zzevg(new zzbsg(), (ScheduledExecutorService) this.zzb.zzm.zzb(), zza4), (ScheduledExecutorService) this.zzb.zzm.zzb());
        zzbza zzbza = new zzbza();
        Context zza5 = this.zzb.zza.zza();
        zzgzb.zzb(zza5);
        zzgzb.zzb(zzfyo);
        zzevj zzevj = this.zza;
        zzesj zza6 = zzevt.zza(zzetg.zza(zzbza, zza5, (ScheduledExecutorService) this.zzb.zzm.zzb(), zzfyo, zzevj.zza(), zzevm.zzc(zzevj), zzevo.zzc(this.zza)), (ScheduledExecutorService) this.zzb.zzm.zzb());
        zzgzb.zzb(zzfyo);
        zzesj zzc3 = zzevs.zzc(new zzewb(zzfyo), (ScheduledExecutorService) this.zzb.zzm.zzb());
        zzevq zzevq = zzevq.zza;
        Context zza7 = this.zzb.zza.zza();
        zzgzb.zzb(zza7);
        String zzc4 = this.zza.zzc();
        zzgzb.zzb(zzc4);
        zzgzb.zzb(zzfyo);
        zzeua zzeua = new zzeua((zzbup) null, zza7, zzc4, zzfyo);
        zzesj[] zzesjArr = new zzesj[6];
        zzawt zzawt = new zzawt();
        zzgzb.zzb(zzfyo);
        Context zza8 = this.zzb.zza.zza();
        zzgzb.zzb(zza8);
        zzesjArr[0] = new zzeup(zzawt, zzfyo, zza8);
        zzesjArr[1] = zzf();
        zzesjArr[2] = zze();
        zzbza zzbza2 = new zzbza();
        int zza9 = this.zza.zza();
        Context zza10 = this.zzb.zza.zza();
        zzgzb.zzb(zza10);
        zzgzb.zzb(zzfyo);
        String zzc5 = this.zza.zzc();
        zzgzb.zzb(zzc5);
        zzesj[] zzesjArr2 = zzesjArr;
        zzeua zzeua2 = zzeua;
        zzesjArr2[3] = new zzeul(zzbza2, zza9, zza10, (zzbzj) this.zzb.zzah.zzb(), (ScheduledExecutorService) this.zzb.zzm.zzb(), zzfyo, zzc5);
        zzesjArr2[4] = (zzesj) this.zzb.zzaJ.zzb();
        String zzc6 = this.zza.zzc();
        zzgzb.zzb(zzc6);
        zzgzb.zzb(zzfyo);
        zzesjArr2[5] = zzeuh.zza(zzc6, new zzawh(), (zzbzj) this.zzb.zzah.zzb(), (ScheduledExecutorService) this.zzb.zzm.zzb(), zzfyo);
        return new zzesm(zza2, zzfyo, zzfui.zzp(zza3, zzb2, zza6, zzc3, zzevq, zzeua2, zzesjArr2), (zzfhr) this.zzd.zzb(), (zzdrh) this.zzb.zzZ.zzb());
    }

    public final zzfge zzc() {
        return (zzfge) this.zzB.zzb();
    }

    public final zzfhr zzd() {
        return (zzfhr) this.zzd.zzb();
    }
}
