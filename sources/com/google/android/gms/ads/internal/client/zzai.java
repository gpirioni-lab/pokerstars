package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.h5.OnH5AdsEventListener;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbjm;
import com.google.android.gms.internal.ads.zzbjv;
import com.google.android.gms.internal.ads.zzbjz;
import com.google.android.gms.internal.ads.zzbof;
import com.google.android.gms.internal.ads.zzcad;
import com.google.android.gms.internal.ads.zzcae;

final class zzai extends zzax {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzbof zzb;
    final /* synthetic */ OnH5AdsEventListener zzc;

    zzai(zzaw zzaw, Context context, zzbof zzbof, OnH5AdsEventListener onH5AdsEventListener) {
        this.zza = context;
        this.zzb = zzbof;
        this.zzc = onH5AdsEventListener;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public final /* synthetic */ Object zza() {
        return new zzbjz();
    }

    public final /* bridge */ /* synthetic */ Object zzb(zzce zzce) throws RemoteException {
        return zzce.zzk(ObjectWrapper.wrap(this.zza), this.zzb, 233012000, new zzbjm(this.zzc));
    }

    @Nullable
    public final /* bridge */ /* synthetic */ Object zzc() throws RemoteException {
        try {
            return ((zzbjv) zzcae.zzb(this.zza, "com.google.android.gms.ads.DynamiteH5AdsManagerCreatorImpl", zzah.zza)).zze(ObjectWrapper.wrap(this.zza), this.zzb, 233012000, new zzbjm(this.zzc));
        } catch (RemoteException | zzcad | NullPointerException unused) {
            return null;
        }
    }
}
