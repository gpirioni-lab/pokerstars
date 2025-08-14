package g;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.b;
import retrofit2.d;
import retrofit2.u;
import u.y2;

public class h implements d<String> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JSONObject[] f11388a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y2.a f11389b;

    public h(e eVar, JSONObject[] jSONObjectArr, y2.a aVar) {
        this.f11388a = jSONObjectArr;
        this.f11389b = aVar;
    }

    public void onFailure(b<String> bVar, Throwable th2) {
        OTLogger.a(6, "NetworkRequestHandler", "IAB Vendor Disclosure API Failed :  " + th2.getMessage());
        this.f11389b.a(new JSONObject());
    }

    public void onResponse(b<String> bVar, u<String> uVar) {
        this.f11388a[0] = new JSONObject();
        OTLogger.a(4, "NetworkRequestHandler", "IAB Vendor Disclosure API Success : " + uVar.a());
        try {
            if (uVar.a() != null) {
                this.f11388a[0] = new JSONObject(uVar.a());
                this.f11389b.a(this.f11388a[0]);
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "NetworkRequestHandler", "Error while fetching IAB Vendor Disclosure details:  " + e10.getMessage());
            this.f11389b.a(new JSONObject());
        }
    }
}
