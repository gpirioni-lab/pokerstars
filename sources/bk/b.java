package bk;

import ak.c;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class b<T> extends AtomicInteger implements c<T> {
    private static final long serialVersionUID = -1001730202384742097L;

    public final boolean offer(T t10) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
