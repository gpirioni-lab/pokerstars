package kotlin.collections;

import dl.d;
import java.util.AbstractList;

public abstract class e<E> extends AbstractList<E> implements d {
    protected e() {
    }

    public abstract int b();

    public abstract E c(int i10);

    public final /* bridge */ E remove(int i10) {
        return c(i10);
    }

    public final /* bridge */ int size() {
        return b();
    }
}
