package e;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONException;
import org.json.JSONObject;

public class n {

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f11022a;

    /* renamed from: b  reason: collision with root package name */
    public JSONObject f11023b;

    public n(@NonNull JSONObject jSONObject) {
        new JSONObject();
        this.f11022a = jSONObject;
    }

    public void a(@NonNull String str, boolean z10) {
        String str2;
        if (this.f11022a.has(str)) {
            try {
                JSONObject jSONObject = this.f11022a.getJSONObject(str);
                int optInt = jSONObject.optInt(OTVendorUtils.CONSENT_TYPE, -1);
                if (-1 != optInt && 2 != optInt) {
                    jSONObject.put(OTVendorUtils.CONSENT_TYPE, String.valueOf(z10 ? 1 : 0));
                    OTLogger.a(4, "GeneralVendors", "Consent updated for Vendor: " + str + " as " + z10);
                }
            } catch (JSONException e10) {
                str2 = "error while updating Vendor status:" + e10;
            }
        } else {
            str2 = "Given Vendor ID " + str + " does not match with any existing vendors. Please check and pass the correct Vendor ID";
            OTLogger.a(6, "GeneralVendors", str2);
        }
    }

    public void b(JSONObject jSONObject) {
        this.f11023b = null;
    }
}
