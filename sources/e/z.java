package e;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import h.d;
import h.e;
import h.f;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class z {

    /* renamed from: a  reason: collision with root package name */
    public SharedPreferences f11037a;

    /* renamed from: b  reason: collision with root package name */
    public e f11038b;

    /* renamed from: c  reason: collision with root package name */
    public JSONObject f11039c = new JSONObject();

    /* renamed from: d  reason: collision with root package name */
    public Context f11040d;

    public z(@NonNull Context context) {
        f fVar;
        this.f11040d = context;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.f11037a = z10 ? fVar : sharedPreferences;
        this.f11038b = new e(this.f11040d);
    }

    public int a(@NonNull String str, boolean z10) {
        String string = this.f11037a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        OTLogger.a(4, "SdkListHelper", "SDK Status Object - " + string);
        try {
            JSONObject jSONObject = this.f11039c;
            if (jSONObject == null || !jSONObject.has(str)) {
                return b(str, z10, string);
            }
            return this.f11039c.getInt(str);
        } catch (JSONException e10) {
            OTLogger.a(6, "SdkListHelper", "Error while getting sdk status " + e10.getMessage());
            return -1;
        }
    }

    public final int b(@NonNull String str, boolean z10, @NonNull String str2) {
        Integer num = null;
        if (!c.o(str2)) {
            JSONObject jSONObject = new JSONObject(str2);
            if (!str2.contains(str)) {
                String c10 = c(str);
                if (c10 != null) {
                    num = Integer.valueOf(this.f11038b.a(c10));
                }
                if (num != null) {
                    return num.intValue();
                }
                OTLogger.a(4, "SdkListHelper", "Invalid SDK_ID passed - " + str);
                return -1;
            } else if (jSONObject.getInt(str) != 2) {
                OTLogger.a(4, "SdkListHelper", "SDK_ID " + str + "  Status " + jSONObject.get(str));
                return jSONObject.getInt(str);
            } else if (z10) {
                return 2;
            } else {
                return 1;
            }
        } else {
            String c11 = c(str);
            if (c11 != null) {
                num = Integer.valueOf(this.f11038b.a(c11));
            }
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
    }

    @Nullable
    public String c(@NonNull String str) {
        String str2 = "";
        try {
            JSONObject jSONObject = new JSONObject(this.f11037a.getString("OTT_INTERNAL_SDK_GROUP_MAP", str2));
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (jSONObject.get(next).toString().contains(str)) {
                    str2 = next;
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "SdkListHelper", "Error while fetching groupId by sdkId : " + e10.getMessage());
        }
        return str2;
    }

    public final void d(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        long j10;
        JSONObject jSONObject3 = jSONObject2;
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            int i10 = jSONObject.getInt(next);
            if (jSONObject3.has(next)) {
                int i11 = jSONObject3.getInt(next);
                Context context = this.f11040d;
                f fVar = null;
                boolean z10 = false;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    z10 = true;
                    fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (z10) {
                    sharedPreferences = fVar;
                }
                String string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", SessionDescription.SUPPORTED_SDP_VERSION);
                if (c.o(string)) {
                    j10 = 0;
                } else {
                    j10 = Long.parseLong(string);
                }
                if (0 == j10) {
                    jSONObject3.put(next, i10);
                    Context context2 = this.f11040d;
                    OTLogger.a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i10);
                    Intent intent = new Intent(next);
                    intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i10);
                    intent.setPackage(context2.getApplicationContext().getPackageName());
                    context2.sendBroadcast(intent);
                } else if (i11 != i10) {
                    jSONObject3.put(next, i10);
                    Context context3 = this.f11040d;
                    OTLogger.a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i10);
                    Intent intent2 = new Intent(next);
                    intent2.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i10);
                    intent2.setPackage(context3.getApplicationContext().getPackageName());
                    context3.sendBroadcast(intent2);
                }
            }
        }
    }

    @Nullable
    public JSONArray e(@NonNull String str) {
        String string = this.f11037a.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (c.o(string)) {
            return jSONArray;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            return jSONObject.has(str) ? new JSONArray(jSONObject.get(str).toString()) : jSONArray;
        } catch (JSONException e10) {
            OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e10.getMessage());
            return jSONArray;
        }
    }

    public boolean f(@NonNull String str, boolean z10) {
        JSONArray e10 = e(str);
        boolean z11 = false;
        for (int i10 = 0; i10 < e10.length(); i10++) {
            try {
                h(e10.get(i10).toString(), z10);
                z11 = true;
            } catch (JSONException e11) {
                OTLogger.a(6, "SdkListHelper", "Error while Updating consent of SDK " + e11.getMessage());
            }
        }
        return z11;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g(@androidx.annotation.NonNull java.lang.String r4) {
        /*
            r3 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x000d }
            r0.<init>(r4)     // Catch:{ JSONException -> 0x000d }
            org.json.JSONObject r4 = r3.f11039c     // Catch:{ JSONException -> 0x000b }
            r3.d(r4, r0)     // Catch:{ JSONException -> 0x000b }
            goto L_0x002a
        L_0x000b:
            r4 = move-exception
            goto L_0x000f
        L_0x000d:
            r4 = move-exception
            r0 = 0
        L_0x000f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error while Saving sdk status "
            r1.append(r2)
            java.lang.String r4 = r4.getMessage()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = 6
            java.lang.String r2 = "SdkListHelper"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r4)
        L_0x002a:
            if (r0 == 0) goto L_0x003f
            android.content.SharedPreferences r4 = r3.f11037a
            android.content.SharedPreferences$Editor r4 = r4.edit()
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "OT_INTERNAL_SDK_STATUS_MAP"
            android.content.SharedPreferences$Editor r4 = r4.putString(r1, r0)
            r4.apply()
        L_0x003f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.z.g(java.lang.String):void");
    }

    public void h(String str, boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject(this.f11037a.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
            if (jSONObject.has(str) && 2 != jSONObject.getInt(str)) {
                this.f11039c.put(str, z10 ? 1 : 0);
                OTLogger.a(4, "SdkListHelper", "Updated SDK status for  - " + str + " To " + this.f11039c.get(str));
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "SdkListHelper", "Error while updating sdk status " + e10.getMessage());
        }
    }
}
