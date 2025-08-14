package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

@RequiresApi
final class zzrh implements zzrt {
    private final MediaCodec zza;
    private final zzrn zzb;
    private final zzrl zzc;
    private boolean zzd;
    private int zze = 0;

    /* synthetic */ zzrh(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z10, zzrg zzrg) {
        this.zza = mediaCodec;
        this.zzb = new zzrn(handlerThread);
        this.zzc = new zzrl(mediaCodec, handlerThread2);
    }

    static /* synthetic */ void zzh(zzrh zzrh, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        zzrh.zzb.zzf(zzrh.zza);
        int i11 = zzfk.zza;
        Trace.beginSection("configureCodec");
        zzrh.zza.configure(mediaFormat, surface, (MediaCrypto) null, 0);
        Trace.endSection();
        zzrh.zzc.zzg();
        Trace.beginSection("startCodec");
        zzrh.zza.start();
        Trace.endSection();
        zzrh.zze = 1;
    }

    /* access modifiers changed from: private */
    public static String zzs(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    public final int zza() {
        this.zzc.zzc();
        return this.zzb.zza();
    }

    public final int zzb(MediaCodec.BufferInfo bufferInfo) {
        this.zzc.zzc();
        return this.zzb.zzb(bufferInfo);
    }

    public final MediaFormat zzc() {
        return this.zzb.zzc();
    }

    @Nullable
    public final ByteBuffer zzf(int i10) {
        return this.zza.getInputBuffer(i10);
    }

    @Nullable
    public final ByteBuffer zzg(int i10) {
        return this.zza.getOutputBuffer(i10);
    }

    public final void zzi() {
        this.zzc.zzb();
        this.zza.flush();
        this.zzb.zze();
        this.zza.start();
    }

    public final void zzj(int i10, int i11, int i12, long j10, int i13) {
        this.zzc.zzd(i10, 0, i12, j10, i13);
    }

    public final void zzk(int i10, int i11, zzhq zzhq, long j10, int i12) {
        this.zzc.zze(i10, 0, zzhq, j10, 0);
    }

    public final void zzl() {
        try {
            if (this.zze == 1) {
                this.zzc.zzf();
                this.zzb.zzg();
            }
            this.zze = 2;
            if (!this.zzd) {
                this.zza.release();
                this.zzd = true;
            }
        } catch (Throwable th2) {
            if (!this.zzd) {
                this.zza.release();
                this.zzd = true;
            }
            throw th2;
        }
    }

    public final void zzm(int i10, long j10) {
        this.zza.releaseOutputBuffer(i10, j10);
    }

    public final void zzn(int i10, boolean z10) {
        this.zza.releaseOutputBuffer(i10, z10);
    }

    public final void zzo(Surface surface) {
        this.zza.setOutputSurface(surface);
    }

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
