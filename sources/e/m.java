package e;

import android.content.Context;
import androidx.annotation.NonNull;
import b.a;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import h.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.r;

public class m {

    /* renamed from: a  reason: collision with root package name */
    public String f11018a;

    /* renamed from: b  reason: collision with root package name */
    public String f11019b;

    /* renamed from: c  reason: collision with root package name */
    public String f11020c;

    /* renamed from: d  reason: collision with root package name */
    public Context f11021d;

    public m(@NonNull Context context) {
        this.f11021d = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0037  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int a(@androidx.annotation.NonNull org.json.JSONObject r1, boolean r2, int r3, @androidx.annotation.NonNull h.e r4, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r5) {
        /*
            r0 = 1
            if (r2 == 0) goto L_0x003b
            boolean r2 = r4.e(r1)
            if (r2 == 0) goto L_0x000b
            r3 = 2
            goto L_0x003b
        L_0x000b:
            boolean r2 = b.a.d(r1)
            if (r2 != 0) goto L_0x002d
            java.lang.String r2 = "CookiesCategoryIds"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L_0x002d
            org.json.JSONArray r1 = r1.getJSONArray(r2)
            int r2 = r1.length()
            if (r2 <= 0) goto L_0x002d
            int r2 = r1.length()
            int r2 = r2 - r0
            java.lang.String r1 = r1.getString(r2)
            goto L_0x002f
        L_0x002d:
            java.lang.String r1 = ""
        L_0x002f:
            boolean r2 = b.c.o(r1)
            if (r2 == 0) goto L_0x0037
            r3 = 1
            goto L_0x003b
        L_0x0037:
            int r3 = r5.getConsentStatusForGroupId(r1)
        L_0x003b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: e.m.a(org.json.JSONObject, boolean, int, h.e, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK):int");
    }

    public static void c(boolean z10, boolean z11, @NonNull e eVar) {
        String str;
        StringBuilder sb2;
        boolean c10 = eVar.f11543b.c();
        boolean d10 = eVar.f11543b.d();
        if (c10 && d10) {
            JSONObject a10 = eVar.f11543b.a();
            new JSONObject();
            JSONArray names = a10.names();
            if (a.c(names)) {
                a10 = null;
            } else {
                for (int i10 = 0; i10 < names.length(); i10++) {
                    String string = names.getString(i10);
                    if (a10.has(string)) {
                        try {
                            JSONObject jSONObject = a10.getJSONObject(string);
                            int optInt = jSONObject.optInt(OTVendorUtils.CONSENT_TYPE, -1);
                            if (!(-1 == optInt || 2 == optInt)) {
                                jSONObject.put(OTVendorUtils.CONSENT_TYPE, String.valueOf(z10 ? 1 : 0));
                                OTLogger.a(4, "GeneralVendors", "Consent updated for Vendor: " + string + " as " + z10);
                            }
                        } catch (JSONException e10) {
                            sb2 = new StringBuilder();
                            sb2.append("error while updating Vendor status:");
                            sb2.append(e10);
                        }
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append("Given Vendor ID ");
                        sb2.append(string);
                        sb2.append(" does not match with any existing vendors. Please check and pass the correct Vendor ID");
                        OTLogger.a(6, "GeneralVendors", sb2.toString());
                    }
                }
            }
            if (z11) {
                OTLogger.a(4, "GeneralVendors", "General Vendors saved as :" + a10);
                return;
            } else if (a10 != null) {
                eVar.f11543b.f11535a.a().edit().putString("OT_GENERAL_VENDORS", a10.toString()).apply();
                str = "General Vendors saved as :" + a10;
            } else {
                return;
            }
        } else if (!d10) {
            str = "General Vendors consent not saved : Vendor Opt-out disabled from admin settings";
        } else {
            OTLogger.a(3, "GeneralVendors", "General Vendors consent not saved : No Vendors configured");
            return;
        }
        OTLogger.a(4, "GeneralVendors", str);
    }

    @NonNull
    public m b() {
        try {
            JSONObject a10 = new r(this.f11021d).a();
            if (a10.has("generalVendors")) {
                JSONObject jSONObject = a10.getJSONObject("generalVendors");
                if (jSONObject.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
                    this.f11018a = jSONObject2.optString("text");
                    this.f11020c = jSONObject2.optString("vendorListPrivacyPolicyText");
                    this.f11019b = jSONObject2.optString("vendorListLabelText");
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "GeneralVendors", "Error while parsing General Vendor labels:" + e10);
        }
        return this;
    }
}
