package v9;

import aa.a;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import org.json.JSONException;
import org.json.JSONObject;

public class d extends a {

    /* renamed from: g  reason: collision with root package name */
    private String f28518g;

    /* renamed from: h  reason: collision with root package name */
    private String f28519h;

    /* renamed from: i  reason: collision with root package name */
    private String f28520i;

    public d(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        this.f28520i = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.f28518g = jSONObject.getString("lo");
        this.f28519h = jSONObject.getString("la");
    }

    public void a(a aVar) {
    }

    public String f() {
        if (!TextUtils.isEmpty(this.f28520i)) {
            return this.f28520i;
        }
        return g() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + h();
    }

    public String g() {
        return this.f28519h;
    }

    public String h() {
        return this.f28518g;
    }

    @NonNull
    public String toString() {
        return getClass().getSimpleName() + "(\n";
    }
}
