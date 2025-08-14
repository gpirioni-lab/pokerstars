package cf;

import ae.a3;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.casinog.views.MosaicLayoutManager;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.k3;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.v0;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.HomeGamesProvider;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.VectorString;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.r1;
import ln.c1;
import ln.k2;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import nd.h0;
import org.jetbrains.annotations.NotNull;
import sk.u;
import vf.q;
import we.g0;
import we.z;

public class z2 extends n {
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final a f30287v = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final String f30288e;

    /* renamed from: f  reason: collision with root package name */
    private String f30289f;

    /* renamed from: g  reason: collision with root package name */
    private int f30290g;

    /* renamed from: h  reason: collision with root package name */
    private int f30291h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final JsonObject f30292i;

    /* renamed from: j  reason: collision with root package name */
    private String f30293j = "";

    /* renamed from: k  reason: collision with root package name */
    private oe.d f30294k;

    /* renamed from: l  reason: collision with root package name */
    private long f30295l = -1;

    /* renamed from: m  reason: collision with root package name */
    private int f30296m = -1;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private a3 f30297n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final vf.c f30298o;

    /* renamed from: p  reason: collision with root package name */
    private y f30299p;

    /* renamed from: q  reason: collision with root package name */
    private h0 f30300q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f30301r;

    /* renamed from: s  reason: collision with root package name */
    private final boolean f30302s;

    /* renamed from: t  reason: collision with root package name */
    private final boolean f30303t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public v0 f30304u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f30305l = new b();

        b() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.c();
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.views.viewholders.WidgetLobbyIconsHolder$bind$2", f = "WidgetLobbyIconsHolder.kt", l = {160}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f30306q;

        /* renamed from: r  reason: collision with root package name */
        int f30307r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ JsonObject f30308s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ z2 f30309t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ int f30310u;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ z2 f30311l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(z2 z2Var) {
                super(0);
                this.f30311l = z2Var;
            }

            /* access modifiers changed from: private */
            public static final void b(z2 z2Var) {
                y P = z2Var.P();
                if (P != null) {
                    P.notifyDataSetChanged();
                }
            }

