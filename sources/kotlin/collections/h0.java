package kotlin.collections;

import dl.a;
import java.util.Iterator;

public abstract class h0 implements Iterator<Integer>, a {
    public /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public abstract int nextInt();

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
