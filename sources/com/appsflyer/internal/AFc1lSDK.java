package com.appsflyer.internal;

public final class AFc1lSDK {
    private final int valueOf;

    public AFc1lSDK(int i10) {
        this.valueOf = i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0055  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String AFInAppEventType(java.net.HttpURLConnection r4, boolean r5) throws java.io.IOException {
        /*
            r0 = 0
            if (r5 == 0) goto L_0x0008
            java.io.InputStream r4 = r4.getInputStream()     // Catch:{ all -> 0x004c }
            goto L_0x000c
        L_0x0008:
            java.io.InputStream r4 = r4.getErrorStream()     // Catch:{ all -> 0x004c }
        L_0x000c:
            if (r4 != 0) goto L_0x0011
            java.lang.String r4 = ""
            return r4
        L_0x0011:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x004c }
            r5.<init>()     // Catch:{ all -> 0x004c }
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch:{ all -> 0x004c }
            java.nio.charset.Charset r2 = java.nio.charset.Charset.defaultCharset()     // Catch:{ all -> 0x004c }
            r1.<init>(r4, r2)     // Catch:{ all -> 0x004c }
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch:{ all -> 0x0048 }
            r4.<init>(r1)     // Catch:{ all -> 0x0048 }
            r0 = 1
        L_0x0025:
            java.lang.String r2 = r4.readLine()     // Catch:{ all -> 0x0042 }
            if (r2 == 0) goto L_0x0037
            if (r0 != 0) goto L_0x0032
            r0 = 10
            r5.append(r0)     // Catch:{ all -> 0x0042 }
        L_0x0032:
            r5.append(r2)     // Catch:{ all -> 0x0042 }
            r0 = 0
            goto L_0x0025
        L_0x0037:
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0042 }
            r1.close()
            r4.close()
            return r5
        L_0x0042:
            r5 = move-exception
            r0 = r1
            r3 = r5
            r5 = r4
            r4 = r3
            goto L_0x004e
        L_0x0048:
            r4 = move-exception
            r5 = r0
            r0 = r1
            goto L_0x004e
        L_0x004c:
            r4 = move-exception
            r5 = r0
        L_0x004e:
            if (r0 == 0) goto L_0x0053
            r0.close()
        L_0x0053:
            if (r5 == 0) goto L_0x0058
            r5.close()
        L_0x0058:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1lSDK.AFInAppEventType(java.net.HttpURLConnection, boolean):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x014f A[Catch:{ Exception -> 0x01e4, all -> 0x01e2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0241  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.appsflyer.internal.AFc1dSDK<java.lang.String> AFKeystoreWrapper(com.appsflyer.internal.AFb1zSDK r21) throws java.io.IOException {
        /*
            r20 = this;
            r1 = r21
            java.lang.String r2 = "ms"
            java.lang.String r3 = "\n took "
            java.lang.String r4 = "] "
            java.lang.String r5 = "HTTP: ["
            long r6 = java.lang.System.currentTimeMillis()
            r9 = 0
            byte[] r0 = r21.AFInAppEventType()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            r11.<init>()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.lang.String r12 = r1.AFInAppEventType     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            r11.append(r12)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.lang.String r12 = ":"
            r11.append(r12)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.lang.String r12 = r1.AFKeystoreWrapper     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            r11.append(r12)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            r10.<init>(r11)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            byte[] r11 = r21.AFInAppEventType()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            boolean r12 = r21.AFInAppEventParameterName()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            if (r12 == 0) goto L_0x0064
            if (r11 == 0) goto L_0x0064
            boolean r12 = r21.values()     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            if (r12 == 0) goto L_0x0045
            java.lang.String r11 = "<encrypted>"
            goto L_0x004f
        L_0x0045:
            java.lang.String r12 = new java.lang.String     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            java.nio.charset.Charset r13 = java.nio.charset.Charset.defaultCharset()     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            r12.<init>(r11, r13)     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            r11 = r12
        L_0x004f:
            java.lang.String r12 = "\n payload: "
            r10.append(r12)     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            r10.append(r11)     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            goto L_0x0064
        L_0x0058:
            r0 = move-exception
            r8 = 0
            r11 = r20
            goto L_0x023f
        L_0x005e:
            r0 = move-exception
            r8 = 0
            r11 = r20
            goto L_0x01fb
        L_0x0064:
            java.util.Map<java.lang.String, java.lang.String> r11 = r1.AFInAppEventParameterName     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.util.Set r11 = r11.entrySet()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
        L_0x006e:
            boolean r12 = r11.hasNext()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            if (r12 == 0) goto L_0x0097
            java.lang.Object r12 = r11.next()     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            java.lang.String r13 = "\n "
            r10.append(r13)     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            java.lang.Object r13 = r12.getKey()     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            r10.append(r13)     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            java.lang.String r13 = ": "
            r10.append(r13)     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            java.lang.Object r12 = r12.getValue()     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            r10.append(r12)     // Catch:{ Exception -> 0x005e, all -> 0x0058 }
            goto L_0x006e
        L_0x0097:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            r11.<init>(r5)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            int r12 = r21.hashCode()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            r11.append(r12)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            r11.append(r4)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            r11.append(r10)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.lang.String r10 = r11.toString()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            com.appsflyer.AFLogger.afDebugLog(r10)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.net.URL r10 = new java.net.URL     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.lang.String r11 = r1.AFKeystoreWrapper     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            r10.<init>(r11)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.net.URLConnection r10 = r10.openConnection()     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.lang.Object r10 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r10)     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.net.URLConnection r10 = (java.net.URLConnection) r10     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10     // Catch:{ Exception -> 0x01f6, all -> 0x01f0 }
            java.lang.String r11 = r1.AFInAppEventType     // Catch:{ Exception -> 0x01eb, all -> 0x01e6 }
            r10.setRequestMethod(r11)     // Catch:{ Exception -> 0x01eb, all -> 0x01e6 }
            boolean r11 = r21.valueOf()     // Catch:{ Exception -> 0x01eb, all -> 0x01e6 }
            if (r11 == 0) goto L_0x00d1
            r10.setUseCaches(r9)     // Catch:{ Exception -> 0x01eb, all -> 0x01e6 }
        L_0x00d1:
            boolean r11 = r21.AFLogger()     // Catch:{ Exception -> 0x01eb, all -> 0x01e6 }
            if (r11 != 0) goto L_0x00da
            r10.setInstanceFollowRedirects(r9)     // Catch:{ Exception -> 0x01eb, all -> 0x01e6 }
        L_0x00da:
            r11 = r20
            int r12 = r11.valueOf     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            int r13 = r1.afErrorLog     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r14 = -1
            if (r13 == r14) goto L_0x00e4
            r12 = r13
        L_0x00e4:
            r10.setConnectTimeout(r12)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r10.setReadTimeout(r12)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            boolean r12 = r21.values()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            if (r12 == 0) goto L_0x00f3
            java.lang.String r12 = "application/octet-stream"
            goto L_0x00f5
        L_0x00f3:
            java.lang.String r12 = "application/json"
        L_0x00f5:
            java.lang.String r13 = "Content-Type"
            r10.addRequestProperty(r13, r12)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.util.Map<java.lang.String, java.lang.String> r12 = r1.AFInAppEventParameterName     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.util.Set r12 = r12.entrySet()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.util.Iterator r12 = r12.iterator()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
        L_0x0104:
            boolean r13 = r12.hasNext()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            if (r13 == 0) goto L_0x0120
            java.lang.Object r13 = r12.next()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.Object r14 = r13.getKey()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.Object r13 = r13.getValue()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r10.setRequestProperty(r14, r13)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            goto L_0x0104
        L_0x0120:
            r12 = 1
            if (r0 == 0) goto L_0x0153
            r10.setDoOutput(r12)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r13 = "Content-Length"
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r14.<init>()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            int r15 = r0.length     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r14.append(r15)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r14 = r14.toString()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r10.setRequestProperty(r13, r14)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.io.BufferedOutputStream r13 = new java.io.BufferedOutputStream     // Catch:{ all -> 0x014b }
            java.io.OutputStream r14 = r10.getOutputStream()     // Catch:{ all -> 0x014b }
            r13.<init>(r14)     // Catch:{ all -> 0x014b }
            r13.write(r0)     // Catch:{ all -> 0x0148 }
            r13.close()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            goto L_0x0153
        L_0x0148:
            r0 = move-exception
            r8 = r13
            goto L_0x014d
        L_0x014b:
            r0 = move-exception
            r8 = 0
        L_0x014d:
            if (r8 == 0) goto L_0x0152
            r8.close()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
        L_0x0152:
            throw r0     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
        L_0x0153:
            int r0 = r10.getResponseCode()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            int r0 = r0 / 100
            r13 = 2
            if (r0 != r13) goto L_0x015d
            goto L_0x015e
        L_0x015d:
            r12 = 0
        L_0x015e:
            boolean r0 = r21.AFKeystoreWrapper()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r13 = ""
            if (r0 == 0) goto L_0x016c
            java.lang.String r0 = AFInAppEventType(r10, r12)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r15 = r0
            goto L_0x016d
        L_0x016c:
            r15 = r13
        L_0x016d:
            long r13 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            long r13 = r13 - r6
            com.appsflyer.internal.AFc1kSDK r0 = new com.appsflyer.internal.AFc1kSDK     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r0.<init>(r13)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r14 = "response code:"
            r13.<init>(r14)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            int r14 = r10.getResponseCode()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r13.append(r14)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r14 = " "
            r13.append(r14)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r14 = r10.getResponseMessage()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r13.append(r14)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r14 = "\n body:"
            r13.append(r14)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r13.append(r15)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r13.append(r3)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            long r8 = r0.values     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r13.append(r8)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r13.append(r2)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r8 = r13.toString()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r9.<init>(r5)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            int r13 = r21.hashCode()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r9.append(r13)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r9.append(r4)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r9.append(r8)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.lang.String r8 = r9.toString()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            com.appsflyer.AFLogger.afDebugLog(r8)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.util.HashMap r8 = new java.util.HashMap     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            java.util.Map r9 = r10.getHeaderFields()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r8.<init>(r9)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r9 = 0
            r8.remove(r9)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            com.appsflyer.internal.AFc1dSDK r9 = new com.appsflyer.internal.AFc1dSDK     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            int r16 = r10.getResponseCode()     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r14 = r9
            r17 = r12
            r18 = r8
            r19 = r0
            r14.<init>(r15, r16, r17, r18, r19)     // Catch:{ Exception -> 0x01e4, all -> 0x01e2 }
            r10.disconnect()
            return r9
        L_0x01e2:
            r0 = move-exception
            goto L_0x01e9
        L_0x01e4:
            r0 = move-exception
            goto L_0x01ee
        L_0x01e6:
            r0 = move-exception
            r11 = r20
        L_0x01e9:
            r8 = r10
            goto L_0x023f
        L_0x01eb:
            r0 = move-exception
            r11 = r20
        L_0x01ee:
            r8 = r10
            goto L_0x01fb
        L_0x01f0:
            r0 = move-exception
            r11 = r20
            r9 = 0
            r8 = r9
            goto L_0x023f
        L_0x01f6:
            r0 = move-exception
            r11 = r20
            r9 = 0
            r8 = r9
        L_0x01fb:
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x023e }
            long r9 = r9 - r6
            com.appsflyer.internal.AFc1kSDK r6 = new com.appsflyer.internal.AFc1kSDK     // Catch:{ all -> 0x023e }
            r6.<init>(r9)     // Catch:{ all -> 0x023e }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x023e }
            java.lang.String r9 = "error: "
            r7.<init>(r9)     // Catch:{ all -> 0x023e }
            r7.append(r0)     // Catch:{ all -> 0x023e }
            r7.append(r3)     // Catch:{ all -> 0x023e }
            long r9 = r6.values     // Catch:{ all -> 0x023e }
            r7.append(r9)     // Catch:{ all -> 0x023e }
            r7.append(r2)     // Catch:{ all -> 0x023e }
            java.lang.String r2 = r7.toString()     // Catch:{ all -> 0x023e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x023e }
            r3.<init>(r5)     // Catch:{ all -> 0x023e }
            int r1 = r21.hashCode()     // Catch:{ all -> 0x023e }
            r3.append(r1)     // Catch:{ all -> 0x023e }
            r3.append(r4)     // Catch:{ all -> 0x023e }
            r3.append(r2)     // Catch:{ all -> 0x023e }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x023e }
            r2 = 0
            com.appsflyer.AFLogger.afErrorLog(r1, r0, r2, r2)     // Catch:{ all -> 0x023e }
            com.appsflyer.internal.components.network.http.exceptions.HttpException r1 = new com.appsflyer.internal.components.network.http.exceptions.HttpException     // Catch:{ all -> 0x023e }
            r1.<init>(r0, r6)     // Catch:{ all -> 0x023e }
            throw r1     // Catch:{ all -> 0x023e }
        L_0x023e:
            r0 = move-exception
        L_0x023f:
            if (r8 == 0) goto L_0x0244
            r8.disconnect()
        L_0x0244:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1lSDK.AFKeystoreWrapper(com.appsflyer.internal.AFb1zSDK):com.appsflyer.internal.AFc1dSDK");
    }
}
