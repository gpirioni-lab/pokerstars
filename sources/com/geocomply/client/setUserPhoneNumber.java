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
import com.geocomply.internal.DisabledBluetoothException;
import com.geocomply.internal.EncryptRequestException;
import com.geocomply.internal.Error;
import com.geocomply.internal.getCurrentUserSessionID$5872$values;
import com.geocomply.internal.isMyIpServiceRunning;
import com.geocomply.internal.setStopUpdatingListener$4456$values;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.plaid.internal.f;
import java.beans.PropertyChangeListener;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.sf.scuba.smartcards.ISO7816;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public final class setUserPhoneNumber implements getCurrentUserSessionID$5872$values, setStopUpdatingListener$4456$values, OnFailureListener, OnSuccessListener<IntegrityTokenResponse>, Runnable {
    private static char[] DependenciesNotFoundException = null;
    private static int DisabledBluetoothException = 0;
    private static int DisabledIndoorGeolocationException = 1;
    private static boolean values = false;
    protected isMyIpServiceRunning BuildConfig$a50ba37;
    private int CancelReason = 0;
    private Handler ClientDeviceConfigListenerNotFoundException;
    private Object CustomFields$559c97a6;
    private String EncryptRequestException;
    private String Error = "";
    private String clear = "";
    private PropertyChangeListener fromCode$1041e2fe;
    private Map<String, Map<String, Object>> get;
    private int getCode = 5;
    private com.geocomply.internal.values getCustomFields;
    private Context getMessage;
    private Error keySet;
    private values put;
    private String remove;
    protected Object valueOf$1db9d19d;

    public interface values {
        void BuildConfig(long j10);

        void ClientDeviceConfigListenerNotFoundException();

        void put();

        void values(int i10);
    }

    static {
        getMessage();
        int i10 = DisabledIndoorGeolocationException + 1;
        DisabledBluetoothException = i10 % 128;
        if ((i10 % 2 != 0 ? 26 : '7') == 26) {
            throw null;
        }
    }

    public setUserPhoneNumber(Handler handler) {
        try {
            this.getMessage = (Context) ((Class) getCode.CancelReason((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 49, Color.alpha(0) + 11089, (char) ('0' - AndroidCharacter.getMirror('0')))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
            this.ClientDeviceConfigListenerNotFoundException = handler;
            values = false;
            this.get = new LinkedHashMap();
            this.keySet = new Error();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private String DependenciesNotFoundException() {
        char c10;
        boolean z10;
        if (this.getCustomFields == null) {
            c10 = 'K';
        } else {
            c10 = '3';
        }
        if (c10 == 'K') {
            int i10 = DisabledIndoorGeolocationException + 69;
            DisabledBluetoothException = i10 % 128;
            int i11 = i10 % 2;
            this.getCustomFields = getUserPhoneNumber();
        }
        com.geocomply.internal.values values2 = this.getCustomFields;
        boolean z11 = false;
        if (values2 != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return "";
        }
        int i12 = DisabledBluetoothException + 81;
        DisabledIndoorGeolocationException = i12 % 128;
        if (i12 % 2 == 0) {
            z11 = true;
        }
        if (!z11) {
            return values2.fromCode();
        }
        values2.fromCode();
        throw null;
    }

    private int DisabledBluetoothException() {
        char c10;
        int i10 = DisabledBluetoothException + 21;
        DisabledIndoorGeolocationException = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 14;
        } else {
            c10 = ' ';
        }
        if (c10 == ' ') {
            if (this.getCustomFields == null) {
                this.getCustomFields = getUserPhoneNumber();
            }
            com.geocomply.internal.values values2 = this.getCustomFields;
            if (values2 == null) {
                return 0;
            }
            int i11 = DisabledIndoorGeolocationException + 53;
            DisabledBluetoothException = i11 % 128;
            int i12 = i11 % 2;
            return values2.valueOf();
        }
        throw null;
    }

    private String DisabledIndoorGeolocationException() {
        boolean z10;
        int i10 = DisabledBluetoothException + 37;
        DisabledIndoorGeolocationException = i10 % 128;
        int i11 = i10 % 2;
        if (this.getCustomFields == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            this.getCustomFields = getUserPhoneNumber();
        }
        if (this.getCustomFields == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.getCustomFields.CancelReason());
        sb2.append("/integrity/token");
        String obj = sb2.toString();
        int i12 = DisabledBluetoothException + 91;
        DisabledIndoorGeolocationException = i12 % 128;
        int i13 = i12 % 2;
        return obj;
    }

    private int EncryptRequestException() {
        int i10 = DisabledIndoorGeolocationException + 61;
        DisabledBluetoothException = i10 % 128;
        if (i10 % 2 == 0) {
            if (this.getCustomFields == null) {
                this.getCustomFields = getUserPhoneNumber();
            }
            com.geocomply.internal.values values2 = this.getCustomFields;
            boolean z10 = false;
            if (values2 != null) {
                int i11 = DisabledIndoorGeolocationException + 125;
                DisabledBluetoothException = i11 % 128;
                if (i11 % 2 != 0) {
                    z10 = true;
                }
                if (!z10) {
                    return values2.BuildConfig();
                }
                values2.BuildConfig();
                throw null;
            }
            int i12 = DisabledIndoorGeolocationException + 111;
            DisabledBluetoothException = i12 % 128;
            int i13 = i12 % 2;
            return 0;
        }
        throw null;
    }

    private long Error() {
        char c10;
        boolean z10;
        int i10 = DisabledBluetoothException + 39;
        DisabledIndoorGeolocationException = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 23;
        } else {
            c10 = 'I';
        }
        if (c10 != 23) {
            if (this.getCustomFields == null) {
                this.getCustomFields = getUserPhoneNumber();
            }
            com.geocomply.internal.values values2 = this.getCustomFields;
            if (values2 == null) {
                return 0;
            }
            long code = values2.getCode();
            int i11 = DisabledIndoorGeolocationException + 45;
            DisabledBluetoothException = i11 % 128;
            if (i11 % 2 != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return code;
            }
            throw null;
        }
        throw null;
    }

    private synchronized int GeoComplyClient() {
        boolean z10;
        char c10;
        int i10 = DisabledIndoorGeolocationException + 7;
        DisabledBluetoothException = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (this.getCustomFields == null) {
                this.getCustomFields = getUserPhoneNumber();
            }
            com.geocomply.internal.values values2 = this.getCustomFields;
            if (values2 != null) {
                c10 = 'B';
            } else {
                c10 = 10;
            }
            if (c10 != 'B') {
                int i11 = DisabledIndoorGeolocationException + 27;
                DisabledBluetoothException = i11 % 128;
                if (i11 % 2 == 0) {
                    return 0;
                }
                int i12 = 35 / 0;
                return 0;
            }
            int i13 = DisabledIndoorGeolocationException + 77;
            DisabledBluetoothException = i13 % 128;
            int i14 = i13 % 2;
            int values3 = values2.values() * 1000;
            int i15 = DisabledBluetoothException + 31;
            DisabledIndoorGeolocationException = i15 % 128;
            int i16 = i15 % 2;
            return values3;
        }
        throw null;
    }

    private synchronized String clear() {
        char c10;
        boolean z10;
        Object obj = this.valueOf$1db9d19d;
        if (obj != null) {
            c10 = Matrix.MATRIX_TYPE_RANDOM_LT;
        } else {
            c10 = '+';
        }
        if (c10 != '+') {
            int i10 = DisabledIndoorGeolocationException + 39;
            DisabledBluetoothException = i10 % 128;
            int i11 = i10 % 2;
            try {
                String str = (String) ((Class) getCode.CancelReason(35 - Color.green(0), 1007 - TextUtils.indexOf("", '0'), (char) Gravity.getAbsoluteGravity(0, 0))).getMethod("put", (Class[]) null).invoke(obj, (Object[]) null);
                int i12 = DisabledBluetoothException + 73;
                DisabledIndoorGeolocationException = i12 % 128;
                int i13 = i12 % 2;
                return str;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            int i14 = DisabledBluetoothException + 93;
            DisabledIndoorGeolocationException = i14 % 128;
            if (i14 % 2 == 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return "";
            }
            int i15 = 75 / 0;
            return "";
        }
    }

    private int get() {
        boolean z10;
        char c10;
        char c11;
        if (this.getCustomFields == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i10 = DisabledIndoorGeolocationException + 113;
            DisabledBluetoothException = i10 % 128;
            if (i10 % 2 != 0) {
                c11 = 11;
            } else {
                c11 = '?';
            }
            if (c11 != '?') {
                this.getCustomFields = getUserPhoneNumber();
                int i11 = 19 / 0;
            } else {
                this.getCustomFields = getUserPhoneNumber();
            }
            int i12 = DisabledIndoorGeolocationException + 19;
            DisabledBluetoothException = i12 % 128;
            int i13 = i12 % 2;
        }
        com.geocomply.internal.values values2 = this.getCustomFields;
        if (values2 != null) {
            c10 = '\"';
        } else {
            c10 = ']';
        }
        if (c10 != ']') {
            return values2.getMessage();
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0027, code lost:
        if (r0 != 'a') goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        if (r0 != false) goto L_0x002a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int getCustomFields() {
        /*
            r5 = this;
            int r0 = DisabledIndoorGeolocationException
            int r0 = r0 + 53
            int r1 = r0 % 128
            DisabledBluetoothException = r1
            int r0 = r0 % 2
            r2 = 97
            r3 = 0
            if (r0 == 0) goto L_0x001e
            com.geocomply.internal.values r0 = r5.getCustomFields
            r4 = 82
            int r4 = r4 / r3
            if (r0 != 0) goto L_0x0018
            r0 = 1
            goto L_0x0019
        L_0x0018:
            r0 = 0
        L_0x0019:
            if (r0 == 0) goto L_0x0046
            goto L_0x002a
        L_0x001c:
            r0 = move-exception
            throw r0
        L_0x001e:
            com.geocomply.internal.values r0 = r5.getCustomFields
            if (r0 != 0) goto L_0x0025
            r0 = 97
            goto L_0x0027
        L_0x0025:
            r0 = 42
        L_0x0027:
            if (r0 == r2) goto L_0x002a
            goto L_0x0046
        L_0x002a:
            int r1 = r1 + 73
            int r0 = r1 % 128
            DisabledIndoorGeolocationException = r0
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x0040
            com.geocomply.internal.values r0 = getUserPhoneNumber()
            r5.getCustomFields = r0
            r0 = 79
            int r0 = r0 / r3
            goto L_0x0046
        L_0x003e:
            r0 = move-exception
            throw r0
        L_0x0040:
            com.geocomply.internal.values r0 = getUserPhoneNumber()
            r5.getCustomFields = r0
        L_0x0046:
            com.geocomply.internal.values r0 = r5.getCustomFields
            if (r0 == 0) goto L_0x0059
            int r1 = DisabledBluetoothException
            int r1 = r1 + 93
            int r2 = r1 % 128
            DisabledIndoorGeolocationException = r2
            int r1 = r1 % 2
            int r0 = r0.put()
            return r0
        L_0x0059:
            int r0 = DisabledIndoorGeolocationException
            int r0 = r0 + r2
            int r1 = r0 % 128
            DisabledBluetoothException = r1
            int r0 = r0 % 2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.getCustomFields():int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v32, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v43, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void getEventListener() {
        /*
            r22 = this;
            r1 = r22
            java.lang.String r2 = "CancelReason"
            java.lang.String r3 = "getCode"
            java.lang.String r4 = "values"
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.String r6 = ""
        L_0x000c:
            java.lang.String r0 = "Submit token to PVS service"
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0386 }
            r9 = 0
            r8[r9] = r0     // Catch:{ all -> 0x0386 }
            int r0 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0386 }
            int r0 = r0 + 20
            int r0 = r0 >> 6
            int r0 = 55 - r0
            int r10 = android.text.TextUtils.getCapsMode(r6, r9, r9)     // Catch:{ all -> 0x0386 }
            int r10 = 10569 - r10
            int r11 = android.view.KeyEvent.getDeadChar(r9, r9)     // Catch:{ all -> 0x0386 }
            r12 = 55035(0xd6fb, float:7.712E-41)
            int r11 = r11 + r12
            char r11 = (char) r11     // Catch:{ all -> 0x0386 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r10, r11)     // Catch:{ all -> 0x0386 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0386 }
            java.lang.Class[] r10 = new java.lang.Class[r7]     // Catch:{ all -> 0x0386 }
            r10[r9] = r5     // Catch:{ all -> 0x0386 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r10)     // Catch:{ all -> 0x0386 }
            r10 = 0
            r0.invoke(r10, r8)     // Catch:{ all -> 0x0386 }
            java.lang.Object[] r0 = new java.lang.Object[r7]     // Catch:{ all -> 0x037d }
            r0[r9] = r1     // Catch:{ all -> 0x037d }
            r8 = 16777267(0x1000033, float:2.351003E-38)
            int r11 = android.graphics.Color.rgb(r9, r9, r9)     // Catch:{ all -> 0x037d }
            int r11 = r11 + r8
            int r8 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x037d }
            r13 = 8
            int r8 = r8 >> r13
            int r8 = r8 + 8718
            r14 = 48
            int r15 = android.text.TextUtils.lastIndexOf(r6, r14)     // Catch:{ all -> 0x037d }
            int r15 = r15 + r7
            char r15 = (char) r15     // Catch:{ all -> 0x037d }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r11, r8, r15)     // Catch:{ all -> 0x037d }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x037d }
            java.lang.Class[] r11 = new java.lang.Class[r7]     // Catch:{ all -> 0x037d }
            java.lang.Class<com.geocomply.internal.getCurrentUserSessionID$5872$values> r15 = com.geocomply.internal.getCurrentUserSessionID$5872$values.class
            r11[r9] = r15     // Catch:{ all -> 0x037d }
            java.lang.reflect.Constructor r8 = r8.getDeclaredConstructor(r11)     // Catch:{ all -> 0x037d }
            java.lang.Object r0 = r8.newInstance(r0)     // Catch:{ all -> 0x037d }
            r1.CustomFields$559c97a6 = r0
            java.lang.String r8 = r22.DisabledIndoorGeolocationException()
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x0374 }
            r11[r9] = r8     // Catch:{ all -> 0x0374 }
            int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0374 }
            int r8 = r8 >> 16
            int r8 = 51 - r8
            int r15 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0374 }
            int r15 = r15 + 20
            int r15 = r15 >> 6
            int r15 = r15 + 8718
            r16 = 16777216(0x1000000, float:2.3509887E-38)
            int r17 = android.graphics.Color.rgb(r9, r9, r9)     // Catch:{ all -> 0x0374 }
            int r12 = r17 + r16
            char r12 = (char) r12     // Catch:{ all -> 0x0374 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r15, r12)     // Catch:{ all -> 0x0374 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0374 }
            java.lang.Class[] r12 = new java.lang.Class[r7]     // Catch:{ all -> 0x0374 }
            r12[r9] = r5     // Catch:{ all -> 0x0374 }
            java.lang.reflect.Method r8 = r8.getMethod(r4, r12)     // Catch:{ all -> 0x0374 }
            r8.invoke(r0, r11)     // Catch:{ all -> 0x0374 }
            java.lang.Object r0 = r1.CustomFields$559c97a6
            int r8 = r22.DisabledBluetoothException()
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x036b }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x036b }
            r11[r9] = r8     // Catch:{ all -> 0x036b }
            int r8 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x036b }
            int r8 = r8 >> 16
            int r8 = 51 - r8
            int r12 = android.view.View.resolveSizeAndState(r9, r9, r9)     // Catch:{ all -> 0x036b }
            int r12 = r12 + 8718
            float r15 = android.util.TypedValue.complexToFloat(r9)     // Catch:{ all -> 0x036b }
            r13 = 0
            int r15 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            char r15 = (char) r15     // Catch:{ all -> 0x036b }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r12, r15)     // Catch:{ all -> 0x036b }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x036b }
            java.lang.Class[] r12 = new java.lang.Class[r7]     // Catch:{ all -> 0x036b }
            java.lang.Class r15 = java.lang.Integer.TYPE     // Catch:{ all -> 0x036b }
            r12[r9] = r15     // Catch:{ all -> 0x036b }
            java.lang.reflect.Method r8 = r8.getMethod(r3, r12)     // Catch:{ all -> 0x036b }
            r8.invoke(r0, r11)     // Catch:{ all -> 0x036b }
            java.lang.Object r0 = r1.CustomFields$559c97a6
            java.lang.String r8 = r22.DependenciesNotFoundException()
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x0362 }
            r11[r9] = r8     // Catch:{ all -> 0x0362 }
            int r8 = android.graphics.Color.green(r9)     // Catch:{ all -> 0x0362 }
            int r8 = 51 - r8
            float r12 = android.util.TypedValue.complexToFloat(r9)     // Catch:{ all -> 0x0362 }
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            int r12 = 8718 - r12
            int r15 = android.text.TextUtils.getTrimmedLength(r6)     // Catch:{ all -> 0x0362 }
            char r15 = (char) r15     // Catch:{ all -> 0x0362 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r12, r15)     // Catch:{ all -> 0x0362 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0362 }
            java.lang.Class[] r12 = new java.lang.Class[r7]     // Catch:{ all -> 0x0362 }
            r12[r9] = r5     // Catch:{ all -> 0x0362 }
            java.lang.reflect.Method r8 = r8.getMethod(r2, r12)     // Catch:{ all -> 0x0362 }
            r8.invoke(r0, r11)     // Catch:{ all -> 0x0362 }
            android.content.Context r0 = r1.getMessage
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0359 }
            r8[r9] = r0     // Catch:{ all -> 0x0359 }
            int r0 = android.text.TextUtils.indexOf(r6, r14, r9, r9)     // Catch:{ all -> 0x0359 }
            int r0 = 61 - r0
            int r11 = android.view.KeyEvent.keyCodeFromString(r6)     // Catch:{ all -> 0x0359 }
            int r11 = r11 + 11027
            int r12 = android.view.View.combineMeasuredStates(r9, r9)     // Catch:{ all -> 0x0359 }
            int r12 = r12 + 30574
            char r12 = (char) r12     // Catch:{ all -> 0x0359 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r11, r12)     // Catch:{ all -> 0x0359 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0359 }
            java.lang.String r11 = "init"
            java.lang.Class[] r12 = new java.lang.Class[r7]     // Catch:{ all -> 0x0359 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r12[r9] = r15     // Catch:{ all -> 0x0359 }
            java.lang.reflect.Method r0 = r0.getMethod(r11, r12)     // Catch:{ all -> 0x0359 }
            java.lang.Object r0 = r0.invoke(r10, r8)     // Catch:{ all -> 0x0359 }
            int r8 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0350 }
            r11 = 8
            int r8 = r8 >> r11
            int r8 = 32 - r8
            int r11 = android.text.TextUtils.getCapsMode(r6, r9, r9)     // Catch:{ all -> 0x0350 }
            int r11 = r11 + 2935
            float r12 = android.util.TypedValue.complexToFraction(r9, r13, r13)     // Catch:{ all -> 0x0350 }
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            int r12 = r12 + 30273
            char r12 = (char) r12     // Catch:{ all -> 0x0350 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r11, r12)     // Catch:{ all -> 0x0350 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0350 }
            java.lang.reflect.Method r8 = r8.getMethod(r4, r10)     // Catch:{ all -> 0x0350 }
            java.lang.Object r0 = r8.invoke(r0, r10)     // Catch:{ all -> 0x0350 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0350 }
            int r8 = android.view.View.resolveSizeAndState(r9, r9, r9)     // Catch:{ all -> 0x0347 }
            int r8 = 62 - r8
            float r11 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0347 }
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r11 = 11028 - r11
            int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0347 }
            int r12 = r12 >> 16
            int r12 = r12 + 30574
            char r12 = (char) r12     // Catch:{ all -> 0x0347 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r11, r12)     // Catch:{ all -> 0x0347 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0347 }
            java.lang.String r11 = "DisabledBluetoothException"
            java.lang.reflect.Method r8 = r8.getMethod(r11, r10)     // Catch:{ all -> 0x0347 }
            java.lang.Object r8 = r8.invoke(r10, r10)     // Catch:{ all -> 0x0347 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0347 }
            com.geocomply.internal.fromCode r11 = new com.geocomply.internal.fromCode
            java.lang.String r12 = r1.remove
            r11.<init>(r0, r8, r12)
            r8 = 3
            r12 = 2
            java.lang.String r0 = r11.valueOf()     // Catch:{ Exception -> 0x0282 }
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r11 = r1.get     // Catch:{ Exception -> 0x0282 }
            java.lang.String r15 = "pvs.request"
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0279 }
            r13[r7] = r15     // Catch:{ all -> 0x0279 }
            r13[r9] = r11     // Catch:{ all -> 0x0279 }
            int r11 = android.view.View.resolveSizeAndState(r9, r9, r9)     // Catch:{ all -> 0x0279 }
            int r11 = 62 - r11
            int r15 = android.text.TextUtils.indexOf(r6, r6)     // Catch:{ all -> 0x0279 }
            int r15 = r15 + 11027
            char r14 = android.text.AndroidCharacter.getMirror(r14)     // Catch:{ all -> 0x0279 }
            int r14 = 30622 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x0279 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r15, r14)     // Catch:{ all -> 0x0279 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0279 }
            java.lang.Class[] r14 = new java.lang.Class[r12]     // Catch:{ all -> 0x0279 }
            java.lang.Class<java.util.Map> r15 = java.util.Map.class
            r14[r9] = r15     // Catch:{ all -> 0x0279 }
            r14[r7] = r5     // Catch:{ all -> 0x0279 }
            java.lang.reflect.Method r11 = r11.getMethod(r4, r14)     // Catch:{ all -> 0x0279 }
            java.lang.Object r11 = r11.invoke(r10, r13)     // Catch:{ all -> 0x0279 }
            java.lang.Long r11 = (java.lang.Long) r11     // Catch:{ all -> 0x0279 }
            r11.longValue()     // Catch:{ all -> 0x0279 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0282 }
            r11.<init>()     // Catch:{ Exception -> 0x0282 }
            r13 = 4
            int[] r13 = new int[r13]     // Catch:{ Exception -> 0x0282 }
            r14 = 33
            r13[r9] = r14     // Catch:{ Exception -> 0x0282 }
            r14 = 29
            r13[r7] = r14     // Catch:{ Exception -> 0x0282 }
            r14 = 8
            r13[r12] = r14     // Catch:{ Exception -> 0x0282 }
            r14 = 22
            r13[r8] = r14     // Catch:{ Exception -> 0x0282 }
            java.lang.Object[] r14 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x0282 }
            BuildConfig(r10, r13, r7, r14)     // Catch:{ Exception -> 0x0282 }
            r13 = r14[r9]     // Catch:{ Exception -> 0x0282 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ Exception -> 0x0282 }
            java.lang.String r13 = r13.intern()     // Catch:{ Exception -> 0x0282 }
            r11.append(r13)     // Catch:{ Exception -> 0x0282 }
            r11.append(r0)     // Catch:{ Exception -> 0x0282 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0282 }
            java.lang.Object[] r13 = new java.lang.Object[r7]     // Catch:{ all -> 0x0270 }
            r13[r9] = r11     // Catch:{ all -> 0x0270 }
            float r11 = android.util.TypedValue.complexToFloat(r9)     // Catch:{ all -> 0x0270 }
            r14 = 0
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            int r11 = r11 + 62
            int r14 = android.view.MotionEvent.axisFromString(r6)     // Catch:{ all -> 0x0270 }
            int r14 = 11026 - r14
            long r18 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0270 }
            r20 = 0
            int r15 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            int r15 = 30575 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0270 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r14, r15)     // Catch:{ all -> 0x0270 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0270 }
            java.lang.String r14 = "keySet"
            java.lang.Class[] r15 = new java.lang.Class[r7]     // Catch:{ all -> 0x0270 }
            r15[r9] = r5     // Catch:{ all -> 0x0270 }
            java.lang.reflect.Method r11 = r11.getMethod(r14, r15)     // Catch:{ all -> 0x0270 }
            r11.invoke(r10, r13)     // Catch:{ all -> 0x0270 }
            java.lang.Object r11 = r1.CustomFields$559c97a6     // Catch:{ Exception -> 0x0282 }
            java.lang.Object[] r13 = new java.lang.Object[r7]     // Catch:{ all -> 0x0267 }
            r13[r9] = r0     // Catch:{ all -> 0x0267 }
            int r0 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ all -> 0x0267 }
            int r0 = 51 - r0
            int r14 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0267 }
            int r14 = r14 >> 16
            int r14 = 8718 - r14
            r18 = 0
            int r15 = android.widget.ExpandableListView.getPackedPositionGroup(r18)     // Catch:{ all -> 0x0267 }
            char r15 = (char) r15     // Catch:{ all -> 0x0267 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r14, r15)     // Catch:{ all -> 0x0267 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0267 }
            java.lang.String r14 = "valueOf"
            java.lang.Class[] r15 = new java.lang.Class[r7]     // Catch:{ all -> 0x0267 }
            r15[r9] = r5     // Catch:{ all -> 0x0267 }
            java.lang.reflect.Method r0 = r0.getMethod(r14, r15)     // Catch:{ all -> 0x0267 }
            r0.invoke(r11, r13)     // Catch:{ all -> 0x0267 }
            int r0 = DisabledBluetoothException
            int r0 = r0 + r7
            int r2 = r0 % 128
            DisabledIndoorGeolocationException = r2
            int r0 = r0 % r12
            return
        L_0x0267:
            r0 = move-exception
            java.lang.Throwable r11 = r0.getCause()     // Catch:{ Exception -> 0x0282 }
            if (r11 == 0) goto L_0x026f
            throw r11     // Catch:{ Exception -> 0x0282 }
        L_0x026f:
            throw r0     // Catch:{ Exception -> 0x0282 }
        L_0x0270:
            r0 = move-exception
            java.lang.Throwable r11 = r0.getCause()     // Catch:{ Exception -> 0x0282 }
            if (r11 == 0) goto L_0x0278
            throw r11     // Catch:{ Exception -> 0x0282 }
        L_0x0278:
            throw r0     // Catch:{ Exception -> 0x0282 }
        L_0x0279:
            r0 = move-exception
            java.lang.Throwable r11 = r0.getCause()     // Catch:{ Exception -> 0x0282 }
            if (r11 == 0) goto L_0x0281
            throw r11     // Catch:{ Exception -> 0x0282 }
        L_0x0281:
            throw r0     // Catch:{ Exception -> 0x0282 }
        L_0x0282:
            r0 = move-exception
            java.lang.String r11 = "Error while create message to request to PVS service: {0}"
            java.lang.Object[] r13 = new java.lang.Object[r7]
            java.lang.String r0 = r0.getMessage()
            r13[r9] = r0
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch:{ all -> 0x033e }
            r0[r12] = r13     // Catch:{ all -> 0x033e }
            r0[r7] = r11     // Catch:{ all -> 0x033e }
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x033e }
            r0[r9] = r11     // Catch:{ all -> 0x033e }
            int r13 = android.view.KeyEvent.keyCodeFromString(r6)     // Catch:{ all -> 0x033e }
            int r13 = r13 + 55
            int r14 = android.os.Process.getGidForName(r6)     // Catch:{ all -> 0x033e }
            int r14 = 10568 - r14
            int r15 = android.text.TextUtils.indexOf(r6, r6)     // Catch:{ all -> 0x033e }
            r17 = 55035(0xd6fb, float:7.712E-41)
            int r15 = r17 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x033e }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)     // Catch:{ all -> 0x033e }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x033e }
            java.lang.String r14 = "valueOf"
            java.lang.Class[] r15 = new java.lang.Class[r8]     // Catch:{ all -> 0x033e }
            java.lang.Class r17 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x033e }
            r15[r9] = r17     // Catch:{ all -> 0x033e }
            r15[r7] = r5     // Catch:{ all -> 0x033e }
            java.lang.Class<java.lang.Object[]> r18 = java.lang.Object[].class
            r15[r12] = r18     // Catch:{ all -> 0x033e }
            java.lang.reflect.Method r13 = r13.getMethod(r14, r15)     // Catch:{ all -> 0x033e }
            r13.invoke(r10, r0)     // Catch:{ all -> 0x033e }
            int r0 = r1.CancelReason
            int r13 = r22.EncryptRequestException()
            if (r0 >= r13) goto L_0x0321
            int r0 = r1.CancelReason
            int r0 = r0 + r7
            r1.CancelReason = r0
            java.lang.String r13 = "Retry creating JSON request, attempt: {0}"
            java.lang.Object[] r14 = new java.lang.Object[r7]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r14[r9] = r0
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch:{ all -> 0x0318 }
            r0[r12] = r14     // Catch:{ all -> 0x0318 }
            r0[r7] = r13     // Catch:{ all -> 0x0318 }
            r0[r9] = r11     // Catch:{ all -> 0x0318 }
            int r11 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0318 }
            r13 = 8
            int r11 = r11 >> r13
            int r11 = 55 - r11
            int r13 = android.text.TextUtils.indexOf(r6, r6, r9, r9)     // Catch:{ all -> 0x0318 }
            int r13 = r13 + 10569
            int r14 = android.text.TextUtils.indexOf(r6, r6, r9, r9)     // Catch:{ all -> 0x0318 }
            r15 = 55035(0xd6fb, float:7.712E-41)
            int r14 = r14 + r15
            char r14 = (char) r14     // Catch:{ all -> 0x0318 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r13, r14)     // Catch:{ all -> 0x0318 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0318 }
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x0318 }
            r8[r9] = r17     // Catch:{ all -> 0x0318 }
            r8[r7] = r5     // Catch:{ all -> 0x0318 }
            java.lang.Class<java.lang.Object[]> r7 = java.lang.Object[].class
            r8[r12] = r7     // Catch:{ all -> 0x0318 }
            java.lang.reflect.Method r7 = r11.getMethod(r2, r8)     // Catch:{ all -> 0x0318 }
            r7.invoke(r10, r0)     // Catch:{ all -> 0x0318 }
            goto L_0x000c
        L_0x0318:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0320
            throw r2
        L_0x0320:
            throw r0
        L_0x0321:
            com.geocomply.internal.DisabledBluetoothException r0 = com.geocomply.internal.DisabledBluetoothException.COULD_NOT_CREATE_PVS_REQUEST
            int r2 = r0.getCode()
            java.lang.String r0 = r0.CancelReason()
            com.geocomply.internal.EncryptRequestException r3 = com.geocomply.internal.EncryptRequestException.NO_SUB_ERROR
            java.lang.String r3 = r3.BuildConfig()
            r1.BuildConfig(r2, r0, r3)
            int r0 = DisabledIndoorGeolocationException
            int r0 = r0 + 47
            int r2 = r0 % 128
            DisabledBluetoothException = r2
            int r0 = r0 % r12
            return
        L_0x033e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0346
            throw r2
        L_0x0346:
            throw r0
        L_0x0347:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x034f
            throw r2
        L_0x034f:
            throw r0
        L_0x0350:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0358
            throw r2
        L_0x0358:
            throw r0
        L_0x0359:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0361
            throw r2
        L_0x0361:
            throw r0
        L_0x0362:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x036a
            throw r2
        L_0x036a:
            throw r0
        L_0x036b:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0373
            throw r2
        L_0x0373:
            throw r0
        L_0x0374:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x037c
            throw r2
        L_0x037c:
            throw r0
        L_0x037d:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0385
            throw r2
        L_0x0385:
            throw r0
        L_0x0386:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x038e
            throw r2
        L_0x038e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.getEventListener():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v11, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void getGeolocationReason() {
        /*
            r18 = this;
            r1 = r18
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            java.lang.String r3 = "valueOf"
            java.lang.String r4 = ""
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
        L_0x000a:
            r6 = 55035(0xd6fb, float:7.712E-41)
            r7 = 0
            r8 = 2
            r9 = 1
            r10 = 0
            java.lang.String r0 = "Request for token"
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x00e7 }
            r11[r10] = r0     // Catch:{ all -> 0x00e7 }
            r0 = 0
            float r12 = android.graphics.PointF.length(r0, r0)     // Catch:{ all -> 0x00e7 }
            int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            int r12 = r12 + 55
            int r13 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x00e7 }
            int r13 = r13 >> 16
            int r13 = 10569 - r13
            int r14 = android.view.View.resolveSize(r10, r10)     // Catch:{ all -> 0x00e7 }
            int r14 = r6 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x00e7 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r14)     // Catch:{ all -> 0x00e7 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x00e7 }
            java.lang.String r13 = "getCode"
            java.lang.Class[] r14 = new java.lang.Class[r9]     // Catch:{ all -> 0x00e7 }
            r14[r10] = r5     // Catch:{ all -> 0x00e7 }
            java.lang.reflect.Method r12 = r12.getMethod(r13, r14)     // Catch:{ all -> 0x00e7 }
            r12.invoke(r7, r11)     // Catch:{ all -> 0x00e7 }
            java.lang.String r11 = "$PVS_REQUEST_INTEGRITY_TOKEN$$Request for token"
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x00de }
            r12[r10] = r11     // Catch:{ all -> 0x00de }
            long r13 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x00de }
            r15 = -1
            int r11 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            int r11 = 63 - r11
            int r13 = android.view.View.MeasureSpec.getMode(r10)     // Catch:{ all -> 0x00de }
            int r13 = r13 + 11027
            int r14 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x00de }
            int r14 = r14 + 30574
            char r14 = (char) r14     // Catch:{ all -> 0x00de }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r13, r14)     // Catch:{ all -> 0x00de }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x00de }
            java.lang.String r13 = "keySet"
            java.lang.Class[] r14 = new java.lang.Class[r9]     // Catch:{ all -> 0x00de }
            r14[r10] = r5     // Catch:{ all -> 0x00de }
            java.lang.reflect.Method r11 = r11.getMethod(r13, r14)     // Catch:{ all -> 0x00de }
            r11.invoke(r7, r12)     // Catch:{ all -> 0x00de }
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r11 = r1.get     // Catch:{ Exception -> 0x00f0 }
            java.lang.String r12 = "pvs.token"
            java.lang.Object[] r13 = new java.lang.Object[r8]     // Catch:{ all -> 0x00d5 }
            r13[r9] = r12     // Catch:{ all -> 0x00d5 }
            r13[r10] = r11     // Catch:{ all -> 0x00d5 }
            float r11 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x00d5 }
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            int r0 = 63 - r0
            int r11 = android.graphics.Color.argb(r10, r10, r10, r10)     // Catch:{ all -> 0x00d5 }
            int r11 = 11027 - r11
            int r12 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x00d5 }
            int r12 = 30574 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x00d5 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r11, r12)     // Catch:{ all -> 0x00d5 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00d5 }
            java.lang.String r11 = "values"
            java.lang.Class[] r12 = new java.lang.Class[r8]     // Catch:{ all -> 0x00d5 }
            java.lang.Class<java.util.Map> r14 = java.util.Map.class
            r12[r10] = r14     // Catch:{ all -> 0x00d5 }
            r12[r9] = r5     // Catch:{ all -> 0x00d5 }
            java.lang.reflect.Method r0 = r0.getMethod(r11, r12)     // Catch:{ all -> 0x00d5 }
            java.lang.Object r0 = r0.invoke(r7, r13)     // Catch:{ all -> 0x00d5 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x00d5 }
            r0.longValue()     // Catch:{ all -> 0x00d5 }
            android.content.Context r0 = r1.getMessage     // Catch:{ Exception -> 0x00f0 }
            com.google.android.play.core.integrity.IntegrityManager r0 = com.google.android.play.core.integrity.IntegrityManagerFactory.create(r0)     // Catch:{ Exception -> 0x00f0 }
            com.google.android.play.core.integrity.IntegrityTokenRequest$Builder r11 = com.google.android.play.core.integrity.IntegrityTokenRequest.builder()     // Catch:{ Exception -> 0x00f0 }
            java.lang.String r12 = r1.EncryptRequestException     // Catch:{ Exception -> 0x00f0 }
            com.google.android.play.core.integrity.IntegrityTokenRequest$Builder r11 = r11.setNonce(r12)     // Catch:{ Exception -> 0x00f0 }
            long r12 = r18.Error()     // Catch:{ Exception -> 0x00f0 }
            com.google.android.play.core.integrity.IntegrityTokenRequest$Builder r11 = r11.setCloudProjectNumber(r12)     // Catch:{ Exception -> 0x00f0 }
            com.google.android.play.core.integrity.IntegrityTokenRequest r11 = r11.build()     // Catch:{ Exception -> 0x00f0 }
            com.google.android.gms.tasks.Task r0 = r0.requestIntegrityToken(r11)     // Catch:{ Exception -> 0x00f0 }
            r0.addOnSuccessListener(r1)     // Catch:{ Exception -> 0x00f0 }
            r0.addOnFailureListener(r1)     // Catch:{ Exception -> 0x00f0 }
            return
        L_0x00d5:
            r0 = move-exception
            java.lang.Throwable r11 = r0.getCause()     // Catch:{ Exception -> 0x00f0 }
            if (r11 == 0) goto L_0x00dd
            throw r11     // Catch:{ Exception -> 0x00f0 }
        L_0x00dd:
            throw r0     // Catch:{ Exception -> 0x00f0 }
        L_0x00de:
            r0 = move-exception
            java.lang.Throwable r11 = r0.getCause()     // Catch:{ Exception -> 0x00f0 }
            if (r11 == 0) goto L_0x00e6
            throw r11     // Catch:{ Exception -> 0x00f0 }
        L_0x00e6:
            throw r0     // Catch:{ Exception -> 0x00f0 }
        L_0x00e7:
            r0 = move-exception
            java.lang.Throwable r11 = r0.getCause()     // Catch:{ Exception -> 0x00f0 }
            if (r11 == 0) goto L_0x00ef
            throw r11     // Catch:{ Exception -> 0x00f0 }
        L_0x00ef:
            throw r0     // Catch:{ Exception -> 0x00f0 }
        L_0x00f0:
            r0 = move-exception
            java.lang.String r11 = "Error while retrieving token: {0}"
            java.lang.Object[] r12 = new java.lang.Object[r9]
            java.lang.String r0 = r0.getMessage()
            r12[r10] = r0
            r0 = 3
            java.lang.Object[] r13 = new java.lang.Object[r0]     // Catch:{ all -> 0x01e9 }
            r13[r8] = r12     // Catch:{ all -> 0x01e9 }
            r13[r9] = r11     // Catch:{ all -> 0x01e9 }
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x01e9 }
            r13[r10] = r11     // Catch:{ all -> 0x01e9 }
            int r12 = android.view.View.MeasureSpec.getSize(r10)     // Catch:{ all -> 0x01e9 }
            int r12 = 55 - r12
            int r14 = android.view.View.getDefaultSize(r10, r10)     // Catch:{ all -> 0x01e9 }
            int r14 = 10569 - r14
            r15 = 55083(0xd72b, float:7.7188E-41)
            r16 = 48
            char r16 = android.text.AndroidCharacter.getMirror(r16)     // Catch:{ all -> 0x01e9 }
            int r15 = r15 - r16
            char r15 = (char) r15     // Catch:{ all -> 0x01e9 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ all -> 0x01e9 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x01e9 }
            java.lang.Class[] r14 = new java.lang.Class[r0]     // Catch:{ all -> 0x01e9 }
            java.lang.Class r15 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x01e9 }
            r14[r10] = r15     // Catch:{ all -> 0x01e9 }
            r14[r9] = r5     // Catch:{ all -> 0x01e9 }
            r14[r8] = r2     // Catch:{ all -> 0x01e9 }
            java.lang.reflect.Method r12 = r12.getMethod(r3, r14)     // Catch:{ all -> 0x01e9 }
            r12.invoke(r7, r13)     // Catch:{ all -> 0x01e9 }
            int r12 = r1.CancelReason
            int r13 = r18.EncryptRequestException()
            if (r12 >= r13) goto L_0x0197
            int r12 = r1.CancelReason
            int r12 = r12 + r9
            r1.CancelReason = r12
            java.lang.String r13 = "Retry retrieving token, attempt: {0}"
            java.lang.Object[] r14 = new java.lang.Object[r9]
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r14[r10] = r12
            java.lang.Object[] r12 = new java.lang.Object[r0]     // Catch:{ all -> 0x018e }
            r12[r8] = r14     // Catch:{ all -> 0x018e }
            r12[r9] = r13     // Catch:{ all -> 0x018e }
            r12[r10] = r11     // Catch:{ all -> 0x018e }
            int r11 = android.os.Process.getThreadPriority(r10)     // Catch:{ all -> 0x018e }
            int r11 = r11 + 20
            int r11 = r11 >> 6
            int r11 = 55 - r11
            int r13 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x018e }
            int r13 = r13 >> 16
            int r13 = 10569 - r13
            int r14 = android.graphics.Color.argb(r10, r10, r10, r10)     // Catch:{ all -> 0x018e }
            int r14 = r14 + r6
            char r6 = (char) r14     // Catch:{ all -> 0x018e }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r11, r13, r6)     // Catch:{ all -> 0x018e }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x018e }
            java.lang.String r11 = "CancelReason"
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch:{ all -> 0x018e }
            r0[r10] = r15     // Catch:{ all -> 0x018e }
            r0[r9] = r5     // Catch:{ all -> 0x018e }
            r0[r8] = r2     // Catch:{ all -> 0x018e }
            java.lang.reflect.Method r0 = r6.getMethod(r11, r0)     // Catch:{ all -> 0x018e }
            r0.invoke(r7, r12)     // Catch:{ all -> 0x018e }
            int r0 = DisabledBluetoothException
            int r0 = r0 + 89
            int r6 = r0 % 128
            DisabledIndoorGeolocationException = r6
            int r0 = r0 % r8
            goto L_0x000a
        L_0x018e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0196
            throw r2
        L_0x0196:
            throw r0
        L_0x0197:
            java.lang.String r0 = "Stop PVS checking"
            java.lang.Object[] r2 = new java.lang.Object[r8]     // Catch:{ all -> 0x01e0 }
            r2[r9] = r0     // Catch:{ all -> 0x01e0 }
            r2[r10] = r11     // Catch:{ all -> 0x01e0 }
            r0 = 16777271(0x1000037, float:2.351004E-38)
            int r11 = android.graphics.Color.rgb(r10, r10, r10)     // Catch:{ all -> 0x01e0 }
            int r11 = r11 + r0
            long r12 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x01e0 }
            r16 = 0
            int r0 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            int r0 = r0 + 10568
            int r4 = android.text.TextUtils.getTrimmedLength(r4)     // Catch:{ all -> 0x01e0 }
            int r4 = r4 + r6
            char r4 = (char) r4     // Catch:{ all -> 0x01e0 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r11, r0, r4)     // Catch:{ all -> 0x01e0 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01e0 }
            java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch:{ all -> 0x01e0 }
            r4[r10] = r15     // Catch:{ all -> 0x01e0 }
            r4[r9] = r5     // Catch:{ all -> 0x01e0 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x01e0 }
            r0.invoke(r7, r2)     // Catch:{ all -> 0x01e0 }
            com.geocomply.internal.DisabledBluetoothException r0 = com.geocomply.internal.DisabledBluetoothException.COULD_NOT_REQUEST_INTEGRITY_TOKEN
            int r2 = r0.getCode()
            java.lang.String r0 = r0.CancelReason()
            com.geocomply.internal.EncryptRequestException r3 = com.geocomply.internal.EncryptRequestException.NO_SUB_ERROR
            java.lang.String r3 = r3.BuildConfig()
            r1.BuildConfig(r2, r0, r3)
            values = r10
            return
        L_0x01e0:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01e8
            throw r2
        L_0x01e8:
            throw r0
        L_0x01e9:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01f1
            throw r2
        L_0x01f1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.getGeolocationReason():void");
    }

    private void getInstance() {
        boolean z10;
        Throwable cause;
        Throwable cause2;
        Class<String> cls = String.class;
        StringBuilder sb2 = new StringBuilder("getConfigInfo, config_url:");
        boolean z11 = false;
        try {
            sb2.append((String) ((Class) getCode.CancelReason(35 - TextUtils.getOffsetAfter("", 0), 1008 - View.combineMeasuredStates(0, 0), (char) Gravity.getAbsoluteGravity(0, 0))).getMethod("getMessage", (Class[]) null).invoke(this.valueOf$1db9d19d, (Object[]) null));
            try {
                ((Class) getCode.CancelReason(Color.argb(0, 0, 0, 0) + 55, Color.blue(0) + 10569, (char) (55035 - TextUtils.getOffsetAfter("", 0)))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
                if (this.BuildConfig$a50ba37 == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    int i10 = DisabledIndoorGeolocationException + 69;
                    DisabledBluetoothException = i10 % 128;
                    int i11 = i10 % 2;
                    try {
                        try {
                            try {
                                Object invoke = ((Class) getCode.CancelReason(View.resolveSize(0, 0) + 62, Color.rgb(0, 0, 0) + 16788243, (char) (TextUtils.getOffsetAfter("", 0) + 30574))).getMethod("getCode", new Class[]{List.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(62 - (ViewConfiguration.getPressedStateDuration() >> 16), KeyEvent.normalizeMetaState(0) + 11027, (char) (KeyEvent.normalizeMetaState(0) + 30574))).getMethod("BuildConfig", new Class[]{cls}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason((Process.myPid() >> 22) + 35, Color.rgb(0, 0, 0) + 16778224, (char) (-1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))))).getMethod("fromCode", (Class[]) null).invoke(this.valueOf$1db9d19d, (Object[]) null)})});
                                try {
                                    Object invoke2 = ((Class) getCode.CancelReason(Gravity.getAbsoluteGravity(0, 0) + 35, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1008, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 1))).getMethod("getMessage", (Class[]) null).invoke(this.valueOf$1db9d19d, (Object[]) null);
                                    try {
                                        Object invoke3 = ((Class) getCode.CancelReason(36 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), TextUtils.indexOf("", '0') + 1009, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)))).getMethod("put", (Class[]) null).invoke(this.valueOf$1db9d19d, (Object[]) null);
                                        try {
                                            Object invoke4 = ((Class) getCode.CancelReason(35 - Color.blue(0), 1008 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).getMethod("ClientDeviceConfigListenerNotFoundException", (Class[]) null).invoke(this.valueOf$1db9d19d, (Object[]) null);
                                            try {
                                                Object[] objArr = new Object[4];
                                                objArr[3] = invoke;
                                                objArr[2] = invoke4;
                                                objArr[1] = invoke3;
                                                objArr[0] = invoke2;
                                                this.BuildConfig$a50ba37 = (isMyIpServiceRunning) ((Class) getCode.CancelReason(47 - TextUtils.getTrimmedLength(""), 7646 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 39659))).getMethod("getCode", new Class[]{cls, cls, cls, List.class}).invoke((Object) null, objArr);
                                                int i12 = DisabledBluetoothException + 105;
                                                DisabledIndoorGeolocationException = i12 % 128;
                                                int i13 = i12 % 2;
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
                }
                isMyIpServiceRunning ismyipservicerunning = this.BuildConfig$a50ba37;
                try {
                    ((Class) getCode.CancelReason((ViewConfiguration.getTouchSlop() >> 8) + 47, 7646 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (39658 - (ViewConfiguration.getKeyRepeatDelay() >> 16)))).getMethod("values", new Class[]{PropertyChangeListener.class}).invoke(ismyipservicerunning, new Object[]{setUserId$4c298363()});
                    Handler handler = this.ClientDeviceConfigListenerNotFoundException;
                    if (handler != null) {
                        handler.post(new Runnable() {
                            public final void run() {
                                Object obj;
                                Throwable cause;
                                setUserPhoneNumber setuserphonenumber = setUserPhoneNumber.this;
                                isMyIpServiceRunning ismyipservicerunning = setuserphonenumber.BuildConfig$a50ba37;
                                if (ismyipservicerunning != null && (obj = setuserphonenumber.valueOf$1db9d19d) != null) {
                                    try {
                                        int intValue = ((Integer) ((Class) getCode.CancelReason((ViewConfiguration.getPressedStateDuration() >> 16) + 35, KeyEvent.keyCodeFromString("") + 1008, (char) (-1 - TextUtils.lastIndexOf("", '0', 0)))).getMethod("remove", (Class[]) null).invoke(obj, (Object[]) null)).intValue();
                                        try {
                                            Object[] objArr = new Object[2];
                                            objArr[1] = null;
                                            objArr[0] = Integer.valueOf(intValue);
                                            ((Class) getCode.CancelReason(Color.argb(0, 0, 0, 0) + 47, (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 7645, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 39658))).getMethod("values", new Class[]{Integer.TYPE, (Class) getCode.CancelReason((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 42, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 684, (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))}).invoke(ismyipservicerunning, objArr);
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
                            }
                        });
                        return;
                    }
                    isMyIpServiceRunning ismyipservicerunning2 = this.BuildConfig$a50ba37;
                    try {
                        int intValue = ((Integer) ((Class) getCode.CancelReason(35 - ExpandableListView.getPackedPositionType(0), 1008 - View.combineMeasuredStates(0, 0), (char) (ViewConfiguration.getLongPressTimeout() >> 16))).getMethod("remove", (Class[]) null).invoke(this.valueOf$1db9d19d, (Object[]) null)).intValue();
                        try {
                            Object[] objArr2 = new Object[2];
                            objArr2[1] = null;
                            objArr2[0] = Integer.valueOf(intValue);
                            ((Class) getCode.CancelReason(View.getDefaultSize(0, 0) + 47, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 7646, (char) ((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 39657))).getMethod("values", new Class[]{Integer.TYPE, (Class) getCode.CancelReason(42 - (ViewConfiguration.getJumpTapTimeout() >> 16), 684 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)))}).invoke(ismyipservicerunning2, objArr2);
                            int i14 = DisabledBluetoothException + 17;
                            DisabledIndoorGeolocationException = i14 % 128;
                            if (i14 % 2 != 0) {
                                z11 = true;
                            }
                            if (!z11) {
                                try {
                                    throw null;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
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
    }

    static void getMessage() {
        char[] cArr = new char[f.SDK_ASSET_ILLUSTRATION_PLAID_LOGO_NAVBAR_VALUE];
        // fill-array-data instruction
        cArr[0] = 95;
        cArr[1] = 197;
        cArr[2] = 203;
        cArr[3] = 201;
        cArr[4] = 200;
        cArr[5] = 173;
        cArr[6] = 139;
        cArr[7] = 134;
        cArr[8] = 164;
        cArr[9] = 196;
        cArr[10] = 194;
        cArr[11] = 190;
        cArr[12] = 189;
        cArr[13] = 194;
        cArr[14] = 167;
        cArr[15] = 161;
        cArr[16] = 189;
        cArr[17] = 193;
        cArr[18] = 192;
        cArr[19] = 192;
        cArr[20] = 197;
        cArr[21] = 197;
        cArr[22] = 197;
        cArr[23] = 201;
        cArr[24] = 170;
        cArr[25] = 165;
        cArr[26] = 192;
        cArr[27] = 195;
        cArr[28] = 168;
        cArr[29] = 164;
        cArr[30] = 196;
        cArr[31] = 194;
        cArr[32] = 196;
        cArr[33] = 103;
        cArr[34] = 97;
        cArr[35] = 92;
        cArr[36] = 81;
        cArr[37] = 90;
        cArr[38] = 79;
        cArr[39] = 77;
        cArr[40] = 92;
        cArr[41] = 86;
        cArr[42] = 81;
        cArr[43] = 103;
        cArr[44] = 92;
        cArr[45] = 81;
        cArr[46] = 85;
        cArr[47] = 74;
        cArr[48] = 93;
        cArr[49] = 91;
        cArr[50] = 103;
        cArr[51] = 91;
        cArr[52] = 94;
        cArr[53] = 88;
        cArr[54] = 44;
        cArr[55] = 44;
        cArr[56] = 44;
        cArr[57] = 86;
        cArr[58] = 77;
        cArr[59] = 83;
        cArr[60] = 87;
        cArr[61] = 92;
        cArr[62] = 103;
        cArr[63] = 198;
        cArr[64] = 204;
        cArr[65] = 208;
        cArr[66] = 200;
        cArr[67] = 200;
        cArr[68] = 194;
        cArr[69] = 190;
        cArr[70] = 174;
        cArr[71] = 158;
        cArr[72] = 158;
        cArr[73] = 180;
        cArr[74] = 205;
        cArr[75] = 206;
        cArr[76] = 211;
        cArr[77] = 203;
        cArr[78] = 196;
        cArr[79] = 197;
        cArr[80] = 189;
        cArr[81] = 41;
        cArr[82] = 77;
        cArr[83] = 78;
        cArr[84] = 86;
        cArr[85] = 92;
        cArr[86] = 89;
        cArr[87] = 81;
        cArr[88] = 77;
        cArr[89] = 72;
        cArr[90] = 73;
        cArr[91] = 86;
        cArr[92] = 89;
        cArr[93] = 84;
        cArr[94] = 76;
        cArr[95] = 67;
        cArr[96] = 68;
        cArr[97] = 76;
        cArr[98] = 83;
        cArr[99] = 59;
        cArr[100] = 36;
        cArr[101] = 36;
        cArr[102] = 58;
        cArr[103] = 83;
        cArr[104] = 84;
        cArr[105] = 89;
        cArr[106] = 88;
        cArr[107] = 75;
        cArr[108] = 68;
        cArr[109] = 68;
        cArr[110] = 71;
        cArr[111] = 79;
        cArr[112] = 77;
        cArr[113] = 82;
        cArr[114] = 84;
        cArr[115] = 75;
        cArr[116] = 81;
        cArr[117] = 76;
        cArr[118] = 70;
        cArr[119] = 36;
        cArr[120] = 77;
        cArr[121] = 76;
        cArr[122] = 70;
        cArr[123] = 76;
        cArr[124] = 81;
        cArr[125] = 75;
        cArr[126] = 84;
        cArr[127] = 82;
        cArr[128] = 77;
        cArr[129] = 79;
        cArr[130] = 71;
        cArr[131] = 68;
        cArr[132] = 68;
        cArr[133] = 75;
        cArr[134] = 88;
        cArr[135] = 89;
        cArr[136] = 84;
        cArr[137] = 83;
        cArr[138] = 58;
        cArr[139] = 36;
        cArr[140] = 36;
        cArr[141] = 52;
        cArr[142] = 75;
        cArr[143] = 83;
        cArr[144] = 80;
        cArr[145] = 74;
        cArr[146] = 69;
        cArr[147] = 67;
        cArr[148] = 82;
        cArr[149] = 86;
        cArr[150] = 73;
        cArr[151] = 72;
        cArr[152] = 77;
        cArr[153] = 81;
        cArr[154] = 89;
        cArr[155] = 92;
        cArr[156] = 86;
        cArr[157] = 35;
        cArr[158] = 71;
        cArr[159] = 70;
        cArr[160] = 66;
        cArr[161] = 74;
        cArr[162] = 78;
        cArr[163] = 76;
        cArr[164] = 78;
        cArr[165] = 86;
        cArr[166] = 88;
        cArr[167] = 75;
        cArr[168] = 76;
        cArr[169] = 84;
        cArr[170] = 80;
        cArr[171] = 80;
        cArr[172] = 89;
        cArr[173] = 89;
        cArr[174] = 84;
        cArr[175] = 76;
        cArr[176] = 67;
        cArr[177] = 68;
        cArr[178] = 76;
        cArr[179] = 83;
        cArr[180] = 59;
        cArr[181] = 36;
        cArr[182] = 36;
        cArr[183] = 58;
        cArr[184] = 83;
        cArr[185] = 84;
        cArr[186] = 89;
        cArr[187] = 88;
        cArr[188] = 75;
        cArr[189] = 68;
        cArr[190] = 68;
        cArr[191] = 71;
        cArr[192] = 79;
        cArr[193] = 77;
        cArr[194] = 82;
        cArr[195] = 90;
        cArr[196] = 77;
        cArr[197] = 75;
        cArr[198] = 77;
        cArr[199] = 51;
        cArr[200] = 99;
        cArr[201] = 101;
        cArr[202] = 106;
        cArr[203] = 112;
        cArr[204] = 115;
        cArr[205] = 107;
        cArr[206] = 84;
        cArr[207] = 68;
        cArr[208] = 68;
        cArr[209] = 90;
        cArr[210] = 115;
        cArr[211] = 116;
        cArr[212] = 121;
        cArr[213] = 120;
        cArr[214] = 107;
        cArr[215] = 100;
        cArr[216] = 100;
        cArr[217] = 103;
        cArr[218] = 111;
        cArr[219] = 109;
        cArr[220] = 114;
        cArr[221] = 122;
        cArr[222] = 109;
        cArr[223] = 107;
        cArr[224] = 109;
        cArr[225] = 103;
        cArr[226] = 103;
        cArr[227] = 102;
        cArr[228] = 98;
        cArr[229] = 106;
        cArr[230] = 110;
        cArr[231] = 108;
        cArr[232] = 110;
        cArr[233] = 118;
        cArr[234] = 120;
        cArr[235] = 107;
        cArr[236] = 108;
        cArr[237] = 116;
        cArr[238] = 112;
        cArr[239] = 112;
        cArr[240] = 121;
        DependenciesNotFoundException = cArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00f1, code lost:
        if (android.text.TextUtils.isEmpty((java.lang.CharSequence) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(35 - (android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1008, (char) android.text.TextUtils.getTrimmedLength(""))).getMethod("ClientDeviceConfigListenerNotFoundException", (java.lang.Class[]) null).invoke(r12.valueOf$1db9d19d, (java.lang.Object[]) null)) == false) goto L_0x0130;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x012e, code lost:
        if (android.text.TextUtils.isEmpty((java.lang.CharSequence) ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 36, (android.os.SystemClock.currentThreadTimeMillis() > -1 ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 1007, (char) (android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24))).getMethod("ClientDeviceConfigListenerNotFoundException", (java.lang.Class[]) null).invoke(r12.valueOf$1db9d19d, (java.lang.Object[]) null)) == false) goto L_0x0130;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean getUserId() {
        /*
            r12 = this;
            java.lang.String r0 = ""
            java.lang.Object r1 = r12.valueOf$1db9d19d
            int r2 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0195 }
            int r2 = r2 >> 16
            int r2 = r2 + 35
            r3 = 0
            int r4 = android.text.TextUtils.indexOf(r0, r0, r3)     // Catch:{ all -> 0x0195 }
            int r4 = r4 + 1008
            long r5 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0195 }
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r9 = r9 + -1
            char r5 = (char) r9     // Catch:{ all -> 0x0195 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x0195 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0195 }
            java.lang.String r4 = "getCustomFields"
            r5 = 0
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x0195 }
            java.lang.Object r1 = r2.invoke(r1, r5)     // Catch:{ all -> 0x0195 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0195 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0195 }
            r2 = 74
            if (r1 == 0) goto L_0x003c
            r1 = 85
            goto L_0x003e
        L_0x003c:
            r1 = 74
        L_0x003e:
            if (r1 == r2) goto L_0x0194
            java.lang.Object r1 = r12.valueOf$1db9d19d
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x018b }
            int r2 = r2 >> 8
            int r2 = r2 + 35
            int r4 = android.os.Process.myPid()     // Catch:{ all -> 0x018b }
            int r4 = r4 >> 22
            int r4 = r4 + 1008
            int r6 = android.view.View.combineMeasuredStates(r3, r3)     // Catch:{ all -> 0x018b }
            char r6 = (char) r6     // Catch:{ all -> 0x018b }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r6)     // Catch:{ all -> 0x018b }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x018b }
            java.lang.String r4 = "put"
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x018b }
            java.lang.Object r1 = r2.invoke(r1, r5)     // Catch:{ all -> 0x018b }
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch:{ all -> 0x018b }
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0194
            int r1 = DisabledIndoorGeolocationException
            int r1 = r1 + 107
            int r2 = r1 % 128
            DisabledBluetoothException = r2
            int r1 = r1 % 2
            java.lang.String r2 = "getMessage"
            r4 = 1
            if (r1 != 0) goto L_0x0155
            java.lang.Object r1 = r12.valueOf$1db9d19d
            int r6 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x014c }
            int r6 = r6 >> 16
            int r6 = 35 - r6
            int r9 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x014c }
            int r9 = 1008 - r9
            r10 = 48
            int r10 = android.text.TextUtils.indexOf(r0, r10, r3, r3)     // Catch:{ all -> 0x014c }
            int r10 = r10 + r4
            char r10 = (char) r10     // Catch:{ all -> 0x014c }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r10)     // Catch:{ all -> 0x014c }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x014c }
            java.lang.reflect.Method r2 = r6.getMethod(r2, r5)     // Catch:{ all -> 0x014c }
            java.lang.Object r1 = r2.invoke(r1, r5)     // Catch:{ all -> 0x014c }
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch:{ all -> 0x014c }
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0194
            int r1 = DisabledIndoorGeolocationException
            int r1 = r1 + 81
            int r2 = r1 % 128
            DisabledBluetoothException = r2
            int r1 = r1 % 2
            r2 = 28
            r6 = 29
            if (r1 == 0) goto L_0x00bf
            r1 = 28
            goto L_0x00c1
        L_0x00bf:
            r1 = 29
        L_0x00c1:
            java.lang.String r9 = "ClientDeviceConfigListenerNotFoundException"
            if (r1 == r2) goto L_0x00fd
            java.lang.Object r1 = r12.valueOf$1db9d19d
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x00f4 }
            int r2 = r2 >> 24
            int r2 = 35 - r2
            float r7 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x00f4 }
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            int r7 = r7 + 1008
            int r0 = android.text.TextUtils.getTrimmedLength(r0)     // Catch:{ all -> 0x00f4 }
            char r0 = (char) r0     // Catch:{ all -> 0x00f4 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r2, r7, r0)     // Catch:{ all -> 0x00f4 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00f4 }
            java.lang.reflect.Method r0 = r0.getMethod(r9, r5)     // Catch:{ all -> 0x00f4 }
            java.lang.Object r0 = r0.invoke(r1, r5)     // Catch:{ all -> 0x00f4 }
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch:{ all -> 0x00f4 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0194
            goto L_0x0130
        L_0x00f4:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00fc
            throw r1
        L_0x00fc:
            throw r0
        L_0x00fd:
            java.lang.Object r0 = r12.valueOf$1db9d19d
            long r1 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)     // Catch:{ all -> 0x0143 }
            int r10 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            int r10 = r10 + 36
            long r1 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0143 }
            r7 = -1
            int r11 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            int r11 = r11 + 1007
            int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0143 }
            int r1 = r1 >> 24
            char r1 = (char) r1     // Catch:{ all -> 0x0143 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r10, r11, r1)     // Catch:{ all -> 0x0143 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0143 }
            java.lang.reflect.Method r1 = r1.getMethod(r9, r5)     // Catch:{ all -> 0x0143 }
            java.lang.Object r0 = r1.invoke(r0, r5)     // Catch:{ all -> 0x0143 }
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch:{ all -> 0x0143 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            int r1 = r3 / r3
            if (r0 != 0) goto L_0x0194
        L_0x0130:
            int r0 = DisabledBluetoothException
            int r0 = r0 + 7
            int r1 = r0 % 128
            DisabledIndoorGeolocationException = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0140
            int r6 = r6 / r3
            return r4
        L_0x013e:
            r0 = move-exception
            throw r0
        L_0x0140:
            return r4
        L_0x0141:
            r0 = move-exception
            throw r0
        L_0x0143:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x014b
            throw r1
        L_0x014b:
            throw r0
        L_0x014c:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0154
            throw r1
        L_0x0154:
            throw r0
        L_0x0155:
            java.lang.Object r0 = r12.valueOf$1db9d19d
            int r1 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0182 }
            int r1 = r1 >> 8
            int r1 = 35 - r1
            int r3 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x0182 }
            int r3 = 1008 - r3
            int r6 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0182 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x0182 }
            int r6 = r6 + r4
            char r4 = (char) r6     // Catch:{ all -> 0x0182 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r4)     // Catch:{ all -> 0x0182 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0182 }
            java.lang.reflect.Method r1 = r1.getMethod(r2, r5)     // Catch:{ all -> 0x0182 }
            java.lang.Object r0 = r1.invoke(r0, r5)     // Catch:{ all -> 0x0182 }
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch:{ all -> 0x0182 }
            android.text.TextUtils.isEmpty(r0)
            throw r5     // Catch:{ all -> 0x0180 }
        L_0x0180:
            r0 = move-exception
            throw r0
        L_0x0182:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x018a
            throw r1
        L_0x018a:
            throw r0
        L_0x018b:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0193
            throw r1
        L_0x0193:
            throw r0
        L_0x0194:
            return r3
        L_0x0195:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x019d
            throw r1
        L_0x019d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.getUserId():boolean");
    }

    private static com.geocomply.internal.values getUserPhoneNumber() {
        int i10 = DisabledIndoorGeolocationException + 15;
        DisabledBluetoothException = i10 % 128;
        int i11 = i10 % 2;
        try {
            com.geocomply.internal.values values2 = (com.geocomply.internal.values) ((Class) getCode.CancelReason(41 - TextUtils.indexOf("", '0', 0, 0), 9597 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (View.MeasureSpec.getSize(0) + 44260))).getMethod("getMessage", (Class[]) null).invoke((Object) null, (Object[]) null);
            int i12 = DisabledBluetoothException + 87;
            DisabledIndoorGeolocationException = i12 % 128;
            if ((i12 % 2 == 0 ? 'c' : '(') != 'c') {
                return values2;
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

    private synchronized long init() {
        char c10;
        int i10 = DisabledIndoorGeolocationException + 43;
        DisabledBluetoothException = i10 % 128;
        if (i10 % 2 == 0) {
            boolean z10 = false;
            if (this.getCustomFields == null) {
                this.getCustomFields = getUserPhoneNumber();
                int i11 = DisabledIndoorGeolocationException + 39;
                DisabledBluetoothException = i11 % 128;
                if (i11 % 2 != 0) {
                }
            }
            com.geocomply.internal.values values2 = this.getCustomFields;
            if (values2 != null) {
                c10 = '%';
            } else {
                c10 = 'J';
            }
            if (c10 == 'J') {
                return 0;
            }
            long ClientDeviceConfigListenerNotFoundException2 = ((long) (values2.ClientDeviceConfigListenerNotFoundException() * 60)) * 1000;
            int i12 = DisabledBluetoothException + 109;
            DisabledIndoorGeolocationException = i12 % 128;
            if (i12 % 2 != 0) {
                z10 = true;
            }
            if (z10) {
                return ClientDeviceConfigListenerNotFoundException2;
            }
            throw null;
        }
        throw null;
    }

    private synchronized void isNeedRetry() {
        boolean z10;
        Class<String> cls = String.class;
        synchronized (this) {
            boolean z11 = true;
            try {
                ((Class) getCode.CancelReason(Color.rgb(0, 0, 0) + 16777271, 10568 - MotionEvent.axisFromString(""), (char) (55035 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"Start PVS without license"});
                com.geocomply.internal.values values2 = this.getCustomFields;
                if (values2 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    ((Class) getCode.CancelReason(View.MeasureSpec.getSize(0) + 55, View.resolveSizeAndState(0, 0, 0) + 10569, (char) (View.MeasureSpec.getSize(0) + 55035))).getMethod("values", new Class[]{Boolean.TYPE}).invoke((Object) null, new Object[]{Boolean.valueOf(values2.CustomFields())});
                    ((Class) getCode.CancelReason((ViewConfiguration.getTapTimeout() >> 16) + 55, 10569 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (AndroidCharacter.getMirror('0') + 54987))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"Cached config exist, start a new check"});
                    CustomFields();
                    return;
                }
                ((Class) getCode.CancelReason(TextUtils.lastIndexOf("", '0') + 56, 10568 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (Color.alpha(0) + 55035))).getMethod("BuildConfig", new Class[]{cls}).invoke((Object) null, new Object[]{"PVS config is NULL"});
                DisabledBluetoothException disabledBluetoothException = DisabledBluetoothException.UNKNOWN_ERROR;
                values values3 = this.put;
                if (values3 != null) {
                    z11 = false;
                }
                if (!z11) {
                    int i10 = DisabledBluetoothException + 5;
                    DisabledIndoorGeolocationException = i10 % 128;
                    int i11 = i10 % 2;
                    values3.values(disabledBluetoothException.getCode());
                    int i12 = DisabledIndoorGeolocationException + 23;
                    DisabledBluetoothException = i12 % 128;
                    if (i12 % 2 != 0) {
                    }
                }
                values(disabledBluetoothException.getCode(), disabledBluetoothException.CancelReason(), EncryptRequestException.NO_SUB_ERROR.BuildConfig());
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
    }

    private synchronized String keySet() {
        int i10 = DisabledIndoorGeolocationException;
        int i11 = i10 + 71;
        DisabledBluetoothException = i11 % 128;
        int i12 = i11 % 2;
        String str = this.clear;
        int i13 = i10 + 41;
        DisabledBluetoothException = i13 % 128;
        if ((i13 % 2 != 0 ? (char) 26 : 21) != 26) {
            return str;
        }
        int i14 = 40 / 0;
        return str;
    }

    private synchronized String remove() {
        boolean z10;
        int i10 = DisabledBluetoothException;
        int i11 = i10 + 47;
        DisabledIndoorGeolocationException = i11 % 128;
        int i12 = i11 % 2;
        Object obj = this.valueOf$1db9d19d;
        boolean z11 = true;
        if (obj != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i13 = i10 + 53;
            DisabledIndoorGeolocationException = i13 % 128;
            int i14 = i13 % 2;
            try {
                return (String) ((Class) getCode.CancelReason(((byte) KeyEvent.getModifierMetaStateMask()) + ISO7816.INS_CHANGE_CHV, 1009 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (char) (ViewConfiguration.getLongPressTimeout() >> 16))).getMethod("CustomFields", (Class[]) null).invoke(obj, (Object[]) null);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            Object[] objArr = new Object[1];
            BuildConfig("\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000", new int[]{0, 33, 87, 33}, false, objArr);
            String intern = ((String) objArr[0]).intern();
            int i15 = DisabledBluetoothException + 115;
            DisabledIndoorGeolocationException = i15 % 128;
            if (i15 % 2 != 0) {
                z11 = false;
            }
            if (!z11) {
                return intern;
            }
            throw null;
        }
    }

    private boolean setData() {
        boolean z10;
        boolean z11 = true;
        if (this.getCustomFields == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i10 = DisabledIndoorGeolocationException + 77;
            DisabledBluetoothException = i10 % 128;
            int i11 = i10 % 2;
            this.getCustomFields = getUserPhoneNumber();
        }
        com.geocomply.internal.values values2 = this.getCustomFields;
        if (values2 == null) {
            z11 = false;
        }
        if (z11) {
            return values2.clear();
        }
        int i12 = DisabledBluetoothException + 55;
        DisabledIndoorGeolocationException = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v26, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void setReasonCode() {
        /*
            r18 = this;
            r1 = r18
            java.lang.String r2 = "valueOf"
            java.lang.Class<java.lang.Object[]> r3 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.String r5 = ""
        L_0x000a:
            r7 = 55035(0xd6fb, float:7.712E-41)
            r8 = 0
            r10 = 48
            r12 = 0
            r13 = 2
            r14 = 1
            r15 = 0
            java.lang.String r0 = "Generate nonce, attempt count {0}"
            java.lang.Object[] r11 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x010a }
            int r6 = r1.CancelReason     // Catch:{ Exception -> 0x010a }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x010a }
            r11[r15] = r6     // Catch:{ Exception -> 0x010a }
            java.lang.Object[] r6 = new java.lang.Object[r13]     // Catch:{ all -> 0x0101 }
            r6[r14] = r11     // Catch:{ all -> 0x0101 }
            r6[r15] = r0     // Catch:{ all -> 0x0101 }
            int r0 = android.text.TextUtils.indexOf(r5, r10, r15)     // Catch:{ all -> 0x0101 }
            int r0 = r0 + 56
            int r11 = android.view.KeyEvent.keyCodeFromString(r5)     // Catch:{ all -> 0x0101 }
            int r11 = r11 + 10569
            int r17 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0101 }
            int r17 = r17 >> 16
            int r10 = r17 + r7
            char r10 = (char) r10     // Catch:{ all -> 0x0101 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r11, r10)     // Catch:{ all -> 0x0101 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0101 }
            java.lang.String r10 = "BuildConfig"
            java.lang.Class[] r11 = new java.lang.Class[r13]     // Catch:{ all -> 0x0101 }
            r11[r15] = r4     // Catch:{ all -> 0x0101 }
            r11[r14] = r3     // Catch:{ all -> 0x0101 }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r11)     // Catch:{ all -> 0x0101 }
            r0.invoke(r12, r6)     // Catch:{ all -> 0x0101 }
            android.content.Context r0 = r1.getMessage     // Catch:{ Exception -> 0x010a }
            java.lang.Object[] r6 = new java.lang.Object[r14]     // Catch:{ all -> 0x00f8 }
            r6[r15] = r0     // Catch:{ all -> 0x00f8 }
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00f8 }
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            int r0 = r0 + 61
            float r10 = android.util.TypedValue.complexToFloat(r15)     // Catch:{ all -> 0x00f8 }
            r11 = 0
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            int r10 = r10 + 11027
            int r11 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x00f8 }
            int r11 = r11 >> 16
            int r11 = r11 + 30574
            char r11 = (char) r11     // Catch:{ all -> 0x00f8 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r10, r11)     // Catch:{ all -> 0x00f8 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00f8 }
            java.lang.String r10 = "setUserPhoneNumber"
            java.lang.Class[] r11 = new java.lang.Class[r14]     // Catch:{ all -> 0x00f8 }
            java.lang.Class<android.content.Context> r17 = android.content.Context.class
            r11[r15] = r17     // Catch:{ all -> 0x00f8 }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r11)     // Catch:{ all -> 0x00f8 }
            java.lang.Object r0 = r0.invoke(r12, r6)     // Catch:{ all -> 0x00f8 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x00f8 }
            r1.EncryptRequestException = r0     // Catch:{ Exception -> 0x010a }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x010a }
            r0.<init>()     // Catch:{ Exception -> 0x010a }
            java.lang.String r6 = "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000"
            r10 = 4
            int[] r10 = new int[r10]     // Catch:{ Exception -> 0x010a }
            r11 = 62
            r10[r15] = r11     // Catch:{ Exception -> 0x010a }
            r11 = 19
            r10[r14] = r11     // Catch:{ Exception -> 0x010a }
            r11 = 122(0x7a, float:1.71E-43)
            r10[r13] = r11     // Catch:{ Exception -> 0x010a }
            r11 = 10
            r16 = 3
            r10[r16] = r11     // Catch:{ Exception -> 0x010a }
            java.lang.Object[] r11 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x010a }
            BuildConfig(r6, r10, r15, r11)     // Catch:{ Exception -> 0x010a }
            r6 = r11[r15]     // Catch:{ Exception -> 0x010a }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x010a }
            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x010a }
            r0.append(r6)     // Catch:{ Exception -> 0x010a }
            java.lang.String r6 = r1.EncryptRequestException     // Catch:{ Exception -> 0x010a }
            r0.append(r6)     // Catch:{ Exception -> 0x010a }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x010a }
            java.lang.Object[] r6 = new java.lang.Object[r14]     // Catch:{ all -> 0x00ef }
            r6[r15] = r0     // Catch:{ all -> 0x00ef }
            int r0 = android.os.Process.getGidForName(r5)     // Catch:{ all -> 0x00ef }
            int r0 = 61 - r0
            r10 = 48
            int r11 = android.text.TextUtils.lastIndexOf(r5, r10, r15, r15)     // Catch:{ all -> 0x00ef }
            int r10 = 11026 - r11
            int r11 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00ef }
            int r11 = r11 >> 16
            int r11 = r11 + 30574
            char r11 = (char) r11     // Catch:{ all -> 0x00ef }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r10, r11)     // Catch:{ all -> 0x00ef }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00ef }
            java.lang.String r10 = "keySet"
            java.lang.Class[] r11 = new java.lang.Class[r14]     // Catch:{ all -> 0x00ef }
            r11[r15] = r4     // Catch:{ all -> 0x00ef }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r11)     // Catch:{ all -> 0x00ef }
            r0.invoke(r12, r6)     // Catch:{ all -> 0x00ef }
            return
        L_0x00ef:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x010a }
            if (r6 == 0) goto L_0x00f7
            throw r6     // Catch:{ Exception -> 0x010a }
        L_0x00f7:
            throw r0     // Catch:{ Exception -> 0x010a }
        L_0x00f8:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x010a }
            if (r6 == 0) goto L_0x0100
            throw r6     // Catch:{ Exception -> 0x010a }
        L_0x0100:
            throw r0     // Catch:{ Exception -> 0x010a }
        L_0x0101:
            r0 = move-exception
            java.lang.Throwable r6 = r0.getCause()     // Catch:{ Exception -> 0x010a }
            if (r6 == 0) goto L_0x0109
            throw r6     // Catch:{ Exception -> 0x010a }
        L_0x0109:
            throw r0     // Catch:{ Exception -> 0x010a }
        L_0x010a:
            r0 = move-exception
            java.lang.String r6 = "Error while creating nonce: {0}"
            java.lang.Object[] r10 = new java.lang.Object[r14]
            java.lang.String r0 = r0.getMessage()
            r10[r15] = r0
            r11 = 3
            java.lang.Object[] r0 = new java.lang.Object[r11]     // Catch:{ all -> 0x0213 }
            r0[r13] = r10     // Catch:{ all -> 0x0213 }
            r0[r14] = r6     // Catch:{ all -> 0x0213 }
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0213 }
            r0[r15] = r6     // Catch:{ all -> 0x0213 }
            int r8 = android.widget.ExpandableListView.getPackedPositionChild(r8)     // Catch:{ all -> 0x0213 }
            int r8 = r8 + 56
            int r9 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0213 }
            int r9 = r9 >> 16
            int r9 = r9 + 10569
            r10 = 55036(0xd6fc, float:7.7122E-41)
            r11 = 48
            int r17 = android.text.TextUtils.lastIndexOf(r5, r11)     // Catch:{ all -> 0x0213 }
            int r10 = r17 + r10
            char r10 = (char) r10     // Catch:{ all -> 0x0213 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x0213 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0213 }
            r9 = 3
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0213 }
            java.lang.Class r9 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0213 }
            r10[r15] = r9     // Catch:{ all -> 0x0213 }
            r10[r14] = r4     // Catch:{ all -> 0x0213 }
            r10[r13] = r3     // Catch:{ all -> 0x0213 }
            java.lang.reflect.Method r8 = r8.getMethod(r2, r10)     // Catch:{ all -> 0x0213 }
            r8.invoke(r12, r0)     // Catch:{ all -> 0x0213 }
            int r0 = r1.CancelReason
            int r8 = r18.EncryptRequestException()
            r10 = 55
            if (r0 >= r8) goto L_0x01b2
            int r0 = r1.CancelReason
            int r0 = r0 + r14
            r1.CancelReason = r0
            java.lang.String r7 = "Retry creating nonce, attempt: {0}"
            java.lang.Object[] r8 = new java.lang.Object[r14]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8[r15] = r0
            r11 = 3
            java.lang.Object[] r0 = new java.lang.Object[r11]     // Catch:{ all -> 0x01a9 }
            r0[r13] = r8     // Catch:{ all -> 0x01a9 }
            r0[r14] = r7     // Catch:{ all -> 0x01a9 }
            r0[r15] = r6     // Catch:{ all -> 0x01a9 }
            int r6 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x01a9 }
            int r6 = r6 >> 16
            int r10 = r10 - r6
            float r6 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x01a9 }
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            int r6 = 10569 - r6
            r7 = 55034(0xd6fa, float:7.7119E-41)
            r8 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r5, r8, r15)     // Catch:{ all -> 0x01a9 }
            int r7 = r7 - r8
            char r7 = (char) r7     // Catch:{ all -> 0x01a9 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r10, r6, r7)     // Catch:{ all -> 0x01a9 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x01a9 }
            java.lang.String r7 = "CancelReason"
            r8 = 3
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x01a9 }
            r8[r15] = r9     // Catch:{ all -> 0x01a9 }
            r8[r14] = r4     // Catch:{ all -> 0x01a9 }
            r8[r13] = r3     // Catch:{ all -> 0x01a9 }
            java.lang.reflect.Method r6 = r6.getMethod(r7, r8)     // Catch:{ all -> 0x01a9 }
            r6.invoke(r12, r0)     // Catch:{ all -> 0x01a9 }
            goto L_0x000a
        L_0x01a9:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01b1
            throw r2
        L_0x01b1:
            throw r0
        L_0x01b2:
            java.lang.String r0 = "Stop PVS checking"
            java.lang.Object[] r3 = new java.lang.Object[r13]     // Catch:{ all -> 0x020a }
            r3[r14] = r0     // Catch:{ all -> 0x020a }
            r3[r15] = r6     // Catch:{ all -> 0x020a }
            int r0 = android.text.TextUtils.getCapsMode(r5, r15, r15)     // Catch:{ all -> 0x020a }
            int r0 = r0 + r10
            int r6 = android.view.KeyEvent.keyCodeFromString(r5)     // Catch:{ all -> 0x020a }
            int r6 = 10569 - r6
            int r5 = android.text.TextUtils.indexOf(r5, r5)     // Catch:{ all -> 0x020a }
            int r7 = r7 - r5
            char r5 = (char) r7     // Catch:{ all -> 0x020a }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r5)     // Catch:{ all -> 0x020a }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x020a }
            java.lang.Class[] r5 = new java.lang.Class[r13]     // Catch:{ all -> 0x020a }
            r5[r15] = r9     // Catch:{ all -> 0x020a }
            r5[r14] = r4     // Catch:{ all -> 0x020a }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r5)     // Catch:{ all -> 0x020a }
            r0.invoke(r12, r3)     // Catch:{ all -> 0x020a }
            com.geocomply.internal.DisabledBluetoothException r0 = com.geocomply.internal.DisabledBluetoothException.COULD_NOT_CREATE_NONCE
            int r2 = r0.getCode()
            java.lang.String r0 = r0.CancelReason()
            com.geocomply.internal.EncryptRequestException r3 = com.geocomply.internal.EncryptRequestException.NO_SUB_ERROR
            java.lang.String r3 = r3.BuildConfig()
            r1.BuildConfig(r2, r0, r3)
            values = r15
            int r0 = DisabledBluetoothException
            int r0 = r0 + 21
            int r2 = r0 % 128
            DisabledIndoorGeolocationException = r2
            int r0 = r0 % r13
            if (r0 != 0) goto L_0x0201
            r0 = 55
            goto L_0x0203
        L_0x0201:
            r0 = 94
        L_0x0203:
            if (r0 == r10) goto L_0x0206
            return
        L_0x0206:
            throw r12     // Catch:{ all -> 0x0207 }
        L_0x0207:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x020a:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0212
            throw r2
        L_0x0212:
            throw r0
        L_0x0213:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x021b
            throw r2
        L_0x021b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.setReasonCode():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        if (r7.fromCode$1041e2fe == null) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0019, code lost:
        if (r7.fromCode$1041e2fe == null) goto L_0x0022;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.beans.PropertyChangeListener setUserId$4c298363() {
        /*
            r7 = this;
            int r0 = DisabledIndoorGeolocationException
            int r0 = r0 + 37
            int r1 = r0 % 128
            DisabledBluetoothException = r1
            int r0 = r0 % 2
            r1 = 3
            if (r0 == 0) goto L_0x0010
            r0 = 54
            goto L_0x0011
        L_0x0010:
            r0 = 3
        L_0x0011:
            r2 = 0
            if (r0 == r1) goto L_0x001e
            java.beans.PropertyChangeListener r0 = r7.fromCode$1041e2fe
            r1 = 98
            int r1 = r1 / r2
            if (r0 != 0) goto L_0x0069
            goto L_0x0022
        L_0x001c:
            r0 = move-exception
            throw r0
        L_0x001e:
            java.beans.PropertyChangeListener r0 = r7.fromCode$1041e2fe
            if (r0 != 0) goto L_0x0069
        L_0x0022:
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]     // Catch:{ all -> 0x0060 }
            r1[r2] = r7     // Catch:{ all -> 0x0060 }
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0060 }
            int r3 = r3 >> 16
            int r3 = r3 + 51
            int r4 = android.view.Gravity.getAbsoluteGravity(r2, r2)     // Catch:{ all -> 0x0060 }
            int r4 = 7693 - r4
            r5 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r6 = android.graphics.Color.rgb(r2, r2, r2)     // Catch:{ all -> 0x0060 }
            int r5 = r5 - r6
            char r5 = (char) r5     // Catch:{ all -> 0x0060 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r5)     // Catch:{ all -> 0x0060 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0060 }
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch:{ all -> 0x0060 }
            java.lang.Class<com.geocomply.internal.setStopUpdatingListener$4456$values> r4 = com.geocomply.internal.setStopUpdatingListener$4456$values.class
            r0[r2] = r4     // Catch:{ all -> 0x0060 }
            java.lang.reflect.Constructor r0 = r3.getDeclaredConstructor(r0)     // Catch:{ all -> 0x0060 }
            java.lang.Object r0 = r0.newInstance(r1)     // Catch:{ all -> 0x0060 }
            java.beans.PropertyChangeListener r0 = (java.beans.PropertyChangeListener) r0     // Catch:{ all -> 0x0060 }
            r7.fromCode$1041e2fe = r0
            int r0 = DisabledIndoorGeolocationException
            int r0 = r0 + 7
            int r1 = r0 % 128
            DisabledBluetoothException = r1
            int r0 = r0 % 2
            goto L_0x0069
        L_0x0060:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0068
            throw r1
        L_0x0068:
            throw r0
        L_0x0069:
            java.beans.PropertyChangeListener r0 = r7.fromCode$1041e2fe
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.setUserId$4c298363():java.beans.PropertyChangeListener");
    }

    private void setUserPhoneNumber() {
        Throwable cause;
        Class<String> cls = String.class;
        int i10 = DisabledBluetoothException + 63;
        DisabledIndoorGeolocationException = i10 % 128;
        int i11 = i10 % 2;
        try {
            ((Class) getCode.CancelReason((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 55, 10568 - TextUtils.indexOf("", '0'), (char) (55035 - (KeyEvent.getMaxKeyCode() >> 16)))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"License not valid"});
            this.put.put();
            Error.CancelReason(this.Error);
            try {
                ((Class) getCode.CancelReason((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 61, TextUtils.getOffsetAfter("", 0) + 11027, (char) (Drawable.resolveOpacity(0, 0) + 30574))).getMethod("keySet", new Class[]{cls}).invoke((Object) null, new Object[]{"$PVS_IS_DISABLED$$PVS is not enabled"});
                int i12 = DisabledIndoorGeolocationException + 67;
                DisabledBluetoothException = i12 % 128;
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v12, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void values$33398682(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            monitor-enter(r13)
            int r1 = DisabledIndoorGeolocationException     // Catch:{ all -> 0x00be }
            int r1 = r1 + 73
            int r2 = r1 % 128
            DisabledBluetoothException = r2     // Catch:{ all -> 0x00be }
            r2 = 2
            int r1 = r1 % r2
            java.lang.String r1 = "Start PVS with license"
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x00b5 }
            r5 = 0
            r4[r5] = r1     // Catch:{ all -> 0x00b5 }
            r6 = 0
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r6)     // Catch:{ all -> 0x00b5 }
            int r1 = r1 + 56
            int r8 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x00b5 }
            int r8 = r8 >> 16
            int r8 = r8 + 10569
            r9 = 55034(0xd6fa, float:7.7119E-41)
            long r10 = android.widget.ExpandableListView.getPackedPositionForChild(r5, r5)     // Catch:{ all -> 0x00b5 }
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            int r9 = r9 - r12
            char r9 = (char) r9     // Catch:{ all -> 0x00b5 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r8, r9)     // Catch:{ all -> 0x00b5 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x00b5 }
            java.lang.String r8 = "getCode"
            java.lang.Class[] r9 = new java.lang.Class[r3]     // Catch:{ all -> 0x00b5 }
            r9[r5] = r0     // Catch:{ all -> 0x00b5 }
            java.lang.reflect.Method r1 = r1.getMethod(r8, r9)     // Catch:{ all -> 0x00b5 }
            r8 = 0
            r1.invoke(r8, r4)     // Catch:{ all -> 0x00b5 }
            r13.valueOf$1db9d19d = r14     // Catch:{ all -> 0x00be }
            boolean r14 = r13.getUserId()     // Catch:{ all -> 0x00be }
            if (r14 == 0) goto L_0x004e
            r14 = 0
            goto L_0x004f
        L_0x004e:
            r14 = 1
        L_0x004f:
            if (r14 == r3) goto L_0x00b0
            int r14 = DisabledIndoorGeolocationException     // Catch:{ all -> 0x00be }
            int r14 = r14 + 19
            int r1 = r14 % 128
            DisabledBluetoothException = r1     // Catch:{ all -> 0x00be }
            int r14 = r14 % r2
            int r14 = 5 - r3
            r13.getCode = r14     // Catch:{ all -> 0x00be }
            java.lang.String r1 = "Cached config does not exist, going to get config, attempts_number=[{0}]"
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x00be }
            int r14 = 5 - r14
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x00be }
            r4[r5] = r14     // Catch:{ all -> 0x00be }
            java.lang.Object[] r14 = new java.lang.Object[r2]     // Catch:{ all -> 0x00a7 }
            r14[r3] = r4     // Catch:{ all -> 0x00a7 }
            r14[r5] = r1     // Catch:{ all -> 0x00a7 }
            long r9 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x00a7 }
            int r1 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            int r1 = r1 + 54
            long r9 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x00a7 }
            r11 = -1
            int r4 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r4 = r4 + 10568
            r9 = 55035(0xd6fb, float:7.712E-41)
            int r6 = android.widget.ExpandableListView.getPackedPositionType(r6)     // Catch:{ all -> 0x00a7 }
            int r9 = r9 - r6
            char r6 = (char) r9     // Catch:{ all -> 0x00a7 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r4, r6)     // Catch:{ all -> 0x00a7 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x00a7 }
            java.lang.String r4 = "BuildConfig"
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x00a7 }
            r2[r5] = r0     // Catch:{ all -> 0x00a7 }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r2[r3] = r0     // Catch:{ all -> 0x00a7 }
            java.lang.reflect.Method r0 = r1.getMethod(r4, r2)     // Catch:{ all -> 0x00a7 }
            r0.invoke(r8, r14)     // Catch:{ all -> 0x00a7 }
            r13.getInstance()     // Catch:{ all -> 0x00be }
            monitor-exit(r13)
            return
        L_0x00a7:
            r14 = move-exception
            java.lang.Throwable r0 = r14.getCause()     // Catch:{ all -> 0x00be }
            if (r0 == 0) goto L_0x00af
            throw r0     // Catch:{ all -> 0x00be }
        L_0x00af:
            throw r14     // Catch:{ all -> 0x00be }
        L_0x00b0:
            r13.setUserPhoneNumber()     // Catch:{ all -> 0x00be }
            monitor-exit(r13)
            return
        L_0x00b5:
            r14 = move-exception
            java.lang.Throwable r0 = r14.getCause()     // Catch:{ all -> 0x00be }
            if (r0 == 0) goto L_0x00bd
            throw r0     // Catch:{ all -> 0x00be }
        L_0x00bd:
            throw r14     // Catch:{ all -> 0x00be }
        L_0x00be:
            r14 = move-exception
            monitor-exit(r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.values$33398682(java.lang.Object):void");
    }

    public final synchronized void BuildConfig() {
        int i10 = DisabledIndoorGeolocationException + 77;
        DisabledBluetoothException = i10 % 128;
        int i11 = i10 % 2;
        this.Error = this.keySet.BuildConfig(keySet(), clear(), remove());
        int i12 = DisabledBluetoothException + 23;
        DisabledIndoorGeolocationException = i12 % 128;
        int i13 = i12 % 2;
    }

    public final synchronized values CancelReason() {
        int i10 = DisabledIndoorGeolocationException + 81;
        int i11 = i10 % 128;
        DisabledBluetoothException = i11;
        int i12 = i10 % 2;
        values values2 = this.put;
        int i13 = i11 + 37;
        DisabledIndoorGeolocationException = i13 % 128;
        if (i13 % 2 != 0) {
            return values2;
        }
        int i14 = 7 / 0;
        return values2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v36, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v56, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v100, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0102, code lost:
        if ((com.geocomply.client.Error.SERVER_COMMUNICATION != ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.text.TextUtils.lastIndexOf("", '0', 0) + 43, 685 - (android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) android.graphics.Color.alpha(0))).getMethod("fromCode", (java.lang.Class[]) null).invoke(r0, (java.lang.Object[]) null)) != false) goto L_0x0312;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void CancelReason$21a627f7(java.lang.Object r28) {
        /*
            r27 = this;
            r1 = r27
            r0 = r28
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            java.lang.String r3 = "BuildConfig"
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.String r5 = "fromCode"
            java.lang.String r6 = ""
            if (r0 != 0) goto L_0x0011
            return
        L_0x0011:
            java.lang.String r7 = "onGetConfigComplete, error:{0}"
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            r10 = 0
            int r11 = android.graphics.drawable.Drawable.resolveOpacity(r10, r10)     // Catch:{ all -> 0x07e3 }
            int r11 = r11 + 42
            int r12 = android.text.TextUtils.indexOf(r6, r6, r10)     // Catch:{ all -> 0x07e3 }
            int r12 = 684 - r12
            r13 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r6, r13, r10, r10)     // Catch:{ all -> 0x07e3 }
            int r14 = -1 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x07e3 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r12, r14)     // Catch:{ all -> 0x07e3 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x07e3 }
            r12 = 0
            java.lang.reflect.Method r11 = r11.getMethod(r5, r12)     // Catch:{ all -> 0x07e3 }
            java.lang.Object r11 = r11.invoke(r0, r12)     // Catch:{ all -> 0x07e3 }
            com.geocomply.client.Error r11 = (com.geocomply.client.Error) r11     // Catch:{ all -> 0x07e3 }
            int r11 = r11.getCode()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r9[r10] = r11
            r11 = 2
            java.lang.Object[] r14 = new java.lang.Object[r11]     // Catch:{ all -> 0x07da }
            r14[r8] = r9     // Catch:{ all -> 0x07da }
            r14[r10] = r7     // Catch:{ all -> 0x07da }
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r10)     // Catch:{ all -> 0x07da }
            int r7 = 55 - r7
            int r9 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x07da }
            int r9 = r9 >> 16
            int r9 = 10569 - r9
            r15 = 55036(0xd6fc, float:7.7122E-41)
            int r16 = android.graphics.ImageFormat.getBitsPerPixel(r10)     // Catch:{ all -> 0x07da }
            int r15 = r16 + r15
            char r15 = (char) r15     // Catch:{ all -> 0x07da }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r9, r15)     // Catch:{ all -> 0x07da }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x07da }
            java.lang.Class[] r9 = new java.lang.Class[r11]     // Catch:{ all -> 0x07da }
            r9[r10] = r4     // Catch:{ all -> 0x07da }
            r9[r8] = r2     // Catch:{ all -> 0x07da }
            java.lang.reflect.Method r7 = r7.getMethod(r3, r9)     // Catch:{ all -> 0x07da }
            r7.invoke(r12, r14)     // Catch:{ all -> 0x07da }
            com.geocomply.internal.isMyIpServiceRunning r7 = r1.BuildConfig$a50ba37
            java.beans.PropertyChangeListener r9 = r27.setUserId$4c298363()
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ all -> 0x07d1 }
            r14[r10] = r9     // Catch:{ all -> 0x07d1 }
            int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x07d1 }
            int r9 = r9 >> 16
            int r9 = 47 - r9
            int r15 = android.os.Process.getGidForName(r6)     // Catch:{ all -> 0x07d1 }
            int r15 = 7645 - r15
            r16 = 39658(0x9aea, float:5.5573E-41)
            int r17 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x07d1 }
            int r17 = r17 >> 24
            int r11 = r17 + r16
            char r11 = (char) r11     // Catch:{ all -> 0x07d1 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r15, r11)     // Catch:{ all -> 0x07d1 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x07d1 }
            java.lang.String r11 = "valueOf"
            java.lang.Class[] r15 = new java.lang.Class[r8]     // Catch:{ all -> 0x07d1 }
            java.lang.Class<java.beans.PropertyChangeListener> r16 = java.beans.PropertyChangeListener.class
            r15[r10] = r16     // Catch:{ all -> 0x07d1 }
            java.lang.reflect.Method r9 = r9.getMethod(r11, r15)     // Catch:{ all -> 0x07d1 }
            r9.invoke(r7, r14)     // Catch:{ all -> 0x07d1 }
            com.geocomply.client.Error r7 = com.geocomply.client.Error.NETWORK_CONNECTION
            int r9 = android.view.View.getDefaultSize(r10, r10)     // Catch:{ all -> 0x07c8 }
            int r9 = 42 - r9
            int r11 = android.graphics.Color.blue(r10)     // Catch:{ all -> 0x07c8 }
            int r11 = r11 + 684
            float r14 = android.util.TypedValue.complexToFloat(r10)     // Catch:{ all -> 0x07c8 }
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            char r14 = (char) r14     // Catch:{ all -> 0x07c8 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r14)     // Catch:{ all -> 0x07c8 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x07c8 }
            java.lang.reflect.Method r9 = r9.getMethod(r5, r12)     // Catch:{ all -> 0x07c8 }
            java.lang.Object r9 = r9.invoke(r0, r12)     // Catch:{ all -> 0x07c8 }
            r16 = 0
            if (r7 == r9) goto L_0x010f
            com.geocomply.client.Error r9 = com.geocomply.client.Error.SERVER_COMMUNICATION
            int r14 = android.text.TextUtils.lastIndexOf(r6, r13, r10)     // Catch:{ all -> 0x0106 }
            int r14 = r14 + 43
            float r19 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0106 }
            int r11 = (r19 > r15 ? 1 : (r19 == r15 ? 0 : -1))
            int r11 = 685 - r11
            int r15 = android.graphics.Color.alpha(r10)     // Catch:{ all -> 0x0106 }
            char r15 = (char) r15     // Catch:{ all -> 0x0106 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r14, r11, r15)     // Catch:{ all -> 0x0106 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0106 }
            java.lang.reflect.Method r11 = r11.getMethod(r5, r12)     // Catch:{ all -> 0x0106 }
            java.lang.Object r11 = r11.invoke(r0, r12)     // Catch:{ all -> 0x0106 }
            if (r9 != r11) goto L_0x0101
            r9 = 0
            goto L_0x0102
        L_0x0101:
            r9 = 1
        L_0x0102:
            if (r9 == 0) goto L_0x010f
            goto L_0x0312
        L_0x0106:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x010e
            throw r2
        L_0x010e:
            throw r0
        L_0x010f:
            long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r10, r10)     // Catch:{ all -> 0x07bf }
            int r9 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r9 = r9 + 43
            int r11 = android.view.KeyEvent.getDeadChar(r10, r10)     // Catch:{ all -> 0x07bf }
            int r11 = r11 + 684
            int r14 = android.text.TextUtils.indexOf(r6, r13)     // Catch:{ all -> 0x07bf }
            int r14 = r14 + r8
            char r14 = (char) r14     // Catch:{ all -> 0x07bf }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r14)     // Catch:{ all -> 0x07bf }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x07bf }
            java.lang.reflect.Method r9 = r9.getMethod(r5, r12)     // Catch:{ all -> 0x07bf }
            java.lang.Object r9 = r9.invoke(r0, r12)     // Catch:{ all -> 0x07bf }
            if (r9 != r7) goto L_0x01b5
            int r7 = DisabledBluetoothException
            int r7 = r7 + r8
            int r9 = r7 % 128
            DisabledIndoorGeolocationException = r9
            r9 = 2
            int r7 = r7 % r9
            if (r7 != 0) goto L_0x017c
            java.lang.String r7 = "No Internet or network connection error when getting config"
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0173 }
            r9[r10] = r7     // Catch:{ all -> 0x0173 }
            int r7 = android.view.View.combineMeasuredStates(r10, r10)     // Catch:{ all -> 0x0173 }
            int r7 = 55 - r7
            int r11 = android.text.TextUtils.lastIndexOf(r6, r13)     // Catch:{ all -> 0x0173 }
            int r11 = 10568 - r11
            r14 = 55036(0xd6fc, float:7.7122E-41)
            long r21 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0173 }
            int r15 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            int r14 = r14 - r15
            char r14 = (char) r14     // Catch:{ all -> 0x0173 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r11, r14)     // Catch:{ all -> 0x0173 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0173 }
            java.lang.Class[] r11 = new java.lang.Class[r8]     // Catch:{ all -> 0x0173 }
            r11[r10] = r4     // Catch:{ all -> 0x0173 }
            java.lang.reflect.Method r7 = r7.getMethod(r3, r11)     // Catch:{ all -> 0x0173 }
            r7.invoke(r12, r9)     // Catch:{ all -> 0x0173 }
            r7 = 52
            int r7 = r7 / r10
            goto L_0x01b5
        L_0x0170:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0173:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x017b
            throw r2
        L_0x017b:
            throw r0
        L_0x017c:
            java.lang.String r7 = "No Internet or network connection error when getting config"
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x01ac }
            r9[r10] = r7     // Catch:{ all -> 0x01ac }
            int r7 = android.graphics.Color.red(r10)     // Catch:{ all -> 0x01ac }
            int r7 = r7 + 55
            int r11 = android.os.Process.myPid()     // Catch:{ all -> 0x01ac }
            int r11 = r11 >> 22
            int r11 = r11 + 10569
            int r14 = android.graphics.Color.blue(r10)     // Catch:{ all -> 0x01ac }
            r15 = 55035(0xd6fb, float:7.712E-41)
            int r14 = r15 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x01ac }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r11, r14)     // Catch:{ all -> 0x01ac }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x01ac }
            java.lang.Class[] r11 = new java.lang.Class[r8]     // Catch:{ all -> 0x01ac }
            r11[r10] = r4     // Catch:{ all -> 0x01ac }
            java.lang.reflect.Method r7 = r7.getMethod(r3, r11)     // Catch:{ all -> 0x01ac }
            r7.invoke(r12, r9)     // Catch:{ all -> 0x01ac }
            goto L_0x01b5
        L_0x01ac:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01b4
            throw r2
        L_0x01b4:
            throw r0
        L_0x01b5:
            int r7 = android.os.Process.getGidForName(r6)     // Catch:{ all -> 0x07b6 }
            int r7 = r7 + 43
            int r9 = android.view.Gravity.getAbsoluteGravity(r10, r10)     // Catch:{ all -> 0x07b6 }
            int r9 = 684 - r9
            long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r10, r10)     // Catch:{ all -> 0x07b6 }
            int r11 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r11 = r11 + r8
            char r11 = (char) r11     // Catch:{ all -> 0x07b6 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r9, r11)     // Catch:{ all -> 0x07b6 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x07b6 }
            java.lang.reflect.Method r7 = r7.getMethod(r5, r12)     // Catch:{ all -> 0x07b6 }
            java.lang.Object r7 = r7.invoke(r0, r12)     // Catch:{ all -> 0x07b6 }
            com.geocomply.client.Error r9 = com.geocomply.client.Error.SERVER_COMMUNICATION
            if (r7 != r9) goto L_0x01dd
            r7 = 1
            goto L_0x01de
        L_0x01dd:
            r7 = 0
        L_0x01de:
            if (r7 == 0) goto L_0x0218
            java.lang.String r7 = "An error has occurred when submitting config request to server"
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x020f }
            r9[r10] = r7     // Catch:{ all -> 0x020f }
            char r7 = android.text.AndroidCharacter.getMirror(r13)     // Catch:{ all -> 0x020f }
            int r7 = r7 + 7
            int r11 = android.os.Process.myPid()     // Catch:{ all -> 0x020f }
            int r11 = r11 >> 22
            int r11 = 10569 - r11
            int r14 = android.view.Gravity.getAbsoluteGravity(r10, r10)     // Catch:{ all -> 0x020f }
            r15 = 55035(0xd6fb, float:7.712E-41)
            int r14 = r14 + r15
            char r14 = (char) r14     // Catch:{ all -> 0x020f }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r11, r14)     // Catch:{ all -> 0x020f }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x020f }
            java.lang.Class[] r11 = new java.lang.Class[r8]     // Catch:{ all -> 0x020f }
            r11[r10] = r4     // Catch:{ all -> 0x020f }
            java.lang.reflect.Method r7 = r7.getMethod(r3, r11)     // Catch:{ all -> 0x020f }
            r7.invoke(r12, r9)     // Catch:{ all -> 0x020f }
            goto L_0x0218
        L_0x020f:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0217
            throw r2
        L_0x0217:
            throw r0
        L_0x0218:
            int r7 = r1.getCode
            if (r7 <= 0) goto L_0x02c7
            int r0 = DisabledBluetoothException
            int r0 = r0 + 51
            int r5 = r0 % 128
            DisabledIndoorGeolocationException = r5
            r5 = 2
            int r0 = r0 % r5
            if (r0 != 0) goto L_0x0274
            int r7 = r7 - r8
            r1.getCode = r7
            java.lang.String r0 = "Retransmitting request to the Config Service, attempts_number=[{0}]"
            java.lang.Object[] r5 = new java.lang.Object[r8]
            int r7 = 3 - r7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5[r10] = r7
            r7 = 2
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ all -> 0x026b }
            r9[r8] = r5     // Catch:{ all -> 0x026b }
            r9[r10] = r0     // Catch:{ all -> 0x026b }
            long r13 = android.widget.ExpandableListView.getPackedPositionForChild(r10, r10)     // Catch:{ all -> 0x026b }
            int r0 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            int r0 = 54 - r0
            int r5 = android.view.View.combineMeasuredStates(r10, r10)     // Catch:{ all -> 0x026b }
            int r5 = r5 + 10569
            int r6 = android.text.TextUtils.getOffsetBefore(r6, r10)     // Catch:{ all -> 0x026b }
            r7 = 55035(0xd6fb, float:7.712E-41)
            int r11 = r7 - r6
            char r6 = (char) r11     // Catch:{ all -> 0x026b }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r5, r6)     // Catch:{ all -> 0x026b }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x026b }
            r5 = 2
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x026b }
            r5[r10] = r4     // Catch:{ all -> 0x026b }
            r5[r8] = r2     // Catch:{ all -> 0x026b }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r5)     // Catch:{ all -> 0x026b }
            r0.invoke(r12, r9)     // Catch:{ all -> 0x026b }
            goto L_0x02ba
        L_0x026b:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0273
            throw r2
        L_0x0273:
            throw r0
        L_0x0274:
            int r7 = r7 - r8
            r1.getCode = r7
            java.lang.String r0 = "Retransmitting request to the Config Service, attempts_number=[{0}]"
            java.lang.Object[] r5 = new java.lang.Object[r8]
            int r6 = 5 - r7
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5[r10] = r6
            r6 = 2
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x02be }
            r7[r8] = r5     // Catch:{ all -> 0x02be }
            r7[r10] = r0     // Catch:{ all -> 0x02be }
            int r0 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x02be }
            int r0 = r0 >> 16
            int r0 = r0 + 55
            long r5 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x02be }
            int r9 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            int r9 = r9 + 10568
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x02be }
            int r5 = r5 >> 16
            r6 = 55035(0xd6fb, float:7.712E-41)
            int r11 = r6 - r5
            char r5 = (char) r11     // Catch:{ all -> 0x02be }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r9, r5)     // Catch:{ all -> 0x02be }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02be }
            r5 = 2
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x02be }
            r5[r10] = r4     // Catch:{ all -> 0x02be }
            r5[r8] = r2     // Catch:{ all -> 0x02be }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r5)     // Catch:{ all -> 0x02be }
            r0.invoke(r12, r7)     // Catch:{ all -> 0x02be }
        L_0x02ba:
            r27.getInstance()
            return
        L_0x02be:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x02c6
            throw r2
        L_0x02c6:
            throw r0
        L_0x02c7:
            java.lang.String r9 = "Getting configuration attempts is exceeded the maximum times, attempts_number=[{0}]"
            java.lang.Object[] r11 = new java.lang.Object[r8]
            int r7 = 5 - r7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r11[r10] = r7
            r7 = 2
            java.lang.Object[] r14 = new java.lang.Object[r7]     // Catch:{ all -> 0x07ad }
            r14[r8] = r11     // Catch:{ all -> 0x07ad }
            r14[r10] = r9     // Catch:{ all -> 0x07ad }
            int r7 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x07ad }
            int r7 = r7 >> 16
            int r7 = 55 - r7
            float r9 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x07ad }
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r9 = r9 + 10568
            r11 = 55036(0xd6fc, float:7.7122E-41)
            int r15 = android.view.MotionEvent.axisFromString(r6)     // Catch:{ all -> 0x07ad }
            int r15 = r15 + r11
            char r11 = (char) r15     // Catch:{ all -> 0x07ad }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r9, r11)     // Catch:{ all -> 0x07ad }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x07ad }
            r9 = 2
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x07ad }
            r11[r10] = r4     // Catch:{ all -> 0x07ad }
            r11[r8] = r2     // Catch:{ all -> 0x07ad }
            java.lang.reflect.Method r2 = r7.getMethod(r3, r11)     // Catch:{ all -> 0x07ad }
            r2.invoke(r12, r14)     // Catch:{ all -> 0x07ad }
            int r2 = DisabledIndoorGeolocationException
            int r2 = r2 + 29
            int r3 = r2 % 128
            DisabledBluetoothException = r3
            r3 = 2
            int r2 = r2 % r3
        L_0x0312:
            int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x07a4 }
            int r2 = r2 >> 16
            int r2 = 42 - r2
            int r3 = android.text.TextUtils.lastIndexOf(r6, r13, r10, r10)     // Catch:{ all -> 0x07a4 }
            int r3 = 683 - r3
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x07a4 }
            r21 = -1
            int r7 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            int r7 = r7 + -1
            char r7 = (char) r7     // Catch:{ all -> 0x07a4 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r7)     // Catch:{ all -> 0x07a4 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x07a4 }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r12)     // Catch:{ all -> 0x07a4 }
            java.lang.Object r2 = r2.invoke(r0, r12)     // Catch:{ all -> 0x07a4 }
            com.geocomply.client.Error r3 = com.geocomply.client.Error.NONE
            if (r2 == r3) goto L_0x050c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not get a configuration data, err_code=["
            r2.<init>(r3)
            char r3 = android.text.AndroidCharacter.getMirror(r13)     // Catch:{ all -> 0x0503 }
            int r3 = 90 - r3
            int r7 = android.widget.ExpandableListView.getPackedPositionType(r16)     // Catch:{ all -> 0x0503 }
            int r7 = 684 - r7
            int r9 = android.view.KeyEvent.normalizeMetaState(r10)     // Catch:{ all -> 0x0503 }
            char r9 = (char) r9     // Catch:{ all -> 0x0503 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r9)     // Catch:{ all -> 0x0503 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0503 }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r12)     // Catch:{ all -> 0x0503 }
            java.lang.Object r3 = r3.invoke(r0, r12)     // Catch:{ all -> 0x0503 }
            com.geocomply.client.Error r3 = (com.geocomply.client.Error) r3     // Catch:{ all -> 0x0503 }
            int r3 = r3.getCode()
            r2.append(r3)
            java.lang.String r3 = "], err_msg=["
            r2.append(r3)
            long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r10, r10)     // Catch:{ all -> 0x04fa }
            int r3 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r3 = 41 - r3
            int r7 = android.view.View.MeasureSpec.getSize(r10)     // Catch:{ all -> 0x04fa }
            int r7 = 684 - r7
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x04fa }
            r21 = -1
            int r9 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            int r9 = 1 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x04fa }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r7, r9)     // Catch:{ all -> 0x04fa }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x04fa }
            java.lang.String r7 = "put"
            java.lang.reflect.Method r3 = r3.getMethod(r7, r12)     // Catch:{ all -> 0x04fa }
            java.lang.Object r3 = r3.invoke(r0, r12)     // Catch:{ all -> 0x04fa }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x04fa }
            r2.append(r3)
            java.lang.String r3 = "]"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r3 = new java.lang.Object[r8]     // Catch:{ all -> 0x04f1 }
            r3[r10] = r2     // Catch:{ all -> 0x04f1 }
            r2 = 0
            float r7 = android.graphics.PointF.length(r2, r2)     // Catch:{ all -> 0x04f1 }
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            int r2 = 55 - r7
            int r7 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x04f1 }
            int r7 = r7 >> 16
            int r7 = r7 + 10569
            int r9 = android.text.TextUtils.getOffsetAfter(r6, r10)     // Catch:{ all -> 0x04f1 }
            r11 = 55035(0xd6fb, float:7.712E-41)
            int r9 = r9 + r11
            char r9 = (char) r9     // Catch:{ all -> 0x04f1 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r7, r9)     // Catch:{ all -> 0x04f1 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x04f1 }
            java.lang.String r7 = "getCode"
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x04f1 }
            r9[r10] = r4     // Catch:{ all -> 0x04f1 }
            java.lang.reflect.Method r2 = r2.getMethod(r7, r9)     // Catch:{ all -> 0x04f1 }
            r2.invoke(r12, r3)     // Catch:{ all -> 0x04f1 }
            com.geocomply.client.setUserPhoneNumber$values r2 = r1.put
            if (r2 == 0) goto L_0x045c
            int r3 = DisabledBluetoothException
            int r3 = r3 + 13
            int r4 = r3 % 128
            DisabledIndoorGeolocationException = r4
            r4 = 2
            int r3 = r3 % r4
            if (r3 != 0) goto L_0x03eb
            r3 = 0
            goto L_0x03ec
        L_0x03eb:
            r3 = 1
        L_0x03ec:
            if (r3 == 0) goto L_0x0426
            long r3 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x041d }
            int r7 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r7 = r7 + 41
            int r3 = android.view.View.combineMeasuredStates(r10, r10)     // Catch:{ all -> 0x041d }
            int r3 = 684 - r3
            long r14 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x041d }
            int r4 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r4 = 1 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x041d }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r7, r3, r4)     // Catch:{ all -> 0x041d }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x041d }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r12)     // Catch:{ all -> 0x041d }
            java.lang.Object r3 = r3.invoke(r0, r12)     // Catch:{ all -> 0x041d }
            com.geocomply.client.Error r3 = (com.geocomply.client.Error) r3     // Catch:{ all -> 0x041d }
            int r3 = r3.getCode()
            r2.values(r3)
            goto L_0x045c
        L_0x041d:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0425
            throw r2
        L_0x0425:
            throw r0
        L_0x0426:
            int r3 = android.os.Process.getGidForName(r6)     // Catch:{ all -> 0x0453 }
            int r3 = 41 - r3
            int r4 = android.view.Gravity.getAbsoluteGravity(r10, r10)     // Catch:{ all -> 0x0453 }
            int r4 = 684 - r4
            int r6 = android.os.Process.getGidForName(r6)     // Catch:{ all -> 0x0453 }
            int r6 = r6 + r8
            char r6 = (char) r6     // Catch:{ all -> 0x0453 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r6)     // Catch:{ all -> 0x0453 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0453 }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r12)     // Catch:{ all -> 0x0453 }
            java.lang.Object r0 = r3.invoke(r0, r12)     // Catch:{ all -> 0x0453 }
            com.geocomply.client.Error r0 = (com.geocomply.client.Error) r0     // Catch:{ all -> 0x0453 }
            int r0 = r0.getCode()
            r2.values(r0)
            throw r12     // Catch:{ all -> 0x0450 }
        L_0x0450:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0453:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x045b
            throw r2
        L_0x045b:
            throw r0
        L_0x045c:
            int r2 = android.view.Gravity.getAbsoluteGravity(r10, r10)     // Catch:{ all -> 0x04e8 }
            int r2 = r2 + 42
            int r3 = android.widget.ExpandableListView.getPackedPositionType(r16)     // Catch:{ all -> 0x04e8 }
            int r3 = 9598 - r3
            r4 = 44260(0xace4, float:6.2021E-41)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r10)     // Catch:{ all -> 0x04e8 }
            int r7 = r7 + r4
            char r4 = (char) r7     // Catch:{ all -> 0x04e8 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ all -> 0x04e8 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x04e8 }
            java.lang.String r3 = "DisabledBluetoothException"
            java.lang.reflect.Method r2 = r2.getMethod(r3, r12)     // Catch:{ all -> 0x04e8 }
            r2.invoke(r12, r12)     // Catch:{ all -> 0x04e8 }
            float r2 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x04df }
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            int r2 = 42 - r2
            int r3 = android.graphics.ImageFormat.getBitsPerPixel(r10)     // Catch:{ all -> 0x04df }
            int r3 = r3 + 685
            int r4 = android.view.KeyEvent.keyCodeFromString(r6)     // Catch:{ all -> 0x04df }
            char r4 = (char) r4     // Catch:{ all -> 0x04df }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ all -> 0x04df }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x04df }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r12)     // Catch:{ all -> 0x04df }
            java.lang.Object r2 = r2.invoke(r0, r12)     // Catch:{ all -> 0x04df }
            com.geocomply.client.Error r2 = (com.geocomply.client.Error) r2     // Catch:{ all -> 0x04df }
            int r2 = r2.getCode()
            char r3 = android.text.AndroidCharacter.getMirror(r13)     // Catch:{ all -> 0x04d6 }
            int r3 = 90 - r3
            int r4 = android.text.TextUtils.getOffsetBefore(r6, r10)     // Catch:{ all -> 0x04d6 }
            int r4 = 684 - r4
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r10)     // Catch:{ all -> 0x04d6 }
            int r5 = r5 + r8
            char r5 = (char) r5     // Catch:{ all -> 0x04d6 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r5)     // Catch:{ all -> 0x04d6 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x04d6 }
            java.lang.String r4 = "put"
            java.lang.reflect.Method r3 = r3.getMethod(r4, r12)     // Catch:{ all -> 0x04d6 }
            java.lang.Object r0 = r3.invoke(r0, r12)     // Catch:{ all -> 0x04d6 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x04d6 }
            com.geocomply.internal.EncryptRequestException r3 = com.geocomply.internal.EncryptRequestException.NO_SUB_ERROR
            java.lang.String r3 = r3.BuildConfig()
            r1.values(r2, r0, r3)
            return
        L_0x04d6:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x04de
            throw r2
        L_0x04de:
            throw r0
        L_0x04df:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x04e7
            throw r2
        L_0x04e7:
            throw r0
        L_0x04e8:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x04f0
            throw r2
        L_0x04f0:
            throw r0
        L_0x04f1:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x04f9
            throw r2
        L_0x04f9:
            throw r0
        L_0x04fa:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0502
            throw r2
        L_0x0502:
            throw r0
        L_0x0503:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x050b
            throw r2
        L_0x050b:
            throw r0
        L_0x050c:
            com.geocomply.internal.values r2 = new com.geocomply.internal.values
            int r3 = android.text.TextUtils.indexOf(r6, r13, r10)     // Catch:{ all -> 0x079b }
            int r3 = r3 + 43
            int r4 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x079b }
            int r4 = r4 >> 16
            int r4 = 684 - r4
            int r5 = android.text.TextUtils.getTrimmedLength(r6)     // Catch:{ all -> 0x079b }
            char r5 = (char) r5     // Catch:{ all -> 0x079b }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r5)     // Catch:{ all -> 0x079b }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x079b }
            java.lang.String r4 = "getFloatArray"
            java.lang.reflect.Method r3 = r3.getMethod(r4, r12)     // Catch:{ all -> 0x079b }
            java.lang.Object r3 = r3.invoke(r0, r12)     // Catch:{ all -> 0x079b }
            r15 = r3
            java.lang.String r15 = (java.lang.String) r15     // Catch:{ all -> 0x079b }
            int r3 = android.text.TextUtils.lastIndexOf(r6, r13)     // Catch:{ all -> 0x0792 }
            int r3 = r3 + 43
            int r4 = android.graphics.drawable.Drawable.resolveOpacity(r10, r10)     // Catch:{ all -> 0x0792 }
            int r4 = 684 - r4
            int r5 = android.graphics.Color.alpha(r10)     // Catch:{ all -> 0x0792 }
            char r5 = (char) r5     // Catch:{ all -> 0x0792 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r5)     // Catch:{ all -> 0x0792 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0792 }
            java.lang.String r4 = "getStringArray"
            java.lang.reflect.Method r3 = r3.getMethod(r4, r12)     // Catch:{ all -> 0x0792 }
            java.lang.Object r3 = r3.invoke(r0, r12)     // Catch:{ all -> 0x0792 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x0792 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x0792 }
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0789 }
            int r4 = r4 >> 16
            int r4 = r4 + 42
            int r5 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0789 }
            int r5 = r5 >> 16
            int r5 = r5 + 684
            int r7 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0789 }
            int r7 = r7 >> 16
            char r7 = (char) r7     // Catch:{ all -> 0x0789 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x0789 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0789 }
            java.lang.String r5 = "getString"
            java.lang.reflect.Method r4 = r4.getMethod(r5, r12)     // Catch:{ all -> 0x0789 }
            java.lang.Object r4 = r4.invoke(r0, r12)     // Catch:{ all -> 0x0789 }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0789 }
            long r4 = r4.longValue()     // Catch:{ all -> 0x0789 }
            long r20 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0780 }
            int r7 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            int r7 = 43 - r7
            int r9 = android.os.Process.myPid()     // Catch:{ all -> 0x0780 }
            int r9 = r9 >> 22
            int r9 = 684 - r9
            int r11 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0780 }
            int r11 = r11 >> 16
            char r11 = (char) r11     // Catch:{ all -> 0x0780 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r9, r11)     // Catch:{ all -> 0x0780 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0780 }
            java.lang.String r9 = "getObject"
            java.lang.reflect.Method r7 = r7.getMethod(r9, r12)     // Catch:{ all -> 0x0780 }
            java.lang.Object r7 = r7.invoke(r0, r12)     // Catch:{ all -> 0x0780 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0780 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0780 }
            int r9 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0777 }
            int r9 = r9 >> 16
            int r9 = r9 + 42
            int r11 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0777 }
            int r11 = r11 >> 8
            int r11 = 684 - r11
            int r14 = android.graphics.drawable.Drawable.resolveOpacity(r10, r10)     // Catch:{ all -> 0x0777 }
            char r14 = (char) r14     // Catch:{ all -> 0x0777 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r14)     // Catch:{ all -> 0x0777 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0777 }
            java.lang.String r11 = "getKeyValueMap"
            java.lang.reflect.Method r9 = r9.getMethod(r11, r12)     // Catch:{ all -> 0x0777 }
            java.lang.Object r9 = r9.invoke(r0, r12)     // Catch:{ all -> 0x0777 }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ all -> 0x0777 }
            int r20 = r9.intValue()     // Catch:{ all -> 0x0777 }
            int r9 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x076e }
            int r9 = r9 >> 16
            int r9 = 42 - r9
            int r11 = android.text.TextUtils.lastIndexOf(r6, r13, r10)     // Catch:{ all -> 0x076e }
            int r11 = 683 - r11
            int r14 = android.widget.ExpandableListView.getPackedPositionChild(r16)     // Catch:{ all -> 0x076e }
            int r14 = -1 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x076e }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r14)     // Catch:{ all -> 0x076e }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x076e }
            java.lang.String r11 = "Data$Builder"
            java.lang.reflect.Method r9 = r9.getMethod(r11, r12)     // Catch:{ all -> 0x076e }
            java.lang.Object r9 = r9.invoke(r0, r12)     // Catch:{ all -> 0x076e }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ all -> 0x076e }
            int r21 = r9.intValue()     // Catch:{ all -> 0x076e }
            int r9 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0765 }
            int r9 = r9 >> 16
            int r9 = r9 + 42
            long r22 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0765 }
            int r11 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            int r11 = r11 + 683
            int r14 = android.graphics.drawable.Drawable.resolveOpacity(r10, r10)     // Catch:{ all -> 0x0765 }
            char r14 = (char) r14     // Catch:{ all -> 0x0765 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r14)     // Catch:{ all -> 0x0765 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0765 }
            java.lang.String r11 = "putIntArray"
            java.lang.reflect.Method r9 = r9.getMethod(r11, r12)     // Catch:{ all -> 0x0765 }
            java.lang.Object r9 = r9.invoke(r0, r12)     // Catch:{ all -> 0x0765 }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ all -> 0x0765 }
            int r22 = r9.intValue()     // Catch:{ all -> 0x0765 }
            int r9 = android.os.Process.getGidForName(r6)     // Catch:{ all -> 0x075c }
            int r9 = 41 - r9
            long r16 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x075c }
            r23 = -1
            int r11 = (r16 > r23 ? 1 : (r16 == r23 ? 0 : -1))
            int r11 = r11 + 683
            int r14 = android.graphics.Color.argb(r10, r10, r10, r10)     // Catch:{ all -> 0x075c }
            char r14 = (char) r14     // Catch:{ all -> 0x075c }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r14)     // Catch:{ all -> 0x075c }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x075c }
            java.lang.String r11 = "putBooleanArray"
            java.lang.reflect.Method r9 = r9.getMethod(r11, r12)     // Catch:{ all -> 0x075c }
            java.lang.Object r9 = r9.invoke(r0, r12)     // Catch:{ all -> 0x075c }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ all -> 0x075c }
            int r23 = r9.intValue()     // Catch:{ all -> 0x075c }
            int r9 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0753 }
            int r9 = r9 >> 24
            int r9 = r9 + 42
            int r11 = android.text.TextUtils.indexOf(r6, r6, r10, r10)     // Catch:{ all -> 0x0753 }
            int r11 = 684 - r11
            r14 = 0
            float r16 = android.graphics.PointF.length(r14, r14)     // Catch:{ all -> 0x0753 }
            int r14 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            char r14 = (char) r14     // Catch:{ all -> 0x0753 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r14)     // Catch:{ all -> 0x0753 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0753 }
            java.lang.String r11 = "putBoolean"
            java.lang.reflect.Method r9 = r9.getMethod(r11, r12)     // Catch:{ all -> 0x0753 }
            java.lang.Object r9 = r9.invoke(r0, r12)     // Catch:{ all -> 0x0753 }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ all -> 0x0753 }
            int r24 = r9.intValue()     // Catch:{ all -> 0x0753 }
            int r9 = android.os.Process.getThreadPriority(r10)     // Catch:{ all -> 0x074a }
            int r9 = r9 + 20
            int r9 = r9 >> 6
            int r9 = 42 - r9
            int r11 = android.view.View.getDefaultSize(r10, r10)     // Catch:{ all -> 0x074a }
            int r11 = r11 + 684
            int r14 = android.text.TextUtils.indexOf(r6, r13, r10, r10)     // Catch:{ all -> 0x074a }
            int r14 = -1 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x074a }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r14)     // Catch:{ all -> 0x074a }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x074a }
            java.lang.String r11 = "getBoolean"
            java.lang.reflect.Method r9 = r9.getMethod(r11, r12)     // Catch:{ all -> 0x074a }
            java.lang.Object r9 = r9.invoke(r0, r12)     // Catch:{ all -> 0x074a }
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ all -> 0x074a }
            boolean r25 = r9.booleanValue()     // Catch:{ all -> 0x074a }
            int r9 = android.view.View.getDefaultSize(r10, r10)     // Catch:{ all -> 0x0741 }
            int r9 = 42 - r9
            int r11 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0741 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0741 }
            int r11 = 683 - r11
            int r14 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0741 }
            int r14 = r14 >> 24
            char r14 = (char) r14     // Catch:{ all -> 0x0741 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r14)     // Catch:{ all -> 0x0741 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0741 }
            java.lang.String r11 = "onTaskRemoved"
            java.lang.reflect.Method r9 = r9.getMethod(r11, r12)     // Catch:{ all -> 0x0741 }
            java.lang.Object r0 = r9.invoke(r0, r12)     // Catch:{ all -> 0x0741 }
            r26 = r0
            java.lang.String r26 = (java.lang.String) r26     // Catch:{ all -> 0x0741 }
            r14 = r2
            r16 = r3
            r17 = r4
            r19 = r7
            r14.<init>(r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26)
            r1.getCustomFields = r2
            boolean r0 = r2.CustomFields()
            java.lang.Object[] r2 = new java.lang.Object[r8]     // Catch:{ all -> 0x0738 }
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ all -> 0x0738 }
            r2[r10] = r0     // Catch:{ all -> 0x0738 }
            int r0 = android.text.TextUtils.indexOf(r6, r13)     // Catch:{ all -> 0x0738 }
            int r0 = r0 + 56
            int r3 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0738 }
            int r3 = r3 >> 16
            int r3 = 10569 - r3
            r4 = 55034(0xd6fa, float:7.7119E-41)
            long r5 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0738 }
            r13 = -1
            int r7 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            int r7 = r7 + r4
            char r4 = (char) r7     // Catch:{ all -> 0x0738 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r3, r4)     // Catch:{ all -> 0x0738 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0738 }
            java.lang.String r3 = "values"
            java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch:{ all -> 0x0738 }
            java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0738 }
            r4[r10] = r5     // Catch:{ all -> 0x0738 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x0738 }
            r0.invoke(r12, r2)     // Catch:{ all -> 0x0738 }
            java.lang.Thread r0 = new java.lang.Thread
            com.geocomply.client.setUserPhoneNumber$3 r2 = new com.geocomply.client.setUserPhoneNumber$3
            r2.<init>()
            r0.<init>(r2)
            r0.start()
            return
        L_0x0738:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0740
            throw r2
        L_0x0740:
            throw r0
        L_0x0741:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0749
            throw r2
        L_0x0749:
            throw r0
        L_0x074a:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0752
            throw r2
        L_0x0752:
            throw r0
        L_0x0753:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x075b
            throw r2
        L_0x075b:
            throw r0
        L_0x075c:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0764
            throw r2
        L_0x0764:
            throw r0
        L_0x0765:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x076d
            throw r2
        L_0x076d:
            throw r0
        L_0x076e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0776
            throw r2
        L_0x0776:
            throw r0
        L_0x0777:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x077f
            throw r2
        L_0x077f:
            throw r0
        L_0x0780:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0788
            throw r2
        L_0x0788:
            throw r0
        L_0x0789:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0791
            throw r2
        L_0x0791:
            throw r0
        L_0x0792:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x079a
            throw r2
        L_0x079a:
            throw r0
        L_0x079b:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x07a3
            throw r2
        L_0x07a3:
            throw r0
        L_0x07a4:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x07ac
            throw r2
        L_0x07ac:
            throw r0
        L_0x07ad:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x07b5
            throw r2
        L_0x07b5:
            throw r0
        L_0x07b6:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x07be
            throw r2
        L_0x07be:
            throw r0
        L_0x07bf:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x07c7
            throw r2
        L_0x07c7:
            throw r0
        L_0x07c8:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x07d0
            throw r2
        L_0x07d0:
            throw r0
        L_0x07d1:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x07d9
            throw r2
        L_0x07d9:
            throw r0
        L_0x07da:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x07e2
            throw r2
        L_0x07e2:
            throw r0
        L_0x07e3:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x07eb
            throw r2
        L_0x07eb:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.CancelReason$21a627f7(java.lang.Object):void");
    }

    public final synchronized void CancelReason$33398682(Object obj) {
        int i10 = DisabledBluetoothException + 95;
        int i11 = i10 % 128;
        DisabledIndoorGeolocationException = i11;
        int i12 = i10 % 2;
        this.valueOf$1db9d19d = obj;
        int i13 = i11 + 75;
        DisabledBluetoothException = i13 % 128;
        if ((i13 % 2 != 0 ? 'C' : 'E') == 'C') {
            throw null;
        }
    }

    public final synchronized boolean ClientDeviceConfigListenerNotFoundException() {
        char c10;
        boolean z10;
        char c11;
        Class<String> cls = String.class;
        synchronized (this) {
            try {
                ((Class) getCode.CancelReason(54 - ((byte) KeyEvent.getModifierMetaStateMask()), 10569 - KeyEvent.keyCodeFromString(""), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 55036))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"Load PVS cached config"});
                this.getCustomFields = getUserPhoneNumber();
                StringBuilder sb2 = new StringBuilder("Load PVS cached config result: ");
                if (this.getCustomFields != null) {
                    c10 = 'F';
                } else {
                    c10 = '/';
                }
                if (c10 != '/') {
                    int i10 = DisabledBluetoothException + 51;
                    DisabledIndoorGeolocationException = i10 % 128;
                    int i11 = i10 % 2;
                    z10 = true;
                } else {
                    z10 = false;
                }
                sb2.append(z10);
                ((Class) getCode.CancelReason(Gravity.getAbsoluteGravity(0, 0) + 55, TextUtils.indexOf("", '0') + 10570, (char) (55034 - TextUtils.lastIndexOf("", '0', 0, 0)))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
                if (this.getCustomFields != null) {
                    c11 = 5;
                } else {
                    c11 = 27;
                }
                if (c11 == 5) {
                    return true;
                }
                int i12 = DisabledIndoorGeolocationException + 105;
                DisabledBluetoothException = i12 % 128;
                int i13 = i12 % 2;
                return false;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0085, code lost:
        if (BuildConfig(r2) != false) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00fd, code lost:
        if (r4 != false) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(55 - (android.view.ViewConfiguration.getMinimumFlingVelocity() >> 16), 10570 - (android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1)), (char) ((android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 55034))).getMethod("getCode", new java.lang.Class[]{r0}).invoke((java.lang.Object) null, new java.lang.Object[]{"PVS has valid cached response, last check ts: ".concat(java.lang.String.valueOf(r2))});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x017b, code lost:
        valueOf(init() - (java.lang.System.currentTimeMillis() - r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0189, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x018a, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x018e, code lost:
        if (r2 != null) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0190, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0191, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void CustomFields() {
        /*
            r17 = this;
            r1 = r17
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            boolean r2 = r17.setData()
            r3 = 55035(0xd6fb, float:7.712E-41)
            java.lang.String r4 = ""
            r5 = 0
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L_0x01a4
            int r2 = DisabledIndoorGeolocationException
            int r2 = r2 + 105
            int r8 = r2 % 128
            DisabledBluetoothException = r8
            int r2 = r2 % 2
            java.lang.String r8 = "fromCode"
            java.lang.String r9 = "PVS is enabled"
            r10 = 0
            java.lang.String r12 = "getCode"
            if (r2 == 0) goto L_0x009e
            java.lang.Object[] r2 = new java.lang.Object[r6]     // Catch:{ all -> 0x0095 }
            r2[r7] = r9     // Catch:{ all -> 0x0095 }
            int r9 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0095 }
            int r9 = r9 >> 8
            int r9 = r9 + 55
            int r13 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0095 }
            int r13 = r13 >> 16
            int r13 = 10569 - r13
            int r14 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x0095 }
            int r14 = r14 + r3
            char r3 = (char) r14     // Catch:{ all -> 0x0095 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r9, r13, r3)     // Catch:{ all -> 0x0095 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0095 }
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x0095 }
            r9[r7] = r0     // Catch:{ all -> 0x0095 }
            java.lang.reflect.Method r3 = r3.getMethod(r12, r9)     // Catch:{ all -> 0x0095 }
            r3.invoke(r5, r2)     // Catch:{ all -> 0x0095 }
            long r2 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x008c }
            int r9 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            int r2 = 43 - r9
            int r3 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x008c }
            int r3 = r3 >> 16
            int r3 = 9598 - r3
            r9 = 44259(0xace3, float:6.202E-41)
            int r4 = android.view.MotionEvent.axisFromString(r4)     // Catch:{ all -> 0x008c }
            int r9 = r9 - r4
            char r4 = (char) r9     // Catch:{ all -> 0x008c }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ all -> 0x008c }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x008c }
            java.lang.reflect.Method r2 = r2.getMethod(r8, r5)     // Catch:{ all -> 0x008c }
            java.lang.Object r2 = r2.invoke(r5, r5)     // Catch:{ all -> 0x008c }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x008c }
            long r2 = r2.longValue()     // Catch:{ all -> 0x008c }
            boolean r4 = r1.BuildConfig((long) r2)
            r8 = 57
            int r8 = r8 / r7
            if (r4 == 0) goto L_0x0140
            goto L_0x00ff
        L_0x0089:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x008c:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0094
            throw r2
        L_0x0094:
            throw r0
        L_0x0095:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x009d
            throw r2
        L_0x009d:
            throw r0
        L_0x009e:
            java.lang.Object[] r2 = new java.lang.Object[r6]     // Catch:{ all -> 0x019b }
            r2[r7] = r9     // Catch:{ all -> 0x019b }
            int r9 = android.view.MotionEvent.axisFromString(r4)     // Catch:{ all -> 0x019b }
            int r9 = 54 - r9
            int r13 = android.os.Process.getThreadPriority(r7)     // Catch:{ all -> 0x019b }
            int r13 = r13 + 20
            int r13 = r13 >> 6
            int r13 = r13 + 10569
            int r14 = android.graphics.Color.red(r7)     // Catch:{ all -> 0x019b }
            int r14 = r14 + r3
            char r3 = (char) r14     // Catch:{ all -> 0x019b }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r9, r13, r3)     // Catch:{ all -> 0x019b }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x019b }
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x019b }
            r9[r7] = r0     // Catch:{ all -> 0x019b }
            java.lang.reflect.Method r3 = r3.getMethod(r12, r9)     // Catch:{ all -> 0x019b }
            r3.invoke(r5, r2)     // Catch:{ all -> 0x019b }
            int r2 = android.graphics.Color.argb(r7, r7, r7, r7)     // Catch:{ all -> 0x0192 }
            int r2 = 42 - r2
            r3 = 48
            int r3 = android.text.TextUtils.lastIndexOf(r4, r3, r7)     // Catch:{ all -> 0x0192 }
            int r3 = r3 + 9599
            r4 = 44260(0xace4, float:6.2021E-41)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)     // Catch:{ all -> 0x0192 }
            int r9 = r9 + r4
            char r4 = (char) r9     // Catch:{ all -> 0x0192 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ all -> 0x0192 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0192 }
            java.lang.reflect.Method r2 = r2.getMethod(r8, r5)     // Catch:{ all -> 0x0192 }
            java.lang.Object r2 = r2.invoke(r5, r5)     // Catch:{ all -> 0x0192 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0192 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x0192 }
            boolean r4 = r1.BuildConfig((long) r2)
            if (r4 == 0) goto L_0x00fc
            r4 = 1
            goto L_0x00fd
        L_0x00fc:
            r4 = 0
        L_0x00fd:
            if (r4 == 0) goto L_0x0140
        L_0x00ff:
            r17.getCode()
            values = r6
            r17.setReasonCode()
            java.lang.String r0 = r1.EncryptRequestException
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r2 = 29
            if (r0 != 0) goto L_0x0114
            r0 = 29
            goto L_0x0116
        L_0x0114:
            r0 = 59
        L_0x0116:
            if (r0 == r2) goto L_0x0119
            goto L_0x0188
        L_0x0119:
            int r0 = DisabledBluetoothException
            int r0 = r0 + 3
            int r2 = r0 % 128
            DisabledIndoorGeolocationException = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0127
            r0 = 1
            goto L_0x0128
        L_0x0127:
            r0 = 0
        L_0x0128:
            if (r0 == r6) goto L_0x0132
            boolean r0 = values
            if (r0 == 0) goto L_0x012f
            r6 = 0
        L_0x012f:
            if (r6 == 0) goto L_0x0139
            goto L_0x0188
        L_0x0132:
            boolean r0 = values
            r2 = 87
            int r2 = r2 / r7
            if (r0 == 0) goto L_0x0188
        L_0x0139:
            r17.getGeolocationReason()
            return
        L_0x013d:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0140:
            java.lang.String r4 = java.lang.String.valueOf(r2)
            java.lang.String r8 = "PVS has valid cached response, last check ts: "
            java.lang.String r4 = r8.concat(r4)
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x0189 }
            r8[r7] = r4     // Catch:{ all -> 0x0189 }
            int r4 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0189 }
            int r4 = r4 >> 16
            int r4 = 55 - r4
            long r13 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0189 }
            int r9 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            int r9 = 10570 - r9
            r13 = 55034(0xd6fa, float:7.7119E-41)
            long r14 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0189 }
            int r16 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            int r10 = r16 + r13
            char r10 = (char) r10     // Catch:{ all -> 0x0189 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r9, r10)     // Catch:{ all -> 0x0189 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0189 }
            java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch:{ all -> 0x0189 }
            r6[r7] = r0     // Catch:{ all -> 0x0189 }
            java.lang.reflect.Method r0 = r4.getMethod(r12, r6)     // Catch:{ all -> 0x0189 }
            r0.invoke(r5, r8)     // Catch:{ all -> 0x0189 }
            long r4 = r17.init()
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r2
            long r4 = r4 - r6
            r1.valueOf(r4)
        L_0x0188:
            return
        L_0x0189:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0191
            throw r2
        L_0x0191:
            throw r0
        L_0x0192:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x019a
            throw r2
        L_0x019a:
            throw r0
        L_0x019b:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01a3
            throw r2
        L_0x01a3:
            throw r0
        L_0x01a4:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r8 = "PVS is not enabled, url:"
            r2.<init>(r8)
            java.lang.String r8 = r17.DisabledIndoorGeolocationException()
            r2.append(r8)
            java.lang.String r8 = ", cloud project: "
            r2.append(r8)
            long r8 = r17.Error()
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x0236 }
            r8[r7] = r2     // Catch:{ all -> 0x0236 }
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0236 }
            byte r2 = (byte) r2     // Catch:{ all -> 0x0236 }
            int r2 = 54 - r2
            int r9 = android.view.MotionEvent.axisFromString(r4)     // Catch:{ all -> 0x0236 }
            int r9 = 10568 - r9
            int r4 = android.text.TextUtils.getTrimmedLength(r4)     // Catch:{ all -> 0x0236 }
            int r3 = r3 - r4
            char r3 = (char) r3     // Catch:{ all -> 0x0236 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r9, r3)     // Catch:{ all -> 0x0236 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0236 }
            java.lang.String r3 = "BuildConfig"
            java.lang.Class[] r4 = new java.lang.Class[r6]     // Catch:{ all -> 0x0236 }
            r4[r7] = r0     // Catch:{ all -> 0x0236 }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r4)     // Catch:{ all -> 0x0236 }
            r2.invoke(r5, r8)     // Catch:{ all -> 0x0236 }
            r17.getCode()
            com.geocomply.client.setUserPhoneNumber$values r2 = r1.put
            if (r2 == 0) goto L_0x01f6
            r2.put()
        L_0x01f6:
            java.lang.String r2 = r1.Error
            com.geocomply.internal.Error.CancelReason((java.lang.String) r2)
            java.lang.String r2 = "$PVS_IS_DISABLED$$PVS is not enabled"
            java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch:{ all -> 0x022d }
            r3[r7] = r2     // Catch:{ all -> 0x022d }
            float r2 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x022d }
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            int r2 = r2 + 62
            int r4 = android.os.Process.myTid()     // Catch:{ all -> 0x022d }
            int r4 = r4 >> 22
            int r4 = r4 + 11027
            int r8 = android.graphics.ImageFormat.getBitsPerPixel(r7)     // Catch:{ all -> 0x022d }
            int r8 = 30573 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x022d }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r8)     // Catch:{ all -> 0x022d }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x022d }
            java.lang.String r4 = "keySet"
            java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch:{ all -> 0x022d }
            r6[r7] = r0     // Catch:{ all -> 0x022d }
            java.lang.reflect.Method r0 = r2.getMethod(r4, r6)     // Catch:{ all -> 0x022d }
            r0.invoke(r5, r3)     // Catch:{ all -> 0x022d }
            return
        L_0x022d:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0235
            throw r2
        L_0x0235:
            throw r0
        L_0x0236:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x023e
            throw r2
        L_0x023e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.CustomFields():void");
    }

    public final Map<String, Map<String, Object>> fromCode() {
        int i10 = DisabledIndoorGeolocationException + 1;
        int i11 = i10 % 128;
        DisabledBluetoothException = i11;
        int i12 = i10 % 2;
        Map<String, Map<String, Object>> map = this.get;
        int i13 = i11 + 31;
        DisabledIndoorGeolocationException = i13 % 128;
        int i14 = i13 % 2;
        return map;
    }

    public final void getCode() {
        Throwable cause;
        Class<String> cls = String.class;
        int i10 = DisabledIndoorGeolocationException + 83;
        DisabledBluetoothException = i10 % 128;
        int i11 = i10 % 2;
        Map<String, Map<String, Object>> map = this.get;
        try {
            Object[] objArr = new Object[2];
            objArr[1] = "pvs.token";
            boolean z10 = false;
            objArr[0] = map;
            ((Class) getCode.CancelReason((ViewConfiguration.getFadingEdgeLength() >> 16) + 62, TextUtils.getTrimmedLength("") + 11027, (char) (30575 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))))).getMethod("BuildConfig", new Class[]{Map.class, cls}).invoke((Object) null, objArr);
            Map<String, Map<String, Object>> map2 = this.get;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = "pvs.request";
                objArr2[0] = map2;
                ((Class) getCode.CancelReason(TextUtils.getOffsetAfter("", 0) + 62, 11027 - TextUtils.indexOf("", ""), (char) (30573 - TextUtils.lastIndexOf("", '0', 0)))).getMethod("BuildConfig", new Class[]{Map.class, cls}).invoke((Object) null, objArr2);
                Map<String, Map<String, Object>> map3 = this.get;
                try {
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = "pvs.response";
                    objArr3[0] = map3;
                    ((Class) getCode.CancelReason(62 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.lastIndexOf("", '0') + 11028, (char) (30573 - ImageFormat.getBitsPerPixel(0)))).getMethod("BuildConfig", new Class[]{Map.class, cls}).invoke((Object) null, objArr3);
                    int i12 = DisabledIndoorGeolocationException + 61;
                    DisabledBluetoothException = i12 % 128;
                    if (i12 % 2 != 0) {
                        z10 = true;
                    }
                    if (z10) {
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
        } finally {
            Throwable cause2 = th.getCause();
            if (cause2 != null) {
                throw cause2;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v24, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onFailure(@androidx.annotation.NonNull java.lang.Exception r20) {
        /*
            r19 = this;
            r1 = r19
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            java.lang.String r3 = "valueOf"
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.String r5 = ""
            java.lang.String r0 = "Create Play Integrity token onFailure: {0}"
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            java.lang.String r8 = r20.getMessage()
            r9 = 0
            r7[r9] = r8
            r8 = 3
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x0210 }
            r11 = 2
            r10[r11] = r7     // Catch:{ all -> 0x0210 }
            r10[r6] = r0     // Catch:{ all -> 0x0210 }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0210 }
            r10[r9] = r0     // Catch:{ all -> 0x0210 }
            r12 = 0
            int r7 = android.widget.ExpandableListView.getPackedPositionChild(r12)     // Catch:{ all -> 0x0210 }
            int r7 = 54 - r7
            int r14 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0210 }
            int r14 = r14 + 20
            int r14 = r14 >> 6
            int r14 = 10569 - r14
            r15 = 55036(0xd6fc, float:7.7122E-41)
            r12 = 48
            int r13 = android.text.TextUtils.lastIndexOf(r5, r12, r9)     // Catch:{ all -> 0x0210 }
            int r13 = r13 + r15
            char r13 = (char) r13     // Catch:{ all -> 0x0210 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r14, r13)     // Catch:{ all -> 0x0210 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0210 }
            java.lang.Class[] r13 = new java.lang.Class[r8]     // Catch:{ all -> 0x0210 }
            java.lang.Class r14 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0210 }
            r13[r9] = r14     // Catch:{ all -> 0x0210 }
            r13[r6] = r4     // Catch:{ all -> 0x0210 }
            r13[r11] = r2     // Catch:{ all -> 0x0210 }
            java.lang.reflect.Method r7 = r7.getMethod(r3, r13)     // Catch:{ all -> 0x0210 }
            r13 = 0
            r7.invoke(r13, r10)     // Catch:{ all -> 0x0210 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r10 = 4
            int[] r10 = new int[r10]
            r10 = {119, 38, 0, 20} // fill-array
            java.lang.Object[] r15 = new java.lang.Object[r6]
            java.lang.String r12 = "\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001"
            BuildConfig(r12, r10, r6, r15)
            r10 = r15[r9]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r10 = r10.intern()
            r7.append(r10)
            java.lang.String r10 = r20.getMessage()
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x0207 }
            r10[r9] = r7     // Catch:{ all -> 0x0207 }
            r15 = 0
            int r7 = android.widget.ExpandableListView.getPackedPositionChild(r15)     // Catch:{ all -> 0x0207 }
            int r7 = 61 - r7
            int r12 = android.view.MotionEvent.axisFromString(r5)     // Catch:{ all -> 0x0207 }
            int r12 = r12 + 11028
            int r15 = android.text.TextUtils.indexOf(r5, r5)     // Catch:{ all -> 0x0207 }
            int r15 = 30574 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0207 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r12, r15)     // Catch:{ all -> 0x0207 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0207 }
            java.lang.String r12 = "keySet"
            java.lang.Class[] r15 = new java.lang.Class[r6]     // Catch:{ all -> 0x0207 }
            r15[r9] = r4     // Catch:{ all -> 0x0207 }
            java.lang.reflect.Method r7 = r7.getMethod(r12, r15)     // Catch:{ all -> 0x0207 }
            r7.invoke(r13, r10)     // Catch:{ all -> 0x0207 }
            int r7 = r1.CancelReason
            int r10 = r19.EncryptRequestException()
            if (r7 >= r10) goto L_0x00b5
            r7 = 1
            goto L_0x00b6
        L_0x00b5:
            r7 = 0
        L_0x00b6:
            if (r7 == 0) goto L_0x0118
            int r3 = DisabledIndoorGeolocationException
            int r3 = r3 + 67
            int r7 = r3 % 128
            DisabledBluetoothException = r7
            int r3 = r3 % r11
            int r3 = r1.CancelReason
            int r3 = r3 + r6
            r1.CancelReason = r3
            java.lang.String r7 = "Retry creating token, attempt: {0}"
            java.lang.Object[] r10 = new java.lang.Object[r6]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r10[r9] = r3
            java.lang.Object[] r3 = new java.lang.Object[r8]     // Catch:{ all -> 0x010f }
            r3[r11] = r10     // Catch:{ all -> 0x010f }
            r3[r6] = r7     // Catch:{ all -> 0x010f }
            r3[r9] = r0     // Catch:{ all -> 0x010f }
            int r0 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x010f }
            int r0 = r0 >> 8
            int r0 = 55 - r0
            float r7 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x010f }
            r10 = 0
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            int r7 = 10569 - r7
            r10 = 55034(0xd6fa, float:7.7119E-41)
            r12 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r5, r12, r9, r9)     // Catch:{ all -> 0x010f }
            int r10 = r10 - r5
            char r5 = (char) r10     // Catch:{ all -> 0x010f }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r5)     // Catch:{ all -> 0x010f }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x010f }
            java.lang.String r5 = "CancelReason"
            java.lang.Class[] r7 = new java.lang.Class[r8]     // Catch:{ all -> 0x010f }
            r7[r9] = r14     // Catch:{ all -> 0x010f }
            r7[r6] = r4     // Catch:{ all -> 0x010f }
            r7[r11] = r2     // Catch:{ all -> 0x010f }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r7)     // Catch:{ all -> 0x010f }
            r0.invoke(r13, r3)     // Catch:{ all -> 0x010f }
            r19.CustomFields()
            return
        L_0x010f:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0117
            throw r2
        L_0x0117:
            throw r0
        L_0x0118:
            java.lang.String r7 = "Stop PVS checking"
            java.lang.Object[] r10 = new java.lang.Object[r11]     // Catch:{ all -> 0x01fe }
            r10[r6] = r7     // Catch:{ all -> 0x01fe }
            r10[r9] = r0     // Catch:{ all -> 0x01fe }
            r0 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r5, r0, r9)     // Catch:{ all -> 0x01fe }
            int r0 = 54 - r0
            long r15 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x01fe }
            r17 = -1
            int r7 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            int r7 = 10570 - r7
            int r12 = android.view.KeyEvent.getDeadChar(r9, r9)     // Catch:{ all -> 0x01fe }
            r15 = 55035(0xd6fb, float:7.712E-41)
            int r12 = r15 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x01fe }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r12)     // Catch:{ all -> 0x01fe }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01fe }
            java.lang.Class[] r7 = new java.lang.Class[r11]     // Catch:{ all -> 0x01fe }
            r7[r9] = r14     // Catch:{ all -> 0x01fe }
            r7[r6] = r4     // Catch:{ all -> 0x01fe }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r7)     // Catch:{ all -> 0x01fe }
            r0.invoke(r13, r10)     // Catch:{ all -> 0x01fe }
            com.geocomply.internal.DisabledBluetoothException r7 = com.geocomply.internal.DisabledBluetoothException.REQUEST_INTEGRITY_TOKEN_ON_FAILURE
            java.lang.String r0 = r20.getMessage()
            com.geocomply.internal.EncryptRequestException r10 = com.geocomply.internal.EncryptRequestException.NO_SUB_ERROR
            java.lang.String r10 = r10.BuildConfig()
            boolean r12 = android.text.TextUtils.isEmpty(r0)
            r14 = 65
            if (r12 != 0) goto L_0x0166
            r12 = 65
            goto L_0x0168
        L_0x0166:
            r12 = 11
        L_0x0168:
            if (r12 == r14) goto L_0x016b
            goto L_0x01d5
        L_0x016b:
            int r10 = DisabledBluetoothException
            int r10 = r10 + 109
            int r12 = r10 % 128
            DisabledIndoorGeolocationException = r12
            int r10 = r10 % r11
            if (r10 != 0) goto L_0x0178
            r10 = 1
            goto L_0x0179
        L_0x0178:
            r10 = 0
        L_0x0179:
            java.lang.String r12 = ":"
            if (r10 == 0) goto L_0x0185
            r10 = 5
            java.lang.String[] r0 = r0.split(r12, r10)
            r0 = r0[r9]
            goto L_0x018b
        L_0x0185:
            java.lang.String[] r0 = r0.split(r12, r11)
            r0 = r0[r9]
        L_0x018b:
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ Exception -> 0x0190 }
            goto L_0x01d1
        L_0x0190:
            r0 = move-exception
            java.lang.String r10 = "Error while parsing Play Integrity error code: {0}"
            java.lang.Object[] r12 = new java.lang.Object[r6]
            java.lang.String r0 = r0.getMessage()
            r12[r9] = r0
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch:{ all -> 0x01f5 }
            r0[r11] = r12     // Catch:{ all -> 0x01f5 }
            r0[r6] = r10     // Catch:{ all -> 0x01f5 }
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x01f5 }
            r0[r9] = r10     // Catch:{ all -> 0x01f5 }
            int r10 = android.text.TextUtils.indexOf(r5, r5, r9, r9)     // Catch:{ all -> 0x01f5 }
            int r10 = 55 - r10
            int r5 = android.text.TextUtils.indexOf(r5, r5, r9, r9)     // Catch:{ all -> 0x01f5 }
            int r5 = r5 + 10569
            int r12 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x01f5 }
            int r12 = r12 >> 16
            int r12 = r12 + r15
            char r12 = (char) r12     // Catch:{ all -> 0x01f5 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r10, r5, r12)     // Catch:{ all -> 0x01f5 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x01f5 }
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x01f5 }
            java.lang.Class r10 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x01f5 }
            r8[r9] = r10     // Catch:{ all -> 0x01f5 }
            r8[r6] = r4     // Catch:{ all -> 0x01f5 }
            r8[r11] = r2     // Catch:{ all -> 0x01f5 }
            java.lang.reflect.Method r2 = r5.getMethod(r3, r8)     // Catch:{ all -> 0x01f5 }
            r2.invoke(r13, r0)     // Catch:{ all -> 0x01f5 }
            r0 = 0
        L_0x01d1:
            java.lang.String r10 = com.geocomply.internal.EncryptRequestException.CancelReason(r0)
        L_0x01d5:
            int r0 = r7.getCode()
            java.lang.String r2 = r7.CancelReason()
            r1.BuildConfig(r0, r2, r10)
            values = r9
            int r0 = DisabledBluetoothException
            int r0 = r0 + 47
            int r2 = r0 % 128
            DisabledIndoorGeolocationException = r2
            int r0 = r0 % r11
            if (r0 != 0) goto L_0x01f4
            r0 = 23
            int r0 = r0 / r9
            return
        L_0x01f1:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x01f4:
            return
        L_0x01f5:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01fd
            throw r2
        L_0x01fd:
            throw r0
        L_0x01fe:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0206
            throw r2
        L_0x0206:
            throw r0
        L_0x0207:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x020f
            throw r2
        L_0x020f:
            throw r0
        L_0x0210:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0218
            throw r2
        L_0x0218:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.onFailure(java.lang.Exception):void");
    }

    public final /* synthetic */ void onSuccess(Object obj) {
        int i10 = DisabledBluetoothException + 1;
        DisabledIndoorGeolocationException = i10 % 128;
        char c10 = i10 % 2 == 0 ? (char) 25 : 30;
        CancelReason((IntegrityTokenResponse) obj);
        if (c10 != 25) {
            int i11 = DisabledIndoorGeolocationException + 69;
            DisabledBluetoothException = i11 % 128;
            int i12 = i11 % 2;
            return;
        }
        throw null;
    }

    public final synchronized boolean put() {
        int i10 = DisabledBluetoothException;
        int i11 = i10 + 65;
        DisabledIndoorGeolocationException = i11 % 128;
        if ((i11 % 2 == 0 ? '4' : 18) != '4') {
            boolean z10 = values;
            int i12 = i10 + 107;
            DisabledIndoorGeolocationException = i12 % 128;
            if (i12 % 2 != 0) {
                return z10;
            }
            int i13 = 98 / 0;
            return z10;
        }
        throw null;
    }

    public final void run() {
        boolean z10;
        Object obj = this.valueOf$1db9d19d;
        if (obj != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            isNeedRetry();
            int i10 = DisabledBluetoothException + 39;
            DisabledIndoorGeolocationException = i10 % 128;
            int i11 = i10 % 2;
            return;
        }
        values$33398682(obj);
        int i12 = DisabledBluetoothException + 87;
        DisabledIndoorGeolocationException = i12 % 128;
        int i13 = i12 % 2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0077, code lost:
        if (r2 != true) goto L_0x0079;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int valueOf() {
        /*
            r8 = this;
            monitor-enter(r8)
            int r0 = DisabledBluetoothException     // Catch:{ all -> 0x008e }
            int r0 = r0 + 75
            int r1 = r0 % 128
            DisabledIndoorGeolocationException = r1     // Catch:{ all -> 0x008e }
            int r0 = r0 % 2
            long r0 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0085 }
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            int r4 = r4 + 41
            java.lang.String r0 = ""
            r1 = 48
            r2 = 0
            int r0 = android.text.TextUtils.indexOf(r0, r1, r2, r2)     // Catch:{ all -> 0x0085 }
            int r0 = r0 + 9599
            r1 = 44260(0xace4, float:6.2021E-41)
            int r3 = android.view.View.MeasureSpec.getMode(r2)     // Catch:{ all -> 0x0085 }
            int r1 = r1 - r3
            char r1 = (char) r1     // Catch:{ all -> 0x0085 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r4, r0, r1)     // Catch:{ all -> 0x0085 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0085 }
            java.lang.String r1 = "clear"
            r3 = 0
            java.lang.reflect.Method r0 = r0.getMethod(r1, r3)     // Catch:{ all -> 0x0085 }
            java.lang.Object r0 = r0.invoke(r3, r3)     // Catch:{ all -> 0x0085 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0085 }
            long r0 = r0.longValue()     // Catch:{ all -> 0x0085 }
            r3 = 0
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x007f
            int r3 = DisabledBluetoothException     // Catch:{ all -> 0x008e }
            int r3 = r3 + 51
            int r4 = r3 % 128
            DisabledIndoorGeolocationException = r4     // Catch:{ all -> 0x008e }
            int r3 = r3 % 2
            r4 = 8
            if (r3 != 0) goto L_0x0057
            r3 = 86
            goto L_0x0059
        L_0x0057:
            r3 = 8
        L_0x0059:
            r5 = 1000(0x3e8, double:4.94E-321)
            r7 = 1
            if (r3 == r4) goto L_0x006c
            long r0 = r0 % r5
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x008e }
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 > 0) goto L_0x0068
            goto L_0x0069
        L_0x0068:
            r2 = 1
        L_0x0069:
            if (r2 == 0) goto L_0x007f
            goto L_0x0079
        L_0x006c:
            long r0 = r0 * r5
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x008e }
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 > 0) goto L_0x0077
            r2 = 1
        L_0x0077:
            if (r2 == r7) goto L_0x007f
        L_0x0079:
            int r0 = r8.get()     // Catch:{ all -> 0x008e }
            monitor-exit(r8)
            return r0
        L_0x007f:
            int r0 = r8.getCustomFields()     // Catch:{ all -> 0x008e }
            monitor-exit(r8)
            return r0
        L_0x0085:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ all -> 0x008e }
            if (r1 == 0) goto L_0x008d
            throw r1     // Catch:{ all -> 0x008e }
        L_0x008d:
            throw r0     // Catch:{ all -> 0x008e }
        L_0x008e:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.valueOf():int");
    }

    public final boolean values() {
        Map<String, Map<String, Object>> map = this.get;
        if (map != null) {
            int i10 = DisabledIndoorGeolocationException + 117;
            DisabledBluetoothException = i10 % 128;
            int i11 = i10 % 2;
            if ((map.size() > 0 ? 23 : '0') == 23) {
                int i12 = DisabledIndoorGeolocationException + 57;
                DisabledBluetoothException = i12 % 128;
                if (i12 % 2 == 0) {
                    return true;
                }
                throw null;
            }
        }
        return false;
    }

    private boolean BuildConfig(long j10) {
        int i10 = DisabledIndoorGeolocationException + 97;
        DisabledBluetoothException = i10 % 128;
        int i11 = i10 % 2;
        if ((System.currentTimeMillis() - j10 >= init() ? 'c' : 19) != 'c') {
            return false;
        }
        int i12 = DisabledBluetoothException + 49;
        DisabledIndoorGeolocationException = i12 % 128;
        if ((i12 % 2 == 0 ? 'Q' : 14) != 'Q') {
            return true;
        }
        int i13 = 17 / 0;
        return true;
    }

    public final synchronized void CancelReason(String str) {
        int i10 = DisabledBluetoothException + 29;
        int i11 = i10 % 128;
        DisabledIndoorGeolocationException = i11;
        if ((i10 % 2 == 0 ? (char) 24 : 15) == 15) {
            this.clear = str;
            int i12 = i11 + 55;
            DisabledBluetoothException = i12 % 128;
            int i13 = i12 % 2;
        } else {
            this.clear = str;
            throw null;
        }
    }

    public final synchronized void values(values values2) {
        int i10 = DisabledIndoorGeolocationException;
        int i11 = i10 + 61;
        DisabledBluetoothException = i11 % 128;
        int i12 = i11 % 2;
        this.put = values2;
        int i13 = i10 + 121;
        DisabledBluetoothException = i13 % 128;
        int i14 = i13 % 2;
    }

    private void BuildConfig(int i10, String str, String str2) {
        values values2 = this.put;
        if (values2 != null) {
            int i11 = DisabledIndoorGeolocationException + 31;
            DisabledBluetoothException = i11 % 128;
            int i12 = i11 % 2;
            values2.values(i10);
            this.put.BuildConfig((long) GeoComplyClient());
            int i13 = DisabledBluetoothException + 57;
            DisabledIndoorGeolocationException = i13 % 128;
            int i14 = i13 % 2;
        }
        values(i10, str, str2);
    }

    private void CancelReason(IntegrityTokenResponse integrityTokenResponse) {
        Throwable cause;
        Class<String> cls = String.class;
        try {
            Object[] objArr = new Object[2];
            boolean z10 = true;
            objArr[1] = "Create Play Integrity token onSuccess";
            objArr[0] = Boolean.FALSE;
            ((Class) getCode.CancelReason((ViewConfiguration.getEdgeSlop() >> 16) + 55, 10569 - TextUtils.getTrimmedLength(""), (char) (Drawable.resolveOpacity(0, 0) + 55035))).getMethod("valueOf", new Class[]{Boolean.TYPE, cls}).invoke((Object) null, objArr);
            this.EncryptRequestException = null;
            this.remove = integrityTokenResponse.token();
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr2 = new Object[1];
            BuildConfig("\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{81, 38, 0, 20}, false, objArr2);
            sb2.append(((String) objArr2[0]).intern());
            sb2.append(this.remove);
            try {
                ((Class) getCode.CancelReason(KeyEvent.getDeadChar(0, 0) + 62, 11027 - TextUtils.getCapsMode("", 0, 0), (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 30574))).getMethod("keySet", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
                getEventListener();
                int i10 = DisabledIndoorGeolocationException + 73;
                DisabledBluetoothException = i10 % 128;
                if (i10 % 2 != 0) {
                    z10 = false;
                }
                if (!z10) {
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

    public final void values(int i10, String str, String str2) {
        int i11 = DisabledIndoorGeolocationException + 113;
        DisabledBluetoothException = i11 % 128;
        if (i11 % 2 == 0) {
            this.keySet.values(i10, str, System.currentTimeMillis(), this.Error, Error(), (float) DisabledBluetoothException(), DisabledIndoorGeolocationException(), str2);
        } else {
            this.keySet.values(i10, str, System.currentTimeMillis(), this.Error, Error(), (float) DisabledBluetoothException(), DisabledIndoorGeolocationException(), str2);
            try {
                int i12 = 74 / 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int i13 = DisabledIndoorGeolocationException + 13;
        DisabledBluetoothException = i13 % 128;
        if ((i13 % 2 != 0 ? '0' : 'G') == '0') {
            try {
                throw null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BuildConfig(com.geocomply.internal.ClientDeviceConfigListenerNotFoundException r17) {
        /*
            r16 = this;
            r1 = r16
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r2 = ""
            java.lang.String r3 = "onIntegrityCheckSuccess: {0}"
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            long r6 = r17.valueOf()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r7 = 0
            r5[r7] = r6
            r6 = 3
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x0191 }
            r9 = 2
            r8[r9] = r5     // Catch:{ all -> 0x0191 }
            r8[r4] = r3     // Catch:{ all -> 0x0191 }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0191 }
            r8[r7] = r3     // Catch:{ all -> 0x0191 }
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0191 }
            int r3 = r3 >> 16
            int r3 = 55 - r3
            int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0191 }
            int r5 = r5 >> 16
            int r5 = r5 + 10569
            r10 = 55034(0xd6fa, float:7.7119E-41)
            r11 = 48
            int r11 = android.text.TextUtils.lastIndexOf(r2, r11, r7)     // Catch:{ all -> 0x0191 }
            int r10 = r10 - r11
            char r10 = (char) r10     // Catch:{ all -> 0x0191 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r5, r10)     // Catch:{ all -> 0x0191 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0191 }
            java.lang.String r5 = "CancelReason"
            java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch:{ all -> 0x0191 }
            java.lang.Class r10 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0191 }
            r6[r7] = r10     // Catch:{ all -> 0x0191 }
            r6[r4] = r0     // Catch:{ all -> 0x0191 }
            java.lang.Class<java.lang.Object[]> r10 = java.lang.Object[].class
            r6[r9] = r10     // Catch:{ all -> 0x0191 }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r6)     // Catch:{ all -> 0x0191 }
            r5 = 0
            r3.invoke(r5, r8)     // Catch:{ all -> 0x0191 }
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r3 = r1.get
            java.lang.String r6 = "pvs.response"
            java.lang.Object[] r8 = new java.lang.Object[r9]     // Catch:{ all -> 0x0188 }
            r8[r4] = r6     // Catch:{ all -> 0x0188 }
            r8[r7] = r3     // Catch:{ all -> 0x0188 }
            int r3 = android.view.MotionEvent.axisFromString(r2)     // Catch:{ all -> 0x0188 }
            int r3 = r3 + 63
            r10 = 0
            int r6 = android.widget.ExpandableListView.getPackedPositionChild(r10)     // Catch:{ all -> 0x0188 }
            int r6 = r6 + 11028
            int r12 = android.os.Process.myTid()     // Catch:{ all -> 0x0188 }
            int r12 = r12 >> 22
            int r12 = 30574 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0188 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r6, r12)     // Catch:{ all -> 0x0188 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0188 }
            java.lang.String r6 = "values"
            java.lang.Class[] r12 = new java.lang.Class[r9]     // Catch:{ all -> 0x0188 }
            java.lang.Class<java.util.Map> r13 = java.util.Map.class
            r12[r7] = r13     // Catch:{ all -> 0x0188 }
            r12[r4] = r0     // Catch:{ all -> 0x0188 }
            java.lang.reflect.Method r3 = r3.getMethod(r6, r12)     // Catch:{ all -> 0x0188 }
            java.lang.Object r3 = r3.invoke(r5, r8)     // Catch:{ all -> 0x0188 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0188 }
            r3.longValue()     // Catch:{ all -> 0x0188 }
            long r12 = r17.valueOf()
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x017f }
            java.lang.Long r6 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x017f }
            r3[r7] = r6     // Catch:{ all -> 0x017f }
            int r6 = android.view.MotionEvent.axisFromString(r2)     // Catch:{ all -> 0x017f }
            int r6 = 41 - r6
            long r12 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)     // Catch:{ all -> 0x017f }
            int r8 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            int r8 = 9598 - r8
            r12 = 44261(0xace5, float:6.2023E-41)
            long r13 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)     // Catch:{ all -> 0x017f }
            int r15 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            int r15 = r15 + r12
            char r10 = (char) r15     // Catch:{ all -> 0x017f }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r8, r10)     // Catch:{ all -> 0x017f }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x017f }
            java.lang.String r8 = "valueOf"
            java.lang.Class[] r10 = new java.lang.Class[r4]     // Catch:{ all -> 0x017f }
            java.lang.Class r11 = java.lang.Long.TYPE     // Catch:{ all -> 0x017f }
            r10[r7] = r11     // Catch:{ all -> 0x017f }
            java.lang.reflect.Method r6 = r6.getMethod(r8, r10)     // Catch:{ all -> 0x017f }
            r6.invoke(r5, r3)     // Catch:{ all -> 0x017f }
            long r12 = java.lang.System.currentTimeMillis()
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x0176 }
            java.lang.Long r6 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x0176 }
            r3[r7] = r6     // Catch:{ all -> 0x0176 }
            int r6 = android.text.TextUtils.getCapsMode(r2, r7, r7)     // Catch:{ all -> 0x0176 }
            int r6 = r6 + 42
            int r8 = android.view.Gravity.getAbsoluteGravity(r7, r7)     // Catch:{ all -> 0x0176 }
            int r8 = 9598 - r8
            r10 = 44260(0xace4, float:6.2021E-41)
            int r2 = android.text.TextUtils.indexOf(r2, r2, r7)     // Catch:{ all -> 0x0176 }
            int r2 = r2 + r10
            char r2 = (char) r2     // Catch:{ all -> 0x0176 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r6, r8, r2)     // Catch:{ all -> 0x0176 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0176 }
            java.lang.String r6 = "BuildConfig"
            java.lang.Class[] r8 = new java.lang.Class[r4]     // Catch:{ all -> 0x0176 }
            r8[r7] = r11     // Catch:{ all -> 0x0176 }
            java.lang.reflect.Method r2 = r2.getMethod(r6, r8)     // Catch:{ all -> 0x0176 }
            r2.invoke(r5, r3)     // Catch:{ all -> 0x0176 }
            long r2 = r16.init()
            r1.valueOf(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 4
            int[] r3 = new int[r3]
            r3 = {157, 42, 0, 25} // fill-array
            java.lang.Object[] r6 = new java.lang.Object[r4]
            java.lang.String r8 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001"
            BuildConfig(r8, r3, r7, r6)
            r3 = r6[r7]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            r2.append(r3)
            long r10 = r17.valueOf()
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x016d }
            r3[r7] = r2     // Catch:{ all -> 0x016d }
            int r2 = android.graphics.Color.blue(r7)     // Catch:{ all -> 0x016d }
            int r2 = r2 + 62
            float r6 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x016d }
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r6 = r6 + 11026
            int r8 = android.graphics.Color.blue(r7)     // Catch:{ all -> 0x016d }
            int r8 = 30574 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x016d }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r6, r8)     // Catch:{ all -> 0x016d }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x016d }
            java.lang.String r6 = "keySet"
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch:{ all -> 0x016d }
            r4[r7] = r0     // Catch:{ all -> 0x016d }
            java.lang.reflect.Method r0 = r2.getMethod(r6, r4)     // Catch:{ all -> 0x016d }
            r0.invoke(r5, r3)     // Catch:{ all -> 0x016d }
            values = r7
            int r0 = DisabledIndoorGeolocationException
            int r0 = r0 + 27
            int r2 = r0 % 128
            DisabledBluetoothException = r2
            int r0 = r0 % r9
            return
        L_0x016d:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0175
            throw r2
        L_0x0175:
            throw r0
        L_0x0176:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x017e
            throw r2
        L_0x017e:
            throw r0
        L_0x017f:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0187
            throw r2
        L_0x0187:
            throw r0
        L_0x0188:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0190
            throw r2
        L_0x0190:
            throw r0
        L_0x0191:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0199
            throw r2
        L_0x0199:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.BuildConfig(com.geocomply.internal.ClientDeviceConfigListenerNotFoundException):void");
    }

    private void valueOf(long j10) {
        int i10 = DisabledBluetoothException + 23;
        DisabledIndoorGeolocationException = i10 % 128;
        int i11 = i10 % 2;
        values values2 = this.put;
        boolean z10 = false;
        if (values2 != null) {
            values2.ClientDeviceConfigListenerNotFoundException();
            if (j10 < 0) {
                z10 = true;
            }
            if (!z10) {
                int i12 = DisabledBluetoothException + 57;
                DisabledIndoorGeolocationException = i12 % 128;
                int i13 = i12 % 2;
                this.put.BuildConfig(j10);
            }
        }
        Error.CancelReason(this.Error);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v28, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v15, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BuildConfig(int r19) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.String r4 = ""
            java.lang.String r5 = "onIntegrityCheckError: {0}"
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            java.lang.Integer r8 = java.lang.Integer.valueOf(r19)
            r9 = 0
            r7[r9] = r8
            r8 = 3
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x020c }
            r11 = 2
            r10[r11] = r7     // Catch:{ all -> 0x020c }
            r10[r6] = r5     // Catch:{ all -> 0x020c }
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x020c }
            r10[r9] = r5     // Catch:{ all -> 0x020c }
            int r7 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x020c }
            int r7 = r7 + 55
            long r12 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x020c }
            r14 = 0
            int r11 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r11 = 10570 - r11
            int r12 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x020c }
            int r12 = r12 >> 16
            r13 = 55035(0xd6fb, float:7.712E-41)
            int r12 = r13 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x020c }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r11, r12)     // Catch:{ all -> 0x020c }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x020c }
            java.lang.String r11 = "valueOf"
            java.lang.Class[] r12 = new java.lang.Class[r8]     // Catch:{ all -> 0x020c }
            java.lang.Class r17 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x020c }
            r12[r9] = r17     // Catch:{ all -> 0x020c }
            r12[r6] = r3     // Catch:{ all -> 0x020c }
            r16 = 2
            r12[r16] = r2     // Catch:{ all -> 0x020c }
            java.lang.reflect.Method r7 = r7.getMethod(r11, r12)     // Catch:{ all -> 0x020c }
            r11 = 0
            r7.invoke(r11, r10)     // Catch:{ all -> 0x020c }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r10 = 4
            int[] r10 = new int[r10]
            r10 = {199, 42, 32, 9} // fill-array
            java.lang.Object[] r12 = new java.lang.Object[r6]
            java.lang.String r14 = "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001"
            BuildConfig(r14, r10, r9, r12)
            r10 = r12[r9]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r10 = r10.intern()
            r7.append(r10)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x0203 }
            r10[r9] = r7     // Catch:{ all -> 0x0203 }
            r7 = 0
            float r12 = android.graphics.PointF.length(r7, r7)     // Catch:{ all -> 0x0203 }
            int r12 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            int r12 = 62 - r12
            int r14 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ all -> 0x0203 }
            int r14 = 11027 - r14
            float r15 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0203 }
            int r7 = (r15 > r7 ? 1 : (r15 == r7 ? 0 : -1))
            int r7 = r7 + 30574
            char r7 = (char) r7     // Catch:{ all -> 0x0203 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r12, r14, r7)     // Catch:{ all -> 0x0203 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0203 }
            java.lang.String r12 = "keySet"
            java.lang.Class[] r14 = new java.lang.Class[r6]     // Catch:{ all -> 0x0203 }
            r14[r9] = r3     // Catch:{ all -> 0x0203 }
            java.lang.reflect.Method r7 = r7.getMethod(r12, r14)     // Catch:{ all -> 0x0203 }
            r7.invoke(r11, r10)     // Catch:{ all -> 0x0203 }
            int r7 = r1.CancelReason
            int r10 = r18.EncryptRequestException()
            if (r7 >= r10) goto L_0x00b7
            r7 = 0
            goto L_0x00b8
        L_0x00b7:
            r7 = 1
        L_0x00b8:
            if (r7 == r6) goto L_0x01a8
            int r7 = DisabledBluetoothException
            int r7 = r7 + 79
            int r10 = r7 % 128
            DisabledIndoorGeolocationException = r10
            r10 = 2
            int r7 = r7 % r10
            int r7 = r1.CancelReason
            int r7 = r7 + r6
            r1.CancelReason = r7
            com.geocomply.internal.DisabledBluetoothException r7 = com.geocomply.internal.DisabledBluetoothException.PVS_SERVICE_IS_TIMEOUT
            int r7 = r7.getCode()
            java.lang.String r10 = "CancelReason"
            if (r0 != r7) goto L_0x0156
            java.lang.String r0 = "Request timeout to PVS Service, retry creating nonce, attempt: {0}"
            java.lang.Object[] r7 = new java.lang.Object[r6]
            int r12 = r1.CancelReason
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r7[r9] = r12
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ all -> 0x014d }
            r14 = 2
            r12[r14] = r7     // Catch:{ all -> 0x014d }
            r12[r6] = r0     // Catch:{ all -> 0x014d }
            r12[r9] = r5     // Catch:{ all -> 0x014d }
            r0 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r4, r0)     // Catch:{ all -> 0x014d }
            int r5 = r5 + 56
            int r0 = android.text.TextUtils.lastIndexOf(r4, r0, r9, r9)     // Catch:{ all -> 0x014d }
            int r0 = 10568 - r0
            int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x014d }
            int r4 = r4 >> 24
            int r13 = r13 - r4
            char r4 = (char) r13     // Catch:{ all -> 0x014d }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r5, r0, r4)     // Catch:{ all -> 0x014d }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x014d }
            java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch:{ all -> 0x014d }
            r4[r9] = r17     // Catch:{ all -> 0x014d }
            r4[r6] = r3     // Catch:{ all -> 0x014d }
            r3 = 2
            r4[r3] = r2     // Catch:{ all -> 0x014d }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r4)     // Catch:{ all -> 0x014d }
            r0.invoke(r11, r12)     // Catch:{ all -> 0x014d }
            r18.setReasonCode()
            java.lang.String r0 = r1.EncryptRequestException
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r2 = 15
            if (r0 != 0) goto L_0x0124
            r0 = 25
            goto L_0x0126
        L_0x0124:
            r0 = 15
        L_0x0126:
            if (r0 == r2) goto L_0x01f9
            int r0 = DisabledIndoorGeolocationException
            int r0 = r0 + 79
            int r2 = r0 % 128
            DisabledBluetoothException = r2
            r2 = 2
            int r0 = r0 % r2
            boolean r0 = values
            r2 = 57
            if (r0 == 0) goto L_0x013b
            r0 = 65
            goto L_0x013d
        L_0x013b:
            r0 = 57
        L_0x013d:
            if (r0 == r2) goto L_0x01f9
            r18.getGeolocationReason()
            int r0 = DisabledBluetoothException
            int r0 = r0 + 87
            int r2 = r0 % 128
            DisabledIndoorGeolocationException = r2
            r2 = 2
            int r0 = r0 % r2
            return
        L_0x014d:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0155
            throw r2
        L_0x0155:
            throw r0
        L_0x0156:
            java.lang.String r0 = "Retry submitting PVS request, attempt: {0}"
            java.lang.Object[] r4 = new java.lang.Object[r6]
            int r7 = r1.CancelReason
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r4[r9] = r7
            java.lang.Object[] r7 = new java.lang.Object[r8]     // Catch:{ all -> 0x019f }
            r12 = 2
            r7[r12] = r4     // Catch:{ all -> 0x019f }
            r7[r6] = r0     // Catch:{ all -> 0x019f }
            r7[r9] = r5     // Catch:{ all -> 0x019f }
            r0 = -16777161(0xffffffffff000037, float:-1.701423E38)
            int r4 = android.graphics.Color.rgb(r9, r9, r9)     // Catch:{ all -> 0x019f }
            int r0 = r0 - r4
            long r4 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x019f }
            r14 = 0
            int r12 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            int r4 = 10570 - r12
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x019f }
            int r5 = r5 >> 16
            int r13 = r13 - r5
            char r5 = (char) r13     // Catch:{ all -> 0x019f }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r5)     // Catch:{ all -> 0x019f }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x019f }
            java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch:{ all -> 0x019f }
            r4[r9] = r17     // Catch:{ all -> 0x019f }
            r4[r6] = r3     // Catch:{ all -> 0x019f }
            r3 = 2
            r4[r3] = r2     // Catch:{ all -> 0x019f }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r4)     // Catch:{ all -> 0x019f }
            r0.invoke(r11, r7)     // Catch:{ all -> 0x019f }
            r18.getEventListener()
            return
        L_0x019f:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x01a7
            throw r2
        L_0x01a7:
            throw r0
        L_0x01a8:
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r2 = r1.get
            java.lang.String r5 = "pvs.response"
            r7 = 2
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x01fa }
            r8[r6] = r5     // Catch:{ all -> 0x01fa }
            r8[r9] = r2     // Catch:{ all -> 0x01fa }
            int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x01fa }
            int r2 = r2 >> 16
            int r2 = r2 + 62
            int r5 = android.graphics.Color.argb(r9, r9, r9, r9)     // Catch:{ all -> 0x01fa }
            int r5 = 11027 - r5
            int r4 = android.text.TextUtils.indexOf(r4, r4, r9)     // Catch:{ all -> 0x01fa }
            int r4 = r4 + 30574
            char r4 = (char) r4     // Catch:{ all -> 0x01fa }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r5, r4)     // Catch:{ all -> 0x01fa }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x01fa }
            java.lang.String r4 = "values"
            r5 = 2
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x01fa }
            java.lang.Class<java.util.Map> r7 = java.util.Map.class
            r5[r9] = r7     // Catch:{ all -> 0x01fa }
            r5[r6] = r3     // Catch:{ all -> 0x01fa }
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x01fa }
            java.lang.Object r2 = r2.invoke(r11, r8)     // Catch:{ all -> 0x01fa }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x01fa }
            r2.longValue()     // Catch:{ all -> 0x01fa }
            com.geocomply.internal.DisabledBluetoothException r2 = com.geocomply.internal.DisabledBluetoothException.getCode(r19)
            java.lang.String r2 = r2.CancelReason()
            com.geocomply.internal.EncryptRequestException r3 = com.geocomply.internal.EncryptRequestException.NO_SUB_ERROR
            java.lang.String r3 = r3.BuildConfig()
            r1.BuildConfig(r0, r2, r3)
            values = r9
        L_0x01f9:
            return
        L_0x01fa:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0202
            throw r2
        L_0x0202:
            throw r0
        L_0x0203:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x020b
            throw r2
        L_0x020b:
            throw r0
        L_0x020c:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0214
            throw r2
        L_0x0214:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.BuildConfig(int):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void BuildConfig(java.lang.String r12, int[] r13, boolean r14, java.lang.Object[] r15) {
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
            char[] r8 = DependenciesNotFoundException     // Catch:{ all -> 0x008b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setUserPhoneNumber.BuildConfig(java.lang.String, int[], boolean, java.lang.Object[]):void");
    }
}
