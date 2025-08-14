package com.appsflyer.internal;

import androidx.annotation.Nullable;

@Deprecated
public final class AFa1sSDK {
    private final AFe1bSDK valueOf;
    private final AFb1ySDK values;

    public interface AFa1zSDK {
        void AFInAppEventType(String str);

        void values(@Nullable String str, @Nullable String str2, @Nullable String str3);
    }

    AFa1sSDK() {
    }

    public AFa1sSDK(AFe1bSDK aFe1bSDK, AFb1ySDK aFb1ySDK) {
        this.valueOf = aFe1bSDK;
        this.values = aFb1ySDK;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v12, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v24, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX WARNING: type inference failed for: r0v12, types: [java.net.URLConnection] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0187  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.net.HttpURLConnection values(java.lang.String r18) {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r2 = ""
            com.appsflyer.internal.AFe1bSDK r0 = r1.valueOf
            java.lang.String r3 = r0.AFLogger
            java.util.Map r0 = r0.AFKeystoreWrapper()
            org.json.JSONObject r0 = com.appsflyer.internal.AFa1uSDK.valueOf((java.util.Map<java.lang.String, ?>) r0)
            java.lang.String r0 = r0.toString()
            com.appsflyer.internal.AFe1bSDK r4 = r1.valueOf
            boolean r4 = r4.afErrorLogForExcManagerOnly()
            com.appsflyer.internal.AFe1bSDK r5 = r1.valueOf
            boolean r5 = r5.getLevel()
            com.appsflyer.internal.AFe1bSDK r6 = r1.valueOf
            boolean r6 = r6.AFVersionDeclaration()
            com.appsflyer.internal.AFe1bSDK r7 = r1.valueOf
            boolean r7 = r7.AFInAppEventType()
            java.nio.charset.Charset r8 = java.nio.charset.Charset.defaultCharset()
            byte[] r8 = r0.getBytes(r8)
            r9 = 0
            if (r4 == 0) goto L_0x0038
            return r9
        L_0x0038:
            r4 = 1
            r10 = 0
            java.net.URL r11 = new java.net.URL     // Catch:{ all -> 0x016c }
            r11.<init>(r3)     // Catch:{ all -> 0x016c }
            if (r6 == 0) goto L_0x0082
            com.appsflyer.internal.AFb1ySDK r12 = r1.values     // Catch:{ all -> 0x016c }
            java.lang.String r13 = r11.toString()     // Catch:{ all -> 0x016c }
            r12.values(r13, r0)     // Catch:{ all -> 0x016c }
            java.nio.charset.Charset r12 = java.nio.charset.Charset.defaultCharset()     // Catch:{ all -> 0x016c }
            byte[] r12 = r0.getBytes(r12)     // Catch:{ all -> 0x016c }
            int r12 = r12.length     // Catch:{ all -> 0x016c }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x016c }
            java.lang.String r14 = "call = "
            r13.<init>(r14)     // Catch:{ all -> 0x016c }
            r13.append(r11)     // Catch:{ all -> 0x016c }
            java.lang.String r14 = "; size = "
            r13.append(r14)     // Catch:{ all -> 0x016c }
            r13.append(r12)     // Catch:{ all -> 0x016c }
            java.lang.String r14 = " byte"
            r13.append(r14)     // Catch:{ all -> 0x016c }
            if (r12 <= r4) goto L_0x006f
            java.lang.String r12 = "s"
            goto L_0x0070
        L_0x006f:
            r12 = r2
        L_0x0070:
            r13.append(r12)     // Catch:{ all -> 0x016c }
            java.lang.String r12 = "; body = "
            r13.append(r12)     // Catch:{ all -> 0x016c }
            r13.append(r0)     // Catch:{ all -> 0x016c }
            java.lang.String r0 = r13.toString()     // Catch:{ all -> 0x016c }
            com.appsflyer.internal.AFc1sSDK.values(r0)     // Catch:{ all -> 0x016c }
        L_0x0082:
            java.lang.String r0 = "AppsFlyer"
            int r0 = r0.hashCode()     // Catch:{ all -> 0x016c }
            android.net.TrafficStats.setThreadStatsTag(r0)     // Catch:{ all -> 0x016c }
            java.net.URLConnection r0 = r11.openConnection()     // Catch:{ all -> 0x016c }
            java.lang.Object r0 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r0)     // Catch:{ all -> 0x016c }
            java.net.URLConnection r0 = (java.net.URLConnection) r0     // Catch:{ all -> 0x016c }
            r12 = r0
            java.net.HttpURLConnection r12 = (java.net.HttpURLConnection) r12     // Catch:{ all -> 0x016c }
            r0 = 30000(0x7530, float:4.2039E-41)
            r12.setReadTimeout(r0)     // Catch:{ all -> 0x0169 }
            r12.setConnectTimeout(r0)     // Catch:{ all -> 0x0169 }
            java.lang.String r0 = "POST"
            r12.setRequestMethod(r0)     // Catch:{ all -> 0x0169 }
            r12.setDoInput(r4)     // Catch:{ all -> 0x0169 }
            r12.setDoOutput(r4)     // Catch:{ all -> 0x0169 }
            java.lang.String r0 = "Content-Type"
            if (r7 == 0) goto L_0x00b2
            java.lang.String r13 = "application/octet-stream"
            goto L_0x00b4
        L_0x00b2:
            java.lang.String r13 = "application/json"
        L_0x00b4:
            r12.setRequestProperty(r0, r13)     // Catch:{ all -> 0x0169 }
            java.io.OutputStream r13 = r12.getOutputStream()     // Catch:{ all -> 0x0169 }
            if (r7 == 0) goto L_0x0139
            java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch:{ all -> 0x0130 }
            r0[r10] = r18     // Catch:{ all -> 0x0130 }
            int r7 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0130 }
            int r7 = r7 >> 16
            r14 = 48033(0xbba1, float:6.7309E-41)
            int r7 = r7 + r14
            char r7 = (char) r7     // Catch:{ all -> 0x0130 }
            r15 = 0
            float r16 = android.util.TypedValue.complexToFraction(r10, r15, r15)     // Catch:{ all -> 0x0130 }
            int r15 = (r16 > r15 ? 1 : (r16 == r15 ? 0 : -1))
            int r15 = 37 - r15
            int r16 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r10)     // Catch:{ all -> 0x0130 }
            int r14 = r16 + 37
            java.lang.Object r7 = com.appsflyer.internal.AFa1zSDK.AFKeystoreWrapper(r7, r15, r14)     // Catch:{ all -> 0x0130 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0130 }
            java.lang.String r14 = "values"
            java.lang.Class[] r15 = new java.lang.Class[r4]     // Catch:{ all -> 0x0130 }
            java.lang.Class<java.lang.String> r16 = java.lang.String.class
            r15[r10] = r16     // Catch:{ all -> 0x0130 }
            java.lang.reflect.Method r7 = r7.getMethod(r14, r15)     // Catch:{ all -> 0x0130 }
            java.lang.Object r0 = r7.invoke(r9, r0)     // Catch:{ all -> 0x0130 }
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x0127 }
            r7[r10] = r8     // Catch:{ all -> 0x0127 }
            int r8 = android.view.View.resolveSize(r10, r10)     // Catch:{ all -> 0x0127 }
            r9 = 48033(0xbba1, float:6.7309E-41)
            int r14 = r9 - r8
            char r8 = (char) r14     // Catch:{ all -> 0x0127 }
            int r9 = android.graphics.Color.argb(r10, r10, r10, r10)     // Catch:{ all -> 0x0127 }
            int r9 = 37 - r9
            int r14 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0127 }
            int r14 = r14 >> 8
            int r14 = r14 + 37
            java.lang.Object r8 = com.appsflyer.internal.AFa1zSDK.AFKeystoreWrapper(r8, r9, r14)     // Catch:{ all -> 0x0127 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0127 }
            java.lang.String r9 = "AFInAppEventType"
            java.lang.Class[] r14 = new java.lang.Class[r4]     // Catch:{ all -> 0x0127 }
            java.lang.Class<byte[]> r15 = byte[].class
            r14[r10] = r15     // Catch:{ all -> 0x0127 }
            java.lang.reflect.Method r8 = r8.getDeclaredMethod(r9, r14)     // Catch:{ all -> 0x0127 }
            java.lang.Object r0 = r8.invoke(r0, r7)     // Catch:{ all -> 0x0127 }
            r8 = r0
            byte[] r8 = (byte[]) r8     // Catch:{ all -> 0x0127 }
            goto L_0x0139
        L_0x0127:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x013d }
            if (r7 == 0) goto L_0x012f
            throw r7     // Catch:{ Exception -> 0x013d }
        L_0x012f:
            throw r0     // Catch:{ Exception -> 0x013d }
        L_0x0130:
            r0 = move-exception
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ Exception -> 0x013d }
            if (r7 == 0) goto L_0x0138
            throw r7     // Catch:{ Exception -> 0x013d }
        L_0x0138:
            throw r0     // Catch:{ Exception -> 0x013d }
        L_0x0139:
            r13.write(r8)     // Catch:{ Exception -> 0x013d }
            goto L_0x0143
        L_0x013d:
            r0 = move-exception
            java.lang.String r7 = "AFCrypto: reflection init failed"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r7, r0)     // Catch:{ all -> 0x0169 }
        L_0x0143:
            r13.close()     // Catch:{ all -> 0x0169 }
            r12.connect()     // Catch:{ all -> 0x0169 }
            int r0 = r12.getResponseCode()     // Catch:{ all -> 0x0169 }
            if (r5 == 0) goto L_0x0153
            java.lang.String r2 = com.appsflyer.internal.AFa1bSDK.valueOf((java.net.HttpURLConnection) r12)     // Catch:{ all -> 0x0169 }
        L_0x0153:
            if (r6 == 0) goto L_0x015e
            com.appsflyer.internal.AFb1ySDK r5 = r1.values     // Catch:{ all -> 0x0169 }
            java.lang.String r6 = r11.toString()     // Catch:{ all -> 0x0169 }
            r5.values(r6, r0, r2)     // Catch:{ all -> 0x0169 }
        L_0x015e:
            r5 = 200(0xc8, float:2.8E-43)
            if (r0 != r5) goto L_0x017b
            java.lang.String r0 = "Status 200 ok"
            com.appsflyer.AFLogger.afInfoLog(r0)     // Catch:{ all -> 0x0169 }
            r4 = 0
            goto L_0x017b
        L_0x0169:
            r0 = move-exception
            r9 = r12
            goto L_0x016d
        L_0x016c:
            r0 = move-exception
        L_0x016d:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r5 = "Error while calling "
            java.lang.String r3 = r5.concat(r3)
            com.appsflyer.AFLogger.afErrorLog(r3, r0)
            r12 = r9
        L_0x017b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Connection "
            r0.<init>(r3)
            if (r4 == 0) goto L_0x0187
            java.lang.String r3 = "error"
            goto L_0x0189
        L_0x0187:
            java.lang.String r3 = "call succeeded"
        L_0x0189:
            r0.append(r3)
            java.lang.String r3 = ": "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.appsflyer.AFLogger.afInfoLog(r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1sSDK.values(java.lang.String):java.net.HttpURLConnection");
    }
}
