package com.google.android.play.core.assetpacks;

final class zzck extends RuntimeException {
    final int zza;

    zzck(String str) {
        super(str);
        this.zza = -1;
    }

    zzck(String str, int i10) {
        super(str);
        this.zza = i10;
    }

    zzck(String str, Exception exc) {
        super(str, exc);
        this.zza = -1;
    }

    zzck(String str, Exception exc, int i10) {
        super(str, exc);
        this.zza = i10;
    }
}
