package com.geocomply.location;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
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
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.common.base.Ascii;
import com.plaid.internal.f;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public class WarmingUpLocationProvidersService extends Service {
    public static char BuildConfig = '\u0000';
    public static char CancelReason = '\u0000';
    public static char ClientDeviceConfigListenerNotFoundException = '\u0000';
    private static int EncryptRequestException = 0;
    public static char getCode = '\u0000';
    private static int init = 1;
    private static Handler put;
    public static char[] valueOf;
    public static boolean values = false;
    private Handler CustomFields$3f3303bb;
    private LocationListener DependenciesNotFoundException;
    private LocationListener DisabledBluetoothException;
    private String DisabledIndoorGeolocationException;
    private com.google.android.gms.location.LocationListener Error;
    private HandlerThread clear;
    private LocationRequest fromCode;
    private int get = 0;
    private boolean getCustomFields = false;
    private GoogleApiClient getMessage;
    private LocationManager keySet;
    private boolean remove;

    static {
        BuildConfig();
        int i10 = init + 83;
        EncryptRequestException = i10 % 128;
        if ((i10 % 2 != 0 ? ':' : '@') != '@') {
            throw null;
        }
    }

    public WarmingUpLocationProvidersService() {
        Throwable cause;
        try {
            this.DependenciesNotFoundException = (LocationListener) ((Class) getCode.CancelReason(63 - ImageFormat.getBitsPerPixel(0), 7152 - View.resolveSize(0, 0), (char) (13972 - (ViewConfiguration.getScrollDefaultDelay() >> 16)))).getDeclaredConstructor(new Class[]{WarmingUpLocationProvidersService.class}).newInstance(new Object[]{this});
            try {
                this.Error = (com.google.android.gms.location.LocationListener) ((Class) getCode.CancelReason(TextUtils.indexOf("", '0', 0) + 65, 7216 - (Process.myTid() >> 22), (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 13082))).getDeclaredConstructor(new Class[]{WarmingUpLocationProvidersService.class}).newInstance(new Object[]{this});
                try {
                    this.DisabledBluetoothException = (LocationListener) ((Class) getCode.CancelReason(64 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), 7280 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (-1 - ExpandableListView.getPackedPositionChild(0)))).getDeclaredConstructor(new Class[]{WarmingUpLocationProvidersService.class}).newInstance(new Object[]{this});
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
    }

    static void BuildConfig() {
        valueOf = new char[]{'C', Ascii.MAX, 'w', '~', 128, 'r', 'j', Matrix.MATRIX_TYPE_RANDOM_UT, Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'r', 'l', '0', 'i', 's', '[', 'Y', 'n', 'm', 'g', 'g', 'i', ']', 'V', 'A', '>', '^', '`', 'c', '*', Matrix.MATRIX_TYPE_ZERO, 'V', 'O', 'I', Matrix.MATRIX_TYPE_RANDOM_LT, '[', 'Y', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'K', 'D', 'F', 'O', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'P', 'Q', 'W', 'V', 'N', Matrix.MATRIX_TYPE_RANDOM_LT, 'N', 'J', 'B', 'I', 'M', Matrix.MATRIX_TYPE_RANDOM_UT, 'P', 'I', 'S', 'V', 'N', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'Q', 'F', Matrix.MATRIX_TYPE_RANDOM_LT, 'P', 'K', 'I', 'G', 'J', 'P', 'V', 'V', 'N', Matrix.MATRIX_TYPE_RANDOM_LT, 'N', 'J', 'I', 'S', Matrix.MATRIX_TYPE_RANDOM_LT, 'Q', 'W', '$', 'N', 'P', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'W', 'S', 'M', 'X', 'Y', Matrix.MATRIX_TYPE_RANDOM_UT, ']', Matrix.MATRIX_TYPE_ZERO, 'P', 'W', 'X', 'P', 'T', 'S', 'O', 'K', Matrix.MATRIX_TYPE_RANDOM_REGULAR, '`', '\\', 'M', 'Q', Matrix.MATRIX_TYPE_ZERO, '`', 'b', 'S', 'P', 'V', ']', 'a', 'Y', '^', '\\', 'T', 'P', 'I', 'Q', Matrix.MATRIX_TYPE_RANDOM_UT, 'S', Matrix.MATRIX_TYPE_RANDOM_UT, '6', 'm', 'i', 'b', 'j', 'n', 'l', 'n', 'o', 211, 208, 214, 216, 217, 182, 183, 218, 209, 208, 218, 'Q', 166, 167, 132, '~', 158, 158, 162, 161, 158, 128, 257, 257, 254, 258, 246, 228, 207, 198, 226, '_', 192, 199, 203, 164, 151, 175, 169, 145, 166, 205, 207, 209, 167, 168, 207, 204, 165, 160, 198, 206, 208, 183, 150, 159, 180, 188, 202, 200, 192, 200, 208, 168, 165, 204, 202, 204, '9', 'n', '`', 'b', 'j', 'b', 'j', 'l', '^', 'V', 'A', '@', 'c', 'q', 'o', '_', 'Y', 'l', 'u', 's', 's', 238, 236, 228, 236, 228, 222, 230, 238, 246, 223, 221, 241, 243, 229, 194, 195, 216, '2', 'l', 'j', 'b', 'j', 'r', 'J', 'G', 'n', 'l', 'n', 'j', 'b', 'i', 'm', 'F', 'B', 'd', 'l', 't', ']', '3', 'C', 'j', 'k', 'l', 'p', 'o', 'q', 's', 'I', 'B', 'h', 'j', 'h', 'o', 'K', 'G', 'n', 'l', 'n', 'r', 'j', 'd', 'm', '^', '9', 'A', 'V', 'Q', 161, 140, 133, 166, 188, 'O', 162, 168, Matrix.MATRIX_TYPE_ZERO, 197, 174, 173, 212, 208, 201, 209, 213, 211, 213, 174, 175, 209, 210, 214, 210, 213, 218, 213, 211, 213, 174, 178, 214, 207, 209, 207, 169, 178, 211, 208, 214, 210, 210, 209, 170, 177, 217, 175, 154, 178, 184, 188, 189, 168, ')', 'Q', 'K', '3', 'H', 'r', 'J', 'C', 'j', 'k', 'k', 'o', 'i', 'l', 'K', 'G', 'i', 'f', 'o', 'K', 'G', 'n', 'l', 'n', 's', 'n', 'k', 'o', 'k', 'j', 'H', 'G', 'n', 'l', 'n', 'j', 'b', 'i', 'm', 'F', 'G', '^', '=', 'A', 'V', '2', 'i', 'l', 'n', 'p', 's', 'u', '+', 'V', 'A', '=', '^', 'G', 'F', 'm', 'i', 'b', 'j', 'n', 'l', 'n', 'G', 'H', 'j', 'k', 'o', 'k', 'n', 's', 'n', 'l', 'n', 'G', 'K', 'o', 'h', 'j', 'h', 'B', 'K', 'l', 'i', 'o', 'k', 'k', 'j', 'C', 'J', 'r', 'H', '7', 'Y', 'l', 'u', 's', 'p', 'n', 16, 'E', 'g', 'd', 'f', Matrix.MATRIX_TYPE_RANDOM_UT, '8', 'A', 'V', 'e', 'l', 'd', 'f', 'o', 't', 'k', '\\', '9', Matrix.MATRIX_TYPE_RANDOM_LT, 'm', 'f', '^'};
        CancelReason = 945;
        ClientDeviceConfigListenerNotFoundException = 40549;
        getCode = 56034;
        BuildConfig = 11525;
    }

    public static /* synthetic */ void BuildConfig(WarmingUpLocationProvidersService warmingUpLocationProvidersService) {
        int i10 = init + 35;
        EncryptRequestException = i10 % 128;
        int i11 = i10 % 2;
        warmingUpLocationProvidersService.fromCode();
        int i12 = EncryptRequestException + 37;
        init = i12 % 128;
        int i13 = i12 % 2;
    }

    public static /* synthetic */ void CancelReason(WarmingUpLocationProvidersService warmingUpLocationProvidersService) {
        int i10 = EncryptRequestException + 35;
        init = i10 % 128;
        char c10 = i10 % 2 == 0 ? '4' : 'c';
        warmingUpLocationProvidersService.valueOf();
        if (c10 == '4') {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v25, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void ClientDeviceConfigListenerNotFoundException() {
        /*
            r15 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            int r1 = EncryptRequestException
            int r1 = r1 + 71
            int r2 = r1 % 128
            init = r2
            r2 = 2
            int r1 = r1 % r2
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> 8
            int r1 = 8 - r1
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r5 = "?ञ奐텓覒燇況"
            getCode(r5, r1, r4)
            r1 = 0
            r4 = r4[r1]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x0232 }
            r5[r1] = r4     // Catch:{ all -> 0x0232 }
            r4 = 0
            float r6 = android.util.TypedValue.complexToFraction(r1, r4, r4)     // Catch:{ all -> 0x0232 }
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            int r6 = r6 + 41
            int r7 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0232 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0232 }
            int r7 = r7 + 10025
            int r8 = android.os.Process.myPid()     // Catch:{ all -> 0x0232 }
            int r8 = r8 >> 22
            int r8 = 12278 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x0232 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r7, r8)     // Catch:{ all -> 0x0232 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0232 }
            java.lang.String r7 = "values"
            java.lang.Class[] r8 = new java.lang.Class[r3]     // Catch:{ all -> 0x0232 }
            r8[r1] = r0     // Catch:{ all -> 0x0232 }
            java.lang.reflect.Method r6 = r6.getMethod(r7, r8)     // Catch:{ all -> 0x0232 }
            r7 = 0
            r6.invoke(r7, r5)     // Catch:{ all -> 0x0232 }
            com.google.android.gms.common.api.GoogleApiClient r5 = r15.getMessage
            if (r5 == 0) goto L_0x0068
            boolean r5 = r5.isConnected()
            if (r5 == 0) goto L_0x0062
            r5 = 0
            goto L_0x0063
        L_0x0062:
            r5 = 1
        L_0x0063:
            if (r5 == 0) goto L_0x0066
            goto L_0x0068
        L_0x0066:
            r5 = 1
            goto L_0x0069
        L_0x0068:
            r5 = 0
        L_0x0069:
            r15.getCustomFields = r5
            r6 = 35
            if (r5 == 0) goto L_0x0072
            r5 = 35
            goto L_0x0074
        L_0x0072:
            r5 = 75
        L_0x0074:
            r8 = 0
            java.lang.String r10 = "getCode"
            r11 = 48
            java.lang.String r12 = ""
            if (r5 == r6) goto L_0x00c9
            int r2 = android.view.ViewConfiguration.getScrollBarSize()
            int r2 = r2 >> 8
            int r2 = 30 - r2
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r5 = "?ञ橥浌助帧꒘磳㷦逑㪖㏥蚍렚ｇꌻ峭얳眄轜鰉鰁锠㰅況"
            getCode(r5, r2, r4)
            r2 = r4[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x00c0 }
            r4[r1] = r2     // Catch:{ all -> 0x00c0 }
            int r2 = android.text.TextUtils.indexOf(r12, r11, r1)     // Catch:{ all -> 0x00c0 }
            int r2 = r2 + 42
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch:{ all -> 0x00c0 }
            int r5 = 10024 - r5
            long r11 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x00c0 }
            int r6 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            int r6 = r6 + 12277
            char r6 = (char) r6     // Catch:{ all -> 0x00c0 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r5, r6)     // Catch:{ all -> 0x00c0 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x00c0 }
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x00c0 }
            r3[r1] = r0     // Catch:{ all -> 0x00c0 }
            java.lang.reflect.Method r0 = r2.getMethod(r10, r3)     // Catch:{ all -> 0x00c0 }
            r0.invoke(r7, r4)     // Catch:{ all -> 0x00c0 }
            return
        L_0x00c0:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00c8
            throw r1
        L_0x00c8:
            throw r0
        L_0x00c9:
            int r5 = init
            int r5 = r5 + 7
            int r6 = r5 % 128
            EncryptRequestException = r6
            int r5 = r5 % r2
            java.lang.String r6 = "remove"
            if (r5 != 0) goto L_0x01f6
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x01ed }
            r5[r1] = r15     // Catch:{ all -> 0x01ed }
            float r13 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x01ed }
            int r4 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            int r4 = 63 - r4
            int r13 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x01ed }
            int r13 = r13 >> 8
            int r13 = r13 + 11027
            int r14 = android.text.TextUtils.indexOf(r12, r11, r1, r1)     // Catch:{ all -> 0x01ed }
            int r14 = r14 + 30575
            char r14 = (char) r14     // Catch:{ all -> 0x01ed }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r13, r14)     // Catch:{ all -> 0x01ed }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x01ed }
            java.lang.Class[] r13 = new java.lang.Class[r3]     // Catch:{ all -> 0x01ed }
            java.lang.Class<android.content.Context> r14 = android.content.Context.class
            r13[r1] = r14     // Catch:{ all -> 0x01ed }
            java.lang.reflect.Method r4 = r4.getMethod(r6, r13)     // Catch:{ all -> 0x01ed }
            java.lang.Object r4 = r4.invoke(r7, r5)     // Catch:{ all -> 0x01ed }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x01ed }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x01ed }
            if (r4 == 0) goto L_0x010f
            r4 = 0
            goto L_0x0110
        L_0x010f:
            r4 = 1
        L_0x0110:
            if (r4 == 0) goto L_0x015b
            int r2 = android.text.TextUtils.lastIndexOf(r12, r11, r1, r1)
            int r2 = 46 - r2
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r5 = "?ञ봹㙔⢾఼ฺ鸚ᣠᛕᐰ紅眄轜??摎颤꺅Լ폔遹睻받秗䶒?쬡⾒溾㩥婻뒱⼊꺅Լ河⪽⠠탿풴嵱蘉挩⨁ശႆ"
            getCode(r5, r2, r4)
            r2 = r4[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x0152 }
            r4[r1] = r2     // Catch:{ all -> 0x0152 }
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0152 }
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            int r2 = r2 + 40
            int r5 = android.graphics.Color.green(r1)     // Catch:{ all -> 0x0152 }
            int r5 = 10024 - r5
            int r6 = android.text.TextUtils.indexOf(r12, r12)     // Catch:{ all -> 0x0152 }
            int r6 = r6 + 12278
            char r6 = (char) r6     // Catch:{ all -> 0x0152 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r5, r6)     // Catch:{ all -> 0x0152 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0152 }
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x0152 }
            r3[r1] = r0     // Catch:{ all -> 0x0152 }
            java.lang.reflect.Method r0 = r2.getMethod(r10, r3)     // Catch:{ all -> 0x0152 }
            r0.invoke(r7, r4)     // Catch:{ all -> 0x0152 }
            return
        L_0x0152:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x015a
            throw r1
        L_0x015a:
            throw r0
        L_0x015b:
            int r4 = init
            int r4 = r4 + 47
            int r5 = r4 % 128
            EncryptRequestException = r5
            int r4 = r4 % r2
            if (r4 == 0) goto L_0x0168
            r4 = 0
            goto L_0x0169
        L_0x0168:
            r4 = 1
        L_0x0169:
            if (r4 == 0) goto L_0x017e
            com.google.android.gms.location.LocationRequest r4 = r15.fromCode     // Catch:{ Exception -> 0x0191 }
            r5 = 102(0x66, float:1.43E-43)
            r4.setPriority(r5)     // Catch:{ Exception -> 0x0191 }
            com.google.android.gms.location.FusedLocationProviderApi r4 = com.google.android.gms.location.LocationServices.FusedLocationApi     // Catch:{ Exception -> 0x0191 }
            com.google.android.gms.common.api.GoogleApiClient r5 = r15.getMessage     // Catch:{ Exception -> 0x0191 }
            com.google.android.gms.location.LocationRequest r6 = r15.fromCode     // Catch:{ Exception -> 0x0191 }
            com.google.android.gms.location.LocationListener r8 = r15.Error     // Catch:{ Exception -> 0x0191 }
            r4.requestLocationUpdates((com.google.android.gms.common.api.GoogleApiClient) r5, (com.google.android.gms.location.LocationRequest) r6, (com.google.android.gms.location.LocationListener) r8)     // Catch:{ Exception -> 0x0191 }
            return
        L_0x017e:
            com.google.android.gms.location.LocationRequest r4 = r15.fromCode     // Catch:{ Exception -> 0x0191 }
            r5 = 17
            r4.setPriority(r5)     // Catch:{ Exception -> 0x0191 }
            com.google.android.gms.location.FusedLocationProviderApi r4 = com.google.android.gms.location.LocationServices.FusedLocationApi     // Catch:{ Exception -> 0x0191 }
            com.google.android.gms.common.api.GoogleApiClient r5 = r15.getMessage     // Catch:{ Exception -> 0x0191 }
            com.google.android.gms.location.LocationRequest r6 = r15.fromCode     // Catch:{ Exception -> 0x0191 }
            com.google.android.gms.location.LocationListener r8 = r15.Error     // Catch:{ Exception -> 0x0191 }
            r4.requestLocationUpdates((com.google.android.gms.common.api.GoogleApiClient) r5, (com.google.android.gms.location.LocationRequest) r6, (com.google.android.gms.location.LocationListener) r8)     // Catch:{ Exception -> 0x0191 }
            return
        L_0x0191:
            r4 = move-exception
            int r5 = android.view.Gravity.getAbsoluteGravity(r1, r1)
            int r5 = r5 + 62
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r8 = "?ञ봹㙔⢾఼ฺ鸚ᣠᛕᐰ紅眄轜??摎颤꺅Լ폔遹睻받秗䶒?쬡◐犊풝筿㩄ኘ랭獣긆鮑಺ᖧɲ瑧?攩覒燇況ᒳ鋌齸選◐犊顢軶灵ﶜ桠휣"
            getCode(r8, r5, r6)
            r5 = r6[r1]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r4 = r4.getMessage()
            r6[r1] = r4
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x01e4 }
            r4[r3] = r6     // Catch:{ all -> 0x01e4 }
            r4[r1] = r5     // Catch:{ all -> 0x01e4 }
            int r5 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x01e4 }
            int r5 = r5 >> 16
            int r5 = 41 - r5
            int r6 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x01e4 }
            int r6 = r6 >> 16
            int r6 = 10024 - r6
            int r8 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x01e4 }
            int r8 = r8 >> 16
            int r8 = r8 + 12278
            char r8 = (char) r8     // Catch:{ all -> 0x01e4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r8)     // Catch:{ all -> 0x01e4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x01e4 }
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x01e4 }
            r2[r1] = r0     // Catch:{ all -> 0x01e4 }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r2[r3] = r0     // Catch:{ all -> 0x01e4 }
            java.lang.reflect.Method r0 = r5.getMethod(r10, r2)     // Catch:{ all -> 0x01e4 }
            r0.invoke(r7, r4)     // Catch:{ all -> 0x01e4 }
            return
        L_0x01e4:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01ec
            throw r1
        L_0x01ec:
            throw r0
        L_0x01ed:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01f5
            throw r1
        L_0x01f5:
            throw r0
        L_0x01f6:
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch:{ all -> 0x0229 }
            r0[r1] = r15     // Catch:{ all -> 0x0229 }
            int r2 = android.text.TextUtils.indexOf(r12, r11)     // Catch:{ all -> 0x0229 }
            int r2 = r2 + 63
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch:{ all -> 0x0229 }
            int r4 = r4 + 11027
            int r5 = android.os.Process.getGidForName(r12)     // Catch:{ all -> 0x0229 }
            int r5 = r5 + 30575
            char r5 = (char) r5     // Catch:{ all -> 0x0229 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x0229 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0229 }
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x0229 }
            java.lang.Class<android.content.Context> r4 = android.content.Context.class
            r3[r1] = r4     // Catch:{ all -> 0x0229 }
            java.lang.reflect.Method r1 = r2.getMethod(r6, r3)     // Catch:{ all -> 0x0229 }
            java.lang.Object r0 = r1.invoke(r7, r0)     // Catch:{ all -> 0x0229 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0229 }
            r0.booleanValue()     // Catch:{ all -> 0x0229 }
            throw r7     // Catch:{ all -> 0x0227 }
        L_0x0227:
            r0 = move-exception
            throw r0
        L_0x0229:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0231
            throw r1
        L_0x0231:
            throw r0
        L_0x0232:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x023a
            throw r1
        L_0x023a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.location.WarmingUpLocationProvidersService.ClientDeviceConfigListenerNotFoundException():void");
    }

    public static /* synthetic */ Handler CustomFields$64b2e4d(WarmingUpLocationProvidersService warmingUpLocationProvidersService) {
        int i10 = init;
        int i11 = i10 + 3;
        EncryptRequestException = i11 % 128;
        int i12 = i11 % 2;
        Handler handler = warmingUpLocationProvidersService.CustomFields$3f3303bb;
        int i13 = i10 + 79;
        EncryptRequestException = i13 % 128;
        if (!(i13 % 2 != 0)) {
            return handler;
        }
        throw null;
    }

    private void fromCode() {
        Throwable cause;
        char c10;
        boolean z10;
        char c11;
        Class<String> cls = String.class;
        Object[] objArr = new Object[1];
        CancelReason("\u0000\u0000\u0000\u0000\u0001\u0001", new int[]{287, 6, 75, 0}, false, objArr);
        try {
            ((Class) getCode.CancelReason(41 - TextUtils.indexOf("", "", 0), 10024 - KeyEvent.normalizeMetaState(0), (char) (12278 - (ViewConfiguration.getLongPressTimeout() >> 16)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr[0]).intern()});
            try {
                if (((Boolean) ((Class) getCode.CancelReason(63 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 11026 - TextUtils.lastIndexOf("", '0', 0, 0), (char) (TextUtils.indexOf("", "") + 30574))).getMethod("remove", new Class[]{Context.class}).invoke((Object) null, new Object[]{this})).booleanValue()) {
                    c10 = Matrix.MATRIX_TYPE_RANDOM_LT;
                } else {
                    c10 = 19;
                }
                char c12 = 24;
                if (c10 != 19) {
                    LocationManager locationManager = this.keySet;
                    if (locationManager != null) {
                        int i10 = EncryptRequestException + 63;
                        init = i10 % 128;
                        if (i10 % 2 == 0) {
                            c12 = '1';
                        }
                        if (c12 != '1') {
                            Object[] objArr2 = new Object[1];
                            CancelReason("\u0000\u0001\u0001", new int[]{293, 3, 55, 0}, false, objArr2);
                            if (locationManager.isProviderEnabled(((String) objArr2[0]).intern())) {
                                c11 = 10;
                            } else {
                                c11 = 'V';
                            }
                            if (c11 == 'V') {
                                return;
                            }
                        } else {
                            Object[] objArr3 = new Object[1];
                            CancelReason("\u0000\u0001\u0001", new int[]{293, 3, 55, 0}, false, objArr3);
                            if (locationManager.isProviderEnabled(((String) objArr3[0]).intern())) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z10) {
                                return;
                            }
                        }
                        int i11 = init + 99;
                        EncryptRequestException = i11 % 128;
                        int i12 = i11 % 2;
                        try {
                            LocationManager locationManager2 = this.keySet;
                            Object[] objArr4 = new Object[1];
                            CancelReason("\u0000\u0001\u0001", new int[]{293, 3, 55, 0}, false, objArr4);
                            locationManager2.requestLocationUpdates(((String) objArr4[0]).intern(), 100, 0.0f, this.DependenciesNotFoundException);
                        } catch (SecurityException unused) {
                            Object[] objArr5 = new Object[1];
                            CancelReason("\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000", new int[]{296, 46, 103, 43}, false, objArr5);
                            ((Class) getCode.CancelReason((ViewConfiguration.getKeyRepeatDelay() >> 16) + 41, ExpandableListView.getPackedPositionType(0) + 10024, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 12277))).getMethod("BuildConfig", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr5[0]).intern()});
                        } catch (Throwable th2) {
                            if (cause != null) {
                                throw cause;
                            }
                            throw th2;
                        }
                    }
                } else {
                    Object[] objArr6 = new Object[1];
                    CancelReason("\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000", new int[]{342, 45, 0, 0}, true, objArr6);
                    try {
                        ((Class) getCode.CancelReason(41 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 10024 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (12278 - TextUtils.getTrimmedLength("")))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr6[0]).intern()});
                    } catch (Throwable th3) {
                        Throwable cause2 = th3.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th3;
                    }
                }
            } finally {
                cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
            }
        } finally {
            Throwable cause3 = th.getCause();
            if (cause3 != null) {
                throw cause3;
            }
        }
    }

    public static /* synthetic */ void getCode(WarmingUpLocationProvidersService warmingUpLocationProvidersService) {
        int i10 = init + 21;
        EncryptRequestException = i10 % 128;
        int i11 = i10 % 2;
        warmingUpLocationProvidersService.getCode();
        int i12 = EncryptRequestException + 85;
        init = i12 % 128;
        int i13 = i12 % 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void getMessage() {
        /*
            r13 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = ""
            r2 = 4
            int[] r2 = new int[r2]
            r2 = {444, 22, 0, 9} // fill-array
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r5 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000"
            CancelReason(r5, r2, r3, r4)
            r2 = 0
            r4 = r4[r2]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x020d }
            r5[r2] = r4     // Catch:{ all -> 0x020d }
            int r4 = android.os.Process.myPid()     // Catch:{ all -> 0x020d }
            int r4 = r4 >> 22
            int r4 = r4 + 41
            int r6 = android.text.TextUtils.indexOf(r1, r1)     // Catch:{ all -> 0x020d }
            int r6 = r6 + 10024
            int r7 = android.graphics.Color.green(r2)     // Catch:{ all -> 0x020d }
            int r7 = r7 + 12278
            char r7 = (char) r7     // Catch:{ all -> 0x020d }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r7)     // Catch:{ all -> 0x020d }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x020d }
            java.lang.String r6 = "values"
            java.lang.Class[] r7 = new java.lang.Class[r3]     // Catch:{ all -> 0x020d }
            r7[r2] = r0     // Catch:{ all -> 0x020d }
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x020d }
            r6 = 0
            r4.invoke(r6, r5)     // Catch:{ all -> 0x020d }
            r4 = 0
            r7 = 2
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x01a8 }
            r8[r2] = r13     // Catch:{ all -> 0x01a8 }
            int r9 = android.view.View.combineMeasuredStates(r2, r2)     // Catch:{ all -> 0x01a8 }
            int r9 = 62 - r9
            int r10 = android.text.TextUtils.getOffsetAfter(r1, r2)     // Catch:{ all -> 0x01a8 }
            int r10 = 11027 - r10
            int r11 = android.graphics.Color.green(r2)     // Catch:{ all -> 0x01a8 }
            int r11 = r11 + 30574
            char r11 = (char) r11     // Catch:{ all -> 0x01a8 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)     // Catch:{ all -> 0x01a8 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x01a8 }
            java.lang.String r10 = "DisabledBluetoothException"
            java.lang.Class[] r11 = new java.lang.Class[r3]     // Catch:{ all -> 0x01a8 }
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            r11[r2] = r12     // Catch:{ all -> 0x01a8 }
            java.lang.reflect.Method r9 = r9.getMethod(r10, r11)     // Catch:{ all -> 0x01a8 }
            java.lang.Object r8 = r9.invoke(r6, r8)     // Catch:{ all -> 0x01a8 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x01a8 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x01a8 }
            r9 = 26
            if (r8 == 0) goto L_0x0085
            r8 = 43
            goto L_0x0087
        L_0x0085:
            r8 = 26
        L_0x0087:
            r10 = 48
            if (r8 == r9) goto L_0x015d
            com.google.android.gms.location.LocationRequest r8 = com.google.android.gms.location.LocationRequest.create()     // Catch:{ Exception -> 0x01b1 }
            r13.fromCode = r8     // Catch:{ Exception -> 0x01b1 }
            r11 = 100
            r8.setInterval(r11)     // Catch:{ Exception -> 0x01b1 }
            com.google.android.gms.location.LocationRequest r8 = r13.fromCode     // Catch:{ Exception -> 0x01b1 }
            r8.setFastestInterval(r11)     // Catch:{ Exception -> 0x01b1 }
            com.google.android.gms.common.api.GoogleApiClient r8 = r13.getMessage     // Catch:{ Exception -> 0x01b1 }
            if (r8 != 0) goto L_0x0133
            com.google.android.gms.common.api.GoogleApiClient$Builder r8 = new com.google.android.gms.common.api.GoogleApiClient$Builder     // Catch:{ Exception -> 0x01b1 }
            r8.<init>(r13)     // Catch:{ Exception -> 0x01b1 }
            com.google.android.gms.common.api.Api<com.google.android.gms.common.api.Api$ApiOptions$NoOptions> r9 = com.google.android.gms.location.LocationServices.API     // Catch:{ Exception -> 0x01b1 }
            com.google.android.gms.common.api.GoogleApiClient$Builder r8 = r8.addApi(r9)     // Catch:{ Exception -> 0x01b1 }
            java.lang.Object[] r9 = new java.lang.Object[r3]     // Catch:{ all -> 0x012a }
            r9[r2] = r13     // Catch:{ all -> 0x012a }
            int r11 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x012a }
            int r11 = r11 >> 16
            int r11 = 64 - r11
            int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x012a }
            int r12 = r12 >> 16
            int r12 = r12 + 7407
            int r1 = android.text.TextUtils.indexOf(r1, r10)     // Catch:{ all -> 0x012a }
            int r1 = r1 + r3
            char r1 = (char) r1     // Catch:{ all -> 0x012a }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r11, r12, r1)     // Catch:{ all -> 0x012a }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x012a }
            java.lang.Class[] r10 = new java.lang.Class[r3]     // Catch:{ all -> 0x012a }
            java.lang.Class<com.geocomply.location.WarmingUpLocationProvidersService> r11 = com.geocomply.location.WarmingUpLocationProvidersService.class
            r10[r2] = r11     // Catch:{ all -> 0x012a }
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r10)     // Catch:{ all -> 0x012a }
            java.lang.Object r1 = r1.newInstance(r9)     // Catch:{ all -> 0x012a }
            com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks r1 = (com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks) r1     // Catch:{ all -> 0x012a }
            com.google.android.gms.common.api.GoogleApiClient$Builder r1 = r8.addConnectionCallbacks(r1)     // Catch:{ Exception -> 0x01b1 }
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0121 }
            r8[r2] = r13     // Catch:{ all -> 0x0121 }
            int r9 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0121 }
            int r9 = r9 >> 8
            int r9 = r9 + 64
            int r10 = android.view.View.getDefaultSize(r2, r2)     // Catch:{ all -> 0x0121 }
            int r10 = r10 + 7343
            int r11 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0121 }
            int r11 = r11 >> 16
            char r11 = (char) r11     // Catch:{ all -> 0x0121 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)     // Catch:{ all -> 0x0121 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0121 }
            java.lang.Class[] r10 = new java.lang.Class[r3]     // Catch:{ all -> 0x0121 }
            java.lang.Class<com.geocomply.location.WarmingUpLocationProvidersService> r11 = com.geocomply.location.WarmingUpLocationProvidersService.class
            r10[r2] = r11     // Catch:{ all -> 0x0121 }
            java.lang.reflect.Constructor r9 = r9.getDeclaredConstructor(r10)     // Catch:{ all -> 0x0121 }
            java.lang.Object r8 = r9.newInstance(r8)     // Catch:{ all -> 0x0121 }
            com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener r8 = (com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener) r8     // Catch:{ all -> 0x0121 }
            com.google.android.gms.common.api.GoogleApiClient$Builder r1 = r1.addOnConnectionFailedListener(r8)     // Catch:{ Exception -> 0x01b1 }
            com.google.android.gms.common.api.GoogleApiClient r1 = r1.build()     // Catch:{ Exception -> 0x01b1 }
            r13.getMessage = r1     // Catch:{ Exception -> 0x01b1 }
            int r1 = EncryptRequestException
            int r1 = r1 + 87
            int r8 = r1 % 128
            init = r8
            int r1 = r1 % r7
            goto L_0x0133
        L_0x0121:
            r1 = move-exception
            java.lang.Throwable r8 = r1.getCause()     // Catch:{ Exception -> 0x01b1 }
            if (r8 == 0) goto L_0x0129
            throw r8     // Catch:{ Exception -> 0x01b1 }
        L_0x0129:
            throw r1     // Catch:{ Exception -> 0x01b1 }
        L_0x012a:
            r1 = move-exception
            java.lang.Throwable r8 = r1.getCause()     // Catch:{ Exception -> 0x01b1 }
            if (r8 == 0) goto L_0x0132
            throw r8     // Catch:{ Exception -> 0x01b1 }
        L_0x0132:
            throw r1     // Catch:{ Exception -> 0x01b1 }
        L_0x0133:
            com.google.android.gms.common.api.GoogleApiClient r1 = r13.getMessage     // Catch:{ Exception -> 0x01b1 }
            boolean r1 = r1.isConnected()     // Catch:{ Exception -> 0x01b1 }
            r8 = 50
            if (r1 != 0) goto L_0x0140
            r1 = 36
            goto L_0x0142
        L_0x0140:
            r1 = 50
        L_0x0142:
            if (r1 == r8) goto L_0x019e
            int r1 = init
            int r1 = r1 + 95
            int r8 = r1 % 128
            EncryptRequestException = r8
            int r1 = r1 % r7
            if (r1 != 0) goto L_0x0155
            com.google.android.gms.common.api.GoogleApiClient r1 = r13.getMessage     // Catch:{ Exception -> 0x01b1 }
            r1.connect()     // Catch:{ Exception -> 0x01b1 }
            return
        L_0x0155:
            com.google.android.gms.common.api.GoogleApiClient r1 = r13.getMessage     // Catch:{ Exception -> 0x01b1 }
            r1.connect()     // Catch:{ Exception -> 0x01b1 }
            throw r6     // Catch:{ all -> 0x015b }
        L_0x015b:
            r0 = move-exception
            throw r0
        L_0x015d:
            java.lang.String r8 = "?ञ橥浌助帧꒘磳㷦逑㪖㏥蚍렚ｇꌻ峭塇⁼ꎓꉏ◐犊懥컏䄣"
            int r9 = android.view.View.resolveSize(r2, r2)     // Catch:{ Exception -> 0x01b1 }
            int r9 = r9 + 30
            java.lang.Object[] r11 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x01b1 }
            getCode(r8, r9, r11)     // Catch:{ Exception -> 0x01b1 }
            r8 = r11[r2]     // Catch:{ Exception -> 0x01b1 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x01b1 }
            java.lang.String r8 = r8.intern()     // Catch:{ Exception -> 0x01b1 }
            java.lang.Object[] r9 = new java.lang.Object[r3]     // Catch:{ all -> 0x019f }
            r9[r2] = r8     // Catch:{ all -> 0x019f }
            int r1 = android.text.TextUtils.lastIndexOf(r1, r10)     // Catch:{ all -> 0x019f }
            int r1 = r1 + 42
            long r10 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x019f }
            int r8 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            int r8 = 10025 - r8
            int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r4)     // Catch:{ all -> 0x019f }
            int r10 = r10 + 12278
            char r10 = (char) r10     // Catch:{ all -> 0x019f }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r8, r10)     // Catch:{ all -> 0x019f }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x019f }
            java.lang.String r8 = "getCode"
            java.lang.Class[] r10 = new java.lang.Class[r3]     // Catch:{ all -> 0x019f }
            r10[r2] = r0     // Catch:{ all -> 0x019f }
            java.lang.reflect.Method r1 = r1.getMethod(r8, r10)     // Catch:{ all -> 0x019f }
            r1.invoke(r6, r9)     // Catch:{ all -> 0x019f }
        L_0x019e:
            return
        L_0x019f:
            r1 = move-exception
            java.lang.Throwable r8 = r1.getCause()     // Catch:{ Exception -> 0x01b1 }
            if (r8 == 0) goto L_0x01a7
            throw r8     // Catch:{ Exception -> 0x01b1 }
        L_0x01a7:
            throw r1     // Catch:{ Exception -> 0x01b1 }
        L_0x01a8:
            r1 = move-exception
            java.lang.Throwable r8 = r1.getCause()     // Catch:{ Exception -> 0x01b1 }
            if (r8 == 0) goto L_0x01b0
            throw r8     // Catch:{ Exception -> 0x01b1 }
        L_0x01b0:
            throw r1     // Catch:{ Exception -> 0x01b1 }
        L_0x01b1:
            r1 = move-exception
            int r8 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r8 = r8 >> 16
            int r8 = 46 - r8
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.String r10 = "?ञ㪤祀㒅㍭ᐰ紅眄轜㩥婻峚忣컏䄣얳Ɀ㔫꡺뺏긆鮑಺ᖧ⋶恀?쩕壐虿摎颤呝䰎Ὶ顢軶灵ﶜ桠휣"
            getCode(r10, r8, r9)
            r8 = r9[r2]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r8 = r8.intern()
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.String r1 = r1.getMessage()
            r9[r2] = r1
            java.lang.Object[] r1 = new java.lang.Object[r7]     // Catch:{ all -> 0x0204 }
            r1[r3] = r9     // Catch:{ all -> 0x0204 }
            r1[r2] = r8     // Catch:{ all -> 0x0204 }
            int r8 = android.graphics.Color.blue(r2)     // Catch:{ all -> 0x0204 }
            int r8 = r8 + 41
            long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0204 }
            int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            int r11 = r11 + 10023
            int r4 = android.widget.ExpandableListView.getPackedPositionType(r4)     // Catch:{ all -> 0x0204 }
            int r4 = 12278 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x0204 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r8, r11, r4)     // Catch:{ all -> 0x0204 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0204 }
            java.lang.String r5 = "CancelReason"
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ all -> 0x0204 }
            r7[r2] = r0     // Catch:{ all -> 0x0204 }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r7[r3] = r0     // Catch:{ all -> 0x0204 }
            java.lang.reflect.Method r0 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x0204 }
            r0.invoke(r6, r1)     // Catch:{ all -> 0x0204 }
            return
        L_0x0204:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x020c
            throw r1
        L_0x020c:
            throw r0
        L_0x020d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0215
            throw r1
        L_0x0215:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.location.WarmingUpLocationProvidersService.getMessage():void");
    }

    public static /* synthetic */ void put(WarmingUpLocationProvidersService warmingUpLocationProvidersService) {
        int i10 = init + 45;
        EncryptRequestException = i10 % 128;
        char c10 = i10 % 2 != 0 ? '*' : ';';
        warmingUpLocationProvidersService.ClientDeviceConfigListenerNotFoundException();
        if (c10 == '*') {
            int i11 = 69 / 0;
        }
    }

    public static void setEventHandler(Handler handler) {
        int i10 = EncryptRequestException + 5;
        int i11 = i10 % 128;
        init = i11;
        boolean z10 = true;
        boolean z11 = i10 % 2 == 0;
        put = handler;
        if (z11) {
            int i12 = 93 / 0;
        }
        int i13 = i11 + 81;
        EncryptRequestException = i13 % 128;
        if (i13 % 2 == 0) {
            z10 = false;
        }
        if (z10) {
            throw null;
        }
    }

    public static /* synthetic */ void valueOf(WarmingUpLocationProvidersService warmingUpLocationProvidersService) {
        int i10 = init + 17;
        EncryptRequestException = i10 % 128;
        int i11 = i10 % 2;
        warmingUpLocationProvidersService.getMessage();
        int i12 = EncryptRequestException + 1;
        init = i12 % 128;
        if (!(i12 % 2 != 0)) {
            int i13 = 53 / 0;
        }
    }

    public static /* synthetic */ void values(WarmingUpLocationProvidersService warmingUpLocationProvidersService) {
        int i10 = init + 87;
        EncryptRequestException = i10 % 128;
        int i11 = i10 % 2;
        warmingUpLocationProvidersService.CancelReason();
        int i12 = init + 71;
        EncryptRequestException = i12 % 128;
        int i13 = i12 % 2;
    }

    public IBinder onBind(Intent intent) {
        int i10 = init + 9;
        int i11 = i10 % 128;
        EncryptRequestException = i11;
        int i12 = i10 % 2;
        int i13 = i11 + 91;
        init = i13 % 128;
        int i14 = i13 % 2;
        return null;
    }

    public void onCreate() {
        Throwable cause;
        char c10;
        Object[] objArr = new Object[1];
        CancelReason("\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001", new int[]{0, 11, 20, 5}, false, objArr);
        try {
            ((Class) getCode.CancelReason(Color.red(0) + 41, 10024 - (Process.myTid() >> 22), (char) (12278 - TextUtils.getCapsMode("", 0, 0)))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{((String) objArr[0]).intern()});
            values = true;
            Object[] objArr2 = new Object[1];
            getCode("磳㷦逑㪖허⺪뒱⼊꺅Լ河썖ぺ䗽隵ᣠᛕᐰ紅眄轜ᾔ圱䘂౨㢌摎颤¯惌", TextUtils.getCapsMode("", 0, 0) + 33, objArr2);
            HandlerThread handlerThread = new HandlerThread(((String) objArr2[0]).intern(), 10);
            this.clear = handlerThread;
            handlerThread.start();
            try {
                Object[] objArr3 = new Object[2];
                objArr3[1] = this.clear.getLooper();
                objArr3[0] = this;
                this.CustomFields$3f3303bb = (Handler) ((Class) getCode.CancelReason(KeyEvent.getDeadChar(0, 0) + 74, 7534 - ExpandableListView.getPackedPositionGroup(0), (char) (35885 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))))).getDeclaredConstructor(new Class[]{WarmingUpLocationProvidersService.class, Looper.class}).newInstance(objArr3);
                int i10 = EncryptRequestException + 61;
                init = i10 % 128;
                if (i10 % 2 == 0) {
                    c10 = ';';
                } else {
                    c10 = Matrix.MATRIX_TYPE_RANDOM_REGULAR;
                }
                if (c10 == ';') {
                    int i11 = 47 / 0;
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

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0053, code lost:
        if (r0 != false) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0098, code lost:
        if (r0 != 31) goto L_0x009a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00aa, code lost:
        r11.clear.quit();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDestroy() {
        /*
            r11 = this;
            int r0 = EncryptRequestException
            int r0 = r0 + 19
            int r1 = r0 % 128
            init = r1
            int r0 = r0 % 2
            r1 = 27
            if (r0 != 0) goto L_0x0011
            r0 = 33
            goto L_0x0013
        L_0x0011:
            r0 = 27
        L_0x0013:
            java.lang.String r2 = "clear"
            java.lang.String r3 = ""
            r4 = 1
            r5 = 0
            r6 = 0
            if (r0 == r1) goto L_0x005f
            values = r4
            android.os.Handler r0 = r11.CustomFields$3f3303bb
            r0.removeCallbacksAndMessages(r5)
            int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0056 }
            int r0 = r0 >> 24
            int r0 = r0 + 64
            int r1 = android.text.TextUtils.indexOf(r3, r3)     // Catch:{ all -> 0x0056 }
            int r1 = 10065 - r1
            int r7 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0056 }
            int r7 = r7 >> 16
            int r7 = 14514 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x0056 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r1, r7)     // Catch:{ all -> 0x0056 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0056 }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r5)     // Catch:{ all -> 0x0056 }
            java.lang.Object r0 = r0.invoke(r5, r5)     // Catch:{ all -> 0x0056 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0056 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0056 }
            if (r0 == 0) goto L_0x0052
            r0 = 0
            goto L_0x0053
        L_0x0052:
            r0 = 1
        L_0x0053:
            if (r0 == 0) goto L_0x009a
            goto L_0x00aa
        L_0x0056:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x005e
            throw r1
        L_0x005e:
            throw r0
        L_0x005f:
            values = r6
            android.os.Handler r0 = r11.CustomFields$3f3303bb
            r0.removeCallbacksAndMessages(r5)
            r0 = 48
            char r1 = android.text.AndroidCharacter.getMirror(r0)     // Catch:{ all -> 0x011c }
            int r1 = 112 - r1
            int r7 = android.graphics.Color.green(r6)     // Catch:{ all -> 0x011c }
            int r7 = r7 + 10065
            char r0 = android.text.AndroidCharacter.getMirror(r0)     // Catch:{ all -> 0x011c }
            int r0 = 14562 - r0
            char r0 = (char) r0     // Catch:{ all -> 0x011c }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r1, r7, r0)     // Catch:{ all -> 0x011c }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x011c }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r5)     // Catch:{ all -> 0x011c }
            java.lang.Object r0 = r0.invoke(r5, r5)     // Catch:{ all -> 0x011c }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x011c }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x011c }
            r1 = 31
            if (r0 == 0) goto L_0x0096
            r0 = 67
            goto L_0x0098
        L_0x0096:
            r0 = 31
        L_0x0098:
            if (r0 == r1) goto L_0x00aa
        L_0x009a:
            int r0 = init
            int r0 = r0 + 5
            int r1 = r0 % 128
            EncryptRequestException = r1
            int r0 = r0 % 2
            android.os.HandlerThread r0 = r11.clear
            r0.quitSafely()
            goto L_0x00af
        L_0x00aa:
            android.os.HandlerThread r0 = r11.clear
            r0.quit()
        L_0x00af:
            r0 = 4
            int[] r1 = new int[r0]
            r1 = {143, 10, 53, 7} // fill-array
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r7 = "\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001"
            CancelReason(r7, r1, r6, r2)
            r1 = r2[r6]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.String r2 = r11.DisabledIndoorGeolocationException
            values(r1, r2)
            put = r5
            int[] r0 = new int[r0]
            r0 = {153, 10, 142, 5} // fill-array
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r2 = "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001"
            CancelReason(r2, r0, r6, r1)
            r0 = r1[r6]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch:{ all -> 0x0113 }
            r1[r6] = r0     // Catch:{ all -> 0x0113 }
            long r7 = android.widget.ExpandableListView.getPackedPositionForGroup(r6)     // Catch:{ all -> 0x0113 }
            r9 = 0
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            int r0 = r0 + 41
            float r2 = android.util.TypedValue.complexToFloat(r6)     // Catch:{ all -> 0x0113 }
            r7 = 0
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            int r2 = 10024 - r2
            int r3 = android.text.TextUtils.indexOf(r3, r3, r6, r6)     // Catch:{ all -> 0x0113 }
            int r3 = r3 + 12278
            char r3 = (char) r3     // Catch:{ all -> 0x0113 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r2, r3)     // Catch:{ all -> 0x0113 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0113 }
            java.lang.String r2 = "values"
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch:{ all -> 0x0113 }
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            r3[r6] = r4     // Catch:{ all -> 0x0113 }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r3)     // Catch:{ all -> 0x0113 }
            r0.invoke(r5, r1)     // Catch:{ all -> 0x0113 }
            return
        L_0x0113:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x011b
            throw r1
        L_0x011b:
            throw r0
        L_0x011c:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0124
            throw r1
        L_0x0124:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.location.WarmingUpLocationProvidersService.onDestroy():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v13, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0079, code lost:
        if (r11.hasExtra(((java.lang.String) r9[0]).intern()) != false) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0092, code lost:
        if (r11.hasExtra(((java.lang.String) r9[0]).intern()) != false) goto L_0x0094;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int onStartCommand(android.content.Intent r11, int r12, int r13) {
        /*
            r10 = this;
            java.lang.Class<java.lang.String> r12 = java.lang.String.class
            java.lang.String r13 = "values"
            java.lang.String r0 = ""
            r1 = 4
            int[] r2 = new int[r1]
            r2 = {11, 17, 0, 10} // fill-array
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r5 = "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001"
            r6 = 0
            CancelReason(r5, r2, r6, r4)
            r2 = r4[r6]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x01a4 }
            r4[r6] = r2     // Catch:{ all -> 0x01a4 }
            int r2 = android.graphics.ImageFormat.getBitsPerPixel(r6)     // Catch:{ all -> 0x01a4 }
            int r2 = 40 - r2
            int r5 = android.graphics.Color.blue(r6)     // Catch:{ all -> 0x01a4 }
            int r5 = 10024 - r5
            r7 = 48
            int r8 = android.text.TextUtils.indexOf(r0, r7, r6, r6)     // Catch:{ all -> 0x01a4 }
            int r8 = r8 + 12279
            char r8 = (char) r8     // Catch:{ all -> 0x01a4 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r5, r8)     // Catch:{ all -> 0x01a4 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x01a4 }
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch:{ all -> 0x01a4 }
            r5[r6] = r12     // Catch:{ all -> 0x01a4 }
            java.lang.reflect.Method r2 = r2.getMethod(r13, r5)     // Catch:{ all -> 0x01a4 }
            r5 = 0
            r2.invoke(r5, r4)     // Catch:{ all -> 0x01a4 }
            r2 = 76
            if (r11 == 0) goto L_0x004f
            r4 = 76
            goto L_0x0051
        L_0x004f:
            r4 = 51
        L_0x0051:
            r8 = 2
            if (r4 == r2) goto L_0x0056
            goto L_0x01a3
        L_0x0056:
            int r2 = EncryptRequestException
            int r2 = r2 + 53
            int r4 = r2 % 128
            init = r4
            int r2 = r2 % r8
            java.lang.String r4 = "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001"
            if (r2 != 0) goto L_0x007c
            int[] r2 = new int[r1]
            r2 = {28, 52, 0, 39} // fill-array
            java.lang.Object[] r9 = new java.lang.Object[r3]
            CancelReason(r4, r2, r6, r9)
            r2 = r9[r6]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            boolean r2 = r11.hasExtra(r2)
            if (r2 == 0) goto L_0x01a3
            goto L_0x0094
        L_0x007c:
            int[] r2 = new int[r1]
            r2 = {28, 52, 0, 39} // fill-array
            java.lang.Object[] r9 = new java.lang.Object[r3]
            CancelReason(r4, r2, r3, r9)
            r2 = r9[r6]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            boolean r2 = r11.hasExtra(r2)
            if (r2 == 0) goto L_0x01a3
        L_0x0094:
            int[] r2 = new int[r1]
            r2 = {28, 52, 0, 39} // fill-array
            java.lang.Object[] r9 = new java.lang.Object[r3]
            CancelReason(r4, r2, r3, r9)
            r2 = r9[r6]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            int r2 = r11.getIntExtra(r2, r6)
            r10.get = r2
            int[] r2 = new int[r1]
            r2 = {80, 43, 7, 0} // fill-array
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r9 = "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001"
            CancelReason(r9, r2, r6, r4)
            r2 = r4[r6]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            boolean r2 = r11.getBooleanExtra(r2, r6)
            r10.remove = r2
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> 16
            int r2 = r2 + 28
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r9 = "?ﴫ轷畹窸弆ጹ珳ম稪쟸⧭⒑側艟ﮞ꒸䦐ᮃ눉鿎顜쇐ꝴ妵퓩丞"
            getCode(r9, r2, r4)
            r2 = r4[r6]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.String r11 = r11.getStringExtra(r2)
            r10.DisabledIndoorGeolocationException = r11
            int r11 = android.view.ViewConfiguration.getEdgeSlop()
            int r11 = r11 >> 16
            int r11 = 73 - r11
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r4 = "?ञ潇)烱☯?睻받뽃䚠灵ﶜ桠휣ᒳ鋌㟿ꭉ언㓤鍂訏浌助鏬韾㩥婻뒱⼊ﶨɲ瑧鑛뽰聿☯?睻받뽃䚠灵ﶜ?ᒳ鋌霠檘랭獣拆탿풴溛)烱䰎Ὶ」ﶙ䭩쬸頜琻"
            getCode(r4, r11, r2)
            r11 = r2[r6]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r11 = r11.intern()
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            int r4 = r10.get
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2[r6] = r4
            boolean r4 = r10.remove
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r2[r3] = r4
            java.lang.String r4 = r10.DisabledIndoorGeolocationException
            r2[r8] = r4
            java.lang.Object[] r4 = new java.lang.Object[r8]     // Catch:{ all -> 0x019a }
            r4[r3] = r2     // Catch:{ all -> 0x019a }
            r4[r6] = r11     // Catch:{ all -> 0x019a }
            int r11 = android.text.TextUtils.indexOf(r0, r7, r6, r6)     // Catch:{ all -> 0x019a }
            int r11 = r11 + 42
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x019a }
            int r2 = r2 >> 8
            int r2 = 10024 - r2
            int r0 = android.text.TextUtils.indexOf(r0, r7, r6)     // Catch:{ all -> 0x019a }
            int r0 = r0 + 12279
            char r0 = (char) r0     // Catch:{ all -> 0x019a }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r2, r0)     // Catch:{ all -> 0x019a }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x019a }
            java.lang.Class[] r0 = new java.lang.Class[r8]     // Catch:{ all -> 0x019a }
            r0[r6] = r12     // Catch:{ all -> 0x019a }
            java.lang.Class<java.lang.Object[]> r12 = java.lang.Object[].class
            r0[r3] = r12     // Catch:{ all -> 0x019a }
            java.lang.reflect.Method r11 = r11.getMethod(r13, r0)     // Catch:{ all -> 0x019a }
            r11.invoke(r5, r4)     // Catch:{ all -> 0x019a }
            int r11 = r10.get
            r12 = 14
            if (r11 <= 0) goto L_0x0149
            r11 = 2
            goto L_0x014b
        L_0x0149:
            r11 = 14
        L_0x014b:
            if (r11 == r12) goto L_0x01a3
            int r11 = EncryptRequestException
            int r11 = r11 + 91
            int r12 = r11 % 128
            init = r12
            int r11 = r11 % r8
            int[] r11 = new int[r1]
            r11 = {123, 8, 0, 0} // fill-array
            java.lang.Object[] r12 = new java.lang.Object[r3]
            java.lang.String r13 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001"
            CancelReason(r13, r11, r6, r12)
            r11 = r12[r6]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r11 = r11.intern()
            java.lang.Object r11 = r10.getSystemService(r11)
            android.location.LocationManager r11 = (android.location.LocationManager) r11
            r10.keySet = r11
            int[] r11 = new int[r1]
            r11 = {131, 12, 103, 0} // fill-array
            java.lang.Object[] r12 = new java.lang.Object[r3]
            java.lang.String r13 = "\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000"
            CancelReason(r13, r11, r6, r12)
            r11 = r12[r6]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r11 = r11.intern()
            java.lang.String r12 = r10.DisabledIndoorGeolocationException
            values(r11, r12)
            android.os.Handler r11 = r10.CustomFields$3f3303bb
            android.os.Message r11 = r11.obtainMessage()
            android.os.Handler r12 = r10.CustomFields$3f3303bb
            r12.sendMessage(r11)
            r10.put()
            goto L_0x01a3
        L_0x019a:
            r11 = move-exception
            java.lang.Throwable r12 = r11.getCause()
            if (r12 == 0) goto L_0x01a2
            throw r12
        L_0x01a2:
            throw r11
        L_0x01a3:
            return r8
        L_0x01a4:
            r11 = move-exception
            java.lang.Throwable r12 = r11.getCause()
            if (r12 == 0) goto L_0x01ac
            throw r12
        L_0x01ac:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.location.WarmingUpLocationProvidersService.onStartCommand(android.content.Intent, int, int):int");
    }

    private void CancelReason() {
        Throwable cause;
        Class<String> cls = String.class;
        int i10 = EncryptRequestException + 89;
        init = i10 % 128;
        int i11 = i10 % 2;
        Object[] objArr = new Object[1];
        getCode("?ञᰭ筡䇑묢‒춮废ˆ썖ぺ춣ꂢ긣", (KeyEvent.getMaxKeyCode() >> 16) + 16, objArr);
        try {
            ((Class) getCode.CancelReason((ViewConfiguration.getWindowTouchSlop() >> 8) + 41, MotionEvent.axisFromString("") + 10025, (char) (KeyEvent.normalizeMetaState(0) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr[0]).intern()});
            LocationManager locationManager = this.keySet;
            if (!(locationManager == null)) {
                int i12 = EncryptRequestException + 21;
                init = i12 % 128;
                int i13 = i12 % 2;
                locationManager.removeUpdates(this.DependenciesNotFoundException);
                int i14 = init + 37;
                EncryptRequestException = i14 % 128;
                if ((i14 % 2 != 0 ? 'I' : 'C') == 'I') {
                    throw null;
                }
                return;
            }
            Object[] objArr2 = new Object[1];
            CancelReason("\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001", new int[]{f.SDK_ASSET_ILLUSTRATION_PAYWITHPLAID_LOGO_VALUE, 37, 94, 26}, true, objArr2);
            try {
                ((Class) getCode.CancelReason(Color.alpha(0) + 41, ImageFormat.getBitsPerPixel(0) + 10025, (char) ((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 12277))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr2[0]).intern()});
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

    private void getCode() {
        Throwable cause;
        Class<String> cls = String.class;
        int i10 = EncryptRequestException + 97;
        init = i10 % 128;
        int i11 = i10 % 2;
        Object[] objArr = new Object[1];
        CancelReason("\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000", new int[]{f.SDK_ASSET_ICON_SHIELD_CAUTION_VALUE, 18, 130, 0}, true, objArr);
        try {
            ((Class) getCode.CancelReason(42 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), 10024 - TextUtils.getTrimmedLength(""), (char) (12278 - (ViewConfiguration.getLongPressTimeout() >> 16)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr[0]).intern()});
            if ((this.getCustomFields ? 5 : '/') == 5) {
                int i12 = EncryptRequestException + 83;
                init = i12 % 128;
                if (i12 % 2 != 0) {
                    try {
                        LocationServices.FusedLocationApi.removeLocationUpdates(this.getMessage, this.Error);
                    } catch (Exception unused) {
                        Object[] objArr2 = new Object[1];
                        CancelReason("\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000", new int[]{f.SDK_ASSET_ILLUSTRATION_MD_ERROR_ATTEMPT_02_VALUE, 49, 0, 0}, true, objArr2);
                        ((Class) getCode.CancelReason(41 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 10024 - View.MeasureSpec.getSize(0), (char) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 12277))).getMethod("BuildConfig", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr2[0]).intern()});
                    } catch (Throwable th2) {
                        if (cause != null) {
                            throw cause;
                        }
                        throw th2;
                    }
                } else {
                    LocationServices.FusedLocationApi.removeLocationUpdates(this.getMessage, this.Error);
                    throw null;
                }
            }
        } finally {
            cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
        }
    }

    private void put() {
        Throwable cause;
        Object[] objArr = new Object[1];
        getCode("?ञ给䅙侩摎颤", (ViewConfiguration.getPressedStateDuration() >> 16) + 8, objArr);
        try {
            ((Class) getCode.CancelReason((ViewConfiguration.getKeyRepeatDelay() >> 16) + 41, 10023 - Process.getGidForName(""), (char) (ImageFormat.getBitsPerPixel(0) + 12279))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{((String) objArr[0]).intern()});
            try {
                this.CustomFields$3f3303bb.postDelayed((Runnable) ((Class) getCode.CancelReason((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 62, MotionEvent.axisFromString("") + 7472, (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 40438))).getDeclaredConstructor(new Class[]{WarmingUpLocationProvidersService.class}).newInstance(new Object[]{this}), (long) this.get);
                int i10 = EncryptRequestException + 69;
                init = i10 % 128;
                int i11 = i10 % 2;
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

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x006e, code lost:
        if ((r12.keySet != null ? '=' : '^') != '=') goto L_0x00d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00ba, code lost:
        if (r12.keySet != null) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00d9, code lost:
        r3 = new java.lang.Object[1];
        getCode("?ञ쏉䕵⷟王竪렚ｇꌻ峭홣䇑묢탿풴鰉鰁⧶䵅唪빣呧푊ฺ鸚ᣠᛕᐰ紅眄轜⪽⠠糞謮☯?鈤", 41 - android.view.Gravity.getAbsoluteGravity(0, 0), r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(41 - (android.os.Process.myTid() >> 22), 10024 - android.graphics.Color.alpha(0), (char) (12278 - ((android.os.Process.getThreadPriority(0) + 20) >> 6)))).getMethod("getCode", new java.lang.Class[]{r0}).invoke((java.lang.Object) null, new java.lang.Object[]{((java.lang.String) r3[0]).intern()});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x011d, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x011e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x011f, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0123, code lost:
        if (r1 != null) goto L_0x0125;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0125, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0126, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void valueOf() {
        /*
            r12 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            int r1 = EncryptRequestException
            r2 = 41
            int r1 = r1 + r2
            int r3 = r1 % 128
            init = r3
            int r1 = r1 % 2
            r3 = 43
            if (r1 != 0) goto L_0x0014
            r1 = 43
            goto L_0x0016
        L_0x0014:
            r1 = 66
        L_0x0016:
            java.lang.String r4 = "values"
            r5 = 48
            java.lang.String r6 = ""
            r7 = 4
            java.lang.String r8 = "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000"
            r9 = 0
            r10 = 1
            r11 = 0
            if (r1 == r3) goto L_0x007a
            int[] r1 = new int[r7]
            r1 = {200, 20, 0, 8} // fill-array
            java.lang.Object[] r3 = new java.lang.Object[r10]
            CancelReason(r8, r1, r11, r3)
            r1 = r3[r11]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x0071 }
            r3[r11] = r1     // Catch:{ all -> 0x0071 }
            int r1 = android.os.Process.getThreadPriority(r11)     // Catch:{ all -> 0x0071 }
            int r1 = r1 + 20
            int r1 = r1 >> 6
            int r1 = r1 + r2
            int r5 = android.text.TextUtils.indexOf(r6, r5)     // Catch:{ all -> 0x0071 }
            int r5 = r5 + 10025
            r6 = 0
            int r6 = android.widget.ExpandableListView.getPackedPositionGroup(r6)     // Catch:{ all -> 0x0071 }
            int r6 = r6 + 12278
            char r6 = (char) r6     // Catch:{ all -> 0x0071 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r5, r6)     // Catch:{ all -> 0x0071 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0071 }
            java.lang.Class[] r5 = new java.lang.Class[r10]     // Catch:{ all -> 0x0071 }
            r5[r11] = r0     // Catch:{ all -> 0x0071 }
            java.lang.reflect.Method r1 = r1.getMethod(r4, r5)     // Catch:{ all -> 0x0071 }
            r1.invoke(r9, r3)     // Catch:{ all -> 0x0071 }
            android.location.LocationManager r1 = r12.keySet
            r3 = 61
            if (r1 == 0) goto L_0x006c
            r1 = 61
            goto L_0x006e
        L_0x006c:
            r1 = 94
        L_0x006e:
            if (r1 == r3) goto L_0x00bc
            goto L_0x00d9
        L_0x0071:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0079
            throw r1
        L_0x0079:
            throw r0
        L_0x007a:
            int[] r1 = new int[r7]
            r1 = {200, 20, 0, 8} // fill-array
            java.lang.Object[] r3 = new java.lang.Object[r10]
            CancelReason(r8, r1, r11, r3)
            r1 = r3[r11]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x0127 }
            r3[r11] = r1     // Catch:{ all -> 0x0127 }
            int r1 = android.text.TextUtils.indexOf(r6, r5, r11, r11)     // Catch:{ all -> 0x0127 }
            int r1 = r1 + 42
            int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0127 }
            int r5 = r5 >> 16
            int r5 = 10024 - r5
            int r6 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0127 }
            int r6 = r6 >> 16
            int r6 = 12278 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x0127 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r5, r6)     // Catch:{ all -> 0x0127 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0127 }
            java.lang.Class[] r5 = new java.lang.Class[r10]     // Catch:{ all -> 0x0127 }
            r5[r11] = r0     // Catch:{ all -> 0x0127 }
            java.lang.reflect.Method r1 = r1.getMethod(r4, r5)     // Catch:{ all -> 0x0127 }
            r1.invoke(r9, r3)     // Catch:{ all -> 0x0127 }
            android.location.LocationManager r1 = r12.keySet
            if (r1 == 0) goto L_0x00d9
        L_0x00bc:
            android.location.LocationManager r0 = r12.keySet
            android.location.LocationListener r1 = r12.DisabledBluetoothException
            r0.removeUpdates(r1)
            int r0 = init
            int r0 = r0 + 101
            int r1 = r0 % 128
            EncryptRequestException = r1
            int r0 = r0 % 2
            r1 = 86
            if (r0 == 0) goto L_0x00d3
            r2 = 86
        L_0x00d3:
            if (r2 == r1) goto L_0x00d6
            return
        L_0x00d6:
            throw r9     // Catch:{ all -> 0x00d7 }
        L_0x00d7:
            r0 = move-exception
            throw r0
        L_0x00d9:
            int r1 = android.view.Gravity.getAbsoluteGravity(r11, r11)
            int r1 = 41 - r1
            java.lang.Object[] r3 = new java.lang.Object[r10]
            java.lang.String r4 = "?ञ쏉䕵⷟王竪렚ｇꌻ峭홣䇑묢탿풴鰉鰁⧶䵅唪빣呧푊ฺ鸚ᣠᛕᐰ紅眄轜⪽⠠糞謮☯?鈤"
            getCode(r4, r1, r3)
            r1 = r3[r11]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x011e }
            r3[r11] = r1     // Catch:{ all -> 0x011e }
            int r1 = android.os.Process.myTid()     // Catch:{ all -> 0x011e }
            int r1 = r1 >> 22
            int r2 = r2 - r1
            int r1 = android.graphics.Color.alpha(r11)     // Catch:{ all -> 0x011e }
            int r1 = 10024 - r1
            int r4 = android.os.Process.getThreadPriority(r11)     // Catch:{ all -> 0x011e }
            int r4 = r4 + 20
            int r4 = r4 >> 6
            int r4 = 12278 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x011e }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r2, r1, r4)     // Catch:{ all -> 0x011e }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x011e }
            java.lang.String r2 = "getCode"
            java.lang.Class[] r4 = new java.lang.Class[r10]     // Catch:{ all -> 0x011e }
            r4[r11] = r0     // Catch:{ all -> 0x011e }
            java.lang.reflect.Method r0 = r1.getMethod(r2, r4)     // Catch:{ all -> 0x011e }
            r0.invoke(r9, r3)     // Catch:{ all -> 0x011e }
            return
        L_0x011e:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0126
            throw r1
        L_0x0126:
            throw r0
        L_0x0127:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x012f
            throw r1
        L_0x012f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.location.WarmingUpLocationProvidersService.valueOf():void");
    }

    private static void values(String str, String str2) {
        Throwable cause;
        Bundle bundle = new Bundle();
        Object[] objArr = new Object[1];
        getCode("蒌ᒵ䍤ᤚ", 4 - View.getDefaultSize(0, 0), objArr);
        bundle.putString(((String) objArr[0]).intern(), str);
        Object[] objArr2 = new Object[1];
        getCode("༐祄", 1 - ExpandableListView.getPackedPositionChild(0), objArr2);
        try {
            bundle.putLong(((String) objArr2[0]).intern(), ((Long) ((Class) getCode.CancelReason(62 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), 11027 - KeyEvent.keyCodeFromString(""), (char) (30574 - TextUtils.indexOf("", "", 0, 0)))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue());
            Object[] objArr3 = new Object[1];
            getCode("溛)烱䰎Ὶ", TextUtils.indexOf("", '0', 0) + 7, objArr3);
            bundle.putString(((String) objArr3[0]).intern(), str2);
            Handler handler = put;
            try {
                Object[] objArr4 = new Object[2];
                objArr4[1] = bundle;
                objArr4[0] = handler;
                ((Class) getCode.CancelReason(63 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (ViewConfiguration.getScrollBarSize() >> 8) + 11027, (char) (Drawable.resolveOpacity(0, 0) + 30574))).getMethod("CancelReason", new Class[]{Handler.class, Bundle.class}).invoke((Object) null, objArr4);
                int i10 = EncryptRequestException + 125;
                init = i10 % 128;
                if ((i10 % 2 == 0 ? '\\' : 6) == '\\') {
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

    public void BuildConfig(Location location) {
        int i10 = EncryptRequestException + 11;
        init = i10 % 128;
        if (i10 % 2 != 0) {
            if (this.remove && location != null) {
                Message obtain = Message.obtain();
                obtain.what = 122;
                obtain.obj = location;
                Handler handler = put;
                if ((handler != null ? 30 : ';') == 30) {
                    int i11 = init + 57;
                    EncryptRequestException = i11 % 128;
                    int i12 = i11 % 2;
                    handler.sendMessage(obtain);
                }
            }
            int i13 = init + 107;
            EncryptRequestException = i13 % 128;
            int i14 = i13 % 2;
            return;
        }
        throw null;
    }

    public void values() {
        Throwable cause;
        Class<String> cls = String.class;
        Object[] objArr = new Object[1];
        getCode("?ञ봹㙔뎟漄鑱鱁䐼胏", 9 - TextUtils.lastIndexOf("", '0', 0, 0), objArr);
        try {
            ((Class) getCode.CancelReason(41 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 10024, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 12277))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr[0]).intern()});
            try {
                if (!(!((Boolean) ((Class) getCode.CancelReason(Color.blue(0) + 62, TextUtils.indexOf("", "", 0) + 11027, (char) (30574 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))))).getMethod("remove", new Class[]{Context.class}).invoke((Object) null, new Object[]{this})).booleanValue())) {
                    int i10 = EncryptRequestException;
                    int i11 = i10 + 107;
                    init = i11 % 128;
                    int i12 = i11 % 2;
                    LocationManager locationManager = this.keySet;
                    if (locationManager != null) {
                        int i13 = i10 + 125;
                        init = i13 % 128;
                        int i14 = i13 % 2;
                        Object[] objArr2 = new Object[1];
                        CancelReason("\u0001\u0001\u0001\u0001\u0001\u0000\u0001", new int[]{387, 7, 0, 2}, true, objArr2);
                        if ((locationManager.isProviderEnabled(((String) objArr2[0]).intern()) ? 8 : 'A') == 8) {
                            int i15 = init + 87;
                            EncryptRequestException = i15 % 128;
                            int i16 = i15 % 2;
                            try {
                                LocationManager locationManager2 = this.keySet;
                                Object[] objArr3 = new Object[1];
                                CancelReason("\u0001\u0001\u0001\u0001\u0001\u0000\u0001", new int[]{387, 7, 0, 2}, true, objArr3);
                                locationManager2.requestLocationUpdates(((String) objArr3[0]).intern(), 100, 0.0f, this.DisabledBluetoothException);
                                return;
                            } catch (SecurityException unused) {
                                Object[] objArr4 = new Object[1];
                                CancelReason("\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001", new int[]{394, 50, 0, 0}, false, objArr4);
                                ((Class) getCode.CancelReason((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 40, 10024 - Drawable.resolveOpacity(0, 0), (char) ((ViewConfiguration.getTouchSlop() >> 8) + 12278))).getMethod("BuildConfig", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr4[0]).intern()});
                                return;
                            } catch (Throwable th2) {
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th2;
                            }
                        }
                    }
                } else {
                    Object[] objArr5 = new Object[1];
                    getCode("?ञ봹㙔⢾఼ฺ鸚ᣠᛕᐰ紅眄轜??摎颤꺅Լ폔遹睻받秗䶒?쬡⾒溾㩥婻뒱⼊꺅Լ河⪽⠠탿풴©ꋈ⧶䵅唪빣䷐Ờ", 49 - View.getDefaultSize(0, 0), objArr5);
                    try {
                        ((Class) getCode.CancelReason((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 41, 10024 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 12279))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{((String) objArr5[0]).intern()});
                    } catch (Throwable th3) {
                        Throwable cause2 = th3.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th3;
                    }
                }
                int i17 = init + 99;
                EncryptRequestException = i17 % 128;
                if (i17 % 2 != 0) {
                    try {
                        throw null;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } finally {
                cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
            }
        } finally {
            Throwable cause3 = th.getCause();
            if (cause3 != null) {
                throw cause3;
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.location.WarmingUpLocationProvidersService.CancelReason(java.lang.String, int[], boolean, java.lang.Object[]):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getCode(java.lang.String r12, int r13, java.lang.Object[] r14) {
        /*
            if (r12 == 0) goto L_0x0006
            char[] r12 = r12.toCharArray()
        L_0x0006:
            char[] r12 = (char[]) r12
            java.lang.Object r0 = com.geocomply.internal.enqueue.values
            monitor-enter(r0)
            int r1 = r12.length     // Catch:{ all -> 0x0075 }
            char[] r1 = new char[r1]     // Catch:{ all -> 0x0075 }
            r2 = 0
            com.geocomply.internal.enqueue.BuildConfig = r2     // Catch:{ all -> 0x0075 }
            r3 = 2
            char[] r3 = new char[r3]     // Catch:{ all -> 0x0075 }
        L_0x0014:
            int r4 = com.geocomply.internal.enqueue.BuildConfig     // Catch:{ all -> 0x0075 }
            int r5 = r12.length     // Catch:{ all -> 0x0075 }
            if (r4 >= r5) goto L_0x006c
            char r5 = r12[r4]     // Catch:{ all -> 0x0075 }
            r3[r2] = r5     // Catch:{ all -> 0x0075 }
            int r4 = r4 + 1
            char r4 = r12[r4]     // Catch:{ all -> 0x0075 }
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x0075 }
            r4 = 58224(0xe370, float:8.1589E-41)
            r6 = 0
        L_0x0028:
            r7 = 16
            if (r6 >= r7) goto L_0x005b
            char r7 = r3[r5]     // Catch:{ all -> 0x0075 }
            char r8 = r3[r2]     // Catch:{ all -> 0x0075 }
            int r9 = r8 + r4
            int r10 = r8 << 4
            char r11 = BuildConfig     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x0075 }
            r3[r5] = r7     // Catch:{ all -> 0x0075 }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = CancelReason     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = getCode     // Catch:{ all -> 0x0075 }
            int r7 = r7 + r10
            r7 = r7 ^ r9
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x0075 }
            r3[r2] = r7     // Catch:{ all -> 0x0075 }
            r7 = 40503(0x9e37, float:5.6757E-41)
            int r4 = r4 - r7
            int r6 = r6 + 1
            goto L_0x0028
        L_0x005b:
            int r4 = com.geocomply.internal.enqueue.BuildConfig     // Catch:{ all -> 0x0075 }
            char r6 = r3[r2]     // Catch:{ all -> 0x0075 }
            r1[r4] = r6     // Catch:{ all -> 0x0075 }
            int r6 = r4 + 1
            char r5 = r3[r5]     // Catch:{ all -> 0x0075 }
            r1[r6] = r5     // Catch:{ all -> 0x0075 }
            int r4 = r4 + 2
            com.geocomply.internal.enqueue.BuildConfig = r4     // Catch:{ all -> 0x0075 }
            goto L_0x0014
        L_0x006c:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0075 }
            r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x0075 }
            monitor-exit(r0)     // Catch:{ all -> 0x0075 }
            r14[r2] = r12
            return
        L_0x0075:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.location.WarmingUpLocationProvidersService.getCode(java.lang.String, int, java.lang.Object[]):void");
    }
}
