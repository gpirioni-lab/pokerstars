package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

public interface zzrt {
    int zza();

    int zzb(MediaCodec.BufferInfo bufferInfo);

    MediaFormat zzc();

    @Nullable
    ByteBuffer zzf(int i10);

    @Nullable
    ByteBuffer zzg(int i10);

    void zzi();

    void zzj(int i10, int i11, int i12, long j10, int i13);

    void zzk(int i10, int i11, zzhq zzhq, long j10, int i12);

    void zzl();

    @RequiresApi
    void zzm(int i10, long j10);

    void zzn(int i10, boolean z10);

    @RequiresApi
    void zzo(Surface surface);

    @RequiresApi
    void zzp(Bundle bundle);

    void zzq(int i10);

    boolean zzr();
}
