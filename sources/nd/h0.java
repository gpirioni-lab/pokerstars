package nd;

import android.app.Activity;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import cf.h;
import cf.x0;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.k3;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.utils.PermissionHelper;
import com.pokerstars.mppoker.BuyInProvider;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.PKRPMFilter;
import com.pokerstars.mppoker.PKRTileListType;
import com.pokerstars.mppoker.Settings;
import com.pokerstars.mppoker.VectorString;
import com.pokerstars.mppoker.VectorUInt32;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Translation;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jf.a;
import jf.l;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.o1;
import ln.c1;
import ln.k2;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;
import vf.e0;
import vf.k;
import vf.k0;
import vf.q;

public final class h0 extends RecyclerView.h<cf.h> {
    @NotNull
    public static final b K = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static c L;
    /* access modifiers changed from: private */
    public static c O;
    @NotNull
    private static final PermissionHelper.PermissionResult P = new e0();
    @NotNull
    private static final PermissionHelper.PermissionResult Q = new f0();
    private boolean A;
    @NotNull
    private final h.b B;
    /* access modifiers changed from: private */
    public long C;
    /* access modifiers changed from: private */
    public long D;
    /* access modifiers changed from: private */
    public boolean E;
    /* access modifiers changed from: private */
    @NotNull
    public final Runnable F;
    @NotNull
    private final Pair<Integer, String> G;
    private final int H;
    @NotNull
    private final String I;

    /* renamed from: f  reason: collision with root package name */
    private boolean f27279f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final d f27280g;

    /* renamed from: h  reason: collision with root package name */
    private final BigInteger f27281h;

    /* renamed from: i  reason: collision with root package name */
    private final Lobby.WizardRequestData f27282i;

    /* renamed from: j  reason: collision with root package name */
    private final VectorString f27283j;

    /* renamed from: k  reason: collision with root package name */
    private final Integer f27284k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public volatile ListProvider f27285l;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final un.a f27286m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public volatile List<GameItem> f27287n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public long f27288o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final Map<String, Integer> f27289p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final ArrayList<String> f27290q;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public String f27291r;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public q3 f27292s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public String f27293t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private String f27294u;

    /* renamed from: v  reason: collision with root package name */
    private ListProvider.Filter f27295v;

    /* renamed from: w  reason: collision with root package name */
    private int f27296w;

    /* renamed from: x  reason: collision with root package name */
    private JsonObject f27297x;

    /* renamed from: y  reason: collision with root package name */
    private oe.d f27298y;

    /* renamed from: z  reason: collision with root package name */
    private RecyclerView f27299z;

    public static final class a implements h.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h0 f27300a;

        a(h0 h0Var) {
            this.f27300a = h0Var;
        }

