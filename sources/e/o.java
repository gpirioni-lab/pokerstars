package e;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.c;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.urbanairship.util.Attributes;
import h.d;
import org.json.JSONException;
import org.json.JSONObject;

public class o {

    /* renamed from: a  reason: collision with root package name */
    public d f11024a;

    public o(@NonNull Context context) {
        this.f11024a = new d(context, "OTT_DEFAULT_USER");
    }

    @Nullable
    public OTGeolocationModel a(int i10) {
        SharedPreferences a10;
        String str;
        String str2 = "";
        if (i10 == 1) {
            a10 = this.f11024a.a();
            str = "OTT_USER_CONSENT_LOCATION";
        } else if (i10 == 2) {
            a10 = this.f11024a.a();
            str = "OT_DATA_DOWNLOADED_GEO_LOCATION";
        } else {
            if (i10 == 3) {
                a10 = this.f11024a.a();
                str = "OT_CONSENTED_LOCATION";
            }
            return c(str2);
        }
        str2 = a10.getString(str, str2);
        return c(str2);
    }

    @Nullable
    public OTGeolocationModel b(int i10, @NonNull String str, @NonNull String str2) {
        SharedPreferences.Editor edit;
        String jSONObject;
        String str3;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Attributes.COUNTRY, str);
        jSONObject2.put(RemoteConfigConstants.ResponseFieldKey.STATE, str2);
        if (i10 == 1) {
            edit = this.f11024a.a().edit();
            jSONObject = jSONObject2.toString();
            str3 = "OTT_USER_CONSENT_LOCATION";
        } else if (i10 == 2) {
            edit = this.f11024a.a().edit();
            jSONObject = jSONObject2.toString();
            str3 = "OT_DATA_DOWNLOADED_GEO_LOCATION";
        } else {
            if (i10 == 3) {
                edit = this.f11024a.a().edit();
                jSONObject = jSONObject2.toString();
                str3 = "OT_CONSENTED_LOCATION";
            }
            return c(jSONObject2.toString());
        }
        edit.putString(str3, jSONObject).apply();
        return c(jSONObject2.toString());
    }

    @Nullable
    public OTGeolocationModel c(@Nullable String str) {
        if (c.o(str)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(str);
            oTGeolocationModel.country = jSONObject.optString(Attributes.COUNTRY);
            oTGeolocationModel.state = jSONObject.optString(RemoteConfigConstants.ResponseFieldKey.STATE);
        } catch (JSONException e10) {
            OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e10.getMessage());
        }
        return oTGeolocationModel;
    }
}
