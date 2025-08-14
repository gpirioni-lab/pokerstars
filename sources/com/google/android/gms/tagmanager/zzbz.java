package com.google.android.gms.tagmanager;

import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;

@VisibleForTesting
final class zzbz {
    private final long zza;
    private final long zzb;
    private String zzc;

    zzbz(long j10, long j11, long j12) {
        this.zza = j10;
        this.zzb = j12;
    }

    /* access modifiers changed from: package-private */
    public final long zza() {
        return this.zzb;
    }

    /* access modifiers changed from: package-private */
    public final long zzb() {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    public final String zzc() {
        return this.zzc;
    }

    /* access modifiers changed from: package-private */
    public final void zzd(String str) {
        if (str != null && !TextUtils.isEmpty(str.trim())) {
            this.zzc = str;
        }
    }
}
