package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzdp;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.dynamic.IObjectWrapper;

public final class zzbqa extends zzatv implements zzbqc {
    zzbqa(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    public final zzdq zze() throws RemoteException {
        Parcel zzbg = zzbg(5, zza());
        zzdq zzb = zzdp.zzb(zzbg.readStrongBinder());
        zzbg.recycle();
        return zzb;
    }

    public final zzbqq zzf() throws RemoteException {
        Parcel zzbg = zzbg(2, zza());
        zzbqq zzbqq = (zzbqq) zzatx.zza(zzbg, zzbqq.CREATOR);
        zzbg.recycle();
        return zzbqq;
    }

    public final zzbqq zzg() throws RemoteException {
        Parcel zzbg = zzbg(3, zza());
        zzbqq zzbqq = (zzbqq) zzatx.zza(zzbg, zzbqq.CREATOR);
        zzbg.recycle();
        return zzbqq;
    }

    public final void zzh(IObjectWrapper iObjectWrapper, String str, Bundle bundle, Bundle bundle2, zzq zzq, zzbqf zzbqf) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, iObjectWrapper);
        zza.writeString(str);
        zzatx.zzd(zza, bundle);
        zzatx.zzd(zza, bundle2);
        zzatx.zzd(zza, zzq);
        zzatx.zzf(zza, zzbqf);
        zzbh(1, zza);
    }

    public final void zzi(String str, String str2, zzl zzl, IObjectWrapper iObjectWrapper, zzbpn zzbpn, zzbol zzbol) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zzatx.zzd(zza, zzl);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbpn);
        zzatx.zzf(zza, zzbol);
        zzbh(23, zza);
    }

    public final void zzj(String str, String str2, zzl zzl, IObjectWrapper iObjectWrapper, zzbpq zzbpq, zzbol zzbol, zzq zzq) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zzatx.zzd(zza, zzl);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbpq);
        zzatx.zzf(zza, zzbol);
        zzatx.zzd(zza, zzq);
        zzbh(13, zza);
    }

    public final void zzk(String str, String str2, zzl zzl, IObjectWrapper iObjectWrapper, zzbpq zzbpq, zzbol zzbol, zzq zzq) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zzatx.zzd(zza, zzl);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbpq);
        zzatx.zzf(zza, zzbol);
        zzatx.zzd(zza, zzq);
        zzbh(21, zza);
    }

    public final void zzl(String str, String str2, zzl zzl, IObjectWrapper iObjectWrapper, zzbpt zzbpt, zzbol zzbol) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zzatx.zzd(zza, zzl);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbpt);
        zzatx.zzf(zza, zzbol);
        zzbh(14, zza);
    }

    public final void zzm(String str, String str2, zzl zzl, IObjectWrapper iObjectWrapper, zzbpw zzbpw, zzbol zzbol) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zzatx.zzd(zza, zzl);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbpw);
        zzatx.zzf(zza, zzbol);
        zzbh(18, zza);
    }

    public final void zzn(String str, String str2, zzl zzl, IObjectWrapper iObjectWrapper, zzbpw zzbpw, zzbol zzbol, zzbek zzbek) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zzatx.zzd(zza, zzl);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbpw);
        zzatx.zzf(zza, zzbol);
        zzatx.zzd(zza, zzbek);
        zzbh(22, zza);
    }

    public final void zzo(String str, String str2, zzl zzl, IObjectWrapper iObjectWrapper, zzbpz zzbpz, zzbol zzbol) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zzatx.zzd(zza, zzl);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbpz);
        zzatx.zzf(zza, zzbol);
        zzbh(20, zza);
    }

    public final void zzp(String str, String str2, zzl zzl, IObjectWrapper iObjectWrapper, zzbpz zzbpz, zzbol zzbol) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zzatx.zzd(zza, zzl);
        zzatx.zzf(zza, iObjectWrapper);
        zzatx.zzf(zza, zzbpz);
        zzatx.zzf(zza, zzbol);
        zzbh(16, zza);
    }

    public final void zzq(String str) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zzbh(19, zza);
    }

    public final boolean zzr(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, iObjectWrapper);
        Parcel zzbg = zzbg(24, zza);
        boolean zzg = zzatx.zzg(zzbg);
        zzbg.recycle();
        return zzg;
    }

    public final boolean zzs(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, iObjectWrapper);
        Parcel zzbg = zzbg(15, zza);
        boolean zzg = zzatx.zzg(zzbg);
        zzbg.recycle();
        return zzg;
    }

    public final boolean zzt(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zza = zza();
        zzatx.zzf(zza, iObjectWrapper);
        Parcel zzbg = zzbg(17, zza);
        boolean zzg = zzatx.zzg(zzbg);
        zzbg.recycle();
        return zzg;
    }
}
