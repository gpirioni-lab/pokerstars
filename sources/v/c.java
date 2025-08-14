package v;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.pokerstars.mpsrv.mpsrvConstants;
import h.d;
import n.a;
import org.json.JSONArray;
import org.json.JSONObject;
import r.f;
import r.h;
import r.m;
import r.o;
import r.p;
import r.v;
import r.x;

public class c {
    public String A;
    public r.c B;
    public r.c C;
    public r.c D;
    public r.c E;
    public r.c F;
    public String G;
    public String H;
    public String I = "";
    public boolean J;
    public boolean K = true;
    public boolean L = false;
    public String M;
    public String N;
    public String O;

    /* renamed from: a  reason: collision with root package name */
    public a f15626a;

    /* renamed from: b  reason: collision with root package name */
    public a f15627b;

    /* renamed from: c  reason: collision with root package name */
    public a f15628c;

    /* renamed from: d  reason: collision with root package name */
    public JSONObject f15629d;

    /* renamed from: e  reason: collision with root package name */
    public a f15630e;

    /* renamed from: f  reason: collision with root package name */
    public a f15631f;

    /* renamed from: g  reason: collision with root package name */
    public a f15632g;

    /* renamed from: h  reason: collision with root package name */
    public a f15633h;

    /* renamed from: i  reason: collision with root package name */
    public a f15634i;

    /* renamed from: j  reason: collision with root package name */
    public a f15635j;

    /* renamed from: k  reason: collision with root package name */
    public a f15636k;

    /* renamed from: l  reason: collision with root package name */
    public a f15637l;

    /* renamed from: m  reason: collision with root package name */
    public a f15638m;

    /* renamed from: n  reason: collision with root package name */
    public a f15639n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f15640o;

    /* renamed from: p  reason: collision with root package name */
    public JSONArray f15641p = new JSONArray();

    /* renamed from: q  reason: collision with root package name */
    public String f15642q;

    /* renamed from: r  reason: collision with root package name */
    public String f15643r;

    /* renamed from: s  reason: collision with root package name */
    public String f15644s;

    /* renamed from: t  reason: collision with root package name */
    public String f15645t;

    /* renamed from: u  reason: collision with root package name */
    public x f15646u;

    /* renamed from: v  reason: collision with root package name */
    public v f15647v;

    /* renamed from: w  reason: collision with root package name */
    public a f15648w;

    /* renamed from: x  reason: collision with root package name */
    public a f15649x;

    /* renamed from: y  reason: collision with root package name */
    public a f15650y;

    /* renamed from: z  reason: collision with root package name */
    public String f15651z;

