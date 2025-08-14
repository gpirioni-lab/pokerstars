package b7;

import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected JSONObject f17224a = new JSONObject();

    /* access modifiers changed from: protected */
    public abstract String a();

    /* access modifiers changed from: protected */
    public abstract void b(JSONObject jSONObject) throws JSONException;

    public String c(long j10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TtmlNode.ATTR_ID, j10);
            jSONObject.put(SessionDescription.ATTR_TYPE, a());
            jSONObject.put("kind", "req");
            b(jSONObject);
        } catch (JSONException e10) {
            c.f17176a.e("AbstractRequest", r7.a.ERR_00000058, "JSON Exception while parsing AbstractRequest!", e10);
        }
        return jSONObject.toString();
    }
}
