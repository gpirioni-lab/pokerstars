package kotlin.reflect.jvm.internal;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.f;
import kotlin.reflect.p;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final a<l<? extends Object>> f42602a = b.a(d.f42610l);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final a<r> f42603b = b.a(e.f42611l);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final a<p> f42604c = b.a(a.f42607l);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final a<p> f42605d = b.a(C0779c.f42609l);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final a<ConcurrentHashMap<Pair<List<KTypeProjection>, Boolean>, p>> f42606e = b.a(b.f42608l);

    static final class a extends t implements Function1<Class<?>, p> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f42607l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final p invoke(@NotNull Class<?> cls) {
            return il.c.b(c.c(cls), r.j(), false, r.j());
        }
    }

    static final class b extends t implements Function1<Class<?>, ConcurrentHashMap<Pair<? extends List<? extends KTypeProjection>, ? extends Boolean>, p>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f42608l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final ConcurrentHashMap<Pair<List<KTypeProjection>, Boolean>, p> invoke(@NotNull Class<?> cls) {
            return new ConcurrentHashMap<>();
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.c$c  reason: collision with other inner class name */
    static final class C0779c extends t implements Function1<Class<?>, p> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0779c f42609l = new C0779c();

        C0779c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final p invoke(@NotNull Class<?> cls) {
            return il.c.b(c.c(cls), r.j(), true, r.j());
        }
    }

    static final class d extends t implements Function1<Class<?>, l<? extends Object>> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f42610l = new d();

        d() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final l<? extends Object> invoke(@NotNull Class<?> cls) {
            return new l<>(cls);
        }
    }

    static final class e extends t implements Function1<Class<?>, r> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f42611l = new e();

        e() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final r invoke(@NotNull Class<?> cls) {
            return new r(cls);
        }
    }

    @NotNull
    public static final <T> p a(@NotNull Class<T> cls, @NotNull List<KTypeProjection> list, boolean z10) {
        if (!list.isEmpty()) {
            return b(cls, list, z10);
        }
        if (z10) {
            return f42605d.a(cls);
        }
        return f42604c.a(cls);
    }

    private static final <T> p b(Class<T> cls, List<KTypeProjection> list, boolean z10) {
        ConcurrentHashMap a10 = f42606e.a(cls);
        Pair<A, B> a11 = y.a(list, Boolean.valueOf(z10));
        Object obj = a10.get(a11);
        if (obj == null) {
            p b10 = il.c.b(c(cls), list, z10, r.j());
            Object putIfAbsent = a10.putIfAbsent(a11, b10);
            if (putIfAbsent == null) {
                obj = b10;
            } else {
                obj = putIfAbsent;
            }
        }
        return (p) obj;
    }

    @NotNull
    public static final <T> l<T> c(@NotNull Class<T> cls) {
        return f42602a.a(cls);
    }

    @NotNull
    public static final <T> f d(@NotNull Class<T> cls) {
        return f42603b.a(cls);
    }
}
