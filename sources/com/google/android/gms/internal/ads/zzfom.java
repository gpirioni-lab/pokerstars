package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzfom {
    public static ListenableFuture zza(Task task) {
        zzfol zzfol = new zzfol(task);
        task.addOnCompleteListener(zzfyu.zzb(), new zzfok(zzfol));
        return zzfol;
    }
}
