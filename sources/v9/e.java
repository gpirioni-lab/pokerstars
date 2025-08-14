package v9;

import aa.a;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class e extends a {

    /* renamed from: g  reason: collision with root package name */
    private String f28521g;

    /* renamed from: h  reason: collision with root package name */
    private JSONArray f28522h;

    public e(JSONObject jSONObject, @Nullable JSONArray jSONArray) throws JSONException {
        super(jSONObject);
        this.f28521g = jSONObject.getString("text");
        this.f28522h = jSONArray;
    }

    public void a(a aVar) {
    }

    public String f() {
        return h();
    }

    public JSONArray g() {
        return this.f28522h;
    }

    public String h() {
        return this.f28521g;
    }

    @NonNull
    public String toString() {
        return getClass().getSimpleName() + "(\n";
    }
}
