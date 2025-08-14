package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public class OpusUtil {
    private static final int DEFAULT_SEEK_PRE_ROLL_SAMPLES = 3840;
    private static final int FULL_CODEC_INITIALIZATION_DATA_BUFFER_COUNT = 3;
    public static final int MAX_BYTES_PER_SECOND = 63750;
    public static final int SAMPLE_RATE = 48000;

    private OpusUtil() {
    }

    public static List<byte[]> buildInitializationData(byte[] bArr) {
        long sampleCountToNanoseconds = sampleCountToNanoseconds((long) getPreSkipSamples(bArr));
        long sampleCountToNanoseconds2 = sampleCountToNanoseconds(3840);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(buildNativeOrderByteArray(sampleCountToNanoseconds));
        arrayList.add(buildNativeOrderByteArray(sampleCountToNanoseconds2));
        return arrayList;
    }

    private static byte[] buildNativeOrderByteArray(long j10) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j10).array();
    }

    public static int getChannelCount(byte[] bArr) {
        return bArr[9] & UnsignedBytes.MAX_VALUE;
    }

    private static long getPacketDurationUs(byte b10, byte b11) {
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

    public static long getPacketDurationUs(byte[] bArr) {
        byte b10 = 0;
        byte b11 = bArr[0];
        if (bArr.length > 1) {
            b10 = bArr[1];
        }
        return getPacketDurationUs(b11, b10);
    }

    private static int getPreSkipSamples(byte[] bArr) {
        return (bArr[10] & UnsignedBytes.MAX_VALUE) | ((bArr[11] & UnsignedBytes.MAX_VALUE) << 8);
    }

    public static int parseOggPacketAudioSampleCount(ByteBuffer byteBuffer) {
        byte b10;
        int parseOggPacketForPreAudioSampleByteCount = parseOggPacketForPreAudioSampleByteCount(byteBuffer);
        int i10 = byteBuffer.get(parseOggPacketForPreAudioSampleByteCount + 26) + Ascii.ESC + parseOggPacketForPreAudioSampleByteCount;
        byte b11 = byteBuffer.get(i10);
        if (byteBuffer.limit() - i10 > 1) {
            b10 = byteBuffer.get(i10 + 1);
        } else {
            b10 = 0;
        }
        return (int) ((getPacketDurationUs(b11, b10) * 48000) / 1000000);
    }

    public static int parseOggPacketForPreAudioSampleByteCount(ByteBuffer byteBuffer) {
        if ((byteBuffer.get(5) & 2) == 0) {
            return 0;
        }
        byte b10 = byteBuffer.get(26);
        int i10 = 28;
        int i11 = 28;
        for (int i12 = 0; i12 < b10; i12++) {
            i11 += byteBuffer.get(i12 + 27);
        }
        byte b11 = byteBuffer.get(i11 + 26);
        for (int i13 = 0; i13 < b11; i13++) {
            i10 += byteBuffer.get(i11 + 27 + i13);
        }
        return i11 + i10;
    }

    public static int parsePacketAudioSampleCount(ByteBuffer byteBuffer) {
        byte b10 = 0;
        byte b11 = byteBuffer.get(0);
        if (byteBuffer.limit() > 1) {
            b10 = byteBuffer.get(1);
        }
        return (int) ((getPacketDurationUs(b11, b10) * 48000) / 1000000);
    }

    private static long sampleCountToNanoseconds(long j10) {
        return (j10 * C.NANOS_PER_SECOND) / 48000;
    }
}
