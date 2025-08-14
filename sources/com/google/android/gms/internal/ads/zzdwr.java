package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.zzaz;

public final class zzdwr extends zzbui {
    final /* synthetic */ zzdws zza;

    protected zzdwr(zzdws zzdws) {
        this.zza = zzdws;
    }

    public final void zze(zzaz zzaz) {
        this.zza.zza.zzd(zzaz.zza());
    }

    public final void zzf(ParcelFileDescriptor parcelFileDescriptor) {
        this.zza.zza.zzc(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
    }
}
