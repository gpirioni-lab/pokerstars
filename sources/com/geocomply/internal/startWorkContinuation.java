package com.geocomply.internal;

public final class startWorkContinuation {
    public static final Object BuildConfig = new Object();
    public static int CancelReason;
    public static int getCode;
    public static int valueOf;

    public static void getCode(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length / 2; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[(iArr.length - i10) - 1];
            iArr[(iArr.length - i10) - 1] = i11;
        }
    }

    public static int values(int i10) {
        int[][] iArr = doWork.values.BuildConfig;
        return ((iArr[0][i10 >>> 24] + iArr[1][(i10 >>> 16) & 255]) ^ iArr[2][(i10 >>> 8) & 255]) + iArr[3][i10 & 255];
    }
}
