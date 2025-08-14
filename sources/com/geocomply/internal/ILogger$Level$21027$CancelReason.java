package com.geocomply.internal;

import android.os.Process;
import android.view.KeyEvent;
import com.geocomply.client.getCode;

public final class ILogger$Level$21027$CancelReason extends onLocationServicesDisabled<Object, Void, CollectAppinfoDataWorker$30559$values> {
    private static int BuildConfig = 0;
    private static int CancelReason = 1;
    private static long values = -4979036798707869916L;
    private final Object getCode$7b66f1c0;
    private ILogger$Level$21027$valueOf valueOf;

    public ILogger$Level$21027$CancelReason() {
        try {
            this.getCode$7b66f1c0 = ((Class) getCode.CancelReason(53 - (Process.myTid() >> 22), ((byte) KeyEvent.getModifierMetaStateMask()) + 10741, (char) KeyEvent.normalizeMetaState(0))).getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.geocomply.internal.CollectAppinfoDataWorker$30559$values getCode(java.lang.Object[] r20) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            com.geocomply.internal.CollectAppinfoDataWorker$30559$values r3 = new com.geocomply.internal.CollectAppinfoDataWorker$30559$values
            r3.<init>()
            r4 = 80
            if (r0 == 0) goto L_0x0012
            r5 = 80
            goto L_0x0014
        L_0x0012:
            r5 = 73
        L_0x0014:
            java.lang.String r6 = "values"
            r8 = 0
            r9 = 0
            r11 = 3
            java.lang.String r12 = ""
            r13 = 2
            r14 = 1
            r15 = 0
            if (r5 != r4) goto L_0x00d7
            int r4 = CancelReason
            int r4 = r4 + 65
            int r5 = r4 % 128
            BuildConfig = r5
            int r4 = r4 % r13
            int r4 = r0.length     // Catch:{ Exception -> 0x00f3 }
            if (r4 != r11) goto L_0x00d7
            r4 = r0[r15]     // Catch:{ Exception -> 0x00f3 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x00f3 }
            r5 = r0[r14]     // Catch:{ Exception -> 0x00f3 }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ Exception -> 0x00f3 }
            int r5 = r5.intValue()     // Catch:{ Exception -> 0x00f3 }
            r0 = r0[r13]     // Catch:{ Exception -> 0x00f3 }
            com.geocomply.internal.ILogger$Level$21027$valueOf r0 = (com.geocomply.internal.ILogger$Level$21027$valueOf) r0     // Catch:{ Exception -> 0x00f3 }
            r1.valueOf = r0     // Catch:{ Exception -> 0x00f3 }
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x00f3 }
            if (r0 != 0) goto L_0x00bb
            java.lang.Object r0 = r1.getCode$7b66f1c0     // Catch:{ Exception -> 0x00f3 }
            java.lang.Object[] r11 = new java.lang.Object[r13]     // Catch:{ all -> 0x00b2 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x00b2 }
            r11[r14] = r5     // Catch:{ all -> 0x00b2 }
            r11[r15] = r4     // Catch:{ all -> 0x00b2 }
            int r4 = android.text.TextUtils.getTrimmedLength(r12)     // Catch:{ all -> 0x00b2 }
            int r4 = r4 + 53
            int r5 = android.view.View.resolveSizeAndState(r15, r15, r15)     // Catch:{ all -> 0x00b2 }
            int r5 = 10740 - r5
            int r7 = android.widget.ExpandableListView.getPackedPositionGroup(r9)     // Catch:{ all -> 0x00b2 }
            char r7 = (char) r7     // Catch:{ all -> 0x00b2 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x00b2 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x00b2 }
            java.lang.String r5 = "getCode"
            java.lang.Class[] r7 = new java.lang.Class[r13]     // Catch:{ all -> 0x00b2 }
            r7[r15] = r2     // Catch:{ all -> 0x00b2 }
            java.lang.Class r17 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00b2 }
            r7[r14] = r17     // Catch:{ all -> 0x00b2 }
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x00b2 }
            java.lang.Object r0 = r4.invoke(r0, r11)     // Catch:{ all -> 0x00b2 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x00b2 }
            r0.booleanValue()     // Catch:{ all -> 0x00b2 }
            java.lang.Object r0 = r1.getCode$7b66f1c0     // Catch:{ Exception -> 0x00f3 }
            int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00a9 }
            int r4 = r4 >> 16
            int r4 = 53 - r4
            long r17 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x00a9 }
            int r5 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
            int r5 = r5 + 10739
            int r7 = android.text.TextUtils.indexOf(r12, r12)     // Catch:{ all -> 0x00a9 }
            char r7 = (char) r7     // Catch:{ all -> 0x00a9 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x00a9 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x00a9 }
            java.lang.reflect.Method r4 = r4.getMethod(r6, r8)     // Catch:{ all -> 0x00a9 }
            java.lang.Object r0 = r4.invoke(r0, r8)     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.CollectAppinfoDataWorker$30559$values r0 = (com.geocomply.internal.CollectAppinfoDataWorker$30559$values) r0     // Catch:{ all -> 0x00a9 }
            r3 = r0
            goto L_0x0158
        L_0x00a9:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x00f3 }
            if (r4 == 0) goto L_0x00b1
            throw r4     // Catch:{ Exception -> 0x00f3 }
        L_0x00b1:
            throw r0     // Catch:{ Exception -> 0x00f3 }
        L_0x00b2:
            r0 = move-exception
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x00f3 }
            if (r4 == 0) goto L_0x00ba
            throw r4     // Catch:{ Exception -> 0x00f3 }
        L_0x00ba:
            throw r0     // Catch:{ Exception -> 0x00f3 }
        L_0x00bb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x00f3 }
            java.lang.String r4 = "밌ෛꏇ땷࿐ݬ豾傓걨櫚匎ﱗ킽칎鯳甑"
            r5 = 48
            int r7 = android.text.TextUtils.indexOf(r12, r5, r15, r15)     // Catch:{ Exception -> 0x00f3 }
            int r7 = r7 + r14
            java.lang.Object[] r5 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x00f3 }
            values(r4, r7, r5)     // Catch:{ Exception -> 0x00f3 }
            r4 = r5[r15]     // Catch:{ Exception -> 0x00f3 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x00f3 }
            java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x00f3 }
            r0.<init>(r4)     // Catch:{ Exception -> 0x00f3 }
            throw r0     // Catch:{ Exception -> 0x00f3 }
        L_0x00d7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x00f3 }
            java.lang.String r4 = "룀떘뢉⇰퇈迎퓅م⭌뀔Ɓꖮ䛿漱괝?쪠쫳糜Ğꘋ癢遌岼ֆ鏕㝹㽝櫩៨峧尥蹎덎㡍靈ⷉ컛"
            r5 = 0
            float r7 = android.graphics.PointF.length(r5, r5)     // Catch:{ Exception -> 0x00f3 }
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            java.lang.Object[] r7 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x00f3 }
            values(r4, r5, r7)     // Catch:{ Exception -> 0x00f3 }
            r4 = r7[r15]     // Catch:{ Exception -> 0x00f3 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x00f3 }
            java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x00f3 }
            r0.<init>(r4)     // Catch:{ Exception -> 0x00f3 }
            throw r0     // Catch:{ Exception -> 0x00f3 }
        L_0x00f3:
            r0 = move-exception
            int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r4 = r4 >> 24
            java.lang.Object[] r5 = new java.lang.Object[r14]
            java.lang.String r7 = "➧埑⟦冮ᨁￆἈ筏嬓箍黳䟼㚩ꓣ㈷㭪鈵ž喒黇煔淈爅ⳁ칕ಮ픹衣⫭ꀰ袠柢霩썎氛쌁曃쾗뺃尘먧ꍡᨯ률?ګ臨焂敏哇䙄钛巖「ꊝ⠼ュ"
            values(r7, r4, r5)
            r4 = r5[r15]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.Object[] r5 = new java.lang.Object[r14]
            java.lang.String r7 = r0.getMessage()
            r5[r15] = r7
            r7 = 4
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x0174 }
            r16 = 3
            r11[r16] = r5     // Catch:{ all -> 0x0174 }
            r11[r13] = r4     // Catch:{ all -> 0x0174 }
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0174 }
            r11[r14] = r4     // Catch:{ all -> 0x0174 }
            r11[r15] = r0     // Catch:{ all -> 0x0174 }
            int r4 = android.view.KeyEvent.getDeadChar(r15, r15)     // Catch:{ all -> 0x0174 }
            int r4 = 41 - r4
            long r17 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0174 }
            int r5 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
            int r5 = r5 + 10023
            r9 = 48
            int r9 = android.text.TextUtils.indexOf(r12, r9, r15)     // Catch:{ all -> 0x0174 }
            int r9 = 12277 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x0174 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r9)     // Catch:{ all -> 0x0174 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0174 }
            java.lang.Class[] r5 = new java.lang.Class[r7]     // Catch:{ all -> 0x0174 }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r5[r15] = r7     // Catch:{ all -> 0x0174 }
            java.lang.Class r7 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0174 }
            r5[r14] = r7     // Catch:{ all -> 0x0174 }
            r5[r13] = r2     // Catch:{ all -> 0x0174 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r7 = 3
            r5[r7] = r2     // Catch:{ all -> 0x0174 }
            java.lang.reflect.Method r2 = r4.getMethod(r6, r5)     // Catch:{ all -> 0x0174 }
            r2.invoke(r8, r11)     // Catch:{ all -> 0x0174 }
            r3.CancelReason((java.lang.Exception) r0)
        L_0x0158:
            int r0 = CancelReason
            int r0 = r0 + 123
            int r2 = r0 % 128
            BuildConfig = r2
            int r0 = r0 % r13
            r2 = 52
            if (r0 == 0) goto L_0x0168
            r0 = 52
            goto L_0x016a
        L_0x0168:
            r0 = 45
        L_0x016a:
            if (r0 == r2) goto L_0x016d
            return r3
        L_0x016d:
            r0 = 50
            int r0 = r0 / r15
            return r3
        L_0x0171:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0174:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x017c
            throw r2
        L_0x017c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.ILogger$Level$21027$CancelReason.getCode(java.lang.Object[]):com.geocomply.internal.CollectAppinfoDataWorker$30559$values");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void values(java.lang.String r8, int r9, java.lang.Object[] r10) {
        /*
            if (r8 == 0) goto L_0x0006
            char[] r8 = r8.toCharArray()
        L_0x0006:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.geocomply.internal.OneTimeWorkRequest.values
            monitor-enter(r0)
            long r1 = values     // Catch:{ all -> 0x0046 }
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
            long r6 = values     // Catch:{ all -> 0x0046 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.ILogger$Level$21027$CancelReason.values(java.lang.String, int, java.lang.Object[]):void");
    }

    public final /* bridge */ /* synthetic */ void BuildConfig(Object obj) {
        int i10 = CancelReason + 17;
        BuildConfig = i10 % 128;
        int i11 = i10 % 2;
        BuildConfig((CollectAppinfoDataWorker$30559$values) obj);
        int i12 = CancelReason + 65;
        BuildConfig = i12 % 128;
        int i13 = i12 % 2;
    }

    public final /* synthetic */ Object valueOf(Object[] objArr) {
        int i10 = BuildConfig + 101;
        CancelReason = i10 % 128;
        if ((i10 % 2 == 0 ? 'K' : '@') != 'K') {
            CollectAppinfoDataWorker$30559$values code = getCode(objArr);
            int i11 = BuildConfig + 97;
            CancelReason = i11 % 128;
            if (!(i11 % 2 == 0)) {
                return code;
            }
            throw null;
        }
        getCode(objArr);
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        if (r3.valueOf != null) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0024, code lost:
        if (r3.valueOf != null) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void BuildConfig(com.geocomply.internal.CollectAppinfoDataWorker$30559$values r4) {
        /*
            r3 = this;
            int r0 = BuildConfig
            r1 = 29
            int r0 = r0 + r1
            int r2 = r0 % 128
            CancelReason = r2
            int r0 = r0 % 2
            r2 = 84
            if (r0 != 0) goto L_0x0011
            r1 = 84
        L_0x0011:
            if (r1 == r2) goto L_0x001b
            super.BuildConfig(r4)
            com.geocomply.internal.ILogger$Level$21027$valueOf r0 = r3.valueOf
            if (r0 == 0) goto L_0x002b
            goto L_0x0026
        L_0x001b:
            super.BuildConfig(r4)
            com.geocomply.internal.ILogger$Level$21027$valueOf r0 = r3.valueOf
            r1 = 14
            int r1 = r1 / 0
            if (r0 == 0) goto L_0x002b
        L_0x0026:
            com.geocomply.internal.ILogger$Level$21027$valueOf r0 = r3.valueOf
            r0.BuildConfig(r4)
        L_0x002b:
            int r4 = CancelReason
            int r4 = r4 + 121
            int r0 = r4 % 128
            BuildConfig = r0
            int r4 = r4 % 2
            r0 = 99
            if (r4 == 0) goto L_0x003c
            r4 = 99
            goto L_0x003e
        L_0x003c:
            r4 = 17
        L_0x003e:
            if (r4 == r0) goto L_0x0041
            return
        L_0x0041:
            r4 = 4
            int r4 = r4 / 0
            return
        L_0x0045:
            r4 = move-exception
            throw r4
        L_0x0047:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.ILogger$Level$21027$CancelReason.BuildConfig(com.geocomply.internal.CollectAppinfoDataWorker$30559$values):void");
    }
}
