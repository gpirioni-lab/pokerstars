package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Set;

public class zzcqj {
    private final zzcsc zza;
    private final View zzb;
    private final zzfbf zzc;
    @Nullable
    private final zzcfi zzd;

    public zzcqj(View view, @Nullable zzcfi zzcfi, zzcsc zzcsc, zzfbf zzfbf) {
        this.zzb = view;
        this.zzd = zzcfi;
        this.zza = zzcsc;
        this.zzc = zzfbf;
    }

    public static final zzddo zzf(Context context, zzcag zzcag, zzfbe zzfbe, zzfca zzfca) {
        return new zzddo(new zzcqh(context, zzcag, zzfbe, zzfca), zzcan.zzf);
    }

    public static final Set zzg(zzcrt zzcrt) {
        return Collections.singleton(new zzddo(zzcrt, zzcan.zzf));
    }

    public static final zzddo zzh(zzcrr zzcrr) {
        return new zzddo(zzcrr, zzcan.zze);
    }

    public final View zza() {
        return this.zzb;
    }

    @Nullable
    public final zzcfi zzb() {
        return this.zzd;
    }

    public final zzcsc zzc() {
        return this.zza;
    }

    public zzcxu zzd(Set set) {
        return new zzcxu(set);
    }

    public final zzfbf zze() {
        return this.zzc;
    }
}
