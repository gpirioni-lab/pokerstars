package com.geocomply.internal;

import android.content.Context;
import android.graphics.Color;
import android.os.Process;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.geocomply.client.getCode;
import java.util.List;

public final class getMessage {
    private static long ClientDeviceConfigListenerNotFoundException = 0;
    private static int fromCode = 0;
    private static int getCustomFields = 0;
    private static char getMessage = 'ᯇ';
    private static int remove = 1;
    private String BuildConfig = "";
    private String CancelReason = "";
    private String CustomFields = "";
    private String getCode = "";
    private String put = "";
    private String valueOf = "";
    private String values = "";

    public static int getCode(Context context) {
        int i10;
        List list;
        Class<String> cls = String.class;
        int i11 = getCustomFields + 3;
        remove = i11 % 128;
        if ((i11 % 2 == 0 ? 'P' : '8') != 'P') {
            try {
                Object[] objArr = new Object[1];
                getCode((char) (-1 - ExpandableListView.getPackedPositionChild(0)), "?㶠", "\u0000\u0000\u0000\u0000", "ॼŮ锈坫긄쯪⥅䆀둹ᦅ", Process.myTid() >> 22, objArr);
                Object[] objArr2 = new Object[2];
                objArr2[1] = ((String) objArr[0]).intern();
                objArr2[0] = context;
                list = (List) ((Class) getCode.CancelReason((ViewConfiguration.getTouchSlop() >> 8) + 54, (ViewConfiguration.getLongPressTimeout() >> 16) + 9819, (char) (5590 - (ViewConfiguration.getScrollDefaultDelay() >> 16)))).getMethod("getCode", new Class[]{Context.class, cls}).invoke((Object) null, objArr2);
                if (list.size() > 0) {
                    i10 = 1;
                }
            } catch (Exception unused) {
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
            return 1;
        }
        try {
            Object[] objArr3 = new Object[1];
            getCode((char) (-1 / ExpandableListView.getPackedPositionChild(0)), "?㶠", "\u0000\u0000\u0000\u0000", "ॼŮ锈坫긄쯪⥅䆀둹ᦅ", Process.myTid() * 123, objArr3);
            Object[] objArr4 = new Object[2];
            objArr4[1] = ((String) objArr3[0]).intern();
            objArr4[0] = context;
            list = (List) ((Class) getCode.CancelReason(54 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), ((byte) KeyEvent.getModifierMetaStateMask()) + 9820, (char) (Color.red(0) + 5590))).getMethod("getCode", new Class[]{Context.class, cls}).invoke((Object) null, objArr4);
            if (list.size() <= 0) {
                return 0;
            }
            i10 = 0;
        } catch (Exception unused2) {
            return 0;
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th3;
        }
        try {
            String[] split = ((String) list.get(list.size() - 1)).split(";");
            if (!(split.length <= 0)) {
                int i12 = getCustomFields + 119;
                remove = i12 % 128;
                int i13 = i12 % 2;
                return Integer.parseInt(split[0]) + 1;
            }
        } catch (Exception unused3) {
        }
        return i10;
    }

    public final String BuildConfig() {
        int i10 = getCustomFields + 119;
        remove = i10 % 128;
        if (!(i10 % 2 == 0)) {
            return this.values;
        }
        throw null;
    }

    public final String CancelReason() {
        int i10 = getCustomFields;
        int i11 = i10 + 105;
        remove = i11 % 128;
        int i12 = i11 % 2;
        String str = this.getCode;
        int i13 = i10 + 23;
        remove = i13 % 128;
        int i14 = i13 % 2;
        return str;
    }

    public final String ClientDeviceConfigListenerNotFoundException() {
        int i10 = getCustomFields + 39;
        remove = i10 % 128;
        int i11 = i10 % 2;
        String trim = this.CustomFields.trim();
        int i12 = getCustomFields + 65;
        remove = i12 % 128;
        if ((i12 % 2 == 0 ? '0' : 31) == 31) {
            return trim;
        }
        int i13 = 33 / 0;
        return trim;
    }

    public final String CustomFields() {
        int i10 = getCustomFields + 85;
        remove = i10 % 128;
        if ((i10 % 2 == 0 ? (char) 23 : 10) == 10) {
            return this.put;
        }
        throw null;
    }

    public final String valueOf() {
        int i10 = remove + 115;
        getCustomFields = i10 % 128;
        if (i10 % 2 == 0) {
            return this.valueOf;
        }
        int i11 = 89 / 0;
        return this.valueOf;
    }

