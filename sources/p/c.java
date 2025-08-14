package p;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.a;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import e.s;
import h.d;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.f;
import r.q;
import r.r;
import r.x;

public final class c {

    /* renamed from: s  reason: collision with root package name */
    public static c f13287s;

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f13288a;

    /* renamed from: b  reason: collision with root package name */
    public String f13289b;

    /* renamed from: c  reason: collision with root package name */
    public JSONObject f13290c;

    /* renamed from: d  reason: collision with root package name */
    public JSONObject f13291d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13292e;

    /* renamed from: f  reason: collision with root package name */
    public String f13293f;

    /* renamed from: g  reason: collision with root package name */
    public String f13294g;

    /* renamed from: h  reason: collision with root package name */
    public String f13295h;

    /* renamed from: i  reason: collision with root package name */
    public String f13296i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f13297j;

    /* renamed from: k  reason: collision with root package name */
    public x f13298k;

    /* renamed from: l  reason: collision with root package name */
    public String f13299l;

    /* renamed from: m  reason: collision with root package name */
    public String f13300m;

    /* renamed from: n  reason: collision with root package name */
    public String f13301n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f13302o;

    /* renamed from: p  reason: collision with root package name */
    public String f13303p = "";

    /* renamed from: q  reason: collision with root package name */
    public String f13304q = "";

    /* renamed from: r  reason: collision with root package name */
    public String f13305r = "";

    public static void g(@NonNull f fVar, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        if (b.c.o(fVar.a())) {
            fVar.f14043g = str;
        }
        if (b.c.o(fVar.f14038b)) {
            fVar.f14038b = str2;
        }
        b a10 = b.a();
        if (b.c.o(fVar.c())) {
            fVar.f14039c = str3;
        }
        String str4 = "";
        if (a10.f13284t) {
            fVar.f14040d = str3;
            str4 = a10.f13272h;
        } else {
            fVar.f14040d = str4;
        }
        fVar.f14047k = str4;
        int i10 = 0;
        if (!e.x.v(fVar.f14044h, false) || b.c.o(fVar.a())) {
            i10 = 8;
        }
        fVar.b(i10);
        fVar.f14045i = a10.f13271g;
        fVar.f14046j = a10.f13272h;
    }

    public static boolean j(@NonNull JSONObject jSONObject) {
        if (!a.c(jSONObject.optJSONArray("FirstPartyCookies"))) {
            return true;
        }
        if (!jSONObject.has("SubGroups")) {
            return false;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("SubGroups");
        if (!a.c(optJSONArray)) {
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                if (!a.c(optJSONArray.optJSONObject(i10).optJSONArray("FirstPartyCookies"))) {
                    return true;
                }
            }
        }
        return false;
    }

    @NonNull
    public static String l(@NonNull JSONObject jSONObject) {
        String optString = jSONObject.optString("GroupDescription");
        return (!jSONObject.has("GroupDescriptionOTT") || b.c.o(jSONObject.optString("GroupDescriptionOTT")) || jSONObject.isNull("GroupDescriptionOTT")) ? optString : jSONObject.optString("GroupDescriptionOTT");
    }

    @NonNull
    public static String n(@NonNull JSONObject jSONObject) {
        return new SpannableStringBuilder(Html.fromHtml(jSONObject.optString("DescriptionLegal"), (Html.ImageGetter) null, new k.a())).toString().replace("\n\n", "\n\n• ").concat(StyleConstants.SpecialSymbols.WILD_CARD).replace("\n\n• *", "");
    }

    public static synchronized c o() {
        c cVar;
        synchronized (c.class) {
            if (f13287s == null) {
                f13287s = new c();
            }
            cVar = f13287s;
        }
        return cVar;
    }

    @Nullable
    public static JSONArray v(JSONObject jSONObject) {
        if (jSONObject.optJSONArray("SubGroups") == null || jSONObject.optJSONArray("SubGroups").length() <= 0) {
            return null;
        }
        return jSONObject.optJSONArray("SubGroups");
    }

    public static boolean w(@NonNull JSONObject jSONObject) {
        return !jSONObject.has("SubGroups") || !jSONObject.optBoolean("ShowSubgroup");
    }

    public int a(int i10) {
        return (!this.f13297j || i10 <= -1) ? 8 : 0;
    }

    @NonNull
    public String b() {
        String str = this.f13298k.f14147u.f14003e;
        if (str != null) {
            return str;
        }
        return this.f13289b;
    }

