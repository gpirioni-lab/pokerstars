package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

final class zzro extends zzht {
    private long zzf;
    private int zzg;
    private int zzh = 32;

    public zzro() {
        super(2, 0);
    }

    public final void zzb() {
        super.zzb();
        this.zzg = 0;
    }

    public final int zzm() {
        return this.zzg;
    }

    public final long zzn() {
        return this.zzf;
    }

    public final void zzo(int i10) {
        this.zzh = i10;
    }

    public final boolean zzp(zzht zzht) {
        ByteBuffer byteBuffer;
        zzdy.zzd(!zzht.zzd(1073741824));
        zzdy.zzd(!zzht.zzd(268435456));
        zzdy.zzd(!zzht.zzd(4));
        if (zzq()) {
            if (this.zzg >= this.zzh || zzht.zzd(Integer.MIN_VALUE) != zzd(Integer.MIN_VALUE)) {
                return false;
            }
            ByteBuffer byteBuffer2 = zzht.zzb;
            if (!(byteBuffer2 == null || (byteBuffer = this.zzb) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000)) {
                return false;
            }
        }
        int i10 = this.zzg;
        this.zzg = i10 + 1;
        if (i10 == 0) {
            this.zzd = zzht.zzd;
            if (zzht.zzd(1)) {
                zzc(1);
            }
        }
        if (zzht.zzd(Integer.MIN_VALUE)) {
            zzc(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer3 = zzht.zzb;
        if (byteBuffer3 != null) {
            zzj(byteBuffer3.remaining());
            this.zzb.put(byteBuffer3);
        }
        this.zzf = zzht.zzd;
        return true;
    }

    public final boolean zzq() {
        return this.zzg > 0;
    }
}
