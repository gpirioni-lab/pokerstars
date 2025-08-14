package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

public final class zzabw {
    public static int zza(ByteBuffer byteBuffer) {
        int i10;
        byte b10 = 0;
        if ((byteBuffer.get(5) & 2) == 0) {
            i10 = 0;
        } else {
            byte b11 = byteBuffer.get(26);
            int i11 = 28;
            int i12 = 28;
            for (int i13 = 0; i13 < b11; i13++) {
                i12 += byteBuffer.get(i13 + 27);
            }
            byte b12 = byteBuffer.get(i12 + 26);
            for (int i14 = 0; i14 < b12; i14++) {
                i11 += byteBuffer.get(i12 + 27 + i14);
            }
            i10 = i12 + i11;
        }
        int i15 = byteBuffer.get(i10 + 26) + Ascii.ESC + i10;
        byte b13 = byteBuffer.get(i15);
        if (byteBuffer.limit() - i15 > 1) {
            b10 = byteBuffer.get(i15 + 1);
        }
        return (int) ((zze(b13, b10) * 48000) / 1000000);
    }

    public static int zzb(ByteBuffer byteBuffer) {
        byte b10 = 0;
        byte b11 = byteBuffer.get(0);
        if (byteBuffer.limit() > 1) {
            b10 = byteBuffer.get(1);
        }
        return (int) ((zze(b11, b10) * 48000) / 1000000);
    }

    public static long zzc(byte[] bArr) {
        byte b10 = 0;
        byte b11 = bArr[0];
        if (bArr.length > 1) {
            b10 = bArr[1];
        }
        return zze(b11, b10);
    }

    public static List zzd(byte[] bArr) {
        byte b10 = bArr[11] & UnsignedBytes.MAX_VALUE;
        byte b11 = bArr[10] & UnsignedBytes.MAX_VALUE;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(zzg(zzf((long) ((b10 << 8) | b11))));
        arrayList.add(zzg(zzf(3840)));
        return arrayList;
    }

    private static long zze(byte b10, byte b11) {
        byte b12 = b10 & UnsignedBytes.MAX_VALUE;
        byte b13 = b12 & 3;
        byte b14 = 2;
        if (b13 == 0) {
            b14 = 1;
        } else if (!(b13 == 1 || b13 == 2)) {
            b14 = b11 & 63;
        }
        int i10 = b12 >> 3;
        int i11 = i10 & 3;
        return ((long) b14) * ((long) (i10 >= 16 ? DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS << i11 : i10 >= 12 ? 10000 << (i11 & 1) : i11 == 3 ? SrvAppDelegateImpl.MILLIS_IN_MINUTE : 10000 << i11));
    }

    private static long zzf(long j10) {
        return (j10 * C.NANOS_PER_SECOND) / 48000;
    }

    private static byte[] zzg(long j10) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j10).array();
    }
}
