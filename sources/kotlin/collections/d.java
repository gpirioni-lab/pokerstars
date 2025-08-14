package kotlin.collections;

import dl.b;
import java.util.AbstractCollection;

public abstract class d<E> extends AbstractCollection<E> implements b {
    protected d() {
    }

    public abstract int b();

    public final /* bridge */ int size() {
        return b();
    }
}
