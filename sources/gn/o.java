package gn;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class o<T> extends c<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final T f41747a;

    /* renamed from: b  reason: collision with root package name */
    private final int f41748b;

    public static final class a implements Iterator<T>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f41749a = true;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o<T> f41750b;

        a(o<T> oVar) {
            this.f41750b = oVar;
        }

        public boolean hasNext() {
            return this.f41749a;
        }

        @NotNull
        public T next() {
            if (this.f41749a) {
                this.f41749a = false;
                return this.f41750b.e();
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public o(@NotNull T t10, int i10) {
        super((DefaultConstructorMarker) null);
        this.f41747a = t10;
        this.f41748b = i10;
    }

    public int b() {
        return 1;
    }

    public void c(int i10, @NotNull T t10) {
        throw new IllegalStateException();
    }

    public final int d() {
        return this.f41748b;
    }

    @NotNull
    public final T e() {
        return this.f41747a;
    }

    public T get(int i10) {
        if (i10 == this.f41748b) {
            return this.f41747a;
        }
        return null;
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
