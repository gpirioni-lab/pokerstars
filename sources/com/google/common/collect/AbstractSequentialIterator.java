package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.NoSuchElementException;

@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class AbstractSequentialIterator<T> extends UnmodifiableIterator<T> {
    private T nextOrNull;

    protected AbstractSequentialIterator(T t10) {
        this.nextOrNull = t10;
    }

    /* access modifiers changed from: protected */
    public abstract T computeNext(T t10);

    public final boolean hasNext() {
        return this.nextOrNull != null;
    }

    public final T next() {
        T t10 = this.nextOrNull;
        if (t10 != null) {
            this.nextOrNull = computeNext(t10);
            return t10;
        }
        throw new NoSuchElementException();
    }
}
