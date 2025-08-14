package pn;

import cl.n;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t0;
import on.g;
import org.jetbrains.annotations.NotNull;

public final class u {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final n<g<Object>, Object, d<? super Unit>, Object> f45681a = ((n) t0.f(a.f45682a, 3));

    /* synthetic */ class a extends p implements n<g<? super Object>, Object, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f45682a = new a();

        a() {
            super(3, g.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* renamed from: j */
        public final Object invoke(@NotNull g<Object> gVar, Object obj, @NotNull d<? super Unit> dVar) {
            return gVar.emit(obj, dVar);
        }
    }
}
