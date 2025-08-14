package un;

import cl.n;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ln.g3;
import ln.j0;
import ln.o;
import ln.p;
import ln.q0;
import ln.r;
import org.jetbrains.annotations.NotNull;
import qn.e0;
import qn.h0;
import tn.j;

public class b extends d implements a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f46643i = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "owner");
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final n<j<?>, Object, Object, Function1<Throwable, Unit>> f46644h;
    private volatile Object owner;

    private final class a implements o<Unit>, g3 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final p<Unit> f46645a;

        /* renamed from: b  reason: collision with root package name */
        public final Object f46646b;

        /* renamed from: un.b$a$a  reason: collision with other inner class name */
        static final class C0867a extends t implements Function1<Throwable, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f46648l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ a f46649m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0867a(b bVar, a aVar) {
                super(1);
                this.f46648l = bVar;
                this.f46649m = aVar;
            }

            public final void b(@NotNull Throwable th2) {
                this.f46648l.c(this.f46649m.f46646b);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((Throwable) obj);
                return Unit.f39065a;
            }
        }

        /* renamed from: un.b$a$b  reason: collision with other inner class name */
        static final class C0868b extends t implements Function1<Throwable, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f46650l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ a f46651m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0868b(b bVar, a aVar) {
                super(1);
                this.f46650l = bVar;
                this.f46651m = aVar;
            }

            public final void b(@NotNull Throwable th2) {
                b.f46643i.set(this.f46650l, this.f46651m.f46646b);
                this.f46650l.c(this.f46651m.f46646b);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((Throwable) obj);
                return Unit.f39065a;
            }
        }

        public a(@NotNull p<? super Unit> pVar, Object obj) {
            this.f46645a = pVar;
            this.f46646b = obj;
        }

        /* renamed from: a */
        public void h(@NotNull Unit unit, Function1<? super Throwable, Unit> function1) {
            b.f46643i.set(b.this, this.f46646b);
            this.f46645a.h(unit, new C0867a(b.this, this));
        }

        public boolean b() {
            return this.f46645a.b();
        }

        public void c(@NotNull e0<?> e0Var, int i10) {
            this.f46645a.c(e0Var, i10);
        }

        /* renamed from: d */
        public void o(@NotNull j0 j0Var, @NotNull Unit unit) {
            this.f46645a.o(j0Var, unit);
        }

        public void e(@NotNull Function1<? super Throwable, Unit> function1) {
            this.f46645a.e(function1);
        }

        public Object f(@NotNull Throwable th2) {
            return this.f46645a.f(th2);
        }

        /* renamed from: g */
        public Object r(@NotNull Unit unit, Object obj, Function1<? super Throwable, Unit> function1) {
            Object r10 = this.f46645a.r(unit, obj, new C0868b(b.this, this));
            if (r10 != null) {
                b.f46643i.set(b.this, this.f46646b);
            }
            return r10;
        }

        @NotNull
        public CoroutineContext getContext() {
            return this.f46645a.getContext();
        }

        public boolean i(Throwable th2) {
            return this.f46645a.i(th2);
        }

        public void resumeWith(@NotNull Object obj) {
            this.f46645a.resumeWith(obj);
        }

        public void w(@NotNull Object obj) {
            this.f46645a.w(obj);
        }
    }

    /* renamed from: un.b$b  reason: collision with other inner class name */
    static final class C0869b extends t implements n<j<?>, Object, Object, Function1<? super Throwable, ? extends Unit>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b f46652l;

        /* renamed from: un.b$b$a */
        static final class a extends t implements Function1<Throwable, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f46653l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ Object f46654m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(b bVar, Object obj) {
                super(1);
                this.f46653l = bVar;
                this.f46654m = obj;
            }

            public final void b(@NotNull Throwable th2) {
                this.f46653l.c(this.f46654m);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((Throwable) obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0869b(b bVar) {
            super(3);
            this.f46652l = bVar;
        }

        @NotNull
        /* renamed from: a */
        public final Function1<Throwable, Unit> invoke(@NotNull j<?> jVar, Object obj, Object obj2) {
            return new a(this.f46652l, obj);
        }
    }

    public b(boolean z10) {
        super(1, z10 ? 1 : 0);
        h0 h0Var;
        if (z10) {
            h0Var = null;
        } else {
            h0Var = c.f46655a;
        }
        this.owner = h0Var;
        this.f46644h = new C0869b(this);
    }

    static /* synthetic */ Object o(b bVar, Object obj, d<? super Unit> dVar) {
        if (bVar.q(obj)) {
            return Unit.f39065a;
        }
        Object p10 = bVar.p(obj, dVar);
        if (p10 == d.f()) {
            return p10;
        }
        return Unit.f39065a;
    }

    private final Object p(Object obj, d<? super Unit> dVar) {
        p b10 = r.b(c.d(dVar));
        try {
            d(new a(b10, obj));
            Object z10 = b10.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            if (z10 == d.f()) {
                return z10;
            }
            return Unit.f39065a;
        } catch (Throwable th2) {
            b10.K();
            throw th2;
        }
    }

    private final int r(Object obj) {
        while (!j()) {
            if (obj == null) {
                return 1;
            }
            if (n(obj)) {
                return 2;
            }
            if (a()) {
                return 1;
            }
        }
        f46643i.set(this, obj);
        return 0;
    }

    public boolean a() {
        return h() == 0;
    }

    public Object b(Object obj, @NotNull d<? super Unit> dVar) {
        return o(this, obj, dVar);
    }

    public void c(Object obj) {
        boolean z10;
        while (a()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46643i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 != c.f46655a) {
                if (obj2 == obj || obj == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj2, c.f46655a)) {
                    i();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public boolean n(@NotNull Object obj) {
        while (a()) {
            Object obj2 = f46643i.get(this);
            if (obj2 != c.f46655a) {
                if (obj2 == obj) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public boolean q(Object obj) {
        int r10 = r(obj);
        if (r10 == 0) {
            return true;
        }
        if (r10 == 1) {
            return false;
        }
        if (r10 != 2) {
            throw new IllegalStateException("unexpected".toString());
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @NotNull
    public String toString() {
        return "Mutex@" + q0.b(this) + "[isLocked=" + a() + ",owner=" + f46643i.get(this) + ']';
    }
}
