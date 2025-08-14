package com.appsflyer.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\b\u0000\u0018\u0000 \u00012\u00020\u0014:\u0001\u0001B/\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0003\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0003\u0010\u000eR\u0012\u0010\u0005\u001a\u00020\u0002X\u0002¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R \u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0002¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\b\u001a\u00020\u000bX\u0007¢\u0006\u0006\n\u0004\b\n\u0010\f"}, d2 = {"Lcom/appsflyer/internal/AFc1pSDK;", "AFa1zSDK", "", "valueOf", "[B", "AFInAppEventParameterName", "", "", "AFKeystoreWrapper", "Ljava/util/Map;", "values", "", "I", "", "()Z", "p0", "p1", "p2", "<init>", "([BLjava/util/Map;I)V", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFc1pSDK {
    @NotNull
    public static String AFInAppEventParameterName = "https://%smonitorsdk.%s/remote-debug/exception-manager";
    @NotNull
    public static final AFa1zSDK AFa1zSDK = new AFa1zSDK((DefaultConstructorMarker) null);
    public Map<String, String> AFKeystoreWrapper;
    @NotNull
    public byte[] valueOf;
    public int values;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\b\u0003\u0018\u00002\u00020\u0006B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0002\u001a\u00020\u0001X\u0002¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/appsflyer/internal/AFc1pSDK$AFa1zSDK;", "", "AFInAppEventParameterName", "Ljava/lang/String;", "<init>", "()V", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AFa1zSDK {
        private AFa1zSDK() {
        }

        public /* synthetic */ AFa1zSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AFc1pSDK(@NotNull byte[] bArr, Map<String, String> map, int i10) {
        this.valueOf = bArr;
        this.AFKeystoreWrapper = map;
        this.values = i10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0172, code lost:
        if (r9 == null) goto L_0x0174;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean valueOf() {
        /*
            r22 = this;
            r1 = r22
            java.lang.String r2 = "\n\ttook "
            java.lang.String r3 = "[Exception Manager]: "
            java.lang.String r4 = "] "
            java.lang.String r5 = "HTTP: ["
            long r6 = java.lang.System.currentTimeMillis()
            r8 = 0
            r9 = 0
            java.lang.String r0 = AFInAppEventParameterName     // Catch:{ all -> 0x01e2 }
            r10 = 2
            java.lang.Object[] r10 = new java.lang.Object[r10]     // Catch:{ all -> 0x01e2 }
            com.appsflyer.AppsFlyerLib r11 = com.appsflyer.AppsFlyerLib.getInstance()     // Catch:{ all -> 0x01e2 }
            java.lang.String r11 = r11.getHostPrefix()     // Catch:{ all -> 0x01e2 }
            r10[r8] = r11     // Catch:{ all -> 0x01e2 }
            com.appsflyer.internal.AFa1bSDK r11 = com.appsflyer.internal.AFa1bSDK.values()     // Catch:{ all -> 0x01e2 }
            java.lang.String r11 = r11.getHostName()     // Catch:{ all -> 0x01e2 }
            r12 = 1
            r10[r12] = r11     // Catch:{ all -> 0x01e2 }
            java.lang.String r0 = java.lang.String.format(r0, r10)     // Catch:{ all -> 0x01e2 }
            java.net.URL r10 = new java.net.URL     // Catch:{ all -> 0x01e2 }
            r10.<init>(r0)     // Catch:{ all -> 0x01e2 }
            java.net.URLConnection r0 = r10.openConnection()     // Catch:{ all -> 0x01e2 }
            java.lang.Object r0 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r0)     // Catch:{ all -> 0x01e2 }
            java.net.URLConnection r0 = (java.net.URLConnection) r0     // Catch:{ all -> 0x01e2 }
            if (r0 == 0) goto L_0x01da
            r10 = r0
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10     // Catch:{ all -> 0x01e2 }
            java.lang.String r0 = "POST"
            r10.setRequestMethod(r0)     // Catch:{ all -> 0x01d7 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d7 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d7 }
            r9.<init>()     // Catch:{ all -> 0x01d7 }
            java.lang.String r11 = r10.getRequestMethod()     // Catch:{ all -> 0x01d7 }
            r9.append(r11)     // Catch:{ all -> 0x01d7 }
            r11 = 58
            r9.append(r11)     // Catch:{ all -> 0x01d7 }
            java.net.URL r11 = r10.getURL()     // Catch:{ all -> 0x01d7 }
            r9.append(r11)     // Catch:{ all -> 0x01d7 }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x01d7 }
            r0.<init>(r9)     // Catch:{ all -> 0x01d7 }
            java.lang.String r9 = "\n length: "
            r0.append(r9)     // Catch:{ all -> 0x01d7 }
            java.lang.String r9 = new java.lang.String     // Catch:{ all -> 0x01d7 }
            byte[] r11 = r1.valueOf     // Catch:{ all -> 0x01d7 }
            java.nio.charset.Charset r13 = kotlin.text.b.f43366b     // Catch:{ all -> 0x01d7 }
            r9.<init>(r11, r13)     // Catch:{ all -> 0x01d7 }
            int r9 = r9.length()     // Catch:{ all -> 0x01d7 }
            r0.append(r9)     // Catch:{ all -> 0x01d7 }
            java.util.Map<java.lang.String, java.lang.String> r9 = r1.AFKeystoreWrapper     // Catch:{ all -> 0x01d7 }
            if (r9 == 0) goto L_0x00b2
            java.util.Set r9 = r9.entrySet()     // Catch:{ all -> 0x01d7 }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x01d7 }
        L_0x0089:
            boolean r11 = r9.hasNext()     // Catch:{ all -> 0x01d7 }
            if (r11 == 0) goto L_0x00b2
            java.lang.Object r11 = r9.next()     // Catch:{ all -> 0x01d7 }
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11     // Catch:{ all -> 0x01d7 }
            java.lang.String r13 = "\n "
            r0.append(r13)     // Catch:{ all -> 0x01d7 }
            java.lang.Object r13 = r11.getKey()     // Catch:{ all -> 0x01d7 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x01d7 }
            r0.append(r13)     // Catch:{ all -> 0x01d7 }
            java.lang.String r13 = ": "
            r0.append(r13)     // Catch:{ all -> 0x01d7 }
            java.lang.Object r11 = r11.getValue()     // Catch:{ all -> 0x01d7 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x01d7 }
            r0.append(r11)     // Catch:{ all -> 0x01d7 }
            goto L_0x0089
        L_0x00b2:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d7 }
            r9.<init>(r5)     // Catch:{ all -> 0x01d7 }
            int r11 = r10.hashCode()     // Catch:{ all -> 0x01d7 }
            r9.append(r11)     // Catch:{ all -> 0x01d7 }
            r9.append(r4)     // Catch:{ all -> 0x01d7 }
            r9.append(r0)     // Catch:{ all -> 0x01d7 }
            java.lang.String r0 = r9.toString()     // Catch:{ all -> 0x01d7 }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x01d7 }
            java.lang.String r0 = r3.concat(r0)     // Catch:{ all -> 0x01d7 }
            com.appsflyer.AFLogger.afRDLog(r0)     // Catch:{ all -> 0x01d7 }
            r10.setInstanceFollowRedirects(r8)     // Catch:{ all -> 0x01d7 }
            r10.setUseCaches(r8)     // Catch:{ all -> 0x01d7 }
            int r0 = r1.values     // Catch:{ all -> 0x01d7 }
            r10.setReadTimeout(r0)     // Catch:{ all -> 0x01d7 }
            int r0 = r1.values     // Catch:{ all -> 0x01d7 }
            r10.setConnectTimeout(r0)     // Catch:{ all -> 0x01d7 }
            java.lang.String r0 = "Content-Type"
            java.lang.String r9 = "application/json"
            r10.addRequestProperty(r0, r9)     // Catch:{ all -> 0x01d7 }
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.AFKeystoreWrapper     // Catch:{ all -> 0x01d7 }
            if (r0 == 0) goto L_0x0112
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x01d7 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x01d7 }
        L_0x00f6:
            boolean r9 = r0.hasNext()     // Catch:{ all -> 0x01d7 }
            if (r9 == 0) goto L_0x0112
            java.lang.Object r9 = r0.next()     // Catch:{ all -> 0x01d7 }
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9     // Catch:{ all -> 0x01d7 }
            java.lang.Object r11 = r9.getKey()     // Catch:{ all -> 0x01d7 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x01d7 }
            java.lang.Object r9 = r9.getValue()     // Catch:{ all -> 0x01d7 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x01d7 }
            r10.addRequestProperty(r11, r9)     // Catch:{ all -> 0x01d7 }
            goto L_0x00f6
        L_0x0112:
            r10.setDoOutput(r12)     // Catch:{ all -> 0x01d7 }
            java.lang.String r0 = "Content-Length"
            byte[] r9 = r1.valueOf     // Catch:{ all -> 0x01d7 }
            int r9 = r9.length     // Catch:{ all -> 0x01d7 }
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch:{ all -> 0x01d7 }
            r10.setRequestProperty(r0, r9)     // Catch:{ all -> 0x01d7 }
            java.io.OutputStream r0 = r10.getOutputStream()     // Catch:{ all -> 0x01d5 }
            boolean r9 = r0 instanceof java.io.BufferedOutputStream     // Catch:{ all -> 0x01d5 }
            r11 = 8192(0x2000, float:1.14794E-41)
            if (r9 == 0) goto L_0x012e
            java.io.BufferedOutputStream r0 = (java.io.BufferedOutputStream) r0     // Catch:{ all -> 0x01d5 }
            goto L_0x0134
        L_0x012e:
            java.io.BufferedOutputStream r9 = new java.io.BufferedOutputStream     // Catch:{ all -> 0x01d5 }
            r9.<init>(r0, r11)     // Catch:{ all -> 0x01d5 }
            r0 = r9
        L_0x0134:
            byte[] r9 = r1.valueOf     // Catch:{ all -> 0x01d5 }
            r0.write(r9)     // Catch:{ all -> 0x01d5 }
            r0.close()     // Catch:{ all -> 0x01d7 }
            boolean r0 = com.appsflyer.internal.AFc1tSDK.AFa1wSDK.valueOf(r10)     // Catch:{ all -> 0x01d7 }
            if (r0 == 0) goto L_0x0147
            java.io.InputStream r0 = r10.getInputStream()     // Catch:{ all -> 0x01d7 }
            goto L_0x014b
        L_0x0147:
            java.io.InputStream r0 = r10.getErrorStream()     // Catch:{ all -> 0x01d7 }
        L_0x014b:
            if (r0 == 0) goto L_0x0174
            java.nio.charset.Charset r9 = kotlin.text.b.f43366b     // Catch:{ all -> 0x01d7 }
            java.io.InputStreamReader r12 = new java.io.InputStreamReader     // Catch:{ all -> 0x01d7 }
            r12.<init>(r0, r9)     // Catch:{ all -> 0x01d7 }
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch:{ all -> 0x01d7 }
            r0.<init>(r12, r11)     // Catch:{ all -> 0x01d7 }
            java.util.List r13 = al.m.e(r0)     // Catch:{ all -> 0x01d7 }
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 63
            r21 = 0
            java.lang.String r9 = kotlin.collections.z.r0(r13, r14, r15, r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x01d7 }
            r0.close()     // Catch:{ all -> 0x01d7 }
            if (r9 != 0) goto L_0x0176
        L_0x0174:
            java.lang.String r9 = ""
        L_0x0176:
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x01d7 }
            long r11 = r11 - r6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d7 }
            java.lang.String r13 = "response code:"
            r0.<init>(r13)     // Catch:{ all -> 0x01d7 }
            int r13 = r10.getResponseCode()     // Catch:{ all -> 0x01d7 }
            r0.append(r13)     // Catch:{ all -> 0x01d7 }
            r13 = 32
            r0.append(r13)     // Catch:{ all -> 0x01d7 }
            java.lang.String r13 = r10.getResponseMessage()     // Catch:{ all -> 0x01d7 }
            r0.append(r13)     // Catch:{ all -> 0x01d7 }
            java.lang.String r13 = "\n\tbody:"
            r0.append(r13)     // Catch:{ all -> 0x01d7 }
            r0.append(r9)     // Catch:{ all -> 0x01d7 }
            r0.append(r2)     // Catch:{ all -> 0x01d7 }
            r0.append(r11)     // Catch:{ all -> 0x01d7 }
            java.lang.String r9 = "ms"
            r0.append(r9)     // Catch:{ all -> 0x01d7 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x01d7 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d7 }
            r9.<init>(r5)     // Catch:{ all -> 0x01d7 }
            int r11 = r10.hashCode()     // Catch:{ all -> 0x01d7 }
            r9.append(r11)     // Catch:{ all -> 0x01d7 }
            r9.append(r4)     // Catch:{ all -> 0x01d7 }
            r9.append(r0)     // Catch:{ all -> 0x01d7 }
            java.lang.String r0 = r9.toString()     // Catch:{ all -> 0x01d7 }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x01d7 }
            java.lang.String r0 = r3.concat(r0)     // Catch:{ all -> 0x01d7 }
            com.appsflyer.AFLogger.afRDLog(r0)     // Catch:{ all -> 0x01d7 }
            boolean r8 = com.appsflyer.internal.AFc1tSDK.AFa1wSDK.valueOf(r10)     // Catch:{ all -> 0x01d7 }
            r10.disconnect()
            goto L_0x0232
        L_0x01d5:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x01d7 }
        L_0x01d7:
            r0 = move-exception
            r9 = r10
            goto L_0x01e3
        L_0x01da:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ all -> 0x01e2 }
            java.lang.String r10 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            r0.<init>(r10)     // Catch:{ all -> 0x01e2 }
            throw r0     // Catch:{ all -> 0x01e2 }
        L_0x01e2:
            r0 = move-exception
        L_0x01e3:
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0233 }
            long r10 = r10 - r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0233 }
            java.lang.String r7 = "error: "
            r6.<init>(r7)     // Catch:{ all -> 0x0233 }
            r6.append(r0)     // Catch:{ all -> 0x0233 }
            r6.append(r2)     // Catch:{ all -> 0x0233 }
            r6.append(r10)     // Catch:{ all -> 0x0233 }
            java.lang.String r2 = "ms\n\t"
            r6.append(r2)     // Catch:{ all -> 0x0233 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0233 }
            r6.append(r0)     // Catch:{ all -> 0x0233 }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x0233 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0233 }
            r2.<init>(r5)     // Catch:{ all -> 0x0233 }
            if (r9 == 0) goto L_0x0214
            int r5 = r9.hashCode()     // Catch:{ all -> 0x0233 }
            goto L_0x0215
        L_0x0214:
            r5 = 0
        L_0x0215:
            r2.append(r5)     // Catch:{ all -> 0x0233 }
            r2.append(r4)     // Catch:{ all -> 0x0233 }
            r2.append(r0)     // Catch:{ all -> 0x0233 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0233 }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x0233 }
            java.lang.String r0 = r3.concat(r0)     // Catch:{ all -> 0x0233 }
            com.appsflyer.AFLogger.afRDLog(r0)     // Catch:{ all -> 0x0233 }
            if (r9 == 0) goto L_0x0232
            r9.disconnect()
        L_0x0232:
            return r8
        L_0x0233:
            r0 = move-exception
            if (r9 == 0) goto L_0x0239
            r9.disconnect()
        L_0x0239:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1pSDK.valueOf():boolean");
    }
}
