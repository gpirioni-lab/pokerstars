package com.google.android.gms.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.internal.wallet.zzv;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zzab extends TaskApiCall<zzv, Boolean> {
    private final /* synthetic */ IsReadyToPayRequest zzdp;

    zzab(PaymentsClient paymentsClient, IsReadyToPayRequest isReadyToPayRequest) {
        this.zzdp = isReadyToPayRequest;
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient, TaskCompletionSource taskCompletionSource) throws RemoteException {
        ((zzv) anyClient).zza(this.zzdp, (TaskCompletionSource<Boolean>) taskCompletionSource);
    }
}
