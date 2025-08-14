package de;

import ae.o0;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.r;
import com.pokerstars.casinog.views.ExoPlayerView;
import com.pokerstars.casinog.views.MfGridLayoutManager;
import com.pokerstars.mf.MfCasinoRacesServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mppoker.GameManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import vf.k0;
import we.g0;
import we.p1;

public final class c0 extends r implements k0.a {
    @NotNull

    /* renamed from: m0  reason: collision with root package name */
    public static final a f24950m0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public o0 Z;

    /* renamed from: a0  reason: collision with root package name */
    private w2 f24951a0;

    /* renamed from: f0  reason: collision with root package name */
    private MfCasinoRacesServiceDelegate f24952f0;

    /* renamed from: g0  reason: collision with root package name */
    private int f24953g0;

    /* renamed from: h0  reason: collision with root package name */
    private String f24954h0;

    /* renamed from: i0  reason: collision with root package name */
    private boolean f24955i0;
    @NotNull

    /* renamed from: j0  reason: collision with root package name */
    private String f24956j0 = "";

    /* renamed from: k0  reason: collision with root package name */
    private boolean f24957k0;
    @NotNull

    /* renamed from: l0  reason: collision with root package name */
    private final m f24958l0 = o.a(b.f24959l);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ c0 c(a aVar, int i10, Long l10, boolean z10, String str, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                l10 = null;
            }
            if ((i11 & 4) != 0) {
                z10 = false;
            }
            if ((i11 & 8) != 0) {
                str = "";
            }
            return aVar.b(i10, l10, z10, str);
        }

        @NotNull
        public final c0 a(int i10, Long l10) {
            return c(this, i10, l10, false, (String) null, 12, (Object) null);
        }

        @NotNull
        public final c0 b(int i10, Long l10, boolean z10, @NotNull String str) {
            String str2;
            c0 c0Var = new c0();
            Bundle bundle = new Bundle();
            bundle.putInt("KEY_SCREEN", i10);
            if (l10 == null || (str2 = l10.toString()) == null) {
                str2 = "-1";
            }
            bundle.putString("KEY_RACE_ID", str2);
            bundle.putBoolean("KEY_IS_LOBBY_WIDGET", z10);
            bundle.putString("KEY_STYLE", str);
            c0Var.setArguments(bundle);
            return c0Var;
        }
    }

    static final class b extends t implements Function0<Comparator<mf.a>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f24959l = new b();

        b() {
            super(0);
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0050, code lost:
            if (r8.k().b() > r9.k().b()) goto L_0x00aa;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0088, code lost:
            if (r8.k().b() > r9.k().b()) goto L_0x00aa;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0095, code lost:
            if (r8.A() < r9.A()) goto L_0x00aa;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a8, code lost:
            if (r8.z().ordinal() > r9.z().ordinal()) goto L_0x00aa;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final int c(int r5, int r6, int r7, mf.a r8, mf.a r9) {
            /*
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
                if (r0 != 0) goto L_0x00ad
                mf.a$b r0 = r8.z()
                mf.a$b r1 = r9.z()
                if (r0 != r1) goto L_0x0098
                long r0 = r8.A()
                long r2 = r9.A()
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto L_0x008b
                boolean r0 = r8.t()
                if (r0 == 0) goto L_0x0053
                boolean r0 = r9.t()
                if (r0 == 0) goto L_0x0053
                mf.c r0 = r8.k()
                long r0 = r0.b()
                mf.c r2 = r9.k()
                long r2 = r2.b()
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto L_0x003e
                goto L_0x00ad
            L_0x003e:
                mf.c r5 = r8.k()
                long r0 = r5.b()
                mf.c r5 = r9.k()
                long r8 = r5.b()
                int r5 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                if (r5 <= 0) goto L_0x00ac
                goto L_0x00aa
            L_0x0053:
                boolean r0 = r8.t()
                if (r0 == 0) goto L_0x005a
                goto L_0x00aa
            L_0x005a:
                boolean r0 = r9.t()
                if (r0 == 0) goto L_0x0061
                goto L_0x00ac
            L_0x0061:
                mf.c r0 = r8.k()
                long r0 = r0.b()
                mf.c r2 = r9.k()
                long r2 = r2.b()
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto L_0x0076
                goto L_0x00ad
            L_0x0076:
                mf.c r5 = r8.k()
                long r0 = r5.b()
                mf.c r5 = r9.k()
                long r8 = r5.b()
                int r5 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                if (r5 <= 0) goto L_0x00ac
                goto L_0x00aa
            L_0x008b:
                long r0 = r8.A()
                long r8 = r9.A()
                int r5 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                if (r5 >= 0) goto L_0x00ac
                goto L_0x00aa
            L_0x0098:
                mf.a$b r5 = r8.z()
                int r5 = r5.ordinal()
                mf.a$b r8 = r9.z()
                int r8 = r8.ordinal()
                if (r5 <= r8) goto L_0x00ac
            L_0x00aa:
                r5 = r6
                goto L_0x00ad
            L_0x00ac:
                r5 = r7
            L_0x00ad:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: de.c0.b.c(int, int, int, mf.a, mf.a):int");
        }

        @NotNull
        /* renamed from: b */
        public final Comparator<mf.a> invoke() {
            return new d0(0, -1, 1);
        }
    }

    public static final class c extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ o0 f24960e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ c0 f24961f;

        c(o0 o0Var, c0 c0Var) {
            this.f24960e = o0Var;
            this.f24961f = c0Var;
        }

        public int f(int i10) {
            Integer num;
            boolean z10;
            RecyclerView.h adapter = this.f24960e.f19955e.getAdapter();
            if (adapter != null) {
                num = Integer.valueOf(adapter.getItemViewType(i10));
            } else {
                num = null;
            }
            if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 4)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return this.f24961f.c1();
            }
            return 1;
        }
    }

    public static final class d extends MfCasinoRacesServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f24962a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ nd.h f24963b;

        d(c0 c0Var, nd.h hVar) {
            this.f24962a = c0Var;
            this.f24963b = hVar;
        }

        public void c() {
            ImageView imageView;
            int i10;
            List a12 = this.f24962a.h1();
            this.f24963b.J(a12);
            o0 Y0 = this.f24962a.Z;
            if (Y0 != null) {
                imageView = Y0.f19953c;
            } else {
                imageView = null;
            }
            if (imageView != null) {
                if (a12.isEmpty()) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                imageView.setVisibility(i10);
            }
            this.f24962a.j1();
        }
    }

    public static final class e extends MfCasinoRacesServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f24964a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ nd.h f24965b;

        e(c0 c0Var, nd.h hVar) {
            this.f24964a = c0Var;
            this.f24965b = hVar;
        }

        public void c() {
            ImageView imageView;
            int i10;
            List a12 = this.f24964a.h1();
            this.f24965b.J(a12);
            o0 Y0 = this.f24964a.Z;
            if (Y0 != null) {
                imageView = Y0.f19953c;
            } else {
                imageView = null;
            }
            if (imageView != null) {
                if (a12.isEmpty()) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                imageView.setVisibility(i10);
            }
            this.f24964a.j1();
        }
    }

    public static final class f extends MfCasinoRacesServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f24966a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ nd.h f24967b;

        f(c0 c0Var, nd.h hVar) {
            this.f24966a = c0Var;
            this.f24967b = hVar;
        }

        public void c() {
            ImageView imageView;
            int i10;
            List a12 = this.f24966a.h1();
            this.f24967b.J(a12);
            o0 Y0 = this.f24966a.Z;
            if (Y0 != null) {
                imageView = Y0.f19953c;
            } else {
                imageView = null;
            }
            if (imageView != null) {
                if (a12.isEmpty()) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                imageView.setVisibility(i10);
            }
            this.f24966a.j1();
        }
    }

    public static final class g extends MfCasinoRacesServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f24968a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c0 f24969b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ nd.h f24970c;

        g(String str, c0 c0Var, nd.h hVar) {
            this.f24968a = str;
            this.f24969b = c0Var;
            this.f24970c = hVar;
        }

        private final void e() {
            this.f24970c.J(this.f24969b.h1());
            this.f24969b.j1();
        }

        public void c() {
            e();
        }

        public void d(@NotNull String str) {
            if (Intrinsics.a(str, this.f24968a)) {
                e();
            }
        }
    }

    static final class h extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c0 f24971l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(c0 c0Var) {
            super(0);
            this.f24971l = c0Var;
        }

        public final void invoke() {
            g3.h(this.f24971l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }

    public static final class i<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.a(Long.valueOf(((mf.a) t11).a()), Long.valueOf(((mf.a) t10).a()));
        }
    }

    public static final class j extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f24972a;

        j(c0 c0Var) {
            this.f24972a = c0Var;
        }

        public void g(boolean z10) {
            if (!z10) {
                this.f24972a.j1();
            }
        }
    }

    /* access modifiers changed from: private */
    public final int c1() {
        if (this.f24953g0 == 3) {
            return 1;
        }
        return g0.j(getResources());
    }

    private final Comparator<mf.a> d1() {
        return (Comparator) this.f24958l0.getValue();
    }

    private final int e1() {
        JsonObject u10 = w1.u(MfLobbyService.n1().t0(), "casino_races");
        if (we.j.e(u10)) {
            return Integer.parseInt(p1.E(w1.z(u10, "max_count"), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE));
        }
        return 1;
    }

    @NotNull
    public static final c0 f1(int i10, Long l10) {
        return f24950m0.a(i10, l10);
    }

    private final void g1() {
        w2 w2Var = this.f24951a0;
        if (w2Var != null) {
            w2Var.b();
        }
        this.f24951a0 = null;
        MfCasinoRacesServiceDelegate mfCasinoRacesServiceDelegate = this.f24952f0;
        if (mfCasinoRacesServiceDelegate != null) {
            mfCasinoRacesServiceDelegate.b();
        }
        this.f24952f0 = null;
    }

    /* access modifiers changed from: private */
    public final List<mf.a> h1() {
        List list;
        int i10 = this.f24953g0;
        if (i10 == 0) {
            try {
                if (!this.f24955i0) {
                    List<mf.a> T = MfCasinoRacesProvider.f31049a.T();
                    ArrayList arrayList = new ArrayList();
                    for (T next : T) {
                        if (((mf.a) next).v()) {
                            arrayList.add(next);
                        }
                    }
                    list = z.L0(arrayList, d1());
                } else {
                    List<mf.a> T2 = MfCasinoRacesProvider.f31049a.T();
                    ArrayList arrayList2 = new ArrayList();
                    for (T next2 : T2) {
                        if (((mf.a) next2).v()) {
                            arrayList2.add(next2);
                        }
                    }
                    list = z.M0(z.L0(arrayList2, d1()), e1());
                }
            } catch (IllegalArgumentException e10) {
                boolean z10 = this.f24955i0;
                d1.g(e10, "Casino Races Comparator for SCREEN_NEXT_RACES, isLobbyWidget: " + z10);
                list = r.j();
            }
        } else if (i10 == 1) {
            try {
                List<mf.a> V = MfCasinoRacesProvider.f31049a.V();
                ArrayList arrayList3 = new ArrayList();
                for (T next3 : V) {
                    if (!((mf.a) next3).s()) {
                        arrayList3.add(next3);
                    }
                }
                list = z.L0(arrayList3, d1());
            } catch (IllegalArgumentException e11) {
                boolean z11 = this.f24955i0;
                d1.g(e11, "Casino Races Comparator for SCREEN_USER_RACES, isLobbyWidget: " + z11);
                list = r.j();
            }
        } else if (i10 == 2) {
            List<mf.a> V2 = MfCasinoRacesProvider.f31049a.V();
            ArrayList arrayList4 = new ArrayList();
            for (T next4 : V2) {
                if (((mf.a) next4).s()) {
                    arrayList4.add(next4);
                }
            }
            list = z.M0(z.L0(arrayList4, new i()), 10);
        } else if (i10 != 3) {
            list = r.j();
        } else {
            String str = this.f24954h0;
            if (str == null || Intrinsics.a(str, "-1")) {
                list = r.j();
            } else {
                List<mf.a> T3 = MfCasinoRacesProvider.f31049a.T();
                ArrayList arrayList5 = new ArrayList();
                for (T next5 : T3) {
                    if (Intrinsics.a(((mf.a) next5).c(), str)) {
                        arrayList5.add(next5);
                    }
                }
                if (arrayList5.isEmpty()) {
                    List<mf.a> V3 = MfCasinoRacesProvider.f31049a.V();
                    arrayList5 = new ArrayList();
                    for (T next6 : V3) {
                        if (Intrinsics.a(((mf.a) next6).c(), str)) {
                            arrayList5.add(next6);
                        }
                    }
                }
                list = arrayList5;
            }
        }
        return z.V0(list);
    }

    private final void i1() {
        this.f24951a0 = new j(this);
    }

    /* access modifiers changed from: private */
    public final void j1() {
        boolean z10;
        o0 o0Var = this.Z;
        if (o0Var == null) {
            return;
        }
        if (!t1.n()) {
            o0Var.f19952b.setVisibility(8);
            o0Var.f19955e.setVisibility(8);
            return;
        }
        List<mf.a> T = MfCasinoRacesProvider.f31049a.T();
        if (!(T instanceof Collection) || !T.isEmpty()) {
            Iterator<T> it = T.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((mf.a) it.next()).v()) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        z10 = false;
        if (!z10) {
            o0Var.f19957g.setText(z2.r("TXTMOB_We_are_out_of_fuel", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            o0Var.f19956f.setText(z2.r("TXTMOB_We_are_taking_a_short_stop_to__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            o0Var.f19952b.setVisibility(0);
            o0Var.f19955e.setVisibility(8);
            MfCasinoRacesProvider.f31049a.C0(false);
            boolean k10 = b2.k("show_out_of_fuel_video", true, false, 4, (Object) null);
            this.f24957k0 = k10;
            k1(k10);
            return;
        }
        o0Var.f19952b.setVisibility(8);
        o0Var.f19955e.setVisibility(0);
        this.f24957k0 = false;
        k1(false);
    }

    private final void k1(boolean z10) {
        Context context;
        int identifier;
        o0 o0Var = this.Z;
        if (o0Var == null) {
            return;
        }
        if (z10) {
            if (o0Var.f19958h.getVisibility() == 0 && !o0Var.f19958h.e() && isResumed() && (context = getContext()) != null && (identifier = getResources().getIdentifier(w1.O(y7.e().h("races_out_of_fuel_video"), "refuel_animation"), "raw", context.getPackageName())) != 0) {
                o0Var.f19958h.setPlayer(new ExoPlayer.Builder(context).build());
                ExoPlayerView.d(o0Var.f19958h, context, true, false, (ExoPlayer) null, 12, (Object) null);
                o0Var.f19958h.j("android.resource://" + w.f31748c.a() + "/" + identifier);
                o0Var.f19958h.setResizeMode(0);
                o0Var.f19958h.h();
                o0Var.f19958h.i();
            }
        } else if (o0Var.f19958h.e()) {
            o0Var.f19958h.m();
        }
    }

    public void C(int i10, @NotNull vf.b bVar, boolean z10) {
        k0.a.C0702a.h(this, i10, bVar, z10);
    }

    public void D(int i10, int i11, boolean z10) {
        k0.a.C0702a.o(this, i10, i11, z10);
    }

    public void G() {
        k0.a.C0702a.b(this);
    }

    public void J(long j10) {
        k0.a.C0702a.g(this, j10);
    }

    public void K(long j10) {
        k0.a.C0702a.j(this, j10);
    }

    public void L() {
        k0.a.C0702a.p(this);
    }

    public void S() {
        k0.a.C0702a.n(this);
    }

    public void T(long j10, @NotNull GameManager.Message message) {
        k0.a.C0702a.y(this, j10, message);
    }

    public void V(int i10) {
        k0.a.C0702a.v(this, i10);
    }

    public void W() {
        k0.a.C0702a.t(this);
    }

    public void X() {
        k0.a.C0702a.c(this);
    }

    public void Z(int i10, boolean z10) {
        k0.a.C0702a.e(this, i10, z10);
    }

    public void d0(@NotNull vf.b bVar, int i10) {
        if (g0.F()) {
            g3.h(this, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
        }
    }

    public List<View> getLeftButtons() {
        return null;
    }

    public List<View> getRightButtons() {
        return null;
    }

    public String getTitleText() {
        String str = this.f24954h0;
        if (str == null || Intrinsics.a(str, "-1")) {
            return null;
        }
        List<mf.a> h12 = h1();
        if (!h12.isEmpty()) {
            return h12.get(0).g();
        }
        return null;
    }

    public void h0(long j10) {
        k0.a.C0702a.r(this, j10);
    }

    @NotNull
    public String i0() {
        int i10 = this.f24953g0;
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "sn.casinoraces.lobby" : "sn.casinoraces.leaderboard" : "sn.casinoraces.completed" : "sn.casinoraces.myraces" : "sn.casinoraces.next";
    }

    public boolean isTabBarVisible() {
        return this.f24954h0 == null;
    }

    public void j0(@NotNull vf.b bVar) {
        k0.a.C0702a.m(this, bVar);
    }

    public void k0() {
        k0.a.C0702a.w(this);
    }

    public void n0(@NotNull String str) {
        k0.a.C0702a.k(this, str);
    }

    public void o0() {
        k0.a.C0702a.a(this);
    }

    public void onAttach(@NotNull Context context) {
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f24953g0 = arguments.getInt("KEY_SCREEN");
            this.f24954h0 = arguments.getString("KEY_RACE_ID", "-1");
            this.f24955i0 = arguments.getBoolean("KEY_IS_LOBBY_WIDGET", false);
            this.f24956j0 = arguments.getString("KEY_STYLE", "");
        }
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        RecyclerView.p pVar;
        RecyclerView recyclerView;
        super.onConfigurationChanged(configuration);
        o0 o0Var = this.Z;
        GridLayoutManager gridLayoutManager = null;
        if (o0Var == null || (recyclerView = o0Var.f19955e) == null) {
            pVar = null;
        } else {
            pVar = recyclerView.getLayoutManager();
        }
        if (pVar instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) pVar;
        }
        if (gridLayoutManager != null) {
            gridLayoutManager.r(c1());
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        k0.h(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        o0 c10 = o0.c(layoutInflater, viewGroup, false);
        this.Z = c10;
        return c10.b();
    }

    public void onDestroy() {
        k0.T(this);
        super.onDestroy();
    }

    public void onDestroyView() {
        this.Z = null;
        super.onDestroyView();
        g1();
    }

    public void onFocusChanged(@NotNull Fragment fragment, boolean z10) {
        k0.a.C0702a.d(this, fragment, z10);
    }

    public void onPause() {
        super.onPause();
        k1(false);
    }

    public void onResume() {
        super.onResume();
        if (this.f24957k0) {
            k1(true);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        String str2;
        super.onViewCreated(view, bundle);
        i1();
        JsonElement h10 = y7.e().h("races_bgnd_color_completed");
        JsonElement h11 = y7.e().h("races_bgnd_color_active");
        j1();
        o0 o0Var = this.Z;
        if (o0Var != null) {
            int i10 = 0;
            if (this.f24955i0) {
                o0Var.f19953c.setImageResource(0);
            } else {
                int i11 = this.f24953g0;
                if (i11 == 2) {
                    o0Var.f19954d.setBackgroundColor(com.pokerstars.casinog.views.d.f30691a.c0(h10));
                    o0Var.f19953c.setImageResource(k1.ic_races_watermark_grey);
                } else if (i11 != 3) {
                    o0Var.f19954d.setBackgroundColor(com.pokerstars.casinog.views.d.f30691a.c0(h11));
                    o0Var.f19953c.setImageResource(k1.ic_races_watermark_grey);
                } else {
                    o0Var.f19954d.setBackgroundColor(com.pokerstars.casinog.views.d.f30691a.c0(h10));
                }
            }
            RecyclerView recyclerView = o0Var.f19955e;
            MfGridLayoutManager mfGridLayoutManager = new MfGridLayoutManager(getContext(), c1());
            mfGridLayoutManager.s(new c(o0Var, this));
            recyclerView.setLayoutManager(mfGridLayoutManager);
            List<mf.a> h12 = h1();
            int i12 = this.f24953g0;
            if (i12 == 0) {
                nd.h hVar = new nd.h(h12, true, false, this.f24955i0, (Function0) null, 20, (DefaultConstructorMarker) null);
                o0Var.f19955e.setAdapter(hVar);
                ImageView imageView = o0Var.f19953c;
                if (!h12.isEmpty()) {
                    i10 = 4;
                }
                imageView.setVisibility(i10);
                this.f24952f0 = new d(this, hVar);
            } else if (i12 == 1) {
                nd.h hVar2 = new nd.h(h12, false, false, this.f24955i0, (Function0) null, 22, (DefaultConstructorMarker) null);
                o0Var.f19955e.setAdapter(hVar2);
                ImageView imageView2 = o0Var.f19953c;
                if (!h12.isEmpty()) {
                    i10 = 4;
                }
                imageView2.setVisibility(i10);
                this.f24952f0 = new e(this, hVar2);
            } else if (i12 == 2) {
                nd.h hVar3 = new nd.h(h12, false, false, this.f24955i0, (Function0) null, 22, (DefaultConstructorMarker) null);
                o0Var.f19955e.setAdapter(hVar3);
                ImageView imageView3 = o0Var.f19953c;
                if (!h12.isEmpty()) {
                    i10 = 4;
                }
                imageView3.setVisibility(i10);
                this.f24952f0 = new f(this, hVar3);
            } else if (i12 == 3 && (str2 = this.f24954h0) != null && !Intrinsics.a(str2, "-1")) {
                nd.h hVar4 = new nd.h(h12, false, true, this.f24955i0, new h(this), 2, (DefaultConstructorMarker) null);
                o0Var.f19955e.setAdapter(hVar4);
                o0Var.f19955e.addItemDecoration(new qd.g(hVar4));
                this.f24952f0 = new g(str2, this, hVar4);
                MfCasinoRacesProvider.f31049a.Q0(str2);
            }
        }
        if (!this.f24955i0 || !p1.u(this.f24956j0)) {
            str = "races-fragment";
        } else {
            str = this.f24956j0;
        }
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h(str)));
    }

    public void p0(long j10, @NotNull GameManager.Message message) {
        k0.a.C0702a.q(this, j10, message);
    }

    public void s0() {
        k0.a.C0702a.x(this);
    }

    public void t0(boolean z10) {
        k0.a.C0702a.u(this, z10);
    }

    public void w0() {
        k0.a.C0702a.s(this);
    }

    public void x() {
        k0.a.C0702a.l(this);
    }

    public void z(int i10) {
        k0.a.C0702a.f(this, i10);
    }
}
