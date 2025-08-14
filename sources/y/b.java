package y;

import android.content.Context;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import h.a;
import h.e;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class b {

    /* renamed from: d  reason: collision with root package name */
    public static final Integer f16177d = 10;

    /* renamed from: e  reason: collision with root package name */
    public static final Integer f16178e = 30;

    /* renamed from: a  reason: collision with root package name */
    public Context f16179a;

    /* renamed from: b  reason: collision with root package name */
    public Map<String, Integer> f16180b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public a f16181c;

    public b(@NonNull Context context) {
        this.f16181c = new a(context);
        this.f16179a = context;
        e();
    }

    public void a() {
        if (this.f16180b.isEmpty()) {
            e();
        }
        if (!this.f16180b.keySet().isEmpty()) {
            for (String next : this.f16180b.keySet()) {
                if (!c.o(next)) {
                    this.f16181c.a(next);
                }
            }
        }
    }

    public void b(@NonNull String str, @NonNull String str2, String str3) {
        OTLogger.a(3, "GppDataStorage", "Saving Gpp data to default Shared Preferences");
        OTLogger.a(3, "OneTrust", "Gpp string: " + str);
        this.f16181c.f11534a.edit().putString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, str).apply();
        OTLogger.a(3, "GppDataStorage", "Gpp version: 1");
        this.f16181c.f11534a.edit().putInt(OTGppKeys.IAB_GPP_HDR_VERSION, 1).apply();
        OTLogger.a(3, "GppDataStorage", "Gpp Section Ids: " + str2);
        this.f16181c.f11534a.edit().putString(OTGppKeys.IAB_GPP_HDR_SECTIONS, str2).apply();
        OTLogger.a(3, "GppDataStorage", "Gpp current region section id: " + str3);
        this.f16181c.f11534a.edit().putString(OTGppKeys.IAB_GPP_GPP_SID, str3).apply();
    }

    public final void c(JSONObject jSONObject) {
        for (String next : this.f16180b.keySet()) {
            if (!c.o(next)) {
                Integer num = this.f16180b.get(next);
                if (f16177d.equals(num) && this.f16181c.f11534a.contains(next)) {
                    jSONObject.put(next, this.f16181c.d(next));
                }
                if (f16178e.equals(num) && this.f16181c.f11534a.contains(next)) {
                    jSONObject.put(next, this.f16181c.e(next));
                }
                this.f16181c.a(next);
            }
        }
    }

    public final void d(@NonNull JSONObject jSONObject, @NonNull String str) {
        if (jSONObject.has(str)) {
            a aVar = this.f16181c;
            aVar.f11534a.edit().putString(str, jSONObject.optString(str)).apply();
        }
    }

    public final void e() {
        String str;
        Map<String, Integer> map;
        Map<String, Integer> map2 = this.f16180b;
        Integer num = f16178e;
        map2.put(OTGppKeys.IAB_GPP_HDR_GPP_STRING, num);
        Map<String, Integer> map3 = this.f16180b;
        Integer num2 = f16177d;
        map3.put(OTGppKeys.IAB_GPP_HDR_VERSION, num2);
        this.f16180b.put(OTGppKeys.IAB_GPP_HDR_SECTIONS, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_GPP_SID, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_TCFEU2_STRING, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_USP1_STRING, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_US_NAT_STRING, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_USVA_STRING, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_USCO_STRING, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_USCT_STRING, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_USUT_STRING, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_CMPSDKID, num2);
        this.f16180b.put(OTGppKeys.IAB_GPP_CMPSDKVERSION, num2);
        this.f16180b.put(OTGppKeys.IAB_GPP_POLICYVERSION, num2);
        this.f16180b.put(OTGppKeys.IAB_GPP_GDPRAPPLIES, num2);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHERCC, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, num2);
        if (new e(this.f16179a).A()) {
            map = this.f16180b;
            str = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
        } else {
            map = this.f16180b;
            str = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
        }
        map.put(str, num2);
        this.f16180b.put(OTGppKeys.IAB_GPP_VENDORCONSENTS, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PURPOSECONSENTS, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_1, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_2, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_3, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_4, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_5, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_6, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_7, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_8, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_9, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_10, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_USP1_VERSION, num2);
        this.f16180b.put(OTGppKeys.IAB_GPP_USP1_NOTICE, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_USP1_OPT_OUT, num);
        this.f16180b.put(OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, num);
    }
}
