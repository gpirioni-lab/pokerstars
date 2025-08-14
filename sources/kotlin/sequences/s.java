package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class s<T, R> implements Sequence<R> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Sequence<T> f43349a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function1<T, R> f43350b;

    public static final class a implements Iterator<R>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f43351a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ s<T, R> f43352b;

        a(s<T, R> sVar) {
            this.f43352b = sVar;
            this.f43351a = sVar.f43349a.iterator();
        }

        public boolean hasNext() {
            return this.f43351a.hasNext();
        }

        public R next() {
            return this.f43352b.f43350b.invoke(this.f43351a.next());
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public s(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, ? extends R> function1) {
        this.f43349a = sequence;
        this.f43350b = function1;
    }

    @NotNull
    public final <E> Sequence<E> d(@NotNull Function1<? super R, ? extends Iterator<? extends E>> function1) {
        return new h(this.f43349a, this.f43350b, function1);
    }

    @NotNull
    public Iterator<R> iterator() {
        return new a(this);
    }
}
