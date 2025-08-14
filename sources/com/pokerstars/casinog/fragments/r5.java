package com.pokerstars.casinog.fragments;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.lifecycle.m;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.fragments.e7;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfLobbyServiceExt;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f3;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.m1;
import com.pokerstars.mf.o1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.o9;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentVisualInterface;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRTimeZone;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.StarsRewardInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import ld.f0;
import le.p0;
import org.jetbrains.annotations.NotNull;
import se.r0;
import sk.r;
import tf.q;
import vf.k0;
import we.b2;
import we.g0;
import we.l0;
import we.n0;
import we.p1;

public final class r5 extends j5 implements e7, FragmentTagDelegate {
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    public static final a f24401f0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    public static final HashMap<String, b> f24402g0 = new HashMap<>();
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final String f24403h0 = w1.O(MfLobbyService.n1().t0().get("game_launch_scheme"), "pokerstarscasinouk");

    /* renamed from: i0  reason: collision with root package name */
    private static final String f24404i0 = r5.class.getSimpleName();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j0  reason: collision with root package name */
    public static final String f24405j0 = b2.a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k0  reason: collision with root package name */
    public static final String f24406k0 = b2.a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l0  reason: collision with root package name */
    public static final String f24407l0 = b2.a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m0  reason: collision with root package name */
    public static final String f24408m0 = b2.a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n0  reason: collision with root package name */
    public static final String f24409n0 = b2.a();
    @NotNull

    /* renamed from: o0  reason: collision with root package name */
    private static final String f24410o0 = b2.a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p0  reason: collision with root package name */
    public static final String f24411p0 = b2.a();
    private WebView T;
    /* access modifiers changed from: private */
    public o1 X;
    private boolean Y;
    /* access modifiers changed from: private */
    public boolean Z;
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public boolean f24412a0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void b(JsonObject jsonObject, JsonObject jsonObject2) {
            jsonObject.addProperty("wbid", p1.C(w1.z(jsonObject2, "u")));
            jsonObject.addProperty("sbtk", p1.C(w1.z(jsonObject2, "token")));
            jsonObject.addProperty("sbsg", p1.C(w1.z(jsonObject2, "signature")));
        }

        public final void c() {
            d().clear();
        }

        @NotNull
        public final HashMap<String, b> d() {
            return r5.f24402g0;
        }

