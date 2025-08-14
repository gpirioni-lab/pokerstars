package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.json.JSONException;
import org.json.JSONObject;

public final class AFb1dSDK extends HashMap<String, Object> {
    private static int AFInAppEventParameterName = 0;
    private static int AFKeystoreWrapper = 0;
    private static int AFLogger = 1;
    private static short[] afDebugLog;
    private static byte[] afErrorLog;
    private static int[] afInfoLog;
    private static int afRDLog;
    private static int valueOf;
    private final Map<String, Object> AFInAppEventType;
    private final Context values;

    static {
        AFInAppEventType();
        TextUtils.getTrimmedLength("");
        SystemClock.uptimeMillis();
        char c10 = 0;
        Color.alpha(0);
        View.resolveSizeAndState(0, 0, 0);
        AudioTrack.getMaxVolume();
        TextUtils.indexOf("", '0', 0, 0);
        AudioTrack.getMinVolume();
        TextUtils.getOffsetAfter("", 0);
        ImageFormat.getBitsPerPixel(0);
        ViewConfiguration.getEdgeSlop();
        Color.green(0);
        View.resolveSize(0, 0);
        View.getDefaultSize(0, 0);
        TextUtils.getOffsetAfter("", 0);
        TypedValue.complexToFloat(0);
        ViewConfiguration.getScrollBarSize();
        KeyEvent.getDeadChar(0, 0);
        View.resolveSizeAndState(0, 0, 0);
        TextUtils.getOffsetAfter("", 0);
        int i10 = AFLogger + 39;
        afRDLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = Matrix.MATRIX_TYPE_RANDOM_LT;
        }
        if (c10 == 'L') {
            throw null;
        }
    }

    public AFb1dSDK(Map<String, Object> map, Context context) {
        this.AFInAppEventType = map;
        this.values = context;
        put(AFInAppEventParameterName(), valueOf());
    }

    @NonNull
    private String AFInAppEventParameterName() {
        char c10;
        char c11;
        char c12;
        String str;
        int i10 = afRDLog + 3;
        AFLogger = i10 % 128;
        int i11 = i10 % 2;
        try {
            String num = Integer.toString(Build.VERSION.SDK_INT);
            Map<String, Object> map = this.AFInAppEventType;
            Object[] objArr = new Object[1];
            AFKeystoreWrapper(-78 - TextUtils.getOffsetBefore("", 0), (byte) (125 - ExpandableListView.getPackedPositionGroup(0)), 1712897032 - Color.argb(0, 0, 0, 0), (short) (ViewConfiguration.getMaximumFlingVelocity() >> 16), Color.argb(0, 0, 0, 0) - 912777121, objArr);
            String obj = map.get(((String) objArr[0]).intern()).toString();
            Map<String, Object> map2 = this.AFInAppEventType;
            Object[] objArr2 = new Object[1];
            values(new int[]{-353097633, 1263223279, -427115017, -990767237}, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 5, objArr2);
            String obj2 = map2.get(((String) objArr2[0]).intern()).toString();
            if (obj2 == null) {
                c10 = 10;
            } else {
                c10 = '#';
            }
            if (c10 != '#') {
                int i12 = AFLogger + 117;
                afRDLog = i12 % 128;
                if (i12 % 2 != 0) {
                    c12 = 'c';
                } else {
                    c12 = 'B';
                }
                if (c12 != 'B') {
                    Object[] objArr3 = new Object[1];
                    values(new int[]{-204250513, -1366567793, 1855931366, -1746478612}, TextUtils.indexOf("", "", 1, 0) * 88, objArr3);
                    str = (String) objArr3[0];
                } else {
                    Object[] objArr4 = new Object[1];
                    values(new int[]{-204250513, -1366567793, 1855931366, -1746478612}, 8 - TextUtils.indexOf("", "", 0, 0), objArr4);
                    str = (String) objArr4[0];
                }
                obj2 = str.intern();
            }
            StringBuilder sb2 = new StringBuilder(obj);
            sb2.reverse();
            StringBuilder values2 = values(num, obj2, sb2.toString());
            int length = values2.length();
            if (length > 4) {
                values2.delete(4, length);
            } else {
                while (true) {
                    if (length < 4) {
                        c11 = 'B';
                    } else {
                        c11 = 27;
                    }
                    if (c11 != 27) {
                        length++;
                        values2.append('1');
                        int i13 = AFLogger + 105;
                        afRDLog = i13 % 128;
                        int i14 = i13 % 2;
                    }
                }
                Object[] objArr5 = new Object[1];
                values(new int[]{286797583, -1238098238}, 3 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr5);
                values2.insert(0, ((String) objArr5[0]).intern());
                return values2.toString();
            }
            Object[] objArr52 = new Object[1];
            values(new int[]{286797583, -1238098238}, 3 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr52);
            values2.insert(0, ((String) objArr52[0]).intern());
            return values2.toString();
        } catch (Exception e10) {
            Object[] objArr6 = new Object[1];
            values(new int[]{-982144026, 1678373514, 1265626803, 2022541988, -354168722, 1318072549, 878505118, -2063134573, 1415674266, -915597971, -147710951, 1352122171, -1871556750, 1801886252, -1718009454, -1816695959, 1175799986, 314564433, 65818694, -1424747630}, MotionEvent.axisFromString("") + 41, objArr6);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr6[0]).intern(), e10);
            StringBuilder sb3 = new StringBuilder();
            Object[] objArr7 = new Object[1];
            AFKeystoreWrapper(-47 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (byte) (-(SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))), 1712897037 - View.MeasureSpec.makeMeasureSpec(0, 0), (short) (-1 - ExpandableListView.getPackedPositionChild(0)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 912777110, objArr7);
            sb3.append(((String) objArr7[0]).intern());
            sb3.append(e10);
            AFLogger.afRDLog(sb3.toString());
            Object[] objArr8 = new Object[1];
            values(new int[]{462352187, 658391876, 1905072407, -98840675}, 7 - (ViewConfiguration.getEdgeSlop() >> 16), objArr8);
            return ((String) objArr8[0]).intern();
        }
    }

    static void AFInAppEventType() {
        AFInAppEventParameterName = 912777121;
        AFKeystoreWrapper = 90;
        valueOf = -1712896935;
        afErrorLog = new byte[]{126, 113, -112, 124, 115, ISOFileInfo.PROP_INFO, 121, -120, 104, -124, 120, Ascii.EM, 51, 0, -7, 10, -5, -12, -3, Ascii.DC4, -20, -70, 71, 11, -12, 13, -88, 88, -21, 5, ISO7816.INS_READ_BINARY_STAMPED, 69, -2, 5, ISO7816.INS_READ_BINARY_STAMPED, 70, 6, -6, 10, -20, 16, -14, 8, -10, 1, -72, 67, 0, 6, -4, -9, 4, 79, -83, -93, ISOFileInfo.FCP_BYTE, -69, 75, 71, -86, ISOFileInfo.AB, 102, -65, -65, -73, -67, 60, -59, -57, 39, -102, 118, -51, 54, ISOFileInfo.FCI_EXT, 117, 53, -55, 57, -33, 35, -63, 59, -59, ISO7816.INS_INCREASE, ISOFileInfo.SECURITY_ATTR_EXP, ISO7816.INS_MANAGE_CHANNEL, 51, 53, -49, -60, 55, ISOFileInfo.LCS_BYTE, 119, 60, -59, -57, -57, -24, 16, 46, -61, ISO7816.INS_INCREASE, 55, 29, 46, -41, ISO7816.INS_CHANGE_CHV, -43, ISO7816.INS_PUT_DATA, -45, 58, ISO7816.INS_ENVELOPE, -108, 105, 37, ISO7816.INS_PUT_DATA, 35, -122, 106, 33, ISO7816.INS_LOAD_KEY_FILE, ISO7816.INS_PUT_DATA, 58, ISOFileInfo.FCI_EXT, 107, ISO7816.INS_WRITE_BINARY, 43, -102, 104, 40, -44, ISO7816.INS_CHANGE_CHV, ISO7816.INS_ENVELOPE, 62, ISO7816.INS_UPDATE_RECORD, 38, ISO7816.INS_LOAD_KEY_FILE, 47, -106, 109, 46, 40, ISO7816.INS_WRITE_RECORD, -39, ISO7816.INS_PSO, 122, 124, ISOFileInfo.FILE_IDENTIFIER, ISO7816.INS_READ_BINARY2, 72, ISOFileInfo.PROP_INFO, -88, 73, ISOFileInfo.DATA_BYTES2, -126, 120, ISO7816.INS_READ_RECORD_STAMPED, 121, ISOFileInfo.DATA_BYTES2, 126, 124, -126, 78, 79, 72, PSSSigner.TRAILER_IMPLICIT, 72, ISO7816.INS_READ_BINARY_STAMPED, 85, -73, ISO7816.INS_READ_RECORD_STAMPED, PSSSigner.TRAILER_IMPLICIT, SignedBytes.MAX_POWER_OF_TWO, ISO7816.INS_READ_BINARY2, -94, 78, ISOFileInfo.A5, 113, 78, -73, ISO7816.INS_REHABILITATE_CHV, ISOFileInfo.A0, ISO7816.INS_READ_RECORD2, -126, 11, -73, -72, SignedBytes.MAX_POWER_OF_TWO, -73, ISO7816.INS_READ_BINARY_STAMPED, ISOFileInfo.LCS_BYTE, 123, 74, 75, 76, -65, 71, PSSSigner.TRAILER_IMPLICIT, -102, -108, 104, 122, -122, ISOFileInfo.FMD_BYTE, -100, 106, 97, -104, -87, -105, 29, 2, ISO7816.INS_PUT_DATA, ISO7816.INS_CHANGE_CHV, -39, -44, -100, ISOFileInfo.FCP_BYTE, 41, ISO7816.INS_WRITE_BINARY, ISO7816.INS_WRITE_RECORD, ISO7816.INS_WRITE_RECORD, -3, 5, 59, ISO7816.INS_UPDATE_BINARY, 39, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        afInfoLog = new int[]{-138260034, 1216848914, 1944909830, -506232433, 1668678688, 1840833731, -944318596, -1194311422, 1611362629, -1078355134, 1955237511, -1091439901, 1468514936, 84206334, -1660435011, -134512221, -1941915498, -344808239};
    }

    private static void AFKeystoreWrapper(int i10, byte b10, int i11, short s10, int i12, Object[] objArr) {
        boolean z10;
        String obj;
        int i13;
        synchronized (AFg1kSDK.AFInAppEventType) {
            StringBuilder sb2 = new StringBuilder();
            int i14 = AFKeystoreWrapper;
            int i15 = i10 + i14;
            if (i15 == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                byte[] bArr = afErrorLog;
                if (bArr != null) {
                    i15 = (byte) (bArr[AFInAppEventParameterName + i12] + i14);
                } else {
                    i15 = (short) (afDebugLog[AFInAppEventParameterName + i12] + i14);
                }
            }
            if (i15 > 0) {
                int i16 = ((i12 + i15) - 2) + AFInAppEventParameterName;
                if (z10) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                AFg1kSDK.valueOf = i16 + i13;
                char c10 = (char) (i11 + valueOf);
                AFg1kSDK.AFInAppEventParameterName = c10;
                sb2.append(c10);
                AFg1kSDK.AFKeystoreWrapper = AFg1kSDK.AFInAppEventParameterName;
                AFg1kSDK.values = 1;
                while (AFg1kSDK.values < i15) {
                    byte[] bArr2 = afErrorLog;
                    if (bArr2 != null) {
                        int i17 = AFg1kSDK.valueOf;
                        AFg1kSDK.valueOf = i17 - 1;
                        AFg1kSDK.AFInAppEventParameterName = (char) (AFg1kSDK.AFKeystoreWrapper + (((byte) (bArr2[i17] + s10)) ^ b10));
                    } else {
                        short[] sArr = afDebugLog;
                        int i18 = AFg1kSDK.valueOf;
                        AFg1kSDK.valueOf = i18 - 1;
                        AFg1kSDK.AFInAppEventParameterName = (char) (AFg1kSDK.AFKeystoreWrapper + (((short) (sArr[i18] + s10)) ^ b10));
                    }
                    sb2.append(AFg1kSDK.AFInAppEventParameterName);
                    AFg1kSDK.AFKeystoreWrapper = AFg1kSDK.AFInAppEventParameterName;
                    AFg1kSDK.values++;
                }
            }
            obj = sb2.toString();
        }
        objArr[0] = obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x043a A[Catch:{ Exception -> 0x0473 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String valueOf() {
        /*
            r31 = this;
            r1 = r31
            java.lang.String r2 = ""
            r3 = 1712897033(0x6618bc09, float:1.8031709E23)
            r5 = 1712897037(0x6618bc0d, float:1.8031716E23)
            r7 = 3
            r8 = 4
            r9 = 8
            r10 = 48
            r11 = 2
            r12 = 0
            r14 = 16
            r15 = 1
            r4 = 0
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.AFInAppEventType     // Catch:{ Exception -> 0x011b }
            int r16 = android.graphics.Color.alpha(r4)     // Catch:{ Exception -> 0x011b }
            int r17 = -78 - r16
            int r16 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ Exception -> 0x011b }
            int r16 = r16 >> 8
            int r9 = 125 - r16
            byte r9 = (byte) r9     // Catch:{ Exception -> 0x011b }
            int r16 = android.text.TextUtils.indexOf(r2, r10, r4, r4)     // Catch:{ Exception -> 0x011b }
            int r19 = r16 + r3
            int r16 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ Exception -> 0x011b }
            int r3 = r16 >> 16
            short r3 = (short) r3     // Catch:{ Exception -> 0x011b }
            r16 = -912777121(0xffffffffc998205f, float:-1246219.9)
            int r18 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ Exception -> 0x011b }
            int r21 = r16 - r18
            java.lang.Object[] r6 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x011b }
            r18 = r9
            r20 = r3
            r22 = r6
            AFKeystoreWrapper(r17, r18, r19, r20, r21, r22)     // Catch:{ Exception -> 0x011b }
            r3 = r6[r4]     // Catch:{ Exception -> 0x011b }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x011b }
            java.lang.String r3 = r3.intern()     // Catch:{ Exception -> 0x011b }
            java.lang.Object r0 = r0.get(r3)     // Catch:{ Exception -> 0x011b }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x011b }
            java.util.Map<java.lang.String, java.lang.Object> r3 = r1.AFInAppEventType     // Catch:{ Exception -> 0x011b }
            int r6 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ Exception -> 0x011b }
            int r6 = r6 >> r14
            int r17 = r6 + -75
            int r6 = android.widget.ExpandableListView.getPackedPositionType(r12)     // Catch:{ Exception -> 0x011b }
            int r6 = -66 - r6
            byte r6 = (byte) r6     // Catch:{ Exception -> 0x011b }
            int r9 = android.text.TextUtils.getOffsetBefore(r2, r4)     // Catch:{ Exception -> 0x011b }
            int r19 = r5 - r9
            int r9 = android.graphics.Color.red(r4)     // Catch:{ Exception -> 0x011b }
            short r9 = (short) r9     // Catch:{ Exception -> 0x011b }
            r18 = -912777070(0xffffffffc9982092, float:-1246226.2)
            int r20 = android.text.TextUtils.indexOf(r2, r10, r4, r4)     // Catch:{ Exception -> 0x011b }
            int r21 = r18 - r20
            java.lang.Object[] r5 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x011b }
            r18 = r6
            r20 = r9
            r22 = r5
            AFKeystoreWrapper(r17, r18, r19, r20, r21, r22)     // Catch:{ Exception -> 0x011b }
            r5 = r5[r4]     // Catch:{ Exception -> 0x011b }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x011b }
            java.lang.String r5 = r5.intern()     // Catch:{ Exception -> 0x011b }
            java.lang.Object r3 = r3.get(r5)     // Catch:{ Exception -> 0x011b }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x011b }
            int[] r5 = new int[r8]     // Catch:{ Exception -> 0x011b }
            r6 = 1470715054(0x57a954ae, float:3.72362323E14)
            r5[r4] = r6     // Catch:{ Exception -> 0x011b }
            r6 = 1780115444(0x6a1a67f4, float:4.666637E25)
            r5[r15] = r6     // Catch:{ Exception -> 0x011b }
            r6 = -1541759909(0xffffffffa41a9c5b, float:-3.3525865E-17)
            r5[r11] = r6     // Catch:{ Exception -> 0x011b }
            r6 = -1561047222(0xffffffffa2f44f4a, float:-6.6220283E-18)
            r5[r7] = r6     // Catch:{ Exception -> 0x011b }
            int r6 = android.text.TextUtils.lastIndexOf(r2, r10)     // Catch:{ Exception -> 0x011b }
            int r6 = 5 - r6
            java.lang.Object[] r9 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x011b }
            values(r5, r6, r9)     // Catch:{ Exception -> 0x011b }
            r5 = r9[r4]     // Catch:{ Exception -> 0x011b }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x011b }
            java.lang.String r5 = r5.intern()     // Catch:{ Exception -> 0x011b }
            int[] r6 = new int[r8]     // Catch:{ Exception -> 0x011b }
            r9 = 1390352861(0x52df19dd, float:4.7910581E11)
            r6[r4] = r9     // Catch:{ Exception -> 0x011b }
            r9 = 399986251(0x17d74e4b, float:1.3913813E-24)
            r6[r15] = r9     // Catch:{ Exception -> 0x011b }
            r9 = -1076737719(0xffffffffbfd24949, float:-1.6428615)
            r6[r11] = r9     // Catch:{ Exception -> 0x011b }
            r9 = -433200616(0xffffffffe62de218, float:-2.0528502E23)
            r6[r7] = r9     // Catch:{ Exception -> 0x011b }
            long r17 = android.os.SystemClock.uptimeMillis()     // Catch:{ Exception -> 0x011b }
            int r9 = (r17 > r12 ? 1 : (r17 == r12 ? 0 : -1))
            int r9 = 6 - r9
            java.lang.Object[] r7 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x011b }
            values(r6, r9, r7)     // Catch:{ Exception -> 0x011b }
            r6 = r7[r4]     // Catch:{ Exception -> 0x011b }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x011b }
            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x011b }
            java.lang.String r5 = r5.replaceAll(r6, r2)     // Catch:{ Exception -> 0x011b }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x011b }
            r6.<init>()     // Catch:{ Exception -> 0x011b }
            r6.append(r0)     // Catch:{ Exception -> 0x011b }
            r6.append(r3)     // Catch:{ Exception -> 0x011b }
            r6.append(r5)     // Catch:{ Exception -> 0x011b }
            java.lang.String r0 = r6.toString()     // Catch:{ Exception -> 0x011b }
            java.lang.String r0 = com.appsflyer.internal.AFc1rSDK.values((java.lang.String) r0)     // Catch:{ Exception -> 0x011b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x011b }
            r3.<init>()     // Catch:{ Exception -> 0x011b }
            r3.append(r2)     // Catch:{ Exception -> 0x011b }
            java.lang.String r0 = r0.substring(r4, r14)     // Catch:{ Exception -> 0x011b }
            r3.append(r0)     // Catch:{ Exception -> 0x011b }
            java.lang.String r0 = r3.toString()     // Catch:{ Exception -> 0x011b }
            goto L_0x01f8
        L_0x011b:
            r0 = move-exception
            long r5 = android.widget.ExpandableListView.getPackedPositionForGroup(r4)
            int r3 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            int r25 = -52 - r3
            long r5 = android.os.SystemClock.currentThreadTimeMillis()
            r18 = -1
            int r3 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            int r3 = -51 - r3
            byte r3 = (byte) r3
            int r5 = android.view.ViewConfiguration.getPressedStateDuration()
            int r5 = r5 >> r14
            r6 = 1712897038(0x6618bc0e, float:1.8031718E23)
            int r27 = r5 + r6
            int r5 = android.view.ViewConfiguration.getLongPressTimeout()
            int r5 = r5 >> r14
            short r5 = (short) r5
            r6 = -912777055(0xffffffffc99820a1, float:-1246228.1)
            int r7 = android.view.ViewConfiguration.getPressedStateDuration()
            int r7 = r7 >> r14
            int r29 = r7 + r6
            java.lang.Object[] r6 = new java.lang.Object[r15]
            r26 = r3
            r28 = r5
            r30 = r6
            AFKeystoreWrapper(r25, r26, r27, r28, r29, r30)
            r3 = r6[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r3, r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r5 = android.view.KeyEvent.keyCodeFromString(r2)
            int r25 = r5 + -46
            int r5 = android.view.View.MeasureSpec.getMode(r4)
            int r5 = r5 + -47
            byte r5 = (byte) r5
            int r6 = android.view.KeyEvent.getMaxKeyCode()
            int r6 = r6 >> r14
            r7 = 1712897037(0x6618bc0d, float:1.8031716E23)
            int r27 = r7 - r6
            int r6 = android.os.Process.myPid()
            int r6 = r6 >> 22
            short r6 = (short) r6
            int r7 = android.view.View.combineMeasuredStates(r4, r4)
            r9 = -912777018(0xffffffffc99820c6, float:-1246232.8)
            int r29 = r7 + r9
            java.lang.Object[] r7 = new java.lang.Object[r15]
            r26 = r5
            r28 = r6
            r30 = r7
            AFKeystoreWrapper(r25, r26, r27, r28, r29, r30)
            r5 = r7[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            r3.append(r5)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.appsflyer.AFLogger.afRDLog(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            int r3 = android.os.Process.getThreadPriority(r4)
            int r3 = r3 + 20
            int r3 = r3 >> 6
            int r24 = -72 - r3
            int r3 = android.view.View.getDefaultSize(r4, r4)
            int r3 = 125 - r3
            byte r3 = (byte) r3
            int r5 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r5 = r5 >> r14
            r6 = 1712897033(0x6618bc09, float:1.8031709E23)
            int r26 = r6 - r5
            char r5 = android.text.AndroidCharacter.getMirror(r10)
            int r5 = 48 - r5
            short r5 = (short) r5
            r6 = -912776974(0xffffffffc99820f2, float:-1246238.2)
            int r7 = android.os.Process.getGidForName(r2)
            int r28 = r7 + r6
            java.lang.Object[] r6 = new java.lang.Object[r15]
            r25 = r3
            r27 = r5
            r29 = r6
            AFKeystoreWrapper(r24, r25, r26, r27, r28, r29)
            r3 = r6[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
        L_0x01f8:
            r3 = r0
            r6 = 0
            android.content.Context r0 = r1.values     // Catch:{ Exception -> 0x0473 }
            r7 = 0
            android.content.IntentFilter r9 = new android.content.IntentFilter     // Catch:{ Exception -> 0x0473 }
            int r18 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ Exception -> 0x0473 }
            int r18 = r18 >> 16
            int r23 = -53 - r18
            int r18 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ Exception -> 0x0473 }
            int r18 = r18 >> 16
            int r5 = r18 + -79
            byte r5 = (byte) r5     // Catch:{ Exception -> 0x0473 }
            r18 = 1712897032(0x6618bc08, float:1.8031707E23)
            int r20 = android.graphics.Color.blue(r4)     // Catch:{ Exception -> 0x0473 }
            int r25 = r18 - r20
            int r10 = android.view.KeyEvent.getDeadChar(r4, r4)     // Catch:{ Exception -> 0x0473 }
            short r10 = (short) r10     // Catch:{ Exception -> 0x0473 }
            r20 = -912776957(0xffffffffc9982103, float:-1246240.4)
            long r21 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x0473 }
            int r24 = (r21 > r12 ? 1 : (r21 == r12 ? 0 : -1))
            int r27 = r20 - r24
            java.lang.Object[] r8 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x0473 }
            r24 = r5
            r26 = r10
            r28 = r8
            AFKeystoreWrapper(r23, r24, r25, r26, r27, r28)     // Catch:{ Exception -> 0x0473 }
            r5 = r8[r4]     // Catch:{ Exception -> 0x0473 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0473 }
            java.lang.String r5 = r5.intern()     // Catch:{ Exception -> 0x0473 }
            r9.<init>(r5)     // Catch:{ Exception -> 0x0473 }
            android.content.Intent r0 = r0.registerReceiver(r7, r9)     // Catch:{ Exception -> 0x0473 }
            if (r0 == 0) goto L_0x0247
            r5 = 0
            goto L_0x0248
        L_0x0247:
            r5 = 1
        L_0x0248:
            if (r5 == 0) goto L_0x0256
            r0 = -2700(0xfffffffffffff574, float:NaN)
            int r5 = afRDLog
            int r5 = r5 + 101
            int r7 = r5 % 128
            AFLogger = r7
            int r5 = r5 % r11
            goto L_0x02a3
        L_0x0256:
            int r5 = afRDLog
            int r5 = r5 + 99
            int r7 = r5 % 128
            AFLogger = r7
            int r5 = r5 % r11
            long r7 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ Exception -> 0x0473 }
            int r5 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            int r23 = r5 + -80
            int r5 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ Exception -> 0x0473 }
            int r5 = r5 >> r14
            int r5 = 105 - r5
            byte r5 = (byte) r5     // Catch:{ Exception -> 0x0473 }
            r7 = 1712897051(0x6618bc1b, float:1.8031741E23)
            float r8 = android.util.TypedValue.complexToFraction(r4, r6, r6)     // Catch:{ Exception -> 0x0473 }
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            int r25 = r7 - r8
            int r7 = android.view.KeyEvent.getDeadChar(r4, r4)     // Catch:{ Exception -> 0x0473 }
            short r7 = (short) r7     // Catch:{ Exception -> 0x0473 }
            r8 = -912776922(0xffffffffc9982126, float:-1246244.8)
            float r9 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ Exception -> 0x0473 }
            int r9 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            int r27 = r9 + r8
            java.lang.Object[] r8 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x0473 }
            r24 = r5
            r26 = r7
            r28 = r8
            AFKeystoreWrapper(r23, r24, r25, r26, r27, r28)     // Catch:{ Exception -> 0x0473 }
            r5 = r8[r4]     // Catch:{ Exception -> 0x0473 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0473 }
            java.lang.String r5 = r5.intern()     // Catch:{ Exception -> 0x0473 }
            r7 = -2700(0xfffffffffffff574, float:NaN)
            int r0 = r0.getIntExtra(r5, r7)     // Catch:{ Exception -> 0x0473 }
        L_0x02a3:
            android.content.Context r5 = r1.values     // Catch:{ Exception -> 0x0473 }
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo()     // Catch:{ Exception -> 0x0473 }
            java.lang.String r5 = r5.nativeLibraryDir     // Catch:{ Exception -> 0x0473 }
            if (r5 == 0) goto L_0x02ff
            int r7 = AFLogger
            int r7 = r7 + 87
            int r8 = r7 % 128
            afRDLog = r8
            int r7 = r7 % r11
            int r7 = android.widget.ExpandableListView.getPackedPositionGroup(r12)     // Catch:{ Exception -> 0x0473 }
            int r23 = -87 - r7
            int r7 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ Exception -> 0x0473 }
            int r7 = r7 >> r14
            int r7 = 87 - r7
            byte r7 = (byte) r7     // Catch:{ Exception -> 0x0473 }
            r8 = 1712897055(0x6618bc1f, float:1.8031748E23)
            int r9 = android.view.View.MeasureSpec.getMode(r4)     // Catch:{ Exception -> 0x0473 }
            int r25 = r8 - r9
            long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r4)     // Catch:{ Exception -> 0x0473 }
            int r10 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            short r8 = (short) r10     // Catch:{ Exception -> 0x0473 }
            r9 = -912776912(0xffffffffc9982130, float:-1246246.0)
            int r10 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ Exception -> 0x0473 }
            int r10 = r10 >> r14
            int r27 = r9 - r10
            java.lang.Object[] r9 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x0473 }
            r24 = r7
            r26 = r8
            r28 = r9
            AFKeystoreWrapper(r23, r24, r25, r26, r27, r28)     // Catch:{ Exception -> 0x0473 }
            r7 = r9[r4]     // Catch:{ Exception -> 0x0473 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0473 }
            java.lang.String r7 = r7.intern()     // Catch:{ Exception -> 0x0473 }
            boolean r5 = r5.contains(r7)     // Catch:{ Exception -> 0x0473 }
            if (r5 == 0) goto L_0x02f9
            r5 = 1
            goto L_0x02fa
        L_0x02f9:
            r5 = 0
        L_0x02fa:
            if (r5 == r15) goto L_0x02fd
            goto L_0x02ff
        L_0x02fd:
            r5 = 1
            goto L_0x0300
        L_0x02ff:
            r5 = 0
        L_0x0300:
            android.content.Context r7 = r1.values     // Catch:{ Exception -> 0x0473 }
            r8 = 4
            int[] r8 = new int[r8]     // Catch:{ Exception -> 0x0473 }
            r9 = -99339097(0xfffffffffa1434a7, float:-1.9238196E35)
            r8[r4] = r9     // Catch:{ Exception -> 0x0473 }
            r9 = -560399268(0xffffffffde98fc5c, float:-5.5118936E18)
            r8[r15] = r9     // Catch:{ Exception -> 0x0473 }
            r9 = 309499113(0x127294e9, float:7.654528E-28)
            r8[r11] = r9     // Catch:{ Exception -> 0x0473 }
            r9 = 1786802753(0x6a807241, float:7.764103E25)
            r10 = 3
            r8[r10] = r9     // Catch:{ Exception -> 0x0473 }
            int r9 = android.text.TextUtils.getOffsetAfter(r2, r4)     // Catch:{ Exception -> 0x0473 }
            int r9 = 6 - r9
            java.lang.Object[] r10 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x0473 }
            values(r8, r9, r10)     // Catch:{ Exception -> 0x0473 }
            r8 = r10[r4]     // Catch:{ Exception -> 0x0473 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x0473 }
            java.lang.String r8 = r8.intern()     // Catch:{ Exception -> 0x0473 }
            java.lang.Object r7 = r7.getSystemService(r8)     // Catch:{ Exception -> 0x0473 }
            android.hardware.SensorManager r7 = (android.hardware.SensorManager) r7     // Catch:{ Exception -> 0x0473 }
            r8 = -1
            java.util.List r7 = r7.getSensorList(r8)     // Catch:{ Exception -> 0x0473 }
            int r7 = r7.size()     // Catch:{ Exception -> 0x0473 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0473 }
            r8.<init>()     // Catch:{ Exception -> 0x0473 }
            int[] r9 = new int[r11]     // Catch:{ Exception -> 0x0473 }
            r10 = -494729733(0xffffffffe28305fb, float:-1.2084772E21)
            r9[r4] = r10     // Catch:{ Exception -> 0x0473 }
            r10 = -127756901(0xfffffffff862959b, float:-1.838271E34)
            r9[r15] = r10     // Catch:{ Exception -> 0x0473 }
            long r20 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)     // Catch:{ Exception -> 0x0473 }
            int r10 = (r20 > r12 ? 1 : (r20 == r12 ? 0 : -1))
            int r10 = -r10
            java.lang.Object[] r6 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x0473 }
            values(r9, r10, r6)     // Catch:{ Exception -> 0x0473 }
            r6 = r6[r4]     // Catch:{ Exception -> 0x0473 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0473 }
            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x0473 }
            r8.append(r6)     // Catch:{ Exception -> 0x0473 }
            r8.append(r0)     // Catch:{ Exception -> 0x0473 }
            int r0 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ Exception -> 0x0473 }
            r6 = 8
            int r0 = r0 >> r6
            int r23 = -88 - r0
            long r9 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x0473 }
            int r0 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            int r0 = 80 - r0
            byte r0 = (byte) r0     // Catch:{ Exception -> 0x0473 }
            r6 = 1712896973(0x6618bbcd, float:1.80316E23)
            int r9 = android.os.Process.myTid()     // Catch:{ Exception -> 0x0473 }
            int r9 = r9 >> 22
            int r25 = r6 - r9
            int r6 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ Exception -> 0x0473 }
            int r6 = r6 >> r14
            short r6 = (short) r6     // Catch:{ Exception -> 0x0473 }
            r9 = -912776910(0xffffffffc9982132, float:-1246246.2)
            int r10 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ Exception -> 0x0473 }
            int r10 = r10 >> r14
            int r27 = r9 - r10
            java.lang.Object[] r9 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x0473 }
            r24 = r0
            r26 = r6
            r28 = r9
            AFKeystoreWrapper(r23, r24, r25, r26, r27, r28)     // Catch:{ Exception -> 0x0473 }
            r0 = r9[r4]     // Catch:{ Exception -> 0x0473 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0473 }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x0473 }
            r8.append(r0)     // Catch:{ Exception -> 0x0473 }
            r8.append(r5)     // Catch:{ Exception -> 0x0473 }
            int[] r0 = new int[r11]     // Catch:{ Exception -> 0x0473 }
            r5 = 1822396812(0x6c9f918c, float:1.5432522E27)
            r0[r4] = r5     // Catch:{ Exception -> 0x0473 }
            r5 = 644486587(0x266a15bb, float:8.121451E-16)
            r0[r15] = r5     // Catch:{ Exception -> 0x0473 }
            int r5 = android.view.KeyEvent.getDeadChar(r4, r4)     // Catch:{ Exception -> 0x0473 }
            int r5 = 2 - r5
            java.lang.Object[] r6 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x0473 }
            values(r0, r5, r6)     // Catch:{ Exception -> 0x0473 }
            r0 = r6[r4]     // Catch:{ Exception -> 0x0473 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0473 }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x0473 }
            r8.append(r0)     // Catch:{ Exception -> 0x0473 }
            r8.append(r7)     // Catch:{ Exception -> 0x0473 }
            int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ Exception -> 0x0473 }
            int r0 = r0 >> r14
            int r23 = r0 + -88
            r5 = 48
            char r0 = android.text.AndroidCharacter.getMirror(r5)     // Catch:{ Exception -> 0x0473 }
            int r0 = r0 + 24
            byte r0 = (byte) r0     // Catch:{ Exception -> 0x0473 }
            r5 = 1712896972(0x6618bbcc, float:1.8031599E23)
            float r6 = android.media.AudioTrack.getMaxVolume()     // Catch:{ Exception -> 0x0473 }
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            int r25 = r6 + r5
            int r5 = android.text.TextUtils.indexOf(r2, r2, r4)     // Catch:{ Exception -> 0x0473 }
            short r5 = (short) r5     // Catch:{ Exception -> 0x0473 }
            long r6 = android.os.SystemClock.uptimeMillis()     // Catch:{ Exception -> 0x0473 }
            int r9 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            r6 = -912776908(0xffffffffc9982134, float:-1246246.5)
            int r27 = r6 - r9
            java.lang.Object[] r6 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x0473 }
            r24 = r0
            r26 = r5
            r28 = r6
            AFKeystoreWrapper(r23, r24, r25, r26, r27, r28)     // Catch:{ Exception -> 0x0473 }
            r0 = r6[r4]     // Catch:{ Exception -> 0x0473 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0473 }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x0473 }
            r8.append(r0)     // Catch:{ Exception -> 0x0473 }
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.AFInAppEventType     // Catch:{ Exception -> 0x0473 }
            int r0 = r0.size()     // Catch:{ Exception -> 0x0473 }
            r8.append(r0)     // Catch:{ Exception -> 0x0473 }
            java.lang.String r0 = r8.toString()     // Catch:{ Exception -> 0x0473 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0473 }
            r5.<init>()     // Catch:{ Exception -> 0x0473 }
            r5.append(r3)     // Catch:{ Exception -> 0x0473 }
            byte[] r0 = com.appsflyer.internal.AFb1dSDK.AFa1wSDK.values(r0)     // Catch:{ Exception -> 0x0473 }
            byte[] r0 = com.appsflyer.internal.AFb1dSDK.AFa1wSDK.AFInAppEventType(r0)     // Catch:{ Exception -> 0x0473 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0473 }
            r6.<init>()     // Catch:{ Exception -> 0x0473 }
            int r7 = r0.length     // Catch:{ Exception -> 0x0473 }
            r8 = 0
        L_0x0438:
            if (r8 >= r7) goto L_0x0466
            byte r9 = r0[r8]     // Catch:{ Exception -> 0x0473 }
            java.lang.String r9 = java.lang.Integer.toHexString(r9)     // Catch:{ Exception -> 0x0473 }
            int r10 = r9.length()     // Catch:{ Exception -> 0x0473 }
            if (r10 != r15) goto L_0x0449
            r10 = 91
            goto L_0x044b
        L_0x0449:
            r10 = 84
        L_0x044b:
            r15 = 91
            if (r10 == r15) goto L_0x0450
            goto L_0x045f
        L_0x0450:
            int r10 = AFLogger
            int r10 = r10 + 107
            int r15 = r10 % 128
            afRDLog = r15
            int r10 = r10 % r11
            java.lang.String r10 = "0"
            java.lang.String r9 = r10.concat(r9)     // Catch:{ Exception -> 0x0473 }
        L_0x045f:
            r6.append(r9)     // Catch:{ Exception -> 0x0473 }
            int r8 = r8 + 1
            r15 = 1
            goto L_0x0438
        L_0x0466:
            java.lang.String r0 = r6.toString()     // Catch:{ Exception -> 0x0473 }
            r5.append(r0)     // Catch:{ Exception -> 0x0473 }
            java.lang.String r0 = r5.toString()     // Catch:{ Exception -> 0x0473 }
            goto L_0x0523
        L_0x0473:
            r0 = move-exception
            int r5 = android.widget.ExpandableListView.getPackedPositionType(r12)
            int r6 = r5 + -74
            r5 = 0
            float r7 = android.graphics.PointF.length(r5, r5)
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            int r7 = -39 - r7
            byte r7 = (byte) r7
            int r8 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r8 = r8 >> r14
            r9 = 1712897038(0x6618bc0e, float:1.8031718E23)
            int r8 = r8 + r9
            int r2 = android.text.TextUtils.indexOf(r2, r2, r4, r4)
            short r9 = (short) r2
            float r2 = android.util.TypedValue.complexToFloat(r4)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r5 = -912776908(0xffffffffc9982134, float:-1246246.5)
            int r10 = r5 - r2
            r2 = 1
            java.lang.Object[] r5 = new java.lang.Object[r2]
            r11 = r5
            AFKeystoreWrapper(r6, r7, r8, r9, r10, r11)
            r2 = r5[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r2, r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r5 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r5 = r5 >> 24
            int r6 = r5 + -46
            int r5 = android.graphics.Color.argb(r4, r4, r4, r4)
            int r5 = r5 + -47
            byte r7 = (byte) r5
            r5 = 1712897036(0x6618bc0c, float:1.8031714E23)
            long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r10 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            int r8 = r10 + r5
            int r5 = android.os.Process.myTid()
            int r5 = r5 >> 22
            short r9 = (short) r5
            int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r5 = r5 >> r14
            r10 = -912777018(0xffffffffc99820c6, float:-1246232.8)
            int r10 = r10 - r5
            r5 = 1
            java.lang.Object[] r12 = new java.lang.Object[r5]
            r11 = r12
            AFKeystoreWrapper(r6, r7, r8, r9, r10, r11)
            r5 = r12[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            r2.append(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.appsflyer.AFLogger.afRDLog(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            r2 = 8
            int[] r2 = new int[r2]
            r2 = {1351902497, 847122301, -1045164080, 1301165386, 577286237, 1897103366, 896775105, 1014164666} // fill-array
            int r3 = android.view.View.combineMeasuredStates(r4, r4)
            int r14 = r14 - r3
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            values(r2, r14, r3)
            r2 = r3[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
        L_0x0523:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1dSDK.valueOf():java.lang.String");
    }

    private static StringBuilder values(@NonNull String... strArr) throws Exception {
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        int i10 = afRDLog + 61;
        AFLogger = i10 % 128;
        int i11 = i10 % 2;
        for (int i12 = 0; i12 < 3; i12++) {
            arrayList.add(Integer.valueOf(strArr[i12].length()));
        }
        Collections.sort(arrayList);
        int intValue = ((Integer) arrayList.get(0)).intValue();
        StringBuilder sb2 = new StringBuilder();
        for (int i13 = 0; i13 < intValue; i13++) {
            int i14 = afRDLog + 43;
            AFLogger = i14 % 128;
            int i15 = i14 % 2;
            Integer num = null;
            int i16 = 0;
            while (true) {
                boolean z10 = true;
                if (i16 >= 3) {
                    break;
                }
                char charAt = strArr[i16].charAt(i13);
                if (num != null) {
                    z10 = false;
                }
                if (!z10) {
                    charAt ^= num.intValue();
                }
                num = Integer.valueOf(charAt);
                i16++;
                int i17 = AFLogger + 123;
                afRDLog = i17 % 128;
                int i18 = i17 % 2;
            }
            sb2.append(Integer.toHexString(num.intValue()));
        }
        return sb2;
    }

    public static class AFa1wSDK {
        public final int AFInAppEventParameterName;
        public final long AFInAppEventType;
        public final String AFKeystoreWrapper;
        public final int valueOf;

        public AFa1wSDK() {
        }

        public AFa1wSDK(String str, int i10, int i11, long j10) {
            this.AFKeystoreWrapper = str;
            this.AFInAppEventParameterName = i10;
            this.valueOf = i11;
            this.AFInAppEventType = j10;
        }

        static byte[] AFInAppEventType(@NonNull byte[] bArr) throws Exception {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                bArr[i10] = (byte) (bArr[i10] ^ ((i10 % 2) + 42));
            }
            return bArr;
        }

        @NonNull
        static byte[] values(@NonNull String str) throws Exception {
            return str.getBytes(Charset.defaultCharset());
        }

        public final boolean equals(Object obj) {
            String str;
            if (this == obj) {
                return true;
            }
            if (obj != null && AFa1wSDK.class == obj.getClass()) {
                AFa1wSDK aFa1wSDK = (AFa1wSDK) obj;
                if (this.AFInAppEventParameterName == aFa1wSDK.AFInAppEventParameterName && this.valueOf == aFa1wSDK.valueOf && this.AFInAppEventType == aFa1wSDK.AFInAppEventType && (str = this.AFKeystoreWrapper) != null && str.equals(aFa1wSDK.AFKeystoreWrapper)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public final int hashCode() {
            int i10;
            String str = this.AFKeystoreWrapper;
            if (str != null) {
                i10 = str.hashCode();
            } else {
                i10 = 0;
            }
            return (((((i10 * 31) + this.AFInAppEventParameterName) * 31) + this.valueOf) * 31) + ((int) this.AFInAppEventType);
        }

        public final String AFInAppEventType() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sdk_ver", this.AFKeystoreWrapper);
                jSONObject.put("min", this.AFInAppEventParameterName);
                jSONObject.put("expire", this.valueOf);
                jSONObject.put("ttl", this.AFInAppEventType);
            } catch (JSONException unused) {
            }
            return jSONObject.toString();
        }
    }

    private static void values(int[] iArr, int i10, Object[] objArr) {
        String str;
        synchronized (AFg1jSDK.AFKeystoreWrapper) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[(iArr.length << 1)];
            int[] iArr2 = (int[]) afInfoLog.clone();
            AFg1jSDK.AFInAppEventParameterName = 0;
            while (true) {
                int i11 = AFg1jSDK.AFInAppEventParameterName;
                if (i11 < iArr.length) {
                    int i12 = iArr[i11];
                    char c10 = (char) (i12 >> 16);
                    cArr[0] = c10;
                    char c11 = (char) i12;
                    cArr[1] = c11;
                    char c12 = (char) (iArr[i11 + 1] >> 16);
                    cArr[2] = c12;
                    char c13 = (char) iArr[i11 + 1];
                    cArr[3] = c13;
                    AFg1jSDK.valueOf = (c10 << 16) + c11;
                    AFg1jSDK.values = (c12 << 16) + c13;
                    AFg1jSDK.AFInAppEventParameterName(iArr2);
                    for (int i13 = 0; i13 < 16; i13++) {
                        int i14 = AFg1jSDK.valueOf ^ iArr2[i13];
                        AFg1jSDK.valueOf = i14;
                        AFg1jSDK.values = AFg1jSDK.valueOf(i14) ^ AFg1jSDK.values;
                        int i15 = AFg1jSDK.valueOf;
                        AFg1jSDK.valueOf = AFg1jSDK.values;
                        AFg1jSDK.values = i15;
                    }
                    int i16 = AFg1jSDK.valueOf;
                    AFg1jSDK.valueOf = AFg1jSDK.values;
                    AFg1jSDK.values = i16;
                    AFg1jSDK.values = i16 ^ iArr2[16];
                    AFg1jSDK.valueOf ^= iArr2[17];
                    int i17 = AFg1jSDK.AFInAppEventParameterName;
                    int i18 = AFg1jSDK.valueOf;
                    cArr[0] = (char) (i18 >>> 16);
                    cArr[1] = (char) i18;
                    int i19 = AFg1jSDK.values;
                    cArr[2] = (char) (i19 >>> 16);
                    cArr[3] = (char) i19;
                    AFg1jSDK.AFInAppEventParameterName(iArr2);
                    int i20 = AFg1jSDK.AFInAppEventParameterName;
                    cArr2[i20 << 1] = cArr[0];
                    cArr2[(i20 << 1) + 1] = cArr[1];
                    cArr2[(i20 << 1) + 2] = cArr[2];
                    cArr2[(i20 << 1) + 3] = cArr[3];
                    AFg1jSDK.AFInAppEventParameterName = i20 + 2;
                } else {
                    str = new String(cArr2, 0, i10);
                }
            }
        }
        objArr[0] = str;
    }
}
