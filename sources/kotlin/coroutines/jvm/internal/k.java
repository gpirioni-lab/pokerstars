package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.d;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;

public abstract class k extends j implements n<Object> {

    /* renamed from: q  reason: collision with root package name */
    private final int f39125q;

    public k(int i10, d<Object> dVar) {
        super(dVar);
        this.f39125q = i10;
    }

    public int getArity() {
        return this.f39125q;
    }

    @NotNull
    public String toString() {
        if (getCompletion() == null) {
            return n0.l(this);
        }
        return super.toString();
    }
}
