package com.google.android.play.core.tasks;

import androidx.annotation.Nullable;

public class NativeOnCompleteListener implements OnCompleteListener<Object> {
    private final long zza;
    private final int zzb;

    public NativeOnCompleteListener(long j10, int i10) {
        this.zza = j10;
        this.zzb = i10;
    }

    public native void nativeOnComplete(long j10, int i10, @Nullable Object obj, int i11);

    public void onComplete(Task<Object> task) {
        if (!task.isComplete()) {
            int i10 = this.zzb;
            StringBuilder sb2 = new StringBuilder(50);
            sb2.append("onComplete called for incomplete task: ");
            sb2.append(i10);
            throw new IllegalStateException(sb2.toString());
        } else if (task.isSuccessful()) {
            nativeOnComplete(this.zza, this.zzb, task.getResult(), 0);
        } else {
            Exception exception = task.getException();
            if (!(exception instanceof zzj)) {
                nativeOnComplete(this.zza, this.zzb, (Object) null, -100);
                return;
            }
            int errorCode = ((zzj) exception).getErrorCode();
            if (errorCode != 0) {
                nativeOnComplete(this.zza, this.zzb, (Object) null, errorCode);
                return;
            }
            int i11 = this.zzb;
            StringBuilder sb3 = new StringBuilder(51);
            sb3.append("TaskException has error code 0 on task: ");
            sb3.append(i11);
            throw new IllegalStateException(sb3.toString());
        }
    }
}
