package com.geocomply.internal;

import android.graphics.Color;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.geocomply.client.Error;
import com.geocomply.client.fromCode;
import com.geocomply.client.getCode;
import com.geocomply.interfaces.ILogger;
import com.google.firebase.perf.FirebasePerformance;
import com.plaid.internal.f;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import java.net.HttpURLConnection;
import java.util.Observer;
import javax.net.ssl.SSLException;
import org.json.JSONObject;

public final class invalidateUserSession implements GeoComplyClientBootBroadcastReceiver {
    private static boolean ClientDeviceConfigListenerNotFoundException = true;
    private static int clear = 1;
    private static char[] fromCode = {251, 295, 294, 300, 285, 229, 268, 305, 296, 249, 283, 301, 288, 298, 289, 306, 281};
    private static boolean getCustomFields = true;
    private static int keySet;
    private static int put = f.SDK_ASSET_ILLUSTRATION_PLAID_PINWHEEL_TEXT_VALUE;
    private String BuildConfig;
    private String CancelReason;
    private Object CustomFields$679efe1c = null;
    protected int getCode = 0;
    private int getMessage = SrvAppDelegateImpl.MILLIS_IN_MINUTE;
    protected int valueOf = fromCode.NONE.getCode();
    protected int values = Error.NONE.getCode();

    public enum CancelReason {
        POST(FirebasePerformance.HttpMethod.POST),
        GET(FirebasePerformance.HttpMethod.GET);
        
        public final String CancelReason;

        private CancelReason(String str) {
            this.CancelReason = str;
        }
    }

