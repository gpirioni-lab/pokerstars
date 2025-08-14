package com.google.android.gms.internal.ads;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.nio.ByteBuffer;

final class zzqn extends zzds {
    private static final int zzd = Float.floatToIntBits(Float.NaN);

    zzqn() {
    }

    private static void zzo(int i10, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (((double) i10) * 4.656612875245797E-10d));
        if (floatToIntBits == zzd) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    public final void zze(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i10 = limit - position;
        int i11 = this.zzb.zzd;
        if (i11 == 536870912) {
            byteBuffer2 = zzj((i10 / 3) * 4);
            while (position < limit) {
                zzo(((byteBuffer.get(position) & UnsignedBytes.MAX_VALUE) << 8) | ((byteBuffer.get(position + 1) & UnsignedBytes.MAX_VALUE) << 16) | ((byteBuffer.get(position + 2) & UnsignedBytes.MAX_VALUE) << Ascii.CAN), byteBuffer2);
                position += 3;
            }
        } else if (i11 == 805306368) {
            byteBuffer2 = zzj(i10);
            while (position < limit) {
                zzo((byteBuffer.get(position) & UnsignedBytes.MAX_VALUE) | ((byteBuffer.get(position + 1) & UnsignedBytes.MAX_VALUE) << 8) | ((byteBuffer.get(position + 2) & UnsignedBytes.MAX_VALUE) << 16) | ((byteBuffer.get(position + 3) & UnsignedBytes.MAX_VALUE) << Ascii.CAN), byteBuffer2);
                position += 4;
            }
        } else if (i11 == 1342177280) {
            byteBuffer2 = zzj((i10 / 3) * 4);
            while (position < limit) {
                zzo(((byteBuffer.get(position + 2) & UnsignedBytes.MAX_VALUE) << 8) | ((byteBuffer.get(position + 1) & UnsignedBytes.MAX_VALUE) << 16) | ((byteBuffer.get(position) & UnsignedBytes.MAX_VALUE) << Ascii.CAN), byteBuffer2);
                position += 3;
            }
        } else if (i11 == 1610612736) {
            byteBuffer2 = zzj(i10);
            while (position < limit) {
                zzo((byteBuffer.get(position + 3) & UnsignedBytes.MAX_VALUE) | ((byteBuffer.get(position + 2) & UnsignedBytes.MAX_VALUE) << 8) | ((byteBuffer.get(position + 1) & UnsignedBytes.MAX_VALUE) << 16) | ((byteBuffer.get(position) & UnsignedBytes.MAX_VALUE) << Ascii.CAN), byteBuffer2);
                position += 4;
            }
        } else {
            throw new IllegalStateException();
        }
        byteBuffer.position(byteBuffer.limit());
        byteBuffer2.flip();
    }

    public final zzdp zzi(zzdp zzdp) throws zzdq {
        int i10 = zzdp.zzd;
        int i11 = zzfk.zza;
        if (i10 == 536870912 || i10 == 1342177280 || i10 == 805306368 || i10 == 1610612736) {
            return new zzdp(zzdp.zzb, zzdp.zzc, 4);
        }
        if (i10 == 4) {
            return zzdp.zza;
        }
        throw new zzdq("Unhandled input format:", zzdp);
    }
}
