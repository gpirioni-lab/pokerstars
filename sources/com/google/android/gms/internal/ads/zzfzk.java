package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

public final class zzfzk {
    private final OutputStream zza;

    private zzfzk(OutputStream outputStream) {
        this.zza = outputStream;
    }

    public static zzfzk zzb(OutputStream outputStream) {
        return new zzfzk(outputStream);
    }

    public final void zza(zzgnd zzgnd) throws IOException {
        try {
            zzgnd.zzaw(this.zza);
        } finally {
            this.zza.close();
        }
    }
}