    public invalidateUserSession(@NonNull String str, @NonNull String str2) {
        this.BuildConfig = str;
        this.CancelReason = str2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v4, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0040 A[Catch:{ Exception -> 0x0022, all -> 0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ee A[SYNTHETIC, Splitter:B:38:0x00ee] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x013a A[SYNTHETIC, Splitter:B:54:0x013a] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0175 A[SYNTHETIC, Splitter:B:64:0x0175] */
    /* JADX WARNING: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.HashMap<java.lang.String, java.lang.Object> CancelReason(java.lang.String r21, boolean r22) {
        /*
            r20 = this;
            r1 = r20
            r2 = 48
            r3 = 0
            java.lang.String r5 = "values"
            java.lang.String r6 = ""
            r7 = 2
            r8 = 0
            r9 = 1
            r10 = 0
            if (r22 == 0) goto L_0x0025
            java.lang.Object r0 = r1.CustomFields$679efe1c     // Catch:{ Exception -> 0x0022, all -> 0x001e }
            if (r0 == 0) goto L_0x0025
            java.lang.String r0 = new java.lang.String     // Catch:{ Exception -> 0x0022, all -> 0x001e }
            byte[] r11 = r20.getCode(r21)     // Catch:{ Exception -> 0x0022, all -> 0x001e }
            r0.<init>(r11)     // Catch:{ Exception -> 0x0022, all -> 0x001e }
            goto L_0x003e
        L_0x001e:
            r0 = move-exception
            r11 = r8
            goto L_0x0138
        L_0x0022:
            r0 = move-exception
            r11 = r8
            goto L_0x0091
        L_0x0025:
            if (r22 != 0) goto L_0x0029
            r0 = 1
            goto L_0x002a
        L_0x0029:
            r0 = 0
        L_0x002a:
            if (r0 == 0) goto L_0x003d
            int r0 = keySet
            int r0 = r0 + 51
            int r11 = r0 % 128
            clear = r11
            int r0 = r0 % r7
            if (r0 != 0) goto L_0x003a
            r0 = 51
            int r0 = r0 / r10
        L_0x003a:
            r0 = r21
            goto L_0x003e
        L_0x003d:
            r0 = r8
        L_0x003e:
            if (r0 == 0) goto L_0x0171
            java.io.ByteArrayInputStream r11 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x0022, all -> 0x001e }
            byte[] r0 = r0.getBytes()     // Catch:{ Exception -> 0x0022, all -> 0x001e }
            r11.<init>(r0)     // Catch:{ Exception -> 0x0022, all -> 0x001e }
            java.lang.Object[] r0 = new java.lang.Object[r9]     // Catch:{ all -> 0x0087 }
            r0[r10] = r11     // Catch:{ all -> 0x0087 }
            int r12 = android.widget.ExpandableListView.getPackedPositionGroup(r3)     // Catch:{ all -> 0x0087 }
            int r12 = 42 - r12
            int r13 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0087 }
            int r13 = r13 >> 16
            int r13 = r13 + 11138
            r14 = 61398(0xefd6, float:8.6037E-41)
            int r15 = android.text.TextUtils.indexOf(r6, r2, r10)     // Catch:{ all -> 0x0087 }
            int r15 = r15 + r14
            char r14 = (char) r15     // Catch:{ all -> 0x0087 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r14)     // Catch:{ all -> 0x0087 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0087 }
            java.lang.String r13 = "CancelReason"
            java.lang.Class[] r14 = new java.lang.Class[r9]     // Catch:{ all -> 0x0087 }
            java.lang.Class<java.io.InputStream> r15 = java.io.InputStream.class
            r14[r10] = r15     // Catch:{ all -> 0x0087 }
            java.lang.reflect.Method r12 = r12.getMethod(r13, r14)     // Catch:{ all -> 0x0087 }
            java.lang.Object r0 = r12.invoke(r8, r0)     // Catch:{ all -> 0x0087 }
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch:{ all -> 0x0087 }
            int r2 = clear
            int r2 = r2 + 57
            int r3 = r2 % 128
            keySet = r3
            int r2 = r2 % r7
            goto L_0x0173
        L_0x0087:
            r0 = move-exception
            java.lang.Throwable r12 = r0.getCause()     // Catch:{ Exception -> 0x0090 }
            if (r12 == 0) goto L_0x008f
            throw r12     // Catch:{ Exception -> 0x0090 }
        L_0x008f:
            throw r0     // Catch:{ Exception -> 0x0090 }
        L_0x0090:
            r0 = move-exception
        L_0x0091:
            com.geocomply.client.Error r12 = com.geocomply.client.Error.UNEXPECTED     // Catch:{ all -> 0x0137 }
            int r12 = r12.getCode()     // Catch:{ all -> 0x0137 }
            r1.values = r12     // Catch:{ all -> 0x0137 }
            java.lang.String r12 = "{0} - An exception occurred while decrypting response. Error: {1}. Details: {2}"
            r13 = 3
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0137 }
            java.lang.String r15 = CancelReason()     // Catch:{ all -> 0x0137 }
            r14[r10] = r15     // Catch:{ all -> 0x0137 }
            int r15 = r1.values     // Catch:{ all -> 0x0137 }
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ all -> 0x0137 }
            r14[r9] = r15     // Catch:{ all -> 0x0137 }
            java.lang.String r15 = r0.getMessage()     // Catch:{ all -> 0x0137 }
            r14[r7] = r15     // Catch:{ all -> 0x0137 }
            java.lang.Object[] r15 = new java.lang.Object[r13]     // Catch:{ all -> 0x012e }
            r15[r7] = r14     // Catch:{ all -> 0x012e }
            r15[r9] = r12     // Catch:{ all -> 0x012e }
            r15[r10] = r0     // Catch:{ all -> 0x012e }
            int r0 = android.view.MotionEvent.axisFromString(r6)     // Catch:{ all -> 0x012e }
            int r0 = r0 + 42
            long r16 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x012e }
            r18 = -1
            int r12 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            int r12 = 10025 - r12
            int r2 = android.text.TextUtils.indexOf(r6, r2, r10, r10)     // Catch:{ all -> 0x012e }
            int r2 = 12277 - r2
            char r2 = (char) r2     // Catch:{ all -> 0x012e }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r12, r2)     // Catch:{ all -> 0x012e }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x012e }
            java.lang.Class[] r2 = new java.lang.Class[r13]     // Catch:{ all -> 0x012e }
            java.lang.Class<java.lang.Throwable> r12 = java.lang.Throwable.class
            r2[r10] = r12     // Catch:{ all -> 0x012e }
            java.lang.Class<java.lang.String> r12 = java.lang.String.class
            r2[r9] = r12     // Catch:{ all -> 0x012e }
            java.lang.Class<java.lang.Object[]> r12 = java.lang.Object[].class
            r2[r7] = r12     // Catch:{ all -> 0x012e }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r2)     // Catch:{ all -> 0x012e }
            r0.invoke(r8, r15)     // Catch:{ all -> 0x012e }
            if (r11 == 0) goto L_0x01aa
            java.lang.Object[] r0 = new java.lang.Object[r9]     // Catch:{ all -> 0x0125 }
            r0[r10] = r11     // Catch:{ all -> 0x0125 }
            int r2 = android.view.MotionEvent.axisFromString(r6)     // Catch:{ all -> 0x0125 }
            int r2 = r2 + 65
            int r6 = android.view.KeyEvent.getDeadChar(r10, r10)     // Catch:{ all -> 0x0125 }
            int r6 = 10188 - r6
            long r11 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0125 }
            int r13 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            int r13 = r13 + -1
            char r3 = (char) r13     // Catch:{ all -> 0x0125 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r6, r3)     // Catch:{ all -> 0x0125 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0125 }
            java.lang.Class[] r3 = new java.lang.Class[r9]     // Catch:{ all -> 0x0125 }
            java.lang.Class<java.io.Closeable> r4 = java.io.Closeable.class
            r3[r10] = r4     // Catch:{ all -> 0x0125 }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r3)     // Catch:{ all -> 0x0125 }
            r2.invoke(r8, r0)     // Catch:{ all -> 0x0125 }
            int r0 = keySet
            int r0 = r0 + 65
            int r2 = r0 % 128
            clear = r2
            int r0 = r0 % r7
            goto L_0x01aa
        L_0x0125:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x012d
            throw r2
        L_0x012d:
            throw r0
        L_0x012e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0137 }
            if (r2 == 0) goto L_0x0136
            throw r2     // Catch:{ all -> 0x0137 }
        L_0x0136:
            throw r0     // Catch:{ all -> 0x0137 }
        L_0x0137:
            r0 = move-exception
        L_0x0138:
            if (r11 == 0) goto L_0x0170
            java.lang.Object[] r2 = new java.lang.Object[r9]     // Catch:{ all -> 0x0167 }
            r2[r10] = r11     // Catch:{ all -> 0x0167 }
            int r3 = android.os.Process.myTid()     // Catch:{ all -> 0x0167 }
            int r3 = r3 >> 22
            int r3 = 64 - r3
            int r4 = android.graphics.drawable.Drawable.resolveOpacity(r10, r10)     // Catch:{ all -> 0x0167 }
            int r4 = 10188 - r4
            int r6 = android.view.MotionEvent.axisFromString(r6)     // Catch:{ all -> 0x0167 }
            int r6 = -1 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x0167 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r6)     // Catch:{ all -> 0x0167 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0167 }
            java.lang.Class[] r4 = new java.lang.Class[r9]     // Catch:{ all -> 0x0167 }
            java.lang.Class<java.io.Closeable> r6 = java.io.Closeable.class
            r4[r10] = r6     // Catch:{ all -> 0x0167 }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch:{ all -> 0x0167 }
            r3.invoke(r8, r2)     // Catch:{ all -> 0x0167 }
            goto L_0x0170
        L_0x0167:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x016f
            throw r2
        L_0x016f:
            throw r0
        L_0x0170:
            throw r0
        L_0x0171:
            r0 = r8
            r11 = r0
        L_0x0173:
            if (r11 == 0) goto L_0x01a9
            java.lang.Object[] r2 = new java.lang.Object[r9]     // Catch:{ all -> 0x01a0 }
            r2[r10] = r11     // Catch:{ all -> 0x01a0 }
            int r3 = android.graphics.drawable.Drawable.resolveOpacity(r10, r10)     // Catch:{ all -> 0x01a0 }
            int r3 = 64 - r3
            int r4 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x01a0 }
            int r4 = r4 >> 16
            int r4 = r4 + 10188
            int r6 = android.text.TextUtils.getOffsetAfter(r6, r10)     // Catch:{ all -> 0x01a0 }
            char r6 = (char) r6     // Catch:{ all -> 0x01a0 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r6)     // Catch:{ all -> 0x01a0 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x01a0 }
            java.lang.Class[] r4 = new java.lang.Class[r9]     // Catch:{ all -> 0x01a0 }
            java.lang.Class<java.io.Closeable> r6 = java.io.Closeable.class
            r4[r10] = r6     // Catch:{ all -> 0x01a0 }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch:{ all -> 0x01a0 }
            r3.invoke(r8, r2)     // Catch:{ all -> 0x01a0 }
            goto L_0x01a9
        L_0x01a0:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01a8
            throw r2
        L_0x01a8:
            throw r0
        L_0x01a9:
            r8 = r0
        L_0x01aa:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.invalidateUserSession.CancelReason(java.lang.String, boolean):java.util.HashMap");
    }

    public final int getCode() {
        int i10 = clear + 41;
        keySet = i10 % 128;
        if (!(i10 % 2 != 0)) {
            return this.values;
        }
        int i11 = 44 / 0;
        return this.values;
    }

    public final void valueOf(@NonNull JSONObject jSONObject, @NonNull Observer observer) {
        int i10 = keySet + 21;
        clear = i10 % 128;
        char c10 = i10 % 2 == 0 ? '/' : '\\';
        String jSONObject2 = jSONObject.toString();
        if (c10 != '\\') {
            values("/v1/geolocation", jSONObject2, observer, CancelReason.POST);
            int i11 = 17 / 0;
            return;
        }
        values("/v1/geolocation", jSONObject2, observer, CancelReason.POST);
    }

    public final int values() {
        int i10 = clear;
        int i11 = i10 + 87;
        keySet = i11 % 128;
        if ((i11 % 2 != 0 ? '-' : 'E') != '-') {
            int i12 = this.valueOf;
            int i13 = i10 + 41;
            keySet = i13 % 128;
            if ((i13 % 2 != 0 ? 10 : 'K') != 10) {
                return i12;
            }
            throw null;
        }
        throw null;
    }

    public final void values(HttpURLConnection httpURLConnection, ILogger iLogger) throws SSLException {
        int i10 = keySet + 85;
        clear = i10 % 128;
        int i11 = i10 % 2;
    }

    public final void values$d03a891(@NonNull Object obj) {
        int i10 = keySet;
        int i11 = i10 + 59;
        clear = i11 % 128;
        int i12 = i11 % 2;
        this.CustomFields$679efe1c = obj;
        int i13 = i10 + 75;
        clear = i13 % 128;
        int i14 = i13 % 2;
    }

    private byte[] getCode(String str) throws Exception {
        int i10 = keySet + 99;
        clear = i10 % 128;
        int i11 = i10 % 2;
        Object obj = this.CustomFields$679efe1c;
        try {
            boolean z10 = false;
            byte[] bArr = (byte[]) ((Class) getCode.CancelReason(Color.red(0) + 48, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 9924, (char) (-1 - ((byte) KeyEvent.getModifierMetaStateMask())))).getMethod("values", new Class[]{byte[].class}).invoke(obj, new Object[]{Base64.decode(str, 2)});
            int i12 = clear + 27;
            keySet = i12 % 128;
            if (i12 % 2 != 0) {
                z10 = true;
            }
            if (!z10) {
                return bArr;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private static String valueOf() {
        int i10 = clear;
        int i11 = i10 + 17;
        keySet = i11 % 128;
        int i12 = i11 % 2;
        int i13 = i10 + 93;
        keySet = i13 % 128;
        int i14 = i13 % 2;
        return "application/json; charset=UTF-8";
    }

    public final void values(@NonNull Observer observer) {
        int i10 = keySet + 107;
        clear = i10 % 128;
        int i11 = i10 % 2;
        values("/v1/handshake", (String) null, observer, CancelReason.GET);
        int i12 = keySet + 103;
        clear = i12 % 128;
        int i13 = i12 % 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void values(java.lang.String r17, java.lang.String r18, @androidx.annotation.NonNull java.util.Observer r19, com.geocomply.internal.invalidateUserSession.CancelReason r20) {
        /*
            r16 = this;
            r1 = r16
            com.geocomply.client.Error r0 = com.geocomply.client.Error.NONE
            int r0 = r0.getCode()
            r1.values = r0
            com.geocomply.client.fromCode r0 = com.geocomply.client.fromCode.NONE
            int r0 = r0.getCode()
            r1.valueOf = r0
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            int r0 = android.view.ViewConfiguration.getTapTimeout()
            int r0 = r0 >> 16
            int r0 = r0 + 127
            r10 = 1
            java.lang.Object[] r2 = new java.lang.Object[r10]
            r11 = 0
            java.lang.String r3 = ""
            CancelReason(r11, r0, r11, r3, r2)
            r12 = 0
            r0 = r2[r12]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r2 = valueOf()
            r4.put(r0, r2)
            int r0 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r0 = r0 >> 8
            int r0 = 127 - r0
            java.lang.Object[] r2 = new java.lang.Object[r10]
            java.lang.String r3 = ""
            CancelReason(r11, r0, r11, r3, r2)
            r0 = r2[r12]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r2 = valueOf()
            r4.put(r0, r2)
            java.lang.String r0 = ""
            int r2 = android.text.TextUtils.getOffsetAfter(r0, r12)
            int r2 = 127 - r2
            java.lang.Object[] r3 = new java.lang.Object[r10]
            java.lang.String r5 = ""
            CancelReason(r11, r2, r11, r5, r3)
            r2 = r3[r12]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.String r3 = r1.CancelReason
            r4.put(r2, r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r1.BuildConfig
            r2.append(r3)
            r3 = r17
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            r13 = 2
            com.geocomply.internal.onBluetoothPermissionNotGranted$values r7 = new com.geocomply.internal.onBluetoothPermissionNotGranted$values     // Catch:{ Exception -> 0x00e6 }
            r7.<init>()     // Catch:{ Exception -> 0x00e6 }
            r7.values()     // Catch:{ Exception -> 0x00e6 }
            int r2 = r1.getMessage     // Catch:{ Exception -> 0x00e6 }
            r7.CancelReason((int) r2)     // Catch:{ Exception -> 0x00e6 }
            int r2 = r1.getMessage     // Catch:{ Exception -> 0x00e6 }
            r7.values((int) r2)     // Catch:{ Exception -> 0x00e6 }
            com.geocomply.internal.invalidateUserSession$3 r2 = new com.geocomply.internal.invalidateUserSession$3     // Catch:{ Exception -> 0x00e6 }
            r5 = r19
            r2.<init>(r5)     // Catch:{ Exception -> 0x00e6 }
            r5 = r20
            java.lang.String r6 = r5.CancelReason     // Catch:{ Exception -> 0x00e6 }
            r8 = 0
            int r5 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x00dd }
            int r5 = r5 >> 16
            int r5 = 41 - r5
            int r0 = android.view.KeyEvent.keyCodeFromString(r0)     // Catch:{ all -> 0x00dd }
            int r0 = r0 + 10024
            r14 = 0
            int r9 = android.widget.ExpandableListView.getPackedPositionChild(r14)     // Catch:{ all -> 0x00dd }
            int r9 = r9 + 12279
            char r9 = (char) r9     // Catch:{ all -> 0x00dd }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r5, r0, r9)     // Catch:{ all -> 0x00dd }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00dd }
            java.lang.String r5 = "BuildConfig"
            java.lang.reflect.Method r0 = r0.getMethod(r5, r11)     // Catch:{ all -> 0x00dd }
            java.lang.Object r0 = r0.invoke(r11, r11)     // Catch:{ all -> 0x00dd }
            r9 = r0
            com.geocomply.interfaces.ILogger r9 = (com.geocomply.interfaces.ILogger) r9     // Catch:{ all -> 0x00dd }
            r5 = r18
            r2.BuildConfig(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x00e6 }
            int r0 = keySet
            int r0 = r0 + 71
            int r2 = r0 % 128
            clear = r2
            int r0 = r0 % r13
            return
        L_0x00dd:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x00e6 }
            if (r2 == 0) goto L_0x00e5
            throw r2     // Catch:{ Exception -> 0x00e6 }
        L_0x00e5:
            throw r0     // Catch:{ Exception -> 0x00e6 }
        L_0x00e6:
            r0 = move-exception
            com.geocomply.client.Error r2 = com.geocomply.client.Error.SERVER_COMMUNICATION
            int r2 = r2.getCode()
            r1.values = r2
            java.lang.String r2 = "{0} - An exception occurred while sending a request to GeoEngine. Details: {1}"
            java.lang.Object[] r3 = new java.lang.Object[r13]
            java.lang.String r4 = CancelReason()
            r3[r12] = r4
            java.lang.String r4 = r0.getMessage()
            r3[r10] = r4
            r4 = 3
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x013f }
            r5[r13] = r3     // Catch:{ all -> 0x013f }
            r5[r10] = r2     // Catch:{ all -> 0x013f }
            r5[r12] = r0     // Catch:{ all -> 0x013f }
            int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x013f }
            int r0 = r0 >> 16
            int r0 = r0 + 41
            int r2 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x013f }
            int r2 = r2 >> 8
            int r2 = r2 + 10024
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x013f }
            int r3 = r3 >> 16
            int r3 = 12278 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x013f }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r2, r3)     // Catch:{ all -> 0x013f }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x013f }
            java.lang.String r2 = "values"
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch:{ all -> 0x013f }
            java.lang.Class<java.lang.Throwable> r4 = java.lang.Throwable.class
            r3[r12] = r4     // Catch:{ all -> 0x013f }
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            r3[r10] = r4     // Catch:{ all -> 0x013f }
            java.lang.Class<java.lang.Object[]> r4 = java.lang.Object[].class
            r3[r13] = r4     // Catch:{ all -> 0x013f }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r3)     // Catch:{ all -> 0x013f }
            r0.invoke(r11, r5)     // Catch:{ all -> 0x013f }
            return
        L_0x013f:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0147
            throw r2
        L_0x0147:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.invalidateUserSession.values(java.lang.String, java.lang.String, java.util.Observer, com.geocomply.internal.invalidateUserSession$CancelReason):void");
    }

    protected static String CancelReason() {
        int i10 = keySet + 23;
        int i11 = i10 % 128;
        clear = i11;
        if (!(i10 % 2 == 0)) {
            int i12 = i11 + 21;
            keySet = i12 % 128;
            if ((i12 % 2 != 0 ? '3' : 'M') == 'M') {
                return "CarbonService";
            }
            throw null;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void CancelReason(int[] r6, int r7, java.lang.String r8, java.lang.String r9, java.lang.Object[] r10) {
        /*
            if (r9 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r9 = r9.getBytes(r0)
        L_0x0008:
            byte[] r9 = (byte[]) r9
            if (r8 == 0) goto L_0x0010
            char[] r8 = r8.toCharArray()
        L_0x0010:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.geocomply.internal.getWorkInfosLiveData.CancelReason
            monitor-enter(r0)
            char[] r1 = fromCode     // Catch:{ all -> 0x00a9 }
            int r2 = put     // Catch:{ all -> 0x00a9 }
            boolean r3 = getCustomFields     // Catch:{ all -> 0x00a9 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r6 = r9.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r6     // Catch:{ all -> 0x00a9 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0025:
            int r8 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r8 >= r3) goto L_0x0042
            int r8 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            byte r3 = r9[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r6[r8] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0025
        L_0x0042:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r7.<init>(r6)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r7
            return
        L_0x004b:
            boolean r9 = ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00a9 }
            if (r9 == 0) goto L_0x007c
            int r6 = r8.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r6     // Catch:{ all -> 0x00a9 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0056:
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r9 >= r3) goto L_0x0073
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            char r3 = r8[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r6[r9] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r7.<init>(r6)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r7
            return
        L_0x007c:
            int r8 = r6.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r8     // Catch:{ all -> 0x00a9 }
            char[] r8 = new char[r8]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0083:
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r9 >= r3) goto L_0x00a0
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            r3 = r6[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r8[r9] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0083
        L_0x00a0:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r6.<init>(r8)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r6
            return
        L_0x00a9:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.invalidateUserSession.CancelReason(int[], int, java.lang.String, java.lang.String, java.lang.Object[]):void");
    }
}
