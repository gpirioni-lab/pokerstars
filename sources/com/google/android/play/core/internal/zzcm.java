package com.google.android.play.core.internal;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

public abstract class zzcm implements Closeable {
    public abstract long zza();

    /* access modifiers changed from: protected */
    public abstract InputStream zzb(long j10, long j11) throws IOException;

    public final synchronized InputStream zzc() throws IOException {
        return zzb(0, zza());
    }
}
