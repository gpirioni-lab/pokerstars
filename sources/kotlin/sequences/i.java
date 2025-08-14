package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

final class i<T> implements Sequence<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Function0<T> f43323a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function1<T, T> f43324b;

    public static final class a implements Iterator<T>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        private T f43325a;

        /* renamed from: b  reason: collision with root package name */
        private int f43326b = -2;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ i<T> f43327c;

        a(i<T> iVar) {
            this.f43327c = iVar;
        }

        private final void b() {
            T t10;
            int i10;
            if (this.f43326b == -2) {
                t10 = this.f43327c.f43323a.invoke();
            } else {
                t10 = this.f43327c.f43324b.invoke(this.f43325a);
            }
            this.f43325a = t10;
            if (t10 == null) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            this.f43326b = i10;
        }

        public boolean hasNext() {
            if (this.f43326b < 0) {
                b();
            }
            if (this.f43326b == 1) {
                return true;
            }
            return false;
        }

        @NotNull
        public T next() {
            if (this.f43326b < 0) {
                b();
            }
            if (this.f43326b != 0) {
                T t10 = this.f43325a;
                this.f43326b = -1;
                return t10;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public i(@NotNull Function0<? extends T> function0, @NotNull Function1<? super T, ? extends T> function1) {
        this.f43323a = function0;
        this.f43324b = function1;
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
