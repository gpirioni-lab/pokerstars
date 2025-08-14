package com.geocomply.internal;

import com.geocomply.interfaces.ILogger;

public final class onStopUpdating$27056$4 extends GeoComplyClient<Void> {
    private /* synthetic */ String CancelReason;
    private /* synthetic */ String getCode;
    private /* synthetic */ ILogger values$16439d6;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public onStopUpdating$27056$4(ILogger iLogger, Void[] voidArr, String str, String str2) {
        super(voidArr);
        this.values$16439d6 = iLogger;
        this.CancelReason = str;
        this.getCode = str2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.geocomply.internal.GeoComplyClient.valueOf valueOf() {
        /*
            r12 = this;
            com.geocomply.interfaces.ILogger r0 = r12.values$16439d6     // Catch:{ Exception -> 0x0050 }
            java.lang.String r1 = r12.CancelReason     // Catch:{ Exception -> 0x0050 }
            r2 = 1
            java.lang.String[] r3 = new java.lang.String[r2]     // Catch:{ Exception -> 0x0050 }
            java.lang.String r4 = r12.getCode     // Catch:{ Exception -> 0x0050 }
            r5 = 0
            r3[r5] = r4     // Catch:{ Exception -> 0x0050 }
            r4 = 2
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x0047 }
            r6[r2] = r3     // Catch:{ all -> 0x0047 }
            r6[r5] = r1     // Catch:{ all -> 0x0047 }
            float r1 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0047 }
            r3 = 0
            r7 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = r1 + 42
            int r3 = android.widget.ExpandableListView.getPackedPositionChild(r7)     // Catch:{ all -> 0x0047 }
            int r3 = 10251 - r3
            long r9 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0047 }
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            int r7 = 1 - r11
            char r7 = (char) r7     // Catch:{ all -> 0x0047 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r7)     // Catch:{ all -> 0x0047 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0047 }
            java.lang.String r3 = "BuildConfig"
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch:{ all -> 0x0047 }
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            r4[r5] = r7     // Catch:{ all -> 0x0047 }
            java.lang.Class<java.lang.String[]> r5 = java.lang.String[].class
            r4[r2] = r5     // Catch:{ all -> 0x0047 }
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r3, r4)     // Catch:{ all -> 0x0047 }
            r1.invoke(r0, r6)     // Catch:{ all -> 0x0047 }
            goto L_0x0050
        L_0x0047:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0050 }
            if (r1 == 0) goto L_0x004f
            throw r1     // Catch:{ Exception -> 0x0050 }
        L_0x004f:
            throw r0     // Catch:{ Exception -> 0x0050 }
        L_0x0050:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onStopUpdating$27056$4.valueOf():com.geocomply.internal.GeoComplyClient$valueOf");
    }
}