        @NotNull
        public final r5 e(String str, m1 m1Var, @NotNull String str2, String str3) {
            o3 o3Var;
            FragmentDelegate.ScreenOrientation screenOrientation;
            String d10;
            if (m1Var == null || (d10 = m1Var.d()) == null) {
                o3Var = null;
            } else {
                o3Var = s1.p(d10);
            }
            boolean z10 = false;
            if (o3Var != null) {
                screenOrientation = l0.b(o3Var);
                FragmentDelegate.ScreenOrientation screenOrientation2 = FragmentDelegate.ScreenOrientation.LANDSCAPE;
                if (screenOrientation != screenOrientation2 && g0.F()) {
                    if (screenOrientation == FragmentDelegate.ScreenOrientation.PORTRAIT) {
                        z10 = true;
                    }
                    screenOrientation = k1.RESPONSIVE_TABLET_ORIENTATION.on() ? FragmentDelegate.ScreenOrientation.SENSOR : screenOrientation2;
                }
            } else {
                screenOrientation = FragmentDelegate.ScreenOrientation.LANDSCAPE;
            }
            r5 r5Var = new r5();
            Bundle bundle = new Bundle(5);
            bundle.putString(r5.f24405j0, p1.C(str));
            bundle.putString(r5.f24409n0, str2);
            bundle.putParcelable(r5.f24406k0, m1Var);
            bundle.putSerializable(r5.f24407l0, screenOrientation);
            bundle.putBoolean(r5.f24408m0, z10);
            bundle.putString(r5.f24411p0, str3);
            r5Var.setArguments(bundle);
            return r5Var;
        }
    }

    public final class b extends zd.g {

        /* renamed from: a  reason: collision with root package name */
        private m1 f24413a;

        /* renamed from: b  reason: collision with root package name */
        private int f24414b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f24415c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f24416d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f24417e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f24418f;

        /* renamed from: g  reason: collision with root package name */
        private MfCashierServiceDelegate f24419g;

        /* renamed from: h  reason: collision with root package name */
        private long f24420h;

        /* renamed from: i  reason: collision with root package name */
        private long f24421i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f24422j;

        /* renamed from: k  reason: collision with root package name */
        private String f24423k;

        /* renamed from: l  reason: collision with root package name */
        private JsonObject f24424l;
        /* access modifiers changed from: private */

        /* renamed from: m  reason: collision with root package name */
        public JsonObject f24425m;
        /* access modifiers changed from: private */

        /* renamed from: n  reason: collision with root package name */
        public JsonObject f24426n;

        /* renamed from: o  reason: collision with root package name */
        private String f24427o;

        /* renamed from: p  reason: collision with root package name */
        private int f24428p;
        /* access modifiers changed from: private */

        /* renamed from: q  reason: collision with root package name */
        public boolean f24429q;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f24431a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ JsonObject f24432b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ a1 f24433c;

            a(b bVar, JsonObject jsonObject, a1 a1Var) {
                this.f24431a = bVar;
                this.f24432b = jsonObject;
                this.f24433c = a1Var;
            }

            public void a(Object obj, Object obj2, Error error) {
                if (error == null && (obj2 instanceof JsonObject)) {
                    this.f24431a.f24426n = (JsonObject) obj2;
                    this.f24431a.f24425m = this.f24432b;
                    this.f24433c.a((Object) null, (Object) null, (Error) null);
                    if (!k1.FREE_SPINS_CLOSE_HANDLER.on()) {
                        boolean unused = this.f24431a.O();
                    }
                }
            }
        }

        /* renamed from: com.pokerstars.casinog.fragments.r5$b$b  reason: collision with other inner class name */
        public static final class C0348b extends MfCashierServiceDelegate {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f24434a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ r5 f24435b;

            C0348b(b bVar, r5 r5Var) {
                this.f24434a = bVar;
                this.f24435b = r5Var;
            }

            public void d(@NotNull BalanceInfo balanceInfo) {
                String d10;
                o3 p10;
                String d11;
                o3 p11;
                if (!this.f24434a.N()) {
                    long D = this.f24434a.D() - balanceInfo.getRealMoneyBalance();
                    this.f24434a.f0(balanceInfo.getRealMoneyBalance());
                    m1 z10 = this.f24434a.z();
                    if (z10 != null && (d11 = z10.d()) != null && (p11 = s1.p(d11)) != null) {
                        r5 r5Var = this.f24435b;
                        b bVar = this.f24434a;
                        if (D > 0) {
                            MfLobbyService.n1().Y(p11, D);
                            r5Var.f24412a0 = true;
                            bVar.M(p11, com.pokerstars.casinog.analytics.reporting.b.RealMoneySpins);
                        }
                        f3.f31155a.a(p11);
                        return;
                    }
                    return;
                }
                long C = this.f24434a.C() - balanceInfo.getPlayMoneyBalance();
                this.f24434a.e0(balanceInfo.getPlayMoneyBalance());
                m1 z11 = this.f24434a.z();
                if (z11 != null && (d10 = z11.d()) != null && (p10 = s1.p(d10)) != null) {
                    b bVar2 = this.f24434a;
                    if (C > 0) {
                        bVar2.M(p10, com.pokerstars.casinog.analytics.reporting.b.PlayMoneySpins);
                    }
                }
            }
        }

        static final class c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final c f24436l = new c();

            c() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "Mf - UGC - h2c_sendXCToken, requesting...";
            }
        }

        public static final class d implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f24437a;

            static final class a extends t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ JsonObject f24438l;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                a(JsonObject jsonObject) {
                    super(0);
                    this.f24438l = jsonObject;
                }

                @NotNull
                public final String invoke() {
                    JsonObject jsonObject = this.f24438l;
                    return "MF - UGC - h2c_sendXCToken submitting: " + jsonObject;
                }
            }

            d(b bVar) {
                this.f24437a = bVar;
            }

            /* access modifiers changed from: private */
            public static final void c(b bVar) {
                bVar.f24416d = bVar.f24416d - 1;
                int unused = bVar.f24416d;
                if (bVar.webView != null) {
                    bVar.H();
                }
            }

            public void a(Object obj, Object obj2, Error error) {
                String str;
                boolean z10;
                JsonObject w12 = MfRAMService.R1().w1(PYRWebTokenType.PYRT_RationalWebServices);
                boolean z11 = false;
                if (w12 != null) {
                    b bVar = this.f24437a;
                    if (error == null) {
                        JsonArray n10 = w1.n((JsonElement) obj2, "data");
                        if (n10.size() > 1) {
                            str = w1.N(n10.get(1));
                        } else {
                            str = null;
                        }
                        String C = p1.C(str);
                        if (C.length() > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.addProperty("msgId", "updateXcToken");
                            jsonObject.add("host", new JsonPrimitive((Number) Integer.valueOf(l0.a())));
                            jsonObject.addProperty("userId", p1.C(w1.z(w12, "u")));
                            jsonObject.addProperty("token", C);
                            a3.v(a3.f30956a, jsonObject, com.pokerstars.mf.f.UGC, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(jsonObject), 6, (Object) null);
                            r5.f24401f0.b(jsonObject, w12);
                            bVar.w(jsonObject);
                            z11 = true;
                        }
                    }
                }
                if (!z11) {
                    f0.M.postDelayed(new v5(this.f24437a), 1000);
                    return;
                }
                b bVar2 = this.f24437a;
                bVar2.f24416d = bVar2.f24416d - 1;
                int unused = bVar2.f24416d;
            }
        }

        static final class e extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ JsonObject f24439l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e(JsonObject jsonObject) {
                super(0);
                this.f24439l = jsonObject;
            }

            @NotNull
            public final String invoke() {
                JsonObject jsonObject = this.f24439l;
                return "Mf - UGC - h2c_startContainer : " + jsonObject;
            }
        }

        static final class f extends t implements Function1<MfAppHealthClient, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ com.pokerstars.casinog.analytics.reporting.b f24440l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ td.c f24441m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            f(com.pokerstars.casinog.analytics.reporting.b bVar, td.c cVar) {
                super(1);
                this.f24440l = bVar;
                this.f24441m = cVar;
            }

            public final void a(@NotNull MfAppHealthClient mfAppHealthClient) {
                mfAppHealthClient.B(this.f24440l, 1, this.f24441m);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MfAppHealthClient) obj);
                return Unit.f39065a;
            }
        }

        public static final class g implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ m1 f24442a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b f24443b;

            g(m1 m1Var, b bVar) {
                this.f24442a = m1Var;
                this.f24443b = bVar;
            }

            public void a(Object obj, Object obj2, Error error) {
                boolean z10;
                a1 a10 = this.f24442a.a();
                if (a10 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                we.j.g(z10, "Game launch callback is null!");
                if (error != null || a10 == null) {
                    this.f24443b.E(true);
                } else {
                    a10.a(obj, obj2, (Error) null);
                }
            }
        }

        static final class h extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ int f24444l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            h(int i10) {
                super(0);
                this.f24444l = i10;
            }

            @NotNull
            public final String invoke() {
                int i10 = this.f24444l;
                return "Mf - UGC - onUGCEvent_openBonusManager, invalid rollType: " + i10;
            }
        }

        public static final class i implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f24445a;

            i(b bVar) {
                this.f24445a = bVar;
            }

            public void a(Object obj, Object obj2, Error error) {
                this.f24445a.E(false);
            }
        }

        public static final class j implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f24446a;

            j(b bVar) {
                this.f24446a = bVar;
            }

            public void a(Object obj, Object obj2, Error error) {
                we.j.f(this.f24446a.O());
            }
        }

        static final class k extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f24447l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            k(b bVar) {
                super(0);
                this.f24447l = bVar;
            }

            public final void invoke() {
                if (!this.f24447l.f24429q) {
                    this.f24447l.f24429q = true;
                    ke.a.f26474a.a();
                }
            }
        }

        public b(String str) {
            super(str);
        }

        /* access modifiers changed from: private */
        public static final void F(b bVar, JsonObject jsonObject) {
            bVar.w(jsonObject);
        }

        /* access modifiers changed from: private */
        public final void H() {
            int i10 = this.f24416d;
            int i11 = i10 + 1;
            this.f24416d = i11;
            if (i10 == 0) {
                a3.v(a3.f30956a, this, com.pokerstars.mf.f.UGC, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, c.f24436l, 6, (Object) null);
                MfRAMService.R1().M6(new d(this));
                return;
            }
            this.f24416d = i11 - 1;
        }

        private final void I() {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("msgId", "setFocus");
            jsonObject.add("isOnFocus", new JsonPrimitive(Boolean.TRUE));
            w(jsonObject);
        }

        private final void J() {
            PYRTimeZone timeZone = MfRAMService.R1().w2().getTimeZone();
            if (PYRTimeZone.PYRTZ_Default == timeZone) {
                timeZone = q.f39874p0.c().q();
            }
            long serverTime = Configuration.getServerTime();
            long sessionStartTime = serverTime - Authentication.getSessionStartTime();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("msgId", "settingsInfo");
            JsonObject jsonObject2 = new JsonObject();
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, "PS/TimeZone");
            jsonObject3.addProperty("category", SessionDescription.SUPPORTED_SDP_VERSION);
            jsonObject3.addProperty("value", String.valueOf(timeZone.swigValue()));
            JsonObject jsonObject4 = new JsonObject();
            jsonObject4.addProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, "PS/ServerTime");
            jsonObject4.addProperty("category", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            jsonObject4.addProperty("value", String.valueOf(timeUnit.toMillis(serverTime)));
            JsonObject jsonObject5 = new JsonObject();
            jsonObject5.addProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, "PS/ElapseSinceLogin");
            jsonObject5.addProperty("category", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            jsonObject5.addProperty("value", String.valueOf(timeUnit.toMillis(sessionStartTime)));
            jsonObject2.add(RemoteConfigConstants.RequestFieldKey.TIME_ZONE, jsonObject3);
            jsonObject2.add("serverTime", jsonObject4);
            jsonObject2.add("elapseSinceLogin", jsonObject5);
            jsonObject.add("settings", jsonObject2);
            w(jsonObject);
        }

        private final void K() {
            m1 m1Var = this.f24413a;
            if (m1Var != null) {
                JsonObject e10 = m1Var.e();
                String i12 = MfRAMService.R1().i1(w1.z(e10, "cur"));
                JsonObject jsonObject = new JsonObject();
                if (p1.u(this.f24423k)) {
                    jsonObject.addProperty("fsbId", this.f24423k);
                    this.f24423k = null;
                } else {
                    jsonObject.addProperty("fsbId", String.valueOf(w1.w(e10, "fsbId", 0)));
                }
                jsonObject.addProperty("msgId", "launchGame");
                jsonObject.addProperty("openningMode", String.valueOf(m1Var.i()));
                jsonObject.addProperty("userId", p1.C(w1.z(m1Var.b(), "u")));
                jsonObject.addProperty("token", p1.C(w1.z(e10, "xtk")));
                jsonObject.add("hostId", new JsonPrimitive((Number) Integer.valueOf(l0.a())));
                jsonObject.addProperty("tableId", k0.C(e10));
                jsonObject.add("siteId", new JsonPrimitive((Number) Integer.valueOf(q.f39874p0.c().g0())));
                jsonObject.addProperty("tableName", m1Var.h());
                jsonObject.addProperty("requestSeat", "-1");
                jsonObject.addProperty("key", SessionDescription.SUPPORTED_SDP_VERSION);
                jsonObject.addProperty("tableTypeId", String.valueOf(w1.w(e10, "ttId", 0)));
                jsonObject.addProperty("maxSeats", String.valueOf(w1.w(e10, "maxS", 1)));
                if (MfRAMService.R1().a7()) {
                    jsonObject.addProperty("brand", "VS");
                } else {
                    jsonObject.addProperty("brand", l1.f());
                }
                if (e10 != null) {
                    jsonObject.add("playType", new JsonPrimitive((Number) Integer.valueOf(r0.s0(e10))));
                    jsonObject.addProperty("vendorId", String.valueOf(r0.y0(e10)));
                }
                jsonObject.addProperty("currency", i12);
                jsonObject.addProperty("cur", i12);
                jsonObject.add("technologies", new JsonPrimitive((Number) 2));
                JsonObject b10 = m1Var.b();
                if (b10 != null) {
                    r5.f24401f0.b(jsonObject, b10);
                }
                jsonObject.addProperty("sInst", w1.z(e10, "sInst"));
                jsonObject.addProperty("sAddr", w1.z(e10, "sAddr"));
                a3.v(a3.f30956a, this, com.pokerstars.mf.f.UGC, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(jsonObject), 6, (Object) null);
                w(jsonObject);
            }
        }

        private final void L() {
            JsonObject jsonObject = new JsonObject();
            boolean k10 = f4.k(f4.f31157e.a(), "mfprefs_sounds_on", false, 2, (Object) null);
            jsonObject.addProperty("msgId", "updateSettings");
            jsonObject.addProperty("soundEnabled", Boolean.valueOf(k10));
            jsonObject.addProperty("voiceEnabled", Boolean.valueOf(k10));
            jsonObject.addProperty("alertEnabled", Boolean.valueOf(k10));
            jsonObject.addProperty("animationSpeed", "NORMAL");
            w(jsonObject);
        }

        /* access modifiers changed from: private */
        public final void M(o3 o3Var, com.pokerstars.casinog.analytics.reporting.b bVar) {
            String str;
            String k10 = o3Var.o().k();
            if (k10 == null) {
                str = "";
            } else {
                str = k10;
            }
            long k11 = o3Var.k();
            long H = o3Var.H();
            String J = o3Var.J();
            String l10 = o3Var.l();
            if (l10 == null) {
                l10 = "";
            }
            MfAppHealthClient.f23736g.g(new f(bVar, new td.c(str, k11, H, J, l10, (Long) null, 32, (DefaultConstructorMarker) null)));
        }

        /* access modifiers changed from: private */
        public final boolean O() {
            JsonObject jsonObject;
            o3 p10;
            boolean z10 = false;
            if (!(this.f24425m == null || (jsonObject = this.f24426n) == null)) {
                m1 m1Var = this.f24413a;
                if (m1Var != null) {
                    JsonArray n10 = w1.n(jsonObject, "data");
                    if (n10.size() > 0) {
                        JsonObject L = w1.L(n10.get(0));
                        LinkedHashSet<String> y10 = s1.y(w1.M(L.get("gType"), 0), w1.M(L.get("vType"), 0));
                        m1Var.m(jsonObject);
                        if ((!y10.isEmpty()) && (p10 = s1.p(y10.iterator().next())) != null) {
                            m1Var.l(p10.I());
                            String k10 = p10.o().k();
                            if (k10 == null) {
                                k10 = "";
                            }
                            m1Var.p(k10);
                        }
                        m1Var.q();
                        E(true);
                        o9.n().x(m1Var, "", new g(m1Var, this));
                    }
                }
                z10 = true;
            }
            this.f24425m = null;
            this.f24426n = null;
            return z10;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: java.lang.String} */
        /* JADX WARNING: type inference failed for: r3v0 */
        /* JADX WARNING: type inference failed for: r3v2, types: [androidx.fragment.app.Fragment] */
        /* JADX WARNING: type inference failed for: r3v5 */
        /* JADX WARNING: type inference failed for: r3v6 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void P(com.google.gson.JsonObject r7) {
            /*
                r6 = this;
                boolean r0 = r6.f24422j
                if (r0 != 0) goto L_0x004c
                r0 = 1
                r6.f24422j = r0
                java.lang.String r1 = "errorId"
                r2 = 0
                int r7 = com.pokerstars.mf.w1.r(r7, r1, r2)
                com.pokerstars.mf.m1 r1 = r6.f24413a
                r3 = 0
                if (r1 == 0) goto L_0x0027
                java.lang.String r1 = r1.h()
                if (r1 == 0) goto L_0x0027
                com.pokerstars.mf.m r4 = com.pokerstars.mf.m.f31354a
                com.pokerstars.mpbba.impl.components.WebComponentVisualInterface r5 = r6.webComponentVisualInterface
                if (r5 == 0) goto L_0x0023
                androidx.fragment.app.Fragment r3 = r5.getFragment()
            L_0x0023:
                java.lang.String r3 = r4.f(r7, r1, r3)
            L_0x0027:
                sd.c r1 = sd.c.f28159a
                java.lang.String r7 = java.lang.String.valueOf(r7)
                java.lang.String r4 = ""
                java.lang.String r5 = "gameLaunch"
                r1.v(r7, r4, r5)
                if (r3 == 0) goto L_0x003e
                boolean r7 = kotlin.text.r.E(r3)
                if (r7 == 0) goto L_0x003d
                goto L_0x003e
            L_0x003d:
                r0 = 0
            L_0x003e:
                if (r0 != 0) goto L_0x004c
                android.os.Handler r7 = ld.f0.M
                com.pokerstars.casinog.fragments.t5 r0 = new com.pokerstars.casinog.fragments.t5
                r0.<init>(r3, r6)
                r1 = 100
                r7.postDelayed(r0, r1)
            L_0x004c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.r5.b.P(com.google.gson.JsonObject):void");
        }

        /* access modifiers changed from: private */
        public static final void Q(String str, b bVar) {
            we.h hVar = we.h.f28672a;
            we.h.j(str, (Fragment) null, true, new u5(bVar), (List) null, 0, (String) null, 112, (Object) null);
        }

        /* access modifiers changed from: private */
        public static final void R(b bVar) {
            bVar.E(true);
        }

        private final void T() {
            if (MfRAMService.R1().B3()) {
                nf.d.A("sn.playing.history", (JsonObject) null, 2, (Object) null);
            }
        }

        private final void U(JsonObject jsonObject) {
            String str;
            if (MfRAMService.R1().B3()) {
                int r10 = w1.r(jsonObject, "rollType", -1);
                if (r10 == 0) {
                    str = "sn.instant.bonus";
                } else if (r10 != 1) {
                    a3.k(a3.f30956a, this, com.pokerstars.mf.f.UGC, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new h(r10), 6, (Object) null);
                    str = null;
                } else {
                    str = "sn.instant.spins";
                }
                if (str != null) {
                    long r11 = (long) w1.r(jsonObject, "rollId", 0);
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty(hf.i.f38600c, (Number) Long.valueOf(r11));
                    nf.d.y(str, jsonObject2);
                }
            }
        }

        private final void V() {
            if (MfRAMService.R1().B3()) {
                nf.d.A("sn.deposit", (JsonObject) null, 2, (Object) null);
            }
        }

        private final void W() {
            if (MfRAMService.R1().B3()) {
                nf.d.A("sn.ice", (JsonObject) null, 2, (Object) null);
            }
        }

        /* JADX WARNING: type inference failed for: r0v3, types: [androidx.fragment.app.Fragment] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void Y(com.google.gson.JsonObject r4) {
            /*
                r3 = this;
                java.lang.String r0 = "notificationType"
                com.google.gson.JsonElement r4 = r4.get(r0)
                r0 = -1
                int r4 = com.pokerstars.mf.w1.K(r4, r0)
                r0 = 2
                r1 = 0
                if (r4 == r0) goto L_0x0036
                r0 = 10
                if (r4 == r0) goto L_0x001f
                r0 = 11
                if (r4 == r0) goto L_0x0018
                goto L_0x001d
            L_0x0018:
                uf.e r4 = uf.e.f40058a
                r4.i()
            L_0x001d:
                r4 = r1
                goto L_0x006c
            L_0x001f:
                boolean r4 = we.g0.D()
                if (r4 == 0) goto L_0x0028
                com.pokerstars.mf.y6$b r4 = com.pokerstars.mf.y6.b.MODAL
                goto L_0x002a
            L_0x0028:
                com.pokerstars.mf.y6$b r4 = com.pokerstars.mf.y6.b.DIALOG
            L_0x002a:
                java.lang.String r0 = "sn.menu-responsible-gaming"
                com.google.gson.JsonObject r4 = hf.u0.J(r0, r4)
                java.lang.String r0 = "sn.restrict-max-playing-time"
                hf.u0.F(r4, r0)
                goto L_0x006c
            L_0x0036:
                boolean r4 = we.g0.D()
                if (r4 == 0) goto L_0x003f
                com.pokerstars.mf.y6$b r4 = com.pokerstars.mf.y6.b.MODAL
                goto L_0x0041
            L_0x003f:
                com.pokerstars.mf.y6$b r4 = com.pokerstars.mf.y6.b.DIALOG
            L_0x0041:
                com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.LIVE_PERSON
                boolean r0 = r0.on()
                if (r0 == 0) goto L_0x0059
                boolean r0 = com.pokerstars.mpsrv.Authentication.isLoggedIn()
                if (r0 == 0) goto L_0x0052
                java.lang.String r0 = "sn.live_person_auth"
                goto L_0x0054
            L_0x0052:
                java.lang.String r0 = "sn.live_person"
            L_0x0054:
                com.google.gson.JsonObject r4 = hf.u0.J(r0, r4)
                goto L_0x006c
            L_0x0059:
                boolean r0 = com.pokerstars.mf.v1.j()
                if (r0 == 0) goto L_0x0066
                java.lang.String r0 = "sn.help-center"
                com.google.gson.JsonObject r4 = hf.u0.J(r0, r4)
                goto L_0x006c
            L_0x0066:
                java.lang.String r0 = "sn.faq"
                com.google.gson.JsonObject r4 = hf.u0.J(r0, r4)
            L_0x006c:
                if (r4 == 0) goto L_0x0080
                androidx.fragment.app.Fragment r0 = com.pokerstars.mf.g3.r()
                boolean r2 = r0 instanceof com.pokerstars.casinog.fragments.c7
                if (r2 == 0) goto L_0x0079
                r1 = r0
                com.pokerstars.casinog.fragments.c7 r1 = (com.pokerstars.casinog.fragments.c7) r1
            L_0x0079:
                hf.i r0 = hf.i.j()
                r0.g(r1, r4)
            L_0x0080:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.r5.b.Y(com.google.gson.JsonObject):void");
        }

        private final boolean g0(Uri uri) {
            return !Intrinsics.a(uri.getScheme(), "pokerstarscasinouk");
        }

        private final void v(JsonObject jsonObject, a1 a1Var) {
            JsonObject jsonObject2;
            if (we.j.e(jsonObject)) {
                long w10 = w1.w(jsonObject, "fsbId", 0);
                long w11 = w1.w(jsonObject, "tableTypeId", 0);
                String z10 = w1.z(jsonObject, "launchKey");
                m1 m1Var = this.f24413a;
                if (m1Var != null) {
                    jsonObject2 = m1Var.b();
                } else {
                    jsonObject2 = null;
                }
                Map<String, String> d02 = r0.d0(jsonObject2, w11, "ttId");
                d02.put("fsbId", String.valueOf(w10));
                if (p1.u(z10)) {
                    d02.put("launchKey", z10);
                }
                this.f24423k = String.valueOf(w10);
                r0.z1(d02, new a(this, jsonObject, a1Var));
            }
        }

        /* access modifiers changed from: private */
        public final void w(JsonObject jsonObject) {
            s0 s0Var = s0.f39155a;
            executeCommand(String.format("lb2gmPostMsg('%s')", Arrays.copyOf(new Object[]{w1.a(jsonObject)}, 1)));
        }

        public final boolean A() {
            return this.f24417e;
        }

        public final boolean B() {
            return this.f24418f;
        }

        public final long C() {
            return this.f24421i;
        }

        public final long D() {
            return this.f24420h;
        }

        public final void E(boolean z10) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("msgId", "closeGame");
            jsonObject.add("isForceClose", new JsonPrimitive(Boolean.valueOf(z10)));
            if (r5.this.Z) {
                w(jsonObject);
            } else {
                f0.M.postDelayed(new s5(this, jsonObject), 1550);
            }
            if (r5.this.f24412a0 && !N()) {
                MfLobbyService.n1().L2();
            }
        }

        public final void G() {
            String str;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("msgId", "changeOrientation");
            if (g0.z()) {
                str = "portrait";
            } else {
                str = "landscape";
            }
            jsonObject.addProperty("orientation", str);
            w(jsonObject);
        }

        public final boolean N() {
            String d10;
            o3 p10;
            m1 m1Var = this.f24413a;
            if (m1Var == null || (d10 = m1Var.d()) == null || (p10 = s1.p(d10)) == null) {
                return false;
            }
            return p10.A();
        }

        public final void S(boolean z10) {
            m1 m1Var;
            String d10;
            boolean z11;
            if (z10) {
                this.f24415c = true;
            } else {
                int i10 = this.f24414b + 1;
                this.f24414b = i10;
                if (i10 >= 3) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                E(z11);
                if (z11) {
                    this.f24415c = true;
                }
            }
            if (this.f24415c && (m1Var = this.f24413a) != null && (d10 = m1Var.d()) != null) {
                r5.f24401f0.d().remove(d10);
                destroyContainer();
                k0.k(2, d10);
            }
        }

        public final void X(@NotNull JsonObject jsonObject) {
            Fragment fragment;
            String z10 = w1.z(jsonObject, ImagesContract.URL);
            Uri safeParseUri = UrlUtils.safeParseUri("MfCasinoGameTableFragment", z10);
            if (UrlUtils.isNotAboutBlank(safeParseUri)) {
                nf.d dVar = nf.d.f39372a;
                WebComponentVisualInterface webComponentVisualInterface = this.webComponentVisualInterface;
                if (webComponentVisualInterface != null) {
                    fragment = webComponentVisualInterface.getFragment();
                } else {
                    fragment = null;
                }
                if (!dVar.t(safeParseUri, fragment) && g0(safeParseUri)) {
                    nf.d.o(z10);
                }
            }
        }

        public final void Z(int i10) {
            this.f24428p = i10;
        }

        public final void a0(m1 m1Var) {
            this.f24413a = m1Var;
        }

        /* access modifiers changed from: protected */
        public boolean allowRecycling() {
            return false;
        }

        public final void b0(boolean z10) {
            this.f24417e = z10;
        }

        public final void c0(boolean z10) {
            this.f24418f = z10;
        }

        public void connectScreen(@NotNull WebComponentVisualInterface webComponentVisualInterface) {
            if (this.f24419g == null) {
                this.f24419g = new C0348b(this, r5.this);
            }
            we.j.e(this.f24419g);
            super.connectScreen(webComponentVisualInterface);
        }

        public final void d0(String str) {
            this.f24427o = str;
        }

        public void destroyContainer() {
            MfCashierServiceDelegate mfCashierServiceDelegate = this.f24419g;
            if (mfCashierServiceDelegate != null) {
                mfCashierServiceDelegate.b();
            }
            super.destroyContainer();
        }

        public final void e0(long j10) {
            this.f24421i = j10;
        }

        public void executeCommand(String str) {
            if (this.webView == null) {
                S(true);
            } else {
                super.executeCommand(str);
            }
        }

        public final void f0(long j10) {
            this.f24420h = j10;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0057  */
        /* JADX WARNING: Removed duplicated region for block: B:84:0x01b2  */
        /* JADX WARNING: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean processURL(@org.jetbrains.annotations.NotNull com.pokerstars.mpbba.impl.components.WebViewScreenUtils.UriDetails r12) {
            /*
                r11 = this;
                java.lang.String r0 = r12.path
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "/"
                r1.append(r2)
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                r1 = 0
                java.lang.Object[] r2 = new java.lang.Object[r1]
                boolean r2 = we.j.d(r0, r2)
                if (r2 == 0) goto L_0x001d
                goto L_0x001f
            L_0x001d:
                java.lang.String r0 = ""
            L_0x001f:
                r2 = 2
                java.lang.String r3 = "/msg="
                r4 = 0
                boolean r2 = kotlin.text.r.R(r0, r3, r1, r2, r4)
                if (r2 == 0) goto L_0x002e
                r3 = 5
                java.lang.String r0 = r0.substring(r3)
            L_0x002e:
                r3 = 1
                if (r2 == 0) goto L_0x0054
                java.lang.Object[] r2 = new java.lang.Object[r3]
                android.net.Uri r5 = r12.uri
                r2[r1] = r5
                boolean r2 = we.j.e(r2)
                if (r2 == 0) goto L_0x0054
                android.net.Uri r2 = r12.uri
                java.lang.String r5 = java.lang.String.valueOf(r2)
                r6 = 0
                java.lang.String r7 = com.pokerstars.casinog.fragments.r5.f24403h0
                r8 = 0
                int r9 = r7.length()
                r10 = 1
                boolean r2 = kotlin.text.r.F(r5, r6, r7, r8, r9, r10)
                if (r2 == 0) goto L_0x0054
                r2 = 1
                goto L_0x0055
            L_0x0054:
                r2 = 0
            L_0x0055:
                if (r2 == 0) goto L_0x01b0
                com.google.gson.JsonObject r0 = com.pokerstars.mf.w1.G(r0)
                java.lang.String r5 = "msgId"
                java.lang.String r5 = com.pokerstars.mf.w1.z(r0, r5)
                java.lang.String r5 = we.p1.C(r5)
                com.pokerstars.mf.m1 r6 = r11.f24413a
                if (r6 == 0) goto L_0x0078
                long r6 = r6.j()
                java.lang.String r8 = "gamePageId"
                long r6 = com.pokerstars.mf.w1.w(r0, r8, r6)
                java.lang.Long r6 = java.lang.Long.valueOf(r6)
                goto L_0x0079
            L_0x0078:
                r6 = r4
            L_0x0079:
                int r7 = r5.hashCode()
                switch(r7) {
                    case -1263204667: goto L_0x01a4;
                    case -1216573032: goto L_0x0197;
                    case -782435943: goto L_0x018a;
                    case -602350452: goto L_0x017d;
                    case 96784904: goto L_0x0170;
                    case 162192382: goto L_0x013a;
                    case 358159641: goto L_0x012b;
                    case 422193815: goto L_0x00f4;
                    case 474254900: goto L_0x00d7;
                    case 769171603: goto L_0x00c8;
                    case 1006588408: goto L_0x00b9;
                    case 1186446993: goto L_0x00aa;
                    case 1670644292: goto L_0x0082;
                    default: goto L_0x0080;
                }
            L_0x0080:
                goto L_0x01b0
            L_0x0082:
                java.lang.String r1 = "findTableToPlay"
                boolean r1 = r5.equals(r1)
                if (r1 != 0) goto L_0x008c
                goto L_0x01b0
            L_0x008c:
                com.pokerstars.mf.k1 r1 = com.pokerstars.mf.k1.FREE_SPINS_CLOSE_HANDLER
                boolean r1 = r1.on()
                if (r1 == 0) goto L_0x00a0
                r11.f24424l = r0
                com.pokerstars.casinog.fragments.r5$b$i r1 = new com.pokerstars.casinog.fragments.r5$b$i
                r1.<init>(r11)
                r11.v(r0, r1)
                goto L_0x01b0
            L_0x00a0:
                com.pokerstars.casinog.fragments.r5$b$j r1 = new com.pokerstars.casinog.fragments.r5$b$j
                r1.<init>(r11)
                r11.v(r0, r1)
                goto L_0x01b0
            L_0x00aa:
                java.lang.String r0 = "openAccountHistory"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L_0x00b4
                goto L_0x01b0
            L_0x00b4:
                r11.T()
                goto L_0x01b0
            L_0x00b9:
                java.lang.String r1 = "openBonusManager"
                boolean r1 = r5.equals(r1)
                if (r1 != 0) goto L_0x00c3
                goto L_0x01b0
            L_0x00c3:
                r11.U(r0)
                goto L_0x01b0
            L_0x00c8:
                java.lang.String r1 = "sendNotification"
                boolean r1 = r5.equals(r1)
                if (r1 != 0) goto L_0x00d2
                goto L_0x01b0
            L_0x00d2:
                r11.Y(r0)
                goto L_0x01b0
            L_0x00d7:
                java.lang.String r0 = "gameContainerReady"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L_0x00e1
                goto L_0x01b0
            L_0x00e1:
                r11.f24417e = r3
                r11.L()
                r11.J()
                r11.I()
                r11.K()
                r11.G()
                goto L_0x01b0
            L_0x00f4:
                java.lang.String r0 = "gameLoaded"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L_0x00fe
                goto L_0x01b0
            L_0x00fe:
                com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.GAME_LOADED
                boolean r0 = r0.on()
                if (r0 == 0) goto L_0x0121
                com.pokerstars.casinog.fragments.r5 r0 = com.pokerstars.casinog.fragments.r5.this
                com.pokerstars.mf.o1 r0 = r0.X
                if (r0 == 0) goto L_0x0111
                r0.z()
            L_0x0111:
                com.pokerstars.casinog.fragments.r5 r0 = com.pokerstars.casinog.fragments.r5.this
                com.pokerstars.mf.o1 r0 = r0.X
                if (r0 == 0) goto L_0x011c
                r0.E(r1)
            L_0x011c:
                com.pokerstars.casinog.fragments.r5 r0 = com.pokerstars.casinog.fragments.r5.this
                r0.Y0()
            L_0x0121:
                com.pokerstars.casinog.fragments.r5$b$k r0 = new com.pokerstars.casinog.fragments.r5$b$k
                r0.<init>(r11)
                we.z.b(r0)
                goto L_0x01b0
            L_0x012b:
                java.lang.String r0 = "openCashier"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L_0x0135
                goto L_0x01b0
            L_0x0135:
                r11.V()
                goto L_0x01b0
            L_0x013a:
                java.lang.String r0 = "gameClosed"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L_0x0144
                goto L_0x01b0
            L_0x0144:
                com.pokerstars.mf.m1 r0 = r11.f24413a
                if (r0 == 0) goto L_0x0151
                long r0 = r0.j()
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                goto L_0x0152
            L_0x0151:
                r0 = r4
            L_0x0152:
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r6)
                if (r0 == 0) goto L_0x01b0
                com.google.gson.JsonObject r0 = r11.f24424l
                r11.f24424l = r4
                if (r0 == 0) goto L_0x0166
                boolean r0 = r11.O()
                we.j.f(r0)
                goto L_0x01b0
            L_0x0166:
                boolean r0 = r11.O()
                if (r0 != 0) goto L_0x01b0
                r11.S(r3)
                goto L_0x01b0
            L_0x0170:
                java.lang.String r1 = "error"
                boolean r1 = r5.equals(r1)
                if (r1 != 0) goto L_0x0179
                goto L_0x01b0
            L_0x0179:
                r11.P(r0)
                goto L_0x01b0
            L_0x017d:
                java.lang.String r0 = "openIceManager"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L_0x0186
                goto L_0x01b0
            L_0x0186:
                r11.W()
                goto L_0x01b0
            L_0x018a:
                java.lang.String r0 = "getSettings"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L_0x0193
                goto L_0x01b0
            L_0x0193:
                r11.J()
                goto L_0x01b0
            L_0x0197:
                java.lang.String r0 = "getXcToken"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L_0x01a0
                goto L_0x01b0
            L_0x01a0:
                r11.H()
                goto L_0x01b0
            L_0x01a4:
                java.lang.String r1 = "openURL"
                boolean r1 = r5.equals(r1)
                if (r1 != 0) goto L_0x01ad
                goto L_0x01b0
            L_0x01ad:
                r11.X(r0)
            L_0x01b0:
                if (r2 != 0) goto L_0x01b6
                boolean r2 = super.processURL(r12)
            L_0x01b6:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.r5.b.processURL(com.pokerstars.mpbba.impl.components.WebViewScreenUtils$UriDetails):boolean");
        }

        /* JADX WARNING: type inference failed for: r0v6, types: [java.lang.Long] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void setUrl(java.lang.String r3) {
            /*
                r2 = this;
                r0 = 0
                if (r3 == 0) goto L_0x0019
                com.pokerstars.mf.m1 r1 = r2.f24413a
                if (r1 == 0) goto L_0x000f
                long r0 = r1.j()
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
            L_0x000f:
                java.lang.String r0 = java.lang.String.valueOf(r0)
                java.lang.String r1 = "gp"
                java.lang.String r0 = we.n0.g(r3, r1, r0)
            L_0x0019:
                super.setUrl(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.r5.b.setUrl(java.lang.String):void");
        }

        public final int x() {
            return this.f24428p;
        }

        public final boolean y() {
            return this.f24415c;
        }

        public final m1 z() {
            return this.f24413a;
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24448a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation[] r0 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.PORTRAIT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.SENSOR     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.LANDSCAPE     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f24448a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.r5.c.<clinit>():void");
        }
    }

    public static final class d extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r5 f24449a;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f24450l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "Mf - onEventLogout handler invoked...";
            }
        }

        d(r5 r5Var) {
            this.f24449a = r5Var;
        }

        public void J() {
            a3.v(a3.f30956a, this, (f) null, (com.pokerstars.mf.e) null, (f[]) null, a.f24450l, 7, (Object) null);
            b S0 = this.f24449a.a1();
            if (S0 != null) {
                S0.E(true);
            }
        }

        public void V(@NotNull StarsRewardInfo starsRewardInfo) {
            super.V(starsRewardInfo);
            this.f24449a.f24412a0 = true;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f24451l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(boolean z10) {
            super(0);
            this.f24451l = z10;
        }

        @NotNull
        public final String invoke() {
            boolean z10 = this.f24451l;
            return "showLoadingViewVisible - " + z10;
        }
    }

    /* access modifiers changed from: private */
    public final void Y0() {
        WebView webView;
        if (getLifecycle().b().isAtLeast(m.b.CREATED) && (webView = this.T) != null) {
            webView.setVisibility(0);
        }
    }

    private final boolean Z0() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean(f24408m0, false)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final b a1() {
        BaseWebViewContainer baseWebViewContainer = this.Q;
        if (baseWebViewContainer instanceof b) {
            return (b) baseWebViewContainer;
        }
        return null;
    }

    private final void d1(String str) {
        m1 m1Var;
        String str2;
        String str3;
        String code;
        String d10;
        Bundle arguments = getArguments();
        o3 o3Var = null;
        if (arguments != null) {
            m1Var = (m1) arguments.getParcelable(f24406k0);
        } else {
            m1Var = null;
        }
        if (!(m1Var == null || (d10 = m1Var.d()) == null)) {
            o3Var = s1.p(d10);
        }
        if (o3Var != null) {
            int k10 = (int) o3Var.k();
            int G = (int) o3Var.G();
            String k11 = o3Var.o().k();
            if (k11 == null) {
                str2 = "";
            } else {
                str2 = k11;
            }
            ArrayList arrayList = new ArrayList(o3Var.o().j());
            String i10 = o3Var.i();
            long t10 = o3Var.t();
            e1 r10 = o3Var.r();
            if (r10 == null || (code = r10.getCode()) == null) {
                str3 = "";
            } else {
                str3 = code;
            }
            p0 p0Var = new p0(k10, G, str2, i10, t10, str3, arrayList, o3Var.A(), o3Var.B());
            sd.c cVar = sd.c.f28159a;
            cVar.D(r.L(str, "game-", "game-casino-", false, 4, (Object) null), cVar.d(p0Var));
        }
    }

    private final void e1() {
        f0.M.postDelayed(new m5(this), 2850);
    }

    /* access modifiers changed from: private */
    public static final void f1(r5 r5Var) {
        r5Var.Z = true;
    }

    /* access modifiers changed from: private */
    public static final void h1(b bVar) {
        bVar.b0(true);
    }

    /* access modifiers changed from: private */
    public static final void i1(b bVar) {
        bVar.Z(bVar.x() - 1);
    }

    private final void j1(long j10) {
        if (j10 > 0) {
            f0.M.postDelayed(new n5(new WeakReference(this.X), this, new WeakReference(this.T)), j10);
            return;
        }
        o1 o1Var = this.X;
        if (o1Var != null) {
            o1Var.E(false);
        }
        Y0();
    }

    /* access modifiers changed from: private */
    public static final void k1(WeakReference weakReference, r5 r5Var, WeakReference weakReference2) {
        o1 o1Var = (o1) weakReference.get();
        if (o1Var != null) {
            o1Var.E(false);
        }
        f0.M.postDelayed(new q5(r5Var, weakReference2), 1350);
    }

    /* access modifiers changed from: private */
    public static final void l1(r5 r5Var, WeakReference weakReference) {
        WebView webView;
        if (r5Var.getLifecycle().b().isAtLeast(m.b.CREATED) && (webView = (WebView) weakReference.get()) != null) {
            webView.setVisibility(0);
        }
        r0.M1((td.d) null);
    }

    public void D0(@NotNull View view, @NotNull s sVar) {
    }

    /* access modifiers changed from: protected */
    public void F0() {
        m1 m1Var;
        super.F0();
        b a12 = a1();
        if (a12 != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                m1Var = (m1) arguments.getParcelable(f24406k0);
            } else {
                m1Var = null;
            }
            a12.a0(m1Var);
        }
    }

    public void I() {
        e7.a.a(this);
    }

    public void R(boolean z10) {
        b a12 = a1();
        if (a12 != null) {
            a12.E(z10);
        }
    }

    public void attach(@NotNull WebView webView) {
        boolean z10;
        super.attach(webView);
        this.T = webView;
        if (Z0()) {
            int[] g02 = com.pokerstars.casinog.views.d.g0(w1.O(y7.e().h("casino-game-forced-landscape-width"), "350dp"));
            if (g02.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(g02[0], -1);
                layoutParams.gravity = 1;
                WebView webView2 = this.T;
                if (webView2 != null) {
                    webView2.setLayoutParams(layoutParams);
                }
            }
        }
    }

    public String b1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString(f24409n0);
        }
        return null;
    }

    public final void c1() {
        getWebViewContainer().loadUrl();
    }

    public final void g1(@NotNull String str) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString(f24405j0, p1.C(str));
        }
        getWebViewContainer().setUrl(str);
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return (FragmentDelegate.ScreenOrientation) arguments.getSerializable(f24407l0);
        }
        return FragmentDelegate.ScreenOrientation.LANDSCAPE;
    }

    public String getUniqueCustomFragmentTag() {
        return b1();
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        m1 m1Var;
        String str;
        Long l10;
        String str2;
        String str3;
        String str4;
        Bundle arguments = getArguments();
        String str5 = null;
        if (arguments != null) {
            m1Var = (m1) arguments.getParcelable(f24406k0);
        } else {
            m1Var = null;
        }
        if (m1Var != null) {
            str = m1Var.d();
        } else {
            str = null;
        }
        HashMap<String, b> hashMap = f24402g0;
        BaseWebViewContainer baseWebViewContainer = hashMap.get(str);
        b bVar = baseWebViewContainer;
        if (baseWebViewContainer == null) {
            if (m1Var != null) {
                l10 = Long.valueOf(m1Var.j());
            } else {
                l10 = null;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                str2 = arguments2.getString(f24405j0);
            } else {
                str2 = null;
            }
            if (str2 != null) {
                str3 = n0.g(str2, "gp", String.valueOf(l10));
            } else {
                str3 = null;
            }
            b bVar2 = new b(str3);
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                str4 = arguments3.getString(f24409n0);
            } else {
                str4 = null;
            }
            bVar2.d0(str4);
            Bundle arguments4 = getArguments();
            if (arguments4 != null) {
                str5 = arguments4.getString(f24411p0);
            }
            bVar2.setNavigatorTag(str5);
            hashMap.put(str, bVar2);
            bVar = bVar2;
        }
        return bVar;
    }

    @NotNull
    public String i0() {
        m1 m1Var;
        String str;
        String d10;
        Bundle arguments = getArguments();
        o3 o3Var = null;
        if (arguments != null) {
            m1Var = (m1) arguments.getParcelable(f24406k0);
        } else {
            m1Var = null;
        }
        if (!(m1Var == null || (d10 = m1Var.d()) == null)) {
            o3Var = s1.p(d10);
        }
        if (o3Var == null) {
            return "sn.game-unknown";
        }
        e1 f10 = o3Var.f();
        if (f10 == null) {
            f10 = e1.PLAY;
        }
        if (o3Var.A()) {
            str = "pff";
        } else {
            str = f10.getCode();
        }
        String C = p1.C(str);
        s0 s0Var = s0.f39155a;
        return String.format("sn.game-%s-%s", Arrays.copyOf(new Object[]{C, m1Var.h()}, 2)).toLowerCase(Locale.ROOT);
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        if (bundle != null) {
            z10 = bundle.getBoolean(f24410o0);
        } else {
            z10 = false;
        }
        this.Y = z10;
        if (bundle == null) {
            sd.a.h(i0());
            d1(i0());
        }
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z10;
        JsonObject jsonObject;
        m1 z11;
        m1 z12;
        boolean z13 = false;
        View inflate = layoutInflater.inflate(ld.o1.fragment_mfgame, viewGroup, false);
        this.S = (ViewGroup) inflate.findViewById(ld.m1.game_webview_parent);
        if (this.Q == null) {
            F0();
        }
        if (this.X == null) {
            b a12 = a1();
            if (a12 != null) {
                a12.f0(z.f31853c.o().getRealMoneyBalance());
            }
            b a13 = a1();
            if (a13 != null) {
                a13.e0(z.f31853c.o().getPlayMoneyBalance());
            }
            int i10 = c.f24448a[getScreenOrientation().ordinal()];
            if (i10 == 1) {
                z10 = true;
            } else if (i10 == 2) {
                z10 = g0.z();
            } else if (i10 == 3 || i10 == 4) {
                z10 = false;
            } else {
                throw new r();
            }
            if (g0.z() == z10 && !this.Y) {
                MfLobbyService n12 = MfLobbyService.n1();
                b a14 = a1();
                if (a14 == null || (z12 = a14.z()) == null) {
                    jsonObject = null;
                } else {
                    jsonObject = z12.c();
                }
                b a15 = a1();
                if (!(a15 == null || (z11 = a15.z()) == null)) {
                    z13 = z11.f();
                }
                MfLobbyService.p v12 = n12.v1(jsonObject, z10, z13);
                String b10 = v12.b();
                if (!r.E(b10)) {
                    this.Y = true;
                    o1 o1Var = new o1(i0(), b10, z10);
                    o1Var.x(this.S, layoutInflater, bundle);
                    o1Var.E(true);
                    this.X = o1Var;
                    WebView webView = this.T;
                    if (webView != null) {
                        webView.setVisibility(4);
                    }
                    if (k1.GAME_LOADED_FALLBACK.on()) {
                        if (k1.GAME_LOADED.on()) {
                            j1(MfLobbyServiceExt.d());
                        } else {
                            j1((long) m.d((int) (v12.a() * ((float) 1000)), 4500));
                        }
                    }
                }
            }
        } else {
            b a16 = a1();
            if (a16 != null) {
                a16.G();
            }
        }
        e1();
        return inflate;
    }

    public void onDestroyView() {
        WebView webView = this.T;
        if (!(webView == null || webView.getVisibility() == 0)) {
            webView.setVisibility(0);
        }
        o1 o1Var = this.X;
        if (o1Var != null) {
            o1Var.E(false);
        }
        super.onDestroyView();
    }

    public void onLogout() {
        f24401f0.c();
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        bundle.putBoolean(f24410o0, this.Y);
        super.onSaveInstanceState(bundle);
    }

    public void onStop() {
        super.onStop();
        MfRAMService.R1().R5();
    }

    public void r0(boolean z10) {
    }

    public boolean shouldClose() {
        b a12 = a1();
        if (a12 == null) {
            return true;
        }
        if (!a12.A()) {
            if (!a12.B()) {
                a12.c0(true);
                f0.M.postDelayed(new o5(a12), 2500);
            }
        } else if (!a12.y()) {
            int x10 = a12.x();
            a12.Z(x10 + 1);
            if (x10 == 0) {
                a12.S(false);
                f0.M.postDelayed(new p5(a12), 250);
            } else {
                a12.Z(a12.x() - 1);
                a12.x();
            }
        }
        return a12.y();
    }

    public void showLoadingViewVisible(boolean z10) {
        a3.f(a3.f30956a, this, (f) null, (com.pokerstars.mf.e) null, (f[]) null, new e(z10), 7, (Object) null);
        o1 o1Var = this.X;
        if (o1Var != null) {
            o1Var.E(z10);
        }
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return new d(this);
    }
}
