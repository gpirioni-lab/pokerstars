package com.google.android.gms.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.internal.wallet.zzv;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zzak extends TaskApiCall<zzv, AutoResolvableVoidResult> {
    private final /* synthetic */ CreateWalletObjectsRequest zzeh;

    zzak(WalletObjectsClient walletObjectsClient, CreateWalletObjectsRequest createWalletObjectsRequest) {
        this.zzeh = createWalletObjectsRequest;
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient, TaskCompletionSource taskCompletionSource) throws RemoteException {
        ((zzv) anyClient).zza(this.zzeh, (TaskCompletionSource<AutoResolvableVoidResult>) taskCompletionSource);
    }
}
