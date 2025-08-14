package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzbof;
import com.google.android.gms.internal.ads.zzbtf;
import com.google.android.gms.internal.ads.zzbth;
import com.google.android.gms.internal.ads.zzcaa;
import com.google.android.gms.internal.ads.zzcad;
import com.google.android.gms.internal.ads.zzcae;

public final class zzk extends RemoteCreator {
    private zzbth zza;

    @VisibleForTesting
    public zzk() {
        super("com.google.android.gms.ads.AdManagerCreatorImpl");
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ Object getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
        if (queryLocalInterface instanceof zzbv) {
            return (zzbv) queryLocalInterface;
        }
        return new zzbv(iBinder);
    }

    @Nullable
    public final zzbu zza(Context context, zzq zzq, String str, zzbof zzbof, int i10) {
        zzbu zzbs;
        zzbu zzbs2;
        zzbbr.zza(context);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjH)).booleanValue()) {
            try {
                IBinder zze = ((zzbv) zzcae.zzb(context, "com.google.android.gms.ads.ChimeraAdManagerCreatorImpl", zzj.zza)).zze(ObjectWrapper.wrap(context), zzq, str, zzbof, 233012000, i10);
                if (zze == null) {
                    return null;
                }
                IInterface queryLocalInterface = zze.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                if (queryLocalInterface instanceof zzbu) {
                    zzbs2 = (zzbu) queryLocalInterface;
                } else {
                    zzbs2 = new zzbs(zze);
                }
                return zzbs2;
            } catch (RemoteException | zzcad | NullPointerException e10) {
                zzbth zza2 = zzbtf.zza(context);
                this.zza = zza2;
                zza2.zzf(e10, "AdManagerCreator.newAdManagerByDynamiteLoader");
                zzcaa.zzl("#007 Could not call remote method.", e10);
                return null;
            }
        } else {
            try {
                IBinder zze2 = ((zzbv) getRemoteCreatorInstance(context)).zze(ObjectWrapper.wrap(context), zzq, str, zzbof, 233012000, i10);
                if (zze2 == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = zze2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                if (queryLocalInterface2 instanceof zzbu) {
                    zzbs = (zzbu) queryLocalInterface2;
                } else {
                    zzbs = new zzbs(zze2);
                }
                return zzbs;
            } catch (RemoteException | RemoteCreator.RemoteCreatorException e11) {
                zzcaa.zzf("Could not create remote AdManager.", e11);
                return null;
            }
        }
    }
}
