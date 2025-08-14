package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import java.util.List;

public interface zzfk extends IInterface {
    zzam zza(zzo zzo) throws RemoteException;

    List<zzmh> zza(zzo zzo, Bundle bundle) throws RemoteException;

    @Nullable
    List<zznc> zza(zzo zzo, boolean z10) throws RemoteException;

    List<zzad> zza(@Nullable String str, @Nullable String str2, zzo zzo) throws RemoteException;

    List<zzad> zza(String str, @Nullable String str2, @Nullable String str3) throws RemoteException;

    List<zznc> zza(String str, @Nullable String str2, @Nullable String str3, boolean z10) throws RemoteException;

    List<zznc> zza(@Nullable String str, @Nullable String str2, boolean z10, zzo zzo) throws RemoteException;

    void zza(long j10, @Nullable String str, @Nullable String str2, String str3) throws RemoteException;

    void zza(Bundle bundle, zzo zzo) throws RemoteException;

    void zza(zzad zzad) throws RemoteException;

    void zza(zzad zzad, zzo zzo) throws RemoteException;

    void zza(zzbg zzbg, zzo zzo) throws RemoteException;

    void zza(zzbg zzbg, String str, @Nullable String str2) throws RemoteException;

    void zza(zznc zznc, zzo zzo) throws RemoteException;

    @Nullable
    byte[] zza(zzbg zzbg, String str) throws RemoteException;

    @Nullable
    String zzb(zzo zzo) throws RemoteException;

    void zzc(zzo zzo) throws RemoteException;

    void zzd(zzo zzo) throws RemoteException;

    void zze(zzo zzo) throws RemoteException;

    void zzf(zzo zzo) throws RemoteException;
}