    public final String values() {
        int i10 = getCustomFields + 69;
        remove = i10 % 128;
        if ((i10 % 2 == 0 ? 'S' : 31) != 'S') {
            return this.BuildConfig.trim();
        }
        int i11 = 6 / 0;
        return this.BuildConfig.trim();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<com.geocomply.internal.getMessage> values(java.util.List<java.lang.String> r17, int r18) {
        /*
            r1 = r17
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 2
            if (r1 == 0) goto L_0x015a
            int r0 = getCustomFields
            int r0 = r0 + 57
            int r5 = r0 % 128
            remove = r5
            int r0 = r0 % r4
            int r0 = r17.size()
            if (r0 <= 0) goto L_0x015a
            r5 = 0
            r6 = 0
        L_0x001d:
            int r0 = r17.size()
            if (r6 >= r0) goto L_0x015a
            r7 = 0
            r8 = 3
            r9 = 1
            java.lang.Object r0 = r1.get(r6)     // Catch:{ Exception -> 0x0106 }
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch:{ Exception -> 0x0106 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x014d
            int r0 = remove
            int r0 = r0 + 71
            int r10 = r0 % 128
            getCustomFields = r10
            int r0 = r0 % r4
            java.lang.String r10 = ";"
            r11 = 4
            if (r0 == 0) goto L_0x004e
            java.lang.Object r0 = r1.get(r6)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0106 }
            java.lang.String[] r0 = r0.split(r10)     // Catch:{ Exception -> 0x0106 }
            int r10 = r0.length     // Catch:{ Exception -> 0x0106 }
            if (r10 <= r11) goto L_0x014d
            goto L_0x005b
        L_0x004e:
            java.lang.Object r0 = r1.get(r6)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0106 }
            java.lang.String[] r0 = r0.split(r10)     // Catch:{ Exception -> 0x0106 }
            int r10 = r0.length     // Catch:{ Exception -> 0x0106 }
            if (r10 <= r4) goto L_0x014d
        L_0x005b:
            com.geocomply.internal.getMessage r10 = new com.geocomply.internal.getMessage     // Catch:{ Exception -> 0x0106 }
            r10.<init>()     // Catch:{ Exception -> 0x0106 }
            r12 = r0[r5]     // Catch:{ Exception -> 0x0106 }
            r10.valueOf = r12     // Catch:{ Exception -> 0x0106 }
            r12 = r0[r9]     // Catch:{ Exception -> 0x0106 }
            r10.getCode = r12     // Catch:{ Exception -> 0x0106 }
            r12 = r0[r4]     // Catch:{ Exception -> 0x0106 }
            r10.values = r12     // Catch:{ Exception -> 0x0106 }
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x00fd }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r18)     // Catch:{ all -> 0x00fd }
            r13[r9] = r14     // Catch:{ all -> 0x00fd }
            r13[r5] = r12     // Catch:{ all -> 0x00fd }
            int r12 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x00fd }
            int r12 = r12 >> 16
            int r12 = r12 + 62
            int r14 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x00fd }
            int r14 = r14 >> 16
            int r14 = 11027 - r14
            int r15 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x00fd }
            int r15 = r15 >> 8
            int r15 = 30574 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x00fd }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ all -> 0x00fd }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x00fd }
            java.lang.String r14 = "getCode"
            java.lang.Class[] r15 = new java.lang.Class[r4]     // Catch:{ all -> 0x00fd }
            r15[r5] = r2     // Catch:{ all -> 0x00fd }
            java.lang.Class r16 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00fd }
            r15[r9] = r16     // Catch:{ all -> 0x00fd }
            java.lang.reflect.Method r12 = r12.getMethod(r14, r15)     // Catch:{ all -> 0x00fd }
            java.lang.Object r12 = r12.invoke(r7, r13)     // Catch:{ all -> 0x00fd }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x00fd }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x00fd }
            r13 = 66
            if (r12 == 0) goto L_0x00b4
            r12 = 66
            goto L_0x00b5
        L_0x00b4:
            r12 = 4
        L_0x00b5:
            if (r12 == r13) goto L_0x00b9
            goto L_0x014d
        L_0x00b9:
            int r12 = r0.length     // Catch:{ Exception -> 0x0106 }
            r13 = 93
            if (r12 <= r8) goto L_0x00c1
            r12 = 49
            goto L_0x00c3
        L_0x00c1:
            r12 = 93
        L_0x00c3:
            if (r12 == r13) goto L_0x00c9
            r12 = r0[r8]     // Catch:{ Exception -> 0x0106 }
            r10.CancelReason = r12     // Catch:{ Exception -> 0x0106 }
        L_0x00c9:
            int r12 = r0.length     // Catch:{ Exception -> 0x0106 }
            if (r12 <= r11) goto L_0x00d9
            r11 = r0[r11]     // Catch:{ Exception -> 0x0106 }
            r10.BuildConfig = r11     // Catch:{ Exception -> 0x0106 }
            int r11 = remove
            int r11 = r11 + 69
            int r12 = r11 % 128
            getCustomFields = r12
            int r11 = r11 % r4
        L_0x00d9:
            int r11 = r0.length     // Catch:{ Exception -> 0x0106 }
            r12 = 5
            r13 = 33
            if (r11 <= r12) goto L_0x00e2
            r11 = 97
            goto L_0x00e4
        L_0x00e2:
            r11 = 33
        L_0x00e4:
            if (r11 == r13) goto L_0x00ea
            r11 = r0[r12]     // Catch:{ Exception -> 0x0106 }
            r10.put = r11     // Catch:{ Exception -> 0x0106 }
        L_0x00ea:
            int r11 = r0.length     // Catch:{ Exception -> 0x0106 }
            r12 = 42
            r14 = 6
            if (r11 <= r14) goto L_0x00f1
            goto L_0x00f3
        L_0x00f1:
            r13 = 42
        L_0x00f3:
            if (r13 == r12) goto L_0x00f9
            r0 = r0[r14]     // Catch:{ Exception -> 0x0106 }
            r10.CustomFields = r0     // Catch:{ Exception -> 0x0106 }
        L_0x00f9:
            r3.add(r10)     // Catch:{ Exception -> 0x0106 }
            goto L_0x014d
        L_0x00fd:
            r0 = move-exception
            java.lang.Throwable r10 = r0.getCause()     // Catch:{ Exception -> 0x0106 }
            if (r10 == 0) goto L_0x0105
            throw r10     // Catch:{ Exception -> 0x0106 }
        L_0x0105:
            throw r0     // Catch:{ Exception -> 0x0106 }
        L_0x0106:
            r0 = move-exception
            java.lang.String r10 = "An error occurred while get valid list reboot dtos. Details: {0}."
            java.lang.Object[] r11 = new java.lang.Object[r9]
            java.lang.String r12 = r0.getMessage()
            r11[r5] = r12
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ all -> 0x0151 }
            r12[r4] = r11     // Catch:{ all -> 0x0151 }
            r12[r9] = r10     // Catch:{ all -> 0x0151 }
            r12[r5] = r0     // Catch:{ all -> 0x0151 }
            int r0 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0151 }
            int r0 = r0 >> 16
            int r0 = r0 + 41
            java.lang.String r10 = ""
            r11 = 48
            int r10 = android.text.TextUtils.indexOf(r10, r11, r5, r5)     // Catch:{ all -> 0x0151 }
            int r10 = r10 + 10025
            int r11 = android.graphics.Color.red(r5)     // Catch:{ all -> 0x0151 }
            int r11 = r11 + 12278
            char r11 = (char) r11     // Catch:{ all -> 0x0151 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r10, r11)     // Catch:{ all -> 0x0151 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0151 }
            java.lang.String r10 = "values"
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x0151 }
            java.lang.Class<java.lang.Throwable> r11 = java.lang.Throwable.class
            r8[r5] = r11     // Catch:{ all -> 0x0151 }
            r8[r9] = r2     // Catch:{ all -> 0x0151 }
            java.lang.Class<java.lang.Object[]> r9 = java.lang.Object[].class
            r8[r4] = r9     // Catch:{ all -> 0x0151 }
            java.lang.reflect.Method r0 = r0.getMethod(r10, r8)     // Catch:{ all -> 0x0151 }
            r0.invoke(r7, r12)     // Catch:{ all -> 0x0151 }
        L_0x014d:
            int r6 = r6 + 1
            goto L_0x001d
        L_0x0151:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0159
            throw r1
        L_0x0159:
            throw r0
        L_0x015a:
            int r0 = remove
            int r0 = r0 + 121
            int r1 = r0 % 128
            getCustomFields = r1
            int r0 = r0 % r4
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getMessage.values(java.util.List, int):java.util.List");
    }

    public final String getCode() {
        int i10 = remove + 97;
        getCustomFields = i10 % 128;
        if (i10 % 2 == 0) {
            return this.CancelReason;
        }
        int i11 = 24 / 0;
        return this.CancelReason;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getCode(char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, java.lang.Object[] r13) {
        /*
            if (r11 == 0) goto L_0x0006
            char[] r11 = r11.toCharArray()
        L_0x0006:
            char[] r11 = (char[]) r11
            if (r10 == 0) goto L_0x000e
            char[] r10 = r10.toCharArray()
        L_0x000e:
            char[] r10 = (char[]) r10
            if (r9 == 0) goto L_0x0016
            char[] r9 = r9.toCharArray()
        L_0x0016:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.geocomply.internal.then.valueOf
            monitor-enter(r0)
            java.lang.Object r9 = r9.clone()     // Catch:{ all -> 0x0085 }
            char[] r9 = (char[]) r9     // Catch:{ all -> 0x0085 }
            java.lang.Object r10 = r10.clone()     // Catch:{ all -> 0x0085 }
            char[] r10 = (char[]) r10     // Catch:{ all -> 0x0085 }
            r1 = 0
            char r2 = r9[r1]     // Catch:{ all -> 0x0085 }
            r8 = r8 ^ r2
            char r8 = (char) r8     // Catch:{ all -> 0x0085 }
            r9[r1] = r8     // Catch:{ all -> 0x0085 }
            r8 = 2
            char r2 = r10[r8]     // Catch:{ all -> 0x0085 }
            char r12 = (char) r12     // Catch:{ all -> 0x0085 }
            int r2 = r2 + r12
            char r12 = (char) r2     // Catch:{ all -> 0x0085 }
            r10[r8] = r12     // Catch:{ all -> 0x0085 }
            int r8 = r11.length     // Catch:{ all -> 0x0085 }
            char[] r12 = new char[r8]     // Catch:{ all -> 0x0085 }
            com.geocomply.internal.then.values = r1     // Catch:{ all -> 0x0085 }
        L_0x003b:
            int r2 = com.geocomply.internal.then.values     // Catch:{ all -> 0x0085 }
            if (r2 >= r8) goto L_0x007c
            int r3 = r2 + 2
            int r3 = r3 % 4
            int r4 = r2 + 3
            int r4 = r4 % 4
            int r2 = r2 % 4
            char r2 = r9[r2]     // Catch:{ all -> 0x0085 }
            int r2 = r2 * 32718
            char r3 = r10[r3]     // Catch:{ all -> 0x0085 }
            int r2 = r2 + r3
            r5 = 65535(0xffff, float:9.1834E-41)
            int r2 = r2 % r5
            char r2 = (char) r2     // Catch:{ all -> 0x0085 }
            com.geocomply.internal.then.getCode = r2     // Catch:{ all -> 0x0085 }
            char r6 = r9[r4]     // Catch:{ all -> 0x0085 }
            int r6 = r6 * 32718
            int r6 = r6 + r3
            int r6 = r6 / r5
            char r3 = (char) r6     // Catch:{ all -> 0x0085 }
            r10[r4] = r3     // Catch:{ all -> 0x0085 }
            r9[r4] = r2     // Catch:{ all -> 0x0085 }
            int r3 = com.geocomply.internal.then.values     // Catch:{ all -> 0x0085 }
            char r4 = r11[r3]     // Catch:{ all -> 0x0085 }
            r2 = r2 ^ r4
            long r4 = (long) r2     // Catch:{ all -> 0x0085 }
            long r6 = ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x0085 }
            long r4 = r4 ^ r6
            int r2 = fromCode     // Catch:{ all -> 0x0085 }
            long r6 = (long) r2     // Catch:{ all -> 0x0085 }
            long r4 = r4 ^ r6
            char r2 = getMessage     // Catch:{ all -> 0x0085 }
            long r6 = (long) r2     // Catch:{ all -> 0x0085 }
            long r4 = r4 ^ r6
            int r2 = (int) r4     // Catch:{ all -> 0x0085 }
            char r2 = (char) r2     // Catch:{ all -> 0x0085 }
            r12[r3] = r2     // Catch:{ all -> 0x0085 }
            int r3 = r3 + 1
            com.geocomply.internal.then.values = r3     // Catch:{ all -> 0x0085 }
            goto L_0x003b
        L_0x007c:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x0085 }
            r8.<init>(r12)     // Catch:{ all -> 0x0085 }
            monitor-exit(r0)     // Catch:{ all -> 0x0085 }
            r13[r1] = r8
            return
        L_0x0085:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getMessage.getCode(char, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Object[]):void");
    }
}
