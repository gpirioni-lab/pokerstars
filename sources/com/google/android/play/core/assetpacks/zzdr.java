package com.google.android.play.core.assetpacks;

import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;

public final class zzdr extends InputStream {
    private final Enumeration zza;
    @Nullable
    private InputStream zzb;

    public zzdr(Enumeration enumeration) throws IOException {
        this.zza = enumeration;
        zza();
    }

    public final void close() throws IOException {
        super.close();
        InputStream inputStream = this.zzb;
        if (inputStream != null) {
            inputStream.close();
            this.zzb = null;
        }
    }

    public final int read() throws IOException {
        while (true) {
            InputStream inputStream = this.zzb;
            if (inputStream == null) {
                return -1;
            }
            int read = inputStream.read();
            if (read != -1) {
                return read;
            }
            zza();
        }
    }

    /* access modifiers changed from: package-private */
    public final void zza() throws IOException {
        FileInputStream fileInputStream;
        InputStream inputStream = this.zzb;
        if (inputStream != null) {
            inputStream.close();
        }
        if (this.zza.hasMoreElements()) {
            fileInputStream = new FileInputStream((File) this.zza.nextElement());
        } else {
            fileInputStream = null;
        }
        this.zzb = fileInputStream;
    }

    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.zzb == null) {
            return -1;
        }
        bArr.getClass();
        if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
            throw new IndexOutOfBoundsException();
        } else if (i11 == 0) {
            return 0;
        } else {
            do {
                int read = this.zzb.read(bArr, i10, i11);
                if (read > 0) {
                    return read;
                }
                zza();
            } while (this.zzb != null);
            return -1;
        }
    }
}
