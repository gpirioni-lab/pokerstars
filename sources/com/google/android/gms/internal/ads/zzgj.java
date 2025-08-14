package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

public class zzgj extends IOException {
    public final int zza;

    public zzgj(int i10) {
        this.zza = i10;
    }

    public zzgj(@Nullable String str, int i10) {
        super(str);
        this.zza = i10;
    }

    public zzgj(@Nullable String str, @Nullable Throwable th2, int i10) {
        super(str, th2);
        this.zza = i10;
    }

    public zzgj(@Nullable Throwable th2, int i10) {
        super(th2);
        this.zza = i10;
    }
}
