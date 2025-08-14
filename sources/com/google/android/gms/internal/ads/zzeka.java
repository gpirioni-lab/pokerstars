package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzbh;
import com.google.android.gms.ads.internal.client.zzbn;
import com.google.android.gms.ads.internal.client.zzbp;
import com.google.android.gms.ads.internal.client.zzcf;
import com.google.android.gms.ads.internal.client.zzq;

public final class zzeka extends zzbp {
    @VisibleForTesting
    final zzfby zza;
    @VisibleForTesting
    final zzdil zzb = new zzdil();
    private final Context zzc;
    private final zzchd zzd;
    private zzbh zze;

    public zzeka(zzchd zzchd, Context context, String str) {
        zzfby zzfby = new zzfby();
        this.zza = zzfby;
        this.zzd = zzchd;
        zzfby.zzs(str);
        this.zzc = context;
    }

    public final zzbn zze() {
        zzdin zzg = this.zzb.zzg();
        this.zza.zzB(zzg.zzi());
        this.zza.zzC(zzg.zzh());
        zzfby zzfby = this.zza;
        if (zzfby.zzg() == null) {
            zzfby.zzr(zzq.zzc());
        }
        return new zzekb(this.zzc, this.zzd, this.zza, zzg, this.zze);
    }

    public final void zzf(zzbfu zzbfu) {
        this.zzb.zza(zzbfu);
    }

    public final void zzg(zzbfx zzbfx) {
        this.zzb.zzb(zzbfx);
    }

    public final void zzh(String str, zzbgd zzbgd, @Nullable zzbga zzbga) {
        this.zzb.zzc(str, zzbgd, zzbga);
    }

    public final void zzi(zzblj zzblj) {
        this.zzb.zzd(zzblj);
    }

    public final void zzj(zzbgh zzbgh, zzq zzq) {
        this.zzb.zze(zzbgh);
        this.zza.zzr(zzq);
    }

    public final void zzk(zzbgk zzbgk) {
        this.zzb.zzf(zzbgk);
    }

    public final void zzl(zzbh zzbh) {
        this.zze = zzbh;
    }

    public final void zzm(AdManagerAdViewOptions adManagerAdViewOptions) {
        this.zza.zzq(adManagerAdViewOptions);
    }

    public final void zzn(zzbla zzbla) {
        this.zza.zzv(zzbla);
    }

    public final void zzo(zzbek zzbek) {
        this.zza.zzA(zzbek);
    }

    public final void zzp(PublisherAdViewOptions publisherAdViewOptions) {
        this.zza.zzD(publisherAdViewOptions);
    }

    public final void zzq(zzcf zzcf) {
        this.zza.zzQ(zzcf);
    }
}
