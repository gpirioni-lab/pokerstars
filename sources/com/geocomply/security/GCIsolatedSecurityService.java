package com.geocomply.security;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.geocomply.security.values;

public class GCIsolatedSecurityService extends Service {
    private final values.C0134values valueOf = new values.C0134values() {
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: java.lang.Object[]} */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00ca, code lost:
            if (r5 == null) goto L_0x00cd;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:22:0x0064 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0046 A[Catch:{ Exception -> 0x0068 }] */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0048 A[Catch:{ Exception -> 0x0068 }] */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00c5 A[SYNTHETIC, Splitter:B:39:0x00c5] */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x00db A[SYNTHETIC, Splitter:B:54:0x00db] */
        /* JADX WARNING: Removed duplicated region for block: B:58:0x00e2 A[SYNTHETIC, Splitter:B:58:0x00e2] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String BuildConfig(java.lang.String r14) {
            /*
                r13 = this;
                java.lang.String r0 = ""
                java.lang.String r1 = ","
                java.lang.String[] r14 = r14.split(r1)
                java.io.File r1 = new java.io.File
                java.lang.String r2 = "/proc/self/mounts"
                r1.<init>(r2)
                r2 = 0
                r3 = 1
                r4 = 0
                java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0073, all -> 0x0070 }
                r5.<init>(r1)     // Catch:{ Exception -> 0x0073, all -> 0x0070 }
                java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch:{ Exception -> 0x006d, all -> 0x006a }
                java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x006d, all -> 0x006a }
                r6.<init>(r5)     // Catch:{ Exception -> 0x006d, all -> 0x006a }
                r1.<init>(r6)     // Catch:{ Exception -> 0x006d, all -> 0x006a }
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0068 }
                r6.<init>(r0)     // Catch:{ Exception -> 0x0068 }
                r7 = 0
            L_0x0027:
                java.lang.String r8 = r1.readLine()     // Catch:{ Exception -> 0x0068 }
                if (r8 == 0) goto L_0x0044
                if (r7 != 0) goto L_0x0044
                int r9 = r14.length     // Catch:{ Exception -> 0x0068 }
                r10 = 0
            L_0x0031:
                if (r10 >= r9) goto L_0x0027
                r11 = r14[r10]     // Catch:{ Exception -> 0x0068 }
                boolean r11 = r8.contains(r11)     // Catch:{ Exception -> 0x0068 }
                if (r11 == 0) goto L_0x0041
                r6.append(r8)     // Catch:{ Exception -> 0x0068 }
                int r7 = r7 + 1
                goto L_0x0027
            L_0x0041:
                int r10 = r10 + 1
                goto L_0x0031
            L_0x0044:
                if (r7 <= 0) goto L_0x0048
                r14 = 1
                goto L_0x0049
            L_0x0048:
                r14 = 0
            L_0x0049:
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0068 }
                r7.<init>()     // Catch:{ Exception -> 0x0068 }
                r7.append(r14)     // Catch:{ Exception -> 0x0068 }
                java.lang.String r14 = "&&&"
                r7.append(r14)     // Catch:{ Exception -> 0x0068 }
                java.lang.String r14 = r6.toString()     // Catch:{ Exception -> 0x0068 }
                r7.append(r14)     // Catch:{ Exception -> 0x0068 }
                java.lang.String r0 = r7.toString()     // Catch:{ Exception -> 0x0068 }
                r1.close()     // Catch:{ IOException -> 0x0064 }
            L_0x0064:
                r5.close()     // Catch:{ IOException -> 0x00cd }
                goto L_0x00cd
            L_0x0068:
                r14 = move-exception
                goto L_0x0076
            L_0x006a:
                r14 = move-exception
                goto L_0x00d9
            L_0x006d:
                r14 = move-exception
                r1 = r2
                goto L_0x0076
            L_0x0070:
                r14 = move-exception
                r5 = r2
                goto L_0x00d9
            L_0x0073:
                r14 = move-exception
                r1 = r2
                r5 = r1
            L_0x0076:
                java.lang.String r6 = "An exception occurred while checking method 14 is present. Details: {0}"
                java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch:{ all -> 0x00d7 }
                java.lang.String r8 = r14.getMessage()     // Catch:{ all -> 0x00d7 }
                r7[r4] = r8     // Catch:{ all -> 0x00d7 }
                r8 = 3
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x00ce }
                r10 = 2
                r9[r10] = r7     // Catch:{ all -> 0x00ce }
                r9[r3] = r6     // Catch:{ all -> 0x00ce }
                r9[r4] = r14     // Catch:{ all -> 0x00ce }
                long r6 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x00ce }
                r11 = 0
                int r14 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                int r14 = 42 - r14
                int r6 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x00ce }
                int r6 = r6 >> 16
                int r6 = r6 + 10024
                float r7 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x00ce }
                r11 = 0
                int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                int r7 = r7 + 12277
                char r7 = (char) r7     // Catch:{ all -> 0x00ce }
                java.lang.Object r14 = com.geocomply.client.getCode.CancelReason(r14, r6, r7)     // Catch:{ all -> 0x00ce }
                java.lang.Class r14 = (java.lang.Class) r14     // Catch:{ all -> 0x00ce }
                java.lang.String r6 = "values"
                java.lang.Class[] r7 = new java.lang.Class[r8]     // Catch:{ all -> 0x00ce }
                java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
                r7[r4] = r8     // Catch:{ all -> 0x00ce }
                java.lang.Class<java.lang.String> r4 = java.lang.String.class
                r7[r3] = r4     // Catch:{ all -> 0x00ce }
                java.lang.Class<java.lang.Object[]> r3 = java.lang.Object[].class
                r7[r10] = r3     // Catch:{ all -> 0x00ce }
                java.lang.reflect.Method r14 = r14.getMethod(r6, r7)     // Catch:{ all -> 0x00ce }
                r14.invoke(r2, r9)     // Catch:{ all -> 0x00ce }
                if (r1 == 0) goto L_0x00ca
                r1.close()     // Catch:{ IOException -> 0x00c9 }
                goto L_0x00ca
            L_0x00c9:
            L_0x00ca:
                if (r5 == 0) goto L_0x00cd
                goto L_0x0064
            L_0x00cd:
                return r0
            L_0x00ce:
                r14 = move-exception
                java.lang.Throwable r0 = r14.getCause()     // Catch:{ all -> 0x00d7 }
                if (r0 == 0) goto L_0x00d6
                throw r0     // Catch:{ all -> 0x00d7 }
            L_0x00d6:
                throw r14     // Catch:{ all -> 0x00d7 }
            L_0x00d7:
                r14 = move-exception
                r2 = r1
            L_0x00d9:
                if (r2 == 0) goto L_0x00e0
                r2.close()     // Catch:{ IOException -> 0x00df }
                goto L_0x00e0
            L_0x00df:
            L_0x00e0:
                if (r5 == 0) goto L_0x00e5
                r5.close()     // Catch:{ IOException -> 0x00e5 }
            L_0x00e5:
                throw r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geocomply.security.GCIsolatedSecurityService.AnonymousClass3.BuildConfig(java.lang.String):java.lang.String");
        }
    };

    public IBinder onBind(Intent intent) {
        return this.valueOf;
    }

    public void onCreate() {
        super.onCreate();
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
