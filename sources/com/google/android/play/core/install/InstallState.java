package com.google.android.play.core.install;

import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.play.core.install.model.InstallErrorCode;
import com.google.android.play.core.install.model.InstallStatus;
import com.google.android.play.core.internal.zzag;

public abstract class InstallState {
    public static InstallState zza(@InstallStatus int i10, long j10, long j11, @InstallErrorCode int i11, @NonNull String str) {
        return new zza(i10, j10, j11, i11, str);
    }

    public static InstallState zzb(@NonNull Intent intent, @NonNull zzag zzag) {
        Intent intent2 = intent;
        zzag zzag2 = zzag;
        zzag2.zza("List of extras in received intent needed by fromUpdateIntent:", new Object[0]);
        zzag2.zza("Key: %s; value: %s", "install.status", Integer.valueOf(intent2.getIntExtra("install.status", 0)));
        zzag2.zza("Key: %s; value: %s", "error.code", Integer.valueOf(intent2.getIntExtra("error.code", 0)));
        return new zza(intent2.getIntExtra("install.status", 0), intent2.getLongExtra("bytes.downloaded", 0), intent2.getLongExtra("total.bytes.to.download", 0), intent2.getIntExtra("error.code", 0), intent2.getStringExtra("package.name"));
    }

    public abstract long bytesDownloaded();

    @InstallErrorCode
    public abstract int installErrorCode();

    @InstallStatus
    public abstract int installStatus();

    public abstract String packageName();

    public abstract long totalBytesToDownload();
}
