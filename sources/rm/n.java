package rm;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.n1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import sk.m;
import sk.r;

public final class n implements f1 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f46363f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final long f46364a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final h0 f46365b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Set<g0> f46366c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final o0 f46367d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final m f46368e;

    public static final class a {

        /* renamed from: rm.n$a$a  reason: collision with other inner class name */
        private enum C0858a {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE
        }

        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f46369a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    rm.n$a$a[] r0 = rm.n.a.C0858a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    rm.n$a$a r1 = rm.n.a.C0858a.COMMON_SUPER_TYPE     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    rm.n$a$a r1 = rm.n.a.C0858a.INTERSECTION_TYPE     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f46369a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: rm.n.a.b.<clinit>():void");
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final o0 a(Collection<? extends o0> collection, C0858a aVar) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator<T> it = collection.iterator();
            if (it.hasNext()) {
                T next = it.next();
                while (it.hasNext()) {
                    a aVar2 = n.f46363f;
                    next = aVar2.c((o0) next, (o0) it.next(), aVar);
                }
                return (o0) next;
            }
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }

        private final o0 c(o0 o0Var, o0 o0Var2, C0858a aVar) {
            if (o0Var == null || o0Var2 == null) {
                return null;
            }
            f1 K0 = o0Var.K0();
            f1 K02 = o0Var2.K0();
            boolean z10 = K0 instanceof n;
            if (z10 && (K02 instanceof n)) {
                return e((n) K0, (n) K02, aVar);
            }
            if (z10) {
                return d((n) K0, o0Var2);
            }
            if (K02 instanceof n) {
                return d((n) K02, o0Var);
            }
            return null;
        }

        private final o0 d(n nVar, o0 o0Var) {
            if (nVar.f().contains(o0Var)) {
                return o0Var;
            }
            return null;
        }

        private final o0 e(n nVar, n nVar2, C0858a aVar) {
            Set set;
            int i10 = b.f46369a[aVar.ordinal()];
            if (i10 == 1) {
                set = z.n0(nVar.f(), nVar2.f());
            } else if (i10 == 2) {
                set = z.Y0(nVar.f(), nVar2.f());
            } else {
                throw new r();
            }
            return kotlin.reflect.jvm.internal.impl.types.h0.e(b1.f42936b.h(), new n(nVar.f46364a, nVar.f46365b, set, (DefaultConstructorMarker) null), false);
        }

        public final o0 b(@NotNull Collection<? extends o0> collection) {
            return a(collection, C0858a.INTERSECTION_TYPE);
        }
    }

    static final class b extends t implements Function0<List<o0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ n f46370l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(n nVar) {
            super(0);
            this.f46370l = nVar;
        }

        @NotNull
        public final List<o0> invoke() {
            List<o0> p10 = r.p(n1.f(this.f46370l.l().x().n(), q.e(new l1(v1.IN_VARIANCE, this.f46370l.f46367d)), (b1) null, 2, (Object) null));
            if (!this.f46370l.h()) {
                p10.add(this.f46370l.l().L());
            }
            return p10;
        }
    }

    static final class c extends t implements Function1<g0, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f46371l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull g0 g0Var) {
            return g0Var.toString();
        }
    }

    private n(long j10, h0 h0Var, Set<? extends g0> set) {
        this.f46367d = kotlin.reflect.jvm.internal.impl.types.h0.e(b1.f42936b.h(), this, false);
        this.f46368e = o.a(new b(this));
        this.f46364a = j10;
        this.f46365b = h0Var;
        this.f46366c = set;
    }

    public /* synthetic */ n(long j10, h0 h0Var, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, h0Var, set);
    }

    private final List<g0> g() {
        return (List) this.f46368e.getValue();
    }

    /* access modifiers changed from: private */
    public final boolean h() {
        Collection<g0> a10 = t.a(this.f46365b);
        if ((a10 instanceof Collection) && a10.isEmpty()) {
            return true;
        }
        for (g0 contains : a10) {
            if (!(!this.f46366c.contains(contains))) {
                return false;
            }
        }
        return true;
    }

    private final String j() {
        return '[' + z.r0(this.f46366c, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, c.f46371l, 30, (Object) null) + ']';
    }

    @NotNull
    public final Set<g0> f() {
        return this.f46366c;
    }

    @NotNull
    public List<pl.f1> getParameters() {
        return r.j();
    }

    @NotNull
    public Collection<g0> i() {
        return g();
    }

    @NotNull
    public h l() {
        return this.f46365b.l();
    }

    @NotNull
    public f1 m(@NotNull g gVar) {
        return this;
    }

    public pl.h n() {
        return null;
    }

    public boolean o() {
        return false;
    }

    @NotNull
    public String toString() {
        return "IntegerLiteralType" + j();
    }
}
