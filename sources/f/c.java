package f;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import h.d;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f11122a = new JSONObject();

    /* renamed from: b  reason: collision with root package name */
    public d f11123b;

    /* renamed from: c  reason: collision with root package name */
    public Context f11124c;

    public c(@NonNull Context context) {
        this.f11123b = new d(context, "OTT_DEFAULT_USER");
        this.f11124c = context;
    }

    public void a(@NonNull String str, @Nullable String str2) {
        if (!b.c.o(str2)) {
            this.f11122a.put(str, str2);
        }
    }

    public void b(@NonNull JSONObject jSONObject, @NonNull String str, @Nullable String str2, @Nullable String str3) {
        String str4;
        a("InteractionType", str);
        a("Country", str2);
        if (!b.c.o(str3)) {
            JSONObject jSONObject2 = new JSONObject(str3);
            if (jSONObject2.has("InteractionType") || jSONObject2.has("Country")) {
                jSONObject2.remove("InteractionType");
                jSONObject2.remove("Country");
            }
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    this.f11122a.put(next, jSONObject2.get(next));
                } catch (JSONException e10) {
                    OTLogger.a(6, "DsDataElementPayload", "Error on merging appendedCustomDSElements. Error msg = " + e10.getMessage());
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        Context context = this.f11124c;
        sb2.append(context.getApplicationInfo().loadLabel(context.getPackageManager()).toString());
        sb2.append("/");
        Context context2 = this.f11124c;
        try {
            str4 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 1).versionName;
        } catch (PackageManager.NameNotFoundException e11) {
            OTLogger.a(6, "DsDataElementPayload", "Error on getting Application versionName. Error msg = " + e11.getMessage());
            str4 = "";
        }
        sb2.append(str4);
        String sb3 = sb2.toString();
        String property = System.getProperty("http.agent");
        a("UserAgent", sb3 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + property);
        jSONObject.put("dsDataElements", this.f11122a);
        OTLogger.a(4, "DsDataElementPayload", "DS DataElement Object : " + jSONObject.getJSONObject("dsDataElements"));
    }
}
