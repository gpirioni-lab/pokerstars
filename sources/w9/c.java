package w9;

import aa.b;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class c implements b {

    /* renamed from: a  reason: collision with root package name */
    protected String f28553a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f28554b = true;

    /* renamed from: c  reason: collision with root package name */
    public boolean f28555c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f28556d = true;

    /* renamed from: e  reason: collision with root package name */
    public boolean f28557e = true;

    /* renamed from: f  reason: collision with root package name */
    private c f28558f;

    public c(JSONObject jSONObject) throws JSONException {
        this.f28553a = jSONObject.getString(SessionDescription.ATTR_TYPE);
    }

    public c b() {
        return this.f28558f;
    }

    public String c() {
        return this.f28553a;
    }

    public void d(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f28554b = z10;
        this.f28555c = z11;
        this.f28556d = z12;
        this.f28557e = z13;
    }

    public void e(c cVar) {
        this.f28558f = cVar;
    }

    public abstract String toString();
}
