package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

class o extends n {

    public static final class a implements Sequence<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterator f43333a;

        public a(Iterator it) {
            this.f43333a = it;
        }

        @NotNull
        public Iterator<T> iterator() {
            return this.f43333a;
        }
    }

    static final class b extends t implements Function1<Sequence<? extends T>, Iterator<? extends T>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f43334l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Iterator<T> invoke(@NotNull Sequence<? extends T> sequence) {
            return sequence.iterator();
        }
    }

    static final class c extends t implements Function1<Iterable<? extends T>, Iterator<? extends T>> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f43335l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Iterator<T> invoke(@NotNull Iterable<? extends T> iterable) {
            return iterable.iterator();
        }
    }

    static final class d extends t implements Function1<T, T> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f43336l = new d();

        d() {
            super(1);
        }

        public final T invoke(T t10) {
            return t10;
        }
    }

    static final class e extends t implements Function1<T, T> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0<T> f43337l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(Function0<? extends T> function0) {
            super(1);
            this.f43337l = function0;
        }

        public final T invoke(@NotNull T t10) {
            return this.f43337l.invoke();
        }
    }

    static final class f extends t implements Function0<T> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ T f43338l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(T t10) {
            super(0);
            this.f43338l = t10;
        }

        public final T invoke() {
            return this.f43338l;
        }
    }

    @NotNull
    public static <T> Sequence<T> c(@NotNull Iterator<? extends T> it) {
        return d(new a(it));
    }

    @NotNull
    public static <T> Sequence<T> d(@NotNull Sequence<? extends T> sequence) {
        return sequence instanceof a ? sequence : new a(sequence);
    }

    @NotNull
    public static <T> Sequence<T> e() {
        return f.f43309a;
    }

    @NotNull
    public static final <T> Sequence<T> f(@NotNull Sequence<? extends Sequence<? extends T>> sequence) {
        return g(sequence, b.f43334l);
    }

    private static final <T, R> Sequence<R> g(Sequence<? extends T> sequence, Function1<? super T, ? extends Iterator<? extends R>> function1) {
        if (sequence instanceof s) {
            return ((s) sequence).d(function1);
        }
        return new h(sequence, d.f43336l, function1);
    }

    @NotNull
    public static <T> Sequence<T> h(@NotNull Sequence<? extends Iterable<? extends T>> sequence) {
        return g(sequence, c.f43335l);
    }

    @NotNull
    public static <T> Sequence<T> i(T t10, @NotNull Function1<? super T, ? extends T> function1) {
        if (t10 == null) {
            return f.f43309a;
        }
        return new i(new f(t10), function1);
    }

    @NotNull
    public static <T> Sequence<T> j(@NotNull Function0<? extends T> function0) {
        return d(new i(function0, new e(function0)));
    }

    @NotNull
    public static <T> Sequence<T> k(@NotNull Function0<? extends T> function0, @NotNull Function1<? super T, ? extends T> function1) {
        return new i(function0, function1);
    }

    @NotNull
    public static final <T> Sequence<T> l(@NotNull T... tArr) {
        return tArr.length == 0 ? e() : m.u(tArr);
    }
}
