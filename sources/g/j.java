package g;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import e.s;
import e.t;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;
import retrofit2.u;

public class j {
    public void a(@NonNull Context context, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        if (jSONObject.has("otData")) {
            jSONObject2 = jSONObject.getJSONObject("otData");
        } else {
            jSONObject2 = null;
        }
        if (jSONObject.has("vendorListData")) {
            JSONObject jSONObject5 = jSONObject.getJSONObject("vendorListData");
            if (jSONObject5.has("iabData")) {
                jSONObject4 = jSONObject5.getJSONObject("iabData");
            } else {
                jSONObject4 = null;
            }
            if (jSONObject5.has("googleData")) {
                jSONObject3 = jSONObject5.getJSONObject("googleData");
            } else {
                jSONObject3 = null;
            }
        } else {
            jSONObject3 = null;
            jSONObject4 = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "") == null) {
            String string = sharedPreferences.getString("OT_GENERIC_PROFILE_IDENTIFIER", (String) null);
            if (c.o(string)) {
                string = UUID.randomUUID().toString();
                sharedPreferences.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
            }
            sharedPreferences.edit().putString("OT_ACTIVE_PROFILE_ID", string.toLowerCase(Locale.US)).apply();
        }
        if (jSONObject2 != null) {
            new e(context).i((u<String>) null, jSONObject2.toString(), (OTCallback) null, (Handler) null, oTPublishersHeadlessSDK, false);
        }
        if (jSONObject4 != null) {
            new t(context).k(context, jSONObject4.toString());
        }
        if (jSONObject3 != null) {
            new s(context).d(context, jSONObject3.toString());
        }
    }
}
