package com.google.android.gms.internal.ads;

import java.io.File;
import java.security.GeneralSecurityException;

final class zzaqo implements zzfmx {
    final /* synthetic */ zzfkx zza;

    zzaqo(zzaqq zzaqq, zzfkx zzfkx) {
        this.zza = zzfkx;
    }

    public final boolean zza(File file) {
        try {
            return this.zza.zza(file);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
