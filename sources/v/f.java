package v;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;
import org.json.JSONObject;
import r.a;
import r.c;
import r.d0;
import r.l;
import r.m;
import r.y;

public class f {

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f15670a;

    /* renamed from: b  reason: collision with root package name */
    public d0 f15671b;

    /* renamed from: c  reason: collision with root package name */
    public y f15672c;

    /* renamed from: d  reason: collision with root package name */
    public c f15673d;

    /* renamed from: e  reason: collision with root package name */
    public c f15674e;

    /* renamed from: f  reason: collision with root package name */
    public a f15675f;

    /* renamed from: g  reason: collision with root package name */
    public r.f f15676g;

    /* renamed from: h  reason: collision with root package name */
    public String f15677h;

    /* renamed from: i  reason: collision with root package name */
    public String f15678i;

    /* renamed from: j  reason: collision with root package name */
    public String f15679j;

    /* renamed from: k  reason: collision with root package name */
    public String f15680k;

    /* renamed from: l  reason: collision with root package name */
    public String f15681l;

    /* renamed from: m  reason: collision with root package name */
    public String f15682m;

    /* renamed from: n  reason: collision with root package name */
    public String f15683n;

    /* renamed from: o  reason: collision with root package name */
    public String f15684o;

    /* renamed from: p  reason: collision with root package name */
    public String f15685p;

    /* renamed from: q  reason: collision with root package name */
    public Context f15686q;

    /* renamed from: r  reason: collision with root package name */
    public String f15687r = "";

    @NonNull
    public static String a(@NonNull String str, @Nullable String str2, JSONObject jSONObject) {
        return (b.c.o(str2) || str2 == null) ? !b.c.o(str) ? jSONObject.optString(str) : "" : str2;
    }

    @NonNull
    public static String b(@NonNull JSONObject jSONObject, @Nullable String str, @NonNull String str2) {
        if (!b.c.o(str) && str != null) {
            return str;
        }
        try {
            return jSONObject.getString(str2);
        } catch (JSONException e10) {
            OTLogger.a(6, "VLDataConfig", "error while applying header text color" + e10.getMessage());
            return "";
        }
    }

    @NonNull
    public a c(@NonNull a aVar, String str) {
        String str2;
        String str3;
        String str4;
        a aVar2 = new a();
        if (!b.c.o(aVar.f13976b)) {
            aVar2.f13976b = aVar.f13976b;
        }
        if (!b.c.o(aVar.f13983i)) {
            aVar2.f13983i = aVar.f13983i;
        }
        if (!b.c.o(aVar.f13977c)) {
            aVar2.f13977c = aVar.f13977c;
        }
        if (!b.c.o(aVar.f13978d)) {
            aVar2.f13978d = aVar.f13978d;
        }
        if (!b.c.o(aVar.f13980f)) {
            aVar2.f13980f = aVar.f13980f;
        }
        if (b.c.o(aVar.f13981g)) {
            str2 = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            str2 = aVar.f13981g;
        }
        aVar2.f13981g = str2;
        if (!b.c.o(aVar.f13979e)) {
            str = aVar.f13979e;
        }
        if (!b.c.o(str)) {
            aVar2.f13979e = str;
        }
        if (b.c.o(aVar.f13975a)) {
            str3 = "#2D6B6767";
        } else {
            str3 = aVar.f13975a;
        }
        aVar2.f13975a = str3;
        if (b.c.o(aVar.f13982h)) {
            str4 = "20";
        } else {
            str4 = aVar.f13982h;
        }
        aVar2.f13982h = str4;
        return aVar2;
    }

    @NonNull
    public c d(@NonNull JSONObject jSONObject, @NonNull c cVar, @NonNull String str, boolean z10) {
        c cVar2 = new c();
        m mVar = cVar.f13999a;
        cVar2.f13999a = mVar;
        cVar2.f14001c = b(jSONObject, cVar.f14001c, "PcTextColor");
        if (!b.c.o(mVar.f14060b)) {
            cVar2.f13999a.f14060b = mVar.f14060b;
        }
        if (!b.c.o(cVar.f14000b)) {
            cVar2.f14000b = cVar.f14000b;
        }
        if (!z10) {
            cVar2.f14003e = a(str, cVar.f14003e, jSONObject);
        }
        return cVar2;
    }

    @NonNull
    public r.f e(@NonNull r.f fVar, @NonNull String str) {
        r.f fVar2 = new r.f();
        m mVar = fVar.f14037a;
        fVar2.f14037a = mVar;
        fVar2.f14043g = a(str, fVar.a(), this.f15670a);
        if (!b.c.o(mVar.f14060b)) {
            fVar2.f14037a.f14060b = mVar.f14060b;
        }
        fVar2.f14039c = b(this.f15670a, fVar.c(), "PcButtonTextColor");
        fVar2.f14038b = b(this.f15670a, fVar.f14038b, "PcButtonColor");
        if (!b.c.o(fVar.f14040d)) {
            fVar2.f14040d = fVar.f14040d;
        }
        if (!b.c.o(fVar.f14042f)) {
            fVar2.f14042f = fVar.f14042f;
        }
        if (!b.c.o(fVar.f14041e)) {
            fVar2.f14041e = fVar.f14041e;
        }
        return fVar2;
    }

    public final void f() {
        l lVar = this.f15671b.f14036t;
        if (this.f15670a.has("PCenterVendorListFilterAria")) {
            lVar.f14056a = this.f15670a.optString("PCenterVendorListFilterAria");
        }
        if (this.f15670a.has("PCVendorListFilterUnselectedAriaLabel")) {
            lVar.f14058c = this.f15670a.optString("PCVendorListFilterUnselectedAriaLabel");
        }
        if (this.f15670a.has("PCVendorListFilterSelectedAriaLabel")) {
            lVar.f14057b = this.f15670a.optString("PCVendorListFilterSelectedAriaLabel");
        }
        if (this.f15670a.has("PCenterVendorListSearch")) {
            this.f15671b.f14030n.f13983i = this.f15670a.optString("PCenterVendorListSearch");
        }
    }
}
