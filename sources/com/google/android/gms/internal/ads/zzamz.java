package com.google.android.gms.internal.ads;

import java.io.IOException;

public final class zzamz extends zzgye {
    private static final zzgyl zza = zzgyl.zzb(zzamz.class);

    public zzamz(zzgyf zzgyf, zzamy zzamy) throws IOException {
        zzf(zzgyf, zzgyf.zzc(), zzamy);
    }

    public final void close() throws IOException {
    }

    public final String toString() {
        String obj = this.zzd.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(obj).length() + 7);
        sb2.append("model(");
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
