package y;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import e.x;
import e.z;
import h.e;
import h.f;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public Context f16185a;

    /* renamed from: b  reason: collision with root package name */
    public h.d f16186b;

    public d(Context context) {
        this.f16185a = context;
        this.f16186b = new h.d(context, "OTT_DEFAULT_USER");
    }

    @NonNull
    public static StringBuilder e(@NonNull Map<String, Integer> map, @NonNull String[] strArr) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            Integer num = map.get(str);
            if (num != null) {
                sb2.append(f.a(num.intValue(), 2));
            }
        }
        return sb2;
    }

    public int a(String str) {
        int i10;
        if (!f(str)) {
            return 0;
        }
        Context context = this.f16185a;
        JSONObject jSONObject = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        e eVar = new e(context);
        new z(context);
        try {
            if (jSONObject.has(str)) {
                i10 = jSONObject.getInt(str);
            } else {
                i10 = eVar.a(str);
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Consent " + e10.getMessage());
            i10 = -1;
        }
        if (i10 == 1) {
            return 2;
        }
        return 1;
    }

    public int b(String str, String str2) {
        return (f(str) || f(str2)) ? 1 : 0;
    }

    public int c(boolean z10) {
        return z10 ? 1 : 2;
    }

    public String d(@NonNull h.d dVar) {
        String str = "";
        String string = dVar.a().getString("OT_TEMPLATE_TYPE", str);
        if (!c.o(string)) {
            str = string;
        }
        if (dVar.a().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
            return "USNATIONAL";
        }
        return str;
    }

    public boolean f(@NonNull String str) {
        return !c.o(str) && c.p(str, this.f16186b.a().getString("OT_UI_VALID_GROUP_IDS", ""));
    }

    public boolean g(@NonNull String str) {
        f fVar;
        boolean z10;
        Context context = this.f16185a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z10 = true;
        } else {
            fVar = null;
            z10 = false;
        }
        new b(context);
        if (z10) {
            sharedPreferences = fVar;
        }
        if (!sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false) || !str.equalsIgnoreCase(d(this.f16186b))) {
            return true;
        }
        return false;
    }
}
