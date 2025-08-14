package kk;

import ak.e;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class a<T> extends AtomicInteger implements e<T> {
    private static final long serialVersionUID = -6671519529404341862L;

    public final boolean offer(T t10) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
