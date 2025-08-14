package com.geocomply.client;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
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
import com.geocomply.core.values;
import com.geocomply.internal.GeoComplyClient;
import com.geocomply.internal.stopWorkContinuation;
import com.geocomply.internal.toString;
import com.plaid.internal.f;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public final class remove extends valueOf implements GeoComplyClientGeolocationCancellationListener, GeoComplyClientListener {
    private static int getEventListener = 1;
    private static boolean getInstance;
    private static int getReasonCode;
    private static int getUserId;
    private static boolean getUserPhoneNumber;
    private static char[] setUserId;
    private static char[] setUserPhoneNumber;
    List<String> BuildConfig = new ArrayList();
    private String ClientDeviceConfigListenerNotFoundException;
    private Object CustomFields$67989b9f;
    private final int DependenciesNotFoundException = 3;
    private final int DisabledBluetoothException = 5;
    private final int DisabledIndoorGeolocationException = 7;
    private final int EncryptRequestException = 4;
    private final int Error = 6;
    private final int GeoComplyClient = 8;
    private final int clear = 2;
    private fromCode fromCode = fromCode.NONE;
    private final int get = 1;
    private GeoComplyClientListener getCode;
    private int getCustomFields = -1;
    private String getMessage;
    private final int init = 11;
    private final int isNeedRetry = 9;
    private final int keySet = 0;
    private String put;
    private final int remove = 13;
    private final int setData = 12;
    private final int toString = 10;
    private String valueOf;
    private GeoComplyClientGeolocationCancellationListener values;

    static {
        CancelReason();
        TextUtils.lastIndexOf("", '0', 0);
        MotionEvent.axisFromString("");
        int i10 = getReasonCode + 121;
        getEventListener = i10 % 128;
        int i11 = i10 % 2;
    }

    public remove(Object obj) {
        this.CustomFields$67989b9f = obj;
    }

    static /* synthetic */ String CancelReason(remove remove2) {
        int i10 = getEventListener + 59;
        getReasonCode = i10 % 128;
        boolean z10 = i10 % 2 == 0;
        String str = remove2.getMessage;
        if (z10) {
            return str;
        }
        throw null;
    }

    static void CancelReason() {
        setUserPhoneNumber = new char[]{Matrix.MATRIX_TYPE_RANDOM_REGULAR, 173, 188, 180, 169, 169, 180, 182, 169, 173, 176, 176, 172, 165, 173, 177, 175, 177, 185, 179, 174, 174, 168, 173, 169, 164, 170, 171, '-', 'n', '}', 'y', 'S', 'N', 'v', '{', 'w', 't', 'u', 'W', '4', '?', 'a', 'y', 'w', 'r', 'w', '|', 'c', ':', ' ', 'J', 'J', 'B', 'Q', 'S', 'N', 'N', 'P', '[', Matrix.MATRIX_TYPE_RANDOM_UT, 'G', 'B', 'A', 'G', Matrix.MATRIX_TYPE_RANDOM_LT, 'F', 'B', 'Q', 'V', 'O', 'P', 'J', Matrix.MATRIX_TYPE_RANDOM_LT, 'K', 'J', 'W', 'Y', 'J', 149, 264, 264, 298, 306, 305, 298, 304, 314, 308, 303, 295, 292, 305, 307, 268, 271, 310, 310, 312, 305, 264, 265, 304, 305, 304, 302, 303, 301, 298, 266, 269, 303, 300, 309, 273, 271, 310, 310, 312, ';', 134, 155, '{', '{', 162, 165, '~', '|', 166, 168, 161, 'x', 'z', 161, 159, '~', '[', 'f', 136, 160, 158, 153, 158, 163, 138, 'a', '?', 160, 198, 200, 197, 161, 161, 201, 203, 164, 160, 202, 202, 198, 198, 178, 144, 132, 132, 167, 209, 202, 194, 193, 202, 210, 167, 165, 204, 202, 204, 200, 192, 199, 203, 203, 200, 180, 'g', 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, 206, '/', 'c', 'k', 'm', 'r', 'r', 'n', 'n', 'n', 'i', 'i', 'j', 'f', '9', 'i', 'g', 'p', 'j', 'b', 'k', 'n', 'l', 'n', 'G', '2', 'Y', 'i', 'B', 'J', ':', 'n', 'l', 'n', 'G', 'B', 'l', 's', 'i', 'j', 'n', 'l', 'n', 'T', '-', ':', 'c', 'i', 'g', 'p', 'j', 'b', ')', 'y', 163, '7', 'p', 'r', 'k', 'B', 'G', 'n', 'l', 'n', 'k', 'b', 'j', 'p', 'g', 'i', 'c', ':', 'B', 'd', 'i', 'i', 'A', 'I', 'p', 'p', 'r', 'k', 'B', 'B', 'd', 'b', '@', '&', 'O', 23, 'Y', 128, 'V', 22, '/', 'Q', 163, 161, 161, 169, 167, 161, 158, 164, 167, 167, 161, 148, Matrix.MATRIX_TYPE_RANDOM_LT, 146, 147, 154, 156, 163, 157, 157, 151, ' ', 'P', 'V', 'V', 'X', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'K', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'X', 'K', 'M', 'T', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, 'V', 187, 193, 193, 196, 181, 173, 188, 187, 182, 191, 196, 195, 189, 182, 'o', 228, 234, 232, 231, 204, 170, 165, 195, 227, 225, 221, 220, 225, 198, 192, 220, 224, 223, 223, 228, 228, 228, 232, 201, 196, 223, 226, 199, 195, 227, 225, 227, 175, 175, 184, 177, '8', 'n', 'n', 'i', 'i', 'j', 'f', 'p', 'r'};
        getInstance = true;
        setUserId = new char[]{262, 281, 292, 279, 266, 282, 275, 276, 258, 264, 294, 307, 296, 298, 305, 313, 302, 308, 229, 306, 309, 297, 243, 299, 245, 268, 318, 273, 312, 311, 284, 300, 310, 314, 317, 316, 301, 265, 255, 320, 322, 277, 261, 274, 237, 238, 280, 242, 236, 269, 287, 247, 246, 248};
        getUserPhoneNumber = true;
        getUserId = f.SDK_ASSET_ICON_ARROW_RIGHT_DOWN_VALUE;
    }

    static /* synthetic */ String valueOf(remove remove2) {
        int i10 = getEventListener + 123;
        int i11 = i10 % 128;
        getReasonCode = i11;
        int i12 = i10 % 2;
        String str = remove2.put;
        int i13 = i11 + 119;
        getEventListener = i13 % 128;
        int i14 = i13 % 2;
        return str;
    }

    public final void BuildConfig(String str) {
        int i10 = getEventListener;
        int i11 = i10 + 3;
        getReasonCode = i11 % 128;
        int i12 = i11 % 2;
        this.ClientDeviceConfigListenerNotFoundException = str;
        int i13 = i10 + 35;
        getReasonCode = i13 % 128;
        int i14 = i13 % 2;
    }

    public final void getCode(GeoComplyClientListener geoComplyClientListener) {
        int i10 = getReasonCode + 71;
        int i11 = i10 % 128;
        getEventListener = i11;
        int i12 = i10 % 2;
        this.getCode = geoComplyClientListener;
        int i13 = i11 + 45;
        getReasonCode = i13 % 128;
        int i14 = i13 % 2;
    }

    public final void onGeolocationAvailable(String str) {
        Throwable cause;
        char c10;
        boolean z10;
        char c11;
        boolean z11;
        Error error;
        String str2 = str;
        Class<String> cls = String.class;
        int i10 = getReasonCode + 3;
        getEventListener = i10 % 128;
        int i11 = i10 % 2;
        Object[] objArr = new Object[1];
        CancelReason("\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001", new int[]{0, 28, 99, 0}, false, objArr);
        try {
            ((Class) getCode.CancelReason(42 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), 10025 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (char) (TextUtils.getOffsetAfter("", 0) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr[0]).intern()});
            try {
                ((Class) getCode.CancelReason(33 - Gravity.getAbsoluteGravity(0, 0), ViewConfiguration.getLongPressTimeout() >> 16, (char) (29440 - (ViewConfiguration.getJumpTapTimeout() >> 16)))).getMethod("setStopUpdatingListener", (Class[]) null).invoke(this.CustomFields$67989b9f, (Object[]) null);
                try {
                    ((Class) getCode.CancelReason(ExpandableListView.getPackedPositionGroup(0) + 33, KeyEvent.normalizeMetaState(0), (char) (29440 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)))).getMethod("stopUpdating", (Class[]) null).invoke(this.CustomFields$67989b9f, (Object[]) null);
                    try {
                        ((Class) getCode.CancelReason(33 - TextUtils.indexOf("", "", 0), View.combineMeasuredStates(0, 0), (char) (29440 - TextUtils.indexOf("", "")))).getMethod("isGeolocationInProgress", (Class[]) null).invoke(this.CustomFields$67989b9f, (Object[]) null);
                        try {
                            ((Class) getCode.CancelReason(View.MeasureSpec.makeMeasureSpec(0, 0) + 33, Process.myPid() >> 22, (char) (29440 - TextUtils.getCapsMode("", 0, 0)))).getMethod("IpError", (Class[]) null).invoke(this.CustomFields$67989b9f, (Object[]) null);
                            try {
                                if (((Class) getCode.CancelReason((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 33, (Process.getThreadPriority(0) + 20) >> 6, (char) (29439 - TextUtils.indexOf("", '0')))).getDeclaredField("isGeolocationInProgress").getBoolean(this.CustomFields$67989b9f)) {
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                                if (!z11) {
                                    error = Error.XML_OMITTED;
                                    int i12 = getReasonCode + 65;
                                    getEventListener = i12 % 128;
                                    int i13 = i12 % 2;
                                } else {
                                    error = Error.NONE;
                                }
                                getCode(new put(error, this.ClientDeviceConfigListenerNotFoundException, this.fromCode));
                            } catch (Exception e10) {
                                ((Class) getCode.CancelReason('Y' - AndroidCharacter.getMirror('0'), 10024 - Color.alpha(0), (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 12278))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{e10.toString()});
                            } catch (Throwable th2) {
                                Throwable cause2 = th2.getCause();
                                if (cause2 != null) {
                                    throw cause2;
                                }
                                throw th2;
                            }
                            valueOf();
                            if (this.getCode != null) {
                                if (((Class) getCode.CancelReason(31 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), View.MeasureSpec.getMode(0) + 889, (char) Gravity.getAbsoluteGravity(0, 0))).isInstance(this.CustomFields$67989b9f)) {
                                    c10 = '\\';
                                } else {
                                    c10 = 'X';
                                }
                                if (c10 != '\\') {
                                    this.getCode.onGeolocationAvailable(str2);
                                    return;
                                }
                                int i14 = getEventListener + 59;
                                getReasonCode = i14 % 128;
                                int i15 = i14 % 2;
                                try {
                                    z10 = ((Boolean) ((Class) getCode.CancelReason(42 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), AndroidCharacter.getMirror('0') + 636, (char) (TextUtils.indexOf("", '0') + 1))).getMethod("GeoComplyClientIpChangeListener", (Class[]) null).invoke(((Class) getCode.CancelReason((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 33, -1 - TextUtils.lastIndexOf("", '0', 0, 0), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 29440))).getDeclaredField("EncryptRequestException").get(this.CustomFields$67989b9f), (Object[]) null)).booleanValue();
                                } catch (NullPointerException e11) {
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr2 = new Object[1];
                                    CancelReason("\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000", new int[]{28, 22, 13, 0}, false, objArr2);
                                    sb2.append(((String) objArr2[0]).intern());
                                    sb2.append(e11.getMessage());
                                    try {
                                        ((Class) getCode.CancelReason((ViewConfiguration.getFadingEdgeLength() >> 16) + 41, 10024 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (12278 - KeyEvent.normalizeMetaState(0)))).getMethod("CancelReason", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
                                        z10 = true;
                                    } catch (Throwable th3) {
                                        Throwable cause3 = th3.getCause();
                                        if (cause3 != null) {
                                            throw cause3;
                                        }
                                        throw th3;
                                    }
                                } catch (Throwable th4) {
                                    Throwable cause4 = th4.getCause();
                                    if (cause4 != null) {
                                        throw cause4;
                                    }
                                    throw th4;
                                }
                                if (!z10) {
                                    c11 = 29;
                                } else {
                                    c11 = 'G';
                                }
                                if (c11 == 29) {
                                    int i16 = getReasonCode + 93;
                                    getEventListener = i16 % 128;
                                    int i17 = i16 % 2;
                                    if (((Class) getCode.CancelReason(34 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), ViewConfiguration.getScrollBarSize() >> 8, (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 29440))).getDeclaredField("isMyIpServiceRunning").getInt(this.CustomFields$67989b9f) != 1) {
                                        return;
                                    }
                                }
                                Object[] objArr3 = new Object[1];
                                CancelReason("\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001", new int[]{50, 29, 0, 0}, true, objArr3);
                                try {
                                    ((Class) getCode.CancelReason(View.combineMeasuredStates(0, 0) + 41, 10024 - View.combineMeasuredStates(0, 0), (char) (12278 - View.MeasureSpec.getMode(0)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr3[0]).intern()});
                                    this.getCode.onGeolocationAvailable(str2);
                                } catch (Throwable th5) {
                                    if (cause != null) {
                                        throw cause;
                                    }
                                    throw th5;
                                }
                            }
                        } finally {
                            cause = th5.getCause();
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
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onGeolocationCancellationFinished(boolean r21, java.lang.String r22) {
        /*
            r20 = this;
            r1 = r20
            r2 = r21
            r3 = r22
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.String r5 = "values"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L_0x0015
            r8 = 1
            goto L_0x0016
        L_0x0015:
            r8 = 0
        L_0x0016:
            r9 = 38
            r10 = 2
            java.lang.String r11 = ""
            r12 = 0
            if (r8 == r6) goto L_0x0034
            int r8 = android.view.KeyEvent.keyCodeFromString(r11)
            int r8 = 127 - r8
            java.lang.Object[] r13 = new java.lang.Object[r6]
            java.lang.String r14 = ""
            CancelReason(r12, r8, r12, r14, r13)
            r8 = r13[r7]
        L_0x002d:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r8 = r8.intern()
            goto L_0x0070
        L_0x0034:
            int r8 = getReasonCode
            int r8 = r8 + 13
            int r13 = r8 % 128
            getEventListener = r13
            int r8 = r8 % r10
            r13 = 67
            if (r8 != 0) goto L_0x0044
            r8 = 38
            goto L_0x0046
        L_0x0044:
            r8 = 67
        L_0x0046:
            java.lang.String r14 = ""
            if (r8 == r13) goto L_0x0060
            int r8 = android.os.Process.myTid()
            int r8 = r8 + -54
            int r8 = r9 % r8
            java.lang.Object[] r13 = new java.lang.Object[r6]
            CancelReason(r12, r8, r12, r14, r13)
            r8 = r13[r7]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r8 = r8.intern()
            goto L_0x0070
        L_0x0060:
            int r8 = android.os.Process.myTid()
            int r8 = r8 >> 22
            int r8 = 127 - r8
            java.lang.Object[] r13 = new java.lang.Object[r6]
            CancelReason(r12, r8, r12, r14, r13)
            r8 = r13[r7]
            goto L_0x002d
        L_0x0070:
            r0.append(r8)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x01b3 }
            r8[r7] = r0     // Catch:{ all -> 0x01b3 }
            int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x01b3 }
            int r0 = r0 >> 24
            int r0 = r0 + 41
            int r13 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x01b3 }
            int r13 = r13 >> 16
            int r13 = 10024 - r13
            r14 = 48
            int r15 = android.text.TextUtils.indexOf(r11, r14)     // Catch:{ all -> 0x01b3 }
            int r15 = r15 + 12279
            char r15 = (char) r15     // Catch:{ all -> 0x01b3 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r15)     // Catch:{ all -> 0x01b3 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01b3 }
            java.lang.Class[] r13 = new java.lang.Class[r6]     // Catch:{ all -> 0x01b3 }
            r13[r7] = r4     // Catch:{ all -> 0x01b3 }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r13)     // Catch:{ all -> 0x01b3 }
            r0.invoke(r12, r8)     // Catch:{ all -> 0x01b3 }
            r8 = 4
            if (r2 == 0) goto L_0x019c
            java.lang.Object r0 = r1.CustomFields$67989b9f
            float r13 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0193 }
            r15 = 0
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            int r13 = 33 - r13
            long r15 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0193 }
            r17 = 0
            int r19 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            int r15 = 1 - r19
            int r9 = android.graphics.ImageFormat.getBitsPerPixel(r7)     // Catch:{ all -> 0x0193 }
            int r9 = 29439 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x0193 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r13, r15, r9)     // Catch:{ all -> 0x0193 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0193 }
            java.lang.String r13 = "setStopUpdatingListener"
            java.lang.reflect.Method r9 = r9.getMethod(r13, r12)     // Catch:{ all -> 0x0193 }
            r9.invoke(r0, r12)     // Catch:{ all -> 0x0193 }
            java.lang.Object r0 = r1.CustomFields$67989b9f
            int r9 = android.text.TextUtils.indexOf(r11, r11, r7)     // Catch:{ all -> 0x018a }
            int r9 = r9 + 33
            int r13 = android.graphics.Color.blue(r7)     // Catch:{ all -> 0x018a }
            int r15 = android.view.KeyEvent.getDeadChar(r7, r7)     // Catch:{ all -> 0x018a }
            int r15 = r15 + 29440
            char r15 = (char) r15     // Catch:{ all -> 0x018a }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r13, r15)     // Catch:{ all -> 0x018a }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x018a }
            java.lang.String r13 = "stopUpdating"
            java.lang.reflect.Method r9 = r9.getMethod(r13, r12)     // Catch:{ all -> 0x018a }
            r9.invoke(r0, r12)     // Catch:{ all -> 0x018a }
            com.geocomply.client.put r0 = new com.geocomply.client.put     // Catch:{ Exception -> 0x0120 }
            com.geocomply.client.Error r9 = com.geocomply.client.Error.REQUEST_CANCELLED_BY_APP     // Catch:{ Exception -> 0x0120 }
            int r13 = android.graphics.Color.alpha(r7)     // Catch:{ Exception -> 0x0120 }
            int r13 = r13 + 127
            java.lang.String r15 = ""
            java.lang.Object[] r14 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x0120 }
            CancelReason(r12, r13, r12, r15, r14)     // Catch:{ Exception -> 0x0120 }
            r13 = r14[r7]     // Catch:{ Exception -> 0x0120 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ Exception -> 0x0120 }
            java.lang.String r13 = r13.intern()     // Catch:{ Exception -> 0x0120 }
            com.geocomply.client.fromCode r14 = r1.fromCode     // Catch:{ Exception -> 0x0120 }
            r0.<init>(r9, r13, r14)     // Catch:{ Exception -> 0x0120 }
            r1.getCode((com.geocomply.client.put) r0)     // Catch:{ Exception -> 0x0120 }
        L_0x0119:
            r20.valueOf()
            goto L_0x019c
        L_0x011e:
            r0 = move-exception
            goto L_0x0186
        L_0x0120:
            r0 = move-exception
            java.lang.String r9 = "\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000"
            int[] r13 = new int[r8]     // Catch:{ all -> 0x011e }
            r14 = 79
            r13[r7] = r14     // Catch:{ all -> 0x011e }
            r14 = 40
            r13[r6] = r14     // Catch:{ all -> 0x011e }
            r14 = 198(0xc6, float:2.77E-43)
            r13[r10] = r14     // Catch:{ all -> 0x011e }
            r14 = 12
            r15 = 3
            r13[r15] = r14     // Catch:{ all -> 0x011e }
            java.lang.Object[] r14 = new java.lang.Object[r6]     // Catch:{ all -> 0x011e }
            CancelReason(r9, r13, r6, r14)     // Catch:{ all -> 0x011e }
            r9 = r14[r7]     // Catch:{ all -> 0x011e }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x011e }
            java.lang.String r9 = r9.intern()     // Catch:{ all -> 0x011e }
            java.lang.Object[] r13 = new java.lang.Object[r7]     // Catch:{ all -> 0x011e }
            java.lang.Object[] r14 = new java.lang.Object[r15]     // Catch:{ all -> 0x017d }
            r14[r10] = r13     // Catch:{ all -> 0x017d }
            r14[r6] = r9     // Catch:{ all -> 0x017d }
            r14[r7] = r0     // Catch:{ all -> 0x017d }
            r9 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r11, r9, r7, r7)     // Catch:{ all -> 0x017d }
            int r0 = r0 + 42
            int r9 = android.view.View.MeasureSpec.getMode(r7)     // Catch:{ all -> 0x017d }
            int r9 = r9 + 10024
            int r11 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x017d }
            byte r11 = (byte) r11     // Catch:{ all -> 0x017d }
            int r11 = r11 + 12279
            char r11 = (char) r11     // Catch:{ all -> 0x017d }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r9, r11)     // Catch:{ all -> 0x017d }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x017d }
            java.lang.Class[] r9 = new java.lang.Class[r15]     // Catch:{ all -> 0x017d }
            java.lang.Class<java.lang.Throwable> r11 = java.lang.Throwable.class
            r9[r7] = r11     // Catch:{ all -> 0x017d }
            r9[r6] = r4     // Catch:{ all -> 0x017d }
            java.lang.Class<java.lang.Object[]> r4 = java.lang.Object[].class
            r9[r10] = r4     // Catch:{ all -> 0x017d }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r9)     // Catch:{ all -> 0x017d }
            r0.invoke(r12, r14)     // Catch:{ all -> 0x017d }
            goto L_0x0119
        L_0x017d:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x011e }
            if (r2 == 0) goto L_0x0185
            throw r2     // Catch:{ all -> 0x011e }
        L_0x0185:
            throw r0     // Catch:{ all -> 0x011e }
        L_0x0186:
            r20.valueOf()
            throw r0
        L_0x018a:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0192
            throw r2
        L_0x0192:
            throw r0
        L_0x0193:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x019b
            throw r2
        L_0x019b:
            throw r0
        L_0x019c:
            com.geocomply.client.GeoComplyClientGeolocationCancellationListener r0 = r1.values
            if (r0 == 0) goto L_0x01a3
            r9 = 38
            goto L_0x01a4
        L_0x01a3:
            r9 = 4
        L_0x01a4:
            if (r9 == r8) goto L_0x01b2
            r0.onGeolocationCancellationFinished(r2, r3)
            int r0 = getEventListener
            int r0 = r0 + 13
            int r2 = r0 % 128
            getReasonCode = r2
            int r0 = r0 % r10
        L_0x01b2:
            return
        L_0x01b3:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01bb
            throw r2
        L_0x01bb:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.remove.onGeolocationCancellationFinished(boolean, java.lang.String):void");
    }

    public final void onGeolocationFailed(Error error, String str) {
        Throwable cause;
        boolean z10;
        Throwable cause2;
        boolean z11;
        Error error2 = error;
        String str2 = str;
        Class<Error> cls = Error.class;
        Class<String> cls2 = String.class;
        StringBuilder sb2 = new StringBuilder();
        Object[] objArr = new Object[1];
        CancelReason((String) null, 127 - View.combineMeasuredStates(0, 0), (int[]) null, "", objArr);
        sb2.append(((String) objArr[0]).intern());
        sb2.append(error.getCode());
        try {
            ((Class) getCode.CancelReason((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 42, (ViewConfiguration.getLongPressTimeout() >> 16) + 10024, (char) (View.combineMeasuredStates(0, 0) + 12278))).getMethod("values", new Class[]{cls2}).invoke((Object) null, new Object[]{sb2.toString()});
            try {
                ((Class) getCode.CancelReason(41 - Color.green(0), 10024 - TextUtils.indexOf("", "", 0, 0), (char) (12278 - View.getDefaultSize(0, 0)))).getMethod("getCode", new Class[]{cls2}).invoke((Object) null, new Object[]{error.getMessage()});
                try {
                    ((Class) getCode.CancelReason(MotionEvent.axisFromString("") + 34, Gravity.getAbsoluteGravity(0, 0), (char) (TextUtils.lastIndexOf("", '0', 0) + 29441))).getMethod("setStopUpdatingListener", (Class[]) null).invoke(this.CustomFields$67989b9f, (Object[]) null);
                    if (((Class) getCode.CancelReason('O' - AndroidCharacter.getMirror('0'), TextUtils.getOffsetBefore("", 0) + 889, (char) TextUtils.indexOf("", "", 0, 0))).isInstance(this.CustomFields$67989b9f)) {
                        int i10 = getEventListener + 61;
                        getReasonCode = i10 % 128;
                        int i11 = i10 % 2;
                        try {
                            if (((Boolean) ((Class) getCode.CancelReason(MotionEvent.axisFromString("") + 34, ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) (29440 - View.MeasureSpec.getMode(0)))).getMethod("startUpdating", (Class[]) null).invoke(this.CustomFields$67989b9f, (Object[]) null)).booleanValue()) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            if (!z11) {
                                int i12 = getReasonCode + 35;
                                getEventListener = i12 % 128;
                                int i13 = i12 % 2;
                                Object obj = this.CustomFields$67989b9f;
                                try {
                                    Object[] objArr2 = new Object[2];
                                    objArr2[1] = str2;
                                    objArr2[0] = error2;
                                    ((Class) getCode.CancelReason(32 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 890 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), (char) (-1 - ImageFormat.getBitsPerPixel(0)))).getDeclaredMethod("values", new Class[]{cls, cls2}).invoke(obj, objArr2);
                                } catch (Throwable th2) {
                                    if (cause2 != null) {
                                        throw cause2;
                                    }
                                    throw th2;
                                }
                            }
                        } finally {
                            cause2 = th2.getCause();
                            if (cause2 != null) {
                                throw cause2;
                            }
                        }
                    }
                    try {
                        ((Class) getCode.CancelReason(33 - (ViewConfiguration.getKeyRepeatDelay() >> 16), ExpandableListView.getPackedPositionGroup(0), (char) (KeyEvent.keyCodeFromString("") + 29440))).getMethod("stopUpdating", (Class[]) null).invoke(this.CustomFields$67989b9f, (Object[]) null);
                        try {
                            ((Class) getCode.CancelReason((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 32, View.combineMeasuredStates(0, 0), (char) (29440 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))))).getMethod("getRequestUUID", (Class[]) null).invoke(this.CustomFields$67989b9f, (Object[]) null);
                            try {
                                boolean booleanValue = ((Boolean) ((Class) getCode.CancelReason(32 - TextUtils.indexOf("", '0', 0, 0), ViewConfiguration.getDoubleTapTimeout() >> 16, (char) (ExpandableListView.getPackedPositionChild(0) + 29441))).getDeclaredMethod("BuildConfig", new Class[]{cls}).invoke(this.CustomFields$67989b9f, new Object[]{error2})).booleanValue();
                                try {
                                    getCode(new put(error2, this.ClientDeviceConfigListenerNotFoundException, this.fromCode));
                                } catch (Exception e10) {
                                    ((Class) getCode.CancelReason(ExpandableListView.getPackedPositionChild(0) + 42, (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 10025, (char) (-16764938 - Color.rgb(0, 0, 0)))).getMethod("getCode", new Class[]{cls2}).invoke((Object) null, new Object[]{e10.toString()});
                                } catch (Throwable th3) {
                                    Throwable cause3 = th3.getCause();
                                    if (cause3 != null) {
                                        throw cause3;
                                    }
                                    throw th3;
                                }
                                valueOf();
                                GeoComplyClientListener geoComplyClientListener = this.getCode;
                                if (geoComplyClientListener != null) {
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                if (!z10) {
                                    geoComplyClientListener.onGeolocationFailed(error2, str2);
                                }
                                Object obj2 = this.CustomFields$67989b9f;
                                try {
                                    ((Class) getCode.CancelReason(Color.green(0) + 33, ViewConfiguration.getFadingEdgeLength() >> 16, (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 29440))).getDeclaredMethod("getCode", new Class[]{Boolean.TYPE}).invoke(obj2, new Object[]{Boolean.valueOf(booleanValue)});
                                } catch (Throwable th4) {
                                    if (cause != null) {
                                        throw cause;
                                    }
                                    throw th4;
                                }
                            } finally {
                                cause = th4.getCause();
                                if (cause != null) {
                                    throw cause;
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
    }

    public final GeoComplyClientListener values() {
        int i10 = getEventListener;
        int i11 = i10 + 17;
        getReasonCode = i11 % 128;
        if ((i11 % 2 != 0 ? '5' : 'A') != '5') {
            GeoComplyClientListener geoComplyClientListener = this.getCode;
            int i12 = i10 + 97;
            getReasonCode = i12 % 128;
            if (!(i12 % 2 != 0)) {
                return geoComplyClientListener;
            }
            int i13 = 76 / 0;
            return geoComplyClientListener;
        }
        throw null;
    }

    public final fromCode BuildConfig() {
        int i10 = getReasonCode;
        int i11 = i10 + 61;
        getEventListener = i11 % 128;
        int i12 = i11 % 2;
        fromCode fromcode = this.fromCode;
        int i13 = i10 + 65;
        getEventListener = i13 % 128;
        int i14 = i13 % 2;
        return fromcode;
    }

    @SuppressLint({"LongLogTag"})
    public final synchronized String CancelReason(String str, String str2, String str3, String str4, int i10, int i11, boolean z10) {
        String str5;
        String str6;
        Class<String> cls = String.class;
        synchronized (this) {
            if (this.getCustomFields != 1) {
                int i12 = getEventListener + 81;
                getReasonCode = i12 % 128;
                int i13 = i12 % 2;
                String str7 = this.CancelReason;
                if (str7 != null) {
                    this.BuildConfig.remove(str7);
                }
            }
            this.getCustomFields = -1;
            this.CancelReason = UUID.randomUUID().toString();
            this.valueOf = str3;
            this.getMessage = null;
            this.put = str4;
            if (TextUtils.isEmpty(str4)) {
                Object[] objArr = new Object[1];
                CancelReason("\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000", new int[]{368, 33, 118, 0}, false, objArr);
                this.put = ((String) objArr[0]).intern();
                int i14 = getEventListener + 3;
                getReasonCode = i14 % 128;
                int i15 = i14 % 2;
            }
            this.BuildConfig.add(this.CancelReason);
            ViewConfiguration.getJumpTapTimeout();
            AndroidCharacter.getMirror('0');
            String str8 = this.CancelReason;
            try {
                Object[] objArr2 = new Object[4];
                objArr2[3] = Boolean.valueOf(z10);
                objArr2[2] = str8;
                objArr2[1] = Integer.valueOf(i10);
                objArr2[0] = Boolean.TRUE;
                Class cls2 = Boolean.TYPE;
                ((Class) getCode.CancelReason((ViewConfiguration.getWindowTouchSlop() >> 8) + 41, (ViewConfiguration.getLongPressTimeout() >> 16) + 10024, (char) (12277 - TextUtils.lastIndexOf("", '0', 0)))).getMethod("CancelReason", new Class[]{cls2, Integer.TYPE, cls, cls2}).invoke((Object) null, objArr2);
                StringBuilder sb2 = new StringBuilder();
                Object[] objArr3 = new Object[1];
                CancelReason((String) null, 127 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (int[]) null, "¯", objArr3);
                sb2.append(((String) objArr3[0]).intern());
                sb2.append(this.CancelReason);
                ((Class) getCode.CancelReason(41 - TextUtils.getOffsetAfter("", 0), Color.green(0) + 10024, (char) (12278 - Gravity.getAbsoluteGravity(0, 0)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
                Object[] objArr4 = new Object[1];
                CancelReason((String) null, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 127, (int[]) null, "±³±¯¯¯§§²²±±°¬¬°", objArr4);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((String) objArr4[0]).intern(), values.getCode);
                Object[] objArr5 = new Object[1];
                CancelReason((String) null, 128 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (int[]) null, "", objArr5);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone(((String) objArr5[0]).intern()));
                String[] strArr = new String[13];
                strArr[0] = this.CancelReason;
                if (!(str != null)) {
                    int i16 = getReasonCode + 107;
                    getEventListener = i16 % 128;
                    if ((i16 % 2 == 0 ? 19 : ',') != 19) {
                        Object[] objArr6 = new Object[1];
                        CancelReason((String) null, new int[]{401, 4, 67, 4}, true, objArr6);
                        str5 = ((String) objArr6[0]).intern();
                    } else {
                        Object[] objArr7 = new Object[1];
                        CancelReason((String) null, new int[]{401, 4, 67, 4}, true, objArr7);
                        str5 = ((String) objArr7[0]).intern();
                    }
                } else {
                    int i17 = getEventListener + 89;
                    getReasonCode = i17 % 128;
                    int i18 = i17 % 2;
                    str5 = str;
                }
                strArr[1] = str5;
                strArr[2] = str2;
                Object[] objArr8 = new Object[1];
                CancelReason((String) null, (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 126, (int[]) null, "¶µ´", objArr8);
                strArr[3] = ((String) objArr8[0]).intern();
                strArr[4] = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
                strArr[5] = this.valueOf;
                String str9 = this.getMessage;
                if (str9 == null) {
                    int i19 = getReasonCode + 9;
                    getEventListener = i19 % 128;
                    if (i19 % 2 == 0) {
                        Object[] objArr9 = new Object[1];
                        CancelReason((String) null, 79 << ((Process.getThreadPriority(0) >>> 42) * 77), (int[]) null, "", objArr9);
                        str9 = ((String) objArr9[0]).intern();
                    } else {
                        Object[] objArr10 = new Object[1];
                        CancelReason((String) null, ((Process.getThreadPriority(0) + 20) >> 6) + 127, (int[]) null, "", objArr10);
                        str9 = ((String) objArr10[0]).intern();
                    }
                }
                strArr[6] = str9;
                Object[] objArr11 = new Object[1];
                CancelReason("\u0001\u0000", new int[]{315, 2, 0, 1}, true, objArr11);
                strArr[7] = ((String) objArr11[0]).intern();
                Object[] objArr12 = new Object[1];
                CancelReason("\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", new int[]{317, 13, 81, 12}, false, objArr12);
                strArr[8] = ((String) objArr12[0]).intern();
                Object[] objArr13 = new Object[1];
                CancelReason("\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000", new int[]{330, 9, 71, 0}, false, objArr13);
                strArr[9] = ((String) objArr13[0]).intern();
                strArr[10] = String.valueOf(i11);
                Object[] objArr14 = new Object[1];
                CancelReason("\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000", new int[]{339, 14, 0, 0}, true, objArr14);
                strArr[11] = ((String) objArr14[0]).intern();
                Object[] objArr15 = new Object[1];
                CancelReason("\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001", new int[]{353, 15, 107, 0}, true, objArr15);
                strArr[12] = ((String) objArr15[0]).intern();
                toString code = toString.getCode();
                AnonymousClass2 r32 = new GeoComplyClient<String>(strArr) {
                    private static int BuildConfig = 1;
                    private static int CancelReason = 0;
                    private static long valueOf = -20476667945125775L;

                    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x00ea */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final com.geocomply.internal.GeoComplyClient.valueOf valueOf() {
                        /*
                            r24 = this;
                            r1 = r24
                            java.lang.String r2 = "砖쇳ௐ喧龂?⍫浌뜰㬒蓨컄ࢮ劲鲌⁹"
                            java.lang.String r3 = "valueOf"
                            java.lang.Class<java.lang.String> r4 = java.lang.String.class
                            java.lang.String r5 = "CancelReason"
                            int r0 = CancelReason
                            int r0 = r0 + 81
                            int r6 = r0 % 128
                            BuildConfig = r6
                            r6 = 2
                            int r0 = r0 % r6
                            float r0 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0319 }
                            r7 = 0
                            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                            int r0 = 49 - r0
                            int r7 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0319 }
                            int r7 = r7 >> 8
                            int r7 = 11089 - r7
                            long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0319 }
                            r10 = 0
                            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                            int r12 = r12 + -1
                            char r8 = (char) r12     // Catch:{ all -> 0x0319 }
                            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r8)     // Catch:{ all -> 0x0319 }
                            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0319 }
                            r7 = 0
                            java.lang.reflect.Method r0 = r0.getMethod(r5, r7)     // Catch:{ all -> 0x0319 }
                            java.lang.Object r0 = r0.invoke(r7, r7)     // Catch:{ all -> 0x0319 }
                            r8 = 1
                            r9 = 0
                            if (r0 == 0) goto L_0x0302
                            r12 = 47591(0xb9e7, float:6.6689E-41)
                            int r0 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x00e1 }
                            int r0 = r0 >> 16
                            int r0 = r0 + 49
                            int r13 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x00e1 }
                            int r13 = r13 >> 24
                            int r13 = r13 + 11089
                            int r14 = android.view.View.MeasureSpec.getMode(r9)     // Catch:{ all -> 0x00e1 }
                            char r14 = (char) r14     // Catch:{ all -> 0x00e1 }
                            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r14)     // Catch:{ all -> 0x00e1 }
                            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00e1 }
                            java.lang.reflect.Method r0 = r0.getMethod(r5, r7)     // Catch:{ all -> 0x00e1 }
                            java.lang.Object r0 = r0.invoke(r7, r7)     // Catch:{ all -> 0x00e1 }
                            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00ea }
                            r13.<init>()     // Catch:{ Exception -> 0x00ea }
                            int r14 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ Exception -> 0x00ea }
                            int r14 = r14 >> 16
                            int r14 = r12 - r14
                            java.lang.Object[] r15 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x00ea }
                            valueOf(r2, r14, r15)     // Catch:{ Exception -> 0x00ea }
                            r14 = r15[r9]     // Catch:{ Exception -> 0x00ea }
                            java.lang.String r14 = (java.lang.String) r14     // Catch:{ Exception -> 0x00ea }
                            java.lang.String r14 = r14.intern()     // Catch:{ Exception -> 0x00ea }
                            r13.append(r14)     // Catch:{ Exception -> 0x00ea }
                            com.geocomply.client.remove r14 = com.geocomply.client.remove.this     // Catch:{ Exception -> 0x00ea }
                            java.lang.String r14 = r14.CancelReason     // Catch:{ Exception -> 0x00ea }
                            r13.append(r14)     // Catch:{ Exception -> 0x00ea }
                            java.lang.String r13 = r13.toString()     // Catch:{ Exception -> 0x00ea }
                            Params[] r14 = r1.CustomFields     // Catch:{ Exception -> 0x00ea }
                            java.lang.String[] r14 = (java.lang.String[]) r14     // Catch:{ Exception -> 0x00ea }
                            r15 = 3
                            java.lang.Object[] r12 = new java.lang.Object[r15]     // Catch:{ all -> 0x00d8 }
                            r12[r6] = r14     // Catch:{ all -> 0x00d8 }
                            r12[r8] = r13     // Catch:{ all -> 0x00d8 }
                            r12[r9] = r0     // Catch:{ all -> 0x00d8 }
                            int r0 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x00d8 }
                            int r0 = r0 + 54
                            int r13 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x00d8 }
                            int r13 = r13 >> 16
                            int r13 = 9819 - r13
                            long r16 = android.widget.ExpandableListView.getPackedPositionForChild(r9, r9)     // Catch:{ all -> 0x00d8 }
                            int r14 = (r16 > r10 ? 1 : (r16 == r10 ? 0 : -1))
                            int r14 = 5589 - r14
                            char r14 = (char) r14     // Catch:{ all -> 0x00d8 }
                            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r14)     // Catch:{ all -> 0x00d8 }
                            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00d8 }
                            java.lang.Class[] r13 = new java.lang.Class[r15]     // Catch:{ all -> 0x00d8 }
                            java.lang.Class<android.content.Context> r14 = android.content.Context.class
                            r13[r9] = r14     // Catch:{ all -> 0x00d8 }
                            r13[r8] = r4     // Catch:{ all -> 0x00d8 }
                            java.lang.Class<java.lang.String[]> r14 = java.lang.String[].class
                            r13[r6] = r14     // Catch:{ all -> 0x00d8 }
                            java.lang.reflect.Method r0 = r0.getMethod(r3, r13)     // Catch:{ all -> 0x00d8 }
                            r0.invoke(r7, r12)     // Catch:{ all -> 0x00d8 }
                            int r0 = BuildConfig
                            int r0 = r0 + 61
                            int r12 = r0 % 128
                            CancelReason = r12
                            int r0 = r0 % r6
                            goto L_0x00ea
                        L_0x00d8:
                            r0 = move-exception
                            java.lang.Throwable r12 = r0.getCause()     // Catch:{ Exception -> 0x00ea }
                            if (r12 == 0) goto L_0x00e0
                            throw r12     // Catch:{ Exception -> 0x00ea }
                        L_0x00e0:
                            throw r0     // Catch:{ Exception -> 0x00ea }
                        L_0x00e1:
                            r0 = move-exception
                            java.lang.Throwable r12 = r0.getCause()     // Catch:{ Exception -> 0x00ea }
                            if (r12 == 0) goto L_0x00e9
                            throw r12     // Catch:{ Exception -> 0x00ea }
                        L_0x00e9:
                            throw r0     // Catch:{ Exception -> 0x00ea }
                        L_0x00ea:
                            int r0 = android.graphics.Color.argb(r9, r9, r9, r9)     // Catch:{ all -> 0x02ed }
                            int r0 = 49 - r0
                            int r12 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x02ed }
                            int r12 = r12 >> 8
                            int r12 = r12 + 11089
                            int r13 = android.view.View.resolveSize(r9, r9)     // Catch:{ all -> 0x02ed }
                            char r13 = (char) r13     // Catch:{ all -> 0x02ed }
                            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r12, r13)     // Catch:{ all -> 0x02ed }
                            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02ed }
                            java.lang.reflect.Method r0 = r0.getMethod(r5, r7)     // Catch:{ all -> 0x02ed }
                            java.lang.Object r0 = r0.invoke(r7, r7)     // Catch:{ all -> 0x02ed }
                            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x02ed }
                            java.io.File r0 = r0.getFilesDir()     // Catch:{ Exception -> 0x02f6 }
                            java.io.File[] r0 = r0.listFiles()     // Catch:{ Exception -> 0x02f6 }
                            java.util.TreeSet r12 = new java.util.TreeSet     // Catch:{ Exception -> 0x02f6 }
                            r12.<init>()     // Catch:{ Exception -> 0x02f6 }
                            int r13 = r0.length     // Catch:{ Exception -> 0x02f6 }
                            r14 = 0
                        L_0x011c:
                            java.lang.String r15 = "砖륑杖㯝紊빅ﾟヾ爠데㗡眒"
                            r6 = 48
                            java.lang.String r7 = ""
                            if (r14 >= r13) goto L_0x01bd
                            r18 = r0[r14]     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r10 = r18.getName()     // Catch:{ Exception -> 0x02f6 }
                            r11 = 49478(0xc146, float:6.9333E-41)
                            int r6 = android.text.TextUtils.indexOf(r7, r6, r9, r9)     // Catch:{ Exception -> 0x02f6 }
                            int r6 = r6 + r11
                            java.lang.Object[] r11 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x02f6 }
                            valueOf(r15, r6, r11)     // Catch:{ Exception -> 0x02f6 }
                            r6 = r11[r9]     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x02f6 }
                            boolean r6 = r10.contains(r6)     // Catch:{ Exception -> 0x02f6 }
                            if (r6 == 0) goto L_0x0147
                            r6 = 1
                            goto L_0x0148
                        L_0x0147:
                            r6 = 0
                        L_0x0148:
                            if (r6 == r8) goto L_0x014b
                            goto L_0x01b4
                        L_0x014b:
                            com.geocomply.client.remove r6 = com.geocomply.client.remove.this     // Catch:{ Exception -> 0x02f6 }
                            java.util.List<java.lang.String> r6 = r6.BuildConfig     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r11 = "砮"
                            r15 = 63928(0xf9b8, float:8.9582E-41)
                            long r21 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x02f6 }
                            r18 = 0
                            int r23 = (r21 > r18 ? 1 : (r21 == r18 ? 0 : -1))
                            int r15 = r23 + r15
                            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x02f6 }
                            valueOf(r11, r15, r9)     // Catch:{ Exception -> 0x02f6 }
                            r11 = 0
                            r9 = r9[r11]     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r9 = r9.intern()     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String[] r9 = r10.split(r9)     // Catch:{ Exception -> 0x02f6 }
                            r9 = r9[r8]     // Catch:{ Exception -> 0x02f6 }
                            boolean r6 = r6.contains(r9)     // Catch:{ Exception -> 0x02f6 }
                            if (r6 != 0) goto L_0x01b4
                            java.lang.Object[] r6 = new java.lang.Object[r8]     // Catch:{ all -> 0x01ab }
                            r9 = 0
                            r6[r9] = r10     // Catch:{ all -> 0x01ab }
                            long r9 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x01ab }
                            r19 = 0
                            int r11 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
                            int r11 = r11 + 74
                            int r9 = android.view.KeyEvent.keyCodeFromString(r7)     // Catch:{ all -> 0x01ab }
                            int r9 = 9640 - r9
                            r10 = 0
                            int r7 = android.text.TextUtils.getOffsetBefore(r7, r10)     // Catch:{ all -> 0x01ab }
                            int r7 = r7 + 23714
                            char r7 = (char) r7     // Catch:{ all -> 0x01ab }
                            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r11, r9, r7)     // Catch:{ all -> 0x01ab }
                            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x01ab }
                            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x01ab }
                            r9[r10] = r4     // Catch:{ all -> 0x01ab }
                            java.lang.reflect.Constructor r7 = r7.getDeclaredConstructor(r9)     // Catch:{ all -> 0x01ab }
                            java.lang.Object r6 = r7.newInstance(r6)     // Catch:{ all -> 0x01ab }
                            r12.add(r6)     // Catch:{ Exception -> 0x02f6 }
                            goto L_0x01b4
                        L_0x01ab:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x02f6 }
                            if (r2 == 0) goto L_0x01b3
                            throw r2     // Catch:{ Exception -> 0x02f6 }
                        L_0x01b3:
                            throw r0     // Catch:{ Exception -> 0x02f6 }
                        L_0x01b4:
                            int r14 = r14 + 1
                            r6 = 2
                            r7 = 0
                            r9 = 0
                            r10 = 0
                            goto L_0x011c
                        L_0x01bd:
                            int r0 = r12.size()     // Catch:{ Exception -> 0x02f6 }
                            r9 = 10
                            if (r0 <= r9) goto L_0x0302
                            java.lang.Object r0 = r12.first()     // Catch:{ Exception -> 0x02f6 }
                            java.io.File r0 = (java.io.File) r0     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r9 = r0.getName()     // Catch:{ Exception -> 0x02f6 }
                            r10 = 0
                            int r11 = android.text.TextUtils.indexOf(r7, r6, r10)     // Catch:{ all -> 0x02e4 }
                            int r11 = r11 + 50
                            long r13 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x02e4 }
                            r19 = 0
                            int r10 = (r13 > r19 ? 1 : (r13 == r19 ? 0 : -1))
                            int r10 = r10 + 11088
                            int r13 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x02e4 }
                            int r13 = r13 >> 8
                            char r13 = (char) r13     // Catch:{ all -> 0x02e4 }
                            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r11, r10, r13)     // Catch:{ all -> 0x02e4 }
                            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x02e4 }
                            r11 = 0
                            java.lang.reflect.Method r10 = r10.getMethod(r5, r11)     // Catch:{ all -> 0x02e4 }
                            java.lang.Object r10 = r10.invoke(r11, r11)     // Catch:{ all -> 0x02e4 }
                            r11 = 2
                            java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x02db }
                            r13[r8] = r9     // Catch:{ all -> 0x02db }
                            r11 = 0
                            r13[r11] = r10     // Catch:{ all -> 0x02db }
                            int r10 = android.os.Process.getThreadPriority(r11)     // Catch:{ all -> 0x02db }
                            int r10 = r10 + 20
                            int r10 = r10 >> 6
                            int r10 = 54 - r10
                            int r14 = android.os.Process.getThreadPriority(r11)     // Catch:{ all -> 0x02db }
                            int r14 = r14 + 20
                            int r14 = r14 >> 6
                            int r14 = 9819 - r14
                            int r6 = android.text.TextUtils.getOffsetAfter(r7, r11)     // Catch:{ all -> 0x02db }
                            int r6 = 5590 - r6
                            char r6 = (char) r6     // Catch:{ all -> 0x02db }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r10, r14, r6)     // Catch:{ all -> 0x02db }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x02db }
                            r10 = 2
                            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x02db }
                            java.lang.Class<android.content.Context> r10 = android.content.Context.class
                            r14 = 0
                            r11[r14] = r10     // Catch:{ all -> 0x02db }
                            r11[r8] = r4     // Catch:{ all -> 0x02db }
                            java.lang.reflect.Method r6 = r6.getMethod(r3, r11)     // Catch:{ all -> 0x02db }
                            r10 = 0
                            r6.invoke(r10, r13)     // Catch:{ all -> 0x02db }
                            r6 = 0
                            int r10 = android.text.TextUtils.getOffsetBefore(r7, r6)     // Catch:{ all -> 0x02d2 }
                            int r10 = 49 - r10
                            int r11 = android.view.View.getDefaultSize(r6, r6)     // Catch:{ all -> 0x02d2 }
                            int r6 = 11089 - r11
                            int r11 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x02d2 }
                            int r11 = r11 >> 8
                            char r11 = (char) r11     // Catch:{ all -> 0x02d2 }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r10, r6, r11)     // Catch:{ all -> 0x02d2 }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x02d2 }
                            r10 = 0
                            java.lang.reflect.Method r6 = r6.getMethod(r5, r10)     // Catch:{ all -> 0x02d2 }
                            java.lang.Object r6 = r6.invoke(r10, r10)     // Catch:{ all -> 0x02d2 }
                            r10 = 49477(0xc145, float:6.9332E-41)
                            r11 = 0
                            int r13 = android.text.TextUtils.getOffsetAfter(r7, r11)     // Catch:{ Exception -> 0x02f6 }
                            int r13 = r13 + r10
                            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x02f6 }
                            valueOf(r15, r13, r10)     // Catch:{ Exception -> 0x02f6 }
                            r10 = r10[r11]     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r10 = (java.lang.String) r10     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r10 = r10.intern()     // Catch:{ Exception -> 0x02f6 }
                            int r13 = android.text.TextUtils.indexOf(r7, r7, r11)     // Catch:{ Exception -> 0x02f6 }
                            r14 = 47591(0xb9e7, float:6.6689E-41)
                            int r13 = r13 + r14
                            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x02f6 }
                            valueOf(r2, r13, r14)     // Catch:{ Exception -> 0x02f6 }
                            r13 = r14[r11]     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r13 = (java.lang.String) r13     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r11 = r13.intern()     // Catch:{ Exception -> 0x02f6 }
                            java.lang.String r9 = r9.replace(r10, r11)     // Catch:{ Exception -> 0x02f6 }
                            r10 = 2
                            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x02c9 }
                            r11[r8] = r9     // Catch:{ all -> 0x02c9 }
                            r9 = 0
                            r11[r9] = r6     // Catch:{ all -> 0x02c9 }
                            int r6 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x02c9 }
                            int r6 = r6 >> 16
                            int r6 = r6 + 54
                            int r10 = android.text.TextUtils.getOffsetBefore(r7, r9)     // Catch:{ all -> 0x02c9 }
                            int r10 = r10 + 9819
                            int r9 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x02c9 }
                            int r9 = r9 >> 16
                            int r9 = r9 + 5590
                            char r9 = (char) r9     // Catch:{ all -> 0x02c9 }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r10, r9)     // Catch:{ all -> 0x02c9 }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x02c9 }
                            r9 = 2
                            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x02c9 }
                            java.lang.Class<android.content.Context> r9 = android.content.Context.class
                            r13 = 0
                            r10[r13] = r9     // Catch:{ all -> 0x02c9 }
                            r10[r8] = r4     // Catch:{ all -> 0x02c9 }
                            java.lang.reflect.Method r6 = r6.getMethod(r3, r10)     // Catch:{ all -> 0x02c9 }
                            r9 = 0
                            r6.invoke(r9, r11)     // Catch:{ all -> 0x02c9 }
                            r12.remove(r0)     // Catch:{ Exception -> 0x02f6 }
                            r0 = 48
                            android.text.TextUtils.indexOf(r7, r0)     // Catch:{ Exception -> 0x02f6 }
                            android.view.ViewConfiguration.getTouchSlop()     // Catch:{ Exception -> 0x02f6 }
                            r6 = 48
                            goto L_0x01bd
                        L_0x02c9:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x02f6 }
                            if (r2 == 0) goto L_0x02d1
                            throw r2     // Catch:{ Exception -> 0x02f6 }
                        L_0x02d1:
                            throw r0     // Catch:{ Exception -> 0x02f6 }
                        L_0x02d2:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x02f6 }
                            if (r2 == 0) goto L_0x02da
                            throw r2     // Catch:{ Exception -> 0x02f6 }
                        L_0x02da:
                            throw r0     // Catch:{ Exception -> 0x02f6 }
                        L_0x02db:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x02f6 }
                            if (r2 == 0) goto L_0x02e3
                            throw r2     // Catch:{ Exception -> 0x02f6 }
                        L_0x02e3:
                            throw r0     // Catch:{ Exception -> 0x02f6 }
                        L_0x02e4:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x02f6 }
                            if (r2 == 0) goto L_0x02ec
                            throw r2     // Catch:{ Exception -> 0x02f6 }
                        L_0x02ec:
                            throw r0     // Catch:{ Exception -> 0x02f6 }
                        L_0x02ed:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x02f6 }
                            if (r2 == 0) goto L_0x02f5
                            throw r2     // Catch:{ Exception -> 0x02f6 }
                        L_0x02f5:
                            throw r0     // Catch:{ Exception -> 0x02f6 }
                        L_0x02f6:
                            r0 = move-exception
                            r2 = 0
                            android.graphics.Color.rgb(r2, r2, r2)
                            android.view.ViewConfiguration.getMinimumFlingVelocity()
                            r0.getMessage()
                            goto L_0x0303
                        L_0x0302:
                            r2 = 0
                        L_0x0303:
                            int r0 = BuildConfig
                            int r0 = r0 + 63
                            int r3 = r0 % 128
                            CancelReason = r3
                            r3 = 2
                            int r0 = r0 % r3
                            if (r0 == 0) goto L_0x0310
                            goto L_0x0311
                        L_0x0310:
                            r8 = 0
                        L_0x0311:
                            r2 = 0
                            if (r8 != 0) goto L_0x0315
                            return r2
                        L_0x0315:
                            throw r2     // Catch:{ all -> 0x0316 }
                        L_0x0316:
                            r0 = move-exception
                            r2 = r0
                            throw r2
                        L_0x0319:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()
                            if (r2 == 0) goto L_0x0321
                            throw r2
                        L_0x0321:
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.remove.AnonymousClass2.valueOf():com.geocomply.internal.GeoComplyClient$valueOf");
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
                            long r5 = valueOf     // Catch:{ all -> 0x0037 }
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
                        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.remove.AnonymousClass2.valueOf(java.lang.String, int, java.lang.Object[]):void");
                    }
                };
                StringBuilder sb3 = new StringBuilder();
                Object[] objArr16 = new Object[1];
                CancelReason((String) null, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 126, (int[]) null, "«¬", objArr16);
                sb3.append(((String) objArr16[0]).intern());
                sb3.append(toString());
                code.CancelReason(r32.BuildConfig(sb3.toString()));
                str6 = this.CancelReason;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        return str6;
    }

    public final String getCode() {
        int i10 = getReasonCode;
        int i11 = i10 + 69;
        getEventListener = i11 % 128;
        int i12 = i11 % 2;
        String str = this.CancelReason;
        int i13 = i10 + 11;
        getEventListener = i13 % 128;
        if (i13 % 2 != 0) {
            return str;
        }
        int i14 = 50 / 0;
        return str;
    }

    public final void valueOf(GeoComplyClientGeolocationCancellationListener geoComplyClientGeolocationCancellationListener) {
        int i10 = getEventListener + 115;
        int i11 = i10 % 128;
        getReasonCode = i11;
        boolean z10 = i10 % 2 != 0;
        this.values = geoComplyClientGeolocationCancellationListener;
        if (!z10) {
            int i12 = i11 + 111;
            getEventListener = i12 % 128;
            int i13 = i12 % 2;
            return;
        }
        throw null;
    }

    public final void values(fromCode fromcode) {
        int i10 = getEventListener + 49;
        int i11 = i10 % 128;
        getReasonCode = i11;
        char c10 = i10 % 2 != 0 ? '$' : '.';
        this.fromCode = fromcode;
        if (c10 == '.') {
            int i12 = i11 + 67;
            getEventListener = i12 % 128;
            if ((i12 % 2 == 0 ? '9' : '=') != '=') {
                throw null;
            }
            return;
        }
        throw null;
    }

    @SuppressLint({"LongLogTag"})
    private void getCode(put put2) {
        int i10 = getEventListener + 27;
        getReasonCode = i10 % 128;
        int i11 = i10 % 2;
        try {
            valueOf(put2, ((Context) ((Class) getCode.CancelReason(View.resolveSizeAndState(0, 0, 0) + 49, 11089 - View.resolveSize(0, 0), (char) (Process.myTid() >> 22))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)).getFilesDir().listFiles(), this.CancelReason);
            int i12 = getEventListener + 89;
            getReasonCode = i12 % 128;
            int i13 = i12 % 2;
        } catch (Exception e10) {
            ViewConfiguration.getJumpTapTimeout();
            e10.getMessage();
            e10.printStackTrace();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final void valueOf() {
        int i10 = getEventListener + 17;
        getReasonCode = i10 % 128;
        if (i10 % 2 == 0) {
            this.ClientDeviceConfigListenerNotFoundException = null;
            this.fromCode = null;
            return;
        }
        this.ClientDeviceConfigListenerNotFoundException = null;
        this.fromCode = null;
        throw null;
    }

    @SuppressLint({"LongLogTag"})
    public final synchronized void values(String str) {
        Class<String> cls = String.class;
        synchronized (this) {
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr = new Object[1];
            CancelReason((String) null, 175 - AndroidCharacter.getMirror('0'), (int[]) null, "§®­¢", objArr);
            sb2.append(((String) objArr[0]).intern());
            sb2.append(str);
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = sb2.toString();
                objArr2[0] = Boolean.FALSE;
                ((Class) getCode.CancelReason(40 - TextUtils.indexOf("", '0'), ExpandableListView.getPackedPositionType(0) + 10024, (char) (12278 - Color.blue(0)))).getMethod("CancelReason", new Class[]{Boolean.TYPE, cls}).invoke((Object) null, objArr2);
                Object invoke = ((Class) getCode.CancelReason((Process.myPid() >> 22) + 49, 11089 - View.getDefaultSize(0, 0), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                StringBuilder sb3 = new StringBuilder();
                Object[] objArr3 = new Object[1];
                CancelReason((String) null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, (int[]) null, " ", objArr3);
                sb3.append(((String) objArr3[0]).intern());
                sb3.append(this.CancelReason);
                Object[] objArr4 = new Object[2];
                objArr4[1] = sb3.toString();
                objArr4[0] = invoke;
                if (((Boolean) ((Class) getCode.CancelReason(Color.blue(0) + 54, 9819 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (5590 - View.combineMeasuredStates(0, 0)))).getMethod("CancelReason", new Class[]{Context.class, cls}).invoke((Object) null, objArr4)).booleanValue()) {
                    int i10 = getEventListener + 33;
                    getReasonCode = i10 % 128;
                    if (i10 % 2 == 0) {
                        final String str2 = this.getMessage;
                        if (str2 == null) {
                            Object[] objArr5 = new Object[1];
                            CancelReason((String) null, View.resolveSize(0, 0) + 127, (int[]) null, "", objArr5);
                            str2 = ((String) objArr5[0]).intern();
                            int i11 = getReasonCode + 25;
                            getEventListener = i11 % 128;
                            int i12 = i11 % 2;
                        }
                        this.getMessage = str;
                        if (((Class) getCode.CancelReason(48 - TextUtils.indexOf("", '0', 0, 0), 11090 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (char) (ViewConfiguration.getTouchSlop() >> 8))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null) != null) {
                            toString code = toString.getCode();
                            AnonymousClass1 r12 = new GeoComplyClient<Void>(new Void[0]) {
                                private static int BuildConfig = -1197119532;
                                private static short[] ClientDeviceConfigListenerNotFoundException = null;
                                private static int fromCode = 1;
                                private static byte[] getMessage = {37, ISO7816.INS_INCREASE, -112, ISO7816.INS_MSE, ISOFileInfo.A0, ISO7816.INS_INCREASE, -108, 39, 43, -110, 35, ISOFileInfo.A0, 37, -109, 43, -103, 37, 0};
                                private static int put = 0;
                                private static int valueOf = 14;
                                private static int values = 1187700234;

                                private static void getCode(int i10, int i11, short s10, int i12, byte b10, Object[] objArr) {
                                    boolean z10;
                                    String obj;
                                    int i13;
                                    synchronized (stopWorkContinuation.CancelReason) {
                                        StringBuilder sb2 = new StringBuilder();
                                        int i14 = valueOf;
                                        int i15 = i12 + i14;
                                        if (i15 == -1) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            byte[] bArr = getMessage;
                                            if (bArr != null) {
                                                i15 = (byte) (bArr[BuildConfig + i11] + i14);
                                            } else {
                                                i15 = (short) (ClientDeviceConfigListenerNotFoundException[BuildConfig + i11] + i14);
                                            }
                                        }
                                        if (i15 > 0) {
                                            int i16 = ((i11 + i15) - 2) + BuildConfig;
                                            if (z10) {
                                                i13 = 1;
                                            } else {
                                                i13 = 0;
                                            }
                                            stopWorkContinuation.valueOf = i16 + i13;
                                            char c10 = (char) (i10 + values);
                                            stopWorkContinuation.getCode = c10;
                                            sb2.append(c10);
                                            stopWorkContinuation.values = stopWorkContinuation.getCode;
                                            stopWorkContinuation.BuildConfig = 1;
                                            while (stopWorkContinuation.BuildConfig < i15) {
                                                byte[] bArr2 = getMessage;
                                                if (bArr2 != null) {
                                                    int i17 = stopWorkContinuation.valueOf;
                                                    stopWorkContinuation.valueOf = i17 - 1;
                                                    stopWorkContinuation.getCode = (char) (stopWorkContinuation.values + (((byte) (bArr2[i17] + s10)) ^ b10));
                                                } else {
                                                    short[] sArr = ClientDeviceConfigListenerNotFoundException;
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

                                public final GeoComplyClient.valueOf valueOf() {
                                    Class<String> cls = String.class;
                                    try {
                                        Object invoke = ((Class) getCode.CancelReason(49 - (ViewConfiguration.getFadingEdgeLength() >> 16), 11089 - TextUtils.getCapsMode("", 0, 0), (char) View.MeasureSpec.makeMeasureSpec(0, 0))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                                        StringBuilder sb2 = new StringBuilder();
                                        Object[] objArr = new Object[1];
                                        getCode(-1187700131 - (ViewConfiguration.getScrollBarSize() >> 8), 1197119531 - TextUtils.lastIndexOf("", '0'), (short) (-98 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), 4 - Color.alpha(0), (byte) (61 - View.resolveSize(0, 0)), objArr);
                                        sb2.append(((String) objArr[0]).intern());
                                        sb2.append(remove.this.CancelReason);
                                        String obj = sb2.toString();
                                        String str = str2;
                                        Object[] objArr2 = new Object[4];
                                        objArr2[3] = remove.CancelReason(remove.this);
                                        objArr2[2] = str;
                                        objArr2[1] = obj;
                                        objArr2[0] = invoke;
                                        ((Class) getCode.CancelReason(54 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 9819 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (TextUtils.lastIndexOf("", '0', 0) + 5591))).getMethod("CancelReason", new Class[]{Context.class, cls, cls, cls}).invoke((Object) null, objArr2);
                                        int i10 = put + 115;
                                        fromCode = i10 % 128;
                                        int i11 = i10 % 2;
                                        return null;
                                    } catch (Exception unused) {
                                        return null;
                                    } catch (Throwable th2) {
                                        Throwable cause = th2.getCause();
                                        if (cause != null) {
                                            throw cause;
                                        }
                                        throw th2;
                                    }
                                }
                            };
                            StringBuilder sb4 = new StringBuilder();
                            Object[] objArr6 = new Object[1];
                            CancelReason((String) null, Color.rgb(0, 0, 0) + 16777343, (int[]) null, "«¢", objArr6);
                            sb4.append(((String) objArr6[0]).intern());
                            sb4.append(toString());
                            code.CancelReason(r12.BuildConfig(sb4.toString()));
                        }
                    } else {
                        throw null;
                    }
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
    }

    @SuppressLint({"LongLogTag"})
    private static void valueOf(Context context, String str) {
        Throwable cause;
        Class<String> cls = String.class;
        TextUtils.getOffsetBefore("", 0);
        StringBuilder sb2 = new StringBuilder();
        Object[] objArr = new Object[1];
        CancelReason("\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000", new int[]{223, 13, 0, 0}, true, objArr);
        sb2.append(((String) objArr[0]).intern());
        sb2.append(str);
        try {
            Object[] objArr2 = new Object[2];
            objArr2[1] = sb2.toString();
            objArr2[0] = context;
            ((Class) getCode.CancelReason(KeyEvent.getDeadChar(0, 0) + 54, 9819 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (5589 - TextUtils.indexOf("", '0', 0, 0)))).getMethod("valueOf", new Class[]{Context.class, cls}).invoke((Object) null, objArr2);
            StringBuilder sb3 = new StringBuilder();
            Object[] objArr3 = new Object[1];
            CancelReason((String) null, (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 126, (int[]) null, " ", objArr3);
            sb3.append(((String) objArr3[0]).intern());
            sb3.append(str);
            String obj = sb3.toString();
            try {
                Object[] objArr4 = new Object[2];
                objArr4[1] = obj;
                objArr4[0] = context;
                ((Class) getCode.CancelReason(View.resolveSize(0, 0) + 54, View.MeasureSpec.getSize(0) + 9819, (char) (5590 - KeyEvent.normalizeMetaState(0)))).getMethod("valueOf", new Class[]{Context.class, cls}).invoke((Object) null, objArr4);
                int i10 = getReasonCode + 89;
                getEventListener = i10 % 128;
                if (!(i10 % 2 != 0)) {
                    int i11 = 30 / 0;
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v16, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00e0, code lost:
        if (((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.os.SystemClock.currentThreadTimeMillis() > -1 ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 32, android.view.KeyEvent.keyCodeFromString(""), (char) (29439 - android.text.TextUtils.indexOf("", '0', 0)))).getField("onGeolocationCancellationFinished").getBoolean(r7.CustomFields$67989b9f) == false) goto L_0x00e2;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0626 A[Catch:{ all -> 0x0848, all -> 0x083e, all -> 0x0834, all -> 0x082a, all -> 0x0820, all -> 0x07a6, all -> 0x0697, all -> 0x0520, all -> 0x047b, Exception -> 0x0852 }] */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x06a1 A[Catch:{ all -> 0x0848, all -> 0x083e, all -> 0x0834, all -> 0x082a, all -> 0x0820, all -> 0x07a6, all -> 0x0697, all -> 0x0520, all -> 0x047b, Exception -> 0x0852 }] */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x072e A[Catch:{ all -> 0x0848, all -> 0x083e, all -> 0x0834, all -> 0x082a, all -> 0x0820, all -> 0x07a6, all -> 0x0697, all -> 0x0520, all -> 0x047b, Exception -> 0x0852 }] */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x07b0 A[Catch:{ all -> 0x0848, all -> 0x083e, all -> 0x0834, all -> 0x082a, all -> 0x0820, all -> 0x07a6, all -> 0x0697, all -> 0x0520, all -> 0x047b, Exception -> 0x0852 }] */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x08be A[Catch:{ all -> 0x0ba5, all -> 0x0b99, all -> 0x0b85, all -> 0x0b7b, all -> 0x0b71, all -> 0x0b67, all -> 0x0b5d, all -> 0x0b53, all -> 0x0b49, all -> 0x0911, all -> 0x048c, all -> 0x02d7, all -> 0x02cd, all -> 0x02c3, all -> 0x02b9, all -> 0x02af, all -> 0x02a5, all -> 0x029b, all -> 0x0baf }] */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x091b A[Catch:{ all -> 0x0ba5, all -> 0x0b99, all -> 0x0b85, all -> 0x0b7b, all -> 0x0b71, all -> 0x0b67, all -> 0x0b5d, all -> 0x0b53, all -> 0x0b49, all -> 0x0911, all -> 0x048c, all -> 0x02d7, all -> 0x02cd, all -> 0x02c3, all -> 0x02b9, all -> 0x02af, all -> 0x02a5, all -> 0x029b, all -> 0x0baf }] */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x0afa A[SYNTHETIC, Splitter:B:247:0x0afa] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:27:0x00e2=Splitter:B:27:0x00e2, B:208:0x08b6=Splitter:B:208:0x08b6, B:242:0x0acb=Splitter:B:242:0x0acb} */
    @android.annotation.SuppressLint({"LongLogTag"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void valueOf(com.geocomply.client.put r26, java.io.File[] r27, java.lang.String r28) {
        /*
            r25 = this;
            r7 = r25
            r8 = r28
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            monitor-enter(r25)
            int r2 = getEventListener     // Catch:{ all -> 0x0baf }
            int r2 = r2 + 57
            int r3 = r2 % 128
            getReasonCode = r3     // Catch:{ all -> 0x0baf }
            r3 = 2
            int r2 = r2 % r3
            r9 = 0
            int r2 = android.graphics.Color.blue(r9)     // Catch:{ all -> 0x0baf }
            int r2 = r2 + 127
            java.lang.String r4 = " "
            r10 = 1
            java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            r11 = 0
            CancelReason(r11, r2, r11, r4, r5)     // Catch:{ all -> 0x0baf }
            r2 = r5[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0baf }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x0baf }
            r7.getCustomFields = r10     // Catch:{ all -> 0x0baf }
            int r4 = android.view.View.resolveSize(r9, r9)     // Catch:{ all -> 0x0ba5 }
            int r4 = 49 - r4
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0ba5 }
            r12 = 16
            int r5 = r5 >> r12
            int r5 = r5 + 11089
            long r13 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)     // Catch:{ all -> 0x0ba5 }
            r15 = 0
            int r6 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            char r6 = (char) r6     // Catch:{ all -> 0x0ba5 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r6)     // Catch:{ all -> 0x0ba5 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0ba5 }
            java.lang.String r5 = "CancelReason"
            java.lang.reflect.Method r4 = r4.getMethod(r5, r11)     // Catch:{ all -> 0x0ba5 }
            java.lang.Object r4 = r4.invoke(r11, r11)     // Catch:{ all -> 0x0ba5 }
            android.content.Context r4 = (android.content.Context) r4     // Catch:{ all -> 0x0ba5 }
            if (r4 == 0) goto L_0x0059
            r5 = 1
            goto L_0x005a
        L_0x0059:
            r5 = 0
        L_0x005a:
            if (r5 == 0) goto L_0x0ba3
            int r5 = getReasonCode     // Catch:{ all -> 0x0baf }
            int r5 = r5 + 65
            int r6 = r5 % 128
            getEventListener = r6     // Catch:{ all -> 0x0baf }
            int r5 = r5 % r3
            com.geocomply.client.Error r5 = r26.getCode()     // Catch:{ all -> 0x0baf }
            com.geocomply.client.Error r6 = com.geocomply.client.Error.NONE     // Catch:{ all -> 0x0baf }
            r17 = 15
            r13 = 48
            r14 = 4
            if (r5 != r6) goto L_0x02da
            int r5 = getReasonCode     // Catch:{ all -> 0x0baf }
            int r5 = r5 + 87
            int r6 = r5 % 128
            getEventListener = r6     // Catch:{ all -> 0x0baf }
            int r5 = r5 % r3
            if (r5 != 0) goto L_0x0080
            r5 = 35
            goto L_0x0082
        L_0x0080:
            r5 = 69
        L_0x0082:
            r6 = 35
            if (r5 == r6) goto L_0x00b2
            java.lang.Object r5 = r7.CustomFields$67989b9f     // Catch:{ all -> 0x0baf }
            int r6 = android.graphics.Color.blue(r9)     // Catch:{ all -> 0x0baf }
            int r6 = 33 - r6
            java.lang.String r15 = ""
            int r15 = android.text.TextUtils.indexOf(r15, r13, r9)     // Catch:{ all -> 0x0baf }
            int r15 = -1 - r15
            java.lang.String r16 = ""
            int r11 = android.text.TextUtils.getTrimmedLength(r16)     // Catch:{ all -> 0x0baf }
            int r11 = 29440 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x0baf }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r15, r11)     // Catch:{ all -> 0x0baf }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0baf }
            java.lang.String r11 = "onGeolocationCancellationFinished"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r11)     // Catch:{ all -> 0x0baf }
            boolean r5 = r6.getBoolean(r5)     // Catch:{ all -> 0x0baf }
            if (r5 != 0) goto L_0x02da
            goto L_0x00e2
        L_0x00b2:
            java.lang.Object r5 = r7.CustomFields$67989b9f     // Catch:{ all -> 0x0baf }
            long r15 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0baf }
            r22 = -1
            int r6 = (r15 > r22 ? 1 : (r15 == r22 ? 0 : -1))
            int r6 = r6 + 32
            java.lang.String r11 = ""
            int r11 = android.view.KeyEvent.keyCodeFromString(r11)     // Catch:{ all -> 0x0baf }
            java.lang.String r15 = ""
            int r15 = android.text.TextUtils.indexOf(r15, r13, r9)     // Catch:{ all -> 0x0baf }
            int r15 = 29439 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0baf }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r11, r15)     // Catch:{ all -> 0x0baf }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0baf }
            java.lang.String r11 = "onGeolocationCancellationFinished"
            java.lang.reflect.Field r6 = r6.getField(r11)     // Catch:{ all -> 0x0baf }
            boolean r5 = r6.getBoolean(r5)     // Catch:{ all -> 0x0baf }
            r6 = 82
            int r6 = r6 / r9
            if (r5 != 0) goto L_0x02da
        L_0x00e2:
            valueOf(r4, r8)     // Catch:{ all -> 0x0baf }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0baf }
            r2.<init>()     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = "\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000"
            int[] r5 = new int[r14]     // Catch:{ all -> 0x0baf }
            r6 = 236(0xec, float:3.31E-43)
            r5[r9] = r6     // Catch:{ all -> 0x0baf }
            r5[r10] = r12     // Catch:{ all -> 0x0baf }
            r5[r3] = r9     // Catch:{ all -> 0x0baf }
            r6 = 11
            r11 = 3
            r5[r11] = r6     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            CancelReason(r4, r5, r9, r6)     // Catch:{ all -> 0x0baf }
            r4 = r6[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = r4.intern()     // Catch:{ all -> 0x0baf }
            r2.append(r4)     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = r7.CancelReason     // Catch:{ all -> 0x0baf }
            r2.append(r4)     // Catch:{ all -> 0x0baf }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch:{ all -> 0x02cd }
            r4[r9] = r2     // Catch:{ all -> 0x02cd }
            int r2 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ all -> 0x02cd }
            int r2 = r2 + 41
            long r5 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x02cd }
            r15 = 0
            int r11 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            int r11 = r11 + 10023
            int r5 = android.view.View.resolveSizeAndState(r9, r9, r9)     // Catch:{ all -> 0x02cd }
            int r5 = r5 + 12278
            char r5 = (char) r5     // Catch:{ all -> 0x02cd }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r11, r5)     // Catch:{ all -> 0x02cd }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x02cd }
            java.lang.String r5 = "values"
            java.lang.Class[] r6 = new java.lang.Class[r10]     // Catch:{ all -> 0x02cd }
            r6[r9] = r1     // Catch:{ all -> 0x02cd }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r6)     // Catch:{ all -> 0x02cd }
            r5 = 0
            r2.invoke(r5, r4)     // Catch:{ all -> 0x02cd }
            long r4 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x02c3 }
            r15 = 0
            int r2 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            int r2 = r2 + 61
            int r4 = android.os.Process.myTid()     // Catch:{ all -> 0x02c3 }
            r5 = 22
            int r4 = r4 >> r5
            int r4 = 11027 - r4
            long r5 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x02c3 }
            r15 = -1
            int r11 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            int r11 = r11 + 30573
            char r5 = (char) r11     // Catch:{ all -> 0x02c3 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x02c3 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x02c3 }
            java.lang.String r4 = "init"
            r5 = 0
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x02c3 }
            java.lang.Object r2 = r2.invoke(r5, r5)     // Catch:{ all -> 0x02c3 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x02c3 }
            long r4 = r2.longValue()     // Catch:{ all -> 0x02c3 }
            java.lang.Object r2 = r7.CustomFields$67989b9f     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = ""
            int r6 = android.text.TextUtils.indexOf(r6, r13, r9)     // Catch:{ all -> 0x02b9 }
            int r6 = 32 - r6
            int r11 = android.view.KeyEvent.getDeadChar(r9, r9)     // Catch:{ all -> 0x02b9 }
            r15 = -16747776(0xffffffffff007300, float:-1.707383E38)
            int r16 = android.graphics.Color.rgb(r9, r9, r9)     // Catch:{ all -> 0x02b9 }
            int r15 = r15 - r16
            char r15 = (char) r15     // Catch:{ all -> 0x02b9 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r11, r15)     // Catch:{ all -> 0x02b9 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x02b9 }
            java.lang.String r11 = "DisabledBluetoothException"
            r15 = 0
            java.lang.reflect.Method r6 = r6.getMethod(r11, r15)     // Catch:{ all -> 0x02b9 }
            java.lang.Object r2 = r6.invoke(r2, r15)     // Catch:{ all -> 0x02b9 }
            int r6 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0baf }
            int r6 = r6 >> r12
            int r6 = r6 + 127
            java.lang.String r11 = " ¢¡"
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            CancelReason(r15, r6, r15, r11, r13)     // Catch:{ all -> 0x0baf }
            r6 = r13[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r11 = new java.lang.Object[r3]     // Catch:{ all -> 0x02af }
            r11[r10] = r6     // Catch:{ all -> 0x02af }
            r11[r9] = r2     // Catch:{ all -> 0x02af }
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x02af }
            int r2 = r2 >> r12
            int r2 = 62 - r2
            long r22 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x02af }
            r19 = 0
            int r6 = (r22 > r19 ? 1 : (r22 == r19 ? 0 : -1))
            int r6 = 11028 - r6
            int r13 = android.widget.ExpandableListView.getPackedPositionType(r19)     // Catch:{ all -> 0x02af }
            int r13 = r13 + 30574
            char r13 = (char) r13     // Catch:{ all -> 0x02af }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r6, r13)     // Catch:{ all -> 0x02af }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x02af }
            java.lang.String r6 = "getCode"
            java.lang.Class[] r13 = new java.lang.Class[r3]     // Catch:{ all -> 0x02af }
            java.lang.Class<java.util.Map> r15 = java.util.Map.class
            r13[r9] = r15     // Catch:{ all -> 0x02af }
            r13[r10] = r1     // Catch:{ all -> 0x02af }
            java.lang.reflect.Method r2 = r2.getMethod(r6, r13)     // Catch:{ all -> 0x02af }
            r6 = 0
            java.lang.Object r2 = r2.invoke(r6, r11)     // Catch:{ all -> 0x02af }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x02af }
            long r19 = r2.longValue()     // Catch:{ all -> 0x02af }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0baf }
            r2.<init>()     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = "\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000"
            int[] r11 = new int[r14]     // Catch:{ all -> 0x0baf }
            r13 = 252(0xfc, float:3.53E-43)
            r11[r9] = r13     // Catch:{ all -> 0x0baf }
            r13 = 22
            r11[r10] = r13     // Catch:{ all -> 0x0baf }
            r11[r3] = r9     // Catch:{ all -> 0x0baf }
            r13 = 3
            r11[r13] = r17     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            CancelReason(r6, r11, r9, r13)     // Catch:{ all -> 0x0baf }
            r6 = r13[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x0baf }
            r2.append(r6)     // Catch:{ all -> 0x0baf }
            long r4 = r4 - r19
            r2.append(r4)     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = "\u0001\u0001\u0000"
            int[] r5 = new int[r14]     // Catch:{ all -> 0x0baf }
            r6 = 274(0x112, float:3.84E-43)
            r5[r9] = r6     // Catch:{ all -> 0x0baf }
            r6 = 3
            r5[r10] = r6     // Catch:{ all -> 0x0baf }
            r11 = 51
            r5[r3] = r11     // Catch:{ all -> 0x0baf }
            r5[r6] = r9     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            CancelReason(r4, r5, r9, r3)     // Catch:{ all -> 0x0baf }
            r3 = r3[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0baf }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x0baf }
            r2.append(r3)     // Catch:{ all -> 0x0baf }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x02a5 }
            r3[r9] = r2     // Catch:{ all -> 0x02a5 }
            float r2 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x02a5 }
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            int r2 = r2 + 40
            int r4 = android.view.View.resolveSizeAndState(r9, r9, r9)     // Catch:{ all -> 0x02a5 }
            int r4 = r4 + 10024
            int r5 = android.view.KeyEvent.normalizeMetaState(r9)     // Catch:{ all -> 0x02a5 }
            int r5 = 12278 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x02a5 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x02a5 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x02a5 }
            java.lang.String r4 = "values"
            java.lang.Class[] r5 = new java.lang.Class[r10]     // Catch:{ all -> 0x02a5 }
            r5[r9] = r1     // Catch:{ all -> 0x02a5 }
            java.lang.reflect.Method r1 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x02a5 }
            r2 = 0
            r1.invoke(r2, r3)     // Catch:{ all -> 0x02a5 }
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)     // Catch:{ all -> 0x029b }
            int r1 = 41 - r1
            java.lang.String r2 = ""
            r3 = 48
            int r2 = android.text.TextUtils.indexOf(r2, r3, r9)     // Catch:{ all -> 0x029b }
            int r2 = 10023 - r2
            int r3 = android.view.KeyEvent.normalizeMetaState(r9)     // Catch:{ all -> 0x029b }
            int r3 = 12278 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x029b }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)     // Catch:{ all -> 0x029b }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x029b }
            java.lang.String r2 = "valueOf"
            r3 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch:{ all -> 0x029b }
            r1.invoke(r3, r3)     // Catch:{ all -> 0x029b }
            goto L_0x0acb
        L_0x029b:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x02a4
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x02a4:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x02a5:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x02ae
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x02ae:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x02af:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x02b8
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x02b8:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x02b9:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x02c2
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x02c2:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x02c3:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x02cc
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x02cc:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x02cd:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x02d6
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x02d6:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x02d7:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x02da:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0baf }
            r5.<init>()     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000"
            int[] r11 = new int[r14]     // Catch:{ all -> 0x0baf }
            r13 = 277(0x115, float:3.88E-43)
            r11[r9] = r13     // Catch:{ all -> 0x0baf }
            r13 = 34
            r11[r10] = r13     // Catch:{ all -> 0x0baf }
            r11[r3] = r9     // Catch:{ all -> 0x0baf }
            r13 = 3
            r11[r13] = r12     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            CancelReason(r6, r11, r10, r13)     // Catch:{ all -> 0x0baf }
            r6 = r13[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x0baf }
            r5.append(r6)     // Catch:{ all -> 0x0baf }
            com.geocomply.client.Error r6 = r26.getCode()     // Catch:{ all -> 0x0baf }
            int r6 = r6.getCode()     // Catch:{ all -> 0x0baf }
            r5.append(r6)     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = "\u0001\u0000\u0001\u0001"
            int[] r11 = new int[r14]     // Catch:{ all -> 0x0baf }
            r13 = 311(0x137, float:4.36E-43)
            r11[r9] = r13     // Catch:{ all -> 0x0baf }
            r11[r10] = r14     // Catch:{ all -> 0x0baf }
            r11[r3] = r17     // Catch:{ all -> 0x0baf }
            r13 = 3
            r11[r13] = r9     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            CancelReason(r6, r11, r9, r13)     // Catch:{ all -> 0x0baf }
            r6 = r13[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x0baf }
            r5.append(r6)     // Catch:{ all -> 0x0baf }
            r5.append(r2)     // Catch:{ all -> 0x0baf }
            r5.append(r8)     // Catch:{ all -> 0x0baf }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x0b99 }
            r6[r9] = r5     // Catch:{ all -> 0x0b99 }
            int r5 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x0b99 }
            int r5 = r5 + 41
            r19 = 0
            int r11 = android.widget.ExpandableListView.getPackedPositionGroup(r19)     // Catch:{ all -> 0x0b99 }
            int r11 = 10024 - r11
            long r22 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0b99 }
            int r13 = (r22 > r19 ? 1 : (r22 == r19 ? 0 : -1))
            int r13 = r13 + 12277
            char r13 = (char) r13     // Catch:{ all -> 0x0b99 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r11, r13)     // Catch:{ all -> 0x0b99 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0b99 }
            java.lang.String r11 = "values"
            java.lang.Class[] r13 = new java.lang.Class[r10]     // Catch:{ all -> 0x0b99 }
            r13[r9] = r1     // Catch:{ all -> 0x0b99 }
            java.lang.reflect.Method r5 = r5.getMethod(r11, r13)     // Catch:{ all -> 0x0b99 }
            r11 = 0
            r5.invoke(r11, r6)     // Catch:{ all -> 0x0b99 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0852 }
            r5.<init>()     // Catch:{ Exception -> 0x0852 }
            r5.append(r2)     // Catch:{ Exception -> 0x0852 }
            r5.append(r8)     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = "\u0001\u0000"
            int[] r11 = new int[r14]     // Catch:{ Exception -> 0x0852 }
            r13 = 315(0x13b, float:4.41E-43)
            r11[r9] = r13     // Catch:{ Exception -> 0x0852 }
            r11[r10] = r3     // Catch:{ Exception -> 0x0852 }
            r11[r3] = r9     // Catch:{ Exception -> 0x0852 }
            r13 = 3
            r11[r13] = r10     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0852 }
            CancelReason(r6, r11, r10, r13)     // Catch:{ Exception -> 0x0852 }
            r6 = r13[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x0852 }
            com.geocomply.client.Error r11 = r26.getCode()     // Catch:{ Exception -> 0x0852 }
            int r11 = r11.getCode()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0848 }
            r15 = 3
            r13[r15] = r11     // Catch:{ all -> 0x0848 }
            r13[r3] = r6     // Catch:{ all -> 0x0848 }
            r13[r10] = r5     // Catch:{ all -> 0x0848 }
            r13[r9] = r4     // Catch:{ all -> 0x0848 }
            int r5 = android.graphics.Color.argb(r9, r9, r9, r9)     // Catch:{ all -> 0x0848 }
            int r5 = r5 + 54
            int r6 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0848 }
            int r6 = r6 >> r12
            int r6 = 9819 - r6
            java.lang.String r11 = ""
            int r11 = android.text.TextUtils.getOffsetBefore(r11, r9)     // Catch:{ all -> 0x0848 }
            int r11 = 5590 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x0848 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r11)     // Catch:{ all -> 0x0848 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0848 }
            java.lang.String r6 = "BuildConfig"
            java.lang.Class[] r11 = new java.lang.Class[r14]     // Catch:{ all -> 0x0848 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r11[r9] = r15     // Catch:{ all -> 0x0848 }
            r11[r10] = r1     // Catch:{ all -> 0x0848 }
            r11[r3] = r1     // Catch:{ all -> 0x0848 }
            r15 = 3
            r11[r15] = r1     // Catch:{ all -> 0x0848 }
            java.lang.reflect.Method r5 = r5.getMethod(r6, r11)     // Catch:{ all -> 0x0848 }
            r6 = 0
            r5.invoke(r6, r13)     // Catch:{ all -> 0x0848 }
            com.geocomply.client.fromCode r5 = r26.CancelReason()     // Catch:{ Exception -> 0x0852 }
            if (r5 == 0) goto L_0x03e0
            r5 = 0
            goto L_0x03e1
        L_0x03e0:
            r5 = 1
        L_0x03e1:
            if (r5 == r10) goto L_0x048f
            int r5 = getEventListener     // Catch:{ all -> 0x0baf }
            int r5 = r5 + 111
            int r6 = r5 % 128
            getReasonCode = r6     // Catch:{ all -> 0x0baf }
            int r5 = r5 % r3
            if (r5 != 0) goto L_0x0485
            com.geocomply.client.fromCode r5 = r26.CancelReason()     // Catch:{ Exception -> 0x0852 }
            com.geocomply.client.fromCode r6 = com.geocomply.client.fromCode.NONE     // Catch:{ Exception -> 0x0852 }
            if (r5 == r6) goto L_0x048f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0852 }
            r5.<init>()     // Catch:{ Exception -> 0x0852 }
            r5.append(r2)     // Catch:{ Exception -> 0x0852 }
            r5.append(r8)     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = "\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000"
            int[] r11 = new int[r14]     // Catch:{ Exception -> 0x0852 }
            r13 = 317(0x13d, float:4.44E-43)
            r11[r9] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 13
            r11[r10] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 81
            r11[r3] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 12
            r15 = 3
            r11[r15] = r13     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0852 }
            CancelReason(r6, r11, r9, r13)     // Catch:{ Exception -> 0x0852 }
            r6 = r13[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x0852 }
            com.geocomply.client.fromCode r11 = r26.CancelReason()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r11 = r11.BuildConfig()     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x047b }
            r15 = 3
            r13[r15] = r11     // Catch:{ all -> 0x047b }
            r13[r3] = r6     // Catch:{ all -> 0x047b }
            r13[r10] = r5     // Catch:{ all -> 0x047b }
            r13[r9] = r4     // Catch:{ all -> 0x047b }
            int r5 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x047b }
            int r5 = r5 + 20
            int r5 = r5 >> 6
            int r5 = 54 - r5
            int r6 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x047b }
            int r6 = r6 >> 8
            int r6 = r6 + 9819
            int r11 = android.graphics.Color.green(r9)     // Catch:{ all -> 0x047b }
            int r11 = r11 + 5590
            char r11 = (char) r11     // Catch:{ all -> 0x047b }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r11)     // Catch:{ all -> 0x047b }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x047b }
            java.lang.String r6 = "BuildConfig"
            java.lang.Class[] r11 = new java.lang.Class[r14]     // Catch:{ all -> 0x047b }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r11[r9] = r15     // Catch:{ all -> 0x047b }
            r11[r10] = r1     // Catch:{ all -> 0x047b }
            r11[r3] = r1     // Catch:{ all -> 0x047b }
            r15 = 3
            r11[r15] = r1     // Catch:{ all -> 0x047b }
            java.lang.reflect.Method r5 = r5.getMethod(r6, r11)     // Catch:{ all -> 0x047b }
            r6 = 0
            r5.invoke(r6, r13)     // Catch:{ all -> 0x047b }
            int r5 = getEventListener     // Catch:{ all -> 0x0baf }
            int r5 = r5 + 69
            int r6 = r5 % 128
            getReasonCode = r6     // Catch:{ all -> 0x0baf }
            int r5 = r5 % r3
            goto L_0x05a3
        L_0x047b:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x0852 }
            if (r4 == 0) goto L_0x0484
            throw r4     // Catch:{ Exception -> 0x0852 }
        L_0x0484:
            throw r2     // Catch:{ Exception -> 0x0852 }
        L_0x0485:
            r26.CancelReason()     // Catch:{ Exception -> 0x0852 }
            com.geocomply.client.fromCode r2 = com.geocomply.client.fromCode.NONE     // Catch:{ Exception -> 0x0852 }
            r2 = 0
            throw r2     // Catch:{ all -> 0x048c }
        L_0x048c:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x048f:
            com.geocomply.client.Error r5 = r26.getCode()     // Catch:{ Exception -> 0x0852 }
            int r5 = r5.getCode()     // Catch:{ Exception -> 0x0852 }
            android.util.SparseArray<java.lang.String[]> r6 = com.geocomply.core.ErrorMessages.DEFAULT_ERROR_MESSAGES     // Catch:{ Exception -> 0x0852 }
            java.lang.Object r6 = r6.get(r5)     // Catch:{ Exception -> 0x0852 }
            if (r6 == 0) goto L_0x052a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0852 }
            r6.<init>()     // Catch:{ Exception -> 0x0852 }
            r6.append(r2)     // Catch:{ Exception -> 0x0852 }
            r6.append(r8)     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r11 = "\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000"
            int[] r13 = new int[r14]     // Catch:{ Exception -> 0x0852 }
            r15 = 317(0x13d, float:4.44E-43)
            r13[r9] = r15     // Catch:{ Exception -> 0x0852 }
            r15 = 13
            r13[r10] = r15     // Catch:{ Exception -> 0x0852 }
            r15 = 81
            r13[r3] = r15     // Catch:{ Exception -> 0x0852 }
            r15 = 12
            r21 = 3
            r13[r21] = r15     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r15 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0852 }
            CancelReason(r11, r13, r9, r15)     // Catch:{ Exception -> 0x0852 }
            r11 = r15[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ Exception -> 0x0852 }
            java.lang.String r11 = r11.intern()     // Catch:{ Exception -> 0x0852 }
            android.util.SparseArray<java.lang.String[]> r13 = com.geocomply.core.ErrorMessages.DEFAULT_ERROR_MESSAGES     // Catch:{ Exception -> 0x0852 }
            java.lang.Object r5 = r13.get(r5)     // Catch:{ Exception -> 0x0852 }
            java.lang.String[] r5 = (java.lang.String[]) r5     // Catch:{ Exception -> 0x0852 }
            r5 = r5[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0520 }
            r15 = 3
            r13[r15] = r5     // Catch:{ all -> 0x0520 }
            r13[r3] = r11     // Catch:{ all -> 0x0520 }
            r13[r10] = r6     // Catch:{ all -> 0x0520 }
            r13[r9] = r4     // Catch:{ all -> 0x0520 }
            java.lang.String r5 = ""
            int r5 = android.text.TextUtils.getTrimmedLength(r5)     // Catch:{ all -> 0x0520 }
            int r5 = 54 - r5
            float r6 = android.util.TypedValue.complexToFloat(r9)     // Catch:{ all -> 0x0520 }
            r11 = 0
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            int r6 = 9819 - r6
            int r11 = android.os.Process.myPid()     // Catch:{ all -> 0x0520 }
            r15 = 22
            int r11 = r11 >> r15
            int r11 = r11 + 5590
            char r11 = (char) r11     // Catch:{ all -> 0x0520 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r11)     // Catch:{ all -> 0x0520 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0520 }
            java.lang.String r6 = "BuildConfig"
            java.lang.Class[] r11 = new java.lang.Class[r14]     // Catch:{ all -> 0x0520 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r11[r9] = r15     // Catch:{ all -> 0x0520 }
            r11[r10] = r1     // Catch:{ all -> 0x0520 }
            r11[r3] = r1     // Catch:{ all -> 0x0520 }
            r15 = 3
            r11[r15] = r1     // Catch:{ all -> 0x0520 }
            java.lang.reflect.Method r5 = r5.getMethod(r6, r11)     // Catch:{ all -> 0x0520 }
            r6 = 0
            r5.invoke(r6, r13)     // Catch:{ all -> 0x0520 }
            goto L_0x05a3
        L_0x0520:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x0852 }
            if (r4 == 0) goto L_0x0529
            throw r4     // Catch:{ Exception -> 0x0852 }
        L_0x0529:
            throw r2     // Catch:{ Exception -> 0x0852 }
        L_0x052a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0852 }
            r5.<init>()     // Catch:{ Exception -> 0x0852 }
            r5.append(r2)     // Catch:{ Exception -> 0x0852 }
            r5.append(r8)     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = "\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000"
            int[] r11 = new int[r14]     // Catch:{ Exception -> 0x0852 }
            r13 = 317(0x13d, float:4.44E-43)
            r11[r9] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 13
            r11[r10] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 81
            r11[r3] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 12
            r15 = 3
            r11[r15] = r13     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0852 }
            CancelReason(r6, r11, r9, r13)     // Catch:{ Exception -> 0x0852 }
            r6 = r13[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x0852 }
            com.geocomply.client.Error r11 = r26.getCode()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r11 = r11.getMessage()     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x083e }
            r15 = 3
            r13[r15] = r11     // Catch:{ all -> 0x083e }
            r13[r3] = r6     // Catch:{ all -> 0x083e }
            r13[r10] = r5     // Catch:{ all -> 0x083e }
            r13[r9] = r4     // Catch:{ all -> 0x083e }
            java.lang.String r5 = ""
            r6 = 48
            int r5 = android.text.TextUtils.indexOf(r5, r6)     // Catch:{ all -> 0x083e }
            int r5 = r5 + 55
            int r6 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x083e }
            int r6 = r6 >> r12
            int r6 = r6 + 9819
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r9)     // Catch:{ all -> 0x083e }
            int r11 = 5590 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x083e }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r11)     // Catch:{ all -> 0x083e }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x083e }
            java.lang.String r6 = "BuildConfig"
            java.lang.Class[] r11 = new java.lang.Class[r14]     // Catch:{ all -> 0x083e }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r11[r9] = r15     // Catch:{ all -> 0x083e }
            r11[r10] = r1     // Catch:{ all -> 0x083e }
            r11[r3] = r1     // Catch:{ all -> 0x083e }
            r15 = 3
            r11[r15] = r1     // Catch:{ all -> 0x083e }
            java.lang.reflect.Method r5 = r5.getMethod(r6, r11)     // Catch:{ all -> 0x083e }
            r6 = 0
            r5.invoke(r6, r13)     // Catch:{ all -> 0x083e }
        L_0x05a3:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0852 }
            r5.<init>()     // Catch:{ Exception -> 0x0852 }
            r5.append(r2)     // Catch:{ Exception -> 0x0852 }
            r5.append(r8)     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = "\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000"
            int[] r11 = new int[r14]     // Catch:{ Exception -> 0x0852 }
            r13 = 330(0x14a, float:4.62E-43)
            r11[r9] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 9
            r11[r10] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 71
            r11[r3] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 3
            r11[r13] = r9     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0852 }
            CancelReason(r6, r11, r9, r13)     // Catch:{ Exception -> 0x0852 }
            r6 = r13[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x0852 }
            com.geocomply.client.Error r11 = r26.getCode()     // Catch:{ Exception -> 0x0852 }
            boolean r11 = r11.isNeedRetry()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0834 }
            r15 = 3
            r13[r15] = r11     // Catch:{ all -> 0x0834 }
            r13[r3] = r6     // Catch:{ all -> 0x0834 }
            r13[r10] = r5     // Catch:{ all -> 0x0834 }
            r13[r9] = r4     // Catch:{ all -> 0x0834 }
            r5 = 0
            int r11 = android.widget.ExpandableListView.getPackedPositionChild(r5)     // Catch:{ all -> 0x0834 }
            int r5 = 53 - r11
            int r6 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0834 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x0834 }
            int r6 = 9818 - r6
            int r11 = android.view.Gravity.getAbsoluteGravity(r9, r9)     // Catch:{ all -> 0x0834 }
            int r11 = 5590 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x0834 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r11)     // Catch:{ all -> 0x0834 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0834 }
            java.lang.String r6 = "BuildConfig"
            java.lang.Class[] r11 = new java.lang.Class[r14]     // Catch:{ all -> 0x0834 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r11[r9] = r15     // Catch:{ all -> 0x0834 }
            r11[r10] = r1     // Catch:{ all -> 0x0834 }
            r11[r3] = r1     // Catch:{ all -> 0x0834 }
            r15 = 3
            r11[r15] = r1     // Catch:{ all -> 0x0834 }
            java.lang.reflect.Method r5 = r5.getMethod(r6, r11)     // Catch:{ all -> 0x0834 }
            r6 = 0
            r5.invoke(r6, r13)     // Catch:{ all -> 0x0834 }
            java.lang.String r5 = r26.BuildConfig()     // Catch:{ Exception -> 0x0852 }
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x0852 }
            if (r5 != 0) goto L_0x06a1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0852 }
            r5.<init>()     // Catch:{ Exception -> 0x0852 }
            r5.append(r2)     // Catch:{ Exception -> 0x0852 }
            r5.append(r8)     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = "\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000"
            int[] r11 = new int[r14]     // Catch:{ Exception -> 0x0852 }
            r13 = 339(0x153, float:4.75E-43)
            r11[r9] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 14
            r11[r10] = r13     // Catch:{ Exception -> 0x0852 }
            r11[r3] = r9     // Catch:{ Exception -> 0x0852 }
            r13 = 3
            r11[r13] = r9     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0852 }
            CancelReason(r6, r11, r10, r13)     // Catch:{ Exception -> 0x0852 }
            r6 = r13[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r11 = r26.BuildConfig()     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0697 }
            r15 = 3
            r13[r15] = r11     // Catch:{ all -> 0x0697 }
            r13[r3] = r6     // Catch:{ all -> 0x0697 }
            r13[r10] = r5     // Catch:{ all -> 0x0697 }
            r13[r9] = r4     // Catch:{ all -> 0x0697 }
            int r5 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0697 }
            int r5 = r5 >> r12
            int r5 = r5 + 54
            int r6 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0697 }
            int r6 = r6 >> 8
            int r6 = 9819 - r6
            int r11 = android.graphics.ImageFormat.getBitsPerPixel(r9)     // Catch:{ all -> 0x0697 }
            int r11 = r11 + 5591
            char r11 = (char) r11     // Catch:{ all -> 0x0697 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r11)     // Catch:{ all -> 0x0697 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0697 }
            java.lang.String r6 = "BuildConfig"
            java.lang.Class[] r11 = new java.lang.Class[r14]     // Catch:{ all -> 0x0697 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r11[r9] = r15     // Catch:{ all -> 0x0697 }
            r11[r10] = r1     // Catch:{ all -> 0x0697 }
            r11[r3] = r1     // Catch:{ all -> 0x0697 }
            r15 = 3
            r11[r15] = r1     // Catch:{ all -> 0x0697 }
            java.lang.reflect.Method r5 = r5.getMethod(r6, r11)     // Catch:{ all -> 0x0697 }
            r6 = 0
            r5.invoke(r6, r13)     // Catch:{ all -> 0x0697 }
            goto L_0x0728
        L_0x0697:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x0852 }
            if (r4 == 0) goto L_0x06a0
            throw r4     // Catch:{ Exception -> 0x0852 }
        L_0x06a0:
            throw r2     // Catch:{ Exception -> 0x0852 }
        L_0x06a1:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0852 }
            r5.<init>()     // Catch:{ Exception -> 0x0852 }
            r5.append(r2)     // Catch:{ Exception -> 0x0852 }
            r5.append(r8)     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = "\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000"
            int[] r11 = new int[r14]     // Catch:{ Exception -> 0x0852 }
            r13 = 339(0x153, float:4.75E-43)
            r11[r9] = r13     // Catch:{ Exception -> 0x0852 }
            r13 = 14
            r11[r10] = r13     // Catch:{ Exception -> 0x0852 }
            r11[r3] = r9     // Catch:{ Exception -> 0x0852 }
            r13 = 3
            r11[r13] = r9     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0852 }
            CancelReason(r6, r11, r10, r13)     // Catch:{ Exception -> 0x0852 }
            r6 = r13[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x0852 }
            int r11 = android.os.Process.myTid()     // Catch:{ Exception -> 0x0852 }
            r13 = 22
            int r11 = r11 >> r13
            int r11 = r11 + 127
            java.lang.String r13 = ""
            java.lang.Object[] r15 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0852 }
            r12 = 0
            CancelReason(r12, r11, r12, r13, r15)     // Catch:{ Exception -> 0x0852 }
            r11 = r15[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ Exception -> 0x0852 }
            java.lang.String r11 = r11.intern()     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r12 = new java.lang.Object[r14]     // Catch:{ all -> 0x082a }
            r13 = 3
            r12[r13] = r11     // Catch:{ all -> 0x082a }
            r12[r3] = r6     // Catch:{ all -> 0x082a }
            r12[r10] = r5     // Catch:{ all -> 0x082a }
            r12[r9] = r4     // Catch:{ all -> 0x082a }
            int r5 = android.view.KeyEvent.normalizeMetaState(r9)     // Catch:{ all -> 0x082a }
            int r5 = 54 - r5
            long r23 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x082a }
            r19 = 0
            int r6 = (r23 > r19 ? 1 : (r23 == r19 ? 0 : -1))
            int r6 = 9820 - r6
            long r23 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x082a }
            int r11 = (r23 > r19 ? 1 : (r23 == r19 ? 0 : -1))
            int r11 = 5591 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x082a }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r11)     // Catch:{ all -> 0x082a }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x082a }
            java.lang.String r6 = "BuildConfig"
            java.lang.Class[] r11 = new java.lang.Class[r14]     // Catch:{ all -> 0x082a }
            java.lang.Class<android.content.Context> r13 = android.content.Context.class
            r11[r9] = r13     // Catch:{ all -> 0x082a }
            r11[r10] = r1     // Catch:{ all -> 0x082a }
            r11[r3] = r1     // Catch:{ all -> 0x082a }
            r13 = 3
            r11[r13] = r1     // Catch:{ all -> 0x082a }
            java.lang.reflect.Method r5 = r5.getMethod(r6, r11)     // Catch:{ all -> 0x082a }
            r6 = 0
            r5.invoke(r6, r12)     // Catch:{ all -> 0x082a }
        L_0x0728:
            com.geocomply.client.fromCode r5 = r26.CancelReason()     // Catch:{ Exception -> 0x0852 }
            if (r5 == 0) goto L_0x07b0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0852 }
            r5.<init>()     // Catch:{ Exception -> 0x0852 }
            r5.append(r2)     // Catch:{ Exception -> 0x0852 }
            r5.append(r8)     // Catch:{ Exception -> 0x0852 }
            java.lang.String r2 = r5.toString()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = "\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001"
            int[] r6 = new int[r14]     // Catch:{ Exception -> 0x0852 }
            r11 = 353(0x161, float:4.95E-43)
            r6[r9] = r11     // Catch:{ Exception -> 0x0852 }
            r6[r10] = r17     // Catch:{ Exception -> 0x0852 }
            r11 = 107(0x6b, float:1.5E-43)
            r6[r3] = r11     // Catch:{ Exception -> 0x0852 }
            r11 = 3
            r6[r11] = r9     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0852 }
            CancelReason(r5, r6, r10, r11)     // Catch:{ Exception -> 0x0852 }
            r5 = r11[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = r5.intern()     // Catch:{ Exception -> 0x0852 }
            com.geocomply.client.fromCode r6 = r26.CancelReason()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = r6.CancelReason()     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r11 = new java.lang.Object[r14]     // Catch:{ all -> 0x07a6 }
            r12 = 3
            r11[r12] = r6     // Catch:{ all -> 0x07a6 }
            r11[r3] = r5     // Catch:{ all -> 0x07a6 }
            r11[r10] = r2     // Catch:{ all -> 0x07a6 }
            r11[r9] = r4     // Catch:{ all -> 0x07a6 }
            int r2 = android.view.View.combineMeasuredStates(r9, r9)     // Catch:{ all -> 0x07a6 }
            int r2 = r2 + 54
            float r4 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x07a6 }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = r4 + 9819
            int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x07a6 }
            r6 = 16
            int r5 = r5 >> r6
            int r5 = 5590 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x07a6 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x07a6 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x07a6 }
            java.lang.String r4 = "BuildConfig"
            java.lang.Class[] r5 = new java.lang.Class[r14]     // Catch:{ all -> 0x07a6 }
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r5[r9] = r6     // Catch:{ all -> 0x07a6 }
            r5[r10] = r1     // Catch:{ all -> 0x07a6 }
            r5[r3] = r1     // Catch:{ all -> 0x07a6 }
            r6 = 3
            r5[r6] = r1     // Catch:{ all -> 0x07a6 }
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x07a6 }
            r4 = 0
            r2.invoke(r4, r11)     // Catch:{ all -> 0x07a6 }
            goto L_0x08b6
        L_0x07a6:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x0852 }
            if (r4 == 0) goto L_0x07af
            throw r4     // Catch:{ Exception -> 0x0852 }
        L_0x07af:
            throw r2     // Catch:{ Exception -> 0x0852 }
        L_0x07b0:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0852 }
            r5.<init>()     // Catch:{ Exception -> 0x0852 }
            r5.append(r2)     // Catch:{ Exception -> 0x0852 }
            r5.append(r8)     // Catch:{ Exception -> 0x0852 }
            java.lang.String r2 = r5.toString()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = "\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001"
            int[] r6 = new int[r14]     // Catch:{ Exception -> 0x0852 }
            r11 = 353(0x161, float:4.95E-43)
            r6[r9] = r11     // Catch:{ Exception -> 0x0852 }
            r6[r10] = r17     // Catch:{ Exception -> 0x0852 }
            r11 = 107(0x6b, float:1.5E-43)
            r6[r3] = r11     // Catch:{ Exception -> 0x0852 }
            r11 = 3
            r6[r11] = r9     // Catch:{ Exception -> 0x0852 }
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0852 }
            CancelReason(r5, r6, r10, r11)     // Catch:{ Exception -> 0x0852 }
            r5 = r11[r9]     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0852 }
            java.lang.String r5 = r5.intern()     // Catch:{ Exception -> 0x0852 }
            java.lang.String r6 = ""
            java.lang.Object[] r11 = new java.lang.Object[r14]     // Catch:{ all -> 0x0820 }
            r12 = 3
            r11[r12] = r6     // Catch:{ all -> 0x0820 }
            r11[r3] = r5     // Catch:{ all -> 0x0820 }
            r11[r10] = r2     // Catch:{ all -> 0x0820 }
            r11[r9] = r4     // Catch:{ all -> 0x0820 }
            r4 = 0
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r4)     // Catch:{ all -> 0x0820 }
            int r2 = 53 - r2
            long r12 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0820 }
            int r6 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            int r6 = r6 + 9818
            int r12 = android.widget.ExpandableListView.getPackedPositionGroup(r4)     // Catch:{ all -> 0x0820 }
            int r4 = 5590 - r12
            char r4 = (char) r4     // Catch:{ all -> 0x0820 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r6, r4)     // Catch:{ all -> 0x0820 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0820 }
            java.lang.String r4 = "BuildConfig"
            java.lang.Class[] r5 = new java.lang.Class[r14]     // Catch:{ all -> 0x0820 }
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r5[r9] = r6     // Catch:{ all -> 0x0820 }
            r5[r10] = r1     // Catch:{ all -> 0x0820 }
            r5[r3] = r1     // Catch:{ all -> 0x0820 }
            r6 = 3
            r5[r6] = r1     // Catch:{ all -> 0x0820 }
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x0820 }
            r4 = 0
            r2.invoke(r4, r11)     // Catch:{ all -> 0x0820 }
            goto L_0x08b6
        L_0x0820:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x0852 }
            if (r4 == 0) goto L_0x0829
            throw r4     // Catch:{ Exception -> 0x0852 }
        L_0x0829:
            throw r2     // Catch:{ Exception -> 0x0852 }
        L_0x082a:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x0852 }
            if (r4 == 0) goto L_0x0833
            throw r4     // Catch:{ Exception -> 0x0852 }
        L_0x0833:
            throw r2     // Catch:{ Exception -> 0x0852 }
        L_0x0834:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x0852 }
            if (r4 == 0) goto L_0x083d
            throw r4     // Catch:{ Exception -> 0x0852 }
        L_0x083d:
            throw r2     // Catch:{ Exception -> 0x0852 }
        L_0x083e:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x0852 }
            if (r4 == 0) goto L_0x0847
            throw r4     // Catch:{ Exception -> 0x0852 }
        L_0x0847:
            throw r2     // Catch:{ Exception -> 0x0852 }
        L_0x0848:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x0852 }
            if (r4 == 0) goto L_0x0851
            throw r4     // Catch:{ Exception -> 0x0852 }
        L_0x0851:
            throw r2     // Catch:{ Exception -> 0x0852 }
        L_0x0852:
            r0 = move-exception
            r2 = r0
            int r4 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x0baf }
            int r4 = r4 + 127
            java.lang.String r5 = "©¨§¦  ¥¤¢£"
            java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            r11 = 0
            CancelReason(r11, r4, r11, r5, r6)     // Catch:{ all -> 0x0baf }
            r4 = r6[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = r4.intern()     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = r2.getMessage()     // Catch:{ all -> 0x0baf }
            r5[r9] = r6     // Catch:{ all -> 0x0baf }
            r6 = 3
            java.lang.Object[] r11 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b8f }
            r11[r3] = r5     // Catch:{ all -> 0x0b8f }
            r11[r10] = r4     // Catch:{ all -> 0x0b8f }
            r11[r9] = r2     // Catch:{ all -> 0x0b8f }
            int r2 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0b8f }
            int r2 = r2 + 20
            int r2 = r2 >> 6
            int r2 = 41 - r2
            int r4 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0b8f }
            r5 = 16
            int r4 = r4 >> r5
            int r4 = r4 + 10024
            int r5 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0b8f }
            int r5 = r5 + 20
            int r5 = r5 >> 6
            int r5 = 12278 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x0b8f }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x0b8f }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0b8f }
            java.lang.String r4 = "values"
            r5 = 3
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ all -> 0x0b8f }
            java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
            r6[r9] = r5     // Catch:{ all -> 0x0b8f }
            r6[r10] = r1     // Catch:{ all -> 0x0b8f }
            java.lang.Class<java.lang.Object[]> r5 = java.lang.Object[].class
            r6[r3] = r5     // Catch:{ all -> 0x0b8f }
            java.lang.reflect.Method r2 = r2.getMethod(r4, r6)     // Catch:{ all -> 0x0b8f }
            r4 = 0
            r2.invoke(r4, r11)     // Catch:{ all -> 0x0b8f }
        L_0x08b6:
            com.geocomply.client.Error r2 = r26.getCode()     // Catch:{ all -> 0x0baf }
            com.geocomply.client.Error r4 = com.geocomply.client.Error.SERVER_COMMUNICATION     // Catch:{ all -> 0x0baf }
            if (r2 != r4) goto L_0x091b
            java.lang.Object r6 = r7.CustomFields$67989b9f     // Catch:{ all -> 0x0baf }
            int r1 = android.view.KeyEvent.normalizeMetaState(r9)     // Catch:{ all -> 0x0911 }
            int r1 = r1 + 41
            int r2 = android.graphics.Color.red(r9)     // Catch:{ all -> 0x0911 }
            int r2 = r2 + 10024
            int r3 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0911 }
            r4 = 16
            int r3 = r3 >> r4
            int r3 = r3 + 12278
            char r3 = (char) r3     // Catch:{ all -> 0x0911 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)     // Catch:{ all -> 0x0911 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0911 }
            java.lang.String r2 = "BuildConfig"
            r3 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch:{ all -> 0x0911 }
            java.lang.Object r1 = r1.invoke(r3, r3)     // Catch:{ all -> 0x0911 }
            r4 = r1
            com.geocomply.interfaces.ILogger r4 = (com.geocomply.interfaces.ILogger) r4     // Catch:{ all -> 0x0911 }
            java.lang.String r1 = "https://www.google.com"
            java.lang.String r2 = "https://www.bing.com"
            java.lang.String[] r3 = new java.lang.String[]{r1, r2}     // Catch:{ all -> 0x0baf }
            com.geocomply.internal.toString r11 = com.geocomply.internal.toString.getCode()     // Catch:{ all -> 0x0baf }
            com.geocomply.client.valueOf$3 r12 = new com.geocomply.client.valueOf$3     // Catch:{ all -> 0x0baf }
            r1 = r12
            r2 = r25
            r5 = r28
            r1.<init>(r3, r4, r5, r6)     // Catch:{ all -> 0x0baf }
            java.lang.String r1 = "PingServer"
            com.geocomply.internal.GeoComplyClient r1 = r12.BuildConfig(r1)     // Catch:{ all -> 0x0baf }
            r2 = 30000(0x7530, float:4.2039E-41)
            com.geocomply.internal.GeoComplyClient r1 = r1.CancelReason(r2)     // Catch:{ all -> 0x0baf }
            r11.CancelReason(r1)     // Catch:{ all -> 0x0baf }
            goto L_0x0acb
        L_0x0911:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x091a
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x091a:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x091b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0baf }
            r2.<init>()     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = "\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000"
            int[] r5 = new int[r14]     // Catch:{ all -> 0x0baf }
            r6 = 236(0xec, float:3.31E-43)
            r5[r9] = r6     // Catch:{ all -> 0x0baf }
            r6 = 16
            r5[r10] = r6     // Catch:{ all -> 0x0baf }
            r5[r3] = r9     // Catch:{ all -> 0x0baf }
            r6 = 11
            r11 = 3
            r5[r11] = r6     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            CancelReason(r4, r5, r9, r6)     // Catch:{ all -> 0x0baf }
            r4 = r6[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = r4.intern()     // Catch:{ all -> 0x0baf }
            r2.append(r4)     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = r7.CancelReason     // Catch:{ all -> 0x0baf }
            r2.append(r4)     // Catch:{ all -> 0x0baf }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch:{ all -> 0x0b85 }
            r4[r9] = r2     // Catch:{ all -> 0x0b85 }
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0b85 }
            byte r2 = (byte) r2     // Catch:{ all -> 0x0b85 }
            int r2 = r2 + 42
            int r5 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0b85 }
            int r5 = r5 >> 8
            int r5 = 10024 - r5
            java.lang.String r6 = ""
            int r6 = android.view.KeyEvent.keyCodeFromString(r6)     // Catch:{ all -> 0x0b85 }
            int r6 = r6 + 12278
            char r6 = (char) r6     // Catch:{ all -> 0x0b85 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r5, r6)     // Catch:{ all -> 0x0b85 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0b85 }
            java.lang.String r5 = "values"
            java.lang.Class[] r6 = new java.lang.Class[r10]     // Catch:{ all -> 0x0b85 }
            r6[r9] = r1     // Catch:{ all -> 0x0b85 }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r6)     // Catch:{ all -> 0x0b85 }
            r5 = 0
            r2.invoke(r5, r4)     // Catch:{ all -> 0x0b85 }
            java.lang.String r2 = ""
            r4 = 48
            int r2 = android.text.TextUtils.indexOf(r2, r4, r9, r9)     // Catch:{ all -> 0x0b7b }
            int r2 = 61 - r2
            int r4 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ all -> 0x0b7b }
            int r4 = 11027 - r4
            int r5 = android.view.View.resolveSizeAndState(r9, r9, r9)     // Catch:{ all -> 0x0b7b }
            int r5 = r5 + 30574
            char r5 = (char) r5     // Catch:{ all -> 0x0b7b }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x0b7b }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0b7b }
            java.lang.String r4 = "init"
            r5 = 0
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x0b7b }
            java.lang.Object r2 = r2.invoke(r5, r5)     // Catch:{ all -> 0x0b7b }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0b7b }
            long r4 = r2.longValue()     // Catch:{ all -> 0x0b7b }
            java.lang.Object r2 = r7.CustomFields$67989b9f     // Catch:{ all -> 0x0baf }
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r9)     // Catch:{ all -> 0x0b71 }
            int r6 = 33 - r6
            int r11 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)     // Catch:{ all -> 0x0b71 }
            int r12 = android.graphics.Color.blue(r9)     // Catch:{ all -> 0x0b71 }
            int r12 = 29440 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0b71 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r11, r12)     // Catch:{ all -> 0x0b71 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0b71 }
            java.lang.String r11 = "DisabledBluetoothException"
            r12 = 0
            java.lang.reflect.Method r6 = r6.getMethod(r11, r12)     // Catch:{ all -> 0x0b71 }
            java.lang.Object r2 = r6.invoke(r2, r12)     // Catch:{ all -> 0x0b71 }
            long r15 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0baf }
            r18 = 0
            int r6 = (r15 > r18 ? 1 : (r15 == r18 ? 0 : -1))
            int r6 = 128 - r6
            java.lang.String r11 = " ¢¡"
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            CancelReason(r12, r6, r12, r11, r13)     // Catch:{ all -> 0x0baf }
            r6 = r13[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r11 = new java.lang.Object[r3]     // Catch:{ all -> 0x0b67 }
            r11[r10] = r6     // Catch:{ all -> 0x0b67 }
            r11[r9] = r2     // Catch:{ all -> 0x0b67 }
            int r2 = android.view.View.MeasureSpec.getMode(r9)     // Catch:{ all -> 0x0b67 }
            int r2 = r2 + 62
            long r12 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0b67 }
            r15 = 0
            int r6 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            int r6 = 11028 - r6
            java.lang.String r12 = ""
            int r12 = android.view.KeyEvent.keyCodeFromString(r12)     // Catch:{ all -> 0x0b67 }
            int r12 = r12 + 30574
            char r12 = (char) r12     // Catch:{ all -> 0x0b67 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r6, r12)     // Catch:{ all -> 0x0b67 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0b67 }
            java.lang.String r6 = "getCode"
            java.lang.Class[] r12 = new java.lang.Class[r3]     // Catch:{ all -> 0x0b67 }
            java.lang.Class<java.util.Map> r13 = java.util.Map.class
            r12[r9] = r13     // Catch:{ all -> 0x0b67 }
            r12[r10] = r1     // Catch:{ all -> 0x0b67 }
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ all -> 0x0b67 }
            r6 = 0
            java.lang.Object r2 = r2.invoke(r6, r11)     // Catch:{ all -> 0x0b67 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0b67 }
            long r11 = r2.longValue()     // Catch:{ all -> 0x0b67 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0baf }
            r2.<init>()     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = "\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000"
            int[] r13 = new int[r14]     // Catch:{ all -> 0x0baf }
            r15 = 252(0xfc, float:3.53E-43)
            r13[r9] = r15     // Catch:{ all -> 0x0baf }
            r15 = 22
            r13[r10] = r15     // Catch:{ all -> 0x0baf }
            r13[r3] = r9     // Catch:{ all -> 0x0baf }
            r15 = 3
            r13[r15] = r17     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r15 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            CancelReason(r6, r13, r9, r15)     // Catch:{ all -> 0x0baf }
            r6 = r15[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0baf }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x0baf }
            r2.append(r6)     // Catch:{ all -> 0x0baf }
            long r4 = r4 - r11
            r2.append(r4)     // Catch:{ all -> 0x0baf }
            java.lang.String r4 = "\u0001\u0001\u0000"
            int[] r5 = new int[r14]     // Catch:{ all -> 0x0baf }
            r6 = 274(0x112, float:3.84E-43)
            r5[r9] = r6     // Catch:{ all -> 0x0baf }
            r6 = 3
            r5[r10] = r6     // Catch:{ all -> 0x0baf }
            r11 = 51
            r5[r3] = r11     // Catch:{ all -> 0x0baf }
            r5[r6] = r9     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            CancelReason(r4, r5, r9, r3)     // Catch:{ all -> 0x0baf }
            r3 = r3[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0baf }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x0baf }
            r2.append(r3)     // Catch:{ all -> 0x0baf }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0baf }
            java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x0b5d }
            r3[r9] = r2     // Catch:{ all -> 0x0b5d }
            r4 = 0
            int r2 = android.widget.ExpandableListView.getPackedPositionType(r4)     // Catch:{ all -> 0x0b5d }
            int r2 = 41 - r2
            float r4 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0b5d }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = r4 + 10024
            int r5 = android.graphics.Color.argb(r9, r9, r9, r9)     // Catch:{ all -> 0x0b5d }
            int r5 = r5 + 12278
            char r5 = (char) r5     // Catch:{ all -> 0x0b5d }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x0b5d }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0b5d }
            java.lang.String r4 = "values"
            java.lang.Class[] r5 = new java.lang.Class[r10]     // Catch:{ all -> 0x0b5d }
            r5[r9] = r1     // Catch:{ all -> 0x0b5d }
            java.lang.reflect.Method r1 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x0b5d }
            r2 = 0
            r1.invoke(r2, r3)     // Catch:{ all -> 0x0b5d }
            int r1 = android.graphics.Color.argb(r9, r9, r9, r9)     // Catch:{ all -> 0x0b53 }
            int r1 = r1 + 41
            long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)     // Catch:{ all -> 0x0b53 }
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            int r2 = 10024 - r6
            int r3 = android.graphics.Color.blue(r9)     // Catch:{ all -> 0x0b53 }
            int r3 = 12278 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x0b53 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)     // Catch:{ all -> 0x0b53 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0b53 }
            java.lang.String r2 = "valueOf"
            r3 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch:{ all -> 0x0b53 }
            r1.invoke(r3, r3)     // Catch:{ all -> 0x0b53 }
        L_0x0acb:
            java.util.List<java.lang.String> r1 = r7.BuildConfig     // Catch:{ all -> 0x0baf }
            r1.remove(r8)     // Catch:{ all -> 0x0baf }
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0b49 }
            r2 = 16
            int r1 = r1 >> r2
            int r1 = 49 - r1
            int r2 = android.view.View.combineMeasuredStates(r9, r9)     // Catch:{ all -> 0x0b49 }
            int r2 = 11089 - r2
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r4 = android.graphics.Color.rgb(r9, r9, r9)     // Catch:{ all -> 0x0b49 }
            int r3 = r3 - r4
            char r3 = (char) r3     // Catch:{ all -> 0x0b49 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)     // Catch:{ all -> 0x0b49 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0b49 }
            java.lang.String r2 = "CancelReason"
            r3 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch:{ all -> 0x0b49 }
            java.lang.Object r1 = r1.invoke(r3, r3)     // Catch:{ all -> 0x0b49 }
            if (r1 == 0) goto L_0x0ba3
            com.geocomply.client.remove$5 r1 = new com.geocomply.client.remove$5     // Catch:{ all -> 0x0baf }
            java.lang.String[] r2 = new java.lang.String[r10]     // Catch:{ all -> 0x0baf }
            java.lang.String r3 = r7.CancelReason     // Catch:{ all -> 0x0baf }
            r2[r9] = r3     // Catch:{ all -> 0x0baf }
            r1.<init>(r2)     // Catch:{ all -> 0x0baf }
            r2 = r27
            com.geocomply.internal.GeoComplyClient r1 = r1.CancelReason(r2)     // Catch:{ all -> 0x0baf }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0baf }
            r2.<init>()     // Catch:{ all -> 0x0baf }
            java.lang.String r3 = ""
            int r3 = android.os.Process.getGidForName(r3)     // Catch:{ all -> 0x0baf }
            int r3 = r3 + 128
            java.lang.String r4 = "« ¥¢ª"
            java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ all -> 0x0baf }
            r6 = 0
            CancelReason(r6, r3, r6, r4, r5)     // Catch:{ all -> 0x0baf }
            r3 = r5[r9]     // Catch:{ all -> 0x0baf }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0baf }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x0baf }
            r2.append(r3)     // Catch:{ all -> 0x0baf }
            java.lang.String r3 = r25.toString()     // Catch:{ all -> 0x0baf }
            r2.append(r3)     // Catch:{ all -> 0x0baf }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0baf }
            com.geocomply.internal.GeoComplyClient r1 = r1.BuildConfig(r2)     // Catch:{ all -> 0x0baf }
            r2 = 300000(0x493e0, float:4.2039E-40)
            com.geocomply.internal.GeoComplyClient r1 = r1.CancelReason(r2)     // Catch:{ all -> 0x0baf }
            com.geocomply.internal.toString r2 = com.geocomply.internal.toString.getCode()     // Catch:{ all -> 0x0baf }
            r2.CancelReason(r1)     // Catch:{ all -> 0x0baf }
            goto L_0x0ba3
        L_0x0b49:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x0b52
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x0b52:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x0b53:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x0b5c
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x0b5c:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x0b5d:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x0b66
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x0b66:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x0b67:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x0b70
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x0b70:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x0b71:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x0b7a
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x0b7a:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x0b7b:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x0b84
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x0b84:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x0b85:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x0b8e
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x0b8e:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x0b8f:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x0b98
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x0b98:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x0b99:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x0ba2
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x0ba2:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x0ba3:
            monitor-exit(r25)
            return
        L_0x0ba5:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0baf }
            if (r2 == 0) goto L_0x0bae
            throw r2     // Catch:{ all -> 0x0baf }
        L_0x0bae:
            throw r1     // Catch:{ all -> 0x0baf }
        L_0x0baf:
            r0 = move-exception
            r1 = r0
            monitor-exit(r25)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.remove.valueOf(com.geocomply.client.put, java.io.File[], java.lang.String):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void CancelReason(java.lang.String r12, int[] r13, boolean r14, java.lang.Object[] r15) {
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
            char[] r8 = setUserPhoneNumber     // Catch:{ all -> 0x008b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.remove.CancelReason(java.lang.String, int[], boolean, java.lang.Object[]):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void CancelReason(java.lang.String r6, int r7, int[] r8, java.lang.String r9, java.lang.Object[] r10) {
        /*
            if (r9 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r9 = r9.getBytes(r0)
        L_0x0008:
            byte[] r9 = (byte[]) r9
            if (r6 == 0) goto L_0x0010
            char[] r6 = r6.toCharArray()
        L_0x0010:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.geocomply.internal.getWorkInfosLiveData.CancelReason
            monitor-enter(r0)
            char[] r1 = setUserId     // Catch:{ all -> 0x00a9 }
            int r2 = getUserId     // Catch:{ all -> 0x00a9 }
            boolean r3 = getUserPhoneNumber     // Catch:{ all -> 0x00a9 }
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
            boolean r9 = getInstance     // Catch:{ all -> 0x00a9 }
            if (r9 == 0) goto L_0x007c
            int r8 = r6.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r8     // Catch:{ all -> 0x00a9 }
            char[] r8 = new char[r8]     // Catch:{ all -> 0x00a9 }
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
            char r3 = r6[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r8[r9] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r6.<init>(r8)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r6
            return
        L_0x007c:
            int r6 = r8.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r6     // Catch:{ all -> 0x00a9 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x00a9 }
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
            r3 = r8[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r6[r9] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0083
        L_0x00a0:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r7.<init>(r6)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r7
            return
        L_0x00a9:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.remove.CancelReason(java.lang.String, int, int[], java.lang.String, java.lang.Object[]):void");
    }
}
