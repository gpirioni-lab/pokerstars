package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.zzaz;

public final class zzdyx extends zzbuf {
    final /* synthetic */ zzdyy zza;

    protected zzdyx(zzdyy zzdyy) {
        this.zza = zzdyy;
    }

    public final void zze(zzaz zzaz) {
        this.zza.zza.zzd(zzaz.zza());
    }

    public final void zzf(ParcelFileDescriptor parcelFileDescriptor) {
        this.zza.zza.zzc(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
    }
}
