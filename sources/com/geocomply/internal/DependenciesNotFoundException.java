package com.geocomply.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Handler;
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
import com.geocomply.client.getCode;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.lang.ref.WeakReference;
import java.net.SocketException;
import okhttp3.internal.http2.Http2Connection;

public final class DependenciesNotFoundException extends onLocationServicesDisabled<Object, Integer, Object> {
    private static byte[] BuildConfig = {115, 84, 81, 0, 0, 0, 0};
    private static int CancelReason = 477919170;
    private static int ClientDeviceConfigListenerNotFoundException = 1;
    private static int fromCode = 0;
    private static int getCode = -789846867;
    private static short[] getMessage = null;
    private static int values = 72;
    private final WeakReference<Object> valueOf;

    public DependenciesNotFoundException(Object obj) {
        this.valueOf = new WeakReference<>(obj);
    }

    private static void BuildConfig(short s10, int i10, int i11, int i12, byte b10, Object[] objArr) {
        boolean z10;
        String obj;
        int i13;
        synchronized (stopWorkContinuation.CancelReason) {
            StringBuilder sb2 = new StringBuilder();
            int i14 = values;
            int i15 = i10 + i14;
            if (i15 == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                byte[] bArr = BuildConfig;
                if (bArr != null) {
                    i15 = (byte) (bArr[getCode + i12] + i14);
                } else {
                    i15 = (short) (getMessage[getCode + i12] + i14);
                }
            }
            if (i15 > 0) {
                int i16 = ((i12 + i15) - 2) + getCode;
                if (z10) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                stopWorkContinuation.valueOf = i16 + i13;
                char c10 = (char) (i11 + CancelReason);
                stopWorkContinuation.getCode = c10;
                sb2.append(c10);
                stopWorkContinuation.values = stopWorkContinuation.getCode;
                stopWorkContinuation.BuildConfig = 1;
                while (stopWorkContinuation.BuildConfig < i15) {
                    byte[] bArr2 = BuildConfig;
                    if (bArr2 != null) {
                        int i17 = stopWorkContinuation.valueOf;
                        stopWorkContinuation.valueOf = i17 - 1;
                        stopWorkContinuation.getCode = (char) (stopWorkContinuation.values + (((byte) (bArr2[i17] + s10)) ^ b10));
                    } else {
                        short[] sArr = getMessage;
                        int i18 = stopWorkContinuation.valueOf;
                        stopWorkContinuation.valueOf = i18 - 1;
                        stopWorkContinuation.getCode = (char) (stopWorkContinuation.values + (((short) (sArr[i18] + s10)) ^ b10));
                    }
                    sb2.append(stopWorkContinuation.getCode);
                    stopWorkContinuation.values = stopWorkContinuation.getCode;
                    stopWorkContinuation.BuildConfig++;
                }
            }
            obj = sb2.toString();
        }
        objArr[0] = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:135:0x054f, code lost:
        if (r11.length == 2) goto L_0x055b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0558, code lost:
        if (r12 != false) goto L_0x0563;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00a0, code lost:
        if (r14 != true) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00d5, code lost:
        if (r7 != null) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0163, code lost:
        if (r10 > ((java.lang.Integer) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.text.TextUtils.indexOf("", "", 0) + 42, (android.os.Process.myPid() >> 22) + 684, (char) ((android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1))).getMethod("NetworkConnectionException", (java.lang.Class[]) null).invoke(r0, (java.lang.Object[]) null)).intValue()) goto L_0x016f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0641  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0644  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x064b  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x0750  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x0753  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x075b  */
    /* JADX WARNING: Removed duplicated region for block: B:283:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void BuildConfig$5ed053c0(java.lang.Object r27, java.lang.String r28, java.lang.Object r29) {
        /*
            r0 = r29
            java.lang.String r1 = "CancelReason"
            java.lang.String r2 = ""
            r3 = 0
            int r4 = android.view.View.MeasureSpec.getMode(r3)     // Catch:{ all -> 0x08c7 }
            int r4 = 30 - r4
            int r5 = android.text.TextUtils.getOffsetAfter(r2, r3)     // Catch:{ all -> 0x08c7 }
            int r5 = 726 - r5
            int r6 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x08c7 }
            int r6 = r6 >> 8
            char r6 = (char) r6     // Catch:{ all -> 0x08c7 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r6)     // Catch:{ all -> 0x08c7 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x08c7 }
            java.lang.String r5 = "keySet"
            r6 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch:{ all -> 0x08c7 }
            r5 = r27
            java.lang.Object r4 = r4.invoke(r5, r6)     // Catch:{ all -> 0x08c7 }
            r5 = 48
            int r7 = android.text.TextUtils.indexOf(r2, r5, r3)     // Catch:{ all -> 0x08be }
            int r7 = 41 - r7
            r8 = 0
            int r10 = android.widget.ExpandableListView.getPackedPositionType(r8)     // Catch:{ all -> 0x08be }
            int r10 = 684 - r10
            int r11 = android.graphics.Color.blue(r3)     // Catch:{ all -> 0x08be }
            char r11 = (char) r11     // Catch:{ all -> 0x08be }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r10, r11)     // Catch:{ all -> 0x08be }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x08be }
            java.lang.String r10 = "NetworkConnectionException"
            java.lang.reflect.Method r7 = r7.getMethod(r10, r6)     // Catch:{ all -> 0x08be }
            java.lang.Object r7 = r7.invoke(r0, r6)     // Catch:{ all -> 0x08be }
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch:{ all -> 0x08be }
            int r7 = r7.intValue()     // Catch:{ all -> 0x08be }
            r10 = 67
            r11 = 2
            r12 = 0
            r13 = 1
            if (r7 <= 0) goto L_0x01be
            int r7 = ClientDeviceConfigListenerNotFoundException
            int r7 = r7 + 71
            int r14 = r7 % 128
            fromCode = r14
            int r7 = r7 % r11
            if (r7 == 0) goto L_0x006d
            r7 = 19
            goto L_0x006f
        L_0x006d:
            r7 = 67
        L_0x006f:
            if (r7 == r10) goto L_0x00af
            int r7 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x00a6 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x00a6 }
            int r7 = r7 + 43
            int r14 = android.graphics.ImageFormat.getBitsPerPixel(r3)     // Catch:{ all -> 0x00a6 }
            int r14 = 9597 - r14
            r15 = 44260(0xace4, float:6.2021E-41)
            int r16 = android.view.Gravity.getAbsoluteGravity(r3, r3)     // Catch:{ all -> 0x00a6 }
            int r15 = r15 - r16
            char r15 = (char) r15     // Catch:{ all -> 0x00a6 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r14, r15)     // Catch:{ all -> 0x00a6 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x00a6 }
            java.lang.String r14 = "get"
            java.lang.reflect.Method r7 = r7.getMethod(r14, r6)     // Catch:{ all -> 0x00a6 }
            java.lang.Object r7 = r7.invoke(r6, r6)     // Catch:{ all -> 0x00a6 }
            r14 = 28
            int r14 = r14 / r3
            if (r7 == 0) goto L_0x009f
            r14 = 0
            goto L_0x00a0
        L_0x009f:
            r14 = 1
        L_0x00a0:
            if (r14 == r13) goto L_0x01bf
            goto L_0x00d7
        L_0x00a3:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x00a6:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00ae
            throw r1
        L_0x00ae:
            throw r0
        L_0x00af:
            int r7 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x01b5 }
            int r7 = 42 - r7
            int r14 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x01b5 }
            int r14 = r14 + 9598
            r15 = 44260(0xace4, float:6.2021E-41)
            int r16 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x01b5 }
            int r15 = r16 + r15
            char r15 = (char) r15     // Catch:{ all -> 0x01b5 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r14, r15)     // Catch:{ all -> 0x01b5 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x01b5 }
            java.lang.String r14 = "get"
            java.lang.reflect.Method r7 = r7.getMethod(r14, r6)     // Catch:{ all -> 0x01b5 }
            java.lang.Object r7 = r7.invoke(r6, r6)     // Catch:{ all -> 0x01b5 }
            if (r7 == 0) goto L_0x01bf
        L_0x00d7:
            float r14 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x01ac }
            int r14 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            int r14 = r14 + 62
            float r15 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x01ac }
            int r15 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            int r15 = r15 + 11026
            int r16 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x01ac }
            int r10 = r16 >> 16
            int r10 = 30574 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x01ac }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r14, r15, r10)     // Catch:{ all -> 0x01ac }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x01ac }
            java.lang.String r14 = "init"
            java.lang.reflect.Method r10 = r10.getMethod(r14, r6)     // Catch:{ all -> 0x01ac }
            java.lang.Object r10 = r10.invoke(r6, r6)     // Catch:{ all -> 0x01ac }
            java.lang.Long r10 = (java.lang.Long) r10     // Catch:{ all -> 0x01ac }
            long r14 = r10.longValue()     // Catch:{ all -> 0x01ac }
            int r10 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x01a3 }
            int r10 = r10 >> 24
            int r10 = 68 - r10
            int r11 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x01a3 }
            int r11 = r11 + 2234
            int r12 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x01a3 }
            char r12 = (char) r12     // Catch:{ all -> 0x01a3 }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r11, r12)     // Catch:{ all -> 0x01a3 }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x01a3 }
            java.lang.String r11 = "BuildConfig"
            java.lang.reflect.Method r10 = r10.getMethod(r11, r6)     // Catch:{ all -> 0x01a3 }
            java.lang.Object r10 = r10.invoke(r7, r6)     // Catch:{ all -> 0x01a3 }
            java.lang.Long r10 = (java.lang.Long) r10     // Catch:{ all -> 0x01a3 }
            long r10 = r10.longValue()     // Catch:{ all -> 0x01a3 }
            long r14 = r14 - r10
            r10 = 1000(0x3e8, double:4.94E-321)
            long r14 = r14 / r10
            int r10 = (int) r14
            if (r10 < 0) goto L_0x016f
            int r11 = android.text.TextUtils.indexOf(r2, r2, r3)     // Catch:{ all -> 0x0166 }
            int r11 = r11 + 42
            int r12 = android.os.Process.myPid()     // Catch:{ all -> 0x0166 }
            int r12 = r12 >> 22
            int r12 = r12 + 684
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0166 }
            int r17 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            int r14 = r17 + -1
            char r14 = (char) r14     // Catch:{ all -> 0x0166 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r12, r14)     // Catch:{ all -> 0x0166 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0166 }
            java.lang.String r12 = "NetworkConnectionException"
            java.lang.reflect.Method r11 = r11.getMethod(r12, r6)     // Catch:{ all -> 0x0166 }
            java.lang.Object r11 = r11.invoke(r0, r6)     // Catch:{ all -> 0x0166 }
            java.lang.Integer r11 = (java.lang.Integer) r11     // Catch:{ all -> 0x0166 }
            int r11 = r11.intValue()     // Catch:{ all -> 0x0166 }
            if (r10 <= r11) goto L_0x01bf
            goto L_0x016f
        L_0x0166:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x016e
            throw r1
        L_0x016e:
            throw r0
        L_0x016f:
            int r7 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x019a }
            int r7 = r7 >> 16
            int r7 = 42 - r7
            int r10 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ all -> 0x019a }
            int r10 = r10 + 9598
            r11 = 44260(0xace4, float:6.2021E-41)
            int r12 = android.os.Process.getThreadPriority(r3)     // Catch:{ all -> 0x019a }
            int r12 = r12 + 20
            int r12 = r12 >> 6
            int r11 = r11 - r12
            char r11 = (char) r11     // Catch:{ all -> 0x019a }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r10, r11)     // Catch:{ all -> 0x019a }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x019a }
            java.lang.String r10 = "DisabledIndoorGeolocationException"
            java.lang.reflect.Method r7 = r7.getMethod(r10, r6)     // Catch:{ all -> 0x019a }
            r7.invoke(r6, r6)     // Catch:{ all -> 0x019a }
            goto L_0x01be
        L_0x019a:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01a2
            throw r1
        L_0x01a2:
            throw r0
        L_0x01a3:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01ab
            throw r1
        L_0x01ab:
            throw r0
        L_0x01ac:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01b4
            throw r1
        L_0x01b4:
            throw r0
        L_0x01b5:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01bd
            throw r1
        L_0x01bd:
            throw r0
        L_0x01be:
            r7 = r6
        L_0x01bf:
            java.lang.String r10 = "fromCode"
            if (r7 == 0) goto L_0x01e6
            long r0 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)
            int r2 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            int r2 = r2 + 42
            int r0 = android.graphics.ImageFormat.getBitsPerPixel(r3)
            int r0 = 755 - r0
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            char r1 = (char) r1
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r2, r0, r1)
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.reflect.Field r0 = r0.getField(r10)
            r0.set(r4, r7)
            return
        L_0x01e6:
            int r7 = android.view.View.getDefaultSize(r3, r3)
            int r7 = 42 - r7
            int r11 = android.widget.ExpandableListView.getPackedPositionType(r8)
            int r11 = r11 + 756
            long r14 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)
            int r12 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            char r12 = (char) r12
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r11, r12)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r7 = r7.getField(r10)
            java.lang.Object r7 = r7.get(r4)
            java.lang.Object[] r11 = new java.lang.Object[r13]     // Catch:{ all -> 0x08b5 }
            r11[r3] = r0     // Catch:{ all -> 0x08b5 }
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)     // Catch:{ all -> 0x08b5 }
            int r12 = r12 + 58
            r14 = -16766534(0xffffffffff0029ba, float:-1.7035784E38)
            int r15 = android.graphics.Color.rgb(r3, r3, r3)     // Catch:{ all -> 0x08b5 }
            int r14 = r14 - r15
            int r15 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)     // Catch:{ all -> 0x08b5 }
            char r15 = (char) r15     // Catch:{ all -> 0x08b5 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ all -> 0x08b5 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x08b5 }
            java.lang.String r14 = "values"
            java.lang.Class[] r15 = new java.lang.Class[r13]     // Catch:{ all -> 0x08b5 }
            int r17 = android.text.TextUtils.getTrimmedLength(r2)     // Catch:{ all -> 0x08b5 }
            int r5 = r17 + 42
            int r13 = android.widget.ExpandableListView.getPackedPositionGroup(r8)     // Catch:{ all -> 0x08b5 }
            int r13 = r13 + 684
            int r18 = android.widget.ExpandableListView.getPackedPositionChild(r8)     // Catch:{ all -> 0x08b5 }
            int r8 = -1 - r18
            char r8 = (char) r8     // Catch:{ all -> 0x08b5 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r13, r8)     // Catch:{ all -> 0x08b5 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x08b5 }
            r15[r3] = r5     // Catch:{ all -> 0x08b5 }
            java.lang.reflect.Method r5 = r12.getMethod(r14, r15)     // Catch:{ all -> 0x08b5 }
            java.lang.Object r5 = r5.invoke(r6, r11)     // Catch:{ all -> 0x08b5 }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x08ac }
            r9[r3] = r5     // Catch:{ all -> 0x08ac }
            int r5 = android.view.View.resolveSize(r3, r3)     // Catch:{ all -> 0x08ac }
            int r5 = r5 + 68
            int r8 = android.os.Process.myPid()     // Catch:{ all -> 0x08ac }
            int r8 = r8 >> 22
            int r8 = 2234 - r8
            int r11 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x08ac }
            int r11 = r11 >> 16
            char r11 = (char) r11     // Catch:{ all -> 0x08ac }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r8, r11)     // Catch:{ all -> 0x08ac }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x08ac }
            java.lang.String r8 = "getCode"
            r11 = 1
            java.lang.Class[] r12 = new java.lang.Class[r11]     // Catch:{ all -> 0x08ac }
            java.lang.Class<java.util.Map> r11 = java.util.Map.class
            r12[r3] = r11     // Catch:{ all -> 0x08ac }
            java.lang.reflect.Method r5 = r5.getMethod(r8, r12)     // Catch:{ all -> 0x08ac }
            r5.invoke(r7, r9)     // Catch:{ all -> 0x08ac }
            int r5 = android.graphics.Color.alpha(r3)
            int r5 = r5 + 42
            int r7 = android.text.TextUtils.indexOf(r2, r2, r3)
            int r7 = 756 - r7
            r8 = 48
            int r9 = android.text.TextUtils.indexOf(r2, r8, r3, r3)
            int r8 = -1 - r9
            char r8 = (char) r8
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r8)
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.reflect.Field r5 = r5.getField(r10)
            java.lang.Object r5 = r5.get(r4)
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x08a3 }
            r8[r3] = r28     // Catch:{ all -> 0x08a3 }
            int r7 = android.view.View.MeasureSpec.getSize(r3)     // Catch:{ all -> 0x08a3 }
            int r7 = 68 - r7
            int r9 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x08a3 }
            int r9 = r9 >> 16
            int r9 = r9 + 2234
            int r11 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x08a3 }
            int r11 = r11 >> 16
            char r11 = (char) r11     // Catch:{ all -> 0x08a3 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r9, r11)     // Catch:{ all -> 0x08a3 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x08a3 }
            r9 = 1
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x08a3 }
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            r11[r3] = r9     // Catch:{ all -> 0x08a3 }
            java.lang.reflect.Method r7 = r7.getMethod(r1, r11)     // Catch:{ all -> 0x08a3 }
            r7.invoke(r5, r8)     // Catch:{ all -> 0x08a3 }
            r5 = 48
            int r7 = android.text.TextUtils.lastIndexOf(r2, r5, r3)
            int r5 = 41 - r7
            float r7 = android.util.TypedValue.complexToFloat(r3)
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            int r7 = r7 + 756
            int r8 = android.view.ViewConfiguration.getEdgeSlop()
            int r8 = r8 >> 16
            char r8 = (char) r8
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r8)
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.reflect.Field r5 = r5.getField(r10)
            java.lang.Object r5 = r5.get(r4)
            int r7 = android.view.View.combineMeasuredStates(r3, r3)     // Catch:{ all -> 0x089a }
            int r7 = r7 + 62
            int r8 = android.text.TextUtils.getOffsetAfter(r2, r3)     // Catch:{ all -> 0x089a }
            int r8 = r8 + 11027
            int r9 = android.text.TextUtils.getOffsetAfter(r2, r3)     // Catch:{ all -> 0x089a }
            int r9 = 30574 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x089a }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r9)     // Catch:{ all -> 0x089a }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x089a }
            java.lang.String r8 = "init"
            java.lang.reflect.Method r7 = r7.getMethod(r8, r6)     // Catch:{ all -> 0x089a }
            java.lang.Object r7 = r7.invoke(r6, r6)     // Catch:{ all -> 0x089a }
            java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x089a }
            long r7 = r7.longValue()     // Catch:{ all -> 0x089a }
            r9 = 1
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x0891 }
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0891 }
            r11[r3] = r7     // Catch:{ all -> 0x0891 }
            long r7 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)     // Catch:{ all -> 0x0891 }
            r12 = 0
            int r9 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            int r9 = r9 + 69
            long r7 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)     // Catch:{ all -> 0x0891 }
            int r14 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            int r7 = 2233 - r14
            int r8 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0891 }
            byte r8 = (byte) r8     // Catch:{ all -> 0x0891 }
            r12 = 1
            int r8 = r8 + r12
            char r8 = (char) r8     // Catch:{ all -> 0x0891 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r9, r7, r8)     // Catch:{ all -> 0x0891 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0891 }
            java.lang.String r8 = "valueOf"
            java.lang.Class[] r9 = new java.lang.Class[r12]     // Catch:{ all -> 0x0891 }
            java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ all -> 0x0891 }
            r9[r3] = r12     // Catch:{ all -> 0x0891 }
            java.lang.reflect.Method r7 = r7.getMethod(r8, r9)     // Catch:{ all -> 0x0891 }
            r7.invoke(r5, r11)     // Catch:{ all -> 0x0891 }
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            long r7 = android.os.SystemClock.uptimeMillis()
            java.lang.String r9 = "clear"
            r11 = 0
            int r13 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            int r7 = 59 - r13
            int r8 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r8 = r8 >> 16
            int r8 = r8 + 10682
            int r11 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r11 = r11 >> 16
            char r11 = (char) r11
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r11)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r7 = r7.getField(r9)
            java.lang.Object r7 = r7.get(r6)
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            java.util.List r7 = java.util.Arrays.asList(r7)
            r5.<init>(r7)
            r7 = 48
            int r8 = android.text.TextUtils.indexOf(r2, r7)     // Catch:{ all -> 0x0888 }
            int r8 = 41 - r8
            int r9 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0888 }
            int r9 = r9 >> 8
            int r9 = 684 - r9
            int r11 = android.text.TextUtils.lastIndexOf(r2, r7, r3, r3)     // Catch:{ all -> 0x0888 }
            r7 = 1
            int r11 = r11 + r7
            char r7 = (char) r11     // Catch:{ all -> 0x0888 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r8, r9, r7)     // Catch:{ all -> 0x0888 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0888 }
            java.lang.String r8 = "setCarbonUrl"
            java.lang.reflect.Method r7 = r7.getMethod(r8, r6)     // Catch:{ all -> 0x0888 }
            java.lang.Object r7 = r7.invoke(r0, r6)     // Catch:{ all -> 0x0888 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0888 }
            if (r7 == 0) goto L_0x041d
            java.lang.String r7 = r7.trim()
            java.lang.String r8 = ","
            java.lang.String[] r7 = r7.split(r8)
            int r8 = r7.length
            r9 = 0
            r11 = 0
        L_0x03bf:
            if (r11 >= r8) goto L_0x041e
            r12 = r7[r11]
            if (r12 == 0) goto L_0x0419
            java.lang.String r12 = r12.trim()
            boolean r13 = android.text.TextUtils.isEmpty(r12)
            if (r13 != 0) goto L_0x0419
            r5.remove(r12)
            long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()
            r18 = 0
            int r15 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            int r13 = 113 - r15
            short r13 = (short) r13
            int r14 = android.graphics.Color.green(r3)
            int r22 = -70 - r14
            r14 = -477919121(0xffffffffe383886f, float:-4.852709E21)
            int r15 = android.widget.ExpandableListView.getPackedPositionGroup(r18)
            int r23 = r14 - r15
            r14 = 789846867(0x2f141b53, float:1.3470229E-10)
            int r15 = android.text.TextUtils.indexOf(r2, r2, r3, r3)
            int r24 = r15 + r14
            int r14 = android.view.ViewConfiguration.getLongPressTimeout()
            int r14 = r14 >> 16
            int r14 = r14 + 28
            byte r14 = (byte) r14
            r15 = 1
            java.lang.Object[] r6 = new java.lang.Object[r15]
            r21 = r13
            r25 = r14
            r26 = r6
            BuildConfig(r21, r22, r23, r24, r25, r26)
            r6 = r6[r3]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = r6.intern()
            boolean r6 = r12.equalsIgnoreCase(r6)
            if (r6 == 0) goto L_0x0419
            r9 = 1
        L_0x0419:
            int r11 = r11 + 1
            r6 = 0
            goto L_0x03bf
        L_0x041d:
            r9 = 0
        L_0x041e:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
            if (r5 == 0) goto L_0x042c
            r7 = 29
            goto L_0x042e
        L_0x042c:
            r7 = 35
        L_0x042e:
            r8 = 35
            if (r7 == r8) goto L_0x047f
        L_0x0432:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x047f
            java.lang.Object r7 = r5.next()
            java.lang.String r7 = (java.lang.String) r7
            int r8 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r8 = r8 >> 8
            int r8 = r8 + 33
            int r11 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r11 = r11 >> 16
            int r12 = android.view.View.getDefaultSize(r3, r3)
            int r12 = r12 + 29440
            char r12 = (char) r12
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r11, r12)
            java.lang.Class r8 = (java.lang.Class) r8
            java.lang.String r11 = "valueOf"
            java.lang.reflect.Field r8 = r8.getField(r11)
            r11 = 0
            java.lang.Object r8 = r8.get(r11)
            java.util.Set r8 = (java.util.Set) r8
            boolean r8 = r8.contains(r7)
            if (r8 != 0) goto L_0x0432
            java.lang.String r8 = ":"
            r6.append(r8)
            r6.append(r7)
            int r7 = ClientDeviceConfigListenerNotFoundException
            int r7 = r7 + 59
            int r8 = r7 % 128
            fromCode = r8
            r8 = 2
            int r7 = r7 % r8
            goto L_0x0432
        L_0x047f:
            long r7 = android.os.Process.getElapsedCpuTime()
            java.lang.String r5 = "BuildConfig"
            r11 = 0
            int r13 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            int r13 = r13 + 32
            int r7 = android.graphics.ImageFormat.getBitsPerPixel(r3)
            r8 = 1
            int r7 = r7 + r8
            int r8 = android.widget.ExpandableListView.getPackedPositionChild(r11)
            int r8 = r8 + 29441
            char r8 = (char) r8
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r13, r7, r8)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r5 = r7.getField(r5)
            r7 = 0
            java.lang.Object r5 = r5.get(r7)
            java.util.Map r5 = (java.util.Map) r5
            java.util.Set r5 = r5.entrySet()
            if (r5 == 0) goto L_0x0576
            java.util.Iterator r5 = r5.iterator()
            int r7 = ClientDeviceConfigListenerNotFoundException
            int r7 = r7 + 13
            int r8 = r7 % 128
            fromCode = r8
            r8 = 2
            int r7 = r7 % r8
        L_0x04bd:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x04c5
            r7 = 0
            goto L_0x04c6
        L_0x04c5:
            r7 = 1
        L_0x04c6:
            if (r7 == 0) goto L_0x04ca
            goto L_0x0576
        L_0x04ca:
            java.lang.Object r7 = r5.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            if (r8 == 0) goto L_0x04bd
            int r11 = fromCode
            int r11 = r11 + 95
            int r12 = r11 % 128
            ClientDeviceConfigListenerNotFoundException = r12
            r12 = 2
            int r11 = r11 % r12
            if (r7 == 0) goto L_0x04bd
            long r11 = android.os.Process.getElapsedCpuTime()
            r13 = 0
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r11 = 43 - r15
            int r12 = android.text.TextUtils.indexOf(r2, r2)
            int r12 = r12 + 756
            long r19 = android.os.Process.getElapsedCpuTime()
            int r15 = (r19 > r13 ? 1 : (r19 == r13 ? 0 : -1))
            int r15 = r15 + -1
            char r13 = (char) r15
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r12, r13)
            java.lang.Class r11 = (java.lang.Class) r11
            java.lang.reflect.Field r11 = r11.getField(r10)
            java.lang.Object r11 = r11.get(r4)
            int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x056d }
            int r12 = r12 >> 16
            int r12 = 68 - r12
            float r13 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x056d }
            r14 = 0
            int r13 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            int r13 = r13 + 2233
            int r14 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x056d }
            int r14 = r14 >> 16
            char r14 = (char) r14     // Catch:{ all -> 0x056d }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r14)     // Catch:{ all -> 0x056d }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x056d }
            r13 = 0
            java.lang.reflect.Method r12 = r12.getMethod(r1, r13)     // Catch:{ all -> 0x056d }
            java.lang.Object r11 = r12.invoke(r11, r13)     // Catch:{ all -> 0x056d }
            java.util.Map r11 = (java.util.Map) r11     // Catch:{ all -> 0x056d }
            java.lang.Object r11 = r11.get(r8)
            java.lang.String[] r11 = (java.lang.String[]) r11
            if (r11 == 0) goto L_0x0563
            int r12 = fromCode
            int r12 = r12 + 11
            int r13 = r12 % 128
            ClientDeviceConfigListenerNotFoundException = r13
            r13 = 2
            int r12 = r12 % r13
            if (r12 != 0) goto L_0x0552
            int r12 = r11.length
            if (r12 != r13) goto L_0x0563
            goto L_0x055b
        L_0x0552:
            int r12 = r11.length
            if (r12 != r13) goto L_0x0557
            r12 = 0
            goto L_0x0558
        L_0x0557:
            r12 = 1
        L_0x0558:
            if (r12 == 0) goto L_0x055b
            goto L_0x0563
        L_0x055b:
            r11 = r11[r3]
            boolean r7 = r7.equals(r11)
            if (r7 != 0) goto L_0x04bd
        L_0x0563:
            java.lang.String r7 = ":"
            r6.append(r7)
            r6.append(r8)
            goto L_0x04bd
        L_0x056d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0575
            throw r1
        L_0x0575:
            throw r0
        L_0x0576:
            int r5 = android.view.Gravity.getAbsoluteGravity(r3, r3)     // Catch:{ all -> 0x087f }
            int r5 = 33 - r5
            int r7 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x087f }
            int r7 = r7 >> 16
            r8 = 48
            int r11 = android.text.TextUtils.indexOf(r2, r8, r3, r3)     // Catch:{ all -> 0x087f }
            int r8 = 29439 - r11
            char r8 = (char) r8     // Catch:{ all -> 0x087f }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r8)     // Catch:{ all -> 0x087f }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x087f }
            java.lang.String r7 = "getCode"
            r8 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r7, r8)     // Catch:{ all -> 0x087f }
            r5.invoke(r8, r8)     // Catch:{ all -> 0x087f }
            java.lang.String r5 = r6.toString()
            java.lang.String r6 = ":"
            java.lang.String r5 = r5.replaceFirst(r6, r2)
            if (r9 != 0) goto L_0x0726
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L_0x0726
            float r6 = android.media.AudioTrack.getMaxVolume()
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            int r6 = 43 - r6
            float r8 = android.media.AudioTrack.getMaxVolume()
            int r8 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            int r8 = r8 + 755
            r7 = 48
            char r9 = android.text.AndroidCharacter.getMirror(r7)
            int r9 = 48 - r9
            char r7 = (char) r9
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r8, r7)
            java.lang.Class r6 = (java.lang.Class) r6
            java.lang.reflect.Field r6 = r6.getField(r10)
            java.lang.Object r6 = r6.get(r4)
            float r7 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x071d }
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            r8 = 67
            int r7 = r7 + r8
            int r8 = android.view.View.resolveSize(r3, r3)     // Catch:{ all -> 0x071d }
            int r8 = 2234 - r8
            int r9 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x071d }
            char r9 = (char) r9     // Catch:{ all -> 0x071d }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r9)     // Catch:{ all -> 0x071d }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x071d }
            r8 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r1, r8)     // Catch:{ all -> 0x071d }
            java.lang.Object r6 = r7.invoke(r6, r8)     // Catch:{ all -> 0x071d }
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ all -> 0x071d }
            int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r7 = r7 >> 24
            int r7 = 112 - r7
            short r7 = (short) r7
            int r8 = android.view.MotionEvent.axisFromString(r2)
            int r22 = r8 + -69
            r8 = -477919121(0xffffffffe383886f, float:-4.852709E21)
            int r9 = android.os.Process.myPid()
            int r9 = r9 >> 22
            int r23 = r9 + r8
            r8 = 789846867(0x2f141b53, float:1.3470229E-10)
            int r9 = android.view.KeyEvent.getDeadChar(r3, r3)
            int r24 = r8 - r9
            int r8 = android.view.KeyEvent.normalizeMetaState(r3)
            int r8 = 28 - r8
            byte r8 = (byte) r8
            r9 = 1
            java.lang.Object[] r11 = new java.lang.Object[r9]
            r21 = r7
            r25 = r8
            r26 = r11
            BuildConfig(r21, r22, r23, r24, r25, r26)
            r7 = r11[r3]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = r7.intern()
            java.lang.Object r6 = r6.get(r7)
            java.lang.String[] r6 = (java.lang.String[]) r6
            if (r6 != 0) goto L_0x0644
            r7 = 23
            goto L_0x0646
        L_0x0644:
            r7 = 76
        L_0x0646:
            r8 = 23
            if (r7 == r8) goto L_0x064b
            goto L_0x064f
        L_0x064b:
            java.lang.String[] r6 = new java.lang.String[]{r2, r2}
        L_0x064f:
            r7 = r6[r3]
            if (r7 == 0) goto L_0x065f
            java.lang.String r8 = "injected$"
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L_0x065f
            java.lang.String[] r6 = new java.lang.String[]{r2, r2}
        L_0x065f:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = r6[r3]
            r7.append(r8)
            java.lang.String r8 = ":injected$"
            r7.append(r8)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r6[r3] = r5
            java.lang.String r7 = ":"
            java.lang.String r5 = r5.replaceFirst(r7, r2)
            r6[r3] = r5
            int r5 = android.view.ViewConfiguration.getTapTimeout()
            int r5 = r5 >> 16
            int r5 = r5 + 42
            long r7 = android.view.ViewConfiguration.getZoomControlsTimeout()
            r11 = 0
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            int r9 = r9 + 755
            int r7 = android.view.ViewConfiguration.getScrollBarSize()
            int r7 = r7 >> 8
            char r7 = (char) r7
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r9, r7)
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.reflect.Field r5 = r5.getField(r10)
            java.lang.Object r5 = r5.get(r4)
            r7 = 48
            int r8 = android.text.TextUtils.indexOf(r2, r7)     // Catch:{ all -> 0x0714 }
            int r8 = r8 + 69
            int r7 = android.os.Process.getThreadPriority(r3)     // Catch:{ all -> 0x0714 }
            int r7 = r7 + 20
            int r7 = r7 >> 6
            int r7 = 2234 - r7
            int r9 = android.os.Process.getThreadPriority(r3)     // Catch:{ all -> 0x0714 }
            int r9 = r9 + 20
            int r9 = r9 >> 6
            char r9 = (char) r9     // Catch:{ all -> 0x0714 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r8, r7, r9)     // Catch:{ all -> 0x0714 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0714 }
            r8 = 0
            java.lang.reflect.Method r1 = r7.getMethod(r1, r8)     // Catch:{ all -> 0x0714 }
            java.lang.Object r1 = r1.invoke(r5, r8)     // Catch:{ all -> 0x0714 }
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ all -> 0x0714 }
            int r5 = android.text.TextUtils.getOffsetAfter(r2, r3)
            int r5 = r5 + 112
            short r5 = (short) r5
            long r7 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r11 = 0
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            int r22 = r9 + -71
            r7 = -477919121(0xffffffffe383886f, float:-4.852709E21)
            int r8 = android.view.View.getDefaultSize(r3, r3)
            int r23 = r7 - r8
            r7 = 789846867(0x2f141b53, float:1.3470229E-10)
            int r8 = android.graphics.Color.blue(r3)
            int r24 = r7 - r8
            int r7 = android.os.Process.getGidForName(r2)
            int r7 = 27 - r7
            byte r7 = (byte) r7
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            r21 = r5
            r25 = r7
            r26 = r9
            BuildConfig(r21, r22, r23, r24, r25, r26)
            r5 = r9[r3]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            r1.put(r5, r6)
            goto L_0x0726
        L_0x0714:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x071c
            throw r1
        L_0x071c:
            throw r0
        L_0x071d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0725
            throw r1
        L_0x0725:
            throw r0
        L_0x0726:
            int r1 = android.text.TextUtils.getOffsetAfter(r2, r3)     // Catch:{ all -> 0x0876 }
            int r1 = 42 - r1
            int r5 = android.text.TextUtils.getOffsetBefore(r2, r3)     // Catch:{ all -> 0x0876 }
            int r5 = 684 - r5
            int r6 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x0876 }
            char r6 = (char) r6     // Catch:{ all -> 0x0876 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r5, r6)     // Catch:{ all -> 0x0876 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0876 }
            java.lang.String r5 = "NetworkConnectionException"
            r6 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r5, r6)     // Catch:{ all -> 0x0876 }
            java.lang.Object r0 = r1.invoke(r0, r6)     // Catch:{ all -> 0x0876 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x0876 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x0876 }
            if (r0 <= 0) goto L_0x0753
            r0 = 26
            goto L_0x0755
        L_0x0753:
            r0 = 74
        L_0x0755:
            r1 = 26
            if (r0 == r1) goto L_0x075b
            goto L_0x07e6
        L_0x075b:
            int r0 = fromCode
            int r0 = r0 + 57
            int r1 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 != 0) goto L_0x0769
            r0 = 1
            goto L_0x076a
        L_0x0769:
            r0 = 0
        L_0x076a:
            r1 = 1
            if (r0 == r1) goto L_0x07f0
            int r0 = android.view.Gravity.getAbsoluteGravity(r3, r3)
            int r0 = 42 - r0
            int r5 = android.graphics.Color.green(r3)
            int r5 = r5 + 756
            long r6 = android.os.SystemClock.elapsedRealtime()
            r8 = 0
            int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r13 = 1 - r11
            char r6 = (char) r13
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r5, r6)
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.reflect.Field r0 = r0.getField(r10)
            java.lang.Object r0 = r0.get(r4)
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x07e7 }
            r4[r3] = r0     // Catch:{ all -> 0x07e7 }
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x07e7 }
            r5 = 0
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            int r0 = 43 - r7
            int r1 = android.graphics.ImageFormat.getBitsPerPixel(r3)     // Catch:{ all -> 0x07e7 }
            int r1 = 9597 - r1
            r5 = 44259(0xace3, float:6.202E-41)
            int r6 = android.graphics.ImageFormat.getBitsPerPixel(r3)     // Catch:{ all -> 0x07e7 }
            int r5 = r5 - r6
            char r5 = (char) r5     // Catch:{ all -> 0x07e7 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r1, r5)     // Catch:{ all -> 0x07e7 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x07e7 }
            java.lang.String r1 = "values"
            r5 = 1
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ all -> 0x07e7 }
            r5 = 48
            int r2 = android.text.TextUtils.lastIndexOf(r2, r5, r3)     // Catch:{ all -> 0x07e7 }
            int r2 = r2 + 69
            int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x07e7 }
            int r5 = r5 >> 16
            int r5 = r5 + 2234
            long r7 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x07e7 }
            r9 = -1
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r7 = 1
            int r13 = 1 - r11
            char r7 = (char) r13     // Catch:{ all -> 0x07e7 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r5, r7)     // Catch:{ all -> 0x07e7 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x07e7 }
            r6[r3] = r2     // Catch:{ all -> 0x07e7 }
            java.lang.reflect.Method r0 = r0.getMethod(r1, r6)     // Catch:{ all -> 0x07e7 }
            r1 = 0
            r0.invoke(r1, r4)     // Catch:{ all -> 0x07e7 }
        L_0x07e6:
            return
        L_0x07e7:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07ef
            throw r1
        L_0x07ef:
            throw r0
        L_0x07f0:
            long r0 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r5 = 0
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            int r0 = 43 - r7
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            int r1 = r1 + 756
            int r5 = android.view.View.MeasureSpec.getMode(r3)
            char r5 = (char) r5
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r1, r5)
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.reflect.Field r0 = r0.getField(r10)
            java.lang.Object r0 = r0.get(r4)
            r1 = 1
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x086d }
            r4[r3] = r0     // Catch:{ all -> 0x086d }
            int r0 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x086d }
            byte r0 = (byte) r0     // Catch:{ all -> 0x086d }
            int r0 = 41 - r0
            int r1 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x086d }
            int r1 = r1 + 9598
            r5 = 44261(0xace5, float:6.2023E-41)
            long r6 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x086d }
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r5 = r5 - r10
            char r5 = (char) r5     // Catch:{ all -> 0x086d }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r1, r5)     // Catch:{ all -> 0x086d }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x086d }
            java.lang.String r1 = "values"
            r5 = 1
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x086d }
            r6 = 48
            int r2 = android.text.TextUtils.indexOf(r2, r6, r3, r3)     // Catch:{ all -> 0x086d }
            r6 = 67
            int r10 = 67 - r2
            r6 = 0
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r6)     // Catch:{ all -> 0x086d }
            int r2 = r2 + 2234
            r6 = 0
            float r7 = android.util.TypedValue.complexToFraction(r3, r6, r6)     // Catch:{ all -> 0x086d }
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            char r6 = (char) r6     // Catch:{ all -> 0x086d }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r10, r2, r6)     // Catch:{ all -> 0x086d }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x086d }
            r5[r3] = r2     // Catch:{ all -> 0x086d }
            java.lang.reflect.Method r0 = r0.getMethod(r1, r5)     // Catch:{ all -> 0x086d }
            r1 = 0
            r0.invoke(r1, r4)     // Catch:{ all -> 0x086d }
            throw r1     // Catch:{ all -> 0x086a }
        L_0x086a:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x086d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0875
            throw r1
        L_0x0875:
            throw r0
        L_0x0876:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x087e
            throw r1
        L_0x087e:
            throw r0
        L_0x087f:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0887
            throw r1
        L_0x0887:
            throw r0
        L_0x0888:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0890
            throw r1
        L_0x0890:
            throw r0
        L_0x0891:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0899
            throw r1
        L_0x0899:
            throw r0
        L_0x089a:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x08a2
            throw r1
        L_0x08a2:
            throw r0
        L_0x08a3:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x08ab
            throw r1
        L_0x08ab:
            throw r0
        L_0x08ac:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x08b4
            throw r1
        L_0x08b4:
            throw r0
        L_0x08b5:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x08bd
            throw r1
        L_0x08bd:
            throw r0
        L_0x08be:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x08c6
            throw r1
        L_0x08c6:
            throw r0
        L_0x08c7:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x08cf
            throw r1
        L_0x08cf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.DependenciesNotFoundException.BuildConfig$5ed053c0(java.lang.Object, java.lang.String, java.lang.Object):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00d6, code lost:
        if (r13 != 26) goto L_0x00d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0121, code lost:
        if (r1 != true) goto L_0x012e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x012c, code lost:
        if (r4.await((long) (r1 - r5), java.util.concurrent.TimeUnit.MILLISECONDS) == false) goto L_0x012e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0069, code lost:
        if (r4 != null) goto L_0x00d8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void BuildConfig$7d6744e3(java.lang.Object r17, android.os.Handler r18, long r19, int r21) throws java.lang.Exception {
        /*
            r0 = r17
            r1 = r21
            int r2 = fromCode
            int r2 = r2 + 117
            int r3 = r2 % 128
            ClientDeviceConfigListenerNotFoundException = r3
            r3 = 2
            int r2 = r2 % r3
            java.lang.String r4 = "values"
            java.lang.String r5 = "clear"
            r6 = 48
            r7 = 0
            r9 = 1
            java.lang.String r10 = ""
            r11 = 0
            r12 = 0
            if (r2 != 0) goto L_0x0081
            long r13 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0078 }
            r15 = -1
            int r2 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            int r2 = r2 + 29
            int r13 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0078 }
            int r13 = r13 >> 16
            int r13 = 726 - r13
            int r14 = android.text.TextUtils.lastIndexOf(r10, r6)     // Catch:{ all -> 0x0078 }
            int r14 = r14 + r9
            char r14 = (char) r14     // Catch:{ all -> 0x0078 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r13, r14)     // Catch:{ all -> 0x0078 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0078 }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r11)     // Catch:{ all -> 0x0078 }
            java.lang.Object r2 = r2.invoke(r0, r11)     // Catch:{ all -> 0x0078 }
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r12)     // Catch:{ all -> 0x006f }
            int r5 = 29 - r5
            int r13 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x006f }
            int r13 = r13 >> 16
            int r13 = 726 - r13
            int r14 = android.widget.ExpandableListView.getPackedPositionGroup(r7)     // Catch:{ all -> 0x006f }
            char r14 = (char) r14     // Catch:{ all -> 0x006f }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r13, r14)     // Catch:{ all -> 0x006f }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x006f }
            java.lang.reflect.Method r4 = r5.getMethod(r4, r11)     // Catch:{ all -> 0x006f }
            java.lang.Object r4 = r4.invoke(r0, r11)     // Catch:{ all -> 0x006f }
            java.util.concurrent.CountDownLatch r4 = (java.util.concurrent.CountDownLatch) r4     // Catch:{ all -> 0x006f }
            r5 = 85
            int r5 = r5 / r12
            if (r4 == 0) goto L_0x01ad
            goto L_0x00d8
        L_0x006c:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x006f:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0077
            throw r1
        L_0x0077:
            throw r0
        L_0x0078:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0080
            throw r1
        L_0x0080:
            throw r0
        L_0x0081:
            long r13 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x01ef }
            int r2 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            int r2 = r2 + 29
            int r13 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x01ef }
            int r13 = r13 >> 16
            int r13 = 726 - r13
            int r14 = android.text.TextUtils.getTrimmedLength(r10)     // Catch:{ all -> 0x01ef }
            char r14 = (char) r14     // Catch:{ all -> 0x01ef }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r13, r14)     // Catch:{ all -> 0x01ef }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x01ef }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r11)     // Catch:{ all -> 0x01ef }
            java.lang.Object r2 = r2.invoke(r0, r11)     // Catch:{ all -> 0x01ef }
            int r5 = android.os.Process.getThreadPriority(r12)     // Catch:{ all -> 0x01e6 }
            int r5 = r5 + 20
            int r5 = r5 >> 6
            int r5 = 30 - r5
            int r13 = android.os.Process.myPid()     // Catch:{ all -> 0x01e6 }
            int r13 = r13 >> 22
            int r13 = r13 + 726
            int r14 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x01e6 }
            int r14 = r14 >> 8
            char r14 = (char) r14     // Catch:{ all -> 0x01e6 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r13, r14)     // Catch:{ all -> 0x01e6 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x01e6 }
            java.lang.reflect.Method r4 = r5.getMethod(r4, r11)     // Catch:{ all -> 0x01e6 }
            java.lang.Object r4 = r4.invoke(r0, r11)     // Catch:{ all -> 0x01e6 }
            java.util.concurrent.CountDownLatch r4 = (java.util.concurrent.CountDownLatch) r4     // Catch:{ all -> 0x01e6 }
            r5 = 26
            if (r4 == 0) goto L_0x00d4
            r13 = 43
            goto L_0x00d6
        L_0x00d4:
            r13 = 26
        L_0x00d6:
            if (r13 == r5) goto L_0x01ad
        L_0x00d8:
            r4.countDown()
            int r5 = android.text.TextUtils.getTrimmedLength(r10)     // Catch:{ all -> 0x01a4 }
            int r5 = 62 - r5
            int r13 = android.text.TextUtils.indexOf(r10, r10, r12, r12)     // Catch:{ all -> 0x01a4 }
            int r13 = 11027 - r13
            int r14 = android.graphics.Color.argb(r12, r12, r12, r12)     // Catch:{ all -> 0x01a4 }
            int r14 = r14 + 30574
            char r14 = (char) r14     // Catch:{ all -> 0x01a4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r13, r14)     // Catch:{ all -> 0x01a4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x01a4 }
            java.lang.String r13 = "init"
            java.lang.reflect.Method r5 = r5.getMethod(r13, r11)     // Catch:{ all -> 0x01a4 }
            java.lang.Object r5 = r5.invoke(r11, r11)     // Catch:{ all -> 0x01a4 }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x01a4 }
            long r13 = r5.longValue()     // Catch:{ all -> 0x01a4 }
            long r13 = r13 - r19
            int r5 = (int) r13
            if (r1 <= r5) goto L_0x01ad
            int r13 = fromCode
            int r13 = r13 + 85
            int r14 = r13 % 128
            ClientDeviceConfigListenerNotFoundException = r14
            int r13 = r13 % r3
            if (r13 != 0) goto L_0x0124
            int r1 = r1 << r5
            long r13 = (long) r1
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            boolean r1 = r4.await(r13, r1)
            if (r1 != 0) goto L_0x0120
            r1 = 0
            goto L_0x0121
        L_0x0120:
            r1 = 1
        L_0x0121:
            if (r1 == r9) goto L_0x01ad
            goto L_0x012e
        L_0x0124:
            int r1 = r1 - r5
            long r13 = (long) r1
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            boolean r1 = r4.await(r13, r1)
            if (r1 != 0) goto L_0x01ad
        L_0x012e:
            int r1 = android.text.TextUtils.lastIndexOf(r10, r6, r12, r12)
            int r1 = r1 + 44
            int r4 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r4 = r4 >> 8
            int r4 = 846 - r4
            int r5 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r5 = r5 >> 16
            int r5 = 18748 - r5
            char r5 = (char) r5
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r4, r5)
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.String r4 = "remove"
            java.lang.reflect.Field r1 = r1.getField(r4)
            r1.setBoolean(r2, r9)
            java.lang.String r1 = "Device data collection task waits too long"
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ all -> 0x019b }
            r2[r9] = r1     // Catch:{ all -> 0x019b }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x019b }
            r2[r12] = r1     // Catch:{ all -> 0x019b }
            int r1 = android.os.Process.myTid()     // Catch:{ all -> 0x019b }
            int r1 = r1 >> 22
            int r1 = 41 - r1
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x019b }
            int r4 = r4 >> 16
            int r4 = r4 + 10024
            float r5 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x019b }
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r5 = r5 + 12278
            char r5 = (char) r5     // Catch:{ all -> 0x019b }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r4, r5)     // Catch:{ all -> 0x019b }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x019b }
            java.lang.String r4 = "BuildConfig"
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch:{ all -> 0x019b }
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x019b }
            r5[r12] = r6     // Catch:{ all -> 0x019b }
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r5[r9] = r6     // Catch:{ all -> 0x019b }
            java.lang.reflect.Method r1 = r1.getMethod(r4, r5)     // Catch:{ all -> 0x019b }
            r1.invoke(r11, r2)     // Catch:{ all -> 0x019b }
            int r1 = ClientDeviceConfigListenerNotFoundException
            int r1 = r1 + 81
            int r2 = r1 % 128
            fromCode = r2
            int r1 = r1 % r3
            goto L_0x01ad
        L_0x019b:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01a3
            throw r1
        L_0x01a3:
            throw r0
        L_0x01a4:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01ac
            throw r1
        L_0x01ac:
            throw r0
        L_0x01ad:
            r1 = 116(0x74, float:1.63E-43)
            r2 = r18
            r2.sendEmptyMessage(r1)
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x01dd }
            int r1 = r1 >> 16
            int r1 = 30 - r1
            long r2 = android.widget.ExpandableListView.getPackedPositionForChild(r12, r12)     // Catch:{ all -> 0x01dd }
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            int r2 = 725 - r4
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x01dd }
            int r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            int r5 = r5 + -1
            char r3 = (char) r5     // Catch:{ all -> 0x01dd }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)     // Catch:{ all -> 0x01dd }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x01dd }
            java.lang.String r2 = "DisabledBluetoothException"
            java.lang.reflect.Method r1 = r1.getMethod(r2, r11)     // Catch:{ all -> 0x01dd }
            r1.invoke(r0, r11)     // Catch:{ all -> 0x01dd }
            return
        L_0x01dd:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01e5
            throw r1
        L_0x01e5:
            throw r0
        L_0x01e6:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01ee
            throw r1
        L_0x01ee:
            throw r0
        L_0x01ef:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01f7
            throw r1
        L_0x01f7:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.DependenciesNotFoundException.BuildConfig$7d6744e3(java.lang.Object, android.os.Handler, long, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:116:0x045d, code lost:
        if (r12 >= 0) goto L_0x04db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x04d9, code lost:
        if (r12 >= 0) goto L_0x04db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0509, code lost:
        if (r12 > ((java.lang.Integer) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.text.TextUtils.lastIndexOf("", '0', 0, 0) + 43, 684 - (android.os.Process.myTid() >> 22), (char) (android.view.ViewConfiguration.getEdgeSlop() >> 16))).getMethod("NetworkConnectionException", (java.lang.Class[]) null).invoke(r2, (java.lang.Object[]) null)).intValue()) goto L_0x0516;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(42 - android.text.TextUtils.indexOf("", ""), (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 9598, (char) ((android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 44260))).getMethod("values", new java.lang.Class[]{java.lang.Boolean.TYPE}).invoke((java.lang.Object) null, new java.lang.Object[]{java.lang.Boolean.FALSE});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0553, code lost:
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0555, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x055d, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x055e, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0358, code lost:
        if (((java.util.Map) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(43 - (android.view.ViewConfiguration.getTouchSlop() >> 8), 846 - (android.view.ViewConfiguration.getPressedStateDuration() >> 16), (char) ((android.view.ViewConfiguration.getScrollDefaultDelay() >> 16) + 18748))).getField("put").get(r5)).isEmpty() != false) goto L_0x035a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x03bd  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x03c0 A[SYNTHETIC, Splitter:B:103:0x03c0] */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x05b8  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x05f1 A[SYNTHETIC, Splitter:B:168:0x05f1] */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x09df A[SYNTHETIC, Splitter:B:214:0x09df] */
    /* JADX WARNING: Removed duplicated region for block: B:283:0x0ccd  */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x0cd0  */
    /* JADX WARNING: Removed duplicated region for block: B:287:0x0cd6  */
    /* JADX WARNING: Removed duplicated region for block: B:307:0x0d9e  */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x0e71  */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x11a2 A[SYNTHETIC, Splitter:B:394:0x11a2] */
    /* JADX WARNING: Removed duplicated region for block: B:414:0x1277  */
    /* JADX WARNING: Removed duplicated region for block: B:415:0x127a  */
    /* JADX WARNING: Removed duplicated region for block: B:418:0x1282  */
    /* JADX WARNING: Removed duplicated region for block: B:432:0x13b4  */
    /* JADX WARNING: Removed duplicated region for block: B:452:0x1493  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x025b  */
    /* JADX WARNING: Removed duplicated region for block: B:654:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x03b2  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x03b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getCode$214bdd90(android.os.Handler r34, java.lang.Object r35, java.lang.String r36, java.lang.Object r37) throws android.content.pm.PackageManager.NameNotFoundException, java.net.SocketException {
        /*
            r1 = r34
            r2 = r37
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.String r4 = ""
            int r5 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x16bd }
            int r5 = 30 - r5
            int r6 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x16bd }
            int r6 = 726 - r6
            int r7 = android.os.Process.getGidForName(r4)     // Catch:{ all -> 0x16bd }
            int r7 = -1 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x16bd }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r7)     // Catch:{ all -> 0x16bd }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x16bd }
            java.lang.String r6 = "clear"
            r7 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r6, r7)     // Catch:{ all -> 0x16bd }
            r6 = r35
            java.lang.Object r5 = r5.invoke(r6, r7)     // Catch:{ all -> 0x16bd }
            r6 = 48
            r8 = 0
            int r9 = android.text.TextUtils.indexOf(r4, r6, r8)
            int r9 = r9 + 44
            float r10 = android.media.AudioTrack.getMinVolume()
            r11 = 0
            java.lang.String r12 = "remove"
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            int r10 = 846 - r10
            int r13 = android.view.ViewConfiguration.getLongPressTimeout()
            int r13 = r13 >> 16
            int r13 = r13 + 18748
            char r13 = (char) r13
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r13)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.reflect.Field r9 = r9.getField(r12)
            r9.setBoolean(r5, r8)
            int r9 = android.view.View.resolveSize(r8, r8)     // Catch:{ all -> 0x16b3 }
            int r9 = r9 + 62
            float r10 = android.util.TypedValue.complexToFloat(r8)     // Catch:{ all -> 0x16b3 }
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            int r10 = 11027 - r10
            long r12 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x16b3 }
            r14 = 0
            int r11 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r11 = 30575 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x16b3 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)     // Catch:{ all -> 0x16b3 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x16b3 }
            java.lang.String r10 = "init"
            java.lang.reflect.Method r9 = r9.getMethod(r10, r7)     // Catch:{ all -> 0x16b3 }
            java.lang.Object r9 = r9.invoke(r7, r7)     // Catch:{ all -> 0x16b3 }
            java.lang.Long r9 = (java.lang.Long) r9     // Catch:{ all -> 0x16b3 }
            long r9 = r9.longValue()     // Catch:{ all -> 0x16b3 }
            java.lang.String r11 = "devicedata.appinfos"
            valueOf(r1, r11, r9)
            int r9 = android.view.View.MeasureSpec.getSize(r8)     // Catch:{ all -> 0x16a9 }
            r10 = 42
            int r9 = 42 - r9
            int r11 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ all -> 0x16a9 }
            int r11 = 684 - r11
            int r12 = android.widget.ExpandableListView.getPackedPositionChild(r14)     // Catch:{ all -> 0x16a9 }
            r13 = 1
            int r12 = r12 + r13
            char r12 = (char) r12     // Catch:{ all -> 0x16a9 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r12)     // Catch:{ all -> 0x16a9 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x16a9 }
            java.lang.String r11 = "setBluetoothListener"
            java.lang.reflect.Method r9 = r9.getMethod(r11, r7)     // Catch:{ all -> 0x16a9 }
            java.lang.Object r9 = r9.invoke(r2, r7)     // Catch:{ all -> 0x16a9 }
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ all -> 0x16a9 }
            boolean r9 = r9.booleanValue()     // Catch:{ all -> 0x16a9 }
            java.lang.String r11 = "BuildConfig"
            r12 = 8
            if (r9 == 0) goto L_0x0224
            java.lang.String r9 = ","
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x021a }
            r14[r8] = r9     // Catch:{ all -> 0x021a }
            int r9 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x021a }
            int r9 = r9 + 62
            int r15 = android.graphics.Color.green(r8)     // Catch:{ all -> 0x021a }
            int r15 = 11027 - r15
            char r10 = android.text.AndroidCharacter.getMirror(r6)     // Catch:{ all -> 0x021a }
            int r10 = r10 + 30526
            char r10 = (char) r10     // Catch:{ all -> 0x021a }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r15, r10)     // Catch:{ all -> 0x021a }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x021a }
            java.lang.String r10 = "getCode"
            java.lang.Class[] r15 = new java.lang.Class[r13]     // Catch:{ all -> 0x021a }
            r15[r8] = r3     // Catch:{ all -> 0x021a }
            java.lang.reflect.Method r9 = r9.getMethod(r10, r15)     // Catch:{ all -> 0x021a }
            java.lang.Object r9 = r9.invoke(r7, r14)     // Catch:{ all -> 0x021a }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x021a }
            int r10 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r10 = r10 >> 16
            int r10 = 43 - r10
            float r14 = android.view.ViewConfiguration.getScrollFriction()
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            int r14 = r14 + 845
            int r15 = android.text.TextUtils.getOffsetAfter(r4, r8)
            int r15 = r15 + 18748
            char r15 = (char) r15
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r14, r15)
            java.lang.Class r10 = (java.lang.Class) r10
            java.lang.reflect.Field r10 = r10.getField(r11)
            r10.set(r5, r9)
            int r10 = android.text.TextUtils.indexOf(r4, r4, r8)
            int r10 = r10 + 43
            float r14 = android.media.AudioTrack.getMinVolume()
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            int r14 = 846 - r14
            int r15 = android.view.ViewConfiguration.getTouchSlop()
            int r15 = r15 >> r12
            int r15 = r15 + 18748
            char r15 = (char) r15
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r14, r15)
            java.lang.Class r10 = (java.lang.Class) r10
            java.lang.reflect.Field r10 = r10.getField(r11)
            java.lang.Object r10 = r10.get(r5)
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0210 }
            r14[r8] = r10     // Catch:{ all -> 0x0210 }
            int r10 = android.view.KeyEvent.normalizeMetaState(r8)     // Catch:{ all -> 0x0210 }
            r15 = 42
            int r10 = r10 + r15
            int r15 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0210 }
            int r15 = r15 >> 16
            int r15 = 9598 - r15
            r18 = 44260(0xace4, float:6.2021E-41)
            int r19 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ all -> 0x0210 }
            int r6 = r18 - r19
            char r6 = (char) r6     // Catch:{ all -> 0x0210 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r10, r15, r6)     // Catch:{ all -> 0x0210 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0210 }
            java.lang.String r10 = "values"
            java.lang.Class[] r15 = new java.lang.Class[r13]     // Catch:{ all -> 0x0210 }
            r15[r8] = r3     // Catch:{ all -> 0x0210 }
            java.lang.reflect.Method r6 = r6.getMethod(r10, r15)     // Catch:{ all -> 0x0210 }
            r6.invoke(r7, r14)     // Catch:{ all -> 0x0210 }
            int r6 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0206 }
            int r6 = r6 >> r12
            r10 = 42
            int r6 = 42 - r6
            int r10 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0206 }
            int r10 = r10 >> 16
            int r10 = 684 - r10
            int r14 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0206 }
            int r14 = r14 >> 16
            char r14 = (char) r14     // Catch:{ all -> 0x0206 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r10, r14)     // Catch:{ all -> 0x0206 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0206 }
            java.lang.String r10 = "NetworkConnectionException"
            java.lang.reflect.Method r6 = r6.getMethod(r10, r7)     // Catch:{ all -> 0x0206 }
            java.lang.Object r6 = r6.invoke(r2, r7)     // Catch:{ all -> 0x0206 }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ all -> 0x0206 }
            int r6 = r6.intValue()     // Catch:{ all -> 0x0206 }
            if (r6 <= 0) goto L_0x0198
            r6 = 1
            goto L_0x0199
        L_0x0198:
            r6 = 0
        L_0x0199:
            if (r6 == r13) goto L_0x019d
            goto L_0x0225
        L_0x019d:
            int r6 = android.os.Process.myTid()
            int r6 = r6 >> 22
            int r6 = 43 - r6
            int r10 = android.view.KeyEvent.getDeadChar(r8, r8)
            int r10 = r10 + 846
            int r14 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r14 = r14 >> 16
            int r14 = r14 + 18748
            char r14 = (char) r14
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r10, r14)
            java.lang.Class r6 = (java.lang.Class) r6
            java.lang.reflect.Field r6 = r6.getField(r11)
            java.lang.Object r6 = r6.get(r5)
            java.lang.Object[] r10 = new java.lang.Object[r13]     // Catch:{ all -> 0x01fc }
            r10[r8] = r6     // Catch:{ all -> 0x01fc }
            long r14 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x01fc }
            r16 = 0
            int r6 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r6 = r6 + 41
            int r14 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ all -> 0x01fc }
            int r14 = r14 + 9598
            r15 = 44260(0xace4, float:6.2021E-41)
            int r18 = android.view.View.resolveSize(r8, r8)     // Catch:{ all -> 0x01fc }
            int r15 = r18 + r15
            char r15 = (char) r15     // Catch:{ all -> 0x01fc }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r14, r15)     // Catch:{ all -> 0x01fc }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x01fc }
            java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x01fc }
            r14[r8] = r3     // Catch:{ all -> 0x01fc }
            java.lang.reflect.Method r6 = r6.getMethod(r11, r14)     // Catch:{ all -> 0x01fc }
            java.lang.Object r6 = r6.invoke(r7, r10)     // Catch:{ all -> 0x01fc }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x01fc }
            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x01fc }
            if (r6 == 0) goto L_0x0225
            r6 = 1
            goto L_0x0226
        L_0x01fc:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0205
            throw r2
        L_0x0205:
            throw r1
        L_0x0206:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x020f
            throw r2
        L_0x020f:
            throw r1
        L_0x0210:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0219
            throw r2
        L_0x0219:
            throw r1
        L_0x021a:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0223
            throw r2
        L_0x0223:
            throw r1
        L_0x0224:
            r9 = r4
        L_0x0225:
            r6 = 0
        L_0x0226:
            r10 = 0
            float r14 = android.util.TypedValue.complexToFraction(r8, r10, r10)     // Catch:{ all -> 0x169f }
            int r14 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            r10 = 42
            int r14 = 42 - r14
            int r10 = android.view.View.combineMeasuredStates(r8, r8)     // Catch:{ all -> 0x169f }
            int r10 = r10 + 684
            long r18 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)     // Catch:{ all -> 0x169f }
            r15 = 0
            int r20 = (r18 > r15 ? 1 : (r18 == r15 ? 0 : -1))
            int r15 = -1 - r20
            char r15 = (char) r15     // Catch:{ all -> 0x169f }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r14, r10, r15)     // Catch:{ all -> 0x169f }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x169f }
            java.lang.String r14 = "hasAppUsagePermission"
            java.lang.reflect.Method r10 = r10.getMethod(r14, r7)     // Catch:{ all -> 0x169f }
            java.lang.Object r10 = r10.invoke(r2, r7)     // Catch:{ all -> 0x169f }
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x169f }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x169f }
            r14 = 2
            if (r10 == 0) goto L_0x03b0
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L_0x031f
            java.lang.String r6 = ","
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x0315 }
            r9[r8] = r6     // Catch:{ all -> 0x0315 }
            int r6 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0315 }
            int r6 = r6 >> 16
            int r6 = 62 - r6
            int r10 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x0315 }
            int r10 = r10 + 11027
            int r15 = android.text.TextUtils.indexOf(r4, r4, r8)     // Catch:{ all -> 0x0315 }
            int r15 = 30574 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0315 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r10, r15)     // Catch:{ all -> 0x0315 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0315 }
            java.lang.String r10 = "getCode"
            java.lang.Class[] r15 = new java.lang.Class[r13]     // Catch:{ all -> 0x0315 }
            r15[r8] = r3     // Catch:{ all -> 0x0315 }
            java.lang.reflect.Method r6 = r6.getMethod(r10, r15)     // Catch:{ all -> 0x0315 }
            java.lang.Object r6 = r6.invoke(r7, r9)     // Catch:{ all -> 0x0315 }
            int r9 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x030b }
            int r9 = r9 >> 16
            r10 = 42
            int r9 = r9 + r10
            r10 = 0
            float r15 = android.util.TypedValue.complexToFraction(r8, r10, r10)     // Catch:{ all -> 0x030b }
            int r15 = (r15 > r10 ? 1 : (r15 == r10 ? 0 : -1))
            int r10 = 684 - r15
            int r15 = android.graphics.ImageFormat.getBitsPerPixel(r8)     // Catch:{ all -> 0x030b }
            int r15 = -1 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x030b }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r15)     // Catch:{ all -> 0x030b }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x030b }
            java.lang.String r10 = "NetworkConnectionException"
            java.lang.reflect.Method r9 = r9.getMethod(r10, r7)     // Catch:{ all -> 0x030b }
            java.lang.Object r9 = r9.invoke(r2, r7)     // Catch:{ all -> 0x030b }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ all -> 0x030b }
            int r9 = r9.intValue()     // Catch:{ all -> 0x030b }
            if (r9 <= 0) goto L_0x0309
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x02ff }
            r9[r8] = r6     // Catch:{ all -> 0x02ff }
            r15 = 0
            int r6 = android.widget.ExpandableListView.getPackedPositionChild(r15)     // Catch:{ all -> 0x02ff }
            int r6 = 41 - r6
            int r10 = android.text.TextUtils.getTrimmedLength(r4)     // Catch:{ all -> 0x02ff }
            int r10 = r10 + 9598
            r15 = 44260(0xace4, float:6.2021E-41)
            int r18 = android.text.TextUtils.indexOf(r4, r4, r8)     // Catch:{ all -> 0x02ff }
            int r15 = r15 - r18
            char r15 = (char) r15     // Catch:{ all -> 0x02ff }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r10, r15)     // Catch:{ all -> 0x02ff }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x02ff }
            java.lang.Class[] r10 = new java.lang.Class[r13]     // Catch:{ all -> 0x02ff }
            r10[r8] = r3     // Catch:{ all -> 0x02ff }
            java.lang.reflect.Method r6 = r6.getMethod(r11, r10)     // Catch:{ all -> 0x02ff }
            java.lang.Object r6 = r6.invoke(r7, r9)     // Catch:{ all -> 0x02ff }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x02ff }
            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x02ff }
            if (r6 == 0) goto L_0x02f9
            r6 = 1
            goto L_0x02fa
        L_0x02f9:
            r6 = 0
        L_0x02fa:
            if (r6 == r13) goto L_0x02fd
            goto L_0x0309
        L_0x02fd:
            r6 = 1
            goto L_0x031f
        L_0x02ff:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0308
            throw r2
        L_0x0308:
            throw r1
        L_0x0309:
            r6 = 0
            goto L_0x031f
        L_0x030b:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0314
            throw r2
        L_0x0314:
            throw r1
        L_0x0315:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x031e
            throw r2
        L_0x031e:
            throw r1
        L_0x031f:
            if (r6 == 0) goto L_0x035a
            int r9 = fromCode
            int r9 = r9 + 55
            int r10 = r9 % 128
            ClientDeviceConfigListenerNotFoundException = r10
            int r9 = r9 % r14
            int r9 = android.view.ViewConfiguration.getTouchSlop()
            int r9 = r9 >> r12
            int r9 = 43 - r9
            int r10 = android.view.ViewConfiguration.getPressedStateDuration()
            int r10 = r10 >> 16
            int r10 = 846 - r10
            int r15 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r15 = r15 >> 16
            int r15 = r15 + 18748
            char r15 = (char) r15
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r15)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.String r10 = "put"
            java.lang.reflect.Field r9 = r9.getField(r10)
            java.lang.Object r9 = r9.get(r5)
            java.util.Map r9 = (java.util.Map) r9
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L_0x03b0
        L_0x035a:
            long r9 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x03a6 }
            r15 = 0
            int r18 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            int r9 = r18 + 61
            r10 = 48
            int r15 = android.text.TextUtils.indexOf(r4, r10, r8, r8)     // Catch:{ all -> 0x03a6 }
            int r15 = r15 + 11028
            int r10 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ all -> 0x03a6 }
            int r10 = r10 + 30574
            char r10 = (char) r10     // Catch:{ all -> 0x03a6 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r15, r10)     // Catch:{ all -> 0x03a6 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x03a6 }
            java.lang.String r10 = "setUserPhoneNumber"
            java.lang.reflect.Method r9 = r9.getMethod(r10, r7)     // Catch:{ all -> 0x03a6 }
            java.lang.Object r9 = r9.invoke(r7, r7)     // Catch:{ all -> 0x03a6 }
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)
            int r10 = 43 - r10
            int r15 = android.view.View.MeasureSpec.getSize(r8)
            int r15 = r15 + 846
            int r12 = android.text.TextUtils.indexOf(r4, r4, r8, r8)
            int r12 = 18748 - r12
            char r12 = (char) r12
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r15, r12)
            java.lang.Class r10 = (java.lang.Class) r10
            java.lang.String r12 = "put"
            java.lang.reflect.Field r10 = r10.getField(r12)
            r10.set(r5, r9)
            goto L_0x03b0
        L_0x03a6:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x03af
            throw r2
        L_0x03af:
            throw r1
        L_0x03b0:
            if (r6 == 0) goto L_0x03b5
            r6 = 84
            goto L_0x03b7
        L_0x03b5:
            r6 = 14
        L_0x03b7:
            r9 = 84
            java.lang.String r10 = "CancelReason"
            if (r6 == r9) goto L_0x03c0
            r6 = r7
            goto L_0x05b6
        L_0x03c0:
            float r6 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x1695 }
            r9 = 0
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            r9 = 42
            int r6 = 42 - r6
            long r20 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x1695 }
            r15 = 0
            int r9 = (r20 > r15 ? 1 : (r20 == r15 ? 0 : -1))
            int r9 = 9599 - r9
            r12 = 44260(0xace4, float:6.2021E-41)
            int r15 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x1695 }
            int r12 = r12 - r15
            char r12 = (char) r12     // Catch:{ all -> 0x1695 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r12)     // Catch:{ all -> 0x1695 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x1695 }
            java.lang.reflect.Method r6 = r6.getMethod(r10, r7)     // Catch:{ all -> 0x1695 }
            java.lang.Object r6 = r6.invoke(r7, r7)     // Catch:{ all -> 0x1695 }
            if (r6 == 0) goto L_0x0573
            int r9 = fromCode
            int r9 = r9 + 71
            int r12 = r9 % 128
            ClientDeviceConfigListenerNotFoundException = r12
            int r9 = r9 % r14
            if (r9 != 0) goto L_0x03fb
            r9 = 0
            goto L_0x03fc
        L_0x03fb:
            r9 = 1
        L_0x03fc:
            if (r9 == r13) goto L_0x0475
            int r9 = android.text.TextUtils.getOffsetAfter(r4, r8)     // Catch:{ all -> 0x046b }
            int r9 = r9 + 62
            r12 = 48
            int r15 = android.text.TextUtils.lastIndexOf(r4, r12)     // Catch:{ all -> 0x046b }
            int r12 = 11026 - r15
            int r15 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x046b }
            r18 = 8
            int r15 = r15 >> 8
            int r15 = 30574 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x046b }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r12, r15)     // Catch:{ all -> 0x046b }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x046b }
            java.lang.String r12 = "init"
            java.lang.reflect.Method r9 = r9.getMethod(r12, r7)     // Catch:{ all -> 0x046b }
            java.lang.Object r9 = r9.invoke(r7, r7)     // Catch:{ all -> 0x046b }
            java.lang.Long r9 = (java.lang.Long) r9     // Catch:{ all -> 0x046b }
            long r20 = r9.longValue()     // Catch:{ all -> 0x046b }
            int r9 = android.view.View.getDefaultSize(r8, r8)     // Catch:{ all -> 0x0461 }
            int r9 = r9 + 32
            int r12 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0461 }
            int r12 = r12 >> 16
            int r12 = r12 + 1982
            int r15 = android.view.View.MeasureSpec.getSize(r8)     // Catch:{ all -> 0x0461 }
            int r15 = r15 + 27539
            char r15 = (char) r15     // Catch:{ all -> 0x0461 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r12, r15)     // Catch:{ all -> 0x0461 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0461 }
            java.lang.reflect.Method r9 = r9.getMethod(r10, r7)     // Catch:{ all -> 0x0461 }
            java.lang.Object r9 = r9.invoke(r6, r7)     // Catch:{ all -> 0x0461 }
            java.lang.Long r9 = (java.lang.Long) r9     // Catch:{ all -> 0x0461 }
            long r22 = r9.longValue()     // Catch:{ all -> 0x0461 }
            long r20 = r20 + r22
            r22 = 1000(0x3e8, double:4.94E-321)
            long r14 = r20 / r22
            int r12 = (int) r14
            if (r12 < 0) goto L_0x0516
            goto L_0x04db
        L_0x0461:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x046a
            throw r2
        L_0x046a:
            throw r1
        L_0x046b:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0474
            throw r2
        L_0x0474:
            throw r1
        L_0x0475:
            r12 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r4, r12, r8)     // Catch:{ all -> 0x0569 }
            int r12 = 61 - r14
            r14 = -16766189(0xffffffffff002b13, float:-1.7036484E38)
            int r15 = android.graphics.Color.rgb(r8, r8, r8)     // Catch:{ all -> 0x0569 }
            int r14 = r14 - r15
            float r15 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0569 }
            r19 = 0
            int r15 = (r15 > r19 ? 1 : (r15 == r19 ? 0 : -1))
            int r15 = 30575 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0569 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ all -> 0x0569 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0569 }
            java.lang.String r14 = "init"
            java.lang.reflect.Method r12 = r12.getMethod(r14, r7)     // Catch:{ all -> 0x0569 }
            java.lang.Object r12 = r12.invoke(r7, r7)     // Catch:{ all -> 0x0569 }
            java.lang.Long r12 = (java.lang.Long) r12     // Catch:{ all -> 0x0569 }
            long r14 = r12.longValue()     // Catch:{ all -> 0x0569 }
            int r12 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x055f }
            r18 = 8
            int r12 = r12 >> 8
            int r12 = r12 + 32
            int r9 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch:{ all -> 0x055f }
            int r9 = r9 + 1982
            r13 = 48
            int r7 = android.text.TextUtils.lastIndexOf(r4, r13, r8, r8)     // Catch:{ all -> 0x055f }
            int r7 = 27538 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x055f }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r12, r9, r7)     // Catch:{ all -> 0x055f }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x055f }
            r9 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r10, r9)     // Catch:{ all -> 0x055f }
            java.lang.Object r7 = r7.invoke(r6, r9)     // Catch:{ all -> 0x055f }
            java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x055f }
            long r12 = r7.longValue()     // Catch:{ all -> 0x055f }
            long r14 = r14 - r12
            r12 = 1000(0x3e8, double:4.94E-321)
            long r14 = r14 / r12
            int r12 = (int) r14
            if (r12 < 0) goto L_0x0516
        L_0x04db:
            r7 = 48
            int r9 = android.text.TextUtils.lastIndexOf(r4, r7, r8, r8)     // Catch:{ all -> 0x050c }
            int r9 = r9 + 43
            int r7 = android.os.Process.myTid()     // Catch:{ all -> 0x050c }
            int r7 = r7 >> 22
            int r7 = 684 - r7
            int r13 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x050c }
            int r13 = r13 >> 16
            char r13 = (char) r13     // Catch:{ all -> 0x050c }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r9, r7, r13)     // Catch:{ all -> 0x050c }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x050c }
            java.lang.String r9 = "NetworkConnectionException"
            r13 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r9, r13)     // Catch:{ all -> 0x050c }
            java.lang.Object r7 = r7.invoke(r2, r13)     // Catch:{ all -> 0x050c }
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch:{ all -> 0x050c }
            int r7 = r7.intValue()     // Catch:{ all -> 0x050c }
            if (r12 <= r7) goto L_0x05b6
            goto L_0x0516
        L_0x050c:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0515
            throw r2
        L_0x0515:
            throw r1
        L_0x0516:
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0555 }
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0555 }
            r7[r8] = r6     // Catch:{ all -> 0x0555 }
            int r6 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x0555 }
            r9 = 42
            int r6 = 42 - r6
            float r9 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0555 }
            r12 = 0
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            int r9 = r9 + 9598
            r12 = 44260(0xace4, float:6.2021E-41)
            long r13 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)     // Catch:{ all -> 0x0555 }
            r15 = 0
            int r22 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            int r12 = r22 + r12
            char r12 = (char) r12     // Catch:{ all -> 0x0555 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r12)     // Catch:{ all -> 0x0555 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0555 }
            java.lang.String r9 = "values"
            r12 = 1
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0555 }
            java.lang.Class r12 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0555 }
            r13[r8] = r12     // Catch:{ all -> 0x0555 }
            java.lang.reflect.Method r6 = r6.getMethod(r9, r13)     // Catch:{ all -> 0x0555 }
            r9 = 0
            r6.invoke(r9, r7)     // Catch:{ all -> 0x0555 }
            r6 = 0
            goto L_0x05b6
        L_0x0555:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x055e
            throw r2
        L_0x055e:
            throw r1
        L_0x055f:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0568
            throw r2
        L_0x0568:
            throw r1
        L_0x0569:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0572
            throw r2
        L_0x0572:
            throw r1
        L_0x0573:
            r7 = 1
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ all -> 0x168b }
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x168b }
            r9[r8] = r7     // Catch:{ all -> 0x168b }
            int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x168b }
            int r7 = r7 >> 24
            r12 = 42
            int r7 = r7 + r12
            int r12 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x168b }
            int r12 = r12 + 9598
            r13 = 44260(0xace4, float:6.2021E-41)
            r14 = 0
            float r15 = android.util.TypedValue.complexToFraction(r8, r14, r14)     // Catch:{ all -> 0x168b }
            int r15 = (r15 > r14 ? 1 : (r15 == r14 ? 0 : -1))
            int r13 = r13 - r15
            char r13 = (char) r13     // Catch:{ all -> 0x168b }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r12, r13)     // Catch:{ all -> 0x168b }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x168b }
            java.lang.String r12 = "values"
            r13 = 1
            java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x168b }
            java.lang.Class r13 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x168b }
            r14[r8] = r13     // Catch:{ all -> 0x168b }
            java.lang.reflect.Method r7 = r7.getMethod(r12, r14)     // Catch:{ all -> 0x168b }
            r12 = 0
            r7.invoke(r12, r9)     // Catch:{ all -> 0x168b }
            int r7 = ClientDeviceConfigListenerNotFoundException
            int r7 = r7 + 7
            int r9 = r7 % 128
            fromCode = r9
            r9 = 2
            int r7 = r7 % r9
        L_0x05b6:
            if (r6 == 0) goto L_0x05f1
            int r7 = ClientDeviceConfigListenerNotFoundException
            int r7 = r7 + 9
            int r12 = r7 % 128
            fromCode = r12
            r9 = 2
            int r7 = r7 % r9
            int r7 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r7 = r7 >> 16
            int r7 = r7 + 43
            int r12 = android.view.View.MeasureSpec.getSize(r8)
            int r12 = 846 - r12
            float r13 = android.util.TypedValue.complexToFloat(r8)
            java.lang.String r14 = "getCustomFields"
            r15 = 0
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            int r13 = r13 + 18748
            char r13 = (char) r13
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r12, r13)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r7 = r7.getField(r14)
            r7.set(r5, r6)
            r27 = r3
            r1 = r4
            r24 = r10
            r4 = r11
            goto L_0x09ae
        L_0x05f1:
            int r6 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x1681 }
            int r6 = r6 >> 16
            r7 = 42
            int r6 = 42 - r6
            int r7 = android.os.Process.myTid()     // Catch:{ all -> 0x1681 }
            int r7 = r7 >> 22
            int r7 = r7 + 684
            int r12 = android.view.View.resolveSize(r8, r8)     // Catch:{ all -> 0x1681 }
            char r12 = (char) r12     // Catch:{ all -> 0x1681 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r7, r12)     // Catch:{ all -> 0x1681 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x1681 }
            java.lang.String r7 = "GeorequestXMLOmittedException"
            r12 = 0
            java.lang.reflect.Method r6 = r6.getMethod(r7, r12)     // Catch:{ all -> 0x1681 }
            java.lang.Object r6 = r6.invoke(r2, r12)     // Catch:{ all -> 0x1681 }
            int r7 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x1677 }
            r12 = 42
            int r7 = 42 - r7
            int r12 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ all -> 0x1677 }
            int r12 = 684 - r12
            int r13 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch:{ all -> 0x1677 }
            char r13 = (char) r13     // Catch:{ all -> 0x1677 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r12, r13)     // Catch:{ all -> 0x1677 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x1677 }
            java.lang.String r12 = "IGeoComplyClient$LocationServiceType"
            r13 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r12, r13)     // Catch:{ all -> 0x1677 }
            java.lang.Object r7 = r7.invoke(r2, r13)     // Catch:{ all -> 0x1677 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x1677 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x1677 }
            int r12 = android.graphics.drawable.Drawable.resolveOpacity(r8, r8)     // Catch:{ all -> 0x166d }
            r13 = 42
            int r12 = r12 + r13
            int r13 = android.view.View.combineMeasuredStates(r8, r8)     // Catch:{ all -> 0x166d }
            int r13 = 684 - r13
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x166d }
            r22 = -1
            int r19 = (r14 > r22 ? 1 : (r14 == r22 ? 0 : -1))
            r14 = 1
            int r15 = 1 - r19
            char r14 = (char) r15     // Catch:{ all -> 0x166d }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r14)     // Catch:{ all -> 0x166d }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x166d }
            java.lang.String r13 = "IncompatibleTargetSDKVersionException"
            r14 = 0
            java.lang.reflect.Method r12 = r12.getMethod(r13, r14)     // Catch:{ all -> 0x166d }
            java.lang.Object r12 = r12.invoke(r2, r14)     // Catch:{ all -> 0x166d }
            r13 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r4, r13)     // Catch:{ all -> 0x1663 }
            int r13 = 41 - r14
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x1663 }
            r22 = -1
            int r9 = (r14 > r22 ? 1 : (r14 == r22 ? 0 : -1))
            int r9 = 685 - r9
            int r14 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x1663 }
            r15 = 8
            int r14 = r14 >> r15
            char r14 = (char) r14     // Catch:{ all -> 0x1663 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r13, r9, r14)     // Catch:{ all -> 0x1663 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x1663 }
            java.lang.String r13 = "InvalidLicenseFormatException"
            r14 = 0
            java.lang.reflect.Method r9 = r9.getMethod(r13, r14)     // Catch:{ all -> 0x1663 }
            java.lang.Object r9 = r9.invoke(r2, r14)     // Catch:{ all -> 0x1663 }
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ all -> 0x1663 }
            boolean r9 = r9.booleanValue()     // Catch:{ all -> 0x1663 }
            int r13 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x1659 }
            int r13 = r13 >> 16
            r14 = 42
            int r13 = r13 + r14
            int r14 = android.view.View.resolveSizeAndState(r8, r8, r8)     // Catch:{ all -> 0x1659 }
            int r14 = r14 + 684
            int r15 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x1659 }
            int r15 = r15 >> 16
            char r15 = (char) r15     // Catch:{ all -> 0x1659 }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)     // Catch:{ all -> 0x1659 }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x1659 }
            java.lang.String r14 = "IpError"
            r15 = 0
            java.lang.reflect.Method r13 = r13.getMethod(r14, r15)     // Catch:{ all -> 0x1659 }
            java.lang.Object r13 = r13.invoke(r2, r15)     // Catch:{ all -> 0x1659 }
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch:{ all -> 0x1659 }
            boolean r13 = r13.booleanValue()     // Catch:{ all -> 0x1659 }
            int r14 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x164f }
            int r14 = r14 >> 16
            r15 = 42
            int r14 = 42 - r14
            float r15 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x164f }
            r22 = 0
            int r15 = (r15 > r22 ? 1 : (r15 == r22 ? 0 : -1))
            int r15 = r15 + 683
            int r22 = android.graphics.ImageFormat.getBitsPerPixel(r8)     // Catch:{ all -> 0x164f }
            r20 = 1
            int r8 = r22 + 1
            char r8 = (char) r8     // Catch:{ all -> 0x164f }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r14, r15, r8)     // Catch:{ all -> 0x164f }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x164f }
            java.lang.String r14 = "setUsed"
            r15 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r14, r15)     // Catch:{ all -> 0x164f }
            java.lang.Object r8 = r8.invoke(r2, r15)     // Catch:{ all -> 0x164f }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x164f }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x164f }
            r14 = 48
            int r15 = android.text.TextUtils.indexOf(r4, r14)     // Catch:{ all -> 0x1645 }
            int r15 = r15 + 43
            int r14 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x1645 }
            int r14 = r14 >> 16
            int r14 = 684 - r14
            int r22 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x1645 }
            r24 = r10
            int r10 = r22 >> 24
            char r10 = (char) r10     // Catch:{ all -> 0x1645 }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r15, r14, r10)     // Catch:{ all -> 0x1645 }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x1645 }
            java.lang.String r14 = "success"
            r15 = 0
            java.lang.reflect.Method r10 = r10.getMethod(r14, r15)     // Catch:{ all -> 0x1645 }
            java.lang.Object r10 = r10.invoke(r2, r15)     // Catch:{ all -> 0x1645 }
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x1645 }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x1645 }
            float r14 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x163b }
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            r15 = 42
            int r14 = 42 - r14
            r15 = 0
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r15)     // Catch:{ all -> 0x163b }
            int r1 = 684 - r1
            r17 = 0
            long r25 = android.widget.ExpandableListView.getPackedPositionForGroup(r17)     // Catch:{ all -> 0x163b }
            r22 = r5
            int r5 = (r25 > r15 ? 1 : (r25 == r15 ? 0 : -1))
            char r5 = (char) r5     // Catch:{ all -> 0x163b }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r14, r1, r5)     // Catch:{ all -> 0x163b }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x163b }
            java.lang.String r5 = "WorkInfo$State"
            r14 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r5, r14)     // Catch:{ all -> 0x163b }
            java.lang.Object r1 = r1.invoke(r2, r14)     // Catch:{ all -> 0x163b }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x163b }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x163b }
            int r5 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x1631 }
            int r5 = r5 >> 16
            r14 = 42
            int r5 = r5 + r14
            r14 = 0
            int r15 = android.graphics.ImageFormat.getBitsPerPixel(r14)     // Catch:{ all -> 0x1631 }
            int r15 = 683 - r15
            r25 = r11
            int r11 = android.graphics.Color.argb(r14, r14, r14, r14)     // Catch:{ all -> 0x1631 }
            char r11 = (char) r11     // Catch:{ all -> 0x1631 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r15, r11)     // Catch:{ all -> 0x1631 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x1631 }
            java.lang.String r11 = "isFinished"
            r14 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r11, r14)     // Catch:{ all -> 0x1631 }
            java.lang.Object r5 = r5.invoke(r2, r14)     // Catch:{ all -> 0x1631 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x1631 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x1631 }
            r11 = 48
            r14 = 0
            int r15 = android.text.TextUtils.indexOf(r4, r11, r14)     // Catch:{ all -> 0x1627 }
            int r15 = r15 + 43
            int r11 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x1627 }
            int r11 = r11 >> 16
            int r11 = r11 + 684
            float r14 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x1627 }
            r26 = 0
            int r14 = (r14 > r26 ? 1 : (r14 == r26 ? 0 : -1))
            r20 = 1
            int r14 = 1 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x1627 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r15, r11, r14)     // Catch:{ all -> 0x1627 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x1627 }
            java.lang.String r14 = "WorkInfo"
            r15 = 0
            java.lang.reflect.Method r11 = r11.getMethod(r14, r15)     // Catch:{ all -> 0x1627 }
            java.lang.Object r11 = r11.invoke(r2, r15)     // Catch:{ all -> 0x1627 }
            int r14 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x161d }
            int r14 = r14 >> 16
            r15 = 42
            int r14 = 42 - r14
            r26 = r4
            r15 = 0
            int r4 = android.graphics.drawable.Drawable.resolveOpacity(r15, r15)     // Catch:{ all -> 0x161d }
            int r4 = r4 + 684
            r27 = r3
            int r3 = android.view.KeyEvent.normalizeMetaState(r15)     // Catch:{ all -> 0x161d }
            char r3 = (char) r3     // Catch:{ all -> 0x161d }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r14, r4, r3)     // Catch:{ all -> 0x161d }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x161d }
            java.lang.String r4 = "equals"
            r14 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r4, r14)     // Catch:{ all -> 0x161d }
            java.lang.Object r3 = r3.invoke(r2, r14)     // Catch:{ all -> 0x161d }
            r4 = 0
            long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)     // Catch:{ all -> 0x1613 }
            r16 = 0
            int r23 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r14 = r23 + 43
            r15 = 0
            float r23 = android.util.TypedValue.complexToFraction(r4, r15, r15)     // Catch:{ all -> 0x1613 }
            r28 = r6
            int r6 = (r23 > r15 ? 1 : (r23 == r15 ? 0 : -1))
            int r6 = 684 - r6
            int r15 = android.view.View.resolveSizeAndState(r4, r4, r4)     // Catch:{ all -> 0x1613 }
            char r4 = (char) r15     // Catch:{ all -> 0x1613 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r14, r6, r4)     // Catch:{ all -> 0x1613 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x1613 }
            java.lang.String r6 = "failure"
            r14 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r6, r14)     // Catch:{ all -> 0x1613 }
            java.lang.Object r4 = r4.invoke(r2, r14)     // Catch:{ all -> 0x1613 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x1613 }
            int r4 = r4.intValue()     // Catch:{ all -> 0x1613 }
            r6 = 13
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch:{ all -> 0x1609 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x1609 }
            r14 = 12
            r6[r14] = r4     // Catch:{ all -> 0x1609 }
            r4 = 11
            r6[r4] = r3     // Catch:{ all -> 0x1609 }
            r3 = 10
            r6[r3] = r11     // Catch:{ all -> 0x1609 }
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r5)     // Catch:{ all -> 0x1609 }
            r4 = 9
            r6[r4] = r3     // Catch:{ all -> 0x1609 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x1609 }
            r3 = 8
            r6[r3] = r1     // Catch:{ all -> 0x1609 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r10)     // Catch:{ all -> 0x1609 }
            r3 = 7
            r6[r3] = r1     // Catch:{ all -> 0x1609 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r8)     // Catch:{ all -> 0x1609 }
            r3 = 6
            r6[r3] = r1     // Catch:{ all -> 0x1609 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r13)     // Catch:{ all -> 0x1609 }
            r3 = 5
            r6[r3] = r1     // Catch:{ all -> 0x1609 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)     // Catch:{ all -> 0x1609 }
            r3 = 4
            r6[r3] = r1     // Catch:{ all -> 0x1609 }
            r1 = 3
            r6[r1] = r12     // Catch:{ all -> 0x1609 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)     // Catch:{ all -> 0x1609 }
            r3 = 2
            r6[r3] = r1     // Catch:{ all -> 0x1609 }
            r1 = 1
            r6[r1] = r28     // Catch:{ all -> 0x1609 }
            r1 = 0
            r6[r1] = r36     // Catch:{ all -> 0x1609 }
            int r3 = android.graphics.ImageFormat.getBitsPerPixel(r1)     // Catch:{ all -> 0x1609 }
            int r3 = r3 + 33
            int r4 = android.view.View.resolveSizeAndState(r1, r1, r1)     // Catch:{ all -> 0x1609 }
            int r4 = 1982 - r4
            int r5 = android.graphics.Color.green(r1)     // Catch:{ all -> 0x1609 }
            int r1 = 27539 - r5
            char r1 = (char) r1     // Catch:{ all -> 0x1609 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r3, r4, r1)     // Catch:{ all -> 0x1609 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x1609 }
            r3 = 13
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x1609 }
            r4 = 0
            r3[r4] = r27     // Catch:{ all -> 0x1609 }
            r4 = 1
            r3[r4] = r27     // Catch:{ all -> 0x1609 }
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x1609 }
            r5 = 2
            r3[r5] = r4     // Catch:{ all -> 0x1609 }
            r5 = 3
            r3[r5] = r27     // Catch:{ all -> 0x1609 }
            r5 = 4
            r3[r5] = r4     // Catch:{ all -> 0x1609 }
            r5 = 5
            r3[r5] = r4     // Catch:{ all -> 0x1609 }
            r5 = 6
            r3[r5] = r4     // Catch:{ all -> 0x1609 }
            r5 = 7
            r3[r5] = r4     // Catch:{ all -> 0x1609 }
            r5 = 8
            r3[r5] = r4     // Catch:{ all -> 0x1609 }
            r5 = 9
            r3[r5] = r4     // Catch:{ all -> 0x1609 }
            r4 = 10
            java.lang.Class<java.util.List> r5 = java.util.List.class
            r3[r4] = r5     // Catch:{ all -> 0x1609 }
            r4 = 11
            r3[r4] = r27     // Catch:{ all -> 0x1609 }
            r4 = 12
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ all -> 0x1609 }
            r3[r4] = r5     // Catch:{ all -> 0x1609 }
            r4 = r25
            java.lang.reflect.Method r1 = r1.getMethod(r4, r3)     // Catch:{ all -> 0x1609 }
            r3 = 0
            java.lang.Object r1 = r1.invoke(r3, r6)     // Catch:{ all -> 0x1609 }
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r3 = r3 >> 16
            int r3 = 43 - r3
            int r5 = android.view.KeyEvent.getMaxKeyCode()
            int r5 = r5 >> 16
            int r5 = 846 - r5
            r6 = 0
            int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r6)
            int r6 = 18748 - r8
            char r6 = (char) r6
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r5, r6)
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.String r5 = "getCustomFields"
            java.lang.reflect.Field r3 = r3.getField(r5)
            r5 = r22
            r3.set(r5, r1)
            r1 = 0
            float r3 = android.util.TypedValue.complexToFloat(r1)     // Catch:{ all -> 0x15ff }
            r1 = 0
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r1 = 42
            int r3 = r3 + r1
            r1 = r26
            r6 = 48
            int r7 = android.text.TextUtils.indexOf(r1, r6)     // Catch:{ all -> 0x15ff }
            int r7 = r7 + 685
            int r6 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x15ff }
            byte r6 = (byte) r6     // Catch:{ all -> 0x15ff }
            r8 = 1
            int r6 = r6 + r8
            char r6 = (char) r6     // Catch:{ all -> 0x15ff }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r6)     // Catch:{ all -> 0x15ff }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x15ff }
            java.lang.String r6 = "NetworkConnectionException"
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x15ff }
            java.lang.Object r3 = r3.invoke(r2, r7)     // Catch:{ all -> 0x15ff }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x15ff }
            int r3 = r3.intValue()     // Catch:{ all -> 0x15ff }
            if (r3 <= 0) goto L_0x09ae
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r3 = r3 >> 16
            int r3 = 43 - r3
            r6 = 48
            int r7 = android.text.TextUtils.lastIndexOf(r1, r6)
            int r7 = r7 + 847
            r6 = 0
            float r8 = android.graphics.PointF.length(r6, r6)
            java.lang.String r10 = "getCustomFields"
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            int r8 = r8 + 18748
            char r6 = (char) r8
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r6)
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.reflect.Field r3 = r3.getField(r10)
            java.lang.Object r3 = r3.get(r5)
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x09a4 }
            r6 = 0
            r7[r6] = r3     // Catch:{ all -> 0x09a4 }
            int r3 = android.graphics.ImageFormat.getBitsPerPixel(r6)     // Catch:{ all -> 0x09a4 }
            int r3 = 41 - r3
            int r8 = android.view.View.MeasureSpec.getSize(r6)     // Catch:{ all -> 0x09a4 }
            int r8 = r8 + 9598
            r6 = 44260(0xace4, float:6.2021E-41)
            int r10 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x09a4 }
            int r10 = r10 >> 16
            int r10 = r10 + r6
            char r6 = (char) r10     // Catch:{ all -> 0x09a4 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r8, r6)     // Catch:{ all -> 0x09a4 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x09a4 }
            java.lang.String r6 = "getCode"
            r8 = 1
            java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x09a4 }
            int r8 = android.view.KeyEvent.keyCodeFromString(r1)     // Catch:{ all -> 0x09a4 }
            int r8 = r8 + 32
            r11 = 0
            int r12 = android.text.TextUtils.getCapsMode(r1, r11, r11)     // Catch:{ all -> 0x09a4 }
            int r11 = 1982 - r12
            long r12 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x09a4 }
            r14 = 0
            int r9 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r9 = r9 + 27538
            char r9 = (char) r9     // Catch:{ all -> 0x09a4 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r11, r9)     // Catch:{ all -> 0x09a4 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x09a4 }
            r9 = 0
            r10[r9] = r8     // Catch:{ all -> 0x09a4 }
            java.lang.reflect.Method r3 = r3.getMethod(r6, r10)     // Catch:{ all -> 0x09a4 }
            r6 = 0
            r3.invoke(r6, r7)     // Catch:{ all -> 0x09a4 }
            goto L_0x09ae
        L_0x09a4:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x09ad
            throw r2
        L_0x09ad:
            throw r1
        L_0x09ae:
            int r3 = android.os.Process.myTid()     // Catch:{ all -> 0x15f5 }
            int r3 = r3 >> 22
            r6 = 42
            int r10 = 42 - r3
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x15f5 }
            byte r3 = (byte) r3     // Catch:{ all -> 0x15f5 }
            int r3 = 683 - r3
            int r6 = android.os.Process.myPid()     // Catch:{ all -> 0x15f5 }
            int r6 = r6 >> 22
            char r6 = (char) r6     // Catch:{ all -> 0x15f5 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r10, r3, r6)     // Catch:{ all -> 0x15f5 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x15f5 }
            java.lang.String r6 = "startUpdating"
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x15f5 }
            java.lang.Object r3 = r3.invoke(r2, r7)     // Catch:{ all -> 0x15f5 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x15f5 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x15f5 }
            if (r3 == 0) goto L_0x0c5b
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0c51 }
            int r3 = r3 >> 16
            r6 = 42
            int r3 = r3 + r6
            int r6 = android.text.TextUtils.getTrimmedLength(r1)     // Catch:{ all -> 0x0c51 }
            int r6 = 684 - r6
            r7 = 48
            int r8 = android.text.TextUtils.indexOf(r1, r7)     // Catch:{ all -> 0x0c51 }
            r7 = 1
            int r8 = r8 + r7
            char r7 = (char) r8     // Catch:{ all -> 0x0c51 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r6, r7)     // Catch:{ all -> 0x0c51 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0c51 }
            java.lang.String r6 = "WarmingUpLocationProvidersService"
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x0c51 }
            java.lang.Object r3 = r3.invoke(r2, r7)     // Catch:{ all -> 0x0c51 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0c51 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0c51 }
            if (r3 != 0) goto L_0x0a13
            r3 = 71
            goto L_0x0a15
        L_0x0a13:
            r3 = 19
        L_0x0a15:
            r6 = 71
            if (r3 == r6) goto L_0x0a1b
            goto L_0x0c5b
        L_0x0a1b:
            float r3 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0c47 }
            r6 = 0
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            int r3 = r3 + 63
            r6 = 0
            int r8 = android.widget.ExpandableListView.getPackedPositionType(r6)     // Catch:{ all -> 0x0c47 }
            int r8 = r8 + 10065
            r6 = 0
            int r7 = android.text.TextUtils.getOffsetAfter(r1, r6)     // Catch:{ all -> 0x0c47 }
            int r6 = 14514 - r7
            char r6 = (char) r6     // Catch:{ all -> 0x0c47 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r8, r6)     // Catch:{ all -> 0x0c47 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0c47 }
            r6 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r4, r6)     // Catch:{ all -> 0x0c47 }
            java.lang.Object r3 = r3.invoke(r6, r6)     // Catch:{ all -> 0x0c47 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0c47 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0c47 }
            if (r3 != 0) goto L_0x0c00
            r3 = 0
            float r6 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x0bf6 }
            r3 = 0
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            int r6 = r6 + 62
            int r3 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0bf6 }
            int r3 = r3 >> 16
            int r3 = r3 + 11027
            int r7 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0bf6 }
            int r7 = r7 >> 16
            int r7 = r7 + 30574
            char r7 = (char) r7     // Catch:{ all -> 0x0bf6 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r6, r3, r7)     // Catch:{ all -> 0x0bf6 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0bf6 }
            java.lang.String r6 = "init"
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x0bf6 }
            java.lang.Object r3 = r3.invoke(r7, r7)     // Catch:{ all -> 0x0bf6 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0bf6 }
            long r6 = r3.longValue()     // Catch:{ all -> 0x0bf6 }
            java.lang.String r3 = "devicedata.netstats"
            r8 = r34
            valueOf(r8, r3, r6)
            int r3 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0bec }
            int r3 = r3 >> 16
            int r3 = r3 + 49
            r6 = 0
            int r9 = android.widget.ExpandableListView.getPackedPositionGroup(r6)     // Catch:{ all -> 0x0bec }
            int r9 = r9 + 11089
            int r6 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0bec }
            int r6 = r6 >> 16
            char r6 = (char) r6     // Catch:{ all -> 0x0bec }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r9, r6)     // Catch:{ all -> 0x0bec }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0bec }
            r6 = r24
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x0bec }
            java.lang.Object r3 = r3.invoke(r7, r7)     // Catch:{ all -> 0x0bec }
            r7 = 2
            java.lang.String[] r10 = new java.lang.String[r7]
            int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r7 = r7 >> 24
            int r7 = r7 + -45
            short r7 = (short) r7
            r11 = 0
            int r12 = android.graphics.Color.blue(r11)
            int r29 = r12 + -70
            r12 = -477919122(0xffffffffe383886e, float:-4.8527085E21)
            int r13 = android.view.ViewConfiguration.getScrollBarSize()
            r14 = 8
            int r13 = r13 >> r14
            int r30 = r12 - r13
            r12 = 789846868(0x2f141b54, float:1.347023E-10)
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r11, r11)
            int r31 = r13 + r12
            float r11 = android.view.ViewConfiguration.getScrollFriction()
            r12 = 0
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            int r11 = 39 - r11
            byte r11 = (byte) r11
            r12 = 1
            java.lang.Object[] r13 = new java.lang.Object[r12]
            r28 = r7
            r32 = r11
            r33 = r13
            BuildConfig(r28, r29, r30, r31, r32, r33)
            r7 = 0
            r11 = r13[r7]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r11 = r11.intern()
            r10[r7] = r11
            long r11 = android.view.ViewConfiguration.getZoomControlsTimeout()
            r13 = 0
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r15 = r15 + -66
            short r11 = (short) r15
            r12 = 48
            int r13 = android.text.TextUtils.lastIndexOf(r1, r12, r7)
            int r29 = r13 + -69
            r7 = -477919122(0xffffffffe383886e, float:-4.8527085E21)
            int r13 = android.text.TextUtils.indexOf(r1, r1)
            int r30 = r13 + r7
            r7 = 789846870(0x2f141b56, float:1.3470233E-10)
            int r13 = android.text.TextUtils.indexOf(r1, r12)
            int r31 = r13 + r7
            int r7 = android.text.TextUtils.lastIndexOf(r1, r12)
            int r7 = -r7
            byte r7 = (byte) r7
            r12 = 1
            java.lang.Object[] r13 = new java.lang.Object[r12]
            r28 = r11
            r32 = r7
            r33 = r13
            BuildConfig(r28, r29, r30, r31, r32, r33)
            r7 = 0
            r11 = r13[r7]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r11 = r11.intern()
            r10[r12] = r11
            java.util.List r10 = java.util.Arrays.asList(r10)
            r9 = 2
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x0be2 }
            r11[r12] = r10     // Catch:{ all -> 0x0be2 }
            r11[r7] = r3     // Catch:{ all -> 0x0be2 }
            long r12 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)     // Catch:{ all -> 0x0be2 }
            r14 = 0
            int r3 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r3 = 35 - r3
            r10 = 48
            int r12 = android.text.TextUtils.lastIndexOf(r1, r10, r7, r7)     // Catch:{ all -> 0x0be2 }
            int r7 = 10476 - r12
            int r10 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0be2 }
            int r10 = r10 >> 16
            char r10 = (char) r10     // Catch:{ all -> 0x0be2 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r10)     // Catch:{ all -> 0x0be2 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0be2 }
            r7 = 2
            java.lang.Class[] r10 = new java.lang.Class[r7]     // Catch:{ all -> 0x0be2 }
            java.lang.Class<android.content.Context> r7 = android.content.Context.class
            r12 = 0
            r10[r12] = r7     // Catch:{ all -> 0x0be2 }
            java.lang.Class<java.util.List> r7 = java.util.List.class
            r12 = 1
            r10[r12] = r7     // Catch:{ all -> 0x0be2 }
            java.lang.reflect.Method r3 = r3.getMethod(r4, r10)     // Catch:{ all -> 0x0be2 }
            r7 = 0
            java.lang.Object r3 = r3.invoke(r7, r11)     // Catch:{ all -> 0x0be2 }
            int r7 = android.view.ViewConfiguration.getWindowTouchSlop()
            r10 = 8
            int r7 = r7 >> r10
            int r7 = r7 + 43
            r10 = 0
            int r11 = android.view.View.resolveSizeAndState(r10, r10, r10)
            int r11 = r11 + 846
            long r12 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            java.lang.String r10 = "get"
            r14 = 0
            int r9 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r9 = r9 + 18747
            char r9 = (char) r9
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r11, r9)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r7 = r7.getField(r10)
            r7.set(r5, r3)
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0bd8 }
            int r3 = r3 >> 16
            int r3 = 62 - r3
            r7 = 0
            float r9 = android.graphics.PointF.length(r7, r7)     // Catch:{ all -> 0x0bd8 }
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            int r9 = r9 + 11027
            r7 = 0
            int r10 = android.graphics.Color.green(r7)     // Catch:{ all -> 0x0bd8 }
            int r10 = r10 + 30574
            char r7 = (char) r10     // Catch:{ all -> 0x0bd8 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r9, r7)     // Catch:{ all -> 0x0bd8 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0bd8 }
            java.lang.String r7 = "init"
            r9 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r9)     // Catch:{ all -> 0x0bd8 }
            java.lang.Object r3 = r3.invoke(r9, r9)     // Catch:{ all -> 0x0bd8 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0bd8 }
            long r9 = r3.longValue()     // Catch:{ all -> 0x0bd8 }
            java.lang.String r3 = "devicedata.netstats.end"
            valueOf(r8, r3, r9)
            goto L_0x0c5f
        L_0x0bd8:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0be1
            throw r2
        L_0x0be1:
            throw r1
        L_0x0be2:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0beb
            throw r2
        L_0x0beb:
            throw r1
        L_0x0bec:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0bf5
            throw r2
        L_0x0bf5:
            throw r1
        L_0x0bf6:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0bff
            throw r2
        L_0x0bff:
            throw r1
        L_0x0c00:
            r8 = r34
            r6 = r24
            java.lang.String r3 = "Could not get net statistics in Android 10 and above"
            r7 = 1
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ all -> 0x0c3d }
            r7 = 0
            r9[r7] = r3     // Catch:{ all -> 0x0c3d }
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0c3d }
            int r3 = r3 >> 16
            int r3 = 41 - r3
            int r7 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0c3d }
            int r7 = r7 >> 16
            int r7 = 10024 - r7
            int r10 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0c3d }
            r11 = 8
            int r10 = r10 >> r11
            int r10 = r10 + 12278
            char r10 = (char) r10     // Catch:{ all -> 0x0c3d }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r10)     // Catch:{ all -> 0x0c3d }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0c3d }
            java.lang.String r7 = "values"
            r10 = 1
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0c3d }
            r10 = 0
            r11[r10] = r27     // Catch:{ all -> 0x0c3d }
            java.lang.reflect.Method r3 = r3.getMethod(r7, r11)     // Catch:{ all -> 0x0c3d }
            r7 = 0
            r3.invoke(r7, r9)     // Catch:{ all -> 0x0c3d }
            goto L_0x0c5f
        L_0x0c3d:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0c46
            throw r2
        L_0x0c46:
            throw r1
        L_0x0c47:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0c50
            throw r2
        L_0x0c50:
            throw r1
        L_0x0c51:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0c5a
            throw r2
        L_0x0c5a:
            throw r1
        L_0x0c5b:
            r8 = r34
            r6 = r24
        L_0x0c5f:
            r3 = 0
            int r7 = android.os.Process.getThreadPriority(r3)     // Catch:{ all -> 0x15eb }
            int r7 = r7 + 20
            int r3 = r7 >> 6
            int r3 = 62 - r3
            long r9 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x15eb }
            r11 = 0
            int r7 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r7 = r7 + 11026
            r9 = 0
            int r10 = android.text.TextUtils.getOffsetBefore(r1, r9)     // Catch:{ all -> 0x15eb }
            int r10 = r10 + 30574
            char r9 = (char) r10     // Catch:{ all -> 0x15eb }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r9)     // Catch:{ all -> 0x15eb }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x15eb }
            java.lang.String r7 = "init"
            r9 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r9)     // Catch:{ all -> 0x15eb }
            java.lang.Object r3 = r3.invoke(r9, r9)     // Catch:{ all -> 0x15eb }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x15eb }
            long r9 = r3.longValue()     // Catch:{ all -> 0x15eb }
            java.lang.String r3 = "devicedata.others"
            valueOf(r8, r3, r9)
            r3 = 0
            int r7 = android.view.KeyEvent.normalizeMetaState(r3)     // Catch:{ all -> 0x15e1 }
            r3 = 42
            int r7 = r7 + r3
            long r8 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x15e1 }
            r10 = 0
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r3 = 685 - r3
            long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x15e1 }
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            r8 = 1
            int r13 = 1 - r12
            char r8 = (char) r13     // Catch:{ all -> 0x15e1 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r7, r3, r8)     // Catch:{ all -> 0x15e1 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x15e1 }
            java.lang.String r7 = "setReasonCode"
            r8 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r8)     // Catch:{ all -> 0x15e1 }
            java.lang.Object r3 = r3.invoke(r2, r8)     // Catch:{ all -> 0x15e1 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x15e1 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x15e1 }
            if (r3 == 0) goto L_0x0cd0
            r3 = 55
            goto L_0x0cd2
        L_0x0cd0:
            r3 = 71
        L_0x0cd2:
            r7 = 71
            if (r3 == r7) goto L_0x0d6b
            r3 = 0
            int r7 = android.graphics.Color.alpha(r3)     // Catch:{ all -> 0x0d61 }
            int r7 = 49 - r7
            int r8 = android.graphics.Color.blue(r3)     // Catch:{ all -> 0x0d61 }
            int r8 = r8 + 11089
            int r3 = android.os.Process.myPid()     // Catch:{ all -> 0x0d61 }
            int r3 = r3 >> 22
            char r3 = (char) r3     // Catch:{ all -> 0x0d61 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r7, r8, r3)     // Catch:{ all -> 0x0d61 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0d61 }
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x0d61 }
            java.lang.Object r3 = r3.invoke(r7, r7)     // Catch:{ all -> 0x0d61 }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0d57 }
            r7 = 0
            r8[r7] = r3     // Catch:{ all -> 0x0d57 }
            int r3 = android.view.View.getDefaultSize(r7, r7)     // Catch:{ all -> 0x0d57 }
            int r3 = r3 + 62
            int r9 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0d57 }
            int r9 = r9 >> 16
            int r9 = r9 + 11027
            long r10 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)     // Catch:{ all -> 0x0d57 }
            r12 = 0
            int r7 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            int r7 = r7 + 30575
            char r7 = (char) r7     // Catch:{ all -> 0x0d57 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r9, r7)     // Catch:{ all -> 0x0d57 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0d57 }
            java.lang.String r7 = "CustomFields"
            r9 = 1
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0d57 }
            java.lang.Class<android.content.Context> r9 = android.content.Context.class
            r11 = 0
            r10[r11] = r9     // Catch:{ all -> 0x0d57 }
            java.lang.reflect.Method r3 = r3.getMethod(r7, r10)     // Catch:{ all -> 0x0d57 }
            r7 = 0
            java.lang.Object r3 = r3.invoke(r7, r8)     // Catch:{ all -> 0x0d57 }
            int r7 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r7 = r7 >> 16
            int r7 = r7 + 43
            int r8 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r8 = r8 >> 16
            int r8 = r8 + 846
            r9 = 0
            int r10 = android.graphics.ImageFormat.getBitsPerPixel(r9)
            int r9 = 18747 - r10
            char r9 = (char) r9
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r9)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r7 = r7.getField(r6)
            r7.set(r5, r3)
            goto L_0x0d6b
        L_0x0d57:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0d60
            throw r2
        L_0x0d60:
            throw r1
        L_0x0d61:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0d6a
            throw r2
        L_0x0d6a:
            throw r1
        L_0x0d6b:
            int r3 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x15d7 }
            r7 = 8
            int r3 = r3 >> r7
            r7 = 42
            int r3 = r3 + r7
            r7 = 0
            long r8 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)     // Catch:{ all -> 0x15d7 }
            r10 = 0
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r12 = r12 + 685
            int r8 = android.text.TextUtils.getOffsetBefore(r1, r7)     // Catch:{ all -> 0x15d7 }
            char r7 = (char) r8     // Catch:{ all -> 0x15d7 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r12, r7)     // Catch:{ all -> 0x15d7 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x15d7 }
            java.lang.String r7 = "getReasonCode"
            r8 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r8)     // Catch:{ all -> 0x15d7 }
            java.lang.Object r3 = r3.invoke(r2, r8)     // Catch:{ all -> 0x15d7 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x15d7 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x15d7 }
            if (r3 == 0) goto L_0x0e41
            int r3 = fromCode
            int r3 = r3 + 95
            int r7 = r3 % 128
            ClientDeviceConfigListenerNotFoundException = r7
            r7 = 2
            int r3 = r3 % r7
            r3 = 0
            int r7 = android.graphics.ImageFormat.getBitsPerPixel(r3)     // Catch:{ all -> 0x0e37 }
            r8 = 48
            int r7 = 48 - r7
            int r8 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x0e37 }
            int r8 = 11089 - r8
            long r10 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)     // Catch:{ all -> 0x0e37 }
            r12 = 0
            int r3 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            char r3 = (char) r3     // Catch:{ all -> 0x0e37 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r7, r8, r3)     // Catch:{ all -> 0x0e37 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0e37 }
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x0e37 }
            java.lang.Object r3 = r3.invoke(r7, r7)     // Catch:{ all -> 0x0e37 }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0e2d }
            r7 = 0
            r8[r7] = r3     // Catch:{ all -> 0x0e2d }
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0e2d }
            int r3 = r3 >> 16
            int r3 = 62 - r3
            int r10 = android.view.KeyEvent.normalizeMetaState(r7)     // Catch:{ all -> 0x0e2d }
            int r10 = r10 + 11027
            int r11 = android.view.View.getDefaultSize(r7, r7)     // Catch:{ all -> 0x0e2d }
            int r11 = r11 + 30574
            char r7 = (char) r11     // Catch:{ all -> 0x0e2d }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r10, r7)     // Catch:{ all -> 0x0e2d }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0e2d }
            java.lang.String r7 = "getMessage"
            r10 = 1
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0e2d }
            java.lang.Class<android.content.Context> r10 = android.content.Context.class
            r12 = 0
            r11[r12] = r10     // Catch:{ all -> 0x0e2d }
            java.lang.reflect.Method r3 = r3.getMethod(r7, r11)     // Catch:{ all -> 0x0e2d }
            r7 = 0
            java.lang.Object r3 = r3.invoke(r7, r8)     // Catch:{ all -> 0x0e2d }
            r7 = 0
            float r8 = android.util.TypedValue.complexToFraction(r12, r7, r7)
            java.lang.String r10 = "valueOf"
            int r8 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            int r8 = 43 - r8
            float r11 = android.util.TypedValue.complexToFraction(r12, r7, r7)
            int r11 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            int r11 = r11 + 846
            float r12 = android.view.ViewConfiguration.getScrollFriction()
            int r12 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            int r12 = r12 + 18747
            char r7 = (char) r12
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r8, r11, r7)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r7 = r7.getField(r10)
            r7.set(r5, r3)
            goto L_0x0e41
        L_0x0e2d:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0e36
            throw r2
        L_0x0e36:
            throw r1
        L_0x0e37:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0e40
            throw r2
        L_0x0e40:
            throw r1
        L_0x0e41:
            long r7 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x15cd }
            r10 = 0
            int r3 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            int r3 = r3 + 41
            r7 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r1, r7)     // Catch:{ all -> 0x15cd }
            int r7 = 683 - r8
            int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r10)     // Catch:{ all -> 0x15cd }
            char r8 = (char) r8     // Catch:{ all -> 0x15cd }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r8)     // Catch:{ all -> 0x15cd }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x15cd }
            java.lang.String r7 = "GeoComplyClientException"
            r8 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r8)     // Catch:{ all -> 0x15cd }
            java.lang.Object r3 = r3.invoke(r2, r8)     // Catch:{ all -> 0x15cd }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x15cd }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x15cd }
            if (r3 == 0) goto L_0x1099
            r3 = 0
            long r7 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)     // Catch:{ all -> 0x108f }
            r10 = 0
            int r12 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            int r7 = 63 - r12
            int r8 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x108f }
            r10 = 8
            int r8 = r8 >> r10
            int r8 = 10065 - r8
            int r10 = android.view.KeyEvent.normalizeMetaState(r3)     // Catch:{ all -> 0x108f }
            int r10 = r10 + 14514
            char r3 = (char) r10     // Catch:{ all -> 0x108f }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r7, r8, r3)     // Catch:{ all -> 0x108f }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x108f }
            java.lang.String r7 = "getCode"
            r8 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r8)     // Catch:{ all -> 0x108f }
            java.lang.Object r3 = r3.invoke(r8, r8)     // Catch:{ all -> 0x108f }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x108f }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x108f }
            if (r3 == 0) goto L_0x0ea7
            r3 = 1
            goto L_0x0ea8
        L_0x0ea7:
            r3 = 0
        L_0x0ea8:
            if (r3 == 0) goto L_0x0edf
            int r3 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0ed5 }
            int r3 = r3 >> 16
            int r3 = r3 + 62
            r7 = 0
            int r8 = android.view.View.resolveSizeAndState(r7, r7, r7)     // Catch:{ all -> 0x0ed5 }
            int r7 = 11027 - r8
            int r8 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0ed5 }
            byte r8 = (byte) r8     // Catch:{ all -> 0x0ed5 }
            int r8 = 30573 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x0ed5 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r8)     // Catch:{ all -> 0x0ed5 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0ed5 }
            java.lang.String r7 = "setStopUpdatingListener"
            r8 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r8)     // Catch:{ all -> 0x0ed5 }
            java.lang.Object r3 = r3.invoke(r8, r8)     // Catch:{ all -> 0x0ed5 }
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch:{ all -> 0x0ed5 }
            goto L_0x0ee0
        L_0x0ed5:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0ede
            throw r2
        L_0x0ede:
            throw r1
        L_0x0edf:
            r3 = r1
        L_0x0ee0:
            boolean r7 = android.text.TextUtils.isEmpty(r3)
            if (r7 == 0) goto L_0x0feb
            r3 = 0
            int r7 = android.view.View.MeasureSpec.getMode(r3)     // Catch:{ all -> 0x0fe1 }
            int r7 = 49 - r7
            int r8 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x0fe1 }
            int r8 = 11089 - r8
            int r10 = android.graphics.Color.blue(r3)     // Catch:{ all -> 0x0fe1 }
            char r3 = (char) r10     // Catch:{ all -> 0x0fe1 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r7, r8, r3)     // Catch:{ all -> 0x0fe1 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0fe1 }
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x0fe1 }
            java.lang.Object r3 = r3.invoke(r7, r7)     // Catch:{ all -> 0x0fe1 }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0fd7 }
            r7 = 0
            r8[r7] = r3     // Catch:{ all -> 0x0fd7 }
            r3 = 48
            int r10 = android.text.TextUtils.lastIndexOf(r1, r3, r7)     // Catch:{ all -> 0x0fd7 }
            int r3 = 61 - r10
            float r7 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0fd7 }
            r10 = 0
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            int r7 = 11027 - r7
            r10 = 0
            int r12 = android.widget.ExpandableListView.getPackedPositionGroup(r10)     // Catch:{ all -> 0x0fd7 }
            int r10 = 30574 - r12
            char r10 = (char) r10     // Catch:{ all -> 0x0fd7 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r10)     // Catch:{ all -> 0x0fd7 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0fd7 }
            java.lang.String r7 = "DependenciesNotFoundException"
            r10 = 1
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0fd7 }
            java.lang.Class<android.content.Context> r10 = android.content.Context.class
            r12 = 0
            r11[r12] = r10     // Catch:{ all -> 0x0fd7 }
            java.lang.reflect.Method r3 = r3.getMethod(r7, r11)     // Catch:{ all -> 0x0fd7 }
            r7 = 0
            java.lang.Object r3 = r3.invoke(r7, r8)     // Catch:{ all -> 0x0fd7 }
            int r7 = android.graphics.Color.blue(r12)
            int r7 = r7 + 43
            r8 = 0
            float r10 = android.util.TypedValue.complexToFraction(r12, r8, r8)
            java.lang.String r11 = "getCode"
            java.lang.String r12 = "Got DNS servers info by DhcpInfo: "
            java.lang.String r13 = "getCode"
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            int r10 = r10 + 846
            int r8 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r8 = (byte) r8
            int r8 = 18747 - r8
            char r8 = (char) r8
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r10, r8)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r7 = r7.getField(r11)
            r7.set(r5, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r12)
            r7 = 0
            int r8 = android.view.View.resolveSizeAndState(r7, r7, r7)
            int r8 = r8 + 43
            int r10 = android.view.View.combineMeasuredStates(r7, r7)
            int r10 = r10 + 846
            int r7 = android.os.Process.myPid()
            int r7 = r7 >> 22
            int r7 = r7 + 18748
            char r7 = (char) r7
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r8, r10, r7)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r7 = r7.getField(r13)
            java.lang.Object r7 = r7.get(r5)
            java.lang.String r7 = (java.lang.String) r7
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0fcd }
            r7 = 0
            r8[r7] = r3     // Catch:{ all -> 0x0fcd }
            int r3 = android.graphics.Color.green(r7)     // Catch:{ all -> 0x0fcd }
            int r3 = r3 + 41
            int r10 = android.text.TextUtils.getOffsetBefore(r1, r7)     // Catch:{ all -> 0x0fcd }
            int r10 = 10024 - r10
            int r11 = android.view.View.getDefaultSize(r7, r7)     // Catch:{ all -> 0x0fcd }
            int r11 = r11 + 12278
            char r7 = (char) r11     // Catch:{ all -> 0x0fcd }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r10, r7)     // Catch:{ all -> 0x0fcd }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0fcd }
            java.lang.String r7 = "values"
            r10 = 1
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0fcd }
            r10 = 0
            r11[r10] = r27     // Catch:{ all -> 0x0fcd }
            java.lang.reflect.Method r3 = r3.getMethod(r7, r11)     // Catch:{ all -> 0x0fcd }
            r7 = 0
            r3.invoke(r7, r8)     // Catch:{ all -> 0x0fcd }
            goto L_0x1099
        L_0x0fcd:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0fd6
            throw r2
        L_0x0fd6:
            throw r1
        L_0x0fd7:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0fe0
            throw r2
        L_0x0fe0:
            throw r1
        L_0x0fe1:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0fea
            throw r2
        L_0x0fea:
            throw r1
        L_0x0feb:
            int r7 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r7 = r7 >> 16
            int r7 = r7 + 43
            r8 = 0
            int r10 = android.os.Process.getThreadPriority(r8)
            int r10 = r10 + 20
            int r8 = r10 >> 6
            int r8 = r8 + 846
            int r10 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r10 = r10 >> 16
            int r10 = 18748 - r10
            char r10 = (char) r10
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r10)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.String r8 = "getCode"
            java.lang.reflect.Field r7 = r7.getField(r8)
            r7.set(r5, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "Got DNS servers info by ConnectivityManager: "
            r3.<init>(r7)
            int r7 = android.view.ViewConfiguration.getTouchSlop()
            r8 = 8
            int r7 = r7 >> r8
            int r7 = 43 - r7
            float r8 = android.view.ViewConfiguration.getScrollFriction()
            java.lang.String r10 = "getCode"
            r11 = 0
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            int r8 = 847 - r8
            int r11 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r11 = r11 >> 24
            int r11 = 18748 - r11
            char r11 = (char) r11
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r11)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r7 = r7.getField(r10)
            java.lang.Object r7 = r7.get(r5)
            java.lang.String r7 = (java.lang.String) r7
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x1085 }
            r7 = 0
            r8[r7] = r3     // Catch:{ all -> 0x1085 }
            int r3 = android.view.View.MeasureSpec.getSize(r7)     // Catch:{ all -> 0x1085 }
            int r3 = r3 + 41
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x1085 }
            r12 = 0
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            int r14 = r14 + 10023
            int r10 = android.text.TextUtils.getOffsetAfter(r1, r7)     // Catch:{ all -> 0x1085 }
            int r7 = 12278 - r10
            char r7 = (char) r7     // Catch:{ all -> 0x1085 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r14, r7)     // Catch:{ all -> 0x1085 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x1085 }
            java.lang.String r7 = "values"
            r10 = 1
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x1085 }
            r10 = 0
            r11[r10] = r27     // Catch:{ all -> 0x1085 }
            java.lang.reflect.Method r3 = r3.getMethod(r7, r11)     // Catch:{ all -> 0x1085 }
            r7 = 0
            r3.invoke(r7, r8)     // Catch:{ all -> 0x1085 }
            goto L_0x1099
        L_0x1085:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x108e
            throw r2
        L_0x108e:
            throw r1
        L_0x108f:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1098
            throw r2
        L_0x1098:
            throw r1
        L_0x1099:
            r3 = 48
            r7 = 0
            int r8 = android.text.TextUtils.indexOf(r1, r3, r7, r7)     // Catch:{ all -> 0x15c3 }
            int r8 = r8 + 63
            int r3 = android.view.Gravity.getAbsoluteGravity(r7, r7)     // Catch:{ all -> 0x15c3 }
            int r3 = 11027 - r3
            int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x15c3 }
            int r7 = r7 >> 16
            int r7 = 30574 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x15c3 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r8, r3, r7)     // Catch:{ all -> 0x15c3 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x15c3 }
            java.lang.String r7 = "CustomFields"
            r8 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r8)     // Catch:{ all -> 0x15c3 }
            java.lang.Object r3 = r3.invoke(r8, r8)     // Catch:{ all -> 0x15c3 }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x15b9 }
            r7 = 0
            r8[r7] = r3     // Catch:{ all -> 0x15b9 }
            int r3 = android.os.Process.getGidForName(r1)     // Catch:{ all -> 0x15b9 }
            int r3 = 41 - r3
            int r10 = android.text.TextUtils.getOffsetAfter(r1, r7)     // Catch:{ all -> 0x15b9 }
            int r10 = 11138 - r10
            r11 = 61397(0xefd5, float:8.6036E-41)
            int r12 = android.graphics.Color.argb(r7, r7, r7, r7)     // Catch:{ all -> 0x15b9 }
            int r11 = r11 - r12
            char r7 = (char) r11     // Catch:{ all -> 0x15b9 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r10, r7)     // Catch:{ all -> 0x15b9 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x15b9 }
            java.lang.String r7 = "values"
            r10 = 1
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x15b9 }
            java.lang.Class<java.util.List> r10 = java.util.List.class
            r12 = 0
            r11[r12] = r10     // Catch:{ all -> 0x15b9 }
            java.lang.reflect.Method r3 = r3.getMethod(r7, r11)     // Catch:{ all -> 0x15b9 }
            r7 = 0
            java.lang.Object r3 = r3.invoke(r7, r8)     // Catch:{ all -> 0x15b9 }
            int r7 = android.view.KeyEvent.getMaxKeyCode()
            int r7 = r7 >> 16
            int r7 = 43 - r7
            int r8 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r8 = r8 >> 16
            int r8 = 846 - r8
            r10 = 0
            int r11 = android.text.TextUtils.getOffsetAfter(r1, r10)
            int r10 = 18748 - r11
            char r10 = (char) r10
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r10)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.String r8 = "values"
            java.lang.reflect.Field r7 = r7.getField(r8)
            r7.set(r5, r3)
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x15af }
            int r3 = r3 >> 16
            int r3 = r3 + 62
            r7 = 0
            long r10 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)     // Catch:{ all -> 0x15af }
            r7 = 0
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            int r12 = r12 + 11028
            float r7 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x15af }
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            int r7 = r7 + 30574
            char r7 = (char) r7     // Catch:{ all -> 0x15af }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r12, r7)     // Catch:{ all -> 0x15af }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x15af }
            java.lang.String r7 = "DisabledBluetoothException"
            r8 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r8)     // Catch:{ all -> 0x15af }
            java.lang.Object r3 = r3.invoke(r8, r8)     // Catch:{ all -> 0x15af }
            int r7 = android.view.KeyEvent.keyCodeFromString(r1)
            int r7 = 43 - r7
            r10 = 0
            int r8 = android.widget.ExpandableListView.getPackedPositionType(r10)
            int r8 = 846 - r8
            int r10 = android.view.ViewConfiguration.getScrollBarSize()
            r11 = 8
            int r10 = r10 >> r11
            int r10 = r10 + 18748
            char r10 = (char) r10
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r10)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.String r8 = "CustomFields"
            java.lang.reflect.Field r7 = r7.getField(r8)
            r7.set(r5, r3)
            r3 = 0
            int r7 = android.text.TextUtils.indexOf(r1, r1, r3, r3)     // Catch:{ all -> 0x15a5 }
            r8 = 42
            int r7 = r7 + r8
            int r8 = android.view.View.MeasureSpec.getMode(r3)     // Catch:{ all -> 0x15a5 }
            int r8 = 684 - r8
            r10 = 48
            int r11 = android.text.TextUtils.lastIndexOf(r1, r10, r3, r3)     // Catch:{ all -> 0x15a5 }
            int r3 = -1 - r11
            char r3 = (char) r3     // Catch:{ all -> 0x15a5 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r7, r8, r3)     // Catch:{ all -> 0x15a5 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x15a5 }
            java.lang.String r7 = "invalidateUserSession"
            r8 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r8)     // Catch:{ all -> 0x15a5 }
            java.lang.Object r3 = r3.invoke(r2, r8)     // Catch:{ all -> 0x15a5 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x15a5 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x15a5 }
            if (r3 <= 0) goto L_0x1247
            int r7 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x123d }
            int r7 = r7 >> 16
            int r7 = 49 - r7
            r8 = 0
            int r10 = android.view.View.MeasureSpec.getSize(r8)     // Catch:{ all -> 0x123d }
            int r10 = r10 + 11089
            long r11 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x123d }
            r13 = 0
            int r8 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r8 = r8 + -1
            char r8 = (char) r8     // Catch:{ all -> 0x123d }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r10, r8)     // Catch:{ all -> 0x123d }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x123d }
            r8 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r6, r8)     // Catch:{ all -> 0x123d }
            java.lang.Object r7 = r7.invoke(r8, r8)     // Catch:{ all -> 0x123d }
            r8 = 2
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x1233 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x1233 }
            r8 = 1
            r10[r8] = r3     // Catch:{ all -> 0x1233 }
            r3 = 0
            r10[r3] = r7     // Catch:{ all -> 0x1233 }
            r7 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r1, r7)     // Catch:{ all -> 0x1233 }
            int r8 = r8 + 63
            int r7 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ all -> 0x1233 }
            int r3 = 11027 - r7
            int r7 = android.view.KeyEvent.keyCodeFromString(r1)     // Catch:{ all -> 0x1233 }
            int r7 = 30574 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x1233 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r8, r3, r7)     // Catch:{ all -> 0x1233 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x1233 }
            java.lang.String r7 = "valueOf"
            r8 = 2
            java.lang.Class[] r11 = new java.lang.Class[r8]     // Catch:{ all -> 0x1233 }
            java.lang.Class<android.content.Context> r8 = android.content.Context.class
            r12 = 0
            r11[r12] = r8     // Catch:{ all -> 0x1233 }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x1233 }
            r13 = 1
            r11[r13] = r8     // Catch:{ all -> 0x1233 }
            java.lang.reflect.Method r3 = r3.getMethod(r7, r11)     // Catch:{ all -> 0x1233 }
            r7 = 0
            java.lang.Object r3 = r3.invoke(r7, r10)     // Catch:{ all -> 0x1233 }
            r7 = 0
            float r8 = android.util.TypedValue.complexToFraction(r12, r7, r7)
            java.lang.String r10 = "getMessage"
            int r8 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            int r8 = r8 + 43
            int r7 = android.view.View.resolveSize(r12, r12)
            int r7 = 846 - r7
            r11 = 0
            int r13 = android.widget.ExpandableListView.getPackedPositionGroup(r11)
            int r11 = 18748 - r13
            char r11 = (char) r11
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r8, r7, r11)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.reflect.Field r7 = r7.getField(r10)
            r7.set(r5, r3)
            goto L_0x1247
        L_0x1233:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x123c
            throw r2
        L_0x123c:
            throw r1
        L_0x123d:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1246
            throw r2
        L_0x1246:
            throw r1
        L_0x1247:
            r3 = 0
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)     // Catch:{ all -> 0x159b }
            r8 = 42
            int r7 = r7 + r8
            long r10 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)     // Catch:{ all -> 0x159b }
            r12 = 0
            int r8 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            int r8 = 684 - r8
            int r10 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ all -> 0x159b }
            char r3 = (char) r10     // Catch:{ all -> 0x159b }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r7, r8, r3)     // Catch:{ all -> 0x159b }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x159b }
            java.lang.String r7 = "setUserSessionID"
            r8 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r7, r8)     // Catch:{ all -> 0x159b }
            java.lang.Object r3 = r3.invoke(r2, r8)     // Catch:{ all -> 0x159b }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x159b }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x159b }
            if (r3 == 0) goto L_0x127a
            r3 = 87
            goto L_0x127c
        L_0x127a:
            r3 = 71
        L_0x127c:
            r7 = 87
            if (r3 == r7) goto L_0x1282
            goto L_0x1334
        L_0x1282:
            java.util.Enumeration r3 = java.net.NetworkInterface.getNetworkInterfaces()
            java.util.ArrayList r3 = java.util.Collections.list(r3)
            r7 = 0
            int r8 = android.view.KeyEvent.getDeadChar(r7, r7)
            int r8 = 43 - r8
            int r10 = android.view.KeyEvent.normalizeMetaState(r7)
            int r10 = r10 + 846
            int r11 = android.graphics.Color.alpha(r7)
            int r11 = r11 + 18748
            char r7 = (char) r11
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r8, r10, r7)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.String r8 = "ClientDeviceConfigListenerNotFoundException"
            java.lang.reflect.Field r7 = r7.getField(r8)
            r7.set(r5, r3)
            float r3 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x1591 }
            r7 = 0
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            int r3 = 49 - r3
            int r7 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x1591 }
            r8 = 8
            int r7 = r7 >> r8
            int r7 = 11089 - r7
            r8 = 0
            int r10 = android.graphics.Color.green(r8)     // Catch:{ all -> 0x1591 }
            char r8 = (char) r10     // Catch:{ all -> 0x1591 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r8)     // Catch:{ all -> 0x1591 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x1591 }
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x1591 }
            java.lang.Object r3 = r3.invoke(r7, r7)     // Catch:{ all -> 0x1591 }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x1587 }
            r7 = 0
            r8[r7] = r3     // Catch:{ all -> 0x1587 }
            int r3 = android.os.Process.myTid()     // Catch:{ all -> 0x1587 }
            int r3 = r3 >> 22
            int r3 = r3 + 62
            int r10 = android.os.Process.getThreadPriority(r7)     // Catch:{ all -> 0x1587 }
            int r10 = r10 + 20
            int r10 = r10 >> 6
            int r10 = 11027 - r10
            r11 = -16746642(0xffffffffff00776e, float:-1.707613E38)
            int r12 = android.graphics.Color.rgb(r7, r7, r7)     // Catch:{ all -> 0x1587 }
            int r11 = r11 - r12
            char r7 = (char) r11     // Catch:{ all -> 0x1587 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r10, r7)     // Catch:{ all -> 0x1587 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x1587 }
            java.lang.String r7 = "values"
            r10 = 1
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x1587 }
            java.lang.Class<android.content.Context> r10 = android.content.Context.class
            r12 = 0
            r11[r12] = r10     // Catch:{ all -> 0x1587 }
            java.lang.reflect.Method r3 = r3.getMethod(r7, r11)     // Catch:{ all -> 0x1587 }
            r7 = 0
            java.lang.Object r3 = r3.invoke(r7, r8)     // Catch:{ all -> 0x1587 }
            int r7 = android.graphics.Color.green(r12)
            int r7 = r7 + 43
            int r8 = android.view.ViewConfiguration.getEdgeSlop()
            int r8 = r8 >> 16
            int r8 = r8 + 846
            int r10 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r10 = r10 >> 16
            int r10 = 18748 - r10
            char r10 = (char) r10
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r10)
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.String r8 = "fromCode"
            java.lang.reflect.Field r7 = r7.getField(r8)
            r7.set(r5, r3)
        L_0x1334:
            r3 = 0
            int r7 = android.view.View.resolveSizeAndState(r3, r3, r3)     // Catch:{ all -> 0x157d }
            int r7 = r7 + 58
            r3 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r1, r3)     // Catch:{ all -> 0x157d }
            int r3 = 10681 - r8
            int r8 = android.os.Process.myPid()     // Catch:{ all -> 0x157d }
            int r8 = r8 >> 22
            char r8 = (char) r8     // Catch:{ all -> 0x157d }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r7, r3, r8)     // Catch:{ all -> 0x157d }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x157d }
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r4, r7)     // Catch:{ all -> 0x157d }
            java.lang.Object r3 = r3.invoke(r7, r7)     // Catch:{ all -> 0x157d }
            int r4 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r4 = r4 >> 16
            int r4 = 43 - r4
            int r7 = android.text.TextUtils.indexOf(r1, r1)
            int r7 = r7 + 846
            r8 = 0
            int r10 = android.graphics.Color.alpha(r8)
            int r10 = r10 + 18748
            char r8 = (char) r10
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r8)
            java.lang.Class r4 = (java.lang.Class) r4
            java.lang.String r7 = "clear"
            java.lang.reflect.Field r4 = r4.getField(r7)
            r4.set(r5, r3)
            long r3 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x1573 }
            r7 = 0
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            int r3 = 43 - r10
            r4 = 48
            r7 = 0
            int r8 = android.text.TextUtils.lastIndexOf(r1, r4, r7, r7)     // Catch:{ all -> 0x1573 }
            int r8 = r8 + 685
            float r4 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x1573 }
            r7 = 0
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            int r4 = r4 + -1
            char r4 = (char) r4     // Catch:{ all -> 0x1573 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r8, r4)     // Catch:{ all -> 0x1573 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x1573 }
            java.lang.String r4 = "ErrorMessages"
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r4, r7)     // Catch:{ all -> 0x1573 }
            java.lang.Object r3 = r3.invoke(r2, r7)     // Catch:{ all -> 0x1573 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x1573 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x1573 }
            if (r3 == 0) goto L_0x145d
            int r3 = fromCode
            int r3 = r3 + 69
            int r4 = r3 % 128
            ClientDeviceConfigListenerNotFoundException = r4
            r4 = 2
            int r3 = r3 % r4
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x1453 }
            r7 = 0
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            int r3 = 50 - r10
            r4 = 0
            int r7 = android.os.Process.getThreadPriority(r4)     // Catch:{ all -> 0x1453 }
            int r7 = r7 + 20
            int r7 = r7 >> 6
            int r7 = 11089 - r7
            int r8 = android.view.View.MeasureSpec.getSize(r4)     // Catch:{ all -> 0x1453 }
            char r4 = (char) r8     // Catch:{ all -> 0x1453 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r4)     // Catch:{ all -> 0x1453 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x1453 }
            r4 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r4)     // Catch:{ all -> 0x1453 }
            java.lang.Object r3 = r3.invoke(r4, r4)     // Catch:{ all -> 0x1453 }
            r4 = 1
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x1449 }
            r4 = 0
            r6[r4] = r3     // Catch:{ all -> 0x1449 }
            int r3 = android.view.View.resolveSize(r4, r4)     // Catch:{ all -> 0x1449 }
            int r3 = 62 - r3
            r7 = 48
            int r7 = android.text.TextUtils.indexOf(r1, r7)     // Catch:{ all -> 0x1449 }
            int r7 = r7 + 11028
            int r8 = android.view.View.MeasureSpec.getMode(r4)     // Catch:{ all -> 0x1449 }
            int r4 = 30574 - r8
            char r4 = (char) r4     // Catch:{ all -> 0x1449 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r4)     // Catch:{ all -> 0x1449 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x1449 }
            java.lang.String r4 = "setData"
            r7 = 1
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch:{ all -> 0x1449 }
            java.lang.Class<android.content.Context> r7 = android.content.Context.class
            r10 = 0
            r8[r10] = r7     // Catch:{ all -> 0x1449 }
            java.lang.reflect.Method r3 = r3.getMethod(r4, r8)     // Catch:{ all -> 0x1449 }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r6)     // Catch:{ all -> 0x1449 }
            long r6 = android.widget.ExpandableListView.getPackedPositionForChild(r10, r10)
            java.lang.String r4 = "keySet"
            r10 = 0
            int r8 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            r6 = 42
            int r10 = 42 - r8
            int r6 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r6 = r6 >> 16
            int r6 = r6 + 846
            int r7 = android.view.ViewConfiguration.getWindowTouchSlop()
            r8 = 8
            int r7 = r7 >> r8
            int r7 = r7 + 18748
            char r7 = (char) r7
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r10, r6, r7)
            java.lang.Class r6 = (java.lang.Class) r6
            java.lang.reflect.Field r4 = r6.getField(r4)
            r4.set(r5, r3)
            goto L_0x145d
        L_0x1449:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1452
            throw r2
        L_0x1452:
            throw r1
        L_0x1453:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x145c
            throw r2
        L_0x145c:
            throw r1
        L_0x145d:
            int r3 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x1569 }
            r4 = 8
            int r3 = r3 >> r4
            r4 = 42
            int r3 = r3 + r4
            r6 = 0
            int r7 = android.text.TextUtils.getCapsMode(r1, r6, r6)     // Catch:{ all -> 0x1569 }
            int r6 = 684 - r7
            long r7 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x1569 }
            r10 = 0
            int r12 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            r7 = 1
            int r13 = 1 - r12
            char r7 = (char) r13     // Catch:{ all -> 0x1569 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r6, r7)     // Catch:{ all -> 0x1569 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x1569 }
            java.lang.String r6 = "Worker$Result$Success"
            r7 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r6, r7)     // Catch:{ all -> 0x1569 }
            java.lang.Object r2 = r3.invoke(r2, r7)     // Catch:{ all -> 0x1569 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x1569 }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x1569 }
            if (r2 == 0) goto L_0x1568
            int r2 = fromCode
            int r2 = r2 + 121
            int r3 = r2 % 128
            ClientDeviceConfigListenerNotFoundException = r3
            r3 = 2
            int r2 = r2 % r3
            if (r2 != 0) goto L_0x14a2
            r10 = 52
            goto L_0x14a4
        L_0x14a2:
            r10 = 42
        L_0x14a4:
            r2 = 52
            if (r10 == r2) goto L_0x1507
            float r2 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x14fd }
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            int r2 = 62 - r2
            r3 = 0
            long r6 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)     // Catch:{ all -> 0x14fd }
            r3 = 0
            int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            int r3 = 11027 - r8
            int r4 = android.os.Process.myPid()     // Catch:{ all -> 0x14fd }
            int r4 = r4 >> 22
            int r4 = r4 + 30574
            char r4 = (char) r4     // Catch:{ all -> 0x14fd }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ all -> 0x14fd }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x14fd }
            java.lang.String r3 = "isLocationServicesEnabled"
            r4 = 0
            java.lang.reflect.Method r2 = r2.getMethod(r3, r4)     // Catch:{ all -> 0x14fd }
            java.lang.Object r2 = r2.invoke(r4, r4)     // Catch:{ all -> 0x14fd }
            r3 = 0
            int r3 = android.view.KeyEvent.normalizeMetaState(r3)
            int r3 = r3 + 43
            int r1 = android.text.TextUtils.getTrimmedLength(r1)
            int r1 = 846 - r1
            float r4 = android.media.AudioTrack.getMaxVolume()
            java.lang.String r6 = "DisabledBluetoothException"
            r7 = 0
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            int r4 = r4 + 18747
            char r4 = (char) r4
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r3, r1, r4)
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.reflect.Field r1 = r1.getField(r6)
            r1.set(r5, r2)
            goto L_0x1568
        L_0x14fd:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1506
            throw r2
        L_0x1506:
            throw r1
        L_0x1507:
            int r2 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x155e }
            int r2 = r2 >> 16
            int r2 = r2 + 62
            int r3 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x155e }
            int r3 = r3 >> 16
            int r3 = r3 + 11027
            int r1 = android.view.MotionEvent.axisFromString(r1)     // Catch:{ all -> 0x155e }
            int r1 = 30573 - r1
            char r1 = (char) r1     // Catch:{ all -> 0x155e }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r2, r3, r1)     // Catch:{ all -> 0x155e }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x155e }
            java.lang.String r2 = "isLocationServicesEnabled"
            r3 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch:{ all -> 0x155e }
            java.lang.Object r1 = r1.invoke(r3, r3)     // Catch:{ all -> 0x155e }
            int r2 = android.view.ViewConfiguration.getScrollBarSize()
            r3 = 8
            int r2 = r2 >> r3
            int r2 = r2 + 43
            float r3 = android.media.AudioTrack.getMinVolume()
            java.lang.String r4 = "DisabledBluetoothException"
            r6 = 0
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            int r3 = r3 + 846
            int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r6 = r6 >> 16
            int r6 = 18748 - r6
            char r6 = (char) r6
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r6)
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.reflect.Field r2 = r2.getField(r4)
            r2.set(r5, r1)
            r1 = 0
            throw r1     // Catch:{ all -> 0x155b }
        L_0x155b:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x155e:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1567
            throw r2
        L_0x1567:
            throw r1
        L_0x1568:
            return
        L_0x1569:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1572
            throw r2
        L_0x1572:
            throw r1
        L_0x1573:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x157c
            throw r2
        L_0x157c:
            throw r1
        L_0x157d:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1586
            throw r2
        L_0x1586:
            throw r1
        L_0x1587:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1590
            throw r2
        L_0x1590:
            throw r1
        L_0x1591:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x159a
            throw r2
        L_0x159a:
            throw r1
        L_0x159b:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x15a4
            throw r2
        L_0x15a4:
            throw r1
        L_0x15a5:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x15ae
            throw r2
        L_0x15ae:
            throw r1
        L_0x15af:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x15b8
            throw r2
        L_0x15b8:
            throw r1
        L_0x15b9:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x15c2
            throw r2
        L_0x15c2:
            throw r1
        L_0x15c3:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x15cc
            throw r2
        L_0x15cc:
            throw r1
        L_0x15cd:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x15d6
            throw r2
        L_0x15d6:
            throw r1
        L_0x15d7:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x15e0
            throw r2
        L_0x15e0:
            throw r1
        L_0x15e1:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x15ea
            throw r2
        L_0x15ea:
            throw r1
        L_0x15eb:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x15f4
            throw r2
        L_0x15f4:
            throw r1
        L_0x15f5:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x15fe
            throw r2
        L_0x15fe:
            throw r1
        L_0x15ff:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1608
            throw r2
        L_0x1608:
            throw r1
        L_0x1609:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1612
            throw r2
        L_0x1612:
            throw r1
        L_0x1613:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x161c
            throw r2
        L_0x161c:
            throw r1
        L_0x161d:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1626
            throw r2
        L_0x1626:
            throw r1
        L_0x1627:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1630
            throw r2
        L_0x1630:
            throw r1
        L_0x1631:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x163a
            throw r2
        L_0x163a:
            throw r1
        L_0x163b:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1644
            throw r2
        L_0x1644:
            throw r1
        L_0x1645:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x164e
            throw r2
        L_0x164e:
            throw r1
        L_0x164f:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1658
            throw r2
        L_0x1658:
            throw r1
        L_0x1659:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1662
            throw r2
        L_0x1662:
            throw r1
        L_0x1663:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x166c
            throw r2
        L_0x166c:
            throw r1
        L_0x166d:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1676
            throw r2
        L_0x1676:
            throw r1
        L_0x1677:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1680
            throw r2
        L_0x1680:
            throw r1
        L_0x1681:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x168a
            throw r2
        L_0x168a:
            throw r1
        L_0x168b:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1694
            throw r2
        L_0x1694:
            throw r1
        L_0x1695:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x169e
            throw r2
        L_0x169e:
            throw r1
        L_0x169f:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x16a8
            throw r2
        L_0x16a8:
            throw r1
        L_0x16a9:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x16b2
            throw r2
        L_0x16b2:
            throw r1
        L_0x16b3:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x16bc
            throw r2
        L_0x16bc:
            throw r1
        L_0x16bd:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x16c6
            throw r2
        L_0x16c6:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.DependenciesNotFoundException.getCode$214bdd90(android.os.Handler, java.lang.Object, java.lang.String, java.lang.Object):void");
    }

    private void getCode$387b276b(Handler handler, Object obj, int i10, String str, Object obj2) throws PackageManager.NameNotFoundException {
        String str2;
        int i11;
        Throwable cause;
        Throwable cause2;
        Throwable cause3;
        Throwable cause4;
        Throwable cause5;
        Object obj3 = obj;
        Object obj4 = obj2;
        int i12 = ClientDeviceConfigListenerNotFoundException + 9;
        fromCode = i12 % 128;
        int i13 = i12 % 2;
        try {
            Object invoke = ((Class) getCode.CancelReason((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 30, 726 - TextUtils.indexOf("", "", 0), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16))).getMethod("keySet", (Class[]) null).invoke(obj3, (Object[]) null);
            if (!(i10 == 0)) {
                try {
                    if (((Boolean) ((Class) getCode.CancelReason(AndroidCharacter.getMirror('0') - 6, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 683, (char) TextUtils.indexOf("", ""))).getMethod("onReceive", (Class[]) null).invoke(obj4, (Object[]) null)).booleanValue()) {
                        return;
                    }
                } catch (Throwable th2) {
                    Throwable cause6 = th2.getCause();
                    if (cause6 != null) {
                        throw cause6;
                    }
                    throw th2;
                }
            }
            try {
                Context context = (Context) ((Class) getCode.CancelReason((ViewConfiguration.getPressedStateDuration() >> 16) + 49, View.MeasureSpec.makeMeasureSpec(0, 0) + 11089, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                if (context != null) {
                    ((Class) getCode.CancelReason((ViewConfiguration.getFadingEdgeLength() >> 16) + 42, 756 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1))).getField("BuildConfig").set(invoke, getReason.CancelReason(context));
                    try {
                        if (((Boolean) ((Class) getCode.CancelReason(43 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), Drawable.resolveOpacity(0, 0) + 684, (char) (-1 - Process.getGidForName("")))).getMethod("getApplication", (Class[]) null).invoke(obj4, (Object[]) null)).booleanValue()) {
                            ((Class) getCode.CancelReason(42 - (ViewConfiguration.getScrollBarSize() >> 8), (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 756, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)))).getField("valueOf").set(invoke, getReason.CancelReason(context, context.getPackageName()));
                            ((Class) getCode.CancelReason(Gravity.getAbsoluteGravity(0, 0) + 42, ExpandableListView.getPackedPositionGroup(0) + 756, (char) KeyEvent.normalizeMetaState(0))).getField("getCode").set(invoke, getReason.getCode(context, context.getPackageName()));
                        }
                    } catch (Throwable th3) {
                        Throwable cause7 = th3.getCause();
                        if (cause7 != null) {
                            throw cause7;
                        }
                        throw th3;
                    }
                } else {
                    try {
                        Object[] objArr = new Object[2];
                        objArr[1] = "Error when collect cache app data signatures because context is null";
                        objArr[0] = Boolean.FALSE;
                        ((Class) getCode.CancelReason(View.resolveSize(0, 0) + 41, View.resolveSize(0, 0) + 10024, (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 12278))).getMethod("BuildConfig", new Class[]{Boolean.TYPE, String.class}).invoke((Object) null, objArr);
                    } catch (Throwable th4) {
                        Throwable cause8 = th4.getCause();
                        if (cause8 != null) {
                            throw cause8;
                        }
                        throw th4;
                    }
                }
                try {
                    if (((Boolean) ((Class) getCode.CancelReason(Drawable.resolveOpacity(0, 0) + 62, 11028 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (char) (30574 - Gravity.getAbsoluteGravity(0, 0)))).getMethod("getLogEventListener", (Class[]) null).invoke((Object) null, (Object[]) null)).booleanValue()) {
                        Object[] objArr2 = new Object[1];
                        BuildConfig((short) (-119 - (KeyEvent.getMaxKeyCode() >> 16)), Color.green(0) - 71, -477919122 - TextUtils.indexOf("", '0', 0), 789846867 - TextUtils.indexOf("", '0', 0, 0), (byte) (-62 - KeyEvent.normalizeMetaState(0)), objArr2);
                        str2 = ((String) objArr2[0]).intern();
                    } else {
                        str2 = SessionDescription.SUPPORTED_SDP_VERSION;
                    }
                    ((Class) getCode.CancelReason(42 - TextUtils.indexOf("", ""), 756 - TextUtils.indexOf("", ""), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1))).getField("values").set(invoke, str2);
                    try {
                        ((Class) getCode.CancelReason(42 - TextUtils.indexOf("", ""), Color.rgb(0, 0, 0) + 16777972, (char) TextUtils.getCapsMode("", 0, 0))).getField("CancelReason").set(invoke, ((Class) getCode.CancelReason(29 - ImageFormat.getBitsPerPixel(0), 726 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) View.resolveSizeAndState(0, 0, 0))).getMethod("DependenciesNotFoundException", (Class[]) null).invoke(obj3, (Object[]) null));
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            sb2.append((String) ((Class) getCode.CancelReason(61 - ((byte) KeyEvent.getModifierMetaStateMask()), 11026 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 30574))).getMethod("BuildConfig", (Class[]) null).invoke((Object) null, (Object[]) null));
                            sb2.append(" - ");
                            try {
                                sb2.append((String) ((Class) getCode.CancelReason(Color.green(0) + 62, 11027 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 30573))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null));
                                ((Class) getCode.CancelReason(42 - View.MeasureSpec.getSize(0), 755 - TextUtils.indexOf("", '0', 0, 0), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16))).getField("put").set(invoke, sb2.toString());
                                try {
                                    Point point = (Point) ((Class) getCode.CancelReason(View.resolveSizeAndState(0, 0, 0) + 62, TextUtils.lastIndexOf("", '0') + 11028, (char) (AndroidCharacter.getMirror('0') + 30526))).getMethod("getMessage", (Class[]) null).invoke((Object) null, (Object[]) null);
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(point.x);
                                    sb3.append("x");
                                    sb3.append(point.y);
                                    ((Class) getCode.CancelReason(TextUtils.indexOf("", "") + 42, 804 - AndroidCharacter.getMirror('0'), (char) (ViewConfiguration.getEdgeSlop() >> 16))).getField("ClientDeviceConfigListenerNotFoundException").set(invoke, sb3.toString());
                                    try {
                                        if (((Boolean) ((Class) getCode.CancelReason(42 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 684 - View.resolveSize(0, 0), (char) ((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 1))).getMethod("stopUpdating", (Class[]) null).invoke(obj4, (Object[]) null)).booleanValue()) {
                                            int i14 = ClientDeviceConfigListenerNotFoundException + 125;
                                            fromCode = i14 % 128;
                                            int i15 = i14 % 2;
                                            try {
                                                ((Class) getCode.CancelReason(42 - Color.red(0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 756, (char) Color.alpha(0))).getField("getMessage").set(invoke, ((Class) getCode.CancelReason((Process.myPid() >> 22) + 62, 11027 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) (30575 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))))).getMethod("getUserPhoneNumber", (Class[]) null).invoke((Object) null, (Object[]) null));
                                            } catch (Throwable th5) {
                                                Throwable cause9 = th5.getCause();
                                                if (cause9 != null) {
                                                    throw cause9;
                                                }
                                                throw th5;
                                            }
                                        }
                                        try {
                                            if (!TextUtils.isEmpty((CharSequence) ((Class) getCode.CancelReason(42 - (Process.myTid() >> 22), KeyEvent.getDeadChar(0, 0) + 684, (char) TextUtils.indexOf("", ""))).getMethod("GeoComplyClientListener", (Class[]) null).invoke(obj4, (Object[]) null))) {
                                                try {
                                                    Object invoke2 = ((Class) getCode.CancelReason(49 - (ViewConfiguration.getScrollBarSize() >> 8), 11088 - ExpandableListView.getPackedPositionChild(0), (char) View.resolveSize(0, 0))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                                                    try {
                                                        try {
                                                            Object[] objArr3 = new Object[2];
                                                            objArr3[1] = ((String) ((Class) getCode.CancelReason(41 - ImageFormat.getBitsPerPixel(0), Color.green(0) + 684, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24))).getMethod("GeoComplyClientListener", (Class[]) null).invoke(obj4, (Object[]) null)).split(",");
                                                            objArr3[0] = invoke2;
                                                            ((Class) getCode.CancelReason(42 - (ViewConfiguration.getFadingEdgeLength() >> 16), View.MeasureSpec.getMode(0) + 756, (char) KeyEvent.keyCodeFromString(""))).getField("CustomFields").set(invoke, ((Class) getCode.CancelReason(63 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 11028 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) (30574 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)))).getMethod("values", new Class[]{Context.class, String[].class}).invoke((Object) null, objArr3));
                                                        } catch (Throwable th6) {
                                                            if (cause5 != null) {
                                                                throw cause5;
                                                            }
                                                            throw th6;
                                                        }
                                                    } finally {
                                                        cause5 = th6.getCause();
                                                        if (cause5 != null) {
                                                            throw cause5;
                                                        }
                                                    }
                                                } finally {
                                                    Throwable cause10 = th.getCause();
                                                    if (cause10 != null) {
                                                        throw cause10;
                                                    }
                                                }
                                            }
                                            try {
                                                if (((Boolean) ((Class) getCode.CancelReason((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 41, 685 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))).getMethod("getStringId", (Class[]) null).invoke(obj4, (Object[]) null)).booleanValue()) {
                                                    int i16 = fromCode + 87;
                                                    ClientDeviceConfigListenerNotFoundException = i16 % 128;
                                                    if ((i16 % 2 == 0 ? '[' : '2') != '[') {
                                                        try {
                                                            ((Class) getCode.CancelReason(42 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 755, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16))).getField("get").set(invoke, ((Class) getCode.CancelReason((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 37, 3478 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 20244))).getMethod("BuildConfig", new Class[]{(Class) getCode.CancelReason(42 - View.resolveSize(0, 0), 683 - TextUtils.lastIndexOf("", '0'), (char) (-1 - MotionEvent.axisFromString("")))}).invoke((Object) null, new Object[]{obj4}));
                                                        } catch (Throwable th7) {
                                                            Throwable cause11 = th7.getCause();
                                                            if (cause11 != null) {
                                                                throw cause11;
                                                            }
                                                            throw th7;
                                                        }
                                                    } else {
                                                        try {
                                                            ((Class) getCode.CancelReason(Color.blue(0) + 42, View.getDefaultSize(0, 0) + 756, (char) Color.red(0))).getField("get").set(invoke, ((Class) getCode.CancelReason((ViewConfiguration.getKeyRepeatDelay() >> 16) + 37, 3479 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 20243))).getMethod("BuildConfig", new Class[]{(Class) getCode.CancelReason(MotionEvent.axisFromString("") + 43, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 684, (char) (ViewConfiguration.getTouchSlop() >> 8))}).invoke((Object) null, new Object[]{obj4}));
                                                            try {
                                                                throw null;
                                                            } catch (Throwable th8) {
                                                                throw th8;
                                                            }
                                                        } catch (Throwable th9) {
                                                            Throwable cause12 = th9.getCause();
                                                            if (cause12 != null) {
                                                                throw cause12;
                                                            }
                                                            throw th9;
                                                        }
                                                    }
                                                }
                                                try {
                                                    if (((Boolean) ((Class) getCode.CancelReason(TextUtils.lastIndexOf("", '0', 0) + 43, View.MeasureSpec.makeMeasureSpec(0, 0) + 684, (char) (TextUtils.indexOf("", '0', 0) + 1))).getMethod("isUsed", (Class[]) null).invoke(obj4, (Object[]) null)).booleanValue()) {
                                                        try {
                                                            try {
                                                                ((Class) getCode.CancelReason(42 - View.MeasureSpec.makeMeasureSpec(0, 0), 755 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (48 - AndroidCharacter.getMirror('0')))).getField(WebComponentsConstants.CLEAR).set(invoke, ((Class) getCode.CancelReason(62 - TextUtils.indexOf("", "", 0, 0), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 11026, (char) (30574 - ExpandableListView.getPackedPositionType(0)))).getMethod("BuildConfig", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(49 - TextUtils.getOffsetAfter("", 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 11088, (char) (1 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)}));
                                                            } catch (Throwable th10) {
                                                                if (cause4 != null) {
                                                                    throw cause4;
                                                                }
                                                                throw th10;
                                                            }
                                                        } finally {
                                                            cause4 = th10.getCause();
                                                            if (cause4 != null) {
                                                                throw cause4;
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        if (!(((Boolean) ((Class) getCode.CancelReason(TextUtils.getOffsetBefore("", 0) + 42, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 683, (char) TextUtils.getCapsMode("", 0, 0))).getMethod("retry", (Class[]) null).invoke(obj4, (Object[]) null)).booleanValue())) {
                                                            i11 = 0;
                                                        } else {
                                                            int i17 = ClientDeviceConfigListenerNotFoundException + 21;
                                                            fromCode = i17 % 128;
                                                            int i18 = i17 % 2;
                                                            try {
                                                                try {
                                                                    i11 = 0;
                                                                    ((Class) getCode.CancelReason((ViewConfiguration.getScrollBarSize() >> 8) + 42, 756 - Color.alpha(0), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)))).getField("getCustomFields").set(invoke, ((Class) getCode.CancelReason(37 - TextUtils.lastIndexOf("", '0', 0, 0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 3440, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 36895))).getMethod("CancelReason", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 50, 11089 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)}));
                                                                } catch (Throwable th11) {
                                                                    if (cause3 != null) {
                                                                        throw cause3;
                                                                    }
                                                                    throw th11;
                                                                }
                                                            } finally {
                                                                cause3 = th11.getCause();
                                                                if (cause3 != null) {
                                                                    throw cause3;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            if ((((Boolean) ((Class) getCode.CancelReason(42 - KeyEvent.getDeadChar(i11, i11), (ViewConfiguration.getLongPressTimeout() >> 16) + 684, (char) (TextUtils.lastIndexOf("", '0') + 1))).getMethod("getApplicationContext", (Class[]) null).invoke(obj4, (Object[]) null)).booleanValue() ? 30 : 'b') == 30) {
                                                                try {
                                                                    Object invoke3 = ((Class) getCode.CancelReason((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 49, TextUtils.lastIndexOf("", '0') + 11090, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                                                                    try {
                                                                        try {
                                                                            Object[] objArr4 = new Object[2];
                                                                            objArr4[1] = ((Class) getCode.CancelReason((ViewConfiguration.getScrollDefaultDelay() >> 16) + 42, View.resolveSizeAndState(0, 0, 0) + 684, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) - 1))).getMethod("onStopped", (Class[]) null).invoke(obj4, (Object[]) null);
                                                                            objArr4[0] = invoke3;
                                                                            ((Class) getCode.CancelReason(TextUtils.getOffsetBefore("", 0) + 42, TextUtils.getOffsetBefore("", 0) + 756, (char) (-1 - TextUtils.indexOf("", '0', 0)))).getField("keySet").set(invoke, ((Class) getCode.CancelReason((ViewConfiguration.getLongPressTimeout() >> 16) + 42, TextUtils.getOffsetBefore("", 0) + 3398, (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 33172))).getMethod("getCode", new Class[]{Context.class, String.class}).invoke((Object) null, objArr4));
                                                                        } catch (Throwable th12) {
                                                                            if (cause2 != null) {
                                                                                throw cause2;
                                                                            }
                                                                            throw th12;
                                                                        }
                                                                    } finally {
                                                                        cause2 = th12.getCause();
                                                                        if (cause2 != null) {
                                                                            throw cause2;
                                                                        }
                                                                    }
                                                                } finally {
                                                                    Throwable cause13 = th.getCause();
                                                                    if (cause13 != null) {
                                                                        throw cause13;
                                                                    }
                                                                }
                                                            }
                                                            try {
                                                                valueOf(handler, "devicedata.root", ((Long) ((Class) getCode.CancelReason(63 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), 11027 - (ViewConfiguration.getTapTimeout() >> 16), (char) (30574 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue());
                                                                valueOf$5ed053c0(obj3, str, obj4);
                                                            } catch (Throwable th13) {
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th13;
                                                            }
                                                        } finally {
                                                            cause = th13.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                        }
                                                    } finally {
                                                        Throwable cause14 = th.getCause();
                                                        if (cause14 != null) {
                                                            throw cause14;
                                                        }
                                                    }
                                                } finally {
                                                    Throwable cause15 = th.getCause();
                                                    if (cause15 != null) {
                                                        throw cause15;
                                                    }
                                                }
                                            } finally {
                                                Throwable cause16 = th.getCause();
                                                if (cause16 != null) {
                                                    throw cause16;
                                                }
                                            }
                                        } finally {
                                            Throwable cause17 = th.getCause();
                                            if (cause17 != null) {
                                                throw cause17;
                                            }
                                        }
                                    } finally {
                                        Throwable cause18 = th.getCause();
                                        if (cause18 != null) {
                                            throw cause18;
                                        }
                                    }
                                } finally {
                                    Throwable cause19 = th.getCause();
                                    if (cause19 != null) {
                                        throw cause19;
                                    }
                                }
                            } finally {
                                Throwable cause20 = th.getCause();
                                if (cause20 != null) {
                                    throw cause20;
                                }
                            }
                        } finally {
                            Throwable cause21 = th.getCause();
                            if (cause21 != null) {
                                throw cause21;
                            }
                        }
                    } finally {
                        Throwable cause22 = th.getCause();
                        if (cause22 != null) {
                            throw cause22;
                        }
                    }
                } finally {
                    Throwable cause23 = th.getCause();
                    if (cause23 != null) {
                        throw cause23;
                    }
                }
            } finally {
                Throwable cause24 = th.getCause();
                if (cause24 != null) {
                    throw cause24;
                }
            }
        } finally {
            Throwable cause25 = th.getCause();
            if (cause25 != null) {
                throw cause25;
            }
        }
    }

    private void valueOf$387b276b(Handler handler, Object obj, int i10, String str, Object obj2) throws PackageManager.NameNotFoundException, SocketException {
        synchronized (((Class) getCode.CancelReason(Gravity.getAbsoluteGravity(0, 0) + 30, 726 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) KeyEvent.normalizeMetaState(0))).getField("CancelReason").get(obj)) {
            values$387b276b(handler, obj, i10, str, obj2);
        }
    }

    private static void valueOf$5ed053c0(Object obj, String str, Object obj2) {
        synchronized (((Class) getCode.CancelReason(33 - TextUtils.indexOf("", "", 0), TextUtils.getOffsetBefore("", 0), (char) (29441 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))))).getField("valueOf").get((Object) null)) {
            BuildConfig$5ed053c0(obj, str, obj2);
        }
    }

    private static void values$109345f6(Object obj, Object obj2) {
        Throwable cause;
        boolean z10;
        Throwable cause2;
        Throwable cause3;
        Throwable cause4;
        Throwable cause5;
        Throwable cause6;
        Throwable cause7;
        Throwable cause8;
        char c10;
        Throwable cause9;
        Throwable cause10;
        Throwable cause11;
        Object obj3 = obj2;
        try {
            Object invoke = ((Class) getCode.CancelReason((ViewConfiguration.getDoubleTapTimeout() >> 16) + 30, 726 - TextUtils.getOffsetAfter("", 0), (char) (Color.rgb(0, 0, 0) + Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE))).getMethod("getCustomFields", (Class[]) null).invoke(obj, (Object[]) null);
            try {
                Object[] objArr = new Object[2];
                objArr[1] = "Start collecting fingerprint data";
                Boolean bool = Boolean.FALSE;
                objArr[0] = bool;
                Class cls = Boolean.TYPE;
                ((Class) getCode.CancelReason(41 - KeyEvent.normalizeMetaState(0), 10024 - TextUtils.getOffsetBefore("", 0), (char) (12277 - MotionEvent.axisFromString("")))).getMethod("CancelReason", new Class[]{cls, String.class}).invoke((Object) null, objArr);
                try {
                    if (((Boolean) ((Class) getCode.CancelReason(TextUtils.indexOf("", "", 0, 0) + 42, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 684, (char) (-1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))))).getMethod("getId", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue() && ((Class) getCode.CancelReason(47 - ExpandableListView.getPackedPositionChild(0), 798 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) KeyEvent.getDeadChar(0, 0))).getField("getMessage").get(invoke) == null) {
                        try {
                            ((Class) getCode.CancelReason(((Process.getThreadPriority(0) + 20) >> 6) + 48, TextUtils.lastIndexOf("", '0', 0, 0) + 799, (char) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1))).getField("getMessage").set(invoke, ((Class) getCode.CancelReason((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 28, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 2906, (char) (1 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))))).getMethod("BuildConfig", (Class[]) null).invoke((Object) null, (Object[]) null));
                        } catch (Throwable th2) {
                            Throwable cause12 = th2.getCause();
                            if (cause12 != null) {
                                throw cause12;
                            }
                            throw th2;
                        }
                    }
                    try {
                        if (((Boolean) ((Class) getCode.CancelReason((ViewConfiguration.getTouchSlop() >> 8) + 42, 684 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)))).getMethod("getRunAttemptCount", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue()) {
                            try {
                                try {
                                    ((Class) getCode.CancelReason((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 47, 798 - TextUtils.getOffsetAfter("", 0), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)))).getField("values").set(invoke, ((Class) getCode.CancelReason((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 31, (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 1839, (char) (KeyEvent.getMaxKeyCode() >> 16))).getMethod("getCode", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason((ViewConfiguration.getDoubleTapTimeout() >> 16) + 49, 11088 - Process.getGidForName(""), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)}));
                                } catch (Throwable th3) {
                                    if (cause11 != null) {
                                        throw cause11;
                                    }
                                    throw th3;
                                }
                            } finally {
                                cause11 = th3.getCause();
                                if (cause11 != null) {
                                    throw cause11;
                                }
                            }
                        }
                        try {
                            if (((Boolean) ((Class) getCode.CancelReason('Z' - AndroidCharacter.getMirror('0'), TextUtils.getOffsetAfter("", 0) + 684, (char) (1 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))))).getMethod("Worker$Result", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue()) {
                                try {
                                    try {
                                        ((Class) getCode.CancelReason((ViewConfiguration.getDoubleTapTimeout() >> 16) + 48, 798 - TextUtils.getTrimmedLength(""), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16))).getField("CancelReason").set(invoke, ((Class) getCode.CancelReason(View.resolveSize(0, 0) + 37, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 1619, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1))).getMethod("valueOf", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(50 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 11089 - View.getDefaultSize(0, 0), (char) ExpandableListView.getPackedPositionType(0))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)}));
                                    } catch (Throwable th4) {
                                        if (cause10 != null) {
                                            throw cause10;
                                        }
                                        throw th4;
                                    }
                                } finally {
                                    cause10 = th4.getCause();
                                    if (cause10 != null) {
                                        throw cause10;
                                    }
                                }
                            }
                            try {
                                if (((Boolean) ((Class) getCode.CancelReason(42 - Color.blue(0), ((Process.getThreadPriority(0) + 20) >> 6) + 684, (char) Color.blue(0))).getMethod("getOutputData", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue()) {
                                    try {
                                        if (((Boolean) ((Class) getCode.CancelReason(64 - View.MeasureSpec.getSize(0), 10065 - Color.green(0), (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 14514))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)).booleanValue()) {
                                            c10 = 9;
                                        } else {
                                            c10 = 6;
                                        }
                                        if (c10 == 9) {
                                            int i10 = fromCode + 59;
                                            ClientDeviceConfigListenerNotFoundException = i10 % 128;
                                            int i11 = i10 % 2;
                                            try {
                                                try {
                                                    ((Class) getCode.CancelReason((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 48, 799 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) TextUtils.getOffsetBefore("", 0))).getField("valueOf").set(invoke, ((Class) getCode.CancelReason(31 - (ViewConfiguration.getJumpTapTimeout() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 2360, (char) (62289 - View.MeasureSpec.getMode(0)))).getMethod("values", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(TextUtils.getOffsetBefore("", 0) + 49, 11090 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) TextUtils.getCapsMode("", 0, 0))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)}));
                                                } catch (Throwable th5) {
                                                    if (cause9 != null) {
                                                        throw cause9;
                                                    }
                                                    throw th5;
                                                }
                                            } finally {
                                                cause9 = th5.getCause();
                                                if (cause9 != null) {
                                                    throw cause9;
                                                }
                                            }
                                        }
                                    } finally {
                                        Throwable cause13 = th.getCause();
                                        if (cause13 != null) {
                                            throw cause13;
                                        }
                                    }
                                }
                                try {
                                    if (((Boolean) ((Class) getCode.CancelReason((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 42, 683 - ExpandableListView.getPackedPositionChild(0), (char) (ViewConfiguration.getWindowTouchSlop() >> 8))).getMethod("Worker$Result$Retry", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue()) {
                                        try {
                                            try {
                                                ((Class) getCode.CancelReason(47 - ExpandableListView.getPackedPositionChild(0), 798 - View.MeasureSpec.getMode(0), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16))).getField("getCode").set(invoke, ((Class) getCode.CancelReason(37 - (ViewConfiguration.getWindowTouchSlop() >> 8), View.MeasureSpec.makeMeasureSpec(0, 0) + 2197, (char) (-1 - TextUtils.indexOf("", '0', 0, 0)))).getMethod("CancelReason", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(49 - TextUtils.getTrimmedLength(""), 11089 - TextUtils.getOffsetBefore("", 0), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)}));
                                            } catch (Throwable th6) {
                                                if (cause8 != null) {
                                                    throw cause8;
                                                }
                                                throw th6;
                                            }
                                        } finally {
                                            cause8 = th6.getCause();
                                            if (cause8 != null) {
                                                throw cause8;
                                            }
                                        }
                                    }
                                    try {
                                        if (((Boolean) ((Class) getCode.CancelReason(42 - (Process.myPid() >> 22), 684 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (-1 - Process.getGidForName("")))).getMethod("GeoComplyClientGeolocationCancellationListener", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue()) {
                                            try {
                                                if (((Boolean) ((Class) getCode.CancelReason(ExpandableListView.getPackedPositionGroup(0) + 42, (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 683, (char) (ViewConfiguration.getWindowTouchSlop() >> 8))).getMethod("onGeolocationCancellationFinished", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue()) {
                                                    try {
                                                        Object invoke2 = ((Class) getCode.CancelReason(TextUtils.indexOf("", "", 0) + 49, TextUtils.indexOf("", '0', 0, 0) + 11090, (char) (-1 - TextUtils.lastIndexOf("", '0', 0, 0)))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                                                        try {
                                                            Object[] objArr2 = new Object[2];
                                                            objArr2[1] = Boolean.TRUE;
                                                            objArr2[0] = invoke2;
                                                            ((Class) getCode.CancelReason(TextUtils.indexOf("", '0', 0) + 49, 798 - Color.alpha(0), (char) TextUtils.getOffsetBefore("", 0))).getField("BuildConfig").set(invoke, ((Class) getCode.CancelReason(29 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), KeyEvent.getDeadChar(0, 0) + 1954, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 43762))).getMethod("CancelReason", new Class[]{Context.class, cls}).invoke((Object) null, objArr2));
                                                        } catch (Throwable th7) {
                                                            if (cause7 != null) {
                                                                throw cause7;
                                                            }
                                                            throw th7;
                                                        }
                                                    } finally {
                                                        cause7 = th7.getCause();
                                                        if (cause7 != null) {
                                                            throw cause7;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Object invoke3 = ((Class) getCode.CancelReason(Color.green(0) + 49, ExpandableListView.getPackedPositionGroup(0) + 11089, (char) Color.argb(0, 0, 0, 0))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                                                        try {
                                                            Object[] objArr3 = new Object[2];
                                                            objArr3[1] = bool;
                                                            objArr3[0] = invoke3;
                                                            ((Class) getCode.CancelReason(48 - Color.argb(0, 0, 0, 0), Color.argb(0, 0, 0, 0) + 798, (char) View.combineMeasuredStates(0, 0))).getField("BuildConfig").set(invoke, ((Class) getCode.CancelReason(Color.rgb(0, 0, 0) + 16777244, 1953 - TextUtils.indexOf("", '0'), (char) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 43761))).getMethod("CancelReason", new Class[]{Context.class, cls}).invoke((Object) null, objArr3));
                                                            int i12 = ClientDeviceConfigListenerNotFoundException + 95;
                                                            fromCode = i12 % 128;
                                                            int i13 = i12 % 2;
                                                        } catch (Throwable th8) {
                                                            if (cause6 != null) {
                                                                throw cause6;
                                                            }
                                                            throw th8;
                                                        }
                                                    } finally {
                                                        cause6 = th8.getCause();
                                                        if (cause6 != null) {
                                                            throw cause6;
                                                        }
                                                    }
                                                }
                                            } finally {
                                                Throwable cause14 = th.getCause();
                                                if (cause14 != null) {
                                                    throw cause14;
                                                }
                                            }
                                        }
                                        try {
                                            if (((Boolean) ((Class) getCode.CancelReason(TextUtils.getTrimmedLength("") + 42, 684 - ExpandableListView.getPackedPositionGroup(0), (char) KeyEvent.getDeadChar(0, 0))).getMethod("getBooleanArray", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue()) {
                                                int i14 = fromCode + 123;
                                                ClientDeviceConfigListenerNotFoundException = i14 % 128;
                                                int i15 = i14 % 2;
                                                try {
                                                    ((Class) getCode.CancelReason(Process.getGidForName("") + 49, 798 - TextUtils.indexOf("", "", 0), (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))))).getField("put").set(invoke, ((Class) getCode.CancelReason(48 - (ViewConfiguration.getScrollBarSize() >> 8), 2521 - View.resolveSize(0, 0), (char) Color.argb(0, 0, 0, 0))).getMethod("valueOf", (Class[]) null).invoke((Object) null, (Object[]) null));
                                                } catch (Throwable th9) {
                                                    Throwable cause15 = th9.getCause();
                                                    if (cause15 != null) {
                                                        throw cause15;
                                                    }
                                                    throw th9;
                                                }
                                            }
                                            try {
                                                if (((Boolean) ((Class) getCode.CancelReason(41 - TextUtils.indexOf("", '0'), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 683, (char) (ViewConfiguration.getFadingEdgeLength() >> 16))).getMethod("putFloatArray", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue()) {
                                                    int i16 = fromCode + 121;
                                                    ClientDeviceConfigListenerNotFoundException = i16 % 128;
                                                    if (i16 % 2 == 0) {
                                                        try {
                                                            try {
                                                                ((Class) getCode.CancelReason(48 - ExpandableListView.getPackedPositionType(0), 798 - (Process.myTid() >> 22), (char) (TextUtils.indexOf("", '0', 0, 0) + 1))).getField("ClientDeviceConfigListenerNotFoundException").set(invoke, ((Class) getCode.CancelReason(Color.argb(0, 0, 0, 0) + 28, 2302 - (KeyEvent.getMaxKeyCode() >> 16), (char) ((Process.getThreadPriority(0) + 20) >> 6))).getMethod("BuildConfig", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(49 - Color.argb(0, 0, 0, 0), 11089 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) TextUtils.getOffsetBefore("", 0))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)}));
                                                                try {
                                                                    int i17 = 75 / 0;
                                                                } catch (Throwable th10) {
                                                                    throw th10;
                                                                }
                                                            } catch (Throwable th11) {
                                                                if (cause5 != null) {
                                                                    throw cause5;
                                                                }
                                                                throw th11;
                                                            }
                                                        } finally {
                                                            cause5 = th11.getCause();
                                                            if (cause5 != null) {
                                                                throw cause5;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            try {
                                                                ((Class) getCode.CancelReason((ViewConfiguration.getKeyRepeatDelay() >> 16) + 48, 799 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1))).getField("ClientDeviceConfigListenerNotFoundException").set(invoke, ((Class) getCode.CancelReason(28 - TextUtils.getTrimmedLength(""), 2301 - TextUtils.indexOf("", '0'), (char) (MotionEvent.axisFromString("") + 1))).getMethod("BuildConfig", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(49 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getWindowTouchSlop() >> 8) + 11089, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)}));
                                                            } catch (Throwable th12) {
                                                                if (cause4 != null) {
                                                                    throw cause4;
                                                                }
                                                                throw th12;
                                                            }
                                                        } finally {
                                                            cause4 = th12.getCause();
                                                            if (cause4 != null) {
                                                                throw cause4;
                                                            }
                                                        }
                                                    }
                                                }
                                                try {
                                                    if (((Boolean) ((Class) getCode.CancelReason(ExpandableListView.getPackedPositionChild(0) + 43, (ViewConfiguration.getEdgeSlop() >> 16) + 684, (char) Color.blue(0))).getMethod("DataCloneable", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue()) {
                                                        int i18 = fromCode + 119;
                                                        ClientDeviceConfigListenerNotFoundException = i18 % 128;
                                                        if (i18 % 2 == 0) {
                                                            z10 = false;
                                                        } else {
                                                            z10 = true;
                                                        }
                                                        if (z10) {
                                                            try {
                                                                try {
                                                                    ((Class) getCode.CancelReason(TextUtils.lastIndexOf("", '0', 0, 0) + 49, 798 - TextUtils.indexOf("", "", 0), (char) View.MeasureSpec.getSize(0))).getField("CustomFields").set(invoke, ((Class) getCode.CancelReason((ViewConfiguration.getPressedStateDuration() >> 16) + 43, 3071 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (Color.red(0) + 57283))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{Boolean.valueOf(((Boolean) ((Class) getCode.CancelReason(Color.green(0) + 42, 683 - TextUtils.lastIndexOf("", '0', 0), (char) (ViewConfiguration.getPressedStateDuration() >> 16))).getMethod("putAll", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue())}));
                                                                } catch (Throwable th13) {
                                                                    if (cause3 != null) {
                                                                        throw cause3;
                                                                    }
                                                                    throw th13;
                                                                }
                                                            } finally {
                                                                cause3 = th13.getCause();
                                                                if (cause3 != null) {
                                                                    throw cause3;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                try {
                                                                    ((Class) getCode.CancelReason(48 - (ViewConfiguration.getDoubleTapTimeout() >> 16), TextUtils.indexOf("", '0', 0) + 799, (char) ExpandableListView.getPackedPositionType(0))).getField("CustomFields").set(invoke, ((Class) getCode.CancelReason(43 - KeyEvent.keyCodeFromString(""), Gravity.getAbsoluteGravity(0, 0) + 3071, (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 57283))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{Boolean.valueOf(((Boolean) ((Class) getCode.CancelReason(42 - View.getDefaultSize(0, 0), 683 - MotionEvent.axisFromString(""), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16))).getMethod("putAll", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue())}));
                                                                    try {
                                                                        int i19 = 70 / 0;
                                                                    } catch (Throwable th14) {
                                                                        throw th14;
                                                                    }
                                                                } catch (Throwable th15) {
                                                                    if (cause2 != null) {
                                                                        throw cause2;
                                                                    }
                                                                    throw th15;
                                                                }
                                                            } finally {
                                                                cause2 = th15.getCause();
                                                                if (cause2 != null) {
                                                                    throw cause2;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        if (((Boolean) ((Class) getCode.CancelReason(Color.argb(0, 0, 0, 0) + 42, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 683, (char) (-1 - TextUtils.lastIndexOf("", '0', 0, 0)))).getMethod("WorkSpec", (Class[]) null).invoke(obj3, (Object[]) null)).booleanValue()) {
                                                            int i20 = ClientDeviceConfigListenerNotFoundException + 1;
                                                            fromCode = i20 % 128;
                                                            int i21 = i20 % 2;
                                                            try {
                                                                try {
                                                                    ((Class) getCode.CancelReason((Process.myPid() >> 22) + 48, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 798, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16))).getField("fromCode").set(invoke, ((Class) getCode.CancelReason(TextUtils.getOffsetAfter("", 0) + 30, (ViewConfiguration.getTouchSlop() >> 8) + 2330, (char) (Color.rgb(0, 0, 0) + Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE))).getMethod("BuildConfig", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(49 - TextUtils.getOffsetAfter("", 0), TextUtils.indexOf("", '0') + 11090, (char) (ViewConfiguration.getScrollBarSize() >> 8))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)}));
                                                                } catch (Throwable th16) {
                                                                    if (cause != null) {
                                                                        throw cause;
                                                                    }
                                                                    throw th16;
                                                                }
                                                            } finally {
                                                                cause = th16.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                            }
                                                        }
                                                    } finally {
                                                        Throwable cause16 = th.getCause();
                                                        if (cause16 != null) {
                                                            throw cause16;
                                                        }
                                                    }
                                                } finally {
                                                    Throwable cause17 = th.getCause();
                                                    if (cause17 != null) {
                                                        throw cause17;
                                                    }
                                                }
                                            } finally {
                                                Throwable cause18 = th.getCause();
                                                if (cause18 != null) {
                                                    throw cause18;
                                                }
                                            }
                                        } finally {
                                            Throwable cause19 = th.getCause();
                                            if (cause19 != null) {
                                                throw cause19;
                                            }
                                        }
                                    } finally {
                                        Throwable cause20 = th.getCause();
                                        if (cause20 != null) {
                                            throw cause20;
                                        }
                                    }
                                } finally {
                                    Throwable cause21 = th.getCause();
                                    if (cause21 != null) {
                                        throw cause21;
                                    }
                                }
                            } finally {
                                Throwable cause22 = th.getCause();
                                if (cause22 != null) {
                                    throw cause22;
                                }
                            }
                        } finally {
                            Throwable cause23 = th.getCause();
                            if (cause23 != null) {
                                throw cause23;
                            }
                        }
                    } finally {
                        Throwable cause24 = th.getCause();
                        if (cause24 != null) {
                            throw cause24;
                        }
                    }
                } finally {
                    Throwable cause25 = th.getCause();
                    if (cause25 != null) {
                        throw cause25;
                    }
                }
            } finally {
                Throwable cause26 = th.getCause();
                if (cause26 != null) {
                    throw cause26;
                }
            }
        } finally {
            Throwable cause27 = th.getCause();
            if (cause27 != null) {
                throw cause27;
            }
        }
    }

    private void values$387b276b(Handler handler, Object obj, int i10, String str, Object obj2) throws PackageManager.NameNotFoundException, SocketException {
        int i11 = ClientDeviceConfigListenerNotFoundException + 115;
        fromCode = i11 % 128;
        int i12 = i11 % 2;
        getCode$387b276b(handler, obj, i10, str, obj2);
        getCode$214bdd90(handler, obj, str, obj2);
        values$109345f6(obj, obj2);
        int i13 = fromCode + 63;
        ClientDeviceConfigListenerNotFoundException = i13 % 128;
        int i14 = i13 % 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v32, resolved type: java.lang.reflect.Method} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v45, resolved type: com.geocomply.internal.DependenciesNotFoundException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v46, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v47, resolved type: com.geocomply.internal.DependenciesNotFoundException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v48, resolved type: com.geocomply.internal.DependenciesNotFoundException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v49, resolved type: long} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x011e A[Catch:{ all -> 0x0125, all -> 0x00fe, Exception -> 0x0133 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x011f A[Catch:{ all -> 0x0125, all -> 0x00fe, Exception -> 0x0133 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object valueOf(java.lang.Object... r24) {
        /*
            r23 = this;
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.String r3 = "values"
            java.lang.String r4 = ""
            int r0 = fromCode
            int r0 = r0 + 13
            int r5 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r5
            r5 = 2
            int r0 = r0 % r5
            r6 = 0
            r0 = r24[r6]
            r13 = r0
            android.os.Handler r13 = (android.os.Handler) r13
            r14 = r23
            java.lang.ref.WeakReference<java.lang.Object> r0 = r14.valueOf
            java.lang.Object r15 = r0.get()
            r12 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r4, r12, r6, r6)     // Catch:{ all -> 0x01f8 }
            int r0 = r0 + 63
            int r7 = android.graphics.ImageFormat.getBitsPerPixel(r6)     // Catch:{ all -> 0x01f8 }
            int r7 = 11026 - r7
            int r8 = android.view.View.MeasureSpec.getMode(r6)     // Catch:{ all -> 0x01f8 }
            int r8 = r8 + 30574
            char r8 = (char) r8     // Catch:{ all -> 0x01f8 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r8)     // Catch:{ all -> 0x01f8 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01f8 }
            java.lang.String r7 = "init"
            r11 = 0
            java.lang.reflect.Method r0 = r0.getMethod(r7, r11)     // Catch:{ all -> 0x01f8 }
            java.lang.Object r0 = r0.invoke(r11, r11)     // Catch:{ all -> 0x01f8 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x01f8 }
            long r9 = r0.longValue()     // Catch:{ all -> 0x01f8 }
            r8 = 1
            r0 = r24[r8]     // Catch:{ Exception -> 0x0135 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ Exception -> 0x0135 }
            int r0 = r0.intValue()     // Catch:{ Exception -> 0x0135 }
            r7 = r24[r5]     // Catch:{ Exception -> 0x0135 }
            r16 = r7
            java.lang.String r16 = (java.lang.String) r16     // Catch:{ Exception -> 0x0135 }
            long r17 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0125 }
            r19 = 0
            int r7 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            int r7 = 31 - r7
            int r17 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0125 }
            int r8 = r17 >> 16
            int r8 = r8 + 726
            int r17 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0125 }
            int r12 = r17 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x0125 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r12)     // Catch:{ all -> 0x0125 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0125 }
            java.lang.String r8 = "valueOf"
            java.lang.reflect.Method r7 = r7.getMethod(r8, r11)     // Catch:{ all -> 0x0125 }
            java.lang.Object r7 = r7.invoke(r15, r11)     // Catch:{ all -> 0x0125 }
            java.lang.ref.Reference r7 = (java.lang.ref.Reference) r7     // Catch:{ all -> 0x0125 }
            java.lang.Object r12 = r7.get()     // Catch:{ Exception -> 0x0135 }
            r7 = r23
            r5 = 1
            r8 = r13
            r21 = r9
            r9 = r15
            r10 = r0
            r11 = r16
            r0 = r12
            r7.valueOf$387b276b(r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x0120 }
            java.lang.String r7 = "Collect device info successfully"
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x0112 }
            r8[r6] = r7     // Catch:{ all -> 0x0112 }
            r7 = 0
            float r9 = android.util.TypedValue.complexToFraction(r6, r7, r7)     // Catch:{ all -> 0x0112 }
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            int r7 = r7 + 41
            int r9 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0112 }
            int r9 = r9 >> 16
            int r9 = r9 + 10024
            r10 = 48
            int r11 = android.text.TextUtils.lastIndexOf(r4, r10, r6, r6)     // Catch:{ all -> 0x010d }
            int r11 = r11 + 12279
            char r11 = (char) r11     // Catch:{ all -> 0x010d }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r9, r11)     // Catch:{ all -> 0x010d }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x010d }
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch:{ all -> 0x010d }
            r9[r6] = r2     // Catch:{ all -> 0x010d }
            java.lang.reflect.Method r7 = r7.getMethod(r3, r9)     // Catch:{ all -> 0x010d }
            r9 = 0
            r7.invoke(r9, r8)     // Catch:{ all -> 0x0109 }
            int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x00fe }
            int r7 = r7 >> 24
            int r7 = 42 - r7
            int r8 = android.text.TextUtils.indexOf(r4, r10, r6)     // Catch:{ all -> 0x00fe }
            int r8 = r8 + 685
            r11 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r12 = android.graphics.Color.rgb(r6, r6, r6)     // Catch:{ all -> 0x00fe }
            int r11 = r11 - r12
            char r11 = (char) r11     // Catch:{ all -> 0x00fe }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r11)     // Catch:{ all -> 0x00fe }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x00fe }
            java.lang.String r8 = "ILogger$Level"
            java.lang.reflect.Method r7 = r7.getMethod(r8, r9)     // Catch:{ all -> 0x00fe }
            java.lang.Object r0 = r7.invoke(r0, r9)     // Catch:{ all -> 0x00fe }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x00fe }
            int r0 = r0.intValue()     // Catch:{ all -> 0x00fe }
            r7 = r21
            BuildConfig$7d6744e3(r15, r13, r7, r0)     // Catch:{ Exception -> 0x0133 }
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0133 }
            return r0
        L_0x00fe:
            r0 = move-exception
            r7 = r21
            java.lang.Throwable r11 = r0.getCause()     // Catch:{ Exception -> 0x0133 }
            if (r11 == 0) goto L_0x0108
            throw r11     // Catch:{ Exception -> 0x0133 }
        L_0x0108:
            throw r0     // Catch:{ Exception -> 0x0133 }
        L_0x0109:
            r0 = move-exception
            r7 = r21
            goto L_0x0118
        L_0x010d:
            r0 = move-exception
            r7 = r21
            r9 = 0
            goto L_0x0118
        L_0x0112:
            r0 = move-exception
            r7 = r21
            r9 = 0
            r10 = 48
        L_0x0118:
            java.lang.Throwable r11 = r0.getCause()     // Catch:{ Exception -> 0x0133 }
            if (r11 == 0) goto L_0x011f
            throw r11     // Catch:{ Exception -> 0x0133 }
        L_0x011f:
            throw r0     // Catch:{ Exception -> 0x0133 }
        L_0x0120:
            r0 = move-exception
            r7 = r21
            r9 = 0
            goto L_0x0139
        L_0x0125:
            r0 = move-exception
            r7 = r9
            r9 = r11
            r5 = 1
            r10 = 48
            java.lang.Throwable r11 = r0.getCause()     // Catch:{ Exception -> 0x0133 }
            if (r11 == 0) goto L_0x0132
            throw r11     // Catch:{ Exception -> 0x0133 }
        L_0x0132:
            throw r0     // Catch:{ Exception -> 0x0133 }
        L_0x0133:
            r0 = move-exception
            goto L_0x013b
        L_0x0135:
            r0 = move-exception
            r7 = r9
            r9 = r11
            r5 = 1
        L_0x0139:
            r10 = 48
        L_0x013b:
            java.lang.String r11 = "Collect device info failure. An exception while checking device asynchronously. Details: {0}"
            java.lang.Object[] r12 = new java.lang.Object[r5]
            java.lang.String r16 = r0.getMessage()
            r12[r6] = r16
            r10 = 4
            java.lang.Object[] r9 = new java.lang.Object[r10]     // Catch:{ all -> 0x01ef }
            r16 = 3
            r9[r16] = r12     // Catch:{ all -> 0x01ef }
            r12 = 2
            r9[r12] = r11     // Catch:{ all -> 0x01ef }
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x01ef }
            r9[r5] = r11     // Catch:{ all -> 0x01ef }
            r9[r6] = r0     // Catch:{ all -> 0x01ef }
            int r0 = android.graphics.Color.green(r6)     // Catch:{ all -> 0x01ef }
            int r0 = r0 + 41
            r11 = 16787240(0x1002728, float:2.353798E-38)
            int r12 = android.graphics.Color.rgb(r6, r6, r6)     // Catch:{ all -> 0x01ef }
            int r12 = r12 + r11
            int r11 = android.os.Process.myPid()     // Catch:{ all -> 0x01ef }
            int r11 = r11 >> 22
            int r11 = 12278 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x01ef }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r12, r11)     // Catch:{ all -> 0x01ef }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01ef }
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x01ef }
            java.lang.Class<java.lang.Throwable> r12 = java.lang.Throwable.class
            r11[r6] = r12     // Catch:{ all -> 0x01ef }
            java.lang.Class r12 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x01ef }
            r11[r5] = r12     // Catch:{ all -> 0x01ef }
            r12 = 2
            r11[r12] = r2     // Catch:{ all -> 0x01ef }
            r11[r16] = r1     // Catch:{ all -> 0x01ef }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r11)     // Catch:{ all -> 0x01ef }
            r11 = 0
            r0.invoke(r11, r9)     // Catch:{ all -> 0x01ef }
            r0 = 15000(0x3a98, float:2.102E-41)
            BuildConfig$7d6744e3(r15, r13, r7, r0)     // Catch:{ Exception -> 0x018f }
            goto L_0x01d9
        L_0x018f:
            r0 = move-exception
            r7 = r0
            java.lang.String r0 = "Unexpected exception in data collection task"
            java.lang.Object[] r8 = new java.lang.Object[r6]
            java.lang.Object[] r9 = new java.lang.Object[r10]     // Catch:{ all -> 0x01e6 }
            r9[r16] = r8     // Catch:{ all -> 0x01e6 }
            r8 = 2
            r9[r8] = r0     // Catch:{ all -> 0x01e6 }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x01e6 }
            r9[r5] = r0     // Catch:{ all -> 0x01e6 }
            r9[r6] = r7     // Catch:{ all -> 0x01e6 }
            r7 = 48
            int r0 = android.text.TextUtils.indexOf(r4, r7)     // Catch:{ all -> 0x01e6 }
            int r0 = r0 + 42
            int r4 = android.text.TextUtils.getTrimmedLength(r4)     // Catch:{ all -> 0x01e6 }
            int r4 = 10024 - r4
            int r7 = android.graphics.Color.alpha(r6)     // Catch:{ all -> 0x01e6 }
            int r7 = r7 + 12278
            char r7 = (char) r7     // Catch:{ all -> 0x01e6 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r7)     // Catch:{ all -> 0x01e6 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01e6 }
            java.lang.Class[] r4 = new java.lang.Class[r10]     // Catch:{ all -> 0x01e6 }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r4[r6] = r7     // Catch:{ all -> 0x01e6 }
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x01e6 }
            r4[r5] = r6     // Catch:{ all -> 0x01e6 }
            r5 = 2
            r4[r5] = r2     // Catch:{ all -> 0x01e6 }
            r4[r16] = r1     // Catch:{ all -> 0x01e6 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x01e6 }
            r1 = 0
            r0.invoke(r1, r9)     // Catch:{ all -> 0x01e6 }
            r0 = 116(0x74, float:1.63E-43)
            r13.sendEmptyMessage(r0)
        L_0x01d9:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            int r1 = ClientDeviceConfigListenerNotFoundException
            int r1 = r1 + 49
            int r2 = r1 % 128
            fromCode = r2
            r2 = 2
            int r1 = r1 % r2
            return r0
        L_0x01e6:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01ee
            throw r1
        L_0x01ee:
            throw r0
        L_0x01ef:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01f7
            throw r1
        L_0x01f7:
            throw r0
        L_0x01f8:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0200
            throw r1
        L_0x0200:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.DependenciesNotFoundException.valueOf(java.lang.Object[]):java.lang.Object");
    }

    private static void valueOf(Handler handler, String str, long j10) {
        int i10 = fromCode + 31;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        int i11 = i10 % 2;
        try {
            Object[] objArr = new Object[3];
            objArr[2] = Long.valueOf(j10);
            objArr[1] = str;
            objArr[0] = handler;
            ((Class) getCode.CancelReason(View.getDefaultSize(0, 0) + 62, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 11026, (char) ((Process.myPid() >> 22) + 30574))).getMethod("BuildConfig", new Class[]{Handler.class, String.class, Long.TYPE}).invoke((Object) null, objArr);
            int i12 = ClientDeviceConfigListenerNotFoundException + 1;
            fromCode = i12 % 128;
            int i13 = i12 % 2;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
