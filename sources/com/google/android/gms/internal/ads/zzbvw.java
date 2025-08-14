package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzdd;
import com.google.android.gms.ads.internal.client.zzdg;
import com.google.android.gms.ads.internal.client.zzdn;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.dynamic.IObjectWrapper;

public interface zzbvw extends IInterface {
    Bundle zzb() throws RemoteException;

    zzdn zzc() throws RemoteException;

    zzbvt zzd() throws RemoteException;

    String zze() throws RemoteException;

    void zzf(zzl zzl, zzbwd zzbwd) throws RemoteException;

    void zzg(zzl zzl, zzbwd zzbwd) throws RemoteException;

    void zzh(boolean z10) throws RemoteException;

    void zzi(zzdd zzdd) throws RemoteException;

    void zzj(zzdg zzdg) throws RemoteException;

    void zzk(zzbvz zzbvz) throws RemoteException;

    void zzl(zzbwk zzbwk) throws RemoteException;

    void zzm(IObjectWrapper iObjectWrapper) throws RemoteException;

    void zzn(IObjectWrapper iObjectWrapper, boolean z10) throws RemoteException;

    boolean zzo() throws RemoteException;

    void zzp(zzbwe zzbwe) throws RemoteException;
}
