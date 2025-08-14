package com.appsflyer.internal;

import android.os.Process;
import android.text.TextUtils;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

public final class AFe1xSDK {
    private static int AFInAppEventParameterName = 1;
    private static long AFInAppEventType;
    private static int valueOf;

    static {
        AFInAppEventType();
        ExpandableListView.getPackedPositionGroup(0);
        int i10 = valueOf + 77;
        AFInAppEventParameterName = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    static void AFInAppEventType() {
        AFInAppEventType = 8873143252204544089L;
    }

    @VisibleForTesting
    private static String valueOf(String str, String str2, String str3, String str4, String str5) {
        int i10 = valueOf + 123;
        AFInAppEventParameterName = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = false;
        String AFInAppEventParameterName2 = AFc1rSDK.AFInAppEventParameterName(TextUtils.join("⁣", new String[]{str2, str3, str4, str5, ""}), str);
        if (AFInAppEventParameterName2.length() >= 12) {
            return AFInAppEventParameterName2.substring(0, 12);
        }
        int i12 = AFInAppEventParameterName + 79;
        valueOf = i12 % 128;
        if (i12 % 2 == 0) {
            z10 = true;
        }
        if (z10) {
            return AFInAppEventParameterName2;
        }
        throw null;
    }

    @NonNull
    private static AFf1uSDK values(@NonNull AFe1mSDK aFe1mSDK, @Nullable String str, @NonNull String str2, @NonNull String str3) {
        AFf1qSDK aFf1qSDK;
        boolean z10 = false;
        if (str == null) {
            if (aFe1mSDK.AFKeystoreWrapper == AFf1vSDK.DEFAULT) {
                z10 = true;
            }
            return new AFf1uSDK(z10, AFf1qSDK.NA);
        }
        String str4 = "";
        Object[] objArr = new Object[1];
        valueOf("恪ꃙ≳抦ꌐ⒊旲ꘫ⟑栏ꥺ⨖歛ꮌⴥ涗껏ぴ炥넒㋼珻됭㗅瘏라㠔祃맇﫾㬫算벷ﴲ㸉纪뼟쁀°䇾舮슜χ䐲蕡얩؝䝆蟃죥भ䦙諍쬱క", Process.getGidForName(str4) + 49332, objArr);
        String intern = ((String) objArr[0]).intern();
        if (aFe1mSDK.AFKeystoreWrapper == AFf1vSDK.CUSTOM) {
            str4 = new StringBuilder(str2).reverse().toString();
        } else {
            str3 = intern;
        }
        boolean equals = valueOf(new StringBuilder(str3).reverse().toString(), aFe1mSDK.valueOf, "android", "v1", str4).equals(str);
        if (equals) {
            aFf1qSDK = AFf1qSDK.SUCCESS;
        } else {
            aFf1qSDK = AFf1qSDK.FAILURE;
        }
        return new AFf1uSDK(equals, aFf1qSDK);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r0 != true) goto L_0x0040;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.appsflyer.internal.AFf1uSDK AFInAppEventType(@androidx.annotation.NonNull com.appsflyer.internal.AFe1mSDK r5, @androidx.annotation.Nullable java.lang.String r6, @androidx.annotation.NonNull java.lang.String r7, @androidx.annotation.NonNull java.lang.String r8) {
        /*
            r4 = this;
            int r0 = valueOf
            int r0 = r0 + 125
            int r1 = r0 % 128
            AFInAppEventParameterName = r1
            int r0 = r0 % 2
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x0010
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            if (r0 != 0) goto L_0x004f
            if (r5 == 0) goto L_0x0017
            r0 = 1
            goto L_0x0018
        L_0x0017:
            r0 = 0
        L_0x0018:
            if (r0 == r3) goto L_0x001b
            goto L_0x0035
        L_0x001b:
            int r1 = r1 + 59
            int r0 = r1 % 128
            valueOf = r0
            int r1 = r1 % 2
            if (r7 == 0) goto L_0x0035
            int r0 = r0 + 61
            int r1 = r0 % 128
            AFInAppEventParameterName = r1
            int r0 = r0 % 2
            if (r8 == 0) goto L_0x0031
            r0 = 0
            goto L_0x0032
        L_0x0031:
            r0 = 1
        L_0x0032:
            if (r0 == r3) goto L_0x0035
            goto L_0x0040
        L_0x0035:
            int r0 = AFInAppEventParameterName
            int r0 = r0 + 111
            int r1 = r0 % 128
            valueOf = r1
            int r0 = r0 % 2
            r3 = 0
        L_0x0040:
            if (r3 != 0) goto L_0x004a
            com.appsflyer.internal.AFf1uSDK r5 = new com.appsflyer.internal.AFf1uSDK
            com.appsflyer.internal.AFf1qSDK r6 = com.appsflyer.internal.AFf1qSDK.INTERNAL_ERROR
            r5.<init>(r2, r6)
            return r5
        L_0x004a:
            com.appsflyer.internal.AFf1uSDK r5 = values(r5, r6, r7, r8)
            return r5
        L_0x004f:
            r5 = 0
            throw r5     // Catch:{ all -> 0x0051 }
        L_0x0051:
            r5 = move-exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1xSDK.AFInAppEventType(com.appsflyer.internal.AFe1mSDK, java.lang.String, java.lang.String, java.lang.String):com.appsflyer.internal.AFf1uSDK");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void valueOf(java.lang.String r7, int r8, java.lang.Object[] r9) {
        /*
            if (r7 == 0) goto L_0x0006
            char[] r7 = r7.toCharArray()
        L_0x0006:
            char[] r7 = (char[]) r7
            java.lang.Object r0 = com.appsflyer.internal.AFg1pSDK.valueOf
            monitor-enter(r0)
            com.appsflyer.internal.AFg1pSDK.AFInAppEventType = r8     // Catch:{ all -> 0x0037 }
            int r8 = r7.length     // Catch:{ all -> 0x0037 }
            char[] r8 = new char[r8]     // Catch:{ all -> 0x0037 }
            r1 = 0
            com.appsflyer.internal.AFg1pSDK.values = r1     // Catch:{ all -> 0x0037 }
        L_0x0013:
            int r2 = com.appsflyer.internal.AFg1pSDK.values     // Catch:{ all -> 0x0037 }
            int r3 = r7.length     // Catch:{ all -> 0x0037 }
            if (r2 >= r3) goto L_0x002e
            char r3 = r7[r2]     // Catch:{ all -> 0x0037 }
            int r4 = com.appsflyer.internal.AFg1pSDK.AFInAppEventType     // Catch:{ all -> 0x0037 }
            int r4 = r4 * r2
            r3 = r3 ^ r4
            long r3 = (long) r3     // Catch:{ all -> 0x0037 }
            long r5 = AFInAppEventType     // Catch:{ all -> 0x0037 }
            long r3 = r3 ^ r5
            int r4 = (int) r3     // Catch:{ all -> 0x0037 }
            char r3 = (char) r4     // Catch:{ all -> 0x0037 }
            r8[r2] = r3     // Catch:{ all -> 0x0037 }
            int r2 = com.appsflyer.internal.AFg1pSDK.values     // Catch:{ all -> 0x0037 }
            int r2 = r2 + 1
            com.appsflyer.internal.AFg1pSDK.values = r2     // Catch:{ all -> 0x0037 }
            goto L_0x0013
        L_0x002e:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x0037 }
            r7.<init>(r8)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x0037 }
            r9[r1] = r7
            return
        L_0x0037:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1xSDK.valueOf(java.lang.String, int, java.lang.Object[]):void");
    }
}
