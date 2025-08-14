package e7;

import android.text.TextUtils;
import jb.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sa.j0;
import u7.c;

public class b extends d7.a<a> {

    /* renamed from: b  reason: collision with root package name */
    public a f18400b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f18401a;

        /* renamed from: b  reason: collision with root package name */
        private com.liveperson.api.response.model.a[] f18402b;

        public a(JSONObject jSONObject) throws JSONException {
            String optString = jSONObject.optString("subscriptionId");
            this.f18401a = optString;
            if (!TextUtils.isEmpty(optString)) {
                JSONArray optJSONArray = jSONObject.optJSONArray("changes");
                optJSONArray = optJSONArray == null ? new JSONArray() : optJSONArray;
                this.f18402b = new com.liveperson.api.response.model.a[optJSONArray.length()];
                int i10 = 0;
                while (true) {
                    com.liveperson.api.response.model.a[] aVarArr = this.f18402b;
                    if (i10 < aVarArr.length) {
                        try {
                            aVarArr[i10] = new com.liveperson.api.response.model.a(optJSONArray.getJSONObject(i10));
                        } catch (a7.a e10) {
                            c.f17176a.e("cqm.ExConversationChangeNotification", r7.a.ERR_000000AE, "Failed to parse JSON", e10);
                        }
                        i10++;
                    } else {
                        return;
                    }
                }
            } else {
                throw new JSONException("no subscription id");
            }
        }

        public com.liveperson.api.response.model.a[] a() {
            return this.f18402b;
        }

        public String b() {
            return this.f18401a;
        }
    }

    public b(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        this.f18400b = new a(jSONObject.getJSONObject("body"));
    }

    public static x8.a a(j0 j0Var) {
        return new k(j0Var);
    }
}
