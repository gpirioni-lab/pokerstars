package e;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import h.d;
import h.f;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public class g {

    /* renamed from: a  reason: collision with root package name */
    public Context f11003a;

    public g(Context context) {
        this.f11003a = context;
    }

    public void a(@NonNull String str, int i10) {
        OTLogger.a(4, "OTConsentChanges", "Sending " + str + " broadcast, value = " + i10);
        Intent intent = new Intent(str);
        intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i10);
        intent.setPackage(this.f11003a.getApplicationContext().getPackageName());
        this.f11003a.sendBroadcast(intent);
    }

    public void b(@NonNull JSONObject jSONObject) {
        f fVar;
        Context context = this.f11003a;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OT_GROUP_ID_OBJECT", "");
        if (!c.o(string)) {
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    int i10 = jSONObject.getInt(next);
                    if (jSONObject2.has(next)) {
                        a(next, i10);
                    }
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "OTConsentChanges", "error in broadcasting status. err = " + e10.getMessage() + " changedConsents = " + jSONObject.toString());
            }
        }
    }
}
