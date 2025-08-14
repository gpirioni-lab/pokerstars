package kotlin.jvm.internal;

import dl.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

final class b<T> implements Iterator<T>, a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final T[] f39128a;

    /* renamed from: b  reason: collision with root package name */
    private int f39129b;

    public b(@NotNull T[] tArr) {
        this.f39128a = tArr;
    }

    public boolean hasNext() {
        return this.f39129b < this.f39128a.length;
    }

    public T next() {
        try {
            T[] tArr = this.f39128a;
            int i10 = this.f39129b;
            this.f39129b = i10 + 1;
            return tArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f39129b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
