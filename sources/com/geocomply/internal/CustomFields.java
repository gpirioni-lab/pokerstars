package com.geocomply.internal;

public final class CustomFields {
    private static char BuildConfig = '턋';
    private static char ClientDeviceConfigListenerNotFoundException = '귳';
    private static char CustomFields = '';
    private static int getMessage = 1;
    private static int put = 0;
    private static char valueOf = '⭂';
    private long CancelReason = 0;
    private int getCode = -1;
    private long values = 0;

    private boolean fromCode() {
        long j10 = this.CancelReason;
        if (j10 == 0) {
            int i10 = getMessage + 49;
            put = i10 % 128;
            int i11 = i10 % 2;
            if (this.values > j10) {
                return true;
            }
        }
        int i12 = put + 105;
        getMessage = i12 % 128;
        if (i12 % 2 != 0) {
            return false;
        }
        int i13 = 80 / 0;
        return false;
    }

    private boolean getMessage() {
        if ((this.CancelReason > this.values ? (char) 8 : 18) != 8) {
            return false;
        }
        int i10 = put + 47;
        int i11 = i10 % 128;
        getMessage = i11;
        int i12 = i10 % 2;
        int i13 = i11 + 93;
        put = i13 % 128;
        if (!(i13 % 2 != 0)) {
            return true;
        }
        int i14 = 9 / 0;
        return true;
    }

    private int put() {
        int i10 = getMessage + 15;
        put = i10 % 128;
        if ((i10 % 2 != 0 ? '8' : 'G') != '8') {
            return this.getCode;
        }
        int i11 = 63 / 0;
        return this.getCode;
    }

    public final long BuildConfig() {
        boolean z10;
        int i10 = put + 63;
        getMessage = i10 % 128;
        int i11 = i10 % 2;
        boolean z11 = false;
        if (getMessage()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            int i12 = put + 5;
            getMessage = i12 % 128;
            int i13 = i12 % 2;
            return 0;
        }
        int i14 = getMessage + 55;
        put = i14 % 128;
        if (i14 % 2 == 0) {
            z11 = true;
        }
        if (!z11) {
            return this.CancelReason * this.values;
        }
        return this.CancelReason - this.values;
    }

