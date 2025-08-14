package com.pokerstars.mf;

import ag.q;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.pokerstars.casinog.fragments.c7;
import com.pokerstars.casinog.fragments.l5;
import com.pokerstars.casinog.fragments.m9;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.push.PushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.j;
import we.p1;

public final class b2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b2 f31001a = new b2();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m f31002b = o.a(d.f31008l);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static List<String> f31003c = r.j();

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f31004l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f31005m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(boolean z10, String str) {
            super(0);
            this.f31004l = z10;
            this.f31005m = str;
        }

        @NotNull
        public final String invoke() {
            String C = p1.C(this.f31005m);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Mf - HW Acceleration enabled: ");
            sb2.append(!this.f31004l);
            sb2.append(", gameUUID: '");
            sb2.append(C);
            sb2.append("'");
            return sb2.toString();
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f31006l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(boolean z10) {
            super(0);
            this.f31006l = z10;
        }

        @NotNull
        public final String invoke() {
            boolean z10 = this.f31006l;
            return "isUserBusyWithImportantScreen = " + z10;
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f31007l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(boolean z10) {
            super(0);
            this.f31007l = z10;
        }

        @NotNull
        public final String invoke() {
            boolean z10 = this.f31007l;
            return "isUserPlayingGame = " + z10;
        }
    }

    static final class d extends t implements Function0<MfLobbyService> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f31008l = new d();

        d() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final MfLobbyService invoke() {
            return MfLobbyService.n1();
        }
    }

    private b2() {
    }

    public static final boolean A() {
        Fragment m10 = g3.m();
        boolean z10 = false;
        if (m10 != null) {
            boolean z11 = m10 instanceof c7;
            boolean z12 = m10 instanceof l5;
            boolean z13 = m10 instanceof m9;
            if (z11 || z12 || z13) {
                z10 = true;
            }
        }
        a3.v(a3.f30956a, f31001a, (f) null, (e) null, (f[]) null, new c(z10), 7, (Object) null);
        return z10;
    }

    public static final boolean B() {
        String str;
        if (q.n(f0.y0()) != null) {
            str = q.n(f0.y0());
        } else {
            str = "";
        }
        String y22 = MfRAMService.R1().y2();
        JsonArray d10 = f31001a.d();
        int size = d10.size();
        for (int i10 = 0; i10 < size; i10++) {
            String asString = d10.get(i10).getAsString();
            if (r.B(asString, str, true) || r.B(asString, y22, true)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean C(@NotNull String str) {
        JsonElement s10;
        boolean z10;
        if (f31003c.isEmpty() && (s10 = w1.s(f31001a.b(), "withNGProxy")) != null) {
            String z11 = w1.z(s10, "forcedCategories");
            if (z11 == null || r.E(z11)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                f31003c = s.O0(z11, new String[]{"|"}, false, 0, 6, (Object) null);
            }
        }
        if (!k1.NG_PROXY.on() || (MfRAMService.R1().B3() && !f31003c.contains(s.a1(str, ".", (String) null, 2, (Object) null)))) {
            return false;
        }
        return true;
    }

    public static final boolean D(@NotNull String str) {
        return k("native_pam_screens." + str, false, false, 4, (Object) null);
    }

    private final JsonArray d() {
        return e().N().getAsJsonArray("rc");
    }

    private final MfLobbyService e() {
        return (MfLobbyService) f31002b.getValue();
    }

    public static final boolean f(String str) {
        boolean z10 = false;
        if (p1.u(str)) {
            JsonObject u10 = w1.u(f31001a.b(), "disabled-hw_acceleration");
            if (w1.D(u10)) {
                JsonObject u11 = w1.u(u10, o3.M.f(p1.C(str)));
                if (w1.D(u11)) {
                    z10 = w1.p(u11, "on", false);
                }
            }
        }
        a3.f(a3.f30956a, f31001a, (f) null, (e) null, (f[]) null, new a(z10, str), 7, (Object) null);
        return z10;
    }

    public static final boolean g(@NotNull JsonObject jsonObject, @NotNull String str, boolean z10) {
        return f31001a.a(str, w1.I(p(jsonObject, str, (String) null, false, 8, (Object) null), z10));
    }

    public static final boolean h(@NotNull String str) {
        return f31001a.a(str, w1.I(q(str, (String) null, false, 4, (Object) null), false));
    }

    public static final boolean i(@NotNull String str, boolean z10) {
        return k(str, z10, false, 4, (Object) null);
    }

    public static final boolean j(@NotNull String str, boolean z10, boolean z11) {
        return f31001a.a(str, w1.I(o(str, (String) null, z11), z10));
    }

    public static /* synthetic */ boolean k(String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        return j(str, z10, z11);
    }

    public static final boolean l(@NotNull JsonObject jsonObject) {
        JsonObject jsonObject2;
        if (!jsonObject.has("device_blacklist")) {
            return false;
        }
        JsonObject u10 = w1.u(jsonObject, "device_blacklist");
        String str = Build.MANUFACTURER;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        JsonObject jsonObject3 = null;
        if (u10.has(lowerCase)) {
            jsonObject2 = w1.u(u10, lowerCase);
        } else if (u10.has(StyleConstants.SpecialSymbols.WILD_CARD)) {
            jsonObject2 = w1.u(u10, StyleConstants.SpecialSymbols.WILD_CARD);
        } else {
            jsonObject2 = null;
        }
        if (jsonObject2 == null) {
            return false;
        }
        String lowerCase2 = Build.MODEL.toLowerCase(locale);
        if (jsonObject2.has(lowerCase2)) {
            jsonObject3 = w1.u(jsonObject2, lowerCase2);
        } else if (jsonObject2.has(StyleConstants.SpecialSymbols.WILD_CARD)) {
            jsonObject3 = w1.u(jsonObject2, StyleConstants.SpecialSymbols.WILD_CARD);
        }
        if (jsonObject3 == null) {
            return false;
        }
        int i10 = Build.VERSION.SDK_INT;
        int r10 = w1.r(jsonObject3, "minAPI", 0);
        int r11 = w1.r(jsonObject3, "maxAPI", Integer.MAX_VALUE);
        if (r10 > i10 || i10 > r11) {
            return false;
        }
        return true;
    }

    public static final JsonElement m(@NotNull JsonObject jsonObject, @NotNull String str, String str2, boolean z10) {
        JsonPrimitive jsonPrimitive;
        if (!j.e(jsonObject)) {
            return null;
        }
        JsonObject u10 = w1.u(jsonObject, str);
        String E = p1.E(str2, "on");
        JsonElement j22 = MfLobbyService.j2(u10, E);
        if (j22 == null || !j22.isJsonArray()) {
            jsonPrimitive = j22;
        } else {
            jsonPrimitive = new JsonPrimitive(Boolean.valueOf(w1.U(j22, (String) null)));
        }
        if (!Intrinsics.a("on", E) || !l(u10)) {
            return jsonPrimitive;
        }
        return new JsonPrimitive(Boolean.FALSE);
    }

    public static final JsonElement n(@NotNull String str, String str2) {
        return q(str, str2, false, 4, (Object) null);
    }

    public static final JsonElement o(@NotNull String str, String str2, boolean z10) {
        return m(f31001a.b(), str, str2, z10);
    }

    public static /* synthetic */ JsonElement p(JsonObject jsonObject, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return m(jsonObject, str, str2, z10);
    }

    public static /* synthetic */ JsonElement q(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return o(str, str2, z10);
    }

    public static final boolean r() {
        return w1.U(w1.u(f31001a.b(), "specs"), PushMessage.PRIORITY_HIGH);
    }

    public static final boolean s(@NotNull String str) {
        boolean on2 = k1.COUNTRY_FILTERING.on();
        b2 b2Var = f31001a;
        JsonObject u10 = w1.u(b2Var.b(), "countries");
        ArrayList<String> c10 = w1.c(w1.n(u10, "whitelist"));
        ArrayList<String> c11 = w1.c(w1.n(u10, "blacklist"));
        if (!on2 || b2Var.t(str, c10, c11)) {
            return true;
        }
        return false;
    }

    private final boolean t(String str, Collection<String> collection, Collection<String> collection2) {
        if (!u(str, collection2)) {
            if ((collection == null || collection.isEmpty()) || u(str, collection)) {
                return true;
            }
        }
        return false;
    }

    private final boolean u(String str, Collection<String> collection) {
        boolean z10;
        if (collection == null || collection.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        for (String B : collection) {
            if (r.B(B, str, true)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean v() {
        return w1.h(w1.u(f31001a.b(), "specs"), "low");
    }

    public static final boolean w(String str) {
        if (str == null || !k1.POKER_GAME_INFO.on()) {
            return false;
        }
        return f31001a.e().J0("poker-game-info").has(r.L(str, "poker-", "", false, 4, (Object) null));
    }

    /* JADX WARNING: Removed duplicated region for block: B:5:0x001f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean x(java.lang.String r5) {
        /*
            com.pokerstars.mf.b2 r0 = f31001a
            com.pokerstars.mf.MfLobbyService r0 = r0.e()
            java.lang.String r1 = "suggested_categories_exclusion"
            com.google.gson.JsonArray r0 = r0.o0(r1)
            r1 = 0
            java.lang.String[] r2 = new java.lang.String[r1]
            java.lang.String[] r0 = com.pokerstars.mf.w1.y(r0, r2)
            if (r0 == 0) goto L_0x0035
            java.util.Iterator r0 = kotlin.jvm.internal.c.a(r0)
        L_0x0019:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0035
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "all"
            r4 = 1
            boolean r3 = kotlin.text.r.B(r3, r2, r4)
            if (r3 != 0) goto L_0x0034
            boolean r2 = kotlin.text.r.B(r2, r5, r4)
            if (r2 == 0) goto L_0x0019
        L_0x0034:
            return r4
        L_0x0035:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.b2.x(java.lang.String):boolean");
    }

    public static final boolean y() {
        JsonArray<JsonElement> n10 = w1.n(f31001a.b(), "topCellExcludedDevices");
        if ((n10 instanceof Collection) && ((Collection) n10).isEmpty()) {
            return false;
        }
        for (JsonElement N : n10) {
            if (Intrinsics.a(w1.N(N), Build.MODEL)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean z() {
        Fragment m10 = g3.m();
        boolean z10 = false;
        if (m10 != null) {
            boolean u10 = g3.u(m10);
            boolean z11 = m10 instanceof c7;
            boolean z12 = m10 instanceof l5;
            boolean z13 = m10 instanceof m9;
            if (u10 || z11 || z12 || z13) {
                z10 = true;
            }
        }
        a3.v(a3.f30956a, f31001a, (f) null, (e) null, (f[]) null, new b(z10), 7, (Object) null);
        return z10;
    }

    public final boolean a(@NotNull String str, boolean z10) {
        j1.d(z10, str);
        return z10;
    }

    @NotNull
    public final JsonObject b() {
        return e().t0();
    }

    @NotNull
    public final JsonObject c() {
        return e().J0(new String[0]);
    }
}
