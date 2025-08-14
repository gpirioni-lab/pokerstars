package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.zzbu;
import java.util.concurrent.Executor;

public final class zzegj implements zzedt {
    private final Context zza;
    private final zzdgm zzb;
    private final Executor zzc;

    public zzegj(Context context, zzdgm zzdgm, Executor executor) {
        this.zza = context;
        this.zzb = zzdgm;
        this.zzc = executor;
    }

    private static final boolean zzc(zzfbr zzfbr, int i10) {
        return zzfbr.zza.zza.zzg.contains(Integer.toString(i10));
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf, zzehf {
        zzdic zzdic;
        zzboq zzD = ((zzfcw) zzedq.zzb).zzD();
        zzbor zzE = ((zzfcw) zzedq.zzb).zzE();
        zzbou zzd = ((zzfcw) zzedq.zzb).zzd();
        if (zzd != null && zzc(zzfbr, 6)) {
            zzdic = zzdic.zzt(zzd);
        } else if (zzD != null && zzc(zzfbr, 6)) {
            zzdic = zzdic.zzai(zzD);
        } else if (zzD != null && zzc(zzfbr, 2)) {
            zzdic = zzdic.zzag(zzD);
        } else if (zzE != null && zzc(zzfbr, 6)) {
            zzdic = zzdic.zzaj(zzE);
        } else if (zzE == null || !zzc(zzfbr, 1)) {
            throw new zzehf(1, "No native ad mappers");
        } else {
            zzdic = zzdic.zzah(zzE);
        }
        if (zzfbr.zza.zza.zzg.contains(Integer.toString(zzdic.zzc()))) {
            zzdie zze = this.zzb.zze(new zzcst(zzfbr, zzfbe, zzedq.zza), new zzdio(zzdic), new zzdkf(zzE, zzD, zzd));
            ((zzefj) zzedq.zzc).zzc(zze.zzj());
            zze.zzd().zzo(new zzcns((zzfcw) zzedq.zzb), this.zzc);
            return zze.zza();
        }
        throw new zzehf(1, "No corresponding native ad listener");
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        zzfca zzfca = zzfbr.zza.zza;
        ((zzfcw) zzedq.zzb).zzp(this.zza, zzfbr.zza.zza.zzd, zzfbe.zzw.toString(), zzbu.zzl(zzfbe.zzt), (zzbol) zzedq.zzc, zzfca.zzi, zzfca.zzg);
    }
}
