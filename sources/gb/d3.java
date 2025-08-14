package gb;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class d3 {

    /* renamed from: a  reason: collision with root package name */
    public String f25518a;

    /* renamed from: b  reason: collision with root package name */
    public double f25519b;

    /* renamed from: c  reason: collision with root package name */
    public String f25520c;

    /* renamed from: d  reason: collision with root package name */
    public String f25521d;

    /* renamed from: e  reason: collision with root package name */
    public String f25522e;

    /* renamed from: f  reason: collision with root package name */
    public String f25523f;

    /* renamed from: g  reason: collision with root package name */
    public String f25524g;

    public d3(JSONObject jSONObject) {
        try {
            if (jSONObject.has("dialogId")) {
                this.f25521d = jSONObject.getString("dialogId");
            }
            if (jSONObject.has("expires")) {
                this.f25519b = jSONObject.getDouble("expires");
            }
            if (jSONObject.has("sessionState")) {
                this.f25520c = jSONObject.getString("sessionState");
            }
            if (jSONObject.has("serviceId")) {
                this.f25518a = jSONObject.getString("serviceId");
            }
            if (jSONObject.has("mode")) {
                this.f25522e = jSONObject.getString("mode");
            }
            if (jSONObject.has("notificationKey")) {
                this.f25523f = jSONObject.getString("notificationKey");
            }
            if (jSONObject.has("callLink")) {
                this.f25524g = jSONObject.getString("callLink");
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public String a() {
        if ("invited".equals(this.f25523f)) {
            return "COLLABORATION_CALL_INVITED";
        }
        if (WebComponentsConstants.BBA_RESULT_ACCEPTED.equals(this.f25523f)) {
            return "COLLABORATION_CALL_ACCEPTED";
        }
        if ("declined".equals(this.f25523f)) {
            return "COLLABORATION_CALL_DECLINED";
        }
        if ("ended".equals(this.f25523f)) {
            return "COLLABORATION_CALL_ENDED";
        }
        if ("ended_by_consumer".equals(this.f25523f)) {
            return "COLLABORATION_CALL_ENDED_BY_CONSUMER";
        }
        if ("ended_by_agent".equals(this.f25523f)) {
            return "COLLABORATION_CALL_ENDED_BY_AGENT";
        }
        if ("timeout".equals(this.f25523f)) {
            return "COLLABORATION_CALL_TIMEOUT";
        }
        if ("not_joined".equals(this.f25523f)) {
            return "COLLABORATION_CALL_NOT_JOINED";
        }
        if ("joined".equals(this.f25523f)) {
            return "COLLABORATION_CALL_JOINED";
        }
        if ("cancel_invitation".equals(this.f25523f)) {
            return "COLLABORATION_CALL_CANCEL_INVITATION";
        }
        if ("consumer_left".equals(this.f25523f)) {
            return "COLLABORATION_CALL_CONSUMER_LEFT";
        }
        return null;
    }

    public JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("serviceId", this.f25518a);
            jSONObject.put("expires", this.f25519b);
            jSONObject.put("sessionState", this.f25520c);
            jSONObject.put("dialogId", this.f25521d);
            jSONObject.put("mode", this.f25522e);
            jSONObject.put("notificationKey", this.f25523f);
            jSONObject.put("callLink", this.f25524g);
            return jSONObject;
        } catch (JSONException e10) {
            c.f17176a.q("CoBrowseMetadata", "getJsonString: error parsing quick reply json", e10);
            return null;
        }
    }

    public boolean c() {
        return ta.c.f28350c.equals(this.f25520c);
    }

    public boolean d() {
        return ta.c.f28349b.equals(this.f25520c);
    }

    public boolean e() {
        if ((ta.c.f28352e.equals(this.f25523f) || ta.c.f28353f.equals(this.f25523f)) && ta.c.f28351d.equals(this.f25520c)) {
            return true;
        }
        if (!ta.c.f28354g.equals(this.f25523f) || !ta.c.f28351d.equals(this.f25520c)) {
            return false;
        }
        return true;
    }

    public boolean f() {
        return ta.c.f28352e.equals(this.f25523f);
    }

    public boolean g() {
        if (c()) {
            return false;
        }
        return d() || e();
    }

    public boolean h() {
        return ta.c.f28348a.equals(this.f25522e);
    }
}
