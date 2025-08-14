package nf;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.URLUtil;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.pokerstars.casinog.fragments.c7;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.v1;
import com.pokerstars.mf.v6;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.Logger;
import de.x;
import hf.i;
import hf.u0;
import java.lang.reflect.Type;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import ld.f0;
import le.k;
import org.jetbrains.annotations.NotNull;
import tf.q;
import vf.k0;
import we.m0;
import we.p1;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f39372a = new d();

    public static final class a extends TypeToken<Map<String, ? extends k>> {
        a() {
        }
    }

    public static final class b implements a1 {
        b() {
        }

        public void a(Object obj, Object obj2, Error error) {
            if (g9.o(error, obj2)) {
                d.o(obj2);
            }
        }
    }

    public static final class c extends o8.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Uri f39373a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Fragment f39374b;

        c(Uri uri, Fragment fragment) {
            this.f39373a = uri;
            this.f39374b = fragment;
        }

        public void a(int i10, boolean z10) {
            if (i10 == 4) {
                d.f39372a.t(this.f39373a, this.f39374b);
            }
        }
    }

    private d() {
    }

    public static /* synthetic */ void A(String str, JsonObject jsonObject, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            jsonObject = null;
        }
        y(str, jsonObject);
    }

    /* access modifiers changed from: private */
    public static final void B(JsonObject jsonObject) {
        Bundle arguments;
        Fragment m10 = g3.m();
        if (m10 == null || (arguments = m10.getArguments()) == null || !Intrinsics.a(jsonObject, w1.G(arguments.getString("action-payload", "")))) {
            i.j().g((Fragment) null, jsonObject);
        }
    }

    private final boolean C(k kVar) {
        boolean z10;
        String a10 = kVar.a();
        String f10 = kVar.f();
        if (f10 == null || r.E(f10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return u(a10, f10);
        }
        return false;
    }

    private final JsonObject D(String str) {
        JsonObject jsonObject = new JsonObject();
        for (String O0 : s.O0(str, new String[]{"&"}, false, 0, 6, (Object) null)) {
            List O02 = s.O0(O0, new String[]{"="}, false, 0, 6, (Object) null);
            jsonObject.addProperty(URLDecoder.decode((String) O02.get(0), WebComponentsConstants.UTF_8), URLDecoder.decode((String) O02.get(1), WebComponentsConstants.UTF_8));
        }
        return jsonObject;
    }

    private final String b(String str) {
        if (str == null || !f39372a.n(str) || !r.R(str, "pokerstars", false, 2, (Object) null) || r.R(str, l1.b(), false, 2, (Object) null) || Intrinsics.a(l1.b(), "pokerstars")) {
            return str;
        }
        return r.L(str, "pokerstars", l1.b(), false, 4, (Object) null);
    }

    private final Map<String, k> e() {
        Object obj;
        JsonObject v02 = MfLobbyService.n1().v0();
        Type type = new a().getType();
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        treeMap.putAll((Map) new Gson().fromJson((JsonElement) v02, type));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : treeMap.entrySet()) {
            if (((k) entry.getValue()).b() != null) {
                obj = treeMap.get(((k) entry.getValue()).b());
            } else {
                obj = entry.getValue();
            }
            k kVar = (k) obj;
            if (kVar != null) {
                linkedHashMap.put(entry.getKey(), kVar);
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public static final String f(@NotNull String str) {
        return r.J(str, l1.b(), "", true);
    }

    private final Pair<k, String> g(String str) {
        boolean z10;
        Iterator<Map.Entry<String, k>> it = e().entrySet().iterator();
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry next = it.next();
            String str3 = (String) next.getKey();
            k kVar = (k) next.getValue();
            int length = str3.length();
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                }
                if (str3.charAt(i10) == '*') {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    break;
                }
                i10++;
            }
            if (i10 >= 0 && r.R(str, str3.substring(0, i10), false, 2, (Object) null)) {
                if (str.length() > i10) {
                    str2 = str.substring(i10);
                }
                return new Pair<>(kVar, str2);
            }
        }
    }

    private final boolean h(String str) {
        boolean z10;
        if ((k0.w() != null && c7.f23898j0.b()) || !k1.LOBBY_BAR.on()) {
            return true;
        }
        x7.A0.c().Q1("sn.casino.lobbybar");
        String C0 = s.C0(str, "casino/lobbybar/");
        if (C0.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return true;
        }
        x b10 = x.f25131z0.b();
        if (b10 == null || !b10.f2(C0)) {
            return false;
        }
        return true;
    }

    public static final void i(@NotNull String str, WebView webView) {
        if (webView != null) {
            try {
                Intent intent = new Intent("android.intent.action.SENDTO");
                intent.setData(UrlUtils.safeParseUri("MfDeepLinking - 2", str));
                webView.getContext().startActivity(intent);
            } catch (Exception unused) {
                String simpleName = webView.getClass().getSimpleName();
                Logger.log(false, "WebViewLog - " + simpleName + ".handleMailTo() - problem sending email");
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0059 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean j(java.lang.String r10, java.lang.String r11, java.lang.String r12, androidx.fragment.app.Fragment r13) {
        /*
            r9 = this;
            kotlin.Pair r10 = r9.d(r10)
            java.lang.Object r0 = r10.c()
            java.lang.String r0 = (java.lang.String) r0
            java.util.Map r1 = r9.e()
            java.lang.String r2 = "powerpath"
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r0, r2)
            r3 = 1
            if (r2 == 0) goto L_0x0023
            he.h$a r2 = he.h.I
            boolean r4 = r2.a()
            if (r4 == 0) goto L_0x0020
            return r3
        L_0x0020:
            r2.b(r3)
        L_0x0023:
            boolean r2 = r1.isEmpty()
            r2 = r2 ^ r3
            r4 = 0
            if (r2 == 0) goto L_0x00f7
            java.lang.Object r1 = r1.get(r0)
            le.k r1 = (le.k) r1
            r2 = 0
            if (r1 != 0) goto L_0x004b
            kotlin.Pair r0 = r9.g(r0)
            if (r0 == 0) goto L_0x0041
            java.lang.Object r1 = r0.c()
            le.k r1 = (le.k) r1
            goto L_0x0042
        L_0x0041:
            r1 = r2
        L_0x0042:
            if (r0 == 0) goto L_0x004b
            java.lang.Object r0 = r0.d()
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x004c
        L_0x004b:
            r0 = r2
        L_0x004c:
            if (r1 == 0) goto L_0x00f7
            com.google.gson.JsonElement r5 = r1.h()
            r6 = 2
            boolean r5 = ag.g.c(r5, r4, r6, r2)
            if (r5 != 0) goto L_0x005a
            return r4
        L_0x005a:
            java.lang.String r5 = r1.e()
            if (r5 == 0) goto L_0x0069
            boolean r6 = kotlin.text.r.E(r5)
            if (r6 == 0) goto L_0x0067
            goto L_0x0069
        L_0x0067:
            r6 = 0
            goto L_0x006a
        L_0x0069:
            r6 = 1
        L_0x006a:
            if (r6 != 0) goto L_0x00f0
            java.lang.String r6 = r1.d()
            com.google.gson.JsonObject r7 = new com.google.gson.JsonObject
            r7.<init>()
            java.lang.String r8 = "params"
            if (r0 == 0) goto L_0x007d
            r7.addProperty((java.lang.String) r8, (java.lang.String) r0)
            goto L_0x00a5
        L_0x007d:
            if (r11 == 0) goto L_0x0083
            r7.addProperty((java.lang.String) r8, (java.lang.String) r11)
            goto L_0x00a5
        L_0x0083:
            java.lang.Object r10 = r10.d()
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L_0x00a5
            java.lang.String r11 = r1.c()
            if (r11 != 0) goto L_0x0093
            java.lang.String r11 = ""
        L_0x0093:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r11)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r7.addProperty((java.lang.String) r8, (java.lang.String) r10)
        L_0x00a5:
            if (r12 == 0) goto L_0x00ac
            java.lang.String r10 = "originalQuery"
            r7.addProperty((java.lang.String) r10, (java.lang.String) r12)
        L_0x00ac:
            if (r6 == 0) goto L_0x00b7
            boolean r10 = kotlin.text.r.E(r6)
            if (r10 == 0) goto L_0x00b5
            goto L_0x00b7
        L_0x00b5:
            r10 = 0
            goto L_0x00b8
        L_0x00b7:
            r10 = 1
        L_0x00b8:
            if (r10 != 0) goto L_0x00bf
            java.lang.String r10 = "mode"
            r7.addProperty((java.lang.String) r10, (java.lang.String) r6)
        L_0x00bf:
            java.lang.String r10 = com.pokerstars.mf.y6.f(r5)
            int r11 = r10.length()
            if (r11 <= 0) goto L_0x00ca
            r4 = 1
        L_0x00ca:
            if (r4 == 0) goto L_0x00d1
            java.lang.String r11 = "title"
            r7.addProperty((java.lang.String) r11, (java.lang.String) r10)
        L_0x00d1:
            java.lang.Boolean r10 = r1.g()
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            boolean r10 = kotlin.jvm.internal.Intrinsics.a(r10, r11)
            if (r10 != 0) goto L_0x00e8
            boolean r11 = r13 instanceof com.pokerstars.mpbba.api.FragmentDelegate
            if (r11 == 0) goto L_0x00e8
            r10 = r13
            com.pokerstars.mpbba.api.FragmentDelegate r10 = (com.pokerstars.mpbba.api.FragmentDelegate) r10
            boolean r10 = r10.useParentForDeepLink()
        L_0x00e8:
            if (r10 == 0) goto L_0x00eb
            goto L_0x00ec
        L_0x00eb:
            r13 = r2
        L_0x00ec:
            z(r5, r7, r13)
            goto L_0x00f6
        L_0x00f0:
            nf.d r10 = f39372a
            boolean r3 = r10.C(r1)
        L_0x00f6:
            return r3
        L_0x00f7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: nf.d.j(java.lang.String, java.lang.String, java.lang.String, androidx.fragment.app.Fragment):boolean");
    }

    public static final boolean k(String str) {
        boolean z10;
        boolean z11;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        m0 m0Var = m0.f28724a;
        String O1 = MfLobbyService.n1().O1();
        if (O1 == null) {
            O1 = "";
        }
        String c10 = m0Var.c(str, O1);
        if (c10.length() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            d dVar = f39372a;
            dVar.t(UrlUtils.safeParseUri("handleUrlAsDeeplink", dVar.c("resolve/" + c10)), (Fragment) null);
            return true;
        } else if (!URLUtil.isValidUrl(str)) {
            return false;
        } else {
            o(str);
            return true;
        }
    }

    private final boolean l(String str) {
        String[] strArr = {"pokerstars", "pokerstarscasino", "betstars"};
        for (int i10 = 0; i10 < 3; i10++) {
            if (r.P(str, strArr[i10], true)) {
                return true;
            }
        }
        return false;
    }

    private final boolean m(String str) {
        boolean n10 = n(str);
        boolean on2 = k1.UNI_CLIENT.on();
        String o10 = q.f39874p0.c().o();
        if (str == null || !on2 || !n10 || r.A(o10, f(str), false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static final void o(Object obj) {
        if ((obj instanceof Uri) || (obj instanceof String)) {
            String obj2 = obj.toString();
            if (!r.E(obj2)) {
                i.p(new v6("sn.external-web-page", 0, -1, (String) null, 8, (DefaultConstructorMarker) null), obj2);
            }
        }
    }

    private final void p(String str, Fragment fragment) {
        if (!r.E(str)) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("d", "sn.see-more-games");
            jsonObject.addProperty("uuid", "action-sn-show");
            jsonObject.addProperty("category_id", str);
            jsonObject.addProperty("mode", y6.b.PUSHED.f31848id);
            i.j().g(fragment, jsonObject);
        }
    }

    private final boolean q(String str, Fragment fragment, String str2, boolean z10) {
        Long l10;
        if (!(!r.E(str)) || !MfRAMService.R1().g3()) {
            return false;
        }
        o3 p10 = s1.p(str);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("d", "sn.game");
        jsonObject.addProperty("uuid", "action-sn-show");
        Long l11 = null;
        if (p10 != null) {
            l10 = Long.valueOf(p10.k());
        } else {
            l10 = null;
        }
        jsonObject.addProperty("game_g_type", (Number) l10);
        if (p10 != null) {
            l11 = Long.valueOf(p10.H());
        }
        jsonObject.addProperty("game_v_type", (Number) l11);
        jsonObject.addProperty("with_fsb", Boolean.valueOf(z10));
        if (str2 != null) {
            jsonObject.addProperty("game_context", str2);
        }
        i.j().g(fragment, jsonObject);
        return true;
    }

    static /* synthetic */ boolean r(d dVar, String str, Fragment fragment, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return dVar.q(str, fragment, str2, z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0025 A[Catch:{ Exception -> 0x0082 }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x000a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void s(android.net.Uri r7) {
        /*
            r6 = this;
            java.util.Set r0 = r7.getQueryParameterNames()     // Catch:{ Exception -> 0x0082 }
            if (r0 == 0) goto L_0x0082
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x0082 }
        L_0x000a:
            boolean r1 = r0.hasNext()     // Catch:{ Exception -> 0x0082 }
            if (r1 == 0) goto L_0x0082
            java.lang.Object r1 = r0.next()     // Catch:{ Exception -> 0x0082 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x0082 }
            r2 = 1
            if (r1 == 0) goto L_0x0022
            boolean r3 = kotlin.text.r.E(r1)     // Catch:{ Exception -> 0x0082 }
            if (r3 == 0) goto L_0x0020
            goto L_0x0022
        L_0x0020:
            r3 = 0
            goto L_0x0023
        L_0x0022:
            r3 = 1
        L_0x0023:
            if (r3 != 0) goto L_0x000a
            java.lang.String r3 = we.p1.r()     // Catch:{ Exception -> 0x0082 }
            java.lang.String r1 = java.net.URLDecoder.decode(r1, r3)     // Catch:{ Exception -> 0x0082 }
            java.lang.String r3 = r7.getQueryParameter(r1)     // Catch:{ Exception -> 0x0082 }
            java.lang.String r4 = we.p1.C(r1)     // Catch:{ Exception -> 0x0082 }
            java.util.Locale r5 = java.util.Locale.ROOT     // Catch:{ Exception -> 0x0082 }
            java.lang.String r4 = r4.toLowerCase(r5)     // Catch:{ Exception -> 0x0082 }
            java.lang.String r5 = "open"
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r4, r5)     // Catch:{ Exception -> 0x0082 }
            if (r5 == 0) goto L_0x0047
            o(r3)     // Catch:{ Exception -> 0x0082 }
            goto L_0x000a
        L_0x0047:
            java.lang.String r5 = "resolve"
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r4, r5)     // Catch:{ Exception -> 0x0082 }
            if (r4 == 0) goto L_0x0060
            if (r3 == 0) goto L_0x000a
            com.pokerstars.mf.g9 r1 = com.pokerstars.mf.g9.n()     // Catch:{ Exception -> 0x0082 }
            com.pokerstars.mpsrv.PYRWebTokenType r2 = com.pokerstars.mpsrv.PYRWebTokenType.PYRT_None     // Catch:{ Exception -> 0x0082 }
            nf.d$b r4 = new nf.d$b     // Catch:{ Exception -> 0x0082 }
            r4.<init>()     // Catch:{ Exception -> 0x0082 }
            r1.x(r3, r2, r4)     // Catch:{ Exception -> 0x0082 }
            goto L_0x000a
        L_0x0060:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0082 }
            r4.<init>()     // Catch:{ Exception -> 0x0082 }
            java.lang.String r5 = "Mf - unknown command '"
            r4.append(r5)     // Catch:{ Exception -> 0x0082 }
            r4.append(r1)     // Catch:{ Exception -> 0x0082 }
            java.lang.String r1 = "="
            r4.append(r1)     // Catch:{ Exception -> 0x0082 }
            r4.append(r3)     // Catch:{ Exception -> 0x0082 }
            java.lang.String r1 = "'. Check your code."
            r4.append(r1)     // Catch:{ Exception -> 0x0082 }
            java.lang.String r1 = r4.toString()     // Catch:{ Exception -> 0x0082 }
            com.pokerstars.mpsrv.Logger.log(r2, r1)     // Catch:{ Exception -> 0x0082 }
            goto L_0x000a
        L_0x0082:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nf.d.s(android.net.Uri):void");
    }

    private final boolean u(String str, String str2) {
        boolean z10;
        String str3;
        if (str == null || r.E(str)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("uuid", "action-lobby-show_all");
        jsonObject.addProperty("d", str);
        jsonObject.addProperty("title", str2);
        if (r.R(str, "poker-", false, 2, (Object) null)) {
            str3 = "poker";
        } else {
            str3 = "casino";
        }
        jsonObject.addProperty("lobby", str3);
        i.j().g((Fragment) null, jsonObject);
        return true;
    }

    static /* synthetic */ boolean v(d dVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return dVar.u(str, str2);
    }

    private final boolean w(Fragment fragment) {
        if (!MfRAMService.R1().x3() || !v1.d("freebets", false, 2, (Object) null) || !v1.d("Visibility_MyStars_FreeBets", false, 2, (Object) null)) {
            return false;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("d", "sn.sports.freebets");
        jsonObject.addProperty("uuid", "action-sn-show");
        jsonObject.addProperty("mode", y6.b.PUSHED.f31848id);
        i j10 = i.j();
        if (fragment == null) {
            fragment = g3.m();
        }
        j10.g(fragment, jsonObject);
        return true;
    }

    private final boolean x(String str, Uri uri, Fragment fragment) {
        String lastPathSegment;
        boolean z10;
        boolean z11;
        boolean z12;
        if (!MfRAMService.R1().O4()) {
            return false;
        }
        String C0 = s.C0(str, "casino/");
        boolean parseBoolean = Boolean.parseBoolean(uri.getQueryParameter("fsb"));
        String C = p1.C(uri.getQueryParameter("code"));
        String queryParameter = uri.getQueryParameter("raceId");
        if (queryParameter == null) {
            queryParameter = SessionDescription.SUPPORTED_SDP_VERSION;
        }
        String n10 = s1.n(C);
        String str2 = null;
        if (s.W(C0, "launch/game", false, 2, (Object) null)) {
            String lastPathSegment2 = uri.getLastPathSegment();
            if (n10 == null || n10.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (lastPathSegment2 == null || lastPathSegment2.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    n10 = s1.n(lastPathSegment2);
                    if (n10 == null || n10.length() == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        n10 = s1.o(lastPathSegment2);
                    }
                }
            }
        } else if (s.W(C0, "launch/race", false, 2, (Object) null) && Intrinsics.a(queryParameter, SessionDescription.SUPPORTED_SDP_VERSION) && (lastPathSegment = uri.getLastPathSegment()) != null) {
            queryParameter = lastPathSegment;
        }
        if (!Intrinsics.a(queryParameter, SessionDescription.SUPPORTED_SDP_VERSION) && n10 == null) {
            n10 = MfCasinoRacesProvider.R(queryParameter);
        }
        if (n10 == null) {
            return false;
        }
        if (!Intrinsics.a(queryParameter, SessionDescription.SUPPORTED_SDP_VERSION)) {
            MfCasinoRacesProvider.m0(queryParameter, n10);
            return true;
        }
        if (parseBoolean) {
            str2 = "free_spin_bonuses";
        }
        return q(n10, fragment, str2, parseBoolean);
    }

    public static final void y(@NotNull String str, JsonObject jsonObject) {
        z(str, jsonObject, (Fragment) null);
    }

    private static final void z(String str, JsonObject jsonObject, Fragment fragment) {
        v6 e10 = y6.d().e(y6.n(s.e1(str, "/", (String) null, 2, (Object) null)));
        if (e10 != null) {
            y6.b bVar = y6.b.PUSHED;
            if ((fragment instanceof FragmentDelegate) && ((FragmentDelegate) fragment).useParentForDeepLink()) {
                bVar = y6.b.ADAPT;
            }
            JsonObject K = u0.K(e10.d(), (String) null, bVar);
            if (jsonObject != null) {
                for (Map.Entry next : jsonObject.entrySet()) {
                    K.add((String) next.getKey(), (JsonElement) next.getValue());
                }
            }
            if (fragment == null) {
                f0.M.postDelayed(new c(K), 500);
            } else {
                i.j().g(fragment, K);
            }
        }
    }

    @NotNull
    public final String c(@NotNull String str) {
        return "pokerstarscasinouk://" + str;
    }

    @NotNull
    public final Pair<String, String> d(@NotNull String str) {
        String str2 = null;
        if (s.W(str, "/", false, 2, (Object) null)) {
            String str3 = (String) z.t0(s.O0(str, new String[]{"/"}, false, 0, 6, (Object) null));
            if (new Regex("^-?\\d+$").g(str3)) {
                str = s.i1(str, str3, (String) null, 2, (Object) null);
                str2 = str3;
            }
        }
        return new Pair<>(str, str2);
    }

    public final boolean n(String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (str == null || r.E(str)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        if (r.B("c2l", str, true)) {
            str = "pokerstars";
        }
        boolean R = r.R("pokerstarscasinouk", str, false, 2, (Object) null);
        if (r.R(str.toLowerCase(Locale.ROOT), "pokerstars", false, 2, (Object) null) || l(str)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!r.B("com", w.f31752g, true) || !r.R(str, "pokerstarscasinouk", false, 2, (Object) null)) {
            z12 = false;
        } else {
            z12 = true;
        }
        boolean z02 = q.f39879u0.z0();
        if (!r.A("pokerstarscasinouk", str, false, 2, (Object) null) || !z02) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (R || z11 || z12 || z13) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x02a0, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01e4, code lost:
        if (r2.equals("factoryRst9104982A0FC6") == false) goto L_0x0277;
     */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x0379  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0194  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean t(@org.jetbrains.annotations.NotNull android.net.Uri r29, androidx.fragment.app.Fragment r30) {
        /*
            r28 = this;
            r7 = r28
            r8 = r29
            r9 = r30
            java.lang.String r0 = r29.getScheme()
            r10 = 0
            if (r0 == 0) goto L_0x0014
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            goto L_0x0015
        L_0x0014:
            r0 = r10
        L_0x0015:
            java.lang.String r0 = r7.b(r0)
            boolean r1 = r7.m(r0)
            r11 = 0
            if (r1 == 0) goto L_0x003f
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            boolean r1 = r1.B3()
            if (r1 != 0) goto L_0x003e
            if (r0 == 0) goto L_0x003e
            java.lang.String r12 = f(r0)
            nf.d$c r13 = new nf.d$c
            r13.<init>(r8, r9)
            r14 = 0
            r15 = 1
            r16 = 4
            r17 = 0
            com.pokerstars.mf.o8.L(r12, r13, r14, r15, r16, r17)
        L_0x003e:
            return r11
        L_0x003f:
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            boolean r1 = r1.R4()
            r12 = 1
            if (r1 == 0) goto L_0x0054
            of.a r2 = of.a.f39403d
            boolean r2 = r2.i(r8)
            if (r2 == 0) goto L_0x0054
            r2 = 1
            goto L_0x0055
        L_0x0054:
            r2 = 0
        L_0x0055:
            if (r2 != 0) goto L_0x0064
            if (r1 == 0) goto L_0x0063
            rf.a r1 = rf.a.f39663d
            boolean r1 = r1.i(r8)
            if (r1 == 0) goto L_0x0063
            r2 = 1
            goto L_0x0064
        L_0x0063:
            r2 = 0
        L_0x0064:
            if (r2 != 0) goto L_0x007b
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            boolean r1 = r1.x3()
            if (r1 == 0) goto L_0x007a
            pf.a r1 = pf.a.f39427d
            boolean r1 = r1.i(r8)
            if (r1 == 0) goto L_0x007a
            r2 = 1
            goto L_0x007b
        L_0x007a:
            r2 = 0
        L_0x007b:
            if (r2 != 0) goto L_0x0097
            qf.a r1 = qf.a.f39488a
            boolean r2 = r1.c()
            if (r2 == 0) goto L_0x008e
            java.lang.String r2 = r29.toString()
            boolean r2 = r1.b(r2)
            goto L_0x0097
        L_0x008e:
            android.net.Uri r1 = r1.a(r8)
            if (r1 != 0) goto L_0x0095
            r1 = r8
        L_0x0095:
            r2 = 0
            goto L_0x0098
        L_0x0097:
            r1 = r8
        L_0x0098:
            if (r2 != 0) goto L_0x03af
            java.lang.String r3 = "c2l"
            boolean r3 = kotlin.text.r.B(r3, r0, r12)
            if (r3 == 0) goto L_0x00ca
            kotlin.jvm.internal.s0 r3 = kotlin.jvm.internal.s0.f39155a
            java.lang.Object[] r3 = new java.lang.Object[r12]
            java.lang.String r4 = "pokerstarscasinouk"
            r3[r11] = r4
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r12)
            java.lang.String r4 = "%s://"
            java.lang.String r15 = java.lang.String.format(r4, r3)
            java.lang.String r13 = r1.toString()
            r16 = 0
            r17 = 4
            r18 = 0
            java.lang.String r14 = "c2l://"
            java.lang.String r1 = kotlin.text.r.L(r13, r14, r15, r16, r17, r18)
            java.lang.String r3 = "MfDeepLinking - 1"
            android.net.Uri r1 = com.pokerstars.mpbba.api.utils.UrlUtils.safeParseUri(r3, r1)
        L_0x00ca:
            r13 = r1
            java.lang.String r1 = r13.getHost()
            java.lang.String r1 = we.p1.C(r1)
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r14 = r1.toLowerCase(r3)
            boolean r1 = kotlin.text.r.E(r14)
            r1 = r1 ^ r12
            if (r1 == 0) goto L_0x03af
            boolean r0 = r7.n(r0)
            if (r0 == 0) goto L_0x03af
            java.lang.String r0 = r13.getPath()
            java.lang.String r0 = we.p1.C(r0)
            java.lang.String r15 = r0.toLowerCase(r3)
            java.lang.String r0 = r13.getQuery()
            if (r0 == 0) goto L_0x00fe
            java.lang.String r1 = r0.toLowerCase(r3)
            r6 = r1
            goto L_0x00ff
        L_0x00fe:
            r6 = r10
        L_0x00ff:
            boolean r1 = kotlin.text.r.E(r15)
            r1 = r1 ^ r12
            if (r1 == 0) goto L_0x0117
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r14)
            r1.append(r15)
            java.lang.String r1 = r1.toString()
            r5 = r1
            goto L_0x0118
        L_0x0117:
            r5 = r14
        L_0x0118:
            java.lang.String r4 = "/"
            java.lang.String unused = kotlin.text.s.E0(r5, r4)
            boolean r0 = r7.j(r5, r6, r0, r9)
            r3 = 2
            if (r0 != 0) goto L_0x0130
            java.lang.String r1 = "awardstatus/freebets"
            boolean r1 = kotlin.text.s.W(r5, r1, r11, r3, r10)
            if (r1 == 0) goto L_0x0130
            boolean r0 = r7.w(r9)
        L_0x0130:
            if (r0 != 0) goto L_0x013a
            java.lang.String r1 = "launch/game"
            boolean r1 = kotlin.text.s.W(r5, r1, r11, r3, r10)
            if (r1 != 0) goto L_0x0142
        L_0x013a:
            java.lang.String r1 = "launch/race"
            boolean r1 = kotlin.text.s.W(r5, r1, r11, r3, r10)
            if (r1 == 0) goto L_0x0146
        L_0x0142:
            boolean r0 = r7.x(r5, r13, r9)
        L_0x0146:
            if (r0 != 0) goto L_0x018b
            java.lang.String r1 = "casino/casino/game"
            boolean r1 = kotlin.text.r.R(r5, r1, r11, r3, r10)
            if (r1 != 0) goto L_0x0160
            java.lang.String r1 = "casino/live/game"
            boolean r1 = kotlin.text.r.R(r5, r1, r11, r3, r10)
            if (r1 != 0) goto L_0x0160
            java.lang.String r1 = "casino/casino/live/game"
            boolean r1 = kotlin.text.r.R(r5, r1, r11, r3, r10)
            if (r1 == 0) goto L_0x018b
        L_0x0160:
            java.lang.String r1 = kotlin.text.s.e1(r5, r4, r10, r3, r10)
            boolean r2 = kotlin.text.r.E(r1)
            r2 = r2 ^ r12
            if (r2 == 0) goto L_0x018b
            r16 = 0
            r17 = 0
            r18 = 8
            r19 = 0
            r0 = r28
            r2 = r30
            r12 = 2
            r3 = r16
            r16 = r4
            r4 = r17
            r20 = r5
            r5 = r18
            r21 = r6
            r6 = r19
            boolean r0 = r(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x0192
        L_0x018b:
            r16 = r4
            r20 = r5
            r21 = r6
            r12 = 2
        L_0x0192:
            if (r0 != 0) goto L_0x01a3
            java.lang.String r1 = "casino/lobbybar/"
            r2 = r20
            boolean r1 = kotlin.text.r.R(r2, r1, r11, r12, r10)
            if (r1 == 0) goto L_0x01a5
            boolean r0 = r7.h(r2)
            goto L_0x01a5
        L_0x01a3:
            r2 = r20
        L_0x01a5:
            if (r0 != 0) goto L_0x01d3
            java.lang.String r1 = "external-"
            boolean r3 = kotlin.text.r.R(r2, r1, r11, r12, r10)
            if (r3 == 0) goto L_0x01d3
            java.lang.String r22 = r13.toString()
            java.lang.String[] r23 = new java.lang.String[]{r1}
            r24 = 0
            r25 = 0
            r26 = 6
            r27 = 0
            java.util.List r1 = kotlin.text.s.O0(r22, r23, r24, r25, r26, r27)
            java.lang.Object r1 = kotlin.collections.z.v0(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x01d3
            ld.f0 r0 = ld.f0.A0()
            r0.w1(r1)
            r0 = 1
        L_0x01d3:
            if (r0 != 0) goto L_0x03ad
            int r1 = r2.hashCode()
            switch(r1) {
                case 116079: goto L_0x0269;
                case 3165170: goto L_0x0249;
                case 103144406: goto L_0x0237;
                case 584213663: goto L_0x01e8;
                case 1772408348: goto L_0x01de;
                default: goto L_0x01dc;
            }
        L_0x01dc:
            goto L_0x0277
        L_0x01de:
            java.lang.String r1 = "factoryRst9104982A0FC6"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x03ad
            goto L_0x0277
        L_0x01e8:
            java.lang.String r1 = "responsible_gaming_limits"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x01f2
            goto L_0x0277
        L_0x01f2:
            tf.q$a r1 = tf.q.f39874p0
            tf.q r1 = r1.c()
            boolean r1 = r1 instanceof tf.w
            if (r1 == 0) goto L_0x01ff
            java.lang.String r10 = "sn.menu-responsible-gaming"
            goto L_0x021d
        L_0x01ff:
            java.lang.String r1 = "casino"
            boolean r1 = com.pokerstars.mf.l1.g(r1)
            if (r1 == 0) goto L_0x020a
            java.lang.String r10 = "sn.change.casino.limits"
            goto L_0x021d
        L_0x020a:
            boolean r1 = com.pokerstars.mf.l1.j()
            if (r1 == 0) goto L_0x0213
            java.lang.String r10 = "sn.change.sports.limits"
            goto L_0x021d
        L_0x0213:
            java.lang.String r1 = "poker"
            boolean r1 = com.pokerstars.mf.l1.g(r1)
            if (r1 == 0) goto L_0x021d
            java.lang.String r10 = "sn.change.poker.table.limits"
        L_0x021d:
            if (r10 == 0) goto L_0x03ad
            boolean r1 = we.g0.D()
            if (r1 == 0) goto L_0x0228
            com.pokerstars.mf.y6$b r1 = com.pokerstars.mf.y6.b.PUSHED
            goto L_0x022a
        L_0x0228:
            com.pokerstars.mf.y6$b r1 = com.pokerstars.mf.y6.b.DIALOG
        L_0x022a:
            com.google.gson.JsonObject r1 = hf.u0.J(r10, r1)
            hf.i r2 = hf.i.j()
            r2.g(r9, r1)
            goto L_0x03ad
        L_0x0237:
            java.lang.String r1 = "lobby"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x0240
            goto L_0x0277
        L_0x0240:
            java.lang.String r1 = com.pokerstars.mf.l1.d()
            y(r1, r10)
            goto L_0x03ad
        L_0x0249:
            java.lang.String r1 = "game"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x0252
            goto L_0x0277
        L_0x0252:
            java.lang.String r1 = "id"
            java.lang.String r1 = r13.getQueryParameter(r1)
            if (r1 == 0) goto L_0x03ad
            nf.d r0 = f39372a
            r3 = 0
            r4 = 0
            r5 = 8
            r6 = 0
            r2 = r30
            boolean r11 = r(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x03b0
        L_0x0269:
            java.lang.String r1 = "url"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x0272
            goto L_0x0277
        L_0x0272:
            r7.s(r13)
            goto L_0x03ad
        L_0x0277:
            int r1 = r14.hashCode()
            switch(r1) {
                case -1135589880: goto L_0x0392;
                case -338510497: goto L_0x031d;
                case -203761581: goto L_0x02d1;
                case 77681476: goto L_0x02bd;
                case 524286958: goto L_0x02a3;
                case 618052666: goto L_0x0293;
                case 1097368044: goto L_0x0280;
                default: goto L_0x027e;
            }
        L_0x027e:
            goto L_0x03b0
        L_0x0280:
            java.lang.String r1 = "resolve"
            boolean r1 = r14.equals(r1)
            if (r1 != 0) goto L_0x028a
            goto L_0x03b0
        L_0x028a:
            com.pokerstars.mpbba.api.PlatformApplication r1 = com.pokerstars.mpbba.api.PlatformApplication.getInstance()
            r1.handleApplicationURL(r13, r9)
            goto L_0x03ad
        L_0x0293:
            java.lang.String r0 = "recover_pin"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x029d
            goto L_0x03b0
        L_0x029d:
            com.pokerstars.mpsrv.Authentication.recoverPin()
        L_0x02a0:
            r11 = 1
            goto L_0x03b0
        L_0x02a3:
            java.lang.String r0 = "show_screen"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x02ad
            goto L_0x03b0
        L_0x02ad:
            r1 = r21
            if (r1 == 0) goto L_0x02b9
            com.google.gson.JsonObject r0 = r7.D(r1)
            y(r2, r0)
            goto L_0x02a0
        L_0x02b9:
            A(r2, r10, r12, r10)
            goto L_0x02a0
        L_0x02bd:
            java.lang.String r0 = "webtoken-resolve"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x02c7
            goto L_0x03b0
        L_0x02c7:
            com.pokerstars.mpbba.api.PlatformApplication r0 = com.pokerstars.mpbba.api.PlatformApplication.getInstance()
            boolean r11 = r0.handleApplicationURL(r13, r10)
            goto L_0x03b0
        L_0x02d1:
            java.lang.String r1 = "home-games"
            boolean r1 = r14.equals(r1)
            if (r1 != 0) goto L_0x02db
            goto L_0x03b0
        L_0x02db:
            java.lang.String r20 = we.p1.y(r15)
            java.lang.String[] r21 = new java.lang.String[]{r16}
            r22 = 0
            r23 = 0
            r24 = 6
            r25 = 0
            java.util.List r1 = kotlin.text.s.O0(r20, r21, r22, r23, r24, r25)
            int r2 = r1.size()
            if (r2 != r12) goto L_0x03ad
            com.pokerstars.mf.y6$b r2 = com.pokerstars.mf.y6.b.DIALOG
            java.lang.String r3 = "sn.join.club"
            com.google.gson.JsonObject r2 = hf.u0.J(r3, r2)
            java.lang.Object r3 = r1.get(r11)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "club_id"
            r2.addProperty((java.lang.String) r4, (java.lang.String) r3)
            r3 = 1
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = "invite_code"
            r2.addProperty((java.lang.String) r3, (java.lang.String) r1)
            hf.i r1 = hf.i.j()
            r1.g(r10, r2)
            goto L_0x03ad
        L_0x031d:
            java.lang.String r1 = "show_all"
            boolean r1 = r14.equals(r1)
            if (r1 != 0) goto L_0x0327
            goto L_0x03b0
        L_0x0327:
            java.lang.String r1 = we.p1.y(r15)
            com.pokerstars.mf.k3$a r2 = com.pokerstars.mf.k3.f31309b
            boolean r2 = r2.a(r1)
            if (r2 == 0) goto L_0x037e
            r2 = 6
            java.lang.String r2 = r1.substring(r2)
            int r3 = r2.length()
            r4 = 1
            int r3 = r3 - r4
            r4 = 0
            r5 = 0
        L_0x0340:
            if (r5 > r3) goto L_0x0365
            if (r4 != 0) goto L_0x0346
            r6 = r5
            goto L_0x0347
        L_0x0346:
            r6 = r3
        L_0x0347:
            char r6 = r2.charAt(r6)
            r8 = 32
            int r6 = kotlin.jvm.internal.Intrinsics.b(r6, r8)
            if (r6 > 0) goto L_0x0355
            r6 = 1
            goto L_0x0356
        L_0x0355:
            r6 = 0
        L_0x0356:
            if (r4 != 0) goto L_0x035f
            if (r6 != 0) goto L_0x035c
            r4 = 1
            goto L_0x0340
        L_0x035c:
            int r5 = r5 + 1
            goto L_0x0340
        L_0x035f:
            if (r6 != 0) goto L_0x0362
            goto L_0x0365
        L_0x0362:
            int r3 = r3 + -1
            goto L_0x0340
        L_0x0365:
            r4 = 1
            int r3 = r3 + r4
            java.lang.CharSequence r2 = r2.subSequence(r5, r3)
            java.lang.String r2 = r2.toString()
            java.util.LinkedHashMap r3 = vf.k.c()
            boolean r2 = r3.containsKey(r2)
            if (r2 == 0) goto L_0x03ad
            boolean r11 = v(r7, r1, r10, r12, r10)
            goto L_0x03b0
        L_0x037e:
            r4 = 1
            com.pokerstars.mf.MfLobbyService r2 = com.pokerstars.mf.MfLobbyService.n1()
            java.util.List r2 = r2.U0()
            boolean r2 = r2.contains(r1)
            if (r2 == 0) goto L_0x03ad
            r7.p(r1, r9)
            goto L_0x02a0
        L_0x0392:
            r4 = 1
            java.lang.String r0 = "live_person"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x039c
            goto L_0x03b0
        L_0x039c:
            ff.a$a r0 = ff.a.f38392a
            ff.b r0 = r0.a()
            gf.h r0 = r0.i()
            if (r0 == 0) goto L_0x02a0
            r0.a(r8)
            goto L_0x02a0
        L_0x03ad:
            r11 = r0
            goto L_0x03b0
        L_0x03af:
            r11 = r2
        L_0x03b0:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: nf.d.t(android.net.Uri, androidx.fragment.app.Fragment):boolean");
    }
}
