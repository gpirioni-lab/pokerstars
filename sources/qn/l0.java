package qn;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ln.w2;
import org.jetbrains.annotations.NotNull;

public final class l0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f45864a = new h0("NO_THREAD_ELEMENTS");
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Function2<Object, CoroutineContext.Element, Object> f45865b = a.f45868l;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Function2<w2<?>, CoroutineContext.Element, w2<?>> f45866c = b.f45869l;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Function2<p0, CoroutineContext.Element, p0> f45867d = c.f45870l;

    static final class a extends t implements Function2<Object, CoroutineContext.Element, Object> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f45868l = new a();

        a() {
            super(2);
        }

        /* renamed from: a */
        public final Object invoke(Object obj, @NotNull CoroutineContext.Element element) {
            Integer num;
            int i10;
            if (!(element instanceof w2)) {
                return obj;
            }
            if (obj instanceof Integer) {
                num = (Integer) obj;
            } else {
                num = null;
            }
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 1;
            }
            if (i10 == 0) {
                return element;
            }
            return Integer.valueOf(i10 + 1);
        }
    }

    static final class b extends t implements Function2<w2<?>, CoroutineContext.Element, w2<?>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f45869l = new b();

        b() {
            super(2);
        }

        /* renamed from: a */
        public final w2<?> invoke(w2<?> w2Var, @NotNull CoroutineContext.Element element) {
            if (w2Var != null) {
                return w2Var;
            }
            if (element instanceof w2) {
                return (w2) element;
            }
            return null;
        }
    }

    static final class c extends t implements Function2<p0, CoroutineContext.Element, p0> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f45870l = new c();

        c() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final p0 invoke(@NotNull p0 p0Var, @NotNull CoroutineContext.Element element) {
            if (element instanceof w2) {
                w2 w2Var = (w2) element;
                p0Var.a(w2Var, w2Var.T0(p0Var.f45882a));
            }
            return p0Var;
        }
    }

    public static final void a(@NotNull CoroutineContext coroutineContext, Object obj) {
        if (obj != f45864a) {
            if (obj instanceof p0) {
                ((p0) obj).b(coroutineContext);
            } else {
                ((w2) coroutineContext.fold(null, f45866c)).a0(coroutineContext, obj);
            }
        }
    }

    @NotNull
    public static final Object b(@NotNull CoroutineContext coroutineContext) {
        return coroutineContext.fold(0, f45865b);
    }

    public static final Object c(@NotNull CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        if (obj == 0) {
            return f45864a;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new p0(coroutineContext, ((Number) obj).intValue()), f45867d);
        }
        return ((w2) obj).T0(coroutineContext);
    }
}
