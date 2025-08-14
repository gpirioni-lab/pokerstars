package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class r<T> implements Sequence<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Sequence<T> f43343a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function1<T, Boolean> f43344b;

    public static final class a implements Iterator<T>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f43345a;

        /* renamed from: b  reason: collision with root package name */
        private int f43346b = -1;

        /* renamed from: c  reason: collision with root package name */
        private T f43347c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ r<T> f43348d;

        a(r<T> rVar) {
            this.f43348d = rVar;
            this.f43345a = rVar.f43343a.iterator();
        }

        private final void b() {
            if (this.f43345a.hasNext()) {
                T next = this.f43345a.next();
                if (((Boolean) this.f43348d.f43344b.invoke(next)).booleanValue()) {
                    this.f43346b = 1;
                    this.f43347c = next;
                    return;
                }
            }
            this.f43346b = 0;
        }

        public boolean hasNext() {
            if (this.f43346b == -1) {
                b();
            }
            if (this.f43346b == 1) {
                return true;
            }
            return false;
        }

        public T next() {
            if (this.f43346b == -1) {
                b();
            }
            if (this.f43346b != 0) {
                T t10 = this.f43347c;
                this.f43347c = null;
                this.f43346b = -1;
                return t10;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, Boolean> function1) {
        this.f43343a = sequence;
        this.f43344b = function1;
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
