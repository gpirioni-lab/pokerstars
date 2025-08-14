package i;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.c;
import com.google.firebase.perf.util.Constants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import h.d;
import org.json.JSONObject;

public class f {

    /* renamed from: a  reason: collision with root package name */
    public final d f11628a;

    public f(@NonNull Context context) {
        this.f11628a = new d(context, "OTT_DEFAULT_USER", false);
    }

    public void a(@Nullable String str) {
        if (!c.o(str)) {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("culture")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("culture");
                if (jSONObject2.has("MobileData")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("MobileData");
                    if (jSONObject3.has("multiProfileConsent")) {
                        JSONObject jSONObject4 = jSONObject3.getJSONObject("multiProfileConsent");
                        boolean optBoolean = jSONObject4.optBoolean(Constants.ENABLE_DISABLE, false);
                        boolean optBoolean2 = jSONObject4.optBoolean("downloadDataAfterSwitch", false);
                        int optInt = jSONObject4.optInt("maxProfilesLimit", 6);
                        OTLogger.a(3, "MultiprofileConsent", "Multiprofile consent isEnabled = " + optBoolean + ", downloadAfterSwitch = " + optBoolean2 + " , maximumProfileLimit = " + optInt);
                        SharedPreferences.Editor edit = this.f11628a.a().edit();
                        edit.putBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", optBoolean);
                        edit.putBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", optBoolean2);
                        edit.putInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", optInt);
                        edit.apply();
                    }
                }
            }
        }
    }
}
