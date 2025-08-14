package com.appsflyer.internal;

import androidx.annotation.Nullable;
import com.appsflyer.internal.AFb1dSDK;

public final class AFe1wSDK {
    @Nullable
    public final AFe1oSDK AFKeystoreWrapper;
    @Nullable
    public final AFb1dSDK.AFa1wSDK valueOf;

    public AFe1wSDK() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0053 A[SYNTHETIC, Splitter:B:8:0x0053] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AFe1wSDK(org.json.JSONObject r13) {
        /*
            r12 = this;
            r12.<init>()
            java.lang.String r0 = "exc_mngr"
            boolean r1 = r13.has(r0)
            java.lang.String r2 = "v1"
            java.lang.String r3 = "data"
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L_0x004a
            org.json.JSONArray r0 = r13.getJSONArray(r0)     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            org.json.JSONObject r0 = r0.optJSONObject(r4)     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            org.json.JSONObject r0 = r0.optJSONObject(r3)     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            java.util.Objects.requireNonNull(r0)     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            r1 = r0
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            org.json.JSONObject r0 = r0.optJSONObject(r2)     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            java.lang.String r1 = "sdk_ver"
            java.lang.String r7 = r0.getString(r1)     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            java.lang.String r1 = "min"
            r6 = -1
            int r8 = r0.optInt(r1, r6)     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            java.lang.String r1 = "expire"
            int r9 = r0.optInt(r1, r6)     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            java.lang.String r1 = "ttl"
            r10 = -1
            long r10 = r0.optLong(r1, r10)     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            com.appsflyer.internal.AFb1dSDK$AFa1wSDK r0 = new com.appsflyer.internal.AFb1dSDK$AFa1wSDK     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            r6 = r0
            r6.<init>(r7, r8, r9, r10)     // Catch:{ NullPointerException | JSONException -> 0x0049 }
            goto L_0x004b
        L_0x0049:
        L_0x004a:
            r0 = r5
        L_0x004b:
            java.lang.String r1 = "meta_data"
            boolean r6 = r13.has(r1)
            if (r6 == 0) goto L_0x0077
            org.json.JSONArray r13 = r13.getJSONArray(r1)     // Catch:{ NullPointerException | JSONException -> 0x0077 }
            org.json.JSONObject r13 = r13.optJSONObject(r4)     // Catch:{ NullPointerException | JSONException -> 0x0077 }
            org.json.JSONObject r13 = r13.optJSONObject(r3)     // Catch:{ NullPointerException | JSONException -> 0x0077 }
            java.util.Objects.requireNonNull(r13)     // Catch:{ NullPointerException | JSONException -> 0x0077 }
            r1 = r13
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch:{ NullPointerException | JSONException -> 0x0077 }
            org.json.JSONObject r13 = r13.optJSONObject(r2)     // Catch:{ NullPointerException | JSONException -> 0x0077 }
            java.lang.String r1 = "send_rate"
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r1 = r13.optDouble(r1, r2)     // Catch:{ NullPointerException | JSONException -> 0x0077 }
            com.appsflyer.internal.AFe1oSDK r13 = new com.appsflyer.internal.AFe1oSDK     // Catch:{ NullPointerException | JSONException -> 0x0077 }
            r13.<init>(r1)     // Catch:{ NullPointerException | JSONException -> 0x0077 }
            r5 = r13
        L_0x0077:
            r12.valueOf = r0
            r12.AFKeystoreWrapper = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1wSDK.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        AFe1oSDK aFe1oSDK;
        if (this == obj) {
            return true;
        }
        if (obj != null && AFe1wSDK.class == obj.getClass()) {
            AFe1wSDK aFe1wSDK = (AFe1wSDK) obj;
            AFb1dSDK.AFa1wSDK aFa1wSDK = this.valueOf;
            if (aFa1wSDK == null || !aFa1wSDK.equals(aFe1wSDK.valueOf) || (aFe1oSDK = this.AFKeystoreWrapper) == null || !aFe1oSDK.equals(aFe1wSDK.AFKeystoreWrapper)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        AFb1dSDK.AFa1wSDK aFa1wSDK = this.valueOf;
        if (aFa1wSDK != null) {
            return aFa1wSDK.hashCode();
        }
        return 0;
    }
}
