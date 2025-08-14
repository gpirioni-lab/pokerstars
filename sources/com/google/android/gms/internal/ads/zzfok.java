package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class zzfok implements OnCompleteListener {
    public final /* synthetic */ zzfol zza;

    public /* synthetic */ zzfok(zzfol zzfol) {
        this.zza = zzfol;
    }

    public final void onComplete(Task task) {
        zzfol zzfol = this.zza;
        if (task.isCanceled()) {
            zzfol.cancel(false);
        } else if (task.isSuccessful()) {
            zzfol.zzc(task.getResult());
        } else {
            Exception exception = task.getException();
            if (exception != null) {
                zzfol.zzd(exception);
                return;
            }
            throw new IllegalStateException();
        }
    }
}
