package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.google.android.play.core.splitinstall.model.zza;
import com.google.android.play.core.tasks.zzj;

public class SplitInstallException extends zzj {
    @SplitInstallErrorCode
    private final int zza;

    public SplitInstallException(@SplitInstallErrorCode int i10) {
        super(String.format("Split Install Error(%d): %s", new Object[]{Integer.valueOf(i10), zza.zzb(i10)}));
        if (i10 != 0) {
            this.zza = i10;
            return;
        }
        throw new IllegalArgumentException("errorCode should not be 0.");
    }

    @SplitInstallErrorCode
    public int getErrorCode() {
        return this.zza;
    }
}
