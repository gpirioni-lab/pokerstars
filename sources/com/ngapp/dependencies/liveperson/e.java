package com.ngapp.dependencies.liveperson;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ngapp.dependencies.liveperson.d;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import uk.pokerstars.casino.R;

public final class e extends q {
    @NotNull
    public static final a R = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public boolean O;
    @NotNull
    private final b P = new b();
    @NotNull
    private final MfLivePersonDelegate Q = new i(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b implements NavigationBarDelegate {
        public /* synthetic */ List getLeftButtons() {
            return com.pokerstars.mpbba.api.e.a(this);
        }

        public /* synthetic */ List getRightButtons() {
            return com.pokerstars.mpbba.api.e.b(this);
        }

        @NotNull
        public String getTitleText() {
            return y6.f("sn.live_person");
        }

        public /* synthetic */ View getTitleView() {
            return com.pokerstars.mpbba.api.e.d(this);
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f21270a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.ngapp.dependencies.liveperson.d$m[] r0 = com.ngapp.dependencies.liveperson.d.m.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.PENDING_AUTH     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.PENDING_UNAUTH     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.PENDING_LOG_OUT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f21270a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ngapp.dependencies.liveperson.e.c.<clinit>():void");
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f21271l = new d();

        d() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "MfLivePersonContainerFragment.createLpFragment() when MfLivePerson has not been initialized";
        }
    }

    /* renamed from: com.ngapp.dependencies.liveperson.e$e  reason: collision with other inner class name */
    static final class C0295e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f21272l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0295e(boolean z10) {
            super(0);
            this.f21272l = z10;
        }

        @NotNull
        public final String invoke() {
            boolean z10 = this.f21272l;
            return "MfLivePersonContainerFragment.createLpFragment() livePersonAlreadyAdded " + z10;
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d.m f21273l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(d.m mVar) {
            super(0);
            this.f21273l = mVar;
        }

        @NotNull
        public final String invoke() {
            String name = this.f21273l.name();
            return "MfLivePersonContainerFragment.createLpFragment() livePersonAlreadyAdded " + name;
        }
    }

    public static final class g extends d.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f21274a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f21275b;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f21276l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePersonContainerFragment is not attached - can't create UI";
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f21277l = new b();

            b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePersonContainerFragment state saved - can't create UI";
            }
        }

        static final class c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ bc.a f21278l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ gc.a f21279m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(bc.a aVar, gc.a aVar2) {
                super(0);
                this.f21278l = aVar;
                this.f21279m = aVar2;
            }

            @NotNull
            public final String invoke() {
                String a10 = this.f21278l.a();
                String e10 = this.f21278l.e();
                String c10 = this.f21278l.c();
                String b10 = this.f21278l.b();
                String b11 = this.f21279m.b();
                String c11 = this.f21279m.c();
                String d10 = this.f21278l.d();
                return "CampaignInfo - campaignId: " + a10 + ", engagementId " + e10 + ", contextId " + c10 + ", connectorId " + b10 + ", sessionId " + b11 + ", visitorId " + c11 + " conversationId " + d10;
            }
        }

        static final class d extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Throwable f21280l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(Throwable th2) {
                super(0);
                this.f21280l = th2;
            }

            @NotNull
            public final String invoke() {
                String name = this.f21280l.getClass().getName();
                String message = this.f21280l.getMessage();
                return "Error setCampaignInfo() - " + name + " -  " + message;
            }
        }

        /* renamed from: com.ngapp.dependencies.liveperson.e$g$e  reason: collision with other inner class name */
        static final class C0296e extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0296e f21281l = new C0296e();

            C0296e() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "LivePerson.getConversationFragment()";
            }
        }

        static final class f extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final f f21282l = new f();

            f() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "LivePerson.getConversationFragment() returned fragment, adding to layout";
            }
        }

        /* renamed from: com.ngapp.dependencies.liveperson.e$g$g  reason: collision with other inner class name */
        static final class C0297g extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0297g f21283l = new C0297g();

            C0297g() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "LivePerson.getConversationFragment() returned null";
            }
        }

        g(e eVar, d dVar) {
            this.f21274a = eVar;
            this.f21275b = dVar;
        }

        public void a(String str, gc.a aVar) {
            List<bc.a> d10;
            bc.a aVar2;
            gc.a aVar3 = aVar;
            super.a(str, aVar);
            if (this.f21274a.getHost() == null) {
                a3.M(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f21276l, 6, (Object) null);
            } else if (this.f21274a.isStateSaved()) {
                a3.M(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, b.f21277l, 6, (Object) null);
            } else {
                com.liveperson.infra.d dVar = new com.liveperson.infra.d();
                if (!(aVar3 == null || (d10 = aVar.d()) == null || (aVar2 = (bc.a) z.k0(d10, 0)) == null)) {
                    try {
                        a3.J(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(aVar2, aVar3), 6, (Object) null);
                        dVar.h(new com.liveperson.infra.b(Long.valueOf(Long.parseLong(aVar2.a())), Long.valueOf(Long.parseLong(aVar2.e())), aVar2.c(), aVar2.b(), aVar.b(), aVar.c()));
                    } catch (Throwable th2) {
                        a3.F(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new d(th2), 6, (Object) null);
                        Unit unit = Unit.f39065a;
                    }
                }
                a3 a3Var = a3.f30956a;
                com.pokerstars.mf.f fVar = com.pokerstars.mf.f.LIVE_PERSON;
                a3.f(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, C0296e.f21281l, 6, (Object) null);
                Fragment c10 = pb.a.c(this.f21275b.u(str), dVar);
                if (c10 != null) {
                    e eVar = this.f21274a;
                    a3.J(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, f.f21282l, 6, (Object) null);
                    eVar.getChildFragmentManager().q().q(R.id.live_person_fragment_container, c10).j();
                } else {
                    a3.M(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, C0297g.f21283l, 6, (Object) null);
                }
                Bundle arguments = this.f21274a.getArguments();
                if (arguments != null) {
                    arguments.putBoolean("LivePersonAdded", true);
                }
                this.f21274a.setArguments(arguments);
            }
        }

        public void b() {
            super.b();
            this.f21274a.J0();
        }

        @NotNull
        public String c() {
            Bundle arguments = this.f21274a.getArguments();
            String string = arguments != null ? arguments.getString("LIVE_PERSON_SOURCE_ARG") : null;
            return string == null ? super.c() : string;
        }
    }

    public static final class h extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f21284a;

        h(e eVar) {
            this.f21284a = eVar;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                this.f21284a.J0();
            }
        }
    }

    public static final class i extends MfLivePersonDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f21285a;

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f21286a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    com.ngapp.dependencies.liveperson.d$m[] r0 = com.ngapp.dependencies.liveperson.d.m.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.INITIALIZED_AUTH     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.INITIALIZED_UNAUTH     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f21286a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ngapp.dependencies.liveperson.e.i.a.<clinit>():void");
            }
        }

        i(e eVar) {
            this.f21285a = eVar;
        }

        public void b(@NotNull d.m mVar) {
            if (this.f21285a.O) {
                int i10 = a.f21286a[mVar.ordinal()];
                if (i10 == 1 || i10 == 2) {
                    this.f21285a.O = false;
                    this.f21285a.I0();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void I0() {
        d L0 = L0();
        if (L0 == null) {
            a3.M(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, d.f21271l, 6, (Object) null);
            J0();
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            boolean z10 = arguments.getBoolean("LivePersonAdded", false);
            a3.f(a3.f30956a, arguments, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0295e(z10), 6, (Object) null);
            if (z10) {
                return;
            }
        }
        d.m w10 = L0.w();
        int i10 = c.f21270a[w10.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            this.O = true;
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new f(w10), 6, (Object) null);
            return;
        }
        L0.z(new g(this, L0));
    }

    /* access modifiers changed from: private */
    public final void J0() {
        g3.h(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    private final d L0() {
        return b.f21182a.c();
    }

    @NotNull
    public final e K0(String str) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBoolean("LivePersonAdded", false);
        if (str != null) {
            arguments.putString("LIVE_PERSON_SOURCE_ARG", str);
        }
        setArguments(arguments);
        return this;
    }

    @NotNull
    public NavigationBarDelegate getNavigationBarDelegate() {
        return this.P;
    }

    @NotNull
    public String i0() {
        return "sn.live_person";
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        d L0 = L0();
        if (L0 != null) {
            L0.a(this.Q);
        }
        View inflate = layoutInflater.inflate(R.layout.live_person_fragment, viewGroup, false);
        I0();
        return inflate;
    }

    public void onDestroyView() {
        d L0 = L0();
        if (L0 != null) {
            L0.c(this.Q);
        }
        super.onDestroyView();
    }

    public boolean shouldClose() {
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new h(this);
    }
}
