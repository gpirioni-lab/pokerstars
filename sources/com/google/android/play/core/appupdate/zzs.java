package com.google.android.play.core.appupdate;

import android.content.Context;
import java.io.File;

final class zzs {
    private final Context zza;

    zzs(Context context) {
        this.zza = context;
    }

    private static long zzb(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        long j10 = 0;
        if (listFiles != null) {
            for (File zzb : listFiles) {
                j10 += zzb(zzb);
            }
        }
        return j10;
    }

    /* access modifiers changed from: package-private */
    public final long zza() {
        return zzb(new File(this.zza.getFilesDir(), "assetpacks"));
    }
}
