package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

public abstract class zzgyc extends zzgya {
    private int zza;

    protected zzgyc(String str) {
        super("mvhd");
    }

    public final int zzh() {
        if (!this.zzc) {
            zzg();
        }
        return this.zza;
    }

    /* access modifiers changed from: protected */
    public final long zzi(ByteBuffer byteBuffer) {
        this.zza = zzana.zzc(byteBuffer.get());
        zzana.zzd(byteBuffer);
        byteBuffer.get();
        return 4;
    }
}
