package com.geocomply.client;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.geocomply.internal.GeoComplyClientBluetoothListener;
import com.geocomply.internal.IGeoComplyClient$LocationServiceType;
import com.geocomply.internal.stopMyIpService;
import com.geocomply.workmanager.datatypes.Data;
import java.util.HashMap;
import java.util.Stack;

public final class keySet implements Application.ActivityLifecycleCallbacks {
    private static final Object CancelReason = new Object();
    private static long CustomFields = 0;
    private static int fromCode = 1;
    private static int put;
    private static keySet values = null;
    private final Stack<IGeoComplyClient$LocationServiceType> BuildConfig = new Stack<>();
    private final HashMap<String, String> getCode = new HashMap<>();
    private GeoComplyClientBluetoothListener valueOf;

    static {
        values();
        int i10 = fromCode + 7;
        put = i10 % 128;
        int i11 = i10 % 2;
    }

    public static keySet getCode() {
        if (values == null) {
            synchronized (CancelReason) {
                if (values == null) {
                    values = new keySet();
                }
            }
        }
        return values;
    }

    static void values() {
        CustomFields = 2015507026511425357L;
    }

    @Nullable
    public final IGeoComplyClient$LocationServiceType BuildConfig() {
        char c10;
        char c11;
        int i10 = fromCode + 91;
        put = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = 'F';
        } else {
            c10 = 6;
        }
        if (c10 != 6) {
            int i11 = 84 / 0;
            if (this.BuildConfig.size() <= 0) {
                return null;
            }
        } else {
            if (this.BuildConfig.size() > 0) {
                c11 = ')';
            } else {
                c11 = 22;
            }
            if (c11 == 22) {
                return null;
            }
        }
        try {
            IGeoComplyClient$LocationServiceType peek = this.BuildConfig.peek();
            int i12 = put + 53;
            fromCode = i12 % 128;
            if (i12 % 2 != 0) {
                return peek;
            }
            int i13 = 19 / 0;
            return peek;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x02aa A[Catch:{ all -> 0x036c, all -> 0x0363, all -> 0x035a, all -> 0x0351, all -> 0x02fd, all -> 0x0193, all -> 0x0150, all -> 0x011e, Exception -> 0x0376 }] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0306 A[Catch:{ all -> 0x036c, all -> 0x0363, all -> 0x035a, all -> 0x0351, all -> 0x02fd, all -> 0x0193, all -> 0x0150, all -> 0x011e, Exception -> 0x0376 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0166 A[SYNTHETIC, Splitter:B:52:0x0166] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01cc A[SYNTHETIC, Splitter:B:64:0x01cc] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x023a A[Catch:{ all -> 0x036c, all -> 0x0363, all -> 0x035a, all -> 0x0351, all -> 0x02fd, all -> 0x0193, all -> 0x0150, all -> 0x011e, Exception -> 0x0376 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x023d A[Catch:{ all -> 0x036c, all -> 0x0363, all -> 0x035a, all -> 0x0351, all -> 0x02fd, all -> 0x0193, all -> 0x0150, all -> 0x011e, Exception -> 0x0376 }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0243 A[Catch:{ all -> 0x036c, all -> 0x0363, all -> 0x035a, all -> 0x0351, all -> 0x02fd, all -> 0x0193, all -> 0x0150, all -> 0x011e, Exception -> 0x0376 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0245 A[Catch:{ all -> 0x036c, all -> 0x0363, all -> 0x035a, all -> 0x0351, all -> 0x02fd, all -> 0x0193, all -> 0x0150, all -> 0x011e, Exception -> 0x0376 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onActivityCreated(@androidx.annotation.NonNull android.app.Activity r23, @androidx.annotation.Nullable android.os.Bundle r24) {
        /*
            r22 = this;
            r1 = r22
            java.lang.String r0 = "values"
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.String r3 = ""
            java.lang.String r4 = "PredictorProvider:screen triggered!"
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x037b }
            r7 = 0
            r6[r7] = r4     // Catch:{ all -> 0x037b }
            int r4 = android.text.TextUtils.getCapsMode(r3, r7, r7)     // Catch:{ all -> 0x037b }
            int r4 = r4 + 41
            int r8 = android.view.Gravity.getAbsoluteGravity(r7, r7)     // Catch:{ all -> 0x037b }
            int r8 = 10024 - r8
            int r9 = android.text.TextUtils.getOffsetAfter(r3, r7)     // Catch:{ all -> 0x037b }
            int r9 = 12278 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x037b }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r8, r9)     // Catch:{ all -> 0x037b }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x037b }
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch:{ all -> 0x037b }
            r8[r7] = r2     // Catch:{ all -> 0x037b }
            java.lang.reflect.Method r4 = r4.getMethod(r0, r8)     // Catch:{ all -> 0x037b }
            r8 = 0
            r4.invoke(r8, r6)     // Catch:{ all -> 0x037b }
            android.content.ComponentName r4 = r23.getComponentName()     // Catch:{ Exception -> 0x0376 }
            if (r4 == 0) goto L_0x0375
            com.geocomply.internal.IGeoComplyClient$LocationServiceType r4 = new com.geocomply.internal.IGeoComplyClient$LocationServiceType     // Catch:{ Exception -> 0x0376 }
            android.content.ComponentName r6 = r23.getComponentName()     // Catch:{ Exception -> 0x0376 }
            java.lang.String r6 = r6.getClassName()     // Catch:{ Exception -> 0x0376 }
            r4.<init>(r6)     // Catch:{ Exception -> 0x0376 }
            java.util.Stack<com.geocomply.internal.IGeoComplyClient$LocationServiceType> r6 = r1.BuildConfig     // Catch:{ Exception -> 0x0376 }
            r6.push(r4)     // Catch:{ Exception -> 0x0376 }
            android.content.Context r4 = r23.getApplicationContext()     // Catch:{ Exception -> 0x0376 }
            android.content.ComponentName r6 = r23.getComponentName()     // Catch:{ Exception -> 0x0376 }
            java.lang.String r6 = r6.getClassName()     // Catch:{ Exception -> 0x0376 }
            r9 = 2
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x036c }
            r10[r5] = r6     // Catch:{ all -> 0x036c }
            r10[r7] = r4     // Catch:{ all -> 0x036c }
            int r4 = android.view.View.MeasureSpec.getSize(r7)     // Catch:{ all -> 0x036c }
            int r4 = 42 - r4
            int r6 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x036c }
            int r6 = r6 >> 8
            int r6 = 9598 - r6
            r11 = 44259(0xace3, float:6.202E-41)
            int r12 = android.graphics.ImageFormat.getBitsPerPixel(r7)     // Catch:{ all -> 0x036c }
            int r11 = r11 - r12
            char r11 = (char) r11     // Catch:{ all -> 0x036c }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r11)     // Catch:{ all -> 0x036c }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x036c }
            java.lang.String r6 = "CancelReason"
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x036c }
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            r11[r7] = r12     // Catch:{ all -> 0x036c }
            r11[r5] = r2     // Catch:{ all -> 0x036c }
            java.lang.reflect.Method r4 = r4.getMethod(r6, r11)     // Catch:{ all -> 0x036c }
            java.lang.Object r4 = r4.invoke(r8, r10)     // Catch:{ all -> 0x036c }
            android.content.Context r6 = r23.getApplicationContext()     // Catch:{ Exception -> 0x0376 }
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ all -> 0x0363 }
            r10[r7] = r6     // Catch:{ all -> 0x0363 }
            long r11 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)     // Catch:{ all -> 0x0363 }
            r13 = 0
            int r6 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r6 = 42 - r6
            int r11 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0363 }
            int r11 = r11 >> 16
            int r11 = r11 + 9598
            r12 = 44260(0xace4, float:6.2021E-41)
            int r15 = android.text.TextUtils.getTrimmedLength(r3)     // Catch:{ all -> 0x0363 }
            int r12 = r12 - r15
            char r12 = (char) r12     // Catch:{ all -> 0x0363 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r11, r12)     // Catch:{ all -> 0x0363 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0363 }
            java.lang.String r11 = "DisabledBluetoothException"
            java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x0363 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r12[r7] = r15     // Catch:{ all -> 0x0363 }
            java.lang.reflect.Method r6 = r6.getMethod(r11, r12)     // Catch:{ all -> 0x0363 }
            java.lang.Object r6 = r6.invoke(r8, r10)     // Catch:{ all -> 0x0363 }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x0363 }
            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x0363 }
            if (r6 == 0) goto L_0x00da
            if (r4 == 0) goto L_0x00d4
            r6 = 0
            goto L_0x00d5
        L_0x00d4:
            r6 = 1
        L_0x00d5:
            if (r6 == 0) goto L_0x00d8
            goto L_0x00da
        L_0x00d8:
            r6 = 1
            goto L_0x00db
        L_0x00da:
            r6 = 0
        L_0x00db:
            r10 = 42908(0xa79c, float:6.0127E-41)
            r11 = 48
            if (r4 == 0) goto L_0x0159
            int r12 = fromCode
            int r12 = r12 + 119
            int r15 = r12 % 128
            put = r15
            int r12 = r12 % r9
            if (r12 == 0) goto L_0x00ef
            r12 = 0
            goto L_0x00f0
        L_0x00ef:
            r12 = 1
        L_0x00f0:
            java.lang.String r15 = "valueOf"
            if (r12 != r5) goto L_0x0127
            int r12 = android.text.TextUtils.indexOf(r3, r11, r7)     // Catch:{ all -> 0x011e }
            int r12 = r12 + 32
            int r5 = android.text.TextUtils.getOffsetBefore(r3, r7)     // Catch:{ all -> 0x011e }
            int r5 = 3040 - r5
            int r16 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x011e }
            int r16 = r16 >> 24
            int r13 = r10 - r16
            char r13 = (char) r13     // Catch:{ all -> 0x011e }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r12, r5, r13)     // Catch:{ all -> 0x011e }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x011e }
            java.lang.reflect.Method r5 = r5.getMethod(r15, r8)     // Catch:{ all -> 0x011e }
            java.lang.Object r5 = r5.invoke(r4, r8)     // Catch:{ all -> 0x011e }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x011e }
            long r12 = r5.longValue()     // Catch:{ all -> 0x011e }
            goto L_0x0164
        L_0x011e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0376 }
            if (r2 == 0) goto L_0x0126
            throw r2     // Catch:{ Exception -> 0x0376 }
        L_0x0126:
            throw r0     // Catch:{ Exception -> 0x0376 }
        L_0x0127:
            int r0 = android.graphics.Color.green(r7)     // Catch:{ all -> 0x0150 }
            int r0 = r0 + 31
            int r2 = android.view.View.getDefaultSize(r7, r7)     // Catch:{ all -> 0x0150 }
            int r2 = 3040 - r2
            int r3 = android.text.TextUtils.getTrimmedLength(r3)     // Catch:{ all -> 0x0150 }
            int r3 = r3 + r10
            char r3 = (char) r3     // Catch:{ all -> 0x0150 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r2, r3)     // Catch:{ all -> 0x0150 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0150 }
            java.lang.reflect.Method r0 = r0.getMethod(r15, r8)     // Catch:{ all -> 0x0150 }
            java.lang.Object r0 = r0.invoke(r4, r8)     // Catch:{ all -> 0x0150 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0150 }
            r0.longValue()     // Catch:{ all -> 0x0150 }
            throw r8     // Catch:{ all -> 0x014d }
        L_0x014d:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0150:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0376 }
            if (r2 == 0) goto L_0x0158
            throw r2     // Catch:{ Exception -> 0x0376 }
        L_0x0158:
            throw r0     // Catch:{ Exception -> 0x0376 }
        L_0x0159:
            int r5 = put
            int r5 = r5 + 35
            int r12 = r5 % 128
            fromCode = r12
            int r5 = r5 % r9
            r12 = 0
        L_0x0164:
            if (r4 == 0) goto L_0x019c
            int r5 = android.text.TextUtils.lastIndexOf(r3, r11, r7, r7)     // Catch:{ all -> 0x0193 }
            int r5 = r5 + 32
            int r14 = android.os.Process.getThreadPriority(r7)     // Catch:{ all -> 0x0193 }
            int r14 = r14 + 20
            int r14 = r14 >> 6
            int r14 = 3040 - r14
            int r15 = android.text.TextUtils.getOffsetAfter(r3, r7)     // Catch:{ all -> 0x0193 }
            int r15 = r15 + r10
            char r10 = (char) r15     // Catch:{ all -> 0x0193 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r14, r10)     // Catch:{ all -> 0x0193 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0193 }
            java.lang.String r10 = "BuildConfig"
            java.lang.reflect.Method r5 = r5.getMethod(r10, r8)     // Catch:{ all -> 0x0193 }
            java.lang.Object r4 = r5.invoke(r4, r8)     // Catch:{ all -> 0x0193 }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0193 }
            long r4 = r4.longValue()     // Catch:{ all -> 0x0193 }
            goto L_0x019e
        L_0x0193:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0376 }
            if (r2 == 0) goto L_0x019b
            throw r2     // Catch:{ Exception -> 0x0376 }
        L_0x019b:
            throw r0     // Catch:{ Exception -> 0x0376 }
        L_0x019c:
            r4 = 0
        L_0x019e:
            int r10 = android.view.View.combineMeasuredStates(r7, r7)     // Catch:{ all -> 0x035a }
            int r10 = 42 - r10
            int r14 = android.text.TextUtils.indexOf(r3, r3, r7, r7)     // Catch:{ all -> 0x035a }
            int r14 = 9598 - r14
            r15 = 44261(0xace5, float:6.2023E-41)
            long r19 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x035a }
            r16 = 0
            int r21 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            int r15 = r15 - r21
            char r15 = (char) r15     // Catch:{ all -> 0x035a }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r14, r15)     // Catch:{ all -> 0x035a }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x035a }
            java.lang.String r14 = "getCode"
            java.lang.reflect.Method r10 = r10.getMethod(r14, r8)     // Catch:{ all -> 0x035a }
            java.lang.Object r10 = r10.invoke(r8, r8)     // Catch:{ all -> 0x035a }
            com.geocomply.internal.getCustomFields r10 = (com.geocomply.internal.getCustomFields) r10     // Catch:{ all -> 0x035a }
            if (r10 == 0) goto L_0x01e7
            boolean r14 = r10.valueOf     // Catch:{ Exception -> 0x0376 }
            r15 = 81
            if (r14 == 0) goto L_0x01d5
            r14 = 77
            goto L_0x01d7
        L_0x01d5:
            r14 = 81
        L_0x01d7:
            if (r14 == r15) goto L_0x01e7
            int r14 = put
            int r14 = r14 + 39
            int r15 = r14 % 128
            fromCode = r15
            int r14 = r14 % r9
            if (r14 != 0) goto L_0x01e5
            goto L_0x01e7
        L_0x01e5:
            r14 = 1
            goto L_0x01e8
        L_0x01e7:
            r14 = 0
        L_0x01e8:
            if (r10 == 0) goto L_0x0237
            int r15 = put
            int r15 = r15 + 119
            int r8 = r15 % 128
            fromCode = r8
            int r15 = r15 % r9
            if (r15 != 0) goto L_0x0213
            java.lang.String r8 = "믦뮕㾃ꍹ傭綑딝ڷ፬"
            r11 = 13
            int r11 = android.text.TextUtils.lastIndexOf(r3, r11, r7)     // Catch:{ Exception -> 0x0376 }
            int r11 = -r11
            r15 = 1
            java.lang.Object[] r9 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x0376 }
            getCode(r8, r11, r9)     // Catch:{ Exception -> 0x0376 }
            r8 = r9[r7]     // Catch:{ Exception -> 0x0376 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x0376 }
            java.lang.String r8 = r8.intern()     // Catch:{ Exception -> 0x0376 }
            boolean r8 = r10.CancelReason(r8)     // Catch:{ Exception -> 0x0376 }
            if (r8 == 0) goto L_0x0237
            goto L_0x0235
        L_0x0213:
            java.lang.String r8 = "믦뮕㾃ꍹ傭綑딝ڷ፬"
            int r9 = android.text.TextUtils.lastIndexOf(r3, r11, r7)     // Catch:{ Exception -> 0x0376 }
            int r9 = -r9
            r11 = 1
            java.lang.Object[] r15 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x0376 }
            getCode(r8, r9, r15)     // Catch:{ Exception -> 0x0376 }
            r8 = r15[r7]     // Catch:{ Exception -> 0x0376 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x0376 }
            java.lang.String r8 = r8.intern()     // Catch:{ Exception -> 0x0376 }
            boolean r8 = r10.CancelReason(r8)     // Catch:{ Exception -> 0x0376 }
            if (r8 == 0) goto L_0x0230
            r8 = 0
            goto L_0x0232
        L_0x0230:
            r8 = 79
        L_0x0232:
            if (r8 == 0) goto L_0x0235
            goto L_0x0237
        L_0x0235:
            r8 = 1
            goto L_0x0238
        L_0x0237:
            r8 = 0
        L_0x0238:
            if (r10 == 0) goto L_0x023d
            r9 = 66
            goto L_0x023f
        L_0x023d:
            r9 = 51
        L_0x023f:
            r11 = 66
            if (r9 == r11) goto L_0x0245
            r9 = 0
            goto L_0x0247
        L_0x0245:
            int r9 = r10.values     // Catch:{ Exception -> 0x0376 }
        L_0x0247:
            com.geocomply.internal.GeoComplyClientBluetoothListener r10 = com.geocomply.internal.GeoComplyClientBluetoothListener.BuildConfig((android.content.Context) r23)     // Catch:{ Exception -> 0x0376 }
            r1.valueOf = r10     // Catch:{ Exception -> 0x0376 }
            com.geocomply.workmanager.datatypes.Data$Builder r10 = new com.geocomply.workmanager.datatypes.Data$Builder     // Catch:{ Exception -> 0x0376 }
            r10.<init>()     // Catch:{ Exception -> 0x0376 }
            java.lang.String r11 = "惬悟扙꜈൷秠짻葹?亶㲙슎᫥讁﹯"
            long r20 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)     // Catch:{ Exception -> 0x0376 }
            r17 = 0
            int r15 = (r20 > r17 ? 1 : (r20 == r17 ? 0 : -1))
            int r15 = -r15
            r21 = r0
            r7 = 1
            java.lang.Object[] r0 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x0376 }
            getCode(r11, r15, r0)     // Catch:{ Exception -> 0x0376 }
            r7 = 0
            r0 = r0[r7]     // Catch:{ Exception -> 0x0376 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0376 }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x0376 }
            android.content.ComponentName r7 = r23.getComponentName()     // Catch:{ Exception -> 0x0376 }
            java.lang.String r7 = r7.getClassName()     // Catch:{ Exception -> 0x0376 }
            com.geocomply.workmanager.datatypes.Data$Builder r0 = r10.putString(r0, r7)     // Catch:{ Exception -> 0x0376 }
            java.lang.String r7 = "android_location_providers_warming_up_gelocate_in"
            com.geocomply.workmanager.datatypes.Data$Builder r0 = r0.putBoolean(r7, r6)     // Catch:{ Exception -> 0x0376 }
            java.lang.String r6 = "initial_warm_up_delay_time_ms"
            com.geocomply.workmanager.datatypes.Data$Builder r0 = r0.putLong(r6, r12)     // Catch:{ Exception -> 0x0376 }
            java.lang.String r6 = "warm_up_interval_ms"
            com.geocomply.workmanager.datatypes.Data$Builder r0 = r0.putLong(r6, r4)     // Catch:{ Exception -> 0x0376 }
            java.lang.String r4 = "android_scan_wifi_enabled"
            com.geocomply.workmanager.datatypes.Data$Builder r0 = r0.putBoolean(r4, r14)     // Catch:{ Exception -> 0x0376 }
            java.lang.String r4 = "android_pre_scan_wifi_enabled"
            com.geocomply.workmanager.datatypes.Data$Builder r0 = r0.putBoolean(r4, r8)     // Catch:{ Exception -> 0x0376 }
            java.lang.String r4 = "android_pre_scan_wifi_timeout"
            com.geocomply.workmanager.datatypes.Data$Builder r0 = r0.putInt(r4, r9)     // Catch:{ Exception -> 0x0376 }
            com.geocomply.internal.GeoComplyClientBluetoothListener r4 = r1.valueOf     // Catch:{ Exception -> 0x0376 }
            com.geocomply.workmanager.datatypes.Data r0 = r0.build()     // Catch:{ Exception -> 0x0376 }
            java.util.UUID r0 = r4.values((com.geocomply.workmanager.datatypes.Data) r0)     // Catch:{ Exception -> 0x0376 }
            if (r0 == 0) goto L_0x0306
            java.util.HashMap<java.lang.String, java.lang.String> r4 = r1.getCode     // Catch:{ Exception -> 0x0376 }
            java.lang.String r5 = r23.getLocalClassName()     // Catch:{ Exception -> 0x0376 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0376 }
            r4.put(r5, r0)     // Catch:{ Exception -> 0x0376 }
            java.lang.String r0 = "PredictorProvider prepare a new job base on Screen's Info success -- screen {0}"
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x0376 }
            java.lang.String r6 = r23.getLocalClassName()     // Catch:{ Exception -> 0x0376 }
            r7 = 0
            r5[r7] = r6     // Catch:{ Exception -> 0x0376 }
            r6 = 2
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x02fd }
            r8[r4] = r5     // Catch:{ all -> 0x02fd }
            r8[r7] = r0     // Catch:{ all -> 0x02fd }
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x02fd }
            r9 = 0
            int r0 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            int r0 = 42 - r0
            int r3 = android.text.TextUtils.indexOf(r3, r3, r7)     // Catch:{ all -> 0x02fd }
            int r3 = r3 + 10024
            int r4 = android.graphics.Color.green(r7)     // Catch:{ all -> 0x02fd }
            int r4 = 12278 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x02fd }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r3, r4)     // Catch:{ all -> 0x02fd }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02fd }
            r3 = 2
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x02fd }
            r4 = 0
            r3[r4] = r2     // Catch:{ all -> 0x02fd }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r4 = 1
            r3[r4] = r2     // Catch:{ all -> 0x02fd }
            r4 = r21
            java.lang.reflect.Method r0 = r0.getMethod(r4, r3)     // Catch:{ all -> 0x02fd }
            r2 = 0
            r0.invoke(r2, r8)     // Catch:{ all -> 0x02fd }
            return
        L_0x02fd:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0376 }
            if (r2 == 0) goto L_0x0305
            throw r2     // Catch:{ Exception -> 0x0376 }
        L_0x0305:
            throw r0     // Catch:{ Exception -> 0x0376 }
        L_0x0306:
            r4 = r21
            java.lang.String r0 = "PredictorProvider prepare a new job base on Screen's Info failure -- screen {0}"
            r3 = 1
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x0376 }
            java.lang.String r6 = r23.getLocalClassName()     // Catch:{ Exception -> 0x0376 }
            r7 = 0
            r5[r7] = r6     // Catch:{ Exception -> 0x0376 }
            r6 = 2
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x0351 }
            r8[r3] = r5     // Catch:{ all -> 0x0351 }
            r8[r7] = r0     // Catch:{ all -> 0x0351 }
            float r0 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0351 }
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            int r0 = r0 + 41
            int r3 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0351 }
            int r3 = r3 >> 8
            int r3 = r3 + 10024
            long r5 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0351 }
            r9 = 0
            int r7 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            int r5 = 12279 - r7
            char r5 = (char) r5     // Catch:{ all -> 0x0351 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r3, r5)     // Catch:{ all -> 0x0351 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0351 }
            r3 = 2
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x0351 }
            r5 = 0
            r3[r5] = r2     // Catch:{ all -> 0x0351 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r5 = 1
            r3[r5] = r2     // Catch:{ all -> 0x0351 }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r3)     // Catch:{ all -> 0x0351 }
            r2 = 0
            r0.invoke(r2, r8)     // Catch:{ all -> 0x0351 }
            goto L_0x0375
        L_0x0351:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0376 }
            if (r2 == 0) goto L_0x0359
            throw r2     // Catch:{ Exception -> 0x0376 }
        L_0x0359:
            throw r0     // Catch:{ Exception -> 0x0376 }
        L_0x035a:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0376 }
            if (r2 == 0) goto L_0x0362
            throw r2     // Catch:{ Exception -> 0x0376 }
        L_0x0362:
            throw r0     // Catch:{ Exception -> 0x0376 }
        L_0x0363:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0376 }
            if (r2 == 0) goto L_0x036b
            throw r2     // Catch:{ Exception -> 0x0376 }
        L_0x036b:
            throw r0     // Catch:{ Exception -> 0x0376 }
        L_0x036c:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0376 }
            if (r2 == 0) goto L_0x0374
            throw r2     // Catch:{ Exception -> 0x0376 }
        L_0x0374:
            throw r0     // Catch:{ Exception -> 0x0376 }
        L_0x0375:
            return
        L_0x0376:
            r0 = move-exception
            r0.printStackTrace()
            return
        L_0x037b:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0383
            throw r2
        L_0x0383:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.keySet.onActivityCreated(android.app.Activity, android.os.Bundle):void");
    }

    public final void onActivityDestroyed(@NonNull Activity activity) {
        boolean z10;
        boolean z11;
        int i10 = fromCode + 49;
        put = i10 % 128;
        int i11 = i10 % 2;
        try {
            if (this.BuildConfig.size() > 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                int i12 = put + 31;
                fromCode = i12 % 128;
                if (i12 % 2 == 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    this.BuildConfig.pop();
                } else {
                    this.BuildConfig.pop();
                    int i13 = 55 / 0;
                }
            }
            String str = this.getCode.get(activity.getLocalClassName());
            if (!TextUtils.isEmpty(str)) {
                Data.Builder builder = new Data.Builder();
                Object[] objArr = new Object[1];
                getCode("⊬⋙ꓱꎌ쯉絿몊", ExpandableListView.getPackedPositionGroup(0) + 1, objArr);
                boolean code = this.valueOf.getCode(stopMyIpService.BuildConfig.DESTROY_JOB, builder.putString(((String) objArr[0]).intern(), str).build());
                StringBuilder sb2 = new StringBuilder("PredictorProvider activity ");
                sb2.append(activity.getLocalClassName());
                sb2.append(" destroy Predictor Job : ");
                sb2.append(code);
                ((Class) getCode.CancelReason(View.getDefaultSize(0, 0) + 41, 10024 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 12278))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
                this.getCode.remove(activity.getLocalClassName());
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

    public final void onActivityPaused(@NonNull Activity activity) {
        int i10 = fromCode + 95;
        put = i10 % 128;
        if ((i10 % 2 != 0 ? (char) 7 : 1) != 1) {
            int i11 = 76 / 0;
        }
    }

    public final void onActivityResumed(@NonNull Activity activity) {
        int i10 = put + 51;
        fromCode = i10 % 128;
        int i11 = i10 % 2;
    }

    public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        int i10 = put + 73;
        fromCode = i10 % 128;
        int i11 = i10 % 2;
    }

    public final void onActivityStarted(@NonNull Activity activity) {
        int i10 = fromCode + 71;
        put = i10 % 128;
        int i11 = i10 % 2;
        try {
            String str = this.getCode.get(activity.getLocalClassName());
            if (!TextUtils.isEmpty(str)) {
                Data.Builder builder = new Data.Builder();
                Object[] objArr = new Object[1];
                getCode("⊬⋙ꓱꎌ쯉絿몊", -(ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), objArr);
                boolean code = this.valueOf.getCode(stopMyIpService.BuildConfig.RESTART_JOB, builder.putString(((String) objArr[0]).intern(), str).build());
                StringBuilder sb2 = new StringBuilder("PredictorProvider activity ");
                sb2.append(activity.getLocalClassName());
                sb2.append(" start Predictor Job : ");
                sb2.append(code);
                ((Class) getCode.CancelReason((ViewConfiguration.getFadingEdgeLength() >> 16) + 41, TextUtils.getCapsMode("", 0, 0) + 10024, (char) (MotionEvent.axisFromString("") + 12279))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
                int i12 = fromCode + 81;
                put = i12 % 128;
                int i13 = i12 % 2;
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

    public final void onActivityStopped(@NonNull Activity activity) {
        int i10 = fromCode + 123;
        put = i10 % 128;
        int i11 = i10 % 2;
        try {
            String str = this.getCode.get(activity.getLocalClassName());
            if (!TextUtils.isEmpty(str)) {
                Data.Builder builder = new Data.Builder();
                Object[] objArr = new Object[1];
                getCode("⊬⋙ꓱꎌ쯉絿몊", View.combineMeasuredStates(0, 0) + 1, objArr);
                boolean code = this.valueOf.getCode(stopMyIpService.BuildConfig.PAUSE_JOB, builder.putString(((String) objArr[0]).intern(), str).build());
                StringBuilder sb2 = new StringBuilder("PredictorProvider activity ");
                sb2.append(activity.getLocalClassName());
                sb2.append(" stop Predictor Job : ");
                sb2.append(code);
                ((Class) getCode.CancelReason(42 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), View.combineMeasuredStates(0, 0) + 10024, (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 12278))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
            }
            int i12 = fromCode + 33;
            put = i12 % 128;
            int i13 = i12 % 2;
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
            long r1 = CustomFields     // Catch:{ all -> 0x0046 }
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
            long r6 = CustomFields     // Catch:{ all -> 0x0046 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.keySet.getCode(java.lang.String, int, java.lang.Object[]):void");
    }
}