    public static x b(@NonNull JSONObject jSONObject, @NonNull x xVar) {
        String str;
        String str2;
        r.c cVar = xVar.f14137k;
        if (b.c.o(cVar.f14003e) && !b.c.o(jSONObject.optString("MainText"))) {
            cVar.f14003e = jSONObject.optString("MainText");
            cVar.f14002d = String.valueOf(true);
            xVar.f14137k = cVar;
        }
        r.c cVar2 = xVar.f14138l;
        if (b.c.o(cVar2.f14003e) && !b.c.o(jSONObject.optString("MainInfoText"))) {
            cVar2.f14003e = jSONObject.optString("MainInfoText");
            cVar2.f14002d = String.valueOf(true);
            xVar.f14138l = cVar2;
        }
        p pVar = xVar.A;
        if (b.c.o(pVar.a()) && !b.c.o(jSONObject.optString("OptanonLogo"))) {
            pVar.f14070b = jSONObject.optString("OptanonLogo");
            xVar.A = pVar;
        }
        o oVar = xVar.D;
        if (!b.c.o(jSONObject.optString("AboutText")) && b.c.o(oVar.f14064a.f14003e)) {
            oVar.f14064a.f14003e = jSONObject.optString("AboutText");
            oVar.f14064a.f14002d = String.valueOf(true);
            if (b.c.o(oVar.f14065b)) {
                oVar.f14065b = jSONObject.optString("AboutLink");
            }
            xVar.D = oVar;
        }
        xVar.f14148v.f14002d = String.valueOf(true);
        o oVar2 = xVar.E;
        if (!b.c.o(jSONObject.optString("PCenterVendorsListText")) && b.c.o(oVar2.f14064a.f14003e)) {
            oVar2.f14064a.f14003e = jSONObject.optString("PCenterVendorsListText");
            oVar2.f14064a.f14002d = String.valueOf(true);
            xVar.E = oVar2;
        }
        r.c cVar3 = xVar.f14145s;
        if (b.c.o(cVar3.f14003e) && !b.c.o(jSONObject.optString("PreferenceCenterManagePreferencesText"))) {
            cVar3.f14003e = jSONObject.optString("PreferenceCenterManagePreferencesText");
        }
        cVar3.f14002d = String.valueOf(true);
        xVar.f14145s = cVar3;
        f fVar = xVar.f14149w;
        if (b.c.o(fVar.a())) {
            fVar.f14043g = jSONObject.optString("ConfirmText", "");
            if (b.c.o(jSONObject.optString("ConfirmText", ""))) {
                str2 = String.valueOf(false);
            } else {
                str2 = String.valueOf(true);
            }
            fVar.f14044h = str2;
            xVar.f14149w = fVar;
        }
        f fVar2 = xVar.f14150x;
        if (b.c.o(fVar2.a())) {
            fVar2.f14043g = jSONObject.optString("PCenterRejectAllButtonText", "");
            if (!jSONObject.optBoolean("PCenterShowRejectAllButton") || b.c.o(jSONObject.optString("PCenterRejectAllButtonText", ""))) {
                str = String.valueOf(false);
            } else {
                str = String.valueOf(true);
            }
            fVar2.f14044h = str;
            xVar.f14150x = fVar2;
        }
        f fVar3 = xVar.f14151y;
        if (b.c.o(fVar3.a())) {
            fVar3.f14043g = jSONObject.optString("PreferenceCenterConfirmText", "");
        }
        fVar3.f14044h = String.valueOf(true);
        xVar.f14151y = fVar3;
        return xVar;
    }

    public x a() {
        return this.f15646u;
    }

    public final void c(@NonNull Context context) {
        long j10;
        r.c cVar;
        if (!b.c.o(this.f15646u.I) && mpsrvConstants.PYRC2LTrue.equals(this.f15646u.I)) {
            x xVar = this.f15646u;
            this.f15651z = xVar.I;
            if (!b.c.o(xVar.J) && mpsrvConstants.PYRC2LTrue.equals(this.f15646u.J)) {
                x xVar2 = this.f15646u;
                this.A = xVar2.J;
                JSONObject jSONObject = this.f15629d;
                r.c cVar2 = xVar2.f14144r;
                r.c cVar3 = new r.c();
                m mVar = cVar2.f13999a;
                cVar3.f13999a = mVar;
                cVar3.f14001c = f.b(jSONObject, cVar2.f14001c, "PcTextColor");
                if (!b.c.o(mVar.f14060b)) {
                    cVar3.f13999a.f14060b = mVar.f14060b;
                }
                if (!b.c.o(cVar2.f14000b)) {
                    cVar3.f14000b = cVar2.f14000b;
                }
                cVar3.f14003e = f.a("", cVar2.f14003e, jSONObject);
                this.C = cVar3;
            }
            JSONObject jSONObject2 = this.f15629d;
            r.c cVar4 = this.f15646u.f14140n;
            r.c cVar5 = new r.c();
            m mVar2 = cVar4.f13999a;
            cVar5.f13999a = mVar2;
            cVar5.f14001c = f.b(jSONObject2, cVar4.f14001c, "PcTextColor");
            if (!b.c.o(mVar2.f14060b)) {
                cVar5.f13999a.f14060b = mVar2.f14060b;
            }
            if (!b.c.o(cVar4.f14000b)) {
                cVar5.f14000b = cVar4.f14000b;
            }
            cVar5.f14003e = f.a("", cVar4.f14003e, jSONObject2);
            this.D = cVar5;
            JSONObject jSONObject3 = this.f15629d;
            r.c cVar6 = this.f15646u.f14139m;
            r.c cVar7 = new r.c();
            m mVar3 = cVar6.f13999a;
            cVar7.f13999a = mVar3;
            cVar7.f14001c = f.b(jSONObject3, cVar6.f14001c, "PcTextColor");
            if (!b.c.o(mVar3.f14060b)) {
                cVar7.f13999a.f14060b = mVar3.f14060b;
            }
            if (!b.c.o(cVar6.f14000b)) {
                cVar7.f14000b = cVar6.f14000b;
            }
            cVar7.f14003e = f.a("", cVar6.f14003e, jSONObject3);
            this.B = cVar7;
            this.J = this.f15646u.L;
        }
        if (!b.c.o(this.f15646u.K) && mpsrvConstants.PYRC2LTrue.equals(this.f15646u.K)) {
            this.G = this.f15646u.K;
            String string = new d(context, "OTT_DEFAULT_USER").a().getString("OTT_LAST_GIVEN_CONSENT", SessionDescription.SUPPORTED_SDP_VERSION);
            if (b.c.o(string)) {
                j10 = 0;
            } else {
                j10 = Long.parseLong(string);
            }
            if (j10 != 0) {
                cVar = this.f15646u.f14142p;
            } else {
                cVar = this.f15646u.f14143q;
            }
            h(cVar);
        }
    }

