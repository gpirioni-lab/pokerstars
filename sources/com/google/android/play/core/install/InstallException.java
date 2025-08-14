package com.google.android.play.core.install;

import com.google.android.play.core.install.model.InstallErrorCode;
import com.google.android.play.core.install.model.zza;
import com.google.android.play.core.tasks.zzj;

public class InstallException extends zzj {
    @InstallErrorCode
    private final int zza;

    public InstallException(@InstallErrorCode int i10) {
        super(String.format("Install Error(%d): %s", new Object[]{Integer.valueOf(i10), zza.zza(i10)}));
        if (i10 != 0) {
            this.zza = i10;
            return;
        }
        throw new IllegalArgumentException("errorCode should not be 0.");
    }

    @InstallErrorCode
    public int getErrorCode() {
        return this.zza;
    }
}
