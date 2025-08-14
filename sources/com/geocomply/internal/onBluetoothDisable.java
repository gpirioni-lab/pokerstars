package com.geocomply.internal;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.geocomply.client.Error;
import com.geocomply.client.getCode;
import com.geocomply.core.values;
import com.geocomply.interfaces.ILogger;
import com.geocomply.internal.onBluetoothPermissionNotGranted;
import com.plaid.internal.f;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Observer;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

public final class onBluetoothDisable extends onBluetoothPermissionNotGranted {
    private static char CancelReason = '\u0000';
    private static int ClientDeviceConfigListenerNotFoundException = 1;
    private static int getCode;
    private static int put;
    private static char[] valueOf;
    private static long values;
    private Context BuildConfig;

    static {
        BuildConfig();
        Drawable.resolveOpacity(0, 0);
        ViewConfiguration.getFadingEdgeLength();
        int i10 = ClientDeviceConfigListenerNotFoundException + 11;
        put = i10 % 128;
        int i11 = i10 % 2;
    }

    public onBluetoothDisable(Context context, Observer observer) {
        super(observer);
        this.BuildConfig = context;
    }

    static void BuildConfig() {
        valueOf = new char[]{'y', 252, 267, 276, 269, 267, 233, 233, 267, 268, 273, 271, 270, 272, 268, 226, 226, 267, 274, 272, 272, 233, 225, 265, 265, 260, 226, 195, '9', 'I', 'I', 'k', 'l', 'q', 'o', 'n', 'i', 'k', 'I', 'G', 'n', 'G', 'B', 'b', 'j', 'j', Matrix.MATRIX_TYPE_ZERO, '\\', 'k', 't', 'm', '2', 'i', 'i', 'd', 'J', 177, 199, 194, 201, 206, 198, 197, 202, 203, 188, 189, 206, 199, 200, 206, 198, 182, 177, 141, 142, 195, 167, '}', 136, 156, 168, 174, 179, 183, 195, 167, '}', 136, 177, 198, 199, 205, 196, 179, 176, 141, 142, 195, 167, '}', 136, 175, 197, 197, 182, 176, 196, 206, 209, 185, 171, 141, 142, 195, 167, '}', 136, 170, 196, 198, 201, 199, 180, 175, 141, 142, 195, 167, '}', 136, 177, 203, 194, 196, 196, 179, 191, 208, 198, 200, 190, 188, 187, 179, 197, 197, 173, 170, 141, 142, 195, 167, '}', '!', 'T', 'j', 't', 'f', '@', 'P', 'q', 'i', 'l', 'q', 'n', '0', 'h', 'p', 'n', 'j', 'f', 'b', 'j', 'n', 'l', 'n', 'N', Matrix.MATRIX_TYPE_RANDOM_LT, 'n', 'q', 'n', 'T', 'O', 'e', 'd', 'i', 'r', 'l', 'l', 'X', 'I', 'T', 'M', '9', '2', '?', 128, 137, 143, '8', 'r', 'l', 'y', 240, 240, 243, 251, 249, 242, 250, 249, 243, 251, 249, 136, 272, 278, 285, 283, 283, 275, 268, 276, 276, 'v', 235, 240, 240, 232, 239, 247, 247, 249, 242, 233, 239, 242, 244, 251, 242, 243, 'N', 172, 178, 178, 175, 169, 172, 178, 180, 172, 172, 174, 167, ':', 'l', 'k', 'u', 'u', ':', 'p', 'm', 'q', 'p', 'n', 'l', 'n', ';', 'o', 'f', 'd', 'b', 'd', 'f', 'd', 'd', ')', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'T', 'V', ':', 't', 'm', Matrix.MATRIX_TYPE_ZERO, 'c', 'a', '\\', '^', ']', 'k', 'e', 'b', 'f', 'l', 'j', 'k', 'j', 'C', '0', 'H', Matrix.MATRIX_TYPE_RANDOM_LT, 'A', '-', 'H', '2', 'd', 'd', 'd', 'f', 'o', '7', 'q', '2', 'j', 't', 'v', 'i', 'f', 'n', 'l', 'n', 'k', 'd', 'i', 'n', 'n', 'i', ':', 't', 'r', 'j', 'i', 'k', 'n', 'i', 'i', 'q', 'i', 'g', 'j', 'g', 'a', 'i', 't', 's', 'a', 214, 236, 235, 240, 249, 243, 243, 223, 208, 219, 212, 192, 185, 211, 239, 247, 245, 241, 237, 233, 241, 245, 243, 245, 213, 218, 249, 243, '7', 'j', 'g', 'h', 'n', 's', 'i', 'j', 'n', 'l', 'n', 'G', '9', '\\', 'k', 't', 'o', 'f', 'd', 'l', 'P', '\'', '2', 'T', 'l', 'j', 'e', 'j', 'o', 'V', '-', 'M', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', '`', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'g', 'G', 'G', 'n', 'q', 'J', 'I', 'l', 'l', 'J', '9', 'S', 'O', 'O', 'a', 'i', 'g', 'h', 'l', ']', 'S', 'b', 'k', 'q', 'p', 'u', Matrix.MATRIX_TYPE_RANDOM_LT, 'C', 'j', 'p', 'I', '1', 'Y'};
        getCode = 0;
        CancelReason = 0;
        values = -5567953179180940887L;
    }

    private static String valueOf() {
        try {
            JSONStringer object = new JSONStringer().object();
            Object[] objArr = new Object[1];
            values("\u0000\u0001\u0000\u0000", new int[]{51, 4, 0, 3}, true, objArr);
            String jSONObject = new JSONObject(object.key(((String) objArr[0]).intern()).value((long) Error.NETWORK_CONNECTION.getCode()).endObject().toString()).toString();
            int i10 = put + 117;
            ClientDeviceConfigListenerNotFoundException = i10 % 128;
            if ((i10 % 2 == 0 ? 'b' : 6) != 'b') {
                return jSONObject;
            }
            throw null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public final void BuildConfig(String str, Map<String, String> map, String str2, String str3, onBluetoothPermissionNotGranted.values values2, isMyIpServiceRunning ismyipservicerunning, @NonNull ILogger iLogger) {
        if (this.BuildConfig != null) {
            if ((!values() ? ' ' : 27) == ' ') {
                int i10 = put + 11;
                ClientDeviceConfigListenerNotFoundException = i10 % 128;
                if (i10 % 2 != 0) {
                    setChanged();
                    notifyObservers(valueOf());
                    deleteObservers();
                } else {
                    setChanged();
                    notifyObservers(valueOf());
                    deleteObservers();
                    int i11 = 97 / 0;
                }
                int i12 = ClientDeviceConfigListenerNotFoundException + 69;
                put = i12 % 128;
                int i13 = i12 % 2;
                return;
            }
        }
        super.BuildConfig(str, map, str2, str3, values2, ismyipservicerunning, iLogger);
    }

    public final Object CancelReason(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String[] strArr) {
        char c10;
        char c11;
        String[] strArr2 = strArr;
        HashMap hashMap = new HashMap();
        Object[] objArr = new Object[1];
        values("\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{154, 12, 0, 1}, true, objArr);
        String intern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        values("\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", new int[]{f.SDK_ASSET_ILLUSTRATION_ETH_WITH_PLAID_VALUE, 30, 0, 0}, false, objArr2);
        hashMap.put(intern, ((String) objArr2[0]).intern());
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.object();
            Object[] objArr3 = new Object[1];
            values("\u0000\u0001\u0000\u0000", new int[]{196, 4, 58, 0}, true, objArr3);
            jSONStringer.key(((String) objArr3[0]).intern()).value(str2);
            Object[] objArr4 = new Object[1];
            values("\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001", new int[]{203, 12, 143, 9}, true, objArr4);
            jSONStringer.key(((String) objArr4[0]).intern()).value(str6);
            Object[] objArr5 = new Object[1];
            values("\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001", new int[]{215, 10, 171, 1}, false, objArr5);
            jSONStringer.key(((String) objArr5[0]).intern()).value(str12);
            Object[] objArr6 = new Object[1];
            BuildConfig((char) TextUtils.getOffsetBefore("", 0), "ஆᢐ", "솩瓩ꠕ늺", "觼瘪톭彨팻꿼⑄", MotionEvent.axisFromString("") - 1878292752, objArr6);
            jSONStringer.key(((String) objArr6[0]).intern()).value(str13);
            Object[] objArr7 = new Object[1];
            BuildConfig((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), "뽰瀬ቡ弇", "솩瓩ꠕ늺", "戄뼂逕䵲쏄䆩쮶︂", (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 1, objArr7);
            jSONStringer.key(((String) objArr7[0]).intern()).value(str14);
            Object[] objArr8 = new Object[1];
            BuildConfig((char) ('0' - AndroidCharacter.getMirror('0')), "湍恵蝯닲", "솩瓩ꠕ늺", "﹓겪䛚墴쓅", Color.rgb(0, 0, 0) + 1895459694, objArr8);
            jSONStringer.key(((String) objArr8[0]).intern()).value(str7);
            Object[] objArr9 = new Object[1];
            BuildConfig((char) Gravity.getAbsoluteGravity(0, 0), "ڠ᳛偡", "솩瓩ꠕ늺", "퉇⇰ꓪ杻뤪丢ꨎ蘠ꋩ?連⼿碸ᩦ᧏账㲥唭加곰ᡮ㽖", -1 - TextUtils.lastIndexOf("", '0'), objArr9);
            jSONStringer.key(((String) objArr9[0]).intern()).value(str8);
            Object[] objArr10 = new Object[1];
            values("\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000", new int[]{328, 18, 0, 0}, true, objArr10);
            jSONStringer.key(((String) objArr10[0]).intern()).value(str9);
            Object[] objArr11 = new Object[1];
            BuildConfig((char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "⁶ᤓ?፝", "솩瓩ꠕ늺", "ꃢ熣Ｏ໢ⵘ䪫", TextUtils.indexOf("", "", 0), objArr11);
            jSONStringer.key(((String) objArr11[0]).intern()).value(str3);
            Object[] objArr12 = new Object[1];
            BuildConfig((char) (55284 - TextUtils.getTrimmedLength("")), "떕ꝗ姗", "솩瓩ꠕ늺", "邥⭜", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr12);
            jSONStringer.key(((String) objArr12[0]).intern()).value(str4);
            Object[] objArr13 = new Object[1];
            values("\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{260, 8, 0, 4}, true, objArr13);
            jSONStringer.key(((String) objArr13[0]).intern()).value(str5);
            Object[] objArr14 = new Object[1];
            values("\u0001\u0001\u0001\u0000\u0000\u0001", new int[]{305, 6, 0, 2}, true, objArr14);
            jSONStringer.key(((String) objArr14[0]).intern()).value(str10);
            Object[] objArr15 = new Object[1];
            values("\u0001\u0000", new int[]{311, 2, 0, 0}, false, objArr15);
            jSONStringer.key(((String) objArr15[0]).intern()).value(str11);
            Object[] objArr16 = new Object[1];
            values("\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001", new int[]{268, 9, 0, 7}, false, objArr16);
            jSONStringer.key(((String) objArr16[0]).intern()).value(((Class) getCode.CancelReason(50 - Drawable.resolveOpacity(0, 0), 8469 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 8407))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null));
            Object[] objArr17 = new Object[1];
            BuildConfig((char) ((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 1), "렘肒摄渾", "솩瓩ꠕ늺", "캈魯㥢譃昃〓Đ䮝", ViewConfiguration.getFadingEdgeLength() >> 16, objArr17);
            jSONStringer.key(((String) objArr17[0]).intern()).value(str15);
            Object[] objArr18 = new Object[1];
            BuildConfig((char) (View.combineMeasuredStates(0, 0) + 3069), "쳦鳷﷔?", "솩瓩ꠕ늺", "槺倠轣؍Տ?宬ᤳ볫禤昦嫗˼芉ῠ呜", (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 1, objArr18);
            jSONStringer.key(((String) objArr18[0]).intern()).value(str16);
            Object[] objArr19 = new Object[1];
            BuildConfig((char) (10930 - ((Process.getThreadPriority(0) + 20) >> 6)), "ẙ馏닷截", "솩瓩ꠕ늺", "愓㹵㻯꟒뮯澜Ŀꨔ붼냮㱭ᆜ陖瀍", -140931299 + (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), objArr19);
            jSONStringer.key(((String) objArr19[0]).intern()).value(str17);
            Object[] objArr20 = new Object[1];
            values("\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{313, 15, 0, 0}, true, objArr20);
            jSONStringer.key(((String) objArr20[0]).intern()).value(str18);
            Object[] objArr21 = new Object[1];
            BuildConfig((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3334), "뇨㇇ٴ䌍", "솩瓩ꠕ늺", "♖삳?釄䀹㭼짋揻汖䳺彔땕䁊毼ﴛƺ郘", 1949419441 - ((Process.getThreadPriority(0) + 20) >> 6), objArr21);
            jSONStringer.key(((String) objArr21[0]).intern()).value(str19);
            Object[] objArr22 = new Object[1];
            BuildConfig((char) ((ViewConfiguration.getTapTimeout() >> 16) + 45978), "⁣豦骐ﺳ", "솩瓩ꠕ늺", "シ颒Ꜥ", -1869847008 - (ViewConfiguration.getTouchSlop() >> 8), objArr22);
            jSONStringer.key(((String) objArr22[0]).intern()).array();
            if ((strArr2 != null ? '2' : '?') != '?') {
                int i10 = ClientDeviceConfigListenerNotFoundException + 63;
                put = i10 % 128;
                int i11 = i10 % 2;
                int length = strArr2.length;
                int i12 = 0;
                while (true) {
                    if (i12 < length) {
                        c11 = 8;
                        c10 = 8;
                    } else {
                        c10 = '>';
                        c11 = 8;
                    }
                    if (c10 != c11) {
                        break;
                    }
                    int i13 = ClientDeviceConfigListenerNotFoundException + 75;
                    put = i13 % 128;
                    int i14 = i13 % 2;
                    jSONStringer.value(strArr2[i12]);
                    i12++;
                }
            }
            jSONStringer.endArray();
            jSONStringer.endObject();
        } catch (JSONException e10) {
            e10.printStackTrace();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
        onBluetoothPermissionNotGranted.values CancelReason2 = new onBluetoothPermissionNotGranted.values().values(30000).CancelReason(30000);
        String jSONStringer2 = jSONStringer.toString();
        Object[] objArr23 = new Object[1];
        values("\u0001\u0001\u0000\u0001", new int[]{277, 4, 3, 4}, false, objArr23);
        try {
            return values(str, hashMap, jSONStringer2, ((String) objArr23[0]).intern(), CancelReason2, (isMyIpServiceRunning) null, (ILogger) ((Class) getCode.CancelReason(55 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), ImageFormat.getBitsPerPixel(0) + 10570, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 55035))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null));
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th3;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0345, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0348, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0381, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:?, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x0386, code lost:
        if (r1 != null) goto L_0x0388;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0388, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0389, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:?, code lost:
        r0.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.view.View.MeasureSpec.getMode(0) + 64, android.graphics.Color.rgb(0, 0, 0) + 16787404, (char) (-1 - (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))))).getMethod("values", new java.lang.Class[]{java.io.Closeable.class}).invoke((java.lang.Object) null, new java.lang.Object[]{r7});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x03c0, code lost:
        if (r32 != null) goto L_0x03c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x03c2, code lost:
        r32.disconnect();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x03c5, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x03c8, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x03c9, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x03cd, code lost:
        if (r1 != null) goto L_0x03cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x03cf, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x03d0, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(64 - android.text.TextUtils.getCapsMode("", 0, 0), android.text.TextUtils.indexOf("", "", 0, 0) + 10188, (char) android.graphics.Color.alpha(0))).getMethod("values", new java.lang.Class[]{java.io.Closeable.class}).invoke((java.lang.Object) null, new java.lang.Object[]{r7});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x03fc, code lost:
        if (r32 != null) goto L_0x03fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x03fe, code lost:
        r32.disconnect();
        r1 = put + 31;
        ClientDeviceConfigListenerNotFoundException = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x040b, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x040c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x040d, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0411, code lost:
        if (r1 != null) goto L_0x0413;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0413, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0414, code lost:
        throw r0;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:117:0x033e, B:124:0x034d, B:135:0x038e] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0339  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x034a  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0449  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x044c  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x0452  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x025d  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0260  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object values(java.net.HttpURLConnection r32, com.geocomply.internal.isMyIpServiceRunning r33, @androidx.annotation.NonNull com.geocomply.interfaces.ILogger r34) {
        /*
            r31 = this;
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.Class<com.geocomply.interfaces.ILogger$Level> r2 = com.geocomply.interfaces.ILogger.Level.class
            java.lang.Class<com.geocomply.interfaces.ILogger> r3 = com.geocomply.interfaces.ILogger.class
            com.geocomply.client.Error r0 = com.geocomply.client.Error.NONE
            com.geocomply.client.fromCode r4 = com.geocomply.client.fromCode.NONE
            r5 = 48
            if (r32 == 0) goto L_0x0011
            r6 = 42
            goto L_0x0013
        L_0x0011:
            r6 = 48
        L_0x0013:
            java.lang.String r9 = "values"
            java.lang.String r10 = ""
            r11 = 4
            r14 = 2
            r15 = 1
            r13 = 0
            if (r6 == r5) goto L_0x02b9
            int r6 = ClientDeviceConfigListenerNotFoundException
            int r6 = r6 + 47
            int r7 = r6 % 128
            put = r7
            int r6 = r6 % r14
            if (r6 != 0) goto L_0x01fa
            java.io.InputStream r6 = r32.getInputStream()     // Catch:{ Exception -> 0x01f7 }
            int r7 = r32.getResponseCode()     // Catch:{ Exception -> 0x01f5 }
            boolean r8 = com.geocomply.internal.onBluetoothPermissionNotGranted.valueOf((int) r7)     // Catch:{ Exception -> 0x01f5 }
            if (r8 != 0) goto L_0x0038
            if (r6 != 0) goto L_0x01e6
        L_0x0038:
            com.geocomply.interfaces.ILogger$Level r0 = com.geocomply.interfaces.ILogger.Level.ERROR     // Catch:{ Exception -> 0x01f5 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01f5 }
            r8.<init>()     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r5 = "\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"
            int[] r12 = new int[r11]     // Catch:{ Exception -> 0x01f5 }
            r12[r13] = r13     // Catch:{ Exception -> 0x01f5 }
            r19 = 28
            r12[r15] = r19     // Catch:{ Exception -> 0x01f5 }
            r20 = 160(0xa0, float:2.24E-43)
            r12[r14] = r20     // Catch:{ Exception -> 0x01f5 }
            r18 = 3
            r12[r18] = r13     // Catch:{ Exception -> 0x01f5 }
            java.lang.Object[] r14 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x01f5 }
            values(r5, r12, r13, r14)     // Catch:{ Exception -> 0x01f5 }
            r5 = r14[r13]     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r5 = r5.intern()     // Catch:{ Exception -> 0x01f5 }
            r8.append(r5)     // Catch:{ Exception -> 0x01f5 }
            r8.append(r7)     // Catch:{ Exception -> 0x01f5 }
            r5 = 57065(0xdee9, float:7.9965E-41)
            r12 = 48
            int r14 = android.text.TextUtils.indexOf(r10, r12, r13, r13)     // Catch:{ Exception -> 0x01f5 }
            int r14 = r14 + r5
            char r5 = (char) r14     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r22 = "⶧?닞"
            java.lang.String r23 = "솩瓩ꠕ늺"
            java.lang.String r24 = "⿂"
            r12 = 853398061(0x32ddd22d, float:2.5823363E-8)
            float r14 = android.util.TypedValue.complexToFloat(r13)     // Catch:{ Exception -> 0x01f5 }
            r21 = 0
            int r14 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            int r25 = r12 - r14
            java.lang.Object[] r12 = new java.lang.Object[r15]     // Catch:{ Exception -> 0x01f5 }
            r21 = r5
            r26 = r12
            BuildConfig(r21, r22, r23, r24, r25, r26)     // Catch:{ Exception -> 0x01f5 }
            r5 = r12[r13]     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r5 = r5.intern()     // Catch:{ Exception -> 0x01f5 }
            r8.append(r5)     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r5 = r8.toString()     // Catch:{ Exception -> 0x01f5 }
            java.lang.Object[] r8 = new java.lang.Object[r11]     // Catch:{ all -> 0x01ec }
            r12 = 3
            r8[r12] = r5     // Catch:{ all -> 0x01ec }
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x01ec }
            r12 = 2
            r8[r12] = r5     // Catch:{ all -> 0x01ec }
            r8[r15] = r0     // Catch:{ all -> 0x01ec }
            r8[r13] = r34     // Catch:{ all -> 0x01ec }
            float r12 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x01ec }
            r14 = 0
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r12 = 63 - r12
            int r14 = android.text.TextUtils.getOffsetBefore(r10, r13)     // Catch:{ all -> 0x01ec }
            int r14 = 11027 - r14
            long r21 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x01ec }
            r16 = 0
            int r15 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            int r15 = 30575 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x01ec }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ all -> 0x01ec }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x01ec }
            java.lang.Class[] r14 = new java.lang.Class[r11]     // Catch:{ all -> 0x01ec }
            r14[r13] = r3     // Catch:{ all -> 0x01ec }
            r15 = 1
            r14[r15] = r2     // Catch:{ all -> 0x01ec }
            java.lang.Class r15 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x01ec }
            r20 = 2
            r14[r20] = r15     // Catch:{ all -> 0x01ec }
            r18 = 3
            r14[r18] = r1     // Catch:{ all -> 0x01ec }
            java.lang.reflect.Method r12 = r12.getMethod(r9, r14)     // Catch:{ all -> 0x01ec }
            r14 = 0
            r12.invoke(r14, r8)     // Catch:{ all -> 0x01ec }
            if (r6 != 0) goto L_0x01c8
            int r8 = ClientDeviceConfigListenerNotFoundException
            int r8 = r8 + 35
            int r12 = r8 % 128
            put = r12
            r12 = 2
            int r8 = r8 % r12
            if (r8 == 0) goto L_0x015b
            java.lang.String r8 = "\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001"
            int[] r12 = new int[r11]     // Catch:{ Exception -> 0x01f5 }
            r12[r13] = r19     // Catch:{ Exception -> 0x01f5 }
            r14 = 23
            r11 = 1
            r12[r11] = r14     // Catch:{ Exception -> 0x01f5 }
            r14 = 2
            r12[r14] = r13     // Catch:{ Exception -> 0x01f5 }
            r14 = 18
            r18 = 3
            r12[r18] = r14     // Catch:{ Exception -> 0x01f5 }
            java.lang.Object[] r14 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x01f5 }
            values(r8, r12, r11, r14)     // Catch:{ Exception -> 0x01f5 }
            r8 = r14[r13]     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r8 = r8.intern()     // Catch:{ Exception -> 0x01f5 }
            r11 = 4
            java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0152 }
            r11 = 3
            r12[r11] = r8     // Catch:{ all -> 0x0152 }
            r8 = 2
            r12[r8] = r5     // Catch:{ all -> 0x0152 }
            r5 = 1
            r12[r5] = r0     // Catch:{ all -> 0x0152 }
            r12[r13] = r34     // Catch:{ all -> 0x0152 }
            int r0 = android.text.TextUtils.indexOf(r10, r10)     // Catch:{ all -> 0x0152 }
            int r0 = r0 + 62
            long r24 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0152 }
            r16 = 0
            int r5 = (r24 > r16 ? 1 : (r24 == r16 ? 0 : -1))
            int r5 = r5 + 11026
            int r8 = android.widget.ExpandableListView.getPackedPositionType(r16)     // Catch:{ all -> 0x0152 }
            int r8 = r8 + 30574
            char r8 = (char) r8     // Catch:{ all -> 0x0152 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r5, r8)     // Catch:{ all -> 0x0152 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0152 }
            r5 = 4
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch:{ all -> 0x0152 }
            r8[r13] = r3     // Catch:{ all -> 0x0152 }
            r5 = 1
            r8[r5] = r2     // Catch:{ all -> 0x0152 }
            r5 = 2
            r8[r5] = r15     // Catch:{ all -> 0x0152 }
            r5 = 3
            r8[r5] = r1     // Catch:{ all -> 0x0152 }
            java.lang.reflect.Method r0 = r0.getMethod(r9, r8)     // Catch:{ all -> 0x0152 }
            r5 = 0
            r0.invoke(r5, r12)     // Catch:{ all -> 0x0152 }
            goto L_0x01c8
        L_0x0152:
            r0 = move-exception
            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x01f5 }
            if (r5 == 0) goto L_0x015a
            throw r5     // Catch:{ Exception -> 0x01f5 }
        L_0x015a:
            throw r0     // Catch:{ Exception -> 0x01f5 }
        L_0x015b:
            java.lang.String r8 = "\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001"
            r11 = 4
            int[] r12 = new int[r11]     // Catch:{ Exception -> 0x01f5 }
            r12[r13] = r19     // Catch:{ Exception -> 0x01f5 }
            r11 = 23
            r14 = 1
            r12[r14] = r11     // Catch:{ Exception -> 0x01f5 }
            r11 = 2
            r12[r11] = r13     // Catch:{ Exception -> 0x01f5 }
            r11 = 18
            r18 = 3
            r12[r18] = r11     // Catch:{ Exception -> 0x01f5 }
            java.lang.Object[] r11 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x01f5 }
            values(r8, r12, r13, r11)     // Catch:{ Exception -> 0x01f5 }
            r8 = r11[r13]     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x01f5 }
            java.lang.String r8 = r8.intern()     // Catch:{ Exception -> 0x01f5 }
            r11 = 4
            java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x01bf }
            r11 = 3
            r12[r11] = r8     // Catch:{ all -> 0x01bf }
            r8 = 2
            r12[r8] = r5     // Catch:{ all -> 0x01bf }
            r5 = 1
            r12[r5] = r0     // Catch:{ all -> 0x01bf }
            r12[r13] = r34     // Catch:{ all -> 0x01bf }
            int r0 = android.os.Process.getGidForName(r10)     // Catch:{ all -> 0x01bf }
            int r0 = 61 - r0
            int r5 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x01bf }
            int r5 = r5 >> 16
            int r5 = 11027 - r5
            int r8 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x01bf }
            int r8 = r8 >> 16
            int r8 = 30574 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x01bf }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r5, r8)     // Catch:{ all -> 0x01bf }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01bf }
            r5 = 4
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch:{ all -> 0x01bf }
            r8[r13] = r3     // Catch:{ all -> 0x01bf }
            r5 = 1
            r8[r5] = r2     // Catch:{ all -> 0x01bf }
            r5 = 2
            r8[r5] = r15     // Catch:{ all -> 0x01bf }
            r5 = 3
            r8[r5] = r1     // Catch:{ all -> 0x01bf }
            java.lang.reflect.Method r0 = r0.getMethod(r9, r8)     // Catch:{ all -> 0x01bf }
            r5 = 0
            r0.invoke(r5, r12)     // Catch:{ all -> 0x01bf }
            goto L_0x01c8
        L_0x01bf:
            r0 = move-exception
            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x01f5 }
            if (r5 == 0) goto L_0x01c7
            throw r5     // Catch:{ Exception -> 0x01f5 }
        L_0x01c7:
            throw r0     // Catch:{ Exception -> 0x01f5 }
        L_0x01c8:
            r0 = 404(0x194, float:5.66E-43)
            if (r7 != r0) goto L_0x01e4
            int r0 = ClientDeviceConfigListenerNotFoundException
            int r0 = r0 + 11
            int r5 = r0 % 128
            put = r5
            r5 = 2
            int r0 = r0 % r5
            if (r0 == 0) goto L_0x01e1
            com.geocomply.client.fromCode r4 = com.geocomply.client.fromCode.INVALID_URL     // Catch:{ Exception -> 0x01f5 }
            r0 = 60
            int r0 = r0 / r13
            goto L_0x01e4
        L_0x01de:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x01e1:
            com.geocomply.client.fromCode r0 = com.geocomply.client.fromCode.INVALID_URL     // Catch:{ Exception -> 0x01f5 }
            r4 = r0
        L_0x01e4:
            com.geocomply.client.Error r0 = com.geocomply.client.Error.SERVER_COMMUNICATION     // Catch:{ Exception -> 0x01f5 }
        L_0x01e6:
            r3 = r0
            r5 = r4
            r7 = r6
            r4 = 0
            goto L_0x0337
        L_0x01ec:
            r0 = move-exception
            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x01f5 }
            if (r5 == 0) goto L_0x01f4
            throw r5     // Catch:{ Exception -> 0x01f5 }
        L_0x01f4:
            throw r0     // Catch:{ Exception -> 0x01f5 }
        L_0x01f5:
            r0 = move-exception
            goto L_0x020c
        L_0x01f7:
            r0 = move-exception
            r6 = 0
            goto L_0x020c
        L_0x01fa:
            java.io.InputStream r5 = r32.getInputStream()     // Catch:{ Exception -> 0x01f7 }
            int r0 = r32.getResponseCode()     // Catch:{ Exception -> 0x020a }
            com.geocomply.internal.onBluetoothPermissionNotGranted.valueOf((int) r0)     // Catch:{ Exception -> 0x020a }
            r6 = 0
            throw r6     // Catch:{ all -> 0x0207 }
        L_0x0207:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x020a:
            r0 = move-exception
            r6 = r5
        L_0x020c:
            com.geocomply.interfaces.ILogger$Level r5 = com.geocomply.interfaces.ILogger.Level.INFO
            java.lang.String r7 = r0.getMessage()
            r8 = 4
            java.lang.Object[] r11 = new java.lang.Object[r8]     // Catch:{ all -> 0x02b0 }
            r8 = 3
            r11[r8] = r7     // Catch:{ all -> 0x02b0 }
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x02b0 }
            r8 = 2
            r11[r8] = r7     // Catch:{ all -> 0x02b0 }
            r7 = 1
            r11[r7] = r5     // Catch:{ all -> 0x02b0 }
            r11[r13] = r34     // Catch:{ all -> 0x02b0 }
            int r5 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x02b0 }
            int r5 = r5 >> 16
            int r5 = r5 + 62
            r7 = 48
            int r8 = android.text.TextUtils.indexOf(r10, r7)     // Catch:{ all -> 0x02b0 }
            int r7 = 11026 - r8
            int r8 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x02b0 }
            int r8 = r8 >> 8
            int r8 = 30574 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x02b0 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r8)     // Catch:{ all -> 0x02b0 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x02b0 }
            r7 = 4
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ all -> 0x02b0 }
            r7[r13] = r3     // Catch:{ all -> 0x02b0 }
            r3 = 1
            r7[r3] = r2     // Catch:{ all -> 0x02b0 }
            java.lang.Class r2 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x02b0 }
            r3 = 2
            r7[r3] = r2     // Catch:{ all -> 0x02b0 }
            r2 = 3
            r7[r2] = r1     // Catch:{ all -> 0x02b0 }
            java.lang.reflect.Method r1 = r5.getMethod(r9, r7)     // Catch:{ all -> 0x02b0 }
            r2 = 0
            r1.invoke(r2, r11)     // Catch:{ all -> 0x02b0 }
            boolean r1 = r0 instanceof java.net.SocketTimeoutException
            if (r1 == 0) goto L_0x0260
            com.geocomply.client.fromCode r4 = com.geocomply.client.fromCode.SERVER_NOT_RESPONDING
            goto L_0x02a4
        L_0x0260:
            boolean r1 = r0 instanceof javax.net.ssl.SSLHandshakeException
            if (r1 == 0) goto L_0x0267
            com.geocomply.client.fromCode r4 = com.geocomply.client.fromCode.INVALID_CERT
            goto L_0x02a4
        L_0x0267:
            boolean r1 = r0 instanceof java.net.UnknownHostException
            if (r1 == 0) goto L_0x026e
            r1 = 31
            goto L_0x0270
        L_0x026e:
            r1 = 25
        L_0x0270:
            r2 = 25
            if (r1 == r2) goto L_0x028a
            int r1 = ClientDeviceConfigListenerNotFoundException
            r2 = 3
            int r1 = r1 + r2
            int r2 = r1 % 128
            put = r2
            r2 = 2
            int r1 = r1 % r2
            if (r1 != 0) goto L_0x0283
            com.geocomply.client.fromCode r4 = com.geocomply.client.fromCode.UNKNOWN_HOST
            goto L_0x02a4
        L_0x0283:
            com.geocomply.client.fromCode r0 = com.geocomply.client.fromCode.NONE
            r1 = 0
            throw r1     // Catch:{ all -> 0x0287 }
        L_0x0287:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x028a:
            boolean r1 = r0 instanceof java.net.ConnectException
            if (r1 == 0) goto L_0x02a4
            int r1 = put
            int r1 = r1 + 19
            int r2 = r1 % 128
            ClientDeviceConfigListenerNotFoundException = r2
            r2 = 2
            int r1 = r1 % r2
            com.geocomply.client.fromCode r4 = com.geocomply.client.fromCode.CONNECTION_REFUSED
            int r1 = put
            int r1 = r1 + 11
            int r2 = r1 % 128
            ClientDeviceConfigListenerNotFoundException = r2
            r2 = 2
            int r1 = r1 % r2
        L_0x02a4:
            com.geocomply.client.Error r1 = com.geocomply.client.Error.SERVER_COMMUNICATION
            java.lang.String r0 = r0.getMessage()
            r3 = r1
            r5 = r4
            r7 = r6
            r4 = r0
            goto L_0x0337
        L_0x02b0:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x02b8
            throw r1
        L_0x02b8:
            throw r0
        L_0x02b9:
            com.geocomply.client.Error r0 = com.geocomply.client.Error.SERVER_COMMUNICATION
            com.geocomply.client.fromCode r4 = com.geocomply.client.fromCode.CANNOT_ESTABLISH_CONNECTION
            java.lang.String r5 = r0.getMessage()
            com.geocomply.interfaces.ILogger$Level r6 = com.geocomply.interfaces.ILogger.Level.ERROR
            int r7 = android.text.TextUtils.indexOf(r10, r10, r13, r13)
            int r7 = 17576 - r7
            char r7 = (char) r7
            r8 = -1096541069(0xffffffffbea41c73, float:-0.32052955)
            int r11 = android.view.View.MeasureSpec.getSize(r13)
            int r28 = r8 - r11
            r8 = 1
            java.lang.Object[] r11 = new java.lang.Object[r8]
            java.lang.String r25 = "玂ꐜꢾ멄"
            java.lang.String r26 = "솩瓩ꠕ늺"
            java.lang.String r27 = "?悳묥ႆ?镚᥮衦콉꙼孁⥎㥽烫甐ᬘ緲䩂릸鼍⁯镧금奼酵鎸旆介髗ⵯ샳䌁뎨䚕䧰톟ꏶ꼉㓠輐宩诜〫?鋭䐕₲╪偋"
            r24 = r7
            r29 = r11
            BuildConfig(r24, r25, r26, r27, r28, r29)
            r7 = r11[r13]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = r7.intern()
            r8 = 4
            java.lang.Object[] r11 = new java.lang.Object[r8]     // Catch:{ all -> 0x0460 }
            r8 = 3
            r11[r8] = r7     // Catch:{ all -> 0x0460 }
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0460 }
            r8 = 2
            r11[r8] = r7     // Catch:{ all -> 0x0460 }
            r7 = 1
            r11[r7] = r6     // Catch:{ all -> 0x0460 }
            r11[r13] = r34     // Catch:{ all -> 0x0460 }
            int r6 = android.os.Process.getThreadPriority(r13)     // Catch:{ all -> 0x0460 }
            int r6 = r6 + 20
            int r6 = r6 >> 6
            int r6 = 62 - r6
            int r7 = android.graphics.Color.blue(r13)     // Catch:{ all -> 0x0460 }
            int r7 = r7 + 11027
            int r8 = android.view.View.MeasureSpec.getMode(r13)     // Catch:{ all -> 0x0460 }
            int r8 = r8 + 30574
            char r8 = (char) r8     // Catch:{ all -> 0x0460 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r7, r8)     // Catch:{ all -> 0x0460 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0460 }
            r7 = 4
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ all -> 0x0460 }
            r7[r13] = r3     // Catch:{ all -> 0x0460 }
            r3 = 1
            r7[r3] = r2     // Catch:{ all -> 0x0460 }
            java.lang.Class r2 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0460 }
            r3 = 2
            r7[r3] = r2     // Catch:{ all -> 0x0460 }
            r2 = 3
            r7[r2] = r1     // Catch:{ all -> 0x0460 }
            java.lang.reflect.Method r1 = r6.getMethod(r9, r7)     // Catch:{ all -> 0x0460 }
            r2 = 0
            r1.invoke(r2, r11)     // Catch:{ all -> 0x0460 }
            r3 = r0
            r7 = 0
            r30 = r5
            r5 = r4
            r4 = r30
        L_0x0337:
            if (r33 == 0) goto L_0x034a
            r1 = r33
            r2 = r7
            r6 = r34
            java.lang.Object r0 = r1.CancelReason(r2, r3, r4, r5, r6)     // Catch:{ IOException -> 0x0348 }
        L_0x0342:
            r14 = r0
            goto L_0x0416
        L_0x0345:
            r0 = move-exception
            goto L_0x03d1
        L_0x0348:
            r0 = move-exception
            goto L_0x038a
        L_0x034a:
            if (r7 == 0) goto L_0x0415
            r1 = 1
            java.lang.Object[] r0 = new java.lang.Object[r1]     // Catch:{ all -> 0x0381 }
            r0[r13] = r7     // Catch:{ all -> 0x0381 }
            int r1 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0381 }
            int r1 = r1 >> 16
            int r1 = r1 + 64
            int r2 = android.graphics.ImageFormat.getBitsPerPixel(r13)     // Catch:{ all -> 0x0381 }
            int r2 = r2 + 10189
            r3 = 48
            int r3 = android.text.TextUtils.indexOf(r10, r3, r13, r13)     // Catch:{ all -> 0x0381 }
            int r3 = -1 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x0381 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)     // Catch:{ all -> 0x0381 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0381 }
            java.lang.String r2 = "valueOf"
            r3 = 1
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ all -> 0x0381 }
            java.lang.Class<java.io.InputStream> r3 = java.io.InputStream.class
            r4[r13] = r3     // Catch:{ all -> 0x0381 }
            java.lang.reflect.Method r1 = r1.getMethod(r2, r4)     // Catch:{ all -> 0x0381 }
            r2 = 0
            java.lang.Object r0 = r1.invoke(r2, r0)     // Catch:{ all -> 0x0381 }
            goto L_0x0342
        L_0x0381:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ IOException -> 0x0348 }
            if (r1 == 0) goto L_0x0389
            throw r1     // Catch:{ IOException -> 0x0348 }
        L_0x0389:
            throw r0     // Catch:{ IOException -> 0x0348 }
        L_0x038a:
            r0.printStackTrace()     // Catch:{ all -> 0x0345 }
            r1 = 1
            java.lang.Object[] r0 = new java.lang.Object[r1]     // Catch:{ all -> 0x03c8 }
            r0[r13] = r7     // Catch:{ all -> 0x03c8 }
            int r1 = android.view.View.MeasureSpec.getMode(r13)     // Catch:{ all -> 0x03c8 }
            int r1 = r1 + 64
            r2 = 16787404(0x10027cc, float:2.353844E-38)
            int r3 = android.graphics.Color.rgb(r13, r13, r13)     // Catch:{ all -> 0x03c8 }
            int r3 = r3 + r2
            long r4 = android.widget.ExpandableListView.getPackedPositionForChild(r13, r13)     // Catch:{ all -> 0x03c8 }
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            int r2 = -1 - r2
            char r2 = (char) r2     // Catch:{ all -> 0x03c8 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r2)     // Catch:{ all -> 0x03c8 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x03c8 }
            r2 = 1
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x03c8 }
            java.lang.Class<java.io.Closeable> r3 = java.io.Closeable.class
            r2[r13] = r3     // Catch:{ all -> 0x03c8 }
            java.lang.reflect.Method r1 = r1.getMethod(r9, r2)     // Catch:{ all -> 0x03c8 }
            r2 = 0
            r1.invoke(r2, r0)     // Catch:{ all -> 0x03c8 }
            if (r32 == 0) goto L_0x03c5
            r32.disconnect()
        L_0x03c5:
            r13 = 0
            goto L_0x0456
        L_0x03c8:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x03d0
            throw r1
        L_0x03d0:
            throw r0
        L_0x03d1:
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x040c }
            r2[r13] = r7     // Catch:{ all -> 0x040c }
            int r1 = android.text.TextUtils.getCapsMode(r10, r13, r13)     // Catch:{ all -> 0x040c }
            int r1 = 64 - r1
            int r3 = android.text.TextUtils.indexOf(r10, r10, r13, r13)     // Catch:{ all -> 0x040c }
            int r3 = r3 + 10188
            int r4 = android.graphics.Color.alpha(r13)     // Catch:{ all -> 0x040c }
            char r4 = (char) r4     // Catch:{ all -> 0x040c }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r4)     // Catch:{ all -> 0x040c }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x040c }
            r3 = 1
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x040c }
            java.lang.Class<java.io.Closeable> r4 = java.io.Closeable.class
            r3[r13] = r4     // Catch:{ all -> 0x040c }
            java.lang.reflect.Method r1 = r1.getMethod(r9, r3)     // Catch:{ all -> 0x040c }
            r3 = 0
            r1.invoke(r3, r2)     // Catch:{ all -> 0x040c }
            if (r32 == 0) goto L_0x040b
            r32.disconnect()
            int r1 = put
            int r1 = r1 + 31
            int r2 = r1 % 128
            ClientDeviceConfigListenerNotFoundException = r2
            r2 = 2
            int r1 = r1 % r2
        L_0x040b:
            throw r0
        L_0x040c:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0414
            throw r1
        L_0x0414:
            throw r0
        L_0x0415:
            r14 = 0
        L_0x0416:
            r1 = 1
            java.lang.Object[] r0 = new java.lang.Object[r1]     // Catch:{ all -> 0x0457 }
            r0[r13] = r7     // Catch:{ all -> 0x0457 }
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0457 }
            int r1 = r1 >> 16
            int r1 = r1 + 64
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0457 }
            int r2 = r2 >> 16
            int r2 = 10188 - r2
            int r3 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0457 }
            int r3 = r3 >> 8
            char r3 = (char) r3     // Catch:{ all -> 0x0457 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)     // Catch:{ all -> 0x0457 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0457 }
            r2 = 1
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x0457 }
            java.lang.Class<java.io.Closeable> r3 = java.io.Closeable.class
            r2[r13] = r3     // Catch:{ all -> 0x0457 }
            java.lang.reflect.Method r1 = r1.getMethod(r9, r2)     // Catch:{ all -> 0x0457 }
            r2 = 0
            r1.invoke(r2, r0)     // Catch:{ all -> 0x0457 }
            if (r32 == 0) goto L_0x044c
            r0 = 78
            goto L_0x044e
        L_0x044c:
            r0 = 13
        L_0x044e:
            r1 = 13
            if (r0 == r1) goto L_0x0455
            r32.disconnect()
        L_0x0455:
            r13 = r14
        L_0x0456:
            return r13
        L_0x0457:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x045f
            throw r1
        L_0x045f:
            throw r0
        L_0x0460:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0468
            throw r1
        L_0x0468:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onBluetoothDisable.values(java.net.HttpURLConnection, com.geocomply.internal.isMyIpServiceRunning, com.geocomply.interfaces.ILogger):java.lang.Object");
    }

    public onBluetoothDisable(Observer observer) {
        super(observer);
    }

    public final Object valueOf(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String[] strArr) {
        String str15;
        String str16;
        String str17;
        String str18;
        String[] strArr2 = strArr;
        Object[] objArr = new Object[1];
        BuildConfig((char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 22985), "뾪咾쫀䁙", "솩瓩ꠕ늺", "?粏｡ࡃⴌ藓?釿磊蛊쿕榀ᔺ", KeyEvent.getMaxKeyCode() >> 16, objArr);
        String intern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        BuildConfig((char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), "呣氘ꭙڅ", "솩瓩ꠕ늺", "ᜪ?䦏梸ჹ턚ি軕倖燑禠粿⎀﨏릜土贕次", KeyEvent.normalizeMetaState(0), objArr2);
        Log.i(intern, ((String) objArr2[0]).intern());
        HashMap hashMap = new HashMap();
        Object[] objArr3 = new Object[1];
        values("\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{154, 12, 0, 1}, true, objArr3);
        String intern2 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        values("\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", new int[]{f.SDK_ASSET_ILLUSTRATION_ETH_WITH_PLAID_VALUE, 30, 0, 0}, false, objArr4);
        hashMap.put(intern2, ((String) objArr4[0]).intern());
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.object();
            Object[] objArr5 = new Object[1];
            values("\u0000\u0001\u0000\u0000", new int[]{196, 4, 58, 0}, true, objArr5);
            jSONStringer.key(((String) objArr5[0]).intern()).value(str2);
            Object[] objArr6 = new Object[1];
            values("\u0001\u0000\u0000", new int[]{200, 3, 0, 1}, false, objArr6);
            jSONStringer.key(((String) objArr6[0]).intern()).value(str14);
            Object[] objArr7 = new Object[1];
            values("\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001", new int[]{203, 12, 143, 9}, true, objArr7);
            jSONStringer.key(((String) objArr7[0]).intern()).value(str6);
            Object[] objArr8 = new Object[1];
            values("\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001", new int[]{215, 10, 171, 1}, false, objArr8);
            jSONStringer.key(((String) objArr8[0]).intern()).value(str9);
            Object[] objArr9 = new Object[1];
            values("\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000", new int[]{225, 17, 135, 0}, true, objArr9);
            jSONStringer.key(((String) objArr9[0]).intern()).value(str10);
            Object[] objArr10 = new Object[1];
            BuildConfig((char) (3069 - (ViewConfiguration.getPressedStateDuration() >> 16)), "쳦鳷﷔?", "솩瓩ꠕ늺", "槺倠轣؍Տ?宬ᤳ볫禤昦嫗˼芉ῠ呜", Drawable.resolveOpacity(0, 0), objArr10);
            jSONStringer.key(((String) objArr10[0]).intern()).value(str11);
            Object[] objArr11 = new Object[1];
            BuildConfig((char) TextUtils.getTrimmedLength(""), "ஆᢐ", "솩瓩ꠕ늺", "觼瘪톭彨팻꿼⑄", -1878292754 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), objArr11);
            JSONStringer key = jSONStringer.key(((String) objArr11[0]).intern());
            Object[] objArr12 = new Object[1];
            values("\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001", new int[]{242, 13, 92, 0}, true, objArr12);
            String str19 = str12;
            if (((String) objArr12[0]).intern().equals(str19)) {
                Object[] objArr13 = new Object[1];
                BuildConfig((char) (56126 - Color.green(0)), "㓛㻖죛", "솩瓩ꠕ늺", "鱠樌", View.resolveSizeAndState(0, 0, 0), objArr13);
                str15 = ((String) objArr13[0]).intern();
            } else {
                str15 = str19;
            }
            key.value(str15);
            Object[] objArr14 = new Object[1];
            values("\u0000\u0001\u0001\u0001\u0001", new int[]{255, 5, 0, 3}, true, objArr14);
            JSONStringer key2 = jSONStringer.key(((String) objArr14[0]).intern());
            Object[] objArr15 = new Object[1];
            BuildConfig((char) Drawable.resolveOpacity(0, 0), "秩傺⚮?", "솩瓩ꠕ늺", "踒႗ύ퀮媁磻⵷䭅", -1370441095 - (ViewConfiguration.getTapTimeout() >> 16), objArr15);
            String str20 = str13;
            if (((String) objArr15[0]).intern().equals(str20)) {
                Object[] objArr16 = new Object[1];
                BuildConfig((char) (View.MeasureSpec.getMode(0) + 56126), "㓛㻖죛", "솩瓩ꠕ늺", "鱠樌", KeyEvent.keyCodeFromString(""), objArr16);
                str16 = ((String) objArr16[0]).intern();
                int i10 = put + 83;
                ClientDeviceConfigListenerNotFoundException = i10 % 128;
                int i11 = i10 % 2;
            } else {
                str16 = str20;
            }
            key2.value(str16);
            Object[] objArr17 = new Object[1];
            BuildConfig((char) View.MeasureSpec.getMode(0), "⁶ᤓ?፝", "솩瓩ꠕ늺", "ꃢ熣Ｏ໢ⵘ䪫", ViewConfiguration.getScrollBarSize() >> 8, objArr17);
            jSONStringer.key(((String) objArr17[0]).intern()).value(str3);
            Object[] objArr18 = new Object[1];
            BuildConfig((char) (TextUtils.getOffsetBefore("", 0) + 55284), "떕ꝗ姗", "솩瓩ꠕ늺", "邥⭜", 1 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), objArr18);
            jSONStringer.key(((String) objArr18[0]).intern()).value(str4);
            Object[] objArr19 = new Object[1];
            values("\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{260, 8, 0, 4}, true, objArr19);
            jSONStringer.key(((String) objArr19[0]).intern()).value(str5);
            Object[] objArr20 = new Object[1];
            values("\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001", new int[]{268, 9, 0, 7}, false, objArr20);
            jSONStringer.key(((String) objArr20[0]).intern()).value(((Class) getCode.CancelReason((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 50, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 8467, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 8406))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null));
            Object[] objArr21 = new Object[1];
            BuildConfig((char) TextUtils.getTrimmedLength(""), "繲ꃾ嬃얄", "솩瓩ꠕ늺", "肧鿮䢔\u0003⭝쒏ꖋ鯱", 60882558 + TextUtils.getOffsetBefore("", 0), objArr21);
            JSONStringer key3 = jSONStringer.key(((String) objArr21[0]).intern());
            if (str8 == null) {
                int i12 = ClientDeviceConfigListenerNotFoundException + 35;
                put = i12 % 128;
                int i13 = i12 % 2;
                Object[] objArr22 = new Object[1];
                BuildConfig((char) (Process.getGidForName("") + 56127), "㓛㻖죛", "솩瓩ꠕ늺", "鱠樌", (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), objArr22);
                str17 = ((String) objArr22[0]).intern();
            } else {
                str17 = str8;
            }
            key3.value(str17);
            Object[] objArr23 = new Object[1];
            BuildConfig((char) (56131 - View.resolveSize(0, 0)), "쑁䌦㟛", "솩瓩ꠕ늺", "棦믝퉒糖쓶쫬옏ꥊ䏎ꈉ警㐹Ꙝ鍸嶏", View.getDefaultSize(0, 0), objArr23);
            JSONStringer key4 = jSONStringer.key(((String) objArr23[0]).intern());
            if (str7 == null) {
                Object[] objArr24 = new Object[1];
                BuildConfig((char) (ImageFormat.getBitsPerPixel(0) + 56127), "㓛㻖죛", "솩瓩ꠕ늺", "鱠樌", TextUtils.getOffsetAfter("", 0), objArr24);
                str18 = ((String) objArr24[0]).intern();
            } else {
                str18 = str7;
            }
            key4.value(str18);
            Object[] objArr25 = new Object[1];
            BuildConfig((char) (45978 - Drawable.resolveOpacity(0, 0)), "⁣豦骐ﺳ", "솩瓩ꠕ늺", "シ颒Ꜥ", -1869847008 - Color.red(0), objArr25);
            jSONStringer.key(((String) objArr25[0]).intern()).array();
            if (strArr2 != null) {
                int i14 = put + 57;
                ClientDeviceConfigListenerNotFoundException = i14 % 128;
                int i15 = i14 % 2;
                int length = strArr2.length;
                int i16 = 0;
                while (true) {
                    if ((i16 < length ? 13 : 'C') != 13) {
                        break;
                    }
                    jSONStringer.value(strArr2[i16]);
                    i16++;
                }
            }
            jSONStringer.endArray();
            jSONStringer.endObject();
        } catch (JSONException e10) {
            e10.printStackTrace();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
        onBluetoothPermissionNotGranted.values CancelReason2 = new onBluetoothPermissionNotGranted.values().values(30000).CancelReason(30000);
        String jSONStringer2 = jSONStringer.toString();
        Object[] objArr26 = new Object[1];
        values("\u0001\u0001\u0000\u0001", new int[]{277, 4, 3, 4}, false, objArr26);
        try {
            return values(str, hashMap, jSONStringer2, ((String) objArr26[0]).intern(), CancelReason2, (isMyIpServiceRunning) null, (ILogger) ((Class) getCode.CancelReason(TextUtils.getCapsMode("", 0, 0) + 41, ((byte) KeyEvent.getModifierMetaStateMask()) + 10025, (char) (12278 - TextUtils.indexOf("", "")))).getMethod("BuildConfig", (Class[]) null).invoke((Object) null, (Object[]) null));
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th3;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void BuildConfig(char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, java.lang.Object[] r13) {
        /*
            if (r11 == 0) goto L_0x0006
            char[] r11 = r11.toCharArray()
        L_0x0006:
            char[] r11 = (char[]) r11
            if (r10 == 0) goto L_0x000e
            char[] r10 = r10.toCharArray()
        L_0x000e:
            char[] r10 = (char[]) r10
            if (r9 == 0) goto L_0x0016
            char[] r9 = r9.toCharArray()
        L_0x0016:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.geocomply.internal.then.valueOf
            monitor-enter(r0)
            java.lang.Object r9 = r9.clone()     // Catch:{ all -> 0x0085 }
            char[] r9 = (char[]) r9     // Catch:{ all -> 0x0085 }
            java.lang.Object r10 = r10.clone()     // Catch:{ all -> 0x0085 }
            char[] r10 = (char[]) r10     // Catch:{ all -> 0x0085 }
            r1 = 0
            char r2 = r9[r1]     // Catch:{ all -> 0x0085 }
            r8 = r8 ^ r2
            char r8 = (char) r8     // Catch:{ all -> 0x0085 }
            r9[r1] = r8     // Catch:{ all -> 0x0085 }
            r8 = 2
            char r2 = r10[r8]     // Catch:{ all -> 0x0085 }
            char r12 = (char) r12     // Catch:{ all -> 0x0085 }
            int r2 = r2 + r12
            char r12 = (char) r2     // Catch:{ all -> 0x0085 }
            r10[r8] = r12     // Catch:{ all -> 0x0085 }
            int r8 = r11.length     // Catch:{ all -> 0x0085 }
            char[] r12 = new char[r8]     // Catch:{ all -> 0x0085 }
            com.geocomply.internal.then.values = r1     // Catch:{ all -> 0x0085 }
        L_0x003b:
            int r2 = com.geocomply.internal.then.values     // Catch:{ all -> 0x0085 }
            if (r2 >= r8) goto L_0x007c
            int r3 = r2 + 2
            int r3 = r3 % 4
            int r4 = r2 + 3
            int r4 = r4 % 4
            int r2 = r2 % 4
            char r2 = r9[r2]     // Catch:{ all -> 0x0085 }
            int r2 = r2 * 32718
            char r3 = r10[r3]     // Catch:{ all -> 0x0085 }
            int r2 = r2 + r3
            r5 = 65535(0xffff, float:9.1834E-41)
            int r2 = r2 % r5
            char r2 = (char) r2     // Catch:{ all -> 0x0085 }
            com.geocomply.internal.then.getCode = r2     // Catch:{ all -> 0x0085 }
            char r6 = r9[r4]     // Catch:{ all -> 0x0085 }
            int r6 = r6 * 32718
            int r6 = r6 + r3
            int r6 = r6 / r5
            char r3 = (char) r6     // Catch:{ all -> 0x0085 }
            r10[r4] = r3     // Catch:{ all -> 0x0085 }
            r9[r4] = r2     // Catch:{ all -> 0x0085 }
            int r3 = com.geocomply.internal.then.values     // Catch:{ all -> 0x0085 }
            char r4 = r11[r3]     // Catch:{ all -> 0x0085 }
            r2 = r2 ^ r4
            long r4 = (long) r2     // Catch:{ all -> 0x0085 }
            long r6 = values     // Catch:{ all -> 0x0085 }
            long r4 = r4 ^ r6
            int r2 = getCode     // Catch:{ all -> 0x0085 }
            long r6 = (long) r2     // Catch:{ all -> 0x0085 }
            long r4 = r4 ^ r6
            char r2 = CancelReason     // Catch:{ all -> 0x0085 }
            long r6 = (long) r2     // Catch:{ all -> 0x0085 }
            long r4 = r4 ^ r6
            int r2 = (int) r4     // Catch:{ all -> 0x0085 }
            char r2 = (char) r2     // Catch:{ all -> 0x0085 }
            r12[r3] = r2     // Catch:{ all -> 0x0085 }
            int r3 = r3 + 1
            com.geocomply.internal.then.values = r3     // Catch:{ all -> 0x0085 }
            goto L_0x003b
        L_0x007c:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x0085 }
            r8.<init>(r12)     // Catch:{ all -> 0x0085 }
            monitor-exit(r0)     // Catch:{ all -> 0x0085 }
            r13[r1] = r8
            return
        L_0x0085:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onBluetoothDisable.BuildConfig(char, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Object[]):void");
    }

    public final Object valueOf(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String[] strArr) {
        String[] strArr2 = strArr;
        Object[] objArr = new Object[1];
        BuildConfig((char) ((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 22986), "뾪咾쫀䁙", "솩瓩ꠕ늺", "?粏｡ࡃⴌ藓?釿磊蛊쿕榀ᔺ", Color.green(0), objArr);
        String intern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        values("\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000", new int[]{281, 24, 0, 10}, false, objArr2);
        Log.i(intern, ((String) objArr2[0]).intern());
        HashMap hashMap = new HashMap();
        Object[] objArr3 = new Object[1];
        values("\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{154, 12, 0, 1}, true, objArr3);
        String intern2 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        values("\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", new int[]{f.SDK_ASSET_ILLUSTRATION_ETH_WITH_PLAID_VALUE, 30, 0, 0}, false, objArr4);
        hashMap.put(intern2, ((String) objArr4[0]).intern());
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.object();
            Object[] objArr5 = new Object[1];
            values("\u0000\u0001\u0000\u0000", new int[]{196, 4, 58, 0}, true, objArr5);
            jSONStringer.key(((String) objArr5[0]).intern()).value(str2);
            Object[] objArr6 = new Object[1];
            values("\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001", new int[]{203, 12, 143, 9}, true, objArr6);
            jSONStringer.key(((String) objArr6[0]).intern()).value(str6);
            Object[] objArr7 = new Object[1];
            values("\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001", new int[]{215, 10, 171, 1}, false, objArr7);
            jSONStringer.key(((String) objArr7[0]).intern()).value(str12);
            Object[] objArr8 = new Object[1];
            BuildConfig((char) (-1 - TextUtils.indexOf("", '0', 0, 0)), "ஆᢐ", "솩瓩ꠕ늺", "觼瘪톭彨팻꿼⑄", (ViewConfiguration.getLongPressTimeout() >> 16) - 1878292753, objArr8);
            jSONStringer.key(((String) objArr8[0]).intern()).value(str13);
            Object[] objArr9 = new Object[1];
            BuildConfig((char) (ViewConfiguration.getLongPressTimeout() >> 16), "뽰瀬ቡ弇", "솩瓩ꠕ늺", "戄뼂逕䵲쏄䆩쮶︂", -1 - TextUtils.lastIndexOf("", '0', 0, 0), objArr9);
            jSONStringer.key(((String) objArr9[0]).intern()).value(str14);
            Object[] objArr10 = new Object[1];
            BuildConfig((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "胏ⴖ딲", "솩瓩ꠕ늺", "︲ʂ禽吃㳭篒嶼", Color.red(0), objArr10);
            jSONStringer.key(((String) objArr10[0]).intern()).value(str7);
            Object[] objArr11 = new Object[1];
            BuildConfig((char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 16975), "⺁툊伌셂", "솩瓩ꠕ늺", "忯ʴⲰ銴麍ꑸ縨䇨쌿헜⡍迲頁饋꬙햡䤗䦁", ViewConfiguration.getScrollBarSize() >> 8, objArr11);
            jSONStringer.key(((String) objArr11[0]).intern()).value(str8);
            Object[] objArr12 = new Object[1];
            BuildConfig((char) (-1 - TextUtils.indexOf("", '0', 0, 0)), "傚즚읟₯", "솩瓩ꠕ늺", "폻픳?鲭ᡖП㦬㤿ケꉒ翞诱", ViewConfiguration.getScrollBarSize() >> 8, objArr12);
            jSONStringer.key(((String) objArr12[0]).intern()).value(str9);
            Object[] objArr13 = new Object[1];
            BuildConfig((char) Color.argb(0, 0, 0, 0), "⁶ᤓ?፝", "솩瓩ꠕ늺", "ꃢ熣Ｏ໢ⵘ䪫", TextUtils.getTrimmedLength(""), objArr13);
            jSONStringer.key(((String) objArr13[0]).intern()).value(str3);
            Object[] objArr14 = new Object[1];
            BuildConfig((char) (55283 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))), "떕ꝗ姗", "솩瓩ꠕ늺", "邥⭜", KeyEvent.keyCodeFromString(""), objArr14);
            jSONStringer.key(((String) objArr14[0]).intern()).value(str4);
            Object[] objArr15 = new Object[1];
            values("\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{260, 8, 0, 4}, true, objArr15);
            jSONStringer.key(((String) objArr15[0]).intern()).value(str5);
            Object[] objArr16 = new Object[1];
            values("\u0001\u0001\u0001\u0000\u0000\u0001", new int[]{305, 6, 0, 2}, true, objArr16);
            jSONStringer.key(((String) objArr16[0]).intern()).value(str10);
            Object[] objArr17 = new Object[1];
            values("\u0001\u0000", new int[]{311, 2, 0, 0}, false, objArr17);
            jSONStringer.key(((String) objArr17[0]).intern()).value(str11);
            Object[] objArr18 = new Object[1];
            values("\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001", new int[]{268, 9, 0, 7}, false, objArr18);
            jSONStringer.key(((String) objArr18[0]).intern()).value(((Class) getCode.CancelReason((KeyEvent.getMaxKeyCode() >> 16) + 50, 8468 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) (View.resolveSizeAndState(0, 0, 0) + 8406))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null));
            Object[] objArr19 = new Object[1];
            BuildConfig((char) (TextUtils.indexOf("", '0', 0, 0) + 1), "렘肒摄渾", "솩瓩ꠕ늺", "캈魯㥢譃昃〓Đ䮝", ViewConfiguration.getJumpTapTimeout() >> 16, objArr19);
            jSONStringer.key(((String) objArr19[0]).intern()).value(str15);
            Object[] objArr20 = new Object[1];
            BuildConfig((char) (10930 - Color.blue(0)), "ẙ馏닷截", "솩瓩ꠕ늺", "愓㹵㻯꟒뮯澜Ŀꨔ붼냮㱭ᆜ陖瀍", -140931298 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr20);
            jSONStringer.key(((String) objArr20[0]).intern()).value(str16);
            Object[] objArr21 = new Object[1];
            values("\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{313, 15, 0, 0}, true, objArr21);
            jSONStringer.key(((String) objArr21[0]).intern()).value(str17);
            Object[] objArr22 = new Object[1];
            BuildConfig((char) ((ViewConfiguration.getTouchSlop() >> 8) + 3334), "뇨㇇ٴ䌍", "솩瓩ꠕ늺", "♖삳?釄䀹㭼짋揻汖䳺彔땕䁊毼ﴛƺ郘", 1949419441 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr22);
            jSONStringer.key(((String) objArr22[0]).intern()).value(str18);
            Object[] objArr23 = new Object[1];
            BuildConfig((char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 45978), "⁣豦骐ﺳ", "솩瓩ꠕ늺", "シ颒Ꜥ", -1869847008 + (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr23);
            jSONStringer.key(((String) objArr23[0]).intern()).array();
            if (!(strArr2 == null)) {
                int i10 = ClientDeviceConfigListenerNotFoundException + 3;
                put = i10 % 128;
                int i11 = i10 % 2;
                int length = strArr2.length;
                int i12 = 0;
                while (true) {
                    if ((i12 < length ? ')' : 2) != ')') {
                        break;
                    }
                    jSONStringer.value(strArr2[i12]);
                    i12++;
                    int i13 = put + 45;
                    ClientDeviceConfigListenerNotFoundException = i13 % 128;
                    int i14 = i13 % 2;
                }
            }
            jSONStringer.endArray();
            jSONStringer.endObject();
        } catch (JSONException e10) {
            e10.printStackTrace();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
        onBluetoothPermissionNotGranted.values CancelReason2 = new onBluetoothPermissionNotGranted.values().values(30000).CancelReason(30000);
        String jSONStringer2 = jSONStringer.toString();
        Object[] objArr24 = new Object[1];
        values("\u0001\u0001\u0000\u0001", new int[]{277, 4, 3, 4}, false, objArr24);
        try {
            return values(str, hashMap, jSONStringer2, ((String) objArr24[0]).intern(), CancelReason2, (isMyIpServiceRunning) null, (ILogger) ((Class) getCode.CancelReason(TextUtils.indexOf("", '0', 0, 0) + 44, 10251 - MotionEvent.axisFromString(""), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 1))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null));
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th3;
        }
    }

    private Object values(String str, Map<String, String> map, String str2, String str3, onBluetoothPermissionNotGranted.values values2, isMyIpServiceRunning ismyipservicerunning, ILogger iLogger) {
        int i10 = ClientDeviceConfigListenerNotFoundException + 19;
        put = i10 % 128;
        int i11 = i10 % 2;
        long packedPositionForChild = ExpandableListView.getPackedPositionForChild(0, 0);
        char c10 = Matrix.MATRIX_TYPE_RANDOM_LT;
        Object[] objArr = new Object[1];
        BuildConfig((char) (22985 - (packedPositionForChild > 0 ? 1 : (packedPositionForChild == 0 ? 0 : -1))), "뾪咾쫀䁙", "솩瓩ꠕ늺", "?粏｡ࡃⴌ藓?釿磊蛊쿕榀ᔺ", ViewConfiguration.getMaximumDrawingCacheSize() >> 24, objArr);
        String intern = ((String) objArr[0]).intern();
        Locale locale = values.getCode;
        Object[] objArr2 = new Object[1];
        values("\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001", new int[]{55, 99, 91, 29}, true, objArr2);
        Log.d(intern, String.format(locale, ((String) objArr2[0]).intern(), new Object[]{str, String.valueOf(map), str2, str3, values2, String.valueOf(ismyipservicerunning)}));
        if ((this.BuildConfig != null ? Matrix.MATRIX_TYPE_RANDOM_LT : '&') != '&') {
            int i12 = put + 119;
            ClientDeviceConfigListenerNotFoundException = i12 % 128;
            int i13 = i12 % 2;
            if (!values()) {
                c10 = '3';
            }
            if (c10 == '3') {
                int i14 = ClientDeviceConfigListenerNotFoundException + 51;
                put = i14 % 128;
                int i15 = i14 % 2;
                return valueOf();
            }
        }
        Object values3 = values(onBluetoothPermissionNotGranted.getCode(str, map, str2, str3, values2, iLogger), ismyipservicerunning, iLogger);
        int i16 = put + 45;
        ClientDeviceConfigListenerNotFoundException = i16 % 128;
        int i17 = i16 % 2;
        return values3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void values(com.geocomply.internal.isMyIpServiceRunning r17, java.lang.String r18, int r19, java.lang.String r20, java.util.List<java.security.cert.X509Certificate> r21, com.geocomply.internal.GeoComplyClientBootBroadcastReceiver r22) {
        /*
            r16 = this;
            r0 = r19
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2 = 4
            int[] r3 = new int[r2]
            r3 = {154, 12, 0, 1} // fill-array
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.String r7 = "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001"
            values(r7, r3, r5, r6)
            r3 = 0
            r6 = r6[r3]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = r6.intern()
            int[] r7 = new int[r2]
            r7 = {346, 29, 135, 14} // fill-array
            java.lang.Object[] r8 = new java.lang.Object[r5]
            java.lang.String r9 = "\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001"
            values(r9, r7, r3, r8)
            r7 = r8[r3]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = r7.intern()
            r4.put(r6, r7)
            com.geocomply.internal.onBluetoothPermissionNotGranted$values r6 = new com.geocomply.internal.onBluetoothPermissionNotGranted$values
            r6.<init>()
            com.geocomply.internal.onBluetoothPermissionNotGranted$values r6 = r6.values((int) r0)
            com.geocomply.internal.onBluetoothPermissionNotGranted$values r7 = r6.CancelReason((int) r0)
            r8 = 0
            r6 = 0
            r10 = 2
            java.net.URL r0 = new java.net.URL     // Catch:{ Exception -> 0x00a9 }
            r11 = r18
            r0.<init>(r11)     // Catch:{ Exception -> 0x00a7 }
            java.lang.String r0 = r0.getHost()     // Catch:{ Exception -> 0x00a7 }
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x009e }
            r12[r5] = r0     // Catch:{ all -> 0x009e }
            r12[r3] = r21     // Catch:{ all -> 0x009e }
            long r13 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x009e }
            int r0 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            int r0 = r0 + 43
            int r13 = android.view.View.MeasureSpec.getMode(r3)     // Catch:{ all -> 0x009e }
            int r13 = r13 + 8571
            r14 = 33512(0x82e8, float:4.696E-41)
            int r15 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x009e }
            int r15 = r15 >> 16
            int r14 = r14 - r15
            char r14 = (char) r14     // Catch:{ all -> 0x009e }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r14)     // Catch:{ all -> 0x009e }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x009e }
            java.lang.String r13 = "getCode"
            java.lang.Class[] r14 = new java.lang.Class[r10]     // Catch:{ all -> 0x009e }
            java.lang.Class<java.util.List> r15 = java.util.List.class
            r14[r3] = r15     // Catch:{ all -> 0x009e }
            r14[r5] = r1     // Catch:{ all -> 0x009e }
            java.lang.reflect.Method r0 = r0.getMethod(r13, r14)     // Catch:{ all -> 0x009e }
            java.lang.Object r0 = r0.invoke(r6, r12)     // Catch:{ all -> 0x009e }
            com.geocomply.internal.onBluetoothPermissionNotGranted$BuildConfig r0 = (com.geocomply.internal.onBluetoothPermissionNotGranted.BuildConfig) r0     // Catch:{ all -> 0x009e }
            r7.CancelReason((com.geocomply.internal.onBluetoothPermissionNotGranted.BuildConfig) r0)     // Catch:{ Exception -> 0x00a7 }
            r0 = r22
            r7.BuildConfig((com.geocomply.internal.GeoComplyClientBootBroadcastReceiver) r0)     // Catch:{ Exception -> 0x00a7 }
            int r0 = put
            int r0 = r0 + 33
            int r1 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r1
            int r0 = r0 % r10
            goto L_0x0106
        L_0x009e:
            r0 = move-exception
            java.lang.Throwable r12 = r0.getCause()     // Catch:{ Exception -> 0x00a7 }
            if (r12 == 0) goto L_0x00a6
            throw r12     // Catch:{ Exception -> 0x00a7 }
        L_0x00a6:
            throw r0     // Catch:{ Exception -> 0x00a7 }
        L_0x00a7:
            r0 = move-exception
            goto L_0x00ac
        L_0x00a9:
            r0 = move-exception
            r11 = r18
        L_0x00ac:
            int[] r12 = new int[r2]
            r12 = {375, 69, 0, 34} // fill-array
            java.lang.Object[] r13 = new java.lang.Object[r5]
            java.lang.String r14 = "\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000"
            values(r14, r12, r3, r13)
            r12 = r13[r3]
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r12 = r12.intern()
            java.lang.Object[] r13 = new java.lang.Object[r5]
            java.lang.String r14 = r0.getMessage()
            r13[r3] = r14
            r14 = 3
            java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ all -> 0x0156 }
            r15[r10] = r13     // Catch:{ all -> 0x0156 }
            r15[r5] = r12     // Catch:{ all -> 0x0156 }
            r15[r3] = r0     // Catch:{ all -> 0x0156 }
            int r0 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0156 }
            int r0 = r0 >> 16
            int r0 = 41 - r0
            float r12 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0156 }
            r13 = 0
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            int r12 = r12 + 10023
            int r13 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0156 }
            int r13 = r13 >> 16
            int r13 = 12278 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x0156 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r12, r13)     // Catch:{ all -> 0x0156 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0156 }
            java.lang.String r12 = "values"
            java.lang.Class[] r13 = new java.lang.Class[r14]     // Catch:{ all -> 0x0156 }
            java.lang.Class<java.lang.Throwable> r14 = java.lang.Throwable.class
            r13[r3] = r14     // Catch:{ all -> 0x0156 }
            r13[r5] = r1     // Catch:{ all -> 0x0156 }
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            r13[r10] = r1     // Catch:{ all -> 0x0156 }
            java.lang.reflect.Method r0 = r0.getMethod(r12, r13)     // Catch:{ all -> 0x0156 }
            r0.invoke(r6, r15)     // Catch:{ all -> 0x0156 }
        L_0x0106:
            int[] r0 = new int[r2]
            r0 = {277, 4, 3, 4} // fill-array
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r2 = "\u0001\u0001\u0000\u0001"
            values(r2, r0, r3, r1)
            r0 = r1[r3]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            int r1 = android.graphics.Color.alpha(r3)     // Catch:{ all -> 0x014d }
            int r1 = 41 - r1
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r8)     // Catch:{ all -> 0x014d }
            int r2 = 10023 - r2
            int r3 = android.widget.ExpandableListView.getPackedPositionType(r8)     // Catch:{ all -> 0x014d }
            int r3 = 12278 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x014d }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)     // Catch:{ all -> 0x014d }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x014d }
            java.lang.String r2 = "BuildConfig"
            java.lang.reflect.Method r1 = r1.getMethod(r2, r6)     // Catch:{ all -> 0x014d }
            java.lang.Object r1 = r1.invoke(r6, r6)     // Catch:{ all -> 0x014d }
            r9 = r1
            com.geocomply.interfaces.ILogger r9 = (com.geocomply.interfaces.ILogger) r9     // Catch:{ all -> 0x014d }
            r2 = r16
            r3 = r18
            r5 = r20
            r6 = r0
            r8 = r17
            r2.BuildConfig(r3, r4, r5, r6, r7, r8, r9)
            return
        L_0x014d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0155
            throw r1
        L_0x0155:
            throw r0
        L_0x0156:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x015e
            throw r1
        L_0x015e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onBluetoothDisable.values(com.geocomply.internal.isMyIpServiceRunning, java.lang.String, int, java.lang.String, java.util.List, com.geocomply.internal.GeoComplyClientBootBroadcastReceiver):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008a, code lost:
        if ((((java.lang.Boolean) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(64 - android.text.TextUtils.indexOf("", ""), 10064 - android.os.Process.getGidForName(""), (char) (14514 - (android.view.ViewConfiguration.getJumpTapTimeout() >> 16)))).getMethod("getCode", (java.lang.Class[]) null).invoke((java.lang.Object) null, (java.lang.Object[]) null)).booleanValue()) != true) goto L_0x00f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00e2, code lost:
        if (((java.lang.Boolean) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.view.MotionEvent.axisFromString("") + 65, android.view.View.resolveSize(0, 0) + 10065, (char) (android.view.Gravity.getAbsoluteGravity(0, 0) + 14514))).getMethod("getCode", (java.lang.Class[]) null).invoke((java.lang.Object) null, (java.lang.Object[]) null)).booleanValue() != false) goto L_0x00e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00fa, code lost:
        if (r0.getActiveNetworkInfo() == null) goto L_0x00fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00fc, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00fd, code lost:
        r0 = put + 121;
        ClientDeviceConfigListenerNotFoundException = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0107, code lost:
        if ((r0 % 2) != 0) goto L_0x010f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
        r0 = 9 / 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x010c, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x010f, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean values() {
        /*
            r14 = this;
            int r0 = ClientDeviceConfigListenerNotFoundException
            int r1 = r0 + 51
            int r2 = r1 % 128
            put = r2
            int r1 = r1 % 2
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0010
            r1 = 1
            goto L_0x0011
        L_0x0010:
            r1 = 0
        L_0x0011:
            r4 = 0
            if (r1 == r2) goto L_0x0119
            android.content.Context r1 = r14.BuildConfig
            r5 = 5
            if (r1 == 0) goto L_0x001b
            r6 = 5
            goto L_0x001d
        L_0x001b:
            r6 = 57
        L_0x001d:
            if (r6 == r5) goto L_0x0020
            return r3
        L_0x0020:
            int r0 = r0 + 29
            int r5 = r0 % 128
            put = r5
            int r0 = r0 % 2
            r5 = 69
            if (r0 == 0) goto L_0x002f
            r0 = 69
            goto L_0x0031
        L_0x002f:
            r0 = 19
        L_0x0031:
            java.lang.String r6 = "getCode"
            java.lang.String r7 = ""
            if (r0 == r5) goto L_0x0096
            int r0 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r0 = r0 >> 16
            char r8 = (char) r0
            int r12 = android.view.KeyEvent.keyCodeFromString(r7)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r9 = "尚췎༛"
            java.lang.String r10 = "솩瓩ꠕ늺"
            java.lang.String r11 = "ᤶ죦ꎹ䋠拁ꄮ䒎䄠츖ഹ"
            r13 = r0
            BuildConfig(r8, r9, r10, r11, r12, r13)
            r0 = r0[r3]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.Object r0 = r1.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            int r1 = android.text.TextUtils.indexOf(r7, r7)     // Catch:{ all -> 0x008d }
            int r1 = 64 - r1
            int r5 = android.os.Process.getGidForName(r7)     // Catch:{ all -> 0x008d }
            int r5 = 10064 - r5
            int r7 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x008d }
            int r7 = r7 >> 16
            int r7 = 14514 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x008d }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r5, r7)     // Catch:{ all -> 0x008d }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x008d }
            java.lang.reflect.Method r1 = r1.getMethod(r6, r4)     // Catch:{ all -> 0x008d }
            java.lang.Object r1 = r1.invoke(r4, r4)     // Catch:{ all -> 0x008d }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x008d }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x008d }
            if (r1 == 0) goto L_0x0089
            r1 = 1
            goto L_0x008a
        L_0x0089:
            r1 = 0
        L_0x008a:
            if (r1 == r2) goto L_0x00e4
            goto L_0x00f6
        L_0x008d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0095
            throw r1
        L_0x0095:
            throw r0
        L_0x0096:
            int r0 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r0 = r0 / 121
            char r8 = (char) r0
            int r12 = android.view.KeyEvent.keyCodeFromString(r7)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r9 = "尚췎༛"
            java.lang.String r10 = "솩瓩ꠕ늺"
            java.lang.String r11 = "ᤶ죦ꎹ䋠拁ꄮ䒎䄠츖ഹ"
            r13 = r0
            BuildConfig(r8, r9, r10, r11, r12, r13)
            r0 = r0[r3]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.Object r0 = r1.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            int r1 = android.view.MotionEvent.axisFromString(r7)     // Catch:{ all -> 0x0110 }
            int r1 = r1 + 65
            int r5 = android.view.View.resolveSize(r3, r3)     // Catch:{ all -> 0x0110 }
            int r5 = r5 + 10065
            int r7 = android.view.Gravity.getAbsoluteGravity(r3, r3)     // Catch:{ all -> 0x0110 }
            int r7 = r7 + 14514
            char r7 = (char) r7     // Catch:{ all -> 0x0110 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r5, r7)     // Catch:{ all -> 0x0110 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0110 }
            java.lang.reflect.Method r1 = r1.getMethod(r6, r4)     // Catch:{ all -> 0x0110 }
            java.lang.Object r1 = r1.invoke(r4, r4)     // Catch:{ all -> 0x0110 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0110 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0110 }
            if (r1 == 0) goto L_0x00f6
        L_0x00e4:
            android.net.Network r0 = r0.getActiveNetwork()
            if (r0 == 0) goto L_0x00f5
            int r0 = ClientDeviceConfigListenerNotFoundException
            int r0 = r0 + 67
            int r1 = r0 % 128
            put = r1
            int r0 = r0 % 2
            return r2
        L_0x00f5:
            return r3
        L_0x00f6:
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()
            if (r0 == 0) goto L_0x00fd
            return r2
        L_0x00fd:
            int r0 = put
            int r0 = r0 + 121
            int r1 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x010f
            r0 = 9
            int r0 = r0 / r3
            return r3
        L_0x010d:
            r0 = move-exception
            throw r0
        L_0x010f:
            return r3
        L_0x0110:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0118
            throw r1
        L_0x0118:
            throw r0
        L_0x0119:
            throw r4     // Catch:{ all -> 0x011a }
        L_0x011a:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onBluetoothDisable.values():boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void values(java.lang.String r12, int[] r13, boolean r14, java.lang.Object[] r15) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onBluetoothDisable.values(java.lang.String, int[], boolean, java.lang.Object[]):void");
    }
}
