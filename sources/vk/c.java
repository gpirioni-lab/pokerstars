package vk;

import cl.n;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.g;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t0;
import org.jetbrains.annotations.NotNull;
import sk.u;

class c {

    public static final class a extends j {

        /* renamed from: q  reason: collision with root package name */
        private int f40573q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Function1 f40574r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(kotlin.coroutines.d dVar, Function1 function1) {
            super(dVar);
            this.f40574r = function1;
        }

        /* access modifiers changed from: protected */
        public Object invokeSuspend(@NotNull Object obj) {
            int i10 = this.f40573q;
            if (i10 == 0) {
                this.f40573q = 1;
                u.b(obj);
                return ((Function1) t0.f(this.f40574r, 1)).invoke(this);
            } else if (i10 == 1) {
                this.f40573q = 2;
                u.b(obj);
                return obj;
            } else {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }

    public static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        private int f40575q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Function1 f40576r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(kotlin.coroutines.d dVar, CoroutineContext coroutineContext, Function1 function1) {
            super(dVar, coroutineContext);
            this.f40576r = function1;
        }

        /* access modifiers changed from: protected */
        public Object invokeSuspend(@NotNull Object obj) {
            int i10 = this.f40575q;
            if (i10 == 0) {
                this.f40575q = 1;
                u.b(obj);
                return ((Function1) t0.f(this.f40576r, 1)).invoke(this);
            } else if (i10 == 1) {
                this.f40575q = 2;
                u.b(obj);
                return obj;
            } else {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }

    /* renamed from: vk.c$c  reason: collision with other inner class name */
    public static final class C0712c extends j {

        /* renamed from: q  reason: collision with root package name */
        private int f40577q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Function2 f40578r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Object f40579s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0712c(kotlin.coroutines.d dVar, Function2 function2, Object obj) {
            super(dVar);
            this.f40578r = function2;
            this.f40579s = obj;
        }

        /* access modifiers changed from: protected */
        public Object invokeSuspend(@NotNull Object obj) {
            int i10 = this.f40577q;
            if (i10 == 0) {
                this.f40577q = 1;
                u.b(obj);
                return ((Function2) t0.f(this.f40578r, 2)).invoke(this.f40579s, this);
            } else if (i10 == 1) {
                this.f40577q = 2;
                u.b(obj);
                return obj;
            } else {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }

    public static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        private int f40580q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Function2 f40581r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Object f40582s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(kotlin.coroutines.d dVar, CoroutineContext coroutineContext, Function2 function2, Object obj) {
            super(dVar, coroutineContext);
            this.f40581r = function2;
            this.f40582s = obj;
        }

        /* access modifiers changed from: protected */
        public Object invokeSuspend(@NotNull Object obj) {
            int i10 = this.f40580q;
            if (i10 == 0) {
                this.f40580q = 1;
                u.b(obj);
                return ((Function2) t0.f(this.f40581r, 2)).invoke(this.f40582s, this);
            } else if (i10 == 1) {
                this.f40580q = 2;
                u.b(obj);
                return obj;
            } else {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }

    public static final class e extends j {
        e(kotlin.coroutines.d<? super T> dVar) {
            super(dVar);
        }

        /* access modifiers changed from: protected */
        public Object invokeSuspend(@NotNull Object obj) {
            u.b(obj);
            return obj;
        }
    }

    public static final class f extends kotlin.coroutines.jvm.internal.d {
        f(kotlin.coroutines.d<? super T> dVar, CoroutineContext coroutineContext) {
            super(dVar, coroutineContext);
        }

        /* access modifiers changed from: protected */
        public Object invokeSuspend(@NotNull Object obj) {
            u.b(obj);
            return obj;
        }
    }

    @NotNull
    public static <T> kotlin.coroutines.d<Unit> a(@NotNull Function1<? super kotlin.coroutines.d<? super T>, ? extends Object> function1, @NotNull kotlin.coroutines.d<? super T> dVar) {
        kotlin.coroutines.d<? super T> a10 = h.a(dVar);
        if (function1 instanceof kotlin.coroutines.jvm.internal.a) {
            return ((kotlin.coroutines.jvm.internal.a) function1).create(a10);
        }
        CoroutineContext context = a10.getContext();
        if (context == g.f39114a) {
            return new a(a10, function1);
        }
        return new b(a10, context, function1);
    }

    @NotNull
    public static <R, T> kotlin.coroutines.d<Unit> b(@NotNull Function2<? super R, ? super kotlin.coroutines.d<? super T>, ? extends Object> function2, R r10, @NotNull kotlin.coroutines.d<? super T> dVar) {
        kotlin.coroutines.d<? super T> a10 = h.a(dVar);
        if (function2 instanceof kotlin.coroutines.jvm.internal.a) {
            return ((kotlin.coroutines.jvm.internal.a) function2).create(r10, a10);
        }
        CoroutineContext context = a10.getContext();
        if (context == g.f39114a) {
            return new C0712c(a10, function2, r10);
        }
        return new d(a10, context, function2, r10);
    }

    private static final <T> kotlin.coroutines.d<T> c(kotlin.coroutines.d<? super T> dVar) {
        CoroutineContext context = dVar.getContext();
        if (context == g.f39114a) {
            return new e(dVar);
        }
        return new f(dVar, context);
    }

    @NotNull
    public static <T> kotlin.coroutines.d<T> d(@NotNull kotlin.coroutines.d<? super T> dVar) {
        kotlin.coroutines.d<Object> intercepted;
        kotlin.coroutines.jvm.internal.d dVar2 = dVar instanceof kotlin.coroutines.jvm.internal.d ? (kotlin.coroutines.jvm.internal.d) dVar : null;
        return (dVar2 == null || (intercepted = dVar2.intercepted()) == null) ? dVar : intercepted;
    }

    public static <R, P, T> Object e(@NotNull n<? super R, ? super P, ? super kotlin.coroutines.d<? super T>, ? extends Object> nVar, R r10, P p10, @NotNull kotlin.coroutines.d<? super T> dVar) {
        return ((n) t0.f(nVar, 3)).invoke(r10, p10, c(h.a(dVar)));
    }
}
