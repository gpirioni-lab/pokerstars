package com.google.android.gms.internal.wallet;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zzw extends zzx {
    private final TaskCompletionSource<Boolean> zzes;

    zzw(TaskCompletionSource<Boolean> taskCompletionSource) {
        this.zzes = taskCompletionSource;
    }

    public final void zza(int i10, boolean z10, Bundle bundle) {
        TaskUtil.setResultOrApiException(new Status(i10), Boolean.valueOf(z10), this.zzes);
    }

    public final void zza(Status status, boolean z10, Bundle bundle) {
        TaskUtil.setResultOrApiException(status, Boolean.valueOf(z10), this.zzes);
    }
}
