package com.geocomply.security;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import com.geocomply.client.getCode;
import com.geocomply.security.values;

public final class BuildConfig implements ServiceConnection {
    @Nullable
    private Boolean BuildConfig;
    private values CancelReason;
    @Nullable
    private String getCode;
    private ServiceConnection valueOf = this;
    private Intent values;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BuildConfig() {
        /*
            r18 = this;
            r1 = r18
            java.lang.String r0 = ""
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.String r3 = "values"
            java.lang.String r4 = "CancelReason"
            r5 = 2
            r6 = 0
            r8 = 1
            r9 = 0
            r10 = 0
            android.content.Intent r11 = new android.content.Intent     // Catch:{ Exception -> 0x019e }
            int r12 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0195 }
            int r12 = r12 >> 8
            int r12 = r12 + 49
            float r13 = android.util.TypedValue.complexToFloat(r10)     // Catch:{ all -> 0x0195 }
            r14 = 0
            int r13 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            int r13 = r13 + 11089
            long r15 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0195 }
            int r17 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            int r15 = 1 - r17
            char r15 = (char) r15     // Catch:{ all -> 0x0195 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r15)     // Catch:{ all -> 0x0195 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0195 }
            java.lang.reflect.Method r12 = r12.getMethod(r4, r9)     // Catch:{ all -> 0x0195 }
            java.lang.Object r12 = r12.invoke(r9, r9)     // Catch:{ all -> 0x0195 }
            android.content.Context r12 = (android.content.Context) r12     // Catch:{ all -> 0x0195 }
            java.lang.Class<com.geocomply.security.GCIsolatedSecurityService> r13 = com.geocomply.security.GCIsolatedSecurityService.class
            r11.<init>(r12, r13)     // Catch:{ Exception -> 0x019e }
            r1.values = r11     // Catch:{ Exception -> 0x019e }
            long r11 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x018c }
            int r13 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            int r13 = r13 + 48
            int r11 = android.view.View.resolveSize(r10, r10)     // Catch:{ all -> 0x018c }
            int r11 = 11089 - r11
            int r12 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x018c }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x018c }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r13, r11, r12)     // Catch:{ all -> 0x018c }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x018c }
            java.lang.reflect.Method r11 = r11.getMethod(r4, r9)     // Catch:{ all -> 0x018c }
            java.lang.Object r11 = r11.invoke(r9, r9)     // Catch:{ all -> 0x018c }
            java.lang.Class<com.geocomply.security.GCIsolatedSecurityService> r12 = com.geocomply.security.GCIsolatedSecurityService.class
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x0183 }
            r13[r8] = r12     // Catch:{ all -> 0x0183 }
            r13[r10] = r11     // Catch:{ all -> 0x0183 }
            int r11 = android.os.Process.getThreadPriority(r10)     // Catch:{ all -> 0x0183 }
            int r11 = r11 + 20
            int r11 = r11 >> 6
            int r11 = 62 - r11
            int r12 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0183 }
            int r12 = r12 >> 16
            int r12 = 11027 - r12
            int r15 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0183 }
            int r15 = r15 >> 16
            int r15 = 30574 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0183 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r12, r15)     // Catch:{ all -> 0x0183 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0183 }
            java.lang.String r12 = "BuildConfig"
            java.lang.Class[] r15 = new java.lang.Class[r5]     // Catch:{ all -> 0x0183 }
            java.lang.Class<android.content.Context> r16 = android.content.Context.class
            r15[r10] = r16     // Catch:{ all -> 0x0183 }
            java.lang.Class<java.lang.Class> r16 = java.lang.Class.class
            r15[r8] = r16     // Catch:{ all -> 0x0183 }
            java.lang.reflect.Method r11 = r11.getMethod(r12, r15)     // Catch:{ all -> 0x0183 }
            java.lang.Object r11 = r11.invoke(r9, r13)     // Catch:{ all -> 0x0183 }
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch:{ all -> 0x0183 }
            boolean r11 = r11.booleanValue()     // Catch:{ all -> 0x0183 }
            if (r11 != 0) goto L_0x0116
            float r11 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x010d }
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            int r11 = 49 - r11
            int r12 = android.text.TextUtils.indexOf(r0, r0, r10)     // Catch:{ all -> 0x010d }
            int r12 = 11089 - r12
            int r0 = android.text.TextUtils.getTrimmedLength(r0)     // Catch:{ all -> 0x010d }
            char r0 = (char) r0     // Catch:{ all -> 0x010d }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r11, r12, r0)     // Catch:{ all -> 0x010d }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x010d }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r9)     // Catch:{ all -> 0x010d }
            java.lang.Object r0 = r0.invoke(r9, r9)     // Catch:{ all -> 0x010d }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x010d }
            android.content.Intent r11 = r1.values     // Catch:{ Exception -> 0x019e }
            r0.startService(r11)     // Catch:{ Exception -> 0x019e }
            java.lang.String r0 = "Start service detecting method 14"
            java.lang.Object[] r11 = new java.lang.Object[r8]     // Catch:{ all -> 0x0104 }
            r11[r10] = r0     // Catch:{ all -> 0x0104 }
            float r0 = android.graphics.PointF.length(r14, r14)     // Catch:{ all -> 0x0104 }
            int r0 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            int r0 = 41 - r0
            int r12 = android.os.Process.getThreadPriority(r10)     // Catch:{ all -> 0x0104 }
            int r12 = r12 + 20
            int r12 = r12 >> 6
            int r12 = 10024 - r12
            int r13 = android.widget.ExpandableListView.getPackedPositionType(r6)     // Catch:{ all -> 0x0104 }
            int r13 = 12278 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x0104 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r12, r13)     // Catch:{ all -> 0x0104 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0104 }
            java.lang.Class[] r12 = new java.lang.Class[r8]     // Catch:{ all -> 0x0104 }
            r12[r10] = r2     // Catch:{ all -> 0x0104 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r12)     // Catch:{ all -> 0x0104 }
            r0.invoke(r9, r11)     // Catch:{ all -> 0x0104 }
            goto L_0x0116
        L_0x0104:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x019e }
            if (r4 == 0) goto L_0x010c
            throw r4     // Catch:{ Exception -> 0x019e }
        L_0x010c:
            throw r0     // Catch:{ Exception -> 0x019e }
        L_0x010d:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x019e }
            if (r4 == 0) goto L_0x0115
            throw r4     // Catch:{ Exception -> 0x019e }
        L_0x0115:
            throw r0     // Catch:{ Exception -> 0x019e }
        L_0x0116:
            int r0 = android.view.KeyEvent.getDeadChar(r10, r10)     // Catch:{ all -> 0x017a }
            int r0 = r0 + 49
            long r11 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x017a }
            int r13 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            int r13 = r13 + 11088
            int r11 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x017a }
            int r11 = r11 >> 16
            char r11 = (char) r11     // Catch:{ all -> 0x017a }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r11)     // Catch:{ all -> 0x017a }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x017a }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r9)     // Catch:{ all -> 0x017a }
            java.lang.Object r0 = r0.invoke(r9, r9)     // Catch:{ all -> 0x017a }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x017a }
            android.content.Intent r4 = r1.values     // Catch:{ Exception -> 0x019e }
            android.content.ServiceConnection r11 = r1.valueOf     // Catch:{ Exception -> 0x019e }
            r0.bindService(r4, r11, r8)     // Catch:{ Exception -> 0x019e }
            java.lang.String r0 = "Bind service detecting method 14"
            java.lang.Object[] r4 = new java.lang.Object[r8]     // Catch:{ all -> 0x0171 }
            r4[r10] = r0     // Catch:{ all -> 0x0171 }
            int r0 = android.os.Process.myTid()     // Catch:{ all -> 0x0171 }
            int r0 = r0 >> 22
            int r0 = 41 - r0
            long r11 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0171 }
            int r13 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            int r13 = r13 + 10023
            int r11 = android.view.View.getDefaultSize(r10, r10)     // Catch:{ all -> 0x0171 }
            int r11 = 12278 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x0171 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r11)     // Catch:{ all -> 0x0171 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0171 }
            java.lang.Class[] r11 = new java.lang.Class[r8]     // Catch:{ all -> 0x0171 }
            r11[r10] = r2     // Catch:{ all -> 0x0171 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r11)     // Catch:{ all -> 0x0171 }
            r0.invoke(r9, r4)     // Catch:{ all -> 0x0171 }
            return
        L_0x0171:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x019e }
            if (r4 == 0) goto L_0x0179
            throw r4     // Catch:{ Exception -> 0x019e }
        L_0x0179:
            throw r0     // Catch:{ Exception -> 0x019e }
        L_0x017a:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x019e }
            if (r4 == 0) goto L_0x0182
            throw r4     // Catch:{ Exception -> 0x019e }
        L_0x0182:
            throw r0     // Catch:{ Exception -> 0x019e }
        L_0x0183:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x019e }
            if (r4 == 0) goto L_0x018b
            throw r4     // Catch:{ Exception -> 0x019e }
        L_0x018b:
            throw r0     // Catch:{ Exception -> 0x019e }
        L_0x018c:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x019e }
            if (r4 == 0) goto L_0x0194
            throw r4     // Catch:{ Exception -> 0x019e }
        L_0x0194:
            throw r0     // Catch:{ Exception -> 0x019e }
        L_0x0195:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x019e }
            if (r4 == 0) goto L_0x019d
            throw r4     // Catch:{ Exception -> 0x019e }
        L_0x019d:
            throw r0     // Catch:{ Exception -> 0x019e }
        L_0x019e:
            r0 = move-exception
            java.lang.String r4 = "An exception occurred while start service detecting method 14. Details: {0}"
            java.lang.Object[] r11 = new java.lang.Object[r8]
            java.lang.String r12 = r0.getMessage()
            r11[r10] = r12
            r12 = 3
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x01e3 }
            r13[r5] = r11     // Catch:{ all -> 0x01e3 }
            r13[r8] = r4     // Catch:{ all -> 0x01e3 }
            r13[r10] = r0     // Catch:{ all -> 0x01e3 }
            int r0 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x01e3 }
            int r0 = r0 >> 16
            int r0 = 41 - r0
            int r4 = android.graphics.ImageFormat.getBitsPerPixel(r10)     // Catch:{ all -> 0x01e3 }
            int r4 = 10023 - r4
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x01e3 }
            int r11 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            int r11 = r11 + 12277
            char r6 = (char) r11     // Catch:{ all -> 0x01e3 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r6)     // Catch:{ all -> 0x01e3 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01e3 }
            java.lang.Class[] r4 = new java.lang.Class[r12]     // Catch:{ all -> 0x01e3 }
            java.lang.Class<java.lang.Throwable> r6 = java.lang.Throwable.class
            r4[r10] = r6     // Catch:{ all -> 0x01e3 }
            r4[r8] = r2     // Catch:{ all -> 0x01e3 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r4[r5] = r2     // Catch:{ all -> 0x01e3 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x01e3 }
            r0.invoke(r9, r13)     // Catch:{ all -> 0x01e3 }
            return
        L_0x01e3:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01eb
            throw r2
        L_0x01eb:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.security.BuildConfig.BuildConfig():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void CancelReason() {
        /*
            r12 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = "values"
            r2 = 1
            r3 = 0
            r4 = 0
            r12.BuildConfig = r3     // Catch:{ Exception -> 0x0076 }
            int r5 = android.view.View.getDefaultSize(r4, r4)     // Catch:{ all -> 0x006d }
            int r5 = 49 - r5
            r6 = 0
            int r8 = android.widget.ExpandableListView.getPackedPositionChild(r6)     // Catch:{ all -> 0x006d }
            int r8 = 11088 - r8
            int r9 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x006d }
            int r9 = r9 >> 16
            char r9 = (char) r9     // Catch:{ all -> 0x006d }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r8, r9)     // Catch:{ all -> 0x006d }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x006d }
            java.lang.String r8 = "CancelReason"
            java.lang.reflect.Method r5 = r5.getMethod(r8, r3)     // Catch:{ all -> 0x006d }
            java.lang.Object r5 = r5.invoke(r3, r3)     // Catch:{ all -> 0x006d }
            android.content.Context r5 = (android.content.Context) r5     // Catch:{ all -> 0x006d }
            android.content.ServiceConnection r8 = r12.valueOf     // Catch:{ Exception -> 0x0076 }
            r5.unbindService(r8)     // Catch:{ Exception -> 0x0076 }
            java.lang.String r5 = "Unbind service detecting method 14"
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x0064 }
            r8[r4] = r5     // Catch:{ all -> 0x0064 }
            int r5 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0064 }
            int r5 = r5 >> 16
            int r5 = 41 - r5
            long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0064 }
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            int r6 = 10025 - r11
            int r7 = android.graphics.Color.alpha(r4)     // Catch:{ all -> 0x0064 }
            int r7 = r7 + 12278
            char r7 = (char) r7     // Catch:{ all -> 0x0064 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r7)     // Catch:{ all -> 0x0064 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0064 }
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ all -> 0x0064 }
            r6[r4] = r0     // Catch:{ all -> 0x0064 }
            java.lang.reflect.Method r5 = r5.getMethod(r1, r6)     // Catch:{ all -> 0x0064 }
            r5.invoke(r3, r8)     // Catch:{ all -> 0x0064 }
            return
        L_0x0064:
            r5 = move-exception
            java.lang.Throwable r6 = r5.getCause()     // Catch:{ Exception -> 0x0076 }
            if (r6 == 0) goto L_0x006c
            throw r6     // Catch:{ Exception -> 0x0076 }
        L_0x006c:
            throw r5     // Catch:{ Exception -> 0x0076 }
        L_0x006d:
            r5 = move-exception
            java.lang.Throwable r6 = r5.getCause()     // Catch:{ Exception -> 0x0076 }
            if (r6 == 0) goto L_0x0075
            throw r6     // Catch:{ Exception -> 0x0076 }
        L_0x0075:
            throw r5     // Catch:{ Exception -> 0x0076 }
        L_0x0076:
            r5 = move-exception
            java.lang.String r6 = "An exception occurred while stop service detecting method 14. Details: {0}"
            java.lang.Object[] r7 = new java.lang.Object[r2]
            java.lang.String r8 = r5.getMessage()
            r7[r4] = r8
            r8 = 3
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x00ba }
            r10 = 2
            r9[r10] = r7     // Catch:{ all -> 0x00ba }
            r9[r2] = r6     // Catch:{ all -> 0x00ba }
            r9[r4] = r5     // Catch:{ all -> 0x00ba }
            java.lang.String r5 = ""
            int r5 = android.os.Process.getGidForName(r5)     // Catch:{ all -> 0x00ba }
            int r5 = 40 - r5
            int r6 = android.graphics.Color.argb(r4, r4, r4, r4)     // Catch:{ all -> 0x00ba }
            int r6 = r6 + 10024
            int r7 = android.view.KeyEvent.getDeadChar(r4, r4)     // Catch:{ all -> 0x00ba }
            int r7 = r7 + 12278
            char r7 = (char) r7     // Catch:{ all -> 0x00ba }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r7)     // Catch:{ all -> 0x00ba }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x00ba }
            java.lang.Class[] r6 = new java.lang.Class[r8]     // Catch:{ all -> 0x00ba }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r6[r4] = r7     // Catch:{ all -> 0x00ba }
            r6[r2] = r0     // Catch:{ all -> 0x00ba }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r6[r10] = r0     // Catch:{ all -> 0x00ba }
            java.lang.reflect.Method r0 = r5.getMethod(r1, r6)     // Catch:{ all -> 0x00ba }
            r0.invoke(r3, r9)     // Catch:{ all -> 0x00ba }
            return
        L_0x00ba:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00c2
            throw r1
        L_0x00c2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.security.BuildConfig.CancelReason():void");
    }

    @Nullable
    public final String getCode() {
        return this.getCode;
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        values values2;
        if (iBinder == null) {
            values2 = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.geocomply.security.IIsolatedService");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof values)) {
                values2 = new values.C0134values.C0135values(iBinder);
            } else {
                values2 = (values) queryLocalInterface;
            }
        }
        this.CancelReason = values2;
        this.BuildConfig = Boolean.TRUE;
        try {
            ((Class) getCode.CancelReason((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 40, TextUtils.getCapsMode("", 0, 0) + 10024, (char) (TextUtils.indexOf("", '0', 0, 0) + 12279))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{"Bounded service detecting method 14"});
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        this.BuildConfig = Boolean.FALSE;
        try {
            ((Class) getCode.CancelReason(41 - TextUtils.getTrimmedLength(""), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 10024, (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 12278))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{"Unbounded service detecting method 14"});
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    @Nullable
    public final Boolean valueOf() {
        return this.BuildConfig;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean getCode(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = "values"
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.Boolean r3 = r13.BuildConfig
            boolean r2 = r2.equals(r3)
            r3 = 0
            if (r2 == 0) goto L_0x00c5
            r2 = 0
            r4 = 2
            r5 = 1
            com.geocomply.security.values r6 = r13.CancelReason     // Catch:{ Exception -> 0x0075 }
            java.lang.String r14 = r6.BuildConfig(r14)     // Catch:{ Exception -> 0x0075 }
            java.lang.String r6 = "Method 14 detectResult is = "
            java.lang.String r7 = java.lang.String.valueOf(r14)     // Catch:{ Exception -> 0x0075 }
            java.lang.String r6 = r6.concat(r7)     // Catch:{ Exception -> 0x0075 }
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x006c }
            r7[r3] = r6     // Catch:{ all -> 0x006c }
            int r6 = android.view.View.MeasureSpec.getMode(r3)     // Catch:{ all -> 0x006c }
            int r6 = 41 - r6
            int r8 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x006c }
            int r8 = r8 >> 24
            int r8 = 10024 - r8
            int r9 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x006c }
            int r9 = r9 >> 16
            int r9 = r9 + 12278
            char r9 = (char) r9     // Catch:{ all -> 0x006c }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r8, r9)     // Catch:{ all -> 0x006c }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x006c }
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch:{ all -> 0x006c }
            r8[r3] = r0     // Catch:{ all -> 0x006c }
            java.lang.reflect.Method r6 = r6.getMethod(r1, r8)     // Catch:{ all -> 0x006c }
            r6.invoke(r2, r7)     // Catch:{ all -> 0x006c }
            boolean r6 = android.text.TextUtils.isEmpty(r14)     // Catch:{ Exception -> 0x0075 }
            if (r6 != 0) goto L_0x00c5
            java.lang.String r6 = "&&&"
            java.lang.String[] r14 = r14.split(r6)     // Catch:{ Exception -> 0x0075 }
            int r6 = r14.length     // Catch:{ Exception -> 0x0075 }
            if (r6 < r4) goto L_0x00c5
            java.lang.String r6 = "true"
            r7 = r14[r3]     // Catch:{ Exception -> 0x0075 }
            boolean r6 = r6.equals(r7)     // Catch:{ Exception -> 0x0075 }
            r14 = r14[r5]     // Catch:{ Exception -> 0x006a }
            r13.getCode = r14     // Catch:{ Exception -> 0x006a }
            goto L_0x00ba
        L_0x006a:
            r14 = move-exception
            goto L_0x0077
        L_0x006c:
            r14 = move-exception
            java.lang.Throwable r6 = r14.getCause()     // Catch:{ Exception -> 0x0075 }
            if (r6 == 0) goto L_0x0074
            throw r6     // Catch:{ Exception -> 0x0075 }
        L_0x0074:
            throw r14     // Catch:{ Exception -> 0x0075 }
        L_0x0075:
            r14 = move-exception
            r6 = 0
        L_0x0077:
            java.lang.String r7 = "An exception occurred while detecting method 14. Details: {0}"
            java.lang.Object[] r8 = new java.lang.Object[r5]
            java.lang.String r9 = r14.getMessage()
            r8[r3] = r9
            r9 = 3
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x00bc }
            r10[r4] = r8     // Catch:{ all -> 0x00bc }
            r10[r5] = r7     // Catch:{ all -> 0x00bc }
            r10[r3] = r14     // Catch:{ all -> 0x00bc }
            long r7 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)     // Catch:{ all -> 0x00bc }
            r11 = 0
            int r14 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            int r14 = 40 - r14
            int r7 = android.widget.ExpandableListView.getPackedPositionGroup(r11)     // Catch:{ all -> 0x00bc }
            int r7 = r7 + 10024
            int r8 = android.graphics.ImageFormat.getBitsPerPixel(r3)     // Catch:{ all -> 0x00bc }
            int r8 = 12277 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x00bc }
            java.lang.Object r14 = com.geocomply.client.getCode.CancelReason(r14, r7, r8)     // Catch:{ all -> 0x00bc }
            java.lang.Class r14 = (java.lang.Class) r14     // Catch:{ all -> 0x00bc }
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x00bc }
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            r7[r3] = r8     // Catch:{ all -> 0x00bc }
            r7[r5] = r0     // Catch:{ all -> 0x00bc }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r7[r4] = r0     // Catch:{ all -> 0x00bc }
            java.lang.reflect.Method r14 = r14.getMethod(r1, r7)     // Catch:{ all -> 0x00bc }
            r14.invoke(r2, r10)     // Catch:{ all -> 0x00bc }
        L_0x00ba:
            r3 = r6
            goto L_0x00c5
        L_0x00bc:
            r14 = move-exception
            java.lang.Throwable r0 = r14.getCause()
            if (r0 == 0) goto L_0x00c4
            throw r0
        L_0x00c4:
            throw r14
        L_0x00c5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.security.BuildConfig.getCode(java.lang.String):boolean");
    }
}
