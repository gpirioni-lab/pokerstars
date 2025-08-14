package ln;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

public interface y1 extends CoroutineContext.Element {
    @NotNull

    /* renamed from: c0  reason: collision with root package name */
    public static final b f43843c0 = b.f43844a;

    public static final class a {
        public static /* synthetic */ void a(y1 y1Var, CancellationException cancellationException, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    cancellationException = null;
                }
                y1Var.a(cancellationException);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }

        public static <R> R b(@NotNull y1 y1Var, R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return CoroutineContext.Element.a.a(y1Var, r10, function2);
        }

        public static <E extends CoroutineContext.Element> E c(@NotNull y1 y1Var, @NotNull CoroutineContext.b<E> bVar) {
            return CoroutineContext.Element.a.b(y1Var, bVar);
        }

        public static /* synthetic */ e1 d(y1 y1Var, boolean z10, boolean z11, Function1 function1, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    z10 = false;
                }
                if ((i10 & 2) != 0) {
                    z11 = true;
                }
                return y1Var.A(z10, z11, function1);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
        }

        @NotNull
        public static CoroutineContext e(@NotNull y1 y1Var, @NotNull CoroutineContext.b<?> bVar) {
            return CoroutineContext.Element.a.c(y1Var, bVar);
        }

        @NotNull
        public static CoroutineContext f(@NotNull y1 y1Var, @NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.a.d(y1Var, coroutineContext);
        }
    }

    public static final class b implements CoroutineContext.b<y1> {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ b f43844a = new b();

        private b() {
        }
    }

    @NotNull
    e1 A(boolean z10, boolean z11, @NotNull Function1<? super Throwable, Unit> function1);

    @NotNull
    CancellationException D();

    @NotNull
    e1 V(@NotNull Function1<? super Throwable, Unit> function1);

    void a(CancellationException cancellationException);

    boolean b();

    @NotNull
    u f0(@NotNull w wVar);

    @NotNull
    Sequence<y1> getChildren();

    y1 getParent();

    boolean isActive();

    boolean isCancelled();

    Object q0(@NotNull d<? super Unit> dVar);

    boolean start();
}
