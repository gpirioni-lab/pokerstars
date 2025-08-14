package com.geocomply.client;

import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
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
import com.geocomply.client.IGeoComplyClient;
import com.geocomply.internal.getCode;
import java.util.Map;
import net.sf.scuba.smartcards.ISO7816;

public class GeoComplyClient implements IGeoComplyClient {
    public static boolean CancelReason;
    @VisibleForTesting
    private static volatile GeoComplyClient GeoComplyClient;
    private static final Object setData = new Object();
    public static boolean valueOf;
    public static keySet values;
    private Context BuildConfig;
    private String ClientDeviceConfigListenerNotFoundException = "";
    private String CustomFields = "";
    private GeoComplyClientStopUpdatingListener DependenciesNotFoundException;
    private GeoComplyClientBluetoothListener DisabledBluetoothException;
    private Object DisabledIndoorGeolocationException$67989b9f;
    private GeoComplyClientLogListener EncryptRequestException;
    private GeoComplyClientDeviceConfigListener Error;
    private GeoComplyClientListener clear;
    private String fromCode = "";
    private String get = "";
    private String getCode = "";
    private String getCustomFields = "";
    private String getMessage = "";
    private isNeedRetry init;
    private getCode isNeedRetry;
    private String keySet = "";
    private ReasonCode put;
    private CustomFields remove;

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0202 A[Catch:{ all -> 0x0248, all -> 0x023f, all -> 0x0236, Exception -> 0x0251 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0204 A[Catch:{ all -> 0x0248, all -> 0x023f, all -> 0x0236, Exception -> 0x0251 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0207 A[Catch:{ all -> 0x0248, all -> 0x023f, all -> 0x0236, Exception -> 0x0251 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x020a A[Catch:{ all -> 0x0248, all -> 0x023f, all -> 0x0236, Exception -> 0x0251 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private GeoComplyClient(android.content.Context r18) throws com.geocomply.client.DependenciesNotFoundException, com.geocomply.client.IncompatibleTargetSDKVersionException {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.String r3 = "values"
            r17.<init>()
            java.lang.String r4 = ""
            r1.getCode = r4
            r1.fromCode = r4
            r1.ClientDeviceConfigListenerNotFoundException = r4
            r1.getMessage = r4
            r1.CustomFields = r4
            r1.getCustomFields = r4
            r1.keySet = r4
            r1.get = r4
            int r5 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r5 = r5 >> 24
            int r5 = 33 - r5
            r6 = 0
            int r7 = android.view.View.MeasureSpec.getSize(r6)
            int r8 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r8 = r8 >> 8
            int r8 = 29440 - r8
            char r8 = (char) r8
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r8)
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.String r7 = "onBluetoothDisable"
            java.lang.reflect.Field r5 = r5.getDeclaredField(r7)
            r7 = 0
            r5.setInt(r7, r6)
            r5 = 1
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x02ac }
            r8[r6] = r0     // Catch:{ all -> 0x02ac }
            int r9 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x02ac }
            int r9 = r9 >> 16
            int r9 = r9 + 45
            int r10 = android.graphics.Color.green(r6)     // Catch:{ all -> 0x02ac }
            int r10 = 1484 - r10
            int r11 = android.os.Process.myTid()     // Catch:{ all -> 0x02ac }
            int r11 = r11 >> 22
            char r11 = (char) r11     // Catch:{ all -> 0x02ac }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)     // Catch:{ all -> 0x02ac }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x02ac }
            java.lang.Class[] r10 = new java.lang.Class[r5]     // Catch:{ all -> 0x02ac }
            java.lang.Class<android.content.Context> r11 = android.content.Context.class
            r10[r6] = r11     // Catch:{ all -> 0x02ac }
            java.lang.reflect.Constructor r9 = r9.getDeclaredConstructor(r10)     // Catch:{ all -> 0x02ac }
            java.lang.Object r8 = r9.newInstance(r8)     // Catch:{ all -> 0x02ac }
            r1.DisabledIndoorGeolocationException$67989b9f = r8
            r1.BuildConfig = r0
            com.geocomply.client.CustomFields r0 = new com.geocomply.client.CustomFields
            r0.<init>()
            r1.remove = r0
            com.geocomply.client.isNeedRetry r0 = new com.geocomply.client.isNeedRetry
            r0.<init>()
            r1.init = r0
            com.geocomply.internal.getCode r0 = new com.geocomply.internal.getCode
            r0.<init>()
            r1.isNeedRetry = r0
            java.lang.Object r8 = r1.DisabledIndoorGeolocationException$67989b9f
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x02a3 }
            r9[r6] = r0     // Catch:{ all -> 0x02a3 }
            int r0 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x02a3 }
            int r0 = r0 >> 16
            int r0 = r0 + 33
            float r10 = android.util.TypedValue.complexToFloat(r6)     // Catch:{ all -> 0x02a3 }
            r11 = 0
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            r12 = 48
            int r12 = android.text.TextUtils.indexOf(r4, r12)     // Catch:{ all -> 0x02a3 }
            int r12 = 29439 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x02a3 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r10, r12)     // Catch:{ all -> 0x02a3 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02a3 }
            java.lang.String r10 = "valueOf"
            java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x02a3 }
            java.lang.Class<com.geocomply.internal.getCode> r13 = com.geocomply.internal.getCode.class
            r12[r6] = r13     // Catch:{ all -> 0x02a3 }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r12)     // Catch:{ all -> 0x02a3 }
            r0.invoke(r8, r9)     // Catch:{ all -> 0x02a3 }
            com.geocomply.client.isNeedRetry r0 = r1.init
            com.geocomply.internal.getCode r8 = r1.isNeedRetry
            r0.BuildConfig((com.geocomply.internal.getCode) r8)
            java.lang.Object r0 = r1.DisabledIndoorGeolocationException$67989b9f
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)
            int r8 = r8 + 33
            int r9 = android.view.KeyEvent.keyCodeFromString(r4)
            r12 = 0
            int r10 = android.widget.ExpandableListView.getPackedPositionChild(r12)
            int r10 = r10 + 29441
            char r10 = (char) r10
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)
            java.lang.Class r8 = (java.lang.Class) r8
            java.lang.String r9 = "ReasonCode"
            java.lang.reflect.Field r8 = r8.getDeclaredField(r9)
            java.lang.Object r0 = r8.get(r0)
            com.geocomply.internal.stopMyIpService r0 = (com.geocomply.internal.stopMyIpService) r0
            java.lang.String r8 = "PredictorProvider:init triggered!"
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x029a }
            r9[r6] = r8     // Catch:{ all -> 0x029a }
            int r8 = android.graphics.Color.red(r6)     // Catch:{ all -> 0x029a }
            int r8 = 41 - r8
            long r14 = android.widget.ExpandableListView.getPackedPositionForGroup(r6)     // Catch:{ all -> 0x029a }
            int r10 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            int r10 = r10 + 10024
            int r14 = android.view.MotionEvent.axisFromString(r4)     // Catch:{ all -> 0x029a }
            int r14 = 12277 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x029a }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r10, r14)     // Catch:{ all -> 0x029a }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x029a }
            java.lang.Class[] r10 = new java.lang.Class[r5]     // Catch:{ all -> 0x029a }
            r10[r6] = r2     // Catch:{ all -> 0x029a }
            java.lang.reflect.Method r8 = r8.getMethod(r3, r10)     // Catch:{ all -> 0x029a }
            r8.invoke(r7, r9)     // Catch:{ all -> 0x029a }
            if (r0 != 0) goto L_0x0153
            java.lang.String r0 = "PredictorProvider:init skipped because predictor is null!"
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x014a }
            r4[r6] = r0     // Catch:{ all -> 0x014a }
            int r0 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x014a }
            int r0 = r0 >> 16
            int r0 = r0 + 41
            int r8 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x014a }
            int r8 = r8 >> 8
            int r8 = r8 + 10024
            int r9 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x014a }
            int r9 = r9 >> 16
            int r9 = 12278 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x014a }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r8, r9)     // Catch:{ all -> 0x014a }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x014a }
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x014a }
            r5[r6] = r2     // Catch:{ all -> 0x014a }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r5)     // Catch:{ all -> 0x014a }
            r0.invoke(r7, r4)     // Catch:{ all -> 0x014a }
            return
        L_0x014a:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0152
            throw r2
        L_0x0152:
            throw r0
        L_0x0153:
            android.content.Context r8 = r1.BuildConfig     // Catch:{ Exception -> 0x0251 }
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0248 }
            r9[r6] = r8     // Catch:{ all -> 0x0248 }
            int r8 = android.graphics.Color.red(r6)     // Catch:{ all -> 0x0248 }
            int r8 = 42 - r8
            int r10 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0248 }
            int r10 = r10 >> 8
            int r10 = 9598 - r10
            int r14 = android.os.Process.getThreadPriority(r6)     // Catch:{ all -> 0x0248 }
            int r14 = r14 + 20
            int r14 = r14 >> 6
            r15 = 44260(0xace4, float:6.2021E-41)
            int r14 = r14 + r15
            char r14 = (char) r14     // Catch:{ all -> 0x0248 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r10, r14)     // Catch:{ all -> 0x0248 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0248 }
            java.lang.String r10 = "Error"
            java.lang.Class[] r14 = new java.lang.Class[r5]     // Catch:{ all -> 0x0248 }
            java.lang.Class<android.content.Context> r16 = android.content.Context.class
            r14[r6] = r16     // Catch:{ all -> 0x0248 }
            java.lang.reflect.Method r8 = r8.getMethod(r10, r14)     // Catch:{ all -> 0x0248 }
            java.lang.Object r8 = r8.invoke(r7, r9)     // Catch:{ all -> 0x0248 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x0248 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x0248 }
            android.content.Context r9 = r1.BuildConfig     // Catch:{ Exception -> 0x0251 }
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ all -> 0x023f }
            r10[r6] = r9     // Catch:{ all -> 0x023f }
            int r9 = android.view.MotionEvent.axisFromString(r4)     // Catch:{ all -> 0x023f }
            int r9 = 41 - r9
            float r14 = android.graphics.PointF.length(r11, r11)     // Catch:{ all -> 0x023f }
            int r11 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            int r11 = 9598 - r11
            int r14 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x023f }
            int r14 = r14 >> 8
            int r14 = r14 + r15
            char r14 = (char) r14     // Catch:{ all -> 0x023f }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r14)     // Catch:{ all -> 0x023f }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x023f }
            java.lang.String r11 = "BuildConfig"
            java.lang.Class[] r14 = new java.lang.Class[r5]     // Catch:{ all -> 0x023f }
            java.lang.Class<android.content.Context> r16 = android.content.Context.class
            r14[r6] = r16     // Catch:{ all -> 0x023f }
            java.lang.reflect.Method r9 = r9.getMethod(r11, r14)     // Catch:{ all -> 0x023f }
            java.lang.Object r9 = r9.invoke(r7, r10)     // Catch:{ all -> 0x023f }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ all -> 0x023f }
            int r9 = r9.intValue()     // Catch:{ all -> 0x023f }
            int r10 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0236 }
            byte r10 = (byte) r10     // Catch:{ all -> 0x0236 }
            int r10 = 41 - r10
            int r4 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x0236 }
            int r4 = 9598 - r4
            int r11 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0236 }
            int r11 = r11 >> 16
            int r15 = r15 - r11
            char r11 = (char) r15     // Catch:{ all -> 0x0236 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r10, r4, r11)     // Catch:{ all -> 0x0236 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0236 }
            java.lang.String r10 = "getCode"
            java.lang.reflect.Method r4 = r4.getMethod(r10, r7)     // Catch:{ all -> 0x0236 }
            java.lang.Object r4 = r4.invoke(r7, r7)     // Catch:{ all -> 0x0236 }
            com.geocomply.internal.getCustomFields r4 = (com.geocomply.internal.getCustomFields) r4     // Catch:{ all -> 0x0236 }
            if (r4 == 0) goto L_0x01f7
            boolean r10 = r4.valueOf     // Catch:{ Exception -> 0x0251 }
            if (r10 == 0) goto L_0x01f7
            r10 = 1
            goto L_0x01f8
        L_0x01f7:
            r10 = 0
        L_0x01f8:
            if (r4 == 0) goto L_0x0204
            java.lang.String r11 = "init"
            boolean r11 = r4.CancelReason(r11)     // Catch:{ Exception -> 0x0251 }
            if (r11 == 0) goto L_0x0204
            r11 = 1
            goto L_0x0205
        L_0x0204:
            r11 = 0
        L_0x0205:
            if (r4 == 0) goto L_0x020a
            int r4 = r4.values     // Catch:{ Exception -> 0x0251 }
            goto L_0x020b
        L_0x020a:
            r4 = 0
        L_0x020b:
            com.geocomply.workmanager.datatypes.Data$Builder r14 = new com.geocomply.workmanager.datatypes.Data$Builder     // Catch:{ Exception -> 0x0251 }
            r14.<init>()     // Catch:{ Exception -> 0x0251 }
            java.lang.String r15 = "android_location_providers_warming_up_init"
            com.geocomply.workmanager.datatypes.Data$Builder r8 = r14.putBoolean(r15, r8)     // Catch:{ Exception -> 0x0251 }
            java.lang.String r14 = "android_location_providers_warming_up_duration_ms_211"
            com.geocomply.workmanager.datatypes.Data$Builder r8 = r8.putInt(r14, r9)     // Catch:{ Exception -> 0x0251 }
            java.lang.String r9 = "android_scan_wifi_enabled"
            com.geocomply.workmanager.datatypes.Data$Builder r8 = r8.putBoolean(r9, r10)     // Catch:{ Exception -> 0x0251 }
            java.lang.String r9 = "android_pre_scan_wifi_enabled"
            com.geocomply.workmanager.datatypes.Data$Builder r8 = r8.putBoolean(r9, r11)     // Catch:{ Exception -> 0x0251 }
            java.lang.String r9 = "android_pre_scan_wifi_timeout"
            com.geocomply.workmanager.datatypes.Data$Builder r4 = r8.putInt(r9, r4)     // Catch:{ Exception -> 0x0251 }
            com.geocomply.workmanager.datatypes.Data r4 = r4.build()     // Catch:{ Exception -> 0x0251 }
            r0.CancelReason(r4)     // Catch:{ Exception -> 0x0251 }
            return
        L_0x0236:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x0251 }
            if (r4 == 0) goto L_0x023e
            throw r4     // Catch:{ Exception -> 0x0251 }
        L_0x023e:
            throw r0     // Catch:{ Exception -> 0x0251 }
        L_0x023f:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x0251 }
            if (r4 == 0) goto L_0x0247
            throw r4     // Catch:{ Exception -> 0x0251 }
        L_0x0247:
            throw r0     // Catch:{ Exception -> 0x0251 }
        L_0x0248:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x0251 }
            if (r4 == 0) goto L_0x0250
            throw r4     // Catch:{ Exception -> 0x0251 }
        L_0x0250:
            throw r0     // Catch:{ Exception -> 0x0251 }
        L_0x0251:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r8 = "PredictorProvider:init: not start because there is an error. Details: "
            r4.<init>(r8)
            java.lang.String r0 = r0.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x0291 }
            r4[r6] = r0     // Catch:{ all -> 0x0291 }
            int r0 = android.view.View.getDefaultSize(r6, r6)     // Catch:{ all -> 0x0291 }
            int r0 = 41 - r0
            int r8 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0291 }
            int r8 = r8 >> 8
            int r8 = 10024 - r8
            long r9 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0291 }
            int r11 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            int r9 = 12279 - r11
            char r9 = (char) r9     // Catch:{ all -> 0x0291 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r8, r9)     // Catch:{ all -> 0x0291 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0291 }
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x0291 }
            r5[r6] = r2     // Catch:{ all -> 0x0291 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r5)     // Catch:{ all -> 0x0291 }
            r0.invoke(r7, r4)     // Catch:{ all -> 0x0291 }
            return
        L_0x0291:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0299
            throw r2
        L_0x0299:
            throw r0
        L_0x029a:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x02a2
            throw r2
        L_0x02a2:
            throw r0
        L_0x02a3:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x02ab
            throw r2
        L_0x02ab:
            throw r0
        L_0x02ac:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x02b4
            throw r2
        L_0x02b4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.GeoComplyClient.<init>(android.content.Context):void");
    }

    private void getCode() throws InvalidLicenseFormatException, IsUpdatingLocationException, GeolocationInProgressException {
        Throwable cause;
        Class<String> cls = String.class;
        Object obj = this.DisabledIndoorGeolocationException$67989b9f;
        try {
            ((Class) getCode.CancelReason(KeyEvent.normalizeMetaState(0) + 33, MotionEvent.axisFromString("") + 1, (char) (29440 - (ViewConfiguration.getScrollBarSize() >> 8)))).getMethod("valueOf", new Class[]{cls}).invoke(obj, new Object[]{this.keySet});
            Object obj2 = this.DisabledIndoorGeolocationException$67989b9f;
            try {
                ((Class) getCode.CancelReason(33 - TextUtils.indexOf("", "", 0), KeyEvent.keyCodeFromString(""), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 29440))).getMethod("put", new Class[]{cls}).invoke(obj2, new Object[]{this.getMessage});
                Object obj3 = this.DisabledIndoorGeolocationException$67989b9f;
                try {
                    ((Class) getCode.CancelReason(33 - (ViewConfiguration.getTouchSlop() >> 8), 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), (char) (View.getDefaultSize(0, 0) + 29440))).getMethod("ClientDeviceConfigListenerNotFoundException", new Class[]{cls}).invoke(obj3, new Object[]{this.CustomFields});
                    Object obj4 = this.DisabledIndoorGeolocationException$67989b9f;
                    try {
                        ((Class) getCode.CancelReason(33 - (Process.myTid() >> 22), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 1, (char) (View.resolveSizeAndState(0, 0, 0) + 29440))).getMethod("fromCode", new Class[]{cls}).invoke(obj4, new Object[]{this.ClientDeviceConfigListenerNotFoundException});
                        Object obj5 = this.DisabledIndoorGeolocationException$67989b9f;
                        try {
                            ((Class) getCode.CancelReason((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 33, ViewConfiguration.getJumpTapTimeout() >> 16, (char) (29440 - Gravity.getAbsoluteGravity(0, 0)))).getMethod("getCode", new Class[]{ReasonCode.class}).invoke(obj5, new Object[]{this.put});
                            Object obj6 = this.DisabledIndoorGeolocationException$67989b9f;
                            try {
                                ((Class) getCode.CancelReason(33 - Color.red(0), -1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (29440 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)))).getMethod("getMessage", new Class[]{cls}).invoke(obj6, new Object[]{this.get});
                                Object obj7 = this.DisabledIndoorGeolocationException$67989b9f;
                                try {
                                    ((Class) getCode.CancelReason((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 33, TextUtils.indexOf("", "", 0), (char) (TextUtils.getOffsetAfter("", 0) + 29440))).getMethod("getCode", new Class[]{GeoComplyClientListener.class}).invoke(obj7, new Object[]{this.clear});
                                    Object obj8 = this.DisabledIndoorGeolocationException$67989b9f;
                                    try {
                                        ((Class) getCode.CancelReason((ViewConfiguration.getEdgeSlop() >> 16) + 33, (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 1, (char) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 29439))).getMethod("BuildConfig", new Class[]{GeoComplyClientDeviceConfigListener.class}).invoke(obj8, new Object[]{this.Error});
                                        Object obj9 = this.DisabledIndoorGeolocationException$67989b9f;
                                        try {
                                            ((Class) getCode.CancelReason(33 - View.getDefaultSize(0, 0), Color.alpha(0), (char) (TextUtils.indexOf("", "", 0) + 29440))).getMethod("BuildConfig", new Class[]{GeoComplyClientStopUpdatingListener.class}).invoke(obj9, new Object[]{this.DependenciesNotFoundException});
                                            Object obj10 = this.DisabledIndoorGeolocationException$67989b9f;
                                            try {
                                                ((Class) getCode.CancelReason((ViewConfiguration.getScrollBarSize() >> 8) + 33, View.resolveSize(0, 0), (char) (29440 - View.getDefaultSize(0, 0)))).getMethod("getCode", new Class[]{GeoComplyClientBluetoothListener.class}).invoke(obj10, new Object[]{this.DisabledBluetoothException});
                                                try {
                                                    ((CustomFields) ((Class) getCode.CancelReason(-16777183 - Color.rgb(0, 0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (29440 - TextUtils.indexOf("", "", 0, 0)))).getMethod("getLogEventListener", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null)).clear();
                                                    CustomFields customFields = this.remove;
                                                    if (customFields != null) {
                                                        for (Map.Entry next : customFields.getCustomFields().entrySet()) {
                                                            try {
                                                                ((CustomFields) ((Class) getCode.CancelReason(33 - TextUtils.indexOf("", ""), View.resolveSize(0, 0), (char) ((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 29439))).getMethod("getLogEventListener", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null)).put((String) next.getKey(), (String) next.getValue());
                                                            } catch (Throwable th2) {
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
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
                } finally {
                    Throwable cause9 = th.getCause();
                    if (cause9 != null) {
                        throw cause9;
                    }
                }
            } finally {
                Throwable cause10 = th.getCause();
                if (cause10 != null) {
                    throw cause10;
                }
            }
        } finally {
            Throwable cause11 = th.getCause();
            if (cause11 != null) {
                throw cause11;
            }
        }
    }

    public static GeoComplyClient getInstance(@NonNull Context context) throws DependenciesNotFoundException, IncompatibleTargetSDKVersionException {
        if (GeoComplyClient == null) {
            synchronized (setData) {
                if (GeoComplyClient == null) {
                    GeoComplyClient = new GeoComplyClient(context.getApplicationContext());
                }
            }
        }
        return GeoComplyClient;
    }

    public static void init(Application application) {
        try {
            CancelReason = true;
            if (application != null) {
                ((Class) getCode.CancelReason((ViewConfiguration.getWindowTouchSlop() >> 8) + 49, 11089 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) ('0' - AndroidCharacter.getMirror('0')))).getMethod("CancelReason", new Class[]{Context.class}).invoke((Object) null, new Object[]{application.getApplicationContext()});
                valueOf = ((Boolean) ((Class) getCode.CancelReason(AndroidCharacter.getMirror('0') - 6, KeyEvent.keyCodeFromString("") + 9598, (char) (44260 - (ViewConfiguration.getTouchSlop() >> 8)))).getMethod("keySet", new Class[]{Context.class}).invoke((Object) null, new Object[]{application.getApplicationContext()})).booleanValue();
                StringBuilder sb2 = new StringBuilder("Init application : isCollectGeolocateScreen = ");
                sb2.append(valueOf);
                ((Class) getCode.CancelReason((ViewConfiguration.getKeyRepeatDelay() >> 16) + 41, TextUtils.indexOf("", '0') + 10025, (char) (TextUtils.indexOf("", "", 0) + 12278))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
                if (valueOf) {
                    keySet code = keySet.getCode();
                    values = code;
                    application.registerActivityLifecycleCallbacks(code);
                }
                getInstance(application.getApplicationContext());
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public void ackMyIpSuccess() {
        this.init.valueOf();
    }

    public void cancelCurrentGeolocation(CancelReason cancelReason, String str, GeoComplyClientGeolocationCancellationListener geoComplyClientGeolocationCancellationListener) {
        Object obj = this.DisabledIndoorGeolocationException$67989b9f;
        try {
            Object[] objArr = new Object[3];
            objArr[2] = geoComplyClientGeolocationCancellationListener;
            objArr[1] = str;
            objArr[0] = cancelReason;
            ((Class) getCode.CancelReason(33 - (ViewConfiguration.getTapTimeout() >> 16), ImageFormat.getBitsPerPixel(0) + 1, (char) (ImageFormat.getBitsPerPixel(0) + 29441))).getMethod("getCode", new Class[]{CancelReason.class, String.class, GeoComplyClientGeolocationCancellationListener.class}).invoke(obj, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public String getCurrentUserSessionID() {
        return this.get;
    }

    public synchronized CustomFields getCustomFields() {
        return this.remove;
    }

    public GeoComplyClientDeviceConfigListener getDeviceConfigEventListener() {
        return this.Error;
    }

    public GeoComplyClientListener getEventListener() {
        return this.clear;
    }

    public synchronized String getGeolocationReason() {
        return this.ClientDeviceConfigListenerNotFoundException;
    }

    @Deprecated
    public GeoComplyClientLogListener getLogEventListener() {
        return this.EncryptRequestException;
    }

    public synchronized ReasonCode getReasonCode() {
        return this.put;
    }

    public String getRequestUUID() {
        try {
            return (String) ((Class) getCode.CancelReason(TextUtils.indexOf("", "", 0, 0) + 33, (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 1, (char) (Color.blue(0) + 29440))).getMethod("GeoComplyClient", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public synchronized String getUserId() {
        return this.getMessage;
    }

    public synchronized String getUserPhoneNumber() {
        return this.CustomFields;
    }

    public boolean hasAppUsagePermission() {
        try {
            return ((Boolean) ((Class) getCode.CancelReason(33 - Color.blue(0), -1 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 29440))).getMethod("setEventListener", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null)).booleanValue();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public void invalidateUserSession() {
        this.get = "";
        try {
            ((Class) getCode.CancelReason(33 - KeyEvent.normalizeMetaState(0), Color.alpha(0), (char) ((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 29439))).getMethod("getDeviceConfigEventListener", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public boolean isGeolocationInProgress() {
        try {
            return ((Boolean) ((Class) getCode.CancelReason(33 - TextUtils.getTrimmedLength(""), ExpandableListView.getPackedPositionType(0), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 29439))).getMethod("hasAppUsagePermission", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null)).booleanValue();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public synchronized boolean isLocationServicesEnabled(IGeoComplyClient.LocationServiceType locationServiceType) {
        try {
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
        return ((Boolean) ((Class) getCode.CancelReason(TextUtils.indexOf("", '0', 0) + 34, Drawable.resolveOpacity(0, 0), (char) (Color.blue(0) + 29440))).getMethod("valueOf", new Class[]{IGeoComplyClient.LocationServiceType.class}).invoke(this.DisabledIndoorGeolocationException$67989b9f, new Object[]{locationServiceType})).booleanValue();
    }

    public boolean isMyIpServiceRunning() {
        return this.init.values();
    }

    public boolean isUpdating() {
        try {
            return ((Boolean) ((Class) getCode.CancelReason(33 - (ViewConfiguration.getJumpTapTimeout() >> 16), -1 - TextUtils.lastIndexOf("", '0'), (char) (TextUtils.getOffsetAfter("", 0) + 29440))).getMethod("startUpdating", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null)).booleanValue();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0086, code lost:
        if (((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 30, android.view.View.resolveSize(0, 0) + 889, (char) (android.graphics.Color.rgb(0, 0, 0) + okhttp3.internal.http2.Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE))).isInstance(r11.DisabledIndoorGeolocationException$67989b9f) != false) goto L_0x0088;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void requestGeolocation() throws com.geocomply.client.DependenciesNotFoundException, com.geocomply.client.NetworkConnectionException, com.geocomply.client.InvalidLicenseFormatException, com.geocomply.client.ClientDeviceConfigListenerNotFoundException, com.geocomply.client.PermissionNotGrantedException, com.geocomply.client.IsUpdatingLocationException, com.geocomply.client.GeolocationInProgressException {
        /*
            r11 = this;
            monitor-enter(r11)
            java.lang.Object r0 = r11.DisabledIndoorGeolocationException$67989b9f     // Catch:{ all -> 0x011a }
            r1 = 0
            float r2 = android.util.TypedValue.complexToFloat(r1)     // Catch:{ all -> 0x0111 }
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            int r2 = 33 - r2
            int r4 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0111 }
            int r4 = r4 >> 16
            int r5 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0111 }
            int r5 = r5 >> 24
            int r5 = r5 + 29440
            char r5 = (char) r5     // Catch:{ all -> 0x0111 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x0111 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0111 }
            java.lang.String r4 = "hasAppUsagePermission"
            r5 = 0
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x0111 }
            java.lang.Object r0 = r2.invoke(r0, r5)     // Catch:{ all -> 0x0111 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0111 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0111 }
            if (r0 != 0) goto L_0x0105
            boolean r0 = r11.isUpdating()     // Catch:{ all -> 0x011a }
            if (r0 != 0) goto L_0x00f9
            java.lang.Object r0 = r11.DisabledIndoorGeolocationException$67989b9f     // Catch:{ all -> 0x011a }
            int r2 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x011a }
            int r2 = r2 >> 16
            int r2 = 35 - r2
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x011a }
            int r4 = r4 >> 16
            int r4 = r4 + 1043
            long r6 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x011a }
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r10 = r10 + -1
            char r6 = (char) r10     // Catch:{ all -> 0x011a }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r6)     // Catch:{ all -> 0x011a }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x011a }
            boolean r0 = r2.isInstance(r0)     // Catch:{ all -> 0x011a }
            if (r0 != 0) goto L_0x0088
            java.lang.Object r0 = r11.DisabledIndoorGeolocationException$67989b9f     // Catch:{ all -> 0x011a }
            long r6 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x011a }
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r2 = r2 + 30
            int r4 = android.view.View.resolveSize(r1, r1)     // Catch:{ all -> 0x011a }
            int r4 = r4 + 889
            r6 = 16777216(0x1000000, float:2.3509887E-38)
            int r7 = android.graphics.Color.rgb(r1, r1, r1)     // Catch:{ all -> 0x011a }
            int r7 = r7 + r6
            char r6 = (char) r7     // Catch:{ all -> 0x011a }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r6)     // Catch:{ all -> 0x011a }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x011a }
            boolean r0 = r2.isInstance(r0)     // Catch:{ all -> 0x011a }
            if (r0 == 0) goto L_0x00ba
        L_0x0088:
            android.content.Context r0 = r11.BuildConfig     // Catch:{ all -> 0x011a }
            r2 = 1
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x00f0 }
            r4[r1] = r0     // Catch:{ all -> 0x00f0 }
            java.lang.String r0 = ""
            int r0 = android.os.Process.getGidForName(r0)     // Catch:{ all -> 0x00f0 }
            int r0 = r0 + 46
            java.lang.String r6 = ""
            int r6 = android.text.TextUtils.getCapsMode(r6, r1, r1)     // Catch:{ all -> 0x00f0 }
            int r6 = 1484 - r6
            int r7 = android.view.KeyEvent.normalizeMetaState(r1)     // Catch:{ all -> 0x00f0 }
            char r7 = (char) r7     // Catch:{ all -> 0x00f0 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r7)     // Catch:{ all -> 0x00f0 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00f0 }
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x00f0 }
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r2[r1] = r6     // Catch:{ all -> 0x00f0 }
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r2)     // Catch:{ all -> 0x00f0 }
            java.lang.Object r0 = r0.newInstance(r4)     // Catch:{ all -> 0x00f0 }
            r11.DisabledIndoorGeolocationException$67989b9f = r0     // Catch:{ all -> 0x011a }
        L_0x00ba:
            r11.getCode()     // Catch:{ all -> 0x011a }
            java.lang.Object r0 = r11.DisabledIndoorGeolocationException$67989b9f     // Catch:{ all -> 0x011a }
            float r2 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x00e7 }
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            int r2 = r2 + 32
            long r3 = android.widget.ExpandableListView.getPackedPositionForGroup(r1)     // Catch:{ all -> 0x00e7 }
            int r1 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x00e7 }
            int r3 = r3 >> 16
            int r3 = r3 + 29440
            char r3 = (char) r3     // Catch:{ all -> 0x00e7 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r2, r1, r3)     // Catch:{ all -> 0x00e7 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x00e7 }
            java.lang.String r2 = "getCurrentUserSessionID"
            java.lang.reflect.Method r1 = r1.getMethod(r2, r5)     // Catch:{ all -> 0x00e7 }
            r1.invoke(r0, r5)     // Catch:{ all -> 0x00e7 }
            monitor-exit(r11)
            return
        L_0x00e7:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ all -> 0x011a }
            if (r1 == 0) goto L_0x00ef
            throw r1     // Catch:{ all -> 0x011a }
        L_0x00ef:
            throw r0     // Catch:{ all -> 0x011a }
        L_0x00f0:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ all -> 0x011a }
            if (r1 == 0) goto L_0x00f8
            throw r1     // Catch:{ all -> 0x011a }
        L_0x00f8:
            throw r0     // Catch:{ all -> 0x011a }
        L_0x00f9:
            com.geocomply.client.IsUpdatingLocationException r0 = new com.geocomply.client.IsUpdatingLocationException     // Catch:{ all -> 0x011a }
            com.geocomply.client.Error r1 = com.geocomply.client.Error.IS_UPDATING_LOCATION     // Catch:{ all -> 0x011a }
            java.lang.String r2 = r1.getMessage()     // Catch:{ all -> 0x011a }
            r0.<init>(r1, r2)     // Catch:{ all -> 0x011a }
            throw r0     // Catch:{ all -> 0x011a }
        L_0x0105:
            com.geocomply.client.GeolocationInProgressException r0 = new com.geocomply.client.GeolocationInProgressException     // Catch:{ all -> 0x011a }
            com.geocomply.client.Error r1 = com.geocomply.client.Error.GEOLOCATION_IN_PROGRESS     // Catch:{ all -> 0x011a }
            java.lang.String r2 = r1.getMessage()     // Catch:{ all -> 0x011a }
            r0.<init>(r1, r2)     // Catch:{ all -> 0x011a }
            throw r0     // Catch:{ all -> 0x011a }
        L_0x0111:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ all -> 0x011a }
            if (r1 == 0) goto L_0x0119
            throw r1     // Catch:{ all -> 0x011a }
        L_0x0119:
            throw r0     // Catch:{ all -> 0x011a }
        L_0x011a:
            r0 = move-exception
            monitor-exit(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.GeoComplyClient.requestGeolocation():void");
    }

    public void setBluetoothListener(GeoComplyClientBluetoothListener geoComplyClientBluetoothListener) {
        this.DisabledBluetoothException = geoComplyClientBluetoothListener;
    }

    public void setCarbonUrl(String str, String str2) {
        Throwable cause;
        Class<String> cls = String.class;
        try {
            String str3 = (String) ((Class) getCode.CancelReason(62 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 11027 - KeyEvent.getDeadChar(0, 0), (char) (30573 - Process.getGidForName("")))).getMethod("init", new Class[]{cls}).invoke((Object) null, new Object[]{str});
            this.getCode = str3;
            this.fromCode = str2;
            Object obj = this.DisabledIndoorGeolocationException$67989b9f;
            try {
                Object[] objArr = new Object[2];
                objArr[1] = str2;
                objArr[0] = str3;
                ((Class) getCode.CancelReason(ExpandableListView.getPackedPositionGroup(0) + 33, ViewConfiguration.getTouchSlop() >> 8, (char) (Color.argb(0, 0, 0, 0) + 29440))).getMethod("values", new Class[]{cls, cls}).invoke(obj, objArr);
                this.init.BuildConfig(this.getCode);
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

    public synchronized void setDeviceConfigEventListener(GeoComplyClientDeviceConfigListener geoComplyClientDeviceConfigListener) {
        this.Error = geoComplyClientDeviceConfigListener;
    }

    public synchronized void setEventListener(GeoComplyClientListener geoComplyClientListener) {
        this.clear = geoComplyClientListener;
    }

    public synchronized void setGeolocationReason(String str) {
        this.ClientDeviceConfigListenerNotFoundException = str;
    }

    public synchronized void setLicense(String str) throws InvalidLicenseFormatException, GeolocationInProgressException, IsUpdatingLocationException {
        try {
            ((Class) getCode.CancelReason(33 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (29440 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))))).getMethod("valueOf", new Class[]{String.class}).invoke(this.DisabledIndoorGeolocationException$67989b9f, new Object[]{str});
            ((Class) getCode.CancelReason((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 32, Color.green(0), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 29439))).getMethod("getEventListener", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null);
            this.init.valueOf(str);
            this.keySet = str;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    @Deprecated
    public synchronized void setLogEventListener(GeoComplyClientLogListener geoComplyClientLogListener) {
        this.EncryptRequestException = geoComplyClientLogListener;
    }

    public synchronized void setReasonCode(ReasonCode reasonCode) {
        this.put = reasonCode;
    }

    public synchronized void setStopUpdatingListener(GeoComplyClientStopUpdatingListener geoComplyClientStopUpdatingListener) {
        this.DependenciesNotFoundException = geoComplyClientStopUpdatingListener;
    }

    public synchronized void setUserId(String str) {
        this.getMessage = str;
        this.init.CancelReason(str);
    }

    public synchronized void setUserPhoneNumber(String str) {
        this.CustomFields = str;
    }

    public void setUserSessionID(String str) {
        this.get = str;
        try {
            ((Class) getCode.CancelReason(((byte) KeyEvent.getModifierMetaStateMask()) + ISO7816.INS_MSE, TextUtils.indexOf("", "", 0), (char) (29440 - (Process.myPid() >> 22)))).getMethod("getMessage", new Class[]{String.class}).invoke(this.DisabledIndoorGeolocationException$67989b9f, new Object[]{str});
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public boolean showAppUsageSettings() {
        try {
            return ((Boolean) ((Class) getCode.CancelReason(33 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), TextUtils.getCapsMode("", 0, 0), (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 29440))).getMethod("setLicense", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null)).booleanValue();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public void startMyIpService(GeoComplyClientIpChangeListener geoComplyClientIpChangeListener) {
        this.init.values(geoComplyClientIpChangeListener);
    }

    public synchronized void startUpdating() throws DependenciesNotFoundException, NetworkConnectionException, InvalidLicenseFormatException, ClientDeviceConfigListenerNotFoundException, PermissionNotGrantedException, IsUpdatingLocationException, GeolocationInProgressException {
        try {
            if (((Boolean) ((Class) getCode.CancelReason((ViewConfiguration.getWindowTouchSlop() >> 8) + 33, Color.green(0), (char) (29440 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))))).getMethod("hasAppUsagePermission", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null)).booleanValue()) {
                Error error = Error.GEOLOCATION_IN_PROGRESS;
                throw new GeolocationInProgressException(error, error.getMessage());
            } else if (!isUpdating()) {
                if (((Class) getCode.CancelReason(View.MeasureSpec.makeMeasureSpec(0, 0) + 45, (ViewConfiguration.getScrollBarSize() >> 8) + 1484, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16))).isInstance(this.DisabledIndoorGeolocationException$67989b9f)) {
                    this.DisabledIndoorGeolocationException$67989b9f = ((Class) getCode.CancelReason(Drawable.resolveOpacity(0, 0) + 31, TextUtils.indexOf("", "", 0, 0) + 889, (char) ExpandableListView.getPackedPositionType(0))).getDeclaredConstructor(new Class[]{Context.class}).newInstance(new Object[]{this.BuildConfig});
                }
                getCode();
                ((Class) getCode.CancelReason(33 - KeyEvent.normalizeMetaState(0), Color.blue(0), (char) (29440 - (ViewConfiguration.getTapTimeout() >> 16)))).getMethod("setDeviceConfigEventListener", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null);
            } else {
                Error error2 = Error.IS_UPDATING_LOCATION;
                throw new IsUpdatingLocationException(error2, error2.getMessage());
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public void stopMyIpService() {
        this.init.BuildConfig();
    }

    public synchronized void stopUpdating() {
        try {
            ((Class) getCode.CancelReason(33 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), ViewConfiguration.getFadingEdgeLength() >> 16, (char) (TextUtils.getCapsMode("", 0, 0) + 29440))).getMethod("showAppUsageSettings", (Class[]) null).invoke(this.DisabledIndoorGeolocationException$67989b9f, (Object[]) null);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x007e, code lost:
        if (((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 30, android.graphics.Color.blue(0) + 889, (char) (android.view.ViewConfiguration.getEdgeSlop() >> 16))).isInstance(r7.DisabledIndoorGeolocationException$67989b9f) != false) goto L_0x0080;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void requestGeolocation(int r8) throws com.geocomply.client.DependenciesNotFoundException, com.geocomply.client.NetworkConnectionException, com.geocomply.client.InvalidLicenseFormatException, com.geocomply.client.ClientDeviceConfigListenerNotFoundException, com.geocomply.client.PermissionNotGrantedException, com.geocomply.client.IsUpdatingLocationException, com.geocomply.client.GeolocationInProgressException {
        /*
            r7 = this;
            monitor-enter(r7)
            java.lang.Object r0 = r7.DisabledIndoorGeolocationException$67989b9f     // Catch:{ all -> 0x011d }
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0114 }
            byte r1 = (byte) r1     // Catch:{ all -> 0x0114 }
            int r1 = r1 + 34
            java.lang.String r2 = ""
            int r2 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x0114 }
            r3 = 1
            int r2 = r2 + r3
            r4 = 0
            int r5 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x0114 }
            int r5 = 29440 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x0114 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r5)     // Catch:{ all -> 0x0114 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0114 }
            java.lang.String r2 = "hasAppUsagePermission"
            r5 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r2, r5)     // Catch:{ all -> 0x0114 }
            java.lang.Object r0 = r1.invoke(r0, r5)     // Catch:{ all -> 0x0114 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0114 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0114 }
            if (r0 != 0) goto L_0x0108
            boolean r0 = r7.isUpdating()     // Catch:{ all -> 0x011d }
            if (r0 != 0) goto L_0x00fc
            java.lang.Object r0 = r7.DisabledIndoorGeolocationException$67989b9f     // Catch:{ all -> 0x011d }
            float r1 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ all -> 0x011d }
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r1 = r1 + 35
            int r5 = android.graphics.Color.argb(r4, r4, r4, r4)     // Catch:{ all -> 0x011d }
            int r5 = r5 + 1043
            int r6 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x011d }
            int r6 = r6 >> 16
            char r6 = (char) r6     // Catch:{ all -> 0x011d }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r5, r6)     // Catch:{ all -> 0x011d }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x011d }
            boolean r0 = r1.isInstance(r0)     // Catch:{ all -> 0x011d }
            if (r0 != 0) goto L_0x0080
            java.lang.Object r0 = r7.DisabledIndoorGeolocationException$67989b9f     // Catch:{ all -> 0x011d }
            float r1 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x011d }
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r1 = r1 + 30
            int r5 = android.graphics.Color.blue(r4)     // Catch:{ all -> 0x011d }
            int r5 = r5 + 889
            int r6 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x011d }
            int r6 = r6 >> 16
            char r6 = (char) r6     // Catch:{ all -> 0x011d }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r5, r6)     // Catch:{ all -> 0x011d }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x011d }
            boolean r0 = r1.isInstance(r0)     // Catch:{ all -> 0x011d }
            if (r0 == 0) goto L_0x00b3
        L_0x0080:
            android.content.Context r0 = r7.BuildConfig     // Catch:{ all -> 0x011d }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ all -> 0x00f3 }
            r1[r4] = r0     // Catch:{ all -> 0x00f3 }
            r0 = 16777261(0x100002d, float:2.3510013E-38)
            int r5 = android.graphics.Color.rgb(r4, r4, r4)     // Catch:{ all -> 0x00f3 }
            int r5 = r5 + r0
            float r0 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x00f3 }
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            int r0 = 1485 - r0
            int r2 = android.os.Process.myTid()     // Catch:{ all -> 0x00f3 }
            int r2 = r2 >> 22
            char r2 = (char) r2     // Catch:{ all -> 0x00f3 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r5, r0, r2)     // Catch:{ all -> 0x00f3 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00f3 }
            java.lang.Class[] r2 = new java.lang.Class[r3]     // Catch:{ all -> 0x00f3 }
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            r2[r4] = r5     // Catch:{ all -> 0x00f3 }
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r2)     // Catch:{ all -> 0x00f3 }
            java.lang.Object r0 = r0.newInstance(r1)     // Catch:{ all -> 0x00f3 }
            r7.DisabledIndoorGeolocationException$67989b9f = r0     // Catch:{ all -> 0x011d }
        L_0x00b3:
            r7.getCode()     // Catch:{ all -> 0x011d }
            java.lang.Object r0 = r7.DisabledIndoorGeolocationException$67989b9f     // Catch:{ all -> 0x011d }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ all -> 0x00ea }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x00ea }
            r1[r4] = r8     // Catch:{ all -> 0x00ea }
            int r8 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x00ea }
            int r8 = r8 >> 16
            int r8 = 33 - r8
            int r2 = android.graphics.Color.red(r4)     // Catch:{ all -> 0x00ea }
            int r5 = android.view.View.resolveSizeAndState(r4, r4, r4)     // Catch:{ all -> 0x00ea }
            int r5 = r5 + 29440
            char r5 = (char) r5     // Catch:{ all -> 0x00ea }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r2, r5)     // Catch:{ all -> 0x00ea }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x00ea }
            java.lang.String r2 = "getCode"
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x00ea }
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00ea }
            r3[r4] = r5     // Catch:{ all -> 0x00ea }
            java.lang.reflect.Method r8 = r8.getMethod(r2, r3)     // Catch:{ all -> 0x00ea }
            r8.invoke(r0, r1)     // Catch:{ all -> 0x00ea }
            monitor-exit(r7)
            return
        L_0x00ea:
            r8 = move-exception
            java.lang.Throwable r0 = r8.getCause()     // Catch:{ all -> 0x011d }
            if (r0 == 0) goto L_0x00f2
            throw r0     // Catch:{ all -> 0x011d }
        L_0x00f2:
            throw r8     // Catch:{ all -> 0x011d }
        L_0x00f3:
            r8 = move-exception
            java.lang.Throwable r0 = r8.getCause()     // Catch:{ all -> 0x011d }
            if (r0 == 0) goto L_0x00fb
            throw r0     // Catch:{ all -> 0x011d }
        L_0x00fb:
            throw r8     // Catch:{ all -> 0x011d }
        L_0x00fc:
            com.geocomply.client.IsUpdatingLocationException r8 = new com.geocomply.client.IsUpdatingLocationException     // Catch:{ all -> 0x011d }
            com.geocomply.client.Error r0 = com.geocomply.client.Error.IS_UPDATING_LOCATION     // Catch:{ all -> 0x011d }
            java.lang.String r1 = r0.getMessage()     // Catch:{ all -> 0x011d }
            r8.<init>(r0, r1)     // Catch:{ all -> 0x011d }
            throw r8     // Catch:{ all -> 0x011d }
        L_0x0108:
            com.geocomply.client.GeolocationInProgressException r8 = new com.geocomply.client.GeolocationInProgressException     // Catch:{ all -> 0x011d }
            com.geocomply.client.Error r0 = com.geocomply.client.Error.GEOLOCATION_IN_PROGRESS     // Catch:{ all -> 0x011d }
            java.lang.String r1 = r0.getMessage()     // Catch:{ all -> 0x011d }
            r8.<init>(r0, r1)     // Catch:{ all -> 0x011d }
            throw r8     // Catch:{ all -> 0x011d }
        L_0x0114:
            r8 = move-exception
            java.lang.Throwable r0 = r8.getCause()     // Catch:{ all -> 0x011d }
            if (r0 == 0) goto L_0x011c
            throw r0     // Catch:{ all -> 0x011d }
        L_0x011c:
            throw r8     // Catch:{ all -> 0x011d }
        L_0x011d:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.GeoComplyClient.requestGeolocation(int):void");
    }
}
