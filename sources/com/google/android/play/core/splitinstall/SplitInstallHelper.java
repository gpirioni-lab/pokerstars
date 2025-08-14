package com.google.android.play.core.splitinstall;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.play.core.internal.zzag;
import java.io.File;

public class SplitInstallHelper {
    private static final zzag zza = new zzag("SplitInstallHelper");

    private SplitInstallHelper() {
    }

    public static void loadLibrary(@NonNull Context context, @NonNull String str) throws UnsatisfiedLinkError {
        synchronized (zzn.class) {
            try {
                System.loadLibrary(str);
            } catch (UnsatisfiedLinkError e10) {
                String str2 = context.getApplicationInfo().nativeLibraryDir;
                String mapLibraryName = System.mapLibraryName(str);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(mapLibraryName).length());
                sb2.append(str2);
                sb2.append("/");
                sb2.append(mapLibraryName);
                String sb3 = sb2.toString();
                if (new File(sb3).exists()) {
                    System.load(sb3);
                } else {
                    throw e10;
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void updateAppInfo(@androidx.annotation.NonNull android.content.Context r8) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 25
            if (r0 <= r1) goto L_0x0078
            r1 = 28
            if (r0 < r1) goto L_0x000b
            goto L_0x0078
        L_0x000b:
            com.google.android.play.core.internal.zzag r0 = zza
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "Calling dispatchPackageBroadcast"
            r0.zzd(r3, r2)
            java.lang.String r2 = "android.app.ActivityThread"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ Exception -> 0x006e }
            java.lang.String r3 = "currentActivityThread"
            java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch:{ Exception -> 0x006e }
            java.lang.reflect.Method r3 = r2.getMethod(r3, r4)     // Catch:{ Exception -> 0x006e }
            r4 = 1
            r3.setAccessible(r4)     // Catch:{ Exception -> 0x006e }
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x006e }
            r6 = 0
            java.lang.Object r3 = r3.invoke(r6, r5)     // Catch:{ Exception -> 0x006e }
            java.lang.String r5 = "mAppThread"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r5)     // Catch:{ Exception -> 0x006e }
            r2.setAccessible(r4)     // Catch:{ Exception -> 0x006e }
            java.lang.Object r2 = r2.get(r3)     // Catch:{ Exception -> 0x006e }
            java.lang.Class r3 = r2.getClass()     // Catch:{ Exception -> 0x006e }
            r5 = 2
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ Exception -> 0x006e }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x006e }
            r6[r1] = r7     // Catch:{ Exception -> 0x006e }
            java.lang.Class<java.lang.String[]> r7 = java.lang.String[].class
            r6[r4] = r7     // Catch:{ Exception -> 0x006e }
            java.lang.String r7 = "dispatchPackageBroadcast"
            java.lang.reflect.Method r3 = r3.getMethod(r7, r6)     // Catch:{ Exception -> 0x006e }
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x006e }
            r6 = 3
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x006e }
            r5[r1] = r6     // Catch:{ Exception -> 0x006e }
            java.lang.String[] r6 = new java.lang.String[r4]     // Catch:{ Exception -> 0x006e }
            java.lang.String r8 = r8.getPackageName()     // Catch:{ Exception -> 0x006e }
            r6[r1] = r8     // Catch:{ Exception -> 0x006e }
            r5[r4] = r6     // Catch:{ Exception -> 0x006e }
            r3.invoke(r2, r5)     // Catch:{ Exception -> 0x006e }
            java.lang.String r8 = "Called dispatchPackageBroadcast"
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x006e }
            r0.zzd(r8, r2)     // Catch:{ Exception -> 0x006e }
            return
        L_0x006e:
            r8 = move-exception
            com.google.android.play.core.internal.zzag r0 = zza
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "Update app info with dispatchPackageBroadcast failed!"
            r0.zzc(r8, r2, r1)
        L_0x0078:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.splitinstall.SplitInstallHelper.updateAppInfo(android.content.Context):void");
    }
}
