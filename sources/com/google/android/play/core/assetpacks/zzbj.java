package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;

final class zzbj extends InputStream {
    private final InputStream zza;
    private long zzb;

    zzbj(InputStream inputStream, long j10) {
        this.zza = inputStream;
        this.zzb = j10;
    }

    public final void close() throws IOException {
        super.close();
        this.zza.close();
        this.zzb = 0;
    }

    public final int read() throws IOException {
        long j10 = this.zzb;
        if (j10 <= 0) {
            return -1;
        }
        this.zzb = j10 - 1;
        return this.zza.read();
    }

    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        long j10 = this.zzb;
        if (j10 <= 0) {
            return -1;
        }
        int read = this.zza.read(bArr, i10, (int) Math.min((long) i11, j10));
        if (read != -1) {
            this.zzb -= (long) read;
        }
        return read;
    }
}
