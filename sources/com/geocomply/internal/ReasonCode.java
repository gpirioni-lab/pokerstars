package com.geocomply.internal;

import android.graphics.Color;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.geocomply.client.getCode;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.ArrayList;
import java.util.List;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public final class ReasonCode {
    private static int ClientDeviceConfigListenerNotFoundException = 108;
    private static int CustomFields = 488729461;
    private static int fromCode = 0;
    private static byte[] getMessage = {93, -15, -12, 96, -20, 101, 105, 2, -39, 11, -50, 5, 10, -39, ISOFileInfo.CHANNEL_SECURITY, 59, -50, 9, ISO7816.INS_WRITE_BINARY, -44, -1, -98, ISO7816.INS_REHABILITATE_CHV, 4, ISO7816.INS_WRITE_BINARY, ISO7816.INS_WRITE_BINARY, -51, -50, ISOFileInfo.SECURITY_ATTR_COMPACT, 63, -44, 8, -4, -94, 73, 10, 4, -50, -43, -26, -102, 0, -86, 49, 91, -16, -87, -14, -10, -97, SignedBytes.MAX_POWER_OF_TWO, 102, -90, -14, -94, -2, ISOFileInfo.AB, -90, -19, -86, -7, ISO7816.INS_DECREASE, 93, -18, -88, -50, -61, -23, -45, Ascii.SUB, -124, -39, ISO7816.INS_WRITE_RECORD, -37, -33, -56, 41, -126, -25, -44, -49, ISO7816.INS_UPDATE_BINARY, -45, ISO7816.INS_APPEND_RECORD, Ascii.EM, -113, -49, -37, -49, ISO7816.INS_UPDATE_BINARY, -41, -47, -41, 41, -120, -33, -45, -57, 45, -124, -39, -45, ISO7816.INS_UPDATE_BINARY, 3, 0, 0, 0, 0};
    private static short[] put = null;
    private static int remove = 1;
    private static char[] valueOf = {'h', 210, 211, 212, 216, 216, 219, 224, 222, 217, 220, 220, 219, '4', 'h', 'p', 'w', 'u', 'p', 's', 's', 'r', 'O', 151, 150, 154, 146, 143, 149, 148, 151, 156, 153, 148, '0', 'j', 'c', Matrix.MATRIX_TYPE_ZERO, 'j', 'j', 'b', 'B', 'I', 'p', 'q', 'p', 'i', 'l', 'I', 'C', 'j', 'k', 'n', 'k', 'd', 'h', 'l', 'm', 'i', 'A', 'J', 's', '7', 'p', 'q', 'p', 'r', 'l', 'f', 197, 192, 190, 193, 193, 177, 185, 202, 203, 202, 195, 182, 147, 157, 196, 197, 200, 206, 198, 192, 157, 161, 195, 192, 201, 165, 156, 190, 194, 196, 191, 173, 'H', 'j', 'i', 'a', 'A', 'j', 132, 133, 132, '}', 128, ']', 'W', '~', Ascii.MAX, 130, Ascii.MAX, 'x', '|', 128, 129, '}', Matrix.MATRIX_TYPE_RANDOM_UT, '[', '}', 'z', 131, '_', ']', 132, 132, 134, 'o', 273, 190, 261, 268, 263, 274, 257, 259, 266, 266, 269, 257, 190, 274, 272, 255, 274, 273, 190, 269, 274, 190, 258, 259, 266, 263, 255, 228, 255, 274, 255, 258, 190, 272, 269, 273, 268, 259};
    private static int values = -666140139;
    private SensorManager BuildConfig;
    private final SparseArray<Object> CancelReason = new SparseArray<>();
    private SensorEventListener getCode = null;

    static /* synthetic */ SparseArray CancelReason(ReasonCode reasonCode) {
        int i10 = fromCode + 123;
        int i11 = i10 % 128;
        remove = i11;
        char c10 = i10 % 2 == 0 ? '6' : '&';
        SparseArray<Object> sparseArray = reasonCode.CancelReason;
        if (c10 != '6') {
            int i12 = i11 + 67;
            fromCode = i12 % 128;
            int i13 = i12 % 2;
            return sparseArray;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        if ((r20 <= 0) != true) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
        if (r20 > 0) goto L_0x0022;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void CancelReason$498af3d9(java.lang.String r17, long r18, int r20, boolean r21, java.lang.Object r22, java.lang.Object r23) {
        /*
            r16 = this;
            if (r21 == 0) goto L_0x00d5
            int r0 = remove
            int r1 = r0 + 111
            int r2 = r1 % 128
            fromCode = r2
            r2 = 2
            int r1 = r1 % r2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0012
            r1 = 1
            goto L_0x0013
        L_0x0012:
            r1 = 0
        L_0x0013:
            if (r1 == r3) goto L_0x0018
            if (r20 <= 0) goto L_0x00d5
            goto L_0x0022
        L_0x0018:
            r1 = 23
            int r1 = r1 / r4
            if (r20 <= 0) goto L_0x001f
            r1 = 0
            goto L_0x0020
        L_0x001f:
            r1 = 1
        L_0x0020:
            if (r1 == r3) goto L_0x00d5
        L_0x0022:
            int r0 = r0 + 67
            int r1 = r0 % 128
            fromCode = r1
            int r0 = r0 % r2
            r0 = 0
            int r5 = (r18 > r0 ? 1 : (r18 == r0 ? 0 : -1))
            if (r5 <= 0) goto L_0x00d5
            r5 = r16
            android.util.SparseArray<java.lang.Object> r6 = r5.CancelReason
            r7 = 6
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x00c7 }
            r9 = 5
            r8[r9] = r23     // Catch:{ all -> 0x00c7 }
            r10 = 4
            r8[r10] = r22     // Catch:{ all -> 0x00c7 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r20)     // Catch:{ all -> 0x00c7 }
            r12 = 3
            r8[r12] = r11     // Catch:{ all -> 0x00c7 }
            java.lang.Long r11 = java.lang.Long.valueOf(r18)     // Catch:{ all -> 0x00c7 }
            r8[r2] = r11     // Catch:{ all -> 0x00c7 }
            r8[r3] = r17     // Catch:{ all -> 0x00c7 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x00c7 }
            r8[r4] = r11     // Catch:{ all -> 0x00c7 }
            int r11 = android.view.KeyEvent.normalizeMetaState(r4)     // Catch:{ all -> 0x00c7 }
            int r11 = 34 - r11
            int r13 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x00c7 }
            int r13 = r13 + 3114
            long r14 = android.widget.ExpandableListView.getPackedPositionForGroup(r4)     // Catch:{ all -> 0x00c7 }
            int r9 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            char r9 = (char) r9     // Catch:{ all -> 0x00c7 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r11, r13, r9)     // Catch:{ all -> 0x00c7 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x00c7 }
            java.lang.Class[] r11 = new java.lang.Class[r7]     // Catch:{ all -> 0x00c7 }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00c7 }
            r11[r4] = r13     // Catch:{ all -> 0x00c7 }
            java.lang.Class<java.lang.String> r14 = java.lang.String.class
            r11[r3] = r14     // Catch:{ all -> 0x00c7 }
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch:{ all -> 0x00c7 }
            r11[r2] = r3     // Catch:{ all -> 0x00c7 }
            r11[r12] = r13     // Catch:{ all -> 0x00c7 }
            int r2 = android.view.View.MeasureSpec.getMode(r4)     // Catch:{ all -> 0x00c7 }
            int r2 = 52 - r2
            int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x00c7 }
            int r3 = r3 >> 16
            int r3 = r3 + 3229
            long r12 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x00c7 }
            int r4 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            int r4 = 21086 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x00c7 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ all -> 0x00c7 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x00c7 }
            r11[r10] = r2     // Catch:{ all -> 0x00c7 }
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00c7 }
            int r2 = r2 >> 16
            int r2 = r2 + 47
            int r3 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x00c7 }
            int r3 = r3 >> 16
            int r3 = 3281 - r3
            long r12 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x00c7 }
            int r4 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            int r4 = r4 + -1
            char r0 = (char) r4     // Catch:{ all -> 0x00c7 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r2, r3, r0)     // Catch:{ all -> 0x00c7 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00c7 }
            r1 = 5
            r11[r1] = r0     // Catch:{ all -> 0x00c7 }
            java.lang.reflect.Constructor r0 = r9.getDeclaredConstructor(r11)     // Catch:{ all -> 0x00c7 }
            java.lang.Object r0 = r0.newInstance(r8)     // Catch:{ all -> 0x00c7 }
            r6.put(r7, r0)
            goto L_0x00d7
        L_0x00c7:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00cf
            throw r1
        L_0x00cf:
            throw r0
        L_0x00d0:
            r0 = move-exception
            r5 = r16
            r1 = r0
            throw r1
        L_0x00d5:
            r5 = r16
        L_0x00d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.ReasonCode.CancelReason$498af3d9(java.lang.String, long, int, boolean, java.lang.Object, java.lang.Object):void");
    }

    private void getCode() {
        this.getCode = new SensorEventListener() {
            private static int BuildConfig = 0;
            private static int CancelReason = 52;
            private static int values = 1;

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static void CancelReason(int r6, int r7, boolean r8, java.lang.String r9, int r10, java.lang.Object[] r11) {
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
                    int r5 = CancelReason     // Catch:{ all -> 0x0067 }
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
                throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.ReasonCode.AnonymousClass4.CancelReason(int, int, boolean, java.lang.String, int, java.lang.Object[]):void");
            }

            public final void onAccuracyChanged(Sensor sensor, int i10) {
                int i11 = BuildConfig + 107;
                values = i11 % 128;
                int i12 = i11 % 2;
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.lang.Object[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: java.lang.Object[]} */
            /* JADX WARNING: Code restructure failed: missing block: B:13:0x002a, code lost:
                if (r1 != null) goto L_0x002c;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:23:0x0043, code lost:
                if (r0 != 'S') goto L_0x020a;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:28:0x004c, code lost:
                if (r1.sensor != null) goto L_0x004e;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:57:0x017b, code lost:
                r0 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:58:0x017c, code lost:
                r1 = r0.getCause();
             */
            /* JADX WARNING: Code restructure failed: missing block: B:59:0x0180, code lost:
                if (r1 != null) goto L_0x0182;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:60:0x0182, code lost:
                throw r1;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:61:0x0183, code lost:
                throw r0;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:66:0x0201, code lost:
                r0 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:67:0x0202, code lost:
                r1 = r0.getCause();
             */
            /* JADX WARNING: Code restructure failed: missing block: B:68:0x0206, code lost:
                if (r1 != null) goto L_0x0208;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:69:0x0208, code lost:
                throw r1;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:70:0x0209, code lost:
                throw r0;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:9:0x0023, code lost:
                if (r9 != 19) goto L_0x020a;
             */
            /* JADX WARNING: Exception block dominator not found, dom blocks: [B:54:0x013a, B:63:0x01bc] */
            /* JADX WARNING: Multi-variable type inference failed */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void onSensorChanged(android.hardware.SensorEvent r24) {
                /*
                    r23 = this;
                    r1 = r24
                    java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
                    java.lang.Class<java.lang.String> r3 = java.lang.String.class
                    java.lang.String r4 = ""
                    int r0 = values
                    int r5 = r0 + 27
                    int r6 = r5 % 128
                    BuildConfig = r6
                    r6 = 2
                    int r5 = r5 % r6
                    r7 = 35
                    r8 = 0
                    if (r5 == 0) goto L_0x002a
                    r5 = 22
                    int r5 = r5 / r8
                    r5 = 19
                    if (r1 == 0) goto L_0x0021
                    r9 = 19
                    goto L_0x0023
                L_0x0021:
                    r9 = 35
                L_0x0023:
                    if (r9 == r5) goto L_0x002c
                    goto L_0x020a
                L_0x0027:
                    r0 = move-exception
                    r1 = r0
                    throw r1
                L_0x002a:
                    if (r1 == 0) goto L_0x020a
                L_0x002c:
                    int r0 = r0 + 59
                    int r5 = r0 % 128
                    BuildConfig = r5
                    int r0 = r0 % r6
                    if (r0 == 0) goto L_0x004a
                    android.hardware.Sensor r0 = r1.sensor
                    r5 = 34
                    int r5 = r5 / r8
                    r5 = 83
                    if (r0 == 0) goto L_0x0041
                    r0 = 83
                    goto L_0x0043
                L_0x0041:
                    r0 = 79
                L_0x0043:
                    if (r0 == r5) goto L_0x004e
                    goto L_0x020a
                L_0x0047:
                    r0 = move-exception
                    r1 = r0
                    throw r1
                L_0x004a:
                    android.hardware.Sensor r0 = r1.sensor
                    if (r0 == 0) goto L_0x020a
                L_0x004e:
                    float[] r0 = r1.values
                    if (r0 != 0) goto L_0x0054
                    goto L_0x020a
                L_0x0054:
                    r9 = 0
                    r5 = 0
                    r11 = 1
                    r12 = r23
                    com.geocomply.internal.ReasonCode r0 = com.geocomply.internal.ReasonCode.this     // Catch:{ Exception -> 0x00f3 }
                    android.util.SparseArray r0 = com.geocomply.internal.ReasonCode.CancelReason(r0)     // Catch:{ Exception -> 0x00f3 }
                    android.hardware.Sensor r13 = r1.sensor     // Catch:{ Exception -> 0x00f3 }
                    int r13 = r13.getType()     // Catch:{ Exception -> 0x00f3 }
                    java.lang.Object r0 = r0.get(r13)     // Catch:{ Exception -> 0x00f3 }
                    if (r0 == 0) goto L_0x00f2
                    java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x00e9 }
                    r13[r8] = r1     // Catch:{ all -> 0x00e9 }
                    r14 = 48
                    int r14 = android.text.TextUtils.lastIndexOf(r4, r14, r8)     // Catch:{ all -> 0x00e9 }
                    int r14 = r14 + r7
                    int r7 = android.graphics.Color.green(r8)     // Catch:{ all -> 0x00e9 }
                    int r7 = r7 + 3328
                    int r15 = android.view.View.combineMeasuredStates(r8, r8)     // Catch:{ all -> 0x00e9 }
                    char r15 = (char) r15     // Catch:{ all -> 0x00e9 }
                    java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r14, r7, r15)     // Catch:{ all -> 0x00e9 }
                    java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x00e9 }
                    java.lang.Class[] r14 = new java.lang.Class[r11]     // Catch:{ all -> 0x00e9 }
                    java.lang.Class<android.hardware.SensorEvent> r15 = android.hardware.SensorEvent.class
                    r14[r8] = r15     // Catch:{ all -> 0x00e9 }
                    java.lang.reflect.Constructor r7 = r7.getDeclaredConstructor(r14)     // Catch:{ all -> 0x00e9 }
                    java.lang.Object r7 = r7.newInstance(r13)     // Catch:{ all -> 0x00e9 }
                    java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x00e0 }
                    r13[r8] = r7     // Catch:{ all -> 0x00e0 }
                    int r7 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x00e0 }
                    int r7 = r7 >> 16
                    int r7 = 34 - r7
                    int r14 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x00e0 }
                    int r14 = r14 >> 8
                    int r14 = 3114 - r14
                    float r15 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x00e0 }
                    int r15 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
                    int r15 = r15 + -1
                    char r15 = (char) r15     // Catch:{ all -> 0x00e0 }
                    java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r14, r15)     // Catch:{ all -> 0x00e0 }
                    java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x00e0 }
                    java.lang.String r14 = "valueOf"
                    java.lang.Class[] r15 = new java.lang.Class[r11]     // Catch:{ all -> 0x00e0 }
                    int r16 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x00e0 }
                    int r6 = 34 - r16
                    float r16 = android.util.TypedValue.complexToFraction(r8, r5, r5)     // Catch:{ all -> 0x00e0 }
                    int r11 = (r16 > r5 ? 1 : (r16 == r5 ? 0 : -1))
                    int r11 = 3328 - r11
                    int r5 = android.widget.ExpandableListView.getPackedPositionType(r9)     // Catch:{ all -> 0x00e0 }
                    char r5 = (char) r5     // Catch:{ all -> 0x00e0 }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r11, r5)     // Catch:{ all -> 0x00e0 }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x00e0 }
                    r15[r8] = r5     // Catch:{ all -> 0x00e0 }
                    java.lang.reflect.Method r5 = r7.getMethod(r14, r15)     // Catch:{ all -> 0x00e0 }
                    r5.invoke(r0, r13)     // Catch:{ all -> 0x00e0 }
                    goto L_0x00f2
                L_0x00e0:
                    r0 = move-exception
                    java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x00f3 }
                    if (r5 == 0) goto L_0x00e8
                    throw r5     // Catch:{ Exception -> 0x00f3 }
                L_0x00e8:
                    throw r0     // Catch:{ Exception -> 0x00f3 }
                L_0x00e9:
                    r0 = move-exception
                    java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x00f3 }
                    if (r5 == 0) goto L_0x00f1
                    throw r5     // Catch:{ Exception -> 0x00f3 }
                L_0x00f1:
                    throw r0     // Catch:{ Exception -> 0x00f3 }
                L_0x00f2:
                    return
                L_0x00f3:
                    r0 = move-exception
                    android.hardware.Sensor r5 = r1.sensor
                    java.lang.String r5 = r5.getName()
                    r6 = 0
                    java.lang.String r7 = "values"
                    r11 = 4
                    r13 = 3
                    if (r5 == 0) goto L_0x0184
                    float r5 = android.view.ViewConfiguration.getScrollFriction()
                    java.lang.String r20 = "\u0015\u0010\u0007\u0015ￂ\t\u0010\u000b\u0016\u0016\u0007\tￂ\u0010\u0007\n\u0019ￂ\u0014\u0011\u0014\u0014￧\u001fￒ\u001d￟\u0007\u000f\u0003\u0010ￂￜ\u0003\u0016\u0003\u0006ￂ\u0014\u0011"
                    r14 = 0
                    int r5 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
                    int r17 = r5 + 39
                    int r5 = android.view.ViewConfiguration.getLongPressTimeout()
                    int r5 = r5 >> 16
                    int r5 = r5 + 146
                    r19 = 1
                    int r14 = android.os.Process.myPid()
                    int r14 = r14 >> 22
                    int r21 = 23 - r14
                    r14 = 1
                    java.lang.Object[] r15 = new java.lang.Object[r14]
                    r18 = r5
                    r22 = r15
                    CancelReason(r17, r18, r19, r20, r21, r22)
                    r5 = r15[r8]
                    java.lang.String r5 = (java.lang.String) r5
                    java.lang.String r5 = r5.intern()
                    java.lang.Object[] r15 = new java.lang.Object[r14]
                    android.hardware.Sensor r1 = r1.sensor
                    java.lang.String r1 = r1.getName()
                    r15[r8] = r1
                    java.lang.Object[] r1 = new java.lang.Object[r11]     // Catch:{ all -> 0x017b }
                    r1[r13] = r15     // Catch:{ all -> 0x017b }
                    r14 = 2
                    r1[r14] = r5     // Catch:{ all -> 0x017b }
                    java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x017b }
                    r14 = 1
                    r1[r14] = r5     // Catch:{ all -> 0x017b }
                    r1[r8] = r0     // Catch:{ all -> 0x017b }
                    long r14 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x017b }
                    int r0 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
                    int r0 = 42 - r0
                    int r5 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ all -> 0x017b }
                    int r5 = 10024 - r5
                    int r4 = android.text.TextUtils.getOffsetAfter(r4, r8)     // Catch:{ all -> 0x017b }
                    int r4 = 12278 - r4
                    char r4 = (char) r4     // Catch:{ all -> 0x017b }
                    java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r5, r4)     // Catch:{ all -> 0x017b }
                    java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x017b }
                    java.lang.Class[] r4 = new java.lang.Class[r11]     // Catch:{ all -> 0x017b }
                    java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
                    r4[r8] = r5     // Catch:{ all -> 0x017b }
                    java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x017b }
                    r8 = 1
                    r4[r8] = r5     // Catch:{ all -> 0x017b }
                    r5 = 2
                    r4[r5] = r3     // Catch:{ all -> 0x017b }
                    r4[r13] = r2     // Catch:{ all -> 0x017b }
                    java.lang.reflect.Method r0 = r0.getMethod(r7, r4)     // Catch:{ all -> 0x017b }
                    r0.invoke(r6, r1)     // Catch:{ all -> 0x017b }
                    return
                L_0x017b:
                    r0 = move-exception
                    java.lang.Throwable r1 = r0.getCause()
                    if (r1 == 0) goto L_0x0183
                    throw r1
                L_0x0183:
                    throw r0
                L_0x0184:
                    int r5 = android.view.View.getDefaultSize(r8, r8)
                    int r17 = 40 - r5
                    int r4 = android.text.TextUtils.getCapsMode(r4, r8, r8)
                    int r4 = 147 - r4
                    r19 = 1
                    int r5 = android.view.KeyEvent.getModifierMetaStateMask()
                    byte r5 = (byte) r5
                    int r21 = 3 - r5
                    r5 = 1
                    java.lang.Object[] r9 = new java.lang.Object[r5]
                    java.lang.String r20 = "\u0010\u0013\u0013￦\u001e￑\u001c￞\u0006\u0011\u001a\u0015￁ￛ\u0002\u0015\u0002\u0005￁\u0013\u0010\u0014\u000f\u0006\u0014￁\b\u000f\n\u0015\u0015\u0006\b￁\u000f\u0006\t\u0018￁\u0013"
                    r18 = r4
                    r22 = r9
                    CancelReason(r17, r18, r19, r20, r21, r22)
                    r4 = r9[r8]
                    java.lang.String r4 = (java.lang.String) r4
                    java.lang.String r4 = r4.intern()
                    r5 = 1
                    java.lang.Object[] r9 = new java.lang.Object[r5]
                    android.hardware.Sensor r1 = r1.sensor
                    int r1 = r1.getType()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    r9[r8] = r1
                    java.lang.Object[] r1 = new java.lang.Object[r11]     // Catch:{ all -> 0x0201 }
                    r1[r13] = r9     // Catch:{ all -> 0x0201 }
                    r5 = 2
                    r1[r5] = r4     // Catch:{ all -> 0x0201 }
                    java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0201 }
                    r5 = 1
                    r1[r5] = r4     // Catch:{ all -> 0x0201 }
                    r1[r8] = r0     // Catch:{ all -> 0x0201 }
                    int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0201 }
                    int r0 = r0 >> 16
                    int r0 = 41 - r0
                    int r4 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0201 }
                    int r4 = r4 >> 16
                    int r4 = r4 + 10024
                    int r5 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0201 }
                    int r5 = r5 >> 16
                    int r5 = 12278 - r5
                    char r5 = (char) r5     // Catch:{ all -> 0x0201 }
                    java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r5)     // Catch:{ all -> 0x0201 }
                    java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0201 }
                    java.lang.Class[] r4 = new java.lang.Class[r11]     // Catch:{ all -> 0x0201 }
                    java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
                    r4[r8] = r5     // Catch:{ all -> 0x0201 }
                    java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0201 }
                    r8 = 1
                    r4[r8] = r5     // Catch:{ all -> 0x0201 }
                    r5 = 2
                    r4[r5] = r3     // Catch:{ all -> 0x0201 }
                    r4[r13] = r2     // Catch:{ all -> 0x0201 }
                    java.lang.reflect.Method r0 = r0.getMethod(r7, r4)     // Catch:{ all -> 0x0201 }
                    r0.invoke(r6, r1)     // Catch:{ all -> 0x0201 }
                    return
                L_0x0201:
                    r0 = move-exception
                    java.lang.Throwable r1 = r0.getCause()
                    if (r1 == 0) goto L_0x0209
                    throw r1
                L_0x0209:
                    throw r0
                L_0x020a:
                    r12 = r23
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.ReasonCode.AnonymousClass4.onSensorChanged(android.hardware.SensorEvent):void");
            }
        };
        int i10 = remove + 23;
        fromCode = i10 % 128;
        if ((i10 % 2 != 0 ? 1 : '4') != '4') {
            throw null;
        }
    }

    public final List<Object> BuildConfig() {
        char c10;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = fromCode + 117;
        remove = i11 % 128;
        int i12 = i11 % 2;
        while (true) {
            if (i10 < this.CancelReason.size()) {
                c10 = 24;
            } else {
                c10 = '2';
            }
            if (c10 != 24) {
                return arrayList;
            }
            int i13 = remove + 95;
            fromCode = i13 % 128;
            if (i13 % 2 != 0) {
                arrayList.add(this.CancelReason.valueAt(i10));
                i10 += 64;
            } else {
                arrayList.add(this.CancelReason.valueAt(i10));
                i10++;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v35, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v36, resolved type: float} */
    /* JADX WARNING: type inference failed for: r7v4 */
    /* JADX WARNING: type inference failed for: r7v5 */
    /* JADX WARNING: type inference failed for: r7v32 */
    /* JADX WARNING: type inference failed for: r7v34 */
    /* JADX WARNING: type inference failed for: r7v37 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x04b7 A[Catch:{ all -> 0x04e6, all -> 0x04d9, all -> 0x04cc, all -> 0x04bf, all -> 0x04a4, all -> 0x049b, all -> 0x0492, all -> 0x0489, all -> 0x0480, all -> 0x0477, all -> 0x046e, all -> 0x0465, all -> 0x045c, all -> 0x0453, all -> 0x044a, all -> 0x0441, all -> 0x0438, all -> 0x042f, Exception -> 0x04f3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x04b8 A[Catch:{ all -> 0x04e6, all -> 0x04d9, all -> 0x04cc, all -> 0x04bf, all -> 0x04a4, all -> 0x049b, all -> 0x0492, all -> 0x0489, all -> 0x0480, all -> 0x0477, all -> 0x046e, all -> 0x0465, all -> 0x045c, all -> 0x0453, all -> 0x044a, all -> 0x0441, all -> 0x0438, all -> 0x042f, Exception -> 0x04f3 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void CancelReason$21a627f7(java.lang.Object r37) {
        /*
            r36 = this;
            r0 = r37
            java.lang.String r1 = ""
            int r2 = remove
            int r2 = r2 + 87
            int r3 = r2 % 128
            fromCode = r3
            r3 = 2
            int r2 = r2 % r3
            r5 = 1
            r2 = 22
            r12 = 4
            r13 = 3
            r14 = 0
            r11 = 1
            r10 = 0
            r8 = 0
            r9 = 0
            java.lang.String r4 = "\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001"
            int[] r6 = new int[r12]     // Catch:{ Exception -> 0x04f5 }
            r6[r9] = r9     // Catch:{ Exception -> 0x04f5 }
            r16 = 13
            r6[r11] = r16     // Catch:{ Exception -> 0x04f5 }
            r7 = 112(0x70, float:1.57E-43)
            r6[r3] = r7     // Catch:{ Exception -> 0x04f5 }
            r6[r13] = r9     // Catch:{ Exception -> 0x04f5 }
            java.lang.Object[] r7 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x04f5 }
            getCode(r4, r6, r9, r7)     // Catch:{ Exception -> 0x04f5 }
            r4 = r7[r9]     // Catch:{ Exception -> 0x04f5 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x04f5 }
            java.lang.String r6 = r4.intern()     // Catch:{ Exception -> 0x04f5 }
            r7 = 48
            int r4 = android.text.TextUtils.lastIndexOf(r1, r7, r9, r9)     // Catch:{ all -> 0x04e6 }
            r17 = 43
            int r4 = r4 + 43
            int r11 = android.text.TextUtils.indexOf(r1, r7, r9)     // Catch:{ all -> 0x04e6 }
            int r11 = 683 - r11
            int r18 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x04e6 }
            int r13 = r18 >> 16
            char r13 = (char) r13     // Catch:{ all -> 0x04e6 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r11, r13)     // Catch:{ all -> 0x04e6 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x04e6 }
            java.lang.String r11 = "onBind"
            java.lang.reflect.Method r4 = r4.getMethod(r11, r8)     // Catch:{ all -> 0x04e6 }
            java.lang.Object r4 = r4.invoke(r0, r8)     // Catch:{ all -> 0x04e6 }
            java.lang.Float r4 = (java.lang.Float) r4     // Catch:{ all -> 0x04e6 }
            float r11 = r4.floatValue()     // Catch:{ all -> 0x04e6 }
            int r4 = android.widget.ExpandableListView.getPackedPositionChild(r14)     // Catch:{ all -> 0x04d9 }
            int r4 = 41 - r4
            int r13 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x04d9 }
            int r13 = r13 >> 16
            int r13 = 684 - r13
            int r3 = android.graphics.Color.green(r9)     // Catch:{ all -> 0x04d9 }
            char r3 = (char) r3     // Catch:{ all -> 0x04d9 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r4, r13, r3)     // Catch:{ all -> 0x04d9 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x04d9 }
            java.lang.String r4 = "setEventHandler"
            java.lang.reflect.Method r3 = r3.getMethod(r4, r8)     // Catch:{ all -> 0x04d9 }
            java.lang.Object r3 = r3.invoke(r0, r8)     // Catch:{ all -> 0x04d9 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x04d9 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x04d9 }
            long r3 = (long) r3
            int r13 = android.widget.ExpandableListView.getPackedPositionGroup(r14)     // Catch:{ all -> 0x04cc }
            int r13 = 42 - r13
            int r12 = android.text.TextUtils.indexOf(r1, r7, r9, r9)     // Catch:{ all -> 0x04cc }
            int r12 = r12 + 685
            int r19 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x04cc }
            int r19 = r19 + 20
            int r7 = r19 >> 6
            char r7 = (char) r7     // Catch:{ all -> 0x04cc }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r13, r12, r7)     // Catch:{ all -> 0x04cc }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x04cc }
            java.lang.String r12 = "CreateCarbonGeoPackageWorker"
            java.lang.reflect.Method r7 = r7.getMethod(r12, r8)     // Catch:{ all -> 0x04cc }
            java.lang.Object r7 = r7.invoke(r0, r8)     // Catch:{ all -> 0x04cc }
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch:{ all -> 0x04cc }
            int r12 = r7.intValue()     // Catch:{ all -> 0x04cc }
            float r7 = android.graphics.PointF.length(r10, r10)     // Catch:{ all -> 0x04bf }
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            int r7 = 42 - r7
            int r13 = android.os.Process.myPid()     // Catch:{ all -> 0x04bf }
            int r13 = r13 >> r2
            int r13 = r13 + 684
            int r10 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)     // Catch:{ all -> 0x04bf }
            char r10 = (char) r10     // Catch:{ all -> 0x04bf }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r13, r10)     // Catch:{ all -> 0x04bf }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x04bf }
            java.lang.String r10 = "onCreate"
            java.lang.reflect.Method r7 = r7.getMethod(r10, r8)     // Catch:{ all -> 0x04bf }
            java.lang.Object r7 = r7.invoke(r0, r8)     // Catch:{ all -> 0x04bf }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x04bf }
            boolean r13 = r7.booleanValue()     // Catch:{ all -> 0x04bf }
            r20 = r3
            r4 = r36
            r3 = 48
            r7 = r11
            r11 = r8
            r10 = 0
            r8 = r20
            r2 = 0
            r19 = 0
            r10 = r12
            r12 = 1
            r11 = r13
            r4.getCode(r5, r6, r7, r8, r10, r11)     // Catch:{ Exception -> 0x04bb }
            r24 = 4
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x04bb }
            int r6 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            int r6 = r6 + -45
            short r4 = (short) r6     // Catch:{ Exception -> 0x04bb }
            int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ Exception -> 0x04bb }
            int r5 = r5 >> 16
            int r26 = -99 - r5
            r5 = -488729358(0xffffffffe2de94f2, float:-2.0529549E21)
            float r6 = android.util.TypedValue.complexToFloat(r19)     // Catch:{ Exception -> 0x04bb }
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            int r27 = r6 + r5
            r5 = 666140139(0x27b47deb, float:5.0096557E-15)
            int r6 = android.text.TextUtils.getTrimmedLength(r1)     // Catch:{ Exception -> 0x04bb }
            int r28 = r5 - r6
            r5 = 0
            int r6 = android.text.TextUtils.lastIndexOf(r1, r3, r5)     // Catch:{ Exception -> 0x04b9 }
            int r6 = r6 + -59
            byte r6 = (byte) r6     // Catch:{ Exception -> 0x04b9 }
            java.lang.Object[] r7 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x04b9 }
            r25 = r4
            r29 = r6
            r30 = r7
            CancelReason(r25, r26, r27, r28, r29, r30)     // Catch:{ Exception -> 0x04b9 }
            r4 = r7[r5]     // Catch:{ Exception -> 0x04b9 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x04b9 }
            java.lang.String r25 = r4.intern()     // Catch:{ Exception -> 0x04b9 }
            long r6 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x04af }
            int r4 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            int r4 = 43 - r4
            int r6 = android.graphics.Color.green(r5)     // Catch:{ all -> 0x04af }
            int r6 = r6 + 684
            int r7 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x04af }
            int r7 = r7 >> 16
            char r7 = (char) r7     // Catch:{ all -> 0x04af }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r7)     // Catch:{ all -> 0x04af }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x04af }
            java.lang.String r6 = "WarmUpLocationProvidersWorker"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x04ad }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x04ad }
            java.lang.Float r4 = (java.lang.Float) r4     // Catch:{ all -> 0x04ad }
            float r26 = r4.floatValue()     // Catch:{ all -> 0x04ad }
            r4 = -16777174(0xffffffffff00002a, float:-1.7014204E38)
            int r6 = android.graphics.Color.rgb(r5, r5, r5)     // Catch:{ all -> 0x04a4 }
            int r4 = r4 - r6
            int r6 = android.view.Gravity.getAbsoluteGravity(r5, r5)     // Catch:{ all -> 0x04a4 }
            int r6 = 684 - r6
            int r8 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x04a4 }
            int r8 = r8 >> 16
            char r8 = (char) r8     // Catch:{ all -> 0x04a4 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r8)     // Catch:{ all -> 0x04a4 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x04a4 }
            java.lang.String r6 = "BaseFinalStageWorker"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x04a4 }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x04a4 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x04a4 }
            int r4 = r4.intValue()     // Catch:{ all -> 0x04a4 }
            long r8 = (long) r4
            float r4 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x049b }
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            int r4 = r4 + 41
            int r6 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x049b }
            int r6 = r6 >> 8
            int r6 = 684 - r6
            int r10 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x049b }
            int r10 = r10 >> 16
            char r10 = (char) r10     // Catch:{ all -> 0x049b }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r10)     // Catch:{ all -> 0x049b }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x049b }
            java.lang.String r6 = "IntervalWarmUpLocationProvidersWorker"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x049b }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x049b }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x049b }
            int r29 = r4.intValue()     // Catch:{ all -> 0x049b }
            int r4 = android.os.Process.myPid()     // Catch:{ all -> 0x0492 }
            r6 = 22
            int r4 = r4 >> r6
            int r4 = r4 + 42
            float r6 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0492 }
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            int r6 = r6 + 683
            int r10 = android.widget.ExpandableListView.getPackedPositionType(r14)     // Catch:{ all -> 0x0492 }
            char r10 = (char) r10     // Catch:{ all -> 0x0492 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r10)     // Catch:{ all -> 0x0492 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0492 }
            java.lang.String r6 = "RequestGeolocationByCarbonAPIWorker"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x0492 }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x0492 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0492 }
            boolean r30 = r4.booleanValue()     // Catch:{ all -> 0x0492 }
            r23 = r36
            r27 = r8
            r23.getCode(r24, r25, r26, r27, r29, r30)     // Catch:{ Exception -> 0x04f3 }
            java.lang.String r4 = "\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001"
            r6 = 4
            int[] r8 = new int[r6]     // Catch:{ Exception -> 0x04f3 }
            r8[r5] = r16     // Catch:{ Exception -> 0x04f3 }
            r6 = 9
            r8[r12] = r6     // Catch:{ Exception -> 0x04f3 }
            r6 = 7
            r9 = 2
            r8[r9] = r6     // Catch:{ Exception -> 0x04f3 }
            r6 = 3
            r8[r6] = r5     // Catch:{ Exception -> 0x04f3 }
            java.lang.Object[] r6 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x04f3 }
            getCode(r4, r8, r5, r6)     // Catch:{ Exception -> 0x04f3 }
            r4 = r6[r5]     // Catch:{ Exception -> 0x04f3 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x04f3 }
            java.lang.String r21 = r4.intern()     // Catch:{ Exception -> 0x04f3 }
            long r8 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0489 }
            r10 = -1
            int r4 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r4 = 43 - r4
            int r6 = android.text.TextUtils.getOffsetBefore(r1, r5)     // Catch:{ all -> 0x0489 }
            int r6 = 684 - r6
            int r8 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0489 }
            int r8 = r8 >> 16
            char r8 = (char) r8     // Catch:{ all -> 0x0489 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r8)     // Catch:{ all -> 0x0489 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0489 }
            java.lang.String r6 = "OneTimeWorkRequest$Builder"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x0489 }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x0489 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x0489 }
            int r4 = r4.intValue()     // Catch:{ all -> 0x0489 }
            long r8 = (long) r4
            long r22 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0480 }
            int r4 = (r22 > r10 ? 1 : (r22 == r10 ? 0 : -1))
            int r4 = r4 + 41
            long r10 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0480 }
            int r6 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            int r6 = 685 - r6
            float r10 = android.util.TypedValue.complexToFraction(r5, r2, r2)     // Catch:{ all -> 0x0480 }
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            char r10 = (char) r10     // Catch:{ all -> 0x0480 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r10)     // Catch:{ all -> 0x0480 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0480 }
            java.lang.String r6 = "OneTimeWorkRequest"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x0480 }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x0480 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x0480 }
            int r24 = r4.intValue()     // Catch:{ all -> 0x0480 }
            int r4 = android.graphics.Color.green(r5)     // Catch:{ all -> 0x0477 }
            int r4 = r4 + 42
            long r10 = android.widget.ExpandableListView.getPackedPositionForChild(r5, r5)     // Catch:{ all -> 0x0477 }
            int r6 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            int r6 = r6 + 685
            int r10 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ all -> 0x0477 }
            char r10 = (char) r10     // Catch:{ all -> 0x0477 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r10)     // Catch:{ all -> 0x0477 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0477 }
            java.lang.String r6 = "doWork"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x0477 }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x0477 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0477 }
            boolean r25 = r4.booleanValue()     // Catch:{ all -> 0x0477 }
            int r4 = android.graphics.Color.alpha(r5)     // Catch:{ all -> 0x046e }
            int r4 = 34 - r4
            long r10 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ all -> 0x046e }
            int r6 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            int r6 = 3114 - r6
            int r10 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x046e }
            int r10 = r10 >> 16
            char r10 = (char) r10     // Catch:{ all -> 0x046e }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r10)     // Catch:{ all -> 0x046e }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x046e }
            java.lang.String r6 = "getCode"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x046e }
            java.lang.Object r26 = r4.invoke(r7, r7)     // Catch:{ all -> 0x046e }
            int r4 = android.view.MotionEvent.axisFromString(r1)     // Catch:{ all -> 0x0465 }
            int r4 = 41 - r4
            int r6 = android.view.KeyEvent.normalizeMetaState(r5)     // Catch:{ all -> 0x0465 }
            int r6 = 684 - r6
            float r10 = android.util.TypedValue.complexToFraction(r5, r2, r2)     // Catch:{ all -> 0x0465 }
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            char r10 = (char) r10     // Catch:{ all -> 0x0465 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r10)     // Catch:{ all -> 0x0465 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0465 }
            java.lang.String r6 = "CombineContinuationsWorker"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x0465 }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x0465 }
            java.lang.Float r4 = (java.lang.Float) r4     // Catch:{ all -> 0x0465 }
            float r4 = r4.floatValue()     // Catch:{ all -> 0x0465 }
            int r6 = android.text.TextUtils.getOffsetAfter(r1, r5)     // Catch:{ all -> 0x045c }
            int r6 = r6 + 42
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x045c }
            int r13 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            int r10 = 685 - r13
            int r11 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x045c }
            int r11 = r11 >> 8
            char r11 = (char) r11     // Catch:{ all -> 0x045c }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r10, r11)     // Catch:{ all -> 0x045c }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x045c }
            java.lang.String r10 = "GCIsolatedSecurityService"
            java.lang.reflect.Method r6 = r6.getMethod(r10, r7)     // Catch:{ all -> 0x045c }
            java.lang.Object r6 = r6.invoke(r0, r7)     // Catch:{ all -> 0x045c }
            java.lang.Float r6 = (java.lang.Float) r6     // Catch:{ all -> 0x045c }
            float r6 = r6.floatValue()     // Catch:{ all -> 0x045c }
            r10 = 2
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0453 }
            java.lang.Float r6 = java.lang.Float.valueOf(r6)     // Catch:{ all -> 0x0453 }
            r11[r12] = r6     // Catch:{ all -> 0x0453 }
            java.lang.Float r4 = java.lang.Float.valueOf(r4)     // Catch:{ all -> 0x0453 }
            r11[r5] = r4     // Catch:{ all -> 0x0453 }
            int r4 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0453 }
            byte r4 = (byte) r4     // Catch:{ all -> 0x0453 }
            int r4 = r4 + 35
            int r6 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0453 }
            int r6 = r6 >> 16
            int r6 = 3114 - r6
            long r22 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ all -> 0x0453 }
            int r10 = (r22 > r14 ? 1 : (r22 == r14 ? 0 : -1))
            char r10 = (char) r10     // Catch:{ all -> 0x0453 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r10)     // Catch:{ all -> 0x0453 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0453 }
            java.lang.String r6 = "BuildConfig"
            r10 = 2
            java.lang.Class[] r13 = new java.lang.Class[r10]     // Catch:{ all -> 0x0453 }
            java.lang.Class r10 = java.lang.Float.TYPE     // Catch:{ all -> 0x0453 }
            r13[r5] = r10     // Catch:{ all -> 0x0453 }
            r13[r12] = r10     // Catch:{ all -> 0x0453 }
            java.lang.reflect.Method r4 = r4.getMethod(r6, r13)     // Catch:{ all -> 0x0453 }
            java.lang.Object r27 = r4.invoke(r7, r11)     // Catch:{ all -> 0x0453 }
            r20 = r36
            r22 = r8
            r20.CancelReason$498af3d9(r21, r22, r24, r25, r26, r27)     // Catch:{ Exception -> 0x04f3 }
            r29 = 2
            java.lang.String r4 = "\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000"
            r6 = 4
            int[] r8 = new int[r6]     // Catch:{ Exception -> 0x04f3 }
            r6 = 22
            r8[r5] = r6     // Catch:{ Exception -> 0x04f3 }
            r6 = 12
            r8[r12] = r6     // Catch:{ Exception -> 0x04f3 }
            r6 = 2
            r8[r6] = r17     // Catch:{ Exception -> 0x04f3 }
            r6 = 3
            r8[r6] = r6     // Catch:{ Exception -> 0x04f3 }
            java.lang.Object[] r6 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x04f3 }
            getCode(r4, r8, r5, r6)     // Catch:{ Exception -> 0x04f3 }
            r4 = r6[r5]     // Catch:{ Exception -> 0x04f3 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x04f3 }
            java.lang.String r30 = r4.intern()     // Catch:{ Exception -> 0x04f3 }
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r5)     // Catch:{ all -> 0x044a }
            int r4 = 42 - r4
            int r6 = android.text.TextUtils.indexOf(r1, r3, r5, r5)     // Catch:{ all -> 0x044a }
            int r6 = r6 + 685
            int r8 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x044a }
            int r8 = r8 >> 8
            char r8 = (char) r8     // Catch:{ all -> 0x044a }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r8)     // Catch:{ all -> 0x044a }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x044a }
            java.lang.String r6 = "WorkContinuation"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x044a }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x044a }
            java.lang.Float r4 = (java.lang.Float) r4     // Catch:{ all -> 0x044a }
            float r31 = r4.floatValue()     // Catch:{ all -> 0x044a }
            int r4 = android.text.TextUtils.indexOf(r1, r1, r5)     // Catch:{ all -> 0x0441 }
            int r4 = 42 - r4
            int r6 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0441 }
            int r6 = r6 >> 16
            int r6 = r6 + 684
            int r8 = android.text.TextUtils.indexOf(r1, r1)     // Catch:{ all -> 0x0441 }
            char r8 = (char) r8     // Catch:{ all -> 0x0441 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r8)     // Catch:{ all -> 0x0441 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0441 }
            java.lang.String r6 = "getWorkInfosLiveData"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x0441 }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x0441 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x0441 }
            int r4 = r4.intValue()     // Catch:{ all -> 0x0441 }
            long r8 = (long) r4
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0438 }
            int r4 = r4 >> 16
            int r4 = 42 - r4
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r5)     // Catch:{ all -> 0x0438 }
            int r6 = 684 - r6
            r10 = 16777216(0x1000000, float:2.3509887E-38)
            int r11 = android.graphics.Color.rgb(r5, r5, r5)     // Catch:{ all -> 0x0438 }
            int r11 = r11 + r10
            char r10 = (char) r11     // Catch:{ all -> 0x0438 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r10)     // Catch:{ all -> 0x0438 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0438 }
            java.lang.String r6 = "then"
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x0438 }
            java.lang.Object r4 = r4.invoke(r0, r7)     // Catch:{ all -> 0x0438 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x0438 }
            int r34 = r4.intValue()     // Catch:{ all -> 0x0438 }
            int r4 = android.view.KeyEvent.normalizeMetaState(r5)     // Catch:{ all -> 0x042f }
            int r4 = 42 - r4
            int r6 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x042f }
            int r6 = r6 >> 8
            int r6 = 684 - r6
            int r1 = android.text.TextUtils.indexOf(r1, r3)     // Catch:{ all -> 0x042f }
            int r1 = -1 - r1
            char r1 = (char) r1     // Catch:{ all -> 0x042f }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r4, r6, r1)     // Catch:{ all -> 0x042f }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x042f }
            java.lang.String r3 = "combine"
            java.lang.reflect.Method r1 = r1.getMethod(r3, r7)     // Catch:{ all -> 0x042f }
            java.lang.Object r0 = r1.invoke(r0, r7)     // Catch:{ all -> 0x042f }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x042f }
            boolean r35 = r0.booleanValue()     // Catch:{ all -> 0x042f }
            r28 = r36
            r32 = r8
            r28.getCode(r29, r30, r31, r32, r34, r35)     // Catch:{ Exception -> 0x04f3 }
            int r0 = fromCode
            r1 = 3
            int r0 = r0 + r1
            int r1 = r0 % 128
            remove = r1
            r1 = 2
            int r0 = r0 % r1
            return
        L_0x042f:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x0437
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x0437:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x0438:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x0440
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x0440:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x0441:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x0449
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x0449:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x044a:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x0452
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x0452:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x0453:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x045b
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x045b:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x045c:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x0464
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x0464:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x0465:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x046d
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x046d:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x046e:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x0476
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x0476:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x0477:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x047f
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x047f:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x0480:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x0488
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x0488:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x0489:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x0491
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x0491:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x0492:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x049a
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x049a:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x049b:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x04a3
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x04a3:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x04a4:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x04ac
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x04ac:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x04ad:
            r0 = move-exception
            goto L_0x04b1
        L_0x04af:
            r0 = move-exception
            r7 = 0
        L_0x04b1:
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x04b8
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x04b8:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x04b9:
            r0 = move-exception
            goto L_0x04bd
        L_0x04bb:
            r0 = move-exception
            r5 = 0
        L_0x04bd:
            r7 = 0
            goto L_0x04fa
        L_0x04bf:
            r0 = move-exception
            r7 = r8
            r2 = 0
            r5 = 0
            r12 = 1
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x04cb
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x04cb:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x04cc:
            r0 = move-exception
            r7 = r8
            r2 = 0
            r5 = 0
            r12 = 1
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x04d8
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x04d8:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x04d9:
            r0 = move-exception
            r7 = r8
            r2 = 0
            r5 = 0
            r12 = 1
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x04e5
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x04e5:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x04e6:
            r0 = move-exception
            r7 = r8
            r2 = 0
            r5 = 0
            r12 = 1
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x04f3 }
            if (r1 == 0) goto L_0x04f2
            throw r1     // Catch:{ Exception -> 0x04f3 }
        L_0x04f2:
            throw r0     // Catch:{ Exception -> 0x04f3 }
        L_0x04f3:
            r0 = move-exception
            goto L_0x04fa
        L_0x04f5:
            r0 = move-exception
            r7 = r8
            r2 = 0
            r5 = 0
            r12 = 1
        L_0x04fa:
            r1 = -16777324(0xfffffffffeffff94, float:-1.7014009E38)
            int r3 = android.graphics.Color.rgb(r5, r5, r5)
            int r1 = r1 - r3
            short r1 = (short) r1
            int r3 = android.view.KeyEvent.getDeadChar(r5, r5)
            int r21 = -75 - r3
            r3 = -488729391(0xffffffffe2de94d1, float:-2.0529503E21)
            int r4 = android.os.Process.myPid()
            r6 = 22
            int r4 = r4 >> r6
            int r22 = r4 + r3
            r3 = 666140146(0x27b47df2, float:5.0096586E-15)
            long r8 = android.os.Process.getElapsedCpuTime()
            int r4 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            int r23 = r4 + r3
            int r3 = android.view.View.getDefaultSize(r5, r5)
            int r3 = r3 + 97
            byte r3 = (byte) r3
            java.lang.Object[] r4 = new java.lang.Object[r12]
            r20 = r1
            r24 = r3
            r25 = r4
            CancelReason(r20, r21, r22, r23, r24, r25)
            r1 = r4[r5]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.Object[] r3 = new java.lang.Object[r5]
            r4 = 4
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x0587 }
            r4 = 3
            r6[r4] = r3     // Catch:{ all -> 0x0587 }
            r3 = 2
            r6[r3] = r1     // Catch:{ all -> 0x0587 }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0587 }
            r6[r12] = r1     // Catch:{ all -> 0x0587 }
            r6[r5] = r0     // Catch:{ all -> 0x0587 }
            int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0587 }
            int r0 = r0 >> 16
            int r0 = r0 + 41
            float r1 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0587 }
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r1 = 10025 - r1
            int r2 = android.graphics.Color.red(r5)     // Catch:{ all -> 0x0587 }
            int r2 = r2 + 12278
            char r2 = (char) r2     // Catch:{ all -> 0x0587 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r1, r2)     // Catch:{ all -> 0x0587 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0587 }
            java.lang.String r1 = "values"
            r2 = 4
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x0587 }
            java.lang.Class<java.lang.Throwable> r3 = java.lang.Throwable.class
            r2[r5] = r3     // Catch:{ all -> 0x0587 }
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0587 }
            r2[r12] = r3     // Catch:{ all -> 0x0587 }
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r4 = 2
            r2[r4] = r3     // Catch:{ all -> 0x0587 }
            java.lang.Class<java.lang.Object[]> r3 = java.lang.Object[].class
            r4 = 3
            r2[r4] = r3     // Catch:{ all -> 0x0587 }
            java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch:{ all -> 0x0587 }
            r0.invoke(r7, r6)     // Catch:{ all -> 0x0587 }
            return
        L_0x0587:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x058f
            throw r1
        L_0x058f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.ReasonCode.CancelReason$21a627f7(java.lang.Object):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v19, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void valueOf() {
        /*
            r29 = this;
            r1 = r29
            java.lang.String r2 = "valueOf"
            java.lang.Class<java.lang.Object[]> r3 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.String r5 = "values"
            java.lang.String r6 = ""
            r7 = 0
            r8 = 0
            r10 = 3
            r11 = 4
            r12 = 2
            r13 = 1
            r14 = 0
            java.lang.String r0 = "\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000"
            int[] r15 = new int[r11]     // Catch:{ Exception -> 0x031f }
            r16 = 34
            r15[r14] = r16     // Catch:{ Exception -> 0x031f }
            r17 = 28
            r15[r13] = r17     // Catch:{ Exception -> 0x031f }
            r15[r12] = r14     // Catch:{ Exception -> 0x031f }
            r15[r10] = r10     // Catch:{ Exception -> 0x031f }
            java.lang.Object[] r10 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x031f }
            getCode(r0, r15, r13, r10)     // Catch:{ Exception -> 0x031f }
            r0 = r10[r14]     // Catch:{ Exception -> 0x031f }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x031f }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x031f }
            java.lang.Object[] r10 = new java.lang.Object[r13]     // Catch:{ all -> 0x0316 }
            r10[r14] = r0     // Catch:{ all -> 0x0316 }
            long r18 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0316 }
            int r0 = (r18 > r8 ? 1 : (r18 == r8 ? 0 : -1))
            int r0 = r0 + 40
            int r15 = android.view.View.MeasureSpec.getMode(r14)     // Catch:{ all -> 0x0316 }
            int r15 = r15 + 10024
            long r18 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0316 }
            int r12 = (r18 > r8 ? 1 : (r18 == r8 ? 0 : -1))
            int r12 = 12279 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0316 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r15, r12)     // Catch:{ all -> 0x0316 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0316 }
            java.lang.Class[] r12 = new java.lang.Class[r13]     // Catch:{ all -> 0x0316 }
            r12[r14] = r4     // Catch:{ all -> 0x0316 }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r12)     // Catch:{ all -> 0x0316 }
            r0.invoke(r7, r10)     // Catch:{ all -> 0x0316 }
            java.lang.String r0 = "\u0000\u0001\u0000\u0001\u0001\u0000"
            int[] r10 = new int[r11]     // Catch:{ Exception -> 0x031f }
            r12 = 62
            r10[r14] = r12     // Catch:{ Exception -> 0x031f }
            r12 = 6
            r10[r13] = r12     // Catch:{ Exception -> 0x031f }
            r12 = 2
            r10[r12] = r14     // Catch:{ Exception -> 0x031f }
            r12 = 3
            r10[r12] = r11     // Catch:{ Exception -> 0x031f }
            java.lang.Object[] r12 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x031f }
            getCode(r0, r10, r14, r12)     // Catch:{ Exception -> 0x031f }
            r0 = r12[r14]     // Catch:{ Exception -> 0x031f }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x031f }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x031f }
            java.lang.Object[] r10 = new java.lang.Object[r13]     // Catch:{ all -> 0x030d }
            r10[r14] = r0     // Catch:{ all -> 0x030d }
            r12 = 0
            float r0 = android.graphics.PointF.length(r12, r12)     // Catch:{ all -> 0x030d }
            int r0 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            int r0 = 49 - r0
            int r15 = android.text.TextUtils.getCapsMode(r6, r14, r14)     // Catch:{ all -> 0x030d }
            int r15 = 11089 - r15
            int r12 = android.graphics.Color.red(r14)     // Catch:{ all -> 0x030d }
            char r12 = (char) r12     // Catch:{ all -> 0x030d }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r15, r12)     // Catch:{ all -> 0x030d }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x030d }
            java.lang.Class[] r12 = new java.lang.Class[r13]     // Catch:{ all -> 0x030d }
            r12[r14] = r4     // Catch:{ all -> 0x030d }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r12)     // Catch:{ all -> 0x030d }
            java.lang.Object r0 = r0.invoke(r7, r10)     // Catch:{ all -> 0x030d }
            android.hardware.SensorManager r0 = (android.hardware.SensorManager) r0     // Catch:{ Exception -> 0x031f }
            r1.BuildConfig = r0     // Catch:{ Exception -> 0x031f }
            if (r0 != 0) goto L_0x00ad
            r0 = 0
            goto L_0x00ae
        L_0x00ad:
            r0 = 1
        L_0x00ae:
            r10 = 48
            r12 = 33
            if (r0 == r13) goto L_0x0155
            java.lang.String r0 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001"
            int[] r2 = new int[r11]     // Catch:{ Exception -> 0x031f }
            r15 = 68
            r2[r14] = r15     // Catch:{ Exception -> 0x031f }
            r2[r13] = r12     // Catch:{ Exception -> 0x031f }
            r15 = 90
            r16 = 2
            r2[r16] = r15     // Catch:{ Exception -> 0x031f }
            r15 = 3
            r2[r15] = r14     // Catch:{ Exception -> 0x031f }
            java.lang.Object[] r15 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x031f }
            getCode(r0, r2, r13, r15)     // Catch:{ Exception -> 0x031f }
            r0 = r15[r14]     // Catch:{ Exception -> 0x031f }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x031f }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x031f }
            java.lang.Object[] r2 = new java.lang.Object[r13]     // Catch:{ all -> 0x014c }
            r2[r14] = r0     // Catch:{ all -> 0x014c }
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x014c }
            int r0 = r0 >> 16
            int r0 = 41 - r0
            int r6 = android.text.TextUtils.lastIndexOf(r6, r10, r14, r14)     // Catch:{ all -> 0x014c }
            int r6 = 10023 - r6
            int r10 = android.view.View.MeasureSpec.getMode(r14)     // Catch:{ all -> 0x014c }
            int r10 = r10 + 12278
            char r10 = (char) r10     // Catch:{ all -> 0x014c }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r10)     // Catch:{ all -> 0x014c }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x014c }
            java.lang.String r6 = "CancelReason"
            java.lang.Class[] r10 = new java.lang.Class[r13]     // Catch:{ all -> 0x014c }
            r10[r14] = r4     // Catch:{ all -> 0x014c }
            java.lang.reflect.Method r0 = r0.getMethod(r6, r10)     // Catch:{ all -> 0x014c }
            r0.invoke(r7, r2)     // Catch:{ all -> 0x014c }
            int r0 = fromCode
            int r0 = r0 + 115
            int r2 = r0 % 128
            remove = r2
            r2 = 2
            int r0 = r0 % r2
            r0 = 0
        L_0x010b:
            android.util.SparseArray<java.lang.Object> r2 = r1.CancelReason     // Catch:{ Exception -> 0x031f }
            int r2 = r2.size()     // Catch:{ Exception -> 0x031f }
            if (r0 >= r2) goto L_0x014b
            int r2 = remove
            int r2 = r2 + 115
            int r6 = r2 % 128
            fromCode = r6
            r6 = 2
            int r2 = r2 % r6
            android.util.SparseArray<java.lang.Object> r2 = r1.CancelReason     // Catch:{ Exception -> 0x031f }
            java.lang.Object r2 = r2.valueAt(r0)     // Catch:{ Exception -> 0x031f }
            r6 = 204(0xcc, float:2.86E-43)
            long r15 = android.widget.ExpandableListView.getPackedPositionForChild(r14, r14)     // Catch:{ Exception -> 0x031f }
            int r10 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            int r10 = 33 - r10
            long r15 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ Exception -> 0x031f }
            int r7 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            int r7 = r7 + 3113
            int r15 = android.widget.ExpandableListView.getPackedPositionGroup(r8)     // Catch:{ Exception -> 0x031f }
            char r15 = (char) r15     // Catch:{ Exception -> 0x031f }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r10, r7, r15)     // Catch:{ Exception -> 0x031f }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ Exception -> 0x031f }
            java.lang.reflect.Field r7 = r7.getField(r5)     // Catch:{ Exception -> 0x031f }
            r7.setInt(r2, r6)     // Catch:{ Exception -> 0x031f }
            int r0 = r0 + 1
            r7 = 0
            goto L_0x010b
        L_0x014b:
            return
        L_0x014c:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x031f }
            if (r2 == 0) goto L_0x0154
            throw r2     // Catch:{ Exception -> 0x031f }
        L_0x0154:
            throw r0     // Catch:{ Exception -> 0x031f }
        L_0x0155:
            r29.getCode()     // Catch:{ Exception -> 0x031f }
            r7 = 0
        L_0x0159:
            android.util.SparseArray<java.lang.Object> r0 = r1.CancelReason     // Catch:{ Exception -> 0x031f }
            int r0 = r0.size()     // Catch:{ Exception -> 0x031f }
            if (r7 >= r0) goto L_0x0163
            r0 = 0
            goto L_0x0164
        L_0x0163:
            r0 = 1
        L_0x0164:
            if (r0 == r13) goto L_0x030c
            int r0 = fromCode
            int r0 = r0 + 47
            int r15 = r0 % 128
            remove = r15
            r15 = 2
            int r0 = r0 % r15
            android.util.SparseArray<java.lang.Object> r0 = r1.CancelReason     // Catch:{ Exception -> 0x031f }
            java.lang.Object r15 = r0.valueAt(r7)     // Catch:{ Exception -> 0x031f }
            android.hardware.SensorManager r0 = r1.BuildConfig     // Catch:{ Exception -> 0x0230 }
            int r20 = android.text.TextUtils.getCapsMode(r6, r14, r14)     // Catch:{ Exception -> 0x0230 }
            int r12 = 34 - r20
            int r11 = android.text.TextUtils.getOffsetAfter(r6, r14)     // Catch:{ Exception -> 0x0230 }
            int r11 = 3114 - r11
            int r13 = android.view.View.MeasureSpec.getSize(r14)     // Catch:{ Exception -> 0x0230 }
            char r13 = (char) r13     // Catch:{ Exception -> 0x0230 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r12, r11, r13)     // Catch:{ Exception -> 0x0230 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ Exception -> 0x0230 }
            java.lang.String r12 = "getCode"
            java.lang.reflect.Field r11 = r11.getField(r12)     // Catch:{ Exception -> 0x0230 }
            int r11 = r11.getInt(r15)     // Catch:{ Exception -> 0x0230 }
            android.hardware.Sensor r0 = r0.getDefaultSensor(r11)     // Catch:{ Exception -> 0x0230 }
            if (r0 != 0) goto L_0x01f4
            int r0 = fromCode
            int r0 = r0 + 61
            int r11 = r0 % 128
            remove = r11
            r11 = 2
            int r0 = r0 % r11
            if (r0 != 0) goto L_0x01cf
            r0 = 957(0x3bd, float:1.341E-42)
            r11 = 0
            float r12 = android.util.TypedValue.complexToFraction(r14, r11, r11)     // Catch:{ Exception -> 0x0230 }
            int r12 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
            int r12 = r12 + 34
            int r11 = android.widget.ExpandableListView.getPackedPositionType(r8)     // Catch:{ Exception -> 0x0230 }
            int r11 = r11 + 3114
            int r13 = android.graphics.drawable.Drawable.resolveOpacity(r14, r14)     // Catch:{ Exception -> 0x0230 }
            char r13 = (char) r13     // Catch:{ Exception -> 0x0230 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r12, r11, r13)     // Catch:{ Exception -> 0x0230 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ Exception -> 0x0230 }
            java.lang.reflect.Field r11 = r11.getField(r5)     // Catch:{ Exception -> 0x0230 }
        L_0x01cb:
            r11.setInt(r15, r0)     // Catch:{ Exception -> 0x0230 }
            goto L_0x01ef
        L_0x01cf:
            r0 = 203(0xcb, float:2.84E-43)
            int r11 = android.text.TextUtils.lastIndexOf(r6, r10, r14, r14)     // Catch:{ Exception -> 0x0230 }
            int r11 = r11 + 35
            int r12 = android.text.TextUtils.getTrimmedLength(r6)     // Catch:{ Exception -> 0x0230 }
            int r12 = 3114 - r12
            int r13 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ Exception -> 0x0230 }
            int r13 = r13 >> 8
            char r13 = (char) r13     // Catch:{ Exception -> 0x0230 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r12, r13)     // Catch:{ Exception -> 0x0230 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ Exception -> 0x0230 }
            java.lang.reflect.Field r11 = r11.getField(r5)     // Catch:{ Exception -> 0x0230 }
            goto L_0x01cb
        L_0x01ef:
            r9 = 0
        L_0x01f0:
            r11 = 33
            goto L_0x02ef
        L_0x01f4:
            android.hardware.SensorManager r11 = r1.BuildConfig     // Catch:{ Exception -> 0x0230 }
            android.hardware.SensorEventListener r12 = r1.getCode     // Catch:{ Exception -> 0x0230 }
            r23 = 1000000(0xf4240, double:4.940656E-318)
            long r25 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ Exception -> 0x0230 }
            int r13 = (r25 > r8 ? 1 : (r25 == r8 ? 0 : -1))
            int r13 = 35 - r13
            int r10 = android.widget.ExpandableListView.getPackedPositionType(r8)     // Catch:{ Exception -> 0x0230 }
            int r10 = 3114 - r10
            float r26 = android.media.AudioTrack.getMaxVolume()     // Catch:{ Exception -> 0x0230 }
            r18 = 0
            int r26 = (r26 > r18 ? 1 : (r26 == r18 ? 0 : -1))
            r22 = 1
            int r8 = 1 - r26
            char r8 = (char) r8     // Catch:{ Exception -> 0x0230 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r13, r10, r8)     // Catch:{ Exception -> 0x0230 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ Exception -> 0x0230 }
            java.lang.String r9 = "BuildConfig"
            java.lang.reflect.Field r8 = r8.getField(r9)     // Catch:{ Exception -> 0x0230 }
            long r8 = r8.getLong(r15)     // Catch:{ Exception -> 0x0230 }
            long r8 = r23 / r8
            int r9 = (int) r8     // Catch:{ Exception -> 0x0230 }
            r11.registerListener(r12, r0, r9)     // Catch:{ Exception -> 0x0230 }
            r9 = 0
            r10 = 48
            goto L_0x01f0
        L_0x0230:
            r0 = move-exception
            java.lang.String r8 = "\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001"
            r9 = 4
            int[] r10 = new int[r9]     // Catch:{ Exception -> 0x031f }
            r9 = 101(0x65, float:1.42E-43)
            r10[r14] = r9     // Catch:{ Exception -> 0x031f }
            r9 = 33
            r11 = 1
            r10[r11] = r9     // Catch:{ Exception -> 0x031f }
            r9 = 20
            r12 = 2
            r10[r12] = r9     // Catch:{ Exception -> 0x031f }
            r9 = 3
            r10[r9] = r14     // Catch:{ Exception -> 0x031f }
            java.lang.Object[] r9 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x031f }
            getCode(r8, r10, r11, r9)     // Catch:{ Exception -> 0x031f }
            r8 = r9[r14]     // Catch:{ Exception -> 0x031f }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x031f }
            java.lang.String r8 = r8.intern()     // Catch:{ Exception -> 0x031f }
            java.lang.Object[] r9 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x031f }
            float r10 = android.media.AudioTrack.getMaxVolume()     // Catch:{ Exception -> 0x031f }
            r11 = 0
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            r11 = 33
            int r10 = r10 + r11
            int r12 = android.view.View.combineMeasuredStates(r14, r14)     // Catch:{ Exception -> 0x031f }
            int r12 = r12 + 3114
            long r23 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ Exception -> 0x031f }
            r27 = -1
            int r13 = (r23 > r27 ? 1 : (r23 == r27 ? 0 : -1))
            r21 = 1
            int r13 = 1 - r13
            char r13 = (char) r13     // Catch:{ Exception -> 0x031f }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r12, r13)     // Catch:{ Exception -> 0x031f }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ Exception -> 0x031f }
            java.lang.reflect.Field r10 = r10.getField(r2)     // Catch:{ Exception -> 0x031f }
            java.lang.Object r10 = r10.get(r15)     // Catch:{ Exception -> 0x031f }
            r9[r14] = r10     // Catch:{ Exception -> 0x031f }
            r10 = 4
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x0303 }
            r10 = 3
            r12[r10] = r9     // Catch:{ all -> 0x0303 }
            r9 = 2
            r12[r9] = r8     // Catch:{ all -> 0x0303 }
            java.lang.Boolean r8 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0303 }
            r9 = 1
            r12[r9] = r8     // Catch:{ all -> 0x0303 }
            r12[r14] = r0     // Catch:{ all -> 0x0303 }
            int r0 = android.view.Gravity.getAbsoluteGravity(r14, r14)     // Catch:{ all -> 0x0303 }
            int r0 = r0 + 41
            float r8 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0303 }
            r9 = 0
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            int r8 = r8 + 10023
            int r10 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0303 }
            int r10 = r10 >> 8
            int r10 = 12278 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x0303 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r8, r10)     // Catch:{ all -> 0x0303 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0303 }
            r8 = 4
            java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x0303 }
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            r10[r14] = r8     // Catch:{ all -> 0x0303 }
            java.lang.Class r8 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0303 }
            r13 = 1
            r10[r13] = r8     // Catch:{ all -> 0x0303 }
            r8 = 2
            r10[r8] = r4     // Catch:{ all -> 0x0303 }
            r8 = 3
            r10[r8] = r3     // Catch:{ all -> 0x0303 }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r10)     // Catch:{ all -> 0x0303 }
            r8 = 0
            r0.invoke(r8, r12)     // Catch:{ all -> 0x0303 }
            r0 = 204(0xcc, float:2.86E-43)
            int r8 = android.os.Process.myTid()     // Catch:{ Exception -> 0x031f }
            int r8 = r8 >> 22
            int r8 = r8 + 34
            r10 = 48
            int r12 = android.text.TextUtils.lastIndexOf(r6, r10, r14)     // Catch:{ Exception -> 0x031f }
            int r12 = r12 + 3115
            int r13 = android.text.TextUtils.indexOf(r6, r6, r14)     // Catch:{ Exception -> 0x031f }
            char r13 = (char) r13     // Catch:{ Exception -> 0x031f }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r12, r13)     // Catch:{ Exception -> 0x031f }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ Exception -> 0x031f }
            java.lang.reflect.Field r8 = r8.getField(r5)     // Catch:{ Exception -> 0x031f }
            r8.setInt(r15, r0)     // Catch:{ Exception -> 0x031f }
        L_0x02ef:
            int r7 = r7 + 1
            int r0 = remove
            int r0 = r0 + 15
            int r8 = r0 % 128
            fromCode = r8
            r8 = 2
            int r0 = r0 % r8
            r8 = 0
            r11 = 4
            r12 = 33
            r13 = 1
            goto L_0x0159
        L_0x0303:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x031f }
            if (r2 == 0) goto L_0x030b
            throw r2     // Catch:{ Exception -> 0x031f }
        L_0x030b:
            throw r0     // Catch:{ Exception -> 0x031f }
        L_0x030c:
            return
        L_0x030d:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x031f }
            if (r2 == 0) goto L_0x0315
            throw r2     // Catch:{ Exception -> 0x031f }
        L_0x0315:
            throw r0     // Catch:{ Exception -> 0x031f }
        L_0x0316:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x031f }
            if (r2 == 0) goto L_0x031e
            throw r2     // Catch:{ Exception -> 0x031f }
        L_0x031e:
            throw r0     // Catch:{ Exception -> 0x031f }
        L_0x031f:
            r0 = move-exception
            r2 = 4
            int[] r6 = new int[r2]
            r6 = {134, 38, 158, 28} // fill-array
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]
            r9 = 0
            getCode(r9, r6, r7, r8)
            r6 = r8[r14]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = r6.intern()
            java.lang.Object[] r7 = new java.lang.Object[r14]
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x0382 }
            r2 = 3
            r8[r2] = r7     // Catch:{ all -> 0x0382 }
            r2 = 2
            r8[r2] = r6     // Catch:{ all -> 0x0382 }
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0382 }
            r6 = 1
            r8[r6] = r2     // Catch:{ all -> 0x0382 }
            r8[r14] = r0     // Catch:{ all -> 0x0382 }
            long r6 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0382 }
            r9 = 0
            int r0 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            int r0 = 42 - r0
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0382 }
            int r2 = r2 >> 24
            int r2 = r2 + 10024
            int r6 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0382 }
            int r6 = r6 >> 16
            int r6 = r6 + 12278
            char r6 = (char) r6     // Catch:{ all -> 0x0382 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r2, r6)     // Catch:{ all -> 0x0382 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0382 }
            r2 = 4
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x0382 }
            java.lang.Class<java.lang.Throwable> r6 = java.lang.Throwable.class
            r2[r14] = r6     // Catch:{ all -> 0x0382 }
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0382 }
            r7 = 1
            r2[r7] = r6     // Catch:{ all -> 0x0382 }
            r6 = 2
            r2[r6] = r4     // Catch:{ all -> 0x0382 }
            r4 = 3
            r2[r4] = r3     // Catch:{ all -> 0x0382 }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r2)     // Catch:{ all -> 0x0382 }
            r2 = 0
            r0.invoke(r2, r8)     // Catch:{ all -> 0x0382 }
            return
        L_0x0382:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x038a
            throw r2
        L_0x038a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.ReasonCode.valueOf():void");
    }

    private void getCode(int i10, String str, float f10, long j10, int i11, boolean z10) {
        int i12 = fromCode + 107;
        int i13 = i12 % 128;
        remove = i13;
        if (i12 % 2 == 0) {
            int i14 = 27 / 0;
            if (!z10) {
                return;
            }
        } else {
            if (!(z10)) {
                return;
            }
        }
        int i15 = i13 + 105;
        fromCode = i15 % 128;
        int i16 = i15 % 2;
        if ((i11 > 0) && j10 > 0) {
            SparseArray<Object> sparseArray = this.CancelReason;
            try {
                Object[] objArr = new Object[5];
                objArr[4] = Integer.valueOf(i11);
                objArr[3] = Long.valueOf(j10);
                objArr[2] = Float.valueOf(f10);
                objArr[1] = str;
                objArr[0] = Integer.valueOf(i10);
                Class cls = Integer.TYPE;
                sparseArray.put(i10, ((Class) getCode.CancelReason(TextUtils.indexOf("", '0') + 35, 3114 - Color.green(0), (char) (ViewConfiguration.getScrollDefaultDelay() >> 16))).getDeclaredConstructor(new Class[]{cls, String.class, Float.TYPE, Long.TYPE, cls}).newInstance(objArr));
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
    }

    public final void CancelReason() {
        Throwable cause;
        Class cls = String.class;
        Object[] objArr = new Object[1];
        CancelReason((short) (TextUtils.getOffsetAfter("", 0) - 77), (ViewConfiguration.getScrollDefaultDelay() >> 16) - 81, -488729378 - KeyEvent.keyCodeFromString(""), ((Process.getThreadPriority(0) + 20) >> 6) + 666140179, (byte) (-97 - TextUtils.lastIndexOf("", '0', 0)), objArr);
        try {
            ((Class) getCode.CancelReason(41 - Color.alpha(0), 10023 - MotionEvent.axisFromString(""), (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr[0]).intern()});
            try {
                SensorManager sensorManager = this.BuildConfig;
                if ((sensorManager != null ? 'K' : 'N') != 'N') {
                    int i10 = fromCode + 57;
                    remove = i10 % 128;
                    if (!(i10 % 2 == 0)) {
                        sensorManager.unregisterListener(this.getCode);
                        int i11 = fromCode + 39;
                        remove = i11 % 128;
                        int i12 = i11 % 2;
                        return;
                    }
                    sensorManager.unregisterListener(this.getCode);
                    try {
                        throw null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e10) {
                Object[] objArr2 = new Object[1];
                CancelReason((short) (TextUtils.indexOf("", '0') + 43), KeyEvent.keyCodeFromString("") - 69, ((byte) KeyEvent.getModifierMetaStateMask()) - 488729391, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 666140204, (byte) (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr2);
                Object intern = ((String) objArr2[0]).intern();
                Object[] objArr3 = new Object[4];
                objArr3[3] = new Object[0];
                objArr3[2] = intern;
                objArr3[1] = Boolean.FALSE;
                objArr3[0] = e10;
                ((Class) getCode.CancelReason(41 - TextUtils.indexOf("", ""), MotionEvent.axisFromString("") + 10025, (char) (Color.alpha(0) + 12278))).getMethod("values", new Class[]{Throwable.class, Boolean.TYPE, cls, Object[].class}).invoke((Object) null, objArr3);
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getCode(java.lang.String r12, int[] r13, boolean r14, java.lang.Object[] r15) {
        /*
            if (r12 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r12 = r12.getBytes(r0)
        L_0x0008:
            byte[] r12 = (byte[]) r12
            java.lang.Object r0 = com.geocomply.internal.WorkContinuation.valueOf
            monitor-enter(r0)
            r1 = 0
            r2 = r13[r1]     // Catch:{ all -> 0x008b }
            r3 = 1
            r4 = r13[r3]     // Catch:{ all -> 0x008b }
            r5 = 2
            r6 = r13[r5]     // Catch:{ all -> 0x008b }
            r7 = 3
            r7 = r13[r7]     // Catch:{ all -> 0x008b }
            char[] r8 = valueOf     // Catch:{ all -> 0x008b }
            char[] r9 = new char[r4]     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x008b }
            if (r12 == 0) goto L_0x0047
            char[] r2 = new char[r4]     // Catch:{ all -> 0x008b }
            com.geocomply.internal.WorkContinuation.values = r1     // Catch:{ all -> 0x008b }
            r8 = 0
        L_0x0027:
            int r10 = com.geocomply.internal.WorkContinuation.values     // Catch:{ all -> 0x008b }
            if (r10 >= r4) goto L_0x0046
            byte r11 = r12[r10]     // Catch:{ all -> 0x008b }
            if (r11 != r3) goto L_0x0038
            char r11 = r9[r10]     // Catch:{ all -> 0x008b }
            int r11 = r11 << r3
            int r11 = r11 + r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x008b }
            r2[r10] = r8     // Catch:{ all -> 0x008b }
            goto L_0x003f
        L_0x0038:
            char r11 = r9[r10]     // Catch:{ all -> 0x008b }
            int r11 = r11 << r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x008b }
            r2[r10] = r8     // Catch:{ all -> 0x008b }
        L_0x003f:
            char r8 = r2[r10]     // Catch:{ all -> 0x008b }
            int r10 = r10 + 1
            com.geocomply.internal.WorkContinuation.values = r10     // Catch:{ all -> 0x008b }
            goto L_0x0027
        L_0x0046:
            r9 = r2
        L_0x0047:
            if (r7 <= 0) goto L_0x0056
            char[] r12 = new char[r4]     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r9, r1, r12, r1, r4)     // Catch:{ all -> 0x008b }
            int r2 = r4 - r7
            java.lang.System.arraycopy(r12, r1, r9, r2, r7)     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r12, r7, r9, r1, r2)     // Catch:{ all -> 0x008b }
        L_0x0056:
            if (r14 == 0) goto L_0x006d
            char[] r12 = new char[r4]     // Catch:{ all -> 0x008b }
            com.geocomply.internal.WorkContinuation.values = r1     // Catch:{ all -> 0x008b }
        L_0x005c:
            int r14 = com.geocomply.internal.WorkContinuation.values     // Catch:{ all -> 0x008b }
            if (r14 >= r4) goto L_0x006c
            int r2 = r4 - r14
            int r2 = r2 - r3
            char r2 = r9[r2]     // Catch:{ all -> 0x008b }
            r12[r14] = r2     // Catch:{ all -> 0x008b }
            int r14 = r14 + 1
            com.geocomply.internal.WorkContinuation.values = r14     // Catch:{ all -> 0x008b }
            goto L_0x005c
        L_0x006c:
            r9 = r12
        L_0x006d:
            if (r6 <= 0) goto L_0x0082
            com.geocomply.internal.WorkContinuation.values = r1     // Catch:{ all -> 0x008b }
        L_0x0071:
            int r12 = com.geocomply.internal.WorkContinuation.values     // Catch:{ all -> 0x008b }
            if (r12 >= r4) goto L_0x0082
            char r14 = r9[r12]     // Catch:{ all -> 0x008b }
            r2 = r13[r5]     // Catch:{ all -> 0x008b }
            int r14 = r14 - r2
            char r14 = (char) r14     // Catch:{ all -> 0x008b }
            r9[r12] = r14     // Catch:{ all -> 0x008b }
            int r12 = r12 + 1
            com.geocomply.internal.WorkContinuation.values = r12     // Catch:{ all -> 0x008b }
            goto L_0x0071
        L_0x0082:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x008b }
            r12.<init>(r9)     // Catch:{ all -> 0x008b }
            monitor-exit(r0)     // Catch:{ all -> 0x008b }
            r15[r1] = r12
            return
        L_0x008b:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.ReasonCode.getCode(java.lang.String, int[], boolean, java.lang.Object[]):void");
    }

    private static void CancelReason(short s10, int i10, int i11, int i12, byte b10, Object[] objArr) {
        String obj;
        synchronized (stopWorkContinuation.CancelReason) {
            StringBuilder sb2 = new StringBuilder();
            int i13 = ClientDeviceConfigListenerNotFoundException;
            int i14 = i10 + i13;
            boolean z10 = i14 == -1;
            if (z10) {
                byte[] bArr = getMessage;
                if (bArr != null) {
                    i14 = (byte) (bArr[values + i12] + i13);
                } else {
                    i14 = (short) (put[values + i12] + i13);
                }
            }
            if (i14 > 0) {
                stopWorkContinuation.valueOf = ((i12 + i14) - 2) + values + (z10 ? 1 : 0);
                char c10 = (char) (i11 + CustomFields);
                stopWorkContinuation.getCode = c10;
                sb2.append(c10);
                stopWorkContinuation.values = stopWorkContinuation.getCode;
                stopWorkContinuation.BuildConfig = 1;
                while (stopWorkContinuation.BuildConfig < i14) {
                    byte[] bArr2 = getMessage;
                    if (bArr2 != null) {
                        int i15 = stopWorkContinuation.valueOf;
                        stopWorkContinuation.valueOf = i15 - 1;
                        stopWorkContinuation.getCode = (char) (stopWorkContinuation.values + (((byte) (bArr2[i15] + s10)) ^ b10));
                    } else {
                        short[] sArr = put;
                        int i16 = stopWorkContinuation.valueOf;
                        stopWorkContinuation.valueOf = i16 - 1;
                        stopWorkContinuation.getCode = (char) (stopWorkContinuation.values + (((short) (sArr[i16] + s10)) ^ b10));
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
}
