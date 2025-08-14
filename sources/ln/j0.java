package ln;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b;
import kotlin.coroutines.d;
import kotlin.coroutines.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import qn.j;
import qn.o;
import qn.p;

public abstract class j0 extends kotlin.coroutines.a implements e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f43793a = new a((DefaultConstructorMarker) null);

    public static final class a extends b<e, j0> {

        /* renamed from: ln.j0$a$a  reason: collision with other inner class name */
        static final class C0815a extends t implements Function1<CoroutineContext.Element, j0> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0815a f43794l = new C0815a();

            C0815a() {
                super(1);
            }

            /* renamed from: a */
            public final j0 invoke(@NotNull CoroutineContext.Element element) {
                if (element instanceof j0) {
                    return (j0) element;
                }
                return null;
            }
        }

        private a() {
            super(e.V, C0815a.f43794l);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public j0() {
        super(e.V);
    }

    public abstract void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable);

    public void Y0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        X0(coroutineContext, runnable);
    }

    public boolean Z0(@NotNull CoroutineContext coroutineContext) {
        return true;
    }

    @NotNull
    public j0 a1(int i10) {
        p.a(i10);
        return new o(this, i10);
    }

    public final void g(@NotNull d<?> dVar) {
        ((j) dVar).u();
    }

    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.b<E> bVar) {
        return e.a.a(this, bVar);
    }

    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.b<?> bVar) {
        return e.a.b(this, bVar);
    }

    @NotNull
    public final <T> d<T> p(@NotNull d<? super T> dVar) {
        return new j(this, dVar);
    }

    @NotNull
    public String toString() {
        return q0.a(this) + '@' + q0.b(this);
    }
}
