package ye;

import ag.e;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.u0;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.j3;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.v0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import kotlin.text.Regex;
import le.f;
import le.p0;
import ln.c1;
import ln.j0;
import ln.m0;
import ln.o0;
import ln.w0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class b extends u0 {
    private v0 B = e.f29169a.d(new a(this));
    @NotNull
    private final j0 C = c1.a();
    /* access modifiers changed from: private */
    @NotNull
    public final d0<LinkedList<f>> I = new d0<>();
    /* access modifiers changed from: private */
    @NotNull
    public final d0<Boolean> K = new d0<>(Boolean.FALSE);
    private y1 L;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b f28904l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(b bVar) {
            super(0);
            this.f28904l = bVar;
        }

        public final void invoke() {
            this.f28904l.K.postValue(Boolean.TRUE);
        }
    }

    /* renamed from: ye.b$b  reason: collision with other inner class name */
    static final class C0453b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28905l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ long f28906m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ long f28907n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ LinkedList<f> f28908o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0453b(String str, long j10, long j11, LinkedList<f> linkedList) {
            super(0);
            this.f28905l = str;
            this.f28906m = j10;
            this.f28907n = j11;
            this.f28908o = linkedList;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28905l;
            long j10 = this.f28906m - this.f28907n;
            int size = this.f28908o.size();
            return "Search Casino Games for query=" + str + " Time= " + j10 + "milliseconds  games=" + size;
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f28909l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Not a valid gType or vType";
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.viewmodels.SearchCasinoGamesViewModel$searchCasinoGames$2", f = "SearchCasinoGamesViewModel.kt", l = {64}, m = "invokeSuspend")
    static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f28910q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ String f28911r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ b f28912s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, b bVar, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f28911r = str;
            this.f28912s = bVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f28911r, this.f28912s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f28910q;
            if (i10 == 0) {
                u.b(obj);
                this.f28910q = 1;
                if (w0.a(325, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String decode = Uri.decode(this.f28911r);
            LinkedList a10 = this.f28912s.e(this.f28911r, decode);
            this.f28912s.I.postValue(a10);
            this.f28912s.F(decode, a10, 20);
            return Unit.f39065a;
        }
    }

    private final o3 D(String str) {
        String str2;
        List<String> i10 = new Regex("_").i(str, 0);
        String str3 = i10.get(0);
        if (i10.size() > 1) {
            str2 = i10.get(1);
        } else {
            str2 = "";
        }
        try {
            return s1.q(Long.parseLong(str3), Long.parseLong(str2));
        } catch (NumberFormatException unused) {
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LOBBIES, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, c.f28909l, 6, (Object) null);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public final void F(String str, LinkedList<f> linkedList, int i10) {
        boolean z10;
        o3 c10;
        p0 h10;
        ArrayList arrayList = new ArrayList();
        int size = linkedList.size();
        boolean z11 = false;
        int i11 = 0;
        while (i11 < size && i11 < i10) {
            f fVar = linkedList.get(i11);
            if (!(fVar == null || (c10 = fVar.c()) == null || (h10 = h(c10.k(), c10.o().k(), c10)) == null)) {
                arrayList.add(h10);
            }
            i11++;
        }
        if (str != null) {
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                z11 = true;
            }
        }
        if (z11) {
            sd.c.f28159a.t(str, arrayList, linkedList.size());
        }
    }

    /* access modifiers changed from: private */
    public final LinkedList<f> e(String str, String str2) {
        o3 o3Var;
        LinkedList<f> linkedList;
        String str3 = str2;
        long currentTimeMillis = System.currentTimeMillis();
        Map<j3, Set<o3>> map = null;
        if (str3 == null) {
            o3Var = null;
        } else if (s.W(str3, "_", false, 2, (Object) null)) {
            o3Var = D(str3);
        } else {
            map = s1.O(str2);
            o3Var = null;
        }
        if (map != null) {
            linkedList = g(map);
        } else {
            linkedList = f(o3Var);
        }
        LinkedList<f> linkedList2 = linkedList;
        a3.f(a3.f30956a, this, com.pokerstars.mf.f.LOBBIES, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0453b(str, System.currentTimeMillis(), currentTimeMillis, linkedList2), 6, (Object) null);
        return linkedList2;
    }

    private final LinkedList<f> f(o3 o3Var) {
        LinkedList<f> linkedList = new LinkedList<>();
        if (o3Var != null) {
            linkedList.add(new f(o3Var, o3Var.l(), o3Var.m()));
        }
        return linkedList;
    }

    private final LinkedList<f> g(Map<j3, ? extends Set<o3>> map) {
        LinkedList<f> linkedList = new LinkedList<>();
        if (map != null) {
            for (Map.Entry next : map.entrySet()) {
                Set<o3> set = (Set) next.getValue();
                String a10 = ((j3) next.getKey()).a();
                if (!set.isEmpty()) {
                    String V0 = MfLobbyService.n1().V0(a10);
                    ArrayList arrayList = new ArrayList(s.u(set, 10));
                    for (o3 fVar : set) {
                        arrayList.add(Boolean.valueOf(linkedList.add(new f(fVar, a10, V0))));
                    }
                }
            }
        }
        return linkedList;
    }

    private final p0 h(long j10, String str, o3 o3Var) {
        String str2;
        if (o3Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(o3Var.o().j());
        e1 r10 = o3Var.r();
        if (r10 != null) {
            str2 = r10.getCode();
        } else {
            str2 = "";
        }
        String str3 = str2;
        int i10 = (int) j10;
        if (str == null) {
            return null;
        }
        return new p0(i10, (int) o3Var.G(), str, o3Var.i(), o3Var.t(), str3, arrayList, o3Var.A(), o3Var.B());
    }

    @NotNull
    public final LiveData<LinkedList<f>> B() {
        return this.I;
    }

    @NotNull
    public final LiveData<Boolean> C() {
        return this.K;
    }

    public final void E(@NotNull String str) {
        y1 y1Var = this.L;
        if (y1Var != null) {
            if (y1Var == null) {
                y1Var = null;
            }
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        this.L = k.d(androidx.lifecycle.v0.a(this), this.C, (o0) null, new d(str, this, (kotlin.coroutines.d<? super d>) null), 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        v0 v0Var = this.B;
        if (v0Var != null) {
            v0Var.c();
        }
        this.B = null;
        super.onCleared();
    }
}
