package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

final class zzawx extends PushbackInputStream {
    final /* synthetic */ zzawy zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzawx(zzawy zzawy, InputStream inputStream, int i10) {
        super(inputStream, 1);
        this.zza = zzawy;
    }

    public final synchronized void close() throws IOException {
        zzaxa.zze(this.zza.zzc);
        super.close();
    }
}
