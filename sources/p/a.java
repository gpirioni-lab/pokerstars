package p;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.Html;
import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import e.x;
import h.d;
import i.e;
import java.util.regex.Pattern;
import n.k;
import org.json.JSONException;
import org.json.JSONObject;
import r.f;
import r.h;
import r.o;
import r.p;
import r.r;
import r.u;

public final class a {

    /* renamed from: h  reason: collision with root package name */
    public static a f13256h;

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f13257a;

    /* renamed from: b  reason: collision with root package name */
    public String f13258b = "";

    /* renamed from: c  reason: collision with root package name */
    public boolean f13259c;

    /* renamed from: d  reason: collision with root package name */
    public String f13260d = "";

    /* renamed from: e  reason: collision with root package name */
    public n.a f13261e;

    /* renamed from: f  reason: collision with root package name */
    public u f13262f;

    /* renamed from: g  reason: collision with root package name */
    public f f13263g = new f();

    public static void e(@NonNull f fVar, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        if (c.o(fVar.a())) {
            fVar.f14043g = str;
        }
        if (c.o(fVar.f14038b)) {
            fVar.f14038b = str2;
        }
        b a10 = b.a();
        if (c.o(fVar.c())) {
            fVar.f14039c = str3;
        }
        f(fVar, str3, a10);
        int i10 = 0;
        if (!x.v(fVar.f14044h, false) || c.o(fVar.a())) {
            i10 = 8;
        }
        fVar.b(i10);
        fVar.f14045i = a10.f13269e;
        fVar.f14046j = a10.f13270f;
    }

    public static void f(@NonNull f fVar, @NonNull String str, b bVar) {
        String str2 = "";
        if (bVar.f13283s) {
            fVar.f14040d = str;
            str2 = bVar.f13270f;
        } else {
            fVar.f14040d = str2;
        }
        fVar.f14047k = str2;
    }

    public static synchronized a h() {
        a aVar;
        synchronized (a.class) {
            if (f13256h == null) {
                f13256h = new a();
            }
            aVar = f13256h;
        }
        return aVar;
    }

    @NonNull
    public String a() {
        String str = this.f13262f.f14094a;
        return str != null ? str : "#FFFFFF";
    }

