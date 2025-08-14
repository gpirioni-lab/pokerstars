package pn;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import on.g;
import org.jetbrains.annotations.NotNull;
import qn.l0;
import sk.u;

final class z<T> implements g<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final CoroutineContext f45687a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Object f45688b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Function2<T, d<? super Unit>, Object> f45689c;

    @f(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", l = {212}, m = "invokeSuspend")
    static final class a extends l implements Function2<T, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f45690q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f45691r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ g<T> f45692s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(g<? super T> gVar, d<? super a> dVar) {
            super(2, dVar);
            this.f45692s = gVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f45692s, dVar);
            aVar.f45691r = obj;
            return aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f45690q;
            if (i10 == 0) {
                u.b(obj);
                Object obj2 = this.f45691r;
                g<T> gVar = this.f45692s;
                this.f45690q = 1;
                if (gVar.emit(obj2, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }

        /* renamed from: l */
        public final Object invoke(T t10, d<? super Unit> dVar) {
            return ((a) create(t10, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    public z(@NotNull g<? super T> gVar, @NotNull CoroutineContext coroutineContext) {
        this.f45687a = coroutineContext;
        this.f45688b = l0.b(coroutineContext);
        this.f45689c = new a(gVar, (d<? super a>) null);
    }

    public Object emit(T t10, @NotNull d<? super Unit> dVar) {
        Object b10 = f.b(this.f45687a, t10, this.f45688b, this.f45689c, dVar);
        return b10 == d.f() ? b10 : Unit.f39065a;
    }
}
