package com.geocomply.client.worker;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.geocomply.client.getCode;
import com.geocomply.internal.startWorkContinuation;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.WorkerParameters;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.Arrays;
import java.util.List;

public class CollectNetStatsWorker extends Worker {
    @VisibleForTesting
    private static Object CancelReason$6b43543f = null;
    private static int getCode = 0;
    private static int valueOf = 1;
    private static int[] values = {-1955873392, 1531963305, -1314466601, 939373011, -1426864092, -1713357472, -1122237121, 778681656, -2106275198, 2144585477, -2025052479, -1762733396, 975084040, 479245909, 2037051435, 2126731341, 874506934, 205084411};
    private Thread BuildConfig;

    public CollectNetStatsWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private static void valueOf(int[] iArr, int i10, Object[] objArr) {
        String str;
        synchronized (startWorkContinuation.BuildConfig) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[(iArr.length << 1)];
            int[] iArr2 = (int[]) values.clone();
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

    public static OneTimeWorkRequest valueOf$69330f23(@NonNull Object obj) {
        boolean z10;
        Class<CollectNetStatsWorker> cls = CollectNetStatsWorker.class;
        CancelReason$6b43543f = obj;
        OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(cls).addTag(cls.getSimpleName())).build();
        int i10 = valueOf + 57;
        getCode = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return oneTimeWorkRequest;
        }
        int i11 = 78 / 0;
        return oneTimeWorkRequest;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.geocomply.workmanager.Worker.Result doWork() {
        /*
            r22 = this;
            r1 = r22
            java.lang.String r0 = "init"
            java.lang.String r2 = "values"
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.String r4 = ""
            java.util.concurrent.CountDownLatch r5 = new java.util.concurrent.CountDownLatch
            r6 = 1
            r5.<init>(r6)
            com.geocomply.workmanager.Worker$Result[] r7 = new com.geocomply.workmanager.Worker.Result[r6]
            com.geocomply.workmanager.Worker$Result r8 = com.geocomply.workmanager.Worker.Result.success()
            r9 = 0
            r7[r9] = r8
            r8 = 2
            r10 = 0
            java.lang.Object r11 = CancelReason$6b43543f     // Catch:{ Exception -> 0x0215 }
            int r12 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x020c }
            int r12 = r12 >> 16
            int r12 = 30 - r12
            int r13 = android.graphics.Color.green(r9)     // Catch:{ all -> 0x020c }
            int r13 = 726 - r13
            r14 = 48
            int r15 = android.text.TextUtils.lastIndexOf(r4, r14)     // Catch:{ all -> 0x020c }
            int r15 = -1 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x020c }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r15)     // Catch:{ all -> 0x020c }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x020c }
            java.lang.String r13 = "valueOf"
            java.lang.reflect.Method r12 = r12.getMethod(r13, r10)     // Catch:{ all -> 0x020c }
            java.lang.Object r12 = r12.invoke(r11, r10)     // Catch:{ all -> 0x020c }
            java.lang.ref.Reference r12 = (java.lang.ref.Reference) r12     // Catch:{ all -> 0x020c }
            java.lang.Object r12 = r12.get()     // Catch:{ Exception -> 0x0215 }
            int r13 = android.graphics.Color.argb(r9, r9, r9, r9)     // Catch:{ all -> 0x0203 }
            int r13 = 62 - r13
            long r15 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0203 }
            r17 = 0
            r6 = 0
            int r14 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            int r14 = 11028 - r14
            float r15 = android.graphics.PointF.length(r6, r6)     // Catch:{ all -> 0x0203 }
            int r15 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            int r15 = r15 + 30574
            char r15 = (char) r15     // Catch:{ all -> 0x0203 }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)     // Catch:{ all -> 0x0203 }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x0203 }
            java.lang.reflect.Method r13 = r13.getMethod(r0, r10)     // Catch:{ all -> 0x0203 }
            java.lang.Object r13 = r13.invoke(r10, r10)     // Catch:{ all -> 0x0203 }
            java.lang.Long r13 = (java.lang.Long) r13     // Catch:{ all -> 0x0203 }
            long r13 = r13.longValue()     // Catch:{ all -> 0x0203 }
            r15 = 22
            if (r12 == 0) goto L_0x007f
            r6 = 22
            goto L_0x0083
        L_0x007f:
            r16 = 78
            r6 = 78
        L_0x0083:
            if (r6 == r15) goto L_0x0091
            r6 = 15000(0x3a98, float:2.102E-41)
            int r12 = getCode
            int r12 = r12 + 79
            int r15 = r12 % 128
            valueOf = r15
            int r12 = r12 % r8
            goto L_0x00c3
        L_0x0091:
            long r15 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x01fa }
            int r6 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            int r6 = 43 - r6
            r15 = 16777900(0x10002ac, float:2.3511804E-38)
            int r16 = android.graphics.Color.rgb(r9, r9, r9)     // Catch:{ all -> 0x01fa }
            int r15 = r16 + r15
            r8 = 48
            int r8 = android.text.TextUtils.indexOf(r4, r8, r9, r9)     // Catch:{ all -> 0x01fa }
            r19 = 1
            int r8 = r8 + 1
            char r8 = (char) r8     // Catch:{ all -> 0x01fa }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r15, r8)     // Catch:{ all -> 0x01fa }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x01fa }
            java.lang.String r8 = "ILogger$Level"
            java.lang.reflect.Method r6 = r6.getMethod(r8, r10)     // Catch:{ all -> 0x01fa }
            java.lang.Object r6 = r6.invoke(r12, r10)     // Catch:{ all -> 0x01fa }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ all -> 0x01fa }
            int r6 = r6.intValue()     // Catch:{ all -> 0x01fa }
        L_0x00c3:
            java.lang.String r8 = "Collect network statistics worker is running"
            r12 = 1
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ all -> 0x01f1 }
            r15[r9] = r8     // Catch:{ all -> 0x01f1 }
            int r8 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x01f1 }
            int r8 = r8 >> 16
            int r8 = r8 + 41
            int r12 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x01f1 }
            int r12 = 10024 - r12
            float r20 = android.util.TypedValue.complexToFloat(r9)     // Catch:{ all -> 0x01f1 }
            r21 = 0
            int r10 = (r20 > r21 ? 1 : (r20 == r21 ? 0 : -1))
            int r10 = r10 + 12278
            char r10 = (char) r10     // Catch:{ all -> 0x01f1 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r12, r10)     // Catch:{ all -> 0x01f1 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x01f1 }
            r10 = 1
            java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x01f1 }
            r12[r9] = r3     // Catch:{ all -> 0x01f1 }
            java.lang.reflect.Method r8 = r8.getMethod(r2, r12)     // Catch:{ all -> 0x01f1 }
            r10 = 0
            r8.invoke(r10, r15)     // Catch:{ all -> 0x01f1 }
            java.lang.Thread r8 = new java.lang.Thread     // Catch:{ Exception -> 0x0215 }
            com.geocomply.client.worker.CollectNetStatsWorker$3 r10 = new com.geocomply.client.worker.CollectNetStatsWorker$3     // Catch:{ Exception -> 0x0215 }
            r10.<init>(r11, r7, r5)     // Catch:{ Exception -> 0x0215 }
            r8.<init>(r10)     // Catch:{ Exception -> 0x0215 }
            r1.BuildConfig = r8     // Catch:{ Exception -> 0x0215 }
            r8.start()     // Catch:{ Exception -> 0x0215 }
            long r20 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x01e8 }
            int r8 = (r20 > r17 ? 1 : (r20 == r17 ? 0 : -1))
            int r8 = r8 + 29
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r9)     // Catch:{ all -> 0x01e8 }
            int r10 = 726 - r10
            int r12 = android.graphics.ImageFormat.getBitsPerPixel(r9)     // Catch:{ all -> 0x01e8 }
            r15 = 1
            int r12 = r12 + r15
            char r12 = (char) r12     // Catch:{ all -> 0x01e8 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r10, r12)     // Catch:{ all -> 0x01e8 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x01e8 }
            java.lang.String r10 = "clear"
            r12 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r10, r12)     // Catch:{ all -> 0x01e8 }
            java.lang.Object r8 = r8.invoke(r11, r12)     // Catch:{ all -> 0x01e8 }
            int r10 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x01df }
            int r10 = r10 >> 16
            int r10 = r10 + 62
            int r11 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x01df }
            int r11 = r11 >> 16
            int r11 = 11027 - r11
            int r12 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x01df }
            int r12 = 30574 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x01df }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r11, r12)     // Catch:{ all -> 0x01df }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x01df }
            r11 = 0
            java.lang.reflect.Method r0 = r10.getMethod(r0, r11)     // Catch:{ all -> 0x01df }
            java.lang.Object r0 = r0.invoke(r11, r11)     // Catch:{ all -> 0x01df }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x01df }
            long r10 = r0.longValue()     // Catch:{ all -> 0x01df }
            long r10 = r10 - r13
            int r0 = (int) r10
            if (r6 <= r0) goto L_0x015d
            r10 = 1
            goto L_0x015e
        L_0x015d:
            r10 = 0
        L_0x015e:
            if (r10 == 0) goto L_0x0264
            int r10 = valueOf
            int r10 = r10 + 29
            int r11 = r10 % 128
            getCode = r11
            r11 = 2
            int r10 = r10 % r11
            int r6 = r6 - r0
            long r10 = (long) r6
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ Exception -> 0x0215 }
            boolean r0 = r5.await(r10, r0)     // Catch:{ Exception -> 0x0215 }
            if (r0 != 0) goto L_0x0264
            int r0 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ Exception -> 0x0215 }
            int r0 = r0 >> 8
            int r0 = r0 + 43
            int r5 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ Exception -> 0x0215 }
            byte r5 = (byte) r5     // Catch:{ Exception -> 0x0215 }
            int r5 = r5 + 847
            int r6 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ Exception -> 0x0215 }
            int r6 = 18748 - r6
            char r6 = (char) r6     // Catch:{ Exception -> 0x0215 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r5, r6)     // Catch:{ Exception -> 0x0215 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ Exception -> 0x0215 }
            java.lang.String r5 = "remove"
            java.lang.reflect.Field r0 = r0.getField(r5)     // Catch:{ Exception -> 0x0215 }
            r5 = 1
            r0.setBoolean(r8, r5)     // Catch:{ Exception -> 0x0215 }
            java.lang.String r0 = "Collection net statistics waits too long"
            r6 = 2
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x01d6 }
            r8[r5] = r0     // Catch:{ all -> 0x01d6 }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x01d6 }
            r8[r9] = r0     // Catch:{ all -> 0x01d6 }
            int r0 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x01d6 }
            int r0 = r0 >> 8
            int r0 = 41 - r0
            int r5 = android.text.TextUtils.indexOf(r4, r4, r9)     // Catch:{ all -> 0x01d6 }
            int r5 = 10024 - r5
            int r6 = android.text.TextUtils.getOffsetAfter(r4, r9)     // Catch:{ all -> 0x01d6 }
            int r6 = r6 + 12278
            char r6 = (char) r6     // Catch:{ all -> 0x01d6 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r5, r6)     // Catch:{ all -> 0x01d6 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01d6 }
            java.lang.String r5 = "BuildConfig"
            r6 = 2
            java.lang.Class[] r10 = new java.lang.Class[r6]     // Catch:{ all -> 0x01d6 }
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x01d6 }
            r10[r9] = r6     // Catch:{ all -> 0x01d6 }
            r6 = 1
            r10[r6] = r3     // Catch:{ all -> 0x01d6 }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r10)     // Catch:{ all -> 0x01d6 }
            r5 = 0
            r0.invoke(r5, r8)     // Catch:{ all -> 0x01d6 }
            goto L_0x0264
        L_0x01d6:
            r0 = move-exception
            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x0215 }
            if (r5 == 0) goto L_0x01de
            throw r5     // Catch:{ Exception -> 0x0215 }
        L_0x01de:
            throw r0     // Catch:{ Exception -> 0x0215 }
        L_0x01df:
            r0 = move-exception
            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x0215 }
            if (r5 == 0) goto L_0x01e7
            throw r5     // Catch:{ Exception -> 0x0215 }
        L_0x01e7:
            throw r0     // Catch:{ Exception -> 0x0215 }
        L_0x01e8:
            r0 = move-exception
            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x0215 }
            if (r5 == 0) goto L_0x01f0
            throw r5     // Catch:{ Exception -> 0x0215 }
        L_0x01f0:
            throw r0     // Catch:{ Exception -> 0x0215 }
        L_0x01f1:
            r0 = move-exception
            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x0215 }
            if (r5 == 0) goto L_0x01f9
            throw r5     // Catch:{ Exception -> 0x0215 }
        L_0x01f9:
            throw r0     // Catch:{ Exception -> 0x0215 }
        L_0x01fa:
            r0 = move-exception
            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x0215 }
            if (r5 == 0) goto L_0x0202
            throw r5     // Catch:{ Exception -> 0x0215 }
        L_0x0202:
            throw r0     // Catch:{ Exception -> 0x0215 }
        L_0x0203:
            r0 = move-exception
            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x0215 }
            if (r5 == 0) goto L_0x020b
            throw r5     // Catch:{ Exception -> 0x0215 }
        L_0x020b:
            throw r0     // Catch:{ Exception -> 0x0215 }
        L_0x020c:
            r0 = move-exception
            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x0215 }
            if (r5 == 0) goto L_0x0214
            throw r5     // Catch:{ Exception -> 0x0215 }
        L_0x0214:
            throw r0     // Catch:{ Exception -> 0x0215 }
        L_0x0215:
            r0 = move-exception
            java.lang.String r5 = "Unexpected exception in collection net statistics task. Details: {0}"
            r6 = 1
            java.lang.Object[] r8 = new java.lang.Object[r6]
            java.lang.String r6 = r0.getMessage()
            r8[r9] = r6
            r6 = 4
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x0267 }
            r11 = 3
            r10[r11] = r8     // Catch:{ all -> 0x0267 }
            r8 = 2
            r10[r8] = r5     // Catch:{ all -> 0x0267 }
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0267 }
            r8 = 1
            r10[r8] = r5     // Catch:{ all -> 0x0267 }
            r10[r9] = r0     // Catch:{ all -> 0x0267 }
            int r0 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x0267 }
            int r0 = 41 - r0
            int r4 = android.text.TextUtils.getOffsetAfter(r4, r9)     // Catch:{ all -> 0x0267 }
            int r4 = 10024 - r4
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r9)     // Catch:{ all -> 0x0267 }
            int r5 = 12277 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x0267 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r5)     // Catch:{ all -> 0x0267 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0267 }
            java.lang.Class[] r4 = new java.lang.Class[r6]     // Catch:{ all -> 0x0267 }
            java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
            r4[r9] = r5     // Catch:{ all -> 0x0267 }
            java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0267 }
            r6 = 1
            r4[r6] = r5     // Catch:{ all -> 0x0267 }
            r5 = 2
            r4[r5] = r3     // Catch:{ all -> 0x0267 }
            java.lang.Class<java.lang.Object[]> r3 = java.lang.Object[].class
            r4[r11] = r3     // Catch:{ all -> 0x0267 }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r4)     // Catch:{ all -> 0x0267 }
            r2 = 0
            r0.invoke(r2, r10)     // Catch:{ all -> 0x0267 }
        L_0x0264:
            r0 = r7[r9]
            return r0
        L_0x0267:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x026f
            throw r2
        L_0x026f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.CollectNetStatsWorker.doWork():com.geocomply.workmanager.Worker$Result");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        r3 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0062, code lost:
        if (r3 != null) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0064, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0065, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0097, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0098, code lost:
        r3 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009c, code lost:
        if (r3 != null) goto L_0x009e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x009e, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009f, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a0, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        r13 = new java.lang.Object[4];
        r13[3] = new java.lang.Object[]{r0.getMessage()};
        r13[2] = "Unexpected exception in interrupt NetStat task. Details: {0}";
        r13[1] = java.lang.Boolean.FALSE;
        r13[0] = r0;
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 41, 10024 - (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (12278 - (android.view.ViewConfiguration.getPressedStateDuration() >> 16)))).getMethod("values", new java.lang.Class[]{java.lang.Throwable.class, java.lang.Boolean.TYPE, r2, java.lang.Object[].class}).invoke((java.lang.Object) null, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f0, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00f1, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f2, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00f6, code lost:
        if (r2 != null) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00f8, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00f9, code lost:
        throw r0;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:7:0x0027, B:9:0x0051, B:24:0x0069] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onStopped() {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r0 = ""
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            int r3 = valueOf
            int r3 = r3 + 65
            int r4 = r3 % 128
            getCode = r4
            r4 = 2
            int r3 = r3 % r4
            r5 = 79
            if (r3 == 0) goto L_0x0017
            r3 = 96
            goto L_0x0019
        L_0x0017:
            r3 = 79
        L_0x0019:
            r6 = 0
            java.lang.String r8 = "Collect network statistics worker is stopped"
            r9 = 0
            java.lang.String r10 = "values"
            r11 = 1
            r12 = 0
            if (r3 == r5) goto L_0x0066
            super.onStopped()
            java.lang.Object[] r3 = new java.lang.Object[r11]     // Catch:{ all -> 0x005d }
            r3[r12] = r8     // Catch:{ all -> 0x005d }
            int r5 = android.widget.ExpandableListView.getPackedPositionChild(r6)     // Catch:{ all -> 0x005d }
            int r5 = 40 - r5
            r8 = 48
            int r8 = android.text.TextUtils.indexOf(r0, r8, r12)     // Catch:{ all -> 0x005d }
            int r8 = 10023 - r8
            int r0 = android.text.TextUtils.getOffsetBefore(r0, r12)     // Catch:{ all -> 0x005d }
            int r0 = r0 + 12278
            char r0 = (char) r0     // Catch:{ all -> 0x005d }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r5, r8, r0)     // Catch:{ all -> 0x005d }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x005d }
            java.lang.Class[] r5 = new java.lang.Class[r11]     // Catch:{ all -> 0x005d }
            r5[r12] = r2     // Catch:{ all -> 0x005d }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r5)     // Catch:{ all -> 0x005d }
            r0.invoke(r9, r3)     // Catch:{ all -> 0x005d }
            java.lang.Thread r0 = r1.BuildConfig     // Catch:{ Exception -> 0x00a0 }
            r0.interrupt()     // Catch:{ Exception -> 0x00a0 }
            r0 = 9
            int r0 = r0 / r12
            goto L_0x0096
        L_0x005a:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x005d:
            r0 = move-exception
            java.lang.Throwable r3 = r0.getCause()     // Catch:{ Exception -> 0x00a0 }
            if (r3 == 0) goto L_0x0065
            throw r3     // Catch:{ Exception -> 0x00a0 }
        L_0x0065:
            throw r0     // Catch:{ Exception -> 0x00a0 }
        L_0x0066:
            super.onStopped()
            java.lang.Object[] r0 = new java.lang.Object[r11]     // Catch:{ all -> 0x0097 }
            r0[r12] = r8     // Catch:{ all -> 0x0097 }
            int r3 = android.view.View.resolveSize(r12, r12)     // Catch:{ all -> 0x0097 }
            int r3 = 41 - r3
            int r5 = android.graphics.Color.alpha(r12)     // Catch:{ all -> 0x0097 }
            int r5 = 10024 - r5
            int r8 = android.view.View.MeasureSpec.getMode(r12)     // Catch:{ all -> 0x0097 }
            int r8 = 12278 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x0097 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r5, r8)     // Catch:{ all -> 0x0097 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0097 }
            java.lang.Class[] r5 = new java.lang.Class[r11]     // Catch:{ all -> 0x0097 }
            r5[r12] = r2     // Catch:{ all -> 0x0097 }
            java.lang.reflect.Method r3 = r3.getMethod(r10, r5)     // Catch:{ all -> 0x0097 }
            r3.invoke(r9, r0)     // Catch:{ all -> 0x0097 }
            java.lang.Thread r0 = r1.BuildConfig     // Catch:{ Exception -> 0x00a0 }
            r0.interrupt()     // Catch:{ Exception -> 0x00a0 }
        L_0x0096:
            return
        L_0x0097:
            r0 = move-exception
            java.lang.Throwable r3 = r0.getCause()     // Catch:{ Exception -> 0x00a0 }
            if (r3 == 0) goto L_0x009f
            throw r3     // Catch:{ Exception -> 0x00a0 }
        L_0x009f:
            throw r0     // Catch:{ Exception -> 0x00a0 }
        L_0x00a0:
            r0 = move-exception
            java.lang.String r3 = "Unexpected exception in interrupt NetStat task. Details: {0}"
            java.lang.Object[] r5 = new java.lang.Object[r11]
            java.lang.String r8 = r0.getMessage()
            r5[r12] = r8
            r8 = 4
            java.lang.Object[] r13 = new java.lang.Object[r8]     // Catch:{ all -> 0x00f1 }
            r14 = 3
            r13[r14] = r5     // Catch:{ all -> 0x00f1 }
            r13[r4] = r3     // Catch:{ all -> 0x00f1 }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x00f1 }
            r13[r11] = r3     // Catch:{ all -> 0x00f1 }
            r13[r12] = r0     // Catch:{ all -> 0x00f1 }
            long r15 = android.widget.ExpandableListView.getPackedPositionForGroup(r12)     // Catch:{ all -> 0x00f1 }
            int r0 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            int r0 = r0 + 41
            float r3 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x00f1 }
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = 10024 - r3
            int r5 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x00f1 }
            int r5 = r5 >> 16
            int r5 = 12278 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x00f1 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r3, r5)     // Catch:{ all -> 0x00f1 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00f1 }
            java.lang.Class[] r3 = new java.lang.Class[r8]     // Catch:{ all -> 0x00f1 }
            java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
            r3[r12] = r5     // Catch:{ all -> 0x00f1 }
            java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x00f1 }
            r3[r11] = r5     // Catch:{ all -> 0x00f1 }
            r3[r4] = r2     // Catch:{ all -> 0x00f1 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r3[r14] = r2     // Catch:{ all -> 0x00f1 }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r3)     // Catch:{ all -> 0x00f1 }
            r0.invoke(r9, r13)     // Catch:{ all -> 0x00f1 }
            return
        L_0x00f1:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00f9
            throw r2
        L_0x00f9:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.CollectNetStatsWorker.onStopped():void");
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final Data values$98e6c3c(Object obj) throws PackageManager.NameNotFoundException {
        boolean z10;
        char c10;
        Throwable cause;
        Throwable cause2;
        Object obj2 = obj;
        Class<String> cls = String.class;
        Data.Builder builder = new Data.Builder();
        try {
            ((Class) getCode.CancelReason(TextUtils.getOffsetAfter("", 0) + 41, TextUtils.indexOf("", "", 0) + 10024, (char) (12277 - MotionEvent.axisFromString("")))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{"Collect network statistics started"});
            try {
                builder.putLong("devicedata.netstats", ((Long) ((Class) getCode.CancelReason(KeyEvent.keyCodeFromString("") + 62, 11027 - TextUtils.indexOf("", "", 0), (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 30574))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue());
                builder.putLong("devicedata.netstats.end", -1);
                try {
                    Object invoke = ((Class) getCode.CancelReason((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 48, 11089 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                    Object[] objArr = new Object[1];
                    valueOf(new int[]{-384720010, 1935896610}, Process.getGidForName("") + 3, objArr);
                    Object[] objArr2 = new Object[1];
                    valueOf(new int[]{1239966554, 1251975819}, (ViewConfiguration.getLongPressTimeout() >> 16) + 2, objArr2);
                    try {
                        Object[] objArr3 = new Object[2];
                        objArr3[1] = Arrays.asList(new String[]{((String) objArr[0]).intern(), ((String) objArr2[0]).intern()});
                        objArr3[0] = invoke;
                        Object invoke2 = ((Class) getCode.CancelReason(View.resolveSizeAndState(0, 0, 0) + 36, 10476 - Process.getGidForName(""), (char) View.MeasureSpec.makeMeasureSpec(0, 0))).getMethod("BuildConfig", new Class[]{Context.class, List.class}).invoke((Object) null, objArr3);
                        if (!isStopped()) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (!z10) {
                            int i10 = valueOf + 77;
                            getCode = i10 % 128;
                            if (i10 % 2 != 0) {
                                c10 = 8;
                            } else {
                                c10 = 'F';
                            }
                            if (c10 != 8) {
                                try {
                                    ((Class) getCode.CancelReason((ViewConfiguration.getEdgeSlop() >> 16) + 43, (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 845, (char) (18748 - (ViewConfiguration.getTouchSlop() >> 8)))).getField("get").set(((Class) getCode.CancelReason(30 - KeyEvent.normalizeMetaState(0), 726 - Color.argb(0, 0, 0, 0), (char) TextUtils.getOffsetAfter("", 0))).getMethod(WebComponentsConstants.CLEAR, (Class[]) null).invoke(obj2, (Object[]) null), invoke2);
                                    try {
                                        ((Class) getCode.CancelReason((ViewConfiguration.getLongPressTimeout() >> 16) + 41, 10024 - TextUtils.indexOf("", "", 0), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 12277))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{"Collect network statistics finished"});
                                        try {
                                            builder.putLong("devicedata.netstats.end", ((Long) ((Class) getCode.CancelReason(TextUtils.getTrimmedLength("") + 62, Color.red(0) + 11027, (char) (30574 - Drawable.resolveOpacity(0, 0)))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue());
                                        } catch (Throwable th2) {
                                            if (cause2 != null) {
                                                throw cause2;
                                            }
                                            throw th2;
                                        }
                                    } finally {
                                        cause2 = th2.getCause();
                                        if (cause2 != null) {
                                            throw cause2;
                                        }
                                    }
                                } finally {
                                    Throwable cause3 = th.getCause();
                                    if (cause3 != null) {
                                        throw cause3;
                                    }
                                }
                            } else {
                                try {
                                    ((Class) getCode.CancelReason(KeyEvent.normalizeMetaState(0) + 43, 846 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (18748 - KeyEvent.getDeadChar(0, 0)))).getField("get").set(((Class) getCode.CancelReason(30 - ((Process.getThreadPriority(0) + 20) >> 6), 725 - TextUtils.indexOf("", '0', 0), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)))).getMethod(WebComponentsConstants.CLEAR, (Class[]) null).invoke(obj2, (Object[]) null), invoke2);
                                    try {
                                        ((Class) getCode.CancelReason(42 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 10024 - Color.argb(0, 0, 0, 0), (char) (ImageFormat.getBitsPerPixel(0) + 12279))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{"Collect network statistics finished"});
                                        try {
                                            builder.putLong("devicedata.netstats.end", ((Long) ((Class) getCode.CancelReason(62 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 11026, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 30574))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue());
                                            try {
                                                int i11 = 79 / 0;
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        } catch (Throwable th4) {
                                            if (cause != null) {
                                                throw cause;
                                            }
                                            throw th4;
                                        }
                                    } finally {
                                        cause = th4.getCause();
                                        if (cause != null) {
                                            throw cause;
                                        }
                                    }
                                } finally {
                                    Throwable cause4 = th.getCause();
                                    if (cause4 != null) {
                                        throw cause4;
                                    }
                                }
                            }
                            int i12 = getCode + 11;
                            valueOf = i12 % 128;
                            int i13 = i12 % 2;
                        }
                        return builder.build();
                    } finally {
                        Throwable cause5 = th.getCause();
                        if (cause5 != null) {
                            throw cause5;
                        }
                    }
                } finally {
                    Throwable cause6 = th.getCause();
                    if (cause6 != null) {
                        throw cause6;
                    }
                }
            } finally {
                Throwable cause7 = th.getCause();
                if (cause7 != null) {
                    throw cause7;
                }
            }
        } finally {
            Throwable cause8 = th.getCause();
            if (cause8 != null) {
                throw cause8;
            }
        }
    }
}
