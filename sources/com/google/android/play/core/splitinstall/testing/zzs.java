package com.google.android.play.core.splitinstall.testing;

import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import java.util.Collections;
import java.util.Map;

abstract class zzs {
    zzs() {
    }

    /* access modifiers changed from: package-private */
    public abstract zzs zza(@SplitInstallErrorCode int i10);

    /* access modifiers changed from: package-private */
    public abstract zzs zzb(Map map);

    /* access modifiers changed from: package-private */
    public abstract zzt zzc();

    /* access modifiers changed from: package-private */
    public abstract Map zzd();

    /* access modifiers changed from: package-private */
    public final zzt zze() {
        zzb(Collections.unmodifiableMap(zzd()));
        return zzc();
    }
}
