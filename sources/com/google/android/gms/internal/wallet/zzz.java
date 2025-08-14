package com.google.android.gms.internal.wallet;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.wallet.AutoResolvableVoidResult;
import com.google.android.gms.wallet.AutoResolveHelper;

final class zzz extends zzx {
    private final TaskCompletionSource<AutoResolvableVoidResult> zzes;

    public zzz(TaskCompletionSource<AutoResolvableVoidResult> taskCompletionSource) {
        this.zzes = taskCompletionSource;
    }

    public final void zza(int i10, Bundle bundle) {
        Status status;
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("com.google.android.gms.wallet.EXTRA_PENDING_INTENT");
        if (pendingIntent == null || i10 != 6) {
            status = new Status(i10);
        } else {
            status = new Status(i10, "Need to resolve PendingIntent", pendingIntent);
        }
        AutoResolveHelper.zza(status, new AutoResolvableVoidResult(), this.zzes);
    }
}
