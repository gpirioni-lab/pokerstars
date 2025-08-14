package e7;

import a7.b;
import android.text.TextUtils;
import com.google.android.gms.tagmanager.DataLayer;
import com.liveperson.api.response.model.j;
import com.liveperson.api.response.model.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public int f18392a;

    /* renamed from: b  reason: collision with root package name */
    public String f18393b;

    /* renamed from: c  reason: collision with root package name */
    public long f18394c;

    /* renamed from: d  reason: collision with root package name */
    public j f18395d;

    /* renamed from: e  reason: collision with root package name */
    public String f18396e;

    /* renamed from: f  reason: collision with root package name */
    public String f18397f;

    /* renamed from: g  reason: collision with root package name */
    public l f18398g;

    /* renamed from: h  reason: collision with root package name */
    public JSONArray f18399h;

    public a(JSONObject jSONObject) throws JSONException, b {
        String str;
        String str2;
        this.f18392a = jSONObject.optInt("sequence", -1);
        this.f18393b = jSONObject.optString("originatorId");
        if (jSONObject.isNull("originatorPId")) {
            str = null;
        } else {
            str = jSONObject.optString("originatorPId");
        }
        if (!TextUtils.isEmpty(str)) {
            this.f18393b = str;
        }
        this.f18394c = jSONObject.optLong("serverTimestamp");
        this.f18396e = jSONObject.optString("dialogId");
        if (jSONObject.isNull("eventId")) {
            str2 = null;
        } else {
            str2 = jSONObject.optString("eventId");
        }
        this.f18397f = str2;
        JSONObject optJSONObject = jSONObject.optJSONObject(DataLayer.EVENT_KEY);
        if (optJSONObject == null) {
            this.f18395d = null;
            return;
        }
        this.f18395d = new j(optJSONObject);
        this.f18398g = l.a(jSONObject.optJSONObject("originatorMetadata"));
        this.f18399h = jSONObject.optJSONArray(TtmlNode.TAG_METADATA);
    }

    public String toString() {
        return this.f18395d.toString();
    }
}
