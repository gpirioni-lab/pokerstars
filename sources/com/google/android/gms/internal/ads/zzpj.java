package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

final class zzpj extends zzds {
    @Nullable
    private int[] zzd;
    @Nullable
    private int[] zze;

    zzpj() {
    }

    public final void zze(ByteBuffer byteBuffer) {
        int[] iArr = this.zze;
        iArr.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer zzj = zzj(((limit - position) / this.zzb.zze) * this.zzc.zze);
        while (position < limit) {
            for (int i10 : iArr) {
                zzj.putShort(byteBuffer.getShort(i10 + i10 + position));
            }
            position += this.zzb.zze;
        }
        byteBuffer.position(limit);
        zzj.flip();
    }

    public final zzdp zzi(zzdp zzdp) throws zzdq {
        boolean z10;
        boolean z11;
        int[] iArr = this.zzd;
        if (iArr == null) {
            return zzdp.zza;
        }
        if (zzdp.zzd == 2) {
            if (zzdp.zzc != iArr.length) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i10 = 0;
            while (true) {
                int length = iArr.length;
                if (i10 < length) {
                    int i11 = iArr[i10];
                    if (i11 < zzdp.zzc) {
                        if (i11 != i10) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z10 |= z11;
                        i10++;
                    } else {
                        throw new zzdq("Unhandled input format:", zzdp);
                    }
                } else if (z10) {
                    return new zzdp(zzdp.zzb, length, 2);
                } else {
                    return zzdp.zza;
                }
            }
        } else {
            throw new zzdq("Unhandled input format:", zzdp);
        }
    }

    /* access modifiers changed from: protected */
    public final void zzk() {
        this.zze = this.zzd;
    }

    /* access modifiers changed from: protected */
    public final void zzm() {
        this.zze = null;
        this.zzd = null;
    }

    public final void zzo(@Nullable int[] iArr) {
        this.zzd = iArr;
    }
}
