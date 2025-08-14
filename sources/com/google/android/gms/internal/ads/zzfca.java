package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzcb;
import com.google.android.gms.ads.internal.client.zzcf;
import com.google.android.gms.ads.internal.client.zzfl;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.client.zzw;
import com.google.android.gms.ads.internal.util.zzs;
import java.util.ArrayList;
import java.util.List;

public final class zzfca {
    @Nullable
    public final zzfl zza;
    @Nullable
    public final zzbla zzb;
    @Nullable
    public final zzekx zzc;
    public final zzl zzd;
    public final zzq zze;
    public final String zzf;
    public final ArrayList zzg;
    public final ArrayList zzh;
    public final zzbek zzi;
    public final zzw zzj;
    public final int zzk;
    public final AdManagerAdViewOptions zzl;
    public final PublisherAdViewOptions zzm;
    public final zzcb zzn;
    public final zzfbn zzo;
    public final boolean zzp;
    public final boolean zzq;
    @Nullable
    public final zzcf zzr;

    /* synthetic */ zzfca(zzfby zzfby, zzfbz zzfbz) {
        zzfl zzfl;
        zzbek zzbek;
        this.zze = zzfby.zzb;
        this.zzf = zzfby.zzc;
        this.zzr = zzfby.zzs;
        int i10 = zzfby.zza.zza;
        long j10 = zzfby.zza.zzb;
        Bundle bundle = zzfby.zza.zzc;
        int i11 = zzfby.zza.zzd;
        List list = zzfby.zza.zze;
        boolean z10 = zzfby.zza.zzf;
        int i12 = zzfby.zza.zzg;
        boolean z11 = true;
        if (!zzfby.zza.zzh && !zzfby.zze) {
            z11 = false;
        }
        this.zzd = new zzl(i10, j10, bundle, i11, list, z10, i12, z11, zzfby.zza.zzi, zzfby.zza.zzj, zzfby.zza.zzk, zzfby.zza.zzl, zzfby.zza.zzm, zzfby.zza.zzn, zzfby.zza.zzo, zzfby.zza.zzp, zzfby.zza.zzq, zzfby.zza.zzr, zzfby.zza.zzs, zzfby.zza.zzt, zzfby.zza.zzu, zzfby.zza.zzv, zzs.zza(zzfby.zza.zzw), zzfby.zza.zzx);
        if (zzfby.zzd != null) {
            zzfl = zzfby.zzd;
        } else if (zzfby.zzh != null) {
            zzfl = zzfby.zzh.zzf;
        } else {
            zzfl = null;
        }
        this.zza = zzfl;
        this.zzg = zzfby.zzf;
        this.zzh = zzfby.zzg;
        if (zzfby.zzf == null) {
            zzbek = null;
        } else if (zzfby.zzh == null) {
            zzbek = new zzbek(new NativeAdOptions.Builder().build());
        } else {
            zzbek = zzfby.zzh;
        }
        this.zzi = zzbek;
        this.zzj = zzfby.zzi;
        this.zzk = zzfby.zzm;
        this.zzl = zzfby.zzj;
        this.zzm = zzfby.zzk;
        this.zzn = zzfby.zzl;
        this.zzb = zzfby.zzn;
        this.zzo = new zzfbn(zzfby.zzo, (zzfbm) null);
        this.zzp = zzfby.zzp;
        this.zzc = zzfby.zzq;
        this.zzq = zzfby.zzr;
    }

    @Nullable
    public final zzbgn zza() {
        PublisherAdViewOptions publisherAdViewOptions = this.zzm;
        if (publisherAdViewOptions == null && this.zzl == null) {
            return null;
        }
        if (publisherAdViewOptions != null) {
            return publisherAdViewOptions.zzb();
        }
        return this.zzl.zza();
    }

    public final boolean zzb() {
        return this.zzf.matches((String) zzba.zzc().zzb(zzbbr.zzcS));
    }
}
