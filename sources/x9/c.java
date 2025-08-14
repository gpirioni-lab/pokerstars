package x9;

import aa.a;
import com.google.android.gms.common.internal.ImagesContract;
import org.json.JSONException;
import org.json.JSONObject;
import w9.b;

public class c extends b {

    /* renamed from: k  reason: collision with root package name */
    private String f28828k;

    /* renamed from: l  reason: collision with root package name */
    private String f28829l;

    public c(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        this.f28828k = jSONObject.getString(ImagesContract.URL);
        this.f28829l = jSONObject.optString("caption");
    }

    public void a(a aVar) {
        aVar.a(this);
    }

    public String o() {
        return this.f28828k;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName() + " - Caption:" + this.f28829l + ", Url: " + this.f28828k);
        return sb2.toString();
    }
}
