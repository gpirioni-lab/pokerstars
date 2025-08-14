package d8;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c9.d;
import com.google.android.gms.tagmanager.DataLayer;
import com.google.firebase.messaging.Constants;
import com.liveperson.infra.b;
import com.liveperson.infra.i;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.Map;
import n8.f;
import org.json.JSONException;
import org.json.JSONObject;
import r7.a;
import s9.z;
import u7.c;

public class a0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f18339a = "a0";

    public static Bundle a(Map<String, String> map) {
        Bundle bundle = new Bundle();
        for (Map.Entry next : map.entrySet()) {
            bundle.putString((String) next.getKey(), (String) next.getValue());
        }
        return bundle;
    }

    @Nullable
    public static f b(String str, Context context, Map<String, String> map) {
        try {
            return c(str, context, a(map));
        } catch (Exception e10) {
            c.f17176a.e(f18339a, a.ERR_0000010A, "Push message parsing error", e10);
            return null;
        }
    }

    @NonNull
    private static f c(String str, Context context, Bundle bundle) throws JSONException {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10 = str;
        Bundle bundle2 = bundle;
        String string = bundle2.getString(Constants.MessagePayloadKeys.COLLAPSE_KEY);
        String string2 = bundle2.getString(WebComponentsConstants.StarsWebConstants.MESSAGE);
        String string3 = bundle2.getString("title");
        boolean z10 = true;
        boolean z11 = false;
        String str11 = "";
        if (!TextUtils.isEmpty(string2)) {
            int indexOf = string2.indexOf(":");
            if (indexOf != -1) {
                str2 = string2.substring(0, indexOf).trim();
                str3 = string2.substring(indexOf + 1).trim();
                if (z.a(str3)) {
                    str3 = i8.a.f18524a.c(str3);
                }
            } else {
                str3 = string2;
                str2 = str11;
            }
        } else {
            str3 = str11;
            str2 = str3;
        }
        f fVar = new f(str10, str2, str3);
        String string4 = bundle2.getString("payload");
        if (!TextUtils.isEmpty(string3)) {
            fVar.A(string3);
        }
        if (!TextUtils.isEmpty(string4)) {
            JSONObject jSONObject = new JSONObject(string4);
            String optString = jSONObject.optString("conversationId");
            String optString2 = jSONObject.optString("backendService");
            str7 = jSONObject.optString("leEngagementId");
            String optString3 = jSONObject.optString("leCampaignId");
            boolean optBoolean = jSONObject.optBoolean("isProactivePush");
            if (optBoolean || !optString2.equals("c2m")) {
                z10 = optBoolean;
            }
            str5 = jSONObject.optString("lookBackPeriod");
            str4 = jSONObject.optString("agentPid");
            String optString4 = jSONObject.optString("transactionId");
            String optString5 = jSONObject.optString(DataLayer.EVENT_KEY);
            String optString6 = jSONObject.optString("badge");
            if (!TextUtils.isEmpty(optString6) && TextUtils.isDigitsOnly(optString6)) {
                fVar.u(Integer.parseInt(optString6));
            }
            if (!TextUtils.isEmpty(optString5)) {
                fVar.x(optString5);
            }
            str8 = optString2;
            str9 = optString;
            str11 = optString4;
            String str12 = optString3;
            z11 = z10;
            str6 = str12;
        } else {
            str9 = str11;
            str8 = str9;
            str7 = str8;
            str6 = str7;
            str5 = str6;
            str4 = str5;
        }
        fVar.t(str9);
        fVar.s(string);
        fVar.q(str8);
        fVar.B(str11);
        if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str6)) {
            fVar.w(string2);
            fVar.r(new b(Long.valueOf(str6), Long.valueOf(str7), z11));
            if (!TextUtils.isEmpty(str5)) {
                fVar.v(Long.valueOf(str5));
            }
            fVar.p(str4);
            if (context != null) {
                d dVar = d.f17408a;
                dVar.n(context.getApplicationContext());
                dVar.p(str10, fVar);
                i.instance.getEventManagerService().h(str, str11, true, s7.a.DELIVERY, (String) null, (String) null, context.getApplicationContext());
            }
        }
        return fVar;
    }
}
