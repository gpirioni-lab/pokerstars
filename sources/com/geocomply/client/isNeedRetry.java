package com.geocomply.client;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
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
import com.geocomply.internal.getCode;
import com.geocomply.internal.isMyIpServiceRunning;
import com.geocomply.internal.requestGeolocation$30228$CancelReason;
import com.geocomply.internal.setStopUpdatingListener$4456$values;
import com.plaid.internal.f;
import java.beans.PropertyChangeListener;
import java.util.List;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public final class isNeedRetry implements requestGeolocation$30228$CancelReason, setStopUpdatingListener$4456$values {
    private static boolean CancelReason = false;
    private static int getGeolocationReason = 1;
    private static int setGeolocationReason;
    private static int setReasonCode;
    private Handler BuildConfig;
    private isMyIpServiceRunning ClientDeviceConfigListenerNotFoundException$a50ba37;
    private PropertyChangeListener CustomFields$1041e2fe;
    private String DependenciesNotFoundException = "";
    private String DisabledBluetoothException = "";
    private String DisabledIndoorGeolocationException = "";
    private String EncryptRequestException = "";
    private String Error = "";
    private int GeoComplyClient;
    private setData clear = new setData();
    private Object fromCode$33750d97;
    private boolean get = false;
    protected int getCode = 0;
    private String getCustomFields = "";
    private Runnable getEventListener = new Runnable() {
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.Object[]} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
                r11 = this;
                java.lang.String r0 = ""
                int r1 = android.view.KeyEvent.keyCodeFromString(r0)     // Catch:{ all -> 0x00d3 }
                int r1 = 49 - r1
                r2 = 0
                int r3 = android.text.TextUtils.indexOf(r0, r0, r2)     // Catch:{ all -> 0x00d3 }
                int r3 = r3 + 11089
                int r0 = android.text.TextUtils.getTrimmedLength(r0)     // Catch:{ all -> 0x00d3 }
                char r0 = (char) r0     // Catch:{ all -> 0x00d3 }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r1, r3, r0)     // Catch:{ all -> 0x00d3 }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00d3 }
                java.lang.String r1 = "CancelReason"
                r3 = 0
                java.lang.reflect.Method r0 = r0.getMethod(r1, r3)     // Catch:{ all -> 0x00d3 }
                java.lang.Object r0 = r0.invoke(r3, r3)     // Catch:{ all -> 0x00d3 }
                r1 = 1
                java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x00ca }
                r4[r2] = r0     // Catch:{ all -> 0x00ca }
                int r0 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x00ca }
                int r0 = r0 >> 8
                int r0 = 62 - r0
                int r5 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00ca }
                int r5 = r5 >> 16
                int r5 = 11027 - r5
                int r6 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ all -> 0x00ca }
                int r6 = 30574 - r6
                char r6 = (char) r6     // Catch:{ all -> 0x00ca }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r5, r6)     // Catch:{ all -> 0x00ca }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00ca }
                java.lang.String r5 = "getCode"
                java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch:{ all -> 0x00ca }
                java.lang.Class<android.content.Context> r7 = android.content.Context.class
                r6[r2] = r7     // Catch:{ all -> 0x00ca }
                java.lang.reflect.Method r0 = r0.getMethod(r5, r6)     // Catch:{ all -> 0x00ca }
                java.lang.Object r0 = r0.invoke(r3, r4)     // Catch:{ all -> 0x00ca }
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x00ca }
                boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x00ca }
                if (r0 == 0) goto L_0x00c4
                java.lang.String r0 = "Start next ping, previous config, host:{0}, interval:{1}, timeout:{2}"
                r4 = 3
                java.lang.Object[] r4 = new java.lang.Object[r4]
                com.geocomply.client.isNeedRetry r5 = com.geocomply.client.isNeedRetry.this
                java.lang.String r6 = r5.values
                r4[r2] = r6
                int r5 = r5.getCode
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r4[r1] = r5
                com.geocomply.client.isNeedRetry r5 = com.geocomply.client.isNeedRetry.this
                float r5 = r5.valueOf
                java.lang.Float r5 = java.lang.Float.valueOf(r5)
                r6 = 2
                r4[r6] = r5
                java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x00bb }
                r5[r1] = r4     // Catch:{ all -> 0x00bb }
                r5[r2] = r0     // Catch:{ all -> 0x00bb }
                long r7 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x00bb }
                r9 = 0
                int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                int r0 = r0 + 42
                int r4 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x00bb }
                int r4 = r4 >> 16
                int r4 = r4 + 10252
                int r7 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x00bb }
                int r7 = r7 >> 16
                char r7 = (char) r7     // Catch:{ all -> 0x00bb }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r7)     // Catch:{ all -> 0x00bb }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00bb }
                java.lang.String r4 = "valueOf"
                java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch:{ all -> 0x00bb }
                java.lang.Class<java.lang.String> r7 = java.lang.String.class
                r6[r2] = r7     // Catch:{ all -> 0x00bb }
                java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
                r6[r1] = r2     // Catch:{ all -> 0x00bb }
                java.lang.reflect.Method r0 = r0.getMethod(r4, r6)     // Catch:{ all -> 0x00bb }
                r0.invoke(r3, r5)     // Catch:{ all -> 0x00bb }
                com.geocomply.client.isNeedRetry r0 = com.geocomply.client.isNeedRetry.this
                com.geocomply.client.isNeedRetry.getCode((com.geocomply.client.isNeedRetry) r0)
                return
            L_0x00bb:
                r0 = move-exception
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x00c3
                throw r1
            L_0x00c3:
                throw r0
            L_0x00c4:
                com.geocomply.client.isNeedRetry r0 = com.geocomply.client.isNeedRetry.this
                r0.CancelReason((boolean) r2)
                return
            L_0x00ca:
                r0 = move-exception
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x00d2
                throw r1
            L_0x00d2:
                throw r0
            L_0x00d3:
                r0 = move-exception
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x00db
                throw r1
            L_0x00db:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.AnonymousClass3.run():void");
        }
    };
    private int getInstance = 5;
    private String getMessage = "";
    private boolean getReasonCode = false;
    private getCode getUserId;
    private int getUserPhoneNumber = 5;
    private String init = "";
    private String isNeedRetry = "";
    private String keySet = "";
    private Object put$41db9efe;
    private String remove = "";
    private String setData = "";
    private boolean setUserId = false;
    private long setUserPhoneNumber;
    private Object toString$1db9d19d;
    protected float valueOf = 0.0f;
    protected String values = "";

    static {
        getCode();
        int i10 = setReasonCode + 67;
        getGeolocationReason = i10 % 128;
        int i11 = i10 % 2;
    }

    public isNeedRetry() {
        try {
            this.toString$1db9d19d = ((Class) getCode.CancelReason((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 34, 1008 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (Process.getGidForName("") + 1))).getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
            this.init = "";
            CancelReason = false;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v22, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x005f, code lost:
        if (((java.lang.Boolean) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.view.KeyEvent.keyCodeFromString("") + 35, 1008 - (android.graphics.PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (android.graphics.PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (android.view.ViewConfiguration.getMinimumFlingVelocity() >> 16))).getMethod("getCustomFields", (java.lang.Class[]) null).invoke(r13.toString$1db9d19d, (java.lang.Object[]) null)).booleanValue() == false) goto L_0x01f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0067, code lost:
        if (get() == false) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0069, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006b, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006c, code lost:
        if (r2 == false) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0070, code lost:
        r2 = setReasonCode + 15;
        getGeolocationReason = r2 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0079, code lost:
        if ((r2 % 2) != 0) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007b, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007d, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0082, code lost:
        if (r2 == true) goto L_0x01b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(43 - ((android.os.Process.getThreadPriority(0) + 20) >> 6), 10252 - (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (android.view.KeyEvent.getMaxKeyCode() >> 16))).getMethod("getCode", new java.lang.Class[]{r0}).invoke((java.lang.Object) null, new java.lang.Object[]{"Load cached config"});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00b2, code lost:
        r2 = clear$7c91a883();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00b6, code lost:
        if (r2 == null) goto L_0x0163;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00b8, code lost:
        r13.put$41db9efe = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 43, android.text.TextUtils.getOffsetBefore("", 0) + 10252, (char) (android.view.ViewConfiguration.getPressedStateDuration() >> 16))).getMethod("BuildConfig", new java.lang.Class[]{java.lang.Boolean.TYPE}).invoke((java.lang.Object) null, new java.lang.Object[]{java.lang.Boolean.valueOf(((java.lang.Boolean) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(41 - ((byte) android.view.KeyEvent.getModifierMetaStateMask()), android.text.TextUtils.getTrimmedLength("") + 684, (char) (android.view.ViewConfiguration.getJumpTapTimeout() >> 16))).getMethod("getBoolean", (java.lang.Class[]) null).invoke(r2, (java.lang.Object[]) null)).booleanValue())});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.graphics.ImageFormat.getBitsPerPixel(0) + 44, 10253 - (android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (char) (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16))).getMethod("getCode", new java.lang.Class[]{r0}).invoke((java.lang.Object) null, new java.lang.Object[]{"Cached config exist, start a new detection"});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0144, code lost:
        keySet();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0147, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0148, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x014f, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0150, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0151, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0152, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0156, code lost:
        if (r1 != null) goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0158, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0159, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x015a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x015b, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x015f, code lost:
        if (r1 != null) goto L_0x0161;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0161, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0162, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0163, code lost:
        r2 = r13.getInstance - 1;
        r13.getInstance = r2;
        r9 = new java.lang.Object[]{java.lang.Integer.valueOf(5 - r2)};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        r2 = new java.lang.Object[2];
        r2[1] = r9;
        r2[0] = "Cached config does not exist, going to get config, attempts_number=[{0}]";
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.graphics.Color.green(0) + 43, 10252 - android.view.View.getDefaultSize(0, 0), (char) (-1 - android.os.Process.getGidForName("")))).getMethod("valueOf", new java.lang.Class[]{r0, java.lang.Object[].class}).invoke((java.lang.Object) null, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01a3, code lost:
        init();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x01a6, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x01a7, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01a8, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01ac, code lost:
        if (r1 != null) goto L_0x01ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01ae, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01af, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01b0, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01b1, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01b5, code lost:
        if (r1 != null) goto L_0x01b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01b7, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01b8, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        if ((put() ? '`' : 13) != '`') goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(43 - android.view.View.MeasureSpec.getMode(0), 10252 - android.view.View.MeasureSpec.getMode(0), (char) (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).getMethod("getCode", new java.lang.Class[]{r0}).invoke((java.lang.Object) null, new java.lang.Object[]{"Load cached config"});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01e1, code lost:
        clear$7c91a883();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01e7, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01e8, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01ec, code lost:
        if (r1 != null) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01ee, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01ef, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01f0, code lost:
        getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01f3, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01f4, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01f5, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01f9, code lost:
        if (r1 != null) goto L_0x01fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01fb, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01fc, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002a, code lost:
        if (put() != false) goto L_0x002c;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void CancelReason() {
        /*
            r13 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = ""
            int r2 = setReasonCode
            int r2 = r2 + 41
            int r3 = r2 % 128
            getGeolocationReason = r3
            r3 = 2
            int r2 = r2 % r3
            r4 = 5
            if (r2 != 0) goto L_0x0024
            r2 = 4
            r13.getInstance = r2
            boolean r2 = r13.put()
            r5 = 96
            if (r2 == 0) goto L_0x001f
            r2 = 96
            goto L_0x0021
        L_0x001f:
            r2 = 13
        L_0x0021:
            if (r2 == r5) goto L_0x002c
            goto L_0x0030
        L_0x0024:
            r13.getInstance = r4
            boolean r2 = r13.put()
            if (r2 == 0) goto L_0x0030
        L_0x002c:
            r13.getInstance()
            return
        L_0x0030:
            java.lang.Object r2 = r13.toString$1db9d19d
            int r5 = android.view.KeyEvent.keyCodeFromString(r1)     // Catch:{ all -> 0x01f4 }
            int r5 = r5 + 35
            r6 = 0
            float r7 = android.graphics.PointF.length(r6, r6)     // Catch:{ all -> 0x01f4 }
            int r7 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            int r7 = 1008 - r7
            int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x01f4 }
            int r8 = r8 >> 16
            char r8 = (char) r8     // Catch:{ all -> 0x01f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r8)     // Catch:{ all -> 0x01f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x01f4 }
            java.lang.String r7 = "getCustomFields"
            r8 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r7, r8)     // Catch:{ all -> 0x01f4 }
            java.lang.Object r2 = r5.invoke(r2, r8)     // Catch:{ all -> 0x01f4 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x01f4 }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x01f4 }
            if (r2 == 0) goto L_0x01f0
            boolean r2 = r13.get()
            r5 = 1
            r7 = 0
            if (r2 == 0) goto L_0x006b
            r2 = 0
            goto L_0x006c
        L_0x006b:
            r2 = 1
        L_0x006c:
            if (r2 == 0) goto L_0x0070
            goto L_0x01f0
        L_0x0070:
            int r2 = setReasonCode
            int r2 = r2 + 15
            int r9 = r2 % 128
            getGeolocationReason = r9
            int r2 = r2 % r3
            if (r2 != 0) goto L_0x007d
            r2 = 1
            goto L_0x007e
        L_0x007d:
            r2 = 0
        L_0x007e:
            java.lang.String r9 = "Load cached config"
            java.lang.String r10 = "getCode"
            if (r2 == r5) goto L_0x01b9
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ all -> 0x01b0 }
            r2[r7] = r9     // Catch:{ all -> 0x01b0 }
            int r6 = android.os.Process.getThreadPriority(r7)     // Catch:{ all -> 0x01b0 }
            int r6 = r6 + 20
            int r6 = r6 >> 6
            int r6 = 43 - r6
            int r9 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x01b0 }
            int r9 = r9 >> 16
            int r9 = 10252 - r9
            int r11 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x01b0 }
            int r11 = r11 >> 16
            char r11 = (char) r11     // Catch:{ all -> 0x01b0 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r11)     // Catch:{ all -> 0x01b0 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x01b0 }
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch:{ all -> 0x01b0 }
            r9[r7] = r0     // Catch:{ all -> 0x01b0 }
            java.lang.reflect.Method r6 = r6.getMethod(r10, r9)     // Catch:{ all -> 0x01b0 }
            r6.invoke(r8, r2)     // Catch:{ all -> 0x01b0 }
            java.lang.Object r2 = clear$7c91a883()
            if (r2 == 0) goto L_0x0163
            r13.put$41db9efe = r2
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x015a }
            byte r3 = (byte) r3     // Catch:{ all -> 0x015a }
            int r3 = 41 - r3
            int r4 = android.text.TextUtils.getTrimmedLength(r1)     // Catch:{ all -> 0x015a }
            int r4 = r4 + 684
            int r6 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x015a }
            int r6 = r6 >> 16
            char r6 = (char) r6     // Catch:{ all -> 0x015a }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r6)     // Catch:{ all -> 0x015a }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x015a }
            java.lang.String r4 = "getBoolean"
            java.lang.reflect.Method r3 = r3.getMethod(r4, r8)     // Catch:{ all -> 0x015a }
            java.lang.Object r2 = r3.invoke(r2, r8)     // Catch:{ all -> 0x015a }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x015a }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x015a }
            java.lang.Object[] r3 = new java.lang.Object[r5]     // Catch:{ all -> 0x0151 }
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch:{ all -> 0x0151 }
            r3[r7] = r2     // Catch:{ all -> 0x0151 }
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0151 }
            int r2 = r2 >> 24
            int r2 = r2 + 43
            int r1 = android.text.TextUtils.getOffsetBefore(r1, r7)     // Catch:{ all -> 0x0151 }
            int r1 = r1 + 10252
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0151 }
            int r4 = r4 >> 16
            char r4 = (char) r4     // Catch:{ all -> 0x0151 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r2, r1, r4)     // Catch:{ all -> 0x0151 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0151 }
            java.lang.String r2 = "BuildConfig"
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch:{ all -> 0x0151 }
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0151 }
            r4[r7] = r6     // Catch:{ all -> 0x0151 }
            java.lang.reflect.Method r1 = r1.getMethod(r2, r4)     // Catch:{ all -> 0x0151 }
            r1.invoke(r8, r3)     // Catch:{ all -> 0x0151 }
            java.lang.String r1 = "Cached config exist, start a new detection"
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ all -> 0x0148 }
            r2[r7] = r1     // Catch:{ all -> 0x0148 }
            int r1 = android.graphics.ImageFormat.getBitsPerPixel(r7)     // Catch:{ all -> 0x0148 }
            int r1 = r1 + 44
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0148 }
            r11 = 0
            int r6 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            int r3 = 10253 - r6
            int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0148 }
            int r4 = r4 >> 16
            char r4 = (char) r4     // Catch:{ all -> 0x0148 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r4)     // Catch:{ all -> 0x0148 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0148 }
            java.lang.Class[] r3 = new java.lang.Class[r5]     // Catch:{ all -> 0x0148 }
            r3[r7] = r0     // Catch:{ all -> 0x0148 }
            java.lang.reflect.Method r0 = r1.getMethod(r10, r3)     // Catch:{ all -> 0x0148 }
            r0.invoke(r8, r2)     // Catch:{ all -> 0x0148 }
            r13.keySet()
            return
        L_0x0148:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0150
            throw r1
        L_0x0150:
            throw r0
        L_0x0151:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0159
            throw r1
        L_0x0159:
            throw r0
        L_0x015a:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0162
            throw r1
        L_0x0162:
            throw r0
        L_0x0163:
            int r2 = r13.getInstance
            int r2 = r2 - r5
            r13.getInstance = r2
            java.lang.String r6 = "Cached config does not exist, going to get config, attempts_number=[{0}]"
            java.lang.Object[] r9 = new java.lang.Object[r5]
            int r4 = r4 - r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r9[r7] = r2
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ all -> 0x01a7 }
            r2[r5] = r9     // Catch:{ all -> 0x01a7 }
            r2[r7] = r6     // Catch:{ all -> 0x01a7 }
            int r4 = android.graphics.Color.green(r7)     // Catch:{ all -> 0x01a7 }
            int r4 = r4 + 43
            int r6 = android.view.View.getDefaultSize(r7, r7)     // Catch:{ all -> 0x01a7 }
            int r6 = 10252 - r6
            int r1 = android.os.Process.getGidForName(r1)     // Catch:{ all -> 0x01a7 }
            int r1 = -1 - r1
            char r1 = (char) r1     // Catch:{ all -> 0x01a7 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r4, r6, r1)     // Catch:{ all -> 0x01a7 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x01a7 }
            java.lang.String r4 = "valueOf"
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x01a7 }
            r3[r7] = r0     // Catch:{ all -> 0x01a7 }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r3[r5] = r0     // Catch:{ all -> 0x01a7 }
            java.lang.reflect.Method r0 = r1.getMethod(r4, r3)     // Catch:{ all -> 0x01a7 }
            r0.invoke(r8, r2)     // Catch:{ all -> 0x01a7 }
            r13.init()
            return
        L_0x01a7:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01af
            throw r1
        L_0x01af:
            throw r0
        L_0x01b0:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01b8
            throw r1
        L_0x01b8:
            throw r0
        L_0x01b9:
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch:{ all -> 0x01e7 }
            r1[r7] = r9     // Catch:{ all -> 0x01e7 }
            int r2 = android.view.View.MeasureSpec.getMode(r7)     // Catch:{ all -> 0x01e7 }
            int r2 = 43 - r2
            int r3 = android.view.View.MeasureSpec.getMode(r7)     // Catch:{ all -> 0x01e7 }
            int r3 = 10252 - r3
            float r4 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x01e7 }
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            char r4 = (char) r4     // Catch:{ all -> 0x01e7 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ all -> 0x01e7 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x01e7 }
            java.lang.Class[] r3 = new java.lang.Class[r5]     // Catch:{ all -> 0x01e7 }
            r3[r7] = r0     // Catch:{ all -> 0x01e7 }
            java.lang.reflect.Method r0 = r2.getMethod(r10, r3)     // Catch:{ all -> 0x01e7 }
            r0.invoke(r8, r1)     // Catch:{ all -> 0x01e7 }
            clear$7c91a883()
            throw r8     // Catch:{ all -> 0x01e5 }
        L_0x01e5:
            r0 = move-exception
            throw r0
        L_0x01e7:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01ef
            throw r1
        L_0x01ef:
            throw r0
        L_0x01f0:
            r13.getMessage()
            return
        L_0x01f4:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01fc
            throw r1
        L_0x01fc:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.CancelReason():void");
    }

    private synchronized String ClientDeviceConfigListenerNotFoundException() {
        String str;
        int i10 = setReasonCode;
        int i11 = i10 + 91;
        getGeolocationReason = i11 % 128;
        if (!(i11 % 2 != 0)) {
            str = this.DisabledIndoorGeolocationException;
            int i12 = 21 / 0;
        } else {
            str = this.DisabledIndoorGeolocationException;
        }
        int i13 = i10 + 95;
        getGeolocationReason = i13 % 128;
        int i14 = i13 % 2;
        return str;
    }

    private synchronized String CustomFields() {
        int i10 = getGeolocationReason;
        int i11 = i10 + 15;
        setReasonCode = i11 % 128;
        int i12 = i11 % 2;
        String str = this.EncryptRequestException;
        int i13 = i10 + 57;
        setReasonCode = i13 % 128;
        if (i13 % 2 == 0) {
            return str;
        }
        int i14 = 5 / 0;
        return str;
    }

    private synchronized String DependenciesNotFoundException() {
        int i10 = setReasonCode + 57;
        getGeolocationReason = i10 % 128;
        if ((i10 % 2 == 0 ? '*' : '=') == '=') {
            if (!TextUtils.isEmpty(this.remove)) {
                return this.remove;
            }
            int i11 = setReasonCode + 59;
            getGeolocationReason = i11 % 128;
            int i12 = i11 % 2;
            return "";
        }
        TextUtils.isEmpty(this.remove);
        throw null;
    }

    private synchronized void DisabledBluetoothException() {
        int i10 = getGeolocationReason;
        int i11 = i10 + 109;
        setReasonCode = i11 % 128;
        int i12 = i11 % 2;
        this.remove = "";
        int i13 = i10 + 101;
        setReasonCode = i13 % 128;
        if ((i13 % 2 != 0 ? 'a' : ',') != ',') {
            int i14 = 79 / 0;
        }
    }

    private void DisabledIndoorGeolocationException() {
        int i10 = setReasonCode + 49;
        getGeolocationReason = i10 % 128;
        int i11 = i10 % 2;
        IpError ipError = IpError.CONFIRM_SERVICE_STOPPED;
        CancelReason(ipError.getCode(), ipError.getMessage(), this.isNeedRetry);
        int i12 = getGeolocationReason + 61;
        setReasonCode = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
    }

    private void EncryptRequestException() {
        boolean z10;
        int i10 = getGeolocationReason + 23;
        setReasonCode = i10 % 128;
        if (i10 % 2 == 0) {
            if (this.get) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                getCustomFields();
                IpError ipError = IpError.CONFIG_NOT_DEFINED;
                CancelReason(ipError.getCode(), ipError.getMessage(), this.isNeedRetry);
                int i11 = setReasonCode + 123;
                getGeolocationReason = i11 % 128;
                int i12 = i11 % 2;
                return;
            }
            CancelReason(IpError.INVALID_CARBON_MYIP_HOST);
            return;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0253, code lost:
        if (r2 != null) goto L_0x0255;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0255, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0256, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0257, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0034, code lost:
        if (r3 != '[') goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.view.View.resolveSizeAndState(0, 0, 0) + 43, 10252 - (android.view.ViewConfiguration.getWindowTouchSlop() >> 8), (char) ((android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1))).getMethod("getCode", new java.lang.Class[]{r2}).invoke((java.lang.Object) null, new java.lang.Object[]{"isMyIpDetailsValid, config exist"});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0092, code lost:
        r1.getCode = ((java.lang.Integer) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(42 - android.graphics.Color.blue(0), android.text.TextUtils.indexOf("", '0', 0, 0) + 685, (char) (1 - (android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1))))).getMethod("WorkManager", (java.lang.Class[]) null).invoke(r1.put$41db9efe, (java.lang.Object[]) null)).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00bd, code lost:
        r1.valueOf = ((java.lang.Float) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(42 - android.view.View.getDefaultSize(0, 0), android.text.TextUtils.getTrimmedLength("") + 684, (char) android.view.View.MeasureSpec.makeMeasureSpec(0, 0))).getMethod("beginUniqueWork", (java.lang.Class[]) null).invoke(r1.put$41db9efe, (java.lang.Object[]) null)).floatValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00e8, code lost:
        r1.getMessage = (java.lang.String) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(42 - (android.view.ViewConfiguration.getWindowTouchSlop() >> 8), 684 - android.graphics.Color.argb(0, 0, 0, 0), (char) (android.view.ViewConfiguration.getTouchSlop() >> 8))).getMethod("cancelAllWorkByTag", (java.lang.Class[]) null).invoke(r1.put$41db9efe, (java.lang.Object[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00f0, code lost:
        if (android.text.TextUtils.isEmpty(r1.values) == false) goto L_0x0100;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00f2, code lost:
        r1.values = r1.getMessage;
        r3 = setReasonCode + 37;
        getGeolocationReason = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r3 = (int[]) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.graphics.drawable.Drawable.resolveOpacity(0, 0) + 42, android.graphics.Color.argb(0, 0, 0, 0) + 9598, (char) (44260 - android.view.View.combineMeasuredStates(0, 0)))).getMethod("valueOf", (java.lang.Class[]) null).invoke((java.lang.Object) null, (java.lang.Object[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0127, code lost:
        if (r3.length < 2) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0129, code lost:
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x012b, code lost:
        r13 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x012c, code lost:
        if (r13 == true) goto L_0x017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x012e, code lost:
        r13 = setReasonCode + 25;
        getGeolocationReason = r13 % 128;
        r13 = r13 % 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.view.ViewConfiguration.getEdgeSlop() >> 16) + 43, 10252 - (android.os.Process.myTid() >> 22), (char) android.view.View.getDefaultSize(0, 0))).getMethod("getCode", new java.lang.Class[]{r2}).invoke((java.lang.Object) null, new java.lang.Object[]{"isMyIpDetailsValid, load cached carbon config success"});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0166, code lost:
        if (r3[0] != 1) goto L_0x016a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0168, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x016a, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x016b, code lost:
        r1.getReasonCode = r0;
        r1.getUserPhoneNumber = r3[1];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0172, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0173, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0177, code lost:
        if (r2 != null) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0179, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x017a, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x017d, code lost:
        if (r1.getCode <= 0) goto L_0x0257;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x017f, code lost:
        r0 = getGeolocationReason + 3;
        setReasonCode = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x018f, code lost:
        if (android.text.TextUtils.isEmpty(r1.values) != false) goto L_0x0257;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0191, code lost:
        r0 = setReasonCode + 19;
        getGeolocationReason = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x019d, code lost:
        if ((r0 % 2) != 0) goto L_0x01e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        r3 = 61 / 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x01d9, code lost:
        if (((java.lang.Boolean) ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 62, (android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 11026, (char) (30574 - (android.view.ViewConfiguration.getWindowTouchSlop() >> 8)))).getMethod("remove", new java.lang.Class[]{r2}).invoke((java.lang.Object) null, new java.lang.Object[]{r1.values})).booleanValue() == false) goto L_0x0257;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01dc, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01de, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01df, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01e6, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01e7, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0024, code lost:
        if (r3 != true) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x021d, code lost:
        if (((java.lang.Boolean) ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 61, 11027 - android.graphics.Color.red(0), (char) (30575 - (android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))))).getMethod("remove", new java.lang.Class[]{r2}).invoke((java.lang.Object) null, new java.lang.Object[]{r1.values})).booleanValue() == false) goto L_0x0257;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0221, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0222, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0226, code lost:
        if (r2 != null) goto L_0x0228;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0228, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0229, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x022a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x022b, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x022f, code lost:
        if (r2 != null) goto L_0x0231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0231, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0232, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0233, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0234, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0238, code lost:
        if (r2 != null) goto L_0x023a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x023a, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x023b, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x023c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x023d, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0241, code lost:
        if (r2 != null) goto L_0x0243;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0243, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0244, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0245, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0246, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x024a, code lost:
        if (r2 != null) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x024c, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x024d, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x024e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x024f, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean Error() {
        /*
            r18 = this;
            r1 = r18
            java.lang.String r0 = "getCode"
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            int r3 = getGeolocationReason
            int r3 = r3 + 59
            int r4 = r3 % 128
            setReasonCode = r4
            r4 = 2
            int r3 = r3 % r4
            java.lang.String r5 = "valueOf"
            r6 = 48
            java.lang.String r7 = ""
            r8 = 0
            r10 = 0
            r11 = 1
            r12 = 0
            if (r3 == 0) goto L_0x0029
            java.lang.Object r3 = r1.put$41db9efe
            if (r3 == 0) goto L_0x0023
            r3 = 1
            goto L_0x0024
        L_0x0023:
            r3 = 0
        L_0x0024:
            if (r3 == r11) goto L_0x0036
        L_0x0026:
            r0 = 1
            goto L_0x0258
        L_0x0029:
            java.lang.Object r3 = r1.put$41db9efe
            r13 = 91
            if (r3 == 0) goto L_0x0032
            r3 = 97
            goto L_0x0034
        L_0x0032:
            r3 = 91
        L_0x0034:
            if (r3 == r13) goto L_0x0257
        L_0x0036:
            java.lang.String r3 = "isMyIpDetailsValid, config exist"
            java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x024e }
            r13[r12] = r3     // Catch:{ all -> 0x024e }
            int r3 = android.view.View.resolveSizeAndState(r12, r12, r12)     // Catch:{ all -> 0x024e }
            int r3 = r3 + 43
            int r14 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x024e }
            int r14 = r14 >> 8
            int r14 = 10252 - r14
            float r15 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x024e }
            r4 = 0
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            int r15 = r15 + -1
            char r15 = (char) r15     // Catch:{ all -> 0x024e }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r14, r15)     // Catch:{ all -> 0x024e }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x024e }
            java.lang.Class[] r14 = new java.lang.Class[r11]     // Catch:{ all -> 0x024e }
            r14[r12] = r2     // Catch:{ all -> 0x024e }
            java.lang.reflect.Method r3 = r3.getMethod(r0, r14)     // Catch:{ all -> 0x024e }
            r3.invoke(r10, r13)     // Catch:{ all -> 0x024e }
            java.lang.Object r3 = r1.put$41db9efe
            int r13 = android.graphics.Color.blue(r12)     // Catch:{ all -> 0x0245 }
            int r13 = 42 - r13
            int r14 = android.text.TextUtils.indexOf(r7, r6, r12, r12)     // Catch:{ all -> 0x0245 }
            int r14 = r14 + 685
            long r16 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0245 }
            int r15 = (r16 > r8 ? 1 : (r16 == r8 ? 0 : -1))
            int r15 = 1 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0245 }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)     // Catch:{ all -> 0x0245 }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x0245 }
            java.lang.String r14 = "WorkManager"
            java.lang.reflect.Method r13 = r13.getMethod(r14, r10)     // Catch:{ all -> 0x0245 }
            java.lang.Object r3 = r13.invoke(r3, r10)     // Catch:{ all -> 0x0245 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x0245 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x0245 }
            r1.getCode = r3
            java.lang.Object r3 = r1.put$41db9efe
            int r13 = android.view.View.getDefaultSize(r12, r12)     // Catch:{ all -> 0x023c }
            int r13 = 42 - r13
            int r14 = android.text.TextUtils.getTrimmedLength(r7)     // Catch:{ all -> 0x023c }
            int r14 = r14 + 684
            int r15 = android.view.View.MeasureSpec.makeMeasureSpec(r12, r12)     // Catch:{ all -> 0x023c }
            char r15 = (char) r15     // Catch:{ all -> 0x023c }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)     // Catch:{ all -> 0x023c }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x023c }
            java.lang.String r14 = "beginUniqueWork"
            java.lang.reflect.Method r13 = r13.getMethod(r14, r10)     // Catch:{ all -> 0x023c }
            java.lang.Object r3 = r13.invoke(r3, r10)     // Catch:{ all -> 0x023c }
            java.lang.Float r3 = (java.lang.Float) r3     // Catch:{ all -> 0x023c }
            float r3 = r3.floatValue()     // Catch:{ all -> 0x023c }
            r1.valueOf = r3
            java.lang.Object r3 = r1.put$41db9efe
            int r13 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0233 }
            int r13 = r13 >> 8
            int r13 = 42 - r13
            int r14 = android.graphics.Color.argb(r12, r12, r12, r12)     // Catch:{ all -> 0x0233 }
            int r14 = 684 - r14
            int r15 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0233 }
            int r15 = r15 >> 8
            char r15 = (char) r15     // Catch:{ all -> 0x0233 }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)     // Catch:{ all -> 0x0233 }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x0233 }
            java.lang.String r14 = "cancelAllWorkByTag"
            java.lang.reflect.Method r13 = r13.getMethod(r14, r10)     // Catch:{ all -> 0x0233 }
            java.lang.Object r3 = r13.invoke(r3, r10)     // Catch:{ all -> 0x0233 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0233 }
            r1.getMessage = r3
            java.lang.String r3 = r1.values
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L_0x0100
            java.lang.String r3 = r1.getMessage
            r1.values = r3
            int r3 = setReasonCode
            int r3 = r3 + 37
            int r13 = r3 % 128
            getGeolocationReason = r13
            r13 = 2
            int r3 = r3 % r13
        L_0x0100:
            int r3 = android.graphics.drawable.Drawable.resolveOpacity(r12, r12)     // Catch:{ all -> 0x022a }
            int r3 = r3 + 42
            int r13 = android.graphics.Color.argb(r12, r12, r12, r12)     // Catch:{ all -> 0x022a }
            int r13 = r13 + 9598
            r14 = 44260(0xace4, float:6.2021E-41)
            int r15 = android.view.View.combineMeasuredStates(r12, r12)     // Catch:{ all -> 0x022a }
            int r14 = r14 - r15
            char r14 = (char) r14     // Catch:{ all -> 0x022a }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r13, r14)     // Catch:{ all -> 0x022a }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x022a }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r10)     // Catch:{ all -> 0x022a }
            java.lang.Object r3 = r3.invoke(r10, r10)     // Catch:{ all -> 0x022a }
            int[] r3 = (int[]) r3     // Catch:{ all -> 0x022a }
            int r13 = r3.length
            r14 = 2
            if (r13 < r14) goto L_0x012b
            r13 = 0
            goto L_0x012c
        L_0x012b:
            r13 = 1
        L_0x012c:
            if (r13 == r11) goto L_0x017b
            int r13 = setReasonCode
            int r13 = r13 + 25
            int r14 = r13 % 128
            getGeolocationReason = r14
            r14 = 2
            int r13 = r13 % r14
            java.lang.String r13 = "isMyIpDetailsValid, load cached carbon config success"
            java.lang.Object[] r14 = new java.lang.Object[r11]     // Catch:{ all -> 0x0172 }
            r14[r12] = r13     // Catch:{ all -> 0x0172 }
            int r13 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0172 }
            int r13 = r13 >> 16
            int r13 = r13 + 43
            int r15 = android.os.Process.myTid()     // Catch:{ all -> 0x0172 }
            int r15 = r15 >> 22
            int r15 = 10252 - r15
            int r6 = android.view.View.getDefaultSize(r12, r12)     // Catch:{ all -> 0x0172 }
            char r6 = (char) r6     // Catch:{ all -> 0x0172 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r13, r15, r6)     // Catch:{ all -> 0x0172 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0172 }
            java.lang.Class[] r13 = new java.lang.Class[r11]     // Catch:{ all -> 0x0172 }
            r13[r12] = r2     // Catch:{ all -> 0x0172 }
            java.lang.reflect.Method r0 = r6.getMethod(r0, r13)     // Catch:{ all -> 0x0172 }
            r0.invoke(r10, r14)     // Catch:{ all -> 0x0172 }
            r0 = r3[r12]
            if (r0 != r11) goto L_0x016a
            r0 = 1
            goto L_0x016b
        L_0x016a:
            r0 = 0
        L_0x016b:
            r1.getReasonCode = r0
            r0 = r3[r11]
            r1.getUserPhoneNumber = r0
            goto L_0x017b
        L_0x0172:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x017a
            throw r2
        L_0x017a:
            throw r0
        L_0x017b:
            int r0 = r1.getCode
            if (r0 <= 0) goto L_0x0257
            int r0 = getGeolocationReason
            int r0 = r0 + 3
            int r3 = r0 % 128
            setReasonCode = r3
            r3 = 2
            int r0 = r0 % r3
            java.lang.String r0 = r1.values
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0257
            int r0 = setReasonCode
            int r0 = r0 + 19
            int r3 = r0 % 128
            getGeolocationReason = r3
            r3 = 2
            int r0 = r0 % r3
            java.lang.String r3 = "remove"
            if (r0 != 0) goto L_0x01e8
            java.lang.String r0 = r1.values
            java.lang.Object[] r6 = new java.lang.Object[r11]     // Catch:{ all -> 0x01df }
            r6[r12] = r0     // Catch:{ all -> 0x01df }
            float r0 = android.util.TypedValue.complexToFraction(r12, r4, r4)     // Catch:{ all -> 0x01df }
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            int r0 = r0 + 62
            long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x01df }
            int r4 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            int r4 = r4 + 11026
            int r13 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x01df }
            int r13 = r13 >> 8
            int r13 = 30574 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x01df }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r13)     // Catch:{ all -> 0x01df }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01df }
            java.lang.Class[] r4 = new java.lang.Class[r11]     // Catch:{ all -> 0x01df }
            r4[r12] = r2     // Catch:{ all -> 0x01df }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x01df }
            java.lang.Object r0 = r0.invoke(r10, r6)     // Catch:{ all -> 0x01df }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x01df }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x01df }
            r3 = 61
            int r3 = r3 / r12
            if (r0 == 0) goto L_0x0257
            goto L_0x021f
        L_0x01dc:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x01df:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01e7
            throw r2
        L_0x01e7:
            throw r0
        L_0x01e8:
            java.lang.String r0 = r1.values
            java.lang.Object[] r4 = new java.lang.Object[r11]     // Catch:{ all -> 0x0221 }
            r4[r12] = r0     // Catch:{ all -> 0x0221 }
            long r13 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0221 }
            int r0 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            int r0 = r0 + 61
            int r6 = android.graphics.Color.red(r12)     // Catch:{ all -> 0x0221 }
            int r6 = 11027 - r6
            long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0221 }
            int r15 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            int r13 = 30575 - r15
            char r13 = (char) r13     // Catch:{ all -> 0x0221 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r13)     // Catch:{ all -> 0x0221 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0221 }
            java.lang.Class[] r6 = new java.lang.Class[r11]     // Catch:{ all -> 0x0221 }
            r6[r12] = r2     // Catch:{ all -> 0x0221 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r6)     // Catch:{ all -> 0x0221 }
            java.lang.Object r0 = r0.invoke(r10, r4)     // Catch:{ all -> 0x0221 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0221 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0221 }
            if (r0 == 0) goto L_0x0257
        L_0x021f:
            goto L_0x0026
        L_0x0221:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0229
            throw r2
        L_0x0229:
            throw r0
        L_0x022a:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0232
            throw r2
        L_0x0232:
            throw r0
        L_0x0233:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x023b
            throw r2
        L_0x023b:
            throw r0
        L_0x023c:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0244
            throw r2
        L_0x0244:
            throw r0
        L_0x0245:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x024d
            throw r2
        L_0x024d:
            throw r0
        L_0x024e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0256
            throw r2
        L_0x0256:
            throw r0
        L_0x0257:
            r0 = 0
        L_0x0258:
            com.geocomply.client.setData r3 = r1.clear
            java.lang.String r4 = r1.values
            int r6 = r1.getCode
            float r13 = r1.valueOf
            java.lang.String r14 = r1.isNeedRetry
            r3.BuildConfig((java.lang.String) r4, (int) r6, (float) r13, (java.lang.String) r14)
            java.lang.String r3 = "isMyIpDetailsValid: {0}"
            java.lang.Object[] r4 = new java.lang.Object[r11]
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            r4[r12] = r6
            r6 = 2
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x02a2 }
            r13[r11] = r4     // Catch:{ all -> 0x02a2 }
            r13[r12] = r3     // Catch:{ all -> 0x02a2 }
            r3 = 48
            int r3 = android.text.TextUtils.indexOf(r7, r3, r12)     // Catch:{ all -> 0x02a2 }
            int r3 = r3 + 44
            long r14 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x02a2 }
            int r4 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            int r4 = r4 + 10251
            int r6 = android.text.TextUtils.getCapsMode(r7, r12, r12)     // Catch:{ all -> 0x02a2 }
            char r6 = (char) r6     // Catch:{ all -> 0x02a2 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r6)     // Catch:{ all -> 0x02a2 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x02a2 }
            r4 = 2
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch:{ all -> 0x02a2 }
            r4[r12] = r2     // Catch:{ all -> 0x02a2 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r4[r11] = r2     // Catch:{ all -> 0x02a2 }
            java.lang.reflect.Method r2 = r3.getMethod(r5, r4)     // Catch:{ all -> 0x02a2 }
            r2.invoke(r10, r13)     // Catch:{ all -> 0x02a2 }
            return r0
        L_0x02a2:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x02aa
            throw r2
        L_0x02aa:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.Error():boolean");
    }

    private PropertyChangeListener GeoComplyClient$4c298363() {
        int i10 = getGeolocationReason + 111;
        setReasonCode = i10 % 128;
        int i11 = i10 % 2;
        if (this.CustomFields$1041e2fe == null) {
            try {
                this.CustomFields$1041e2fe = (PropertyChangeListener) ((Class) getCode.CancelReason(50 - TextUtils.indexOf("", '0', 0, 0), 7693 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (-1 - TextUtils.indexOf("", '0', 0, 0)))).getDeclaredConstructor(new Class[]{setStopUpdatingListener$4456$values.class}).newInstance(new Object[]{this});
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        PropertyChangeListener propertyChangeListener = this.CustomFields$1041e2fe;
        int i12 = setReasonCode + 41;
        getGeolocationReason = i12 % 128;
        int i13 = i12 % 2;
        return propertyChangeListener;
    }

    private static Object clear$7c91a883() {
        int i10 = getGeolocationReason + 35;
        setReasonCode = i10 % 128;
        if (!(i10 % 2 != 0)) {
            try {
                Object invoke = ((Class) getCode.CancelReason(42 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 9598 - Drawable.resolveOpacity(0, 0), (char) (44260 - Color.argb(0, 0, 0, 0)))).getMethod("valueOf", new Class[]{List.class}).invoke((Object) null, new Object[]{null});
                int i11 = setReasonCode + 47;
                getGeolocationReason = i11 % 128;
                int i12 = i11 % 2;
                return invoke;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            try {
                ((Class) getCode.CancelReason(43 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 9598 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (44260 - View.MeasureSpec.makeMeasureSpec(0, 0)))).getMethod("valueOf", new Class[]{List.class}).invoke((Object) null, new Object[]{null});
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

    private synchronized String fromCode() {
        String str;
        int i10 = getGeolocationReason + 13;
        int i11 = i10 % 128;
        setReasonCode = i11;
        int i12 = i10 % 2;
        str = this.Error;
        int i13 = i11 + 75;
        getGeolocationReason = i13 % 128;
        if (i13 % 2 == 0) {
            throw null;
        }
        return str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0047, code lost:
        if ((!android.text.TextUtils.isEmpty(r4.DisabledBluetoothException)) != false) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0052, code lost:
        if (android.text.TextUtils.isEmpty(r4.DisabledBluetoothException) == false) goto L_0x0054;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean get() {
        /*
            r4 = this;
            java.lang.String r0 = r4.DisabledIndoorGeolocationException
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 != 0) goto L_0x0068
            int r0 = setReasonCode
            int r0 = r0 + 83
            int r2 = r0 % 128
            getGeolocationReason = r2
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x005f
            java.lang.String r0 = r4.DependenciesNotFoundException
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r2 = 8
            if (r0 != 0) goto L_0x0022
            r0 = 8
            goto L_0x0024
        L_0x0022:
            r0 = 33
        L_0x0024:
            if (r0 == r2) goto L_0x0027
            goto L_0x0068
        L_0x0027:
            int r0 = setReasonCode
            int r0 = r0 + 99
            int r2 = r0 % 128
            getGeolocationReason = r2
            int r0 = r0 % 2
            r2 = 1
            if (r0 != 0) goto L_0x0036
            r0 = 0
            goto L_0x0037
        L_0x0036:
            r0 = 1
        L_0x0037:
            if (r0 == r2) goto L_0x004c
            java.lang.String r0 = r4.DisabledBluetoothException
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r3 = 23
            int r3 = r3 / r1
            if (r0 != 0) goto L_0x0046
            r0 = 1
            goto L_0x0047
        L_0x0046:
            r0 = 0
        L_0x0047:
            if (r0 == 0) goto L_0x0068
            goto L_0x0054
        L_0x004a:
            r0 = move-exception
            throw r0
        L_0x004c:
            java.lang.String r0 = r4.DisabledBluetoothException
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0068
        L_0x0054:
            int r0 = setReasonCode
            int r0 = r0 + 7
            int r1 = r0 % 128
            getGeolocationReason = r1
            int r0 = r0 % 2
            return r2
        L_0x005f:
            java.lang.String r0 = r4.DependenciesNotFoundException
            android.text.TextUtils.isEmpty(r0)
            r0 = 0
            throw r0     // Catch:{ all -> 0x0066 }
        L_0x0066:
            r0 = move-exception
            throw r0
        L_0x0068:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.get():boolean");
    }

    static void getCode() {
        setGeolocationReason = f.SDK_ASSET_HEADER_UNDER_CONSTRUCTION_VALUE;
    }

    static /* synthetic */ void getCode(isNeedRetry isneedretry) {
        int i10 = getGeolocationReason + 91;
        setReasonCode = i10 % 128;
        char c10 = i10 % 2 != 0 ? 18 : '8';
        isneedretry.CancelReason();
        if (c10 == 18) {
            int i11 = 87 / 0;
        }
    }

    private void getCustomFields() {
        Throwable cause;
        Class<String> cls = String.class;
        int i10 = setReasonCode + 81;
        getGeolocationReason = i10 % 128;
        int i11 = i10 % 2;
        try {
            ((Class) getCode.CancelReason((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 42, 10253 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"Start stopService"});
            remove();
            CancelReason = false;
            try {
                ((Class) getCode.CancelReason(44 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), 10251 - MotionEvent.axisFromString(""), (char) View.resolveSizeAndState(0, 0, 0))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"End stopService"});
                int i12 = setReasonCode + 83;
                getGeolocationReason = i12 % 128;
                int i13 = i12 % 2;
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

    private void getInstance() {
        boolean z10;
        Class<String> cls = String.class;
        int i10 = getGeolocationReason + 93;
        setReasonCode = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            try {
                ((Class) getCode.CancelReason(TextUtils.lastIndexOf("", '0', 0) + 44, 10253 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"handleLicenseNotSet"});
                getCustomFields();
                IpError ipError = IpError.LICENSE_NOT_SET;
                CancelReason(ipError.getCode(), ipError.getMessage(), this.isNeedRetry);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            try {
                ((Class) getCode.CancelReason(View.resolveSize(0, 0) + 43, 10253 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"handleLicenseNotSet"});
                getCustomFields();
                IpError ipError2 = IpError.LICENSE_NOT_SET;
                CancelReason(ipError2.getCode(), ipError2.getMessage(), this.isNeedRetry);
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

    private void getMessage() {
        Class<String> cls = String.class;
        int i10 = setReasonCode + 83;
        getGeolocationReason = i10 % 128;
        if ((i10 % 2 == 0 ? '$' : '2') != '2') {
            try {
                ((Class) getCode.CancelReason(43 - TextUtils.getOffsetAfter("", 0), MotionEvent.axisFromString("") + 10253, (char) Color.argb(0, 0, 0, 0))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"handleLicenseNotValid"});
                getCustomFields();
                Error error = Error.INVALID_LICENSE_FORMAT;
                CancelReason(error.getCode(), error.getMessage(), this.isNeedRetry);
                int i11 = 30 / 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            try {
                ((Class) getCode.CancelReason(43 - TextUtils.indexOf("", ""), Process.getGidForName("") + 10253, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"handleLicenseNotValid"});
                getCustomFields();
                Error error2 = Error.INVALID_LICENSE_FORMAT;
                CancelReason(error2.getCode(), error2.getMessage(), this.isNeedRetry);
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        }
        int i12 = setReasonCode + 41;
        getGeolocationReason = i12 % 128;
        if ((i12 % 2 == 0 ? 'B' : 18) != 18) {
            throw null;
        }
    }

    private void init() {
        char c10;
        Throwable cause;
        Throwable cause2;
        Class<String> cls = String.class;
        StringBuilder sb2 = new StringBuilder("getConfigInfo, config_url:");
        sb2.append(this.DependenciesNotFoundException);
        try {
            ((Class) getCode.CancelReason(Gravity.getAbsoluteGravity(0, 0) + 43, 10252 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) ExpandableListView.getPackedPositionGroup(0))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
            if (this.ClientDeviceConfigListenerNotFoundException$a50ba37 == null) {
                c10 = '#';
            } else {
                c10 = '<';
            }
            if (c10 != '<') {
                int i10 = setReasonCode + 53;
                getGeolocationReason = i10 % 128;
                int i11 = i10 % 2;
                try {
                    try {
                        try {
                            Object invoke = ((Class) getCode.CancelReason(TextUtils.indexOf("", '0', 0) + 63, 11027 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) (30574 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))))).getMethod("getCode", new Class[]{List.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(TextUtils.lastIndexOf("", '0', 0) + 63, 11027 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (30574 - KeyEvent.keyCodeFromString("")))).getMethod("BuildConfig", new Class[]{cls}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 1008 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) TextUtils.indexOf("", "", 0))).getMethod("fromCode", (Class[]) null).invoke(this.toString$1db9d19d, (Object[]) null)})});
                            String str = this.DependenciesNotFoundException;
                            String str2 = this.DisabledIndoorGeolocationException;
                            String str3 = this.DisabledBluetoothException;
                            try {
                                Object[] objArr = new Object[4];
                                objArr[3] = invoke;
                                objArr[2] = str3;
                                objArr[1] = str2;
                                objArr[0] = str;
                                this.ClientDeviceConfigListenerNotFoundException$a50ba37 = (isMyIpServiceRunning) ((Class) getCode.CancelReason(47 - TextUtils.indexOf("", "", 0, 0), 7646 - TextUtils.indexOf("", "", 0, 0), (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 39659))).getMethod("getCode", new Class[]{cls, cls, cls, List.class}).invoke((Object) null, objArr);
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
                } finally {
                    Throwable cause4 = th.getCause();
                    if (cause4 != null) {
                        throw cause4;
                    }
                }
            }
            isMyIpServiceRunning ismyipservicerunning = this.ClientDeviceConfigListenerNotFoundException$a50ba37;
            try {
                ((Class) getCode.CancelReason(47 - (ViewConfiguration.getPressedStateDuration() >> 16), 7646 - Gravity.getAbsoluteGravity(0, 0), (char) (39658 - (Process.myPid() >> 22)))).getMethod("values", new Class[]{PropertyChangeListener.class}).invoke(ismyipservicerunning, new Object[]{GeoComplyClient$4c298363()});
                try {
                    int intValue = ((Integer) ((Class) getCode.CancelReason(View.MeasureSpec.makeMeasureSpec(0, 0) + 35, 1007 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (ViewConfiguration.getScrollBarSize() >> 8))).getMethod("remove", (Class[]) null).invoke(this.toString$1db9d19d, (Object[]) null)).intValue();
                    this.GeoComplyClient = intValue;
                    isMyIpServiceRunning ismyipservicerunning2 = this.ClientDeviceConfigListenerNotFoundException$a50ba37;
                    try {
                        Object[] objArr2 = new Object[2];
                        objArr2[1] = null;
                        objArr2[0] = Integer.valueOf(intValue);
                        ((Class) getCode.CancelReason((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 47, ExpandableListView.getPackedPositionType(0) + 7646, (char) (39658 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))))).getMethod("values", new Class[]{Integer.TYPE, (Class) getCode.CancelReason((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 42, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 683, (char) (Process.myTid() >> 22))}).invoke(ismyipservicerunning2, objArr2);
                        int i12 = getGeolocationReason + 71;
                        setReasonCode = i12 % 128;
                        int i13 = i12 % 2;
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

    private void isNeedRetry() {
        int i10 = setReasonCode + 73;
        int i11 = i10 % 128;
        getGeolocationReason = i11;
        int i12 = i10 % 2;
        this.getCode = 0;
        this.valueOf = 0.0f;
        this.getMessage = "";
        this.values = "";
        this.getReasonCode = false;
        int i13 = i11 + 125;
        setReasonCode = i13 % 128;
        int i14 = i13 % 2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002d, code lost:
        if (r4 != 'M') goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0037, code lost:
        if (Error() != false) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x022d, code lost:
        EncryptRequestException();
        r0 = setReasonCode + 27;
        getGeolocationReason = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x023a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void keySet() {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r0 = "BuildConfig"
            java.lang.String r2 = "getCode"
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            int r4 = getGeolocationReason
            int r4 = r4 + 125
            int r5 = r4 % 128
            setReasonCode = r5
            int r4 = r4 % 2
            r5 = 98
            if (r4 == 0) goto L_0x0019
            r4 = 23
            goto L_0x001b
        L_0x0019:
            r4 = 98
        L_0x001b:
            r6 = 0
            if (r4 == r5) goto L_0x0033
            boolean r4 = r17.Error()
            r5 = 4
            int r5 = r5 / r6
            r5 = 77
            if (r4 == 0) goto L_0x002b
            r4 = 55
            goto L_0x002d
        L_0x002b:
            r4 = 77
        L_0x002d:
            if (r4 == r5) goto L_0x022d
            goto L_0x0039
        L_0x0030:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0033:
            boolean r4 = r17.Error()
            if (r4 == 0) goto L_0x022d
        L_0x0039:
            java.lang.String r4 = "pingMyIp"
            r5 = 1
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x0224 }
            r7[r6] = r4     // Catch:{ all -> 0x0224 }
            float r4 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0224 }
            r8 = 0
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            int r4 = r4 + 42
            int r9 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0224 }
            int r9 = r9 >> 16
            int r9 = 10252 - r9
            int r10 = android.os.Process.myTid()     // Catch:{ all -> 0x0224 }
            int r10 = r10 >> 22
            char r10 = (char) r10     // Catch:{ all -> 0x0224 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r9, r10)     // Catch:{ all -> 0x0224 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0224 }
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch:{ all -> 0x0224 }
            r9[r6] = r3     // Catch:{ all -> 0x0224 }
            java.lang.reflect.Method r4 = r4.getMethod(r2, r9)     // Catch:{ all -> 0x0224 }
            r9 = 0
            r4.invoke(r9, r7)     // Catch:{ all -> 0x0224 }
            java.lang.Object r4 = r1.fromCode$33750d97
            r7 = 48
            java.lang.String r10 = ""
            if (r4 != 0) goto L_0x00a6
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x009d }
            r4[r6] = r1     // Catch:{ all -> 0x009d }
            int r11 = android.view.MotionEvent.axisFromString(r10)     // Catch:{ all -> 0x009d }
            int r11 = r11 + r7
            int r12 = android.graphics.Color.green(r6)     // Catch:{ all -> 0x009d }
            int r12 = 8311 - r12
            int r13 = android.view.KeyEvent.keyCodeFromString(r10)     // Catch:{ all -> 0x009d }
            char r13 = (char) r13     // Catch:{ all -> 0x009d }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r12, r13)     // Catch:{ all -> 0x009d }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x009d }
            java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x009d }
            java.lang.Class<com.geocomply.internal.requestGeolocation$30228$CancelReason> r13 = com.geocomply.internal.requestGeolocation$30228$CancelReason.class
            r12[r6] = r13     // Catch:{ all -> 0x009d }
            java.lang.reflect.Constructor r11 = r11.getDeclaredConstructor(r12)     // Catch:{ all -> 0x009d }
            java.lang.Object r4 = r11.newInstance(r4)     // Catch:{ all -> 0x009d }
            r1.fromCode$33750d97 = r4
            goto L_0x00a6
        L_0x009d:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00a5
            throw r2
        L_0x00a5:
            throw r0
        L_0x00a6:
            java.lang.Object r4 = r1.fromCode$33750d97
            java.lang.String r11 = r1.values
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x021b }
            r12[r6] = r11     // Catch:{ all -> 0x021b }
            int r11 = android.text.TextUtils.indexOf(r10, r7, r6)     // Catch:{ all -> 0x021b }
            int r11 = 46 - r11
            r13 = 0
            int r15 = android.widget.ExpandableListView.getPackedPositionType(r13)     // Catch:{ all -> 0x021b }
            int r15 = 8311 - r15
            int r16 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x021b }
            int r13 = r16 >> 16
            char r13 = (char) r13     // Catch:{ all -> 0x021b }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r15, r13)     // Catch:{ all -> 0x021b }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x021b }
            java.lang.String r13 = "CancelReason"
            java.lang.Class[] r14 = new java.lang.Class[r5]     // Catch:{ all -> 0x021b }
            r14[r6] = r3     // Catch:{ all -> 0x021b }
            java.lang.reflect.Method r11 = r11.getMethod(r13, r14)     // Catch:{ all -> 0x021b }
            r11.invoke(r4, r12)     // Catch:{ all -> 0x021b }
            java.lang.Object r4 = r1.fromCode$33750d97
            float r11 = r1.valueOf
            r12 = 1148846080(0x447a0000, float:1000.0)
            float r11 = r11 * r12
            int r11 = (int) r11
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0212 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x0212 }
            r12[r6] = r11     // Catch:{ all -> 0x0212 }
            int r11 = android.view.KeyEvent.normalizeMetaState(r6)     // Catch:{ all -> 0x0212 }
            int r11 = r11 + 47
            int r13 = android.text.TextUtils.getOffsetBefore(r10, r6)     // Catch:{ all -> 0x0212 }
            int r13 = r13 + 8311
            int r14 = android.text.TextUtils.indexOf(r10, r10, r6, r6)     // Catch:{ all -> 0x0212 }
            char r14 = (char) r14     // Catch:{ all -> 0x0212 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r13, r14)     // Catch:{ all -> 0x0212 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0212 }
            java.lang.String r13 = "values"
            java.lang.Class[] r14 = new java.lang.Class[r5]     // Catch:{ all -> 0x0212 }
            java.lang.Class r15 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0212 }
            r14[r6] = r15     // Catch:{ all -> 0x0212 }
            java.lang.reflect.Method r11 = r11.getMethod(r13, r14)     // Catch:{ all -> 0x0212 }
            r11.invoke(r4, r12)     // Catch:{ all -> 0x0212 }
            java.lang.Object r4 = r1.toString$1db9d19d
            int r11 = android.os.Process.getGidForName(r10)     // Catch:{ all -> 0x0209 }
            int r11 = r11 + 36
            int r12 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0209 }
            int r12 = r12 >> 16
            int r12 = r12 + 1008
            int r13 = android.text.TextUtils.getOffsetBefore(r10, r6)     // Catch:{ all -> 0x0209 }
            char r13 = (char) r13     // Catch:{ all -> 0x0209 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r12, r13)     // Catch:{ all -> 0x0209 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0209 }
            java.lang.String r12 = "fromCode"
            java.lang.reflect.Method r11 = r11.getMethod(r12, r9)     // Catch:{ all -> 0x0209 }
            java.lang.Object r4 = r11.invoke(r4, r9)     // Catch:{ all -> 0x0209 }
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0200 }
            r11[r6] = r4     // Catch:{ all -> 0x0200 }
            char r4 = android.text.AndroidCharacter.getMirror(r7)     // Catch:{ all -> 0x0200 }
            int r4 = 110 - r4
            int r7 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0200 }
            int r7 = r7 >> 16
            int r7 = 11027 - r7
            int r12 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0200 }
            int r12 = r12 >> 16
            int r12 = 30574 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0200 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r12)     // Catch:{ all -> 0x0200 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0200 }
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x0200 }
            r7[r6] = r3     // Catch:{ all -> 0x0200 }
            java.lang.reflect.Method r3 = r4.getMethod(r0, r7)     // Catch:{ all -> 0x0200 }
            java.lang.Object r3 = r3.invoke(r9, r11)     // Catch:{ all -> 0x0200 }
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x01f7 }
            r4[r6] = r3     // Catch:{ all -> 0x01f7 }
            float r3 = android.util.TypedValue.complexToFraction(r6, r8, r8)     // Catch:{ all -> 0x01f7 }
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            int r3 = 62 - r3
            r7 = 0
            int r11 = android.widget.ExpandableListView.getPackedPositionChild(r7)     // Catch:{ all -> 0x01f7 }
            int r7 = 11026 - r11
            int r8 = android.text.TextUtils.indexOf(r10, r10, r6)     // Catch:{ all -> 0x01f7 }
            int r8 = r8 + 30574
            char r8 = (char) r8     // Catch:{ all -> 0x01f7 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r8)     // Catch:{ all -> 0x01f7 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x01f7 }
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x01f7 }
            java.lang.Class<java.util.List> r8 = java.util.List.class
            r7[r6] = r8     // Catch:{ all -> 0x01f7 }
            java.lang.reflect.Method r2 = r3.getMethod(r2, r7)     // Catch:{ all -> 0x01f7 }
            java.lang.Object r2 = r2.invoke(r9, r4)     // Catch:{ all -> 0x01f7 }
            java.lang.Object r3 = r1.fromCode$33750d97
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x01ee }
            r4[r6] = r2     // Catch:{ all -> 0x01ee }
            int r2 = android.view.View.getDefaultSize(r6, r6)     // Catch:{ all -> 0x01ee }
            int r2 = 47 - r2
            int r7 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x01ee }
            int r7 = r7 >> 8
            int r7 = 8311 - r7
            int r8 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x01ee }
            int r8 = r8 >> 16
            char r8 = (char) r8     // Catch:{ all -> 0x01ee }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r7, r8)     // Catch:{ all -> 0x01ee }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x01ee }
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x01ee }
            java.lang.Class<java.util.List> r7 = java.util.List.class
            r5[r6] = r7     // Catch:{ all -> 0x01ee }
            java.lang.reflect.Method r0 = r2.getMethod(r0, r5)     // Catch:{ all -> 0x01ee }
            r0.invoke(r3, r4)     // Catch:{ all -> 0x01ee }
            java.lang.Object r0 = r1.fromCode$33750d97
            int r2 = android.os.Process.myPid()     // Catch:{ all -> 0x01e5 }
            int r2 = r2 >> 22
            int r2 = r2 + 47
            r3 = 0
            int r3 = android.widget.ExpandableListView.getPackedPositionChild(r3)     // Catch:{ all -> 0x01e5 }
            int r3 = r3 + 8312
            int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x01e5 }
            int r4 = r4 >> 16
            char r4 = (char) r4     // Catch:{ all -> 0x01e5 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ all -> 0x01e5 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x01e5 }
            java.lang.String r3 = "valueOf"
            java.lang.reflect.Method r2 = r2.getMethod(r3, r9)     // Catch:{ all -> 0x01e5 }
            r2.invoke(r0, r9)     // Catch:{ all -> 0x01e5 }
            return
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
        L_0x0200:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0208
            throw r2
        L_0x0208:
            throw r0
        L_0x0209:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0211
            throw r2
        L_0x0211:
            throw r0
        L_0x0212:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x021a
            throw r2
        L_0x021a:
            throw r0
        L_0x021b:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0223
            throw r2
        L_0x0223:
            throw r0
        L_0x0224:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x022c
            throw r2
        L_0x022c:
            throw r0
        L_0x022d:
            r17.EncryptRequestException()
            int r0 = setReasonCode
            int r0 = r0 + 27
            int r2 = r0 % 128
            getGeolocationReason = r2
            int r0 = r0 % 2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.keySet():void");
    }

    private boolean put() {
        int i10 = setReasonCode + 79;
        getGeolocationReason = i10 % 128;
        if ((i10 % 2 == 0 ? '\'' : '@') != '\'') {
            return TextUtils.isEmpty(this.init);
        }
        TextUtils.isEmpty(this.init);
        throw null;
    }

    private void remove() {
        char c10;
        Class<String> cls = String.class;
        int i10 = getGeolocationReason + 51;
        setReasonCode = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = Matrix.MATRIX_TYPE_RANDOM_REGULAR;
        } else {
            c10 = '6';
        }
        boolean z10 = true;
        if (c10 == '6') {
            try {
                ((Class) getCode.CancelReason(42 - TextUtils.indexOf("", '0', 0, 0), ((Process.getThreadPriority(0) + 20) >> 6) + 10252, (char) (1 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"removeNextPingHandler"});
                Handler handler = this.BuildConfig;
                if (handler == null) {
                    z10 = false;
                }
                if (z10) {
                    handler.removeCallbacks(this.getEventListener);
                    this.BuildConfig = null;
                }
                int i11 = getGeolocationReason + 19;
                setReasonCode = i11 % 128;
                int i12 = i11 % 2;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            try {
                ((Class) getCode.CancelReason(43 - (ViewConfiguration.getEdgeSlop() >> 16), View.resolveSize(0, 0) + 10252, (char) KeyEvent.getDeadChar(0, 0))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"removeNextPingHandler"});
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

    private synchronized String setData() {
        String str;
        int i10 = setReasonCode + 53;
        int i11 = i10 % 128;
        getGeolocationReason = i11;
        int i12 = i10 % 2;
        str = this.keySet;
        int i13 = i11 + 109;
        setReasonCode = i13 % 128;
        if ((i13 % 2 != 0 ? Matrix.MATRIX_TYPE_RANDOM_UT : 30) == 'U') {
            throw null;
        }
        return str;
    }

    public final synchronized void BuildConfig() {
        int i10 = getGeolocationReason + 57;
        setReasonCode = i10 % 128;
        if ((i10 % 2 != 0 ? '6' : 26) == 26) {
            if (CancelReason) {
                StringBuilder sb2 = new StringBuilder("stopDetection:");
                sb2.append(this.isNeedRetry);
                try {
                    ((Class) getCode.CancelReason((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 44, KeyEvent.keyCodeFromString("") + 10252, (char) (TextUtils.indexOf("", '0', 0, 0) + 1))).getMethod("getCode", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
                    getCustomFields();
                    DisabledIndoorGeolocationException();
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            }
            int i11 = setReasonCode + 83;
            getGeolocationReason = i11 % 128;
            if ((i11 % 2 == 0 ? '*' : '4') != '4') {
                throw null;
            }
        } else {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v3, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v14, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v28, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0106, code lost:
        if (com.geocomply.client.Error.SERVER_COMMUNICATION == ((java.lang.Class) com.geocomply.client.getCode.CancelReason(42 - android.widget.ExpandableListView.getPackedPositionGroup(0), 684 - (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) android.widget.ExpandableListView.getPackedPositionType(0))).getMethod("fromCode", (java.lang.Class[]) null).invoke(r0, (java.lang.Object[]) null)) goto L_0x0108;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void CancelReason$21a627f7(java.lang.Object r20) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            java.lang.String r3 = "valueOf"
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.String r5 = "fromCode"
            java.lang.String r6 = ""
            java.lang.String r7 = "onGetConfigComplete, error:{0}"
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            r10 = 48
            r11 = 0
            int r12 = android.text.TextUtils.lastIndexOf(r6, r10, r11, r11)     // Catch:{ all -> 0x0508 }
            int r12 = r12 + 43
            float r13 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0508 }
            r14 = 0
            int r13 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            int r13 = r13 + 683
            int r15 = android.graphics.ImageFormat.getBitsPerPixel(r11)     // Catch:{ all -> 0x0508 }
            int r15 = -1 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0508 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r15)     // Catch:{ all -> 0x0508 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0508 }
            r13 = 0
            java.lang.reflect.Method r12 = r12.getMethod(r5, r13)     // Catch:{ all -> 0x0508 }
            java.lang.Object r12 = r12.invoke(r0, r13)     // Catch:{ all -> 0x0508 }
            com.geocomply.client.Error r12 = (com.geocomply.client.Error) r12     // Catch:{ all -> 0x0508 }
            int r12 = r12.getCode()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r9[r11] = r12
            r12 = 2
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ all -> 0x04ff }
            r15[r8] = r9     // Catch:{ all -> 0x04ff }
            r15[r11] = r7     // Catch:{ all -> 0x04ff }
            int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x04ff }
            int r7 = r7 >> 24
            int r7 = 43 - r7
            int r9 = android.text.TextUtils.indexOf(r6, r6)     // Catch:{ all -> 0x04ff }
            int r9 = 10252 - r9
            int r16 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x04ff }
            r10 = 8
            int r14 = r16 >> 8
            char r14 = (char) r14     // Catch:{ all -> 0x04ff }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r9, r14)     // Catch:{ all -> 0x04ff }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x04ff }
            java.lang.Class[] r9 = new java.lang.Class[r12]     // Catch:{ all -> 0x04ff }
            r9[r11] = r4     // Catch:{ all -> 0x04ff }
            r9[r8] = r2     // Catch:{ all -> 0x04ff }
            java.lang.reflect.Method r7 = r7.getMethod(r3, r9)     // Catch:{ all -> 0x04ff }
            r7.invoke(r13, r15)     // Catch:{ all -> 0x04ff }
            com.geocomply.internal.isMyIpServiceRunning r7 = r1.ClientDeviceConfigListenerNotFoundException$a50ba37
            java.beans.PropertyChangeListener r9 = r19.GeoComplyClient$4c298363()
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ all -> 0x04f6 }
            r14[r11] = r9     // Catch:{ all -> 0x04f6 }
            int r9 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x04f6 }
            int r9 = r9 >> 16
            int r9 = r9 + 47
            int r15 = android.view.View.combineMeasuredStates(r11, r11)     // Catch:{ all -> 0x04f6 }
            int r15 = 7646 - r15
            r16 = 39658(0x9aea, float:5.5573E-41)
            r10 = 0
            float r17 = android.graphics.PointF.length(r10, r10)     // Catch:{ all -> 0x04f6 }
            int r18 = (r17 > r10 ? 1 : (r17 == r10 ? 0 : -1))
            int r10 = r18 + r16
            char r10 = (char) r10     // Catch:{ all -> 0x04f6 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r15, r10)     // Catch:{ all -> 0x04f6 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x04f6 }
            java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x04f6 }
            java.lang.Class<java.beans.PropertyChangeListener> r15 = java.beans.PropertyChangeListener.class
            r10[r11] = r15     // Catch:{ all -> 0x04f6 }
            java.lang.reflect.Method r9 = r9.getMethod(r3, r10)     // Catch:{ all -> 0x04f6 }
            r9.invoke(r7, r14)     // Catch:{ all -> 0x04f6 }
            com.geocomply.client.Error r7 = com.geocomply.client.Error.NETWORK_CONNECTION
            long r9 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x04ed }
            r14 = 0
            int r16 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            int r9 = 43 - r16
            int r10 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x04ed }
            int r10 = r10 >> 16
            int r10 = 684 - r10
            r12 = 48
            int r18 = android.text.TextUtils.indexOf(r6, r12)     // Catch:{ all -> 0x04ed }
            int r12 = r18 + 1
            char r12 = (char) r12     // Catch:{ all -> 0x04ed }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r12)     // Catch:{ all -> 0x04ed }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x04ed }
            java.lang.reflect.Method r9 = r9.getMethod(r5, r13)     // Catch:{ all -> 0x04ed }
            java.lang.Object r9 = r9.invoke(r0, r13)     // Catch:{ all -> 0x04ed }
            if (r7 == r9) goto L_0x00df
            r9 = 1
            goto L_0x00e0
        L_0x00df:
            r9 = 0
        L_0x00e0:
            if (r9 == r8) goto L_0x00e3
            goto L_0x0108
        L_0x00e3:
            com.geocomply.client.Error r9 = com.geocomply.client.Error.SERVER_COMMUNICATION
            int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r14)     // Catch:{ all -> 0x04e4 }
            int r10 = 42 - r10
            int r12 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x04e4 }
            int r12 = r12 >> 16
            int r12 = 684 - r12
            int r8 = android.widget.ExpandableListView.getPackedPositionType(r14)     // Catch:{ all -> 0x04e4 }
            char r8 = (char) r8     // Catch:{ all -> 0x04e4 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r10, r12, r8)     // Catch:{ all -> 0x04e4 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x04e4 }
            java.lang.reflect.Method r8 = r8.getMethod(r5, r13)     // Catch:{ all -> 0x04e4 }
            java.lang.Object r8 = r8.invoke(r0, r13)     // Catch:{ all -> 0x04e4 }
            if (r9 != r8) goto L_0x02d0
        L_0x0108:
            int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x02c7 }
            int r8 = r8 >> 16
            int r8 = 42 - r8
            int r9 = android.widget.ExpandableListView.getPackedPositionChild(r14)     // Catch:{ all -> 0x02c7 }
            int r9 = 683 - r9
            int r10 = android.text.TextUtils.getOffsetBefore(r6, r11)     // Catch:{ all -> 0x02c7 }
            char r10 = (char) r10     // Catch:{ all -> 0x02c7 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x02c7 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x02c7 }
            java.lang.reflect.Method r8 = r8.getMethod(r5, r13)     // Catch:{ all -> 0x02c7 }
            java.lang.Object r8 = r8.invoke(r0, r13)     // Catch:{ all -> 0x02c7 }
            java.lang.String r9 = "values"
            if (r8 != r7) goto L_0x01ae
            int r7 = getGeolocationReason
            int r7 = r7 + 55
            int r8 = r7 % 128
            setReasonCode = r8
            r8 = 2
            int r7 = r7 % r8
            if (r7 != 0) goto L_0x0173
            java.lang.String r7 = "No Internet connection when getting config"
            r8 = 1
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x016a }
            r10[r11] = r7     // Catch:{ all -> 0x016a }
            r7 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r6, r7)     // Catch:{ all -> 0x016a }
            int r7 = 42 - r8
            int r8 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x016a }
            int r8 = r8 >> 16
            int r8 = r8 + 10252
            int r12 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x016a }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x016a }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r12)     // Catch:{ all -> 0x016a }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x016a }
            r8 = 1
            java.lang.Class[] r12 = new java.lang.Class[r8]     // Catch:{ all -> 0x016a }
            r12[r11] = r4     // Catch:{ all -> 0x016a }
            java.lang.reflect.Method r7 = r7.getMethod(r9, r12)     // Catch:{ all -> 0x016a }
            r7.invoke(r13, r10)     // Catch:{ all -> 0x016a }
            goto L_0x01ae
        L_0x016a:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0172
            throw r2
        L_0x0172:
            throw r0
        L_0x0173:
            java.lang.String r0 = "No Internet connection when getting config"
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x01a5 }
            r3[r11] = r0     // Catch:{ all -> 0x01a5 }
            int r0 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x01a5 }
            int r0 = r0 >> 16
            int r0 = r0 + 43
            int r2 = android.text.TextUtils.indexOf(r6, r6)     // Catch:{ all -> 0x01a5 }
            int r2 = r2 + 10252
            int r5 = android.widget.ExpandableListView.getPackedPositionChild(r14)     // Catch:{ all -> 0x01a5 }
            int r5 = -1 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x01a5 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r2, r5)     // Catch:{ all -> 0x01a5 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01a5 }
            r2 = 1
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x01a5 }
            r2[r11] = r4     // Catch:{ all -> 0x01a5 }
            java.lang.reflect.Method r0 = r0.getMethod(r9, r2)     // Catch:{ all -> 0x01a5 }
            r0.invoke(r13, r3)     // Catch:{ all -> 0x01a5 }
            throw r13     // Catch:{ all -> 0x01a2 }
        L_0x01a2:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x01a5:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01ad
            throw r2
        L_0x01ad:
            throw r0
        L_0x01ae:
            int r7 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x02be }
            int r7 = r7 >> 16
            int r7 = 42 - r7
            int r8 = android.text.TextUtils.getCapsMode(r6, r11, r11)     // Catch:{ all -> 0x02be }
            int r8 = 684 - r8
            int r10 = android.widget.ExpandableListView.getPackedPositionType(r14)     // Catch:{ all -> 0x02be }
            char r10 = (char) r10     // Catch:{ all -> 0x02be }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r10)     // Catch:{ all -> 0x02be }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x02be }
            java.lang.reflect.Method r7 = r7.getMethod(r5, r13)     // Catch:{ all -> 0x02be }
            java.lang.Object r7 = r7.invoke(r0, r13)     // Catch:{ all -> 0x02be }
            com.geocomply.client.Error r8 = com.geocomply.client.Error.SERVER_COMMUNICATION
            if (r7 != r8) goto L_0x01d6
            r7 = 8
            goto L_0x01d8
        L_0x01d6:
            r7 = 13
        L_0x01d8:
            r8 = 8
            if (r7 == r8) goto L_0x01dd
            goto L_0x0209
        L_0x01dd:
            java.lang.String r7 = "An error has occurred when submitting config request to server"
            r8 = 1
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x02b5 }
            r10[r11] = r7     // Catch:{ all -> 0x02b5 }
            int r7 = android.graphics.Color.argb(r11, r11, r11, r11)     // Catch:{ all -> 0x02b5 }
            int r7 = 43 - r7
            int r8 = android.view.View.resolveSize(r11, r11)     // Catch:{ all -> 0x02b5 }
            int r8 = r8 + 10252
            int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x02b5 }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x02b5 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r12)     // Catch:{ all -> 0x02b5 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x02b5 }
            r8 = 1
            java.lang.Class[] r12 = new java.lang.Class[r8]     // Catch:{ all -> 0x02b5 }
            r12[r11] = r4     // Catch:{ all -> 0x02b5 }
            java.lang.reflect.Method r7 = r7.getMethod(r9, r12)     // Catch:{ all -> 0x02b5 }
            r7.invoke(r13, r10)     // Catch:{ all -> 0x02b5 }
        L_0x0209:
            int r7 = r1.getInstance
            if (r7 <= 0) goto L_0x0210
            r8 = 99
            goto L_0x0212
        L_0x0210:
            r8 = 93
        L_0x0212:
            r9 = 93
            if (r8 == r9) goto L_0x0262
            r8 = 1
            int r7 = r7 - r8
            r1.getInstance = r7
            java.lang.String r0 = "Retransmitting request to the Config Service, attempts_number=[{0}]"
            java.lang.Object[] r5 = new java.lang.Object[r8]
            int r7 = 5 - r7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5[r11] = r7
            r7 = 2
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ all -> 0x0259 }
            r9[r8] = r5     // Catch:{ all -> 0x0259 }
            r9[r11] = r0     // Catch:{ all -> 0x0259 }
            int r0 = android.view.View.combineMeasuredStates(r11, r11)     // Catch:{ all -> 0x0259 }
            int r0 = 43 - r0
            int r5 = android.text.TextUtils.getOffsetAfter(r6, r11)     // Catch:{ all -> 0x0259 }
            int r5 = 10252 - r5
            int r6 = android.os.Process.getGidForName(r6)     // Catch:{ all -> 0x0259 }
            r7 = 1
            int r6 = r6 + r7
            char r6 = (char) r6     // Catch:{ all -> 0x0259 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r5, r6)     // Catch:{ all -> 0x0259 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0259 }
            r5 = 2
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x0259 }
            r5[r11] = r4     // Catch:{ all -> 0x0259 }
            r4 = 1
            r5[r4] = r2     // Catch:{ all -> 0x0259 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r5)     // Catch:{ all -> 0x0259 }
            r0.invoke(r13, r9)     // Catch:{ all -> 0x0259 }
            r19.init()
            return
        L_0x0259:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0261
            throw r2
        L_0x0261:
            throw r0
        L_0x0262:
            java.lang.String r8 = "Getting configuration attempts is exceeded the maximum times, attempts_number=[{0}]"
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]
            int r7 = 5 - r7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r10[r11] = r7
            r7 = 2
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x02ac }
            r12[r9] = r10     // Catch:{ all -> 0x02ac }
            r12[r11] = r8     // Catch:{ all -> 0x02ac }
            int r7 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x02ac }
            int r7 = r7 >> 16
            int r7 = 43 - r7
            int r8 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x02ac }
            r9 = 8
            int r8 = r8 >> r9
            int r8 = 10252 - r8
            int r9 = android.text.TextUtils.getOffsetBefore(r6, r11)     // Catch:{ all -> 0x02ac }
            char r9 = (char) r9     // Catch:{ all -> 0x02ac }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r9)     // Catch:{ all -> 0x02ac }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x02ac }
            r8 = 2
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x02ac }
            r9[r11] = r4     // Catch:{ all -> 0x02ac }
            r8 = 1
            r9[r8] = r2     // Catch:{ all -> 0x02ac }
            java.lang.reflect.Method r2 = r7.getMethod(r3, r9)     // Catch:{ all -> 0x02ac }
            r2.invoke(r13, r12)     // Catch:{ all -> 0x02ac }
            int r2 = setReasonCode
            int r2 = r2 + 15
            int r3 = r2 % 128
            getGeolocationReason = r3
            r3 = 2
            int r2 = r2 % r3
            goto L_0x02d0
        L_0x02ac:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x02b4
            throw r2
        L_0x02b4:
            throw r0
        L_0x02b5:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x02bd
            throw r2
        L_0x02bd:
            throw r0
        L_0x02be:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x02c6
            throw r2
        L_0x02c6:
            throw r0
        L_0x02c7:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x02cf
            throw r2
        L_0x02cf:
            throw r0
        L_0x02d0:
            int r2 = android.view.View.getDefaultSize(r11, r11)     // Catch:{ all -> 0x04db }
            int r2 = 42 - r2
            int r3 = android.graphics.Color.green(r11)     // Catch:{ all -> 0x04db }
            int r3 = 684 - r3
            long r7 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x04db }
            r9 = -1
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r7 = 1
            int r8 = 1 - r12
            char r7 = (char) r8     // Catch:{ all -> 0x04db }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r7)     // Catch:{ all -> 0x04db }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x04db }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r13)     // Catch:{ all -> 0x04db }
            java.lang.Object r2 = r2.invoke(r0, r13)     // Catch:{ all -> 0x04db }
            com.geocomply.client.Error r3 = com.geocomply.client.Error.NONE
            if (r2 == r3) goto L_0x044b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not get a configuration data, err_code=["
            r2.<init>(r3)
            int r3 = android.os.Process.myPid()     // Catch:{ all -> 0x0442 }
            int r3 = r3 >> 22
            int r3 = 42 - r3
            int r7 = android.view.View.MeasureSpec.getSize(r11)     // Catch:{ all -> 0x0442 }
            int r7 = 684 - r7
            int r8 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0442 }
            int r8 = r8 >> 16
            char r8 = (char) r8     // Catch:{ all -> 0x0442 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r8)     // Catch:{ all -> 0x0442 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0442 }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r13)     // Catch:{ all -> 0x0442 }
            java.lang.Object r3 = r3.invoke(r0, r13)     // Catch:{ all -> 0x0442 }
            com.geocomply.client.Error r3 = (com.geocomply.client.Error) r3     // Catch:{ all -> 0x0442 }
            int r3 = r3.getCode()
            r2.append(r3)
            java.lang.String r3 = "], err_msg=["
            r2.append(r3)
            long r7 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0439 }
            int r3 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            int r3 = 43 - r3
            int r7 = android.text.TextUtils.getTrimmedLength(r6)     // Catch:{ all -> 0x0439 }
            int r7 = r7 + 684
            int r8 = android.view.View.combineMeasuredStates(r11, r11)     // Catch:{ all -> 0x0439 }
            char r8 = (char) r8     // Catch:{ all -> 0x0439 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r8)     // Catch:{ all -> 0x0439 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0439 }
            java.lang.String r7 = "put"
            java.lang.reflect.Method r3 = r3.getMethod(r7, r13)     // Catch:{ all -> 0x0439 }
            java.lang.Object r3 = r3.invoke(r0, r13)     // Catch:{ all -> 0x0439 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0439 }
            r2.append(r3)
            java.lang.String r3 = "]"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 1
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch:{ all -> 0x0430 }
            r7[r11] = r2     // Catch:{ all -> 0x0430 }
            r2 = 48
            int r3 = android.text.TextUtils.lastIndexOf(r6, r2, r11)     // Catch:{ all -> 0x0430 }
            int r2 = 42 - r3
            int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0430 }
            int r3 = r3 >> 16
            int r3 = r3 + 10252
            int r8 = android.view.KeyEvent.keyCodeFromString(r6)     // Catch:{ all -> 0x0430 }
            char r8 = (char) r8     // Catch:{ all -> 0x0430 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r8)     // Catch:{ all -> 0x0430 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0430 }
            java.lang.String r3 = "getCode"
            r8 = 1
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x0430 }
            r8[r11] = r4     // Catch:{ all -> 0x0430 }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r8)     // Catch:{ all -> 0x0430 }
            r2.invoke(r13, r7)     // Catch:{ all -> 0x0430 }
            r19.getCustomFields()
            r19.isNeedRetry()
            r2 = 48
            int r3 = android.text.TextUtils.lastIndexOf(r6, r2, r11, r11)     // Catch:{ all -> 0x0427 }
            int r3 = r3 + 43
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0427 }
            byte r2 = (byte) r2     // Catch:{ all -> 0x0427 }
            int r2 = r2 + 685
            int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r14)     // Catch:{ all -> 0x0427 }
            char r4 = (char) r4     // Catch:{ all -> 0x0427 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r3, r2, r4)     // Catch:{ all -> 0x0427 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0427 }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r13)     // Catch:{ all -> 0x0427 }
            java.lang.Object r2 = r2.invoke(r0, r13)     // Catch:{ all -> 0x0427 }
            com.geocomply.client.Error r2 = (com.geocomply.client.Error) r2     // Catch:{ all -> 0x0427 }
            int r2 = r2.getCode()
            int r3 = android.view.Gravity.getAbsoluteGravity(r11, r11)     // Catch:{ all -> 0x041e }
            int r3 = 42 - r3
            r4 = 0
            float r5 = android.graphics.PointF.length(r4, r4)     // Catch:{ all -> 0x041e }
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            int r4 = 684 - r4
            int r5 = android.view.View.MeasureSpec.getSize(r11)     // Catch:{ all -> 0x041e }
            char r5 = (char) r5     // Catch:{ all -> 0x041e }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r5)     // Catch:{ all -> 0x041e }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x041e }
            java.lang.String r4 = "put"
            java.lang.reflect.Method r3 = r3.getMethod(r4, r13)     // Catch:{ all -> 0x041e }
            java.lang.Object r0 = r3.invoke(r0, r13)     // Catch:{ all -> 0x041e }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x041e }
            java.lang.String r3 = r1.isNeedRetry
            r1.CancelReason(r2, r0, r3)
            int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0415 }
            int r0 = r0 >> 16
            int r0 = 42 - r0
            r2 = 48
            int r2 = android.text.TextUtils.indexOf(r6, r2, r11, r11)     // Catch:{ all -> 0x0415 }
            int r2 = 9597 - r2
            r3 = 44261(0xace5, float:6.2023E-41)
            long r4 = android.widget.ExpandableListView.getPackedPositionForChild(r11, r11)     // Catch:{ all -> 0x0415 }
            int r6 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            int r6 = r6 + r3
            char r3 = (char) r6     // Catch:{ all -> 0x0415 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r2, r3)     // Catch:{ all -> 0x0415 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0415 }
            java.lang.String r2 = "DisabledBluetoothException"
            java.lang.reflect.Method r0 = r0.getMethod(r2, r13)     // Catch:{ all -> 0x0415 }
            r0.invoke(r13, r13)     // Catch:{ all -> 0x0415 }
            return
        L_0x0415:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x041d
            throw r2
        L_0x041d:
            throw r0
        L_0x041e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0426
            throw r2
        L_0x0426:
            throw r0
        L_0x0427:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x042f
            throw r2
        L_0x042f:
            throw r0
        L_0x0430:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0438
            throw r2
        L_0x0438:
            throw r0
        L_0x0439:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0441
            throw r2
        L_0x0441:
            throw r0
        L_0x0442:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x044a
            throw r2
        L_0x044a:
            throw r0
        L_0x044b:
            r1.put$41db9efe = r0
            r2 = 0
            float r3 = android.graphics.PointF.length(r2, r2)     // Catch:{ all -> 0x04d2 }
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            int r2 = 42 - r2
            int r3 = android.os.Process.getThreadPriority(r11)     // Catch:{ all -> 0x04d2 }
            int r3 = r3 + 20
            int r3 = r3 >> 6
            int r3 = 684 - r3
            int r4 = android.graphics.ImageFormat.getBitsPerPixel(r11)     // Catch:{ all -> 0x04d2 }
            r5 = 1
            int r4 = r4 + r5
            char r4 = (char) r4     // Catch:{ all -> 0x04d2 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ all -> 0x04d2 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x04d2 }
            java.lang.String r3 = "getBoolean"
            java.lang.reflect.Method r2 = r2.getMethod(r3, r13)     // Catch:{ all -> 0x04d2 }
            java.lang.Object r0 = r2.invoke(r0, r13)     // Catch:{ all -> 0x04d2 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x04d2 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x04d2 }
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x04c9 }
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ all -> 0x04c9 }
            r3[r11] = r0     // Catch:{ all -> 0x04c9 }
            r0 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r6, r0, r11, r11)     // Catch:{ all -> 0x04c9 }
            int r0 = 42 - r0
            int r2 = android.view.KeyEvent.getDeadChar(r11, r11)     // Catch:{ all -> 0x04c9 }
            int r2 = r2 + 10252
            int r4 = android.graphics.drawable.Drawable.resolveOpacity(r11, r11)     // Catch:{ all -> 0x04c9 }
            char r4 = (char) r4     // Catch:{ all -> 0x04c9 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r2, r4)     // Catch:{ all -> 0x04c9 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x04c9 }
            java.lang.String r2 = "BuildConfig"
            r4 = 1
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch:{ all -> 0x04c9 }
            java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x04c9 }
            r4[r11] = r5     // Catch:{ all -> 0x04c9 }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r4)     // Catch:{ all -> 0x04c9 }
            r0.invoke(r13, r3)     // Catch:{ all -> 0x04c9 }
            boolean r0 = CancelReason
            if (r0 == 0) goto L_0x04b5
            r0 = 3
            goto L_0x04b7
        L_0x04b5:
            r0 = 96
        L_0x04b7:
            r2 = 3
            if (r0 == r2) goto L_0x04bb
            goto L_0x04be
        L_0x04bb:
            r19.keySet()
        L_0x04be:
            int r0 = setReasonCode
            int r0 = r0 + 41
            int r2 = r0 % 128
            getGeolocationReason = r2
            r2 = 2
            int r0 = r0 % r2
            return
        L_0x04c9:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x04d1
            throw r2
        L_0x04d1:
            throw r0
        L_0x04d2:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x04da
            throw r2
        L_0x04da:
            throw r0
        L_0x04db:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x04e3
            throw r2
        L_0x04e3:
            throw r0
        L_0x04e4:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x04ec
            throw r2
        L_0x04ec:
            throw r0
        L_0x04ed:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x04f5
            throw r2
        L_0x04f5:
            throw r0
        L_0x04f6:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x04fe
            throw r2
        L_0x04fe:
            throw r0
        L_0x04ff:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0507
            throw r2
        L_0x0507:
            throw r0
        L_0x0508:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0510
            throw r2
        L_0x0510:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.CancelReason$21a627f7(java.lang.Object):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v22, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:101:?, code lost:
        r1.GeoComplyClient = ((java.lang.Integer) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.view.KeyEvent.getDeadChar(0, 0) + 35, 1008 - android.view.KeyEvent.normalizeMetaState(0), (char) android.view.View.resolveSize(0, 0))).getMethod("remove", (java.lang.Class[]) null).invoke(r1.toString$1db9d19d, (java.lang.Object[]) null)).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:?, code lost:
        r7 = new java.lang.Object[2];
        r7[1] = new java.lang.Object[]{r1.DependenciesNotFoundException, r1.EncryptRequestException};
        r7[0] = "setLicense valid: (configUrl:{0}, logEndpoint:{1}";
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(((byte) android.view.KeyEvent.getModifierMetaStateMask()) + 44, 10252 - android.text.TextUtils.indexOf("", ""), (char) (android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16))).getMethod("valueOf", new java.lang.Class[]{r3, r2}).invoke((java.lang.Object) null, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x02ec, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x02ed, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:?, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x02f2, code lost:
        if (r2 != null) goto L_0x02f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x02f4, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x02f5, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x02f6, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x02f7, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x02fb, code lost:
        if (r2 != null) goto L_0x02fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x02fd, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x02fe, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x02ff, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0300, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0304, code lost:
        if (r2 != null) goto L_0x0306;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0306, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0307, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0308, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0309, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x030d, code lost:
        if (r2 != null) goto L_0x030f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x030f, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0310, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0311, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0312, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x0316, code lost:
        if (r2 != null) goto L_0x0318;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0318, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0319, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x031a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x031b, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x031f, code lost:
        if (r2 != null) goto L_0x0321;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0321, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0322, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0323, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0324, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0328, code lost:
        if (r2 != null) goto L_0x032a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x032a, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x032b, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x032c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x032d, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0331, code lost:
        if (r2 != null) goto L_0x0333;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0333, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0334, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0087, code lost:
        if (((java.lang.Boolean) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.graphics.Color.argb(0, 0, 0, 0) + 35, 1008 - (android.graphics.PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (android.graphics.PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) android.text.TextUtils.getTrimmedLength(""))).getMethod("getCustomFields", (java.lang.Class[]) null).invoke(r1.toString$1db9d19d, (java.lang.Object[]) null)).booleanValue() != false) goto L_0x01c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x008b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008f, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0093, code lost:
        if (r2 != null) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0095, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0096, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0097, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0098, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x009c, code lost:
        if (r2 != null) goto L_0x009e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009e, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x009f, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0104, code lost:
        if ((((java.lang.Boolean) ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.view.ViewConfiguration.getScrollBarSize() >> 8) + 35, (android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 1007, (char) (android.view.ViewConfiguration.getPressedStateDuration() >> 16))).getMethod("getCustomFields", (java.lang.Class[]) null).invoke(r1.toString$1db9d19d, (java.lang.Object[]) null)).booleanValue()) != true) goto L_0x0106;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01ab, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01b0, code lost:
        if (r2 != null) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01b2, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01b3, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01b4, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01b5, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01b9, code lost:
        if (r2 != null) goto L_0x01bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01bb, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01bc, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01bd, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01be, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01c2, code lost:
        if (r2 != null) goto L_0x01c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01c4, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01c5, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:?, code lost:
        r1.DisabledIndoorGeolocationException = (java.lang.String) ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.graphics.PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (android.graphics.PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35, (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1007, (char) ((android.view.ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) - 1))).getMethod("put", (java.lang.Class[]) null).invoke(r1.toString$1db9d19d, (java.lang.Object[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:?, code lost:
        r1.DependenciesNotFoundException = (java.lang.String) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(83 - android.text.AndroidCharacter.getMirror('0'), 1008 - android.view.KeyEvent.keyCodeFromString(""), (char) (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16))).getMethod("getMessage", (java.lang.Class[]) null).invoke(r1.toString$1db9d19d, (java.lang.Object[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:?, code lost:
        r1.DisabledBluetoothException = (java.lang.String) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(34 - android.text.TextUtils.indexOf("", '0', 0), 1008 - (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) android.view.View.resolveSize(0, 0))).getMethod("ClientDeviceConfigListenerNotFoundException", (java.lang.Class[]) null).invoke(r1.toString$1db9d19d, (java.lang.Object[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:?, code lost:
        r1.EncryptRequestException = (java.lang.String) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(35 - (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16), android.os.Process.getGidForName("") + 1009, (char) android.text.TextUtils.indexOf("", "", 0))).getMethod("CustomFields", (java.lang.Class[]) null).invoke(r1.toString$1db9d19d, (java.lang.Object[]) null);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:10:0x002a, B:14:0x0059, B:17:0x0086, B:35:0x00a4, B:39:0x00d3, B:48:0x0120, B:52:0x0147, B:56:0x0170, B:79:0x01c8, B:84:0x01f9, B:89:0x0228, B:93:0x0251, B:98:0x0281, B:102:0x02b7] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void valueOf(java.lang.String r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            monitor-enter(r17)
            int r4 = setReasonCode     // Catch:{ all -> 0x0335 }
            int r4 = r4 + 121
            int r5 = r4 % 128
            getGeolocationReason = r5     // Catch:{ all -> 0x0335 }
            r5 = 2
            int r4 = r4 % r5
            r6 = 16
            if (r4 != 0) goto L_0x001a
            r4 = 61
            goto L_0x001c
        L_0x001a:
            r4 = 16
        L_0x001c:
            r7 = 0
            r9 = 48
            r10 = 0
            r11 = 1
            r12 = 0
            r13 = 0
            if (r4 == r6) goto L_0x00a0
            r1.init = r0     // Catch:{ all -> 0x0335 }
            java.lang.Object r4 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            java.lang.Object[] r14 = new java.lang.Object[r11]     // Catch:{ all -> 0x0097 }
            r14[r13] = r0     // Catch:{ all -> 0x0097 }
            int r0 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0097 }
            int r0 = r0 >> r6
            int r0 = 35 - r0
            java.lang.String r15 = ""
            int r15 = android.text.TextUtils.lastIndexOf(r15, r9, r13, r13)     // Catch:{ all -> 0x0097 }
            int r15 = r15 + 1009
            int r16 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0097 }
            int r9 = r16 >> 16
            char r9 = (char) r9     // Catch:{ all -> 0x0097 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r15, r9)     // Catch:{ all -> 0x0097 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0097 }
            java.lang.String r9 = "values"
            java.lang.Class[] r15 = new java.lang.Class[r11]     // Catch:{ all -> 0x0097 }
            r15[r13] = r3     // Catch:{ all -> 0x0097 }
            java.lang.reflect.Method r0 = r0.getMethod(r9, r15)     // Catch:{ all -> 0x0097 }
            r0.invoke(r4, r14)     // Catch:{ all -> 0x0097 }
            java.lang.Object r0 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            int r4 = android.graphics.Color.argb(r13, r13, r13, r13)     // Catch:{ all -> 0x008e }
            int r4 = r4 + 35
            float r9 = android.graphics.PointF.length(r10, r10)     // Catch:{ all -> 0x008e }
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            int r9 = 1008 - r9
            java.lang.String r14 = ""
            int r14 = android.text.TextUtils.getTrimmedLength(r14)     // Catch:{ all -> 0x008e }
            char r14 = (char) r14     // Catch:{ all -> 0x008e }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r9, r14)     // Catch:{ all -> 0x008e }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x008e }
            java.lang.String r9 = "getCustomFields"
            java.lang.reflect.Method r4 = r4.getMethod(r9, r12)     // Catch:{ all -> 0x008e }
            java.lang.Object r0 = r4.invoke(r0, r12)     // Catch:{ all -> 0x008e }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x008e }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x008e }
            r4 = 39
            int r4 = r4 / r13
            if (r0 == 0) goto L_0x0106
            goto L_0x01c6
        L_0x008b:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x008e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x0096
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x0096:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x0097:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x009f
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x009f:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x00a0:
            r1.init = r0     // Catch:{ all -> 0x0335 }
            java.lang.Object r4 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            java.lang.Object[] r9 = new java.lang.Object[r11]     // Catch:{ all -> 0x032c }
            r9[r13] = r0     // Catch:{ all -> 0x032c }
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x032c }
            int r0 = r0 >> r6
            int r0 = 35 - r0
            float r14 = android.graphics.PointF.length(r10, r10)     // Catch:{ all -> 0x032c }
            int r14 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            int r14 = 1008 - r14
            float r15 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x032c }
            int r15 = (r15 > r10 ? 1 : (r15 == r10 ? 0 : -1))
            char r15 = (char) r15     // Catch:{ all -> 0x032c }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r14, r15)     // Catch:{ all -> 0x032c }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x032c }
            java.lang.String r14 = "values"
            java.lang.Class[] r15 = new java.lang.Class[r11]     // Catch:{ all -> 0x032c }
            r15[r13] = r3     // Catch:{ all -> 0x032c }
            java.lang.reflect.Method r0 = r0.getMethod(r14, r15)     // Catch:{ all -> 0x032c }
            r0.invoke(r4, r9)     // Catch:{ all -> 0x032c }
            java.lang.Object r0 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            int r4 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0323 }
            int r4 = r4 >> 8
            int r4 = r4 + 35
            long r14 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0323 }
            int r9 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            int r9 = r9 + 1007
            int r14 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0323 }
            int r14 = r14 >> r6
            char r14 = (char) r14     // Catch:{ all -> 0x0323 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r9, r14)     // Catch:{ all -> 0x0323 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0323 }
            java.lang.String r9 = "getCustomFields"
            java.lang.reflect.Method r4 = r4.getMethod(r9, r12)     // Catch:{ all -> 0x0323 }
            java.lang.Object r0 = r4.invoke(r0, r12)     // Catch:{ all -> 0x0323 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0323 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0323 }
            if (r0 == 0) goto L_0x0103
            r0 = 1
            goto L_0x0104
        L_0x0103:
            r0 = 0
        L_0x0104:
            if (r0 == r11) goto L_0x01c6
        L_0x0106:
            java.lang.String r0 = ""
            r1.DisabledIndoorGeolocationException = r0     // Catch:{ all -> 0x0335 }
            java.lang.String r0 = ""
            r1.DependenciesNotFoundException = r0     // Catch:{ all -> 0x0335 }
            java.lang.String r0 = ""
            r1.DisabledBluetoothException = r0     // Catch:{ all -> 0x0335 }
            java.lang.String r0 = ""
            r1.EncryptRequestException = r0     // Catch:{ all -> 0x0335 }
            r0 = 30000(0x7530, float:4.2039E-41)
            r1.GeoComplyClient = r0     // Catch:{ all -> 0x0335 }
            java.lang.String r0 = "The license string is invalid. Details: err_code=[{0}], err_msg=[{1}]"
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x0335 }
            java.lang.Object r9 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            int r10 = android.view.View.getDefaultSize(r13, r13)     // Catch:{ all -> 0x01bd }
            int r10 = r10 + 35
            int r14 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x01bd }
            byte r14 = (byte) r14     // Catch:{ all -> 0x01bd }
            int r14 = 1007 - r14
            int r15 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x01bd }
            int r15 = r15 >> r6
            char r15 = (char) r15     // Catch:{ all -> 0x01bd }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r14, r15)     // Catch:{ all -> 0x01bd }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x01bd }
            java.lang.String r14 = "values"
            java.lang.reflect.Method r10 = r10.getMethod(r14, r12)     // Catch:{ all -> 0x01bd }
            java.lang.Object r9 = r10.invoke(r9, r12)     // Catch:{ all -> 0x01bd }
            r4[r13] = r9     // Catch:{ all -> 0x0335 }
            java.lang.Object r9 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            int r10 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x01b4 }
            int r6 = r10 >> 16
            int r6 = r6 + 35
            int r10 = android.os.Process.myTid()     // Catch:{ all -> 0x01b4 }
            int r10 = r10 >> 22
            int r10 = r10 + 1008
            long r14 = android.widget.ExpandableListView.getPackedPositionForGroup(r13)     // Catch:{ all -> 0x01b4 }
            int r13 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            char r7 = (char) r13     // Catch:{ all -> 0x01b4 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r10, r7)     // Catch:{ all -> 0x01b4 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x01b4 }
            java.lang.String r7 = "valueOf"
            java.lang.reflect.Method r6 = r6.getMethod(r7, r12)     // Catch:{ all -> 0x01b4 }
            java.lang.Object r6 = r6.invoke(r9, r12)     // Catch:{ all -> 0x01b4 }
            r4[r11] = r6     // Catch:{ all -> 0x0335 }
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x01ab }
            r6[r11] = r4     // Catch:{ all -> 0x01ab }
            r4 = 0
            r6[r4] = r0     // Catch:{ all -> 0x01ab }
            int r0 = android.graphics.ImageFormat.getBitsPerPixel(r4)     // Catch:{ all -> 0x01ab }
            int r0 = r0 + 44
            int r7 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x01ab }
            int r7 = 10252 - r7
            java.lang.String r8 = ""
            int r8 = android.text.TextUtils.getOffsetAfter(r8, r4)     // Catch:{ all -> 0x01ab }
            char r4 = (char) r8     // Catch:{ all -> 0x01ab }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r4)     // Catch:{ all -> 0x01ab }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01ab }
            java.lang.String r4 = "values"
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x01ab }
            r8 = 0
            r7[r8] = r3     // Catch:{ all -> 0x01ab }
            r7[r11] = r2     // Catch:{ all -> 0x01ab }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r7)     // Catch:{ all -> 0x01ab }
            r0.invoke(r12, r6)     // Catch:{ all -> 0x01ab }
            int r0 = getGeolocationReason     // Catch:{ all -> 0x0335 }
            int r0 = r0 + 53
            int r2 = r0 % 128
            setReasonCode = r2     // Catch:{ all -> 0x0335 }
            int r0 = r0 % r5
            monitor-exit(r17)
            return
        L_0x01ab:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x01b3
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x01b3:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x01b4:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x01bc
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x01bc:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x01bd:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x01c5
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x01c5:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x01c6:
            java.lang.Object r0 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            float r4 = android.graphics.PointF.length(r10, r10)     // Catch:{ all -> 0x031a }
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            int r4 = r4 + 35
            float r9 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x031a }
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            int r9 = r9 + 1007
            long r13 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x031a }
            int r15 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            int r15 = r15 + -1
            char r7 = (char) r15     // Catch:{ all -> 0x031a }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r9, r7)     // Catch:{ all -> 0x031a }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x031a }
            java.lang.String r7 = "put"
            java.lang.reflect.Method r4 = r4.getMethod(r7, r12)     // Catch:{ all -> 0x031a }
            java.lang.Object r0 = r4.invoke(r0, r12)     // Catch:{ all -> 0x031a }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x031a }
            r1.DisabledIndoorGeolocationException = r0     // Catch:{ all -> 0x0335 }
            java.lang.Object r0 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            r4 = 48
            char r7 = android.text.AndroidCharacter.getMirror(r4)     // Catch:{ all -> 0x0311 }
            int r4 = 83 - r7
            java.lang.String r7 = ""
            int r7 = android.view.KeyEvent.keyCodeFromString(r7)     // Catch:{ all -> 0x0311 }
            int r7 = 1008 - r7
            int r8 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0311 }
            int r8 = r8 >> r6
            char r8 = (char) r8     // Catch:{ all -> 0x0311 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r8)     // Catch:{ all -> 0x0311 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0311 }
            java.lang.String r7 = "getMessage"
            java.lang.reflect.Method r4 = r4.getMethod(r7, r12)     // Catch:{ all -> 0x0311 }
            java.lang.Object r0 = r4.invoke(r0, r12)     // Catch:{ all -> 0x0311 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0311 }
            r1.DependenciesNotFoundException = r0     // Catch:{ all -> 0x0335 }
            java.lang.Object r0 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            java.lang.String r4 = ""
            r7 = 48
            r8 = 0
            int r4 = android.text.TextUtils.indexOf(r4, r7, r8)     // Catch:{ all -> 0x0308 }
            int r4 = 34 - r4
            float r7 = android.util.TypedValue.complexToFloat(r8)     // Catch:{ all -> 0x0308 }
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            int r7 = 1008 - r7
            int r9 = android.view.View.resolveSize(r8, r8)     // Catch:{ all -> 0x0308 }
            char r8 = (char) r9     // Catch:{ all -> 0x0308 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r8)     // Catch:{ all -> 0x0308 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0308 }
            java.lang.String r7 = "ClientDeviceConfigListenerNotFoundException"
            java.lang.reflect.Method r4 = r4.getMethod(r7, r12)     // Catch:{ all -> 0x0308 }
            java.lang.Object r0 = r4.invoke(r0, r12)     // Catch:{ all -> 0x0308 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0308 }
            r1.DisabledBluetoothException = r0     // Catch:{ all -> 0x0335 }
            java.lang.Object r0 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x02ff }
            int r4 = r4 >> r6
            int r4 = 35 - r4
            java.lang.String r7 = ""
            int r7 = android.os.Process.getGidForName(r7)     // Catch:{ all -> 0x02ff }
            int r7 = r7 + 1009
            java.lang.String r8 = ""
            java.lang.String r9 = ""
            r10 = 0
            int r8 = android.text.TextUtils.indexOf(r8, r9, r10)     // Catch:{ all -> 0x02ff }
            char r8 = (char) r8     // Catch:{ all -> 0x02ff }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r8)     // Catch:{ all -> 0x02ff }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x02ff }
            java.lang.String r7 = "CustomFields"
            java.lang.reflect.Method r4 = r4.getMethod(r7, r12)     // Catch:{ all -> 0x02ff }
            java.lang.Object r0 = r4.invoke(r0, r12)     // Catch:{ all -> 0x02ff }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x02ff }
            r1.EncryptRequestException = r0     // Catch:{ all -> 0x0335 }
            java.lang.Object r0 = r1.toString$1db9d19d     // Catch:{ all -> 0x0335 }
            r4 = 0
            int r7 = android.view.KeyEvent.getDeadChar(r4, r4)     // Catch:{ all -> 0x02f6 }
            int r7 = r7 + 35
            int r8 = android.view.KeyEvent.normalizeMetaState(r4)     // Catch:{ all -> 0x02f6 }
            int r8 = 1008 - r8
            int r9 = android.view.View.resolveSize(r4, r4)     // Catch:{ all -> 0x02f6 }
            char r4 = (char) r9     // Catch:{ all -> 0x02f6 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r7, r8, r4)     // Catch:{ all -> 0x02f6 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x02f6 }
            java.lang.String r7 = "remove"
            java.lang.reflect.Method r4 = r4.getMethod(r7, r12)     // Catch:{ all -> 0x02f6 }
            java.lang.Object r0 = r4.invoke(r0, r12)     // Catch:{ all -> 0x02f6 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x02f6 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x02f6 }
            r1.GeoComplyClient = r0     // Catch:{ all -> 0x0335 }
            java.lang.String r0 = "setLicense valid: (configUrl:{0}, logEndpoint:{1}"
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x0335 }
            java.lang.String r7 = r1.DependenciesNotFoundException     // Catch:{ all -> 0x0335 }
            r8 = 0
            r4[r8] = r7     // Catch:{ all -> 0x0335 }
            java.lang.String r7 = r1.EncryptRequestException     // Catch:{ all -> 0x0335 }
            r4[r11] = r7     // Catch:{ all -> 0x0335 }
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x02ed }
            r7[r11] = r4     // Catch:{ all -> 0x02ed }
            r7[r8] = r0     // Catch:{ all -> 0x02ed }
            int r0 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x02ed }
            byte r0 = (byte) r0     // Catch:{ all -> 0x02ed }
            int r0 = r0 + 44
            java.lang.String r4 = ""
            java.lang.String r8 = ""
            int r4 = android.text.TextUtils.indexOf(r4, r8)     // Catch:{ all -> 0x02ed }
            int r4 = 10252 - r4
            int r8 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x02ed }
            int r6 = r8 >> 16
            char r6 = (char) r6     // Catch:{ all -> 0x02ed }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r6)     // Catch:{ all -> 0x02ed }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02ed }
            java.lang.String r4 = "valueOf"
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x02ed }
            r6 = 0
            r5[r6] = r3     // Catch:{ all -> 0x02ed }
            r5[r11] = r2     // Catch:{ all -> 0x02ed }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r5)     // Catch:{ all -> 0x02ed }
            r0.invoke(r12, r7)     // Catch:{ all -> 0x02ed }
            monitor-exit(r17)
            return
        L_0x02ed:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x02f5
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x02f5:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x02f6:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x02fe
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x02fe:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x02ff:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x0307
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x0307:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x0308:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x0310
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x0310:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x0311:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x0319
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x0319:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x031a:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x0322
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x0322:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x0323:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x032b
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x032b:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x032c:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0335 }
            if (r2 == 0) goto L_0x0334
            throw r2     // Catch:{ all -> 0x0335 }
        L_0x0334:
            throw r0     // Catch:{ all -> 0x0335 }
        L_0x0335:
            r0 = move-exception
            monitor-exit(r17)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.valueOf(java.lang.String):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0067, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r0 = r9.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006c, code lost:
        if (r0 != null) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006e, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006f, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f0, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        r0 = r9.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00f5, code lost:
        if (r0 != null) goto L_0x00f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00f7, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00f8, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f9, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00fa, code lost:
        r0 = r9.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00fe, code lost:
        if (r0 != null) goto L_0x0100;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0100, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0101, code lost:
        throw r9;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:15:0x0034, B:27:0x0074, B:31:0x00ba] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void values(com.geocomply.client.GeoComplyClientIpChangeListener r9) {
        /*
            r8 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            monitor-enter(r8)
            int r1 = getGeolocationReason     // Catch:{ all -> 0x010a }
            int r1 = r1 + 113
            int r2 = r1 % 128
            setReasonCode = r2     // Catch:{ all -> 0x010a }
            int r1 = r1 % 2
            r2 = 61
            if (r1 == 0) goto L_0x0014
            r1 = 61
            goto L_0x0015
        L_0x0014:
            r1 = 5
        L_0x0015:
            r3 = 0
            if (r1 == r2) goto L_0x0102
            com.geocomply.client.setData r1 = r8.clear     // Catch:{ all -> 0x010a }
            r1.values((com.geocomply.client.GeoComplyClientIpChangeListener) r9)     // Catch:{ all -> 0x010a }
            boolean r9 = CancelReason     // Catch:{ all -> 0x010a }
            r1 = 1
            r2 = 0
            if (r9 == 0) goto L_0x0025
            r9 = 0
            goto L_0x0026
        L_0x0025:
            r9 = 1
        L_0x0026:
            if (r9 == r1) goto L_0x0070
            int r9 = getGeolocationReason     // Catch:{ all -> 0x010a }
            int r9 = r9 + 43
            int r4 = r9 % 128
            setReasonCode = r4     // Catch:{ all -> 0x010a }
            int r9 = r9 % 2
            java.lang.String r9 = "startDetection, MyIP service has been already started"
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x0067 }
            r4[r2] = r9     // Catch:{ all -> 0x0067 }
            r9 = -16777173(0xffffffffff00002b, float:-1.7014206E38)
            int r5 = android.graphics.Color.rgb(r2, r2, r2)     // Catch:{ all -> 0x0067 }
            int r9 = r9 - r5
            java.lang.String r5 = ""
            r6 = 48
            int r5 = android.text.TextUtils.indexOf(r5, r6)     // Catch:{ all -> 0x0067 }
            int r5 = 10251 - r5
            float r6 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0067 }
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            char r6 = (char) r6     // Catch:{ all -> 0x0067 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r5, r6)     // Catch:{ all -> 0x0067 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0067 }
            java.lang.String r5 = "getCode"
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch:{ all -> 0x0067 }
            r1[r2] = r0     // Catch:{ all -> 0x0067 }
            java.lang.reflect.Method r9 = r9.getMethod(r5, r1)     // Catch:{ all -> 0x0067 }
            r9.invoke(r3, r4)     // Catch:{ all -> 0x0067 }
            monitor-exit(r8)
            return
        L_0x0067:
            r9 = move-exception
            java.lang.Throwable r0 = r9.getCause()     // Catch:{ all -> 0x010a }
            if (r0 == 0) goto L_0x006f
            throw r0     // Catch:{ all -> 0x010a }
        L_0x006f:
            throw r9     // Catch:{ all -> 0x010a }
        L_0x0070:
            CancelReason = r1     // Catch:{ all -> 0x010a }
            java.lang.String r9 = ""
            int r9 = android.text.TextUtils.getOffsetAfter(r9, r2)     // Catch:{ all -> 0x00f9 }
            int r9 = r9 + 43
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)     // Catch:{ all -> 0x00f9 }
            int r4 = r4 + 10252
            java.lang.String r5 = ""
            int r5 = android.text.TextUtils.getOffsetBefore(r5, r2)     // Catch:{ all -> 0x00f9 }
            char r5 = (char) r5     // Catch:{ all -> 0x00f9 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r4, r5)     // Catch:{ all -> 0x00f9 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x00f9 }
            java.lang.String r4 = "values"
            java.lang.reflect.Method r9 = r9.getMethod(r4, r3)     // Catch:{ all -> 0x00f9 }
            r9.invoke(r3, r3)     // Catch:{ all -> 0x00f9 }
            com.geocomply.client.setData r9 = r8.clear     // Catch:{ all -> 0x010a }
            java.lang.String r4 = r8.fromCode()     // Catch:{ all -> 0x010a }
            java.lang.String r5 = r8.ClientDeviceConfigListenerNotFoundException()     // Catch:{ all -> 0x010a }
            java.lang.String r6 = r8.CustomFields()     // Catch:{ all -> 0x010a }
            java.lang.String r9 = r9.CancelReason(r4, r5, r6)     // Catch:{ all -> 0x010a }
            r8.isNeedRetry = r9     // Catch:{ all -> 0x010a }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x010a }
            java.lang.String r4 = "Start MyIP detection - "
            r9.<init>(r4)     // Catch:{ all -> 0x010a }
            java.lang.String r4 = r8.isNeedRetry     // Catch:{ all -> 0x010a }
            r9.append(r4)     // Catch:{ all -> 0x010a }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x010a }
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x00f0 }
            r4[r2] = r9     // Catch:{ all -> 0x00f0 }
            int r9 = android.os.Process.myTid()     // Catch:{ all -> 0x00f0 }
            int r9 = r9 >> 22
            int r9 = 43 - r9
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x00f0 }
            int r5 = r5 >> 16
            int r5 = 10252 - r5
            java.lang.String r6 = ""
            int r6 = android.view.KeyEvent.keyCodeFromString(r6)     // Catch:{ all -> 0x00f0 }
            char r6 = (char) r6     // Catch:{ all -> 0x00f0 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r5, r6)     // Catch:{ all -> 0x00f0 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x00f0 }
            java.lang.String r5 = "getCode"
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch:{ all -> 0x00f0 }
            r1[r2] = r0     // Catch:{ all -> 0x00f0 }
            java.lang.reflect.Method r9 = r9.getMethod(r5, r1)     // Catch:{ all -> 0x00f0 }
            r9.invoke(r3, r4)     // Catch:{ all -> 0x00f0 }
            r8.DisabledBluetoothException()     // Catch:{ all -> 0x010a }
            r8.CancelReason()     // Catch:{ all -> 0x010a }
            monitor-exit(r8)
            return
        L_0x00f0:
            r9 = move-exception
            java.lang.Throwable r0 = r9.getCause()     // Catch:{ all -> 0x010a }
            if (r0 == 0) goto L_0x00f8
            throw r0     // Catch:{ all -> 0x010a }
        L_0x00f8:
            throw r9     // Catch:{ all -> 0x010a }
        L_0x00f9:
            r9 = move-exception
            java.lang.Throwable r0 = r9.getCause()     // Catch:{ all -> 0x010a }
            if (r0 == 0) goto L_0x0101
            throw r0     // Catch:{ all -> 0x010a }
        L_0x0101:
            throw r9     // Catch:{ all -> 0x010a }
        L_0x0102:
            com.geocomply.client.setData r0 = r8.clear     // Catch:{ all -> 0x010a }
            r0.values((com.geocomply.client.GeoComplyClientIpChangeListener) r9)     // Catch:{ all -> 0x010a }
            throw r3     // Catch:{ all -> 0x0108 }
        L_0x0108:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x010a }
        L_0x010a:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.values(com.geocomply.client.GeoComplyClientIpChangeListener):void");
    }

    private void ClientDeviceConfigListenerNotFoundException(String str) {
        String str2;
        Throwable cause;
        int i10;
        String str3 = str;
        int i11 = setReasonCode + 105;
        getGeolocationReason = i11 % 128;
        int i12 = i11 % 2;
        Object[] objArr = new Object[1];
        valueOf(false, "\u0017￾\u0001\n\u000b\f\u0017\u0001\bￜￜￜ\u0005\u0011\u0001\b", 16 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 219 - (Process.myTid() >> 22), TextUtils.lastIndexOf("", '0') + 12, objArr);
        if ((((String) objArr[0]).intern().equals(str3) ? 0 : '\\') != '\\') {
            Object[] objArr2 = new Object[8];
            objArr2[0] = str3;
            objArr2[1] = DependenciesNotFoundException();
            objArr2[2] = Long.valueOf(this.setUserPhoneNumber);
            objArr2[3] = this.setData;
            objArr2[4] = this.values;
            objArr2[5] = Integer.valueOf(this.getCode);
            objArr2[6] = Float.valueOf(this.valueOf);
            try {
                objArr2[7] = ((Class) getCode.CancelReason(61 - TextUtils.indexOf("", '0'), TextUtils.indexOf("", "", 0) + 11027, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 30574))).getMethod("BuildConfig", new Class[]{Long.TYPE}).invoke((Object) null, new Object[]{Long.valueOf(System.currentTimeMillis())});
                str2 = String.format("%s, cache_ip:%s, cache_ts:%s, cache_request_id:%s, host:%s, ping:%s, timeout:%s, date:%s", objArr2);
                int i13 = getGeolocationReason + 75;
                setReasonCode = i13 % 128;
                int i14 = i13 % 2;
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th2;
            }
        } else {
            Object[] objArr3 = new Object[1];
            valueOf(true, "￻\u0002�\u0019\t\b\u0019\n\u0003\u0013\u0007￞￞￞￿\u0001\b", Color.argb(0, 0, 0, 0) + 17, TextUtils.indexOf("", '0', 0) + f.SDK_ASSET_ICON_QUESTION_VALUE, TextUtils.indexOf("", "", 0) + 12, objArr3);
            if (((String) objArr3[0]).intern().equals(str3)) {
                Object[] objArr4 = new Object[9];
                objArr4[0] = str3;
                objArr4[1] = DependenciesNotFoundException();
                objArr4[2] = Long.valueOf(this.setUserPhoneNumber);
                objArr4[3] = this.setData;
                objArr4[4] = this.isNeedRetry;
                objArr4[5] = this.values;
                objArr4[6] = Integer.valueOf(this.getCode);
                objArr4[7] = Float.valueOf(this.valueOf);
                try {
                    objArr4[8] = ((Class) getCode.CancelReason(62 - (Process.myPid() >> 22), 11027 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (30574 - (ViewConfiguration.getJumpTapTimeout() >> 16)))).getMethod("BuildConfig", new Class[]{Long.TYPE}).invoke((Object) null, new Object[]{Long.valueOf(System.currentTimeMillis())});
                    str2 = String.format("%s, cache_ip:%s, cache_ts:%s, cache_request_id:%s, request_id:%s, host:%s, ping:%s, timeout:%s, date:%s", objArr4);
                } catch (Throwable th3) {
                    Throwable cause3 = th3.getCause();
                    if (cause3 != null) {
                        throw cause3;
                    }
                    throw th3;
                }
            } else {
                Object[] objArr5 = new Object[1];
                valueOf(true, "￢\t\u0001￿\u001d\u000e\u0007\u0017\u000b￢￢", View.combineMeasuredStates(0, 0) + 11, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + f.SDK_ASSET_ICON_PAUSE_VALUE, TextUtils.getCapsMode("", 0, 0) + 10, objArr5);
                if (!((String) objArr5[0]).intern().equals(str3)) {
                    Object[] objArr6 = new Object[1];
                    valueOf(false, "��￿\r\r￞￞￞\u0007\u0013\u0003\n\u0019\r\u000f", (ViewConfiguration.getTapTimeout() >> 16) + 15, View.resolveSize(0, 0) + f.SDK_ASSET_ICON_PROGRESS_VALUE, Color.alpha(0) + 7, objArr6);
                    if (((String) objArr6[0]).intern().equals(str3)) {
                        Object[] objArr7 = new Object[11];
                        objArr7[0] = str3;
                        objArr7[1] = DependenciesNotFoundException();
                        objArr7[2] = Long.valueOf(this.setUserPhoneNumber);
                        objArr7[3] = this.setData;
                        objArr7[4] = setData();
                        objArr7[5] = Long.valueOf(System.currentTimeMillis());
                        objArr7[6] = this.isNeedRetry;
                        objArr7[7] = this.values;
                        objArr7[8] = Integer.valueOf(this.getCode);
                        objArr7[9] = Float.valueOf(this.valueOf);
                        try {
                            objArr7[10] = ((Class) getCode.CancelReason(61 - ImageFormat.getBitsPerPixel(0), 11027 - TextUtils.indexOf("", "", 0), (char) (Color.green(0) + 30574))).getMethod("BuildConfig", new Class[]{Long.TYPE}).invoke((Object) null, new Object[]{Long.valueOf(System.currentTimeMillis())});
                            str2 = String.format("%s, cache_ip:%s, cache_ts:%s, cache_request_id:%s, new_ip:%s, new_ts:%s, request_id:%s, host:%s, ping:%s, timeout:%s, date:%s", objArr7);
                        } catch (Throwable th4) {
                            Throwable cause4 = th4.getCause();
                            if (cause4 != null) {
                                throw cause4;
                            }
                            throw th4;
                        }
                    } else {
                        Object[] objArr8 = new Object[1];
                        valueOf(false, "\t\u0018\u000b\u000e\u0007\u0007\u0002\u0007\u0000￝￝￝\u0006\u0012\u0002", View.combineMeasuredStates(0, 0) + 15, 218 - Color.green(0), 12 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), objArr8);
                        if (((String) objArr8[0]).intern().equals(str3)) {
                            Object[] objArr9 = new Object[3];
                            objArr9[0] = str3;
                            if ((CancelReason ? '-' : 28) != 28) {
                                int i15 = getGeolocationReason + 119;
                                setReasonCode = i15 % 128;
                                int i16 = i15 % 2;
                                i10 = 1;
                            } else {
                                i10 = 0;
                            }
                            objArr9[1] = Integer.valueOf(i10);
                            try {
                                objArr9[2] = ((Class) getCode.CancelReason((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 61, 11026 - TextUtils.indexOf("", '0', 0), (char) (30574 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))))).getMethod("BuildConfig", new Class[]{Long.TYPE}).invoke((Object) null, new Object[]{Long.valueOf(System.currentTimeMillis())});
                                str2 = String.format("%s, is_running:%s, date:%s", objArr9);
                            } catch (Throwable th5) {
                                Throwable cause5 = th5.getCause();
                                if (cause5 != null) {
                                    throw cause5;
                                }
                                throw th5;
                            }
                        } else {
                            str2 = "logAndSendAutoTestMessage";
                        }
                    }
                } else {
                    Object[] objArr10 = new Object[8];
                    objArr10[0] = str3;
                    objArr10[1] = DependenciesNotFoundException();
                    objArr10[2] = Long.valueOf(this.setUserPhoneNumber);
                    objArr10[3] = this.setData;
                    objArr10[4] = this.values;
                    objArr10[5] = Integer.valueOf(this.getCode);
                    objArr10[6] = Float.valueOf(this.valueOf);
                    try {
                        objArr10[7] = ((Class) getCode.CancelReason(61 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 11027, (char) (Color.red(0) + 30574))).getMethod("BuildConfig", new Class[]{Long.TYPE}).invoke((Object) null, new Object[]{Long.valueOf(System.currentTimeMillis())});
                        str2 = String.format("%s, cache_ip:%s, cache_ts:%s, cache_request_id:%s, host:%s, ping:%s, timeout:%s, date:%s", objArr10);
                    } catch (Throwable th6) {
                        Throwable cause6 = th6.getCause();
                        if (cause6 != null) {
                            throw cause6;
                        }
                        throw th6;
                    }
                }
            }
        }
        try {
            ((Class) getCode.CancelReason(43 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 10252, (char) View.MeasureSpec.getSize(0))).getMethod("getCode", new Class[]{String.class}).invoke((Object) null, new Object[]{str2});
            try {
                ((Class) getCode.CancelReason(62 - TextUtils.getTrimmedLength(""), -16766189 - Color.rgb(0, 0, 0), (char) (View.MeasureSpec.getSize(0) + 30574))).getMethod("getCustomFields", new Class[]{String.class}).invoke((Object) null, new Object[]{str2});
            } catch (Throwable th7) {
                if (cause != null) {
                    throw cause;
                }
                throw th7;
            }
        } finally {
            cause = th7.getCause();
            if (cause != null) {
                throw cause;
            }
        }
    }

    private synchronized void fromCode(String str) {
        int i10 = setReasonCode + 49;
        int i11 = i10 % 128;
        getGeolocationReason = i11;
        int i12 = i10 % 2;
        this.keySet = str;
        int i13 = i11 + 83;
        setReasonCode = i13 % 128;
        int i14 = i13 % 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00ac, code lost:
        if (android.text.TextUtils.isEmpty(r3) != false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00eb, code lost:
        r1 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00f1, code lost:
        if (r3.equals(r0) != false) goto L_0x0109;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00f3, code lost:
        r0 = setReasonCode + 37;
        getGeolocationReason = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00fe, code lost:
        if ((r0 % 2) != 0) goto L_0x0103;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0100, code lost:
        r0 = 15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0103, code lost:
        r0 = 'X';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0105, code lost:
        if (r0 == 'X') goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0107, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0109, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0064, code lost:
        if ((android.text.TextUtils.isEmpty(r3) ? ' ' : 21) != 21) goto L_0x00ae;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean getCode(java.lang.String r18) {
        /*
            r17 = this;
            r0 = r18
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            int r3 = getGeolocationReason
            int r3 = r3 + 35
            int r4 = r3 % 128
            setReasonCode = r4
            r4 = 2
            int r3 = r3 % r4
            java.lang.String r5 = "valueOf"
            java.lang.String r6 = "isIpAddressChanged, new_ip:{0}, cached_ip:{1}"
            r7 = 0
            java.lang.String r8 = ""
            r9 = 1
            r10 = 0
            if (r3 == 0) goto L_0x0070
            java.lang.String r3 = r17.DependenciesNotFoundException()
            r11 = 5
            java.lang.Object[] r11 = new java.lang.Object[r11]
            r11[r10] = r0
            r11[r10] = r3
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x0067 }
            r12[r9] = r11     // Catch:{ all -> 0x0067 }
            r12[r10] = r6     // Catch:{ all -> 0x0067 }
            float r6 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0067 }
            r11 = 0
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            int r6 = 44 - r6
            long r13 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0067 }
            r15 = -1
            int r11 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            int r11 = r11 + 10251
            int r13 = android.text.TextUtils.getTrimmedLength(r8)     // Catch:{ all -> 0x0067 }
            char r13 = (char) r13     // Catch:{ all -> 0x0067 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r11, r13)     // Catch:{ all -> 0x0067 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0067 }
            java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch:{ all -> 0x0067 }
            r11[r10] = r2     // Catch:{ all -> 0x0067 }
            r11[r9] = r1     // Catch:{ all -> 0x0067 }
            java.lang.reflect.Method r1 = r6.getMethod(r5, r11)     // Catch:{ all -> 0x0067 }
            r1.invoke(r7, r12)     // Catch:{ all -> 0x0067 }
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            r2 = 21
            if (r1 == 0) goto L_0x0062
            r1 = 32
            goto L_0x0064
        L_0x0062:
            r1 = 21
        L_0x0064:
            if (r1 == r2) goto L_0x00eb
            goto L_0x00ae
        L_0x0067:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x006f
            throw r1
        L_0x006f:
            throw r0
        L_0x0070:
            java.lang.String r3 = r17.DependenciesNotFoundException()
            java.lang.Object[] r11 = new java.lang.Object[r4]
            r11[r10] = r0
            r11[r9] = r3
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x010a }
            r12[r9] = r11     // Catch:{ all -> 0x010a }
            r12[r10] = r6     // Catch:{ all -> 0x010a }
            int r6 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x010a }
            int r6 = r6 >> 16
            int r6 = 43 - r6
            int r11 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x010a }
            int r11 = r11 >> 16
            int r11 = r11 + 10252
            int r13 = android.text.TextUtils.indexOf(r8, r8)     // Catch:{ all -> 0x010a }
            char r13 = (char) r13     // Catch:{ all -> 0x010a }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r11, r13)     // Catch:{ all -> 0x010a }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x010a }
            java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch:{ all -> 0x010a }
            r11[r10] = r2     // Catch:{ all -> 0x010a }
            r11[r9] = r1     // Catch:{ all -> 0x010a }
            java.lang.reflect.Method r1 = r6.getMethod(r5, r11)     // Catch:{ all -> 0x010a }
            r1.invoke(r7, r12)     // Catch:{ all -> 0x010a }
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 == 0) goto L_0x00eb
        L_0x00ae:
            r17.getMessage(r18)
            r11 = 0
            int r0 = android.view.View.resolveSize(r10, r10)
            int r13 = r0 + 16
            int r0 = android.view.ViewConfiguration.getScrollBarSize()
            int r0 = r0 >> 8
            int r14 = r0 + 219
            int r0 = android.text.TextUtils.getOffsetBefore(r8, r10)
            int r15 = 11 - r0
            java.lang.Object[] r0 = new java.lang.Object[r9]
            java.lang.String r12 = "\u0017￾\u0001\n\u000b\f\u0017\u0001\bￜￜￜ\u0005\u0011\u0001\b"
            r16 = r0
            valueOf(r11, r12, r13, r14, r15, r16)
            r0 = r0[r10]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            r1 = r17
            r1.ClientDeviceConfigListenerNotFoundException(r0)
            int r0 = getGeolocationReason
            int r0 = r0 + r9
            int r2 = r0 % 128
            setReasonCode = r2
            int r0 = r0 % r4
            if (r0 != 0) goto L_0x00e7
            return r10
        L_0x00e7:
            throw r7     // Catch:{ all -> 0x00e8 }
        L_0x00e8:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x00eb:
            r1 = r17
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0109
            int r0 = setReasonCode
            int r0 = r0 + 37
            int r2 = r0 % 128
            getGeolocationReason = r2
            int r0 = r0 % r4
            r2 = 88
            if (r0 != 0) goto L_0x0103
            r0 = 15
            goto L_0x0105
        L_0x0103:
            r0 = 88
        L_0x0105:
            if (r0 == r2) goto L_0x0108
            r9 = 0
        L_0x0108:
            return r9
        L_0x0109:
            return r10
        L_0x010a:
            r0 = move-exception
            r1 = r17
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0114
            throw r2
        L_0x0114:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.getCode(java.lang.String):boolean");
    }

    private synchronized void getMessage(String str) {
        this.remove = str;
        this.setData = this.isNeedRetry;
        this.setUserPhoneNumber = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder("cacheNewIp:");
        sb2.append(this.remove);
        try {
            ((Class) getCode.CancelReason(43 - Gravity.getAbsoluteGravity(0, 0), TextUtils.lastIndexOf("", '0', 0) + 10253, (char) (AndroidCharacter.getMirror('0') - '0'))).getMethod("getCode", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
            int i10 = setReasonCode + 97;
            getGeolocationReason = i10 % 128;
            int i11 = i10 % 2;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final void BuildConfig(getCode getcode) {
        int i10 = getGeolocationReason + 61;
        setReasonCode = i10 % 128;
        char c10 = i10 % 2 != 0 ? '/' : '2';
        this.getUserId = getcode;
        if (c10 != '2') {
            int i11 = 66 / 0;
        }
    }

    public final void BuildConfig(String str) {
        int i10 = getGeolocationReason;
        int i11 = i10 + 115;
        setReasonCode = i11 % 128;
        int i12 = i11 % 2;
        this.getCustomFields = str;
        int i13 = i10 + 21;
        setReasonCode = i13 % 128;
        int i14 = i13 % 2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x0186  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01fb  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x01fd  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0200  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void values(java.lang.String r20) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            java.lang.String r2 = "getCode"
            java.lang.String r3 = ""
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.String r5 = java.lang.String.valueOf(r20)
            java.lang.String r6 = "onGetMyIpSuccess:"
            java.lang.String r5 = r6.concat(r5)
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0237 }
            r8 = 0
            r7[r8] = r5     // Catch:{ all -> 0x0237 }
            int r5 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x0237 }
            int r5 = 43 - r5
            int r9 = android.view.KeyEvent.normalizeMetaState(r8)     // Catch:{ all -> 0x0237 }
            int r9 = r9 + 10252
            r10 = 48
            int r11 = android.text.TextUtils.lastIndexOf(r3, r10, r8)     // Catch:{ all -> 0x0237 }
            int r11 = -1 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x0237 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r9, r11)     // Catch:{ all -> 0x0237 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0237 }
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x0237 }
            r9[r8] = r4     // Catch:{ all -> 0x0237 }
            java.lang.reflect.Method r5 = r5.getMethod(r2, r9)     // Catch:{ all -> 0x0237 }
            r9 = 0
            r5.invoke(r9, r7)     // Catch:{ all -> 0x0237 }
            boolean r5 = CancelReason
            if (r5 == 0) goto L_0x0233
            int r5 = getGeolocationReason
            int r5 = r5 + 13
            int r7 = r5 % 128
            setReasonCode = r7
            int r5 = r5 % 2
            r7 = 62
            if (r5 == 0) goto L_0x0056
            r5 = 62
            goto L_0x0058
        L_0x0056:
            r5 = 98
        L_0x0058:
            java.lang.String r11 = "clear"
            java.lang.String r12 = "onGetMyIpSuccess, service is running"
            r13 = 0
            if (r5 == r7) goto L_0x00d0
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x00c7 }
            r5[r8] = r12     // Catch:{ all -> 0x00c7 }
            long r15 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x00c7 }
            r17 = -1
            int r12 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            int r12 = 44 - r12
            int r15 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x00c7 }
            int r15 = r15 >> 16
            int r15 = r15 + 10252
            int r10 = android.view.KeyEvent.normalizeMetaState(r8)     // Catch:{ all -> 0x00c7 }
            char r10 = (char) r10     // Catch:{ all -> 0x00c7 }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r12, r15, r10)     // Catch:{ all -> 0x00c7 }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x00c7 }
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x00c7 }
            r12[r8] = r4     // Catch:{ all -> 0x00c7 }
            java.lang.reflect.Method r10 = r10.getMethod(r2, r12)     // Catch:{ all -> 0x00c7 }
            r10.invoke(r9, r5)     // Catch:{ all -> 0x00c7 }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x00be }
            r5[r8] = r0     // Catch:{ all -> 0x00be }
            int r10 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ all -> 0x00be }
            int r7 = r7 - r10
            int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r13)     // Catch:{ all -> 0x00be }
            int r10 = 11027 - r10
            int r12 = android.text.TextUtils.getOffsetAfter(r3, r8)     // Catch:{ all -> 0x00be }
            int r12 = 30574 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x00be }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r10, r12)     // Catch:{ all -> 0x00be }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x00be }
            java.lang.Class[] r10 = new java.lang.Class[r6]     // Catch:{ all -> 0x00be }
            r10[r8] = r4     // Catch:{ all -> 0x00be }
            java.lang.reflect.Method r7 = r7.getMethod(r11, r10)     // Catch:{ all -> 0x00be }
            java.lang.Object r5 = r7.invoke(r9, r5)     // Catch:{ all -> 0x00be }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x00be }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x00be }
            if (r5 != 0) goto L_0x017f
            r5 = 0
            goto L_0x0131
        L_0x00be:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00c6
            throw r2
        L_0x00c6:
            throw r0
        L_0x00c7:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00cf
            throw r2
        L_0x00cf:
            throw r0
        L_0x00d0:
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x022a }
            r5[r8] = r12     // Catch:{ all -> 0x022a }
            int r10 = android.view.View.resolveSizeAndState(r8, r8, r8)     // Catch:{ all -> 0x022a }
            int r10 = 43 - r10
            int r12 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x022a }
            int r12 = r12 >> 16
            int r12 = r12 + 10252
            long r17 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)     // Catch:{ all -> 0x022a }
            int r15 = (r17 > r13 ? 1 : (r17 == r13 ? 0 : -1))
            int r15 = -1 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x022a }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r12, r15)     // Catch:{ all -> 0x022a }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x022a }
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x022a }
            r12[r8] = r4     // Catch:{ all -> 0x022a }
            java.lang.reflect.Method r10 = r10.getMethod(r2, r12)     // Catch:{ all -> 0x022a }
            r10.invoke(r9, r5)     // Catch:{ all -> 0x022a }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x0221 }
            r5[r8] = r0     // Catch:{ all -> 0x0221 }
            int r10 = android.view.View.resolveSizeAndState(r8, r8, r8)     // Catch:{ all -> 0x0221 }
            int r10 = r10 + r7
            r7 = 16788243(0x1002b13, float:2.354079E-38)
            int r12 = android.graphics.Color.rgb(r8, r8, r8)     // Catch:{ all -> 0x0221 }
            int r12 = r12 + r7
            int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0221 }
            int r7 = r7 >> 24
            int r7 = r7 + 30574
            char r7 = (char) r7     // Catch:{ all -> 0x0221 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r10, r12, r7)     // Catch:{ all -> 0x0221 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0221 }
            java.lang.Class[] r10 = new java.lang.Class[r6]     // Catch:{ all -> 0x0221 }
            r10[r8] = r4     // Catch:{ all -> 0x0221 }
            java.lang.reflect.Method r7 = r7.getMethod(r11, r10)     // Catch:{ all -> 0x0221 }
            java.lang.Object r5 = r7.invoke(r9, r5)     // Catch:{ all -> 0x0221 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x0221 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x0221 }
            if (r5 != 0) goto L_0x017f
            r5 = 1
        L_0x0131:
            java.lang.String r0 = java.lang.String.valueOf(r20)
            java.lang.String r7 = "invalid IP address:"
            java.lang.String r0 = r7.concat(r0)
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0176 }
            r7[r8] = r0     // Catch:{ all -> 0x0176 }
            int r0 = android.os.Process.myTid()     // Catch:{ all -> 0x0176 }
            int r0 = r0 >> 22
            int r0 = r0 + 43
            r10 = 48
            int r3 = android.text.TextUtils.indexOf(r3, r10, r8, r8)     // Catch:{ all -> 0x0176 }
            int r3 = r3 + 10253
            int r10 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch:{ all -> 0x0176 }
            char r10 = (char) r10     // Catch:{ all -> 0x0176 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r3, r10)     // Catch:{ all -> 0x0176 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0176 }
            java.lang.Class[] r3 = new java.lang.Class[r6]     // Catch:{ all -> 0x0176 }
            r3[r8] = r4     // Catch:{ all -> 0x0176 }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r3)     // Catch:{ all -> 0x0176 }
            r0.invoke(r9, r7)     // Catch:{ all -> 0x0176 }
            com.geocomply.client.IpError r0 = com.geocomply.client.IpError.INVALID_IP_ADDRESS_FORMAT
            int r2 = r0.getCode()
            java.lang.String r0 = r0.getMessage()
            java.lang.String r3 = r1.isNeedRetry
            r1.CancelReason(r2, r0, r3)
            goto L_0x01f9
        L_0x0176:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x017e
            throw r2
        L_0x017e:
            throw r0
        L_0x017f:
            boolean r2 = r19.getCode((java.lang.String) r20)
            r4 = 0
            if (r2 == 0) goto L_0x01cc
            com.geocomply.client.setData r2 = r1.clear
            if (r2 == 0) goto L_0x018c
            r2 = 0
            goto L_0x018d
        L_0x018c:
            r2 = 1
        L_0x018d:
            if (r2 == r6) goto L_0x01cc
            int r2 = setReasonCode
            int r2 = r2 + 61
            int r5 = r2 % 128
            getGeolocationReason = r5
            int r2 = r2 % 2
            r19.fromCode(r20)
            r9 = 0
            int r2 = android.view.MotionEvent.axisFromString(r3)
            int r11 = 14 - r2
            float r2 = android.view.ViewConfiguration.getScrollFriction()
            java.lang.String r10 = "��￿\r\r￞￞￞\u0007\u0013\u0003\n\u0019\r\u000f"
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            int r12 = r2 + 216
            int r2 = android.view.ViewConfiguration.getEdgeSlop()
            int r2 = r2 >> 16
            int r13 = r2 + 7
            java.lang.Object[] r2 = new java.lang.Object[r6]
            r14 = r2
            valueOf(r9, r10, r11, r12, r13, r14)
            r2 = r2[r8]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            r1.ClientDeviceConfigListenerNotFoundException(r2)
            com.geocomply.client.setData r2 = r1.clear
            r2.CancelReason((java.lang.String) r0)
            goto L_0x01f8
        L_0x01cc:
            r9 = 1
            long r2 = android.os.Process.getElapsedCpuTime()
            java.lang.String r10 = "￻\u0002�\u0019\t\b\u0019\n\u0003\u0013\u0007￞￞￞￿\u0001\b"
            int r0 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            int r11 = r0 + 16
            long r2 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)
            int r0 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            int r12 = r0 + 218
            float r0 = android.media.AudioTrack.getMinVolume()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            int r13 = r0 + 12
            java.lang.Object[] r0 = new java.lang.Object[r6]
            r14 = r0
            valueOf(r9, r10, r11, r12, r13, r14)
            r0 = r0[r8]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            r1.ClientDeviceConfigListenerNotFoundException(r0)
        L_0x01f8:
            r5 = 1
        L_0x01f9:
            if (r5 == 0) goto L_0x01fd
            r0 = 0
            goto L_0x01fe
        L_0x01fd:
            r0 = 1
        L_0x01fe:
            if (r0 == r6) goto L_0x021d
            int r0 = setReasonCode
            int r0 = r0 + 59
            int r2 = r0 % 128
            getGeolocationReason = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0218
            java.lang.String r0 = r1.isNeedRetry
            com.geocomply.client.setData.BuildConfig((java.lang.String) r0)
            r0 = 81
            int r0 = r0 / r8
            goto L_0x021d
        L_0x0215:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0218:
            java.lang.String r0 = r1.isNeedRetry
            com.geocomply.client.setData.BuildConfig((java.lang.String) r0)
        L_0x021d:
            r1.CancelReason((boolean) r6)
            return
        L_0x0221:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0229
            throw r2
        L_0x0229:
            throw r0
        L_0x022a:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0232
            throw r2
        L_0x0232:
            throw r0
        L_0x0233:
            r19.remove()
            return
        L_0x0237:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x023f
            throw r2
        L_0x023f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.values(java.lang.String):void");
    }

    public final synchronized void CancelReason(String str) {
        int i10 = getGeolocationReason + 35;
        int i11 = i10 % 128;
        setReasonCode = i11;
        int i12 = i10 % 2;
        this.Error = str;
        int i13 = i11 + 17;
        getGeolocationReason = i13 % 128;
        if (i13 % 2 == 0) {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: java.lang.Object[]} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0026, code lost:
        if (r1.fromCode$33750d97 != null) goto L_0x0028;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001e, code lost:
        if ((r1.fromCode$33750d97 != null) != true) goto L_0x0071;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void CancelReason(boolean r17) {
        /*
            r16 = this;
            r1 = r16
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            int r2 = getGeolocationReason
            int r2 = r2 + 39
            int r3 = r2 % 128
            setReasonCode = r3
            r3 = 2
            int r2 = r2 % r3
            java.lang.String r4 = "valueOf"
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0024
            java.lang.Object r2 = r1.fromCode$33750d97
            r7 = 48
            int r7 = r7 / r6
            if (r2 == 0) goto L_0x001d
            r2 = 1
            goto L_0x001e
        L_0x001d:
            r2 = 0
        L_0x001e:
            if (r2 == r5) goto L_0x0028
            goto L_0x0071
        L_0x0021:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0024:
            java.lang.Object r2 = r1.fromCode$33750d97
            if (r2 == 0) goto L_0x0071
        L_0x0028:
            java.lang.Object r2 = r1.fromCode$33750d97
            int r7 = r1.getUserPhoneNumber
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x0068 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0068 }
            r8[r6] = r7     // Catch:{ all -> 0x0068 }
            int r7 = android.os.Process.myTid()     // Catch:{ all -> 0x0068 }
            int r7 = r7 >> 22
            int r7 = 47 - r7
            int r9 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0068 }
            int r9 = r9 >> 16
            int r9 = r9 + 8311
            int r10 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0068 }
            int r10 = r10 >> 8
            char r10 = (char) r10     // Catch:{ all -> 0x0068 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r9, r10)     // Catch:{ all -> 0x0068 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0068 }
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch:{ all -> 0x0068 }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0068 }
            r9[r6] = r10     // Catch:{ all -> 0x0068 }
            java.lang.reflect.Method r7 = r7.getMethod(r4, r9)     // Catch:{ all -> 0x0068 }
            java.lang.Object r2 = r7.invoke(r2, r8)     // Catch:{ all -> 0x0068 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x0068 }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x0068 }
            r1.setUserId = r2
            goto L_0x0071
        L_0x0068:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0070
            throw r2
        L_0x0070:
            throw r0
        L_0x0071:
            boolean r2 = r1.setUserId
            r7 = 66
            if (r2 == 0) goto L_0x007a
            r2 = 66
            goto L_0x007c
        L_0x007a:
            r2 = 85
        L_0x007c:
            java.lang.String r8 = "values"
            r9 = 0
            if (r2 == r7) goto L_0x0083
            goto L_0x0121
        L_0x0083:
            boolean r2 = r1.getReasonCode
            if (r2 == 0) goto L_0x0121
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r7 = "Server is down and Carbon service is enabled. Switched to Carbon flow with host: "
            r2.<init>(r7)
            java.lang.String r7 = r1.getCustomFields
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x0118 }
            r7[r6] = r2     // Catch:{ all -> 0x0118 }
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0118 }
            int r2 = r2 >> 8
            int r2 = r2 + 43
            float r10 = android.util.TypedValue.complexToFloat(r6)     // Catch:{ all -> 0x0118 }
            r11 = 0
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            int r10 = r10 + 10252
            r11 = 0
            int r11 = android.widget.ExpandableListView.getPackedPositionType(r11)     // Catch:{ all -> 0x0118 }
            char r11 = (char) r11     // Catch:{ all -> 0x0118 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r10, r11)     // Catch:{ all -> 0x0118 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0118 }
            java.lang.String r10 = "getCode"
            java.lang.Class[] r11 = new java.lang.Class[r5]     // Catch:{ all -> 0x0118 }
            r11[r6] = r0     // Catch:{ all -> 0x0118 }
            java.lang.reflect.Method r2 = r2.getMethod(r10, r11)     // Catch:{ all -> 0x0118 }
            r2.invoke(r9, r7)     // Catch:{ all -> 0x0118 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r7 = r1.getCustomFields
            r2.append(r7)
            java.lang.String r7 = "/v1/ip"
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r1.values = r2
            r1.get = r5
            java.lang.Object r2 = r1.fromCode$33750d97
            int r7 = android.view.View.MeasureSpec.getSize(r6)     // Catch:{ all -> 0x010f }
            int r7 = 47 - r7
            int r10 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x010f }
            int r10 = r10 >> 16
            int r10 = 8311 - r10
            long r11 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x010f }
            r13 = -1
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r11 = 1 - r15
            char r11 = (char) r11     // Catch:{ all -> 0x010f }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r10, r11)     // Catch:{ all -> 0x010f }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x010f }
            java.lang.reflect.Method r7 = r7.getMethod(r8, r9)     // Catch:{ all -> 0x010f }
            r7.invoke(r2, r9)     // Catch:{ all -> 0x010f }
            int r2 = getGeolocationReason
            int r2 = r2 + 87
            int r7 = r2 % 128
            setReasonCode = r7
            int r2 = r2 % r3
            goto L_0x0127
        L_0x010f:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0117
            throw r2
        L_0x0117:
            throw r0
        L_0x0118:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0120
            throw r2
        L_0x0120:
            throw r0
        L_0x0121:
            r1.get = r6
            java.lang.String r2 = r1.getMessage
            r1.values = r2
        L_0x0127:
            if (r17 == 0) goto L_0x01c7
            int r2 = getGeolocationReason
            int r2 = r2 + 103
            int r7 = r2 % 128
            setReasonCode = r7
            int r2 = r2 % r3
            r7 = 65
            if (r2 == 0) goto L_0x0139
            r2 = 68
            goto L_0x013b
        L_0x0139:
            r2 = 65
        L_0x013b:
            if (r2 == r7) goto L_0x0185
            int r2 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x017c }
            int r2 = r2 >> 16
            int r2 = r2 + 43
            int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x017c }
            int r7 = r7 >> 24
            int r7 = r7 + 10252
            int r10 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x017c }
            int r10 = r10 >> 16
            char r10 = (char) r10     // Catch:{ all -> 0x017c }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r7, r10)     // Catch:{ all -> 0x017c }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x017c }
            java.lang.reflect.Method r2 = r2.getMethod(r8, r9)     // Catch:{ all -> 0x017c }
            r2.invoke(r9, r9)     // Catch:{ all -> 0x017c }
            com.geocomply.client.setData r2 = r1.clear
            java.lang.String r7 = r16.fromCode()
            java.lang.String r8 = r16.ClientDeviceConfigListenerNotFoundException()
            java.lang.String r10 = r16.CustomFields()
            java.lang.String r2 = r2.CancelReason(r7, r8, r10)
            r1.isNeedRetry = r2
            r2 = 72
            int r2 = r2 / r6
            goto L_0x01c7
        L_0x0179:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x017c:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0184
            throw r2
        L_0x0184:
            throw r0
        L_0x0185:
            r2 = 16777259(0x100002b, float:2.3510008E-38)
            int r7 = android.graphics.Color.rgb(r6, r6, r6)     // Catch:{ all -> 0x01be }
            int r7 = r7 + r2
            int r2 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x01be }
            int r2 = r2 >> 16
            int r2 = r2 + 10252
            int r10 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x01be }
            int r10 = r10 >> 16
            char r10 = (char) r10     // Catch:{ all -> 0x01be }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r7, r2, r10)     // Catch:{ all -> 0x01be }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x01be }
            java.lang.reflect.Method r2 = r2.getMethod(r8, r9)     // Catch:{ all -> 0x01be }
            r2.invoke(r9, r9)     // Catch:{ all -> 0x01be }
            com.geocomply.client.setData r2 = r1.clear
            java.lang.String r7 = r16.fromCode()
            java.lang.String r8 = r16.ClientDeviceConfigListenerNotFoundException()
            java.lang.String r10 = r16.CustomFields()
            java.lang.String r2 = r2.CancelReason(r7, r8, r10)
            r1.isNeedRetry = r2
            goto L_0x01c7
        L_0x01be:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01c6
            throw r2
        L_0x01c6:
            throw r0
        L_0x01c7:
            java.lang.String r2 = "scheduleNextPing, cached_ip:{0}, current_ip:{1}, host:{2}, interval:{3}, timeout:{4}"
            r7 = 5
            java.lang.Object[] r7 = new java.lang.Object[r7]
            java.lang.String r8 = r16.DependenciesNotFoundException()
            r7[r6] = r8
            java.lang.String r8 = r16.setData()
            r7[r5] = r8
            java.lang.String r8 = r1.values
            r7[r3] = r8
            r8 = 3
            int r10 = r1.getCode
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r7[r8] = r10
            r8 = 4
            float r10 = r1.valueOf
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            r7[r8] = r10
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0236 }
            r8[r5] = r7     // Catch:{ all -> 0x0236 }
            r8[r6] = r2     // Catch:{ all -> 0x0236 }
            int r2 = android.os.Process.myPid()     // Catch:{ all -> 0x0236 }
            int r2 = r2 >> 22
            int r2 = r2 + 43
            int r7 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)     // Catch:{ all -> 0x0236 }
            int r7 = 10252 - r7
            int r10 = android.view.KeyEvent.getDeadChar(r6, r6)     // Catch:{ all -> 0x0236 }
            char r10 = (char) r10     // Catch:{ all -> 0x0236 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r7, r10)     // Catch:{ all -> 0x0236 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0236 }
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x0236 }
            r3[r6] = r0     // Catch:{ all -> 0x0236 }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r3[r5] = r0     // Catch:{ all -> 0x0236 }
            java.lang.reflect.Method r0 = r2.getMethod(r4, r3)     // Catch:{ all -> 0x0236 }
            r0.invoke(r9, r8)     // Catch:{ all -> 0x0236 }
            android.os.Handler r0 = r1.BuildConfig
            if (r0 != 0) goto L_0x0227
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
            r1.BuildConfig = r0
        L_0x0227:
            android.os.Handler r0 = r1.BuildConfig
            java.lang.Runnable r2 = r1.getEventListener
            int r3 = r1.getCode
            long r3 = (long) r3
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r0.postDelayed(r2, r3)
            return
        L_0x0236:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x023e
            throw r2
        L_0x023e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.CancelReason(boolean):void");
    }

    public final synchronized void valueOf() {
        int i10 = setReasonCode + 125;
        getGeolocationReason = i10 % 128;
        int i11 = i10 % 2;
        getMessage(setData());
        getCode getcode = this.getUserId;
        if (getcode != null) {
            getcode.BuildConfig(this.setUserPhoneNumber);
        }
        Object[] objArr = new Object[1];
        valueOf(true, "￢\t\u0001￿\u001d\u000e\u0007\u0017\u000b￢￢", 11 - Color.alpha(0), View.MeasureSpec.getMode(0) + f.SDK_ASSET_ICON_PAUSE_VALUE, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 10, objArr);
        ClientDeviceConfigListenerNotFoundException(((String) objArr[0]).intern());
        int i12 = setReasonCode + 49;
        getGeolocationReason = i12 % 128;
        int i13 = i12 % 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void valueOf(boolean r6, java.lang.String r7, int r8, int r9, int r10, java.lang.Object[] r11) {
        /*
            if (r7 == 0) goto L_0x0006
            char[] r7 = r7.toCharArray()
        L_0x0006:
            char[] r7 = (char[]) r7
            java.lang.Object r0 = com.geocomply.internal.WorkManager.CancelReason
            monitor-enter(r0)
            char[] r1 = new char[r8]     // Catch:{ all -> 0x0067 }
            r2 = 0
            com.geocomply.internal.WorkManager.values = r2     // Catch:{ all -> 0x0067 }
        L_0x0010:
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            if (r3 >= r8) goto L_0x002f
            char r3 = r7[r3]     // Catch:{ all -> 0x0067 }
            com.geocomply.internal.WorkManager.valueOf = r3     // Catch:{ all -> 0x0067 }
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            int r4 = com.geocomply.internal.WorkManager.valueOf     // Catch:{ all -> 0x0067 }
            int r4 = r4 + r9
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            char r4 = r1[r3]     // Catch:{ all -> 0x0067 }
            int r5 = setGeolocationReason     // Catch:{ all -> 0x0067 }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = r3 + 1
            com.geocomply.internal.WorkManager.values = r3     // Catch:{ all -> 0x0067 }
            goto L_0x0010
        L_0x002f:
            if (r10 <= 0) goto L_0x0046
            com.geocomply.internal.WorkManager.BuildConfig = r10     // Catch:{ all -> 0x0067 }
            char[] r7 = new char[r8]     // Catch:{ all -> 0x0067 }
            java.lang.System.arraycopy(r1, r2, r7, r2, r8)     // Catch:{ all -> 0x0067 }
            int r9 = com.geocomply.internal.WorkManager.BuildConfig     // Catch:{ all -> 0x0067 }
            int r10 = r8 - r9
            java.lang.System.arraycopy(r7, r2, r1, r10, r9)     // Catch:{ all -> 0x0067 }
            int r9 = com.geocomply.internal.WorkManager.BuildConfig     // Catch:{ all -> 0x0067 }
            int r10 = r8 - r9
            java.lang.System.arraycopy(r7, r9, r1, r2, r10)     // Catch:{ all -> 0x0067 }
        L_0x0046:
            if (r6 == 0) goto L_0x005e
            char[] r6 = new char[r8]     // Catch:{ all -> 0x0067 }
            com.geocomply.internal.WorkManager.values = r2     // Catch:{ all -> 0x0067 }
        L_0x004c:
            int r7 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            if (r7 >= r8) goto L_0x005d
            int r9 = r8 - r7
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x0067 }
            r6[r7] = r9     // Catch:{ all -> 0x0067 }
            int r7 = r7 + 1
            com.geocomply.internal.WorkManager.values = r7     // Catch:{ all -> 0x0067 }
            goto L_0x004c
        L_0x005d:
            r1 = r6
        L_0x005e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0067 }
            r6.<init>(r1)     // Catch:{ all -> 0x0067 }
            monitor-exit(r0)     // Catch:{ all -> 0x0067 }
            r11[r2] = r6
            return
        L_0x0067:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.isNeedRetry.valueOf(boolean, java.lang.String, int, int, int, java.lang.Object[]):void");
    }

    private String values(int i10, String str, long j10) {
        int i11 = setReasonCode + 27;
        getGeolocationReason = i11 % 128;
        int i12 = i11 % 2;
        Object[] objArr = new Object[12];
        boolean z10 = false;
        Object[] objArr2 = new Object[1];
        valueOf(false, "\u0001￼\u0004\u0007\u0010\r\u0000￟￟￟\b\u0014\u0004\u000b\u001a", (ViewConfiguration.getJumpTapTimeout() >> 16) + 15, 216 - (ViewConfiguration.getFadingEdgeLength() >> 16), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 9, objArr2);
        objArr[0] = ((String) objArr2[0]).intern();
        objArr[1] = DependenciesNotFoundException();
        objArr[2] = Long.valueOf(this.setUserPhoneNumber);
        objArr[3] = this.setData;
        objArr[4] = Integer.valueOf(i10);
        objArr[5] = str;
        objArr[6] = Long.valueOf(j10);
        objArr[7] = this.isNeedRetry;
        objArr[8] = this.values;
        objArr[9] = Integer.valueOf(this.getCode);
        objArr[10] = Float.valueOf(this.valueOf);
        try {
            objArr[11] = ((Class) getCode.CancelReason(62 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), View.resolveSizeAndState(0, 0, 0) + 11027, (char) (Color.blue(0) + 30574))).getMethod("BuildConfig", new Class[]{Long.TYPE}).invoke((Object) null, new Object[]{Long.valueOf(System.currentTimeMillis())});
            String format = String.format("%s, cache_ip:%s, cache_ts:%s, cache_request_id:%s, error_code:%s, error_message:\"%s\", error_ts:%s, request_uuid:%s, host:%s, ping:%s, timeout:%s, date:%s", objArr);
            int i13 = getGeolocationReason + 15;
            setReasonCode = i13 % 128;
            if (i13 % 2 == 0) {
                z10 = true;
            }
            if (z10) {
                return format;
            }
            try {
                throw null;
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Throwable th3) {
            Throwable cause = th3.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th3;
        }
    }

    public final synchronized boolean values() {
        int i10 = getGeolocationReason;
        int i11 = i10 + 73;
        setReasonCode = i11 % 128;
        int i12 = i11 % 2;
        boolean z10 = CancelReason;
        int i13 = i10 + 39;
        setReasonCode = i13 % 128;
        if ((i13 % 2 != 0 ? '<' : '0') == '0') {
            return z10;
        }
        int i14 = 9 / 0;
        return z10;
    }

    public final void CancelReason(IpError ipError) {
        Throwable cause;
        Class<String> cls = String.class;
        StringBuilder sb2 = new StringBuilder("onGetMyIpError:");
        sb2.append(ipError.toString());
        try {
            ((Class) getCode.CancelReason(43 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 10252, (char) View.MeasureSpec.getSize(0))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
            if (!(CancelReason)) {
                remove();
                int i10 = getGeolocationReason + 105;
                setReasonCode = i10 % 128;
                int i11 = i10 % 2;
                return;
            }
            int i12 = getGeolocationReason + 109;
            setReasonCode = i12 % 128;
            int i13 = i12 % 2;
            try {
                ((Class) getCode.CancelReason(44 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), 10253 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (char) (-1 - ExpandableListView.getPackedPositionChild(0)))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"onGetMyIpError, service is running"});
                CancelReason(ipError.getCode(), ipError.getMessage(), this.isNeedRetry);
                CancelReason(true);
                int i14 = getGeolocationReason + 35;
                setReasonCode = i14 % 128;
                if ((i14 % 2 != 0 ? ':' : 'M') == ':') {
                    throw null;
                }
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

    private void CancelReason(int i10, String str, String str2) {
        boolean z10;
        boolean z11;
        Throwable cause;
        Class<String> cls = String.class;
        int i11 = getGeolocationReason + 59;
        setReasonCode = i11 % 128;
        if (i11 % 2 == 0) {
            if (this.clear != null) {
                long currentTimeMillis = System.currentTimeMillis();
                String values2 = values(i10, str, currentTimeMillis);
                try {
                    ((Class) getCode.CancelReason(View.resolveSizeAndState(0, 0, 0) + 43, TextUtils.indexOf("", '0', 0, 0) + 10253, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{values2});
                    setData setdata = this.clear;
                    int i12 = this.getCode;
                    float f10 = this.valueOf;
                    String str3 = this.values;
                    try {
                        try {
                            try {
                                try {
                                    float f11 = f10;
                                    setdata.CancelReason(i10, str, currentTimeMillis, str2, i12, f11, str3, ((Boolean) ((Class) getCode.CancelReason(62 - TextUtils.getOffsetAfter("", 0), 11027 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (TextUtils.indexOf("", '0', 0) + 30575))).getMethod("getCode", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(49 - (Process.myTid() >> 22), (ViewConfiguration.getPressedStateDuration() >> 16) + 11089, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)})).booleanValue(), (String) ((Class) getCode.CancelReason(62 - KeyEvent.getDeadChar(0, 0), TextUtils.indexOf("", "", 0) + 11027, (char) (30574 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)))).getMethod("isNeedRetry", (Class[]) null).invoke((Object) null, (Object[]) null), ((Boolean) ((Class) getCode.CancelReason(62 - Color.alpha(0), (ViewConfiguration.getTouchSlop() >> 8) + 11027, (char) (View.MeasureSpec.getSize(0) + 30574))).getMethod("DisabledIndoorGeolocationException", (Class[]) null).invoke((Object) null, (Object[]) null)).booleanValue());
                                    try {
                                        ((Class) getCode.CancelReason(TextUtils.lastIndexOf("", '0', 0, 0) + 63, 11026 - MotionEvent.axisFromString(""), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 30575))).getMethod("getCustomFields", new Class[]{cls}).invoke((Object) null, new Object[]{values2});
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
            }
            int i13 = getGeolocationReason + 7;
            setReasonCode = i13 % 128;
            if (i13 % 2 != 0) {
                z11 = true;
                z10 = false;
            } else {
                z11 = true;
                z10 = true;
            }
            if (z10 != z11) {
                try {
                    throw null;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } else {
            try {
                throw null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
