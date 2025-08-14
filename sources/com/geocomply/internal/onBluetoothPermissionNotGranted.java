package com.geocomply.internal;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.geocomply.client.getMessage;
import com.geocomply.interfaces.ILogger;
import com.google.common.base.Ascii;
import com.plaid.internal.f;
import java.net.HttpURLConnection;
import java.security.cert.Certificate;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLSocketFactory;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jmrtd.lds.CVCAFile;

public abstract class onBluetoothPermissionNotGranted extends Observable {
    private static int BuildConfig = 0;
    private static char[] CancelReason = null;
    private static int ClientDeviceConfigListenerNotFoundException = 0;
    public static final String CustomFields = onBluetoothPermissionNotGranted.class.getSimpleName();
    public static final AtomicBoolean fromCode = new AtomicBoolean(false);
    private static byte[] get = null;
    private static boolean getCode = false;
    private static short[] getCustomFields = null;
    public static final AtomicBoolean getMessage = new AtomicBoolean(false);
    private static int keySet = 0;
    private static int put = 0;
    private static int remove = 1;
    private static boolean valueOf;
    private static int values;

    public static abstract class BuildConfig extends SSLSocketFactory {
        private Certificate values = null;
    }

    @SuppressLint({"StaticFieldLeak"})
    class getCode extends onLocationServicesDisabled<Object, Void, Object> {
        private static char[] BuildConfig = null;
        private static int getCode = 1;
        private static int valueOf;

        static {
            getCode();
            int i10 = getCode + 5;
            valueOf = i10 % 128;
            int i11 = i10 % 2;
        }

        private getCode() {
        }

        static void getCode() {
            BuildConfig = new char[]{'$', '^', 't', 'r', 'b', Matrix.MATRIX_TYPE_ZERO, 'j', 'o', 't', 243, 215, 173, 184, 225, 246, 247, 253, 244, 227, 224, 189, 190, 243, 215, 173, 184, 223, 245, 245, 230, 224, 244, 254, 257, 233, 219, 189, 190, 243, 215, 173, 184, 218, 244, 246, 249, 247, 228, 223, 189, 190, 243, 215, 173, 184, 225, 251, 242, 244, 244, 227, 239, 256, 246, 248, 238, 236, 235, 227, 245, 245, 221, 218, 189, 190, 243, 215, 173, 184, 225, 247, 242, 249, 254, 246, 245, 250, 251, 236, 237, 254, 247, 248, 254, 246, 230, 225, 189, 190, 243, 215, 173, 184, 204, 216, 222, 227};
        }

        public final void BuildConfig(Object obj) {
            boolean z10;
            int i10 = getCode + 93;
            valueOf = i10 % 128;
            int i11 = i10 % 2;
            super.BuildConfig(obj);
            onBluetoothPermissionNotGranted.valueOf(onBluetoothPermissionNotGranted.this);
            onBluetoothPermissionNotGranted.this.notifyObservers(obj);
            onBluetoothPermissionNotGranted.this.deleteObservers();
            int i12 = valueOf + 53;
            getCode = i12 % 128;
            if (i12 % 2 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                throw null;
            }
        }

        public final Object valueOf(Object... objArr) {
            int i10 = getCode + 93;
            valueOf = i10 % 128;
            int i11 = i10 % 2;
            Map map = objArr[1];
            isMyIpServiceRunning ismyipservicerunning = objArr[5];
            ILogger iLogger = objArr[6];
            HashMap<String, getMessage> hashMap = com.geocomply.core.values.values;
            String.valueOf(map);
            String.valueOf(ismyipservicerunning);
            Object values = onBluetoothPermissionNotGranted.this.values(onBluetoothPermissionNotGranted.getCode(objArr[0], map, objArr[2], objArr[3], objArr[4], iLogger), ismyipservicerunning, iLogger);
            int i12 = valueOf + 125;
            getCode = i12 % 128;
            int i13 = i12 % 2;
            return values;
        }

        /* synthetic */ getCode(onBluetoothPermissionNotGranted onbluetoothpermissionnotgranted, byte b10) {
            this();
        }
    }

    public static class values {
        private static char ClientDeviceConfigListenerNotFoundException = '省';
        private static int CustomFields = 0;
        private static long fromCode = 0;
        private static int keySet = 0;
        private static int remove = 1;
        private int BuildConfig = -1;
        private int CancelReason = -1;
        private boolean getCode = false;
        private GeoComplyClientBootBroadcastReceiver getMessage = null;
        private BuildConfig put = null;
        private Certificate valueOf = null;
        private int values = 0;

        static /* synthetic */ int BuildConfig(values values2) {
            int i10 = remove;
            int i11 = i10 + 11;
            keySet = i11 % 128;
            int i12 = i11 % 2;
            int i13 = values2.values;
            int i14 = i10 + 11;
            keySet = i14 % 128;
            int i15 = i14 % 2;
            return i13;
        }

        static /* synthetic */ int CancelReason(values values2) {
            int i10 = keySet + 63;
            int i11 = i10 % 128;
            remove = i11;
            boolean z10 = true;
            boolean z11 = i10 % 2 != 0;
            int i12 = values2.BuildConfig;
            if (!z11) {
                int i13 = 59 / 0;
            }
            int i14 = i11 + 19;
            keySet = i14 % 128;
            if (i14 % 2 != 0) {
                z10 = false;
            }
            if (z10) {
                return i12;
            }
            throw null;
        }

        static /* synthetic */ GeoComplyClientBootBroadcastReceiver fromCode(values values2) {
            int i10 = remove + 91;
            int i11 = i10 % 128;
            keySet = i11;
            int i12 = i10 % 2;
            GeoComplyClientBootBroadcastReceiver geoComplyClientBootBroadcastReceiver = values2.getMessage;
            int i13 = i11 + 25;
            remove = i13 % 128;
            int i14 = i13 % 2;
            return geoComplyClientBootBroadcastReceiver;
        }

        static /* synthetic */ boolean getCode(values values2) {
            int i10 = keySet + 33;
            int i11 = i10 % 128;
            remove = i11;
            int i12 = i10 % 2;
            boolean z10 = values2.getCode;
            int i13 = i11 + 19;
            keySet = i13 % 128;
            int i14 = i13 % 2;
            return z10;
        }

        static /* synthetic */ int put(values values2) {
            int i10 = keySet;
            int i11 = i10 + 105;
            remove = i11 % 128;
            int i12 = i11 % 2;
            int i13 = values2.CancelReason;
            int i14 = i10 + 119;
            remove = i14 % 128;
            if ((i14 % 2 == 0 ? 26 : '^') != 26) {
                return i13;
            }
            int i15 = 42 / 0;
            return i13;
        }

        static /* synthetic */ Certificate valueOf(values values2) {
            int i10 = keySet;
            int i11 = i10 + 3;
            remove = i11 % 128;
            int i12 = i11 % 2;
            Certificate certificate = values2.valueOf;
            int i13 = i10 + 45;
            remove = i13 % 128;
            int i14 = i13 % 2;
            return certificate;
        }

        static /* synthetic */ BuildConfig values(values values2) {
            int i10 = keySet + 117;
            int i11 = i10 % 128;
            remove = i11;
            int i12 = i10 % 2;
            BuildConfig buildConfig = values2.put;
            int i13 = i11 + 111;
            keySet = i13 % 128;
            int i14 = i13 % 2;
            return buildConfig;
        }

