package com.geocomply.internal;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.geocomply.client.Error;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

public abstract class CollectOtherDataWorker {
    private static int ClientDeviceConfigListenerNotFoundException = 0;
    private static char[] CustomFields = {4099, 62980, 56388, 41670, 35054, 28450, 30073, 23530, 8681, 2091, 61035, 62718, 56039, 41152, 34568, 27906, 29596, 22924, 8204, 1558, 60578, 62195, 55653, 49012, 34218, 27640, 29125, 22592, 'T', 58963, 52243, 45713, 39070, 32578, 25875, 19432, 12733, 6240, 65082, 58537, 51888, 45200, 38682, 32001, 25560, 18830, 12294, 5658, 64684, 58026, 51506, 44837, 38377, 31664, 25054, 18520, 11802, 5263, 64143, 57693, 50947, 44542, 37798, 31333, 24613, 18152, 11436, 4819, 63768, 57143, 50635, 43933, 37445, 30774, 24310, 17574, 11050, 4459, 63485, 56816, 50049, 51301, 11896, 1074, 31461, 20628, 46950, 44403, 33791, 63884, 53328, 13833, 11473, 662, 30891, 14932, 56403, 62995, 34961, 41604, 17734, 24332, 29177, 2996, 8822, 50236, 57001, 61602, 35472, 44360, 18261, 23004, 29570, 2645, 11285, 50937, 55481, 62331, 38179, 45039, 16867, 23455, 29209, 5126, 11978, 49305, 56149, 64783, 38901, 43429, 16500, 23148, 31969, 5808, 10386, 50005, 58707, 65498, 37249, 43073, 17023, 25825, 32485, 4461, 11115, 52719, 59314, 63964, 36953, 43527, 19649, 26244, 30989};
    private static long fromCode = -8646853544267553221L;
    private static int getMessage = 1;
    protected URL BuildConfig;
    private Handler CancelReason;
    protected Error getCode = Error.NONE;
    private String put;
    protected int valueOf = SrvAppDelegateImpl.MILLIS_IN_MINUTE;
    protected int values = 0;

    @SuppressLint({"StaticFieldLeak"})
    public class BuildConfig<T> extends onLocationServicesDisabled<T, Void, String> {
        private static int BuildConfig = 0;
        private static char CancelReason = '\u0006';
        private static char[] valueOf = {13811, 13821, 13782, 13819, 13768, 13817, 13754, 13774, 13794, 13814, 13799, 13802, 13775, 13739, 13800, 13813, 13748, 13795, 13816, 13806, 13728, 13824, 13738, 13812, 13820, 13815, 13818, 13793, 13805, 13822, 13790, 13787, 13807, 13801, 13823, 13810};
        private static int values = 1;

