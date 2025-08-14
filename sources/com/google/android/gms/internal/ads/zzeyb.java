package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzeyb implements zzeyv {
    private final zzeyv zza;
    private final zzeyv zzb;
    private final zzfej zzc;
    private final String zzd;
    private zzcvp zze;
    private final Executor zzf;

    public zzeyb(zzeyv zzeyv, zzeyv zzeyv2, zzfej zzfej, String str, Executor executor) {
        this.zza = zzeyv;
        this.zzb = zzeyv2;
        this.zzc = zzfej;
        this.zzd = str;
        this.zzf = executor;
    }

    private final ListenableFuture zzg(zzfdw zzfdw, zzeyw zzeyw) {
        zzcvp zzcvp = zzfdw.zza;
        this.zze = zzcvp;
        if (zzfdw.zzc != null) {
            if (zzcvp.zzf() != null) {
                zzfdw.zzc.zzo().zzl(zzfdw.zza.zzf());
            }
            return zzfye.zzh(zzfdw.zzc);
        }
        zzcvp.zzb().zzl(zzfdw.zzb);
        return ((zzeyl) this.zza).zzb(zzeyw, (zzeyu) null, zzfdw.zza);
    }

    /* renamed from: zza */
    public final synchronized zzcvp zzd() {
        return this.zze;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzb(zzeyw zzeyw, zzeya zzeya, zzeyu zzeyu, zzcvp zzcvp, zzeyg zzeyg) throws Exception {
        if (zzeyg != null) {
            zzeya zzeya2 = new zzeya(zzeya.zza, zzeya.zzb, zzeya.zzc, zzeya.zzd, zzeya.zze, zzeya.zzf, zzeyg.zza);
            if (zzeyg.zzc != null) {
                this.zze = null;
                this.zzc.zze(zzeya2);
                return zzg(zzeyg.zzc, zzeyw);
            }
            ListenableFuture zza2 = this.zzc.zza(zzeya2);
            if (zza2 != null) {
                this.zze = null;
                return zzfye.zzn(zza2, new zzexx(this), this.zzf);
            }
            this.zzc.zze(zzeya2);
            zzeyw = new zzeyw(zzeyw.zzb, zzeyg.zzb);
        }
        ListenableFuture zzb2 = ((zzeyl) this.zza).zzb(zzeyw, zzeyu, zzcvp);
        this.zze = zzcvp;
        return zzb2;
    }

    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzeyw zzeyw, zzeyu zzeyu, Object obj) {
        return zzf(zzeyw, zzeyu, (zzcvp) null);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zze(zzfeg zzfeg) throws Exception {
        zzfei zzfei;
        if (zzfeg == null || zzfeg.zza == null || (zzfei = zzfeg.zzb) == null) {
            throw new zzdve(1, "Empty prefetch");
        }
        zzaxt zza2 = zzaxz.zza();
        zzaxr zza3 = zzaxs.zza();
        zza3.zzd(2);
        zza3.zzb(zzaxw.zzd());
        zza2.zza(zza3);
        zzfeg.zza.zza.zzb().zzc().zzm((zzaxz) zza2.zzal());
        return zzg(zzfeg.zza, ((zzeya) zzfei).zzb);
    }

    public final synchronized ListenableFuture zzf(zzeyw zzeyw, zzeyu zzeyu, zzcvp zzcvp) {
        zzeyw zzeyw2 = zzeyw;
        zzeyu zzeyu2 = zzeyu;
        synchronized (this) {
            zzcvo zza2 = zzeyu2.zza(zzeyw2.zzb);
            zza2.zza(new zzeyc(this.zzd));
            zzcvp zzcvp2 = (zzcvp) zza2.zzh();
            zzcvp2.zzg();
            zzcvp2.zzg();
            zzl zzl = zzcvp2.zzg().zzd;
            if (zzl.zzs == null) {
                if (zzl.zzx == null) {
                    zzfca zzg = zzcvp2.zzg();
                    zzeyu zzeyu3 = zzeyu;
                    zzeyw zzeyw3 = zzeyw;
                    ListenableFuture zzn = zzfye.zzn(zzfxv.zzu(((zzeyh) this.zzb).zzb(zzeyw2, zzeyu2, zzcvp2)), new zzexy(this, zzeyw, new zzeya(zzeyu3, zzeyw3, zzg.zzd, zzg.zzf, this.zzf, zzg.zzj, (zzfdx) null), zzeyu, zzcvp2), this.zzf);
                    return zzn;
                }
            }
            this.zze = zzcvp2;
            ListenableFuture zzb2 = ((zzeyl) this.zza).zzb(zzeyw2, zzeyu2, zzcvp2);
            return zzb2;
        }
    }
}
