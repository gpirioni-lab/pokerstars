package com.sumsub.sns.core.common;

import android.os.Build;
import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068F¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/common/f;", "", "", "a", "()Ljava/lang/String;", "buildTags", "", "f", "()Ljava/lang/Boolean;", "isEmulator$annotations", "()V", "isEmulator", "<init>", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    public final String a() {
        return Build.TAGS;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0091, code lost:
        if (kotlin.text.s.W(r1, "simulator", false, 2, (java.lang.Object) null) == false) goto L_0x0094;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean f() {
        /*
            r6 = this;
            java.lang.String r0 = "google_sdk"
            java.lang.String r1 = "generic"
            r2 = 0
            java.lang.String r3 = android.os.Build.BRAND     // Catch:{ all -> 0x0099 }
            r4 = 2
            r5 = 0
            boolean r3 = kotlin.text.r.R(r3, r1, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r3 == 0) goto L_0x0017
            java.lang.String r3 = android.os.Build.DEVICE     // Catch:{ all -> 0x0099 }
            boolean r3 = kotlin.text.r.R(r3, r1, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r3 != 0) goto L_0x0093
        L_0x0017:
            java.lang.String r3 = android.os.Build.FINGERPRINT     // Catch:{ all -> 0x0099 }
            boolean r1 = kotlin.text.r.R(r3, r1, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r1 != 0) goto L_0x0093
            java.lang.String r1 = "unknown"
            boolean r1 = kotlin.text.r.R(r3, r1, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r1 != 0) goto L_0x0093
            java.lang.String r1 = android.os.Build.HARDWARE     // Catch:{ all -> 0x0099 }
            java.lang.String r3 = "goldfish"
            boolean r3 = kotlin.text.s.W(r1, r3, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r3 != 0) goto L_0x0093
            java.lang.String r3 = "ranchu"
            boolean r1 = kotlin.text.s.W(r1, r3, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r1 != 0) goto L_0x0093
            java.lang.String r1 = android.os.Build.MODEL     // Catch:{ all -> 0x0099 }
            boolean r3 = kotlin.text.s.W(r1, r0, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r3 != 0) goto L_0x0093
            java.lang.String r3 = "Emulator"
            boolean r3 = kotlin.text.s.W(r1, r3, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r3 != 0) goto L_0x0093
            java.lang.String r3 = "Android SDK built for x86"
            boolean r1 = kotlin.text.s.W(r1, r3, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r1 != 0) goto L_0x0093
            java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x0099 }
            java.lang.String r3 = "Genymotion"
            boolean r1 = kotlin.text.s.W(r1, r3, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r1 != 0) goto L_0x0093
            java.lang.String r1 = android.os.Build.PRODUCT     // Catch:{ all -> 0x0099 }
            java.lang.String r3 = "sdk_google"
            boolean r3 = kotlin.text.s.W(r1, r3, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r3 != 0) goto L_0x0093
            boolean r0 = kotlin.text.s.W(r1, r0, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r0 != 0) goto L_0x0093
            java.lang.String r0 = "sdk"
            boolean r0 = kotlin.text.s.W(r1, r0, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r0 != 0) goto L_0x0093
            java.lang.String r0 = "sdk_x86"
            boolean r0 = kotlin.text.s.W(r1, r0, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r0 != 0) goto L_0x0093
            java.lang.String r0 = "vbox86p"
            boolean r0 = kotlin.text.s.W(r1, r0, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r0 != 0) goto L_0x0093
            java.lang.String r0 = "emulator"
            boolean r0 = kotlin.text.s.W(r1, r0, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r0 != 0) goto L_0x0093
            java.lang.String r0 = "simulator"
            boolean r0 = kotlin.text.s.W(r1, r0, r5, r4, r2)     // Catch:{ all -> 0x0099 }
            if (r0 == 0) goto L_0x0094
        L_0x0093:
            r5 = 1
        L_0x0094:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r5)     // Catch:{ all -> 0x0099 }
            goto L_0x00a5
        L_0x0099:
            r0 = move-exception
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            java.lang.String r3 = com.sumsub.log.c.a(r6)
            java.lang.String r4 = "Error checking whether application is running in an emulator."
            r1.e(r3, r4, r0)
        L_0x00a5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.f.f():java.lang.Boolean");
    }
}
