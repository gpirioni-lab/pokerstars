package y9;

import ba.a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c extends b {

    /* renamed from: j  reason: collision with root package name */
    private boolean f28880j = this.f28553a.equals("vertical");

    /* renamed from: k  reason: collision with root package name */
    private String f28881k = "";

    /* renamed from: l  reason: collision with root package name */
    private boolean f28882l = true;

    /* renamed from: m  reason: collision with root package name */
    private List<Integer> f28883m = new ArrayList();

    public c(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        try {
            if (jSONObject.has("border")) {
                this.f28881k = jSONObject.getString("border");
            }
            if (jSONObject.has("borderLine")) {
                this.f28882l = jSONObject.getBoolean("borderLine");
            }
            if (jSONObject.has("percentages")) {
                h(jSONObject);
            }
        } catch (Exception e10) {
            a aVar = a.f20422b;
            aVar.c("LayoutElement", "Failed to parse layout element " + e10);
        }
    }

    private void h(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("percentages");
        if (jSONArray.length() > 0) {
            int i10 = 0;
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                int intValue = ((Integer) jSONArray.get(i11)).intValue();
                this.f28883m.add(Integer.valueOf(intValue));
                i10 += intValue;
            }
            if (i10 < 100 && this.f28878h.size() != this.f28883m.size()) {
                int i12 = 100 - i10;
                int size = this.f28878h.size() - this.f28883m.size();
                for (int i13 = 0; i13 < size; i13++) {
                    this.f28883m.add(Integer.valueOf(i12 / size));
                }
            } else if (i10 < 100) {
                List<Integer> list = this.f28883m;
                int intValue2 = list.get(list.size() - 1).intValue();
                List<Integer> list2 = this.f28883m;
                list2.set(list2.size() - 1, Integer.valueOf(intValue2 + (100 - i10)));
            }
        }
    }

    public void a(aa.a aVar) {
        aVar.c(this);
    }

    public List<Integer> i() {
        return this.f28883m;
    }

    public String j() {
        return this.f28881k;
    }

    public boolean k() {
        return this.f28882l;
    }

    public boolean l() {
        return this.f28880j;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName() + "{\n");
        sb2.append("Elements[\n");
        List<w9.c> list = this.f28878h;
        if (list != null) {
            for (w9.c cVar : list) {
                sb2.append(cVar.toString());
            }
        }
        sb2.append("]\n");
        sb2.append("}\n");
        return sb2.toString();
    }
}
