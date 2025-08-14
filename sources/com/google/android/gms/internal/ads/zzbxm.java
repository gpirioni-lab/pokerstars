package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.common.util.Clock;

final class zzbxm extends zzbyg {
    private final Clock zzb;
    private final zzbxm zzc = this;
    private final zzgzg zzd;
    private final zzgzg zze;
    private final zzgzg zzf;
    private final zzgzg zzg;
    private final zzgzg zzh;
    private final zzgzg zzi;
    private final zzgzg zzj;
    private final zzgzg zzk;

    /* synthetic */ zzbxm(Context context, Clock clock, zzg zzg2, zzbyf zzbyf, zzbxl zzbxl) {
        this.zzb = clock;
        zzgyt zza = zzgyu.zza(context);
        this.zzd = zza;
        zzgyt zza2 = zzgyu.zza(zzg2);
        this.zze = zza2;
        zzgyt zza3 = zzgyu.zza(zzbyf);
        this.zzf = zza3;
        this.zzg = zzgys.zzc(new zzbxe(zza, zza2, zza3));
        zzgyt zza4 = zzgyu.zza(clock);
        this.zzh = zza4;
        zzgzg zzc2 = zzgys.zzc(new zzbxg(zza4, zza2, zza3));
        this.zzi = zzc2;
        zzbxi zzbxi = new zzbxi(zza4, zzc2);
        this.zzj = zzbxi;
        this.zzk = zzgys.zzc(new zzbyl(zza, zzbxi));
    }

    /* access modifiers changed from: package-private */
    public final zzbxd zza() {
        return (zzbxd) this.zzg.zzb();
    }

    /* access modifiers changed from: package-private */
    public final zzbxh zzb() {
        return new zzbxh(this.zzb, (zzbxf) this.zzi.zzb());
    }

    /* access modifiers changed from: package-private */
    public final zzbyk zzc() {
        return (zzbyk) this.zzk.zzb();
    }
}
