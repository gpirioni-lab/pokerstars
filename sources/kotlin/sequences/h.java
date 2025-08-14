package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class h<T, R, E> implements Sequence<E> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Sequence<T> f43317a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function1<T, R> f43318b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Function1<R, Iterator<E>> f43319c;

    public static final class a implements Iterator<E>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f43320a;

        /* renamed from: b  reason: collision with root package name */
        private Iterator<? extends E> f43321b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h<T, R, E> f43322c;

        a(h<T, R, E> hVar) {
            this.f43322c = hVar;
            this.f43320a = hVar.f43317a.iterator();
        }

        private final boolean b() {
            boolean z10;
            Iterator<? extends E> it = this.f43321b;
            if (it == null || it.hasNext()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                this.f43321b = null;
            }
            while (true) {
                if (this.f43321b == null) {
                    if (this.f43320a.hasNext()) {
                        Iterator<? extends E> it2 = (Iterator) this.f43322c.f43319c.invoke(this.f43322c.f43318b.invoke(this.f43320a.next()));
                        if (it2.hasNext()) {
                            this.f43321b = it2;
                            break;
                        }
                    } else {
                        return false;
                    }
                } else {
                    break;
                }
            }
            return true;
        }

        public boolean hasNext() {
            return b();
        }

        public E next() {
            if (b()) {
                return this.f43321b.next();
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, ? extends R> function1, @NotNull Function1<? super R, ? extends Iterator<? extends E>> function12) {
        this.f43317a = sequence;
        this.f43318b = function1;
        this.f43319c = function12;
    }

    @NotNull
    public Iterator<E> iterator() {
        return new a(this);
    }
}
