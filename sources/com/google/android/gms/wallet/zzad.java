package com.google.android.gms.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.internal.wallet.zzv;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zzad extends TaskApiCall<zzv, PaymentData> {
    private final /* synthetic */ PaymentDataRequest zzdu;

    zzad(PaymentsClient paymentsClient, PaymentDataRequest paymentDataRequest) {
        this.zzdu = paymentDataRequest;
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient, TaskCompletionSource taskCompletionSource) throws RemoteException {
        ((zzv) anyClient).zza(this.zzdu, (TaskCompletionSource<PaymentData>) taskCompletionSource);
    }
}