        @NonNull
        public final String toString() {
            char c10;
            Locale locale = com.geocomply.core.values.getCode;
            Object[] objArr = new Object[1];
            getCode((char) (38418 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), "텀塸ኊ얖", "\u0000\u0000\u0000\u0000", "䋭」惘㠌쬾?낹ꬠ촀첀䍝⼑悾덵똎ㅭ잢﹅ꊘ褻９?埔Ꮘ佯Γ镤쭥꠫⫑ᣫ𱘤ⴌ度鸩뙦ꦺ狴齧៤㵃禝⺞폴뵚즚엛暺ϝ㾦馼쮺獣잳貼꞉?폎ᎍ眛⡘넧綿襷蒠녨匿꺓䏸蚲쩊銒寋筩畓䳟氘傼ଙ셺෾", TextUtils.indexOf("", '0') + 1, objArr);
            String intern = ((String) objArr[0]).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.valueOf);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.put);
            String format = String.format(locale, intern, new Object[]{Integer.valueOf(this.BuildConfig), Integer.valueOf(this.CancelReason), Boolean.valueOf(this.getCode), sb2.toString(), sb3.toString()});
            int i10 = keySet + 73;
            remove = i10 % 128;
            if (i10 % 2 == 0) {
                c10 = '[';
            } else {
                c10 = 31;
            }
            if (c10 != '[') {
                return format;
            }
            throw null;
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
        private static void getCode(char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, java.lang.Object[] r13) {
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
                long r6 = fromCode     // Catch:{ all -> 0x0085 }
                long r4 = r4 ^ r6
                int r2 = CustomFields     // Catch:{ all -> 0x0085 }
                long r6 = (long) r2     // Catch:{ all -> 0x0085 }
                long r4 = r4 ^ r6
                char r2 = ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x0085 }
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
            throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onBluetoothPermissionNotGranted.values.getCode(char, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Object[]):void");
        }

        public final values BuildConfig(GeoComplyClientBootBroadcastReceiver geoComplyClientBootBroadcastReceiver) {
            int i10 = remove + 81;
            int i11 = i10 % 128;
            keySet = i11;
            int i12 = i10 % 2;
            this.getMessage = geoComplyClientBootBroadcastReceiver;
            int i13 = i11 + 5;
            remove = i13 % 128;
            if (!(i13 % 2 == 0)) {
                return this;
            }
            throw null;
        }

        public final values CancelReason(int i10) {
            int i11 = remove + 99;
            int i12 = i11 % 128;
            keySet = i12;
            if ((i11 % 2 != 0 ? '1' : 'E') != '1') {
                if (i10 >= 0) {
                    this.BuildConfig = i10;
                    int i13 = i12 + 101;
                    remove = i13 % 128;
                    int i14 = i13 % 2;
                }
                return this;
            }
            throw null;
        }

        public final values values(int i10) {
            int i11 = remove + 109;
            int i12 = i11 % 128;
            keySet = i12;
            if (i11 % 2 == 0) {
                if ((i10 >= 0 ? '?' : 8) == '?') {
                    this.CancelReason = i10;
                }
                int i13 = i12 + 73;
                remove = i13 % 128;
                int i14 = i13 % 2;
                return this;
            }
            throw null;
        }

        public final values CancelReason(BuildConfig buildConfig) {
            int i10 = keySet + 41;
            int i11 = i10 % 128;
            remove = i11;
            if (!(i10 % 2 == 0)) {
                this.put = buildConfig;
            } else {
                this.put = buildConfig;
                int i12 = 49 / 0;
            }
            int i13 = i11 + 41;
            keySet = i13 % 128;
            int i14 = i13 % 2;
            return this;
        }

        public final values values() {
            int i10 = keySet;
            int i11 = i10 + 87;
            remove = i11 % 128;
            int i12 = i11 % 2;
            this.getCode = false;
            int i13 = i10 + 53;
            remove = i13 % 128;
            int i14 = i13 % 2;
            return this;
        }
    }

    static {
        getCode();
        int i10 = remove + 39;
        keySet = i10 % 128;
        int i11 = i10 % 2;
    }

    public onBluetoothPermissionNotGranted() {
    }

    private static void CancelReason(short s10, int i10, int i11, int i12, byte b10, Object[] objArr) {
        boolean z10;
        String obj;
        int i13;
        synchronized (stopWorkContinuation.CancelReason) {
            StringBuilder sb2 = new StringBuilder();
            int i14 = put;
            int i15 = i10 + i14;
            if (i15 == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                byte[] bArr = get;
                if (bArr != null) {
                    i15 = (byte) (bArr[values + i12] + i14);
                } else {
                    i15 = (short) (getCustomFields[values + i12] + i14);
                }
            }
            if (i15 > 0) {
                int i16 = ((i12 + i15) - 2) + values;
                if (z10) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                stopWorkContinuation.valueOf = i16 + i13;
                char c10 = (char) (i11 + ClientDeviceConfigListenerNotFoundException);
                stopWorkContinuation.getCode = c10;
                sb2.append(c10);
                stopWorkContinuation.values = stopWorkContinuation.getCode;
                stopWorkContinuation.BuildConfig = 1;
                while (stopWorkContinuation.BuildConfig < i15) {
                    byte[] bArr2 = get;
                    if (bArr2 != null) {
                        int i17 = stopWorkContinuation.valueOf;
                        stopWorkContinuation.valueOf = i17 - 1;
                        stopWorkContinuation.getCode = (char) (stopWorkContinuation.values + (((byte) (bArr2[i17] + s10)) ^ b10));
                    } else {
                        short[] sArr = getCustomFields;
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

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x004f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0050, code lost:
        r9 = r0;
        r1 = null;
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0055, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0056, code lost:
        r9 = r0;
        r1 = null;
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x005b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005c, code lost:
        r9 = r0;
        r1 = null;
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0061, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x056b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x056c, code lost:
        r9 = r0;
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x056e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x056f, code lost:
        r9 = r0;
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0062, code lost:
        r8 = r0;
        r1 = null;
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x0572, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x0573, code lost:
        r9 = r0;
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x0576, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x0577, code lost:
        r8 = r0;
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x057a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x057b, code lost:
        r9 = r0;
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x057e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x057f, code lost:
        r1 = r0;
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0067, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0068, code lost:
        r9 = r0;
        r1 = null;
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0654, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x0655, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:?, code lost:
        r2 = r1.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x065a, code lost:
        if (r2 != null) goto L_0x065c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x065c, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x065d, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x072e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x072f, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:?, code lost:
        r2 = r1.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x0734, code lost:
        if (r2 != null) goto L_0x0736;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x0736, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x0737, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:0x0804, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x0805, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:?, code lost:
        r2 = r1.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x080a, code lost:
        if (r2 != null) goto L_0x080c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x080c, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x080d, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:0x08d8, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x08d9, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:?, code lost:
        r2 = r1.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x08de, code lost:
        if (r2 != null) goto L_0x08e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:273:0x08e0, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x08e1, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:275:0x08e2, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:287:0x0959, code lost:
        if ((r1 instanceof javax.net.ssl.HttpsURLConnection) != false) goto L_0x095b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x095b, code lost:
        r11 = 'V';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:289:0x095e, code lost:
        r11 = 22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x0962, code lost:
        if (r11 != 22) goto L_0x0964;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x0992, code lost:
        if (((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.graphics.drawable.Drawable.resolveOpacity(0, 0) + 44, 8571 - (android.view.ViewConfiguration.getWindowTouchSlop() >> 8), (char) ((android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 33511))).isInstance(((javax.net.ssl.HttpsURLConnection) r1).getSSLSocketFactory()) != false) goto L_0x0994;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x0994, code lost:
        r11 = com.geocomply.interfaces.ILogger.Level.INFO;
        r12 = new java.lang.StringBuilder();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:295:0x09a8, code lost:
        r23 = "valueOf";
        r29 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:?, code lost:
        r3 = new java.lang.Object[1];
        getCode((int[]) null, (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 127, (java.lang.String) null, "¤£", r3);
        r12.append(((java.lang.String) r3[0]).intern());
        r12.append(r9.getMessage());
        r15 = new java.lang.Object[1];
        getCode((int[]) null, 126 - android.view.MotionEvent.axisFromString(""), (java.lang.String) null, "¦¥¤", r15);
        r12.append(((java.lang.String) r15[0]).intern());
        r3 = r12.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:?, code lost:
        r12 = new java.lang.Object[4];
        r12[3] = r3;
        r12[2] = r10;
        r12[1] = r11;
        r12[0] = r2;
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(62 - android.widget.ExpandableListView.getPackedPositionType(0), (android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 11026, (char) ((android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 30574))).getMethod("values", new java.lang.Class[]{r4, com.geocomply.interfaces.ILogger.Level.class, r13, r6}).invoke((java.lang.Object) null, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:?, code lost:
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(44 - android.view.Gravity.getAbsoluteGravity(0, 0), 8571 - android.view.View.resolveSize(0, 0), (char) (33511 - android.view.MotionEvent.axisFromString("")))).getMethod("getCode", (java.lang.Class[]) null).invoke((java.lang.Object) null, (java.lang.Object[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:316:0x0a65, code lost:
        r23 = "valueOf";
        r29 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:318:?, code lost:
        r1.disconnect();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:319:0x0a6e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:320:0x0a6f, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:322:?, code lost:
        r3 = new java.lang.Object[1];
        CancelReason((short) (28 - android.text.TextUtils.indexOf("", "", 0, 0)), android.os.Process.getGidForName("") - 44, (android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16) - 628233258, -569206085 - (android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (byte) (-1 - android.text.TextUtils.indexOf("", '0')), r3);
        r2 = ((java.lang.String) r3[0]).intern();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:325:?, code lost:
        r7 = new java.lang.Object[5];
        r7[4] = r1.getMessage();
        r7[3] = r2;
        r7[2] = java.lang.Boolean.FALSE;
        r7[1] = r9;
        r7[0] = r34;
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 61, 11027 - android.widget.ExpandableListView.getPackedPositionGroup(0), (char) (30574 - (android.view.ViewConfiguration.getDoubleTapTimeout() >> 16)))).getMethod(r23, new java.lang.Class[]{r4, java.lang.Exception.class, java.lang.Boolean.TYPE, r6, r6}).invoke((java.lang.Object) null, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:326:0x0b05, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:327:0x0b06, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:329:?, code lost:
        r2 = r1.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:330:0x0b0b, code lost:
        if (r2 != null) goto L_0x0b0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:331:0x0b0d, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:332:0x0b0e, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:333:0x0b0f, code lost:
        r29 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x025a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x025b, code lost:
        r10 = r0;
        r13 = r10.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0260, code lost:
        if (r13 != null) goto L_0x0262;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0262, code lost:
        throw r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0263, code lost:
        throw r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0264, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0265, code lost:
        r10 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:?, code lost:
        r13 = new java.lang.StringBuilder();
        r7 = new java.lang.Object[1];
        getCode((int[]) null, android.view.Gravity.getAbsoluteGravity(0, 0) + 127, (java.lang.String) null, "", r7);
        r13.append(((java.lang.String) r7[0]).intern());
        r13.append(com.geocomply.internal.onBluetoothPermissionNotGranted.values.valueOf(r33).toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        r14 = new java.lang.Object[5];
        r14[4] = r13.toString();
        r14[3] = "";
        r14[2] = java.lang.Boolean.FALSE;
        r14[1] = r10;
        r14[0] = r2;
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(61 - ((byte) android.view.KeyEvent.getModifierMetaStateMask()), 11026 - (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (30574 - (android.view.ViewConfiguration.getTouchSlop() >> 8)))).getMethod("valueOf", new java.lang.Class[]{r4, java.lang.Exception.class, java.lang.Boolean.TYPE, r6, r6}).invoke((java.lang.Object) null, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x02ea, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x004a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02eb, code lost:
        r1 = r0;
        r7 = r1.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02f0, code lost:
        if (r7 != null) goto L_0x02f2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x02f2, code lost:
        throw r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x02f3, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x004b, code lost:
        r1 = r0;
        r7 = null;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:192:0x0589, B:195:0x05ce, B:216:0x06a5, B:237:0x077f, B:258:0x0854] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x057e A[ExcHandler: all (r0v24 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:1:0x0031] */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x0957 A[SYNTHETIC, Splitter:B:285:0x0957] */
    /* JADX WARNING: Removed duplicated region for block: B:333:0x0b0f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x004a A[ExcHandler: all (r0v49 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:5:0x0043] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static java.net.HttpURLConnection getCode(java.lang.String r29, java.util.Map<java.lang.String, java.lang.String> r30, java.lang.Object r31, java.lang.String r32, com.geocomply.internal.onBluetoothPermissionNotGranted.values r33, com.geocomply.interfaces.ILogger r34) {
        /*
            r1 = r31
            r2 = r34
            java.lang.String r3 = "valueOf"
            java.lang.Class<com.geocomply.interfaces.ILogger> r4 = com.geocomply.interfaces.ILogger.class
            java.lang.String r5 = "values"
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r7 = 0
            android.view.Gravity.getAbsoluteGravity(r7, r7)
            android.view.KeyEvent.getDeadChar(r7, r7)
            java.lang.String r8 = ""
            android.text.TextUtils.indexOf(r8, r8, r7)
            android.view.View.resolveSizeAndState(r7, r7, r7)
            android.view.KeyEvent.getMaxKeyCode()
            android.view.ViewConfiguration.getFadingEdgeLength()
            java.util.concurrent.atomic.AtomicBoolean r9 = getMessage
            r9.set(r7)
            java.util.concurrent.atomic.AtomicBoolean r9 = fromCode
            r9.set(r7)
            r14 = 0
            r16 = 2
            r11 = 0
            r12 = 1
            android.net.Uri r19 = android.net.Uri.parse(r29)     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            boolean r13 = r1 instanceof java.lang.String     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            if (r13 == 0) goto L_0x006d
            int r13 = remove
            int r13 = r13 + 117
            int r10 = r13 % 128
            keySet = r10
            int r13 = r13 % 2
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r9 = r1
            r1 = r29
            goto L_0x012c
        L_0x004a:
            r0 = move-exception
            r1 = r0
            r7 = r11
            goto L_0x0b68
        L_0x004f:
            r0 = move-exception
            r9 = r0
            r1 = r11
            r7 = r1
            goto L_0x0587
        L_0x0055:
            r0 = move-exception
            r9 = r0
            r1 = r11
            r7 = r1
            goto L_0x0662
        L_0x005b:
            r0 = move-exception
            r9 = r0
            r1 = r11
            r7 = r1
            goto L_0x073c
        L_0x0061:
            r0 = move-exception
            r8 = r0
            r1 = r11
            r7 = r1
            goto L_0x0812
        L_0x0067:
            r0 = move-exception
            r9 = r0
            r1 = r11
            r7 = r1
            goto L_0x08e9
        L_0x006d:
            boolean r10 = r1 instanceof java.util.Map     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            if (r10 == 0) goto L_0x0074
            r10 = 86
            goto L_0x0076
        L_0x0074:
            r10 = 96
        L_0x0076:
            r13 = 96
            if (r10 == r13) goto L_0x0128
            int r10 = keySet
            int r10 = r10 + 103
            int r13 = r10 % 128
            remove = r13
            int r10 = r10 % 2
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            boolean r10 = r1.isEmpty()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            if (r10 != 0) goto L_0x0128
            android.net.Uri$Builder r10 = new android.net.Uri$Builder     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r10.<init>()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.util.Set r1 = r1.entrySet()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
        L_0x0099:
            boolean r13 = r1.hasNext()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            if (r13 == 0) goto L_0x00b7
            java.lang.Object r13 = r1.next()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.Object r21 = r13.getKey()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r9 = r21
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.Object r13 = r13.getValue()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r10.appendQueryParameter(r9, r13)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            goto L_0x0099
        L_0x00b7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r1.<init>()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r9 = r29
            r1.append(r9)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.String r9 = r19.getQuery()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            if (r9 != 0) goto L_0x0103
            int r9 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            int r9 = r9 >> 16
            int r9 = 60 - r9
            short r9 = (short) r9     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            int r13 = android.view.View.resolveSize(r7, r7)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            int r24 = -108 - r13
            r13 = -628233264(0xffffffffda8debd0, float:-1.99736252E16)
            int r21 = android.text.TextUtils.indexOf(r8, r8, r7)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            int r25 = r21 + r13
            r13 = -569206116(0xffffffffde129a9c, float:-2.64098185E18)
            long r26 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            int r21 = (r26 > r14 ? 1 : (r26 == r14 ? 0 : -1))
            int r26 = r21 + r13
            int r13 = android.graphics.Color.red(r7)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            byte r13 = (byte) r13     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r23 = r9
            r27 = r13
            r28 = r14
            CancelReason(r23, r24, r25, r26, r27, r28)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r9 = r14[r7]     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
        L_0x00fe:
            java.lang.String r9 = r9.intern()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            goto L_0x0115
        L_0x0103:
            int r9 = android.view.View.MeasureSpec.getSize(r7)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            int r9 = 127 - r9
            java.lang.String r13 = ""
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            getCode(r11, r9, r11, r13, r14)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r9 = r14[r7]     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            goto L_0x00fe
        L_0x0115:
            r1.append(r9)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            android.net.Uri r9 = r10.build()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.String r9 = r9.getEncodedQuery()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r1.append(r9)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.String r1 = r1.toString()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            goto L_0x012b
        L_0x0128:
            r9 = r29
            r1 = r9
        L_0x012b:
            r9 = r11
        L_0x012c:
            java.net.URL r10 = new java.net.URL     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            r10.<init>(r1)     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            java.lang.String r1 = r19.getScheme()     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            r13 = 48
            int r14 = android.text.TextUtils.indexOf(r8, r13)     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            int r13 = 126 - r14
            java.lang.String r14 = ""
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            getCode(r11, r13, r11, r14, r15)     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            r13 = r15[r7]     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            java.lang.String r13 = r13.intern()     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            boolean r13 = r1.equals(r13)     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            if (r13 == 0) goto L_0x0160
            java.net.URLConnection r1 = r10.openConnection()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.Object r1 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r1)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.net.URLConnection r1 = (java.net.URLConnection) r1     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            goto L_0x02f5
        L_0x0160:
            int r13 = android.view.KeyEvent.getDeadChar(r7, r7)     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            int r13 = r13 + -33
            short r13 = (short) r13     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            int r14 = android.view.View.MeasureSpec.getMode(r7)     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            int r24 = r14 + -104
            r14 = -628233223(0xffffffffda8debf9, float:-1.99737132E16)
            int r15 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            int r15 = r15 >> 16
            int r25 = r14 - r15
            r14 = -569206120(0xffffffffde129a98, float:-2.64098075E18)
            int r15 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            int r15 = r15 >> 16
            int r26 = r15 + r14
            int r14 = android.graphics.Color.argb(r7, r7, r7, r7)     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            byte r14 = (byte) r14     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            r23 = r13
            r27 = r14
            r28 = r15
            CancelReason(r23, r24, r25, r26, r27, r28)     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            r13 = r15[r7]     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            java.lang.String r13 = r13.intern()     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            boolean r1 = r1.equals(r13)     // Catch:{ GeoComplyClientException -> 0x08e5, SSLHandshakeException -> 0x080e, SSLException -> 0x0738, IOException -> 0x065e, Exception -> 0x0583, all -> 0x057e }
            if (r1 == 0) goto L_0x02f4
            java.net.URLConnection r1 = r10.openConnection()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.Object r1 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r1)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.net.URLConnection r1 = (java.net.URLConnection) r1     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            org.apache.http.conn.ssl.StrictHostnameVerifier r10 = new org.apache.http.conn.ssl.StrictHostnameVerifier     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r10.<init>()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r1.setHostnameVerifier(r10)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            if (r33 != 0) goto L_0x01ba
            r10 = 36
            goto L_0x01bc
        L_0x01ba:
            r10 = 47
        L_0x01bc:
            r13 = 47
            if (r10 == r13) goto L_0x01cb
            javax.net.SocketFactory r10 = javax.net.ssl.SSLSocketFactory.getDefault()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            javax.net.ssl.SSLSocketFactory r10 = (javax.net.ssl.SSLSocketFactory) r10     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r1.setSSLSocketFactory(r10)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            goto L_0x02f5
        L_0x01cb:
            com.geocomply.internal.onBluetoothPermissionNotGranted$BuildConfig r10 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.values((com.geocomply.internal.onBluetoothPermissionNotGranted.values) r33)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            if (r10 == 0) goto L_0x01da
            com.geocomply.internal.onBluetoothPermissionNotGranted$BuildConfig r10 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.values((com.geocomply.internal.onBluetoothPermissionNotGranted.values) r33)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r1.setSSLSocketFactory(r10)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            goto L_0x02f5
        L_0x01da:
            java.security.cert.Certificate r10 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.valueOf(r33)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            if (r10 == 0) goto L_0x01e3
            r10 = 76
            goto L_0x01e5
        L_0x01e3:
            r10 = 95
        L_0x01e5:
            r13 = 76
            if (r10 == r13) goto L_0x01eb
            goto L_0x02e0
        L_0x01eb:
            java.lang.String r10 = java.security.KeyStore.getDefaultType()     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            java.security.KeyStore r10 = java.security.KeyStore.getInstance(r10)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            r10.load(r11, r11)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            int r13 = android.text.TextUtils.getOffsetAfter(r8, r7)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            int r13 = 127 - r13
            java.lang.String r14 = ""
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            getCode(r11, r13, r11, r14, r15)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            r13 = r15[r7]     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            java.lang.String r13 = r13.intern()     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            java.security.cert.Certificate r14 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.valueOf(r33)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            r10.setCertificateEntry(r13, r14)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            java.lang.String r13 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            javax.net.ssl.TrustManagerFactory r13 = javax.net.ssl.TrustManagerFactory.getInstance(r13)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            r13.init(r10)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            r10 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r8, r10, r7)     // Catch:{ all -> 0x025a }
            int r14 = r14 + 63
            r23 = 0
            int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r23)     // Catch:{ all -> 0x025a }
            int r10 = r10 + 11027
            int r15 = android.view.KeyEvent.normalizeMetaState(r7)     // Catch:{ all -> 0x025a }
            int r15 = r15 + 30574
            char r15 = (char) r15     // Catch:{ all -> 0x025a }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r14, r10, r15)     // Catch:{ all -> 0x025a }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x025a }
            java.lang.String r14 = "showAppUsageSettings"
            java.lang.reflect.Method r10 = r10.getMethod(r14, r11)     // Catch:{ all -> 0x025a }
            java.lang.Object r10 = r10.invoke(r11, r11)     // Catch:{ all -> 0x025a }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x025a }
            javax.net.ssl.SSLContext r10 = javax.net.ssl.SSLContext.getInstance(r10)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            javax.net.ssl.TrustManager[] r13 = r13.getTrustManagers()     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            r10.init(r11, r13, r11)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            javax.net.ssl.SSLSocketFactory r10 = r10.getSocketFactory()     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            r1.setSSLSocketFactory(r10)     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            goto L_0x02f5
        L_0x025a:
            r0 = move-exception
            r10 = r0
            java.lang.Throwable r13 = r10.getCause()     // Catch:{ Exception -> 0x0264, all -> 0x004a }
            if (r13 == 0) goto L_0x0263
            throw r13     // Catch:{ Exception -> 0x0264, all -> 0x004a }
        L_0x0263:
            throw r10     // Catch:{ Exception -> 0x0264, all -> 0x004a }
        L_0x0264:
            r0 = move-exception
            r10 = r0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r13.<init>()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            int r14 = android.view.Gravity.getAbsoluteGravity(r7, r7)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            int r14 = r14 + 127
            java.lang.String r15 = ""
            java.lang.Object[] r7 = new java.lang.Object[r12]     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            getCode(r11, r14, r11, r15, r7)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r14 = 0
            r7 = r7[r14]     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.String r7 = r7.intern()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r13.append(r7)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.security.cert.Certificate r7 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.valueOf(r33)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.String r7 = r7.toString()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r13.append(r7)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            java.lang.String r7 = r13.toString()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r13 = 5
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x02ea }
            r13 = 4
            r14[r13] = r7     // Catch:{ all -> 0x02ea }
            r7 = 3
            r14[r7] = r8     // Catch:{ all -> 0x02ea }
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x02ea }
            r14[r16] = r7     // Catch:{ all -> 0x02ea }
            r14[r12] = r10     // Catch:{ all -> 0x02ea }
            r7 = 0
            r14[r7] = r2     // Catch:{ all -> 0x02ea }
            int r10 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x02ea }
            byte r10 = (byte) r10     // Catch:{ all -> 0x02ea }
            int r10 = 61 - r10
            long r23 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)     // Catch:{ all -> 0x02ea }
            r25 = 0
            int r7 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
            int r7 = 11026 - r7
            int r13 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x02ea }
            int r13 = r13 >> 8
            int r13 = 30574 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x02ea }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r10, r7, r13)     // Catch:{ all -> 0x02ea }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x02ea }
            r10 = 5
            java.lang.Class[] r13 = new java.lang.Class[r10]     // Catch:{ all -> 0x02ea }
            r10 = 0
            r13[r10] = r4     // Catch:{ all -> 0x02ea }
            java.lang.Class<java.lang.Exception> r10 = java.lang.Exception.class
            r13[r12] = r10     // Catch:{ all -> 0x02ea }
            java.lang.Class r10 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x02ea }
            r13[r16] = r10     // Catch:{ all -> 0x02ea }
            r10 = 3
            r13[r10] = r6     // Catch:{ all -> 0x02ea }
            r10 = 4
            r13[r10] = r6     // Catch:{ all -> 0x02ea }
            java.lang.reflect.Method r7 = r7.getMethod(r3, r13)     // Catch:{ all -> 0x02ea }
            r7.invoke(r11, r14)     // Catch:{ all -> 0x02ea }
        L_0x02e0:
            javax.net.SocketFactory r7 = javax.net.ssl.SSLSocketFactory.getDefault()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            javax.net.ssl.SSLSocketFactory r7 = (javax.net.ssl.SSLSocketFactory) r7     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            r1.setSSLSocketFactory(r7)     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            goto L_0x02f5
        L_0x02ea:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r7 = r1.getCause()     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
            if (r7 == 0) goto L_0x02f3
            throw r7     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
        L_0x02f3:
            throw r1     // Catch:{ GeoComplyClientException -> 0x0067, SSLHandshakeException -> 0x0061, SSLException -> 0x005b, IOException -> 0x0055, Exception -> 0x004f, all -> 0x004a }
        L_0x02f4:
            r1 = r11
        L_0x02f5:
            if (r33 != 0) goto L_0x02fa
            r7 = 12
            goto L_0x02fc
        L_0x02fa:
            r7 = 20
        L_0x02fc:
            r10 = 12
            if (r7 == r10) goto L_0x0357
            boolean r7 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.getCode(r33)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            r1.setUseCaches(r7)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            int r7 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.BuildConfig((com.geocomply.internal.onBluetoothPermissionNotGranted.values) r33)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            r1.setChunkedStreamingMode(r7)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            int r7 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.CancelReason((com.geocomply.internal.onBluetoothPermissionNotGranted.values) r33)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            r10 = -1
            if (r7 == r10) goto L_0x0326
            int r7 = keySet
            int r7 = r7 + 73
            int r10 = r7 % 128
            remove = r10
            int r7 = r7 % 2
            int r7 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.CancelReason((com.geocomply.internal.onBluetoothPermissionNotGranted.values) r33)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            r1.setReadTimeout(r7)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
        L_0x0326:
            int r7 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.put(r33)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            r10 = -1
            if (r7 == r10) goto L_0x0330
            r7 = 84
            goto L_0x0332
        L_0x0330:
            r7 = 14
        L_0x0332:
            r10 = 14
            if (r7 == r10) goto L_0x036b
            int r7 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.put(r33)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            r1.setConnectTimeout(r7)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            goto L_0x036b
        L_0x033e:
            r0 = move-exception
            r9 = r0
            r7 = r11
            goto L_0x0587
        L_0x0343:
            r0 = move-exception
            r9 = r0
            r7 = r11
            goto L_0x0662
        L_0x0348:
            r0 = move-exception
            r9 = r0
            r7 = r11
            goto L_0x073c
        L_0x034d:
            r0 = move-exception
            r8 = r0
            r7 = r11
            goto L_0x0812
        L_0x0352:
            r0 = move-exception
            r9 = r0
            r7 = r11
            goto L_0x08e9
        L_0x0357:
            int r7 = keySet
            int r7 = r7 + 111
            int r10 = r7 % 128
            remove = r10
            int r7 = r7 % 2
            if (r7 != 0) goto L_0x0367
            r1.setUseCaches(r12)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            goto L_0x036b
        L_0x0367:
            r7 = 0
            r1.setUseCaches(r7)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
        L_0x036b:
            r7 = r32
            r1.setRequestMethod(r7)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r7 = r7 >> 24
            int r7 = r7 + 61
            short r7 = (short) r7     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r13 = 0
            int r10 = android.widget.ExpandableListView.getPackedPositionType(r13)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r24 = r10 + -99
            r10 = -628233228(0xffffffffda8debf4, float:-1.99737025E16)
            r13 = 0
            float r14 = android.util.TypedValue.complexToFloat(r13)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            int r25 = r14 + r10
            r10 = -569206116(0xffffffffde129a9c, float:-2.64098185E18)
            int r14 = android.view.KeyEvent.keyCodeFromString(r8)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r26 = r14 + r10
            int r10 = android.graphics.Color.green(r13)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            byte r10 = (byte) r10     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r23 = r7
            r27 = r10
            r28 = r13
            CancelReason(r23, r24, r25, r26, r27, r28)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r7 = 0
            r10 = r13[r7]     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.String r10 = r10.intern()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r13 = android.text.TextUtils.indexOf(r8, r8, r7)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r13 = r13 + -99
            short r13 = (short) r13     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r14 = 48
            int r15 = android.text.TextUtils.lastIndexOf(r8, r14, r7)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r24 = -105 - r15
            r14 = -628233228(0xffffffffda8debf4, float:-1.99737025E16)
            int r15 = android.text.TextUtils.indexOf(r8, r8, r7, r7)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r25 = r14 - r15
            r14 = -569206107(0xffffffffde129aa5, float:-2.64098432E18)
            int r15 = android.text.TextUtils.indexOf(r8, r8, r7)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r26 = r14 - r15
            int r14 = android.view.View.MeasureSpec.getMode(r7)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            byte r7 = (byte) r14     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r23 = r13
            r27 = r7
            r28 = r14
            CancelReason(r23, r24, r25, r26, r27, r28)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r7 = 0
            r13 = r14[r7]     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.String r13 = r13.intern()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r1.setRequestProperty(r10, r13)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r10 = android.graphics.Color.red(r7)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r10 = r10 + -33
            short r10 = (short) r10     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            float r13 = android.media.AudioTrack.getMaxVolume()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r14 = 0
            int r13 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            int r24 = -94 - r13
            r13 = -628233262(0xffffffffda8debd2, float:-1.99736294E16)
            int r14 = android.text.TextUtils.getOffsetBefore(r8, r7)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r25 = r14 + r13
            r7 = -569206103(0xffffffffde129aa9, float:-2.64098542E18)
            int r13 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r13 = r13 >> 16
            int r26 = r7 - r13
            long r13 = android.os.SystemClock.elapsedRealtime()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r27 = 0
            int r7 = (r13 > r27 ? 1 : (r13 == r27 ? 0 : -1))
            int r7 = r7 + -1
            byte r7 = (byte) r7     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r23 = r10
            r27 = r7
            r28 = r13
            CancelReason(r23, r24, r25, r26, r27, r28)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r7 = 0
            r10 = r13[r7]     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.String r7 = r10.intern()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r10 = android.view.KeyEvent.keyCodeFromString(r8)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r10 = -47 - r10
            short r10 = (short) r10     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r13 = android.os.Process.getGidForName(r8)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r24 = -105 - r13
            r13 = -628233242(0xffffffffda8debe6, float:-1.99736724E16)
            r14 = 0
            int r15 = android.graphics.Color.alpha(r14)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r25 = r15 + r13
            r13 = -569206090(0xffffffffde129ab6, float:-2.640989E18)
            int r14 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r14 = r14 >> 16
            int r26 = r13 - r14
            int r13 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r13 = r13 >> 16
            byte r13 = (byte) r13     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r23 = r10
            r27 = r13
            r28 = r14
            CancelReason(r23, r24, r25, r26, r27, r28)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r10 = 0
            r13 = r14[r10]     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.String r10 = r13.intern()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r1.setRequestProperty(r7, r10)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            if (r30 == 0) goto L_0x0496
            java.util.Set r7 = r30.entrySet()     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
        L_0x047a:
            boolean r10 = r7.hasNext()     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            if (r10 == 0) goto L_0x0496
            java.lang.Object r10 = r7.next()     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            java.lang.Object r13 = r10.getKey()     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            java.lang.Object r10 = r10.getValue()     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            r1.setRequestProperty(r13, r10)     // Catch:{ GeoComplyClientException -> 0x0352, SSLHandshakeException -> 0x034d, SSLException -> 0x0348, IOException -> 0x0343, Exception -> 0x033e, all -> 0x004a }
            goto L_0x047a
        L_0x0496:
            if (r9 == 0) goto L_0x052f
            r1.setDoOutput(r12)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.io.OutputStreamWriter r7 = new java.io.OutputStreamWriter     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.io.OutputStream r10 = r1.getOutputStream()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r13 = 0
            int r14 = android.view.View.getDefaultSize(r13, r13)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r14 = r14 + -47
            short r14 = (short) r14     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r15 = android.text.TextUtils.getOffsetBefore(r8, r13)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r24 = -104 - r15
            r15 = -628233243(0xffffffffda8debe5, float:-1.99736702E16)
            r11 = 48
            int r19 = android.text.TextUtils.indexOf(r8, r11)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r25 = r15 - r19
            r11 = -569206090(0xffffffffde129ab6, float:-2.640989E18)
            int r15 = android.text.TextUtils.indexOf(r8, r8, r13, r13)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            int r26 = r15 + r11
            int r11 = android.text.TextUtils.getTrimmedLength(r8)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            byte r11 = (byte) r11     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r23 = r14
            r27 = r11
            r28 = r13
            CancelReason(r23, r24, r25, r26, r27, r28)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r11 = 0
            r13 = r13[r11]     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            java.lang.String r11 = r13.intern()     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            r7.<init>(r10, r11)     // Catch:{ GeoComplyClientException -> 0x057a, SSLHandshakeException -> 0x0576, SSLException -> 0x0572, IOException -> 0x056e, Exception -> 0x056b, all -> 0x057e }
            if (r33 == 0) goto L_0x0514
            com.geocomply.internal.GeoComplyClientBootBroadcastReceiver r10 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.fromCode(r33)     // Catch:{ GeoComplyClientException -> 0x052b, SSLHandshakeException -> 0x0527, SSLException -> 0x0523, IOException -> 0x051f, Exception -> 0x051b }
            if (r10 == 0) goto L_0x04ea
            r10 = 15
            goto L_0x04eb
        L_0x04ea:
            r10 = 0
        L_0x04eb:
            r11 = 15
            if (r10 == r11) goto L_0x04f0
            goto L_0x0514
        L_0x04f0:
            int r10 = remove
            int r10 = r10 + 111
            int r11 = r10 % 128
            keySet = r11
            int r10 = r10 % 2
            if (r10 == 0) goto L_0x04fe
            r10 = 1
            goto L_0x04ff
        L_0x04fe:
            r10 = 0
        L_0x04ff:
            if (r10 == 0) goto L_0x050d
            com.geocomply.internal.GeoComplyClientBootBroadcastReceiver r10 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.fromCode(r33)     // Catch:{ GeoComplyClientException -> 0x052b, SSLHandshakeException -> 0x0527, SSLException -> 0x0523, IOException -> 0x051f, Exception -> 0x051b }
            r10.values(r1, r2)     // Catch:{ GeoComplyClientException -> 0x052b, SSLHandshakeException -> 0x0527, SSLException -> 0x0523, IOException -> 0x051f, Exception -> 0x051b }
            r10 = 83
            r11 = 0
            int r10 = r10 / r11
            goto L_0x0514
        L_0x050d:
            com.geocomply.internal.GeoComplyClientBootBroadcastReceiver r10 = com.geocomply.internal.onBluetoothPermissionNotGranted.values.fromCode(r33)     // Catch:{ GeoComplyClientException -> 0x052b, SSLHandshakeException -> 0x0527, SSLException -> 0x0523, IOException -> 0x051f, Exception -> 0x051b }
            r10.values(r1, r2)     // Catch:{ GeoComplyClientException -> 0x052b, SSLHandshakeException -> 0x0527, SSLException -> 0x0523, IOException -> 0x051f, Exception -> 0x051b }
        L_0x0514:
            r7.write(r9)     // Catch:{ GeoComplyClientException -> 0x052b, SSLHandshakeException -> 0x0527, SSLException -> 0x0523, IOException -> 0x051f, Exception -> 0x051b }
            r7.flush()     // Catch:{ GeoComplyClientException -> 0x052b, SSLHandshakeException -> 0x0527, SSLException -> 0x0523, IOException -> 0x051f, Exception -> 0x051b }
            goto L_0x0530
        L_0x051b:
            r0 = move-exception
            r9 = r0
            goto L_0x0587
        L_0x051f:
            r0 = move-exception
            r9 = r0
            goto L_0x0662
        L_0x0523:
            r0 = move-exception
            r9 = r0
            goto L_0x073c
        L_0x0527:
            r0 = move-exception
            r8 = r0
            goto L_0x0812
        L_0x052b:
            r0 = move-exception
            r9 = r0
            goto L_0x08e9
        L_0x052f:
            r7 = 0
        L_0x0530:
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch:{ all -> 0x0561 }
            r3 = 0
            r2[r3] = r7     // Catch:{ all -> 0x0561 }
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0561 }
            int r3 = r3 >> 16
            int r3 = r3 + 64
            int r4 = android.os.Process.getGidForName(r8)     // Catch:{ all -> 0x0561 }
            int r4 = 10187 - r4
            int r6 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0561 }
            int r6 = r6 >> 16
            char r6 = (char) r6     // Catch:{ all -> 0x0561 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r6)     // Catch:{ all -> 0x0561 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0561 }
            java.lang.Class[] r4 = new java.lang.Class[r12]     // Catch:{ all -> 0x0561 }
            java.lang.Class<java.io.Closeable> r6 = java.io.Closeable.class
            r7 = 0
            r4[r7] = r6     // Catch:{ all -> 0x0561 }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch:{ all -> 0x0561 }
            r4 = 0
            r3.invoke(r4, r2)     // Catch:{ all -> 0x0561 }
            goto L_0x08cb
        L_0x0561:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x056a
            throw r2
        L_0x056a:
            throw r1
        L_0x056b:
            r0 = move-exception
            r9 = r0
            goto L_0x0586
        L_0x056e:
            r0 = move-exception
            r9 = r0
            goto L_0x0661
        L_0x0572:
            r0 = move-exception
            r9 = r0
            goto L_0x073b
        L_0x0576:
            r0 = move-exception
            r8 = r0
            goto L_0x0811
        L_0x057a:
            r0 = move-exception
            r9 = r0
            goto L_0x08e8
        L_0x057e:
            r0 = move-exception
            r1 = r0
            r7 = 0
            goto L_0x0b68
        L_0x0583:
            r0 = move-exception
            r9 = r0
            r1 = 0
        L_0x0586:
            r7 = 0
        L_0x0587:
            r10 = 0
            int r10 = android.widget.ExpandableListView.getPackedPositionChild(r10)     // Catch:{ all -> 0x08e2 }
            int r10 = r10 + -13
            short r10 = (short) r10     // Catch:{ all -> 0x08e2 }
            r11 = 48
            r13 = 0
            int r14 = android.text.TextUtils.lastIndexOf(r8, r11, r13)     // Catch:{ all -> 0x08e2 }
            int r24 = -48 - r14
            r11 = -628233262(0xffffffffda8debd2, float:-1.99736294E16)
            float r14 = android.util.TypedValue.complexToFloat(r13)     // Catch:{ all -> 0x08e2 }
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            int r25 = r14 + r11
            r11 = -569205910(0xffffffffde129b6a, float:-2.64103847E18)
            int r14 = android.view.View.getDefaultSize(r13, r13)     // Catch:{ all -> 0x08e2 }
            int r26 = r14 + r11
            int r11 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x08e2 }
            int r11 = r11 >> 16
            byte r11 = (byte) r11     // Catch:{ all -> 0x08e2 }
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x08e2 }
            r23 = r10
            r27 = r11
            r28 = r13
            CancelReason(r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x08e2 }
            r10 = 0
            r11 = r13[r10]     // Catch:{ all -> 0x08e2 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x08e2 }
            java.lang.String r10 = r11.intern()     // Catch:{ all -> 0x08e2 }
            java.lang.String r11 = r9.getMessage()     // Catch:{ all -> 0x08e2 }
            r13 = 5
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0654 }
            r13 = 4
            r14[r13] = r11     // Catch:{ all -> 0x0654 }
            r11 = 3
            r14[r11] = r10     // Catch:{ all -> 0x0654 }
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0654 }
            r14[r16] = r10     // Catch:{ all -> 0x0654 }
            r14[r12] = r9     // Catch:{ all -> 0x0654 }
            r9 = 0
            r14[r9] = r2     // Catch:{ all -> 0x0654 }
            r2 = 48
            int r2 = android.text.TextUtils.lastIndexOf(r8, r2)     // Catch:{ all -> 0x0654 }
            int r2 = 61 - r2
            int r9 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0654 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x0654 }
            int r9 = r9 + 11028
            int r10 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0654 }
            int r10 = r10 >> 16
            int r10 = 30574 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x0654 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r9, r10)     // Catch:{ all -> 0x0654 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0654 }
            r9 = 5
            java.lang.Class[] r9 = new java.lang.Class[r9]     // Catch:{ all -> 0x0654 }
            r10 = 0
            r9[r10] = r4     // Catch:{ all -> 0x0654 }
            java.lang.Class<java.lang.Exception> r4 = java.lang.Exception.class
            r9[r12] = r4     // Catch:{ all -> 0x0654 }
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0654 }
            r9[r16] = r4     // Catch:{ all -> 0x0654 }
            r4 = 3
            r9[r4] = r6     // Catch:{ all -> 0x0654 }
            r4 = 4
            r9[r4] = r6     // Catch:{ all -> 0x0654 }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r9)     // Catch:{ all -> 0x0654 }
            r3 = 0
            r2.invoke(r3, r14)     // Catch:{ all -> 0x0654 }
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch:{ all -> 0x064a }
            r3 = 0
            r2[r3] = r7     // Catch:{ all -> 0x064a }
            int r4 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x064a }
            int r4 = r4 >> 8
            int r4 = r4 + 64
            int r6 = android.text.TextUtils.indexOf(r8, r8, r3, r3)     // Catch:{ all -> 0x064a }
            int r3 = 10188 - r6
            int r6 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x064a }
            int r6 = r6 >> 16
            char r6 = (char) r6     // Catch:{ all -> 0x064a }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r4, r3, r6)     // Catch:{ all -> 0x064a }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x064a }
            java.lang.Class[] r4 = new java.lang.Class[r12]     // Catch:{ all -> 0x064a }
            java.lang.Class<java.io.Closeable> r6 = java.io.Closeable.class
            r7 = 0
            r4[r7] = r6     // Catch:{ all -> 0x064a }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch:{ all -> 0x064a }
            r4 = 0
            r3.invoke(r4, r2)     // Catch:{ all -> 0x064a }
            goto L_0x08cb
        L_0x064a:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0653
            throw r2
        L_0x0653:
            throw r1
        L_0x0654:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x08e2 }
            if (r2 == 0) goto L_0x065d
            throw r2     // Catch:{ all -> 0x08e2 }
        L_0x065d:
            throw r1     // Catch:{ all -> 0x08e2 }
        L_0x065e:
            r0 = move-exception
            r9 = r0
            r1 = 0
        L_0x0661:
            r7 = 0
        L_0x0662:
            r10 = 0
            int r10 = android.widget.ExpandableListView.getPackedPositionType(r10)     // Catch:{ all -> 0x08e2 }
            int r10 = -14 - r10
            short r10 = (short) r10     // Catch:{ all -> 0x08e2 }
            r11 = 0
            int r13 = android.text.TextUtils.indexOf(r8, r8, r11, r11)     // Catch:{ all -> 0x08e2 }
            int r24 = r13 + -47
            r13 = -628233262(0xffffffffda8debd2, float:-1.99736294E16)
            int r14 = android.view.View.combineMeasuredStates(r11, r11)     // Catch:{ all -> 0x08e2 }
            int r25 = r13 - r14
            r13 = -569205910(0xffffffffde129b6a, float:-2.64103847E18)
            r14 = 0
            float r15 = android.util.TypedValue.complexToFraction(r11, r14, r14)     // Catch:{ all -> 0x08e2 }
            int r11 = (r15 > r14 ? 1 : (r15 == r14 ? 0 : -1))
            int r26 = r13 - r11
            int r11 = android.text.TextUtils.indexOf(r8, r8)     // Catch:{ all -> 0x08e2 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x08e2 }
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x08e2 }
            r23 = r10
            r27 = r11
            r28 = r13
            CancelReason(r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x08e2 }
            r10 = 0
            r11 = r13[r10]     // Catch:{ all -> 0x08e2 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x08e2 }
            java.lang.String r10 = r11.intern()     // Catch:{ all -> 0x08e2 }
            java.lang.String r11 = r9.getMessage()     // Catch:{ all -> 0x08e2 }
            r13 = 5
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x072e }
            r13 = 4
            r14[r13] = r11     // Catch:{ all -> 0x072e }
            r11 = 3
            r14[r11] = r10     // Catch:{ all -> 0x072e }
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x072e }
            r14[r16] = r10     // Catch:{ all -> 0x072e }
            r14[r12] = r9     // Catch:{ all -> 0x072e }
            r9 = 0
            r14[r9] = r2     // Catch:{ all -> 0x072e }
            r2 = 48
            int r10 = android.text.TextUtils.indexOf(r8, r2, r9, r9)     // Catch:{ all -> 0x072e }
            int r2 = 61 - r10
            int r10 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x072e }
            int r10 = r10 + 11027
            float r9 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x072e }
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r9 = 30574 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x072e }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r10, r9)     // Catch:{ all -> 0x072e }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x072e }
            r9 = 5
            java.lang.Class[] r9 = new java.lang.Class[r9]     // Catch:{ all -> 0x072e }
            r10 = 0
            r9[r10] = r4     // Catch:{ all -> 0x072e }
            java.lang.Class<java.lang.Exception> r4 = java.lang.Exception.class
            r9[r12] = r4     // Catch:{ all -> 0x072e }
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x072e }
            r9[r16] = r4     // Catch:{ all -> 0x072e }
            r4 = 3
            r9[r4] = r6     // Catch:{ all -> 0x072e }
            r4 = 4
            r9[r4] = r6     // Catch:{ all -> 0x072e }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r9)     // Catch:{ all -> 0x072e }
            r3 = 0
            r2.invoke(r3, r14)     // Catch:{ all -> 0x072e }
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch:{ all -> 0x0724 }
            r3 = 0
            r2[r3] = r7     // Catch:{ all -> 0x0724 }
            r4 = 48
            int r6 = android.text.TextUtils.lastIndexOf(r8, r4, r3, r3)     // Catch:{ all -> 0x0724 }
            int r6 = 63 - r6
            float r7 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x0724 }
            r3 = 0
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            int r3 = r3 + 10188
            char r4 = android.text.AndroidCharacter.getMirror(r4)     // Catch:{ all -> 0x0724 }
            int r4 = r4 + -48
            char r4 = (char) r4     // Catch:{ all -> 0x0724 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r6, r3, r4)     // Catch:{ all -> 0x0724 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0724 }
            java.lang.Class[] r4 = new java.lang.Class[r12]     // Catch:{ all -> 0x0724 }
            java.lang.Class<java.io.Closeable> r6 = java.io.Closeable.class
            r7 = 0
            r4[r7] = r6     // Catch:{ all -> 0x0724 }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch:{ all -> 0x0724 }
            r4 = 0
            r3.invoke(r4, r2)     // Catch:{ all -> 0x0724 }
            goto L_0x08cb
        L_0x0724:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x072d
            throw r2
        L_0x072d:
            throw r1
        L_0x072e:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x08e2 }
            if (r2 == 0) goto L_0x0737
            throw r2     // Catch:{ all -> 0x08e2 }
        L_0x0737:
            throw r1     // Catch:{ all -> 0x08e2 }
        L_0x0738:
            r0 = move-exception
            r9 = r0
            r1 = 0
        L_0x073b:
            r7 = 0
        L_0x073c:
            r10 = 0
            float r11 = android.util.TypedValue.complexToFloat(r10)     // Catch:{ all -> 0x08e2 }
            r13 = 0
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r11 = r11 + 107
            short r11 = (short) r11     // Catch:{ all -> 0x08e2 }
            r13 = 48
            char r14 = android.text.AndroidCharacter.getMirror(r13)     // Catch:{ all -> 0x08e2 }
            int r24 = r14 + -108
            r14 = -628233242(0xffffffffda8debe6, float:-1.99736724E16)
            int r15 = android.text.TextUtils.lastIndexOf(r8, r13, r10, r10)     // Catch:{ all -> 0x08e2 }
            int r25 = r15 + r14
            r13 = -569205958(0xffffffffde129b3a, float:-2.64102528E18)
            int r14 = android.view.View.MeasureSpec.getMode(r10)     // Catch:{ all -> 0x08e2 }
            int r26 = r14 + r13
            int r13 = android.text.TextUtils.indexOf(r8, r8, r10)     // Catch:{ all -> 0x08e2 }
            byte r10 = (byte) r13     // Catch:{ all -> 0x08e2 }
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x08e2 }
            r23 = r11
            r27 = r10
            r28 = r13
            CancelReason(r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x08e2 }
            r10 = 0
            r11 = r13[r10]     // Catch:{ all -> 0x08e2 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x08e2 }
            java.lang.String r10 = r11.intern()     // Catch:{ all -> 0x08e2 }
            java.lang.String r11 = r9.getMessage()     // Catch:{ all -> 0x08e2 }
            r13 = 5
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0804 }
            r13 = 4
            r14[r13] = r11     // Catch:{ all -> 0x0804 }
            r11 = 3
            r14[r11] = r10     // Catch:{ all -> 0x0804 }
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0804 }
            r14[r16] = r10     // Catch:{ all -> 0x0804 }
            r14[r12] = r9     // Catch:{ all -> 0x0804 }
            r9 = 0
            r14[r9] = r2     // Catch:{ all -> 0x0804 }
            long r10 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0804 }
            r23 = 0
            int r2 = (r10 > r23 ? 1 : (r10 == r23 ? 0 : -1))
            int r2 = r2 + 61
            int r10 = android.view.View.MeasureSpec.getMode(r9)     // Catch:{ all -> 0x0804 }
            int r10 = r10 + 11027
            int r11 = android.view.View.MeasureSpec.getMode(r9)     // Catch:{ all -> 0x0804 }
            int r11 = r11 + 30574
            char r9 = (char) r11     // Catch:{ all -> 0x0804 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r10, r9)     // Catch:{ all -> 0x0804 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0804 }
            r9 = 5
            java.lang.Class[] r9 = new java.lang.Class[r9]     // Catch:{ all -> 0x0804 }
            r10 = 0
            r9[r10] = r4     // Catch:{ all -> 0x0804 }
            java.lang.Class<java.lang.Exception> r4 = java.lang.Exception.class
            r9[r12] = r4     // Catch:{ all -> 0x0804 }
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0804 }
            r9[r16] = r4     // Catch:{ all -> 0x0804 }
            r4 = 3
            r9[r4] = r6     // Catch:{ all -> 0x0804 }
            r4 = 4
            r9[r4] = r6     // Catch:{ all -> 0x0804 }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r9)     // Catch:{ all -> 0x0804 }
            r3 = 0
            r2.invoke(r3, r14)     // Catch:{ all -> 0x0804 }
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch:{ all -> 0x07fa }
            r3 = 0
            r2[r3] = r7     // Catch:{ all -> 0x07fa }
            r4 = 48
            int r4 = android.text.TextUtils.indexOf(r8, r4)     // Catch:{ all -> 0x07fa }
            int r4 = r4 + 65
            int r6 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x07fa }
            int r3 = 10188 - r6
            int r6 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x07fa }
            int r6 = r6 >> 16
            char r6 = (char) r6     // Catch:{ all -> 0x07fa }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r4, r3, r6)     // Catch:{ all -> 0x07fa }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x07fa }
            java.lang.Class[] r4 = new java.lang.Class[r12]     // Catch:{ all -> 0x07fa }
            java.lang.Class<java.io.Closeable> r6 = java.io.Closeable.class
            r7 = 0
            r4[r7] = r6     // Catch:{ all -> 0x07fa }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch:{ all -> 0x07fa }
            r4 = 0
            r3.invoke(r4, r2)     // Catch:{ all -> 0x07fa }
            goto L_0x08cb
        L_0x07fa:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0803
            throw r2
        L_0x0803:
            throw r1
        L_0x0804:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x08e2 }
            if (r2 == 0) goto L_0x080d
            throw r2     // Catch:{ all -> 0x08e2 }
        L_0x080d:
            throw r1     // Catch:{ all -> 0x08e2 }
        L_0x080e:
            r0 = move-exception
            r8 = r0
            r1 = 0
        L_0x0811:
            r7 = 0
        L_0x0812:
            r9 = 0
            int r10 = android.view.Gravity.getAbsoluteGravity(r9, r9)     // Catch:{ all -> 0x08e2 }
            int r10 = -92 - r10
            short r10 = (short) r10     // Catch:{ all -> 0x08e2 }
            int r11 = android.graphics.Color.red(r9)     // Catch:{ all -> 0x08e2 }
            int r23 = r11 + -43
            r11 = -628233244(0xffffffffda8debe4, float:-1.99736681E16)
            int r13 = android.graphics.Color.blue(r9)     // Catch:{ all -> 0x08e2 }
            int r24 = r11 - r13
            r11 = -569206024(0xffffffffde129af8, float:-2.64100714E18)
            long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x08e2 }
            r25 = 0
            int r15 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            int r25 = r15 + r11
            int r11 = android.view.View.resolveSizeAndState(r9, r9, r9)     // Catch:{ all -> 0x08e2 }
            byte r9 = (byte) r11     // Catch:{ all -> 0x08e2 }
            java.lang.Object[] r11 = new java.lang.Object[r12]     // Catch:{ all -> 0x08e2 }
            r22 = r10
            r26 = r9
            r27 = r11
            CancelReason(r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x08e2 }
            r9 = 0
            r10 = r11[r9]     // Catch:{ all -> 0x08e2 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x08e2 }
            java.lang.String r9 = r10.intern()     // Catch:{ all -> 0x08e2 }
            java.lang.String r10 = r8.getMessage()     // Catch:{ all -> 0x08e2 }
            r11 = 5
            java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x08d8 }
            r11 = 4
            r13[r11] = r10     // Catch:{ all -> 0x08d8 }
            r10 = 3
            r13[r10] = r9     // Catch:{ all -> 0x08d8 }
            java.lang.Boolean r9 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x08d8 }
            r13[r16] = r9     // Catch:{ all -> 0x08d8 }
            r13[r12] = r8     // Catch:{ all -> 0x08d8 }
            r8 = 0
            r13[r8] = r2     // Catch:{ all -> 0x08d8 }
            int r2 = android.view.View.combineMeasuredStates(r8, r8)     // Catch:{ all -> 0x08d8 }
            int r2 = 62 - r2
            long r9 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x08d8 }
            r14 = 0
            int r11 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            int r9 = 11028 - r11
            int r10 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ all -> 0x08d8 }
            int r8 = 30574 - r10
            char r8 = (char) r8     // Catch:{ all -> 0x08d8 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r9, r8)     // Catch:{ all -> 0x08d8 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x08d8 }
            r8 = 5
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x08d8 }
            r9 = 0
            r8[r9] = r4     // Catch:{ all -> 0x08d8 }
            java.lang.Class<java.lang.Exception> r4 = java.lang.Exception.class
            r8[r12] = r4     // Catch:{ all -> 0x08d8 }
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x08d8 }
            r8[r16] = r4     // Catch:{ all -> 0x08d8 }
            r4 = 3
            r8[r4] = r6     // Catch:{ all -> 0x08d8 }
            r4 = 4
            r8[r4] = r6     // Catch:{ all -> 0x08d8 }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r8)     // Catch:{ all -> 0x08d8 }
            r3 = 0
            r2.invoke(r3, r13)     // Catch:{ all -> 0x08d8 }
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch:{ all -> 0x08ce }
            r3 = 0
            r2[r3] = r7     // Catch:{ all -> 0x08ce }
            int r4 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x08ce }
            int r4 = 64 - r4
            int r6 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x08ce }
            int r6 = r6 + 10188
            int r3 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x08ce }
            int r3 = r3 >> 16
            char r3 = (char) r3     // Catch:{ all -> 0x08ce }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r4, r6, r3)     // Catch:{ all -> 0x08ce }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x08ce }
            java.lang.Class[] r4 = new java.lang.Class[r12]     // Catch:{ all -> 0x08ce }
            java.lang.Class<java.io.Closeable> r6 = java.io.Closeable.class
            r7 = 0
            r4[r7] = r6     // Catch:{ all -> 0x08ce }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch:{ all -> 0x08ce }
            r4 = 0
            r3.invoke(r4, r2)     // Catch:{ all -> 0x08ce }
        L_0x08cb:
            r11 = r1
            goto L_0x0b49
        L_0x08ce:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x08d7
            throw r2
        L_0x08d7:
            throw r1
        L_0x08d8:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x08e2 }
            if (r2 == 0) goto L_0x08e1
            throw r2     // Catch:{ all -> 0x08e2 }
        L_0x08e1:
            throw r1     // Catch:{ all -> 0x08e2 }
        L_0x08e2:
            r0 = move-exception
            goto L_0x0b67
        L_0x08e5:
            r0 = move-exception
            r9 = r0
            r1 = 0
        L_0x08e8:
            r7 = 0
        L_0x08e9:
            int r10 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0b64 }
            int r10 = r10 >> 8
            int r10 = 127 - r10
            java.lang.String r11 = "¢¡ "
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0b64 }
            r14 = 0
            getCode(r14, r10, r14, r11, r13)     // Catch:{ all -> 0x0b64 }
            r10 = 0
            r11 = r13[r10]     // Catch:{ all -> 0x0b64 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0b64 }
            java.lang.String r10 = r11.intern()     // Catch:{ all -> 0x0b64 }
            java.lang.String r11 = r9.getMessage()     // Catch:{ all -> 0x0b64 }
            r13 = 5
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0b54 }
            r13 = 4
            r14[r13] = r11     // Catch:{ all -> 0x0b54 }
            r11 = 3
            r14[r11] = r10     // Catch:{ all -> 0x0b54 }
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0b54 }
            r14[r16] = r10     // Catch:{ all -> 0x0b54 }
            r14[r12] = r9     // Catch:{ all -> 0x0b54 }
            r11 = 0
            r14[r11] = r2     // Catch:{ all -> 0x0b54 }
            int r13 = android.view.View.resolveSizeAndState(r11, r11, r11)     // Catch:{ all -> 0x0b54 }
            int r13 = r13 + 62
            long r23 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0b54 }
            r25 = 0
            int r11 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
            int r11 = 11028 - r11
            int r15 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0b54 }
            int r15 = r15 >> 16
            int r15 = 30574 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0b54 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r13, r11, r15)     // Catch:{ all -> 0x0b54 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0b54 }
            r13 = 5
            java.lang.Class[] r15 = new java.lang.Class[r13]     // Catch:{ all -> 0x0b54 }
            r13 = 0
            r15[r13] = r4     // Catch:{ all -> 0x0b54 }
            java.lang.Class<java.lang.Exception> r13 = java.lang.Exception.class
            r15[r12] = r13     // Catch:{ all -> 0x0b54 }
            java.lang.Class r13 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0b54 }
            r15[r16] = r13     // Catch:{ all -> 0x0b54 }
            r18 = 3
            r15[r18] = r6     // Catch:{ all -> 0x0b54 }
            r20 = 4
            r15[r20] = r6     // Catch:{ all -> 0x0b54 }
            java.lang.reflect.Method r11 = r11.getMethod(r3, r15)     // Catch:{ all -> 0x0b54 }
            r15 = 0
            r11.invoke(r15, r14)     // Catch:{ all -> 0x0b54 }
            if (r1 == 0) goto L_0x0b0f
            boolean r11 = r1 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ all -> 0x0b64 }
            if (r11 == 0) goto L_0x095e
            r11 = 86
            goto L_0x0960
        L_0x095e:
            r11 = 22
        L_0x0960:
            r14 = 22
            if (r11 == r14) goto L_0x0a65
            r11 = r1
            javax.net.ssl.HttpsURLConnection r11 = (javax.net.ssl.HttpsURLConnection) r11     // Catch:{ all -> 0x0b64 }
            javax.net.ssl.SSLSocketFactory r11 = r11.getSSLSocketFactory()     // Catch:{ all -> 0x0b64 }
            r14 = 0
            int r15 = android.graphics.drawable.Drawable.resolveOpacity(r14, r14)     // Catch:{ all -> 0x0b64 }
            int r15 = r15 + 44
            int r14 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0b64 }
            int r14 = r14 >> 8
            int r14 = 8571 - r14
            r23 = 33511(0x82e7, float:4.6959E-41)
            float r24 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0b64 }
            r17 = 0
            int r24 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            int r12 = r24 + r23
            char r12 = (char) r12     // Catch:{ all -> 0x0b64 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r15, r14, r12)     // Catch:{ all -> 0x0b64 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0b64 }
            boolean r11 = r12.isInstance(r11)     // Catch:{ all -> 0x0b64 }
            if (r11 == 0) goto L_0x0a65
            com.geocomply.interfaces.ILogger$Level r11 = com.geocomply.interfaces.ILogger.Level.INFO     // Catch:{ all -> 0x0b64 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x0b64 }
            r12.<init>()     // Catch:{ all -> 0x0b64 }
            r14 = 0
            float r15 = android.util.TypedValue.complexToFloat(r14)     // Catch:{ all -> 0x0b64 }
            r17 = 0
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            int r15 = r15 + 127
            java.lang.String r14 = "¤£"
            r23 = r3
            r29 = r7
            r7 = 1
            java.lang.Object[] r3 = new java.lang.Object[r7]     // Catch:{ all -> 0x0b60 }
            r7 = 0
            getCode(r7, r15, r7, r14, r3)     // Catch:{ all -> 0x0b60 }
            r7 = 0
            r3 = r3[r7]     // Catch:{ all -> 0x0b60 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0b60 }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x0b60 }
            r12.append(r3)     // Catch:{ all -> 0x0b60 }
            java.lang.String r3 = r9.getMessage()     // Catch:{ all -> 0x0b60 }
            r12.append(r3)     // Catch:{ all -> 0x0b60 }
            int r3 = android.view.MotionEvent.axisFromString(r8)     // Catch:{ all -> 0x0b60 }
            int r3 = 126 - r3
            java.lang.String r7 = "¦¥¤"
            r14 = 1
            java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ all -> 0x0b60 }
            r14 = 0
            getCode(r14, r3, r14, r7, r15)     // Catch:{ all -> 0x0b60 }
            r3 = 0
            r7 = r15[r3]     // Catch:{ all -> 0x0b60 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0b60 }
            java.lang.String r3 = r7.intern()     // Catch:{ all -> 0x0b60 }
            r12.append(r3)     // Catch:{ all -> 0x0b60 }
            java.lang.String r3 = r12.toString()     // Catch:{ all -> 0x0b60 }
            r7 = 4
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x0a5b }
            r7 = 3
            r12[r7] = r3     // Catch:{ all -> 0x0a5b }
            r12[r16] = r10     // Catch:{ all -> 0x0a5b }
            r3 = 1
            r12[r3] = r11     // Catch:{ all -> 0x0a5b }
            r3 = 0
            r12[r3] = r2     // Catch:{ all -> 0x0a5b }
            r10 = 0
            int r7 = android.widget.ExpandableListView.getPackedPositionType(r10)     // Catch:{ all -> 0x0a5b }
            int r7 = 62 - r7
            long r14 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0a5b }
            int r2 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            int r2 = r2 + 11026
            long r14 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)     // Catch:{ all -> 0x0a5b }
            int r3 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            int r3 = r3 + 30574
            char r3 = (char) r3     // Catch:{ all -> 0x0a5b }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r7, r2, r3)     // Catch:{ all -> 0x0a5b }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0a5b }
            r3 = 4
            java.lang.Class[] r7 = new java.lang.Class[r3]     // Catch:{ all -> 0x0a5b }
            r3 = 0
            r7[r3] = r4     // Catch:{ all -> 0x0a5b }
            java.lang.Class<com.geocomply.interfaces.ILogger$Level> r3 = com.geocomply.interfaces.ILogger.Level.class
            r10 = 1
            r7[r10] = r3     // Catch:{ all -> 0x0a5b }
            r7[r16] = r13     // Catch:{ all -> 0x0a5b }
            r3 = 3
            r7[r3] = r6     // Catch:{ all -> 0x0a5b }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r7)     // Catch:{ all -> 0x0a5b }
            r3 = 0
            r2.invoke(r3, r12)     // Catch:{ all -> 0x0a5b }
            r2 = 0
            int r3 = android.view.Gravity.getAbsoluteGravity(r2, r2)     // Catch:{ all -> 0x0a51 }
            int r3 = 44 - r3
            int r7 = android.view.View.resolveSize(r2, r2)     // Catch:{ all -> 0x0a51 }
            int r2 = 8571 - r7
            r7 = 33511(0x82e7, float:4.6959E-41)
            int r10 = android.view.MotionEvent.axisFromString(r8)     // Catch:{ all -> 0x0a51 }
            int r7 = r7 - r10
            char r7 = (char) r7     // Catch:{ all -> 0x0a51 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r3, r2, r7)     // Catch:{ all -> 0x0a51 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0a51 }
            java.lang.String r3 = "getCode"
            r7 = 0
            java.lang.reflect.Method r2 = r2.getMethod(r3, r7)     // Catch:{ all -> 0x0a51 }
            r2.invoke(r7, r7)     // Catch:{ all -> 0x0a51 }
            goto L_0x0a69
        L_0x0a51:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0b60 }
            if (r2 == 0) goto L_0x0a5a
            throw r2     // Catch:{ all -> 0x0b60 }
        L_0x0a5a:
            throw r1     // Catch:{ all -> 0x0b60 }
        L_0x0a5b:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0b60 }
            if (r2 == 0) goto L_0x0a64
            throw r2     // Catch:{ all -> 0x0b60 }
        L_0x0a64:
            throw r1     // Catch:{ all -> 0x0b60 }
        L_0x0a65:
            r23 = r3
            r29 = r7
        L_0x0a69:
            r1.disconnect()     // Catch:{ Exception -> 0x0a6e }
            goto L_0x0b11
        L_0x0a6e:
            r0 = move-exception
            r1 = r0
            r2 = 0
            int r3 = android.text.TextUtils.indexOf(r8, r8, r2, r2)     // Catch:{ all -> 0x0b60 }
            int r2 = 28 - r3
            short r10 = (short) r2     // Catch:{ all -> 0x0b60 }
            int r2 = android.os.Process.getGidForName(r8)     // Catch:{ all -> 0x0b60 }
            int r11 = r2 + -44
            r2 = -628233258(0xffffffffda8debd6, float:-1.9973638E16)
            int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0b60 }
            int r3 = r3 >> 16
            int r12 = r3 + r2
            r2 = -569206085(0xffffffffde129abb, float:-2.64099037E18)
            float r3 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0b60 }
            r7 = 0
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            int r13 = r2 - r3
            r2 = 48
            int r2 = android.text.TextUtils.indexOf(r8, r2)     // Catch:{ all -> 0x0b60 }
            int r2 = -1 - r2
            byte r14 = (byte) r2     // Catch:{ all -> 0x0b60 }
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x0b60 }
            r15 = r3
            CancelReason(r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0b60 }
            r2 = 0
            r3 = r3[r2]     // Catch:{ all -> 0x0b60 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0b60 }
            java.lang.String r2 = r3.intern()     // Catch:{ all -> 0x0b60 }
            java.lang.String r1 = r1.getMessage()     // Catch:{ all -> 0x0b60 }
            r3 = 5
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch:{ all -> 0x0b05 }
            r3 = 4
            r7[r3] = r1     // Catch:{ all -> 0x0b05 }
            r1 = 3
            r7[r1] = r2     // Catch:{ all -> 0x0b05 }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0b05 }
            r7[r16] = r1     // Catch:{ all -> 0x0b05 }
            r1 = 1
            r7[r1] = r9     // Catch:{ all -> 0x0b05 }
            r1 = 0
            r7[r1] = r34     // Catch:{ all -> 0x0b05 }
            float r1 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0b05 }
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r1 = r1 + 61
            r2 = 0
            int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r2)     // Catch:{ all -> 0x0b05 }
            int r2 = 11027 - r8
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0b05 }
            int r3 = r3 >> 16
            int r3 = 30574 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x0b05 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)     // Catch:{ all -> 0x0b05 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0b05 }
            r2 = 5
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x0b05 }
            r3 = 0
            r2[r3] = r4     // Catch:{ all -> 0x0b05 }
            java.lang.Class<java.lang.Exception> r3 = java.lang.Exception.class
            r4 = 1
            r2[r4] = r3     // Catch:{ all -> 0x0b05 }
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0b05 }
            r2[r16] = r3     // Catch:{ all -> 0x0b05 }
            r3 = 3
            r2[r3] = r6     // Catch:{ all -> 0x0b05 }
            r3 = 4
            r2[r3] = r6     // Catch:{ all -> 0x0b05 }
            r3 = r23
            java.lang.reflect.Method r1 = r1.getMethod(r3, r2)     // Catch:{ all -> 0x0b05 }
            r2 = 0
            r1.invoke(r2, r7)     // Catch:{ all -> 0x0b05 }
            goto L_0x0b11
        L_0x0b05:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0b60 }
            if (r2 == 0) goto L_0x0b0e
            throw r2     // Catch:{ all -> 0x0b60 }
        L_0x0b0e:
            throw r1     // Catch:{ all -> 0x0b60 }
        L_0x0b0f:
            r29 = r7
        L_0x0b11:
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x0b4a }
            r1 = 0
            r2[r1] = r29     // Catch:{ all -> 0x0b4a }
            float r1 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0b4a }
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = r1 + 64
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0b4a }
            byte r3 = (byte) r3     // Catch:{ all -> 0x0b4a }
            int r3 = r3 + 10189
            long r6 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0b4a }
            r8 = 0
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r6 = 1
            int r12 = 1 - r4
            char r4 = (char) r12     // Catch:{ all -> 0x0b4a }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r4)     // Catch:{ all -> 0x0b4a }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0b4a }
            java.lang.Class[] r3 = new java.lang.Class[r6]     // Catch:{ all -> 0x0b4a }
            java.lang.Class<java.io.Closeable> r4 = java.io.Closeable.class
            r6 = 0
            r3[r6] = r4     // Catch:{ all -> 0x0b4a }
            java.lang.reflect.Method r1 = r1.getMethod(r5, r3)     // Catch:{ all -> 0x0b4a }
            r3 = 0
            r1.invoke(r3, r2)     // Catch:{ all -> 0x0b4a }
            r11 = 0
        L_0x0b49:
            return r11
        L_0x0b4a:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0b53
            throw r2
        L_0x0b53:
            throw r1
        L_0x0b54:
            r0 = move-exception
            r29 = r7
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ all -> 0x0b60 }
            if (r2 == 0) goto L_0x0b5f
            throw r2     // Catch:{ all -> 0x0b60 }
        L_0x0b5f:
            throw r1     // Catch:{ all -> 0x0b60 }
        L_0x0b60:
            r0 = move-exception
            r7 = r29
            goto L_0x0b67
        L_0x0b64:
            r0 = move-exception
            r29 = r7
        L_0x0b67:
            r1 = r0
        L_0x0b68:
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x0b9a }
            r2 = 0
            r3[r2] = r7     // Catch:{ all -> 0x0b9a }
            int r4 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0b9a }
            int r4 = r4 >> 16
            int r4 = r4 + 64
            int r6 = android.view.View.resolveSize(r2, r2)     // Catch:{ all -> 0x0b9a }
            int r2 = 10188 - r6
            int r6 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0b9a }
            int r6 = r6 >> 16
            char r6 = (char) r6     // Catch:{ all -> 0x0b9a }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r4, r2, r6)     // Catch:{ all -> 0x0b9a }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0b9a }
            r4 = 1
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch:{ all -> 0x0b9a }
            java.lang.Class<java.io.Closeable> r6 = java.io.Closeable.class
            r7 = 0
            r4[r7] = r6     // Catch:{ all -> 0x0b9a }
            java.lang.reflect.Method r2 = r2.getMethod(r5, r4)     // Catch:{ all -> 0x0b9a }
            r4 = 0
            r2.invoke(r4, r3)     // Catch:{ all -> 0x0b9a }
            throw r1
        L_0x0b9a:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0ba3
            throw r2
        L_0x0ba3:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onBluetoothPermissionNotGranted.getCode(java.lang.String, java.util.Map, java.lang.Object, java.lang.String, com.geocomply.internal.onBluetoothPermissionNotGranted$values, com.geocomply.interfaces.ILogger):java.net.HttpURLConnection");
    }

    static void getCode() {
        valueOf = true;
        CancelReason = new char[]{353, 365, 361, 287, 352, 348, 344, 346, 357, 354, 364, 316, 360, 366, 349, 281, 359, 363, 350, 333, 326, 351, 367, 307, 332, 325, 329, 347, 370, 295, 317, 372, 297, 374, 321, 294, 331, 356};
        getCode = true;
        BuildConfig = f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_CONFIRMED_VALUE;
        values = 569206120;
        put = 109;
        ClientDeviceConfigListenerNotFoundException = 628233327;
        get = new byte[]{ISO7816.INS_CHANGE_CHV, 29, 33, 45, ISO7816.INS_ENVELOPE, -55, -72, -44, -63, -70, -61, ISO7816.INS_ENVELOPE, -49, 85, 103, 102, 108, ISO7816.INS_DECREASE, 19, ISO7816.INS_MSE, ISO7816.INS_INCREASE, Ascii.SUB, 70, 55, ISO7816.INS_PUT_DATA, 37, ISO7816.INS_UNBLOCK_CHV, 35, 33, 67, 58, Ascii.SYN, 33, 46, 49, -103, 63, ISO7816.INS_GET_DATA, ISOFileInfo.AB, -21, -25, -20, -47, -13, 5, 8, ISO7816.INS_UPDATE_BINARY, -92, -29, -22, -39, -11, ISO7816.INS_APPEND_RECORD, -37, ISO7816.INS_DELETE_FILE, -29, -16, 39, -104, -34, -31, 57, -99, -35, -23, -39, -11, ISO7816.INS_APPEND_RECORD, -37, ISO7816.INS_DELETE_FILE, -29, -16, -44, -18, -23, 40, -106, -19, -31, -43, 59, -111, -27, -31, -10, ISO7816.INS_DELETE_FILE, ISO7816.INS_LOAD_KEY_FILE, 51, -106, -29, -22, -39, -24, -17, -26, -49, Ascii.ETB, -87, 17, -73, CVCAFile.CAR_TAG, 35, 99, 95, ISOFileInfo.FMD_BYTE, 73, 107, 125, Byte.MIN_VALUE, 78, 28, 91, ISOFileInfo.FCP_BYTE, 81, 109, 90, 83, 92, 91, 104, -97, 17, 85, 95, 84, 95, 107, 83, -86, Ascii.NAK, 85, 97, 81, ISOFileInfo.FCI_BYTE, 88, 79, 107, -97, 14, 101, 89, 77, ISO7816.INS_READ_RECORD2, 9, 99, 95, ISOFileInfo.FMD_BYTE, 87, -94, Ascii.ETB, 86, 102, 85, 81, 107, 82, 105, 85, -92, ISO7816.INS_DECREASE, 85, 92, ISO7816.INS_APPEND_RECORD, 74, -16, 123, 92, -100, -104, -99, -126, -92, ISO7816.INS_READ_RECORD_STAMPED, -71, ISOFileInfo.FCI_EXT, 95, -108, -120, -110, -89, -109, ISOFileInfo.FCI_EXT, -102, ISOFileInfo.CHANNEL_SECURITY, -22, CVCAFile.CAR_TAG, -97, -34, 71, -108, -101, ISOFileInfo.LCS_BYTE, -90, -109, ISOFileInfo.SECURITY_ATTR_COMPACT, -107, -108, ISOFileInfo.A1, ISO7816.INS_LOAD_KEY_FILE, 74, ISOFileInfo.CHANNEL_SECURITY, -104, ISOFileInfo.ENV_TEMP_EF, -104, -92, ISOFileInfo.SECURITY_ATTR_COMPACT, -29, 80, -110, -87, 91, -61, 105, -12, -43, Ascii.NAK, 17, Ascii.SYN, -5, 29, 47, ISO7816.INS_INCREASE, 0, -50, 13, Ascii.DC4, 3, Ascii.US, 12, 5, 14, 13, Ascii.SUB, 81, ISO7816.INS_ENVELOPE, 8, 11, 99, -57, 7, 19, 3, 33, 10, 1, 29, 81, ISO7816.INS_GET_RESPONSE, Ascii.ETB, 11, -1, 101, -69, 15, 11, 32, 14, 2, 93, ISO7816.INS_GET_RESPONSE, 13, Ascii.DC4, 3, Ascii.DC2, Ascii.EM, 16, -7, 33, 83, ISO7816.INS_GET_RESPONSE, 59, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    static /* synthetic */ void valueOf(onBluetoothPermissionNotGranted onbluetoothpermissionnotgranted) {
        int i10 = remove + 63;
        keySet = i10 % 128;
        int i11 = i10 % 2;
        onbluetoothpermissionnotgranted.setChanged();
        int i12 = keySet + 99;
        remove = i12 % 128;
        if (!(i12 % 2 != 0)) {
            throw null;
        }
    }

    public void BuildConfig(String str, Map<String, String> map, String str2, String str3, values values2, isMyIpServiceRunning ismyipservicerunning, @NonNull ILogger iLogger) {
        char c10;
        new getCode(this, (byte) 0).values(onLocationServicesDisabled.clear, (Params[]) new Object[]{str, map, str2, str3, values2, ismyipservicerunning, iLogger});
        int i10 = remove + 81;
        keySet = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = 'Y';
        } else {
            c10 = 20;
        }
        if (c10 != 20) {
            throw null;
        }
    }

    public abstract Object values(HttpURLConnection httpURLConnection, isMyIpServiceRunning ismyipservicerunning, @NonNull ILogger iLogger);

    public onBluetoothPermissionNotGranted(Observer observer) {
        if (observer != null) {
            addObserver(observer);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002b, code lost:
        if ((r5 != 15777 ? 25 : 'T') != 25) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0035, code lost:
        if ((r5 != 201) != false) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static boolean valueOf(int r5) {
        /*
            r0 = 200(0xc8, float:2.8E-43)
            r1 = 28
            if (r5 == r0) goto L_0x0009
            r0 = 64
            goto L_0x000b
        L_0x0009:
            r0 = 28
        L_0x000b:
            r2 = 0
            if (r0 == r1) goto L_0x003f
            int r0 = keySet
            int r0 = r0 + 99
            int r1 = r0 % 128
            remove = r1
            int r0 = r0 % 2
            r3 = 1
            if (r0 != 0) goto L_0x001d
            r0 = 0
            goto L_0x001e
        L_0x001d:
            r0 = 1
        L_0x001e:
            r4 = 25
            if (r0 == r3) goto L_0x002e
            r0 = 15777(0x3da1, float:2.2108E-41)
            if (r5 == r0) goto L_0x0029
            r5 = 25
            goto L_0x002b
        L_0x0029:
            r5 = 84
        L_0x002b:
            if (r5 == r4) goto L_0x0037
            goto L_0x003f
        L_0x002e:
            r0 = 201(0xc9, float:2.82E-43)
            if (r5 == r0) goto L_0x0034
            r5 = 1
            goto L_0x0035
        L_0x0034:
            r5 = 0
        L_0x0035:
            if (r5 == 0) goto L_0x003f
        L_0x0037:
            int r1 = r1 + r4
            int r5 = r1 % 128
            keySet = r5
            int r1 = r1 % 2
            return r3
        L_0x003f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onBluetoothPermissionNotGranted.valueOf(int):boolean");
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
    private static void getCode(int[] r6, int r7, java.lang.String r8, java.lang.String r9, java.lang.Object[] r10) {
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
            char[] r1 = CancelReason     // Catch:{ all -> 0x00a9 }
            int r2 = BuildConfig     // Catch:{ all -> 0x00a9 }
            boolean r3 = getCode     // Catch:{ all -> 0x00a9 }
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
            boolean r9 = valueOf     // Catch:{ all -> 0x00a9 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onBluetoothPermissionNotGranted.getCode(int[], int, java.lang.String, java.lang.String, java.lang.Object[]):void");
    }
}
