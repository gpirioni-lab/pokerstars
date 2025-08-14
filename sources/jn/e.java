package jn;

import cl.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Function1<Object, Object> f42402a = f.f42413l;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Function1<Object, Boolean> f42403b = b.f42409l;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Function1<Object, Object> f42404c = a.f42408l;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Function1<Object, Unit> f42405d = c.f42410l;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Function2<Object, Object, Unit> f42406e = d.f42411l;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final n<Object, Object, Object, Unit> f42407f = C0771e.f42412l;

    static final class a extends t implements Function1 {

        /* renamed from: l  reason: collision with root package name */
        public static final a f42408l = new a();

        a() {
            super(1);
        }

        /* renamed from: a */
        public final Void invoke(Object obj) {
            return null;
        }
    }

    static final class b extends t implements Function1<Object, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f42409l = new b();

        b() {
            super(1);
        }

        @NotNull
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    static final class c extends t implements Function1<Object, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f42410l = new c();

        c() {
            super(1);
        }

        public final void a(Object obj) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.f39065a;
        }
    }

    static final class d extends t implements Function2<Object, Object, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f42411l = new d();

        d() {
            super(2);
        }

        public final void a(Object obj, Object obj2) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(obj, obj2);
            return Unit.f39065a;
        }
    }

    /* renamed from: jn.e$e  reason: collision with other inner class name */
    static final class C0771e extends t implements n<Object, Object, Object, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0771e f42412l = new C0771e();

        C0771e() {
            super(3);
        }

        public final void a(Object obj, Object obj2, Object obj3) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(obj, obj2, obj3);
            return Unit.f39065a;
        }
    }

    static final class f extends t implements Function1<Object, Object> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f42413l = new f();

        f() {
            super(1);
        }

        public final Object invoke(Object obj) {
            return obj;
        }
    }

    @NotNull
    public static final <T> Function1<T, Boolean> a() {
        return f42403b;
    }

    @NotNull
    public static final n<Object, Object, Object, Unit> b() {
        return f42407f;
    }
}
