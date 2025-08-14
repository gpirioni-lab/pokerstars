package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.jetbrains.annotations.NotNull;

final class q0<T> extends e<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final List<T> f39097a;

    public static final class a implements ListIterator<T>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final ListIterator<T> f39098a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q0<T> f39099b;

        a(q0<T> q0Var, int i10) {
            this.f39099b = q0Var;
            this.f39098a = q0Var.f39097a.listIterator(x.Q(q0Var, i10));
        }

        public void add(T t10) {
            this.f39098a.add(t10);
            this.f39098a.previous();
        }

        public boolean hasNext() {
            return this.f39098a.hasPrevious();
        }

        public boolean hasPrevious() {
            return this.f39098a.hasNext();
        }

        public T next() {
            return this.f39098a.previous();
        }

        public int nextIndex() {
            return x.P(this.f39099b, this.f39098a.previousIndex());
        }

        public T previous() {
            return this.f39098a.next();
        }

        public int previousIndex() {
            return x.P(this.f39099b, this.f39098a.nextIndex());
        }

        public void remove() {
            this.f39098a.remove();
        }

        public void set(T t10) {
            this.f39098a.set(t10);
        }
    }

    public q0(@NotNull List<T> list) {
        this.f39097a = list;
    }

    public void add(int i10, T t10) {
        this.f39097a.add(x.Q(this, i10), t10);
    }

    public int b() {
        return this.f39097a.size();
    }

    public T c(int i10) {
        return this.f39097a.remove(x.O(this, i10));
    }

    public void clear() {
        this.f39097a.clear();
    }

    public T get(int i10) {
        return this.f39097a.get(x.O(this, i10));
    }

    @NotNull
    public Iterator<T> iterator() {
        return listIterator(0);
    }

    @NotNull
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    public T set(int i10, T t10) {
        return this.f39097a.set(x.O(this, i10), t10);
    }

    @NotNull
    public ListIterator<T> listIterator(int i10) {
        return new a(this, i10);
    }
}
