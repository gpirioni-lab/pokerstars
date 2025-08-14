package sd;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.w1;
import com.pokerstars.mppoker.GameItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import le.p0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import vf.e0;
import we.b2;
import we.p1;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f28159a = new c();

    /* renamed from: b  reason: collision with root package name */
    private static e f28160b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final HashMap<Long, a> f28161c = new HashMap<>();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static String f28162d = "";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f28163e = "variantId";

    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f28164a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f28165b;

        /* renamed from: c  reason: collision with root package name */
        private int f28166c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f28167d;

        public a(@NotNull String str, @NotNull String str2, int i10, boolean z10) {
            this.f28164a = str;
            this.f28165b = str2;
            this.f28166c = i10;
            this.f28167d = z10;
        }

        @NotNull
        public final String a() {
            return this.f28164a;
        }

        @NotNull
        public final String b() {
            return this.f28165b;
        }

        public final int c() {
            return this.f28166c;
        }

        public final boolean d() {
            return this.f28167d;
        }

        public final void e(int i10) {
            this.f28166c = i10;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(String str, String str2, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? false : z10);
        }
    }

    private c() {
    }

    private final void c(long j10, String str, String str2, boolean z10) {
        if (k()) {
            f28161c.put(Long.valueOf(j10), new a(str, str2, 0, z10, 4, (DefaultConstructorMarker) null));
        }
    }

    private final void h(long j10) {
        HashMap<Long, a> hashMap = f28161c;
        if (hashMap.containsKey(Long.valueOf(j10))) {
            hashMap.remove(Long.valueOf(j10));
        }
    }

    /* access modifiers changed from: private */
    public static final void j(long j10) {
        f28159a.h(j10);
    }

    public final void A(@NotNull String str, @NotNull d.a aVar) {
        boolean z10;
        e eVar;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && k() && (eVar = f28160b) != null) {
            eVar.e(str, aVar);
        }
    }

    public final void B(@NotNull String str) {
        boolean z10;
        e eVar;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && k() && (eVar = f28160b) != null) {
            eVar.c(str);
        }
    }

    public final void C(@NotNull String str) {
        D(str, (Pair<String, ? extends Object>) null);
    }

    public final void D(@NotNull String str, Pair<String, ? extends Object> pair) {
        boolean z10;
        if (!Intrinsics.a(str, "sn.gai.dontsend")) {
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && k() && !Intrinsics.a(f28162d, str)) {
                f28162d = str;
                e eVar = f28160b;
                if (eVar != null) {
                    eVar.h(str, pair);
                }
            }
        }
    }

    public final void E(@NotNull String str) {
        boolean z10;
        e eVar;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && k() && (eVar = f28160b) != null) {
            eVar.j(str.toLowerCase(Locale.ROOT));
        }
    }

    public final void b(long j10, @NotNull String str, @NotNull String str2) {
        c(j10, str, str2, false);
    }

    @NotNull
    public final Pair<String, Object> d(@NotNull p0 p0Var) {
        boolean z10;
        JsonElement s10;
        boolean z11;
        HashMap hashMap = new HashMap();
        hashMap.put("gameId", Integer.valueOf(p0Var.a()));
        hashMap.put(f28163e, Integer.valueOf(p0Var.h()));
        hashMap.put("gameName", p0Var.b());
        boolean z12 = true;
        if (!r.E(p0Var.i())) {
            hashMap.put("vendorName", p0Var.i());
        }
        if (p0Var.e() > 0) {
            hashMap.put("jackpotValue", Long.valueOf(p0Var.e()));
        }
        String d10 = p0Var.d();
        if (d10 == null || r.E(d10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (r.B(p0Var.d(), "PLAY", true)) {
                JsonObject f10 = p0Var.f();
                if (!(f10 == null || (s10 = w1.s(f10, "jackpot")) == null)) {
                    String A = w1.A(w1.s(s10, "currency"), new String[0]);
                    if (A == null || r.E(A)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11 && !r.B(A, "PLAY", true)) {
                        hashMap.put("jackpotCurrency", A);
                    }
                }
            } else {
                hashMap.put("jackpotCurrency", p0Var.d());
            }
        }
        hashMap.put("isPlayMoney", Boolean.valueOf(p0Var.g()));
        List<String> c10 = p0Var.c();
        if (c10 != null && !c10.isEmpty()) {
            z12 = false;
        }
        if (!z12) {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (T next : p0Var.c()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                String str = (String) next;
                if (i10 <= 20) {
                    if (str.length() > 30) {
                        str = str.substring(0, 30);
                    }
                    arrayList.add(str);
                }
                i10 = i11;
            }
            hashMap.put("gameTags", arrayList);
        }
        return new Pair<>("iglu:com.starsgroup/casino_game/jsonschema/2-0-2", hashMap);
    }

    @NotNull
    public final Pair<String, Object> e(int i10) {
        HashMap hashMap = new HashMap();
        hashMap.put("typeId", Integer.valueOf(i10));
        return new Pair<>("iglu:com.starsgroup/poker_cash_game/jsonschema/1-0-0", hashMap);
    }

    @NotNull
    public final Pair<String, Object> f(@NotNull GameItem gameItem) {
        HashMap hashMap = new HashMap();
        hashMap.put("tournamentId", gameItem.getTournamentId());
        hashMap.put("buyIn", Long.valueOf(gameItem.getMinBuyIn()));
        hashMap.put("currency", gameItem.getCurrency());
        hashMap.put("gameType", e0.j(gameItem.getGameType()));
        return new Pair<>("iglu:com.starsgroup/poker_tournament/jsonschema/1-0-0", hashMap);
    }

    public final Pair<String, Object> g(String str, @NotNull String str2) {
        if (str == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("widgetName", r.L(str2, "sn.", "", false, 4, (Object) null));
        hashMap.put("widgetId", b2.b(str2));
        hashMap.put("widgetContext", str);
        return new Pair<>("iglu:com.starsgroup/widget/jsonschema/1-0-2", hashMap);
    }

    public final a i(long j10) {
        a aVar = f28161c.get(Long.valueOf(j10));
        if (k() && aVar != null) {
            int c10 = aVar.c();
            aVar.e(c10 + 1);
            if (c10 == 0) {
                f0.M.postDelayed(new b(j10), (long) (((float) 1000) * MfLobbyService.n1().b2()));
            }
        }
        return aVar;
    }

    public final boolean k() {
        return MfRAMService.R1().X6();
    }

    @NotNull
    public final List<Pair<String, Object>> l(@NotNull Pair<String, ? extends Object>... pairArr) {
        ArrayList arrayList = new ArrayList();
        for (Pair<String, ? extends Object> pair : pairArr) {
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    public final void m(@NotNull List<? extends GameItem> list) {
    }

    public final void n(@NotNull e eVar) {
        f28160b = eVar;
    }

    public final void o() {
        e eVar;
        if (k() && (eVar = f28160b) != null) {
            eVar.f();
        }
    }

    public final void p() {
        e eVar;
        if (k() && (eVar = f28160b) != null) {
            eVar.i();
        }
    }

    public final void q(String str) {
        boolean z10;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && k()) {
            r(str, (List<? extends Pair<String, ? extends Object>>) null);
        }
    }

    public final void r(@NotNull String str, List<? extends Pair<String, ? extends Object>> list) {
        boolean z10;
        e eVar;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && k() && (eVar = f28160b) != null) {
            eVar.b(str, list);
        }
    }

    public final void s(@NotNull String str, @NotNull Pair<String, ? extends Object> pair) {
        r(str, q.e(pair));
    }

    public final void t(@NotNull String str, @NotNull List<p0> list, int i10) {
        if ((!list.isEmpty()) && k()) {
            ArrayList arrayList = new ArrayList();
            for (p0 d10 : list) {
                arrayList.add(d(d10));
            }
            d dVar = new d("", str, (String[]) null, arrayList, (String[]) null, i10, 16, (DefaultConstructorMarker) null);
            e eVar = f28160b;
            if (eVar != null) {
                eVar.l(dVar);
            }
        }
    }

    public final void u(@NotNull String str) {
        w(str, (String) null, (String) null, (String) null);
    }

    public final void v(@NotNull String str, String str2, String str3) {
        w(str, str2, str3, (String) null);
    }

    public final void w(@NotNull String str, String str2, String str3, String str4) {
        boolean z10;
        e eVar;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && !Intrinsics.a(str, "null") && k() && (eVar = f28160b) != null) {
            eVar.k(p1.x(str), p1.x(str2), str3, str4);
        }
    }

    public final void x(@NotNull String str, @NotNull d.a aVar, @NotNull String str2) {
        y(str, aVar, str2, (List<String>) null);
    }

    public final void y(@NotNull String str, @NotNull d.a aVar, @NotNull String str2, List<String> list) {
        z(str, aVar, str2, list, (List<String>) null);
    }

    public final void z(@NotNull String str, @NotNull d.a aVar, @NotNull String str2, List<String> list, List<String> list2) {
        boolean z10;
        String str3;
        String[] strArr;
        String[] strArr2;
        List<String> list3 = list;
        List<String> list4 = list2;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && k()) {
            if (r.E(str2)) {
                str3 = "";
            } else {
                str3 = str2;
            }
            e eVar = f28160b;
            if (eVar != null) {
                if (list3 != null) {
                    strArr = (String[]) list3.toArray(new String[0]);
                } else {
                    strArr = null;
                }
                if (list4 != null) {
                    strArr2 = (String[]) list4.toArray(new String[0]);
                } else {
                    strArr2 = null;
                }
                String str4 = str;
                eVar.g(str, aVar, new d(str, str3, strArr, (List) null, strArr2, 0, 40, (DefaultConstructorMarker) null));
            }
        }
    }
}
