package com.google.android.gms.internal.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.CreateWalletObjectsRequest;
import com.google.android.gms.wallet.Wallet;

final class zzac extends Wallet.zzb {
    private final /* synthetic */ int val$requestCode;
    private final /* synthetic */ CreateWalletObjectsRequest zzeh;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzac(zzaa zzaa, GoogleApiClient googleApiClient, CreateWalletObjectsRequest createWalletObjectsRequest, int i10) {
        super(googleApiClient);
        this.zzeh = createWalletObjectsRequest;
        this.val$requestCode = i10;
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        doExecute((zzv) anyClient);
    }

    /* access modifiers changed from: protected */
    public final void zza(zzv zzv) {
        zzv.zza(this.zzeh, this.val$requestCode);
        setResult(Status.RESULT_SUCCESS);
    }
}
