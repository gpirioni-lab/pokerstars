package com.geocomply.internal;

import java.util.HashMap;

public final class getCustomFields {
    private static int ClientDeviceConfigListenerNotFoundException = 1;
    private static int CustomFields = 0;
    private static long put = -5818794421003119601L;
    public int BuildConfig = 15000;
    public boolean CancelReason = false;
    public HashMap<String, Boolean> getCode;
    public boolean valueOf = true;
    public int values = 0;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.geocomply.internal.getCustomFields BuildConfig(java.lang.String r9, java.lang.String r10) {
        /*
            com.geocomply.internal.getCustomFields r0 = new com.geocomply.internal.getCustomFields
            r0.<init>()
            r1 = 2
            r2 = 1
            r3 = 0
            boolean r4 = android.text.TextUtils.isEmpty(r9)     // Catch:{ Exception -> 0x00cb }
            r5 = 73
            if (r4 != 0) goto L_0x0012
            r4 = 6
            goto L_0x0014
        L_0x0012:
            r4 = 73
        L_0x0014:
            if (r4 == r5) goto L_0x0032
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ Exception -> 0x00cb }
            r4 = 81
            if (r9 != r2) goto L_0x0021
            r9 = 81
            goto L_0x0022
        L_0x0021:
            r9 = 0
        L_0x0022:
            if (r9 == r4) goto L_0x0026
            r9 = 0
            goto L_0x0030
        L_0x0026:
            int r9 = CustomFields
            int r9 = r9 + 41
            int r4 = r9 % 128
            ClientDeviceConfigListenerNotFoundException = r4
            int r9 = r9 % r1
            r9 = 1
        L_0x0030:
            r0.valueOf = r9     // Catch:{ Exception -> 0x00cb }
        L_0x0032:
            boolean r9 = android.text.TextUtils.isEmpty(r10)     // Catch:{ Exception -> 0x00cb }
            if (r9 != 0) goto L_0x0114
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ Exception -> 0x00cb }
            r9.<init>(r10)     // Catch:{ Exception -> 0x00cb }
            java.lang.String r10 = "enabled"
            org.json.JSONObject r10 = r9.optJSONObject(r10)     // Catch:{ Exception -> 0x00cb }
            if (r10 == 0) goto L_0x0083
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ Exception -> 0x00cb }
            r4.<init>()     // Catch:{ Exception -> 0x00cb }
            r0.getCode = r4     // Catch:{ Exception -> 0x00cb }
            java.util.Iterator r4 = r10.keys()     // Catch:{ Exception -> 0x00cb }
        L_0x0050:
            boolean r5 = r4.hasNext()     // Catch:{ Exception -> 0x00cb }
            if (r5 == 0) goto L_0x0058
            r5 = 0
            goto L_0x0059
        L_0x0058:
            r5 = 1
        L_0x0059:
            if (r5 == 0) goto L_0x005c
            goto L_0x0083
        L_0x005c:
            java.lang.Object r5 = r4.next()     // Catch:{ Exception -> 0x00cb }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x00cb }
            int r6 = r10.getInt(r5)     // Catch:{ Exception -> 0x00cb }
            if (r6 != r2) goto L_0x006a
            r6 = 1
            goto L_0x006b
        L_0x006a:
            r6 = 0
        L_0x006b:
            if (r6 == 0) goto L_0x0078
            int r6 = ClientDeviceConfigListenerNotFoundException
            int r6 = r6 + 9
            int r7 = r6 % 128
            CustomFields = r7
            int r6 = r6 % r1
            r6 = 1
            goto L_0x0079
        L_0x0078:
            r6 = 0
        L_0x0079:
            java.util.HashMap<java.lang.String, java.lang.Boolean> r7 = r0.getCode     // Catch:{ Exception -> 0x00cb }
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch:{ Exception -> 0x00cb }
            r7.put(r5, r6)     // Catch:{ Exception -> 0x00cb }
            goto L_0x0050
        L_0x0083:
            java.lang.String r10 = "疇鸲?ᩬ痳੔꘤◔稌ꁄ"
            long r4 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)     // Catch:{ Exception -> 0x00cb }
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            int r8 = r8 + r2
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x00cb }
            getCode(r10, r8, r4)     // Catch:{ Exception -> 0x00cb }
            r10 = r4[r3]     // Catch:{ Exception -> 0x00cb }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ Exception -> 0x00cb }
            java.lang.String r10 = r10.intern()     // Catch:{ Exception -> 0x00cb }
            int r10 = r9.optInt(r10)     // Catch:{ Exception -> 0x00cb }
            r0.values = r10     // Catch:{ Exception -> 0x00cb }
            java.lang.String r10 = "minimum_interval"
            int r10 = r9.optInt(r10)     // Catch:{ Exception -> 0x00cb }
            r0.BuildConfig = r10     // Catch:{ Exception -> 0x00cb }
            java.lang.String r10 = "cache_enabled"
            int r9 = r9.optInt(r10)     // Catch:{ Exception -> 0x00cb }
            if (r9 != r2) goto L_0x00c7
            int r9 = CustomFields
            int r9 = r9 + 49
            int r10 = r9 % 128
            ClientDeviceConfigListenerNotFoundException = r10
            int r9 = r9 % r1
            r10 = 61
            if (r9 != 0) goto L_0x00c1
            r9 = 61
            goto L_0x00c3
        L_0x00c1:
            r9 = 37
        L_0x00c3:
            if (r9 == r10) goto L_0x00c7
            r9 = 1
            goto L_0x00c8
        L_0x00c7:
            r9 = 0
        L_0x00c8:
            r0.CancelReason = r9     // Catch:{ Exception -> 0x00cb }
            goto L_0x0114
        L_0x00cb:
            r9 = move-exception
            java.lang.String r10 = "An exception occurred while parsing pre-scan wifi configs. Details: {0}"
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r5 = r9.getMessage()
            r4[r3] = r5
            r5 = 3
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0115 }
            r6[r1] = r4     // Catch:{ all -> 0x0115 }
            r6[r2] = r10     // Catch:{ all -> 0x0115 }
            r6[r3] = r9     // Catch:{ all -> 0x0115 }
            java.lang.String r9 = ""
            int r9 = android.view.MotionEvent.axisFromString(r9)     // Catch:{ all -> 0x0115 }
            int r9 = 40 - r9
            int r10 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0115 }
            int r10 = r10 >> 16
            int r10 = 10024 - r10
            int r4 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x0115 }
            int r4 = 12278 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x0115 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r4)     // Catch:{ all -> 0x0115 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0115 }
            java.lang.String r10 = "values"
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch:{ all -> 0x0115 }
            java.lang.Class<java.lang.Throwable> r5 = java.lang.Throwable.class
            r4[r3] = r5     // Catch:{ all -> 0x0115 }
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r4[r2] = r3     // Catch:{ all -> 0x0115 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r4[r1] = r2     // Catch:{ all -> 0x0115 }
            java.lang.reflect.Method r9 = r9.getMethod(r10, r4)     // Catch:{ all -> 0x0115 }
            r10 = 0
            r9.invoke(r10, r6)     // Catch:{ all -> 0x0115 }
        L_0x0114:
            return r0
        L_0x0115:
            r9 = move-exception
            java.lang.Throwable r10 = r9.getCause()
            if (r10 == 0) goto L_0x011d
            throw r10
        L_0x011d:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getCustomFields.BuildConfig(java.lang.String, java.lang.String):com.geocomply.internal.getCustomFields");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getCode(java.lang.String r8, int r9, java.lang.Object[] r10) {
        /*
            if (r8 == 0) goto L_0x0006
            char[] r8 = r8.toCharArray()
        L_0x0006:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.geocomply.internal.OneTimeWorkRequest.values
            monitor-enter(r0)
            long r1 = put     // Catch:{ all -> 0x0046 }
            char[] r8 = com.geocomply.internal.OneTimeWorkRequest.CancelReason(r1, r8, r9)     // Catch:{ all -> 0x0046 }
            r9 = 4
            com.geocomply.internal.OneTimeWorkRequest.getCode = r9     // Catch:{ all -> 0x0046 }
        L_0x0014:
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            int r2 = r8.length     // Catch:{ all -> 0x0046 }
            if (r1 >= r2) goto L_0x003a
            int r1 = r1 + -4
            com.geocomply.internal.OneTimeWorkRequest.CancelReason = r1     // Catch:{ all -> 0x0046 }
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            char r2 = r8[r1]     // Catch:{ all -> 0x0046 }
            int r3 = r1 % 4
            char r3 = r8[r3]     // Catch:{ all -> 0x0046 }
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x0046 }
            int r4 = com.geocomply.internal.OneTimeWorkRequest.CancelReason     // Catch:{ all -> 0x0046 }
            long r4 = (long) r4     // Catch:{ all -> 0x0046 }
            long r6 = put     // Catch:{ all -> 0x0046 }
            long r4 = r4 * r6
            long r2 = r2 ^ r4
            int r3 = (int) r2     // Catch:{ all -> 0x0046 }
            char r2 = (char) r3     // Catch:{ all -> 0x0046 }
            r8[r1] = r2     // Catch:{ all -> 0x0046 }
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            int r1 = r1 + 1
            com.geocomply.internal.OneTimeWorkRequest.getCode = r1     // Catch:{ all -> 0x0046 }
            goto L_0x0014
        L_0x003a:
            java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0046 }
            int r2 = r8.length     // Catch:{ all -> 0x0046 }
            int r2 = r2 - r9
            r1.<init>(r8, r9, r2)     // Catch:{ all -> 0x0046 }
            monitor-exit(r0)     // Catch:{ all -> 0x0046 }
            r8 = 0
            r10[r8] = r1
            return
        L_0x0046:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getCustomFields.getCode(java.lang.String, int, java.lang.Object[]):void");
    }

    public final boolean CancelReason(String str) {
        int i10 = ClientDeviceConfigListenerNotFoundException + 13;
        CustomFields = i10 % 128;
        int i11 = i10 % 2;
        HashMap<String, Boolean> hashMap = this.getCode;
        if (!(hashMap != null) || !Boolean.TRUE.equals(hashMap.get(str))) {
            return false;
        }
        int i12 = CustomFields + 53;
        ClientDeviceConfigListenerNotFoundException = i12 % 128;
        int i13 = i12 % 2;
        return true;
    }
}
