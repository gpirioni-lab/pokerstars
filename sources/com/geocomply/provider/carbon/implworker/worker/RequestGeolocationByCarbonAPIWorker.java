package com.geocomply.provider.carbon.implworker.worker;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.geocomply.client.getCode;
import com.geocomply.internal.cancelWorkContinuation;
import com.geocomply.internal.invalidateUserSession;
import com.geocomply.internal.isGeolocationInProgress;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.WorkerParameters;

public class RequestGeolocationByCarbonAPIWorker extends Worker {
    private static /* synthetic */ boolean CancelReason = false;
    private static int ClientDeviceConfigListenerNotFoundException = 1;
    private static long CustomFields;
    private static int fromCode;
    private static char[] getMessage;
    @VisibleForTesting
    private static String values;
    private String BuildConfig;
    private Object getCode$679efe1c;
    protected invalidateUserSession valueOf;

    static {
        valueOf();
        int i10 = fromCode + 55;
        int i11 = i10 % 128;
        ClientDeviceConfigListenerNotFoundException = i11;
        boolean z10 = (i10 % 2 == 0 ? 'M' : ';') == ';';
        int i12 = i11 + 77;
        int i13 = i12 % 128;
        fromCode = i13;
        int i14 = i12 % 2;
        CancelReason = z10;
        int i15 = i13 + 47;
        ClientDeviceConfigListenerNotFoundException = i15 % 128;
        int i16 = i15 % 2;
    }

    public RequestGeolocationByCarbonAPIWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.geocomply.workmanager.datatypes.Data BuildConfig() throws java.lang.InterruptedException {
        /*
            r11 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = "RequestGeolocationByCarbonAPIWorker requestPublicKey"
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x00d8 }
            r4 = 0
            r3[r4] = r1     // Catch:{ all -> 0x00d8 }
            java.lang.String r1 = ""
            r5 = 48
            int r1 = android.text.TextUtils.lastIndexOf(r1, r5, r4, r4)     // Catch:{ all -> 0x00d8 }
            int r1 = r1 + 42
            int r5 = android.graphics.Color.green(r4)     // Catch:{ all -> 0x00d8 }
            int r5 = 10024 - r5
            int r6 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x00d8 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x00d8 }
            int r6 = 12277 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x00d8 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r5, r6)     // Catch:{ all -> 0x00d8 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x00d8 }
            java.lang.String r5 = "values"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ all -> 0x00d8 }
            r6[r4] = r0     // Catch:{ all -> 0x00d8 }
            java.lang.reflect.Method r1 = r1.getMethod(r5, r6)     // Catch:{ all -> 0x00d8 }
            r5 = 0
            r1.invoke(r5, r3)     // Catch:{ all -> 0x00d8 }
            com.geocomply.workmanager.datatypes.Data[] r1 = new com.geocomply.workmanager.datatypes.Data[r2]
            com.geocomply.workmanager.datatypes.Data$Builder r3 = new com.geocomply.workmanager.datatypes.Data$Builder
            r3.<init>()
            java.util.concurrent.CountDownLatch r6 = new java.util.concurrent.CountDownLatch
            r6.<init>(r2)
            com.geocomply.internal.invalidateUserSession r7 = r11.valueOf
            com.geocomply.provider.carbon.implworker.worker.RequestGeolocationByCarbonAPIWorker$3 r8 = new com.geocomply.provider.carbon.implworker.worker.RequestGeolocationByCarbonAPIWorker$3
            r8.<init>(r3, r1, r6)
            r7.values(r8)
            r7 = 30
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
            boolean r6 = r6.await(r7, r9)
            r7 = 79
            r8 = 2
            if (r6 != 0) goto L_0x005c
            r6 = 79
            goto L_0x005d
        L_0x005c:
            r6 = 2
        L_0x005d:
            if (r6 == r7) goto L_0x0060
            goto L_0x00cc
        L_0x0060:
            int r6 = ClientDeviceConfigListenerNotFoundException
            int r6 = r6 + 21
            int r7 = r6 % 128
            fromCode = r7
            int r6 = r6 % r8
            java.lang.String r6 = "RequestGeolocationByCarbonAPIWorker carbon handshaking exceeds timeout {0} seconds"
            java.lang.Object[] r7 = new java.lang.Object[r2]
            r9 = 30
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r7[r4] = r9
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x00cf }
            r9[r2] = r7     // Catch:{ all -> 0x00cf }
            r9[r4] = r6     // Catch:{ all -> 0x00cf }
            int r6 = android.graphics.Color.alpha(r4)     // Catch:{ all -> 0x00cf }
            int r6 = r6 + 41
            int r7 = android.graphics.Color.blue(r4)     // Catch:{ all -> 0x00cf }
            int r7 = r7 + 10024
            int r10 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x00cf }
            int r10 = r10 >> 16
            int r10 = 12278 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x00cf }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r7, r10)     // Catch:{ all -> 0x00cf }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x00cf }
            java.lang.String r7 = "CancelReason"
            java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x00cf }
            r10[r4] = r0     // Catch:{ all -> 0x00cf }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r10[r2] = r0     // Catch:{ all -> 0x00cf }
            java.lang.reflect.Method r0 = r6.getMethod(r7, r10)     // Catch:{ all -> 0x00cf }
            r0.invoke(r5, r9)     // Catch:{ all -> 0x00cf }
            com.geocomply.client.Error r0 = com.geocomply.client.Error.SERVER_COMMUNICATION
            int r0 = r0.getCode()
            java.lang.String r2 = "carbon_error_code"
            r3.putInt(r2, r0)
            com.geocomply.client.fromCode r0 = com.geocomply.client.fromCode.SERVER_NOT_RESPONDING
            int r0 = r0.getCode()
            java.lang.String r2 = "carbon_sub_category"
            r3.putInt(r2, r0)
            com.geocomply.workmanager.datatypes.Data r0 = r3.build()
            r1[r4] = r0
            int r0 = ClientDeviceConfigListenerNotFoundException
            int r0 = r0 + 89
            int r2 = r0 % 128
            fromCode = r2
            int r0 = r0 % r8
        L_0x00cc:
            r0 = r1[r4]
            return r0
        L_0x00cf:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00d7
            throw r1
        L_0x00d7:
            throw r0
        L_0x00d8:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00e0
            throw r1
        L_0x00e0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.provider.carbon.implworker.worker.RequestGeolocationByCarbonAPIWorker.BuildConfig():com.geocomply.workmanager.datatypes.Data");
    }

    private static void CancelReason(char c10, int i10, int i11, Object[] objArr) {
        String str;
        synchronized (cancelWorkContinuation.BuildConfig) {
            char[] cArr = new char[i11];
            cancelWorkContinuation.values = 0;
            while (true) {
                int i12 = cancelWorkContinuation.values;
                if (i12 < i11) {
                    cArr[i12] = (char) ((int) ((((long) getMessage[i10 + i12]) ^ (((long) i12) * CustomFields)) ^ ((long) c10)));
                    cancelWorkContinuation.values = i12 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        objArr[0] = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v22, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.geocomply.workmanager.datatypes.Data getCode(java.lang.String r19) throws java.lang.Exception {
        /*
            r18 = this;
            r1 = r18
            java.lang.Class<byte[]> r0 = byte[].class
            java.lang.String r2 = "CancelReason"
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.String r4 = ""
            r5 = 1
            com.geocomply.workmanager.datatypes.Data[] r6 = new com.geocomply.workmanager.datatypes.Data[r5]
            com.geocomply.workmanager.datatypes.Data$Builder r7 = new com.geocomply.workmanager.datatypes.Data$Builder
            r7.<init>()
            java.util.concurrent.CountDownLatch r8 = new java.util.concurrent.CountDownLatch
            r8.<init>(r5)
            java.lang.String r9 = "RequestGeolocationByCarbonAPIWorker generated carbon geolocation requestBody"
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ all -> 0x01f7 }
            r11 = 0
            r10[r11] = r9     // Catch:{ all -> 0x01f7 }
            long r12 = android.widget.ExpandableListView.getPackedPositionForGroup(r11)     // Catch:{ all -> 0x01f7 }
            r14 = 0
            int r9 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r9 = 41 - r9
            int r12 = android.graphics.drawable.Drawable.resolveOpacity(r11, r11)     // Catch:{ all -> 0x01f7 }
            int r12 = 10024 - r12
            int r13 = android.text.TextUtils.indexOf(r4, r4, r11)     // Catch:{ all -> 0x01f7 }
            int r13 = 12278 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x01f7 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r12, r13)     // Catch:{ all -> 0x01f7 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x01f7 }
            java.lang.String r12 = "values"
            java.lang.Class[] r13 = new java.lang.Class[r5]     // Catch:{ all -> 0x01f7 }
            r13[r11] = r3     // Catch:{ all -> 0x01f7 }
            java.lang.reflect.Method r9 = r9.getMethod(r12, r13)     // Catch:{ all -> 0x01f7 }
            r12 = 0
            r9.invoke(r12, r10)     // Catch:{ all -> 0x01f7 }
            java.lang.String r9 = r1.BuildConfig
            int r10 = android.view.ViewConfiguration.getPressedStateDuration()
            int r10 = r10 >> 16
            int r10 = r10 + 4715
            char r10 = (char) r10
            r13 = 48
            char r16 = android.text.AndroidCharacter.getMirror(r13)
            int r14 = r16 + -48
            int r15 = android.text.TextUtils.getOffsetBefore(r4, r11)
            int r15 = r15 + 5
            java.lang.Object[] r13 = new java.lang.Object[r5]
            CancelReason(r10, r14, r15, r13)
            r10 = r13[r11]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r10 = r10.intern()
            byte[] r9 = r9.getBytes(r10)
            java.lang.String r10 = values
            r13 = 2
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x01ee }
            r14[r5] = r10     // Catch:{ all -> 0x01ee }
            r14[r11] = r9     // Catch:{ all -> 0x01ee }
            int r9 = android.text.TextUtils.getTrimmedLength(r4)     // Catch:{ all -> 0x01ee }
            int r9 = 58 - r9
            int r10 = android.text.TextUtils.indexOf(r4, r4, r11, r11)     // Catch:{ all -> 0x01ee }
            int r10 = r10 + 10624
            int r15 = android.graphics.Color.argb(r11, r11, r11, r11)     // Catch:{ all -> 0x01ee }
            char r15 = (char) r15     // Catch:{ all -> 0x01ee }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r15)     // Catch:{ all -> 0x01ee }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x01ee }
            java.lang.Class[] r10 = new java.lang.Class[r13]     // Catch:{ all -> 0x01ee }
            r10[r11] = r0     // Catch:{ all -> 0x01ee }
            r10[r5] = r3     // Catch:{ all -> 0x01ee }
            java.lang.reflect.Method r9 = r9.getMethod(r2, r10)     // Catch:{ all -> 0x01ee }
            java.lang.Object r9 = r9.invoke(r12, r14)     // Catch:{ all -> 0x01ee }
            java.lang.Object r10 = r1.getCode$679efe1c
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x01e5 }
            r14[r11] = r19     // Catch:{ all -> 0x01e5 }
            int r15 = android.graphics.Color.argb(r11, r11, r11, r11)     // Catch:{ all -> 0x01e5 }
            r12 = 48
            int r15 = 48 - r15
            int r13 = android.text.TextUtils.indexOf(r4, r4, r11)     // Catch:{ all -> 0x01e5 }
            int r13 = 9924 - r13
            int r17 = android.text.TextUtils.lastIndexOf(r4, r12, r11)     // Catch:{ all -> 0x01e5 }
            int r12 = r17 + 1
            char r12 = (char) r12     // Catch:{ all -> 0x01e5 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r15, r13, r12)     // Catch:{ all -> 0x01e5 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x01e5 }
            java.lang.Class[] r13 = new java.lang.Class[r5]     // Catch:{ all -> 0x01e5 }
            r13[r11] = r3     // Catch:{ all -> 0x01e5 }
            java.lang.reflect.Method r12 = r12.getMethod(r2, r13)     // Catch:{ all -> 0x01e5 }
            java.lang.Object r10 = r12.invoke(r10, r14)     // Catch:{ all -> 0x01e5 }
            r12 = 2
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x01dc }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x01dc }
            r13[r5] = r14     // Catch:{ all -> 0x01dc }
            r13[r11] = r10     // Catch:{ all -> 0x01dc }
            int r10 = android.os.Process.getGidForName(r4)     // Catch:{ all -> 0x01dc }
            int r10 = r10 + 63
            int r12 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x01dc }
            int r12 = r12 >> 16
            int r12 = 11027 - r12
            int r14 = android.os.Process.getGidForName(r4)     // Catch:{ all -> 0x01dc }
            int r14 = r14 + 30575
            char r14 = (char) r14     // Catch:{ all -> 0x01dc }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r12, r14)     // Catch:{ all -> 0x01dc }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x01dc }
            java.lang.String r12 = "getCode"
            r14 = 2
            java.lang.Class[] r15 = new java.lang.Class[r14]     // Catch:{ all -> 0x01dc }
            r15[r11] = r0     // Catch:{ all -> 0x01dc }
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch:{ all -> 0x01dc }
            r15[r5] = r0     // Catch:{ all -> 0x01dc }
            java.lang.reflect.Method r0 = r10.getMethod(r12, r15)     // Catch:{ all -> 0x01dc }
            r10 = 0
            java.lang.Object r0 = r0.invoke(r10, r13)     // Catch:{ all -> 0x01dc }
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            java.lang.String r12 = "seal"
            r10.put(r12, r9)
            r9 = 40431(0x9def, float:5.6656E-41)
            int r12 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r12 = r12 >> 16
            int r12 = r12 + r9
            char r9 = (char) r12
            r12 = -16777211(0xffffffffff000005, float:-1.7014128E38)
            int r13 = android.graphics.Color.rgb(r11, r11, r11)
            int r12 = r12 - r13
            int r13 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r13 = r13 >> 16
            int r13 = 4 - r13
            java.lang.Object[] r14 = new java.lang.Object[r5]
            CancelReason(r9, r12, r13, r14)
            r9 = r14[r11]
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = r9.intern()
            r10.put(r9, r0)
            com.geocomply.internal.invalidateUserSession r0 = r1.valueOf
            com.geocomply.provider.carbon.implworker.worker.RequestGeolocationByCarbonAPIWorker$2 r9 = new com.geocomply.provider.carbon.implworker.worker.RequestGeolocationByCarbonAPIWorker$2
            r9.<init>(r7, r6, r8)
            r0.valueOf(r10, r9)
            r9 = 30
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            boolean r0 = r8.await(r9, r0)
            r8 = 17
            if (r0 != 0) goto L_0x0156
            r0 = 11
            goto L_0x0158
        L_0x0156:
            r0 = 17
        L_0x0158:
            if (r0 == r8) goto L_0x01d9
            int r0 = fromCode
            int r0 = r0 + 119
            int r8 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r8
            r8 = 2
            int r0 = r0 % r8
            java.lang.String r0 = "RequestGeolocationByCarbonAPIWorker carbon geolocation exceeds timeout {0} seconds"
            java.lang.Object[] r9 = new java.lang.Object[r5]
            r10 = 30
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9[r11] = r10
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x01d0 }
            r10[r5] = r9     // Catch:{ all -> 0x01d0 }
            r10[r11] = r0     // Catch:{ all -> 0x01d0 }
            long r8 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x01d0 }
            r0 = 0
            r12 = 0
            int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            int r14 = r14 + 40
            float r8 = android.util.TypedValue.complexToFraction(r11, r0, r0)     // Catch:{ all -> 0x01d0 }
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            int r0 = r0 + 10024
            r8 = 48
            int r4 = android.text.TextUtils.indexOf(r4, r8, r11, r11)     // Catch:{ all -> 0x01d0 }
            int r4 = 12277 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x01d0 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r14, r0, r4)     // Catch:{ all -> 0x01d0 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01d0 }
            r4 = 2
            java.lang.Class[] r8 = new java.lang.Class[r4]     // Catch:{ all -> 0x01d0 }
            r8[r11] = r3     // Catch:{ all -> 0x01d0 }
            java.lang.Class<java.lang.Object[]> r3 = java.lang.Object[].class
            r8[r5] = r3     // Catch:{ all -> 0x01d0 }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r8)     // Catch:{ all -> 0x01d0 }
            r2 = 0
            r0.invoke(r2, r10)     // Catch:{ all -> 0x01d0 }
            com.geocomply.client.Error r0 = com.geocomply.client.Error.SERVER_COMMUNICATION
            int r0 = r0.getCode()
            java.lang.String r2 = "carbon_error_code"
            r7.putInt(r2, r0)
            com.geocomply.client.fromCode r0 = com.geocomply.client.fromCode.SERVER_NOT_RESPONDING
            int r0 = r0.getCode()
            java.lang.String r2 = "carbon_sub_category"
            r7.putInt(r2, r0)
            com.geocomply.workmanager.datatypes.Data r0 = r7.build()
            r6[r11] = r0
            int r0 = fromCode
            int r0 = r0 + 125
            int r2 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r2
            r2 = 2
            int r0 = r0 % r2
            goto L_0x01d9
        L_0x01d0:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01d8
            throw r2
        L_0x01d8:
            throw r0
        L_0x01d9:
            r0 = r6[r11]
            return r0
        L_0x01dc:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01e4
            throw r2
        L_0x01e4:
            throw r0
        L_0x01e5:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01ed
            throw r2
        L_0x01ed:
            throw r0
        L_0x01ee:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01f6
            throw r2
        L_0x01f6:
            throw r0
        L_0x01f7:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01ff
            throw r2
        L_0x01ff:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.provider.carbon.implworker.worker.RequestGeolocationByCarbonAPIWorker.getCode(java.lang.String):com.geocomply.workmanager.datatypes.Data");
    }

    public static OneTimeWorkRequest valueOf(@NonNull isGeolocationInProgress isgeolocationinprogress) {
        char c10;
        Data.Builder builder = new Data.Builder();
        builder.put("carbon_entity", isgeolocationinprogress);
        OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(RequestGeolocationByCarbonAPIWorker.class).addTag("RequestGeolocationByCarbonAPIWorker")).setInputData(builder.build())).build();
        int i10 = fromCode + 125;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = '7';
        } else {
            c10 = '>';
        }
        if (c10 != '7') {
            return oneTimeWorkRequest;
        }
        throw null;
    }

    static void valueOf() {
        getMessage = new char[]{4670, 33266, 13751, 43297, 23911, 40331, 3651, 47617, 9961};
        CustomFields = 3285948711443731405L;
    }

    private void values(@NonNull isGeolocationInProgress isgeolocationinprogress) {
        boolean z10;
        char c10;
        Throwable cause;
        Class<String> cls = String.class;
        Class<byte[]> cls2 = byte[].class;
        int i10 = fromCode;
        int i11 = i10 + 103;
        ClientDeviceConfigListenerNotFoundException = i11 % 128;
        int i12 = i11 % 2;
        if (this.getCode$679efe1c == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i13 = i10 + 63;
            ClientDeviceConfigListenerNotFoundException = i13 % 128;
            int i14 = i13 % 2;
            try {
                ((Class) getCode.CancelReason(40 - ImageFormat.getBitsPerPixel(0), Gravity.getAbsoluteGravity(0, 0) + 10024, (char) (View.getDefaultSize(0, 0) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{"RequestGeolocationByCarbonAPIWorker create a instance of Cipher"});
                try {
                    try {
                        Object invoke = ((Class) getCode.CancelReason((ViewConfiguration.getEdgeSlop() >> 16) + 62, 11027 - TextUtils.indexOf("", "", 0, 0), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 30573))).getMethod("BuildConfig", new Class[]{cls2}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(62 - (ViewConfiguration.getTouchSlop() >> 8), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 11027, (char) (TextUtils.getOffsetBefore("", 0) + 30574))).getMethod("setEventListener", (Class[]) null).invoke((Object) null, (Object[]) null)});
                        try {
                            Object invoke2 = ((Class) getCode.CancelReason('n' - AndroidCharacter.getMirror('0'), MotionEvent.axisFromString("") + 11028, (char) (30574 - View.resolveSizeAndState(0, 0, 0)))).getMethod("getDeviceConfigEventListener", (Class[]) null).invoke((Object) null, (Object[]) null);
                            if (!CancelReason) {
                                c10 = '\'';
                            } else {
                                c10 = '$';
                            }
                            if (c10 == '$' || invoke != null) {
                                StringBuilder sb2 = new StringBuilder();
                                try {
                                    sb2.append((String) ((Class) getCode.CancelReason(59 - (KeyEvent.getMaxKeyCode() >> 16), TextUtils.indexOf("", '0', 0, 0) + 10130, (char) ExpandableListView.getPackedPositionGroup(0))).getMethod("getCode", new Class[]{cls2}).invoke((Object) null, new Object[]{invoke}));
                                    sb2.append(".");
                                    try {
                                        sb2.append((String) ((Class) getCode.CancelReason(ExpandableListView.getPackedPositionGroup(0) + 59, 10129 - ExpandableListView.getPackedPositionType(0), (char) (Process.getGidForName("") + 1))).getMethod("getCode", new Class[]{cls2}).invoke((Object) null, new Object[]{invoke2}));
                                        this.BuildConfig = sb2.toString();
                                        try {
                                            Object[] objArr = new Object[2];
                                            objArr[1] = invoke2;
                                            objArr[0] = invoke;
                                            this.getCode$679efe1c = ((Class) getCode.CancelReason(Color.argb(0, 0, 0, 0) + 38, ((Process.getThreadPriority(0) + 20) >> 6) + 9437, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16))).getDeclaredConstructor(new Class[]{cls2, cls2}).newInstance(objArr);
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
                                } finally {
                                    Throwable cause2 = th.getCause();
                                    if (cause2 != null) {
                                        throw cause2;
                                    }
                                }
                            } else {
                                throw new AssertionError();
                            }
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
            } finally {
                Throwable cause6 = th.getCause();
                if (cause6 != null) {
                    throw cause6;
                }
            }
        }
        if (this.valueOf == null) {
            try {
                ((Class) getCode.CancelReason(41 - TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 10024, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{"RequestGeolocationByCarbonAPIWorker create a instance of CarbonService"});
                invalidateUserSession invalidateusersession = new invalidateUserSession(isgeolocationinprogress.valueOf(), isgeolocationinprogress.CancelReason());
                this.valueOf = invalidateusersession;
                invalidateusersession.values$d03a891(this.getCode$679efe1c);
            } catch (Throwable th3) {
                Throwable cause7 = th3.getCause();
                if (cause7 != null) {
                    throw cause7;
                }
                throw th3;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v10, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01d2, code lost:
        if (r8 != true) goto L_0x036a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01dd, code lost:
        if (r8 != false) goto L_0x036a;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.geocomply.workmanager.Worker.Result doWork() {
        /*
            r20 = this;
            r1 = r20
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            java.lang.String r3 = "carbon_error_code"
            java.lang.String r4 = "values"
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.String r0 = ""
            java.lang.String r6 = "RequestGeolocationByCarbonAPIWorker doWork"
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0378 }
            r9 = 0
            r8[r9] = r6     // Catch:{ all -> 0x0378 }
            r6 = 48
            int r10 = android.text.TextUtils.indexOf(r0, r6, r9, r9)     // Catch:{ all -> 0x0378 }
            int r10 = r10 + 42
            long r11 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)     // Catch:{ all -> 0x0378 }
            r13 = 0
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r15 = r15 + 10024
            int r11 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x0378 }
            int r11 = r11 + 12278
            char r11 = (char) r11     // Catch:{ all -> 0x0378 }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r15, r11)     // Catch:{ all -> 0x0378 }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x0378 }
            java.lang.Class[] r11 = new java.lang.Class[r7]     // Catch:{ all -> 0x0378 }
            r11[r9] = r5     // Catch:{ all -> 0x0378 }
            java.lang.reflect.Method r10 = r10.getMethod(r4, r11)     // Catch:{ all -> 0x0378 }
            r11 = 0
            r10.invoke(r11, r8)     // Catch:{ all -> 0x0378 }
            com.geocomply.workmanager.datatypes.Data r8 = r20.getInputData()
            java.lang.String r12 = "carbon_entity"
            java.lang.Object r12 = r8.getObject(r12)     // Catch:{ Exception -> 0x0310 }
            com.geocomply.internal.isGeolocationInProgress r12 = (com.geocomply.internal.isGeolocationInProgress) r12     // Catch:{ Exception -> 0x0310 }
            java.lang.String r15 = "carbon_xml_data"
            java.lang.String r8 = r8.getString(r15)     // Catch:{ Exception -> 0x0310 }
            if (r12 == 0) goto L_0x0055
            r15 = 0
            goto L_0x0056
        L_0x0055:
            r15 = 1
        L_0x0056:
            if (r15 == r7) goto L_0x02d5
            java.lang.String r15 = r12.valueOf()     // Catch:{ Exception -> 0x0310 }
            boolean r15 = android.text.TextUtils.isEmpty(r15)     // Catch:{ Exception -> 0x0310 }
            if (r15 != 0) goto L_0x02d5
            java.lang.String r15 = r12.CancelReason()     // Catch:{ Exception -> 0x0310 }
            boolean r15 = android.text.TextUtils.isEmpty(r15)     // Catch:{ Exception -> 0x0310 }
            if (r15 == 0) goto L_0x006e
            goto L_0x02d5
        L_0x006e:
            r1.values(r12)     // Catch:{ Exception -> 0x0310 }
            java.lang.String r12 = values     // Catch:{ Exception -> 0x0310 }
            boolean r12 = android.text.TextUtils.isEmpty(r12)     // Catch:{ Exception -> 0x0310 }
            r15 = 32
            if (r12 == 0) goto L_0x007e
            r12 = 32
            goto L_0x0080
        L_0x007e:
            r12 = 39
        L_0x0080:
            java.lang.String r10 = "CancelReason"
            if (r12 == r15) goto L_0x0086
            goto L_0x0162
        L_0x0086:
            java.lang.String r12 = "RequestGeolocationByCarbonAPIWorker handshake with Carbon Services"
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x02cc }
            r15[r9] = r12     // Catch:{ all -> 0x02cc }
            long r16 = android.widget.ExpandableListView.getPackedPositionForChild(r9, r9)     // Catch:{ all -> 0x02cc }
            int r12 = (r16 > r13 ? 1 : (r16 == r13 ? 0 : -1))
            int r12 = 40 - r12
            int r13 = android.graphics.Color.green(r9)     // Catch:{ all -> 0x02cc }
            int r13 = r13 + 10024
            int r14 = android.text.TextUtils.indexOf(r0, r6, r9)     // Catch:{ all -> 0x02cc }
            int r14 = 12277 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x02cc }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r14)     // Catch:{ all -> 0x02cc }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x02cc }
            java.lang.Class[] r13 = new java.lang.Class[r7]     // Catch:{ all -> 0x02cc }
            r13[r9] = r5     // Catch:{ all -> 0x02cc }
            java.lang.reflect.Method r12 = r12.getMethod(r4, r13)     // Catch:{ all -> 0x02cc }
            r12.invoke(r11, r15)     // Catch:{ all -> 0x02cc }
            com.geocomply.workmanager.datatypes.Data r12 = r20.BuildConfig()     // Catch:{ Exception -> 0x0310 }
            com.geocomply.client.Error r13 = com.geocomply.client.Error.NONE     // Catch:{ Exception -> 0x0310 }
            int r14 = r13.getCode()     // Catch:{ Exception -> 0x0310 }
            int r14 = r12.getInt(r3, r14)     // Catch:{ Exception -> 0x0310 }
            int r13 = r13.getCode()     // Catch:{ Exception -> 0x0310 }
            if (r14 == r13) goto L_0x0110
            java.lang.String r8 = "RequestGeolocationByCarbonAPIWorker handshake with Carbon Services failure. Error: {0}"
            java.lang.Object[] r13 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x0310 }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x0310 }
            r13[r9] = r14     // Catch:{ Exception -> 0x0310 }
            r14 = 2
            java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ all -> 0x0107 }
            r15[r7] = r13     // Catch:{ all -> 0x0107 }
            r15[r9] = r8     // Catch:{ all -> 0x0107 }
            int r6 = android.text.TextUtils.indexOf(r0, r6, r9, r9)     // Catch:{ all -> 0x0107 }
            int r6 = r6 + 42
            int r0 = android.text.TextUtils.indexOf(r0, r0, r9)     // Catch:{ all -> 0x0107 }
            int r0 = 10024 - r0
            long r13 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0107 }
            r16 = 0
            int r8 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            int r8 = 12279 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x0107 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r6, r0, r8)     // Catch:{ all -> 0x0107 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0107 }
            r6 = 2
            java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x0107 }
            r8[r9] = r5     // Catch:{ all -> 0x0107 }
            r8[r7] = r2     // Catch:{ all -> 0x0107 }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r8)     // Catch:{ all -> 0x0107 }
            r0.invoke(r11, r15)     // Catch:{ all -> 0x0107 }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success(r12)     // Catch:{ Exception -> 0x0310 }
            return r0
        L_0x0107:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0310 }
            if (r6 == 0) goto L_0x010f
            throw r6     // Catch:{ Exception -> 0x0310 }
        L_0x010f:
            throw r0     // Catch:{ Exception -> 0x0310 }
        L_0x0110:
            java.lang.String r13 = "carbon_public_key"
            java.lang.String r13 = r12.getString(r13)     // Catch:{ Exception -> 0x0310 }
            values = r13     // Catch:{ Exception -> 0x0310 }
            boolean r13 = android.text.TextUtils.isEmpty(r13)     // Catch:{ Exception -> 0x0310 }
            if (r13 == 0) goto L_0x0162
            int r8 = fromCode
            int r8 = r8 + 97
            int r10 = r8 % 128
            ClientDeviceConfigListenerNotFoundException = r10
            r10 = 2
            int r8 = r8 % r10
            java.lang.String r8 = "RequestGeolocationByCarbonAPIWorker carbon public key not exists"
            java.lang.Object[] r10 = new java.lang.Object[r7]     // Catch:{ all -> 0x0159 }
            r10[r9] = r8     // Catch:{ all -> 0x0159 }
            int r8 = android.text.TextUtils.getCapsMode(r0, r9, r9)     // Catch:{ all -> 0x0159 }
            int r8 = 41 - r8
            int r0 = android.text.TextUtils.lastIndexOf(r0, r6, r9)     // Catch:{ all -> 0x0159 }
            int r0 = 10023 - r0
            int r6 = android.view.KeyEvent.getDeadChar(r9, r9)     // Catch:{ all -> 0x0159 }
            int r6 = r6 + 12278
            char r6 = (char) r6     // Catch:{ all -> 0x0159 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r8, r0, r6)     // Catch:{ all -> 0x0159 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0159 }
            java.lang.String r6 = "getCode"
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch:{ all -> 0x0159 }
            r8[r9] = r5     // Catch:{ all -> 0x0159 }
            java.lang.reflect.Method r0 = r0.getMethod(r6, r8)     // Catch:{ all -> 0x0159 }
            r0.invoke(r11, r10)     // Catch:{ all -> 0x0159 }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success(r12)     // Catch:{ Exception -> 0x0310 }
            return r0
        L_0x0159:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0310 }
            if (r6 == 0) goto L_0x0161
            throw r6     // Catch:{ Exception -> 0x0310 }
        L_0x0161:
            throw r0     // Catch:{ Exception -> 0x0310 }
        L_0x0162:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0310 }
            java.lang.String r13 = "RequestGeolocationByCarbonAPIWorker request carbon Geolocation with publicKey : "
            r12.<init>(r13)     // Catch:{ Exception -> 0x0310 }
            java.lang.String r13 = values     // Catch:{ Exception -> 0x0310 }
            r12.append(r13)     // Catch:{ Exception -> 0x0310 }
            java.lang.String r12 = r12.toString()     // Catch:{ Exception -> 0x0310 }
            java.lang.Object[] r13 = new java.lang.Object[r7]     // Catch:{ all -> 0x02c3 }
            r13[r9] = r12     // Catch:{ all -> 0x02c3 }
            int r12 = android.text.TextUtils.indexOf(r0, r6, r9)     // Catch:{ all -> 0x02c3 }
            int r12 = 40 - r12
            int r6 = android.text.TextUtils.lastIndexOf(r0, r6)     // Catch:{ all -> 0x02c3 }
            int r6 = 10023 - r6
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x02c3 }
            r18 = -1
            int r11 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            int r11 = 12279 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x02c3 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r12, r6, r11)     // Catch:{ all -> 0x02c3 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x02c3 }
            java.lang.Class[] r11 = new java.lang.Class[r7]     // Catch:{ all -> 0x02c3 }
            r11[r9] = r5     // Catch:{ all -> 0x02c3 }
            java.lang.reflect.Method r6 = r6.getMethod(r4, r11)     // Catch:{ all -> 0x02c3 }
            r11 = 0
            r6.invoke(r11, r13)     // Catch:{ all -> 0x02c3 }
            com.geocomply.workmanager.datatypes.Data r6 = r1.getCode(r8)     // Catch:{ Exception -> 0x0310 }
            com.geocomply.client.Error r8 = com.geocomply.client.Error.NONE     // Catch:{ Exception -> 0x0310 }
            int r11 = r8.getCode()     // Catch:{ Exception -> 0x0310 }
            int r11 = r6.getInt(r3, r11)     // Catch:{ Exception -> 0x0310 }
            java.lang.String r12 = "carbon_sub_category"
            com.geocomply.client.fromCode r13 = com.geocomply.client.fromCode.NONE     // Catch:{ Exception -> 0x0310 }
            int r13 = r13.getCode()     // Catch:{ Exception -> 0x0310 }
            int r12 = r6.getInt(r12, r13)     // Catch:{ Exception -> 0x0310 }
            int r8 = r8.getCode()     // Catch:{ Exception -> 0x0310 }
            if (r11 == r8) goto L_0x036a
            int r8 = fromCode
            int r8 = r8 + 83
            int r11 = r8 % 128
            ClientDeviceConfigListenerNotFoundException = r11
            r11 = 2
            int r8 = r8 % r11
            if (r8 != 0) goto L_0x01d6
            r8 = 26603(0x67eb, float:3.7279E-41)
            if (r12 != r8) goto L_0x01d1
            r8 = 1
            goto L_0x01d2
        L_0x01d1:
            r8 = 0
        L_0x01d2:
            if (r8 == r7) goto L_0x01e1
            goto L_0x036a
        L_0x01d6:
            r8 = 412(0x19c, float:5.77E-43)
            if (r12 != r8) goto L_0x01dc
            r8 = 0
            goto L_0x01dd
        L_0x01dc:
            r8 = 1
        L_0x01dd:
            if (r8 == 0) goto L_0x01e1
            goto L_0x036a
        L_0x01e1:
            java.lang.String r8 = "RequestGeolocationByCarbonAPIWorker public key is rotated, reset public key"
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x02ba }
            r11[r9] = r8     // Catch:{ all -> 0x02ba }
            int r8 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x02ba }
            int r8 = r8 >> 16
            int r8 = r8 + 41
            int r12 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x02ba }
            int r12 = r12 >> 16
            int r12 = r12 + 10024
            int r13 = android.text.TextUtils.getTrimmedLength(r0)     // Catch:{ all -> 0x02ba }
            int r13 = 12278 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x02ba }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r12, r13)     // Catch:{ all -> 0x02ba }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x02ba }
            java.lang.Class[] r12 = new java.lang.Class[r7]     // Catch:{ all -> 0x02ba }
            r12[r9] = r5     // Catch:{ all -> 0x02ba }
            java.lang.reflect.Method r8 = r8.getMethod(r4, r12)     // Catch:{ all -> 0x02ba }
            r12 = 0
            r8.invoke(r12, r11)     // Catch:{ all -> 0x02ba }
            values = r0     // Catch:{ Exception -> 0x0310 }
            int r0 = r20.getRunAttemptCount()     // Catch:{ Exception -> 0x0310 }
            if (r0 > 0) goto L_0x021b
            r0 = 33
            goto L_0x021d
        L_0x021b:
            r0 = 57
        L_0x021d:
            r8 = 33
            if (r0 == r8) goto L_0x0223
            goto L_0x036a
        L_0x0223:
            int r0 = fromCode
            int r0 = r0 + 125
            int r6 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r6
            r6 = 2
            int r0 = r0 % r6
            if (r0 != 0) goto L_0x0275
            java.lang.String r0 = "$CARBON_GEOLOCATION_LOG$$Carbon is re-handshake, Error code 412."
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x026c }
            r8[r7] = r0     // Catch:{ all -> 0x026c }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x026c }
            r8[r9] = r0     // Catch:{ all -> 0x026c }
            int r0 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ all -> 0x026c }
            int r0 = 41 - r0
            r11 = 0
            int r6 = android.widget.ExpandableListView.getPackedPositionType(r11)     // Catch:{ all -> 0x026c }
            int r6 = 10024 - r6
            int r11 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x026c }
            int r11 = r11 >> 16
            int r11 = r11 + 12278
            char r11 = (char) r11     // Catch:{ all -> 0x026c }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r11)     // Catch:{ all -> 0x026c }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x026c }
            r6 = 2
            java.lang.Class[] r11 = new java.lang.Class[r6]     // Catch:{ all -> 0x026c }
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x026c }
            r11[r9] = r6     // Catch:{ all -> 0x026c }
            r11[r7] = r5     // Catch:{ all -> 0x026c }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r11)     // Catch:{ all -> 0x026c }
            r6 = 0
            r0.invoke(r6, r8)     // Catch:{ all -> 0x026c }
        L_0x0267:
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.retry()     // Catch:{ Exception -> 0x0310 }
            goto L_0x02b0
        L_0x026c:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0310 }
            if (r6 == 0) goto L_0x0274
            throw r6     // Catch:{ Exception -> 0x0310 }
        L_0x0274:
            throw r0     // Catch:{ Exception -> 0x0310 }
        L_0x0275:
            java.lang.String r0 = "$CARBON_GEOLOCATION_LOG$$Carbon is re-handshake, Error code 412."
            r6 = 2
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x02b1 }
            r8[r7] = r0     // Catch:{ all -> 0x02b1 }
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x02b1 }
            r8[r9] = r0     // Catch:{ all -> 0x02b1 }
            float r0 = android.util.TypedValue.complexToFloat(r9)     // Catch:{ all -> 0x02b1 }
            r6 = 0
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            int r0 = 41 - r0
            int r6 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x02b1 }
            int r6 = r6 >> 16
            int r6 = r6 + 10024
            int r11 = android.view.KeyEvent.normalizeMetaState(r9)     // Catch:{ all -> 0x02b1 }
            int r11 = r11 + 12278
            char r11 = (char) r11     // Catch:{ all -> 0x02b1 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r11)     // Catch:{ all -> 0x02b1 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02b1 }
            r6 = 2
            java.lang.Class[] r11 = new java.lang.Class[r6]     // Catch:{ all -> 0x02b1 }
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x02b1 }
            r11[r9] = r6     // Catch:{ all -> 0x02b1 }
            r11[r7] = r5     // Catch:{ all -> 0x02b1 }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r11)     // Catch:{ all -> 0x02b1 }
            r6 = 0
            r0.invoke(r6, r8)     // Catch:{ all -> 0x02b1 }
            goto L_0x0267
        L_0x02b0:
            return r0
        L_0x02b1:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0310 }
            if (r6 == 0) goto L_0x02b9
            throw r6     // Catch:{ Exception -> 0x0310 }
        L_0x02b9:
            throw r0     // Catch:{ Exception -> 0x0310 }
        L_0x02ba:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0310 }
            if (r6 == 0) goto L_0x02c2
            throw r6     // Catch:{ Exception -> 0x0310 }
        L_0x02c2:
            throw r0     // Catch:{ Exception -> 0x0310 }
        L_0x02c3:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0310 }
            if (r6 == 0) goto L_0x02cb
            throw r6     // Catch:{ Exception -> 0x0310 }
        L_0x02cb:
            throw r0     // Catch:{ Exception -> 0x0310 }
        L_0x02cc:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0310 }
            if (r6 == 0) goto L_0x02d4
            throw r6     // Catch:{ Exception -> 0x0310 }
        L_0x02d4:
            throw r0     // Catch:{ Exception -> 0x0310 }
        L_0x02d5:
            java.lang.String r8 = "RequestGeolocationByCarbonAPIWorker invalid input data. Missing host or api key."
            java.lang.Object[] r10 = new java.lang.Object[r7]     // Catch:{ all -> 0x0307 }
            r10[r9] = r8     // Catch:{ all -> 0x0307 }
            int r8 = android.graphics.Color.alpha(r9)     // Catch:{ all -> 0x0307 }
            int r8 = 41 - r8
            r11 = 0
            int r11 = android.widget.ExpandableListView.getPackedPositionType(r11)     // Catch:{ all -> 0x0307 }
            int r11 = r11 + 10024
            int r0 = android.text.TextUtils.lastIndexOf(r0, r6, r9)     // Catch:{ all -> 0x0307 }
            int r0 = 12277 - r0
            char r0 = (char) r0     // Catch:{ all -> 0x0307 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r8, r11, r0)     // Catch:{ all -> 0x0307 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0307 }
            java.lang.Class[] r6 = new java.lang.Class[r7]     // Catch:{ all -> 0x0307 }
            r6[r9] = r5     // Catch:{ all -> 0x0307 }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r6)     // Catch:{ all -> 0x0307 }
            r6 = 0
            r0.invoke(r6, r10)     // Catch:{ all -> 0x0307 }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success()     // Catch:{ Exception -> 0x0310 }
            return r0
        L_0x0307:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x0310 }
            if (r6 == 0) goto L_0x030f
            throw r6     // Catch:{ Exception -> 0x0310 }
        L_0x030f:
            throw r0     // Catch:{ Exception -> 0x0310 }
        L_0x0310:
            r0 = move-exception
            java.lang.String r6 = "RequestGeolocationByCarbonAPIWorker request Geolocation via Carbon Services failure. Details: {0}"
            java.lang.Object[] r8 = new java.lang.Object[r7]
            java.lang.String r10 = r0.getMessage()
            r8[r9] = r10
            r10 = 3
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x036f }
            r12 = 2
            r11[r12] = r8     // Catch:{ all -> 0x036f }
            r11[r7] = r6     // Catch:{ all -> 0x036f }
            r11[r9] = r0     // Catch:{ all -> 0x036f }
            int r0 = android.graphics.Color.argb(r9, r9, r9, r9)     // Catch:{ all -> 0x036f }
            int r0 = 41 - r0
            int r6 = android.view.KeyEvent.getDeadChar(r9, r9)     // Catch:{ all -> 0x036f }
            int r6 = r6 + 10024
            int r8 = android.os.Process.myTid()     // Catch:{ all -> 0x036f }
            int r8 = r8 >> 22
            int r8 = 12278 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x036f }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r8)     // Catch:{ all -> 0x036f }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x036f }
            java.lang.Class[] r6 = new java.lang.Class[r10]     // Catch:{ all -> 0x036f }
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            r6[r9] = r8     // Catch:{ all -> 0x036f }
            r6[r7] = r5     // Catch:{ all -> 0x036f }
            r5 = 2
            r6[r5] = r2     // Catch:{ all -> 0x036f }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r6)     // Catch:{ all -> 0x036f }
            r2 = 0
            r0.invoke(r2, r11)     // Catch:{ all -> 0x036f }
            com.geocomply.workmanager.datatypes.Data$Builder r0 = new com.geocomply.workmanager.datatypes.Data$Builder
            r0.<init>()
            com.geocomply.client.Error r2 = com.geocomply.client.Error.UNEXPECTED
            int r2 = r2.getCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.geocomply.workmanager.datatypes.Data$Builder r0 = r0.put(r3, r2)
            com.geocomply.workmanager.datatypes.Data r6 = r0.build()
        L_0x036a:
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success(r6)
            return r0
        L_0x036f:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0377
            throw r2
        L_0x0377:
            throw r0
        L_0x0378:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0380
            throw r2
        L_0x0380:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.provider.carbon.implworker.worker.RequestGeolocationByCarbonAPIWorker.doWork():com.geocomply.workmanager.Worker$Result");
    }
}
