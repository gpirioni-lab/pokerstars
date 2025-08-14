package com.sumsub.sns.prooface.network;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.collections.h0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J7\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0004\u0010\rJ\u0016\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000bR\u0016\u0010\u0010\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/prooface/network/qc33DT97QYR3Gh;", "", "", "bits", "wrgwWYmEq4lCRZfeconmk", "", "bytes", "offset", "length", "", "xorKey", "", "shuffleKey", "([BIIBJ)[B", "counter", "key", "seed", "Ljava/util/concurrent/atomic/AtomicLong;", "rhufr61DvVVf22Pd4Yxnl5Nae", "Ljava/util/concurrent/atomic/AtomicLong;", "<init>", "()V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
public final class qc33DT97QYR3Gh {
    @NotNull
    private static AtomicLong rhufr61DvVVf22Pd4Yxnl5Nae = new AtomicLong(0);
    @NotNull
    public static final qc33DT97QYR3Gh wrgwWYmEq4lCRZfeconmk = new qc33DT97QYR3Gh();

    private qc33DT97QYR3Gh() {
    }

    public final int wrgwWYmEq4lCRZfeconmk(long j10, long j11) {
        long j12 = j10 * j11;
        long j13 = (j12 * j12) + j12;
        long j14 = (j13 << 32) | (j13 >>> 32);
        long j15 = (j14 * j14) + j11 + j12;
        long j16 = (j15 >>> 32) | (j15 << 32);
        return (int) (((j16 * j16) + j12) >>> 32);
    }

    @NotNull
    public final byte[] wrgwWYmEq4lCRZfeconmk(@NotNull byte[] bArr, int i10, int i11, byte b10, long j10) {
        int i12 = i11 - 1;
        for (int i13 = 0; i13 <= i12; i13++) {
            int abs = Math.abs(wrgwWYmEq4lCRZfeconmk((long) i13, j10));
            if (i13 < i12) {
                int i14 = i10 + i13;
                byte b11 = bArr[i14];
                int i15 = (abs % (i11 - i13)) + i13 + i10;
                bArr[i14] = bArr[i15];
                bArr[i15] = b11;
            }
            int i16 = i10 + i13;
            bArr[i16] = (byte) (bArr[i16] ^ (((b10 + i13) + abs) + 1));
        }
        return bArr;
    }

    @NotNull
    public final byte[] wrgwWYmEq4lCRZfeconmk(long j10) {
        rhufr61DvVVf22Pd4Yxnl5Nae = new AtomicLong(j10);
        Integer[] numArr = new Integer[15];
        int i10 = 0;
        for (int i11 = 0; i11 < 15; i11++) {
            numArr[i11] = Integer.valueOf(wrgwWYmEq4lCRZfeconmk.wrgwWYmEq4lCRZfeconmk());
        }
        int intValue = numArr[0].intValue();
        Iterator it = m.r(1, 5).iterator();
        while (it.hasNext()) {
            int nextInt = ((h0) it).nextInt() * 3;
            if (numArr[nextInt].intValue() > intValue) {
                intValue = numArr[nextInt].intValue();
                i10 = nextInt;
            }
        }
        ByteBuffer allocate = ByteBuffer.allocate(12);
        allocate.putInt(numArr[i10].intValue());
        allocate.putInt(numArr[i10 + 1].intValue());
        allocate.putInt(numArr[i10 + 2].intValue());
        return allocate.array();
    }

    private final int wrgwWYmEq4lCRZfeconmk(int i10) {
        long j10;
        long j11;
        AtomicLong atomicLong = rhufr61DvVVf22Pd4Yxnl5Nae;
        do {
            j10 = atomicLong.get();
            j11 = ((25214903917L * j10) + 11) & 281474976710655L;
        } while (!atomicLong.compareAndSet(j10, j11));
        return (int) (j11 >>> (48 - i10));
    }

    private final int wrgwWYmEq4lCRZfeconmk() {
        return wrgwWYmEq4lCRZfeconmk(32);
    }
}
