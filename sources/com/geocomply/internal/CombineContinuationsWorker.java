package com.geocomply.internal;

public final class CombineContinuationsWorker {
    public static void CancelReason(int i10, int i11, boolean z10, int i12, int[] iArr, int[][] iArr2, int[] iArr3) {
        int[] iArr4 = iArr;
        if (!z10) {
            CancelReason(iArr);
        }
        int i13 = i10;
        int i14 = i11;
        int i15 = 0;
        while (i15 < i12) {
            int i16 = i13 ^ iArr4[i15];
            int i17 = iArr2[0][i16 >>> 24];
            int[] iArr5 = iArr2[1];
            i15++;
            int i18 = i14 ^ ((iArr2[2][(i16 >>> 8) & 255] ^ (i17 + iArr5[(i16 >>> 16) & 255])) + iArr2[3][i16 & 255]);
            i14 = i16;
            i13 = i18;
        }
        int i19 = i13 ^ iArr4[iArr4.length - 2];
        int i20 = i14 ^ iArr4[iArr4.length - 1];
        if (!z10) {
            CancelReason(iArr);
        }
        iArr3[0] = i20;
        iArr3[1] = i19;
    }

    private static void CancelReason(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length / 2; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[(iArr.length - i10) - 1];
            iArr[(iArr.length - i10) - 1] = i11;
        }
    }
}
