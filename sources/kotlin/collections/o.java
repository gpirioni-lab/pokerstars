package kotlin.collections;

import dl.a;
import java.util.Iterator;

public abstract class o implements Iterator<Character>, a {
    public abstract char b();

    public /* bridge */ /* synthetic */ Object next() {
        return Character.valueOf(b());
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
