package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.d;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;

public abstract class l extends d implements n<Object> {
    private final int arity;

    public l(int i10, d<Object> dVar) {
        super(dVar);
        this.arity = i10;
    }

    public int getArity() {
        return this.arity;
    }

    @NotNull
    public String toString() {
        if (getCompletion() == null) {
            return n0.l(this);
        }
        return super.toString();
    }

    public l(int i10) {
        this(i10, (d<Object>) null);
    }
}
