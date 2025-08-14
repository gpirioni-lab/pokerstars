package com.geocomply.internal;

import android.text.TextUtils;

public final class values {
    private String BuildConfig;
    private boolean CancelReason;
    private int ClientDeviceConfigListenerNotFoundException;
    private boolean CustomFields;
    private int fromCode;
    private int getCode;
    private String getCustomFields;
    private int getMessage;
    private int put;
    private long valueOf;
    private int values;

    public values() {
        this.BuildConfig = "";
        this.values = 0;
        this.valueOf = 0;
        this.CancelReason = false;
        this.getCustomFields = "";
    }

    private boolean keySet() {
        return this.CancelReason;
    }

    public final int BuildConfig() {
        return this.getCode;
    }

    public final String CancelReason() {
        return this.BuildConfig;
    }

    public final int ClientDeviceConfigListenerNotFoundException() {
        return this.fromCode;
    }

    public final boolean CustomFields() {
        return this.CustomFields;
    }

    public final boolean clear() {
        if (TextUtils.isEmpty(this.BuildConfig) || this.valueOf <= 0 || !keySet()) {
            return false;
        }
        return true;
    }

    public final String fromCode() {
        return this.getCustomFields;
    }

    public final long getCode() {
        return this.valueOf;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject getCustomFields() throws java.lang.Exception {
        /*
            r9 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "pvsUrl"
            java.lang.String r2 = r9.BuildConfig     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r1 = "pvsTimeout"
            int r2 = r9.values     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r1 = "pvsCloudProjectNumber"
            long r2 = r9.valueOf     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r1 = "pvsEnabled"
            boolean r2 = r9.keySet()     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r1 = "pvsRetryAttempts"
            int r2 = r9.getCode     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r1 = "pvsRecheckInterval"
            int r2 = r9.put     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r1 = "pvsMaximumWaitingDuration"
            int r2 = r9.ClientDeviceConfigListenerNotFoundException     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r1 = "pvsLongMaximumWaitingDuration"
            int r2 = r9.getMessage     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r1 = "pvsResponseClientValidTime"
            int r2 = r9.fromCode     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r1 = "writeLogAsynchronously"
            boolean r2 = r9.CustomFields()     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r1 = "pvsKey"
            java.lang.String r2 = r9.getCustomFields     // Catch:{ Exception -> 0x0057 }
            r0.put(r1, r2)     // Catch:{ Exception -> 0x0057 }
            return r0
        L_0x0057:
            r0 = move-exception
            java.lang.String r1 = "Error while converting PVS config to JSON: {0}."
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.String r4 = r0.getMessage()
            r5 = 0
            r3[r5] = r4
            r4 = 3
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x00a4 }
            r7 = 2
            r6[r7] = r3     // Catch:{ all -> 0x00a4 }
            r6[r2] = r1     // Catch:{ all -> 0x00a4 }
            r6[r5] = r0     // Catch:{ all -> 0x00a4 }
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x00a4 }
            int r1 = r1 >> 16
            int r1 = 41 - r1
            int r3 = android.view.KeyEvent.normalizeMetaState(r5)     // Catch:{ all -> 0x00a4 }
            int r3 = 10024 - r3
            int r8 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x00a4 }
            int r8 = r8 >> 16
            int r8 = r8 + 12278
            char r8 = (char) r8     // Catch:{ all -> 0x00a4 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r8)     // Catch:{ all -> 0x00a4 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x00a4 }
            java.lang.String r3 = "values"
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch:{ all -> 0x00a4 }
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            r4[r5] = r8     // Catch:{ all -> 0x00a4 }
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r4[r2] = r5     // Catch:{ all -> 0x00a4 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r4[r7] = r2     // Catch:{ all -> 0x00a4 }
            java.lang.reflect.Method r1 = r1.getMethod(r3, r4)     // Catch:{ all -> 0x00a4 }
            r2 = 0
            r1.invoke(r2, r6)     // Catch:{ all -> 0x00a4 }
            throw r0
        L_0x00a4:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00ac
            throw r1
        L_0x00ac:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.values.getCustomFields():org.json.JSONObject");
    }

    public final int getMessage() {
        return this.ClientDeviceConfigListenerNotFoundException;
    }

    public final int put() {
        return this.getMessage;
    }

    public final int valueOf() {
        return this.values;
    }

    public final int values() {
        return this.put;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.geocomply.internal.values getCode(@androidx.annotation.NonNull org.json.JSONObject r13) throws java.lang.Exception {
        /*
            java.lang.String r0 = "pvsKey"
            java.lang.String r1 = "writeLogAsynchronously"
            java.lang.String r2 = "pvsResponseClientValidTime"
            java.lang.String r3 = "pvsLongMaximumWaitingDuration"
            java.lang.String r4 = "pvsMaximumWaitingDuration"
            java.lang.String r5 = "pvsRecheckInterval"
            java.lang.String r6 = "pvsRetryAttempts"
            java.lang.String r7 = "pvsEnabled"
            java.lang.String r8 = "pvsCloudProjectNumber"
            java.lang.String r9 = "pvsTimeout"
            java.lang.String r10 = "pvsUrl"
            com.geocomply.internal.values r11 = new com.geocomply.internal.values
            r11.<init>()
            boolean r12 = r13.has(r10)     // Catch:{ Exception -> 0x00a0 }
            if (r12 == 0) goto L_0x0027
            java.lang.String r10 = r13.getString(r10)     // Catch:{ Exception -> 0x00a0 }
            r11.BuildConfig = r10     // Catch:{ Exception -> 0x00a0 }
        L_0x0027:
            boolean r10 = r13.has(r9)     // Catch:{ Exception -> 0x00a0 }
            if (r10 == 0) goto L_0x0033
            int r9 = r13.getInt(r9)     // Catch:{ Exception -> 0x00a0 }
            r11.values = r9     // Catch:{ Exception -> 0x00a0 }
        L_0x0033:
            boolean r9 = r13.has(r8)     // Catch:{ Exception -> 0x00a0 }
            if (r9 == 0) goto L_0x003f
            long r8 = r13.getLong(r8)     // Catch:{ Exception -> 0x00a0 }
            r11.valueOf = r8     // Catch:{ Exception -> 0x00a0 }
        L_0x003f:
            boolean r8 = r13.has(r7)     // Catch:{ Exception -> 0x00a0 }
            if (r8 == 0) goto L_0x004b
            boolean r7 = r13.getBoolean(r7)     // Catch:{ Exception -> 0x00a0 }
            r11.CancelReason = r7     // Catch:{ Exception -> 0x00a0 }
        L_0x004b:
            boolean r7 = r13.has(r6)     // Catch:{ Exception -> 0x00a0 }
            if (r7 == 0) goto L_0x0057
            int r6 = r13.getInt(r6)     // Catch:{ Exception -> 0x00a0 }
            r11.getCode = r6     // Catch:{ Exception -> 0x00a0 }
        L_0x0057:
            boolean r6 = r13.has(r5)     // Catch:{ Exception -> 0x00a0 }
            if (r6 == 0) goto L_0x0063
            int r5 = r13.getInt(r5)     // Catch:{ Exception -> 0x00a0 }
            r11.put = r5     // Catch:{ Exception -> 0x00a0 }
        L_0x0063:
            boolean r5 = r13.has(r4)     // Catch:{ Exception -> 0x00a0 }
            if (r5 == 0) goto L_0x006f
            int r4 = r13.getInt(r4)     // Catch:{ Exception -> 0x00a0 }
            r11.ClientDeviceConfigListenerNotFoundException = r4     // Catch:{ Exception -> 0x00a0 }
        L_0x006f:
            boolean r4 = r13.has(r3)     // Catch:{ Exception -> 0x00a0 }
            if (r4 == 0) goto L_0x007b
            int r3 = r13.getInt(r3)     // Catch:{ Exception -> 0x00a0 }
            r11.getMessage = r3     // Catch:{ Exception -> 0x00a0 }
        L_0x007b:
            boolean r3 = r13.has(r2)     // Catch:{ Exception -> 0x00a0 }
            if (r3 == 0) goto L_0x0087
            int r2 = r13.getInt(r2)     // Catch:{ Exception -> 0x00a0 }
            r11.fromCode = r2     // Catch:{ Exception -> 0x00a0 }
        L_0x0087:
            boolean r2 = r13.has(r1)     // Catch:{ Exception -> 0x00a0 }
            if (r2 == 0) goto L_0x0093
            boolean r1 = r13.getBoolean(r1)     // Catch:{ Exception -> 0x00a0 }
            r11.CustomFields = r1     // Catch:{ Exception -> 0x00a0 }
        L_0x0093:
            boolean r1 = r13.has(r0)     // Catch:{ Exception -> 0x00a0 }
            if (r1 == 0) goto L_0x009f
            java.lang.String r13 = r13.getString(r0)     // Catch:{ Exception -> 0x00a0 }
            r11.getCustomFields = r13     // Catch:{ Exception -> 0x00a0 }
        L_0x009f:
            return r11
        L_0x00a0:
            r13 = move-exception
            java.lang.String r0 = "Error while converting JSON to PVS config: {0}."
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = r13.getMessage()
            r4 = 0
            r2[r4] = r3
            r3 = 3
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x00f3 }
            r6 = 2
            r5[r6] = r2     // Catch:{ all -> 0x00f3 }
            r5[r1] = r0     // Catch:{ all -> 0x00f3 }
            r5[r4] = r13     // Catch:{ all -> 0x00f3 }
            long r7 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x00f3 }
            r9 = -1
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            int r0 = 56 - r0
            int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x00f3 }
            int r2 = r2 >> 16
            int r2 = 10569 - r2
            r7 = 55035(0xd6fb, float:7.712E-41)
            int r8 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x00f3 }
            int r8 = r8 >> 16
            int r8 = r8 + r7
            char r7 = (char) r8     // Catch:{ all -> 0x00f3 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r2, r7)     // Catch:{ all -> 0x00f3 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00f3 }
            java.lang.String r2 = "CancelReason"
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x00f3 }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r3[r4] = r7     // Catch:{ all -> 0x00f3 }
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            r3[r1] = r4     // Catch:{ all -> 0x00f3 }
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            r3[r6] = r1     // Catch:{ all -> 0x00f3 }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r3)     // Catch:{ all -> 0x00f3 }
            r1 = 0
            r0.invoke(r1, r5)     // Catch:{ all -> 0x00f3 }
            throw r13
        L_0x00f3:
            r13 = move-exception
            java.lang.Throwable r0 = r13.getCause()
            if (r0 == 0) goto L_0x00fb
            throw r0
        L_0x00fb:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.values.getCode(org.json.JSONObject):com.geocomply.internal.values");
    }

    public values(String str, int i10, long j10, boolean z10, int i11, int i12, int i13, int i14, int i15, boolean z11, String str2) {
        this.BuildConfig = str;
        this.values = i10;
        this.valueOf = j10;
        this.CancelReason = z10;
        this.getCode = i11;
        this.put = i12;
        this.ClientDeviceConfigListenerNotFoundException = i13;
        this.getMessage = i14;
        this.fromCode = i15;
        this.CustomFields = z11;
        this.getCustomFields = str2;
    }
}
