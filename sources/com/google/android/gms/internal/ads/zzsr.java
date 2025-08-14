package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

public final class zzsr implements zzrt {
    private final MediaCodec zza;
    @Nullable
    private ByteBuffer[] zzb;
    @Nullable
    private ByteBuffer[] zzc;

    /* synthetic */ zzsr(MediaCodec mediaCodec, zzsq zzsq) {
        this.zza = mediaCodec;
        if (zzfk.zza < 21) {
            this.zzb = mediaCodec.getInputBuffers();
            this.zzc = mediaCodec.getOutputBuffers();
        }
    }

    public final int zza() {
        return this.zza.dequeueInputBuffer(0);
    }

    public final int zzb(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.zza.dequeueOutputBuffer(bufferInfo, 0);
            if (dequeueOutputBuffer == -3) {
                if (zzfk.zza < 21) {
                    this.zzc = this.zza.getOutputBuffers();
                }
                dequeueOutputBuffer = -3;
                continue;
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    public final MediaFormat zzc() {
        return this.zza.getOutputFormat();
    }

    @Nullable
    public final ByteBuffer zzf(int i10) {
        if (zzfk.zza >= 21) {
            return this.zza.getInputBuffer(i10);
        }
        return this.zzb[i10];
    }

    @Nullable
    public final ByteBuffer zzg(int i10) {
        if (zzfk.zza >= 21) {
            return this.zza.getOutputBuffer(i10);
        }
        return this.zzc[i10];
    }

    public final void zzi() {
        this.zza.flush();
    }

    public final void zzj(int i10, int i11, int i12, long j10, int i13) {
        this.zza.queueInputBuffer(i10, 0, i12, j10, i13);
    }

    public final void zzk(int i10, int i11, zzhq zzhq, long j10, int i12) {
        this.zza.queueSecureInputBuffer(i10, 0, zzhq.zza(), j10, 0);
    }

    public final void zzl() {
        this.zzb = null;
        this.zzc = null;
        this.zza.release();
    }

    @RequiresApi
    public final void zzm(int i10, long j10) {
        this.zza.releaseOutputBuffer(i10, j10);
    }

    public final void zzn(int i10, boolean z10) {
        this.zza.releaseOutputBuffer(i10, z10);
    }

    @RequiresApi
    public final void zzo(Surface surface) {
        this.zza.setOutputSurface(surface);
    }

    @RequiresApi
    public final void zzp(Bundle bundle) {
        this.zza.setParameters(bundle);
    }

    public final void zzq(int i10) {
        this.zza.setVideoScalingMode(i10);
    }

    public final boolean zzr() {
        return false;
    }
}
