package com.pokerstars.mf;

import androidx.fragment.app.Fragment;
import com.google.gson.reflect.TypeToken;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.y6;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.PYRLicense;
import com.urbanairship.AirshipConfigOptions;
import hf.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.q0;
import we.z;

public final class o8 extends i3<p8> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final o8 f31506c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f31507d;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f31508e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static Function0<Unit> f31509f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final c f31510g = new c();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final i f31511h = new i();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final List<m8> f31512i = new ArrayList();

    public static abstract class a {
        public abstract void a(int i10, boolean z10);
    }

    static final class b extends t implements Function1<m8, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m8 f31513l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(m8 m8Var) {
            super(1);
            this.f31513l = m8Var;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull m8 m8Var) {
            return Boolean.valueOf(Intrinsics.a(m8Var.b(), this.f31513l.b()));
        }
    }

    public static final class c extends t6 {
        c() {
        }

        public void H(@NotNull String str) {
            o8.f31506c.C(str);
        }
    }

    public static final class d extends TypeToken<ArrayList<m8>> {
        d() {
        }
    }

    public static final class e extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f31514a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f31515b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ q f31516c;

        e(a aVar, String str, q qVar) {
            this.f31514a = aVar;
            this.f31515b = str;
            this.f31516c = qVar;
        }

        public void a(int i10, boolean z10) {
            this.f31514a.a(i10, z10);
            if (z10) {
                return;
            }
            if (i10 == 1 || i10 == 2) {
                o8.E(true);
                o8.k(o8.f31506c, this.f31515b, i10, this.f31514a, false, 8, (Object) null);
            } else if (i10 == 3) {
                o8 o8Var = o8.f31506c;
                o8Var.M(this.f31516c);
                o8.k(o8Var, this.f31515b, i10, this.f31514a, false, 8, (Object) null);
                MfLobbyService.n1().S2();
                o8Var.B();
                MfRAMService.R1().e6();
            }
        }
    }

    public static final class f extends i3<p8>.a {
        f() {
            super();
        }

        /* renamed from: b */
        public void a(@NotNull p8 p8Var) {
            p8Var.b();
        }
    }

    public static final class g extends i3<p8>.a {
        g() {
            super();
        }

        /* renamed from: b */
        public void a(@NotNull p8 p8Var) {
            p8Var.c();
        }
    }

    static final class h extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final h f31517l = new h();

        h() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.a();
        }
    }

    public static final class i extends t6 {
        i() {
        }

        public void z() {
            if (o8.v()) {
                boolean B3 = MfRAMService.R1().B3();
                if (!B3) {
                    Function0 e10 = o8.f31509f;
                    if (e10 != null) {
                        e10.invoke();
                    }
                    o8.f31509f = null;
                }
                o8.E(false);
                s1.N();
                MfCasinoRacesProvider.f31049a.v0(B3, true);
            }
        }
    }

    public static final class j extends a {
        j() {
        }

        public void a(int i10, boolean z10) {
            Logger.log(true, "MfUniClientService - switchLicenseDependingOnIpLocation - phase = " + i10 + ", error = " + z10);
        }
    }

    static final class k extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final k f31518l = new k();

        k() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.c();
        }
    }

    static {
        o8 o8Var = new o8();
        f31506c = o8Var;
        o8Var.i();
    }

    private o8() {
    }

    /* access modifiers changed from: private */
    public final void C(String str) {
        PYRLicense license = MfRAMService.R1().w2().getLicense();
        if (license != PYRLicense.PYRL_NONE) {
            m8 t10 = t(str);
            if (t10 == null) {
                t10 = new m8(str, license);
            }
            int size = r().size();
            h(t10);
            D();
            if (size == 1 && r().size() == 2) {
                y();
            }
        }
        z.b(h.f31517l);
    }

    private final void D() {
        if (k1.CAON_UNI_CLIENT.off()) {
            f4.f31157e.a().C("mfprefs_identities", w1.R(f31512i));
        }
    }

    public static final void E(boolean z10) {
        f31507d = z10;
    }

    public static final void H() {
        boolean on2 = k1.UNI_CLIENT.on();
        boolean Y6 = MfRAMService.R1().Y6();
        if (on2 && q0.c() && Y6) {
            String o10 = ag.q.o(f0.y0());
            if (o10 == null) {
                o10 = MfRAMService.R1().S1();
            }
            String n10 = ag.q.n(f0.y0());
            if (n10 == null) {
                n10 = MfRAMService.R1().T1();
            }
            PYRLicense t12 = MfLobbyService.n1().t1(o10, n10);
            q.a aVar = q.f39874p0;
            PYRLicense J = aVar.e().J();
            PYRLicense J2 = aVar.c().J();
            o8 o8Var = f31506c;
            PYRLicense m10 = o8Var.m(t12, J);
            if (J2 != m10) {
                q a10 = aVar.a(m10);
                if (a10 != null) {
                    MfRAMService.R1().b6();
                    L(a10.o(), new j(), (Function0) null, false, 12, (Object) null);
                    return;
                }
                return;
            }
            q a11 = aVar.a(m10);
            if (a11 != null) {
                o8Var.M(a11);
            }
        }
    }

    public static final void I(@NotNull String str, @NotNull a aVar) {
        L(str, aVar, (Function0) null, false, 12, (Object) null);
    }

    public static final void J(@NotNull String str, @NotNull a aVar, Function0<Unit> function0) {
        L(str, aVar, function0, false, 8, (Object) null);
    }

    public static final void K(@NotNull String str, @NotNull a aVar, Function0<Unit> function0, boolean z10) {
        f31509f = function0;
        z.b(k.f31518l);
        f31506c.j(str, 0, aVar, z10);
    }

    public static /* synthetic */ void L(String str, a aVar, Function0 function0, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        K(str, aVar, function0, z10);
    }

    private final void h(m8 m8Var) {
        List<m8> list = f31512i;
        if (k1.CAON_UNI_CLIENT.off()) {
            boolean unused = w.E(list, new b(m8Var));
            list.add(0, m8Var);
        }
    }

    private final void i() {
        if (k1.CAON_UNI_CLIENT.off()) {
            String r10 = f4.f31157e.a().r("mfprefs_identities");
            List<m8> list = f31512i;
            list.clear();
            ArrayList arrayList = (ArrayList) w1.m(r10, new d().getType());
            if (arrayList != null) {
                list.addAll(arrayList);
            }
        }
    }

    private final void j(String str, int i10, a aVar, boolean z10) {
        q.a aVar2 = q.f39874p0;
        if (aVar2.c().n().contains(str) || z10) {
            q b10 = aVar2.b(str);
            if (b10 != null) {
                MfRAMService.R1().D6(b10, i10, new e(aVar, str, b10));
                return;
            }
            return;
        }
        aVar.a(4, true);
    }

    static /* synthetic */ void k(o8 o8Var, String str, int i10, a aVar, boolean z10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        o8Var.j(str, i10, aVar, z10);
    }

    public static final boolean l() {
        PYRLicense pYRLicense;
        q b10;
        String x10 = f31506c.x();
        if (x10 == null || (b10 = q.f39874p0.b(x10)) == null || (pYRLicense = b10.J()) == null) {
            pYRLicense = PYRLicense.PYRL_NONE;
        }
        if (PYRLicense.PYRL_NONE != pYRLicense) {
            return true;
        }
        return false;
    }

    private final PYRLicense m(PYRLicense pYRLicense, PYRLicense pYRLicense2) {
        return s(pYRLicense, pYRLicense2);
    }

    private final Set<String> r() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (m8 a10 : f31512i) {
            q a11 = q.f39874p0.a(a10.a());
            if (a11 != null) {
                linkedHashSet.add(a11.o());
            }
        }
        return linkedHashSet;
    }

    private final m8 t(String str) {
        T t10;
        Iterator<T> it = f31512i.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((m8) t10).b(), str)) {
                break;
            }
        }
        return (m8) t10;
    }

    public static final boolean u() {
        String o10 = ag.q.o(f0.y0());
        if (o10 == null) {
            o10 = MfRAMService.R1().M1();
        }
        String n10 = ag.q.n(f0.y0());
        if (n10 == null) {
            n10 = MfRAMService.R1().N1().toLowerCase(Locale.ROOT);
        }
        if (!r.B(o10, AirshipConfigOptions.SITE_US, true)) {
            return false;
        }
        Set<String> n11 = q.f39874p0.c().n();
        return n11.contains(OTCCPAGeolocationConstants.US + n10);
    }

    public static final boolean v() {
        return f31507d;
    }

    private final void y() {
        if (k1.UNI_CLIENT.on()) {
            boolean k10 = f4.k(f4.f31157e.a(), "mfprefs_multi_states_info_shown", false, 2, (Object) null);
            if (1 < r().size() && !k10) {
                f0.M.postDelayed(new n8(), 500);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void z() {
        hf.i.j().g((Fragment) null, u0.J("sn.prompt-multi-state", y6.b.DIALOG));
        f4.f31157e.a().z("mfprefs_multi_states_info_shown", true);
    }

    public final void A() {
        b(new f());
    }

    public final void B() {
        b(new g());
    }

    public final void G(boolean z10) {
        f31508e = z10;
    }

    public final void M(@NotNull q qVar) {
        if (k1.CAON_UNI_CLIENT.on()) {
            f4.f31157e.d(qVar);
        } else {
            f4.f31157e.a().y(qVar);
        }
    }

    @NotNull
    public final List<m8> n() {
        String str;
        Set<String> n10 = q.f39874p0.c().n();
        List<m8> list = f31512i;
        ArrayList arrayList = new ArrayList();
        for (T next : list) {
            q a10 = q.f39874p0.a(((m8) next).a());
            if (a10 != null) {
                str = a10.o();
            } else {
                str = null;
            }
            if (z.X(n10, str)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final int o() {
        return f31512i.size();
    }

    public final m8 p(@NotNull String str) {
        T t10;
        Iterator<T> it = f31512i.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((m8) t10).b(), str)) {
                break;
            }
        }
        return (m8) t10;
    }

    public final String q(@NotNull String str) {
        for (m8 next : f31512i) {
            if (Intrinsics.a(next.b(), str)) {
                q a10 = q.f39874p0.a(next.a());
                if (a10 != null) {
                    return a10.o();
                }
                return null;
            }
        }
        return null;
    }

    @NotNull
    public final PYRLicense s(@NotNull PYRLicense pYRLicense, @NotNull PYRLicense pYRLicense2) {
        String str;
        q.a aVar = q.f39874p0;
        q a10 = aVar.a(pYRLicense);
        if (a10 == null || (str = a10.o()) == null) {
            str = "";
        }
        if (aVar.g().contains(str)) {
            return pYRLicense;
        }
        return pYRLicense2;
    }

    public final boolean w() {
        return f31508e;
    }

    public final String x() {
        String f10 = l1.f();
        String o10 = q.f39879u0.o();
        return w1.z(MfLobbyService.n1().t0(), "uni-client.migrate." + f10 + "." + o10);
    }
}
