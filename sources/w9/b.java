package w9;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v9.a;
import v9.e;

public abstract class b extends d {

    /* renamed from: j  reason: collision with root package name */
    private static Comparator<a> f28550j = new a();

    /* renamed from: h  reason: collision with root package name */
    private JSONArray f28551h;

    /* renamed from: i  reason: collision with root package name */
    private List<a> f28552i;

    public b(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        n(jSONObject);
    }

    private boolean h(String str) {
        for (int i10 = 0; i10 < this.f28552i.size(); i10++) {
            if (this.f28552i.get(i10).c().equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int l(a aVar, a aVar2) {
        return aVar instanceof e ? -1 : 0;
    }

    private void m(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("actions");
        if (optJSONArray != null) {
            List<a> a10 = z9.a.a(optJSONArray, this.f28551h);
            this.f28552i = a10;
            if (a10 != null && a10.size() > 1) {
                Collections.sort(this.f28552i, f28550j);
            }
        }
    }

    private void n(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("click");
        if (optJSONObject != null) {
            this.f28551h = optJSONObject.optJSONArray(TtmlNode.TAG_METADATA);
            m(optJSONObject);
        }
    }

    public String i() {
        List<a> list = this.f28552i;
        if (list == null || list.size() <= 0) {
            return "";
        }
        if (h("link") || h("navigate")) {
            return "link";
        }
        if (h("publishText")) {
            return "button";
        }
        return "";
    }

    public List<a> j() {
        return this.f28552i;
    }

    @Nullable
    public JSONArray k() {
        return this.f28551h;
    }
}
