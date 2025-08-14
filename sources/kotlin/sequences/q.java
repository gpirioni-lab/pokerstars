package kotlin.sequences;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

class q extends p {

    public static final class a implements Iterable<T>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Sequence f43339a;

        public a(Sequence sequence) {
            this.f43339a = sequence;
        }

        @NotNull
        public Iterator<T> iterator() {
            return this.f43339a.iterator();
        }
    }

    static final class b extends t implements Function1<T, T> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f43340l = new b();

        b() {
            super(1);
        }

        public final T invoke(T t10) {
            return t10;
        }
    }

    static final class c extends t implements Function1<T, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f43341l = new c();

        c() {
            super(1);
        }

        @NotNull
        public final Boolean invoke(T t10) {
            return Boolean.valueOf(t10 == null);
        }
    }

    /* synthetic */ class d extends p implements Function1<Sequence<? extends R>, Iterator<? extends R>> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f43342a = new d();

        d() {
            super(1, Sequence.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @NotNull
        /* renamed from: j */
        public final Iterator<R> invoke(@NotNull Sequence<? extends R> sequence) {
            return sequence.iterator();
        }
    }

    public static <T> T A(@NotNull Sequence<? extends T> sequence) {
        Iterator<? extends T> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    @NotNull
    public static <T, R> Sequence<R> B(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, ? extends R> function1) {
        return new s(sequence, function1);
    }

    @NotNull
    public static <T, R> Sequence<R> C(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, ? extends R> function1) {
        return t(new s(sequence, function1));
    }

    @NotNull
    public static <T> Sequence<T> D(@NotNull Sequence<? extends T> sequence, @NotNull Iterable<? extends T> iterable) {
        return o.f(o.l(sequence, z.V(iterable)));
    }

    @NotNull
    public static <T> Sequence<T> E(@NotNull Sequence<? extends T> sequence, T t10) {
        return o.f(o.l(sequence, o.l(t10)));
    }

    @NotNull
    public static <T> Sequence<T> F(@NotNull Sequence<? extends T> sequence, @NotNull Sequence<? extends T> sequence2) {
        return o.f(o.l(sequence, sequence2));
    }

    @NotNull
    public static <T> Sequence<T> G(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, Boolean> function1) {
        return new r(sequence, function1);
    }

    @NotNull
    public static final <T, C extends Collection<? super T>> C H(@NotNull Sequence<? extends T> sequence, @NotNull C c10) {
        for (Object add : sequence) {
            c10.add(add);
        }
        return c10;
    }

    @NotNull
    public static <T> List<T> I(@NotNull Sequence<? extends T> sequence) {
        Iterator<? extends T> it = sequence.iterator();
        if (!it.hasNext()) {
            return r.j();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return q.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @NotNull
    public static <T> List<T> J(@NotNull Sequence<? extends T> sequence) {
        return (List) H(sequence, new ArrayList());
    }

    @NotNull
    public static <T> Iterable<T> m(@NotNull Sequence<? extends T> sequence) {
        return new a(sequence);
    }

    public static <T> int n(@NotNull Sequence<? extends T> sequence) {
        Iterator<? extends T> it = sequence.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                r.s();
            }
        }
        return i10;
    }

    @NotNull
    public static <T> Sequence<T> o(@NotNull Sequence<? extends T> sequence) {
        return p(sequence, b.f43340l);
    }

    @NotNull
    public static final <T, K> Sequence<T> p(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, ? extends K> function1) {
        return new c(sequence, function1);
    }

    @NotNull
    public static <T> Sequence<T> q(@NotNull Sequence<? extends T> sequence, int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        } else if (i10 == 0) {
            return sequence;
        } else {
            if (sequence instanceof e) {
                return ((e) sequence).a(i10);
            }
            return new d(sequence, i10);
        }
    }

    @NotNull
    public static <T> Sequence<T> r(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, Boolean> function1) {
        return new g(sequence, true, function1);
    }

    @NotNull
    public static <T> Sequence<T> s(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, Boolean> function1) {
        return new g(sequence, false, function1);
    }

    @NotNull
    public static <T> Sequence<T> t(@NotNull Sequence<? extends T> sequence) {
        return s(sequence, c.f43341l);
    }

    public static <T> T u(@NotNull Sequence<? extends T> sequence) {
        Iterator<? extends T> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        return it.next();
    }

    @NotNull
    public static <T, R> Sequence<R> v(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, ? extends Sequence<? extends R>> function1) {
        return new h(sequence, function1, d.f43342a);
    }

    @NotNull
    public static final <T, A extends Appendable> A w(@NotNull Sequence<? extends T> sequence, @NotNull A a10, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, int i10, @NotNull CharSequence charSequence4, Function1<? super T, ? extends CharSequence> function1) {
        a10.append(charSequence2);
        int i11 = 0;
        for (Object next : sequence) {
            i11++;
            if (i11 > 1) {
                a10.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            j.a(a10, next, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            a10.append(charSequence4);
        }
        a10.append(charSequence3);
        return a10;
    }

    @NotNull
    public static final <T> String x(@NotNull Sequence<? extends T> sequence, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, int i10, @NotNull CharSequence charSequence4, Function1<? super T, ? extends CharSequence> function1) {
        return ((StringBuilder) w(sequence, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, function1)).toString();
    }

    public static /* synthetic */ String y(Sequence sequence, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i11 & 2) != 0 ? charSequence5 : charSequence2;
        if ((i11 & 4) == 0) {
            charSequence5 = charSequence3;
        }
        int i12 = (i11 & 8) != 0 ? -1 : i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        return x(sequence, charSequence, charSequence6, charSequence5, i12, charSequence7, function1);
    }

    public static <T> T z(@NotNull Sequence<? extends T> sequence) {
        Iterator<? extends T> it = sequence.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                next = it.next();
            }
            return next;
        }
        throw new NoSuchElementException("Sequence is empty.");
    }
}
