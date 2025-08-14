package kotlin.jvm.internal;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

public abstract class t<R> implements n<R>, Serializable {
    private final int arity;

    public t(int i10) {
        this.arity = i10;
    }

    public int getArity() {
        return this.arity;
    }

    @NotNull
    public String toString() {
        return n0.m(this);
    }
}
