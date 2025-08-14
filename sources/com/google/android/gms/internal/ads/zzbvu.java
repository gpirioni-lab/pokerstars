package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzdd;
import com.google.android.gms.ads.internal.client.zzdg;
import com.google.android.gms.ads.internal.client.zzdm;
import com.google.android.gms.ads.internal.client.zzdn;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.dynamic.IObjectWrapper;

public final class zzbvu extends zzatv implements zzbvw {
    zzbvu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    public final Bundle zzb() throws RemoteException {
        Parcel zzbg = zzbg(9, zza());
        Bundle bundle = (Bundle) zzatx.zza(zzbg, Bundle.CREATOR);
        zzbg.recycle();
        return bundle;
    }

    public final zzdn zzc() throws RemoteException {
        Parcel zzbg = zzbg(12, zza());
        zzdn zzb = zzdm.zzb(zzbg.readStrongBinder());
        zzbg.recycle();
        return zzb;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.zzbvt zzd() throws android.os.RemoteException {
        /*
            r4 = this;
            android.os.Parcel r0 = r4.zza()
            r1 = 11
            android.os.Parcel r0 = r4.zzbg(r1, r0)
            android.os.IBinder r1 = r0.readStrongBinder()
            if (r1 != 0) goto L_0x0012
            r1 = 0
            goto L_0x0026
        L_0x0012:
            java.lang.String r2 = "com.google.android.gms.ads.internal.rewarded.client.IRewardItem"
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.zzbvt
            if (r3 == 0) goto L_0x0020
            r1 = r2
            com.google.android.gms.internal.ads.zzbvt r1 = (com.google.android.gms.internal.ads.zzbvt) r1
            goto L_0x0026
        L_0x0020:
            com.google.android.gms.internal.ads.zzbvr r2 = new com.google.android.gms.internal.ads.zzbvr
            r2.<init>(r1)
            r1 = r2
        L_0x0026:
            r0.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbvu.zzd():com.google.android.gms.internal.ads.zzbvt");
    }

    public final String zze() throws RemoteException {
        throw null;
    }

    public final void zzf(zzl zzl, zzbwd zzbwd) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzl);
        zzatx.zzf(zza, zzbwd);
        zzbh(1, zza);
    }

    public final void zzg(zzl zzl, zzbwd zzbwd) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzl);
        zzatx.zzf(zza, zzbwd);
        zzbh(14, zza);
    }

    public final void zzh(boolean z10) throws RemoteException {
        Parcel zza = zza();
        int i10 = zzatx.zza;
        zza.writeInt(z10 ? 1 : 0);
        zzbh(15, zza);
    }

    public final void zzi(zzdd zzdd) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzdd);
        zzbh(8, zza);
    }

    public final void zzj(zzdg zzdg) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzdg);
        zzbh(13, zza);
    }

    public final void zzk(zzbvz zzbvz) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, zzbvz);
        zzbh(2, zza);
    }

    public final void zzl(zzbwk zzbwk) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzd(zza, zzbwk);
        zzbh(7, zza);
    }

    public final void zzm(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, iObjectWrapper);
        zzbh(5, zza);
    }

    public final void zzn(IObjectWrapper iObjectWrapper, boolean z10) throws RemoteException {
        throw null;
    }

    public final boolean zzo() throws RemoteException {
        throw null;
    }

    public final void zzp(zzbwe zzbwe) throws RemoteException {
        throw null;
    }
}
