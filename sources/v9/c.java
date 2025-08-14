package v9;

import aa.a;
import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import org.json.JSONException;
import org.json.JSONObject;

public class c extends a {

    /* renamed from: g  reason: collision with root package name */
    private String f28516g;

    /* renamed from: h  reason: collision with root package name */
    private String f28517h;

    public c(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        JSONObject optJSONObject = jSONObject.optJSONObject("android");
        if (optJSONObject != null) {
            this.f28516g = optJSONObject.getString("uri");
            this.f28517h = optJSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            return;
        }
        this.f28516g = jSONObject.getString("uri");
        this.f28517h = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
    }

    public void a(a aVar) {
    }

    public String f() {
        if (TextUtils.isEmpty(this.f28517h)) {
            return this.f28516g;
        }
        return this.f28517h;
    }

    public String g() {
        return this.f28516g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName() + "(\n");
        return sb2.toString();
    }
}
