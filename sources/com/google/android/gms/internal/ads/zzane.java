package com.google.android.gms.internal.ads;

import com.google.common.primitives.UnsignedBytes;
import java.nio.ByteBuffer;
import java.util.Date;

public final class zzane extends zzgyc {
    private Date zza;
    private Date zzh;
    private long zzi;
    private long zzj;
    private double zzk = 1.0d;
    private float zzl = 1.0f;
    private zzgym zzm = zzgym.zza;
    private long zzn;

    public zzane() {
        super("mvhd");
    }

    public final String toString() {
        return "MovieHeaderBox[creationTime=" + this.zza + ";modificationTime=" + this.zzh + ";timescale=" + this.zzi + ";duration=" + this.zzj + ";rate=" + this.zzk + ";volume=" + this.zzl + ";matrix=" + this.zzm + ";nextTrackId=" + this.zzn + "]";
    }

    public final long zzd() {
        return this.zzj;
    }

    public final long zze() {
        return this.zzi;
    }

    public final void zzf(ByteBuffer byteBuffer) {
        zzi(byteBuffer);
        if (zzh() == 1) {
            this.zza = zzgyh.zza(zzana.zzf(byteBuffer));
            this.zzh = zzgyh.zza(zzana.zzf(byteBuffer));
            this.zzi = zzana.zze(byteBuffer);
            this.zzj = zzana.zzf(byteBuffer);
        } else {
            this.zza = zzgyh.zza(zzana.zze(byteBuffer));
            this.zzh = zzgyh.zza(zzana.zze(byteBuffer));
            this.zzi = zzana.zze(byteBuffer);
            this.zzj = zzana.zze(byteBuffer);
        }
        this.zzk = zzana.zzb(byteBuffer);
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        this.zzl = ((float) ((short) ((bArr[1] & UnsignedBytes.MAX_VALUE) | ((short) (65280 & (bArr[0] << 8)))))) / 256.0f;
        zzana.zzd(byteBuffer);
        zzana.zze(byteBuffer);
        zzana.zze(byteBuffer);
        double zzb = zzana.zzb(byteBuffer);
        double zzb2 = zzana.zzb(byteBuffer);
        double zza2 = zzana.zza(byteBuffer);
        this.zzm = new zzgym(zzb, zzb2, zzana.zzb(byteBuffer), zzana.zzb(byteBuffer), zza2, zzana.zza(byteBuffer), zzana.zza(byteBuffer), zzana.zzb(byteBuffer), zzana.zzb(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.zzn = zzana.zze(byteBuffer);
    }
}
