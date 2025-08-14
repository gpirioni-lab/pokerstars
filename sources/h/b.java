package h;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.a;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public d f11535a;

    public b(d dVar) {
        this.f11535a = dVar;
    }

    @NonNull
    public static JSONObject b(@NonNull Map<String, String> map, @Nullable JSONObject jSONObject) {
        boolean z10;
        if (jSONObject == null) {
            return new JSONObject();
        }
        JSONArray names = jSONObject.names();
        if (names == null) {
            return new JSONObject();
        }
        if (map.isEmpty()) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        for (int i10 = 0; i10 < names.length(); i10++) {
            try {
                String string = names.getString(i10);
                JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                if (!a.d(jSONObject3) && jSONObject3.has("CookiesCategoryIds")) {
                    JSONArray jSONArray = jSONObject3.getJSONArray("CookiesCategoryIds");
                    int i11 = 0;
                    while (true) {
                        if (i11 >= jSONArray.length()) {
                            z10 = false;
                            break;
                        } else if (map.containsKey(jSONArray.getString(i11).trim())) {
                            z10 = true;
                            break;
                        } else {
                            i11++;
                        }
                    }
                    if (z10) {
                        jSONObject2.put(string, jSONObject3);
                    }
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "GeneralVendors", "General Vendor: error on filtering" + e10);
            }
        }
        OTLogger.a(4, "GeneralVendors", "General Vendor: filtered vendors:" + jSONObject2);
        return jSONObject2;
    }

    @NonNull
    public JSONObject a() {
        String string = this.f11535a.a().getString("OT_GENERAL_VENDORS", "");
        if (!c.o(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(3, "GeneralVendors", "Something went wrong while parsing savedGeneral Vendors: " + e10);
            }
        }
        return new JSONObject();
    }

    public boolean c() {
        return this.f11535a.a().getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
    }

    public boolean d() {
        return this.f11535a.a().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false);
    }
}
