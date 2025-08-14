package e;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import f.a;
import h.d;
import h.e;
import h.f;
import org.json.JSONArray;
import org.json.JSONObject;

public class k {

    /* renamed from: a  reason: collision with root package name */
    public d f11009a;

    /* renamed from: b  reason: collision with root package name */
    public e f11010b;

    public k(@NonNull Context context) {
        d dVar = new d(context, "OTT_DEFAULT_USER");
        this.f11009a = dVar;
        this.f11010b = new e(dVar);
    }

    @NonNull
    public String a() {
        return this.f11009a.a().getString("OTT_CONSENT_LOG_DATA", "");
    }

    public void b(int i10) {
        this.f11010b.f11542a.a().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", i10).apply();
    }

    public void c(@NonNull Context context, @NonNull String str) {
        boolean z10;
        OTLogger.a(4, "consentLoggingDH", "override data subject identifier : " + str);
        JSONObject jSONObject = new JSONObject();
        if (!this.f11010b.n().equals(str)) {
            e(str);
            f();
            if (!c.o(a())) {
                jSONObject = new JSONObject(a());
            }
            if (jSONObject.length() > 0) {
                f fVar = null;
                boolean z11 = false;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    sharedPreferences = fVar;
                }
                if (sharedPreferences.getInt("OTT_USER_CONSENT_STATUS", -1) == 1) {
                    z11 = true;
                }
                if (z11) {
                    OTLogger.a(4, "consentLoggingDH", "Consent logging with overridden data subject identifier");
                    if (jSONObject.getJSONObject("consentPayload").getJSONArray("purposes").length() > 0) {
                        new g.e(context).f("https://cookies2-ds.dev.otdev.org/request/v1/", jSONObject.getString("consentApi"), jSONObject.getJSONObject("consentPayload").toString(), 1);
                    }
                }
            }
        }
    }

    public void d(@NonNull a aVar) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("identifier", aVar.f11118b.f11121c);
        jSONObject.put("purposes", aVar.f11118b.f11120b);
        jSONObject.put("requestInformation", aVar.f11118b.f11119a);
        jSONObject2.put("consentApi", aVar.f11117a);
        jSONObject2.put("consentPayload", jSONObject);
        OTLogger.a(3, "consent data", "data" + jSONObject2);
        this.f11009a.a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject2.toString()).apply();
        this.f11009a.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject2.toString()).apply();
        if (!this.f11009a.a().getString("OT_CL_DEFAULT_PAYLOAD", "").isEmpty()) {
            String string = this.f11009a.a().getString("OT_CL_DEFAULT_PAYLOAD", "");
            String string2 = this.f11009a.a().getString("OT_CL_DEFAULT_TRANSACTION_VALUES", "");
            JSONObject jSONObject3 = new JSONObject(string);
            jSONObject3.getJSONObject("consentPayload").put("purposes", new JSONArray(string2));
            OTLogger.a(3, "consentLoggingDH", "default payload " + jSONObject3);
            this.f11009a.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject3.toString()).apply();
        }
    }

    public void e(@NonNull String str) {
        this.f11010b.f11542a.a().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", str).apply();
    }

    public void f() {
        try {
            if (!c.o(a())) {
                OTLogger.a(4, "consentLoggingDH", "setting DSID to Consent payload");
                JSONObject jSONObject = new JSONObject(a());
                String n10 = this.f11010b.n();
                jSONObject.getJSONObject("consentPayload").put("identifier", n10);
                this.f11009a.a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject.toString()).apply();
                if (!this.f11009a.a().getString("OT_CL_DEFAULT_PAYLOAD", "").isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject(this.f11009a.a().getString("OT_CL_DEFAULT_PAYLOAD", ""));
                    jSONObject2.getJSONObject("consentPayload").put("identifier", n10);
                    this.f11009a.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject2.toString()).apply();
                }
            }
        } catch (Exception e10) {
            OTLogger.a(6, "consentLoggingDH", "error while setting DSID to consent payload" + e10.getMessage());
        }
    }
}
