package com.pokerstars.mf;

import android.graphics.Point;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import gf.p;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import ld.f0;
import p9.c;
import retrofit2.b;
import retrofit2.d;
import retrofit2.u;
import se.l1;
import tf.q;
import we.d2;
import we.g0;
import we.j;
import we.n0;
import we.p1;

public class MfStarsCRM extends i3<MfStarsCRMModelDelegate> {

    /* renamed from: e  reason: collision with root package name */
    private static final Set<String> f30938e;

    /* renamed from: f  reason: collision with root package name */
    private static final MfStarsCRM f30939f = new MfStarsCRM();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f30940c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private Map<String, String> f30941d = new HashMap();

    class a implements d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f30942a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a1 f30943b;

        /* renamed from: com.pokerstars.mf.MfStarsCRM$a$a  reason: collision with other inner class name */
        class C0478a extends i3<MfStarsCRMModelDelegate>.a {
            C0478a() {
                super();
            }

            /* renamed from: b */
            public void a(@NonNull MfStarsCRMModelDelegate mfStarsCRMModelDelegate) {
                mfStarsCRMModelDelegate.b(a.this.f30942a);
            }
        }

        a(String str, a1 a1Var) {
            this.f30942a = str;
            this.f30943b = a1Var;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String b(String str, String str2) {
            return "Mf - loaded zone @ " + str + " --> " + str2;
        }

        public void onFailure(@NonNull b<JsonObject> bVar, @NonNull Throwable th2) {
            this.f30943b.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
            Error error;
            if (uVar.f()) {
                String N = w1.N(w1.L(uVar.a()).get("contentUrl"));
                a3.f30956a.e(this, new k7(this.f30942a, N));
                String str = (String) MfStarsCRM.this.f30940c.get(this.f30942a);
                if (N == null) {
                    error = new Error(-1, "Empty url");
                } else {
                    error = null;
                }
                this.f30943b.a((Object) null, N, error);
                MfStarsCRM.this.f30940c.put(this.f30942a, N);
                if (p1.u(str) && !str.equalsIgnoreCase(N)) {
                    MfStarsCRM.this.b(new C0478a());
                    return;
                }
                return;
            }
            this.f30943b.a((Object) null, uVar.toString(), new Error(-1, ""));
        }
    }

    static {
        Locale locale = Locale.ROOT;
        f30938e = new HashSet(Arrays.asList(new String[]{"POKERSTARSCASINONGWHATSNEW".toLowerCase(locale), "POKERSTARSCASINONGNEWGAMES".toLowerCase(locale), "POKERSTARSCASINONGUPDATE".toLowerCase(locale), "WELCOMEBONUSNG".toLowerCase(locale), "POKERSTARSCASINONGSUB1".toLowerCase(locale), "POKERSTARSCASINONGSUB2".toLowerCase(locale)}));
    }

    private MfStarsCRM() {
    }

    private void I(@NonNull String str, @NonNull String str2, boolean z10) {
        f4 l10 = f4.l();
        if (z10) {
            l10.g();
        }
        l10.C(str, str2);
        if (z10) {
            l10.v();
        }
    }

    private void _loadDataFrom(Map<String, String> map, String str, a1 a1Var) {
        String str2 = this.f30941d.get(r(str));
        if (TextUtils.isEmpty(str2)) {
            l1.a().a(map).enqueue(new a(str, a1Var));
        } else {
            a1Var.a("crm", str2, (Error) null);
        }
    }

    private void m(@NonNull String str, boolean z10, @Nullable Point point, boolean z11, @NonNull a1 a1Var) {
        boolean z12;
        String r10 = r(str);
        if (z11 || p().contains(str.toLowerCase(Locale.ROOT))) {
            z12 = false;
        } else {
            z12 = true;
        }
        l(str, z12, new e7(this, z12, point, str, a1Var, r10, z10));
    }

    @NonNull
    public static MfStarsCRM o() {
        return f30939f;
    }

