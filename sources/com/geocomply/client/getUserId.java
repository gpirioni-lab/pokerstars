package com.geocomply.client;

public final class getUserId {
    public String BuildConfig = "";
    public long CancelReason = 0;
    public int getCode = -1;
    public String valueOf;
    public int values = -1;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.geocomply.client.getUserId getCode(@androidx.annotation.NonNull org.json.JSONObject r8) throws java.lang.Exception {
        /*
            java.lang.String r0 = "adaptiveConfigLevelName"
            java.lang.String r1 = "endTimestampMs"
            java.lang.String r2 = "bufferTime"
            java.lang.String r3 = "geolocateIn"
            com.geocomply.client.getUserId r4 = new com.geocomply.client.getUserId
            r4.<init>()
            boolean r5 = r8.has(r3)     // Catch:{ Exception -> 0x003e }
            if (r5 == 0) goto L_0x0019
            int r3 = r8.getInt(r3)     // Catch:{ Exception -> 0x003e }
            r4.values = r3     // Catch:{ Exception -> 0x003e }
        L_0x0019:
            boolean r3 = r8.has(r2)     // Catch:{ Exception -> 0x003e }
            if (r3 == 0) goto L_0x0025
            int r2 = r8.getInt(r2)     // Catch:{ Exception -> 0x003e }
            r4.getCode = r2     // Catch:{ Exception -> 0x003e }
        L_0x0025:
            boolean r2 = r8.has(r1)     // Catch:{ Exception -> 0x003e }
            if (r2 == 0) goto L_0x0031
            long r1 = r8.getLong(r1)     // Catch:{ Exception -> 0x003e }
            r4.CancelReason = r1     // Catch:{ Exception -> 0x003e }
        L_0x0031:
            boolean r1 = r8.has(r0)     // Catch:{ Exception -> 0x003e }
            if (r1 == 0) goto L_0x003d
            java.lang.String r8 = r8.getString(r0)     // Catch:{ Exception -> 0x003e }
            r4.BuildConfig = r8     // Catch:{ Exception -> 0x003e }
        L_0x003d:
            return r4
        L_0x003e:
            r8 = move-exception
            java.lang.String r0 = "An error occurred while convert json to TransactionInfo. Details: {0}."
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = r8.getMessage()
            r4 = 0
            r2[r4] = r3
            r3 = 3
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x008e }
            r6 = 2
            r5[r6] = r2     // Catch:{ all -> 0x008e }
            r5[r1] = r0     // Catch:{ all -> 0x008e }
            r5[r4] = r8     // Catch:{ all -> 0x008e }
            r0 = 0
            float r2 = android.graphics.PointF.length(r0, r0)     // Catch:{ all -> 0x008e }
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            int r0 = 41 - r0
            java.lang.String r2 = ""
            r7 = 48
            int r2 = android.text.TextUtils.indexOf(r2, r7, r4)     // Catch:{ all -> 0x008e }
            int r2 = 10023 - r2
            int r7 = android.view.View.combineMeasuredStates(r4, r4)     // Catch:{ all -> 0x008e }
            int r7 = 12278 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x008e }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r2, r7)     // Catch:{ all -> 0x008e }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x008e }
            java.lang.String r2 = "values"
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x008e }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r3[r4] = r7     // Catch:{ all -> 0x008e }
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            r3[r1] = r4     // Catch:{ all -> 0x008e }
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            r3[r6] = r1     // Catch:{ all -> 0x008e }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r3)     // Catch:{ all -> 0x008e }
            r1 = 0
            r0.invoke(r1, r5)     // Catch:{ all -> 0x008e }
            throw r8
        L_0x008e:
            r8 = move-exception
            java.lang.Throwable r0 = r8.getCause()
            if (r0 == 0) goto L_0x0096
            throw r0
        L_0x0096:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.getUserId.getCode(org.json.JSONObject):com.geocomply.client.getUserId");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject CancelReason() throws java.lang.Exception {
        /*
            r12 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "geolocateIn"
            int r2 = r12.values     // Catch:{ Exception -> 0x0022 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0022 }
            java.lang.String r1 = "bufferTime"
            int r2 = r12.getCode     // Catch:{ Exception -> 0x0022 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0022 }
            java.lang.String r1 = "endTimestampMs"
            long r2 = r12.CancelReason     // Catch:{ Exception -> 0x0022 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0022 }
            java.lang.String r1 = "adaptiveConfigLevelName"
            java.lang.String r2 = r12.BuildConfig     // Catch:{ Exception -> 0x0022 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0022 }
            return r0
        L_0x0022:
            r0 = move-exception
            java.lang.String r1 = "An error occurred while convert TransactionInfo to json. Details: {0}."
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.String r4 = r0.getMessage()
            r5 = 0
            r3[r5] = r4
            r4 = 3
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x0075 }
            r7 = 2
            r6[r7] = r3     // Catch:{ all -> 0x0075 }
            r6[r2] = r1     // Catch:{ all -> 0x0075 }
            r6[r5] = r0     // Catch:{ all -> 0x0075 }
            java.lang.String r1 = ""
            r3 = 48
            int r1 = android.text.TextUtils.indexOf(r1, r3, r5, r5)     // Catch:{ all -> 0x0075 }
            int r1 = r1 + 42
            long r8 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0075 }
            r10 = 0
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r3 = r3 + 10023
            int r8 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0075 }
            int r8 = r8 >> 16
            int r8 = r8 + 12278
            char r8 = (char) r8     // Catch:{ all -> 0x0075 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r8)     // Catch:{ all -> 0x0075 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0075 }
            java.lang.String r3 = "values"
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch:{ all -> 0x0075 }
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            r4[r5] = r8     // Catch:{ all -> 0x0075 }
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r4[r2] = r5     // Catch:{ all -> 0x0075 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r4[r7] = r2     // Catch:{ all -> 0x0075 }
            java.lang.reflect.Method r1 = r1.getMethod(r3, r4)     // Catch:{ all -> 0x0075 }
            r2 = 0
            r1.invoke(r2, r6)     // Catch:{ all -> 0x0075 }
            throw r0
        L_0x0075:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x007d
            throw r1
        L_0x007d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.getUserId.CancelReason():org.json.JSONObject");
    }

    public final int valueOf() {
        return this.getCode;
    }

    public final int values() {
        return this.values;
    }
}
