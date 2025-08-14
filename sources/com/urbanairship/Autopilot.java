package com.urbanairship;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UAirship;

public class Autopilot implements UAirship.OnReadyCallback {
    @NonNull
    public static final String AUTOPILOT_MANIFEST_KEY = "com.urbanairship.autopilot";

    /* renamed from: a  reason: collision with root package name */
    private static boolean f36221a;

    /* renamed from: b  reason: collision with root package name */
    private static Autopilot f36222b;

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0088, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static synchronized void a(@androidx.annotation.NonNull android.app.Application r4, boolean r5) {
        /*
            java.lang.Class<com.urbanairship.Autopilot> r0 = com.urbanairship.Autopilot.class
            monitor-enter(r0)
            boolean r1 = com.urbanairship.UAirship.isFlying()     // Catch:{ all -> 0x0089 }
            if (r1 != 0) goto L_0x0087
            boolean r1 = com.urbanairship.UAirship.isTakingOff()     // Catch:{ all -> 0x0089 }
            if (r1 == 0) goto L_0x0011
            goto L_0x0087
        L_0x0011:
            com.urbanairship.a.a(r4)     // Catch:{ all -> 0x0089 }
            boolean r1 = f36221a     // Catch:{ all -> 0x0089 }
            if (r1 != 0) goto L_0x004a
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0040 }
            java.lang.String r2 = r4.getPackageName()     // Catch:{ NameNotFoundException -> 0x0040 }
            r3 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo(r2, r3)     // Catch:{ NameNotFoundException -> 0x0040 }
            if (r1 == 0) goto L_0x0037
            android.os.Bundle r2 = r1.metaData     // Catch:{ NameNotFoundException -> 0x0040 }
            if (r2 != 0) goto L_0x002d
            goto L_0x0037
        L_0x002d:
            com.urbanairship.Autopilot r1 = b(r1)     // Catch:{ all -> 0x0089 }
            f36222b = r1     // Catch:{ all -> 0x0089 }
            r1 = 1
            f36221a = r1     // Catch:{ all -> 0x0089 }
            goto L_0x004a
        L_0x0037:
            java.lang.String r4 = "Airship Autopilot"
            java.lang.String r5 = "Unable to load app info."
            android.util.Log.e(r4, r5)     // Catch:{ NameNotFoundException -> 0x0040 }
            monitor-exit(r0)
            return
        L_0x0040:
            r4 = move-exception
            java.lang.String r5 = "Airship Autopilot"
            java.lang.String r1 = "Failed to get app info."
            android.util.Log.e(r5, r1, r4)     // Catch:{ all -> 0x0089 }
            monitor-exit(r0)
            return
        L_0x004a:
            com.urbanairship.Autopilot r1 = f36222b     // Catch:{ all -> 0x0089 }
            if (r1 != 0) goto L_0x0050
            monitor-exit(r0)
            return
        L_0x0050:
            if (r5 == 0) goto L_0x005a
            boolean r5 = r1.allowEarlyTakeOff(r4)     // Catch:{ all -> 0x0089 }
            if (r5 != 0) goto L_0x005a
            monitor-exit(r0)
            return
        L_0x005a:
            com.urbanairship.Autopilot r5 = f36222b     // Catch:{ all -> 0x0089 }
            boolean r5 = r5.isReady(r4)     // Catch:{ all -> 0x0089 }
            if (r5 != 0) goto L_0x0064
            monitor-exit(r0)
            return
        L_0x0064:
            com.urbanairship.Autopilot r5 = f36222b     // Catch:{ all -> 0x0089 }
            com.urbanairship.AirshipConfigOptions r5 = r5.createAirshipConfigOptions(r4)     // Catch:{ all -> 0x0089 }
            boolean r1 = com.urbanairship.UAirship.isFlying()     // Catch:{ all -> 0x0089 }
            if (r1 != 0) goto L_0x0076
            boolean r1 = com.urbanairship.UAirship.isTakingOff()     // Catch:{ all -> 0x0089 }
            if (r1 == 0) goto L_0x007d
        L_0x0076:
            java.lang.String r1 = "Airship Autopilot"
            java.lang.String r2 = "Airship is flying before autopilot is able to take off. Make sureAutopilot.onCreateAirshipConfig is not calling takeOff directly."
            android.util.Log.e(r1, r2)     // Catch:{ all -> 0x0089 }
        L_0x007d:
            com.urbanairship.Autopilot r1 = f36222b     // Catch:{ all -> 0x0089 }
            com.urbanairship.UAirship.takeOff(r4, r5, r1)     // Catch:{ all -> 0x0089 }
            r4 = 0
            f36222b = r4     // Catch:{ all -> 0x0089 }
            monitor-exit(r0)
            return
        L_0x0087:
            monitor-exit(r0)
            return
        L_0x0089:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.Autopilot.a(android.app.Application, boolean):void");
    }

    public static void automaticTakeOff(@NonNull Context context) {
        a((Application) context.getApplicationContext(), false);
    }

    @Nullable
    private static Autopilot b(@NonNull ApplicationInfo applicationInfo) {
        String string = applicationInfo.metaData.getString(AUTOPILOT_MANIFEST_KEY);
        if (string == null) {
            return null;
        }
        try {
            return (Autopilot) Class.forName(string).newInstance();
        } catch (ClassNotFoundException unused) {
            Log.e("Airship Autopilot", "Class not found: " + string);
            return null;
        } catch (InstantiationException unused2) {
            Log.e("Airship Autopilot", "Unable to create class: " + string);
            return null;
        } catch (IllegalAccessException unused3) {
            Log.e("Airship Autopilot", "Unable to access class: " + string);
            return null;
        }
    }

    public boolean allowEarlyTakeOff(@NonNull Context context) {
        return true;
    }

    @Nullable
    public AirshipConfigOptions createAirshipConfigOptions(@NonNull Context context) {
        return null;
    }

    public boolean isReady(@NonNull Context context) {
        return true;
    }

    public void onAirshipReady(@NonNull UAirship uAirship) {
        UALog.d("Airship ready!", new Object[0]);
    }

    public static synchronized void automaticTakeOff(@NonNull Application application) {
        synchronized (Autopilot.class) {
            a(application, false);
        }
    }
}
