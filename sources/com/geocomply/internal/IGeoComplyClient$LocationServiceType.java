package com.geocomply.internal;

import android.os.Process;
import android.view.View;
import android.view.ViewConfiguration;
import com.geocomply.client.getCode;
import java.util.UUID;

public final class IGeoComplyClient$LocationServiceType {
    private String CancelReason;
    private long getCode;
    private long valueOf;
    private String values;

    public IGeoComplyClient$LocationServiceType() {
    }

    public IGeoComplyClient$LocationServiceType(String str) {
        this.values = str;
        this.CancelReason = UUID.randomUUID().toString();
        try {
            this.getCode = ((Long) ((Class) getCode.CancelReason((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 62, View.resolveSizeAndState(0, 0, 0) + 11027, (char) ((Process.myPid() >> 22) + 30574))).getMethod("init", (Class[]) null).invoke((Object) null, (Object[]) null)).longValue();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.geocomply.internal.IGeoComplyClient$LocationServiceType BuildConfig(java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r14) {
        /*
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = ""
            r2 = 0
            if (r14 == 0) goto L_0x00b7
            r3 = 2
            r4 = 1
            r5 = 0
            com.geocomply.client.keySet r6 = com.geocomply.client.GeoComplyClient.values     // Catch:{ Exception -> 0x0066 }
            if (r6 == 0) goto L_0x00b7
            com.geocomply.internal.IGeoComplyClient$LocationServiceType r6 = r6.BuildConfig()     // Catch:{ Exception -> 0x0066 }
            if (r6 == 0) goto L_0x0064
            java.lang.String r7 = "request.geolocation.start"
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0059 }
            r8[r4] = r7     // Catch:{ all -> 0x0059 }
            r8[r5] = r14     // Catch:{ all -> 0x0059 }
            r14 = 48
            int r14 = android.text.TextUtils.indexOf(r1, r14, r5)     // Catch:{ all -> 0x0059 }
            int r14 = r14 + 63
            int r7 = android.graphics.Color.green(r5)     // Catch:{ all -> 0x0059 }
            int r7 = 11027 - r7
            long r9 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0059 }
            r11 = 0
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r13 = r13 + 30573
            char r9 = (char) r13     // Catch:{ all -> 0x0059 }
            java.lang.Object r14 = com.geocomply.client.getCode.CancelReason(r14, r7, r9)     // Catch:{ all -> 0x0059 }
            java.lang.Class r14 = (java.lang.Class) r14     // Catch:{ all -> 0x0059 }
            java.lang.String r7 = "getCode"
            java.lang.Class[] r9 = new java.lang.Class[r3]     // Catch:{ all -> 0x0059 }
            java.lang.Class<java.util.Map> r10 = java.util.Map.class
            r9[r5] = r10     // Catch:{ all -> 0x0059 }
            r9[r4] = r0     // Catch:{ all -> 0x0059 }
            java.lang.reflect.Method r14 = r14.getMethod(r7, r9)     // Catch:{ all -> 0x0059 }
            java.lang.Object r14 = r14.invoke(r2, r8)     // Catch:{ all -> 0x0059 }
            java.lang.Long r14 = (java.lang.Long) r14     // Catch:{ all -> 0x0059 }
            long r7 = r14.longValue()     // Catch:{ all -> 0x0059 }
            long r9 = r6.getCode     // Catch:{ Exception -> 0x0062 }
            long r7 = r7 - r9
            r6.valueOf = r7     // Catch:{ Exception -> 0x0062 }
            goto L_0x0064
        L_0x0059:
            r14 = move-exception
            java.lang.Throwable r7 = r14.getCause()     // Catch:{ Exception -> 0x0062 }
            if (r7 == 0) goto L_0x0061
            throw r7     // Catch:{ Exception -> 0x0062 }
        L_0x0061:
            throw r14     // Catch:{ Exception -> 0x0062 }
        L_0x0062:
            r14 = move-exception
            goto L_0x0068
        L_0x0064:
            r2 = r6
            goto L_0x00b7
        L_0x0066:
            r14 = move-exception
            r6 = r2
        L_0x0068:
            java.lang.String r7 = "An error occurred while record geolocate delta time. Details: {0}."
            java.lang.Object[] r8 = new java.lang.Object[r4]
            java.lang.String r9 = r14.getMessage()
            r8[r5] = r9
            r9 = 3
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x00ae }
            r10[r3] = r8     // Catch:{ all -> 0x00ae }
            r10[r4] = r7     // Catch:{ all -> 0x00ae }
            r10[r5] = r14     // Catch:{ all -> 0x00ae }
            int r14 = android.os.Process.myTid()     // Catch:{ all -> 0x00ae }
            int r14 = r14 >> 22
            int r14 = 41 - r14
            int r1 = android.view.MotionEvent.axisFromString(r1)     // Catch:{ all -> 0x00ae }
            int r1 = 10023 - r1
            int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x00ae }
            int r7 = r7 >> 24
            int r7 = 12278 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x00ae }
            java.lang.Object r14 = com.geocomply.client.getCode.CancelReason(r14, r1, r7)     // Catch:{ all -> 0x00ae }
            java.lang.Class r14 = (java.lang.Class) r14     // Catch:{ all -> 0x00ae }
            java.lang.String r1 = "values"
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x00ae }
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            r7[r5] = r8     // Catch:{ all -> 0x00ae }
            r7[r4] = r0     // Catch:{ all -> 0x00ae }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r7[r3] = r0     // Catch:{ all -> 0x00ae }
            java.lang.reflect.Method r14 = r14.getMethod(r1, r7)     // Catch:{ all -> 0x00ae }
            r14.invoke(r2, r10)     // Catch:{ all -> 0x00ae }
            goto L_0x00b8
        L_0x00ae:
            r14 = move-exception
            java.lang.Throwable r0 = r14.getCause()
            if (r0 == 0) goto L_0x00b6
            throw r0
        L_0x00b6:
            throw r14
        L_0x00b7:
            r6 = r2
        L_0x00b8:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.IGeoComplyClient$LocationServiceType.BuildConfig(java.util.Map):com.geocomply.internal.IGeoComplyClient$LocationServiceType");
    }

    public final long getCode() {
        return this.valueOf;
    }

    public final String valueOf() {
        return this.values;
    }

    public final String values() {
        return this.CancelReason;
    }

    public final long BuildConfig() {
        return this.getCode;
    }
}
