package com.geocomply.provider.predict.worker;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.WorkerParameters;
import java.util.concurrent.TimeUnit;

public class IntervalWarmUpLocationProvidersWorker extends Worker {
    @VisibleForTesting
    private static Handler BuildConfig = null;
    private static char[] CancelReason = {'{', 253, 254, 248, 252, 259};
    private static int valueOf = 1;
    private static int values;

    public IntervalWarmUpLocationProvidersWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getCode(java.lang.String r12, int[] r13, boolean r14, java.lang.Object[] r15) {
        /*
            if (r12 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r12 = r12.getBytes(r0)
        L_0x0008:
            byte[] r12 = (byte[]) r12
            java.lang.Object r0 = com.geocomply.internal.WorkContinuation.valueOf
            monitor-enter(r0)
            r1 = 0
            r2 = r13[r1]     // Catch:{ all -> 0x008b }
            r3 = 1
            r4 = r13[r3]     // Catch:{ all -> 0x008b }
            r5 = 2
            r6 = r13[r5]     // Catch:{ all -> 0x008b }
            r7 = 3
            r7 = r13[r7]     // Catch:{ all -> 0x008b }
            char[] r8 = CancelReason     // Catch:{ all -> 0x008b }
            char[] r9 = new char[r4]     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x008b }
            if (r12 == 0) goto L_0x0047
            char[] r2 = new char[r4]     // Catch:{ all -> 0x008b }
            com.geocomply.internal.WorkContinuation.values = r1     // Catch:{ all -> 0x008b }
            r8 = 0
        L_0x0027:
            int r10 = com.geocomply.internal.WorkContinuation.values     // Catch:{ all -> 0x008b }
            if (r10 >= r4) goto L_0x0046
            byte r11 = r12[r10]     // Catch:{ all -> 0x008b }
            if (r11 != r3) goto L_0x0038
            char r11 = r9[r10]     // Catch:{ all -> 0x008b }
            int r11 = r11 << r3
            int r11 = r11 + r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x008b }
            r2[r10] = r8     // Catch:{ all -> 0x008b }
            goto L_0x003f
        L_0x0038:
            char r11 = r9[r10]     // Catch:{ all -> 0x008b }
            int r11 = r11 << r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x008b }
            r2[r10] = r8     // Catch:{ all -> 0x008b }
        L_0x003f:
            char r8 = r2[r10]     // Catch:{ all -> 0x008b }
            int r10 = r10 + 1
            com.geocomply.internal.WorkContinuation.values = r10     // Catch:{ all -> 0x008b }
            goto L_0x0027
        L_0x0046:
            r9 = r2
        L_0x0047:
            if (r7 <= 0) goto L_0x0056
            char[] r12 = new char[r4]     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r9, r1, r12, r1, r4)     // Catch:{ all -> 0x008b }
            int r2 = r4 - r7
            java.lang.System.arraycopy(r12, r1, r9, r2, r7)     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r12, r7, r9, r1, r2)     // Catch:{ all -> 0x008b }
        L_0x0056:
            if (r14 == 0) goto L_0x006d
            char[] r12 = new char[r4]     // Catch:{ all -> 0x008b }
            com.geocomply.internal.WorkContinuation.values = r1     // Catch:{ all -> 0x008b }
        L_0x005c:
            int r14 = com.geocomply.internal.WorkContinuation.values     // Catch:{ all -> 0x008b }
            if (r14 >= r4) goto L_0x006c
            int r2 = r4 - r14
            int r2 = r2 - r3
            char r2 = r9[r2]     // Catch:{ all -> 0x008b }
            r12[r14] = r2     // Catch:{ all -> 0x008b }
            int r14 = r14 + 1
            com.geocomply.internal.WorkContinuation.values = r14     // Catch:{ all -> 0x008b }
            goto L_0x005c
        L_0x006c:
            r9 = r12
        L_0x006d:
            if (r6 <= 0) goto L_0x0082
            com.geocomply.internal.WorkContinuation.values = r1     // Catch:{ all -> 0x008b }
        L_0x0071:
            int r12 = com.geocomply.internal.WorkContinuation.values     // Catch:{ all -> 0x008b }
            if (r12 >= r4) goto L_0x0082
            char r14 = r9[r12]     // Catch:{ all -> 0x008b }
            r2 = r13[r5]     // Catch:{ all -> 0x008b }
            int r14 = r14 - r2
            char r14 = (char) r14     // Catch:{ all -> 0x008b }
            r9[r12] = r14     // Catch:{ all -> 0x008b }
            int r12 = r12 + 1
            com.geocomply.internal.WorkContinuation.values = r12     // Catch:{ all -> 0x008b }
            goto L_0x0071
        L_0x0082:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x008b }
            r12.<init>(r9)     // Catch:{ all -> 0x008b }
            monitor-exit(r0)     // Catch:{ all -> 0x008b }
            r15[r1] = r12
            return
        L_0x008b:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.provider.predict.worker.IntervalWarmUpLocationProvidersWorker.getCode(java.lang.String, int[], boolean, java.lang.Object[]):void");
    }

    public static OneTimeWorkRequest valueOf(@NonNull Handler handler, long j10, long j11) {
        boolean z10;
        Class<IntervalWarmUpLocationProvidersWorker> cls = IntervalWarmUpLocationProvidersWorker.class;
        BuildConfig = handler;
        OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(cls).setInitialDelay(j10, TimeUnit.MILLISECONDS).setInputData(new Data.Builder().putLong("warm_up_interval_ms", j11).build())).addTag(cls.getSimpleName())).build();
        int i10 = valueOf + 95;
        values = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return oneTimeWorkRequest;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0020, code lost:
        if (r6 < com.urbanairship.remotedata.RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS) goto L_0x0146;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x014a, code lost:
        return com.geocomply.workmanager.Worker.Result.success();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0039, code lost:
        if (r4 != '+') goto L_0x003b;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.geocomply.workmanager.Worker.Result doWork() {
        /*
            r15 = this;
            java.lang.String r0 = "values"
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            int r2 = values
            int r2 = r2 + 33
            int r3 = r2 % 128
            valueOf = r3
            r3 = 2
            int r2 = r2 % r3
            r4 = 10000(0x2710, double:4.9407E-320)
            java.lang.String r6 = "warm_up_interval_ms"
            if (r2 != 0) goto L_0x0024
            com.geocomply.workmanager.datatypes.Data r2 = r15.getInputData()
            r7 = 1
            long r6 = r2.getLong(r6, r7)
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 >= 0) goto L_0x003b
            goto L_0x0146
        L_0x0024:
            com.geocomply.workmanager.datatypes.Data r2 = r15.getInputData()
            r7 = 0
            long r6 = r2.getLong(r6, r7)
            r2 = 43
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x0037
            r4 = 43
            goto L_0x0039
        L_0x0037:
            r4 = 50
        L_0x0039:
            if (r4 == r2) goto L_0x0146
        L_0x003b:
            java.lang.String r2 = "PredictorProvider doWork screen warm up interval location provider "
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x013d }
            r8 = 0
            r5[r8] = r2     // Catch:{ all -> 0x013d }
            int r2 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ all -> 0x013d }
            int r2 = 41 - r2
            int r9 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x013d }
            byte r9 = (byte) r9     // Catch:{ all -> 0x013d }
            int r9 = 10023 - r9
            int r10 = android.view.View.MeasureSpec.getSize(r8)     // Catch:{ all -> 0x013d }
            int r10 = 12278 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x013d }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r9, r10)     // Catch:{ all -> 0x013d }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x013d }
            java.lang.Class[] r9 = new java.lang.Class[r4]     // Catch:{ all -> 0x013d }
            r9[r8] = r1     // Catch:{ all -> 0x013d }
            java.lang.reflect.Method r2 = r2.getMethod(r0, r9)     // Catch:{ all -> 0x013d }
            r9 = 0
            r2.invoke(r9, r5)     // Catch:{ all -> 0x013d }
            android.os.Handler r2 = BuildConfig
            java.lang.String r5 = ""
            r10 = 3
            if (r2 == 0) goto L_0x00e5
            int r2 = valueOf
            int r2 = r2 + 71
            int r11 = r2 % 128
            values = r11
            int r2 = r2 % r3
            android.content.Context r2 = r15.getApplicationContext()
            android.os.Handler r11 = BuildConfig
            r12 = 4
            int[] r12 = new int[r12]
            r12 = {0, 6, 147, 5} // fill-array
            java.lang.Object[] r13 = new java.lang.Object[r4]
            java.lang.String r14 = "\u0000\u0001\u0001\u0000\u0001\u0001"
            getCode(r14, r12, r8, r13)
            r12 = r13[r8]
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r12 = r12.intern()
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x00dc }
            r13[r3] = r12     // Catch:{ all -> 0x00dc }
            r13[r4] = r11     // Catch:{ all -> 0x00dc }
            r13[r8] = r2     // Catch:{ all -> 0x00dc }
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00dc }
            int r2 = r2 >> 16
            int r2 = r2 + 66
            r11 = 48
            int r11 = android.text.TextUtils.indexOf(r5, r11, r8)     // Catch:{ all -> 0x00dc }
            int r11 = r11 + 10354
            r12 = 63011(0xf623, float:8.8297E-41)
            int r14 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x00dc }
            int r14 = r14 >> 24
            int r14 = r14 + r12
            char r12 = (char) r14     // Catch:{ all -> 0x00dc }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r11, r12)     // Catch:{ all -> 0x00dc }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x00dc }
            java.lang.String r11 = "BuildConfig"
            java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x00dc }
            java.lang.Class<android.content.Context> r14 = android.content.Context.class
            r12[r8] = r14     // Catch:{ all -> 0x00dc }
            java.lang.Class<android.os.Handler> r14 = android.os.Handler.class
            r12[r4] = r14     // Catch:{ all -> 0x00dc }
            r12[r3] = r1     // Catch:{ all -> 0x00dc }
            java.lang.reflect.Method r2 = r2.getMethod(r11, r12)     // Catch:{ all -> 0x00dc }
            r2.invoke(r9, r13)     // Catch:{ all -> 0x00dc }
            int r2 = values
            int r2 = r2 + 15
            int r11 = r2 % 128
            valueOf = r11
            int r2 = r2 % r3
            goto L_0x00e5
        L_0x00dc:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00e4
            throw r1
        L_0x00e4:
            throw r0
        L_0x00e5:
            java.lang.Thread.sleep(r6)     // Catch:{ Exception -> 0x00ed }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.retry()     // Catch:{ Exception -> 0x00ed }
            return r0
        L_0x00ed:
            r2 = move-exception
            java.lang.String r6 = "An error occurred while delay a worker. Details: {0}."
            java.lang.Object[] r7 = new java.lang.Object[r4]
            java.lang.String r11 = r2.getMessage()
            r7[r8] = r11
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0134 }
            r11[r3] = r7     // Catch:{ all -> 0x0134 }
            r11[r4] = r6     // Catch:{ all -> 0x0134 }
            r11[r8] = r2     // Catch:{ all -> 0x0134 }
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)     // Catch:{ all -> 0x0134 }
            int r6 = 41 - r6
            int r5 = android.text.TextUtils.indexOf(r5, r5)     // Catch:{ all -> 0x0134 }
            int r5 = r5 + 10024
            int r7 = android.view.View.MeasureSpec.getSize(r8)     // Catch:{ all -> 0x0134 }
            int r7 = 12278 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x0134 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r5, r7)     // Catch:{ all -> 0x0134 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0134 }
            java.lang.Class[] r6 = new java.lang.Class[r10]     // Catch:{ all -> 0x0134 }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r6[r8] = r7     // Catch:{ all -> 0x0134 }
            r6[r4] = r1     // Catch:{ all -> 0x0134 }
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            r6[r3] = r1     // Catch:{ all -> 0x0134 }
            java.lang.reflect.Method r0 = r5.getMethod(r0, r6)     // Catch:{ all -> 0x0134 }
            r0.invoke(r9, r11)     // Catch:{ all -> 0x0134 }
            r2.printStackTrace()
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success()
            return r0
        L_0x0134:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x013c
            throw r1
        L_0x013c:
            throw r0
        L_0x013d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0145
            throw r1
        L_0x0145:
            throw r0
        L_0x0146:
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.provider.predict.worker.IntervalWarmUpLocationProvidersWorker.doWork():com.geocomply.workmanager.Worker$Result");
    }
}
