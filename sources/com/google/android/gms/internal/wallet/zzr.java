package com.google.android.gms.internal.wallet;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.wallet.CreateWalletObjectsRequest;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentDataRequest;

public final class zzr extends zzb implements zzo {
    zzr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wallet.internal.IOwService");
    }

    public final void zza(CreateWalletObjectsRequest createWalletObjectsRequest, Bundle bundle, zzq zzq) throws RemoteException {
        Parcel obtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzd.zza(obtainAndWriteInterfaceToken, (Parcelable) createWalletObjectsRequest);
        zzd.zza(obtainAndWriteInterfaceToken, (Parcelable) bundle);
        zzd.zza(obtainAndWriteInterfaceToken, (IInterface) zzq);
        zza(6, obtainAndWriteInterfaceToken);
    }

    public final void zza(IsReadyToPayRequest isReadyToPayRequest, Bundle bundle, zzq zzq) throws RemoteException {
        Parcel obtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzd.zza(obtainAndWriteInterfaceToken, (Parcelable) isReadyToPayRequest);
        zzd.zza(obtainAndWriteInterfaceToken, (Parcelable) bundle);
        zzd.zza(obtainAndWriteInterfaceToken, (IInterface) zzq);
        zza(14, obtainAndWriteInterfaceToken);
    }

    public final void zza(PaymentDataRequest paymentDataRequest, Bundle bundle, zzq zzq) throws RemoteException {
        Parcel obtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzd.zza(obtainAndWriteInterfaceToken, (Parcelable) paymentDataRequest);
        zzd.zza(obtainAndWriteInterfaceToken, (Parcelable) bundle);
        zzd.zza(obtainAndWriteInterfaceToken, (IInterface) zzq);
        zza(19, obtainAndWriteInterfaceToken);
    }
}