            public final void invoke() {
                f0.M.post(new a3(this.f30311l));
            }
        }

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.views.viewholders.WidgetLobbyIconsHolder$bind$2$2$1", f = "WidgetLobbyIconsHolder.kt", l = {219}, m = "invokeSuspend")
        static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f30312q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ boolean f30313r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ z2 f30314s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ a3 f30315t;

            /* renamed from: u  reason: collision with root package name */
            final /* synthetic */ int f30316u;

            /* renamed from: v  reason: collision with root package name */
            final /* synthetic */ String f30317v;

            /* renamed from: w  reason: collision with root package name */
            final /* synthetic */ JsonObject f30318w;

            /* renamed from: x  reason: collision with root package name */
            final /* synthetic */ int[] f30319x;

            /* renamed from: y  reason: collision with root package name */
            final /* synthetic */ int f30320y;

            /* renamed from: z  reason: collision with root package name */
            final /* synthetic */ JsonObject f30321z;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(boolean z10, z2 z2Var, a3 a3Var, int i10, String str, JsonObject jsonObject, int[] iArr, int i11, JsonObject jsonObject2, kotlin.coroutines.d<? super b> dVar) {
                super(2, dVar);
                this.f30313r = z10;
                this.f30314s = z2Var;
                this.f30315t = a3Var;
                this.f30316u = i10;
                this.f30317v = str;
                this.f30318w = jsonObject;
                this.f30319x = iArr;
                this.f30320y = i11;
                this.f30321z = jsonObject2;
            }

            /* access modifiers changed from: private */
            public static final void n(z2 z2Var, a3 a3Var, View view) {
                long uptimeMillis = SystemClock.uptimeMillis();
                if (z2Var.O() + 600 < uptimeMillis) {
                    z2Var.a0(uptimeMillis);
                    if (k3.f31309b.a(z2Var.J())) {
                        sd.c cVar = sd.c.f28159a;
                        String J = z2Var.J();
                        cVar.q("branded-lobby-" + J);
                    } else {
                        sd.c cVar2 = sd.c.f28159a;
                        String J2 = z2Var.J();
                        cVar2.q("all-games-" + J2);
                    }
                    f0.A0().r0();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("uuid", "action-lobby-show_all");
                    jsonObject.addProperty("d", z2Var.J());
                    jsonObject.addProperty("title", a3Var.f19219h.getText().toString());
                    jsonObject.addProperty("lobby", ((de.h) z2Var.u()).n1());
                    hf.i.j().g(z2Var.u(), jsonObject);
                }
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new b(this.f30313r, this.f30314s, this.f30315t, this.f30316u, this.f30317v, this.f30318w, this.f30319x, this.f30320y, this.f30321z, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                int i10;
                boolean z10;
                RecyclerView.p pVar;
                SpannedGridLayoutManager.c cVar;
                String str;
                HomeGamesProvider e10;
                Object f10 = d.f();
                int i11 = this.f30312q;
                if (i11 == 0) {
                    u.b(obj);
                    if (this.f30313r) {
                        q qVar = q.f40310c;
                        String J = this.f30314s.J();
                        if (J == null || (str = s.a1(J, "poker-", (String) null, 2, (Object) null)) == null) {
                            str = "";
                        }
                        if (qVar.K(str) && (e10 = vf.e.f40132a.e(this.f30314s.N())) != null) {
                            kotlin.coroutines.jvm.internal.b.d(e10.requestUserClubs());
                        }
                    }
                    this.f30315t.f19219h.setVisibility(this.f30316u);
                    this.f30315t.f19219h.setText(this.f30317v);
                    TextView textView = this.f30315t.f19215d;
                    if (w1.I(this.f30318w.get(StyleConstants.PropertyNames.HIDDEN), false)) {
                        i10 = 8;
                    } else {
                        i10 = 0;
                    }
                    textView.setVisibility(i10);
                    String L = this.f30314s.L();
                    if (L == null || L.length() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        this.f30315t.f19214c.setVisibility(0);
                        this.f30315t.f19214c.setText(this.f30314s.L());
                        a3 a3Var = this.f30315t;
                        a3Var.f19214c.setOnClickListener(new b3(this.f30314s, a3Var));
                    } else {
                        this.f30315t.f19215d.setVisibility(8);
                        this.f30315t.f19214c.setVisibility(8);
                        this.f30315t.f19214c.setOnClickListener((View.OnClickListener) null);
                    }
                    while (this.f30315t.f19216e.getItemDecorationCount() > 0) {
                        this.f30315t.f19216e.removeItemDecorationAt(0);
                    }
                    RecyclerView recyclerView = this.f30315t.f19216e;
                    int[] iArr = this.f30319x;
                    recyclerView.addItemDecoration(new qd.d(Arrays.copyOf(iArr, iArr.length)));
                    oe.d T = this.f30314s.T();
                    if (T != null) {
                        if (T.b() == oe.c.HORIZONTAL) {
                            cVar = SpannedGridLayoutManager.c.HORIZONTAL;
                        } else {
                            cVar = SpannedGridLayoutManager.c.VERTICAL;
                        }
                        pVar = new MosaicLayoutManager(cVar, T.d());
                        this.f30314s.E(T, this.f30319x);
                    } else {
                        pVar = new MfLinearLayoutManager(this.f30314s.itemView.getContext(), 0, false);
                    }
                    this.f30315t.f19216e.setLayoutManager(pVar);
                    if (this.f30313r) {
                        this.f30314s.D();
                    } else {
                        z2 z2Var = this.f30314s;
                        int i12 = this.f30320y;
                        JsonObject jsonObject = this.f30321z;
                        String str2 = this.f30317v;
                        this.f30312q = 1;
                        if (z2Var.C(i12, jsonObject, str2, this) == f10) {
                            return f10;
                        }
                    }
                } else if (i11 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this.f30314s.X(this.f30321z, this.f30320y);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(JsonObject jsonObject, z2 z2Var, int i10, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f30308s = jsonObject;
            this.f30309t = z2Var;
            this.f30310u = i10;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f30308s, this.f30309t, this.f30310u, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            boolean z10;
            int i10;
            Object f10 = d.f();
            int i11 = this.f30307r;
            if (i11 == 0) {
                u.b(obj);
                JsonArray n10 = w1.n(this.f30308s, "mosaicRules");
                z2 z2Var = this.f30309t;
                z2Var.g0(z2Var.G(n10, z2Var.f30288e));
                z2 z2Var2 = this.f30309t;
                z2Var2.f30304u = ag.e.f29169a.d(new a(z2Var2));
                a3 H = this.f30309t.H();
                z2 z2Var3 = this.f30309t;
                JsonObject jsonObject = this.f30308s;
                int i12 = this.f30310u;
                z2Var3.Y(w1.N(jsonObject.get("catId")));
                JsonObject u10 = w1.u(MfLobbyService.n1().t0(), "widget-lobby-cell-icons");
                boolean a10 = k3.f31309b.a(z2Var3.J());
                if (a10) {
                    str = "max_poker";
                } else {
                    str = "max";
                }
                z2Var3.f0(w1.K(u10.get("min"), 0));
                z2Var3.e0(m.d(w1.K(u10.get(str), 0), 4));
                String O = w1.O(jsonObject.get("lbl"), "");
                JsonObject L = w1.L(z2Var3.V().get("title"));
                if (O.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    String J = z2Var3.J();
                    if (J != null) {
                        O = s1.s(J);
                    } else {
                        O = null;
                    }
                }
                String str2 = O;
                JsonObject L2 = w1.L(z2Var3.V().get("collection"));
                JsonObject L3 = w1.L(z2Var3.V().get("gameCount"));
                int[] g02 = com.pokerstars.casinog.views.d.g0(w1.O(L2.get("gap"), ""));
                if (w1.I(L.get(StyleConstants.PropertyNames.HIDDEN), false)) {
                    i10 = 8;
                } else if (w1.I(L.get("lblHidden"), false)) {
                    i10 = 4;
                } else {
                    i10 = 0;
                }
                z2Var3.Z(w1.A(jsonObject, ProductAction.ACTION_DETAIL, "title"));
                JsonObject jsonObject2 = L3;
                k2 c10 = c1.c();
                b bVar = new b(a10, z2Var3, H, i10, str2, jsonObject2, g02, i12, jsonObject, (kotlin.coroutines.d<? super b>) null);
                this.f30306q = H;
                this.f30307r = 1;
                if (ln.i.g(c10, bVar, this) == f10) {
                    return f10;
                }
            } else if (i11 == 1) {
                a3 a3Var = (a3) this.f30306q;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    public static final class d implements h0.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z2 f30322a;

        d(z2 z2Var) {
            this.f30322a = z2Var;
        }

        public void a(String str, @NotNull q3 q3Var, @NotNull ListProvider.ItemListInfo itemListInfo, @NotNull String str2) {
            long totalCount = itemListInfo.getTotalCount();
            if (totalCount > 0) {
                this.f30322a.h0(str, totalCount);
                this.f30322a.i0((int) totalCount);
                this.f30322a.itemView.setVisibility(0);
                return;
            }
            this.f30322a.itemView.setVisibility(8);
        }

        public void b(@NotNull List<GameItem> list) {
        }
    }

    public static final class e implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        private int f30323a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a3 f30324b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ViewGroup.LayoutParams f30325c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int[] f30326d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ z2 f30327e;

        e(a3 a3Var, ViewGroup.LayoutParams layoutParams, int[] iArr, z2 z2Var) {
            this.f30324b = a3Var;
            this.f30325c = layoutParams;
            this.f30326d = iArr;
            this.f30327e = z2Var;
        }

        public void onGlobalLayout() {
            int childCount = this.f30324b.f19216e.getChildCount();
            int i10 = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.f30324b.f19216e.getChildAt(i11);
                i10 = (int) m.c((float) i10, childAt.getY() + ((float) childAt.getHeight()));
            }
            if (this.f30323a != i10) {
                this.f30323a = i10;
                this.f30325c.height = i10 + this.f30326d[3];
                y P = this.f30327e.P();
                if (P != null) {
                    P.notifyDataSetChanged();
                }
            }
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.views.viewholders.WidgetLobbyIconsHolder$getGamesForCategory$2", f = "WidgetLobbyIconsHolder.kt", l = {307}, m = "invokeSuspend")
    static final class f extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f30328q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f30329r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ z2 f30330s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ String f30331t;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ z2 f30332l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(z2 z2Var) {
                super(0);
                this.f30332l = z2Var;
            }

            @NotNull
            public final String invoke() {
                String J = this.f30332l.J();
                int S = this.f30332l.S();
                return "Get games from MfGamesCache -> categoryId=" + J + "  Limitation to " + S;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ z2 f30333l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ List<o3> f30334m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ List<o3> f30335n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(z2 z2Var, List<o3> list, List<o3> list2) {
                super(0);
                this.f30333l = z2Var;
                this.f30334m = list;
                this.f30335n = list2;
            }

            @NotNull
            public final String invoke() {
                String J = this.f30333l.J();
                int size = this.f30334m.size();
                int size2 = this.f30335n.size();
                return "Get games from MfGamesCache -> categoryId=" + J + " gamesSize=" + size + "  gamesShownSize=" + size2;
            }
        }

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.views.viewholders.WidgetLobbyIconsHolder$getGamesForCategory$2$3", f = "WidgetLobbyIconsHolder.kt", l = {}, m = "invokeSuspend")
        static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f30336q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ z2 f30337r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ String f30338s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ List<o3> f30339t;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(z2 z2Var, String str, List<o3> list, kotlin.coroutines.d<? super c> dVar) {
                super(2, dVar);
                this.f30337r = z2Var;
                this.f30338s = str;
                this.f30339t = list;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new c(this.f30337r, this.f30338s, this.f30339t, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                int i10;
                Object unused = d.f();
                if (this.f30336q == 0) {
                    u.b(obj);
                    this.f30337r.h0(this.f30338s, (long) this.f30339t.size());
                    this.f30337r.i0(this.f30339t.size());
                    y P = this.f30337r.P();
                    if (P != null) {
                        P.F(this.f30339t);
                    }
                    if (!this.f30337r.K()) {
                        View view = this.f30337r.itemView;
                        if (!this.f30339t.isEmpty()) {
                            i10 = 0;
                        } else {
                            i10 = 8;
                        }
                        view.setVisibility(i10);
                    }
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(z2 z2Var, String str, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f30330s = z2Var;
            this.f30331t = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            f fVar = new f(this.f30330s, this.f30331t, dVar);
            fVar.f30329r = obj;
            return fVar;
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f30328q;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var = (m0) this.f30329r;
                z2 z2Var = this.f30330s;
                List<o3> I = z2Var.I(z2Var.J());
                com.pokerstars.mf.a3 a3Var = com.pokerstars.mf.a3.f30956a;
                com.pokerstars.mf.f fVar = com.pokerstars.mf.f.LOBBIES;
                com.pokerstars.mf.a3.f(a3Var, m0Var, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(this.f30330s), 6, (Object) null);
                z2 z2Var2 = this.f30330s;
                com.pokerstars.mf.a3.f(a3Var, m0Var, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(this.f30330s, I, z2Var2.U(z2Var2.J(), this.f30330s.S())), 6, (Object) null);
                k2 c10 = c1.c();
                c cVar = new c(this.f30330s, this.f30331t, I, (kotlin.coroutines.d<? super c>) null);
                this.f30328q = 1;
                if (ln.i.g(c10, cVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    static final class g extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f30340l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ int f30341m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(String str, int i10) {
            super(0);
            this.f30340l = str;
            this.f30341m = i10;
        }

        @NotNull
        public final String invoke() {
            String str = this.f30340l;
            int i10 = this.f30341m;
            return "Get games from MfGamesCache -> categoryId=" + str + "  Limitation to " + i10;
        }
    }

    public static final class h implements vf.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z2 f30342a;

        h(z2 z2Var) {
            this.f30342a = z2Var;
        }

        public void a() {
            this.f30342a.W();
        }

        public void b(@NotNull Error error) {
        }

        public void c(long j10) {
            this.f30342a.W();
        }
    }

    static final class i extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final i f30343l = new i();

        i() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.a();
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.views.viewholders.WidgetLobbyIconsHolder$setVisibleToUser$1", f = "WidgetLobbyIconsHolder.kt", l = {374}, m = "invokeSuspend")
    static final class j extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f30344q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f30345r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ z2 f30346s;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ z2 f30347l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ List<o3> f30348m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(z2 z2Var, List<o3> list) {
                super(0);
                this.f30347l = z2Var;
                this.f30348m = list;
            }

            @NotNull
            public final String invoke() {
                String J = this.f30347l.J();
                int size = this.f30348m.size();
                return "Get games from MfGamesCache -> categoryId=" + J + "  gamesSize=" + size;
            }
        }

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.views.viewholders.WidgetLobbyIconsHolder$setVisibleToUser$1$2", f = "WidgetLobbyIconsHolder.kt", l = {}, m = "invokeSuspend")
        static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f30349q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ z2 f30350r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ List<o3> f30351s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ String f30352t;

            /* renamed from: u  reason: collision with root package name */
            final /* synthetic */ List<o3> f30353u;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(z2 z2Var, List<o3> list, String str, List<o3> list2, kotlin.coroutines.d<? super b> dVar) {
                super(2, dVar);
                this.f30350r = z2Var;
                this.f30351s = list;
                this.f30352t = str;
                this.f30353u = list2;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new b(this.f30350r, this.f30351s, this.f30352t, this.f30353u, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                int i10;
                Object unused = d.f();
                if (this.f30349q == 0) {
                    u.b(obj);
                    y P = this.f30350r.P();
                    if (P != null) {
                        P.F(this.f30351s);
                    }
                    this.f30350r.h0(this.f30352t, (long) this.f30353u.size());
                    this.f30350r.i0(this.f30353u.size());
                    if (!this.f30350r.K()) {
                        View view = this.f30350r.itemView;
                        if (!this.f30353u.isEmpty()) {
                            i10 = 0;
                        } else {
                            i10 = 8;
                        }
                        view.setVisibility(i10);
                    }
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(z2 z2Var, kotlin.coroutines.d<? super j> dVar) {
            super(2, dVar);
            this.f30346s = z2Var;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            j jVar = new j(this.f30346s, dVar);
            jVar.f30345r = obj;
            return jVar;
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((j) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            Object f10 = d.f();
            int i10 = this.f30344q;
            if (i10 == 0) {
                u.b(obj);
                z2 z2Var = this.f30346s;
                List<o3> I = z2Var.I(z2Var.J());
                com.pokerstars.mf.a3.f(com.pokerstars.mf.a3.f30956a, (m0) this.f30345r, com.pokerstars.mf.f.LOBBIES, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(this.f30346s, I), 6, (Object) null);
                z2 z2Var2 = this.f30346s;
                List x10 = z2Var2.U(z2Var2.J(), this.f30346s.S());
                String J = this.f30346s.J();
                if (J != null) {
                    str = s1.s(J);
                } else {
                    str = null;
                }
                String str2 = str;
                k2 c10 = c1.c();
                b bVar = new b(this.f30346s, x10, str2, I, (kotlin.coroutines.d<? super b>) null);
                this.f30344q = 1;
                if (ln.i.g(c10, bVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    static final class k extends t implements Function1<Integer, com.arasthel.spannedgridlayoutmanager.f> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ oe.d f30354l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ int f30355m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(oe.d dVar, int i10) {
            super(1);
            this.f30354l = dVar;
            this.f30355m = i10;
        }

        @NotNull
        /* renamed from: a */
        public final com.arasthel.spannedgridlayoutmanager.f invoke(Integer num) {
            int i10;
            oe.d dVar = this.f30354l;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            oe.b a10 = dVar.a(i10, this.f30355m);
            return new com.arasthel.spannedgridlayoutmanager.f(a10.d(), a10.b());
        }
    }

    public z2(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        boolean z10;
        this.f30288e = str;
        this.f30297n = a3.a(view);
        this.f30298o = new h(this);
        if (fragment.getLifecycle().b() == m.b.RESUMED) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f30301r = z10;
        view.setVisibility(8);
        RecyclerView.m itemAnimator = this.f30297n.f19216e.getItemAnimator();
        if (itemAnimator instanceof v) {
            ((v) itemAnimator).Q(false);
        }
        this.f30292i = y7.f(str);
        this.f30302s = k1.DYNAMIC_POKER_CATEGORY_NAMES.on();
    }

    /* JADX WARNING: type inference failed for: r13v10, types: [nd.w] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object C(int r12, com.google.gson.JsonObject r13, java.lang.String r14, kotlin.coroutines.d<? super kotlin.Unit> r15) {
        /*
            r11 = this;
            nd.h0 r0 = r11.f30300q
            r1 = 0
            if (r0 == 0) goto L_0x000d
            r0.i0()
            r0 = -1
            r11.f30296m = r0
            r11.f30300q = r1
        L_0x000d:
            int r0 = r11.f30296m
            if (r0 == r12) goto L_0x00ba
            java.lang.String r0 = "detail"
            com.google.gson.JsonElement r0 = r13.get(r0)
            com.google.gson.JsonObject r0 = com.pokerstars.mf.w1.L(r0)
            le.e$a r2 = le.e.Companion
            java.lang.String r3 = "design"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r0, r3)
            java.lang.String r3 = ""
            java.lang.String r0 = we.p1.E(r0, r3)
            le.e r0 = r2.a(r0)
            java.lang.String r2 = "maxItems"
            com.google.gson.JsonElement r13 = r13.get(r2)
            r2 = 2147483647(0x7fffffff, float:NaN)
            int r10 = com.pokerstars.mf.w1.K(r13, r2)
            le.e r13 = le.e.LIVE_CASINO
            r2 = 1
            r4 = 0
            if (r0 != r13) goto L_0x0062
            nd.w r13 = new nd.w
            com.google.gson.JsonObject r0 = r11.f30292i
            java.util.List r3 = kotlin.collections.r.j()
            androidx.fragment.app.Fragment r5 = r11.u()
            if (r5 == 0) goto L_0x0058
            androidx.lifecycle.m r5 = r5.getLifecycle()
            if (r5 == 0) goto L_0x0058
            androidx.lifecycle.m$b r1 = r5.b()
        L_0x0058:
            androidx.lifecycle.m$b r5 = androidx.lifecycle.m.b.RESUMED
            if (r1 != r5) goto L_0x005d
            goto L_0x005e
        L_0x005d:
            r2 = 0
        L_0x005e:
            r13.<init>(r0, r3, r2)
            goto L_0x008e
        L_0x0062:
            nd.g r13 = new nd.g
            java.lang.String r0 = r11.f30289f
            if (r0 != 0) goto L_0x006a
            r5 = r3
            goto L_0x006b
        L_0x006a:
            r5 = r0
        L_0x006b:
            com.google.gson.JsonObject r6 = r11.f30292i
            oe.d r7 = r11.f30294k
            java.util.List r8 = kotlin.collections.r.j()
            androidx.fragment.app.Fragment r0 = r11.u()
            if (r0 == 0) goto L_0x0083
            androidx.lifecycle.m r0 = r0.getLifecycle()
            if (r0 == 0) goto L_0x0083
            androidx.lifecycle.m$b r1 = r0.b()
        L_0x0083:
            androidx.lifecycle.m$b r0 = androidx.lifecycle.m.b.RESUMED
            if (r1 != r0) goto L_0x0089
            r9 = 1
            goto L_0x008a
        L_0x0089:
            r9 = 0
        L_0x008a:
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
        L_0x008e:
            r11.f30299p = r13
            ae.a3 r13 = r11.f30297n
            androidx.recyclerview.widget.RecyclerView r13 = r13.f19216e
            boolean r0 = we.g0.F()
            if (r0 == 0) goto L_0x009d
            r0 = 10
            goto L_0x009e
        L_0x009d:
            r0 = 3
        L_0x009e:
            r13.setItemViewCacheSize(r0)
            ae.a3 r13 = r11.f30297n
            androidx.recyclerview.widget.RecyclerView r13 = r13.f19216e
            cf.y r0 = r11.f30299p
            r13.setAdapter(r0)
            r11.f30296m = r12
            java.lang.Object r12 = r11.M(r14, r15)
            java.lang.Object r13 = vk.d.f()
            if (r12 != r13) goto L_0x00b7
            return r12
        L_0x00b7:
            kotlin.Unit r12 = kotlin.Unit.f39065a
            return r12
        L_0x00ba:
            kotlin.Unit r12 = kotlin.Unit.f39065a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.z2.C(int, com.google.gson.JsonObject, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final List<o3> U(String str, int i10) {
        boolean z10;
        List<o3> I = I(str);
        com.pokerstars.mf.a3.f(com.pokerstars.mf.a3.f30956a, this, com.pokerstars.mf.f.LOBBIES, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new g(str, i10), 6, (Object) null);
        if (i10 < 0 || I.size() < i10) {
            return I;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (T next : I) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.t();
            }
            o3 o3Var = (o3) next;
            if (i11 < this.f30291h) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(next);
            }
            i11 = i12;
        }
        return z.V0(arrayList);
    }

    /* access modifiers changed from: private */
    public final void W() {
        y yVar = this.f30299p;
        if (yVar != null) {
            yVar.notifyDataSetChanged();
        }
        h0 h0Var = this.f30300q;
        if (h0Var != null) {
            h0Var.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public final void h0(String str, long j10) {
        String str2;
        boolean z10;
        a3 a3Var = this.f30297n;
        if ((this.f30302s || r.E(a3Var.f19219h.getText())) && str != null) {
            a3Var.f19219h.setText(str);
        }
        JsonObject L = w1.L(this.f30292i.get("gameCountMore"));
        TextView textView = a3Var.f19215d;
        Context context = textView.getContext();
        int i10 = 0;
        if (context != null) {
            str2 = context.getString(r1.game_count, new Object[]{Long.valueOf(j10)});
        } else {
            str2 = null;
        }
        textView.setText(str2);
        TextView textView2 = a3Var.f19214c;
        if (((long) this.f30290g) > j10) {
            i10 = 8;
        } else if (!w1.I(L.get(StyleConstants.PropertyNames.HIDDEN), true)) {
            String str3 = this.f30293j;
            if (str3 == null || str3.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                String string = a3Var.f19215d.getContext().getString(r1.game_count, new Object[]{Long.valueOf(j10)});
                TextView textView3 = a3Var.f19214c;
                String str4 = this.f30293j;
                textView3.setText(str4 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + string + " >");
            }
        }
        textView2.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public final void D() {
        m.b bVar;
        boolean z10;
        String str;
        int i10;
        m lifecycle;
        h0 h0Var = this.f30300q;
        String str2 = "";
        if (h0Var == null) {
            Fragment u10 = u();
            if (u10 == null || (lifecycle = u10.getLifecycle()) == null) {
                bVar = null;
            } else {
                bVar = lifecycle.b();
            }
            if (bVar == m.b.RESUMED) {
                z10 = true;
            } else {
                z10 = false;
            }
            d dVar = new d(this);
            String str3 = this.f30289f;
            if (str3 == null) {
                str = str2;
            } else {
                str = str3;
            }
            h0 h0Var2 = new h0(str, this.f30291h, this.f30292i, this.f30294k, z10, dVar, (BigInteger) null, (Lobby.WizardRequestData) null, (VectorString) null, (Integer) null, (JsonArray) null, 1984, (DefaultConstructorMarker) null);
            this.f30300q = h0Var2;
            this.f30297n.f19216e.setAdapter(h0Var2);
            RecyclerView recyclerView = this.f30297n.f19216e;
            if (g0.F()) {
                i10 = 10;
            } else {
                i10 = 3;
            }
            recyclerView.setItemViewCacheSize(i10);
        } else if (h0Var != null) {
            String str4 = this.f30289f;
            if (str4 != null) {
                str2 = str4;
            }
            h0Var.E0(str2, this.f30291h, this.f30292i, this.f30294k);
        }
        this.f30296m = -1;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.view.ViewGroup$LayoutParams] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E(oe.d r7, @org.jetbrains.annotations.NotNull int[] r8) {
        /*
            r6 = this;
            ae.a3 r0 = r6.f30297n
            androidx.recyclerview.widget.RecyclerView r1 = r0.f19216e
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            r2 = 0
            if (r7 == 0) goto L_0x0010
            oe.c r3 = r7.b()
            goto L_0x0011
        L_0x0010:
            r3 = r2
        L_0x0011:
            oe.c r4 = oe.c.HORIZONTAL
            if (r3 != r4) goto L_0x00bf
            com.pokerstars.mf.k1 r8 = com.pokerstars.mf.k1.NEW_LAYOUT
            boolean r8 = r8.on()
            if (r8 == 0) goto L_0x0098
            androidx.constraintlayout.widget.ConstraintLayout r7 = r0.f19220i
            r8 = 0
            r7.measure(r8, r8)
            androidx.constraintlayout.widget.ConstraintLayout r7 = r0.f19220i
            int r7 = r7.getMeasuredHeight()
            android.view.View r3 = r6.itemView
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            int r3 = r3.height
            if (r3 == 0) goto L_0x0042
            android.view.View r8 = r6.itemView
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            int r8 = r8.height
            int r7 = r7 * 2
            int r8 = r8 - r7
            r1.height = r8
            goto L_0x00cd
        L_0x0042:
            if (r7 == 0) goto L_0x00cd
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            androidx.recyclerview.widget.RecyclerView r3 = r0.f19216e
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r4 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L_0x0053
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            goto L_0x0054
        L_0x0053:
            r3 = r2
        L_0x0054:
            if (r3 == 0) goto L_0x0059
            int r3 = r3.leftMargin
            goto L_0x005a
        L_0x0059:
            r3 = 0
        L_0x005a:
            androidx.recyclerview.widget.RecyclerView r4 = r0.f19216e
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            boolean r5 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L_0x0067
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            goto L_0x0068
        L_0x0067:
            r4 = r2
        L_0x0068:
            if (r4 == 0) goto L_0x006d
            int r4 = r4.topMargin
            goto L_0x006e
        L_0x006d:
            r4 = 0
        L_0x006e:
            int r7 = r7 + r4
            androidx.recyclerview.widget.RecyclerView r4 = r0.f19216e
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            boolean r5 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L_0x007c
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            goto L_0x007d
        L_0x007c:
            r4 = r2
        L_0x007d:
            if (r4 == 0) goto L_0x0082
            int r4 = r4.rightMargin
            goto L_0x0083
        L_0x0082:
            r4 = 0
        L_0x0083:
            androidx.recyclerview.widget.RecyclerView r0 = r0.f19216e
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            boolean r5 = r0 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L_0x0090
            r2 = r0
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
        L_0x0090:
            if (r2 == 0) goto L_0x0094
            int r8 = r2.bottomMargin
        L_0x0094:
            r1.setMargins(r3, r7, r4, r8)
            goto L_0x00cd
        L_0x0098:
            int r8 = r7.d()
            int r7 = r7.c()
            androidx.recyclerview.widget.RecyclerView r2 = r0.f19216e
            android.content.Context r2 = r2.getContext()
            float r7 = (float) r7
            float r8 = (float) r8
            float r7 = r7 * r8
            int r7 = we.g0.e(r2, r7)
            androidx.recyclerview.widget.RecyclerView r8 = r0.f19216e
            int r8 = r8.getPaddingTop()
            int r7 = r7 + r8
            androidx.recyclerview.widget.RecyclerView r8 = r0.f19216e
            int r8 = r8.getPaddingBottom()
            int r7 = r7 + r8
            r1.height = r7
            goto L_0x00cd
        L_0x00bf:
            androidx.recyclerview.widget.RecyclerView r7 = r0.f19216e
            android.view.ViewTreeObserver r7 = r7.getViewTreeObserver()
            cf.z2$e r2 = new cf.z2$e
            r2.<init>(r0, r1, r8, r6)
            r7.addOnGlobalLayoutListener(r2)
        L_0x00cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.z2.E(oe.d, int[]):void");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oe.d G(com.google.gson.JsonArray r5, java.lang.String r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L_0x0008
            int r1 = r5.size()
            goto L_0x0009
        L_0x0008:
            r1 = 0
        L_0x0009:
            if (r1 <= 0) goto L_0x0052
            r1 = 1
            if (r6 == 0) goto L_0x001b
            int r2 = r6.length()
            if (r2 <= 0) goto L_0x0016
            r2 = 1
            goto L_0x0017
        L_0x0016:
            r2 = 0
        L_0x0017:
            if (r2 != r1) goto L_0x001b
            r2 = 1
            goto L_0x001c
        L_0x001b:
            r2 = 0
        L_0x001c:
            if (r2 == 0) goto L_0x0052
            com.pokerstars.mf.y7 r2 = com.pokerstars.mf.y7.e()
            com.google.gson.JsonElement r6 = r2.h(r6)
            java.lang.String r2 = "verticalLayout"
            boolean r2 = com.pokerstars.mf.w1.p(r6, r2, r0)
            java.lang.String r3 = "mosaicSpanSize"
            com.google.gson.JsonElement r6 = com.pokerstars.mf.w1.s(r6, r3)
            if (r2 == 0) goto L_0x0037
            oe.c r2 = oe.c.VERTICAL
            goto L_0x0039
        L_0x0037:
            oe.c r2 = oe.c.HORIZONTAL
        L_0x0039:
            com.pokerstars.mf.k1 r3 = com.pokerstars.mf.k1.NEW_LAYOUT
            boolean r3 = r3.on()
            if (r3 == 0) goto L_0x0042
            goto L_0x0044
        L_0x0042:
            r0 = 120(0x78, float:1.68E-43)
        L_0x0044:
            int r6 = com.pokerstars.mf.w1.K(r6, r0)
            java.util.ArrayList r5 = com.pokerstars.mf.w1.c(r5)
            oe.d r0 = new oe.d
            r0.<init>(r2, r5, r6, r1)
            goto L_0x0053
        L_0x0052:
            r0 = 0
        L_0x0053:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.z2.G(com.google.gson.JsonArray, java.lang.String):oe.d");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final a3 H() {
        return this.f30297n;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final List<o3> I(String str) {
        int A1;
        List<o3> T0 = z.T0(s1.x(str));
        if (!Intrinsics.a(str, "my_games") || (A1 = MfLobbyService.n1().A1()) >= T0.size()) {
            return T0;
        }
        return T0.subList(0, A1);
    }

    /* access modifiers changed from: protected */
    public final String J() {
        return this.f30289f;
    }

    /* access modifiers changed from: protected */
    public boolean K() {
        return this.f30303t;
    }

    /* access modifiers changed from: protected */
    public final String L() {
        return this.f30293j;
    }

    /* access modifiers changed from: protected */
    public final Object M(String str, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object g10 = ln.i.g(c1.b(), new f(this, str, (kotlin.coroutines.d<? super f>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final vf.c N() {
        return this.f30298o;
    }

    /* access modifiers changed from: protected */
    public final long O() {
        return this.f30295l;
    }

    /* access modifiers changed from: protected */
    public final y P() {
        return this.f30299p;
    }

    /* access modifiers changed from: protected */
    public final h0 Q() {
        return this.f30300q;
    }

    /* access modifiers changed from: protected */
    public final int R() {
        return this.f30296m;
    }

    /* access modifiers changed from: protected */
    public final int S() {
        return this.f30291h;
    }

    /* access modifiers changed from: protected */
    public final oe.d T() {
        return this.f30294k;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final JsonObject V() {
        return this.f30292i;
    }

    public void X(@NotNull JsonObject jsonObject, int i10) {
        z.b(i.f30343l);
    }

    /* access modifiers changed from: protected */
    public final void Y(String str) {
        this.f30289f = str;
    }

    /* access modifiers changed from: protected */
    public final void Z(String str) {
        this.f30293j = str;
    }

    /* access modifiers changed from: protected */
    public final void a0(long j10) {
        this.f30295l = j10;
    }

    /* access modifiers changed from: protected */
    public final void b0(y yVar) {
        this.f30299p = yVar;
    }

    /* access modifiers changed from: protected */
    public final void c0(h0 h0Var) {
        this.f30300q = h0Var;
    }

    /* access modifiers changed from: protected */
    public final void d0(int i10) {
        this.f30296m = i10;
    }

    /* access modifiers changed from: protected */
    public final void e0(int i10) {
        this.f30291h = i10;
    }

    /* access modifiers changed from: protected */
    public final void f0(int i10) {
        this.f30290g = i10;
    }

    /* access modifiers changed from: protected */
    public final void g0(oe.d dVar) {
        this.f30294k = dVar;
    }

    /* access modifiers changed from: protected */
    public final void i0(int i10) {
        oe.d dVar = this.f30294k;
        if (dVar != null) {
            RecyclerView.p layoutManager = this.f30297n.f19216e.getLayoutManager();
            if (layoutManager instanceof MosaicLayoutManager) {
                ((MosaicLayoutManager) layoutManager).G(new SpannedGridLayoutManager.e(new k(dVar, i10)));
            }
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        z.b(b.f30305l);
        y1 unused = k.d(n0.a(c1.b()), (CoroutineContext) null, (o0) null, new c(jsonObject, this, i10, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
    }

    public void s(boolean z10) {
        y yVar = this.f30299p;
        if (yVar != null) {
            yVar.E(z10);
        }
        h0 h0Var = this.f30300q;
        if (h0Var != null) {
            h0.D0(h0Var, z10, false, 2, (Object) null);
        }
        if (z10 != this.f30301r) {
            this.f30301r = z10;
            if (z10 && this.f30299p != null) {
                y1 unused = k.d(n0.a(c1.b()), (CoroutineContext) null, (o0) null, new j(this, (kotlin.coroutines.d<? super j>) null), 3, (Object) null);
            }
        }
    }

    public void t() {
        h0 h0Var = this.f30300q;
        if (h0Var != null) {
            h0Var.i0();
            this.f30296m = -1;
            this.f30300q = null;
        }
        v0 v0Var = this.f30304u;
        if (v0Var != null) {
            v0Var.c();
        }
        this.f30304u = null;
    }
}
