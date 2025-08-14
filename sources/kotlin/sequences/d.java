package kotlin.sequences;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

public final class d<T> implements Sequence<T>, e<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Sequence<T> f43305a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f43306b;

    public static final class a implements Iterator<T>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f43307a;

        /* renamed from: b  reason: collision with root package name */
        private int f43308b;

        a(d<T> dVar) {
            this.f43307a = dVar.f43305a.iterator();
            this.f43308b = dVar.f43306b;
        }

        private final void b() {
            while (this.f43308b > 0 && this.f43307a.hasNext()) {
                this.f43307a.next();
                this.f43308b--;
            }
        }

        public boolean hasNext() {
            b();
            return this.f43307a.hasNext();
        }

        public T next() {
            b();
            return this.f43307a.next();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(@NotNull Sequence<? extends T> sequence, int i10) {
        boolean z10;
        this.f43305a = sequence;
        this.f43306b = i10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
        }
    }

    @NotNull
    public Sequence<T> a(int i10) {
        int i11 = this.f43306b + i10;
        return i11 < 0 ? new d(this, i10) : new d(this.f43305a, i11);
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
