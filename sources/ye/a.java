package ye;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.u0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.v0;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import le.e;
import le.f;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class a extends u0 {
    private v0 B;
    private t6 C;
    private String I;
    private String K;
    private boolean L;
    private boolean O = true;
    private List<String> P;
    @NotNull
    private e Q = e.DEFAULT;
    @NotNull
    private JsonObject R = new JsonObject();
    /* access modifiers changed from: private */
    @NotNull
    public final d0<Boolean> S = new d0<>(Boolean.FALSE);
    /* access modifiers changed from: private */
    @NotNull
    public final d0<List<f>> T = new d0<>(null);

    /* renamed from: ye.a$a  reason: collision with other inner class name */
    public static final class C0452a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f28899a;

        C0452a(a aVar) {
            this.f28899a = aVar;
        }

        public void E() {
            super.E();
            this.f28899a.T.postValue(this.f28899a.E());
        }

        public void H(@NotNull String str) {
            super.H(str);
            this.f28899a.T.postValue(new ArrayList());
        }

        public void J() {
            super.J();
            this.f28899a.T.postValue(new ArrayList());
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a f28900l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a aVar) {
            super(0);
            this.f28900l = aVar;
        }

        public final void invoke() {
            this.f28900l.S.postValue(Boolean.TRUE);
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a f28901l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Set<String> f28902m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ LinkedList<f> f28903n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a aVar, Set<String> set, LinkedList<f> linkedList) {
            super(0);
            this.f28901l = aVar;
            this.f28902m = set;
            this.f28903n = linkedList;
        }

        @NotNull
        public final String invoke() {
            String C = this.f28901l.C();
            Set<String> set = this.f28902m;
            int size = this.f28903n.size();
            return "categoryId=" + C + " filterSet=" + set + " games=" + size;
        }
    }

    private final void B() {
        this.C = new C0452a(this);
    }

    private final List<f> O() {
        f fVar;
        LinkedHashSet<o3> x10 = s1.x(this.I);
        ArrayList arrayList = new ArrayList(s.u(x10, 10));
        for (o3 o3Var : x10) {
            String str = this.I;
            if (str != null) {
                fVar = new f(o3Var, str, this.K);
            } else {
                fVar = null;
            }
            arrayList.add(fVar);
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0032, code lost:
        if (r0 == null) goto L_0x0034;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List<le.f> P() {
        /*
            r15 = this;
            java.util.List<java.lang.String> r0 = r15.P
            r1 = 0
            if (r0 == 0) goto L_0x0034
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.s.u(r0, r3)
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L_0x0014:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x002e
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L_0x0029
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r4)
            goto L_0x002a
        L_0x0029:
            r3 = r1
        L_0x002a:
            r2.add(r3)
            goto L_0x0014
        L_0x002e:
            java.util.Set r0 = kotlin.collections.z.X0(r2)
            if (r0 != 0) goto L_0x003a
        L_0x0034:
            java.lang.String r0 = ""
            java.util.Set r0 = kotlin.collections.s0.d(r0)
        L_0x003a:
            java.lang.String r2 = r15.I
            java.util.LinkedHashSet r2 = com.pokerstars.mf.s1.x(r2)
            java.util.LinkedList r3 = new java.util.LinkedList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x0049:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0070
            java.lang.Object r4 = r2.next()
            com.pokerstars.mf.o3 r4 = (com.pokerstars.mf.o3) r4
            com.pokerstars.mf.m3 r5 = r4.o()
            boolean r5 = r5.n(r0)
            if (r5 == 0) goto L_0x0049
            java.lang.String r5 = r15.I
            if (r5 == 0) goto L_0x006b
            le.f r6 = new le.f
            java.lang.String r7 = r15.K
            r6.<init>(r4, r5, r7)
            goto L_0x006c
        L_0x006b:
            r6 = r1
        L_0x006c:
            r3.add(r6)
            goto L_0x0049
        L_0x0070:
            com.pokerstars.mf.a3 r7 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.f r9 = com.pokerstars.mf.f.LOBBIES
            r10 = 0
            r11 = 0
            ye.a$c r12 = new ye.a$c
            r12.<init>(r15, r0, r3)
            r13 = 6
            r14 = 0
            r8 = r15
            com.pokerstars.mf.a3.f(r7, r8, r9, r10, r11, r12, r13, r14)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ye.a.P():java.util.List");
    }

    public final String C() {
        return this.I;
    }

    public final String D() {
        return this.K;
    }

    @NotNull
    public final List<f> E() {
        Set set;
        List<String> list = this.P;
        if (list == null || (set = z.X0(list)) == null) {
            set = t0.e();
        }
        if (!set.isEmpty()) {
            return z.V0(P());
        }
        return z.V0(O());
    }

    @NotNull
    public final int[] F() {
        return d.g0(w1.O(w1.L(w1.u(this.R, "collection")).get("gap"), SessionDescription.SUPPORTED_SDP_VERSION));
    }

    public final int G() {
        int[] F = F();
        return F[0] + F[2];
    }

    @NotNull
    public final LiveData<List<f>> H() {
        return this.T;
    }

    public final boolean I() {
        return this.L;
    }

    @NotNull
    public final JsonObject J() {
        return this.R;
    }

    @NotNull
    public final e K() {
        return this.Q;
    }

    public final void L(String str, boolean z10, List<String> list, String str2, @NotNull e eVar, boolean z11) {
        Object obj;
        JsonObject jsonObject;
        boolean z12;
        this.I = str;
        this.L = z10;
        this.P = list;
        this.Q = eVar;
        this.O = z11;
        Iterator it = MfLobbyService.n1().o0("rows").iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.a(w1.N(w1.L((JsonElement) obj).get("catId")), str)) {
                break;
            }
        }
        JsonElement jsonElement = (JsonElement) obj;
        if (jsonElement != null) {
            String C2 = p1.C(w1.z(jsonElement, "lbl"));
            if (C2.length() > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                str2 = C2;
            }
            this.K = str2;
        }
        if (eVar == e.LIVE_CASINO) {
            jsonObject = w1.L(y7.e().h("lobby-vertical-category-style-live-casino"));
        } else {
            jsonObject = w1.L(y7.e().h("lobby-vertical-category-style"));
        }
        this.R = jsonObject;
        this.B = ag.e.f29169a.d(new b(this));
        B();
    }

    @NotNull
    public final LiveData<Boolean> M() {
        return this.S;
    }

    public final boolean N() {
        return this.O;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        v0 v0Var = this.B;
        if (v0Var != null) {
            v0Var.c();
        }
        t6 t6Var = this.C;
        if (t6Var != null) {
            t6Var.b();
        }
        this.B = null;
        this.C = null;
        super.onCleared();
    }
}
