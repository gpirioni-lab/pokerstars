package y9;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w9.c;
import w9.d;

public abstract class b extends d {

    /* renamed from: h  reason: collision with root package name */
    protected List<c> f28878h;

    /* renamed from: i  reason: collision with root package name */
    private String f28879i;

    public b(JSONObject jSONObject, @Nullable String str) throws JSONException {
        super(jSONObject);
        this.f28879i = "elements";
        if (!TextUtils.isEmpty(str)) {
            this.f28879i = str;
        }
        this.f28878h = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray(this.f28879i);
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            d b10 = z9.b.f28913a.b(jSONArray.getJSONObject(i10));
            if (b10 != null) {
                b10.e(this);
            }
            if (b10 != null) {
                this.f28878h.add(b10);
            }
        }
    }

    public List<c> g() {
        return this.f28878h;
    }

    public b(JSONObject jSONObject) throws JSONException {
        this(jSONObject, (String) null);
    }
}
