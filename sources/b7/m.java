package b7;

import a7.b;
import d7.a;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class m extends a {

    /* renamed from: b  reason: collision with root package name */
    ArrayList<e7.a> f17271b;

    public m(JSONArray jSONArray) throws JSONException {
        super((JSONObject) null);
        b(jSONArray);
    }

    private void b(JSONArray jSONArray) throws JSONException {
        this.f17271b = new ArrayList<>(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                this.f17271b.add(new e7.a(jSONArray.getJSONObject(i10)));
            } catch (b e10) {
                c.f17176a.q("QueryMessagesResponse", "Bad message.", e10);
            }
        }
    }

    public ArrayList<e7.a> a() {
        return this.f17271b;
    }
}
