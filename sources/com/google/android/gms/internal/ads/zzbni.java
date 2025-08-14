package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.zzbb;

public final class zzbni {
    @VisibleForTesting
    static final zzbb zza = new zzbng();
    @VisibleForTesting
    static final zzbb zzb = new zzbnh();
    private final zzbmu zzc;

    public zzbni(Context context, zzcag zzcag, String str, zzfhu zzfhu) {
        this.zzc = new zzbmu(context, zzcag, str, zza, zzb, zzfhu);
    }

    public final zzbmy zza(String str, zzbnb zzbnb, zzbna zzbna) {
        return new zzbnm(this.zzc, str, zzbnb, zzbna);
    }

    public final zzbnr zzb() {
        return new zzbnr(this.zzc);
    }
}
