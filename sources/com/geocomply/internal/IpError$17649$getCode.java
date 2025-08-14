package com.geocomply.internal;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.geocomply.client.getCode;
import com.plaid.internal.f;
import java.net.UnknownHostException;

public final class IpError$17649$getCode {
    private static int DisabledBluetoothException = 1;
    private static int EncryptRequestException;
    private static long getCustomFields;
    private static int keySet;
    private String BuildConfig;
    private String CancelReason;
    private String ClientDeviceConfigListenerNotFoundException;
    private String CustomFields;
    private int clear;
    private String fromCode;
    private int get;
    private String getCode;
    private String getMessage;
    private byte[] put;
    private int remove;
    private String valueOf;
    private byte[] values;

    static {
        CustomFields();
        Process.myPid();
        SystemClock.elapsedRealtime();
        ViewConfiguration.getTouchSlop();
        Color.alpha(0);
        ViewConfiguration.getGlobalActionKeyTimeout();
        KeyEvent.keyCodeFromString("");
        View.getDefaultSize(0, 0);
        ViewConfiguration.getJumpTapTimeout();
        TypedValue.complexToFloat(0);
        MotionEvent.axisFromString("");
        TextUtils.getTrimmedLength("");
        TextUtils.indexOf("", "", 0);
        PointF.length(0.0f, 0.0f);
        ExpandableListView.getPackedPositionType(0);
        ViewConfiguration.getLongPressTimeout();
        SystemClock.uptimeMillis();
        ViewConfiguration.getScrollFriction();
        TextUtils.indexOf("", '0');
        ImageFormat.getBitsPerPixel(0);
        KeyEvent.normalizeMetaState(0);
        TextUtils.getTrimmedLength("");
        ViewConfiguration.getLongPressTimeout();
        ViewConfiguration.getFadingEdgeLength();
        Color.rgb(0, 0, 0);
        View.resolveSize(0, 0);
        TextUtils.indexOf("", '0', 0);
        int i10 = EncryptRequestException + 43;
        DisabledBluetoothException = i10 % 128;
        int i11 = i10 % 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public IpError$17649$getCode(java.lang.String r16, java.lang.String r17, java.lang.String r18, byte[] r19, int r20, int r21, java.lang.String r22, java.lang.String r23) throws java.net.UnknownHostException {
        /*
            r15 = this;
            r1 = r15
            r0 = r18
            r2 = r19
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.String r4 = "BuildConfig"
            r15.<init>()
            int r5 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r5 = r5 >> 16
            int r6 = r5 + 2
            int r5 = android.view.ViewConfiguration.getTouchSlop()
            int r5 = r5 >> 8
            int r7 = r5 + 236
            int r5 = android.view.ViewConfiguration.getTouchSlop()
            int r5 = r5 >> 8
            r12 = 1
            int r10 = r5 + 1
            java.lang.Object[] r5 = new java.lang.Object[r12]
            r8 = 1
            java.lang.String r9 = "�\u0004"
            r11 = r5
            valueOf(r6, r7, r8, r9, r10, r11)
            r6 = 0
            r5 = r5[r6]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            r1.valueOf = r5
            java.lang.Object[] r7 = new java.lang.Object[r12]     // Catch:{ all -> 0x0100 }
            r7[r6] = r5     // Catch:{ all -> 0x0100 }
            int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0100 }
            int r5 = r5 >> 16
            int r5 = r5 + 36
            int r8 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0100 }
            int r8 = r8 >> 16
            int r8 = 10477 - r8
            int r9 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0100 }
            int r9 = r9 >> 16
            char r9 = (char) r9     // Catch:{ all -> 0x0100 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r8, r9)     // Catch:{ all -> 0x0100 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0100 }
            java.lang.Class[] r8 = new java.lang.Class[r12]     // Catch:{ all -> 0x0100 }
            r8[r6] = r3     // Catch:{ all -> 0x0100 }
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r4, r8)     // Catch:{ all -> 0x0100 }
            r8 = 0
            java.lang.Object r5 = r5.invoke(r8, r7)     // Catch:{ all -> 0x0100 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0100 }
            r1.BuildConfig = r5
            r5 = -1
            r1.remove = r5
            r1.clear = r5
            r7 = r21
            r1.get = r7
            r7 = r22
            r1.getMessage = r7
            r7 = r23
            r1.fromCode = r7
            r7 = r16
            r1.CancelReason = r7
            r7 = r17
            r1.getCode = r7
            r1.valueOf = r0
            java.lang.Object[] r7 = new java.lang.Object[r12]     // Catch:{ all -> 0x00f7 }
            r7[r6] = r0     // Catch:{ all -> 0x00f7 }
            long r9 = android.widget.ExpandableListView.getPackedPositionForGroup(r6)     // Catch:{ all -> 0x00f7 }
            r13 = 0
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            int r0 = 36 - r0
            int r9 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x00f7 }
            int r9 = r9 >> 16
            int r9 = r9 + 10477
            int r10 = android.view.Gravity.getAbsoluteGravity(r6, r6)     // Catch:{ all -> 0x00f7 }
            char r10 = (char) r10     // Catch:{ all -> 0x00f7 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r9, r10)     // Catch:{ all -> 0x00f7 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00f7 }
            java.lang.Class[] r9 = new java.lang.Class[r12]     // Catch:{ all -> 0x00f7 }
            r9[r6] = r3     // Catch:{ all -> 0x00f7 }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r9)     // Catch:{ all -> 0x00f7 }
            java.lang.Object r0 = r0.invoke(r8, r7)     // Catch:{ all -> 0x00f7 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x00f7 }
            r1.BuildConfig = r0
            r0 = r20
            r1.remove = r0
            r1.values = r2
            java.lang.Object[] r0 = new java.lang.Object[r12]     // Catch:{ all -> 0x00ee }
            r0[r6] = r2     // Catch:{ all -> 0x00ee }
            int r2 = android.widget.ExpandableListView.getPackedPositionType(r13)     // Catch:{ all -> 0x00ee }
            int r2 = 36 - r2
            int r3 = android.view.View.MeasureSpec.getMode(r6)     // Catch:{ all -> 0x00ee }
            int r3 = 10477 - r3
            int r4 = android.widget.ExpandableListView.getPackedPositionChild(r13)     // Catch:{ all -> 0x00ee }
            int r5 = r5 - r4
            char r4 = (char) r5     // Catch:{ all -> 0x00ee }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ all -> 0x00ee }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x00ee }
            java.lang.String r3 = "values"
            java.lang.Class[] r4 = new java.lang.Class[r12]     // Catch:{ all -> 0x00ee }
            java.lang.Class<byte[]> r5 = byte[].class
            r4[r6] = r5     // Catch:{ all -> 0x00ee }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r4)     // Catch:{ all -> 0x00ee }
            java.lang.Object r0 = r2.invoke(r8, r0)     // Catch:{ all -> 0x00ee }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x00ee }
            r1.ClientDeviceConfigListenerNotFoundException = r0
            return
        L_0x00ee:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00f6
            throw r2
        L_0x00f6:
            throw r0
        L_0x00f7:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00ff
            throw r2
        L_0x00ff:
            throw r0
        L_0x0100:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0108
            throw r2
        L_0x0108:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.IpError$17649$getCode.<init>(java.lang.String, java.lang.String, java.lang.String, byte[], int, int, java.lang.String, java.lang.String):void");
    }

    static void CustomFields() {
        keySet = f.SDK_ASSET_ILLUSTRATION_PLAID_ATOMIC_VALUE;
        getCustomFields = 2828227594421452079L;
    }

    public final String BuildConfig() {
        String str;
        int i10 = DisabledBluetoothException;
        int i11 = i10 + 73;
        EncryptRequestException = i11 % 128;
        if ((i11 % 2 != 0 ? '+' : 27) != '+') {
            str = this.getMessage;
        } else {
            str = this.getMessage;
            int i12 = 43 / 0;
        }
        int i13 = i10 + 49;
        EncryptRequestException = i13 % 128;
        int i14 = i13 % 2;
        return str;
    }

    public final boolean CancelReason() {
        String str = this.valueOf;
        Object[] objArr = new Object[1];
        valueOf(2 - (ViewConfiguration.getFadingEdgeLength() >> 16), 236 - ExpandableListView.getPackedPositionGroup(0), true, "�\u0004", View.getDefaultSize(0, 0) + 1, objArr);
        if (!str.equalsIgnoreCase(((String) objArr[0]).intern())) {
            String str2 = this.valueOf;
            Object[] objArr2 = new Object[1];
            values("봟抻", ((Process.getThreadPriority(0) + 20) >> 6) + 57301, objArr2);
            if (!str2.equalsIgnoreCase(((String) objArr2[0]).intern())) {
                int i10 = DisabledBluetoothException + 69;
                int i11 = i10 % 128;
                EncryptRequestException = i11;
                int i12 = i10 % 2;
                int i13 = i11 + 47;
                DisabledBluetoothException = i13 % 128;
                int i14 = i13 % 2;
                return true;
            }
        }
        return false;
    }

    public final String getCode() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.CustomFields);
        Object[] objArr = new Object[1];
        valueOf(1 - KeyEvent.normalizeMetaState(0), 243 - View.MeasureSpec.getMode(0), false, "\u0000", Color.argb(0, 0, 0, 0) + 1, objArr);
        sb2.append(((String) objArr[0]).intern());
        sb2.append(this.clear);
        String obj = sb2.toString();
        int i10 = DisabledBluetoothException + 125;
        EncryptRequestException = i10 % 128;
        int i11 = i10 % 2;
        return obj;
    }

    public final String valueOf() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.ClientDeviceConfigListenerNotFoundException);
        Object[] objArr = new Object[1];
        valueOf((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), 243 - TextUtils.indexOf("", ""), false, "\u0000", (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), objArr);
        sb2.append(((String) objArr[0]).intern());
        sb2.append(this.remove);
        String obj = sb2.toString();
        int i10 = DisabledBluetoothException + 107;
        EncryptRequestException = i10 % 128;
        int i11 = i10 % 2;
        return obj;
    }

    public final String values() {
        int i10 = DisabledBluetoothException + 15;
        int i11 = i10 % 128;
        EncryptRequestException = i11;
        int i12 = i10 % 2;
        String str = this.CustomFields;
        int i13 = i11 + 65;
        DisabledBluetoothException = i13 % 128;
        if (!(i13 % 2 == 0)) {
            return str;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void valueOf(int r6, int r7, boolean r8, java.lang.String r9, int r10, java.lang.Object[] r11) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.geocomply.internal.WorkManager.CancelReason
            monitor-enter(r0)
            char[] r1 = new char[r6]     // Catch:{ all -> 0x0067 }
            r2 = 0
            com.geocomply.internal.WorkManager.values = r2     // Catch:{ all -> 0x0067 }
        L_0x0010:
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            if (r3 >= r6) goto L_0x002f
            char r3 = r9[r3]     // Catch:{ all -> 0x0067 }
            com.geocomply.internal.WorkManager.valueOf = r3     // Catch:{ all -> 0x0067 }
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            int r4 = com.geocomply.internal.WorkManager.valueOf     // Catch:{ all -> 0x0067 }
            int r4 = r4 + r7
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            char r4 = r1[r3]     // Catch:{ all -> 0x0067 }
            int r5 = keySet     // Catch:{ all -> 0x0067 }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = r3 + 1
            com.geocomply.internal.WorkManager.values = r3     // Catch:{ all -> 0x0067 }
            goto L_0x0010
        L_0x002f:
            if (r10 <= 0) goto L_0x0046
            com.geocomply.internal.WorkManager.BuildConfig = r10     // Catch:{ all -> 0x0067 }
            char[] r7 = new char[r6]     // Catch:{ all -> 0x0067 }
            java.lang.System.arraycopy(r1, r2, r7, r2, r6)     // Catch:{ all -> 0x0067 }
            int r9 = com.geocomply.internal.WorkManager.BuildConfig     // Catch:{ all -> 0x0067 }
            int r10 = r6 - r9
            java.lang.System.arraycopy(r7, r2, r1, r10, r9)     // Catch:{ all -> 0x0067 }
            int r9 = com.geocomply.internal.WorkManager.BuildConfig     // Catch:{ all -> 0x0067 }
            int r10 = r6 - r9
            java.lang.System.arraycopy(r7, r9, r1, r2, r10)     // Catch:{ all -> 0x0067 }
        L_0x0046:
            if (r8 == 0) goto L_0x005e
            char[] r7 = new char[r6]     // Catch:{ all -> 0x0067 }
            com.geocomply.internal.WorkManager.values = r2     // Catch:{ all -> 0x0067 }
        L_0x004c:
            int r8 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            if (r8 >= r6) goto L_0x005d
            int r9 = r6 - r8
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x0067 }
            r7[r8] = r9     // Catch:{ all -> 0x0067 }
            int r8 = r8 + 1
            com.geocomply.internal.WorkManager.values = r8     // Catch:{ all -> 0x0067 }
            goto L_0x004c
        L_0x005d:
            r1 = r7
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.IpError$17649$getCode.valueOf(int, int, boolean, java.lang.String, int, java.lang.Object[]):void");
    }

    public final void values(byte[] bArr, int i10) throws UnknownHostException {
        int i11 = DisabledBluetoothException + 113;
        EncryptRequestException = i11 % 128;
        int i12 = i11 % 2;
        this.clear = i10;
        this.put = bArr;
        try {
            this.CustomFields = (String) ((Class) getCode.CancelReason((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 36, 10477 - (KeyEvent.getMaxKeyCode() >> 16), (char) Color.argb(0, 0, 0, 0))).getDeclaredMethod("values", new Class[]{byte[].class}).invoke((Object) null, new Object[]{bArr});
            int i13 = EncryptRequestException + 85;
            DisabledBluetoothException = i13 % 128;
            if ((i13 % 2 == 0 ? '4' : '-') == '4') {
                int i14 = 10 / 0;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void values(java.lang.String r7, int r8, java.lang.Object[] r9) {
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
            long r5 = getCustomFields     // Catch:{ all -> 0x0037 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.IpError$17649$getCode.values(java.lang.String, int, java.lang.Object[]):void");
    }
}
