package sg;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import okhttp3.Cookie;
import org.json.JSONException;
import org.json.JSONObject;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Cookie f39699a;

    a(Cookie cookie) {
        this.f39699a = cookie;
    }

    static List<a> a(Collection<Cookie> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Cookie aVar : collection) {
            arrayList.add(new a(aVar));
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public Cookie b() {
        return this.f39699a;
    }

    /* access modifiers changed from: package-private */
    public String c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f39699a.secure() ? "https" : "http");
        sb2.append("://");
        sb2.append(this.f39699a.domain());
        sb2.append(this.f39699a.path());
        sb2.append("|");
        sb2.append(this.f39699a.name());
        return sb2.toString();
    }

    public boolean d() {
        return this.f39699a.expiresAt() < System.currentTimeMillis();
    }

    public String e() {
        HashMap hashMap = new HashMap();
        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f39699a.name());
        hashMap.put("value", this.f39699a.value());
        hashMap.put("expiresAt", Long.valueOf(this.f39699a.expiresAt()));
        hashMap.put("domain", this.f39699a.domain());
        hashMap.put(mpsrvConstants.PYRInfoParamPath, this.f39699a.path());
        return new JSONObject(hashMap).toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!aVar.f39699a.name().equals(this.f39699a.name()) || !aVar.f39699a.domain().equals(this.f39699a.domain()) || !aVar.f39699a.path().equals(this.f39699a.path())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + this.f39699a.name().hashCode()) * 31) + this.f39699a.domain().hashCode()) * 31) + this.f39699a.path().hashCode();
    }

    a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        this.f39699a = new Cookie.Builder().name(jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME)).value(jSONObject.getString("value")).expiresAt(jSONObject.getLong("expiresAt")).domain(jSONObject.getString("domain")).path(jSONObject.getString(mpsrvConstants.PYRInfoParamPath)).build();
    }
}
