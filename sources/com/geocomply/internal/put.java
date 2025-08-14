package com.geocomply.internal;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.Nullable;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.json.JSONObject;

public final class put {
    private static int CustomFields = 0;
    private static int fromCode = 149;
    private static int put = 1;
    private String BuildConfig;
    private double CancelReason;
    private double getCode;
    private String getMessage;
    private double valueOf;
    private boolean values = true;

    private boolean CancelReason() {
        int i10 = put;
        int i11 = i10 + 89;
        CustomFields = i11 % 128;
        int i12 = i11 % 2;
        boolean z10 = this.values;
        int i13 = i10 + 113;
        CustomFields = i13 % 128;
        int i14 = i13 % 2;
        return z10;
    }

    private void values(JSONObject jSONObject) {
        int i10 = put + 45;
        CustomFields = i10 % 128;
        int i11 = i10 % 2;
        try {
            Object[] objArr = new Object[1];
            valueOf(View.combineMeasuredStates(0, 0) + 3, 256 - Color.alpha(0), true, "\u0001\t￶", 1 - Color.alpha(0), objArr);
            this.valueOf = jSONObject.getDouble(((String) objArr[0]).intern());
            Object[] objArr2 = new Object[1];
            valueOf(3 - ((Process.getThreadPriority(0) + 20) >> 6), 258 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), false, "￿\u0002\u0001", Process.getGidForName("") + 4, objArr2);
            this.getCode = jSONObject.getDouble(((String) objArr2[0]).intern());
            Object[] objArr3 = new Object[1];
            valueOf(6 - (ViewConfiguration.getJumpTapTimeout() >> 16), TextUtils.indexOf("", "", 0) + 257, true, "￸￵\u0006\u0007\t�", 2 - TextUtils.lastIndexOf("", '0'), objArr3);
            this.CancelReason = jSONObject.getDouble(((String) objArr3[0]).intern());
            int i12 = put + 17;
            CustomFields = i12 % 128;
            int i13 = i12 % 2;
        } catch (Exception unused) {
            this.values = false;
        }
    }

    public final double BuildConfig() {
        int i10 = put + 79;
        CustomFields = i10 % 128;
        if ((i10 % 2 != 0 ? 1 : ')') == ')') {
            return this.valueOf;
        }
        int i11 = 35 / 0;
        return this.valueOf;
    }

    public final boolean equals(@Nullable Object obj) {
        char c10;
        boolean z10;
        boolean z11 = false;
        try {
            put put2 = (put) obj;
            if (put2 != null && put2.getCode == this.getCode) {
                int i10 = CustomFields + 35;
                int i11 = i10 % 128;
                put = i11;
                int i12 = i10 % 2;
                if (put2.valueOf == this.valueOf) {
                    int i13 = i11 + 95;
                    CustomFields = i13 % 128;
                    if (i13 % 2 != 0) {
                        c10 = 9;
                    } else {
                        c10 = '(';
                    }
                    if (c10 == 9) {
                        throw null;
                    } else if (put2.CancelReason == this.CancelReason && put2.BuildConfig.equals(this.BuildConfig)) {
                        if (put2.getMessage.equals(this.getMessage)) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (!z10) {
                            int i14 = CustomFields;
                            int i15 = i14 + 35;
                            put = i15 % 128;
                            int i16 = i15 % 2;
                            int i17 = i14 + 27;
                            put = i17 % 128;
                            if (i17 % 2 == 0) {
                                z11 = true;
                            }
                            if (!z11) {
                                return true;
                            }
                            throw null;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final double getCode() {
        int i10 = put;
        int i11 = i10 + 53;
        CustomFields = i11 % 128;
        if ((i11 % 2 != 0 ? '/' : Matrix.MATRIX_TYPE_ZERO) != '/') {
            double d10 = this.getCode;
            int i12 = i10 + 105;
            CustomFields = i12 % 128;
            if ((i12 % 2 != 0 ? 20 : 'Q') != 20) {
                return d10;
            }
            int i13 = 6 / 0;
            return d10;
        }
        throw null;
    }

    public final void valueOf(double d10) {
        int i10 = put + 37;
        int i11 = i10 % 128;
        CustomFields = i11;
        int i12 = i10 % 2;
        this.valueOf = d10;
        int i13 = i11 + 83;
        put = i13 % 128;
        if ((i13 % 2 == 0 ? 0 : ';') != ';') {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<com.geocomply.internal.put> CancelReason(java.lang.String r8) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            r2 = 33
            if (r1 == 0) goto L_0x0010
            r1 = 33
            goto L_0x0012
        L_0x0010:
            r1 = 40
        L_0x0012:
            if (r1 == r2) goto L_0x00b3
            r1 = 2
            r2 = 0
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch:{ Exception -> 0x0057 }
            r3.<init>(r8)     // Catch:{ Exception -> 0x0057 }
            r4 = 0
        L_0x001c:
            int r5 = r3.length()     // Catch:{ Exception -> 0x0057 }
            if (r4 >= r5) goto L_0x004d
            org.json.JSONObject r5 = r3.getJSONObject(r4)     // Catch:{ Exception -> 0x0057 }
            com.geocomply.internal.put r6 = new com.geocomply.internal.put     // Catch:{ Exception -> 0x0057 }
            r6.<init>()     // Catch:{ Exception -> 0x0057 }
            r6.values((org.json.JSONObject) r5)     // Catch:{ Exception -> 0x0057 }
            boolean r5 = r6.CancelReason()     // Catch:{ Exception -> 0x0057 }
            r7 = 38
            if (r5 == 0) goto L_0x0039
            r5 = 38
            goto L_0x003b
        L_0x0039:
            r5 = 59
        L_0x003b:
            if (r5 == r7) goto L_0x003e
            goto L_0x0041
        L_0x003e:
            r0.add(r6)     // Catch:{ Exception -> 0x0057 }
        L_0x0041:
            int r4 = r4 + 1
            int r5 = CustomFields
            int r5 = r5 + 43
            int r6 = r5 % 128
            put = r6
            int r5 = r5 % r1
            goto L_0x001c
        L_0x004d:
            int r8 = CustomFields
            int r8 = r8 + 105
            int r2 = r8 % 128
            put = r2
            int r8 = r8 % r1
            goto L_0x00a0
        L_0x0057:
            r3 = move-exception
            r0.clear()
            java.lang.String r4 = "Invalid value of android_list_of_condition_sets_for_old_locations_json: {0}"
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r6[r2] = r8
            r8 = 3
            java.lang.Object[] r7 = new java.lang.Object[r8]     // Catch:{ all -> 0x00aa }
            r7[r1] = r6     // Catch:{ all -> 0x00aa }
            r7[r5] = r4     // Catch:{ all -> 0x00aa }
            r7[r2] = r3     // Catch:{ all -> 0x00aa }
            int r3 = android.os.Process.myTid()     // Catch:{ all -> 0x00aa }
            int r3 = r3 >> 22
            int r3 = r3 + 41
            java.lang.String r4 = ""
            int r4 = android.os.Process.getGidForName(r4)     // Catch:{ all -> 0x00aa }
            int r4 = r4 + 10025
            int r6 = android.graphics.Color.blue(r2)     // Catch:{ all -> 0x00aa }
            int r6 = 12278 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x00aa }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r6)     // Catch:{ all -> 0x00aa }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x00aa }
            java.lang.String r4 = "values"
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x00aa }
            java.lang.Class<java.lang.Throwable> r6 = java.lang.Throwable.class
            r8[r2] = r6     // Catch:{ all -> 0x00aa }
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            r8[r5] = r2     // Catch:{ all -> 0x00aa }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r8[r1] = r2     // Catch:{ all -> 0x00aa }
            java.lang.reflect.Method r8 = r3.getMethod(r4, r8)     // Catch:{ all -> 0x00aa }
            r2 = 0
            r8.invoke(r2, r7)     // Catch:{ all -> 0x00aa }
        L_0x00a0:
            int r8 = put
            int r8 = r8 + 77
            int r2 = r8 % 128
            CustomFields = r2
            int r8 = r8 % r1
            return r0
        L_0x00aa:
            r8 = move-exception
            java.lang.Throwable r0 = r8.getCause()
            if (r0 == 0) goto L_0x00b2
            throw r0
        L_0x00b2:
            throw r8
        L_0x00b3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.put.CancelReason(java.lang.String):java.util.List");
    }

    public final void BuildConfig(double d10) {
        int i10 = CustomFields + 65;
        put = i10 % 128;
        boolean z10 = i10 % 2 == 0;
        this.CancelReason = d10;
        if (z10) {
            throw null;
        }
    }

    public final void getCode(String str) {
        int i10 = put + 63;
        CustomFields = i10 % 128;
        boolean z10 = i10 % 2 == 0;
        this.getMessage = str;
        if (!z10) {
            throw null;
        }
    }

    public final double valueOf() {
        int i10 = CustomFields + 125;
        int i11 = i10 % 128;
        put = i11;
        boolean z10 = i10 % 2 == 0;
        double d10 = this.CancelReason;
        if (z10) {
            int i12 = 34 / 0;
        }
        int i13 = i11 + 31;
        CustomFields = i13 % 128;
        int i14 = i13 % 2;
        return d10;
    }

    public final void valueOf(String str) {
        int i10 = CustomFields;
        int i11 = i10 + 7;
        put = i11 % 128;
        char c10 = i11 % 2 == 0 ? '9' : 7;
        this.BuildConfig = str;
        if (c10 == '9') {
            int i12 = 96 / 0;
        }
        int i13 = i10 + 65;
        put = i13 % 128;
        int i14 = i13 % 2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void valueOf(int r6, int r7, boolean r8, java.lang.String r9, int r10, java.lang.Object[] r11) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.geocomply.internal.WorkManager.CancelReason
            monitor-enter(r0)
            char[] r1 = new char[r6]     // Catch:{ all -> 0x0067 }
            r2 = 0
            com.geocomply.internal.WorkManager.values = r2     // Catch:{ all -> 0x0067 }
        L_0x0010:
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            if (r3 >= r6) goto L_0x002f
            char r3 = r9[r3]     // Catch:{ all -> 0x0067 }
            com.geocomply.internal.WorkManager.valueOf = r3     // Catch:{ all -> 0x0067 }
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            int r4 = com.geocomply.internal.WorkManager.valueOf     // Catch:{ all -> 0x0067 }
            int r4 = r4 + r7
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            char r4 = r1[r3]     // Catch:{ all -> 0x0067 }
            int r5 = fromCode     // Catch:{ all -> 0x0067 }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = r3 + 1
            com.geocomply.internal.WorkManager.values = r3     // Catch:{ all -> 0x0067 }
            goto L_0x0010
        L_0x002f:
            if (r10 <= 0) goto L_0x0046
            com.geocomply.internal.WorkManager.BuildConfig = r10     // Catch:{ all -> 0x0067 }
            char[] r7 = new char[r6]     // Catch:{ all -> 0x0067 }
            java.lang.System.arraycopy(r1, r2, r7, r2, r6)     // Catch:{ all -> 0x0067 }
            int r9 = com.geocomply.internal.WorkManager.BuildConfig     // Catch:{ all -> 0x0067 }
            int r10 = r6 - r9
            java.lang.System.arraycopy(r7, r2, r1, r10, r9)     // Catch:{ all -> 0x0067 }
            int r9 = com.geocomply.internal.WorkManager.BuildConfig     // Catch:{ all -> 0x0067 }
            int r10 = r6 - r9
            java.lang.System.arraycopy(r7, r9, r1, r2, r10)     // Catch:{ all -> 0x0067 }
        L_0x0046:
            if (r8 == 0) goto L_0x005e
            char[] r7 = new char[r6]     // Catch:{ all -> 0x0067 }
            com.geocomply.internal.WorkManager.values = r2     // Catch:{ all -> 0x0067 }
        L_0x004c:
            int r8 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            if (r8 >= r6) goto L_0x005d
            int r9 = r6 - r8
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x0067 }
            r7[r8] = r9     // Catch:{ all -> 0x0067 }
            int r8 = r8 + 1
            com.geocomply.internal.WorkManager.values = r8     // Catch:{ all -> 0x0067 }
            goto L_0x004c
        L_0x005d:
            r1 = r7
        L_0x005e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0067 }
            r6.<init>(r1)     // Catch:{ all -> 0x0067 }
            monitor-exit(r0)     // Catch:{ all -> 0x0067 }
            r11[r2] = r6
            return
        L_0x0067:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.put.valueOf(int, int, boolean, java.lang.String, int, java.lang.Object[]):void");
    }

    public final void values(double d10) {
        int i10 = put + 113;
        CustomFields = i10 % 128;
        boolean z10 = i10 % 2 == 0;
        this.getCode = d10;
        if (!z10) {
            throw null;
        }
    }
}
