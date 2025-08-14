package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class zzfpz implements OnCompleteListener {
    public final /* synthetic */ zzfqi zza;
    public final /* synthetic */ TaskCompletionSource zzb;

    public /* synthetic */ zzfpz(zzfqi zzfqi, TaskCompletionSource taskCompletionSource) {
        this.zza = zzfqi;
        this.zzb = taskCompletionSource;
    }

    public final void onComplete(Task task) {
        this.zza.zzt(this.zzb, task);
    }
}