        protected BuildConfig() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: java.lang.Object[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: java.lang.Object[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: java.lang.Object[]} */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x002f, code lost:
            if (r1.getCode.BuildConfig != null) goto L_0x0031;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0052, code lost:
            if (r4 != '2') goto L_0x0068;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0064, code lost:
            if (r1.getCode.BuildConfig.toString().isEmpty() != false) goto L_0x01ba;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:71:0x01ba, code lost:
            r1.getCode.getCode = com.geocomply.client.Error.SERVER_COMMUNICATION;
            r5 = new java.lang.Object[1];
            values(39 - android.view.View.MeasureSpec.makeMeasureSpec(0, 0), "\u000b\u001f\u001e\n\u0010\u0000\u0000\b\u001b\f\f\b\u0017\u001f\u001e\n\u001c\u0015\u000b\u0007\u0003\u001e\t\u0000\u0012\u000b\u001f\u001c\u0007\u0017\f\u000b\u001f\u0015\f\u0002\u0013\u0005㗽", (byte) (74 - (android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1))), r5);
            r0 = ((java.lang.String) r5[0]).intern();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:73:?, code lost:
            r5 = new java.lang.Object[2];
            r5[1] = new java.lang.Object[]{r1.getCode.BuildConfig()};
            r5[0] = r0;
            ((java.lang.Class) com.geocomply.client.getCode.CancelReason(41 - (android.view.KeyEvent.getMaxKeyCode() >> 16), (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 10024, (char) (android.graphics.Color.argb(0, 0, 0, 0) + 12278))).getMethod("BuildConfig", new java.lang.Class[]{r3, r2}).invoke((java.lang.Object) null, r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x021c, code lost:
            return null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:75:0x021d, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x021e, code lost:
            r2 = r0.getCause();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x0222, code lost:
            if (r2 != null) goto L_0x0224;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x0224, code lost:
            throw r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:0x0225, code lost:
            throw r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0025, code lost:
            if (r1.getCode.BuildConfig != null) goto L_0x0031;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00bb  */
        /* JADX WARNING: Removed duplicated region for block: B:80:0x00c9 A[SYNTHETIC] */
        @android.annotation.SuppressLint({"NewApi"})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private java.lang.String getCode(T[] r19) {
            /*
                r18 = this;
                r1 = r18
                r0 = r19
                java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
                java.lang.Class<java.lang.String> r3 = java.lang.String.class
                int r4 = values
                int r5 = r4 + 121
                int r6 = r5 % 128
                BuildConfig = r6
                r6 = 2
                int r5 = r5 % r6
                r7 = 1
                r8 = 0
                if (r5 == 0) goto L_0x0018
                r5 = 1
                goto L_0x0019
            L_0x0018:
                r5 = 0
            L_0x0019:
                r9 = 0
                r11 = 0
                if (r5 == 0) goto L_0x002b
                com.geocomply.internal.CollectOtherDataWorker r5 = com.geocomply.internal.CollectOtherDataWorker.this
                java.net.URL r5 = r5.BuildConfig
                r12 = 76
                int r12 = r12 / r8
                if (r5 == 0) goto L_0x01ba
                goto L_0x0031
            L_0x0028:
                r0 = move-exception
                r2 = r0
                throw r2
            L_0x002b:
                com.geocomply.internal.CollectOtherDataWorker r5 = com.geocomply.internal.CollectOtherDataWorker.this
                java.net.URL r5 = r5.BuildConfig
                if (r5 == 0) goto L_0x01ba
            L_0x0031:
                int r4 = r4 + 53
                int r5 = r4 % 128
                BuildConfig = r5
                int r4 = r4 % r6
                if (r4 == 0) goto L_0x0058
                com.geocomply.internal.CollectOtherDataWorker r4 = com.geocomply.internal.CollectOtherDataWorker.this
                java.net.URL r4 = r4.BuildConfig
                java.lang.String r4 = r4.toString()
                boolean r4 = r4.isEmpty()
                r5 = 29
                int r5 = r5 / r8
                r5 = 50
                if (r4 == 0) goto L_0x0050
                r4 = 50
                goto L_0x0052
            L_0x0050:
                r4 = 72
            L_0x0052:
                if (r4 == r5) goto L_0x01ba
                goto L_0x0068
            L_0x0055:
                r0 = move-exception
                r2 = r0
                throw r2
            L_0x0058:
                com.geocomply.internal.CollectOtherDataWorker r4 = com.geocomply.internal.CollectOtherDataWorker.this
                java.net.URL r4 = r4.BuildConfig
                java.lang.String r4 = r4.toString()
                boolean r4 = r4.isEmpty()
                if (r4 == 0) goto L_0x0068
                goto L_0x01ba
            L_0x0068:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                if (r0 == 0) goto L_0x0071
                r5 = 1
                goto L_0x0072
            L_0x0071:
                r5 = 0
            L_0x0072:
                java.lang.String r12 = "values"
                java.lang.String r13 = "#\u0013\n\u001e\u000b\u0002#\n\u0012\u0001\u0011\u0015\t\f㙡㙡\u0002\u0014\u0010 \u0018\u000b\u001d\"\u0003\u0006\u001e\n\u0004\u001f㙖㙖\u0005\u0012\u0000\u0007\u0000\t\u0010 #\t\u0011\u0015\"#\f\u001e\u000f\u0010\u0018\u0007\u0017\u001f\u001e\n\u001c\u0015\u0010\u0016\f\u0000\u001f\u0016\u0004\u0001\u000f\u0003\u0012\b\u0019\u000f㙏"
                r14 = 3
                if (r5 == 0) goto L_0x0088
                int r5 = r0.length     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                if (r5 != 0) goto L_0x007d
                goto L_0x0088
            L_0x007d:
                r0 = r0[r8]     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                com.geocomply.internal.CollectOtherDataWorker r5 = com.geocomply.internal.CollectOtherDataWorker.this     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                java.net.URL r5 = r5.BuildConfig     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                java.net.URLConnection r0 = r1.valueOf(r0, r5)     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                goto L_0x0090
            L_0x0088:
                com.geocomply.internal.CollectOtherDataWorker r0 = com.geocomply.internal.CollectOtherDataWorker.this     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                java.net.URL r0 = r0.BuildConfig     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                java.net.URLConnection r0 = r1.valueOf(r11, r0)     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
            L_0x0090:
                com.geocomply.internal.CollectOtherDataWorker r5 = com.geocomply.internal.CollectOtherDataWorker.this     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                int r5 = r5.valueOf     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                r0.setConnectTimeout(r5)     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                com.geocomply.internal.CollectOtherDataWorker r5 = com.geocomply.internal.CollectOtherDataWorker.this     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                int r5 = r5.valueOf     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                r0.setReadTimeout(r5)     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                java.io.InputStream r0 = r0.getInputStream()     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                r5.<init>(r0)     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                r0.<init>(r5)     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                int r5 = BuildConfig
                int r5 = r5 + 63
                int r15 = r5 % 128
                values = r15
                int r5 = r5 % r6
            L_0x00b5:
                java.lang.String r5 = r0.readLine()     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                if (r5 == 0) goto L_0x00c9
                int r15 = values
                int r15 = r15 + 63
                int r11 = r15 % 128
                BuildConfig = r11
                int r15 = r15 % r6
                r4.append(r5)     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                r11 = 0
                goto L_0x00b5
            L_0x00c9:
                r0.close()     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                java.lang.String r0 = r4.toString()     // Catch:{ IOException -> 0x0146, Exception -> 0x00d1 }
                return r0
            L_0x00d1:
                r0 = move-exception
                com.geocomply.internal.CollectOtherDataWorker r4 = com.geocomply.internal.CollectOtherDataWorker.this
                com.geocomply.client.Error r5 = com.geocomply.client.Error.UNEXPECTED
                r4.getCode = r5
                int r4 = android.view.ViewConfiguration.getDoubleTapTimeout()
                int r4 = r4 >> 16
                int r4 = r4 + 73
                int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)
                int r5 = 104 - r5
                byte r5 = (byte) r5
                java.lang.Object[] r11 = new java.lang.Object[r7]
                values(r4, r13, r5, r11)
                r4 = r11[r8]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String r4 = r4.intern()
                java.lang.Object[] r5 = new java.lang.Object[r6]
                com.geocomply.internal.CollectOtherDataWorker r11 = com.geocomply.internal.CollectOtherDataWorker.this
                java.lang.String r11 = r11.BuildConfig()
                r5[r8] = r11
                java.lang.String r11 = r0.getMessage()
                r5[r7] = r11
                java.lang.Object[] r11 = new java.lang.Object[r14]     // Catch:{ all -> 0x013d }
                r11[r6] = r5     // Catch:{ all -> 0x013d }
                r11[r7] = r4     // Catch:{ all -> 0x013d }
                r11[r8] = r0     // Catch:{ all -> 0x013d }
                int r0 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x013d }
                int r0 = r0 >> 8
                int r0 = r0 + 41
                int r4 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x013d }
                int r4 = 10024 - r4
                long r16 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x013d }
                int r5 = (r16 > r9 ? 1 : (r16 == r9 ? 0 : -1))
                int r5 = r5 + 12277
                char r5 = (char) r5     // Catch:{ all -> 0x013d }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r5)     // Catch:{ all -> 0x013d }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x013d }
                java.lang.Class[] r4 = new java.lang.Class[r14]     // Catch:{ all -> 0x013d }
                java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
                r4[r8] = r5     // Catch:{ all -> 0x013d }
                r4[r7] = r3     // Catch:{ all -> 0x013d }
                r4[r6] = r2     // Catch:{ all -> 0x013d }
                java.lang.reflect.Method r0 = r0.getMethod(r12, r4)     // Catch:{ all -> 0x013d }
                r2 = 0
                r0.invoke(r2, r11)     // Catch:{ all -> 0x013d }
                r2 = 0
                goto L_0x01b0
            L_0x013d:
                r0 = move-exception
                java.lang.Throwable r2 = r0.getCause()
                if (r2 == 0) goto L_0x0145
                throw r2
            L_0x0145:
                throw r0
            L_0x0146:
                r0 = move-exception
                com.geocomply.internal.CollectOtherDataWorker r4 = com.geocomply.internal.CollectOtherDataWorker.this
                com.geocomply.client.Error r5 = com.geocomply.client.Error.SERVER_COMMUNICATION
                r4.getCode = r5
                java.lang.String r4 = ""
                int r5 = android.view.MotionEvent.axisFromString(r4)
                int r5 = r5 + 74
                int r9 = android.text.TextUtils.getOffsetBefore(r4, r8)
                int r9 = r9 + 104
                byte r9 = (byte) r9
                java.lang.Object[] r10 = new java.lang.Object[r7]
                values(r5, r13, r9, r10)
                r5 = r10[r8]
                java.lang.String r5 = (java.lang.String) r5
                java.lang.String r5 = r5.intern()
                java.lang.Object[] r9 = new java.lang.Object[r6]
                com.geocomply.internal.CollectOtherDataWorker r10 = com.geocomply.internal.CollectOtherDataWorker.this
                java.lang.String r10 = r10.BuildConfig()
                r9[r8] = r10
                java.lang.String r10 = r0.getMessage()
                r9[r7] = r10
                java.lang.Object[] r10 = new java.lang.Object[r14]     // Catch:{ all -> 0x01b1 }
                r10[r6] = r9     // Catch:{ all -> 0x01b1 }
                r10[r7] = r5     // Catch:{ all -> 0x01b1 }
                r10[r8] = r0     // Catch:{ all -> 0x01b1 }
                int r0 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x01b1 }
                int r0 = r0 >> 16
                int r0 = 41 - r0
                int r4 = android.text.TextUtils.indexOf(r4, r4, r8, r8)     // Catch:{ all -> 0x01b1 }
                int r4 = 10024 - r4
                int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x01b1 }
                int r5 = r5 >> 16
                int r5 = 12278 - r5
                char r5 = (char) r5     // Catch:{ all -> 0x01b1 }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r5)     // Catch:{ all -> 0x01b1 }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01b1 }
                java.lang.Class[] r4 = new java.lang.Class[r14]     // Catch:{ all -> 0x01b1 }
                java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
                r4[r8] = r5     // Catch:{ all -> 0x01b1 }
                r4[r7] = r3     // Catch:{ all -> 0x01b1 }
                r4[r6] = r2     // Catch:{ all -> 0x01b1 }
                java.lang.reflect.Method r0 = r0.getMethod(r12, r4)     // Catch:{ all -> 0x01b1 }
                r2 = 0
                r0.invoke(r2, r10)     // Catch:{ all -> 0x01b1 }
            L_0x01b0:
                return r2
            L_0x01b1:
                r0 = move-exception
                java.lang.Throwable r2 = r0.getCause()
                if (r2 == 0) goto L_0x01b9
                throw r2
            L_0x01b9:
                throw r0
            L_0x01ba:
                com.geocomply.internal.CollectOtherDataWorker r0 = com.geocomply.internal.CollectOtherDataWorker.this
                com.geocomply.client.Error r4 = com.geocomply.client.Error.SERVER_COMMUNICATION
                r0.getCode = r4
                int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)
                int r0 = 39 - r0
                long r4 = android.os.Process.getElapsedCpuTime()
                java.lang.String r11 = "\u000b\u001f\u001e\n\u0010\u0000\u0000\b\u001b\f\f\b\u0017\u001f\u001e\n\u001c\u0015\u000b\u0007\u0003\u001e\t\u0000\u0012\u000b\u001f\u001c\u0007\u0017\f\u000b\u001f\u0015\f\u0002\u0013\u0005㗽"
                int r12 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                int r4 = 74 - r12
                byte r4 = (byte) r4
                java.lang.Object[] r5 = new java.lang.Object[r7]
                values(r0, r11, r4, r5)
                r0 = r5[r8]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r0 = r0.intern()
                java.lang.Object[] r4 = new java.lang.Object[r7]
                com.geocomply.internal.CollectOtherDataWorker r5 = com.geocomply.internal.CollectOtherDataWorker.this
                java.lang.String r5 = r5.BuildConfig()
                r4[r8] = r5
                java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x021d }
                r5[r7] = r4     // Catch:{ all -> 0x021d }
                r5[r8] = r0     // Catch:{ all -> 0x021d }
                int r0 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x021d }
                int r0 = r0 >> 16
                int r0 = 41 - r0
                float r4 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x021d }
                r9 = 0
                int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                int r4 = r4 + 10024
                int r9 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch:{ all -> 0x021d }
                int r9 = r9 + 12278
                char r9 = (char) r9     // Catch:{ all -> 0x021d }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r9)     // Catch:{ all -> 0x021d }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x021d }
                java.lang.String r4 = "BuildConfig"
                java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch:{ all -> 0x021d }
                r6[r8] = r3     // Catch:{ all -> 0x021d }
                r6[r7] = r2     // Catch:{ all -> 0x021d }
                java.lang.reflect.Method r0 = r0.getMethod(r4, r6)     // Catch:{ all -> 0x021d }
                r2 = 0
                r0.invoke(r2, r5)     // Catch:{ all -> 0x021d }
                return r2
            L_0x021d:
                r0 = move-exception
                java.lang.Throwable r2 = r0.getCause()
                if (r2 == 0) goto L_0x0225
                throw r2
            L_0x0225:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.CollectOtherDataWorker.BuildConfig.getCode(java.lang.Object[]):java.lang.String");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0032, code lost:
            if (r3 != false) goto L_0x003f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x003c, code lost:
            if (r3 != true) goto L_0x004c;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void values(java.lang.String r6) {
            /*
                r5 = this;
                super.BuildConfig(r6)
                com.geocomply.internal.CollectOtherDataWorker r0 = com.geocomply.internal.CollectOtherDataWorker.this
                r0.valueOf()
                com.geocomply.internal.CollectOtherDataWorker r0 = com.geocomply.internal.CollectOtherDataWorker.this
                com.geocomply.client.Error r0 = r0.getCode
                int r0 = r0.getCode()
                com.geocomply.client.Error r1 = com.geocomply.client.Error.NONE
                int r2 = r1.getCode()
                r3 = 0
                r4 = 1
                if (r0 == r2) goto L_0x001c
                r0 = 1
                goto L_0x001d
            L_0x001c:
                r0 = 0
            L_0x001d:
                if (r0 == 0) goto L_0x004c
                int r0 = BuildConfig
                int r0 = r0 + 63
                int r2 = r0 % 128
                values = r2
                int r0 = r0 % 2
                if (r0 != 0) goto L_0x0035
                com.geocomply.internal.CollectOtherDataWorker r0 = com.geocomply.internal.CollectOtherDataWorker.this
                int r0 = r0.values
                if (r4 >= r0) goto L_0x0032
                r3 = 1
            L_0x0032:
                if (r3 == 0) goto L_0x004c
                goto L_0x003f
            L_0x0035:
                com.geocomply.internal.CollectOtherDataWorker r0 = com.geocomply.internal.CollectOtherDataWorker.this
                int r0 = r0.values
                if (r0 <= 0) goto L_0x003c
                r3 = 1
            L_0x003c:
                if (r3 == r4) goto L_0x003f
                goto L_0x004c
            L_0x003f:
                com.geocomply.internal.CollectOtherDataWorker r6 = com.geocomply.internal.CollectOtherDataWorker.this
                int r0 = r6.values
                int r0 = r0 - r4
                r6.values = r0
                r6.getCode = r1
                r6.CancelReason()
                return
            L_0x004c:
                if (r6 == 0) goto L_0x0072
                int r0 = BuildConfig
                int r0 = r0 + 83
                int r2 = r0 % 128
                values = r2
                int r0 = r0 % 2
                int r0 = r6.length()
                if (r0 <= 0) goto L_0x0072
                int r0 = values
                int r0 = r0 + 87
                int r2 = r0 % 128
                BuildConfig = r2
                int r0 = r0 % 2
                com.geocomply.internal.CollectOtherDataWorker r0 = com.geocomply.internal.CollectOtherDataWorker.this
                int r1 = r1.getCode()
                r0.valueOf(r6, r1)
                return
            L_0x0072:
                com.geocomply.internal.CollectOtherDataWorker r6 = com.geocomply.internal.CollectOtherDataWorker.this
                r0 = 0
                com.geocomply.client.Error r1 = r6.getCode
                int r1 = r1.getCode()
                r6.valueOf(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.CollectOtherDataWorker.BuildConfig.values(java.lang.String):void");
        }

        public /* synthetic */ void BuildConfig(Object obj) {
            int i10 = values + 89;
            BuildConfig = i10 % 128;
            int i11 = i10 % 2;
            values((String) obj);
            int i12 = BuildConfig + 57;
            values = i12 % 128;
            int i13 = i12 % 2;
        }

        @SuppressLint({"NewApi"})
        public /* synthetic */ Object valueOf(Object[] objArr) {
            int i10 = BuildConfig + 73;
            values = i10 % 128;
            int i11 = i10 % 2;
            String code = getCode(objArr);
            int i12 = BuildConfig + 7;
            values = i12 % 128;
            if ((i12 % 2 == 0 ? '2' : '$') != '2') {
                return code;
            }
            throw null;
        }

        /* access modifiers changed from: protected */
        public URLConnection valueOf(T t10, @NonNull URL url) throws IOException {
            int i10 = BuildConfig + 95;
            values = i10 % 128;
            int i11 = i10 % 2;
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
            int i12 = values + 55;
            BuildConfig = i12 % 128;
            int i13 = i12 % 2;
            return uRLConnection;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void values(int r10, java.lang.String r11, byte r12, java.lang.Object[] r13) {
            /*
                if (r11 == 0) goto L_0x0006
                char[] r11 = r11.toCharArray()
            L_0x0006:
                char[] r11 = (char[]) r11
                java.lang.Object r0 = com.geocomply.internal.combine.CustomFields
                monitor-enter(r0)
                char[] r1 = valueOf     // Catch:{ all -> 0x00f7 }
                char r2 = CancelReason     // Catch:{ all -> 0x00f7 }
                char[] r3 = new char[r10]     // Catch:{ all -> 0x00f7 }
                int r4 = r10 % 2
                if (r4 == 0) goto L_0x001e
                int r4 = r10 + -1
                char r5 = r11[r4]     // Catch:{ all -> 0x00f7 }
                int r5 = r5 - r12
                char r5 = (char) r5     // Catch:{ all -> 0x00f7 }
                r3[r4] = r5     // Catch:{ all -> 0x00f7 }
                goto L_0x001f
            L_0x001e:
                r4 = r10
            L_0x001f:
                r5 = 0
                r6 = 1
                if (r4 <= r6) goto L_0x00e1
                com.geocomply.internal.combine.valueOf = r5     // Catch:{ all -> 0x00f7 }
            L_0x0025:
                int r7 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
                if (r7 >= r4) goto L_0x00e1
                char r7 = r11[r7]     // Catch:{ all -> 0x00f7 }
                com.geocomply.internal.combine.getCode = r7     // Catch:{ all -> 0x00f7 }
                int r7 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
                int r7 = r7 + r6
                char r7 = r11[r7]     // Catch:{ all -> 0x00f7 }
                com.geocomply.internal.combine.BuildConfig = r7     // Catch:{ all -> 0x00f7 }
                char r7 = com.geocomply.internal.combine.getCode     // Catch:{ all -> 0x00f7 }
                char r8 = com.geocomply.internal.combine.BuildConfig     // Catch:{ all -> 0x00f7 }
                if (r7 != r8) goto L_0x004d
                int r7 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
                char r8 = com.geocomply.internal.combine.getCode     // Catch:{ all -> 0x00f7 }
                int r8 = r8 - r12
                char r8 = (char) r8     // Catch:{ all -> 0x00f7 }
                r3[r7] = r8     // Catch:{ all -> 0x00f7 }
                int r7 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
                int r7 = r7 + r6
                char r8 = com.geocomply.internal.combine.BuildConfig     // Catch:{ all -> 0x00f7 }
                int r8 = r8 - r12
                char r8 = (char) r8     // Catch:{ all -> 0x00f7 }
                r3[r7] = r8     // Catch:{ all -> 0x00f7 }
                goto L_0x00d9
            L_0x004d:
                char r7 = com.geocomply.internal.combine.getCode     // Catch:{ all -> 0x00f7 }
                int r7 = r7 / r2
                com.geocomply.internal.combine.CancelReason = r7     // Catch:{ all -> 0x00f7 }
                char r7 = com.geocomply.internal.combine.getCode     // Catch:{ all -> 0x00f7 }
                int r7 = r7 % r2
                com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException = r7     // Catch:{ all -> 0x00f7 }
                char r7 = com.geocomply.internal.combine.BuildConfig     // Catch:{ all -> 0x00f7 }
                int r7 = r7 / r2
                com.geocomply.internal.combine.values = r7     // Catch:{ all -> 0x00f7 }
                char r7 = com.geocomply.internal.combine.BuildConfig     // Catch:{ all -> 0x00f7 }
                int r7 = r7 % r2
                com.geocomply.internal.combine.put = r7     // Catch:{ all -> 0x00f7 }
                int r7 = com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00f7 }
                int r8 = com.geocomply.internal.combine.put     // Catch:{ all -> 0x00f7 }
                if (r7 != r8) goto L_0x0090
                int r7 = com.geocomply.internal.combine.CancelReason     // Catch:{ all -> 0x00f7 }
                int r7 = r7 + r2
                int r7 = r7 - r6
                int r7 = r7 % r2
                com.geocomply.internal.combine.CancelReason = r7     // Catch:{ all -> 0x00f7 }
                int r7 = com.geocomply.internal.combine.values     // Catch:{ all -> 0x00f7 }
                int r7 = r7 + r2
                int r7 = r7 - r6
                int r7 = r7 % r2
                com.geocomply.internal.combine.values = r7     // Catch:{ all -> 0x00f7 }
                int r7 = com.geocomply.internal.combine.CancelReason     // Catch:{ all -> 0x00f7 }
                int r7 = r7 * r2
                int r8 = com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00f7 }
                int r7 = r7 + r8
                int r8 = com.geocomply.internal.combine.values     // Catch:{ all -> 0x00f7 }
                int r8 = r8 * r2
                int r9 = com.geocomply.internal.combine.put     // Catch:{ all -> 0x00f7 }
                int r8 = r8 + r9
                int r9 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
                char r7 = r1[r7]     // Catch:{ all -> 0x00f7 }
                r3[r9] = r7     // Catch:{ all -> 0x00f7 }
                int r9 = r9 + 1
                char r7 = r1[r8]     // Catch:{ all -> 0x00f7 }
                r3[r9] = r7     // Catch:{ all -> 0x00f7 }
                goto L_0x00d9
            L_0x0090:
                int r7 = com.geocomply.internal.combine.CancelReason     // Catch:{ all -> 0x00f7 }
                int r8 = com.geocomply.internal.combine.values     // Catch:{ all -> 0x00f7 }
                if (r7 != r8) goto L_0x00bf
                int r7 = com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00f7 }
                int r7 = r7 + r2
                int r7 = r7 - r6
                int r7 = r7 % r2
                com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException = r7     // Catch:{ all -> 0x00f7 }
                int r7 = com.geocomply.internal.combine.put     // Catch:{ all -> 0x00f7 }
                int r7 = r7 + r2
                int r7 = r7 - r6
                int r7 = r7 % r2
                com.geocomply.internal.combine.put = r7     // Catch:{ all -> 0x00f7 }
                int r7 = com.geocomply.internal.combine.CancelReason     // Catch:{ all -> 0x00f7 }
                int r7 = r7 * r2
                int r8 = com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00f7 }
                int r7 = r7 + r8
                int r8 = com.geocomply.internal.combine.values     // Catch:{ all -> 0x00f7 }
                int r8 = r8 * r2
                int r9 = com.geocomply.internal.combine.put     // Catch:{ all -> 0x00f7 }
                int r8 = r8 + r9
                int r9 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
                char r7 = r1[r7]     // Catch:{ all -> 0x00f7 }
                r3[r9] = r7     // Catch:{ all -> 0x00f7 }
                int r9 = r9 + 1
                char r7 = r1[r8]     // Catch:{ all -> 0x00f7 }
                r3[r9] = r7     // Catch:{ all -> 0x00f7 }
                goto L_0x00d9
            L_0x00bf:
                int r7 = com.geocomply.internal.combine.CancelReason     // Catch:{ all -> 0x00f7 }
                int r7 = r7 * r2
                int r8 = com.geocomply.internal.combine.put     // Catch:{ all -> 0x00f7 }
                int r7 = r7 + r8
                int r8 = com.geocomply.internal.combine.values     // Catch:{ all -> 0x00f7 }
                int r8 = r8 * r2
                int r9 = com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00f7 }
                int r8 = r8 + r9
                int r9 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
                char r7 = r1[r7]     // Catch:{ all -> 0x00f7 }
                r3[r9] = r7     // Catch:{ all -> 0x00f7 }
                int r9 = r9 + 1
                char r7 = r1[r8]     // Catch:{ all -> 0x00f7 }
                r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            L_0x00d9:
                int r7 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
                int r7 = r7 + 2
                com.geocomply.internal.combine.valueOf = r7     // Catch:{ all -> 0x00f7 }
                goto L_0x0025
            L_0x00e1:
                r11 = 0
            L_0x00e2:
                if (r11 >= r10) goto L_0x00ee
                char r12 = r3[r11]     // Catch:{ all -> 0x00f7 }
                r12 = r12 ^ 13722(0x359a, float:1.9229E-41)
                char r12 = (char) r12     // Catch:{ all -> 0x00f7 }
                r3[r11] = r12     // Catch:{ all -> 0x00f7 }
                int r11 = r11 + 1
                goto L_0x00e2
            L_0x00ee:
                java.lang.String r10 = new java.lang.String     // Catch:{ all -> 0x00f7 }
                r10.<init>(r3)     // Catch:{ all -> 0x00f7 }
                monitor-exit(r0)     // Catch:{ all -> 0x00f7 }
                r13[r5] = r10
                return
            L_0x00f7:
                r10 = move-exception
                monitor-exit(r0)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.CollectOtherDataWorker.BuildConfig.values(int, java.lang.String, byte, java.lang.Object[]):void");
        }
    }

    /* access modifiers changed from: protected */
    public String BuildConfig() {
        Object obj;
        int i10 = ClientDeviceConfigListenerNotFoundException + 111;
        getMessage = i10 % 128;
        boolean z10 = false;
        if ((i10 % 2 == 0 ? '1' : 'D') != 'D') {
            Object[] objArr = new Object[1];
            BuildConfig((char) (51249 - (ViewConfiguration.getWindowTouchSlop() - 111)), 79 % TextUtils.getTrimmedLength(""), 58 / KeyEvent.getDeadChar(1, 0), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            BuildConfig((char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 51249), 81 - TextUtils.getTrimmedLength(""), KeyEvent.getDeadChar(0, 0) + 14, objArr2);
            obj = objArr2[0];
        }
        String intern = ((String) obj).intern();
        int i11 = ClientDeviceConfigListenerNotFoundException + 53;
        getMessage = i11 % 128;
        if (i11 % 2 == 0) {
            z10 = true;
        }
        if (!z10) {
            return intern;
        }
        throw null;
    }

    /* access modifiers changed from: protected */
    public void CancelReason() {
        new BuildConfig().values((Params[]) new Void[0]);
        int i10 = ClientDeviceConfigListenerNotFoundException + 33;
        getMessage = i10 % 128;
        int i11 = i10 % 2;
    }

    public void valueOf() {
        int i10 = ClientDeviceConfigListenerNotFoundException + 125;
        getMessage = i10 % 128;
        int i11 = i10 % 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void valueOf(java.lang.String r10, int r11) {
        /*
            r9 = this;
            int r0 = getMessage
            int r0 = r0 + 39
            int r1 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r1
            r2 = 2
            int r0 = r0 % r2
            android.os.Handler r0 = r9.CancelReason
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x0012
            r0 = 1
            goto L_0x0013
        L_0x0012:
            r0 = 0
        L_0x0013:
            r5 = 16
            if (r0 == r3) goto L_0x0084
            int r10 = android.view.ViewConfiguration.getEdgeSlop()
            int r10 = r10 >> r5
            int r10 = r10 + 14848
            char r10 = (char) r10
            int r11 = android.view.ViewConfiguration.getEdgeSlop()
            int r11 = r11 >> r5
            int r11 = 95 - r11
            r0 = 0
            int r5 = android.widget.ExpandableListView.getPackedPositionGroup(r0)
            int r5 = 58 - r5
            java.lang.Object[] r6 = new java.lang.Object[r3]
            BuildConfig(r10, r11, r5, r6)
            r10 = r6[r4]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r10 = r10.intern()
            java.lang.Object[] r11 = new java.lang.Object[r3]
            java.lang.String r5 = r9.BuildConfig()
            r11[r4] = r5
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x007b }
            r5[r3] = r11     // Catch:{ all -> 0x007b }
            r5[r4] = r10     // Catch:{ all -> 0x007b }
            int r10 = android.os.Process.myTid()     // Catch:{ all -> 0x007b }
            int r10 = r10 >> 22
            int r10 = 41 - r10
            int r11 = android.view.Gravity.getAbsoluteGravity(r4, r4)     // Catch:{ all -> 0x007b }
            int r11 = r11 + 10024
            long r6 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x007b }
            int r8 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            int r8 = r8 + 12277
            char r0 = (char) r8     // Catch:{ all -> 0x007b }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r11, r0)     // Catch:{ all -> 0x007b }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x007b }
            java.lang.String r11 = "valueOf"
            java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch:{ all -> 0x007b }
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r0[r4] = r1     // Catch:{ all -> 0x007b }
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            r0[r3] = r1     // Catch:{ all -> 0x007b }
            java.lang.reflect.Method r10 = r10.getMethod(r11, r0)     // Catch:{ all -> 0x007b }
            r11 = 0
            r10.invoke(r11, r5)     // Catch:{ all -> 0x007b }
            return
        L_0x007b:
            r10 = move-exception
            java.lang.Throwable r11 = r10.getCause()
            if (r11 == 0) goto L_0x0083
            throw r11
        L_0x0083:
            throw r10
        L_0x0084:
            int r1 = r1 + 99
            int r0 = r1 % 128
            getMessage = r0
            int r1 = r1 % r2
            android.os.Message r0 = android.os.Message.obtain()
            int r1 = r9.values()
            r0.what = r1
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 != 0) goto L_0x009e
            r1 = 73
            goto L_0x00a0
        L_0x009e:
            r1 = 16
        L_0x00a0:
            if (r1 == r5) goto L_0x00a4
            r0.obj = r10
        L_0x00a4:
            r0.arg1 = r11
            android.os.Handler r10 = r9.CancelReason
            r10.sendMessage(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.CollectOtherDataWorker.valueOf(java.lang.String, int):void");
    }

    /* access modifiers changed from: protected */
    public abstract int values();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v10, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void values(android.os.Handler r13, int r14) {
        /*
            r12 = this;
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            int r2 = getMessage
            int r2 = r2 + 99
            int r3 = r2 % 128
            ClientDeviceConfigListenerNotFoundException = r3
            r3 = 2
            int r2 = r2 % r3
            r12.valueOf = r14
            r12.CancelReason = r13
            r13 = 0
            r4 = 0
            r14 = 1
            r2 = 0
            java.lang.String r6 = r12.put     // Catch:{ MalformedURLException -> 0x00a1 }
            r7 = 88
            if (r6 != 0) goto L_0x0020
            r6 = 96
            goto L_0x0022
        L_0x0020:
            r6 = 88
        L_0x0022:
            if (r6 == r7) goto L_0x0097
            float r6 = android.media.AudioTrack.getMinVolume()     // Catch:{ MalformedURLException -> 0x00a1 }
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            int r6 = 4183 - r6
            char r6 = (char) r6     // Catch:{ MalformedURLException -> 0x00a1 }
            int r8 = android.view.View.MeasureSpec.getSize(r2)     // Catch:{ MalformedURLException -> 0x00a1 }
            int r9 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ MalformedURLException -> 0x00a1 }
            int r9 = r9 >> 16
            int r9 = 28 - r9
            java.lang.Object[] r10 = new java.lang.Object[r14]     // Catch:{ MalformedURLException -> 0x00a1 }
            BuildConfig(r6, r8, r9, r10)     // Catch:{ MalformedURLException -> 0x00a1 }
            r6 = r10[r2]     // Catch:{ MalformedURLException -> 0x00a1 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ MalformedURLException -> 0x00a1 }
            java.lang.String r6 = r6.intern()     // Catch:{ MalformedURLException -> 0x00a1 }
            java.lang.Object[] r8 = new java.lang.Object[r14]     // Catch:{ MalformedURLException -> 0x00a1 }
            java.lang.String r9 = r12.BuildConfig()     // Catch:{ MalformedURLException -> 0x00a1 }
            r8[r2] = r9     // Catch:{ MalformedURLException -> 0x00a1 }
            java.lang.Object[] r9 = new java.lang.Object[r3]     // Catch:{ all -> 0x008e }
            r9[r14] = r8     // Catch:{ all -> 0x008e }
            r9[r2] = r6     // Catch:{ all -> 0x008e }
            float r6 = android.util.TypedValue.complexToFraction(r2, r7, r7)     // Catch:{ all -> 0x008e }
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            int r6 = r6 + 41
            int r7 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x008e }
            int r7 = r7 >> 16
            int r7 = r7 + 10024
            long r10 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x008e }
            int r8 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            int r8 = r8 + 12277
            char r8 = (char) r8     // Catch:{ all -> 0x008e }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r7, r8)     // Catch:{ all -> 0x008e }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x008e }
            java.lang.String r7 = "BuildConfig"
            java.lang.Class[] r8 = new java.lang.Class[r3]     // Catch:{ all -> 0x008e }
            r8[r2] = r1     // Catch:{ all -> 0x008e }
            r8[r14] = r0     // Catch:{ all -> 0x008e }
            java.lang.reflect.Method r6 = r6.getMethod(r7, r8)     // Catch:{ all -> 0x008e }
            r6.invoke(r13, r9)     // Catch:{ all -> 0x008e }
            int r13 = getMessage
            int r13 = r13 + 21
            int r0 = r13 % 128
            ClientDeviceConfigListenerNotFoundException = r0
            int r13 = r13 % r3
            goto L_0x010f
        L_0x008e:
            r6 = move-exception
            java.lang.Throwable r7 = r6.getCause()     // Catch:{ MalformedURLException -> 0x00a1 }
            if (r7 == 0) goto L_0x0096
            throw r7     // Catch:{ MalformedURLException -> 0x00a1 }
        L_0x0096:
            throw r6     // Catch:{ MalformedURLException -> 0x00a1 }
        L_0x0097:
            java.net.URL r6 = new java.net.URL     // Catch:{ MalformedURLException -> 0x00a1 }
            java.lang.String r7 = r12.put     // Catch:{ MalformedURLException -> 0x00a1 }
            r6.<init>(r7)     // Catch:{ MalformedURLException -> 0x00a1 }
            r12.BuildConfig = r6     // Catch:{ MalformedURLException -> 0x00a1 }
            goto L_0x010f
        L_0x00a1:
            r6 = move-exception
            java.lang.String r7 = ""
            r8 = 48
            int r9 = android.text.TextUtils.lastIndexOf(r7, r8)
            int r9 = -1 - r9
            char r9 = (char) r9
            int r8 = android.text.TextUtils.indexOf(r7, r8)
            int r8 = r8 + 29
            int r10 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r10 = r10 >> 8
            int r10 = r10 + 53
            java.lang.Object[] r11 = new java.lang.Object[r14]
            BuildConfig(r9, r8, r10, r11)
            r8 = r11[r2]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r8 = r8.intern()
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.String r10 = r12.BuildConfig()
            r9[r2] = r10
            java.lang.String r10 = r6.getMessage()
            r9[r14] = r10
            r10 = 3
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0118 }
            r11[r3] = r9     // Catch:{ all -> 0x0118 }
            r11[r14] = r8     // Catch:{ all -> 0x0118 }
            r11[r2] = r6     // Catch:{ all -> 0x0118 }
            int r6 = android.text.TextUtils.indexOf(r7, r7)     // Catch:{ all -> 0x0118 }
            int r6 = r6 + 41
            long r7 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0118 }
            int r9 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            int r9 = r9 + 10023
            int r4 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0118 }
            int r4 = r4 >> 16
            int r4 = 12278 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x0118 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r6, r9, r4)     // Catch:{ all -> 0x0118 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0118 }
            java.lang.String r5 = "values"
            java.lang.Class[] r6 = new java.lang.Class[r10]     // Catch:{ all -> 0x0118 }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r6[r2] = r7     // Catch:{ all -> 0x0118 }
            r6[r14] = r1     // Catch:{ all -> 0x0118 }
            r6[r3] = r0     // Catch:{ all -> 0x0118 }
            java.lang.reflect.Method r0 = r4.getMethod(r5, r6)     // Catch:{ all -> 0x0118 }
            r0.invoke(r13, r11)     // Catch:{ all -> 0x0118 }
        L_0x010f:
            int r13 = r12.values
            int r13 = r13 - r14
            r12.values = r13
            r12.CancelReason()
            return
        L_0x0118:
            r13 = move-exception
            java.lang.Throwable r14 = r13.getCause()
            if (r14 == 0) goto L_0x0120
            throw r14
        L_0x0120:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.CollectOtherDataWorker.values(android.os.Handler, int):void");
    }

    private static void BuildConfig(char c10, int i10, int i11, Object[] objArr) {
        String str;
        synchronized (cancelWorkContinuation.BuildConfig) {
            char[] cArr = new char[i11];
            cancelWorkContinuation.values = 0;
            while (true) {
                int i12 = cancelWorkContinuation.values;
                if (i12 < i11) {
                    cArr[i12] = (char) ((int) ((((long) CustomFields[i10 + i12]) ^ (((long) i12) * fromCode)) ^ ((long) c10)));
                    cancelWorkContinuation.values = i12 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        objArr[0] = str;
    }

    public final void values(String str) {
        int i10 = getMessage + 121;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        char c10 = i10 % 2 != 0 ? 25 : 'V';
        this.put = str;
        if (c10 == 25) {
            throw null;
        }
    }

    public final void values(int i10) {
        int i11 = ClientDeviceConfigListenerNotFoundException + 7;
        int i12 = i11 % 128;
        getMessage = i12;
        int i13 = i11 % 2;
        this.values = i10;
        int i14 = i12 + 47;
        ClientDeviceConfigListenerNotFoundException = i14 % 128;
        if ((i14 % 2 != 0 ? ']' : '6') == ']') {
            int i15 = 39 / 0;
        }
    }
}
