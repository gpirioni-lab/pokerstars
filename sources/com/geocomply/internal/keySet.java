package com.geocomply.internal;

import java.util.HashMap;

public final class keySet extends HashMap<String, Boolean> {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.geocomply.internal.keySet getCode(java.lang.String r8) {
        /*
            r0 = 0
            if (r8 == 0) goto L_0x0077
            r1 = 0
            boolean r2 = r8.isEmpty()     // Catch:{ Exception -> 0x0025 }
            if (r2 == 0) goto L_0x000b
            goto L_0x0077
        L_0x000b:
            com.geocomply.internal.keySet r2 = new com.geocomply.internal.keySet     // Catch:{ Exception -> 0x0025 }
            r2.<init>()     // Catch:{ Exception -> 0x0025 }
            java.lang.String r3 = ","
            java.lang.String[] r8 = r8.split(r3)     // Catch:{ Exception -> 0x0025 }
            int r3 = r8.length     // Catch:{ Exception -> 0x0025 }
            r4 = 0
        L_0x0018:
            if (r4 >= r3) goto L_0x0024
            r5 = r8[r4]     // Catch:{ Exception -> 0x0025 }
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0025 }
            r2.put(r5, r6)     // Catch:{ Exception -> 0x0025 }
            int r4 = r4 + 1
            goto L_0x0018
        L_0x0024:
            return r2
        L_0x0025:
            r8 = move-exception
            java.lang.String r2 = "An exception occurred while parsing white list testing app. Details: {0}"
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r5 = r8.getMessage()
            r4[r1] = r5
            r5 = 3
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x006e }
            r7 = 2
            r6[r7] = r4     // Catch:{ all -> 0x006e }
            r6[r3] = r2     // Catch:{ all -> 0x006e }
            r6[r1] = r8     // Catch:{ all -> 0x006e }
            int r8 = android.view.KeyEvent.getDeadChar(r1, r1)     // Catch:{ all -> 0x006e }
            int r8 = 41 - r8
            int r2 = android.view.View.MeasureSpec.getMode(r1)     // Catch:{ all -> 0x006e }
            int r2 = 10024 - r2
            int r4 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x006e }
            int r4 = r4 >> 16
            int r4 = 12278 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x006e }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r2, r4)     // Catch:{ all -> 0x006e }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x006e }
            java.lang.String r2 = "values"
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch:{ all -> 0x006e }
            java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
            r4[r1] = r5     // Catch:{ all -> 0x006e }
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r4[r3] = r1     // Catch:{ all -> 0x006e }
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            r4[r7] = r1     // Catch:{ all -> 0x006e }
            java.lang.reflect.Method r8 = r8.getMethod(r2, r4)     // Catch:{ all -> 0x006e }
            r8.invoke(r0, r6)     // Catch:{ all -> 0x006e }
            return r0
        L_0x006e:
            r8 = move-exception
            java.lang.Throwable r0 = r8.getCause()
            if (r0 == 0) goto L_0x0076
            throw r0
        L_0x0076:
            throw r8
        L_0x0077:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.keySet.getCode(java.lang.String):com.geocomply.internal.keySet");
    }
}
