package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzbof;
import com.google.android.gms.internal.ads.zzbtf;
import com.google.android.gms.internal.ads.zzcad;
import com.google.android.gms.internal.ads.zzcae;

final class zzac extends zzax {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzbof zzb;

    zzac(zzaw zzaw, Context context, zzbof zzbof) {
        this.zza = context;
        this.zzb = zzbof;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final /* bridge */ /* synthetic */ Object zza() {
        zzaw.zzt(this.zza, "out_of_context_tester");
        return null;
    }

    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb(zzce zzce) throws RemoteException {
        IObjectWrapper wrap = ObjectWrapper.wrap(this.zza);
        zzbbr.zza(this.zza);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zziY)).booleanValue()) {
            return zzce.zzh(wrap, this.zzb, 233012000);
        }
        return null;
    }

    @Nullable
    public final /* bridge */ /* synthetic */ Object zzc() throws RemoteException {
        IObjectWrapper wrap = ObjectWrapper.wrap(this.zza);
        zzbbr.zza(this.zza);
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zziY)).booleanValue()) {
            return null;
        }
        try {
            return ((zzdk) zzcae.zzb(this.zza, "com.google.android.gms.ads.DynamiteOutOfContextTesterCreatorImpl", zzab.zza)).zze(wrap, this.zzb, 233012000);
        } catch (RemoteException | zzcad | NullPointerException e10) {
            zzbtf.zza(this.zza).zzf(e10, "ClientApiBroker.getOutOfContextTester");
            return null;
        }
    }
}