    public final String CancelReason() {
        if ((this.getCode == -1 ? 'V' : 'b') != 'b') {
            int i10 = put + 77;
            getMessage = i10 % 128;
            if ((i10 % 2 == 0 ? '/' : 20) == 20) {
                return "";
            }
            throw null;
        }
        String valueOf2 = String.valueOf(put());
        int i11 = put + 17;
        getMessage = i11 % 128;
        if ((i11 % 2 == 0 ? 'O' : 'J') != 'O') {
            return valueOf2;
        }
        int i12 = 55 / 0;
        return valueOf2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject ClientDeviceConfigListenerNotFoundException() throws java.lang.Exception {
        /*
            r9 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r1 = 2
            r2 = 1
            r3 = 0
            java.lang.String r4 = "ౘ줹?죩譂?Ⴎۨ"
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r3)     // Catch:{ Exception -> 0x0075 }
            int r5 = r5 + 11
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x0075 }
            values(r4, r5, r6)     // Catch:{ Exception -> 0x0075 }
            r4 = r6[r3]     // Catch:{ Exception -> 0x0075 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x0075 }
            java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x0075 }
            int r5 = r9.getCode     // Catch:{ Exception -> 0x0075 }
            r0.put(r4, r5)     // Catch:{ Exception -> 0x0075 }
            java.lang.String r4 = "뉏뼶蝧ኦ쨹禂俞"
            java.lang.String r5 = ""
            int r5 = android.text.TextUtils.getOffsetAfter(r5, r3)     // Catch:{ Exception -> 0x0075 }
            int r5 = r5 + 8
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x0075 }
            values(r4, r5, r6)     // Catch:{ Exception -> 0x0075 }
            r4 = r6[r3]     // Catch:{ Exception -> 0x0075 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x0075 }
            java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x0075 }
            long r5 = r9.values     // Catch:{ Exception -> 0x0075 }
            r0.put(r4, r5)     // Catch:{ Exception -> 0x0075 }
            java.lang.String r4 = "㶏藻뭳俞"
            int r5 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ Exception -> 0x0075 }
            int r5 = 6 - r5
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x0075 }
            values(r4, r5, r6)     // Catch:{ Exception -> 0x0075 }
            r4 = r6[r3]     // Catch:{ Exception -> 0x0075 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x0075 }
            java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x0075 }
            long r5 = r9.CancelReason     // Catch:{ Exception -> 0x0075 }
            r0.put(r4, r5)     // Catch:{ Exception -> 0x0075 }
            int r4 = getMessage
            int r5 = r4 + 31
            int r6 = r5 % 128
            put = r6
            int r5 = r5 % r1
            int r4 = r4 + 105
            int r5 = r4 % 128
            put = r5
            int r4 = r4 % r1
            if (r4 == 0) goto L_0x006b
            goto L_0x006c
        L_0x006b:
            r2 = 0
        L_0x006c:
            if (r2 == 0) goto L_0x0074
            r1 = 12
            int r1 = r1 / r3
            return r0
        L_0x0072:
            r0 = move-exception
            throw r0
        L_0x0074:
            return r0
        L_0x0075:
            r0 = move-exception
            java.lang.String r4 = "Error while converting PVS info to JSON: {0}."
            java.lang.Object[] r5 = new java.lang.Object[r2]
            java.lang.String r6 = r0.getMessage()
            r5[r3] = r6
            r6 = 3
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x00bd }
            r7[r1] = r5     // Catch:{ all -> 0x00bd }
            r7[r2] = r4     // Catch:{ all -> 0x00bd }
            r7[r3] = r0     // Catch:{ all -> 0x00bd }
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x00bd }
            int r4 = r4 >> 16
            int r4 = r4 + 41
            int r5 = android.view.View.resolveSizeAndState(r3, r3, r3)     // Catch:{ all -> 0x00bd }
            int r5 = 10024 - r5
            int r8 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x00bd }
            int r8 = 12278 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x00bd }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r8)     // Catch:{ all -> 0x00bd }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x00bd }
            java.lang.String r5 = "values"
            java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch:{ all -> 0x00bd }
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            r6[r3] = r8     // Catch:{ all -> 0x00bd }
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r6[r2] = r3     // Catch:{ all -> 0x00bd }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r6[r1] = r2     // Catch:{ all -> 0x00bd }
            java.lang.reflect.Method r1 = r4.getMethod(r5, r6)     // Catch:{ all -> 0x00bd }
            r2 = 0
            r1.invoke(r2, r7)     // Catch:{ all -> 0x00bd }
            throw r0
        L_0x00bd:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00c5
            throw r1
        L_0x00c5:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.CustomFields.ClientDeviceConfigListenerNotFoundException():org.json.JSONObject");
    }

    public final long getCode() {
        int i10 = getMessage;
        int i11 = i10 + 29;
        put = i11 % 128;
        int i12 = i11 % 2;
        long j10 = this.values;
        int i13 = i10 + 99;
        put = i13 % 128;
        int i14 = i13 % 2;
        return j10;
    }

    public final void valueOf(int i10) {
        int i11 = put + 73;
        int i12 = i11 % 128;
        getMessage = i12;
        int i13 = i11 % 2;
        this.getCode = i10;
        int i14 = i12 + 79;
        put = i14 % 128;
        int i15 = i14 % 2;
    }

    public final long values() {
        int i10 = getMessage + 39;
        int i11 = i10 % 128;
        put = i11;
        int i12 = i10 % 2;
        long j10 = this.CancelReason;
        int i13 = i11 + 21;
        getMessage = i13 % 128;
        int i14 = i13 % 2;
        return j10;
    }

    public final boolean valueOf() {
        int i10 = getMessage + 7;
        put = i10 % 128;
        int i11 = i10 % 2;
        if (!fromCode()) {
            int i12 = getMessage + 71;
            put = i12 % 128;
            if (!(i12 % 2 != 0)) {
                if (!getMessage()) {
                    return false;
                }
            } else {
                getMessage();
                throw null;
            }
        }
        int i13 = put + 121;
        getMessage = i13 % 128;
        if (i13 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final void values(long j10) {
        int i10 = getMessage;
        int i11 = i10 + 99;
        put = i11 % 128;
        int i12 = i11 % 2;
        this.CancelReason = j10;
        int i13 = i10 + 19;
        put = i13 % 128;
        int i14 = i13 % 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.geocomply.internal.CustomFields values(@androidx.annotation.NonNull org.json.JSONObject r12) throws java.lang.Exception {
        /*
            java.lang.String r0 = "㶏藻뭳俞"
            java.lang.String r1 = "뉏뼶蝧ኦ쨹禂俞"
            java.lang.String r2 = "ౘ줹?죩譂?Ⴎۨ"
            com.geocomply.internal.CustomFields r3 = new com.geocomply.internal.CustomFields
            r3.<init>()
            r4 = 2
            r5 = 1
            r6 = 0
            int r7 = android.view.Gravity.getAbsoluteGravity(r6, r6)     // Catch:{ Exception -> 0x00d7 }
            int r7 = r7 + 10
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x00d7 }
            values(r2, r7, r8)     // Catch:{ Exception -> 0x00d7 }
            r7 = r8[r6]     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r7 = r7.intern()     // Catch:{ Exception -> 0x00d7 }
            boolean r7 = r12.has(r7)     // Catch:{ Exception -> 0x00d7 }
            if (r7 == 0) goto L_0x0029
            r7 = 1
            goto L_0x002a
        L_0x0029:
            r7 = 0
        L_0x002a:
            r8 = 0
            if (r7 == 0) goto L_0x004a
            long r10 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ Exception -> 0x00d7 }
            int r7 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            int r7 = 11 - r7
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x00d7 }
            values(r2, r7, r10)     // Catch:{ Exception -> 0x00d7 }
            r2 = r10[r6]     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x00d7 }
            int r2 = r12.getInt(r2)     // Catch:{ Exception -> 0x00d7 }
            r3.valueOf(r2)     // Catch:{ Exception -> 0x00d7 }
        L_0x004a:
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x00d7 }
            int r2 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            int r2 = 9 - r2
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x00d7 }
            values(r1, r2, r7)     // Catch:{ Exception -> 0x00d7 }
            r2 = r7[r6]     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x00d7 }
            boolean r2 = r12.has(r2)     // Catch:{ Exception -> 0x00d7 }
            r7 = 14
            if (r2 == 0) goto L_0x006a
            r2 = 89
            goto L_0x006c
        L_0x006a:
            r2 = 14
        L_0x006c:
            if (r2 == r7) goto L_0x009c
            int r2 = put
            int r2 = r2 + 77
            int r7 = r2 % 128
            getMessage = r7
            int r2 = r2 % r4
            int r2 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ Exception -> 0x00d7 }
            int r2 = r2 >> 8
            int r2 = 8 - r2
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x00d7 }
            values(r1, r2, r7)     // Catch:{ Exception -> 0x00d7 }
            r1 = r7[r6]     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r1 = r1.intern()     // Catch:{ Exception -> 0x00d7 }
            long r1 = r12.getLong(r1)     // Catch:{ Exception -> 0x00d7 }
            r3.CancelReason(r1)     // Catch:{ Exception -> 0x00d7 }
            int r1 = getMessage
            int r1 = r1 + 55
            int r2 = r1 % 128
            put = r2
            int r1 = r1 % r4
        L_0x009c:
            java.lang.String r1 = ""
            int r1 = android.text.TextUtils.getCapsMode(r1, r6, r6)     // Catch:{ Exception -> 0x00d7 }
            int r1 = r1 + 6
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x00d7 }
            values(r0, r1, r2)     // Catch:{ Exception -> 0x00d7 }
            r1 = r2[r6]     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r1 = r1.intern()     // Catch:{ Exception -> 0x00d7 }
            boolean r1 = r12.has(r1)     // Catch:{ Exception -> 0x00d7 }
            if (r1 == 0) goto L_0x00b9
            r1 = 1
            goto L_0x00ba
        L_0x00b9:
            r1 = 0
        L_0x00ba:
            if (r1 == 0) goto L_0x00d6
            int r1 = android.view.View.resolveSize(r6, r6)     // Catch:{ Exception -> 0x00d7 }
            int r1 = r1 + 6
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x00d7 }
            values(r0, r1, r2)     // Catch:{ Exception -> 0x00d7 }
            r0 = r2[r6]     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x00d7 }
            long r0 = r12.getLong(r0)     // Catch:{ Exception -> 0x00d7 }
            r3.values((long) r0)     // Catch:{ Exception -> 0x00d7 }
        L_0x00d6:
            return r3
        L_0x00d7:
            r12 = move-exception
            java.lang.String r0 = "Error while converting JSON to PVS info: {0}."
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r2 = r12.getMessage()
            r1[r6] = r2
            r2 = 3
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x0124 }
            r3[r4] = r1     // Catch:{ all -> 0x0124 }
            r3[r5] = r0     // Catch:{ all -> 0x0124 }
            r3[r6] = r12     // Catch:{ all -> 0x0124 }
            int r0 = android.view.View.getDefaultSize(r6, r6)     // Catch:{ all -> 0x0124 }
            int r0 = 55 - r0
            float r1 = android.util.TypedValue.complexToFloat(r6)     // Catch:{ all -> 0x0124 }
            r7 = 0
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            int r1 = 10569 - r1
            r8 = 55035(0xd6fb, float:7.712E-41)
            float r9 = android.graphics.PointF.length(r7, r7)     // Catch:{ all -> 0x0124 }
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x0124 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r1, r7)     // Catch:{ all -> 0x0124 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0124 }
            java.lang.String r1 = "CancelReason"
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x0124 }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r2[r6] = r7     // Catch:{ all -> 0x0124 }
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r2[r5] = r6     // Catch:{ all -> 0x0124 }
            java.lang.Class<java.lang.Object[]> r5 = java.lang.Object[].class
            r2[r4] = r5     // Catch:{ all -> 0x0124 }
            java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch:{ all -> 0x0124 }
            r1 = 0
            r0.invoke(r1, r3)     // Catch:{ all -> 0x0124 }
            throw r12
        L_0x0124:
            r12 = move-exception
            java.lang.Throwable r0 = r12.getCause()
            if (r0 == 0) goto L_0x012c
            throw r0
        L_0x012c:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.CustomFields.values(org.json.JSONObject):com.geocomply.internal.CustomFields");
    }

    public final void CancelReason(long j10) {
        int i10 = getMessage + 35;
        int i11 = i10 % 128;
        put = i11;
        int i12 = i10 % 2;
        this.values = j10;
        int i13 = i11 + 107;
        getMessage = i13 % 128;
        int i14 = i13 % 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void values(java.lang.String r12, int r13, java.lang.Object[] r14) {
        /*
            if (r12 == 0) goto L_0x0006
            char[] r12 = r12.toCharArray()
        L_0x0006:
            char[] r12 = (char[]) r12
            java.lang.Object r0 = com.geocomply.internal.enqueue.values
            monitor-enter(r0)
            int r1 = r12.length     // Catch:{ all -> 0x0075 }
            char[] r1 = new char[r1]     // Catch:{ all -> 0x0075 }
            r2 = 0
            com.geocomply.internal.enqueue.BuildConfig = r2     // Catch:{ all -> 0x0075 }
            r3 = 2
            char[] r3 = new char[r3]     // Catch:{ all -> 0x0075 }
        L_0x0014:
            int r4 = com.geocomply.internal.enqueue.BuildConfig     // Catch:{ all -> 0x0075 }
            int r5 = r12.length     // Catch:{ all -> 0x0075 }
            if (r4 >= r5) goto L_0x006c
            char r5 = r12[r4]     // Catch:{ all -> 0x0075 }
            r3[r2] = r5     // Catch:{ all -> 0x0075 }
            int r4 = r4 + 1
            char r4 = r12[r4]     // Catch:{ all -> 0x0075 }
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x0075 }
            r4 = 58224(0xe370, float:8.1589E-41)
            r6 = 0
        L_0x0028:
            r7 = 16
            if (r6 >= r7) goto L_0x005b
            char r7 = r3[r5]     // Catch:{ all -> 0x0075 }
            char r8 = r3[r2]     // Catch:{ all -> 0x0075 }
            int r9 = r8 + r4
            int r10 = r8 << 4
            char r11 = ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = CustomFields     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x0075 }
            r3[r5] = r7     // Catch:{ all -> 0x0075 }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = valueOf     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = BuildConfig     // Catch:{ all -> 0x0075 }
            int r7 = r7 + r10
            r7 = r7 ^ r9
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x0075 }
            r3[r2] = r7     // Catch:{ all -> 0x0075 }
            r7 = 40503(0x9e37, float:5.6757E-41)
            int r4 = r4 - r7
            int r6 = r6 + 1
            goto L_0x0028
        L_0x005b:
            int r4 = com.geocomply.internal.enqueue.BuildConfig     // Catch:{ all -> 0x0075 }
            char r6 = r3[r2]     // Catch:{ all -> 0x0075 }
            r1[r4] = r6     // Catch:{ all -> 0x0075 }
            int r6 = r4 + 1
            char r5 = r3[r5]     // Catch:{ all -> 0x0075 }
            r1[r6] = r5     // Catch:{ all -> 0x0075 }
            int r4 = r4 + 2
            com.geocomply.internal.enqueue.BuildConfig = r4     // Catch:{ all -> 0x0075 }
            goto L_0x0014
        L_0x006c:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0075 }
            r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x0075 }
            monitor-exit(r0)     // Catch:{ all -> 0x0075 }
            r14[r2] = r12
            return
        L_0x0075:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.CustomFields.values(java.lang.String, int, java.lang.Object[]):void");
    }
}
