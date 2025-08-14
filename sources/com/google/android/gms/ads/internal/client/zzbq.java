package com.google.android.gms.ads.internal.client;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.internal.ads.zzbek;
import com.google.android.gms.internal.ads.zzbfu;
import com.google.android.gms.internal.ads.zzbfx;
import com.google.android.gms.internal.ads.zzbga;
import com.google.android.gms.internal.ads.zzbgd;
import com.google.android.gms.internal.ads.zzbgh;
import com.google.android.gms.internal.ads.zzbgk;
import com.google.android.gms.internal.ads.zzbla;
import com.google.android.gms.internal.ads.zzblj;

public interface zzbq extends IInterface {
    zzbn zze() throws RemoteException;

    void zzf(zzbfu zzbfu) throws RemoteException;

    void zzg(zzbfx zzbfx) throws RemoteException;

    void zzh(String str, zzbgd zzbgd, @Nullable zzbga zzbga) throws RemoteException;

    void zzi(zzblj zzblj) throws RemoteException;

    void zzj(zzbgh zzbgh, zzq zzq) throws RemoteException;

    void zzk(zzbgk zzbgk) throws RemoteException;

    void zzl(zzbh zzbh) throws RemoteException;

    void zzm(AdManagerAdViewOptions adManagerAdViewOptions) throws RemoteException;

    void zzn(zzbla zzbla) throws RemoteException;

    void zzo(zzbek zzbek) throws RemoteException;

    void zzp(PublisherAdViewOptions publisherAdViewOptions) throws RemoteException;

    void zzq(zzcf zzcf) throws RemoteException;
}
