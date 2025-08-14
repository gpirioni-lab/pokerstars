package ao;

import kotlin.text.w;

public final /* synthetic */ class h {
    public static /* synthetic */ String a(long j10, int i10) {
        int i11 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i11 == 0) {
            return SessionDescription.SUPPORTED_SDP_VERSION;
        }
        if (i11 > 0) {
            return Long.toString(j10, i10);
        }
        if (i10 < 2 || i10 > 36) {
            i10 = 10;
        }
        int i12 = 64;
        char[] cArr = new char[64];
        int i13 = i10 - 1;
        if ((i10 & i13) == 0) {
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i10);
            do {
                i12--;
                cArr[i12] = Character.forDigit(((int) j10) & i13, i10);
                j10 >>>= numberOfTrailingZeros;
            } while (j10 != 0);
        } else {
            long a10 = (i10 & 1) == 0 ? (j10 >>> 1) / ((long) (i10 >>> 1)) : w.a(j10, (long) i10);
            long j11 = (long) i10;
            i12 = 63;
            cArr[63] = Character.forDigit((int) (j10 - (a10 * j11)), i10);
            while (a10 > 0) {
                i12--;
                cArr[i12] = Character.forDigit((int) (a10 % j11), i10);
                a10 /= j11;
            }
        }
        return new String(cArr, i12, 64 - i12);
    }
}
