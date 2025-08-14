package com.geocomply.client.worker;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.geocomply.client.getCode;
import com.geocomply.internal.getCustomFields;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.WorkerParameters;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public class PreScanWifiAPsWorker extends Worker {
    @VisibleForTesting
    static Handler BuildConfig = null;
    private static int ClientDeviceConfigListenerNotFoundException = 1;
    private static int getMessage = 0;
    private static long put = -8503060637814572569L;
    @VisibleForTesting
    private Handler CancelReason = null;
    @VisibleForTesting
    private CountDownLatch CustomFields = new CountDownLatch(1);
    @VisibleForTesting
    private BroadcastReceiver fromCode = new BroadcastReceiver() {
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: java.lang.Object[]} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onReceive(android.content.Context r19, android.content.Intent r20) {
            /*
                r18 = this;
                r1 = r18
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                java.lang.String r3 = "values"
                java.lang.String r4 = "PreScanWifiAps:"
                java.lang.String r5 = ""
                r7 = 2
                r8 = 0
                r10 = 0
                r11 = 1
                r12 = 0
                r0 = r19
                r0.unregisterReceiver(r1)     // Catch:{ Exception -> 0x0216 }
                long r13 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x020d }
                int r0 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
                int r0 = r0 + 63
                int r13 = android.view.View.MeasureSpec.getSize(r12)     // Catch:{ all -> 0x020d }
                int r13 = r13 + 10065
                int r14 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x020d }
                int r14 = r14 >> 16
                int r14 = 14514 - r14
                char r14 = (char) r14     // Catch:{ all -> 0x020d }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r14)     // Catch:{ all -> 0x020d }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x020d }
                java.lang.String r13 = "getCode"
                java.lang.reflect.Method r0 = r0.getMethod(r13, r10)     // Catch:{ all -> 0x020d }
                java.lang.Object r0 = r0.invoke(r10, r10)     // Catch:{ all -> 0x020d }
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x020d }
                boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x020d }
                if (r0 == 0) goto L_0x0051
                java.lang.String r0 = "resultsUpdated"
                r13 = r20
                boolean r0 = r13.getBooleanExtra(r0, r12)     // Catch:{ Exception -> 0x0216 }
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ Exception -> 0x0216 }
                goto L_0x0052
            L_0x0051:
                r0 = r10
            L_0x0052:
                com.geocomply.client.worker.PreScanWifiAPsWorker r13 = com.geocomply.client.worker.PreScanWifiAPsWorker.this     // Catch:{ Exception -> 0x0216 }
                java.lang.String r13 = r13.values     // Catch:{ Exception -> 0x0216 }
                android.os.Bundle r13 = com.geocomply.client.worker.PreScanWifiAPsWorker.valueOf((java.lang.String) r13, (java.lang.Boolean) r0)     // Catch:{ Exception -> 0x0216 }
                android.os.Handler r14 = com.geocomply.client.worker.PreScanWifiAPsWorker.BuildConfig     // Catch:{ Exception -> 0x0216 }
                java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x0204 }
                r15[r11] = r13     // Catch:{ all -> 0x0204 }
                r15[r12] = r14     // Catch:{ all -> 0x0204 }
                int r13 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0204 }
                int r13 = r13 >> 16
                int r13 = r13 + 62
                long r16 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0204 }
                r14 = 0
                int r6 = (r16 > r8 ? 1 : (r16 == r8 ? 0 : -1))
                int r6 = 11028 - r6
                float r16 = android.graphics.PointF.length(r14, r14)     // Catch:{ all -> 0x0204 }
                int r8 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
                int r8 = 30574 - r8
                char r8 = (char) r8     // Catch:{ all -> 0x0204 }
                java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r13, r6, r8)     // Catch:{ all -> 0x0204 }
                java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0204 }
                java.lang.String r8 = "CancelReason"
                java.lang.Class[] r9 = new java.lang.Class[r7]     // Catch:{ all -> 0x0204 }
                java.lang.Class<android.os.Handler> r13 = android.os.Handler.class
                r9[r12] = r13     // Catch:{ all -> 0x0204 }
                java.lang.Class<android.os.Bundle> r13 = android.os.Bundle.class
                r9[r11] = r13     // Catch:{ all -> 0x0204 }
                java.lang.reflect.Method r6 = r6.getMethod(r8, r9)     // Catch:{ all -> 0x0204 }
                r6.invoke(r10, r15)     // Catch:{ all -> 0x0204 }
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0216 }
                r6.<init>(r4)     // Catch:{ Exception -> 0x0216 }
                com.geocomply.client.worker.PreScanWifiAPsWorker r8 = com.geocomply.client.worker.PreScanWifiAPsWorker.this     // Catch:{ Exception -> 0x0216 }
                java.lang.String r8 = r8.values     // Catch:{ Exception -> 0x0216 }
                r6.append(r8)     // Catch:{ Exception -> 0x0216 }
                java.lang.String r8 = ": cache enabled = "
                r6.append(r8)     // Catch:{ Exception -> 0x0216 }
                com.geocomply.client.worker.PreScanWifiAPsWorker r8 = com.geocomply.client.worker.PreScanWifiAPsWorker.this     // Catch:{ Exception -> 0x0216 }
                com.geocomply.internal.getCustomFields r8 = r8.valueOf     // Catch:{ Exception -> 0x0216 }
                if (r8 == 0) goto L_0x00b2
                boolean r8 = r8.CancelReason     // Catch:{ Exception -> 0x0216 }
                if (r8 == 0) goto L_0x00b2
                r8 = 1
                goto L_0x00b3
            L_0x00b2:
                r8 = 0
            L_0x00b3:
                r6.append(r8)     // Catch:{ Exception -> 0x0216 }
                java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x0216 }
                java.lang.Object[] r8 = new java.lang.Object[r11]     // Catch:{ all -> 0x01fb }
                r8[r12] = r6     // Catch:{ all -> 0x01fb }
                int r6 = android.view.Gravity.getAbsoluteGravity(r12, r12)     // Catch:{ all -> 0x01fb }
                int r6 = 41 - r6
                int r9 = android.graphics.Color.red(r12)     // Catch:{ all -> 0x01fb }
                int r9 = 10024 - r9
                int r13 = android.graphics.Color.argb(r12, r12, r12, r12)     // Catch:{ all -> 0x01fb }
                int r13 = 12278 - r13
                char r13 = (char) r13     // Catch:{ all -> 0x01fb }
                java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r13)     // Catch:{ all -> 0x01fb }
                java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x01fb }
                java.lang.Class[] r9 = new java.lang.Class[r11]     // Catch:{ all -> 0x01fb }
                r9[r12] = r2     // Catch:{ all -> 0x01fb }
                java.lang.reflect.Method r6 = r6.getMethod(r3, r9)     // Catch:{ all -> 0x01fb }
                r6.invoke(r10, r8)     // Catch:{ all -> 0x01fb }
                com.geocomply.client.worker.PreScanWifiAPsWorker r6 = com.geocomply.client.worker.PreScanWifiAPsWorker.this     // Catch:{ Exception -> 0x0216 }
                com.geocomply.internal.getCustomFields r6 = r6.valueOf     // Catch:{ Exception -> 0x0216 }
                if (r6 == 0) goto L_0x01a9
                boolean r6 = r6.CancelReason     // Catch:{ Exception -> 0x0216 }
                if (r6 == 0) goto L_0x01a9
                int r6 = android.os.Process.myTid()     // Catch:{ all -> 0x01a0 }
                int r6 = r6 >> 22
                int r6 = r6 + 62
                int r8 = android.os.Process.myTid()     // Catch:{ all -> 0x01a0 }
                int r8 = r8 >> 22
                int r8 = 11027 - r8
                float r9 = android.graphics.PointF.length(r14, r14)     // Catch:{ all -> 0x01a0 }
                int r9 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
                int r9 = 30574 - r9
                char r9 = (char) r9     // Catch:{ all -> 0x01a0 }
                java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r8, r9)     // Catch:{ all -> 0x01a0 }
                java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x01a0 }
                java.lang.String r8 = "clear"
                java.lang.reflect.Method r6 = r6.getMethod(r8, r10)     // Catch:{ all -> 0x01a0 }
                java.lang.Object r6 = r6.invoke(r10, r10)     // Catch:{ all -> 0x01a0 }
                if (r6 == 0) goto L_0x01a9
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0216 }
                r8.<init>(r4)     // Catch:{ Exception -> 0x0216 }
                com.geocomply.client.worker.PreScanWifiAPsWorker r9 = com.geocomply.client.worker.PreScanWifiAPsWorker.this     // Catch:{ Exception -> 0x0216 }
                java.lang.String r9 = r9.values     // Catch:{ Exception -> 0x0216 }
                r8.append(r9)     // Catch:{ Exception -> 0x0216 }
                java.lang.String r9 = ": cached scanned wifi APs"
                r8.append(r9)     // Catch:{ Exception -> 0x0216 }
                java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x0216 }
                java.lang.Object[] r9 = new java.lang.Object[r11]     // Catch:{ all -> 0x0197 }
                r9[r12] = r8     // Catch:{ all -> 0x0197 }
                int r8 = android.text.TextUtils.getOffsetBefore(r5, r12)     // Catch:{ all -> 0x0197 }
                int r8 = r8 + 41
                r13 = 48
                int r14 = android.text.TextUtils.lastIndexOf(r5, r13)     // Catch:{ all -> 0x0197 }
                int r13 = 10023 - r14
                int r14 = android.view.MotionEvent.axisFromString(r5)     // Catch:{ all -> 0x0197 }
                int r14 = 12277 - r14
                char r14 = (char) r14     // Catch:{ all -> 0x0197 }
                java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r13, r14)     // Catch:{ all -> 0x0197 }
                java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0197 }
                java.lang.Class[] r13 = new java.lang.Class[r11]     // Catch:{ all -> 0x0197 }
                r13[r12] = r2     // Catch:{ all -> 0x0197 }
                java.lang.reflect.Method r8 = r8.getMethod(r3, r13)     // Catch:{ all -> 0x0197 }
                r8.invoke(r10, r9)     // Catch:{ all -> 0x0197 }
                java.lang.Object[] r8 = new java.lang.Object[r11]     // Catch:{ all -> 0x018e }
                r8[r12] = r6     // Catch:{ all -> 0x018e }
                r6 = 48
                int r9 = android.text.TextUtils.indexOf(r5, r6)     // Catch:{ all -> 0x018e }
                int r9 = r9 + 43
                int r6 = android.os.Process.getThreadPriority(r12)     // Catch:{ all -> 0x018e }
                int r6 = r6 + 20
                int r6 = r6 >> 6
                int r6 = r6 + 9598
                r13 = 44260(0xace4, float:6.2021E-41)
                r14 = 0
                int r16 = android.widget.ExpandableListView.getPackedPositionType(r14)     // Catch:{ all -> 0x018e }
                int r13 = r16 + r13
                char r13 = (char) r13     // Catch:{ all -> 0x018e }
                java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r9, r6, r13)     // Catch:{ all -> 0x018e }
                java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x018e }
                java.lang.String r9 = "BuildConfig"
                java.lang.Class[] r13 = new java.lang.Class[r11]     // Catch:{ all -> 0x018e }
                java.lang.Class<java.util.List> r14 = java.util.List.class
                r13[r12] = r14     // Catch:{ all -> 0x018e }
                java.lang.reflect.Method r6 = r6.getMethod(r9, r13)     // Catch:{ all -> 0x018e }
                r6.invoke(r10, r8)     // Catch:{ all -> 0x018e }
                goto L_0x01a9
            L_0x018e:
                r0 = move-exception
                java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0216 }
                if (r6 == 0) goto L_0x0196
                throw r6     // Catch:{ Exception -> 0x0216 }
            L_0x0196:
                throw r0     // Catch:{ Exception -> 0x0216 }
            L_0x0197:
                r0 = move-exception
                java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0216 }
                if (r6 == 0) goto L_0x019f
                throw r6     // Catch:{ Exception -> 0x0216 }
            L_0x019f:
                throw r0     // Catch:{ Exception -> 0x0216 }
            L_0x01a0:
                r0 = move-exception
                java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0216 }
                if (r6 == 0) goto L_0x01a8
                throw r6     // Catch:{ Exception -> 0x0216 }
            L_0x01a8:
                throw r0     // Catch:{ Exception -> 0x0216 }
            L_0x01a9:
                com.geocomply.client.worker.PreScanWifiAPsWorker r6 = com.geocomply.client.worker.PreScanWifiAPsWorker.this     // Catch:{ Exception -> 0x0216 }
                com.geocomply.client.worker.PreScanWifiAPsWorker.BuildConfig(r6)     // Catch:{ Exception -> 0x0216 }
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0216 }
                r6.<init>(r4)     // Catch:{ Exception -> 0x0216 }
                com.geocomply.client.worker.PreScanWifiAPsWorker r8 = com.geocomply.client.worker.PreScanWifiAPsWorker.this     // Catch:{ Exception -> 0x0216 }
                java.lang.String r8 = r8.values     // Catch:{ Exception -> 0x0216 }
                r6.append(r8)     // Catch:{ Exception -> 0x0216 }
                java.lang.String r8 = ": end with result = "
                r6.append(r8)     // Catch:{ Exception -> 0x0216 }
                r6.append(r0)     // Catch:{ Exception -> 0x0216 }
                java.lang.String r0 = r6.toString()     // Catch:{ Exception -> 0x0216 }
                java.lang.Object[] r6 = new java.lang.Object[r11]     // Catch:{ all -> 0x01f2 }
                r6[r12] = r0     // Catch:{ all -> 0x01f2 }
                int r0 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x01f2 }
                int r0 = r0 >> 16
                int r0 = 41 - r0
                int r8 = android.graphics.Color.alpha(r12)     // Catch:{ all -> 0x01f2 }
                int r8 = 10024 - r8
                int r9 = android.graphics.Color.alpha(r12)     // Catch:{ all -> 0x01f2 }
                int r9 = 12278 - r9
                char r9 = (char) r9     // Catch:{ all -> 0x01f2 }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r8, r9)     // Catch:{ all -> 0x01f2 }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01f2 }
                java.lang.Class[] r8 = new java.lang.Class[r11]     // Catch:{ all -> 0x01f2 }
                r8[r12] = r2     // Catch:{ all -> 0x01f2 }
                java.lang.reflect.Method r0 = r0.getMethod(r3, r8)     // Catch:{ all -> 0x01f2 }
                r0.invoke(r10, r6)     // Catch:{ all -> 0x01f2 }
                goto L_0x027a
            L_0x01f2:
                r0 = move-exception
                java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0216 }
                if (r6 == 0) goto L_0x01fa
                throw r6     // Catch:{ Exception -> 0x0216 }
            L_0x01fa:
                throw r0     // Catch:{ Exception -> 0x0216 }
            L_0x01fb:
                r0 = move-exception
                java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0216 }
                if (r6 == 0) goto L_0x0203
                throw r6     // Catch:{ Exception -> 0x0216 }
            L_0x0203:
                throw r0     // Catch:{ Exception -> 0x0216 }
            L_0x0204:
                r0 = move-exception
                java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0216 }
                if (r6 == 0) goto L_0x020c
                throw r6     // Catch:{ Exception -> 0x0216 }
            L_0x020c:
                throw r0     // Catch:{ Exception -> 0x0216 }
            L_0x020d:
                r0 = move-exception
                java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0216 }
                if (r6 == 0) goto L_0x0215
                throw r6     // Catch:{ Exception -> 0x0216 }
            L_0x0215:
                throw r0     // Catch:{ Exception -> 0x0216 }
            L_0x0216:
                r0 = move-exception
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>(r4)
                com.geocomply.client.worker.PreScanWifiAPsWorker r4 = com.geocomply.client.worker.PreScanWifiAPsWorker.this
                java.lang.String r4 = r4.values
                r6.append(r4)
                java.lang.String r4 = ": an exception while handling scan result. Details: {0}"
                r6.append(r4)
                java.lang.String r4 = r6.toString()
                java.lang.Object[] r6 = new java.lang.Object[r11]
                java.lang.String r8 = r0.getMessage()
                r6[r12] = r8
                r8 = 4
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0280 }
                r13 = 3
                r9[r13] = r6     // Catch:{ all -> 0x0280 }
                r9[r7] = r4     // Catch:{ all -> 0x0280 }
                java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0280 }
                r9[r11] = r4     // Catch:{ all -> 0x0280 }
                r9[r12] = r0     // Catch:{ all -> 0x0280 }
                r4 = 48
                int r0 = android.text.TextUtils.lastIndexOf(r5, r4)     // Catch:{ all -> 0x0280 }
                int r0 = r0 + 42
                long r4 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0280 }
                r14 = 0
                int r6 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
                int r6 = r6 + 10023
                int r4 = android.os.Process.myTid()     // Catch:{ all -> 0x0280 }
                int r4 = r4 >> 22
                int r4 = 12278 - r4
                char r4 = (char) r4     // Catch:{ all -> 0x0280 }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r4)     // Catch:{ all -> 0x0280 }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0280 }
                java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch:{ all -> 0x0280 }
                java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
                r4[r12] = r5     // Catch:{ all -> 0x0280 }
                java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0280 }
                r4[r11] = r5     // Catch:{ all -> 0x0280 }
                r4[r7] = r2     // Catch:{ all -> 0x0280 }
                java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
                r4[r13] = r2     // Catch:{ all -> 0x0280 }
                java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x0280 }
                r0.invoke(r10, r9)     // Catch:{ all -> 0x0280 }
            L_0x027a:
                com.geocomply.client.worker.PreScanWifiAPsWorker r0 = com.geocomply.client.worker.PreScanWifiAPsWorker.this
                com.geocomply.client.worker.PreScanWifiAPsWorker.valueOf(r0)
                return
            L_0x0280:
                r0 = move-exception
                java.lang.Throwable r2 = r0.getCause()
                if (r2 == 0) goto L_0x0288
                throw r2
            L_0x0288:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.PreScanWifiAPsWorker.AnonymousClass2.onReceive(android.content.Context, android.content.Intent):void");
        }
    };
    @VisibleForTesting
    private Runnable getCode = null;
    @VisibleForTesting
    getCustomFields valueOf;
    @VisibleForTesting
    final String values;

    public PreScanWifiAPsWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Data inputData = getInputData();
        Object[] objArr = new Object[1];
        getCode("?㸂ꖶ?螊觐혍ꐗ㭸鿤", (Process.myTid() >> 22) + 1, objArr);
        this.values = inputData.getString(((String) objArr[0]).intern());
    }

    static /* synthetic */ void BuildConfig(PreScanWifiAPsWorker preScanWifiAPsWorker) {
        int i10 = ClientDeviceConfigListenerNotFoundException + 11;
        getMessage = i10 % 128;
        char c10 = i10 % 2 != 0 ? 'C' : 27;
        preScanWifiAPsWorker.put();
        if (c10 == 'C') {
            throw null;
        }
    }

    static /* synthetic */ Bundle CancelReason() {
        int i10 = ClientDeviceConfigListenerNotFoundException + 31;
        getMessage = i10 % 128;
        int i11 = i10 % 2;
        Bundle valueOf2 = valueOf();
        int i12 = ClientDeviceConfigListenerNotFoundException + 11;
        getMessage = i12 % 128;
        int i13 = i12 % 2;
        return valueOf2;
    }

    static /* synthetic */ void getCode(PreScanWifiAPsWorker preScanWifiAPsWorker) {
        int i10 = ClientDeviceConfigListenerNotFoundException + 121;
        getMessage = i10 % 128;
        int i11 = i10 % 2;
        preScanWifiAPsWorker.BuildConfig();
        int i12 = getMessage + 113;
        ClientDeviceConfigListenerNotFoundException = i12 % 128;
        int i13 = i12 % 2;
    }

    private void put() {
        int i10 = ClientDeviceConfigListenerNotFoundException + 89;
        getMessage = i10 % 128;
        int i11 = i10 % 2;
        this.CustomFields.countDown();
        int i12 = getMessage + 75;
        ClientDeviceConfigListenerNotFoundException = i12 % 128;
        int i13 = i12 % 2;
    }

    static /* synthetic */ Bundle valueOf(String str, Boolean bool) {
        int i10 = getMessage + 87;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        int i11 = i10 % 2;
        Bundle values2 = values(str, bool);
        int i12 = getMessage + 101;
        ClientDeviceConfigListenerNotFoundException = i12 % 128;
        int i13 = i12 % 2;
        return values2;
    }

    private void values() {
        Throwable cause;
        Throwable cause2;
        Class<String> cls = String.class;
        try {
            char c10 = 0;
            Context context = (Context) ((Class) getCode.CancelReason(MotionEvent.axisFromString("") + 50, TextUtils.indexOf("", '0', 0, 0) + 11090, (char) (-1 - ExpandableListView.getPackedPositionChild(0)))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
            if (context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
                context.registerReceiver(this.fromCode, intentFilter);
                try {
                    boolean booleanValue = ((Boolean) ((Class) getCode.CancelReason(61 - ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 11027, (char) (-16746642 - Color.rgb(0, 0, 0)))).getMethod("EncryptRequestException", (Class[]) null).invoke((Object) null, (Object[]) null)).booleanValue();
                    Bundle values2 = values(this.values, booleanValue);
                    Handler handler = BuildConfig;
                    try {
                        Object[] objArr = new Object[2];
                        objArr[1] = values2;
                        objArr[0] = handler;
                        ((Class) getCode.CancelReason(62 - (ViewConfiguration.getPressedStateDuration() >> 16), 11027 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 30574))).getMethod("CancelReason", new Class[]{Handler.class, Bundle.class}).invoke((Object) null, objArr);
                        StringBuilder sb2 = new StringBuilder("PreScanWifiAps:");
                        sb2.append(this.values);
                        sb2.append(": start with result = ");
                        sb2.append(booleanValue);
                        try {
                            ((Class) getCode.CancelReason(41 - (Process.myPid() >> 22), TextUtils.getCapsMode("", 0, 0) + 10024, (char) (12278 - (ViewConfiguration.getEdgeSlop() >> 16)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
                            if ((booleanValue ? (char) 7 : 10) != 10) {
                                int i10 = ClientDeviceConfigListenerNotFoundException + 65;
                                getMessage = i10 % 128;
                                if ((i10 % 2 != 0 ? (char) 11 : 25) != 25) {
                                    try {
                                        try {
                                            ((Class) getCode.CancelReason(42 - (KeyEvent.getMaxKeyCode() >> 16), Color.alpha(0) + 9598, (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 44260))).getMethod("CancelReason", new Class[]{Long.TYPE}).invoke((Object) null, new Object[]{Long.valueOf(((Long) ((Class) getCode.CancelReason(KeyEvent.getDeadChar(0, 0) + 62, 11027 - Gravity.getAbsoluteGravity(0, 0), (char) (30574 - (ViewConfiguration.getPressedStateDuration() >> 16)))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue())});
                                            int i11 = 13 / 0;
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
                                } else {
                                    try {
                                        try {
                                            ((Class) getCode.CancelReason(Color.green(0) + 42, 9598 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (44260 - TextUtils.getTrimmedLength("")))).getMethod("CancelReason", new Class[]{Long.TYPE}).invoke((Object) null, new Object[]{Long.valueOf(((Long) ((Class) getCode.CancelReason(62 - TextUtils.indexOf("", ""), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 11027, (char) (30622 - AndroidCharacter.getMirror('0')))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue())});
                                        } catch (Throwable th3) {
                                            if (cause != null) {
                                                throw cause;
                                            }
                                            throw th3;
                                        }
                                    } finally {
                                        cause = th3.getCause();
                                        if (cause != null) {
                                            throw cause;
                                        }
                                    }
                                }
                                int i12 = ClientDeviceConfigListenerNotFoundException + 77;
                                getMessage = i12 % 128;
                                if (i12 % 2 == 0) {
                                    c10 = 'K';
                                }
                                if (c10 != 'K') {
                                    throw null;
                                }
                                return;
                            }
                            BuildConfig();
                            getCode();
                        } finally {
                            Throwable cause3 = th.getCause();
                            if (cause3 != null) {
                                throw cause3;
                            }
                        }
                    } finally {
                        Throwable cause4 = th.getCause();
                        if (cause4 != null) {
                            throw cause4;
                        }
                    }
                } finally {
                    Throwable cause5 = th.getCause();
                    if (cause5 != null) {
                        throw cause5;
                    }
                }
            } else {
                StringBuilder sb3 = new StringBuilder("PreScanWifiAps:");
                sb3.append(this.values);
                sb3.append(": context is null");
                try {
                    ((Class) getCode.CancelReason((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 40, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 10024, (char) (12277 - TextUtils.indexOf("", '0')))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb3.toString()});
                } catch (Throwable th4) {
                    Throwable cause6 = th4.getCause();
                    if (cause6 != null) {
                        throw cause6;
                    }
                    throw th4;
                }
            }
        } finally {
            Throwable cause7 = th.getCause();
            if (cause7 != null) {
                throw cause7;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.geocomply.workmanager.Worker.Result doWork() {
        /*
            r18 = this;
            r1 = r18
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.String r3 = "values"
            java.lang.String r4 = "PreScanWifiAps:"
            java.lang.String r5 = ""
            int r0 = getMessage
            r6 = 21
            int r0 = r0 + r6
            int r7 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r7
            r7 = 2
            int r0 = r0 % r7
            r8 = 0
            r10 = 1
            r11 = 0
            r12 = 0
            int r0 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x02c6 }
            int r0 = r0 >> 16
            int r0 = 42 - r0
            int r13 = android.graphics.Color.green(r12)     // Catch:{ all -> 0x02c6 }
            int r13 = r13 + 9598
            r14 = 44260(0xace4, float:6.2021E-41)
            int r15 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x02c6 }
            int r15 = r15 >> 16
            int r14 = r14 - r15
            char r14 = (char) r14     // Catch:{ all -> 0x02c6 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r14)     // Catch:{ all -> 0x02c6 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02c6 }
            java.lang.String r13 = "getCode"
            java.lang.reflect.Method r0 = r0.getMethod(r13, r11)     // Catch:{ all -> 0x02c6 }
            java.lang.Object r0 = r0.invoke(r11, r11)     // Catch:{ all -> 0x02c6 }
            com.geocomply.internal.getCustomFields r0 = (com.geocomply.internal.getCustomFields) r0     // Catch:{ all -> 0x02c6 }
            r1.valueOf = r0     // Catch:{ Exception -> 0x02cf }
            r13 = 48
            if (r0 != 0) goto L_0x0094
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02cf }
            r0.<init>(r4)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r6 = r1.values     // Catch:{ Exception -> 0x02cf }
            r0.append(r6)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r6 = ": invalid config"
            r0.append(r6)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x02cf }
            java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x008b }
            r6[r12] = r0     // Catch:{ all -> 0x008b }
            int r0 = android.graphics.Color.red(r12)     // Catch:{ all -> 0x008b }
            int r0 = 41 - r0
            int r14 = android.graphics.Color.red(r12)     // Catch:{ all -> 0x008b }
            int r14 = 10024 - r14
            int r13 = android.text.TextUtils.lastIndexOf(r5, r13, r12)     // Catch:{ all -> 0x008b }
            int r13 = 12277 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x008b }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r14, r13)     // Catch:{ all -> 0x008b }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x008b }
            java.lang.Class[] r13 = new java.lang.Class[r10]     // Catch:{ all -> 0x008b }
            r13[r12] = r2     // Catch:{ all -> 0x008b }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r13)     // Catch:{ all -> 0x008b }
            r0.invoke(r11, r6)     // Catch:{ all -> 0x008b }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success()     // Catch:{ Exception -> 0x02cf }
            return r0
        L_0x008b:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x02cf }
            if (r6 == 0) goto L_0x0093
            throw r6     // Catch:{ Exception -> 0x02cf }
        L_0x0093:
            throw r0     // Catch:{ Exception -> 0x02cf }
        L_0x0094:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02cf }
            r0.<init>(r4)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r14 = r1.values     // Catch:{ Exception -> 0x02cf }
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r14 = ": scan wifi enabled = "
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            com.geocomply.internal.getCustomFields r14 = r1.valueOf     // Catch:{ Exception -> 0x02cf }
            boolean r14 = r14.valueOf     // Catch:{ Exception -> 0x02cf }
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r14 = ", pre-scan wifi enabled = "
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            com.geocomply.internal.getCustomFields r14 = r1.valueOf     // Catch:{ Exception -> 0x02cf }
            java.util.HashMap<java.lang.String, java.lang.Boolean> r14 = r14.getCode     // Catch:{ Exception -> 0x02cf }
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r14 = ", timeout = "
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            com.geocomply.internal.getCustomFields r14 = r1.valueOf     // Catch:{ Exception -> 0x02cf }
            int r14 = r14.values     // Catch:{ Exception -> 0x02cf }
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x02cf }
            java.lang.Object[] r14 = new java.lang.Object[r10]     // Catch:{ all -> 0x02bd }
            r14[r12] = r0     // Catch:{ all -> 0x02bd }
            long r15 = android.widget.ExpandableListView.getPackedPositionForChild(r12, r12)     // Catch:{ all -> 0x02bd }
            int r0 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            int r0 = 40 - r0
            int r15 = android.text.TextUtils.indexOf(r5, r5, r12, r12)     // Catch:{ all -> 0x02bd }
            int r15 = r15 + 10024
            int r6 = android.text.TextUtils.getCapsMode(r5, r12, r12)     // Catch:{ all -> 0x02bd }
            int r6 = 12278 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x02bd }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r15, r6)     // Catch:{ all -> 0x02bd }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02bd }
            java.lang.Class[] r6 = new java.lang.Class[r10]     // Catch:{ all -> 0x02bd }
            r6[r12] = r2     // Catch:{ all -> 0x02bd }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r6)     // Catch:{ all -> 0x02bd }
            r0.invoke(r11, r14)     // Catch:{ all -> 0x02bd }
            com.geocomply.internal.getCustomFields r0 = r1.valueOf     // Catch:{ Exception -> 0x02cf }
            boolean r6 = r0.valueOf     // Catch:{ Exception -> 0x02cf }
            r14 = 30
            if (r6 == 0) goto L_0x00fb
            r6 = 21
            goto L_0x00fd
        L_0x00fb:
            r6 = 30
        L_0x00fd:
            if (r6 == r14) goto L_0x0272
            java.lang.String r6 = r1.values     // Catch:{ Exception -> 0x02cf }
            boolean r0 = r0.CancelReason(r6)     // Catch:{ Exception -> 0x02cf }
            if (r0 == 0) goto L_0x0109
            r14 = 66
        L_0x0109:
            r0 = 66
            if (r14 == r0) goto L_0x010f
            goto L_0x0272
        L_0x010f:
            int r0 = getMessage
            int r0 = r0 + 29
            int r6 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r6
            int r0 = r0 % r7
            if (r0 != 0) goto L_0x011c
            r0 = 0
            goto L_0x011d
        L_0x011c:
            r0 = 1
        L_0x011d:
            if (r0 == 0) goto L_0x026a
            com.geocomply.internal.getCustomFields r0 = r1.valueOf     // Catch:{ Exception -> 0x02cf }
            int r0 = r0.values     // Catch:{ Exception -> 0x02cf }
            if (r0 > 0) goto L_0x0127
            goto L_0x0272
        L_0x0127:
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0261 }
            int r0 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            int r0 = r0 + 41
            int r6 = android.os.Process.myPid()     // Catch:{ all -> 0x0261 }
            int r6 = r6 >> 22
            int r6 = 9598 - r6
            r14 = 44259(0xace3, float:6.202E-41)
            long r15 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0261 }
            int r17 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            int r14 = r17 + r14
            char r14 = (char) r14     // Catch:{ all -> 0x0261 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r14)     // Catch:{ all -> 0x0261 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0261 }
            java.lang.String r6 = "BuildConfig"
            java.lang.reflect.Method r0 = r0.getMethod(r6, r11)     // Catch:{ all -> 0x0261 }
            java.lang.Object r0 = r0.invoke(r11, r11)     // Catch:{ all -> 0x0261 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0261 }
            long r14 = r0.longValue()     // Catch:{ all -> 0x0261 }
            int r0 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0258 }
            int r0 = r0 >> 16
            int r0 = 62 - r0
            int r6 = android.text.TextUtils.getTrimmedLength(r5)     // Catch:{ all -> 0x0258 }
            int r6 = 11027 - r6
            float r16 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0258 }
            r17 = 0
            int r7 = (r16 > r17 ? 1 : (r16 == r17 ? 0 : -1))
            int r7 = 30574 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x0258 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r7)     // Catch:{ all -> 0x0258 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0258 }
            java.lang.String r6 = "init"
            java.lang.reflect.Method r0 = r0.getMethod(r6, r11)     // Catch:{ all -> 0x0258 }
            java.lang.Object r0 = r0.invoke(r11, r11)     // Catch:{ all -> 0x0258 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0258 }
            long r6 = r0.longValue()     // Catch:{ all -> 0x0258 }
            long r6 = r6 - r14
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02cf }
            r0.<init>(r4)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r14 = r1.values     // Catch:{ Exception -> 0x02cf }
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r14 = ": minimum interval = "
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            com.geocomply.internal.getCustomFields r14 = r1.valueOf     // Catch:{ Exception -> 0x02cf }
            int r14 = r14.BuildConfig     // Catch:{ Exception -> 0x02cf }
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r14 = ", time between = "
            r0.append(r14)     // Catch:{ Exception -> 0x02cf }
            r0.append(r6)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x02cf }
            java.lang.Object[] r14 = new java.lang.Object[r10]     // Catch:{ all -> 0x024f }
            r14[r12] = r0     // Catch:{ all -> 0x024f }
            long r15 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x024f }
            int r0 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            int r0 = r0 + 40
            int r13 = android.text.TextUtils.indexOf(r5, r13, r12)     // Catch:{ all -> 0x024f }
            int r13 = 10023 - r13
            int r15 = android.view.KeyEvent.keyCodeFromString(r5)     // Catch:{ all -> 0x024f }
            int r15 = 12278 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x024f }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r15)     // Catch:{ all -> 0x024f }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x024f }
            java.lang.Class[] r13 = new java.lang.Class[r10]     // Catch:{ all -> 0x024f }
            r13[r12] = r2     // Catch:{ all -> 0x024f }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r13)     // Catch:{ all -> 0x024f }
            r0.invoke(r11, r14)     // Catch:{ all -> 0x024f }
            com.geocomply.internal.getCustomFields r0 = r1.valueOf     // Catch:{ Exception -> 0x02cf }
            int r13 = r0.BuildConfig     // Catch:{ Exception -> 0x02cf }
            long r13 = (long) r13     // Catch:{ Exception -> 0x02cf }
            int r15 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r15 > 0) goto L_0x023b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02cf }
            r0.<init>(r4)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r6 = r1.values     // Catch:{ Exception -> 0x02cf }
            r0.append(r6)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r6 = ": skipped because the last scan is too close"
            r0.append(r6)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x02cf }
            java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x0232 }
            r6[r12] = r0     // Catch:{ all -> 0x0232 }
            int r0 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0232 }
            int r0 = r0 >> 16
            int r0 = 41 - r0
            int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0232 }
            int r7 = r7 >> 16
            int r7 = 10024 - r7
            int r13 = android.view.View.getDefaultSize(r12, r12)     // Catch:{ all -> 0x0232 }
            int r13 = 12278 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x0232 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r13)     // Catch:{ all -> 0x0232 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0232 }
            java.lang.Class[] r7 = new java.lang.Class[r10]     // Catch:{ all -> 0x0232 }
            r7[r12] = r2     // Catch:{ all -> 0x0232 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r7)     // Catch:{ all -> 0x0232 }
            r0.invoke(r11, r6)     // Catch:{ all -> 0x0232 }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success()     // Catch:{ Exception -> 0x02cf }
            int r2 = ClientDeviceConfigListenerNotFoundException
            int r2 = r2 + 5
            int r3 = r2 % 128
            getMessage = r3
            r3 = 2
            int r2 = r2 % r3
            if (r2 != 0) goto L_0x022e
            return r0
        L_0x022e:
            throw r11     // Catch:{ all -> 0x022f }
        L_0x022f:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0232:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x02cf }
            if (r6 == 0) goto L_0x023a
            throw r6     // Catch:{ Exception -> 0x02cf }
        L_0x023a:
            throw r0     // Catch:{ Exception -> 0x02cf }
        L_0x023b:
            int r0 = r0.values     // Catch:{ Exception -> 0x02cf }
            r1.CancelReason(r0)     // Catch:{ Exception -> 0x02cf }
            r18.values()     // Catch:{ Exception -> 0x02cf }
            com.geocomply.internal.getCustomFields r0 = r1.valueOf     // Catch:{ Exception -> 0x02cf }
            int r0 = r0.values     // Catch:{ Exception -> 0x02cf }
            r1.values(r0)     // Catch:{ Exception -> 0x02cf }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success()
            return r0
        L_0x024f:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x02cf }
            if (r6 == 0) goto L_0x0257
            throw r6     // Catch:{ Exception -> 0x02cf }
        L_0x0257:
            throw r0     // Catch:{ Exception -> 0x02cf }
        L_0x0258:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x02cf }
            if (r6 == 0) goto L_0x0260
            throw r6     // Catch:{ Exception -> 0x02cf }
        L_0x0260:
            throw r0     // Catch:{ Exception -> 0x02cf }
        L_0x0261:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x02cf }
            if (r6 == 0) goto L_0x0269
            throw r6     // Catch:{ Exception -> 0x02cf }
        L_0x0269:
            throw r0     // Catch:{ Exception -> 0x02cf }
        L_0x026a:
            com.geocomply.internal.getCustomFields r0 = r1.valueOf     // Catch:{ Exception -> 0x02cf }
            int r0 = r0.values     // Catch:{ Exception -> 0x02cf }
            throw r11     // Catch:{ all -> 0x026f }
        L_0x026f:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0272:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02cf }
            r0.<init>(r4)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r6 = r1.values     // Catch:{ Exception -> 0x02cf }
            r0.append(r6)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r6 = ": skipped by invalid data"
            r0.append(r6)     // Catch:{ Exception -> 0x02cf }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x02cf }
            java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x02b4 }
            r6[r12] = r0     // Catch:{ all -> 0x02b4 }
            char r0 = android.text.AndroidCharacter.getMirror(r13)     // Catch:{ all -> 0x02b4 }
            int r0 = 89 - r0
            int r7 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x02b4 }
            int r7 = r7 >> 16
            int r7 = r7 + 10024
            int r13 = android.view.MotionEvent.axisFromString(r5)     // Catch:{ all -> 0x02b4 }
            int r13 = 12277 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x02b4 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r13)     // Catch:{ all -> 0x02b4 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02b4 }
            java.lang.Class[] r7 = new java.lang.Class[r10]     // Catch:{ all -> 0x02b4 }
            r7[r12] = r2     // Catch:{ all -> 0x02b4 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r7)     // Catch:{ all -> 0x02b4 }
            r0.invoke(r11, r6)     // Catch:{ all -> 0x02b4 }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success()     // Catch:{ Exception -> 0x02cf }
            return r0
        L_0x02b4:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x02cf }
            if (r6 == 0) goto L_0x02bc
            throw r6     // Catch:{ Exception -> 0x02cf }
        L_0x02bc:
            throw r0     // Catch:{ Exception -> 0x02cf }
        L_0x02bd:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x02cf }
            if (r6 == 0) goto L_0x02c5
            throw r6     // Catch:{ Exception -> 0x02cf }
        L_0x02c5:
            throw r0     // Catch:{ Exception -> 0x02cf }
        L_0x02c6:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x02cf }
            if (r6 == 0) goto L_0x02ce
            throw r6     // Catch:{ Exception -> 0x02cf }
        L_0x02ce:
            throw r0     // Catch:{ Exception -> 0x02cf }
        L_0x02cf:
            r0 = move-exception
            r18.BuildConfig()
            r18.getCode()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r4)
            java.lang.String r4 = r1.values
            r6.append(r4)
            java.lang.String r4 = ": an exception while trying to pre-scanning wifi aps. Details: {0}"
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            java.lang.Object[] r6 = new java.lang.Object[r10]
            java.lang.String r7 = r0.getMessage()
            r6[r12] = r7
            r7 = 4
            java.lang.Object[] r13 = new java.lang.Object[r7]     // Catch:{ all -> 0x0338 }
            r14 = 3
            r13[r14] = r6     // Catch:{ all -> 0x0338 }
            r6 = 2
            r13[r6] = r4     // Catch:{ all -> 0x0338 }
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0338 }
            r13[r10] = r4     // Catch:{ all -> 0x0338 }
            r13[r12] = r0     // Catch:{ all -> 0x0338 }
            int r0 = android.text.TextUtils.getTrimmedLength(r5)     // Catch:{ all -> 0x0338 }
            int r0 = r0 + 41
            int r4 = android.graphics.Color.alpha(r12)     // Catch:{ all -> 0x0338 }
            int r4 = 10024 - r4
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0338 }
            int r15 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            int r15 = r15 + 12277
            char r5 = (char) r15     // Catch:{ all -> 0x0338 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r5)     // Catch:{ all -> 0x0338 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0338 }
            java.lang.Class[] r4 = new java.lang.Class[r7]     // Catch:{ all -> 0x0338 }
            java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
            r4[r12] = r5     // Catch:{ all -> 0x0338 }
            java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0338 }
            r4[r10] = r5     // Catch:{ all -> 0x0338 }
            r5 = 2
            r4[r5] = r2     // Catch:{ all -> 0x0338 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r4[r14] = r2     // Catch:{ all -> 0x0338 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x0338 }
            r0.invoke(r11, r13)     // Catch:{ all -> 0x0338 }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success()
            return r0
        L_0x0338:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0340
            throw r2
        L_0x0340:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.PreScanWifiAPsWorker.doWork():com.geocomply.workmanager.Worker$Result");
    }

    private void BuildConfig() {
        int i10 = getMessage + 123;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        int i11 = i10 % 2;
        try {
            Context context = (Context) ((Class) getCode.CancelReason(48 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 11089, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
            if ((context != null ? 12 : '+') == 12) {
                int i12 = ClientDeviceConfigListenerNotFoundException;
                int i13 = i12 + 67;
                getMessage = i13 % 128;
                int i14 = i13 % 2;
                BroadcastReceiver broadcastReceiver = this.fromCode;
                if (broadcastReceiver != null) {
                    int i15 = i12 + 53;
                    getMessage = i15 % 128;
                    if ((i15 % 2 != 0 ? 6 : '>') != 6) {
                        context.unregisterReceiver(broadcastReceiver);
                        return;
                    }
                    context.unregisterReceiver(broadcastReceiver);
                    int i16 = 90 / 0;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private void CancelReason(int i10) {
        StringBuilder sb2 = new StringBuilder("PreScanWifiAps:");
        sb2.append(this.values);
        sb2.append(": setup watchdog timer");
        try {
            ((Class) getCode.CancelReason(Color.red(0) + 41, 10024 - Color.green(0), (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 12278))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
            this.getCode = new Runnable() {
                public final void run() {
                    Throwable cause;
                    PreScanWifiAPsWorker.getCode(PreScanWifiAPsWorker.this);
                    Bundle CancelReason = PreScanWifiAPsWorker.CancelReason();
                    Handler handler = PreScanWifiAPsWorker.BuildConfig;
                    try {
                        Object[] objArr = new Object[2];
                        objArr[1] = CancelReason;
                        objArr[0] = handler;
                        ((Class) getCode.CancelReason((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 62, 11027 - Color.red(0), (char) (MotionEvent.axisFromString("") + 30575))).getMethod("CancelReason", new Class[]{Handler.class, Bundle.class}).invoke((Object) null, objArr);
                        PreScanWifiAPsWorker.BuildConfig(PreScanWifiAPsWorker.this);
                        StringBuilder sb2 = new StringBuilder("PreScanWifiAps:");
                        sb2.append(PreScanWifiAPsWorker.this.values);
                        sb2.append(": end with timeout");
                        try {
                            ((Class) getCode.CancelReason(41 - View.MeasureSpec.getSize(0), 10024 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (12277 - ((byte) KeyEvent.getModifierMetaStateMask())))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
                        } catch (Throwable th2) {
                            if (cause != null) {
                                throw cause;
                            }
                            throw th2;
                        }
                    } finally {
                        cause = th2.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                    }
                }
            };
            Handler handler = new Handler(Looper.getMainLooper());
            this.CancelReason = handler;
            handler.postDelayed(this.getCode, (long) i10);
            int i11 = ClientDeviceConfigListenerNotFoundException + 95;
            getMessage = i11 % 128;
            int i12 = i11 % 2;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private void getCode() {
        StringBuilder sb2 = new StringBuilder("PreScanWifiAps:");
        sb2.append(this.values);
        sb2.append(": cancel watchdog timer");
        try {
            ((Class) getCode.CancelReason(40 - TextUtils.indexOf("", '0'), TextUtils.getOffsetAfter("", 0) + 10024, (char) (-16764938 - Color.rgb(0, 0, 0)))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
            Runnable runnable = this.getCode;
            if (runnable != null) {
                int i10 = getMessage;
                int i11 = i10 + 7;
                ClientDeviceConfigListenerNotFoundException = i11 % 128;
                if ((i11 % 2 == 0 ? Matrix.MATRIX_TYPE_RANDOM_LT : 11) == 'L') {
                    int i12 = 20 / 0;
                    if ((this.CancelReason != null ? (char) 31 : 19) != 31) {
                        return;
                    }
                } else if (this.CancelReason == null) {
                    return;
                }
                int i13 = i10 + 57;
                ClientDeviceConfigListenerNotFoundException = i13 % 128;
                int i14 = i13 % 2;
                try {
                    this.CancelReason.removeCallbacks(runnable);
                    int i15 = getMessage + 19;
                    ClientDeviceConfigListenerNotFoundException = i15 % 128;
                    int i16 = i15 % 2;
                } catch (Exception unused) {
                }
                this.getCode = null;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    static /* synthetic */ void valueOf(PreScanWifiAPsWorker preScanWifiAPsWorker) {
        int i10 = ClientDeviceConfigListenerNotFoundException + 67;
        getMessage = i10 % 128;
        boolean z10 = i10 % 2 == 0;
        preScanWifiAPsWorker.getCode();
        if (z10) {
            int i11 = ClientDeviceConfigListenerNotFoundException + 53;
            getMessage = i11 % 128;
            int i12 = i11 % 2;
            return;
        }
        throw null;
    }

    public static OneTimeWorkRequest valueOf(@NonNull Handler handler, String str) {
        Class<PreScanWifiAPsWorker> cls = PreScanWifiAPsWorker.class;
        BuildConfig = handler;
        Data.Builder builder = new Data.Builder();
        boolean z10 = true;
        Object[] objArr = new Object[1];
        getCode("?㸂ꖶ?螊觐혍ꐗ㭸鿤", 1 - Color.green(0), objArr);
        OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(cls).addTag(cls.getSimpleName())).setInputData(builder.putString(((String) objArr[0]).intern(), str).build())).build();
        int i10 = ClientDeviceConfigListenerNotFoundException + 29;
        getMessage = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        }
        if (z10) {
            return oneTimeWorkRequest;
        }
        int i11 = 4 / 0;
        return oneTimeWorkRequest;
    }

    public static OneTimeWorkRequest valueOf(@NonNull Handler handler, String str, long j10) {
        Class<PreScanWifiAPsWorker> cls = PreScanWifiAPsWorker.class;
        BuildConfig = handler;
        Data.Builder builder = new Data.Builder();
        Object[] objArr = new Object[1];
        getCode("?㸂ꖶ?螊觐혍ꐗ㭸鿤", 1 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr);
        OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(cls).setInitialDelay(j10, TimeUnit.MILLISECONDS).addTag(cls.getSimpleName())).setInputData(builder.putString(((String) objArr[0]).intern(), str).build())).build();
        int i10 = ClientDeviceConfigListenerNotFoundException + 83;
        getMessage = i10 % 128;
        int i11 = i10 % 2;
        return oneTimeWorkRequest;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getCode(java.lang.String r8, int r9, java.lang.Object[] r10) {
        /*
            if (r8 == 0) goto L_0x0006
            char[] r8 = r8.toCharArray()
        L_0x0006:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.geocomply.internal.OneTimeWorkRequest.values
            monitor-enter(r0)
            long r1 = put     // Catch:{ all -> 0x0046 }
            char[] r8 = com.geocomply.internal.OneTimeWorkRequest.CancelReason(r1, r8, r9)     // Catch:{ all -> 0x0046 }
            r9 = 4
            com.geocomply.internal.OneTimeWorkRequest.getCode = r9     // Catch:{ all -> 0x0046 }
        L_0x0014:
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            int r2 = r8.length     // Catch:{ all -> 0x0046 }
            if (r1 >= r2) goto L_0x003a
            int r1 = r1 + -4
            com.geocomply.internal.OneTimeWorkRequest.CancelReason = r1     // Catch:{ all -> 0x0046 }
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            char r2 = r8[r1]     // Catch:{ all -> 0x0046 }
            int r3 = r1 % 4
            char r3 = r8[r3]     // Catch:{ all -> 0x0046 }
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x0046 }
            int r4 = com.geocomply.internal.OneTimeWorkRequest.CancelReason     // Catch:{ all -> 0x0046 }
            long r4 = (long) r4     // Catch:{ all -> 0x0046 }
            long r6 = put     // Catch:{ all -> 0x0046 }
            long r4 = r4 * r6
            long r2 = r2 ^ r4
            int r3 = (int) r2     // Catch:{ all -> 0x0046 }
            char r2 = (char) r3     // Catch:{ all -> 0x0046 }
            r8[r1] = r2     // Catch:{ all -> 0x0046 }
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            int r1 = r1 + 1
            com.geocomply.internal.OneTimeWorkRequest.getCode = r1     // Catch:{ all -> 0x0046 }
            goto L_0x0014
        L_0x003a:
            java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0046 }
            int r2 = r8.length     // Catch:{ all -> 0x0046 }
            int r2 = r2 - r9
            r1.<init>(r8, r9, r2)     // Catch:{ all -> 0x0046 }
            monitor-exit(r0)     // Catch:{ all -> 0x0046 }
            r8 = 0
            r10[r8] = r1
            return
        L_0x0046:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.PreScanWifiAPsWorker.getCode(java.lang.String, int, java.lang.Object[]):void");
    }

    private static Bundle valueOf() {
        Bundle bundle = new Bundle();
        Object[] objArr = new Object[1];
        getCode("蟘阭䰤螶⾫㾇?", 1 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr);
        bundle.putString(((String) objArr[0]).intern(), "wifiaps.prescan.timeout");
        Object[] objArr2 = new Object[1];
        getCode("鞉Ｌ⸝㈉", -Process.getGidForName(""), objArr2);
        try {
            bundle.putLong(((String) objArr2[0]).intern(), ((Long) ((Class) getCode.CancelReason(((Process.getThreadPriority(0) + 20) >> 6) + 62, 11027 - View.combineMeasuredStates(0, 0), (char) (30574 - Color.blue(0)))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue());
            int i10 = ClientDeviceConfigListenerNotFoundException + 69;
            getMessage = i10 % 128;
            if ((i10 % 2 != 0 ? (char) 15 : 2) == 2) {
                return bundle;
            }
            int i11 = 9 / 0;
            return bundle;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private static Bundle values(String str, boolean z10) {
        Bundle bundle = new Bundle();
        Object[] objArr = new Object[1];
        getCode("蟘阭䰤螶⾫㾇?", -TextUtils.lastIndexOf("", '0', 0), objArr);
        bundle.putString(((String) objArr[0]).intern(), "wifiaps.prescan.start");
        Object[] objArr2 = new Object[1];
        getCode("鞉Ｌ⸝㈉", -ImageFormat.getBitsPerPixel(0), objArr2);
        try {
            bundle.putLong(((String) objArr2[0]).intern(), ((Long) ((Class) getCode.CancelReason(TextUtils.indexOf("", "") + 62, 11027 - View.combineMeasuredStates(0, 0), (char) (TextUtils.indexOf("", "", 0, 0) + 30574))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue());
            Object[] objArr3 = new Object[1];
            getCode("?㸂ꖶ?螊觐혍ꐗ㭸鿤", -Process.getGidForName(""), objArr3);
            bundle.putString(((String) objArr3[0]).intern(), str);
            Object[] objArr4 = new Object[1];
            getCode("㉼⇔㈎顖쥭饒햌耣", View.getDefaultSize(0, 0) + 1, objArr4);
            bundle.putBoolean(((String) objArr4[0]).intern(), z10);
            int i10 = getMessage + 17;
            ClientDeviceConfigListenerNotFoundException = i10 % 128;
            int i11 = i10 % 2;
            return bundle;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private static Bundle values(String str, Boolean bool) {
        Bundle bundle = new Bundle();
        Object[] objArr = new Object[1];
        getCode("蟘阭䰤螶⾫㾇?", 1 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr);
        bundle.putString(((String) objArr[0]).intern(), "wifiaps.prescan.end");
        Object[] objArr2 = new Object[1];
        getCode("鞉Ｌ⸝㈉", 1 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr2);
        try {
            bundle.putLong(((String) objArr2[0]).intern(), ((Long) ((Class) getCode.CancelReason(63 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 11028 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (char) (30573 - Process.getGidForName("")))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue());
            Object[] objArr3 = new Object[1];
            getCode("?㸂ꖶ?螊觐혍ꐗ㭸鿤", 1 - Color.argb(0, 0, 0, 0), objArr3);
            bundle.putString(((String) objArr3[0]).intern(), str);
            if ((bool != null ? 28 : '^') == 28) {
                int i10 = ClientDeviceConfigListenerNotFoundException + 55;
                getMessage = i10 % 128;
                if (i10 % 2 == 0) {
                    Object[] objArr4 = new Object[1];
                    getCode("㉼⇔㈎顖쥭饒햌耣", -MotionEvent.axisFromString(""), objArr4);
                    bundle.putBoolean(((String) objArr4[0]).intern(), bool.booleanValue());
                } else {
                    Object[] objArr5 = new Object[1];
                    getCode("㉼⇔㈎顖쥭饒햌耣", -MotionEvent.axisFromString(""), objArr5);
                    bundle.putBoolean(((String) objArr5[0]).intern(), bool.booleanValue());
                    throw null;
                }
            }
            return bundle;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private void values(int i10) throws InterruptedException {
        int i11 = ClientDeviceConfigListenerNotFoundException + 61;
        getMessage = i11 % 128;
        boolean z10 = false;
        if (!(i11 % 2 != 0)) {
            this.CustomFields.await((long) i10, TimeUnit.MILLISECONDS);
            int i12 = getMessage + 115;
            ClientDeviceConfigListenerNotFoundException = i12 % 128;
            if (i12 % 2 != 0) {
                z10 = true;
            }
            if (!z10) {
                throw null;
            }
            return;
        }
        this.CustomFields.await((long) i10, TimeUnit.MILLISECONDS);
        throw null;
    }
}
