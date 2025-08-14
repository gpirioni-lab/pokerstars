package on;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nn.r;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class i {

    public static final class a implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f44417a;

        public a(Object obj) {
            this.f44417a = obj;
        }

        public Object collect(@NotNull g<? super T> gVar, @NotNull d<? super Unit> dVar) {
            Object emit = gVar.emit(this.f44417a, dVar);
            if (emit == d.f()) {
                return emit;
            }
            return Unit.f39065a;
        }
    }

    @NotNull
    public static final <T> f<T> a(@NotNull Function2<? super r<? super T>, ? super d<? super Unit>, ? extends Object> function2) {
        return new b(function2, (CoroutineContext) null, 0, (nn.a) null, 14, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final <T> f<T> b(@NotNull Function2<? super g<? super T>, ? super d<? super Unit>, ? extends Object> function2) {
        return new a0(function2);
    }

    @NotNull
    public static final <T> f<T> c(T t10) {
        return new a(t10);
    }
}