    public void b(@NonNull Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i10;
        int i11;
        String str6;
        h.f fVar;
        boolean z10;
        Context context2 = context;
        try {
            JSONObject jSONObject = this.f13257a;
            String str7 = "";
            if (jSONObject == null) {
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                Boolean bool = Boolean.FALSE;
                if (x.v(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    z10 = true;
                    fVar = new h.f(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", str7));
                } else {
                    z10 = false;
                    fVar = null;
                }
                SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                if (x.v(new d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new h.f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", str7));
                }
                SharedPreferences sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                if (x.v(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    String string = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", str7);
                    new h.c(sharedPreferences4, context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new e(context2).p(string), 0));
                }
                if (z10) {
                    sharedPreferences = fVar;
                }
                String string2 = sharedPreferences.getString("OTT_BANNER_DATA", (String) null);
                if (!c.o(string2)) {
                    jSONObject = new JSONObject(string2);
                } else {
                    jSONObject = null;
                }
            }
            this.f13257a = jSONObject;
            String optString = jSONObject.optString("BackgroundColor");
            this.f13258b = this.f13257a.optString("TextColor");
            String optString2 = this.f13257a.optString("BannerTitle");
            String optString3 = this.f13257a.optString("AlertNoticeText");
            String optString4 = this.f13257a.optString("AlertAllowCookiesText");
            String optString5 = this.f13257a.optString("BannerRejectAllButtonText");
            String optString6 = this.f13257a.optString("AlertMoreInfoText");
            String optString7 = this.f13257a.optString("ButtonColor");
            String optString8 = this.f13257a.optString("ButtonColor");
            String optString9 = this.f13257a.optString("BannerMPButtonColor");
            String optString10 = this.f13257a.optString("ButtonTextColor");
            String optString11 = this.f13257a.optString("BannerMPButtonTextColor");
            this.f13259c = this.f13257a.optBoolean("IsIabEnabled");
            String optString12 = this.f13257a.optString("BannerDPDTitle");
            String optString13 = this.f13257a.optString("BannerDPDDescription");
            if (optString13.isEmpty()) {
                str3 = optString;
                str4 = optString2;
                str5 = optString3;
                str2 = optString6;
                str = optString9;
            } else {
                str5 = optString3;
                str4 = optString2;
                str3 = optString;
                str2 = optString6;
                if (Pattern.compile(".*\\<[^>]+>.*", 32).matcher(optString13).matches()) {
                    str = optString9;
                    String replace = optString13.replace("\\/", "/");
                    if (replace.startsWith("[") || replace.endsWith("]")) {
                        replace = replace.replace("[", str7).replace("]", str7).replace("\"", str7).replace("\\", str7);
                    }
                    str6 = new SpannableStringBuilder(Html.fromHtml(replace, (Html.ImageGetter) null, new k.a())).toString();
                } else {
                    str = optString9;
                    str6 = optString13.replace("[", str7).replace("]", str7).replace("\"", str7).replace("\\", str7);
                }
                str7 = str6;
            }
            String optString14 = this.f13257a.optString("OptanonLogo");
            String optString15 = this.f13257a.optString("BannerAdditionalDescription");
            this.f13260d = this.f13257a.optString("BannerAdditionalDescPlacement");
            u j10 = new r(context2).j();
            this.f13262f = j10;
            if (j10 != null) {
                g(j10.f14101h);
                e(this.f13262f.f14102i, optString4, optString7, optString10);
                e(this.f13262f.f14103j, optString5, optString8, optString10);
                e(this.f13262f.f14104k, str2, str, optString11);
                b a10 = b.a();
                f fVar2 = a10.f13286v;
                String c10 = fVar2.c();
                f fVar3 = this.f13262f.f14104k;
                if (!c.o(c10)) {
                    fVar3.f14039c = c10;
                    if (a10.f13283s) {
                        fVar3.f14040d = c10;
                    }
                }
                String str8 = fVar2.f14038b;
                if (!c.o(str8)) {
                    fVar3.f14038b = str8;
                }
                c(this.f13257a);
                if (c.o(this.f13262f.f14094a)) {
                    this.f13262f.f14094a = str3;
                }
                d(this.f13262f.f14096c, str4);
                d(this.f13262f.f14098e, str5);
                r.c cVar = this.f13262f.f14097d;
                d(cVar, optString12);
                String str9 = cVar.f14003e;
                if (str9 == null || c.o(str9) || !this.f13259c) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
                cVar.f14004f = i10;
                r.c cVar2 = this.f13262f.f14099f;
                d(cVar2, str7);
                String str10 = cVar2.f14003e;
                if (str10 == null || c.o(str10) || !this.f13259c) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
                cVar2.f14004f = i11;
                d(this.f13262f.f14100g, optString15);
                p pVar = this.f13262f.f14107n;
                if (c.o(pVar.a())) {
                    pVar.f14070b = optString14;
                }
                o oVar = this.f13262f.f14105l;
                if (c.o(oVar.f14064a.f14003e)) {
                    oVar.f14064a.f14003e = this.f13257a.optString("BannerLinkText");
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error while parsing Banner data, error: " + e10.getMessage());
        }
    }

    public final void c(@NonNull JSONObject jSONObject) {
        String optString = jSONObject.optString("BannerIABPartnersLink");
        o oVar = this.f13262f.f14106m;
        r.c cVar = oVar.f14064a;
        f fVar = new f();
        if (c.o(cVar.f14003e)) {
            cVar.f14003e = optString;
        }
        fVar.f14043g = cVar.f14003e;
        int i10 = 0;
        if (!x.v(oVar.f14067d, false) || !this.f13259c) {
            i10 = 8;
        }
        oVar.f14066c = i10;
        fVar.f14048l = i10;
        b a10 = b.a();
        f fVar2 = a10.f13285u;
        String c10 = fVar2.c();
        if (c.o(c10)) {
            c10 = cVar.f14001c;
            if (c.o(c10)) {
                c10 = jSONObject.optString("BannerLinksTextColor");
            }
        }
        fVar.f14039c = c10;
        String str = fVar2.f14038b;
        f fVar3 = this.f13262f.f14104k;
        if (c.o(str)) {
            str = fVar3.f14038b;
        }
        if (!c.o(str)) {
            fVar.f14038b = str;
        }
        String str2 = fVar3.f14045i;
        if (str2 != null) {
            fVar.f14045i = str2;
        }
        String str3 = fVar3.f14046j;
        if (str3 != null) {
            fVar.f14046j = str3;
        }
        f(fVar, c10, a10);
        this.f13263g = fVar;
    }

    public final void d(@NonNull r.c cVar, @NonNull String str) {
        int i10;
        if (c.o(cVar.f14001c)) {
            cVar.f14001c = this.f13258b;
        }
        if (c.o(cVar.f14003e)) {
            cVar.f14003e = str;
        }
        if (c.o(cVar.f14003e)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        cVar.f14004f = i10;
    }

    public final void g(@NonNull h hVar) {
        n.a aVar;
        this.f13261e = new n.a();
        int i10 = 0;
        if (!x.v(hVar.f14053d, false)) {
            n.a aVar2 = this.f13261e;
            aVar2.f12422m = 8;
            aVar2.f12426q = 8;
            return;
        }
        if (!x.v(hVar.f14052c, false) || c.o(hVar.f14055f.a())) {
            f fVar = new f();
            fVar.f14045i = b.a().f13269e;
            fVar.f14046j = b.a().f13270f;
            aVar = this.f13261e;
            aVar.f12425p = fVar;
            aVar.f12422m = 0;
            i10 = 8;
        } else {
            this.f13261e.f14043g = hVar.f14055f.a();
            String str = hVar.f14050a;
            JSONObject jSONObject = this.f13257a;
            if (str == null || c.o(str)) {
                if (jSONObject != null) {
                    str = jSONObject.optString("BannerLinksTextColor");
                } else {
                    str = "#E8E8E8";
                }
            }
            if (!c.o(str)) {
                this.f13261e.f14039c = str;
            }
            f fVar2 = hVar.f14055f;
            fVar2.f14045i = b.a().f13269e;
            fVar2.f14046j = b.a().f13270f;
            fVar2.f14039c = str;
            aVar = this.f13261e;
            aVar.f12425p = fVar2;
            aVar.f12422m = 8;
        }
        aVar.f12426q = i10;
    }
}
