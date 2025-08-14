package com.pokerstars.mf.casinoraces;

import android.annotation.SuppressLint;
import androidx.fragment.app.Fragment;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.pokerstars.mf.MfConfigServiceDelegate;
import com.pokerstars.mf.MfDialogServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfLobbyServiceExt;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.MfStompServiceDelegate;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.n1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.o7;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.v1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x0;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRUserFlags;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.UserInfo;
import com.urbanairship.json.matchers.VersionMatcher;
import hf.u0;
import java.io.IOException;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jf.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.t0;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import se.r0;
import we.p1;

public final class MfCasinoRacesProvider {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final MfCasinoRacesProvider f31049a = new MfCasinoRacesProvider();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f31050b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f31051c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static String f31052d = "";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Gson f31053e = new Gson();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final List<String> f31054f = new ArrayList();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static JsonArray f31055g = new JsonArray();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static List<mf.a> f31056h = r.j();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static JsonArray f31057i = new JsonArray();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static List<mf.a> f31058j = r.j();

    /* renamed from: k  reason: collision with root package name */
    private static long f31059k;

    /* renamed from: l  reason: collision with root package name */
    private static long f31060l;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final Map<String, List<mf.b>> f31061m = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static MfDialogServiceDelegate f31062n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public static t6 f31063o;

    /* renamed from: p  reason: collision with root package name */
    private static uj.b f31064p;

    /* renamed from: q  reason: collision with root package name */
    private static MfStompServiceDelegate f31065q;

    /* renamed from: r  reason: collision with root package name */
    private static t6 f31066r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private static final t6 f31067s = new t();
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private static final MfConfigServiceDelegate f31068t = new b();

    public static final class a implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f31069a;

        /* renamed from: com.pokerstars.mf.casinoraces.MfCasinoRacesProvider$a$a  reason: collision with other inner class name */
        public static final class C0482a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Function1<Boolean, Unit> f31070a;

            /* renamed from: com.pokerstars.mf.casinoraces.MfCasinoRacesProvider$a$a$a  reason: collision with other inner class name */
            static final class C0483a extends kotlin.jvm.internal.t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                public static final C0483a f31071l = new C0483a();

                C0483a() {
                    super(0);
                }