        public void a(@NotNull GameItem gameItem) {
            String str;
            ListProvider Q = this.f27300a.f27285l;
            if (Q != null) {
                h0 h0Var = this.f27300a;
                int M = h0Var.k0(gameItem);
                long currentTimeMillis = System.currentTimeMillis();
                if (h0Var.C + ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS <= currentTimeMillis && M >= 0 && M < h0Var.f27287n.size()) {
                    h0Var.C = currentTimeMillis;
                    GameItem gameItem2 = (GameItem) h0Var.f27287n.get(M);
                    long j10 = (long) M;
                    if (j10 >= Q.getItemsCount()) {
                        return;
                    }
                    if (Q.getGameItem(j10).areItemsTheSame(gameItem2) || k1.CHECK_ITEM_ON_OPEN.off()) {
                        vf.f fVar = new vf.f(0, gameItem2, (BuyInProvider) null, 4, (DefaultConstructorMarker) null);
                        ListProvider Q2 = h0Var.f27285l;
                        if (Q2 != null) {
                            str = Q2.getTableDesc(j10);
                        } else {
                            str = null;
                        }
                        if (h0Var.f0(gameItem2)) {
                            h0.K.g(str, fVar, h0Var.f27292s);
                        } else {
                            h0.O = new c(str, fVar, h0Var.f27292s);
                        }
                    }
                }
            }
        }
    }

    public static final class b {

        public static final class a implements a.C0674a {
            a() {
            }

            public void a() {
                a.C0674a.C0675a.a(this);
            }

            public void onCompleted() {
                c O = h0.L;
                if (O != null) {
                    h0.K.e(O.c(), O.b(), O.a());
                    h0.L = null;
                }
            }
        }

        /* renamed from: nd.h0$b$b  reason: collision with other inner class name */
        public static final class C0399b extends Navigator.TaskActivityRunnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f27301a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f27302b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ int f27303c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ PermissionHelper.PermissionResult f27304d;

            C0399b(String str, String str2, int i10, PermissionHelper.PermissionResult permissionResult) {
                this.f27301a = str;
                this.f27302b = str2;
                this.f27303c = i10;
                this.f27304d = permissionResult;
            }

            /* access modifiers changed from: private */
            public static final void b(String str, int i10, PermissionHelper.PermissionResult permissionResult) {
                b.i(h0.K, str, i10, permissionResult, (String) null, 8, (Object) null);
            }

            public void run() {
                Activity activity = getActivity();
                if (activity != null) {
                    String str = "mfprefs_permission_tutorial_" + this.f27301a;
                    if (androidx.core.app.b.j(activity, this.f27301a) || !f4.k(f4.f31157e.a(), str, false, 2, (Object) null)) {
                        f4.f31157e.a().z(str, true);
                        ArrayList arrayList = new ArrayList(1);
                        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Continue"), "continue", new i0(this.f27301a, this.f27303c, this.f27304d)));
                        we.h.j(Translation.translate(this.f27302b), (Fragment) null, true, (Runnable) null, arrayList, 0, (String) null, 96, (Object) null);
                        return;
                    }
                    b.i(h0.K, this.f27301a, this.f27303c, this.f27304d, (String) null, 8, (Object) null);
                }
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void e(String str, vf.f fVar, q3 q3Var) {
            if (d(fVar.X(), q3Var) && str != null) {
                q.f40310c.l0(fVar, Lobby.openGame(str));
            }
        }

        private final void f(String str, vf.f fVar, q3 q3Var) {
            if (k1.OPEN_GAME_AFTER_LOGIN.on()) {
                h0.L = new c(str, fVar, q3Var);
                l.f38944o.a().Q(false, new a());
            }
        }

        /* access modifiers changed from: private */
        public final void g(String str, vf.f fVar, q3 q3Var) {
            if (MfRAMService.R1().B3()) {
                e(str, fVar, q3Var);
            } else {
                f(str, fVar, q3Var);
            }
        }

        /* access modifiers changed from: private */
        public final void h(String str, int i10, PermissionHelper.PermissionResult permissionResult, String str2) {
            if (str2 != null) {
                g3.P(new C0399b(str, str2, i10, permissionResult), (Navigator.OnCompletedListener) null);
            } else {
                PermissionHelper.requestPermission(str, i10, permissionResult);
            }
        }

        static /* synthetic */ void i(b bVar, String str, int i10, PermissionHelper.PermissionResult permissionResult, String str2, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                str2 = null;
            }
            bVar.h(str, i10, permissionResult, str2);
        }

        public final boolean d(boolean z10, @NotNull q3 q3Var) {
            int j10 = k0.j("", 1);
            if ("currentlyplaying_all" != q3Var.a() && j10 != 0) {
                k0.j0(j10);
            } else if (q.N(!z10)) {
                return true;
            }
            return false;
        }
    }

    private static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final String f27305a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final vf.f f27306b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final q3 f27307c;

        public c(String str, @NotNull vf.f fVar, @NotNull q3 q3Var) {
            this.f27305a = str;
            this.f27306b = fVar;
            this.f27307c = q3Var;
        }

        @NotNull
        public final q3 a() {
            return this.f27307c;
        }

        @NotNull
        public final vf.f b() {
            return this.f27306b;
        }

        public final String c() {
            return this.f27305a;
        }
    }

    public interface d {
        void a(String str, @NotNull q3 q3Var, @NotNull ListProvider.ItemListInfo itemListInfo, @NotNull String str2);

        void b(@NotNull List<GameItem> list);
    }

    public final class e extends ListProvider {

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ h0 f27309l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(h0 h0Var) {
                super(0);
                this.f27309l = h0Var;
            }

            @NotNull
            public final String invoke() {
                String K = this.f27309l.f27291r;
                return "Items reloaded for " + K;
            }
        }

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.adapters.PokerGameCategoryAdapter$PokerListProvider$onItemsReloaded$2", f = "PokerGameCategoryAdapter.kt", l = {169}, m = "invokeSuspend")
        static final class b extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f27310q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ h0 f27311r;

            @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.adapters.PokerGameCategoryAdapter$PokerListProvider$onItemsReloaded$2$updatedGameItems$1", f = "PokerGameCategoryAdapter.kt", l = {623}, m = "invokeSuspend")
            static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Pair<? extends List<GameItem>, ? extends h.e>>, Object> {

                /* renamed from: q  reason: collision with root package name */
                Object f27312q;

                /* renamed from: r  reason: collision with root package name */
                Object f27313r;

                /* renamed from: s  reason: collision with root package name */
                boolean f27314s;

                /* renamed from: t  reason: collision with root package name */
                int f27315t;

                /* renamed from: u  reason: collision with root package name */
                final /* synthetic */ h0 f27316u;

                /* renamed from: v  reason: collision with root package name */
                final /* synthetic */ boolean f27317v;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                a(h0 h0Var, boolean z10, kotlin.coroutines.d<? super a> dVar) {
                    super(2, dVar);
                    this.f27316u = h0Var;
                    this.f27317v = z10;
                }

                @NotNull
                public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                    return new a(this.f27316u, this.f27317v, dVar);
                }

                public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Pair<? extends List<GameItem>, ? extends h.e>> dVar) {
                    return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    un.a aVar;
                    h0 h0Var;
                    boolean z10;
                    Object f10 = d.f();
                    int i10 = this.f27315t;
                    boolean z11 = true;
                    if (i10 == 0) {
                        u.b(obj);
                        aVar = this.f27316u.f27286m;
                        h0Var = this.f27316u;
                        boolean z12 = this.f27317v;
                        this.f27312q = aVar;
                        this.f27313r = h0Var;
                        this.f27314s = z12;
                        this.f27315t = 1;
                        if (aVar.b((Object) null, this) == f10) {
                            return f10;
                        }
                        z10 = z12;
                    } else if (i10 == 1) {
                        z10 = this.f27314s;
                        h0Var = (h0) this.f27313r;
                        aVar = (un.a) this.f27312q;
                        u.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    if (!z10) {
                        z11 = false;
                    }
                    try {
                        return h0Var.n0(z11);
                    } finally {
                        aVar.c((Object) null);
                    }
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(h0 h0Var, kotlin.coroutines.d<? super b> dVar) {
                super(2, dVar);
                this.f27311r = h0Var;
            }

            /* access modifiers changed from: private */
            public static final void n(h0 h0Var) {
                h0Var.w0();
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new b(this.f27311r, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                boolean z10;
                Object f10 = d.f();
                int i10 = this.f27310q;
                boolean z11 = false;
                if (i10 == 0) {
                    u.b(obj);
                    if (this.f27311r.f27287n.size() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    k2 c10 = c1.c();
                    a aVar = new a(this.f27311r, z10, (kotlin.coroutines.d<? super a>) null);
                    this.f27310q = 1;
                    obj = ln.i.g(c10, aVar, this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Pair pair = (Pair) obj;
                this.f27311r.f27287n = (List) pair.c();
                if (!this.f27311r.f27287n.isEmpty()) {
                    this.f27311r.l0().b(this.f27311r.f27287n);
                }
                f0.M.removeCallbacks(this.f27311r.F);
                this.f27311r.f27288o = 0;
                this.f27311r.D = 0;
                if (this.f27311r.f27285l != null) {
                    for (GameItem e02 : this.f27311r.f27287n) {
                        if (this.f27311r.G0(e02)) {
                            z11 = true;
                        }
                    }
                    if (z11) {
                        this.f27311r.B0();
                    }
                    h.e eVar = (h.e) pair.d();
                    if (eVar != null) {
                        eVar.c(this.f27311r);
                    }
                    if (pair.d() == null) {
                        this.f27311r.notifyDataSetChanged();
                    }
                    if (this.f27311r.E) {
                        f0.M.post(new j0(this.f27311r));
                    }
                }
                return Unit.f39065a;
            }
        }

        public e(String str, boolean z10, @NotNull PKRPMFilter pKRPMFilter) {
            super(str, z10, pKRPMFilter);
        }

        public void onItemsReloaded(long j10, @NotNull ListProvider.ItemListInfo itemListInfo) {
            String str;
            a3.v(a3.f30956a, this, com.pokerstars.mf.f.LOBBIES, (com.pokerstars.mf.e) null, new com.pokerstars.mf.f[]{com.pokerstars.mf.f.POKER}, new a(h0.this), 2, (Object) null);
            super.onItemsReloaded(j10, itemListInfo);
            d l02 = h0.this.l0();
            String L = h0.this.f27293t;
            q3 J = h0.this.f27292s;
            ListProvider Q = h0.this.f27285l;
            if (Q != null) {
                str = Q.getBuyInCurrency();
            } else {
                str = null;
            }
            if (str == null) {
                str = e1.USD.toString();
            }
            l02.a(L, J, itemListInfo, str);
            y1 unused = k.d(n0.b(), (CoroutineContext) null, (o0) null, new b(h0.this, (kotlin.coroutines.d<? super b>) null), 3, (Object) null);
        }

        public void onItemsUpdated(@NotNull VectorUInt32 vectorUInt32) {
            super.onItemsUpdated(vectorUInt32);
            ListProvider Q = h0.this.f27285l;
            boolean z10 = false;
            if (Q != null) {
                h0 h0Var = h0.this;
                Iterator it = vectorUInt32.iterator();
                while (it.hasNext()) {
                    Long l10 = (Long) it.next();
                    GameItem gameItem = Q.getGameItem(l10.longValue());
                    if (gameItem.getIsPlayMoney()) {
                        gameItem.setCurrency("");
                    }
                    if (h0Var.G0(gameItem)) {
                        z10 = true;
                    }
                    int longValue = (int) l10.longValue();
                    if (longValue < h0Var.f27287n.size()) {
                        h0Var.f27287n.set(longValue, gameItem);
                        h0Var.notifyItemChanged(longValue);
                    }
                }
            }
            if (z10) {
                h0.this.B0();
            }
        }

        public e(@NotNull PKRTileListType pKRTileListType, boolean z10, @NotNull PKRPMFilter pKRPMFilter) {
            super(pKRTileListType, z10, pKRPMFilter);
        }

        public e(@NotNull PKRTileListType pKRTileListType, BigInteger bigInteger) {
            super(pKRTileListType, bigInteger);
        }

        public e(@NotNull String str) {
            super(str);
        }

        public e(@NotNull Lobby.WizardRequestData wizardRequestData) {
            super(wizardRequestData);
        }

        public e(@NotNull VectorString vectorString) {
            super(vectorString);
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h0 f27318l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(h0 h0Var) {
            super(0);
            this.f27318l = h0Var;
        }

        @NotNull
        public final String invoke() {
            String K = this.f27318l.f27291r;
            return "Poker list type for  " + K + " is unknown";
        }
    }

    static final class g extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h0 f27319l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(h0 h0Var) {
            super(0);
            this.f27319l = h0Var;
        }

        @NotNull
        public final String invoke() {
            String K = this.f27319l.f27291r;
            return "List provider is unknown for  " + K;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.adapters.PokerGameCategoryAdapter$deleteProvider$1", f = "PokerGameCategoryAdapter.kt", l = {623}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f27320q;

        /* renamed from: r  reason: collision with root package name */
        Object f27321r;

        /* renamed from: s  reason: collision with root package name */
        int f27322s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ h0 f27323t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(h0 h0Var, kotlin.coroutines.d<? super h> dVar) {
            super(2, dVar);
            this.f27323t = h0Var;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new h(this.f27323t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((h) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX INFO: finally extract failed */
        public final Object invokeSuspend(@NotNull Object obj) {
            un.a aVar;
            h0 h0Var;
            Object f10 = d.f();
            int i10 = this.f27322s;
            if (i10 == 0) {
                u.b(obj);
                aVar = this.f27323t.f27286m;
                h0 h0Var2 = this.f27323t;
                this.f27320q = aVar;
                this.f27321r = h0Var2;
                this.f27322s = 1;
                if (aVar.b((Object) null, this) == f10) {
                    return f10;
                }
                h0Var = h0Var2;
            } else if (i10 == 1) {
                h0Var = (h0) this.f27321r;
                aVar = (un.a) this.f27320q;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ListProvider Q = h0Var.f27285l;
                if (Q != null) {
                    Q.delete();
                    h0Var.f27285l = null;
                    Unit unit = Unit.f39065a;
                }
                aVar.c((Object) null);
                f0.M.removeCallbacks(this.f27323t.F);
                this.f27323t.D = 0;
                return Unit.f39065a;
            } catch (Throwable th2) {
                aVar.c((Object) null);
                throw th2;
            }
        }
    }

    static final class i extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f27324l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(String str) {
            super(0);
            this.f27324l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f27324l;
            return "Game started reload callback " + str;
        }
    }

    static final class j extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ long f27325l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ h0 f27326m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(long j10, h0 h0Var) {
            super(0);
            this.f27325l = j10;
            this.f27326m = h0Var;
        }

        @NotNull
        public final String invoke() {
            long j10 = this.f27325l;
            String K = this.f27326m.f27291r;
            return "Next interval " + j10 + " for " + K;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ h0(java.lang.String r16, int r17, com.google.gson.JsonObject r18, oe.d r19, boolean r20, nd.h0.d r21, java.math.BigInteger r22, com.pokerstars.mppoker.Lobby.WizardRequestData r23, com.pokerstars.mppoker.VectorString r24, java.lang.Integer r25, com.google.gson.JsonArray r26, int r27, kotlin.jvm.internal.DefaultConstructorMarker r28) {
        /*
            r15 = this;
            r0 = r27
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r10 = r2
            goto L_0x000b
        L_0x0009:
            r10 = r22
        L_0x000b:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0011
            r11 = r2
            goto L_0x0013
        L_0x0011:
            r11 = r23
        L_0x0013:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0019
            r12 = r2
            goto L_0x001b
        L_0x0019:
            r12 = r24
        L_0x001b:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0021
            r13 = r2
            goto L_0x0023
        L_0x0021:
            r13 = r25
        L_0x0023:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0029
            r14 = r2
            goto L_0x002b
        L_0x0029:
            r14 = r26
        L_0x002b:
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nd.h0.<init>(java.lang.String, int, com.google.gson.JsonObject, oe.d, boolean, nd.h0$d, java.math.BigInteger, com.pokerstars.mppoker.Lobby$WizardRequestData, com.pokerstars.mppoker.VectorString, java.lang.Integer, com.google.gson.JsonArray, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* access modifiers changed from: private */
    public final void B0() {
        long serverTime = this.f27288o - Configuration.getServerTime();
        a3.v(a3.f30956a, this, com.pokerstars.mf.f.LOBBIES, (com.pokerstars.mf.e) null, new com.pokerstars.mf.f[]{com.pokerstars.mf.f.POKER}, new j(serverTime, this), 2, (Object) null);
        Handler handler = f0.M;
        handler.removeCallbacks(this.F);
        handler.postDelayed(this.F, ((long) 1000) * (serverTime + ((long) 10)));
    }

    public static /* synthetic */ void D0(h0 h0Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        h0Var.C0(z10, z11);
    }

    private final void F0() {
        i0();
        if (this.f27279f) {
            h0();
        }
    }

    /* access modifiers changed from: private */
    public final boolean G0(GameItem gameItem) {
        if (this.A) {
            long max = Math.max(gameItem.getStartTime(), gameItem.getLateRegEnds());
            if (max > 0) {
                long j10 = this.f27288o;
                if (j10 > max || j10 == 0) {
                    this.f27288o = max;
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final boolean f0(GameItem gameItem) {
        if (!gameItem.getHasVideoChat()) {
            return true;
        }
        if (androidx.core.content.a.checkSelfPermission(f0.y0(), "android.permission.CAMERA") != 0) {
            K.h("android.permission.CAMERA", 100, P, "TXTMOB_For_video_chat_tables_and_docu_ELL");
            return false;
        }
        f0.M.post(new g0());
        return false;
    }

    /* access modifiers changed from: private */
    public static final void g0() {
        P.onPermissionResult(true);
    }

    private final void h0() {
        VectorString vectorString;
        Lobby.WizardRequestData wizardRequestData;
        BigInteger bigInteger;
        if (this.f27285l == null) {
            q3 a10 = q3.f31551j.a(this.f27291r);
            this.f27292s = a10;
            k.a b10 = k.b(a10);
            if (b10 != null) {
                this.f27293t = b10.a();
                if (b10.g()) {
                    PKRTileListType A2 = e0.A(b10.d());
                    if (A2 != PKRTileListType.PKRL_Unknown) {
                        this.f27285l = new e(A2, this.f27292s.h(), PKRPMFilter.PKRPMF_Default);
                    } else {
                        a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new f(this), 6, (Object) null);
                    }
                } else {
                    this.f27285l = new e(b10.d(), this.f27292s.h(), this.f27292s.e());
                }
            } else {
                k3.a aVar = k3.f31309b;
                if (aVar.c(this.f27291r) && (bigInteger = this.f27281h) != null) {
                    this.f27285l = new e(PKRTileListType.PKRL_TournamentSatellites, bigInteger);
                } else if (aVar.b(this.f27291r)) {
                    this.f27285l = new e(this.f27294u);
                } else if (aVar.e(this.f27291r) && (wizardRequestData = this.f27282i) != null) {
                    this.f27285l = new e(wizardRequestData);
                } else if (!aVar.d(this.f27291r) || (vectorString = this.f27283j) == null) {
                    a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new g(this), 6, (Object) null);
                } else {
                    this.f27285l = new e(vectorString);
                }
            }
        }
        w0();
    }

    private final int j0() {
        RecyclerView.p pVar;
        RecyclerView recyclerView = this.f27299z;
        if (recyclerView != null) {
            pVar = recyclerView.getLayoutManager();
        } else {
            pVar = null;
        }
        if (pVar instanceof GridLayoutManager) {
            return ((GridLayoutManager) pVar).k();
        }
        return 1;
    }

    /* access modifiers changed from: private */
    public final int k0(GameItem gameItem) {
        int i10 = 0;
        for (T next : this.f27287n) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            GameItem gameItem2 = (GameItem) next;
            if (gameItem2.areItemsTheSame(gameItem) && gameItem2.areContentsTheSame(gameItem)) {
                return i10;
            }
            i10 = i11;
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public final Pair<List<GameItem>, h.e> n0(boolean z10) {
        ArrayList arrayList = new ArrayList();
        ListProvider listProvider = this.f27285l;
        if (listProvider != null) {
            long itemsCount = listProvider.getItemsCount();
            for (long j10 = 0; j10 < itemsCount; j10++) {
                GameItem gameItem = listProvider.getGameItem(j10);
                if (gameItem.getIsPlayMoney()) {
                    gameItem.setCurrency("");
                }
                arrayList.add(gameItem);
            }
        }
        h.e eVar = null;
        if (!z10) {
            eVar = androidx.recyclerview.widget.h.b(new h.c(arrayList, this.f27287n));
        }
        return new Pair<>(arrayList, eVar);
    }

    /* access modifiers changed from: private */
    public static final void t0(boolean z10) {
        Settings.setCameraPermission(z10);
        if (androidx.core.content.a.checkSelfPermission(f0.y0(), "android.permission.RECORD_AUDIO") != 0) {
            K.h("android.permission.RECORD_AUDIO", 101, Q, "TXTMOB_For_video_chat_tablesX_the_app_ELL");
        } else {
            Q.onPermissionResult(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(boolean z10) {
        Settings.setMicrophonePermission(z10);
        c cVar = O;
        if (cVar != null) {
            K.g(cVar.c(), cVar.b(), cVar.a());
            O = null;
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(h0 h0Var, String str) {
        h0 h0Var2 = h0Var;
        a3.v(a3.f30956a, h0Var2, com.pokerstars.mf.f.LOBBIES, (com.pokerstars.mf.e) null, new com.pokerstars.mf.f[]{com.pokerstars.mf.f.POKER}, new i(str), 2, (Object) null);
        h0Var.w0();
    }

    /* access modifiers changed from: private */
    public final void w0() {
        long j10;
        if (this.D != 0) {
            this.E = true;
            return;
        }
        this.E = false;
        ListProvider listProvider = this.f27285l;
        if (listProvider != null) {
            ListProvider.Filter filter = this.f27295v;
            if (filter != null) {
                j10 = listProvider.requestItems((long) this.f27296w, filter);
            } else {
                j10 = listProvider.requestItems((long) this.f27296w);
            }
            this.D = j10;
        }
    }

    public final void A0(@NotNull String str) {
        if (!Intrinsics.a(this.f27294u, str)) {
            this.f27294u = str;
            F0();
        }
    }

    public final void C0(boolean z10, boolean z11) {
        cf.h hVar;
        if (this.f27279f != z10) {
            this.f27279f = z10;
            RecyclerView recyclerView = this.f27299z;
            if (recyclerView != null) {
                int childCount = recyclerView.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    RecyclerView.f0 childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i10));
                    if (childViewHolder instanceof cf.h) {
                        hVar = (cf.h) childViewHolder;
                    } else {
                        hVar = null;
                    }
                    if (hVar != null) {
                        hVar.T(z10);
                    }
                }
            }
            if (z10) {
                h0();
            } else if (z11) {
                i0();
            }
        }
    }

    public final void E0(@NotNull String str, int i10, @NotNull JsonObject jsonObject, oe.d dVar) {
        this.f27297x = jsonObject;
        this.f27298y = dVar;
        this.f27296w = i10;
        if (!Intrinsics.a(str, this.f27291r)) {
            this.f27291r = str;
            F0();
            this.A = !q.f40310c.I(s.a1(str, "poker-", (String) null, 2, (Object) null));
        }
    }

    /* access modifiers changed from: protected */
    public final void finalize() {
        i0();
    }

    public int getItemCount() {
        return this.f27287n.size();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004a, code lost:
        if (r6 == null) goto L_0x005f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getItemViewType(int r6) {
        /*
            r5 = this;
            java.util.List<com.pokerstars.mppoker.GameItem> r0 = r5.f27287n
            java.lang.Object r0 = r0.get(r6)
            com.pokerstars.mppoker.GameItem r0 = (com.pokerstars.mppoker.GameItem) r0
            oe.d r1 = r5.f27298y
            if (r1 == 0) goto L_0x001b
            int r2 = r5.getItemCount()
            oe.b r6 = r1.a(r6, r2)
            if (r6 == 0) goto L_0x001b
            float r6 = r6.a()
            goto L_0x001d
        L_0x001b:
            r6 = 1077936128(0x40400000, float:3.0)
        L_0x001d:
            vf.t r1 = vf.t.f40507a
            com.google.gson.JsonElement r6 = r1.e(r0, r6)
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r2[r3] = r6
            boolean r2 = we.j.e(r2)
            java.lang.String r4 = "DefaultStyle"
            if (r2 == 0) goto L_0x005f
            if (r6 == 0) goto L_0x003b
            boolean r2 = r6.isJsonObject()
            if (r2 != r1) goto L_0x003b
            r2 = 1
            goto L_0x003c
        L_0x003b:
            r2 = 0
        L_0x003c:
            if (r2 == 0) goto L_0x004f
            com.pokerstars.mppoker.PKRGameType r2 = r0.getGameType()
            java.lang.String r2 = vf.e0.j(r2)
            java.lang.String r6 = com.pokerstars.mf.w1.z(r6, r2)
            if (r6 != 0) goto L_0x004d
            goto L_0x005f
        L_0x004d:
            r4 = r6
            goto L_0x005f
        L_0x004f:
            if (r6 == 0) goto L_0x0058
            boolean r2 = r6.isJsonPrimitive()
            if (r2 != r1) goto L_0x0058
            r3 = 1
        L_0x0058:
            if (r3 == 0) goto L_0x005f
            java.lang.String r6 = r6.getAsString()
            goto L_0x004d
        L_0x005f:
            com.pokerstars.mppoker.PKRGameItemType r6 = r0.getType()
            java.lang.String r6 = vf.e0.f(r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            java.lang.String r6 = "|"
            r0.append(r6)
            r0.append(r4)
            java.lang.String r6 = r0.toString()
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r5.f27289p
            java.lang.Object r0 = r0.get(r6)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L_0x009b
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r5.f27289p
            int r0 = r0.size()
            int r0 = r0 + r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.util.Map<java.lang.String, java.lang.Integer> r2 = r5.f27289p
            r2.put(r6, r1)
            java.util.ArrayList<java.lang.String> r1 = r5.f27290q
            r1.add(r6)
            goto L_0x009f
        L_0x009b:
            int r0 = r0.intValue()
        L_0x009f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nd.h0.getItemViewType(int):int");
    }

    public final void i0() {
        Object unused = j.b((CoroutineContext) null, new h(this, (kotlin.coroutines.d<? super h>) null), 1, (Object) null);
    }

    @NotNull
    public final d l0() {
        return this.f27280g;
    }

    public final int m0() {
        return this.f27296w;
    }

    /* renamed from: o0 */
    public void onBindViewHolder(@NotNull cf.h hVar, int i10) {
        hVar.D(this.f27287n.get(i10), this.B);
        if (this.f27284k != null) {
            String str = this.I;
            hVar.itemView.setLayoutParams(bf.a.f29255a.c(u.w1(str, i10 % str.length()), this.f27284k.intValue(), this.H));
        }
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        this.f27299z = recyclerView;
    }

    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        this.f27299z = null;
    }

    @NotNull
    /* renamed from: p0 */
    public cf.h onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        String str = this.f27290q.get(i10 - 1);
        int k02 = s.k0(str, '|', 0, false, 6, (Object) null);
        String substring = str.substring(0, k02);
        String substring2 = str.substring(k02 + 1);
        float J = w1.J(w1.L(this.f27297x).get("aspectRatio"), 3.5f);
        x0 x0Var = new x0(from.inflate(o1.cell_game_poker_side_image, viewGroup, false), this.f27291r, substring2, substring, (int) (((float) (viewGroup.getWidth() / j0())) / J));
        x0Var.T(this.f27279f);
        return x0Var;
    }

    /* renamed from: q0 */
    public void onViewAttachedToWindow(@NotNull cf.h hVar) {
        hVar.P();
    }

    /* renamed from: r0 */
    public void onViewDetachedFromWindow(@NotNull cf.h hVar) {
        hVar.Q();
    }

    /* renamed from: s0 */
    public void onViewRecycled(@NotNull cf.h hVar) {
        hVar.R();
    }

    public final void x0(int i10) {
        this.f27296w = i10;
        w0();
    }

    public final void y0(ListProvider.Filter filter) {
        this.f27295v = filter;
        w0();
    }

    public final void z0(ListProvider.Filter filter, int i10) {
        this.f27296w = i10;
        this.f27295v = filter;
        w0();
    }

    public h0(@NotNull String str, int i10, @NotNull JsonObject jsonObject, oe.d dVar, boolean z10, @NotNull d dVar2, BigInteger bigInteger, Lobby.WizardRequestData wizardRequestData, VectorString vectorString, Integer num, JsonArray jsonArray) {
        this.f27279f = z10;
        this.f27280g = dVar2;
        this.f27281h = bigInteger;
        this.f27282i = wizardRequestData;
        this.f27283j = vectorString;
        this.f27284k = num;
        this.f27286m = un.c.b(false, 1, (Object) null);
        this.f27287n = new ArrayList();
        this.f27289p = new HashMap();
        this.f27290q = new ArrayList<>();
        this.f27291r = "empty";
        this.f27294u = "";
        this.A = true;
        this.F = new d0(this, str);
        Pair<Integer, String> b10 = bf.a.f29255a.b(jsonArray);
        this.G = b10;
        this.H = b10.c().intValue();
        this.I = b10.d();
        this.f27292s = q3.f31551j.a(str);
        E0(str, i10, jsonObject, dVar);
        this.B = new a(this);
    }
}
