package com.geocomply.client;

import android.util.TypedValue;
import android.view.ViewConfiguration;
import com.plaid.internal.f;

public final class clear {
    private static boolean ClientDeviceConfigListenerNotFoundException = true;
    private static char[] CustomFields = {308, 304, 306, 307};
    private static int clear = 1;
    private static boolean fromCode = true;
    private static int get;
    private static int put = f.SDK_ASSET_HEADER_BOLT_VALUE;
    private int BuildConfig = 0;
    private int CancelReason = 0;
    private int getCode = 0;
    private String getMessage;
    private int valueOf = 0;
    private int values = 0;

    public clear() {
        Object[] objArr = new Object[1];
        CancelReason((ViewConfiguration.getWindowTouchSlop() >> 8) + 127, (int[]) null, (String) null, "", objArr);
        this.getMessage = ((String) objArr[0]).intern();
    }

    private void fromCode() {
        boolean z10;
        Object obj;
        int i10 = clear + 37;
        get = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.CancelReason = 1;
            Object[] objArr = new Object[1];
            CancelReason(127 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (int[]) null, (String) null, "", objArr);
            obj = objArr[0];
        } else {
            this.CancelReason = 0;
            Object[] objArr2 = new Object[1];
            CancelReason((TypedValue.complexToFloat(0) > 2.0f ? 1 : (TypedValue.complexToFloat(0) == 2.0f ? 0 : -1)) + 104, (int[]) null, (String) null, "", objArr2);
            obj = objArr2[0];
        }
        this.getMessage = ((String) obj).intern();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0016, code lost:
        if (r6 != 4) goto L_0x001d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        if (r6 != 2) goto L_0x001d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BuildConfig(int r6) {
        /*
            r5 = this;
            int r0 = get
            int r0 = r0 + 31
            int r1 = r0 % 128
            clear = r1
            r2 = 2
            int r0 = r0 % r2
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L_0x0010
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            if (r0 == 0) goto L_0x0019
            r5.values = r6
            r0 = 4
            if (r6 == r0) goto L_0x002e
            goto L_0x001d
        L_0x0019:
            r5.values = r6
            if (r6 == r2) goto L_0x002e
        L_0x001d:
            int r1 = r1 + 97
            int r0 = r1 % 128
            get = r0
            int r1 = r1 % r2
            if (r1 == 0) goto L_0x0029
            if (r6 != r4) goto L_0x003a
            goto L_0x002e
        L_0x0029:
            if (r6 != r4) goto L_0x002c
            r3 = 1
        L_0x002c:
            if (r3 == 0) goto L_0x003a
        L_0x002e:
            r5.fromCode()
            int r6 = get
            int r6 = r6 + 69
            int r0 = r6 % 128
            clear = r0
            int r6 = r6 % r2
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.clear.BuildConfig(int):void");
    }

    public final boolean CancelReason() {
        if (this.CancelReason != 1) {
            return false;
        }
        int i10 = clear + 49;
        int i11 = i10 % 128;
        get = i11;
        int i12 = i10 % 2;
        int i13 = i11 + 47;
        clear = i13 % 128;
        int i14 = i13 % 2;
        return true;
    }

    public final int getCode() {
        int i10 = get + 73;
        clear = i10 % 128;
        if ((i10 % 2 == 0 ? (char) 31 : 12) == 12) {
            return this.CancelReason;
        }
        throw null;
    }

    public final String getMessage() {
        int i10 = get + 79;
        clear = i10 % 128;
        if (!(i10 % 2 == 0)) {
            return this.getMessage;
        }
        int i11 = 21 / 0;
        return this.getMessage;
    }

    public final int put() {
        int i10 = get;
        int i11 = i10 + 87;
        clear = i11 % 128;
        int i12 = i11 % 2;
        int i13 = this.getCode;
        int i14 = i10 + 65;
        clear = i14 % 128;
        int i15 = i14 % 2;
        return i13;
    }

    public final void valueOf(int i10) {
        int i11 = clear + 101;
        get = i11 % 128;
        if (i11 % 2 == 0) {
            this.getCode = i10;
            if (i10 != 0) {
                this.values = 3;
                fromCode();
                int i12 = clear + 23;
                get = i12 % 128;
                int i13 = i12 % 2;
                return;
            }
            return;
        }
        this.getCode = i10;
        throw null;
    }

    public final void values(int i10) {
        int i11 = clear + 69;
        get = i11 % 128;
        int i12 = i11 % 2;
        this.BuildConfig = i10;
        this.values = 4;
        fromCode();
        int i13 = clear + 35;
        get = i13 % 128;
        int i14 = i13 % 2;
    }

    public final void CancelReason(int i10) {
        this.valueOf = i10;
        this.values = 5;
        if ((i10 == 77 ? 4 : 'N') == 4) {
            int i11 = get + 123;
            clear = i11 % 128;
            int i12 = i11 % 2;
            fromCode();
        }
        int i13 = get + 85;
        clear = i13 % 128;
        int i14 = i13 % 2;
    }

    public final int BuildConfig() {
        int i10 = clear + 83;
        int i11 = i10 % 128;
        get = i11;
        int i12 = i10 % 2;
        int i13 = this.valueOf;
        int i14 = i11 + 105;
        clear = i14 % 128;
        if (!(i14 % 2 == 0)) {
            return i13;
        }
        int i15 = 74 / 0;
        return i13;
    }

    public final void CancelReason(String str) {
        int i10 = clear + 125;
        int i11 = i10 % 128;
        get = i11;
        boolean z10 = true;
        boolean z11 = i10 % 2 != 0;
        this.getMessage = str;
        if (!z11) {
            int i12 = i11 + 95;
            clear = i12 % 128;
            if (i12 % 2 != 0) {
                z10 = false;
            }
            if (z10) {
                throw null;
            }
            return;
        }
        throw null;
    }

    public final int values() {
        int i10 = get + 99;
        int i11 = i10 % 128;
        clear = i11;
        int i12 = i10 % 2;
        int i13 = this.BuildConfig;
        int i14 = i11 + 9;
        get = i14 % 128;
        if (!(i14 % 2 != 0)) {
            return i13;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void CancelReason(int r6, int[] r7, java.lang.String r8, java.lang.String r9, java.lang.Object[] r10) {
        /*
            if (r9 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r9 = r9.getBytes(r0)
        L_0x0008:
            byte[] r9 = (byte[]) r9
            if (r8 == 0) goto L_0x0010
            char[] r8 = r8.toCharArray()
        L_0x0010:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.geocomply.internal.getWorkInfosLiveData.CancelReason
            monitor-enter(r0)
            char[] r1 = CustomFields     // Catch:{ all -> 0x00a9 }
            int r2 = put     // Catch:{ all -> 0x00a9 }
            boolean r3 = ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00a9 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r7 = r9.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r7     // Catch:{ all -> 0x00a9 }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0025:
            int r8 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r8 >= r3) goto L_0x0042
            int r8 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            byte r3 = r9[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + r6
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r7[r8] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0025
        L_0x0042:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r6.<init>(r7)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r6
            return
        L_0x004b:
            boolean r9 = fromCode     // Catch:{ all -> 0x00a9 }
            if (r9 == 0) goto L_0x007c
            int r7 = r8.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r7     // Catch:{ all -> 0x00a9 }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0056:
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r9 >= r3) goto L_0x0073
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            char r3 = r8[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r6
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r7[r9] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r6.<init>(r7)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r6
            return
        L_0x007c:
            int r8 = r7.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r8     // Catch:{ all -> 0x00a9 }
            char[] r8 = new char[r8]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0083:
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r9 >= r3) goto L_0x00a0
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            r3 = r7[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r6
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r8[r9] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0083
        L_0x00a0:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r6.<init>(r8)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r6
            return
        L_0x00a9:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.clear.CancelReason(int, int[], java.lang.String, java.lang.String, java.lang.Object[]):void");
    }

    public final int valueOf() {
        int i10 = get;
        int i11 = i10 + 113;
        clear = i11 % 128;
        if (!(i11 % 2 == 0)) {
            int i12 = this.values;
            int i13 = i10 + 59;
            clear = i13 % 128;
            int i14 = i13 % 2;
            return i12;
        }
        throw null;
    }
}
