package com.pokerstars.mf;

import android.annotation.SuppressLint;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.UserInfo;
import com.urbanairship.util.Attributes;
import java.math.BigInteger;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.t0;
import ld.f0;
import le.d0;
import org.jetbrains.annotations.NotNull;
import se.r0;
import we.l0;
import we.p1;
import yo.u;

public final class h0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f31202a = new h0();

    /* renamed from: b  reason: collision with root package name */
    private static MfStompServiceDelegate f31203b;

    /* renamed from: c  reason: collision with root package name */
    private static t6 f31204c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Gson f31205d = new Gson();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static List<d0> f31206e = r.j();

    /* renamed from: f  reason: collision with root package name */
    private static JsonNode f31207f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final t6 f31208g = new h();

    public static final class a implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f31209a;

        a(a1 a1Var) {
            this.f31209a = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error != null || !(obj2 instanceof JsonObject)) {
                a1 a1Var = this.f31209a;
                if (error != null) {
                    str = error.getErrStr();
                } else {
                    str = null;
                }
                a1Var.a((Object) null, (Object) null, new Error(-1, str));
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JsonElement jsonElement = (JsonElement) obj2;
            linkedHashMap.put("u", p1.C(w1.z(jsonElement, "u")));
            linkedHashMap.put("token", p1.C(w1.z(jsonElement, "token")));
            linkedHashMap.put("signature", p1.C(w1.z(jsonElement, "signature")));
            this.f31209a.a((Object) null, linkedHashMap, (Error) null);
        }
    }

    public static final class b implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfRAMService f31210a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PYRWebTokenType f31211b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a1 f31212c;

        b(MfRAMService mfRAMService, PYRWebTokenType pYRWebTokenType, a1 a1Var) {
            this.f31210a = mfRAMService;
            this.f31211b = pYRWebTokenType;
            this.f31212c = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error != null || !this.f31210a.B3()) {
                a1 a1Var = this.f31212c;
                if (error != null) {
                    str = error.getErrStr();
                } else {
                    str = null;
                }
                a1Var.a((Object) null, (Object) null, new Error(-1, str));
                return;
            }
            this.f31212c.a((Object) null, this.f31210a.w1(this.f31211b), (Error) null);
        }
    }

    public static final class c implements a1 {

        public static final class a implements a1 {
            a() {
            }

            /* access modifiers changed from: private */
            public static final void c() {
                h0.f31202a.l();
            }

            public void a(Object obj, Object obj2, Error error) {
                if (error != null) {
                    f0.M.postDelayed(new i0(), 60000);
                }
            }
        }

        public static final class b implements a1 {
            b() {
            }

            /* access modifiers changed from: private */
            public static final void c() {
                h0.f31202a.l();
            }

            public void a(Object obj, Object obj2, Error error) {
                if (error != null) {
                    f0.M.postDelayed(new j0(), 60000);
                }
            }
        }

        c() {
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null && t0.n(obj2) && t0.n(obj2)) {
                Map map = (Map) obj2;
                map.putAll(h0.f31202a.i());
                if (MfRAMService.R1().Q4()) {
                    r0.a0(map, new a());
                } else {
                    r0.Z(map, new b());
                }
            }
        }
    }

    public static final class d extends MfStompServiceDelegate {
        d() {
        }

        public void d() {
            h0.f31202a.u();
        }
    }

    public static final class e extends t6 {
        e() {
        }

        public void Z() {
            super.Z();
            h0.f31202a.u();
        }
    }

    public static final class f extends TypeToken<Map<String, ? extends d0>> {
        f() {
        }
    }

    public static final class g extends TypeToken<d0> {
        g() {
        }
    }

    public static final class h extends t6 {
        h() {
        }

        public void J() {
            h0 h0Var = h0.f31202a;
            h0Var.s(r.j());
            h0Var.t((JsonNode) null);
        }
    }

    static final class i extends t implements Function1<zo.c, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final i f31213l = new i();

        i() {
            super(1);
        }

        public final void a(zo.c cVar) {
            h0.f31202a.p(cVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((zo.c) obj);
            return Unit.f39065a;
        }
    }

    static final class j extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final j f31214l = new j();

        j() {
            super(1);
        }

        public final void b(Throwable th2) {
            d1.f(th2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    private h0() {
    }

    private final void h(a1 a1Var) {
        if (MfRAMService.R1().B3()) {
            j(new a(a1Var));
        } else {
            a1Var.a((Object) null, (Object) null, new Error(-1, "Not logged in!"));
        }
    }

    private final void j(a1 a1Var) {
        MfRAMService R1 = MfRAMService.R1();
        PYRWebTokenType pYRWebTokenType = PYRWebTokenType.PYRT_RationalWebServices;
        if (R1.B3()) {
            MfRAMService.R1().v1(pYRWebTokenType, true, new b(R1, pYRWebTokenType, a1Var));
        } else {
            a1Var.a((Object) null, (Object) null, new Error(-1, "Not logged in!"));
        }
    }

    /* access modifiers changed from: private */
    public final void l() {
        h(new c());
    }

    public static final void m() {
        f31203b = new d();
        f31204c = new e();
    }

    /* access modifiers changed from: private */
    public final void p(zo.c cVar) {
        String str;
        List<d0> list;
        Collection values;
        String b10 = cVar.b(FirebaseAnalytics.Param.DESTINATION);
        boolean z10 = false;
        if (b10 != null && r.R(b10, "/topic/userbonus/snapshotupdate/", false, 2, (Object) null)) {
            z10 = true;
        }
        if (z10) {
            String d10 = cVar.d();
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode h10 = objectMapper.h(d10);
            if (MfRAMService.R1().Q4()) {
                JsonNode jsonNode = f31207f;
                if (jsonNode == null || (str = jsonNode.toString()) == null) {
                    str = new JsonObject().toString();
                }
                JsonNode h11 = objectMapper.h(str);
                u6.d.a(h10, h11);
                Map map = (Map) w1.m(h11.toString(), new f().getType());
                if (map == null || (values = map.values()) == null || (list = z.T0(values)) == null) {
                    list = r.j();
                }
                if (!Intrinsics.a(f31207f, h11)) {
                    f31207f = h11;
                    f31206e = list;
                    f0.M.post(new f0());
                    return;
                }
                return;
            }
            d0 d0Var = new d0("", new BigInteger(SessionDescription.SUPPORTED_SDP_VERSION), 0, d0.a.BONUS_COMPLETED, "", new BigInteger(SessionDescription.SUPPORTED_SDP_VERSION), 0, 0, (String) null, 256, (DefaultConstructorMarker) null);
            d0 d0Var2 = (d0) z.j0(f31206e);
            if (d0Var2 != null) {
                d0Var = d0Var2;
            }
            JsonNode h12 = objectMapper.h(f31205d.toJson((Object) d0Var));
            u6.d.a(h10, h12);
            d0 d0Var3 = (d0) w1.m(h12.toString(), new g().getType());
            if ((!Intrinsics.a(d0Var3, z.j0(f31206e))) && d0Var3 != null) {
                f31206e = q.e(d0Var3);
                f0.M.post(new g0());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void q() {
        k0.f31259c.d();
    }

    /* access modifiers changed from: private */
    public static final void r() {
        k0.f31259c.d();
    }

    /* access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void u() {
        String str;
        rj.e<zo.c> L;
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 == null || (str = F2.getWebId()) == null) {
            str = "";
        }
        if (MfRAMService.R1().a3()) {
            String str2 = "/topic/userbonus/snapshotupdate/" + str;
            u o10 = o7.f31497a.o();
            if (!(o10 == null || (L = o10.L(str2)) == null)) {
                L.o(new d0(i.f31213l), new e0(j.f31214l));
            }
            l();
        }
    }

    /* access modifiers changed from: private */
    public static final void v(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    @NotNull
    public final Map<String, String> i() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pathname", r0.t0());
        linkedHashMap.put("platform", "4");
        linkedHashMap.put("locale", f0.E0());
        linkedHashMap.put(CmcdHeadersFactory.STREAM_TYPE_LIVE, f0.E0());
        if (MfRAMService.R1().a7()) {
            str = "de";
        } else {
            str = MfRAMService.R1().M1().toLowerCase(Locale.ROOT);
        }
        linkedHashMap.put(Attributes.COUNTRY, str);
        linkedHashMap.put(CmcdHeadersFactory.STREAMING_FORMAT_HLS, String.valueOf(l0.a()));
        linkedHashMap.put("site", String.valueOf(Configuration.getSiteId().swigValue()));
        return linkedHashMap;
    }

    @NotNull
    public final List<d0> k() {
        return f31206e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r2 == r3) goto L_0x0020;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean n() {
        /*
            r5 = this;
            java.util.List<le.d0> r0 = f31206e
            r1 = 0
            java.lang.Object r0 = kotlin.collections.z.k0(r0, r1)
            le.d0 r0 = (le.d0) r0
            le.d0$a r2 = le.d0.a.BONUS_AVAILABLE_TO_PLAY
            r3 = 0
            if (r0 == 0) goto L_0x0013
            le.d0$a r4 = r0.f()
            goto L_0x0014
        L_0x0013:
            r4 = r3
        L_0x0014:
            if (r2 == r4) goto L_0x0020
            le.d0$a r2 = le.d0.a.BONUS_PLAYING
            if (r0 == 0) goto L_0x001e
            le.d0$a r3 = r0.f()
        L_0x001e:
            if (r2 != r3) goto L_0x0028
        L_0x0020:
            int r0 = r0.h()
            if (r0 <= 0) goto L_0x0028
            r0 = 1
            return r0
        L_0x0028:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.h0.n():boolean");
    }

    public final boolean o() {
        for (d0 next : f31206e) {
            if ((d0.a.BONUS_AVAILABLE_TO_PLAY == next.f() || d0.a.BONUS_PLAYING == next.f()) && next.e() > 0) {
                return true;
            }
        }
        return false;
    }

    public final void s(@NotNull List<d0> list) {
        f31206e = list;
    }

    public final void t(JsonNode jsonNode) {
        f31207f = jsonNode;
    }
}
