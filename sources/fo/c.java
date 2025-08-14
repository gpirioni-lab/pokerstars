package fo;

import eo.b;
import java.util.Iterator;

public class c<E> extends a<E> implements b<E> {

    /* renamed from: a  reason: collision with root package name */
    public static final b f41600a;

    /* renamed from: b  reason: collision with root package name */
    public static final Iterator f41601b;

    static {
        c cVar = new c();
        f41600a = cVar;
        f41601b = cVar;
    }

    protected c() {
    }

    public static <E> Iterator<E> a() {
        return f41601b;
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