                @NotNull
                public final String invoke() {
                    String emojiValue = com.pokerstars.mf.e.SUCCESS.getEmojiValue();
                    return "INFO: RACES - T&Cs | /clbservice/races/acceptTerms setTermsAccepted : " + emojiValue;
                }
            }

            /* renamed from: com.pokerstars.mf.casinoraces.MfCasinoRacesProvider$a$a$b */
            static final class b extends kotlin.jvm.internal.t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ Error f31072l;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                b(Error error) {
                    super(0);
                    this.f31072l = error;
                }

                @NotNull
                public final String invoke() {
                    String emojiValue = com.pokerstars.mf.e.SUCCESS.getEmojiValue();
                    Error error = this.f31072l;
                    String message = error != null ? error.getMessage() : null;
                    return "FAIL: RACES - T&Cs | /clbservice/races/acceptTermssetTermsAccepted : " + emojiValue + " : " + message;
                }
            }

            C0482a(Function1<? super Boolean, Unit> function1) {
                this.f31070a = function1;
            }

            public void a(Object obj, Object obj2, Error error) {
                boolean z10;
                if (error == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                MfRAMService.R1().s6(Boolean.valueOf(z10));
                if (z10) {
                    Function1<Boolean, Unit> function1 = this.f31070a;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                    a3.v(a3.f30956a, this, com.pokerstars.mf.f.CASINO_RACES, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, C0483a.f31071l, 6, (Object) null);
                    return;
                }
                Function1<Boolean, Unit> function12 = this.f31070a;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
                a3.v(a3.f30956a, this, com.pokerstars.mf.f.CASINO_RACES, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(error), 6, (Object) null);
            }
        }

        a(Function1<? super Boolean, Unit> function1) {
            this.f31069a = function1;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null && t0.n(obj2)) {
                Map d10 = t0.d(obj2);
                d10.putAll(MfLobbyServiceExt.c());
                d10.put(VersionMatcher.ALTERNATE_VERSION_KEY, MfCasinoRacesProvider.f31052d);
                r0.Q(d10, new C0482a(this.f31069a));
            }
        }
    }

    static final class a0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Error f31073l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a0(Error error) {
            super(0);
            this.f31073l = error;
        }

        @NotNull
        public final String invoke() {
            Error error = this.f31073l;
            String str = null;
            Short valueOf = error != null ? Short.valueOf(error.getCode()) : null;
            Error error2 = this.f31073l;
            if (error2 != null) {
                str = error2.getMessage();
            }
            return "Cannot open a casino race - errorCode: " + valueOf + ", errorMessage: " + str;
        }
    }

    public static final class b extends MfConfigServiceDelegate {
        b() {
        }

        public void g() {
            MfCasinoRacesProvider.X();
        }
    }

    static final class b0 extends kotlin.jvm.internal.t implements Function1<zo.c, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final b0 f31074l = new b0();

        b0() {
            super(1);
        }

        public final void a(zo.c cVar) {
            MfCasinoRacesProvider.f31049a.e0(cVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((zo.c) obj);
            return Unit.f39065a;
        }
    }

    public static final class c implements a1 {
        c() {
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null && (obj2 instanceof JsonArray)) {
                MfCasinoRacesProvider mfCasinoRacesProvider = MfCasinoRacesProvider.f31049a;
                mfCasinoRacesProvider.E0((JsonArray) obj2);
                if (!mfCasinoRacesProvider.T().isEmpty()) {
                    mfCasinoRacesProvider.N0(mfCasinoRacesProvider.T());
                }
            }
        }
    }

    static final class c0 extends kotlin.jvm.internal.t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final c0 f31075l = new c0();

        c0() {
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

    public static final class d implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f31076a;

        d(a1 a1Var) {
            this.f31076a = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error != null || !(obj2 instanceof JsonObject)) {
                a1 a1Var = this.f31076a;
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
            this.f31076a.a((Object) null, linkedHashMap, (Error) null);
        }
    }

    static final class d0 extends kotlin.jvm.internal.t implements Function1<zo.c, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final d0 f31077l = new d0();

        d0() {
            super(1);
        }

        public final void a(zo.c cVar) {
            MfCasinoRacesProvider.f31049a.e0(cVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((zo.c) obj);
            return Unit.f39065a;
        }
    }

    public static final class e implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfRAMService f31078a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PYRWebTokenType f31079b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a1 f31080c;

        e(MfRAMService mfRAMService, PYRWebTokenType pYRWebTokenType, a1 a1Var) {
            this.f31078a = mfRAMService;
            this.f31079b = pYRWebTokenType;
            this.f31080c = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error != null || !this.f31078a.B3()) {
                a1 a1Var = this.f31080c;
                if (error != null) {
                    str = error.getErrStr();
                } else {
                    str = null;
                }
                a1Var.a((Object) null, (Object) null, new Error(-1, str));
                return;
            }
            this.f31080c.a((Object) null, this.f31078a.w1(this.f31079b), (Error) null);
        }
    }

    static final class e0 extends kotlin.jvm.internal.t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final e0 f31081l = new e0();

        e0() {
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

    public static final class f implements a1 {

        public static final class a implements a1 {
            a() {
            }

            public void a(Object obj, Object obj2, Error error) {
                if (error == null && (obj2 instanceof JsonArray)) {
                    MfCasinoRacesProvider.f31049a.H0((JsonArray) obj2);
                }
            }
        }

        f() {
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null && t0.n(obj2)) {
                Map d10 = t0.d(obj2);
                d10.putAll(MfLobbyServiceExt.c());
                r0.x0(d10, "{\"raceQuery\":[{\"status\":\"COMPLETED\",\"imageTags\":[\"icnSquare\",\"icnRace\", \"icnWide\"],\"size\":100},{\"status\":\"STARTED\",\"imageTags\":[\"icnSquare\",\"icnRace\", \"icnWide\"],\"size\":100},{\"status\":\"REGCLOSED\",\"imageTags\":[\"icnSquare\",\"icnRace\", \"icnWide\"],\"size\":100},{\"status\":\"REGOPEN\",\"imageTags\":[\"icnSquare\",\"icnRace\", \"icnWide\"],\"size\":100}]}", new a());
            }
        }
    }

    public static final class g extends MfStompServiceDelegate {
        g() {
        }

        public void b() {
            MfCasinoRacesProvider.f31049a.N();
        }

        public void c() {
            MfCasinoRacesProvider.f31049a.N();
        }

        public void d() {
            MfCasinoRacesProvider.f31054f.clear();
            MfCasinoRacesProvider mfCasinoRacesProvider = MfCasinoRacesProvider.f31049a;
            mfCasinoRacesProvider.K0();
            mfCasinoRacesProvider.z0(mfCasinoRacesProvider.U());
        }
    }

    public static final class h extends t6 {
        h() {
        }

        /* access modifiers changed from: private */
        public static final void e0() {
            x0.f31785c.e();
        }

        public void E() {
            MfCasinoRacesProvider mfCasinoRacesProvider = MfCasinoRacesProvider.f31049a;
            List x10 = mfCasinoRacesProvider.c0(MfCasinoRacesProvider.f31055g);
            ArrayList arrayList = new ArrayList();
            for (Object next : x10) {
                if (MfCasinoRacesProvider.f31049a.b0((mf.a) next)) {
                    arrayList.add(next);
                }
            }
            mfCasinoRacesProvider.D0(arrayList);
            f0.M.post(new lf.m());
            MfCasinoRacesProvider mfCasinoRacesProvider2 = MfCasinoRacesProvider.f31049a;
            if (!mfCasinoRacesProvider2.T().isEmpty()) {
                mfCasinoRacesProvider2.N0(mfCasinoRacesProvider2.T());
            }
        }
    }

    public static final class i extends TypeToken<List<mf.a>> {
        i() {
        }
    }

    static final class j extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31082l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(String str) {
            super(0);
            this.f31082l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f31082l;
            return "Casino Races " + str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
    }

    static final class k extends kotlin.jvm.internal.t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final k f31083l = new k();

        k() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            MfCasinoRacesProvider.f31049a.p0((Function0<Unit>) null);
        }
    }

    public static final class l extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ mf.a f31084a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f31085b;

        l(mf.a aVar, String str) {
            this.f31084a = aVar;
            this.f31085b = str;
        }

        public void E() {
            MfCasinoRacesProvider.i0(this.f31084a, this.f31085b);
            t6 q10 = MfCasinoRacesProvider.f31063o;
            if (q10 != null) {
                q10.b();
            }
            MfCasinoRacesProvider.f31063o = null;
        }
    }

    static final class m extends kotlin.jvm.internal.t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ mf.a f31086l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f31087m;

        static final class a extends kotlin.jvm.internal.t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ mf.a f31088l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f31089m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(mf.a aVar, String str) {
                super(0);
                this.f31088l = aVar;
                this.f31089m = str;
            }

            public final void invoke() {
                MfCasinoRacesProvider.f31049a.j0(this.f31088l, this.f31089m);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(mf.a aVar, String str) {
            super(1);
            this.f31086l = aVar;
            this.f31087m = str;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (z10) {
                MfCasinoRacesProvider mfCasinoRacesProvider = MfCasinoRacesProvider.f31049a;
                mfCasinoRacesProvider.C0(false);
                mfCasinoRacesProvider.p0(new a(this.f31086l, this.f31087m));
                return;
            }
            MfCasinoRacesProvider.f31049a.j0(this.f31086l, this.f31087m);
        }
    }

    static final class n extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ mf.a f31090l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(mf.a aVar) {
            super(0);
            this.f31090l = aVar;
        }

        @NotNull
        public final String invoke() {
            String c10 = this.f31090l.c();
            return "UGC - launch from deeplink with id " + c10;
        }
    }

    static final class o extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ mf.a f31091l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(mf.a aVar) {
            super(0);
            this.f31091l = aVar;
        }

        @NotNull
        public final String invoke() {
            String c10 = this.f31091l.c();
            return "UGC - launch single-game race with id " + c10;
        }
    }

    public static final class p implements a.C0674a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ mf.a f31092a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f31093b;

        p(mf.a aVar, String str) {
            this.f31092a = aVar;
            this.f31093b = str;
        }

        public void a() {
            a.C0674a.C0675a.a(this);
        }

        public void onCompleted() {
            MfCasinoRacesProvider.f31049a.g0(this.f31092a, this.f31093b);
        }
    }

    public static final class q implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o3 f31094a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f31095b;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o3 f31096a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Map<String, String> f31097b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f31098c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ Error f31099d;

            a(o3 o3Var, Map<String, String> map, String str, Error error) {
                this.f31096a = o3Var;
                this.f31097b = map;
                this.f31098c = str;
                this.f31099d = error;
            }

            public void a(Object obj, Object obj2, Error error) {
                JsonObject jsonObject;
                boolean z10;
                if (error != null || !(obj2 instanceof JsonObject)) {
                    MfCasinoRacesProvider mfCasinoRacesProvider = MfCasinoRacesProvider.f31049a;
                    mfCasinoRacesProvider.C0(false);
                    mfCasinoRacesProvider.J0(this.f31099d);
                } else if (this.f31096a != null) {
                    JsonElement jsonElement = (JsonElement) obj2;
                    JsonArray n10 = w1.n(jsonElement, "data");
                    if (n10.size() > 0) {
                        jsonObject = w1.L(w1.i(n10));
                    } else {
                        jsonObject = w1.u(jsonElement, "data");
                    }
                    JsonArray n11 = w1.n(jsonObject, "liveT");
                    JsonArray n12 = w1.n(jsonObject, "intGms");
                    if (n11.size() == 0 && n12.size() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    n1 n1Var = new n1(this.f31096a, "internal.races-widget.interrupted");
                    if (!z10) {
                        MfCasinoRacesProvider.f31049a.C0(false);
                        r0.y1(n1Var);
                        return;
                    }
                    this.f31097b.put("raceId", this.f31098c);
                    this.f31097b.put("gType", String.valueOf(this.f31096a.k()));
                    this.f31097b.put("vType", String.valueOf(this.f31096a.H()));
                    this.f31097b.put("ttId", String.valueOf(this.f31096a.D()));
                    this.f31097b.put("imageTags", "[\"icnSquare\",\"icnRace\", \"icnWide\"]");
                    r0.B1(n1Var, this.f31097b);
                }
            }
        }

        q(o3 o3Var, String str) {
            this.f31094a = o3Var;
            this.f31095b = str;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null && t0.n(obj2)) {
                Map d10 = t0.d(obj2);
                d10.putAll(MfLobbyServiceExt.c());
                r0.J1(d10, new a(this.f31094a, d10, this.f31095b, error));
            }
        }
    }

    static final class r extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31100l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(String str) {
            super(0);
            this.f31100l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f31100l;
            return "UGC - launch race with selected game (From deeplink or multirace) with id " + str;
        }
    }

    public static final class s extends MfDialogServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f31101a;

        static final class a extends kotlin.jvm.internal.t implements Function1<Boolean, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f31102l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Function0<Unit> function0) {
                super(1);
                this.f31102l = function0;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return Unit.f39065a;
            }

            public final void invoke(boolean z10) {
                Function0<Unit> function0;
                if (z10 && (function0 = this.f31102l) != null) {
                    function0.invoke();
                }
            }
        }

        s(Function0<Unit> function0) {
            this.f31101a = function0;
        }

        public void c(int i10, @NotNull String str) {
            if (i10 == 102) {
                if (!Intrinsics.a(str, "EVENT_DIALOG_RESUMED")) {
                    MfDialogServiceDelegate o10 = MfCasinoRacesProvider.f31062n;
                    if (o10 != null) {
                        o10.b();
                    }
                    MfCasinoRacesProvider.f31062n = null;
                }
                if (Intrinsics.a(str, "EVENT_LEAVE_ACCEPTED")) {
                    MfCasinoRacesProvider.f31049a.m(new a(this.f31101a));
                }
            }
        }
    }

    public static final class t extends t6 {
        t() {
        }

        public void H(@NotNull String str) {
            if (f0.A0().w0() == 0) {
                MfCasinoRacesProvider.f31049a.x0();
            }
        }

        public void J() {
            MfCasinoRacesProvider.f31049a.x0();
        }
    }

    public static final class u implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ mf.a f31103a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f31104b;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ mf.a f31105a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f31106b;

            a(mf.a aVar, String str) {
                this.f31105a = aVar;
                this.f31106b = str;
            }

            public void a(Object obj, Object obj2, Error error) {
                if (error != null || !(obj2 instanceof mf.a)) {
                    MfCasinoRacesProvider mfCasinoRacesProvider = MfCasinoRacesProvider.f31049a;
                    mfCasinoRacesProvider.C0(false);
                    mfCasinoRacesProvider.J0(error);
                    return;
                }
                MfCasinoRacesProvider mfCasinoRacesProvider2 = MfCasinoRacesProvider.f31049a;
                String g10 = ((mf.a) obj2).g();
                mfCasinoRacesProvider2.d0("Registered for race: " + g10);
                mfCasinoRacesProvider2.W();
                if (this.f31105a.x()) {
                    mfCasinoRacesProvider2.l0(this.f31105a, this.f31106b);
                } else {
                    mfCasinoRacesProvider2.C0(false);
                }
            }
        }

        u(mf.a aVar, String str) {
            this.f31103a = aVar;
            this.f31104b = str;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null && t0.n(obj2)) {
                Map d10 = t0.d(obj2);
                d10.putAll(MfLobbyServiceExt.c());
                d10.put("raceId", this.f31103a.c());
                r0.I0(d10, new a(this.f31103a, this.f31104b));
            }
        }
    }

    public static final class v implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f31107a;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f31108a;

            a(String str) {
                this.f31108a = str;
            }

            /* access modifiers changed from: private */
            public static final void c(String str) {
                x0.f31785c.d(str);
            }

            public void a(Object obj, Object obj2, Error error) {
                if (error == null && (obj2 instanceof List)) {
                    MfCasinoRacesProvider.f31061m.put(this.f31108a, (List) obj2);
                    f0.M.post(new lf.n(this.f31108a));
                }
            }
        }

        v(String str) {
            this.f31107a = str;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null && t0.n(obj2)) {
                Map d10 = t0.d(obj2);
                d10.putAll(MfLobbyServiceExt.c());
                d10.put("raceId", this.f31107a);
                r0.v0(d10, new a(this.f31107a));
            }
        }
    }

    static final class w extends kotlin.jvm.internal.t implements Function1<Long, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final w f31109l = new w();

        w() {
            super(1);
        }

        public final void a(Long l10) {
            MfCasinoRacesProvider mfCasinoRacesProvider = MfCasinoRacesProvider.f31049a;
            mfCasinoRacesProvider.d0("Auto refresh " + l10);
            MfCasinoRacesProvider.w0(mfCasinoRacesProvider, false, false, 3, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Long) obj);
            return Unit.f39065a;
        }
    }

    /* synthetic */ class x extends kotlin.jvm.internal.p implements Function1<Throwable, Unit> {
        x(Object obj) {
            super(1, obj, d1.class, "logException", "logException(Ljava/lang/Throwable;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            j((Throwable) obj);
            return Unit.f39065a;
        }

        public final void j(Throwable th2) {
            d1.f(th2);
        }
    }

    static final class y extends kotlin.jvm.internal.t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final y f31110l = new y();

        y() {
            super(1);
        }

        public final void b(Throwable th2) {
            if (th2 instanceof vj.f) {
                th2 = th2.getCause();
            }
            if ((th2 instanceof IOException) || (th2 instanceof InterruptedException)) {
                return;
            }
            if ((th2 instanceof NullPointerException) || (th2 instanceof IllegalArgumentException)) {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = Thread.currentThread().getUncaughtExceptionHandler();
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th2);
                }
            } else if (th2 instanceof IllegalStateException) {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = Thread.currentThread().getUncaughtExceptionHandler();
                if (uncaughtExceptionHandler2 != null) {
                    uncaughtExceptionHandler2.uncaughtException(Thread.currentThread(), th2);
                }
            } else {
                d1.f(th2);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    public static final class z implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f31111a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f31112b;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Function1<Boolean, Unit> f31113a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f31114b;

            /* renamed from: com.pokerstars.mf.casinoraces.MfCasinoRacesProvider$z$a$a  reason: collision with other inner class name */
            static final class C0484a extends kotlin.jvm.internal.t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ i0 f31115l;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0484a(i0 i0Var) {
                    super(0);
                    this.f31115l = i0Var;
                }

                @NotNull
                public final String invoke() {
                    String p10 = a3.p(Boolean.valueOf(this.f31115l.f39142a));
                    return "WARN: RACES - T&Cs | player tncVersion inconsistency in payloads - middle-tier not working as expected | " + p10 + " doPrompt";
                }
            }

            static final class b extends kotlin.jvm.internal.t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ i0 f31116l;

                /* renamed from: m  reason: collision with root package name */
                final /* synthetic */ boolean f31117m;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                b(i0 i0Var, boolean z10) {
                    super(0);
                    this.f31116l = i0Var;
                    this.f31117m = z10;
                }

                @NotNull
                public final String invoke() {
                    String p10 = a3.p(Boolean.valueOf(this.f31116l.f39142a));
                    String p11 = a3.p(Boolean.valueOf(this.f31117m));
                    return "INFO: RACES - T&Cs | " + p10 + " doPrompt | " + p11 + " force";
                }
            }

            a(Function1<? super Boolean, Unit> function1, boolean z10) {
                this.f31113a = function1;
                this.f31114b = z10;
            }

            /* JADX WARNING: Removed duplicated region for block: B:15:0x0071  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void a(java.lang.Object r11, java.lang.Object r12, com.pokerstars.mpsrv.Error r13) {
                /*
                    r10 = this;
                    if (r13 != 0) goto L_0x00b7
                    kotlin.jvm.internal.i0 r11 = new kotlin.jvm.internal.i0
                    r11.<init>()
                    java.lang.String r13 = java.lang.String.valueOf(r12)
                    int r13 = r13.length()
                    r0 = 0
                    r1 = 1
                    if (r13 <= 0) goto L_0x0015
                    r13 = 1
                    goto L_0x0016
                L_0x0015:
                    r13 = 0
                L_0x0016:
                    r11.f39142a = r13
                    com.google.gson.Gson r13 = new com.google.gson.Gson
                    r13.<init>()
                    java.lang.String r12 = java.lang.String.valueOf(r12)
                    java.lang.Class<com.google.gson.JsonArray> r2 = com.google.gson.JsonArray.class
                    java.lang.Object r12 = r13.fromJson((java.lang.String) r12, r2)
                    com.google.gson.JsonArray r12 = (com.google.gson.JsonArray) r12
                    if (r12 == 0) goto L_0x006e
                    java.util.Iterator r12 = r12.iterator()
                L_0x002f:
                    boolean r13 = r12.hasNext()
                    if (r13 == 0) goto L_0x006e
                    java.lang.Object r13 = r12.next()
                    com.google.gson.JsonElement r13 = (com.google.gson.JsonElement) r13
                    com.google.gson.JsonObject r2 = r13.getAsJsonObject()
                    java.lang.String r3 = "key"
                    com.google.gson.JsonElement r2 = r2.get(r3)
                    java.lang.String r2 = com.pokerstars.mf.w1.N(r2)
                    java.lang.String r3 = "race_tc"
                    boolean r2 = kotlin.jvm.internal.Intrinsics.a(r3, r2)
                    if (r2 == 0) goto L_0x002f
                    com.google.gson.JsonObject r12 = r13.getAsJsonObject()
                    java.lang.String r13 = "value"
                    com.google.gson.JsonElement r12 = r12.get(r13)
                    java.lang.String r13 = com.pokerstars.mf.casinoraces.MfCasinoRacesProvider.f31052d
                    java.lang.String r2 = "1"
                    java.lang.String r12 = com.pokerstars.mf.w1.O(r12, r2)
                    boolean r12 = kotlin.jvm.internal.Intrinsics.a(r13, r12)
                    r12 = r12 ^ r1
                    r11.f39142a = r12
                    r12 = 1
                    goto L_0x006f
                L_0x006e:
                    r12 = 0
                L_0x006f:
                    if (r12 != 0) goto L_0x0084
                    com.pokerstars.mf.a3 r2 = com.pokerstars.mf.a3.f30956a
                    com.pokerstars.mf.f r4 = com.pokerstars.mf.f.CASINO_RACES
                    r5 = 0
                    r6 = 0
                    com.pokerstars.mf.casinoraces.MfCasinoRacesProvider$z$a$a r7 = new com.pokerstars.mf.casinoraces.MfCasinoRacesProvider$z$a$a
                    r7.<init>(r11)
                    r8 = 6
                    r9 = 0
                    r3 = r10
                    com.pokerstars.mf.a3.R(r2, r3, r4, r5, r6, r7, r8, r9)
                    r11.f39142a = r1
                L_0x0084:
                    com.pokerstars.mf.MfRAMService r12 = com.pokerstars.mf.MfRAMService.R1()
                    boolean r13 = r11.f39142a
                    r13 = r13 ^ r1
                    java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
                    r12.s6(r13)
                    com.pokerstars.mf.a3 r2 = com.pokerstars.mf.a3.f30956a
                    com.pokerstars.mf.f r4 = com.pokerstars.mf.f.CASINO_RACES
                    r5 = 0
                    r6 = 0
                    com.pokerstars.mf.casinoraces.MfCasinoRacesProvider$z$a$b r7 = new com.pokerstars.mf.casinoraces.MfCasinoRacesProvider$z$a$b
                    boolean r12 = r10.f31114b
                    r7.<init>(r11, r12)
                    r8 = 6
                    r9 = 0
                    r3 = r10
                    com.pokerstars.mf.a3.v(r2, r3, r4, r5, r6, r7, r8, r9)
                    kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r12 = r10.f31113a
                    boolean r11 = r11.f39142a
                    if (r11 != 0) goto L_0x00af
                    boolean r11 = r10.f31114b
                    if (r11 == 0) goto L_0x00b0
                L_0x00af:
                    r0 = 1
                L_0x00b0:
                    java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
                    r12.invoke(r11)
                L_0x00b7:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.casinoraces.MfCasinoRacesProvider.z.a.a(java.lang.Object, java.lang.Object, com.pokerstars.mpsrv.Error):void");
            }
        }

        z(Function1<? super Boolean, Unit> function1, boolean z10) {
            this.f31111a = function1;
            this.f31112b = z10;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null && t0.n(obj2)) {
                Map d10 = t0.d(obj2);
                d10.putAll(MfLobbyServiceExt.c());
                r0.u0(d10, new a(this.f31111a, this.f31112b));
            }
        }
    }

    private MfCasinoRacesProvider() {
    }

    /* access modifiers changed from: private */
    public static final void A0(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B0(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void E0(JsonArray jsonArray) {
        f31055g = jsonArray;
        List<mf.a> c02 = c0(jsonArray);
        ArrayList arrayList = new ArrayList();
        for (T next : c02) {
            if (f31049a.b0((mf.a) next)) {
                arrayList.add(next);
            }
        }
        f31056h = arrayList;
        f0.M.post(new lf.d());
    }

    private final void F0() {
        nk.a.w(new lf.a(y.f31110l));
    }

    /* access modifiers changed from: private */
    public static final void G0(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void H0(JsonArray jsonArray) {
        f31057i = jsonArray;
        List<mf.a> c02 = c0(jsonArray);
        ArrayList arrayList = new ArrayList();
        for (T next : c02) {
            if (f31049a.b0((mf.a) next)) {
                arrayList.add(next);
            }
        }
        f31058j = arrayList;
        f0.M.post(new lf.g());
    }

    private final void I0(boolean z10, Function1<? super Boolean, Unit> function1) {
        boolean z11;
        if (!MfRAMService.R1().B3() || !p1.u(f31052d)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z10 && !z11) {
            function1.invoke(Boolean.FALSE);
        } else if (z11) {
            P(new z(function1, z10));
        } else {
            function1.invoke(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public final void J0(Error error) {
        Integer num;
        String str;
        Error error2 = error;
        a3.k(a3.f30956a, this, com.pokerstars.mf.f.CASINO_RACES, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a0(error2), 6, (Object) null);
        if (error2 != null) {
            num = Integer.valueOf(error.getCode());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 45) {
            str = "TXTWCL_WeXre_sorryX_the_race_you_sele_ELL";
        } else {
            str = "TXTCLI_Your_request_could_not_be_comp_ELL_1";
        }
        we.h.j(z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), g3.m(), true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
    }

    /* access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void K0() {
        rj.e<zo.c> L;
        d0("Subscribe for: /user/queue/messages");
        yo.u o10 = o7.f31497a.o();
        if (o10 != null && (L = o10.L("/user/queue/messages")) != null) {
            L.o(new lf.k(b0.f31074l), new lf.l(c0.f31075l));
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M0(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void N() {
        uj.b bVar;
        uj.b bVar2 = f31064p;
        boolean z10 = true;
        if (bVar2 == null || !bVar2.isDisposed()) {
            z10 = false;
        }
        if (!z10 && (bVar = f31064p) != null) {
            bVar.dispose();
        }
    }

    /* access modifiers changed from: private */
    public final void N0(List<mf.a> list) {
        rj.e<zo.c> L;
        rj.e<zo.c> s10;
        rj.e<zo.c> f10;
        for (mf.a aVar : list) {
            if (!aVar.s() || !k1.RACES_COMPLETED_SUBSCRIPTIONS.off()) {
                String c10 = aVar.c();
                List<String> list2 = f31054f;
                if (!list2.contains(c10)) {
                    String str = "/topic/race." + c10;
                    f31049a.d0("- .subscribe - " + str);
                    list2.add(c10);
                    yo.u o10 = o7.f31497a.o();
                    if (!(o10 == null || (L = o10.L(str)) == null || (s10 = L.s(ok.a.b())) == null || (f10 = s10.f(ok.a.a())) == null)) {
                        f10.o(new lf.e(d0.f31077l), new lf.f(e0.f31081l));
                    }
                }
            }
        }
    }

    private final void O() {
        r0.b0(MfLobbyServiceExt.c(), "{\"raceQuery\":[{\"status\":\"COMPLETED\",\"imageTags\":[\"icnSquare\",\"icnRace\", \"icnWide\"],\"size\":100},{\"status\":\"STARTED\",\"imageTags\":[\"icnSquare\",\"icnRace\", \"icnWide\"],\"size\":100},{\"status\":\"REGCLOSED\",\"imageTags\":[\"icnSquare\",\"icnRace\", \"icnWide\"],\"size\":100},{\"status\":\"REGOPEN\",\"imageTags\":[\"icnSquare\",\"icnRace\", \"icnWide\"],\"size\":100}]}", new c());
    }

    /* access modifiers changed from: private */
    public static final void O0(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    private final void P(a1 a1Var) {
        if (MfRAMService.R1().B3()) {
            Q(new d(a1Var));
        } else {
            a1Var.a((Object) null, (Object) null, new Error(-1, "Not logged in!"));
        }
    }

    /* access modifiers changed from: private */
    public static final void P0(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    private final void Q(a1 a1Var) {
        MfRAMService R1 = MfRAMService.R1();
        PYRWebTokenType pYRWebTokenType = PYRWebTokenType.PYRT_RationalWebServices;
        if (R1.B3()) {
            MfRAMService.R1().v1(pYRWebTokenType, true, new e(R1, pYRWebTokenType, a1Var));
        } else {
            a1Var.a((Object) null, (Object) null, new Error(-1, "Not logged in!"));
        }
    }

    public static final String R(@NotNull String str) {
        T t10;
        o3 j10;
        Iterator<T> it = f31056h.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((mf.a) t10).c(), str)) {
                break;
            }
        }
        mf.a aVar = (mf.a) t10;
        if (aVar == null || (j10 = aVar.j()) == null) {
            return null;
        }
        return j10.E();
    }

    private final List<mf.a> S(List<mf.a> list, String str, String str2) {
        T t10;
        T t11;
        List<mf.a> V0 = z.V0(list);
        Iterator<T> it = V0.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((mf.a) t10).c(), str)) {
                break;
            }
        }
        mf.a aVar = (mf.a) t10;
        if (aVar != null) {
            ObjectMapper objectMapper = new ObjectMapper();
            Gson gson = f31053e;
            String json = gson.toJson((Object) aVar);
            JsonNode h10 = objectMapper.h(str2);
            JsonNode h11 = objectMapper.h(json);
            u6.d.a(h10, h11);
            mf.a aVar2 = (mf.a) gson.fromJson(h11.toString(), mf.a.class);
            Iterator<T> it2 = V0.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    t11 = null;
                    break;
                }
                t11 = it2.next();
                if (Intrinsics.a(((mf.a) t11).c(), str)) {
                    break;
                }
            }
            int i10 = (mf.a) t11;
            if (i10 == null) {
                i10 = -1;
            }
            int m02 = z.m0(V0, i10);
            if (m02 != -1) {
                V0.set(m02, aVar2);
                return V0;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final long U() {
        JsonObject t02 = MfLobbyService.n1().t0();
        if (we.j.e(t02)) {
            JsonObject u10 = w1.u(t02, "casino_races");
            if (we.j.e(u10)) {
                return Math.max(30000, Long.parseLong(p1.E(w1.z(u10, "interval"), "10")) * 1000);
            }
        }
        return 30000;
    }

    /* access modifiers changed from: private */
    public final void W() {
        P(new f());
    }

    public static final void X() {
        f31050b = false;
        if (MfRAMService.R1().e3() && !f31051c && f0.A0().w0() == 0) {
            MfCasinoRacesProvider mfCasinoRacesProvider = f31049a;
            mfCasinoRacesProvider.F0();
            f31051c = true;
            w0(mfCasinoRacesProvider, false, false, 3, (Object) null);
            f31065q = new g();
            f31066r = new h();
        }
    }

    /* access modifiers changed from: private */
    public static final void _set_racesJsonStr_$lambda$1() {
        x0.f31785c.e();
    }

    /* access modifiers changed from: private */
    public static final void _set_userRacesJsonStr_$lambda$3() {
        x0.f31785c.e();
    }

    private final boolean a0() {
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        boolean z13 = true;
        boolean c10 = v1.c("ng_promotional-rules-es", true);
        boolean M4 = MfRAMService.R1().M4();
        boolean n32 = MfRAMService.R1().n3();
        if ((!tf.q.f39874p0.c().d0() || !c10) && !M4) {
            return true;
        }
        if (M4 || n32) {
            we.h.m(z2.r("TXTWCL_WeXre_sorryX_your_account_is_n_ELL", l1.c(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null) + ("\n\n" + z2.r("TXTMOB_View_the_Xa_hrefXXprm_casino_r_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)), false, (Runnable) null, (List) null, 12, (Object) null);
            return false;
        }
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            z10 = F2.getIsAgeVerified();
        } else {
            z10 = false;
        }
        String str2 = "\n\n" + z2.r("TXTMOB_Click_Xa_hrefXXprm_casino_prom_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        UserInfo F22 = MfRAMService.R1().F2();
        if (F22 != null) {
            z11 = F22.hasUserFlag(PYRUserFlags.PYRFLG_VerifiedForMarketing);
        } else {
            z11 = false;
        }
        if (!z11 || !z10) {
            str = z2.r("TXTWCL_WeXre_sorryX_you_canXt_partici_ELL", "30", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            z12 = false;
        } else {
            str = "";
            z12 = true;
        }
        if (str.length() <= 0) {
            z13 = false;
        }
        if (z13) {
            we.h.m(str + str2, false, (Runnable) null, (List) null, 12, (Object) null);
        }
        return z12;
    }

    /* access modifiers changed from: private */
    public final boolean b0(mf.a aVar) {
        String str;
        o3 j10 = aVar.j();
        if (j10 != null) {
            str = j10.E();
        } else {
            str = null;
        }
        if (str == null || s1.p(str) == null) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final List<mf.a> c0(JsonArray jsonArray) {
        String n10;
        List<mf.a> list = (List) f31053e.fromJson((JsonElement) jsonArray, new i().getType());
        if (list == null) {
            list = new ArrayList<>();
        }
        for (mf.a next : list) {
            if ((!next.r() || !next.s()) && (n10 = next.n()) != null && p1.u(n10) && !Intrinsics.a(SessionDescription.SUPPORTED_SDP_VERSION, n10)) {
                f31052d = n10;
            }
            List list2 = f31061m.get(next.c());
            if (list2 != null) {
                next.y(list2);
            }
        }
        return list;
    }

    /* access modifiers changed from: private */
    public final void d0(String str) {
        a3.f(a3.f30956a, this, com.pokerstars.mf.f.STMP, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new j(str), 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void e0(zo.c cVar) {
        String b10 = cVar.b(FirebaseAnalytics.Param.DESTINATION);
        d0("Message received: \n-> type: " + b10 + " , \n-> message: " + cVar);
        boolean z10 = true;
        if (b10 == null || !r.R(b10, "/topic/race.", false, 2, (Object) null)) {
            z10 = false;
        }
        if (z10) {
            q0(cVar);
        } else if (Intrinsics.a(b10, "generic.status")) {
            String b11 = cVar.b("status-code");
            String d10 = cVar.d();
            d0("Received: " + b11 + " for destination: " + b10 + ", payload: " + d10);
        } else if (Intrinsics.a(b10, "casino.races.join.reply")) {
            d0("Join Game success");
        } else {
            d0("Unknown reply message " + b10 + " received - Fix Your Code!");
        }
    }

    public static /* synthetic */ void h0(MfCasinoRacesProvider mfCasinoRacesProvider, mf.a aVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        mfCasinoRacesProvider.g0(aVar, str);
    }

    /* access modifiers changed from: private */
    public static final void i0(mf.a aVar, String str) {
        if (MfRAMService.R1().B3()) {
            MfCasinoRacesProvider mfCasinoRacesProvider = f31049a;
            if (mfCasinoRacesProvider.a0()) {
                mfCasinoRacesProvider.I0(false, new m(aVar, str));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void j0(mf.a aVar, String str) {
        boolean z10;
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            z10 = F2.getIsRealMoneyOk();
        } else {
            z10 = false;
        }
        if (!z10) {
            f31050b = false;
            hf.i.H(new lf.h());
        } else if (!aVar.x() || !aVar.w()) {
            t0(aVar, str);
        } else {
            l0(aVar, str);
        }
    }

    /* access modifiers changed from: private */
    public static final void k0() {
        hf.i.j().g((Fragment) null, u0.I("sn.rmf"));
    }

    /* access modifiers changed from: private */
    public final void l0(mf.a aVar, String str) {
        if (str != null) {
            f31050b = false;
            a3.v(a3.f30956a, this, com.pokerstars.mf.f.CASINO_RACES, (com.pokerstars.mf.e) null, new com.pokerstars.mf.f[]{com.pokerstars.mf.f.DEEP_LINKS, com.pokerstars.mf.f.UGC}, new n(aVar), 2, (Object) null);
            o0(aVar.c(), str);
            return;
        }
        List<o3> b10 = aVar.b();
        if (b10.size() > 1) {
            JsonObject I = u0.I("sn.races-select-game");
            I.addProperty("raceID", aVar.c());
            hf.i.j().g((Fragment) null, I);
            f31050b = false;
        } else if (b10.size() == 1) {
            a3.v(a3.f30956a, this, com.pokerstars.mf.f.CASINO_RACES, (com.pokerstars.mf.e) null, new com.pokerstars.mf.f[]{com.pokerstars.mf.f.UGC}, new o(aVar), 2, (Object) null);
            n0(aVar.c(), b10.get(0));
        }
    }

    public static final void m0(@NotNull String str, @NotNull String str2) {
        T t10;
        Iterator<T> it = f31056h.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((mf.a) t10).c(), str)) {
                break;
            }
        }
        mf.a aVar = (mf.a) t10;
        if (aVar == null) {
            return;
        }
        if (MfRAMService.R1().B3()) {
            f31049a.g0(aVar, str2);
            return;
        }
        jf.l.f38944o.a().Q(true, new p(aVar, str2));
    }

    private final void n0(String str, o3 o3Var) {
        P(new q(o3Var, str));
    }

    public static final void o0(@NotNull String str, @NotNull String str2) {
        T t10;
        T t11;
        T t12;
        List<o3> b10;
        List<o3> b11;
        T t13;
        Iterator<T> it = f31056h.iterator();
        while (true) {
            t10 = null;
            if (!it.hasNext()) {
                t11 = null;
                break;
            }
            t11 = it.next();
            if (Intrinsics.a(((mf.a) t11).c(), str)) {
                break;
            }
        }
        mf.a aVar = (mf.a) t11;
        if (aVar == null || (b11 = aVar.b()) == null) {
            t12 = null;
        } else {
            Iterator<T> it2 = b11.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    t13 = null;
                    break;
                }
                t13 = it2.next();
                if (Intrinsics.a(((o3) t13).E(), str2)) {
                    break;
                }
            }
            t12 = (o3) t13;
        }
        a3.v(a3.f30956a, f31049a, com.pokerstars.mf.f.UGC, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new r(str), 6, (Object) null);
        if (t12 == null) {
            String R = R(str);
            if (!(aVar == null || (b10 = aVar.b()) == null)) {
                Iterator<T> it3 = b10.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    T next = it3.next();
                    if (Intrinsics.a(((o3) next).E(), R)) {
                        t10 = next;
                        break;
                    }
                }
                t10 = (o3) t10;
            }
            t12 = t10;
        }
        if (aVar != null && t12 != null) {
            f31049a.n0(aVar.c(), t12);
        }
    }

    /* access modifiers changed from: private */
    public final void p0(Function0<Unit> function0) {
        f31062n = new s(function0);
        hf.i.j().g((Fragment) null, u0.I("sn.prompt-races-terms"));
    }

    private final void q0(zo.c cVar) {
        String str;
        T t10;
        String d10 = cVar.d();
        Iterator<T> it = cVar.f().iterator();
        while (true) {
            str = null;
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((zo.b) t10).a(), FirebaseAnalytics.Param.DESTINATION)) {
                break;
            }
        }
        zo.b bVar = (zo.b) t10;
        if (bVar != null) {
            str = bVar.b();
        }
        if (str != null) {
            String C0 = s.C0(str, "/topic/race.");
            MfCasinoRacesProvider mfCasinoRacesProvider = f31049a;
            List<mf.a> S = mfCasinoRacesProvider.S(f31056h, C0, d10);
            if (S != null) {
                f31056h = S;
                f0.M.post(new lf.i());
            }
            List<mf.a> S2 = mfCasinoRacesProvider.S(f31058j, C0, d10);
            if (S2 != null) {
                f31058j = S2;
                f0.M.post(new lf.j());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void r0() {
        x0.f31785c.e();
    }

    /* access modifiers changed from: private */
    public static final void s0() {
        x0.f31785c.e();
    }

    private final void t0(mf.a aVar, String str) {
        P(new u(aVar, str));
    }

    public static /* synthetic */ void w0(MfCasinoRacesProvider mfCasinoRacesProvider, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        mfCasinoRacesProvider.v0(z10, z11);
    }

    /* access modifiers changed from: private */
    public final void x0() {
        f31054f.clear();
        H0(new JsonArray());
    }

    private final void y0(String str) {
        P(new v(str));
    }

    /* access modifiers changed from: private */
    public final void z0(long j10) {
        N();
        f31064p = rj.j.n(j10, TimeUnit.MILLISECONDS).x(ok.a.b()).q(tj.a.a()).u(new lf.b(w.f31109l), new lf.c(new x(d1.f31121a)));
    }

    public final void C0(boolean z10) {
        f31050b = z10;
    }

    public final void D0(@NotNull List<mf.a> list) {
        f31056h = list;
    }

    public final void Q0(@NotNull String str) {
        if (MfRAMService.R1().B3()) {
            y0(str);
        }
    }

    @NotNull
    public final List<mf.a> T() {
        return f31056h;
    }

    @NotNull
    public final List<mf.a> V() {
        return f31058j;
    }

    public final boolean Y() {
        return f31050b;
    }

    public final boolean Z(@NotNull String str) {
        List<mf.a> list = f31058j;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (mf.a c10 : list) {
            if (Intrinsics.a(c10.c(), str)) {
                return true;
            }
        }
        return false;
    }

    public final void f0() {
        I0(true, k.f31083l);
    }

    public final void g0(@NotNull mf.a aVar, String str) {
        f31050b = aVar.x();
        if (t1.n()) {
            i0(aVar, str);
        } else {
            f31063o = new l(aVar, str);
        }
    }

    public final void m(Function1<? super Boolean, Unit> function1) {
        P(new a(function1));
    }

    public final void u0(boolean z10) {
        w0(this, z10, false, 2, (Object) null);
    }

    public final synchronized void v0(boolean z10, boolean z11) {
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = (long) 5000;
        if (f31059k + j10 < currentTimeMillis || z11) {
            f31059k = currentTimeMillis;
            O();
        }
        if (z10 && f31060l + j10 < currentTimeMillis && MfRAMService.R1().B3()) {
            f31060l = currentTimeMillis;
            W();
        }
        f31050b = false;
    }
}
