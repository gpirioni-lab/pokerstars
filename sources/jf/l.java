package jf;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j1;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.r8;
import com.pokerstars.mf.s8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.z;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.StateFinishOnDismiss;
import com.pokerstars.mpbba.api.utils.Finishable;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.LicenseMismatchInfo;
import com.pokerstars.mpsrv.PYRLoginAction;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.VectorLimitInfo;
import gf.i;
import hf.u0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;
import jf.a;
import kf.a0;
import kf.r;
import kf.s;
import kf.u;
import kf.v;
import kf.x;
import kf.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class l {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f38944o = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public static l f38945p;

    /* renamed from: a  reason: collision with root package name */
    private boolean f38946a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Stack<a> f38947b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final LinkedList<kf.a> f38948c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final HashSet<Class<? extends a>> f38949d;

    /* renamed from: e  reason: collision with root package name */
    private a f38950e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final h f38951f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f38952g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f38953h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f38954i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public MfCashierServiceDelegate f38955j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final i f38956k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private k f38957l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private j f38958m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public HashMap<String, Class<? extends Finishable>> f38959n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final l a() {
            l d10 = l.f38945p;
            if (d10 != null) {
                return d10;
            }
            l lVar = new l((DefaultConstructorMarker) null);
            l.f38945p = lVar;
            lVar.z0(new w(false, 1, (DefaultConstructorMarker) null), false);
            return lVar;
        }

        public final boolean b() {
            return l.f38945p != null;
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l f38960l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(l lVar) {
            super(0);
            this.f38960l = lVar;
        }

        @NotNull
        public final String invoke() {
            String simpleName = this.f38960l.getClass().getSimpleName();
            Stack b10 = this.f38960l.f38947b;
            return simpleName + " added LoggedIn state to back stack: " + b10;
        }
    }

    public static final class c implements i.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a.C0674a f38961a;

        c(a.C0674a aVar) {
            this.f38961a = aVar;
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ kf.a f38962l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(kf.a aVar) {
            super(0);
            this.f38962l = aVar;
        }

        @NotNull
        public final String invoke() {
            kf.a aVar = this.f38962l;
            return "adding pending command " + aVar;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Class<? extends Finishable> f38963l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(Class<? extends Finishable> cls) {
            super(0);
            this.f38963l = cls;
        }

        @NotNull
        public final String invoke() {
            String simpleName = this.f38963l.getSimpleName();
            return "finishState() " + simpleName;
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l f38964l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Class<? extends Finishable> f38965m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(l lVar, Class<? extends Finishable> cls) {
            super(0);
            this.f38964l = lVar;
            this.f38965m = cls;
        }

        @NotNull
        public final String invoke() {
            if (!Intrinsics.a(this.f38964l.i0(), n0.b(u.class))) {
                String simpleName = this.f38965m.getSimpleName();
                a i02 = this.f38964l.i0();
                String k10 = i02 != null ? i02.k() : null;
                return "!!! finishState() " + simpleName + " failed, current state is " + k10;
            }
            String simpleName2 = this.f38965m.getSimpleName();
            return "finishState() " + simpleName2 + " ignored as current state is MfAppStateLobbyLoggedIn";
        }
    }

    static final class g extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ kf.a f38966l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(kf.a aVar) {
            super(0);
            this.f38966l = aVar;
        }

        @NotNull
        public final String invoke() {
            kf.a aVar = this.f38966l;
            return "execute pending command " + aVar;
        }
    }

    public static final class h extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f38967a;

        h(l lVar) {
            this.f38967a = lVar;
        }

        public void g(boolean z10) {
            if (w.f31748c.r()) {
                s8 s8Var = s8.f31657a;
                JsonObject b10 = s8Var.b(f0.y0());
                boolean c10 = s8Var.c();
                int b11 = r8.b(b10);
                if (b11 == 2 || (b11 == 1 && !c10)) {
                    s8Var.e();
                    this.f38967a.b0();
                }
            }
        }
    }

    public static final class i extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f38968a;

        public static final class a extends MfCashierServiceDelegate {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ l f38969a;

            a(l lVar) {
                this.f38969a = lVar;
            }

            public void d(@NotNull BalanceInfo balanceInfo) {
                MfCashierServiceDelegate c10 = this.f38969a.f38955j;
                if (c10 != null) {
                    c10.b();
                }
                this.f38969a.f38955j = null;
                this.f38969a.y0(balanceInfo);
            }
        }

        i(l lVar) {
            this.f38968a = lVar;
        }

        public void H(@NotNull String str) {
            a i02 = this.f38968a.i0();
            if (i02 != null) {
                i02.o(this.f38968a.f38952g);
            }
        }

        public void J() {
            this.f38968a.r0();
            a i02 = this.f38968a.i0();
            if (i02 != null) {
                i02.q();
            }
            this.f38968a.f38953h = true;
            this.f38968a.f38954i = true;
            this.f38968a.f38952g = false;
        }

        public void Q() {
            this.f38968a.p0();
            if (k1.PLP.on()) {
                l lVar = this.f38968a;
                lVar.f38955j = new a(lVar);
                this.f38968a.y0(z.f31853c.o());
            }
        }

        public void Z() {
            a.C0674a l10;
            a i02 = this.f38968a.i0();
            if (!(i02 == null || (l10 = i02.l()) == null)) {
                l10.onCompleted();
            }
            if (this.f38968a.f38954i) {
                this.f38968a.f38954i = false;
                if (!j1.b((LicenseMismatchInfo) null, 1, (Object) null)) {
                    this.f38968a.x0();
                    if (!this.f38968a.f38952g) {
                        this.f38968a.l0();
                    }
                }
            }
        }

        public void x(@NotNull Object obj) {
            this.f38968a.f38952g = true;
        }
    }

    public static final class j implements Notifications.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f38970a;

        j(l lVar) {
            this.f38970a = lVar;
        }

        public void onNotification(Bundle bundle, Fragment fragment) {
            if (fragment instanceof StateFinishOnDismiss) {
                this.f38970a.q0(fragment.getTag(), ((StateFinishOnDismiss) fragment).getStateToFinishOnDismiss());
            }
        }
    }

    public static final class k implements Navigator.OnPresentationChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f38971a;

        k(l lVar) {
            this.f38971a = lVar;
        }

        public void onPresentationChange(@NotNull Navigator.PresentationChange presentationChange) {
            Class cls;
            if (presentationChange.getType() == Navigator.PresentationChangeType.DISMISS && (cls = (Class) this.f38971a.f38959n.get(presentationChange.getScreenTag())) != null) {
                l lVar = this.f38971a;
                lVar.f38959n.remove(presentationChange.getScreenTag());
                lVar.g0(cls);
            }
        }
    }

    /* renamed from: jf.l$l  reason: collision with other inner class name */
    static final class C0676l extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l f38972l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0676l(l lVar) {
            super(0);
            this.f38972l = lVar;
        }

        @NotNull
        public final String invoke() {
            a i02 = this.f38972l.i0();
            Stack b10 = this.f38972l.f38947b;
            LinkedList f10 = this.f38972l.f38948c;
            return "popStateBack() before - state: " + i02 + ", back stack: " + b10 + ", pending commands: " + f10;
        }
    }

    static final class m extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l f38973l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(l lVar) {
            super(0);
            this.f38973l = lVar;
        }

        @NotNull
        public final String invoke() {
            a i02 = this.f38973l.i0();
            Stack b10 = this.f38973l.f38947b;
            LinkedList f10 = this.f38973l.f38948c;
            return "popStateBack() after - state: " + i02 + ", back stack: " + b10 + ", pending commands: " + f10;
        }
    }

    static final class n extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l f38974l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(l lVar) {
            super(0);
            this.f38974l = lVar;
        }

        @NotNull
        public final String invoke() {
            Stack b10 = this.f38974l.f38947b;
            LinkedList f10 = this.f38974l.f38948c;
            HashSet e10 = this.f38974l.f38949d;
            return "reset() - backStack " + b10 + ", pendingCommands " + f10 + ", mStatesShown " + e10;
        }
    }

    static final class o extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a f38975l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ l f38976m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(a aVar, l lVar) {
            super(0);
            this.f38975l = aVar;
            this.f38976m = lVar;
        }

        @NotNull
        public final String invoke() {
            String k10 = this.f38975l.k();
            Stack b10 = this.f38976m.f38947b;
            LinkedList f10 = this.f38976m.f38948c;
            return "switchState() before - state: " + k10 + ", back stack: " + b10 + ", pending commands: " + f10;
        }
    }

    static final class p extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a f38977l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ l f38978m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(a aVar, l lVar) {
            super(0);
            this.f38977l = aVar;
            this.f38978m = lVar;
        }

        @NotNull
        public final String invoke() {
            String k10 = this.f38977l.k();
            Stack b10 = this.f38978m.f38947b;
            LinkedList f10 = this.f38978m.f38948c;
            return "switchState() after - state: " + k10 + ", back stack: " + b10 + ", pending commands: " + f10;
        }
    }

    private l() {
        this.f38947b = new Stack<>();
        this.f38948c = new LinkedList<>();
        this.f38949d = new HashSet<>();
        this.f38951f = new h(this);
        this.f38953h = true;
        this.f38954i = true;
        this.f38956k = new i(this);
        this.f38957l = new k(this);
        this.f38958m = new j(this);
        this.f38959n = new HashMap<>();
        PlatformApplicationImpl.navigator().addOnPresentationChangeListener(this.f38957l);
        Notifications.addListener(Notifications.NotificationType.REGISTER_STATE_MACHINE, this.f38958m);
    }

    public /* synthetic */ l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void A0(l lVar, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        lVar.z0(aVar, z10);
    }

    public static /* synthetic */ boolean H(l lVar, a.C0674a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        return lVar.G(aVar);
    }

    public static /* synthetic */ boolean K(l lVar, a.C0674a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        return lVar.J(aVar);
    }

    public static /* synthetic */ boolean R(l lVar, boolean z10, a.C0674a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        return lVar.Q(z10, aVar);
    }

    private final boolean f0(kf.a aVar) {
        if (j1.b((LicenseMismatchInfo) null, 1, (Object) null)) {
            return true;
        }
        a aVar2 = this.f38950e;
        if (aVar2 == null) {
            return false;
        }
        boolean b10 = aVar.b(aVar2);
        if (!b10 && aVar.a(aVar2)) {
            this.f38948c.add(aVar);
            s0();
            a3.f(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new d(aVar), 7, (Object) null);
        }
        return b10;
    }

    @NotNull
    public static final l j0() {
        return f38944o.a();
    }

    /* access modifiers changed from: private */
    public final void l0() {
        if (!q.f39874p0.c().r0()) {
            p0();
        }
    }

    /* access modifiers changed from: private */
    public final boolean m0() {
        a aVar = this.f38950e;
        if (aVar != null) {
            Iterator<kf.a> it = this.f38948c.iterator();
            while (it.hasNext()) {
                kf.a next = it.next();
                if (next.b(aVar)) {
                    this.f38948c.remove(next);
                    a3.f(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new g(next), 7, (Object) null);
                    s0();
                    return true;
                }
            }
        }
        s0();
        return false;
    }

    /* access modifiers changed from: private */
    public final void p0() {
        if (MfRAMService.R1().N4()) {
            hf.i.j().g(g3.r(), u0.I("sn.stars-crm-post-login"));
        }
    }

    /* access modifiers changed from: private */
    public final void q0(String str, Class<? extends Finishable> cls) {
        if (str != null && cls != null) {
            this.f38959n.put(str, cls);
        }
    }

    /* access modifiers changed from: private */
    public final void r0() {
        a3.f(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new n(this), 7, (Object) null);
        this.f38947b.clear();
        this.f38948c.clear();
        this.f38949d.clear();
    }

    private final boolean w(Class<? extends a> cls) {
        Iterator<a> it = this.f38947b.iterator();
        while (it.hasNext()) {
            if (cls.isInstance(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void x0() {
        if (com.pokerstars.mf.t.f31659i.k(f0.y0())) {
            f4.b bVar = f4.f31157e;
            boolean k10 = f4.k(bVar.a(), "mfprefs_touchid_on", false, 2, (Object) null);
            boolean k11 = f4.k(bVar.a(), "mfprefs_touchid_prompt_done", false, 2, (Object) null);
            if (!k10 && !k11) {
                B();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void y0(BalanceInfo balanceInfo) {
        if (MfRAMService.R1().B3() && balanceInfo.getRealMoneyBalance() < MfLobbyService.n1().H2()) {
            UserInfo F2 = MfRAMService.R1().F2();
            boolean z10 = true;
            if (F2 == null || !F2.getIsRealMoneyOk()) {
                z10 = false;
            }
            if (z10) {
                O();
            }
        }
    }

    public final boolean A() {
        return f0(new kf.e());
    }

    public final boolean B() {
        return f0(new kf.f());
    }

    public final boolean B0(@NotNull Class<? extends a> cls) {
        return this.f38949d.contains(cls);
    }

    public final void C(@NotNull String str) {
        f0(new kf.g(str));
    }

    public final boolean D(String str, String str2, String str3) {
        return f0(new kf.h(str, str2, str3));
    }

    public final boolean E() {
        return f0(new kf.i());
    }

    public final boolean F() {
        return H(this, (a.C0674a) null, 1, (Object) null);
    }

    public final boolean G(a.C0674a aVar) {
        if (!com.pokerstars.mf.t.f31659i.f().A(f0.y0()) || !f4.k(f4.f31157e.a(), "mfprefs_touchid_on", false, 2, (Object) null)) {
            return J(aVar);
        }
        return z();
    }

    public final boolean I() {
        return K(this, (a.C0674a) null, 1, (Object) null);
    }

    public final boolean J(a.C0674a aVar) {
        return f0(new kf.j(aVar));
    }

    public final boolean L(@NotNull String str) {
        return f0(new kf.k(str));
    }

    public final boolean M(@NotNull String str, @NotNull String str2, VectorLimitInfo vectorLimitInfo) {
        return f0(new kf.l(str, str2, vectorLimitInfo));
    }

    public final boolean N(@NotNull String str, @NotNull String str2, @NotNull PYRLoginAction pYRLoginAction) {
        return f0(new kf.m(str, str2, pYRLoginAction));
    }

    public final boolean O() {
        return f0(new kf.n());
    }

    public final boolean P(boolean z10) {
        return R(this, z10, (a.C0674a) null, 2, (Object) null);
    }

    public final boolean Q(boolean z10, a.C0674a aVar) {
        gf.i j10 = ff.a.f38392a.a().j();
        if (j10 != null) {
            return j10.a(z10, new c(aVar));
        }
        this.f38953h = z10;
        Fragment r10 = g3.r();
        if (z10 && !(r10 instanceof ee.b) && !v()) {
            z0(new w(false, 1, (DefaultConstructorMarker) null), false);
        }
        return f0(new kf.o(aVar));
    }

    public final boolean S() {
        return f0(new kf.p());
    }

    public final boolean T() {
        return f0(new kf.q());
    }

    public final boolean U(@NotNull JsonObject jsonObject) {
        return f0(new r(jsonObject));
    }

    public final boolean V() {
        return f0(new s());
    }

    public final boolean W(@NotNull String str, @NotNull String str2) {
        return f0(new kf.t(str, str2));
    }

    public final boolean X() {
        if (MfRAMService.R1().W2()) {
            return A();
        }
        return Y();
    }

    public final boolean Y() {
        return f0(new u());
    }

    public final boolean Z() {
        return f0(new v());
    }

    public final boolean a0(@NotNull String str, @NotNull String str2, String str3, @NotNull ArrayList<String> arrayList) {
        return f0(new kf.w(str, str2, str3, arrayList));
    }

    public final boolean b0() {
        return f0(new x());
    }

    public final boolean c0() {
        return f0(new y());
    }

    public final boolean d0() {
        return f0(new kf.z());
    }

    public final boolean e0(@NotNull String str) {
        return f0(new a0(str));
    }

    public final void g0(@NotNull Class<? extends Finishable> cls) {
        if (cls.isInstance(this.f38950e)) {
            a3.f(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(cls), 7, (Object) null);
            a aVar = this.f38950e;
            if (aVar != null) {
                aVar.finish();
                return;
            }
            return;
        }
        a3.f(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new f(this, cls), 7, (Object) null);
    }

    public final void h0() {
        m0();
    }

    public final a i0() {
        return this.f38950e;
    }

    public final boolean k0() {
        return this.f38946a;
    }

    public final boolean n0() {
        return this.f38953h;
    }

    public final void o0() {
        if (!this.f38947b.isEmpty()) {
            a3 a3Var = a3.f30956a;
            a3.f(a3Var, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0676l(this), 7, (Object) null);
            a pop = this.f38947b.pop();
            this.f38950e = pop;
            if (pop != null) {
                pop.n();
            }
            m0();
            a3.f(a3Var, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new m(this), 7, (Object) null);
        }
    }

    public final void s0() {
        if (k1.PENDING_COMMAND_TIMER.on() && (!this.f38948c.isEmpty())) {
            f0.M.postDelayed(new k(this), 1000);
        }
    }

    public final void u(boolean z10, a.C0674a aVar) {
        int i10;
        if (!w(u.class)) {
            Iterator<a> it = this.f38947b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i10 = -1;
                    break;
                }
                a next = it.next();
                if (next instanceof w) {
                    i10 = (this.f38947b.size() - this.f38947b.search(next)) + 1;
                    break;
                }
            }
            if (-1 < i10) {
                this.f38947b.add(i10, new u(z10, aVar));
                a3.f(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(this), 7, (Object) null);
            }
        }
    }

    public final void u0(a.C0674a aVar) {
        a aVar2 = this.f38950e;
        if (aVar2 != null) {
            aVar2.A(aVar);
        }
    }

    public final boolean v() {
        return (this.f38950e instanceof n0) || w(n0.class);
    }

    public final void v0() {
        this.f38946a = true;
    }

    public final void w0(boolean z10) {
        this.f38946a = z10;
    }

    public final boolean x() {
        return f0(new kf.b());
    }

    public final boolean y() {
        return f0(new kf.c());
    }

    public final boolean z() {
        return f0(new kf.d());
    }

    public final void z0(@NotNull a aVar, boolean z10) {
        Class<?> cls;
        a aVar2;
        a aVar3 = this.f38950e;
        if (aVar3 != null) {
            cls = aVar3.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(cls, aVar.getClass()) || !(aVar instanceof n0)) {
            a3 a3Var = a3.f30956a;
            a3.f(a3Var, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new o(aVar, this), 7, (Object) null);
            if (z10 && (aVar2 = this.f38950e) != null) {
                this.f38947b.add(aVar2);
            }
            this.f38950e = aVar;
            aVar.n();
            m0();
            a3.f(a3Var, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new p(aVar, this), 7, (Object) null);
            this.f38949d.add(aVar.getClass());
        }
    }
}
