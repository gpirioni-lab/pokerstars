package fo;

public abstract class b<K, V> extends a<K> {
    public V getValue() {
        throw new IllegalStateException("Iterator contains no elements");
    }

    public /* bridge */ /* synthetic */ boolean hasNext() {
        return super.hasNext();
    }

    public /* bridge */ /* synthetic */ Object next() {
        return super.next();
    }

    public /* bridge */ /* synthetic */ void remove() {
        super.remove();
    }
}
