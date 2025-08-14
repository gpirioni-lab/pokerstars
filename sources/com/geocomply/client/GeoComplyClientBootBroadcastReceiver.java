package com.geocomply.client;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.geocomply.internal.GeoComplyClientIpChangeListener;

public class GeoComplyClientBootBroadcastReceiver extends BroadcastReceiver {
    private static long BuildConfig = 1873333437652327849L;
    private static int getCode = 1;
    private static int valueOf;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void CancelReason(java.lang.String r8, int r9, java.lang.Object[] r10) {
        /*
            if (r8 == 0) goto L_0x0006
            char[] r8 = r8.toCharArray()
        L_0x0006:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.geocomply.internal.OneTimeWorkRequest.values
            monitor-enter(r0)
            long r1 = BuildConfig     // Catch:{ all -> 0x0046 }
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
            long r6 = BuildConfig     // Catch:{ all -> 0x0046 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.GeoComplyClientBootBroadcastReceiver.CancelReason(java.lang.String, int, java.lang.Object[]):void");
    }

    public void onReceive(Context context, Intent intent) {
        char c10;
        int i10 = valueOf + 19;
        getCode = i10 % 128;
        int i11 = i10 % 2;
        if (!"android.intent.action.BOOT_COMPLETED".equals(intent.getAction())) {
            c10 = 27;
        } else {
            c10 = 'S';
        }
        if (c10 == 'S' || "android.intent.action.QUICKBOOT_POWERON".equals(intent.getAction())) {
            Object[] objArr = new Object[1];
            CancelReason("채챵覎僂炩", TextUtils.indexOf("", "", 0, 0) + 1, objArr);
            new GeoComplyClientIpChangeListener.getCode(context, ((String) objArr[0]).intern()).start();
        }
        int i12 = getCode + 123;
        valueOf = i12 % 128;
        int i13 = i12 % 2;
    }
}
