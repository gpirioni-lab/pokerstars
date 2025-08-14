package ln;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import org.jetbrains.annotations.NotNull;
import sk.t;

final class e<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f43741b = AtomicIntegerFieldUpdater.newUpdater(e.class, "notCompletedCount");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final t0<T>[] f43742a;
    private volatile int notCompletedCount;

    private final class a extends f2 {
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater f43743h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer");
        private volatile Object _disposer;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final o<List<? extends T>> f43744e;

        /* renamed from: f  reason: collision with root package name */
        public e1 f43745f;

        public a(@NotNull o<? super List<? extends T>> oVar) {
            this.f43744e = oVar;
        }

        public final void A(e<T>.b bVar) {
            f43743h.set(this, bVar);
        }

        public final void B(@NotNull e1 e1Var) {
            this.f43745f = e1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            v((Throwable) obj);
            return Unit.f39065a;
        }

        public void v(Throwable th2) {
            if (th2 != null) {
                Object f10 = this.f43744e.f(th2);
                if (f10 != null) {
                    this.f43744e.w(f10);
                    e<T>.b y10 = y();
                    if (y10 != null) {
                        y10.j();
                    }
                }
            } else if (e.f43741b.decrementAndGet(e.this) == 0) {
                o<List<? extends T>> oVar = this.f43744e;
                t0[] a10 = e.this.f43742a;
                ArrayList arrayList = new ArrayList(a10.length);
                for (t0 m10 : a10) {
                    arrayList.add(m10.m());
                }
                oVar.resumeWith(t.b(arrayList));
            }
        }

        public final e<T>.b y() {
            return (b) f43743h.get(this);
        }

        @NotNull
        public final e1 z() {
            e1 e1Var = this.f43745f;
            if (e1Var != null) {
                return e1Var;
            }
            return null;
        }
    }

    private final class b extends m {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final e<T>.a[] f43747a;

        public b(@NotNull e<T>.a[] aVarArr) {
            this.f43747a = aVarArr;
        }

        public void i(Throwable th2) {
            j();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            i((Throwable) obj);
            return Unit.f39065a;
        }

        public final void j() {
            for (e<T>.a z10 : this.f43747a) {
                z10.z().dispose();
            }
        }

        @NotNull
        public String toString() {
            return "DisposeHandlersOnCancel[" + this.f43747a + ']';
        }
    }

    public e(@NotNull t0<? extends T>[] t0VarArr) {
        this.f43742a = t0VarArr;
        this.notCompletedCount = t0VarArr.length;
    }

    public final Object c(@NotNull d<? super List<? extends T>> dVar) {
        p pVar = new p(c.d(dVar), 1);
        pVar.C();
        int length = this.f43742a.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            t0 t0Var = this.f43742a[i10];
            t0Var.start();
            a aVar = new a(pVar);
            aVar.B(t0Var.V(aVar));
            Unit unit = Unit.f39065a;
            aVarArr[i10] = aVar;
        }
        b bVar = new b(aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            aVarArr[i11].A(bVar);
        }
        if (pVar.b()) {
            bVar.j();
        } else {
            pVar.e(bVar);
        }
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            h.c(dVar);
        }
        return z10;
    }
}
