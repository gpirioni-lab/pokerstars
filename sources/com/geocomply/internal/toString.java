package com.geocomply.internal;

import android.graphics.Color;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class toString extends setData {
    private static toString CancelReason = null;
    private static int[] getCode = null;
    private static int put = 1;
    private static int values;
    private Handler BuildConfig;
    private ExecutorService valueOf = Executors.newFixedThreadPool(10);

    static {
        values();
        TypedValue.complexToFloat(0);
        int i10 = put + 37;
        values = i10 % 128;
        int i11 = i10 % 2;
    }

    private toString(String str) {
        super(str);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:13|14|15|16) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0025 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void BuildConfig() {
        /*
            r5 = this;
            monitor-enter(r5)
            int r0 = values     // Catch:{ all -> 0x009d }
            int r0 = r0 + 31
            int r1 = r0 % 128
            put = r1     // Catch:{ all -> 0x009d }
            int r0 = r0 % 2
            r1 = 78
            if (r0 != 0) goto L_0x0012
            r0 = 78
            goto L_0x0014
        L_0x0012:
            r0 = 17
        L_0x0014:
            r2 = 0
            if (r0 == r1) goto L_0x009a
            java.util.concurrent.ExecutorService r0 = r5.valueOf     // Catch:{ all -> 0x009d }
            r3 = 87
            if (r0 == 0) goto L_0x001e
            goto L_0x0020
        L_0x001e:
            r1 = 87
        L_0x0020:
            if (r1 == r3) goto L_0x0031
            r0.shutdownNow()     // Catch:{ Exception -> 0x0025 }
        L_0x0025:
            r5.valueOf = r2     // Catch:{ all -> 0x009d }
            int r0 = put     // Catch:{ all -> 0x009d }
            int r0 = r0 + 79
            int r1 = r0 % 128
            values = r1     // Catch:{ all -> 0x009d }
            int r0 = r0 % 2
        L_0x0031:
            android.os.Looper r0 = r5.getLooper()     // Catch:{ all -> 0x009d }
            if (r0 == 0) goto L_0x0083
            int r1 = put     // Catch:{ all -> 0x009d }
            int r1 = r1 + 25
            int r3 = r1 % 128
            values = r3     // Catch:{ all -> 0x009d }
            int r1 = r1 % 2
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x007a }
            int r1 = r1 >> 16
            int r1 = r1 + 64
            int r3 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x007a }
            int r3 = r3 >> 16
            int r3 = r3 + 10065
            int r4 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x007a }
            int r4 = r4 >> 16
            int r4 = 14514 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x007a }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r4)     // Catch:{ all -> 0x007a }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x007a }
            java.lang.String r3 = "clear"
            java.lang.reflect.Method r1 = r1.getMethod(r3, r2)     // Catch:{ all -> 0x007a }
            java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x007a }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x007a }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x007a }
            if (r1 == 0) goto L_0x0076
            r0.quitSafely()     // Catch:{ all -> 0x009d }
            goto L_0x0083
        L_0x0076:
            r0.quit()     // Catch:{ all -> 0x009d }
            goto L_0x0083
        L_0x007a:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ all -> 0x009d }
            if (r1 == 0) goto L_0x0082
            throw r1     // Catch:{ all -> 0x009d }
        L_0x0082:
            throw r0     // Catch:{ all -> 0x009d }
        L_0x0083:
            CancelReason = r2     // Catch:{ all -> 0x009d }
            android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x009d }
            android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x009d }
            java.lang.System.gc()     // Catch:{ all -> 0x009d }
            int r0 = values     // Catch:{ all -> 0x009d }
            int r0 = r0 + 15
            int r1 = r0 % 128
            put = r1     // Catch:{ all -> 0x009d }
            int r0 = r0 % 2
            monitor-exit(r5)
            return
        L_0x009a:
            throw r2     // Catch:{ all -> 0x009b }
        L_0x009b:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x009d }
        L_0x009d:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.toString.BuildConfig():void");
    }

    public static synchronized toString getCode() {
        toString tostring;
        synchronized (toString.class) {
            int i10 = values + 29;
            put = i10 % 128;
            int i11 = i10 % 2;
            if (CancelReason == null) {
                Object[] objArr = new Object[1];
                values(new int[]{-1014711996, 1526902497, 1430174213, -613814851, 328833182, 1472510224, -1926699382, -773035356}, View.MeasureSpec.getSize(0) + 16, objArr);
                toString tostring2 = new toString(((String) objArr[0]).intern());
                CancelReason = tostring2;
                StringBuilder sb2 = new StringBuilder();
                Object[] objArr2 = new Object[1];
                values(new int[]{-1014711996, 1526902497, 1430174213, -613814851, 328833182, 1472510224, -1926699382, -773035356, 1619208858, 995162622}, View.resolveSize(0, 0) + 17, objArr2);
                sb2.append(((String) objArr2[0]).intern());
                sb2.append(CancelReason.hashCode());
                tostring2.setName(sb2.toString());
                CancelReason.start();
            }
            tostring = CancelReason;
            int i12 = put + 113;
            values = i12 % 128;
            int i13 = i12 % 2;
        }
        return tostring;
    }

    static void values() {
        getCode = new int[]{-1668855407, -1832543657, -1683955474, 1979068525, -1319942216, 1572092053, 2060396490, 1080956393, -2036904453, -413916066, -671685497, -999892653, -165770071, -1607760922, 1619567618, 712512295, 2042063238, 345408730};
    }

    private static void values(int[] iArr, int i10, Object[] objArr) {
        String str;
        synchronized (startWorkContinuation.BuildConfig) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[(iArr.length << 1)];
            int[] iArr2 = (int[]) getCode.clone();
            startWorkContinuation.getCode = 0;
            while (true) {
                int i11 = startWorkContinuation.getCode;
                if (i11 < iArr.length) {
                    int i12 = iArr[i11];
                    char c10 = (char) (i12 >> 16);
                    cArr[0] = c10;
                    char c11 = (char) i12;
                    cArr[1] = c11;
                    char c12 = (char) (iArr[i11 + 1] >> 16);
                    cArr[2] = c12;
                    char c13 = (char) iArr[i11 + 1];
                    cArr[3] = c13;
                    startWorkContinuation.CancelReason = (c10 << 16) + c11;
                    startWorkContinuation.valueOf = (c12 << 16) + c13;
                    startWorkContinuation.getCode(iArr2);
                    for (int i13 = 0; i13 < 16; i13++) {
                        int i14 = startWorkContinuation.CancelReason ^ iArr2[i13];
                        startWorkContinuation.CancelReason = i14;
                        startWorkContinuation.valueOf = startWorkContinuation.values(i14) ^ startWorkContinuation.valueOf;
                        int i15 = startWorkContinuation.CancelReason;
                        startWorkContinuation.CancelReason = startWorkContinuation.valueOf;
                        startWorkContinuation.valueOf = i15;
                    }
                    int i16 = startWorkContinuation.CancelReason;
                    startWorkContinuation.CancelReason = startWorkContinuation.valueOf;
                    startWorkContinuation.valueOf = i16;
                    startWorkContinuation.valueOf = i16 ^ iArr2[16];
                    startWorkContinuation.CancelReason ^= iArr2[17];
                    int i17 = startWorkContinuation.getCode;
                    int i18 = startWorkContinuation.CancelReason;
                    cArr[0] = (char) (i18 >>> 16);
                    cArr[1] = (char) i18;
                    int i19 = startWorkContinuation.valueOf;
                    cArr[2] = (char) (i19 >>> 16);
                    cArr[3] = (char) i19;
                    startWorkContinuation.getCode(iArr2);
                    int i20 = startWorkContinuation.getCode;
                    cArr2[i20 << 1] = cArr[0];
                    cArr2[(i20 << 1) + 1] = cArr[1];
                    cArr2[(i20 << 1) + 2] = cArr[2];
                    cArr2[(i20 << 1) + 3] = cArr[3];
                    startWorkContinuation.getCode = i20 + 2;
                } else {
                    str = new String(cArr2, 0, i10);
                }
            }
        }
        objArr[0] = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0027, code lost:
        if (r3.BuildConfig == null) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0033, code lost:
        if (r3.BuildConfig == null) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void CancelReason(com.geocomply.internal.GeoComplyClient r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = values     // Catch:{ all -> 0x006d }
            int r1 = r0 + 21
            int r2 = r1 % 128
            put = r2     // Catch:{ all -> 0x006d }
            int r1 = r1 % 2
            r1 = 0
            if (r4 == 0) goto L_0x0010
            r2 = 0
            goto L_0x0011
        L_0x0010:
            r2 = 1
        L_0x0011:
            if (r2 == 0) goto L_0x0014
            goto L_0x0058
        L_0x0014:
            int r0 = r0 + 83
            int r2 = r0 % 128
            put = r2     // Catch:{ all -> 0x006d }
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x002c
            java.util.concurrent.ExecutorService r0 = r3.valueOf     // Catch:{ all -> 0x006d }
            r4.getCode(r0)     // Catch:{ all -> 0x006d }
            android.os.Handler r0 = r3.BuildConfig     // Catch:{ all -> 0x006d }
            r2 = 5
            int r2 = r2 / r1
            if (r0 != 0) goto L_0x0040
            goto L_0x0035
        L_0x002a:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x006d }
        L_0x002c:
            java.util.concurrent.ExecutorService r0 = r3.valueOf     // Catch:{ all -> 0x006d }
            r4.getCode(r0)     // Catch:{ all -> 0x006d }
            android.os.Handler r0 = r3.BuildConfig     // Catch:{ all -> 0x006d }
            if (r0 != 0) goto L_0x0040
        L_0x0035:
            android.os.Handler r0 = new android.os.Handler     // Catch:{ all -> 0x006d }
            android.os.Looper r2 = r3.getLooper()     // Catch:{ all -> 0x006d }
            r0.<init>(r2)     // Catch:{ all -> 0x006d }
            r3.BuildConfig = r0     // Catch:{ all -> 0x006d }
        L_0x0040:
            android.os.Handler r0 = r3.BuildConfig     // Catch:{ all -> 0x006d }
            r0.post(r4)     // Catch:{ all -> 0x006d }
            int r4 = put     // Catch:{ all -> 0x006d }
            int r4 = r4 + 75
            int r0 = r4 % 128
            values = r0     // Catch:{ all -> 0x006d }
            int r4 = r4 % 2
            r0 = 12
            if (r4 == 0) goto L_0x0056
            r4 = 12
            goto L_0x0058
        L_0x0056:
            r4 = 80
        L_0x0058:
            int r4 = put     // Catch:{ all -> 0x006d }
            int r4 = r4 + 105
            int r0 = r4 % 128
            values = r0     // Catch:{ all -> 0x006d }
            int r4 = r4 % 2
            if (r4 == 0) goto L_0x006b
            r4 = 27
            int r4 = r4 / r1
            monitor-exit(r3)
            return
        L_0x0069:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x006d }
        L_0x006b:
            monitor-exit(r3)
            return
        L_0x006d:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.toString.CancelReason(com.geocomply.internal.GeoComplyClient):void");
    }

    public final synchronized void start() {
        boolean z10;
        int i10 = put + 109;
        values = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            try {
                super.start();
            } catch (Exception e10) {
                View.MeasureSpec.getMode(0);
                Color.argb(0, 0, 0, 0);
                e10.getMessage();
            }
        } else {
            super.start();
            throw null;
        }
    }

    public final synchronized void valueOf() {
        int i10 = values + 5;
        put = i10 % 128;
        if (!(i10 % 2 == 0)) {
            BuildConfig();
            int i11 = put + 77;
            values = i11 % 128;
            int i12 = i11 % 2;
        } else {
            BuildConfig();
            throw null;
        }
    }
}