    public void d(@NonNull TextView textView, @Nullable OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        x xVar = this.f15646u;
        if (xVar == null || !xVar.f14135i) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        r.c cVar = this.f15646u.f14138l;
        textView.setTextColor(Color.parseColor(cVar.f14001c));
        String str = cVar.f13999a.f14060b;
        if (str != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
        m mVar = cVar.f13999a;
        String str2 = mVar.f14062d;
        if (b.c.o(str2) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
            int i10 = mVar.f14061c;
            if (i10 == -1 && (typeface2 = textView.getTypeface()) != null) {
                i10 = typeface2.getStyle();
            }
            if (!b.c.o(mVar.f14059a)) {
                typeface = Typeface.create(mVar.f14059a, i10);
            } else {
                typeface = Typeface.create(textView.getTypeface(), i10);
            }
            textView.setTypeface(typeface);
            return;
        }
        textView.setTypeface(otTypeFaceMap);
    }

    public void e(@NonNull TextView textView, @NonNull String str, String str2) {
        textView.setVisibility((mpsrvConstants.PYRC2LTrue.equals(str) || !b.c.o(str2)) ? 0 : 8);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0080  */
    @androidx.annotation.RequiresApi
    @android.annotation.SuppressLint({"WrongConstant"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(@androidx.annotation.NonNull android.widget.TextView r2, @androidx.annotation.NonNull r.c r3, @androidx.annotation.NonNull n.a r4, @androidx.annotation.Nullable com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r5) {
        /*
            r1 = this;
            java.lang.String r0 = r4.c()
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x0016
            java.lang.String r0 = r4.c()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTextColor(r0)
            goto L_0x0027
        L_0x0016:
            java.lang.String r0 = r3.f14001c
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x0027
            java.lang.String r0 = r3.f14001c
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTextColor(r0)
        L_0x0027:
            int r0 = r4.f12423n
            r2.setTextAlignment(r0)
            java.lang.String r0 = r4.f12424o
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x0037
            java.lang.String r3 = r4.f12424o
            goto L_0x0045
        L_0x0037:
            r.m r0 = r3.f13999a
            java.lang.String r0 = r0.f14060b
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x004c
            r.m r3 = r3.f13999a
            java.lang.String r3 = r3.f14060b
        L_0x0045:
            float r3 = java.lang.Float.parseFloat(r3)
            r2.setTextSize(r3)
        L_0x004c:
            r.m r3 = r4.f14037a
            java.lang.String r4 = r3.f14062d
            boolean r0 = b.c.o(r4)
            if (r0 != 0) goto L_0x0062
            if (r5 == 0) goto L_0x0062
            android.graphics.Typeface r4 = r5.getOtTypeFaceMap(r4)
            if (r4 == 0) goto L_0x0062
            r2.setTypeface(r4)
            goto L_0x008b
        L_0x0062:
            int r4 = r3.f14061c
            r5 = -1
            if (r4 != r5) goto L_0x0071
            android.graphics.Typeface r5 = r2.getTypeface()
            if (r5 == 0) goto L_0x0071
            int r4 = r5.getStyle()
        L_0x0071:
            java.lang.String r5 = r3.f14059a
            boolean r5 = b.c.o(r5)
            if (r5 != 0) goto L_0x0080
            java.lang.String r3 = r3.f14059a
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r4)
            goto L_0x0088
        L_0x0080:
            android.graphics.Typeface r3 = r2.getTypeface()
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r4)
        L_0x0088:
            r2.setTypeface(r3)
        L_0x008b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.c.f(android.widget.TextView, r.c, n.a, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    public final void g(@NonNull JSONObject jSONObject) {
        this.f15646u.f14152z.f14051b = jSONObject.optString("CloseText");
        this.f15646u.A.f14071c = jSONObject.optString("PCLogoScreenReader");
        this.f15646u.G.f14063a = jSONObject.optString("PCDSIDCopyAriaLabel");
        this.f15646u.D.f14068e = jSONObject.optString("PCPrivacyLinkActionAriaLabel");
    }

    public final void h(@NonNull r.c cVar) {
        JSONObject jSONObject = this.f15629d;
        r.c cVar2 = new r.c();
        m mVar = cVar.f13999a;
        cVar2.f13999a = mVar;
        cVar2.f14001c = f.b(jSONObject, cVar.f14001c, "PcTextColor");
        if (!b.c.o(mVar.f14060b)) {
            cVar2.f13999a.f14060b = mVar.f14060b;
        }
        if (!b.c.o(cVar.f14000b)) {
            cVar2.f14000b = cVar.f14000b;
        }
        cVar2.f14003e = f.a("", cVar.f14003e, jSONObject);
        this.E = cVar2;
        JSONObject jSONObject2 = this.f15629d;
        r.c cVar3 = this.f15646u.f14141o;
        r.c cVar4 = new r.c();
        m mVar2 = cVar3.f13999a;
        cVar4.f13999a = mVar2;
        cVar4.f14001c = f.b(jSONObject2, cVar3.f14001c, "PcTextColor");
        if (!b.c.o(mVar2.f14060b)) {
            cVar4.f13999a.f14060b = mVar2.f14060b;
        }
        if (!b.c.o(cVar3.f14000b)) {
            cVar4.f14000b = cVar3.f14000b;
        }
        cVar4.f14003e = f.a("", cVar3.f14003e, jSONObject2);
        this.F = cVar4;
    }

    @RequiresApi
    public final void i(@NonNull r.c cVar, @NonNull a aVar, @NonNull String str) {
        String str2;
        if (aVar == this.f15648w) {
            if (b.c.o(cVar.f14003e)) {
                str2 = this.f15629d.optString("AlwaysActiveText", "");
            } else {
                str2 = cVar.f14003e;
            }
            aVar.f14039c = this.f15628c.b(cVar.f14001c, this.f15629d.optString(str), "#3860BE", "#3860BE");
            aVar.f14043g = str2;
        } else {
            aVar.f14039c = this.f15628c.b(cVar.f14001c, this.f15629d.optString(str), "#696969", "#FFFFFF");
            aVar.f12422m = 0;
        }
        int i10 = 6;
        if (aVar != this.f15648w || !b.c.o(cVar.f14000b)) {
            i10 = this.f15628c.a(cVar.f14000b);
        }
        aVar.f12423n = i10;
        m mVar = cVar.f13999a;
        if (!b.c.o(mVar.f14060b)) {
            aVar.f12424o = mVar.f14060b;
        }
        aVar.f14037a = mVar;
    }

    @RequiresApi
    public final void j(@NonNull r.c cVar, @NonNull r.c cVar2, @NonNull a aVar, @NonNull String str) {
        if (aVar == this.f15632g && !this.f15629d.optBoolean("IsIabEnabled") && "".equals(this.f15629d.optString("IabType"))) {
            aVar.f12422m = 8;
        }
        if (aVar == this.f15633h) {
            aVar.f12422m = cVar.f14004f;
        }
        aVar.f14043g = cVar.f14003e;
        aVar.f14039c = this.f15628c.b(cVar2.f14001c, this.f15629d.optString(str), "#696969", "#FFFFFF");
        aVar.f12423n = this.f15628c.a(cVar2.f14000b);
        m mVar = cVar2.f13999a;
        if (!b.c.o(mVar.f14060b)) {
            aVar.f12424o = mVar.f14060b;
        }
        aVar.f14037a = mVar;
    }

    public final void k(@NonNull f fVar, @NonNull a aVar) {
        m mVar = fVar.f14037a;
        if (!b.c.o(mVar.f14060b)) {
            aVar.f12424o = mVar.f14060b;
        }
        aVar.f14037a = mVar;
        String b10 = this.f15628c.b(fVar.c(), this.f15629d.optString("PcButtonTextColor"), "#FFFFFF", "#FFFFFF");
        String b11 = this.f15628c.b(fVar.f14038b, this.f15629d.optString("PcButtonColor"), "#6CC04A", "#80BE5A");
        if (aVar == this.f15638m) {
            b10 = this.f15628c.b(fVar.c(), this.f15629d.optString("PcButtonTextColor"), "#FFFFFF", "#80BE5A");
            b11 = this.f15628c.b(fVar.f14038b, this.f15629d.optString("PcButtonColor"), "#6CC04A", "#FFFFFF");
        }
        aVar.f14039c = b10;
        aVar.f14038b = b11;
        aVar.f12425p = fVar;
        if (!b.c.o(fVar.f14040d)) {
            aVar.f14040d = fVar.f14040d;
        }
        aVar.f14043g = fVar.a();
        int i10 = 0;
        if (aVar == this.f15638m) {
            aVar.f12422m = 0;
            return;
        }
        if (!fVar.f14044h.equals(String.valueOf(true))) {
            i10 = 8;
        }
        aVar.f12422m = i10;
    }

    public final void l(@NonNull h hVar, @NonNull a aVar, @Nullable v vVar) {
        String str;
        if (!e.x.v(hVar.f14053d, false)) {
            aVar.f12422m = 8;
            aVar.f12426q = 8;
            aVar.f12427r = 8;
            return;
        }
        if (!e.x.v(hVar.f14052c, false) || b.c.o(hVar.f14055f.a())) {
            String b10 = this.f15628c.b(hVar.f14054e, this.f15629d.optString("PcTextColor"), "#FFFFFF", "#696969");
            aVar.f12422m = 0;
            aVar.f12426q = 8;
            aVar.f12427r = 8;
            aVar.f14039c = b10;
            str = this.f15629d.optString("CloseText");
        } else {
            if (e.x.v(hVar.f14055f.f14044h, false)) {
                aVar.f12427r = 0;
                aVar.f12426q = 8;
                aVar.f12422m = 8;
                String str2 = hVar.f14050a;
                f fVar = hVar.f14055f;
                m mVar = fVar.f14037a;
                if (!b.c.o(mVar.f14060b)) {
                    aVar.f12424o = mVar.f14060b;
                }
                aVar.f14037a = mVar;
                String c10 = fVar.c();
                if (!b.c.o(c10)) {
                    str2 = c10;
                }
                aVar.f14039c = this.f15628c.b(str2, this.f15629d.optString("PcTextColor"), "#696969", "#FFFFFF");
                aVar.f14038b = fVar.f14038b;
                aVar.f12425p = fVar;
                if (!b.c.o(fVar.f14040d)) {
                    aVar.f14040d = fVar.f14040d;
                }
            } else {
                String c11 = this.f15628c.c(hVar.f14050a, "PcTextColor", this.f15629d);
                if (vVar != null && !b.c.o(vVar.f14110b)) {
                    c11 = vVar.f14110b;
                }
                if (!b.c.o(c11)) {
                    aVar.f14039c = c11;
                }
                aVar.f12426q = 0;
                aVar.f12427r = 8;
                aVar.f12422m = 8;
            }
            str = hVar.f14055f.a();
        }
        aVar.f14043g = str;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0131 A[Catch:{ JSONException -> 0x0224 }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0132 A[Catch:{ JSONException -> 0x0224 }] */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean m(@androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r8, @androidx.annotation.NonNull android.content.Context r9, int r10) {
        /*
            r7 = this;
            java.lang.String r0 = "LegIntSettings"
            java.lang.String r1 = "PcLinksTextColor"
            java.lang.String r2 = "PcTextColor"
            org.json.JSONObject r8 = r8.getPreferenceCenterData()     // Catch:{ JSONException -> 0x0224 }
            r7.f15629d = r8     // Catch:{ JSONException -> 0x0224 }
            r3 = 0
            if (r8 != 0) goto L_0x0010
            return r3
        L_0x0010:
            v.a r4 = new v.a     // Catch:{ JSONException -> 0x0224 }
            r4.<init>(r10)     // Catch:{ JSONException -> 0x0224 }
            r7.f15628c = r4     // Catch:{ JSONException -> 0x0224 }
            n.k.A(r8, r3)     // Catch:{ JSONException -> 0x0224 }
            r.b0 r8 = new r.b0     // Catch:{ JSONException -> 0x0224 }
            r8.<init>(r9)     // Catch:{ JSONException -> 0x0224 }
            r.x r10 = r8.b(r10)     // Catch:{ JSONException -> 0x0224 }
            r7.f15646u = r10     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r4 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            r.x r10 = b(r4, r10)     // Catch:{ JSONException -> 0x0224 }
            r7.f15646u = r10     // Catch:{ JSONException -> 0x0224 }
            r.g r8 = r8.f13993a     // Catch:{ JSONException -> 0x0224 }
            r.v r8 = r8.d()     // Catch:{ JSONException -> 0x0224 }
            r7.f15647v = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15626a = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15627b = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15630e = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15631f = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15632g = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15633h = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15634i = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15635j = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15636k = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15637l = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15638m = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15639n = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15648w = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15649x = r8     // Catch:{ JSONException -> 0x0224 }
            n.a r8 = new n.a     // Catch:{ JSONException -> 0x0224 }
            r8.<init>()     // Catch:{ JSONException -> 0x0224 }
            r7.f15650y = r8     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r8 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r10 = "BConsentText"
            java.lang.String r8 = r8.optString(r10)     // Catch:{ JSONException -> 0x0224 }
            r7.I = r8     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.c r8 = r8.f14137k     // Catch:{ JSONException -> 0x0224 }
            n.a r10 = r7.f15626a     // Catch:{ JSONException -> 0x0224 }
            r7.o(r8, r10, r2)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.c r8 = r8.f14138l     // Catch:{ JSONException -> 0x0224 }
            n.a r10 = r7.f15627b     // Catch:{ JSONException -> 0x0224 }
            r7.o(r8, r10, r2)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.o r8 = r8.D     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r10 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r10 = r10.getString(r1)     // Catch:{ JSONException -> 0x0224 }
            n.a r4 = r7.f15630e     // Catch:{ JSONException -> 0x0224 }
            r.c r5 = r8.f14064a     // Catch:{ JSONException -> 0x0224 }
            r7.o(r5, r4, r1)     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r6 = r5.f14001c     // Catch:{ JSONException -> 0x0224 }
            boolean r6 = b.c.o(r6)     // Catch:{ JSONException -> 0x0224 }
            if (r6 != 0) goto L_0x00d5
            java.lang.String r10 = r5.f14001c     // Catch:{ JSONException -> 0x0224 }
        L_0x00d5:
            r4.f14039c = r10     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r8 = r8.f14067d     // Catch:{ JSONException -> 0x0224 }
            boolean r8 = e.x.v(r8, r3)     // Catch:{ JSONException -> 0x0224 }
            r10 = 8
            if (r8 == 0) goto L_0x00e3
            r8 = 0
            goto L_0x00e5
        L_0x00e3:
            r8 = 8
        L_0x00e5:
            r4.f12422m = r8     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.c r8 = r8.f14148v     // Catch:{ JSONException -> 0x0224 }
            n.a r4 = r7.f15631f     // Catch:{ JSONException -> 0x0224 }
            r7.o(r8, r4, r2)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.o r4 = r8.E     // Catch:{ JSONException -> 0x0224 }
            r.c r4 = r4.f14064a     // Catch:{ JSONException -> 0x0224 }
            r.c r8 = r8.f14146t     // Catch:{ JSONException -> 0x0224 }
            n.a r5 = r7.f15632g     // Catch:{ JSONException -> 0x0224 }
            r7.j(r4, r8, r5, r2)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.o r4 = r8.F     // Catch:{ JSONException -> 0x0224 }
            r.c r4 = r4.f14064a     // Catch:{ JSONException -> 0x0224 }
            r.c r8 = r8.f14146t     // Catch:{ JSONException -> 0x0224 }
            n.a r5 = r7.f15633h     // Catch:{ JSONException -> 0x0224 }
            r7.j(r4, r8, r5, r2)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.p r8 = r8.A     // Catch:{ JSONException -> 0x0224 }
            n.a r4 = r7.f15634i     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r5 = r8.a()     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r6 = ""
            if (r5 == 0) goto L_0x0128
            java.lang.String r5 = r8.a()     // Catch:{ JSONException -> 0x0224 }
            boolean r5 = r5.equals(r6)     // Catch:{ JSONException -> 0x0224 }
            if (r5 == 0) goto L_0x0123
            goto L_0x0128
        L_0x0123:
            java.lang.String r5 = r8.a()     // Catch:{ JSONException -> 0x0224 }
            goto L_0x0129
        L_0x0128:
            r5 = 0
        L_0x0129:
            r4.f14043g = r5     // Catch:{ JSONException -> 0x0224 }
            boolean r8 = r8.b()     // Catch:{ JSONException -> 0x0224 }
            if (r8 == 0) goto L_0x0132
            goto L_0x0134
        L_0x0132:
            r3 = 8
        L_0x0134:
            r4.f12422m = r3     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.c r8 = r8.f14145s     // Catch:{ JSONException -> 0x0224 }
            n.a r10 = r7.f15635j     // Catch:{ JSONException -> 0x0224 }
            r7.o(r8, r10, r2)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.f r8 = r8.f14149w     // Catch:{ JSONException -> 0x0224 }
            n.a r10 = r7.f15636k     // Catch:{ JSONException -> 0x0224 }
            r7.k(r8, r10)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.f r8 = r8.f14150x     // Catch:{ JSONException -> 0x0224 }
            n.a r10 = r7.f15637l     // Catch:{ JSONException -> 0x0224 }
            r7.k(r8, r10)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.f r8 = r8.f14151y     // Catch:{ JSONException -> 0x0224 }
            n.a r10 = r7.f15638m     // Catch:{ JSONException -> 0x0224 }
            r7.k(r8, r10)     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r8 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            boolean r8 = r8.has(r0)     // Catch:{ JSONException -> 0x0224 }
            if (r8 == 0) goto L_0x0178
            org.json.JSONObject r8 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            boolean r8 = r8.isNull(r0)     // Catch:{ JSONException -> 0x0224 }
            if (r8 != 0) goto L_0x0178
            org.json.JSONObject r8 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r8 = r8.getJSONObject(r0)     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r10 = "PAllowLI"
            boolean r8 = r8.getBoolean(r10)     // Catch:{ JSONException -> 0x0224 }
            r7.f15640o = r8     // Catch:{ JSONException -> 0x0224 }
        L_0x0178:
            org.json.JSONObject r8 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONArray r8 = e.x.j(r8)     // Catch:{ JSONException -> 0x0224 }
            r7.f15641p = r8     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.o r10 = r8.D     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r10 = r10.f14065b     // Catch:{ JSONException -> 0x0224 }
            r7.f15642q = r10     // Catch:{ JSONException -> 0x0224 }
            v.a r10 = r7.f15628c     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r8 = r8.f14127a     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r0 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r3 = "PcBackgroundColor"
            java.lang.String r0 = r0.optString(r3)     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r3 = "#FFFFFF"
            java.lang.String r4 = "#2F2F2F"
            java.lang.String r8 = r10.b(r8, r0, r3, r4)     // Catch:{ JSONException -> 0x0224 }
            r7.f15643r = r8     // Catch:{ JSONException -> 0x0224 }
            v.a r8 = r7.f15628c     // Catch:{ JSONException -> 0x0224 }
            r.x r10 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r10 = r10.f14133g     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r0 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r8 = r8.c(r10, r2, r0)     // Catch:{ JSONException -> 0x0224 }
            r7.f15644s = r8     // Catch:{ JSONException -> 0x0224 }
            v.a r8 = r7.f15628c     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r10 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            r8.c(r6, r2, r10)     // Catch:{ JSONException -> 0x0224 }
            v.a r8 = r7.f15628c     // Catch:{ JSONException -> 0x0224 }
            r.x r10 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r10 = r10.f14128b     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r0 = "#E8E8E8"
            java.lang.String r3 = "#555555"
            java.lang.String r8 = r8.b(r10, r6, r0, r3)     // Catch:{ JSONException -> 0x0224 }
            r7.f15645t = r8     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r10 = r8.f14134h     // Catch:{ JSONException -> 0x0224 }
            r7.H = r10     // Catch:{ JSONException -> 0x0224 }
            r.h r8 = r8.f14152z     // Catch:{ JSONException -> 0x0224 }
            n.a r10 = r7.f15639n     // Catch:{ JSONException -> 0x0224 }
            r.v r0 = r7.f15647v     // Catch:{ JSONException -> 0x0224 }
            r7.l(r8, r10, r0)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.c r8 = r8.f14147u     // Catch:{ JSONException -> 0x0224 }
            n.a r10 = r7.f15648w     // Catch:{ JSONException -> 0x0224 }
            r7.i(r8, r10, r1)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.c r8 = r8.f14146t     // Catch:{ JSONException -> 0x0224 }
            n.a r10 = r7.f15649x     // Catch:{ JSONException -> 0x0224 }
            r7.i(r8, r10, r2)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            r.c r8 = r8.f14138l     // Catch:{ JSONException -> 0x0224 }
            n.a r10 = r7.f15650y     // Catch:{ JSONException -> 0x0224 }
            r7.i(r8, r10, r2)     // Catch:{ JSONException -> 0x0224 }
            r7.c(r9)     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r8 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            r7.g(r8)     // Catch:{ JSONException -> 0x0224 }
            r.x r8 = r7.f15646u     // Catch:{ JSONException -> 0x0224 }
            boolean r8 = r8.f14136j     // Catch:{ JSONException -> 0x0224 }
            r7.K = r8     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r8 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r9 = "IsIabEnabled"
            boolean r8 = r8.optBoolean(r9)     // Catch:{ JSONException -> 0x0224 }
            r7.L = r8     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r8 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r9 = "IabType"
            java.lang.String r8 = r8.optString(r9)     // Catch:{ JSONException -> 0x0224 }
            r7.M = r8     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r8 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r9 = "PCIllusText"
            java.lang.String r8 = r8.optString(r9)     // Catch:{ JSONException -> 0x0224 }
            r7.N = r8     // Catch:{ JSONException -> 0x0224 }
            org.json.JSONObject r8 = r7.f15629d     // Catch:{ JSONException -> 0x0224 }
            java.lang.String r9 = "PCVendorsCountText"
            java.lang.String r8 = r8.optString(r9)     // Catch:{ JSONException -> 0x0224 }
            r7.O = r8     // Catch:{ JSONException -> 0x0224 }
            goto L_0x0240
        L_0x0224:
            r8 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Error in ui property object, error message = "
            r9.append(r10)
            java.lang.String r8 = r8.getMessage()
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r9 = 6
            java.lang.String r10 = "PC Config"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r10, r8)
        L_0x0240:
            r8 = 1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v.c.m(com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK, android.content.Context, int):boolean");
    }

    public JSONArray n() {
        return this.f15641p;
    }

    @RequiresApi
    public final void o(@NonNull r.c cVar, @NonNull a aVar, @NonNull String str) {
        if (!cVar.a() || b.c.o(cVar.f14003e)) {
            aVar.f12422m = 8;
            return;
        }
        aVar.f14043g = cVar.f14003e;
        aVar.f12422m = 0;
        String b10 = this.f15628c.b(cVar.f14001c, this.f15629d.optString(str), "#696969", "#FFFFFF");
        if (aVar == this.f15630e) {
            b10 = this.f15628c.b(cVar.f14001c, this.f15629d.optString(str), "#3860BE", "#3860BE");
        }
        aVar.f14039c = b10;
        aVar.f12423n = this.f15628c.a(cVar.f14000b);
        m mVar = cVar.f13999a;
        if (!b.c.o(mVar.f14060b)) {
            aVar.f12424o = mVar.f14060b;
        }
        aVar.f14037a = mVar;
    }
}
