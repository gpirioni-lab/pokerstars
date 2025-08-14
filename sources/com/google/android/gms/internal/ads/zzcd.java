package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.IOException;

public class zzcd extends IOException {
    public final boolean zza;
    public final int zzb;

    protected zzcd(@Nullable String str, @Nullable Throwable th2, boolean z10, int i10) {
        super(str, th2);
        this.zza = z10;
        this.zzb = i10;
    }

    public static zzcd zza(@Nullable String str, @Nullable Throwable th2) {
        return new zzcd(str, th2, true, 1);
    }

    public static zzcd zzb(@Nullable String str, @Nullable Throwable th2) {
        return new zzcd(str, th2, true, 0);
    }

    public static zzcd zzc(@Nullable String str) {
        return new zzcd(str, (Throwable) null, false, 1);
    }

    @Nullable
    public final String getMessage() {
        String message = super.getMessage();
        boolean z10 = this.zza;
        int i10 = this.zzb;
        return message + "{contentIsMalformed=" + z10 + ", dataType=" + i10 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