    private Set<String> p() {
        JsonArray n10 = w1.n(MfLobbyService.n1().t0(), "non_wrapped_starscrm_zones");
        if (n10.size() <= 0) {
            return f30938e;
        }
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < n10.size(); i10++) {
            String A = w1.A(n10.get(i10), new String[0]);
            if (A != null) {
                hashSet.add(A.toLowerCase(Locale.ROOT));
            }
        }
        return hashSet;
    }

    private static int q(int i10, int i11, String str) {
        boolean z10;
        float f10;
        MfLobbyService n12 = MfLobbyService.n1();
        if ("MOBILENGPOSTLOGIN".equals(str)) {
            z10 = b2.i("promo_center_padding.post_login", true);
            f10 = w1.q(n12.t0(), "promo_center_padding.post_login.ratio", 2.56f);
        } else {
            z10 = b2.i("promo_center_padding.default", true);
            f10 = w1.q(n12.t0(), "promo_center_padding.default.ratio", 2.56f);
        }
        if (!g0.F() || !z10) {
            return 0;
        }
        return (int) ((((float) i11) - (f10 * ((float) i10))) / 2.0f);
    }

    private String r(String str) {
        return String.format("1BA394A6-F054-43DA-99C7-BBDA39FF4AD5_zone_%s", new Object[]{str});
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String s(String str) {
        return "Mf - adding login info for zone query " + str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(MfRAMService mfRAMService, Map map, boolean z10, String str, a1 a1Var, Object obj, Object obj2, Error error) {
        if (error == null && mfRAMService.B3()) {
            JsonObject w12 = mfRAMService.w1(PYRWebTokenType.PYRT_RationalWebServices);
            String str2 = "WBID";
            if (z10) {
                str2 = str2.toLowerCase(Locale.ROOT);
            }
            map.put(str2, p1.C(w1.z(w12, "u")));
            String str3 = "SBTK";
            if (z10) {
                str3 = str3.toLowerCase(Locale.ROOT);
            }
            map.put(str3, p1.C(w1.z(w12, "token")));
            String str4 = "SBSG";
            if (z10) {
                str4 = str4.toLowerCase(Locale.ROOT);
            }
            map.put(str4, p1.C(w1.z(w12, "signature")));
            a3.f30956a.e(this, new h7(str));
        }
        a1Var.a((Object) null, map, error);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String v(String str, String str2) {
        return "Mf - zone.key '" + str + "' : " + str2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(long j10, String str, a1 a1Var, String str2, boolean z10, Object obj, Object obj2, Error error) {
        if (sd.a.f28145b) {
            long currentTimeMillis = System.currentTimeMillis() - j10;
            sd.a.d(currentTimeMillis, "data", ("starscrm." + str).toLowerCase(Locale.ROOT));
            MfAppHealthClient.r(new i7(currentTimeMillis));
        }
        if (error != null || !p1.u(obj2)) {
            a1Var.a((Object) null, (Object) null, error);
            return;
        }
        String c10 = n0.c(p1.B(obj2));
        a1Var.a((Object) null, c10, (Error) null);
        this.f30941d = z(this.f30941d, c10, str2);
        I(str, c10, z10);
        a3.f30956a.u(this, new j7(str, c10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(boolean z10, Point point, String str, a1 a1Var, String str2, boolean z11, Object obj, Object obj2, Error error) {
        int i10;
        int i11;
        Point point2 = point;
        String str3 = str;
        if (error == null) {
            Map map = (Map) d2.b(obj2);
            long currentTimeMillis = System.currentTimeMillis();
            if (z10) {
                Uri H1 = MfRAMService.R1().H1();
                int i12 = 1;
                if (j.e(H1)) {
                    int K = w1.K(y7.e().h("@promo-web-widget-height"), 0);
                    if (!(point2 == null || (i11 = point2.y) == 0)) {
                        K = i11;
                    }
                    if (point2 == null) {
                        i10 = 0;
                    } else {
                        i10 = point2.x;
                    }
                    if (i10 == 0) {
                        boolean F = g0.F() ^ g0.z();
                        Point o10 = g0.o();
                        if (F) {
                            i10 = o10.x;
                        } else {
                            i10 = o10.y;
                        }
                    }
                    int q10 = q(K, i10, str);
                    String I1 = MfLobbyService.n1().I1();
                    map.put("settings", String.format(Locale.US, I1, new Object[]{Integer.valueOf(i10 * 2), Integer.valueOf(q10)}));
                    gf.j k10 = ff.a.c().k();
                    if (k1.OT_PERFORMANCE_CONSENT.on() && k10 != null) {
                        if (1 != k10.j()) {
                            i12 = 0;
                        }
                        map.put(MfLobbyServiceExt.f(), String.valueOf(i12));
                    }
                    Uri.Builder buildUpon = H1.buildUpon();
                    for (Map.Entry entry : map.entrySet()) {
                        buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    a1 a1Var2 = a1Var;
                    a1Var.a((Object) null, n0.c(buildUpon.build().toString()), (Error) null);
                }
            } else {
                _loadDataFrom(map, str, new f7(this, currentTimeMillis, str, a1Var, str2, z11));
                return;
            }
        }
    }

    private <V> Map<String, V> z(Map<String, V> map, V v10, String str) {
        if (map == null || TextUtils.isEmpty(str)) {
            return map;
        }
        HashMap hashMap = new HashMap(map);
        if (v10 == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, v10);
        }
        return hashMap;
    }

    public void A() {
        this.f30941d.clear();
    }

    public void B(@NonNull String str) {
        if (p1.u(str)) {
            String r10 = r(str);
            if (p1.u(this.f30941d.get(r10))) {
                this.f30941d.remove(r10);
            }
        }
    }

    public void C(@NonNull String str, @Nullable Point point, @NonNull a1 a1Var) {
        E(str, false, point, a1Var);
    }

    public void D(@NonNull String str, @NonNull a1 a1Var) {
        E(str, false, (Point) null, a1Var);
    }

    public void E(@NonNull String str, boolean z10, @Nullable Point point, @NonNull a1 a1Var) {
        G(str, z10, (Point) null, false, a1Var);
    }

    public void G(@NonNull String str, boolean z10, @Nullable Point point, boolean z11, @NonNull a1 a1Var) {
        if (j.f(p1.u(str))) {
            p p10 = ff.a.c().p();
            if (p10 != null) {
                String h10 = p10.h(str);
                String str2 = this.f30941d.get(r(h10));
                if (!TextUtils.isEmpty(str2)) {
                    a1Var.a("crm", str2, (Error) null);
                    return;
                }
                m(h10, z10, point, z11, new d7(a1Var));
                return;
            }
            a1Var.a((Object) null, (Object) null, new Error(-1, ""));
            return;
        }
        a1Var.a((Object) null, (Object) null, new Error(-1, ""));
    }

    public void H(@NonNull String str, boolean z10, @NonNull a1 a1Var) {
        E(str, z10, (Point) null, a1Var);
    }

    public void l(@Nullable String str, boolean z10, @NonNull a1 a1Var) {
        String str2;
        MfRAMService R1 = MfRAMService.R1();
        HashMap hashMap = new HashMap();
        p p10 = ff.a.c().p();
        if (!(p10 == null || p10.f() == null)) {
            hashMap.put("b", p10.f());
        }
        hashMap.put(CmcdHeadersFactory.STREAMING_FORMAT_SS, q.l().o());
        hashMap.put("v", f0.E0());
        if (g0.F()) {
            str2 = "androidtablet";
        } else {
            str2 = "androidphone";
        }
        hashMap.put(TtmlNode.TAG_P, str2);
        String M1 = MfRAMService.R1().M1();
        Locale locale = Locale.ROOT;
        hashMap.put(c.f27618a, M1.toLowerCase(locale));
        if (p1.u(str)) {
            hashMap.put("z", str.toUpperCase(locale));
        }
        if (R1.B3()) {
            R1.v1(PYRWebTokenType.PYRT_RationalWebServices, true, new g7(this, R1, hashMap, z10, str, a1Var));
        } else {
            a1Var.a((Object) null, hashMap, (Error) null);
        }
    }

    public void n(@Nullable String str) {
        if (str != null) {
            CookieManager.getInstance().setCookie(str, "SBSG=");
            CookieManager.getInstance().setCookie(str, "SBTK=");
            CookieManager.getInstance().setCookie(str, "WBID=");
        }
    }
}
