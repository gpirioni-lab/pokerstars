package com.geocomply.internal;

import com.geocomply.interfaces.ILogger;

public final class NetworkConnectionException$19972$2 extends GeoComplyClient<Void> {
    private /* synthetic */ String BuildConfig;
    private /* synthetic */ ILogger CancelReason$2df9d926;
    private /* synthetic */ String getCode;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NetworkConnectionException$19972$2(ILogger iLogger, Void[] voidArr, String str, String str2) {
        super(voidArr);
        this.CancelReason$2df9d926 = iLogger;
        this.getCode = str;
        this.BuildConfig = str2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.geocomply.internal.GeoComplyClient.valueOf valueOf() {
        /*
            r9 = this;
            java.lang.String r0 = ""
            com.geocomply.interfaces.ILogger r1 = r9.CancelReason$2df9d926     // Catch:{ Exception -> 0x004f }
            java.lang.String r2 = r9.getCode     // Catch:{ Exception -> 0x004f }
            r3 = 1
            java.lang.String[] r4 = new java.lang.String[r3]     // Catch:{ Exception -> 0x004f }
            java.lang.String r5 = r9.BuildConfig     // Catch:{ Exception -> 0x004f }
            r6 = 0
            r4[r6] = r5     // Catch:{ Exception -> 0x004f }
            r5 = 2
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x0046 }
            r7[r3] = r4     // Catch:{ all -> 0x0046 }
            r7[r6] = r2     // Catch:{ all -> 0x0046 }
            int r2 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0046 }
            int r2 = r2 >> 16
            int r2 = r2 + 55
            int r4 = android.os.Process.getGidForName(r0)     // Catch:{ all -> 0x0046 }
            int r4 = r4 + 10570
            r8 = 55035(0xd6fb, float:7.712E-41)
            int r0 = android.view.KeyEvent.keyCodeFromString(r0)     // Catch:{ all -> 0x0046 }
            int r8 = r8 - r0
            char r0 = (char) r8     // Catch:{ all -> 0x0046 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r2, r4, r0)     // Catch:{ all -> 0x0046 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0046 }
            java.lang.String r2 = "getCode"
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch:{ all -> 0x0046 }
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r4[r6] = r5     // Catch:{ all -> 0x0046 }
            java.lang.Class<java.lang.String[]> r5 = java.lang.String[].class
            r4[r3] = r5     // Catch:{ all -> 0x0046 }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r4)     // Catch:{ all -> 0x0046 }
            r0.invoke(r1, r7)     // Catch:{ all -> 0x0046 }
            goto L_0x004f
        L_0x0046:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x004f }
            if (r1 == 0) goto L_0x004e
            throw r1     // Catch:{ Exception -> 0x004f }
        L_0x004e:
            throw r0     // Catch:{ Exception -> 0x004f }
        L_0x004f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.NetworkConnectionException$19972$2.valueOf():com.geocomply.internal.GeoComplyClient$valueOf");
    }
}
