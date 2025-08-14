package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus;
import java.util.ArrayList;
import java.util.List;

public abstract class SplitInstallSessionState {
    public static SplitInstallSessionState create(int i10, @SplitInstallSessionStatus int i11, @SplitInstallErrorCode int i12, long j10, long j11, List<String> list, List<String> list2) {
        if (i11 != 8) {
            return new zza(i10, i11, i12, j10, j11, list, list2, (PendingIntent) null, (List) null);
        }
        throw new IllegalArgumentException("REQUIRES_USER_CONFIRMATION state not supported.");
    }

    public static SplitInstallSessionState zzd(Bundle bundle) {
        return new zza(bundle.getInt("session_id"), bundle.getInt("status"), bundle.getInt("error_code"), bundle.getLong("bytes_downloaded"), bundle.getLong("total_bytes_to_download"), bundle.getStringArrayList("module_names"), bundle.getStringArrayList("languages"), (PendingIntent) bundle.getParcelable("user_confirmation_intent"), bundle.getParcelableArrayList("split_file_intents"));
    }

    public abstract long bytesDownloaded();

    @SplitInstallErrorCode
    public abstract int errorCode();

    public boolean hasTerminalStatus() {
        int status = status();
        return status == 0 || status == 5 || status == 6 || status == 7;
    }

    @NonNull
    public List<String> languages() {
        return zza() != null ? new ArrayList(zza()) : new ArrayList();
    }

    @NonNull
    public List<String> moduleNames() {
        if (zzb() != null) {
            return new ArrayList(zzb());
        }
        return new ArrayList();
    }

    @Deprecated
    @Nullable
    public abstract PendingIntent resolutionIntent();

    public abstract int sessionId();

    @SplitInstallSessionStatus
    public abstract int status();

    public abstract long totalBytesToDownload();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract List zza();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract List zzb();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract List zzc();
}
