package p;

import androidx.annotation.NonNull;
import b.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class e {
    public static e E;
    public String A = "";
    public String B = "";
    public String C = OTVendorListMode.IAB;
    public String D;

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f13314a;

    /* renamed from: b  reason: collision with root package name */
    public JSONObject f13315b;

    /* renamed from: c  reason: collision with root package name */
    public String f13316c = "";

    /* renamed from: d  reason: collision with root package name */
    public String f13317d = "";

    /* renamed from: e  reason: collision with root package name */
    public String f13318e = "";

    /* renamed from: f  reason: collision with root package name */
    public String f13319f = "";

    /* renamed from: g  reason: collision with root package name */
    public String f13320g = "";

    /* renamed from: h  reason: collision with root package name */
    public String f13321h = "";

    /* renamed from: i  reason: collision with root package name */
    public String f13322i = "";

    /* renamed from: j  reason: collision with root package name */
    public String f13323j = "";

    /* renamed from: k  reason: collision with root package name */
    public String f13324k = "";

    /* renamed from: l  reason: collision with root package name */
    public String f13325l = "";

    /* renamed from: m  reason: collision with root package name */
    public String f13326m = "";

    /* renamed from: n  reason: collision with root package name */
    public String f13327n = "";

    /* renamed from: o  reason: collision with root package name */
    public String f13328o = "";

    /* renamed from: p  reason: collision with root package name */
    public String f13329p = "";

    /* renamed from: q  reason: collision with root package name */
    public String f13330q = "";

    /* renamed from: r  reason: collision with root package name */
    public String f13331r = "";

    /* renamed from: s  reason: collision with root package name */
    public String f13332s = "";

    /* renamed from: t  reason: collision with root package name */
    public String f13333t = "";

    /* renamed from: u  reason: collision with root package name */
    public String f13334u = "";

    /* renamed from: v  reason: collision with root package name */
    public String f13335v = "";

    /* renamed from: w  reason: collision with root package name */
    public String f13336w = "";

    /* renamed from: x  reason: collision with root package name */
    public String f13337x = "";

    /* renamed from: y  reason: collision with root package name */
    public String f13338y = "";

    /* renamed from: z  reason: collision with root package name */
    public String f13339z = "";

    @NonNull
    public static String a(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, boolean z10) {
        String str;
        String str2;
        String optString = jSONObject.optString("SDKLanguageCode");
        if (!jSONObject2.has("urls")) {
            return "";
        }
        try {
            JSONArray optJSONArray = jSONObject2.optJSONArray("urls");
            String str3 = null;
            if (optJSONArray != null) {
                int i10 = 0;
                while (true) {
                    if (i10 >= optJSONArray.length()) {
                        break;
                    }
                    JSONObject jSONObject3 = optJSONArray.getJSONObject(i10);
                    if (optString.equalsIgnoreCase(jSONObject3.optString("langId"))) {
                        if (z10) {
                            str2 = "legIntClaim";
                        } else {
                            str2 = "privacy";
                        }
                        str = jSONObject3.optString(str2);
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        str3 = str;
                        break;
                    }
                    i10++;
                }
            }
            if (str3 != null) {
                return str3;
            }
            return "";
        } catch (JSONException e10) {
            OTLogger.a(6, "IAB2V2Flow", "Error on getting iab2v2 vendor policy url, error = " + e10.getMessage());
            return "";
        }
    }

    public static synchronized e b() {
        e eVar;
        synchronized (e.class) {
            if (E == null) {
                E = new e();
            }
            eVar = E;
        }
        return eVar;
    }

    public void c(@NonNull JSONObject jSONObject, @NonNull String str) {
        String str2;
        String str3;
        this.f13315b = jSONObject;
        this.C = str;
        if (this.f13314a != null && jSONObject != null) {
            this.f13316c = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            this.f13321h = this.f13314a.optString("PCenterVendorListLifespan") + " : ";
            this.f13323j = this.f13314a.optString("PCenterVendorListDisclosure");
            this.f13324k = this.f13314a.optString("BConsentPurposesText");
            this.f13325l = this.f13314a.optString("BLegitimateInterestPurposesText");
            this.f13328o = this.f13314a.optString("BSpecialFeaturesText");
            this.f13327n = this.f13314a.optString("BSpecialPurposesText");
            this.f13326m = this.f13314a.optString("BFeaturesText");
            this.D = this.f13314a.optString("IabType");
            if (OTVendorListMode.IAB.equalsIgnoreCase(this.C)) {
                String str4 = this.D;
                JSONObject jSONObject2 = this.f13314a;
                JSONObject jSONObject3 = this.f13315b;
                if (c.s(str4)) {
                    str2 = a(jSONObject2, jSONObject3, false);
                } else {
                    str2 = jSONObject3.optString("policyUrl");
                }
            } else {
                str2 = this.f13315b.optString("policyUrl");
            }
            this.f13317d = str2;
            String str5 = this.D;
            JSONObject jSONObject4 = this.f13314a;
            JSONObject jSONObject5 = this.f13315b;
            if (c.s(str5)) {
                str3 = a(jSONObject4, jSONObject5, true);
            } else {
                str3 = "";
            }
            this.f13318e = str3;
            this.f13319f = this.f13314a.optString("PCenterViewPrivacyPolicyText");
            this.f13320g = this.f13314a.optString("PCIABVendorLegIntClaimText");
            this.f13322i = new k().d(this.f13315b.optLong("cookieMaxAgeSeconds"), this.f13314a);
            this.f13329p = this.f13314a.optString("PCenterVendorListNonCookieUsage");
            this.f13338y = this.f13314a.optString("PCVListDataDeclarationText");
            this.f13339z = this.f13314a.optString("PCVListDataRetentionText");
            this.A = this.f13314a.optString("PCVListStdRetentionText");
            this.B = this.f13314a.optString("PCenterVendorListLifespanDays");
            this.f13330q = this.f13315b.optString("deviceStorageDisclosureUrl");
            this.f13331r = this.f13314a.optString("PCenterVendorListStorageIdentifier") + " : ";
            this.f13332s = this.f13314a.optString("PCenterVendorListStorageType") + " : ";
            this.f13333t = this.f13314a.optString("PCenterVendorListLifespan") + " : ";
            this.f13334u = this.f13314a.optString("PCenterVendorListStorageDomain") + " : ";
            this.f13335v = this.f13314a.optString("PCenterVendorListStoragePurposes") + " : ";
            this.f13336w = this.f13314a.optString("PCVLSDomainsUsed");
            this.f13337x = this.f13314a.optString("PCVLSUse") + " : ";
        }
    }
}
