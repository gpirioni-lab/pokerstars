package com.geocomply.internal;

import android.graphics.Color;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.geocomply.client.getCode;
import java.lang.ref.WeakReference;

public final class isNeedRetry extends onLocationServicesDisabled<Object, Void, Void> {
    private static int BuildConfig = 1;
    private static long getCode = -4510932272726716586L;
    private static int values;
    private final WeakReference<Object> CancelReason;

    public isNeedRetry(Object obj) {
        this.CancelReason = new WeakReference<>(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.Void CancelReason(java.lang.Object... r23) {
        /*
            r22 = this;
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.String r2 = "values"
            java.lang.String r3 = ""
            int r0 = values
            int r0 = r0 + 93
            int r4 = r0 % 128
            BuildConfig = r4
            r4 = 2
            int r0 = r0 % r4
            r5 = 0
            r0 = r23[r5]
            android.os.Handler r0 = (android.os.Handler) r0
            r6 = r22
            java.lang.ref.WeakReference<java.lang.Object> r7 = r6.CancelReason
            java.lang.Object r7 = r7.get()
            r8 = 0
            int r10 = android.widget.ExpandableListView.getPackedPositionChild(r8)     // Catch:{ all -> 0x0396 }
            int r10 = r10 + 31
            int r11 = android.graphics.Color.argb(r5, r5, r5, r5)     // Catch:{ all -> 0x0396 }
            int r11 = 726 - r11
            r12 = 48
            int r13 = android.text.TextUtils.lastIndexOf(r3, r12, r5)     // Catch:{ all -> 0x0396 }
            r14 = 1
            int r13 = r13 + r14
            char r13 = (char) r13     // Catch:{ all -> 0x0396 }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r11, r13)     // Catch:{ all -> 0x0396 }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x0396 }
            r11 = 0
            java.lang.reflect.Method r10 = r10.getMethod(r2, r11)     // Catch:{ all -> 0x0396 }
            java.lang.Object r10 = r10.invoke(r7, r11)     // Catch:{ all -> 0x0396 }
            java.util.concurrent.CountDownLatch r10 = (java.util.concurrent.CountDownLatch) r10     // Catch:{ all -> 0x0396 }
            int r13 = android.graphics.drawable.Drawable.resolveOpacity(r5, r5)     // Catch:{ all -> 0x032f }
            int r13 = 30 - r13
            int r15 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x032f }
            int r15 = r15 >> 16
            int r15 = r15 + 726
            int r12 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x032f }
            byte r12 = (byte) r12     // Catch:{ all -> 0x032f }
            int r12 = -1 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x032f }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r13, r15, r12)     // Catch:{ all -> 0x032f }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x032f }
            java.lang.String r13 = "valueOf"
            java.lang.reflect.Method r12 = r12.getMethod(r13, r11)     // Catch:{ all -> 0x032f }
            java.lang.Object r12 = r12.invoke(r7, r11)     // Catch:{ all -> 0x032f }
            java.lang.ref.Reference r12 = (java.lang.ref.Reference) r12     // Catch:{ all -> 0x032f }
            java.lang.Object r12 = r12.get()     // Catch:{ Exception -> 0x0338 }
            r13 = 0
            float r15 = android.util.TypedValue.complexToFraction(r5, r13, r13)     // Catch:{ all -> 0x0326 }
            int r15 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            int r15 = 42 - r15
            int r13 = android.view.MotionEvent.axisFromString(r3)     // Catch:{ all -> 0x0326 }
            int r13 = r13 + 685
            long r17 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0326 }
            r8 = -1
            int r21 = (r17 > r8 ? 1 : (r17 == r8 ? 0 : -1))
            int r8 = 1 - r21
            char r8 = (char) r8     // Catch:{ all -> 0x0326 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r15, r13, r8)     // Catch:{ all -> 0x0326 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0326 }
            java.lang.String r9 = "startUpdating"
            java.lang.reflect.Method r8 = r8.getMethod(r9, r11)     // Catch:{ all -> 0x0326 }
            java.lang.Object r8 = r8.invoke(r12, r11)     // Catch:{ all -> 0x0326 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x0326 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x0326 }
            if (r8 == 0) goto L_0x00a5
            r8 = 1
            goto L_0x00a6
        L_0x00a5:
            r8 = 0
        L_0x00a6:
            if (r8 == 0) goto L_0x02f4
            int r8 = BuildConfig
            int r8 = r8 + 123
            int r9 = r8 % 128
            values = r9
            int r8 = r8 % r4
            int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x02eb }
            int r8 = r8 >> 16
            int r8 = 42 - r8
            int r9 = android.text.TextUtils.indexOf(r3, r3, r5, r5)     // Catch:{ all -> 0x02eb }
            int r9 = r9 + 684
            int r13 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x02eb }
            int r13 = r13 >> 16
            char r13 = (char) r13     // Catch:{ all -> 0x02eb }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r13)     // Catch:{ all -> 0x02eb }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x02eb }
            java.lang.String r9 = "WarmingUpLocationProvidersService"
            java.lang.reflect.Method r8 = r8.getMethod(r9, r11)     // Catch:{ all -> 0x02eb }
            java.lang.Object r8 = r8.invoke(r12, r11)     // Catch:{ all -> 0x02eb }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x02eb }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x02eb }
            r9 = 82
            if (r8 == 0) goto L_0x00e3
            r8 = 82
            goto L_0x00e5
        L_0x00e3:
            r8 = 65
        L_0x00e5:
            if (r8 == r9) goto L_0x00e9
            goto L_0x02f4
        L_0x00e9:
            int r8 = values
            int r8 = r8 + 41
            int r9 = r8 % 128
            BuildConfig = r9
            int r8 = r8 % r4
            java.lang.String r8 = "Collect net statistics separately"
            java.lang.Object[] r9 = new java.lang.Object[r14]     // Catch:{ all -> 0x02e2 }
            r9[r5] = r8     // Catch:{ all -> 0x02e2 }
            long r12 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x02e2 }
            r19 = 0
            int r8 = (r12 > r19 ? 1 : (r12 == r19 ? 0 : -1))
            int r8 = r8 + 40
            int r12 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x02e2 }
            int r12 = r12 >> 24
            int r12 = r12 + 10024
            int r13 = android.view.MotionEvent.axisFromString(r3)     // Catch:{ all -> 0x02e2 }
            int r13 = r13 + 12279
            char r13 = (char) r13     // Catch:{ all -> 0x02e2 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r12, r13)     // Catch:{ all -> 0x02e2 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x02e2 }
            java.lang.Class[] r12 = new java.lang.Class[r14]     // Catch:{ all -> 0x02e2 }
            r12[r5] = r1     // Catch:{ all -> 0x02e2 }
            java.lang.reflect.Method r8 = r8.getMethod(r2, r12)     // Catch:{ all -> 0x02e2 }
            r8.invoke(r11, r9)     // Catch:{ all -> 0x02e2 }
            java.lang.String r8 = "devicedata.netstats"
            long r12 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x02d9 }
            r17 = -1
            int r9 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            int r9 = r9 + 61
            float r12 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x02d9 }
            r13 = 0
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            int r12 = 11028 - r12
            long r15 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x02d9 }
            r19 = 0
            int r13 = (r15 > r19 ? 1 : (r15 == r19 ? 0 : -1))
            int r13 = 30575 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x02d9 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r12, r13)     // Catch:{ all -> 0x02d9 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x02d9 }
            java.lang.String r12 = "init"
            java.lang.reflect.Method r9 = r9.getMethod(r12, r11)     // Catch:{ all -> 0x02d9 }
            java.lang.Object r9 = r9.invoke(r11, r11)     // Catch:{ all -> 0x02d9 }
            java.lang.Long r9 = (java.lang.Long) r9     // Catch:{ all -> 0x02d9 }
            long r12 = r9.longValue()     // Catch:{ all -> 0x02d9 }
            values(r0, r8, r12)     // Catch:{ Exception -> 0x0338 }
            java.lang.String r8 = "devicedata.netstats.end"
            r12 = -1
            values(r0, r8, r12)     // Catch:{ Exception -> 0x0338 }
            int r8 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x02d0 }
            int r8 = r8 >> 8
            int r8 = r8 + 49
            int r9 = android.graphics.Color.argb(r5, r5, r5, r5)     // Catch:{ all -> 0x02d0 }
            int r9 = r9 + 11089
            int r12 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x02d0 }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x02d0 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r12)     // Catch:{ all -> 0x02d0 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x02d0 }
            java.lang.String r9 = "CancelReason"
            java.lang.reflect.Method r8 = r8.getMethod(r9, r11)     // Catch:{ all -> 0x02d0 }
            java.lang.Object r8 = r8.invoke(r11, r11)     // Catch:{ all -> 0x02d0 }
            java.lang.String[] r9 = new java.lang.String[r4]     // Catch:{ Exception -> 0x0338 }
            java.lang.String r12 = "佦诶"
            r13 = 50369(0xc4c1, float:7.0582E-41)
            r15 = 48
            char r16 = android.text.AndroidCharacter.getMirror(r15)     // Catch:{ Exception -> 0x0338 }
            int r13 = r13 - r16
            java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x0338 }
            valueOf(r12, r13, r15)     // Catch:{ Exception -> 0x0338 }
            r12 = r15[r5]     // Catch:{ Exception -> 0x0338 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x0338 }
            java.lang.String r12 = r12.intern()     // Catch:{ Exception -> 0x0338 }
            r9[r5] = r12     // Catch:{ Exception -> 0x0338 }
            java.lang.String r12 = "佦"
            r13 = 48907(0xbf0b, float:6.8533E-41)
            int r15 = android.view.View.combineMeasuredStates(r5, r5)     // Catch:{ Exception -> 0x0338 }
            int r13 = r13 - r15
            java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x0338 }
            valueOf(r12, r13, r15)     // Catch:{ Exception -> 0x0338 }
            r12 = r15[r5]     // Catch:{ Exception -> 0x0338 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x0338 }
            java.lang.String r12 = r12.intern()     // Catch:{ Exception -> 0x0338 }
            r9[r14] = r12     // Catch:{ Exception -> 0x0338 }
            java.util.List r9 = java.util.Arrays.asList(r9)     // Catch:{ Exception -> 0x0338 }
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x02c7 }
            r12[r14] = r9     // Catch:{ all -> 0x02c7 }
            r12[r5] = r8     // Catch:{ all -> 0x02c7 }
            int r8 = android.graphics.Color.argb(r5, r5, r5, r5)     // Catch:{ all -> 0x02c7 }
            int r8 = 36 - r8
            r9 = 48
            char r13 = android.text.AndroidCharacter.getMirror(r9)     // Catch:{ all -> 0x02c7 }
            int r9 = 10525 - r13
            int r13 = android.text.TextUtils.indexOf(r3, r3)     // Catch:{ all -> 0x02c7 }
            char r13 = (char) r13     // Catch:{ all -> 0x02c7 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r13)     // Catch:{ all -> 0x02c7 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x02c7 }
            java.lang.String r9 = "BuildConfig"
            java.lang.Class[] r13 = new java.lang.Class[r4]     // Catch:{ all -> 0x02c7 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r13[r5] = r15     // Catch:{ all -> 0x02c7 }
            java.lang.Class<java.util.List> r15 = java.util.List.class
            r13[r14] = r15     // Catch:{ all -> 0x02c7 }
            java.lang.reflect.Method r8 = r8.getMethod(r9, r13)     // Catch:{ all -> 0x02c7 }
            java.lang.Object r8 = r8.invoke(r11, r12)     // Catch:{ all -> 0x02c7 }
            boolean r9 = r22.CancelReason()     // Catch:{ Exception -> 0x0338 }
            if (r9 != 0) goto L_0x02f4
            int r9 = android.view.MotionEvent.axisFromString(r3)     // Catch:{ all -> 0x02be }
            int r9 = 29 - r9
            int r12 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x02be }
            int r12 = r12 >> 16
            int r12 = 726 - r12
            int r13 = android.view.Gravity.getAbsoluteGravity(r5, r5)     // Catch:{ all -> 0x02be }
            char r13 = (char) r13     // Catch:{ all -> 0x02be }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r12, r13)     // Catch:{ all -> 0x02be }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x02be }
            java.lang.String r12 = "clear"
            java.lang.reflect.Method r9 = r9.getMethod(r12, r11)     // Catch:{ all -> 0x02be }
            java.lang.Object r7 = r9.invoke(r7, r11)     // Catch:{ all -> 0x02be }
            int r9 = android.text.TextUtils.getOffsetBefore(r3, r5)     // Catch:{ Exception -> 0x0338 }
            int r9 = r9 + 43
            int r12 = android.view.View.resolveSizeAndState(r5, r5, r5)     // Catch:{ Exception -> 0x0338 }
            int r12 = 846 - r12
            int r13 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ Exception -> 0x0338 }
            int r13 = r13 + 18748
            char r13 = (char) r13     // Catch:{ Exception -> 0x0338 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r12, r13)     // Catch:{ Exception -> 0x0338 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ Exception -> 0x0338 }
            java.lang.String r12 = "get"
            java.lang.reflect.Field r9 = r9.getField(r12)     // Catch:{ Exception -> 0x0338 }
            r9.set(r7, r8)     // Catch:{ Exception -> 0x0338 }
            java.lang.String r7 = "devicedata.netstats.end"
            int r8 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x02b5 }
            int r8 = r8 >> 16
            int r8 = 62 - r8
            int r9 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x02b5 }
            int r9 = r9 >> 16
            int r9 = r9 + 11027
            r12 = 0
            int r15 = android.widget.ExpandableListView.getPackedPositionChild(r12)     // Catch:{ all -> 0x02b5 }
            int r15 = r15 + 30575
            char r12 = (char) r15     // Catch:{ all -> 0x02b5 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r12)     // Catch:{ all -> 0x02b5 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x02b5 }
            java.lang.String r9 = "init"
            java.lang.reflect.Method r8 = r8.getMethod(r9, r11)     // Catch:{ all -> 0x02b5 }
            java.lang.Object r8 = r8.invoke(r11, r11)     // Catch:{ all -> 0x02b5 }
            java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x02b5 }
            long r8 = r8.longValue()     // Catch:{ all -> 0x02b5 }
            values(r0, r7, r8)     // Catch:{ Exception -> 0x0338 }
            java.lang.String r0 = "Collect net statistics successfully"
            java.lang.Object[] r7 = new java.lang.Object[r14]     // Catch:{ all -> 0x02ac }
            r7[r5] = r0     // Catch:{ all -> 0x02ac }
            r8 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r3, r8, r5)     // Catch:{ all -> 0x02ac }
            int r0 = r0 + 42
            r8 = 0
            int r12 = android.widget.ExpandableListView.getPackedPositionType(r8)     // Catch:{ all -> 0x02ac }
            int r12 = r12 + 10024
            int r8 = android.text.TextUtils.getTrimmedLength(r3)     // Catch:{ all -> 0x02ac }
            int r8 = r8 + 12278
            char r8 = (char) r8     // Catch:{ all -> 0x02ac }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r12, r8)     // Catch:{ all -> 0x02ac }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02ac }
            java.lang.Class[] r8 = new java.lang.Class[r14]     // Catch:{ all -> 0x02ac }
            r8[r5] = r1     // Catch:{ all -> 0x02ac }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r8)     // Catch:{ all -> 0x02ac }
            r0.invoke(r11, r7)     // Catch:{ all -> 0x02ac }
            int r0 = values
            int r0 = r0 + 15
            int r7 = r0 % 128
            BuildConfig = r7
            int r0 = r0 % r4
            goto L_0x02f4
        L_0x02ac:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x0338 }
            if (r7 == 0) goto L_0x02b4
            throw r7     // Catch:{ Exception -> 0x0338 }
        L_0x02b4:
            throw r0     // Catch:{ Exception -> 0x0338 }
        L_0x02b5:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x0338 }
            if (r7 == 0) goto L_0x02bd
            throw r7     // Catch:{ Exception -> 0x0338 }
        L_0x02bd:
            throw r0     // Catch:{ Exception -> 0x0338 }
        L_0x02be:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x0338 }
            if (r7 == 0) goto L_0x02c6
            throw r7     // Catch:{ Exception -> 0x0338 }
        L_0x02c6:
            throw r0     // Catch:{ Exception -> 0x0338 }
        L_0x02c7:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x0338 }
            if (r7 == 0) goto L_0x02cf
            throw r7     // Catch:{ Exception -> 0x0338 }
        L_0x02cf:
            throw r0     // Catch:{ Exception -> 0x0338 }
        L_0x02d0:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x0338 }
            if (r7 == 0) goto L_0x02d8
            throw r7     // Catch:{ Exception -> 0x0338 }
        L_0x02d8:
            throw r0     // Catch:{ Exception -> 0x0338 }
        L_0x02d9:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x0338 }
            if (r7 == 0) goto L_0x02e1
            throw r7     // Catch:{ Exception -> 0x0338 }
        L_0x02e1:
            throw r0     // Catch:{ Exception -> 0x0338 }
        L_0x02e2:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x0338 }
            if (r7 == 0) goto L_0x02ea
            throw r7     // Catch:{ Exception -> 0x0338 }
        L_0x02ea:
            throw r0     // Catch:{ Exception -> 0x0338 }
        L_0x02eb:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x0338 }
            if (r7 == 0) goto L_0x02f3
            throw r7     // Catch:{ Exception -> 0x0338 }
        L_0x02f3:
            throw r0     // Catch:{ Exception -> 0x0338 }
        L_0x02f4:
            r0 = 35
            if (r10 == 0) goto L_0x02fb
            r7 = 74
            goto L_0x02fd
        L_0x02fb:
            r7 = 35
        L_0x02fd:
            if (r7 == r0) goto L_0x031c
            int r0 = values
            int r0 = r0 + 51
            int r7 = r0 % 128
            BuildConfig = r7
            int r0 = r0 % r4
            if (r0 != 0) goto L_0x030c
            r0 = 1
            goto L_0x030d
        L_0x030c:
            r0 = 0
        L_0x030d:
            if (r0 == 0) goto L_0x0319
            r10.countDown()     // Catch:{ Exception -> 0x0338 }
            r0 = 74
            int r0 = r0 / r5
            goto L_0x031c
        L_0x0316:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x0319:
            r10.countDown()     // Catch:{ Exception -> 0x0338 }
        L_0x031c:
            int r0 = BuildConfig
            int r0 = r0 + 71
            int r1 = r0 % 128
            values = r1
            int r0 = r0 % r4
            goto L_0x038c
        L_0x0326:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x0338 }
            if (r7 == 0) goto L_0x032e
            throw r7     // Catch:{ Exception -> 0x0338 }
        L_0x032e:
            throw r0     // Catch:{ Exception -> 0x0338 }
        L_0x032f:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x0338 }
            if (r7 == 0) goto L_0x0337
            throw r7     // Catch:{ Exception -> 0x0338 }
        L_0x0337:
            throw r0     // Catch:{ Exception -> 0x0338 }
        L_0x0338:
            r0 = move-exception
            java.lang.String r7 = "Collect net stats info failure. An exception while checking device asynchronously. Details: {0}"
            java.lang.Object[] r8 = new java.lang.Object[r14]
            java.lang.String r9 = r0.getMessage()
            r8[r5] = r9
            r9 = 4
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x038d }
            r13 = 3
            r12[r13] = r8     // Catch:{ all -> 0x038d }
            r12[r4] = r7     // Catch:{ all -> 0x038d }
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x038d }
            r12[r14] = r7     // Catch:{ all -> 0x038d }
            r12[r5] = r0     // Catch:{ all -> 0x038d }
            long r7 = android.widget.ExpandableListView.getPackedPositionForChild(r5, r5)     // Catch:{ all -> 0x038d }
            r15 = 0
            int r0 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            int r0 = 40 - r0
            r7 = 48
            int r7 = android.text.TextUtils.lastIndexOf(r3, r7)     // Catch:{ all -> 0x038d }
            int r7 = 10023 - r7
            int r3 = android.text.TextUtils.getTrimmedLength(r3)     // Catch:{ all -> 0x038d }
            int r3 = 12278 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x038d }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r3)     // Catch:{ all -> 0x038d }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x038d }
            java.lang.Class[] r3 = new java.lang.Class[r9]     // Catch:{ all -> 0x038d }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r3[r5] = r7     // Catch:{ all -> 0x038d }
            java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x038d }
            r3[r14] = r5     // Catch:{ all -> 0x038d }
            r3[r4] = r1     // Catch:{ all -> 0x038d }
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            r3[r13] = r1     // Catch:{ all -> 0x038d }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r3)     // Catch:{ all -> 0x038d }
            r0.invoke(r11, r12)     // Catch:{ all -> 0x038d }
            if (r10 == 0) goto L_0x038c
            r10.countDown()     // Catch:{ Exception -> 0x038c }
        L_0x038c:
            return r11
        L_0x038d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0395
            throw r1
        L_0x0395:
            throw r0
        L_0x0396:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x039e
            throw r1
        L_0x039e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.isNeedRetry.CancelReason(java.lang.Object[]):java.lang.Void");
    }

    private static void values(Handler handler, String str, long j10) {
        Class<String> cls = String.class;
        int i10 = values + 7;
        BuildConfig = i10 % 128;
        if ((i10 % 2 == 0 ? '7' : '8') != '7') {
            try {
                Object[] objArr = new Object[3];
                objArr[2] = Long.valueOf(j10);
                objArr[1] = str;
                objArr[0] = handler;
                ((Class) getCode.CancelReason((ViewConfiguration.getDoubleTapTimeout() >> 16) + 62, Color.argb(0, 0, 0, 0) + 11027, (char) (30574 - Color.blue(0)))).getMethod("BuildConfig", new Class[]{Handler.class, cls, Long.TYPE}).invoke((Object) null, objArr);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            try {
                Object[] objArr2 = new Object[3];
                objArr2[2] = Long.valueOf(j10);
                objArr2[1] = str;
                objArr2[0] = handler;
                ((Class) getCode.CancelReason(ExpandableListView.getPackedPositionType(0) + 62, 11027 - TextUtils.getOffsetBefore("", 0), (char) (30574 - TextUtils.indexOf("", "")))).getMethod("BuildConfig", new Class[]{Handler.class, cls, Long.TYPE}).invoke((Object) null, objArr2);
                throw null;
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        }
    }

    public final /* synthetic */ Object valueOf(Object[] objArr) {
        int i10 = values + 59;
        BuildConfig = i10 % 128;
        char c10 = i10 % 2 == 0 ? '0' : 'E';
        Void CancelReason2 = CancelReason(objArr);
        if (c10 != 'E') {
            int i11 = 58 / 0;
        }
        int i12 = values + 53;
        BuildConfig = i12 % 128;
        int i13 = i12 % 2;
        return CancelReason2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void valueOf(java.lang.String r7, int r8, java.lang.Object[] r9) {
        /*
            if (r7 == 0) goto L_0x0006
            char[] r7 = r7.toCharArray()
        L_0x0006:
            char[] r7 = (char[]) r7
            java.lang.Object r0 = com.geocomply.internal.setInitialDelay.BuildConfig
            monitor-enter(r0)
            com.geocomply.internal.setInitialDelay.getCode = r8     // Catch:{ all -> 0x0037 }
            int r8 = r7.length     // Catch:{ all -> 0x0037 }
            char[] r8 = new char[r8]     // Catch:{ all -> 0x0037 }
            r1 = 0
            com.geocomply.internal.setInitialDelay.values = r1     // Catch:{ all -> 0x0037 }
        L_0x0013:
            int r2 = com.geocomply.internal.setInitialDelay.values     // Catch:{ all -> 0x0037 }
            int r3 = r7.length     // Catch:{ all -> 0x0037 }
            if (r2 >= r3) goto L_0x002e
            char r3 = r7[r2]     // Catch:{ all -> 0x0037 }
            int r4 = com.geocomply.internal.setInitialDelay.getCode     // Catch:{ all -> 0x0037 }
            int r4 = r4 * r2
            r3 = r3 ^ r4
            long r3 = (long) r3     // Catch:{ all -> 0x0037 }
            long r5 = getCode     // Catch:{ all -> 0x0037 }
            long r3 = r3 ^ r5
            int r4 = (int) r3     // Catch:{ all -> 0x0037 }
            char r3 = (char) r4     // Catch:{ all -> 0x0037 }
            r8[r2] = r3     // Catch:{ all -> 0x0037 }
            int r2 = com.geocomply.internal.setInitialDelay.values     // Catch:{ all -> 0x0037 }
            int r2 = r2 + 1
            com.geocomply.internal.setInitialDelay.values = r2     // Catch:{ all -> 0x0037 }
            goto L_0x0013
        L_0x002e:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x0037 }
            r7.<init>(r8)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x0037 }
            r9[r1] = r7
            return
        L_0x0037:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.isNeedRetry.valueOf(java.lang.String, int, java.lang.Object[]):void");
    }
}
