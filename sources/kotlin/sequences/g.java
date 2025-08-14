package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class g<T> implements Sequence<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Sequence<T> f43310a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final boolean f43311b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Function1<T, Boolean> f43312c;

    public static final class a implements Iterator<T>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f43313a;

        /* renamed from: b  reason: collision with root package name */
        private int f43314b = -1;

        /* renamed from: c  reason: collision with root package name */
        private T f43315c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ g<T> f43316d;

        a(g<T> gVar) {
            this.f43316d = gVar;
            this.f43313a = gVar.f43310a.iterator();
        }

        private final void b() {
            while (this.f43313a.hasNext()) {
                T next = this.f43313a.next();
                if (((Boolean) this.f43316d.f43312c.invoke(next)).booleanValue() == this.f43316d.f43311b) {
                    this.f43315c = next;
                    this.f43314b = 1;
                    return;
                }
            }
            this.f43314b = 0;
        }

        public boolean hasNext() {
            if (this.f43314b == -1) {
                b();
            }
            if (this.f43314b == 1) {
                return true;
            }
            return false;
        }

        public T next() {
            if (this.f43314b == -1) {
                b();
            }
            if (this.f43314b != 0) {
                T t10 = this.f43315c;
                this.f43315c = null;
                this.f43314b = -1;
                return t10;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g(@NotNull Sequence<? extends T> sequence, boolean z10, @NotNull Function1<? super T, Boolean> function1) {
        this.f43310a = sequence;
        this.f43311b = z10;
        this.f43312c = function1;
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
