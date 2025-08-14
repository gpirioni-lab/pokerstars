package pn;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.e;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.c2;
import on.g;
import org.jetbrains.annotations.NotNull;

public final class t<T> extends d implements g<T> {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public final g<T> f45675q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public final CoroutineContext f45676r;

    /* renamed from: s  reason: collision with root package name */
    public final int f45677s;

    /* renamed from: t  reason: collision with root package name */
    private CoroutineContext f45678t;

    /* renamed from: u  reason: collision with root package name */
    private kotlin.coroutines.d<? super Unit> f45679u;

    static final class a extends kotlin.jvm.internal.t implements Function2<Integer, CoroutineContext.Element, Integer> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f45680l = new a();

        a() {
            super(2);
        }

        @NotNull
        public final Integer a(int i10, @NotNull CoroutineContext.Element element) {
            return Integer.valueOf(i10 + 1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (CoroutineContext.Element) obj2);
        }
    }

    public t(@NotNull g<? super T> gVar, @NotNull CoroutineContext coroutineContext) {
        super(q.f45669a, kotlin.coroutines.g.f39114a);
        this.f45675q = gVar;
        this.f45676r = coroutineContext;
        this.f45677s = ((Number) coroutineContext.fold(0, a.f45680l)).intValue();
    }

    private final void l(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, T t10) {
        if (coroutineContext2 instanceof l) {
            q((l) coroutineContext2, t10);
        }
        v.a(this, coroutineContext);
    }

    private final Object n(kotlin.coroutines.d<? super Unit> dVar, T t10) {
        CoroutineContext context = dVar.getContext();
        c2.i(context);
        CoroutineContext coroutineContext = this.f45678t;
        if (coroutineContext != context) {
            l(context, coroutineContext, t10);
            this.f45678t = context;
        }
        this.f45679u = dVar;
        Object invoke = u.f45681a.invoke(this.f45675q, t10, this);
        if (!Intrinsics.a(invoke, d.f())) {
            this.f45679u = null;
        }
        return invoke;
    }

    private final void q(l lVar, Object obj) {
        throw new IllegalStateException(k.f("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + lVar.f45662a + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    public Object emit(T t10, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        try {
            Object n10 = n(dVar, t10);
            if (n10 == d.f()) {
                h.c(dVar);
            }
            if (n10 == d.f()) {
                return n10;
            }
            return Unit.f39065a;
        } catch (Throwable th2) {
            this.f45678t = new l(th2, dVar.getContext());
            throw th2;
        }
    }

    public e getCallerFrame() {
        kotlin.coroutines.d<? super Unit> dVar = this.f45679u;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    @NotNull
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.f45678t;
        return coroutineContext == null ? kotlin.coroutines.g.f39114a : coroutineContext;
    }

    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @NotNull
    public Object invokeSuspend(@NotNull Object obj) {
        Throwable e10 = sk.t.e(obj);
        if (e10 != null) {
            this.f45678t = new l(e10, getContext());
        }
        kotlin.coroutines.d<? super Unit> dVar = this.f45679u;
        if (dVar != null) {
            dVar.resumeWith(obj);
        }
        return d.f();
    }

    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
