package bb;

import android.text.TextUtils;
import com.liveperson.infra.g;
import gb.f;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.json.JSONException;
import org.json.JSONObject;
import s9.x0;
import sa.r0;
import sa.z;
import u7.c;
import w7.b;
import w8.e;

public class k extends c {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final cb.a f20474d;

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (exc instanceof SSLPeerUnverifiedException) {
                k.this.f20439b.b(r0.INVALID_CERTIFICATE, z.INVALID_CERTIFICATE, exc);
            } else {
                k.this.f20439b.a();
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject(str);
                    k.this.k(jSONObject);
                    String string = jSONObject.getString("android_SDK_min_version");
                    c cVar = c.f17176a;
                    cVar.a("ConfigurationFetcherTask", "onSuccess: Checking SDK version against version from lp-cdn");
                    db.g f10 = k.this.f20474d.f(k.this.f20451a);
                    if (f10 != null) {
                        f10.f(string);
                    }
                    if (!x0.b(string)) {
                        k.this.f20439b.b(r0.VERSION, z.INVALID_SDK_VERSION, new Exception("Current SDK version is smaller than the one from the server (" + string + "). SDK will not connect. Please upgrade SDK. "));
                        return;
                    }
                    cVar.a("ConfigurationFetcherTask", "Build version is OK");
                    f.g();
                    k.this.f20439b.a();
                }
            } catch (NullPointerException | JSONException unused) {
                k.this.f20439b.a();
            }
        }
    }

    public k(cb.a aVar) {
        this.f20474d = aVar;
    }

    /* access modifiers changed from: private */
    public void k(JSONObject jSONObject) {
        boolean z10 = true;
        try {
            z10 = jSONObject.getBoolean("enablePhotoSharing");
            c cVar = c.f17176a;
            cVar.a("ConfigurationFetcherTask", "onSuccess: configuration enablePhotoSharing is: " + z10);
        } catch (JSONException e10) {
            c.f17176a.q("ConfigurationFetcherTask", "getPhotoSharingEnabledConfiguration: photo sharing enabled parameter does not exist in configuration json", e10);
        }
        b.e().k("kill_switch_photo_sharing_enabled_preference_key", "appLevelPreferences", z10);
    }

    public String d() {
        return "ConfigurationFetcherTask";
    }

    public void execute() {
        c.f17176a.a("ConfigurationFetcherTask", "Running configuration check task...");
        f.h();
        new e(this.f20474d.j(this.f20451a, "leCdnDomain"), this.f20474d.d(this.f20451a), new a()).execute();
    }
}
