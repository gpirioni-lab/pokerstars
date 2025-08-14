package vf;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.GameItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class t {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final t f40507a = new t();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static List<d0> f40508b = r.j();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static List<d0> f40509c = r.j();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static List<d0> f40510d = r.j();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static List<d0> f40511e = r.j();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static List<d0> f40512f = r.j();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static List<d0> f40513g = r.j();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static List<d0> f40514h = r.j();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static List<d0> f40515i = r.j();

    private t() {
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002e, code lost:
        if (r3.equals("table") != false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005f, code lost:
        if (r3.equals("ringgame") == false) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0062, code lost:
        if (r5 == false) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0064, code lost:
        r3 = f40510d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0067, code lost:
        if (r4 == false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0069, code lost:
        r3 = f40509c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006c, code lost:
        r3 = f40508b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006e, code lost:
        r0.addAll(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List<vf.d0> a(java.lang.String r3, boolean r4, boolean r5) {
        /*
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r3.hashCode()
            switch(r1) {
                case -2131800579: goto L_0x0072;
                case -1236984286: goto L_0x0059;
                case -995993111: goto L_0x0040;
                case -581968987: goto L_0x0031;
                case 110115790: goto L_0x0028;
                case 672271073: goto L_0x000e;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x0080
        L_0x000e:
            java.lang.String r5 = "sitandgo"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x0018
            goto L_0x0080
        L_0x0018:
            java.util.List<vf.d0> r3 = f40513g
            r0.addAll(r3)
            if (r4 == 0) goto L_0x0022
            java.util.List<vf.d0> r3 = f40509c
            goto L_0x0024
        L_0x0022:
            java.util.List<vf.d0> r3 = f40511e
        L_0x0024:
            r0.addAll(r3)
            goto L_0x0080
        L_0x0028:
            java.lang.String r1 = "table"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0080
            goto L_0x0062
        L_0x0031:
            java.lang.String r4 = "progressiveplus"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x003a
            goto L_0x0080
        L_0x003a:
            java.util.List<vf.d0> r3 = f40515i
            r0.addAll(r3)
            goto L_0x0080
        L_0x0040:
            java.lang.String r5 = "tournament"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x0049
            goto L_0x0080
        L_0x0049:
            java.util.List<vf.d0> r3 = f40512f
            r0.addAll(r3)
            if (r4 == 0) goto L_0x0053
            java.util.List<vf.d0> r3 = f40509c
            goto L_0x0055
        L_0x0053:
            java.util.List<vf.d0> r3 = f40511e
        L_0x0055:
            r0.addAll(r3)
            goto L_0x0080
        L_0x0059:
            java.lang.String r1 = "ringgame"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0062
            goto L_0x0080
        L_0x0062:
            if (r5 == 0) goto L_0x0067
            java.util.List<vf.d0> r3 = f40510d
            goto L_0x006e
        L_0x0067:
            if (r4 == 0) goto L_0x006c
            java.util.List<vf.d0> r3 = f40509c
            goto L_0x006e
        L_0x006c:
            java.util.List<vf.d0> r3 = f40508b
        L_0x006e:
            r0.addAll(r3)
            goto L_0x0080
        L_0x0072:
            java.lang.String r4 = "spinandgo"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x007b
            goto L_0x0080
        L_0x007b:
            java.util.List<vf.d0> r3 = f40514h
            r0.addAll(r3)
        L_0x0080:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.t.a(java.lang.String, boolean, boolean):java.util.List");
    }

    private final List<d0> b(JsonObject jsonObject, String str, o oVar) {
        ArrayList arrayList = new ArrayList();
        for (JsonElement u10 : w1.n(jsonObject, str)) {
            d0 d0Var = new d0(w1.u(u10, StyleConstants.SpecialSymbols.WILD_CARD), oVar);
            if (d0Var.a().size() > 0) {
                arrayList.add(d0Var);
            }
        }
        return arrayList;
    }

    public static final void c(@NotNull JsonObject jsonObject, @NotNull JsonObject jsonObject2) {
        o oVar = new o(jsonObject);
        t tVar = f40507a;
        f40508b = tVar.b(jsonObject2, "cash", oVar);
        f40509c = tVar.b(jsonObject2, "zoom", oVar);
        f40510d = tVar.b(jsonObject2, "stealth", oVar);
        f40511e = tVar.b(jsonObject2, "cash-mtt-sng", oVar);
        f40512f = tVar.b(jsonObject2, "mtt", oVar);
        f40513g = tVar.b(jsonObject2, "mtt", oVar);
        f40514h = tVar.b(jsonObject2, "sag", oVar);
        f40515i = tVar.b(jsonObject2, "ppp", oVar);
    }

    private final JsonObject d(JsonObject jsonObject, v vVar) {
        String str;
        String str2;
        JsonElement remove = jsonObject.remove("[^]");
        if (remove != null) {
            str = remove.getAsString();
        } else {
            str = null;
        }
        if (Intrinsics.a(str, "gametype")) {
            str2 = e0.j(vVar.e());
        } else if (Intrinsics.a(str, "tourngroup")) {
            str2 = e0.v(vVar.l());
        } else {
            str2 = "";
        }
        return new JsonParser().parse(r.L(jsonObject.toString(), "[^]", str2, false, 4, (Object) null)).getAsJsonObject();
    }

    private final JsonElement f(v vVar, float f10) {
        String str;
        for (d0 next : f40507a.a(e0.f(vVar.n()), vVar.r(), false)) {
            if (next.b(vVar)) {
                JsonObject d10 = f40507a.d(w1.f(next.a()), vVar);
                double d11 = (double) f10;
                if (d11 < 1.5d) {
                    str = "1x1";
                } else if (d11 < 2.5d) {
                    str = "2x1";
                } else {
                    str = "3x1";
                }
                return d10.get(str);
            }
        }
        return null;
    }

    public final JsonElement e(@NotNull GameItem gameItem, float f10) {
        return f(new v(gameItem, true), f10);
    }

    @NotNull
    public final String g(@NotNull v vVar, float f10) {
        JsonElement jsonElement;
        JsonElement f11 = f(vVar, f10);
        if (f11 != null) {
            if (f11.isJsonObject()) {
                jsonElement = w1.s(f11, e0.j(vVar.e()));
            } else {
                jsonElement = f11;
            }
            if (jsonElement != null) {
                f11 = jsonElement;
            }
        }
        return w1.O(f11, "");
    }
}