    @NonNull
    public String c(boolean z10) {
        if (z10) {
            return b.a().f13280p;
        }
        return this.f13295h;
    }

    @NonNull
    public final JSONObject d(@Nullable JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (jSONArray.length() > 0) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                try {
                    if (jSONArray.getJSONObject(i10).has("SubGroups")) {
                        String optString = jSONArray.getJSONObject(i10).optString("CustomGroupId");
                        JSONArray jSONArray2 = new JSONArray();
                        JSONArray jSONArray3 = jSONArray.getJSONObject(i10).getJSONArray("SubGroups");
                        jSONObject2.put(optString, jSONArray.getJSONObject(i10).optBoolean("ShowSubgroupToggle"));
                        for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
                            jSONArray2.put(jSONArray3.getJSONObject(i11).optString("CustomGroupId"));
                            jSONObject.put(optString, jSONArray2);
                        }
                    }
                } catch (JSONException e10) {
                    OTLogger.a(6, "OneTrust", "Error in getting subgroups for a category on TV, err: " + e10.getMessage());
                }
            }
        }
        this.f13291d = jSONObject2;
        return jSONObject;
    }

    public final void e(@NonNull Context context) {
        int i10;
        int i11;
        long j10;
        x xVar = this.f13298k;
        r.c cVar = xVar.f14140n;
        r.c cVar2 = xVar.f14139m;
        r.c cVar3 = xVar.f14142p;
        r.c cVar4 = xVar.f14141o;
        r.c cVar5 = xVar.f14144r;
        boolean parseBoolean = Boolean.parseBoolean(xVar.I);
        boolean parseBoolean2 = Boolean.parseBoolean(this.f13298k.K);
        boolean parseBoolean3 = Boolean.parseBoolean(this.f13298k.J);
        int i12 = 0;
        if (parseBoolean) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        if (parseBoolean2) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        if (!parseBoolean3 || b.c.o(this.f13298k.f14144r.f14003e)) {
            i12 = 8;
        }
        cVar.f14004f = i10;
        cVar2.f14004f = i10;
        cVar3.f14004f = i11;
        cVar4.f14004f = i11;
        cVar5.f14004f = i12;
        String string = new d(context, "OTT_DEFAULT_USER").a().getString("OTT_LAST_GIVEN_CONSENT", SessionDescription.SUPPORTED_SDP_VERSION);
        if (b.c.o(string)) {
            j10 = 0;
        } else {
            j10 = Long.parseLong(string);
        }
        if (0 == j10) {
            cVar3.f14003e = this.f13298k.f14143q.f14003e;
        }
    }

    public final void f(b bVar) {
        q qVar = this.f13298k.B;
        String str = bVar.f13273i;
        qVar.f14072a = str;
        if (b.c.o(str)) {
            qVar.f14072a = this.f13298k.f14127a;
        }
        String str2 = bVar.f13274j;
        qVar.f14073b = str2;
        if (b.c.o(str2)) {
            qVar.f14072a = this.f13298k.f14146t.f14001c;
        }
        qVar.f14074c = bVar.f13275k;
        qVar.f14075d = bVar.f13276l;
        qVar.f14076e = bVar.f13277m;
        qVar.f14077f = bVar.f13278n;
    }

    public boolean h(@NonNull String str) {
        JSONObject jSONObject = this.f13291d;
        if (jSONObject == null || b.c.o(str)) {
            return true;
        }
        return jSONObject.optBoolean(str);
    }

    public boolean i(@NonNull String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        JSONObject jSONObject = this.f13290c;
        if (!jSONObject.names().toString().contains(str)) {
            return false;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
            if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(optJSONArray.getString(i10)) == 0) {
                return false;
            }
        }
        return true;
    }

    @NonNull
    public String k() {
        String str = this.f13298k.f14127a;
        return str != null ? str : "#FFFFFF";
    }

    @Nullable
    public JSONObject m(@NonNull Context context) {
        JSONObject jSONObject = this.f13288a;
        if (jSONObject != null) {
            return jSONObject;
        }
        String string = new d(context, "OTT_DEFAULT_USER").a().getString("OTT_PC_DATA", (String) null);
        if (!b.c.o(string)) {
            return new JSONObject(string);
        }
        return null;
    }

    public void p(@NonNull Context context) {
        String str;
        try {
            JSONObject m10 = m(context);
            this.f13288a = m10;
            if (m10 != null) {
                String optString = m10.optString("PcBackgroundColor");
                String optString2 = this.f13288a.optString("PcTextColor");
                String optString3 = this.f13288a.optString("PcButtonColor");
                String optString4 = this.f13288a.optString("MainText");
                String optString5 = this.f13288a.optString("MainInfoText");
                String optString6 = this.f13288a.optString("ConfirmText");
                String optString7 = this.f13288a.optString("PCenterRejectAllButtonText");
                String optString8 = this.f13288a.optString("PreferenceCenterConfirmText");
                String optString9 = this.f13288a.optString("PcButtonTextColor");
                if (this.f13288a.optString("AlwaysActiveText").isEmpty()) {
                    str = "Always On";
                } else {
                    str = this.f13288a.optString("AlwaysActiveText");
                }
                this.f13289b = str;
                String optString10 = this.f13288a.optString("OptanonLogo");
                this.f13290c = d(e.x.j(this.f13288a));
                this.f13292e = this.f13288a.optBoolean("IsIabEnabled");
                this.f13293f = this.f13288a.optString("IabType");
                this.f13294g = this.f13288a.optString("PCVendorsCountText");
                this.f13295h = this.f13288a.optString("BConsentText");
                this.f13296i = this.f13288a.optString("BLegitInterestText");
                if (this.f13288a.has("LegIntSettings") && !b.c.o("LegIntSettings")) {
                    this.f13297j = this.f13288a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
                }
                String optString11 = this.f13288a.optString("VendorListText");
                b a10 = b.a();
                x h10 = new r(context).h(22);
                this.f13298k = h10;
                if (h10 != null) {
                    if (b.c.o(h10.f14137k.f14003e)) {
                        this.f13298k.f14137k.f14003e = optString4;
                    }
                    if (b.c.o(this.f13298k.f14138l.f14003e)) {
                        this.f13298k.f14138l.f14003e = optString5;
                    }
                    g(this.f13298k.f14149w, optString6, optString3, optString9);
                    g(this.f13298k.f14150x, optString7, optString3, optString9);
                    g(this.f13298k.f14151y, optString8, optString3, optString9);
                    this.f13298k.f14151y.b(0);
                    if (b.c.o(this.f13298k.A.a())) {
                        this.f13298k.A.f14070b = optString10;
                    }
                    if (b.c.o(this.f13298k.f14127a)) {
                        this.f13298k.f14127a = optString;
                    }
                    f(a10);
                    r.c cVar = this.f13298k.f14138l;
                    if (b.c.o(cVar.f14001c)) {
                        cVar.f14001c = optString2;
                    }
                    if (b.c.o(this.f13298k.E.f14064a.f14003e)) {
                        this.f13298k.E.f14064a.f14003e = optString11;
                    }
                    this.f13298k.F.f14064a.f14003e = this.f13288a.optString("ThirdPartyCookieListText");
                    e(context);
                }
                s sVar = new s(context);
                this.f13300m = sVar.a(context);
                this.f13299l = sVar.b(this.f13288a);
                this.f13301n = this.f13288a.optString("PCenterVendorListDescText", "");
                this.f13302o = this.f13288a.optBoolean("ShowCookieList");
                this.f13303p = this.f13288a.optString("IabLegalTextUrl");
                this.f13304q = this.f13288a.optString("PCVendorFullLegalText");
                this.f13305r = this.f13288a.optString("PCIllusText");
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error while parsing preference center data, error: " + e10.getMessage());
        }
    }

    public int q(@NonNull JSONObject jSONObject) {
        String n10 = n(jSONObject);
        if (b.c.o(n10) || !this.f13292e || StyleConstants.SpecialSymbols.WILD_CARD.equals(n10)) {
            return 8;
        }
        return 0;
    }

    @NonNull
    public String r() {
        String str = this.f13298k.f14138l.f14001c;
        if (str != null) {
            return str;
        }
        return "#696969";
    }

    public int s(@NonNull JSONObject jSONObject) {
        return (!jSONObject.optBoolean("ShowSDKListLink") || !this.f13302o || !j(jSONObject)) ? 8 : 0;
    }

    public boolean t() {
        return this.f13292e || b.a().f13279o;
    }

    public int u(@NonNull JSONObject jSONObject) {
        return (jSONObject.optString("Status").contains("always") || !h(jSONObject.optString("Parent"))) ? 8 : 0;
    }
}
