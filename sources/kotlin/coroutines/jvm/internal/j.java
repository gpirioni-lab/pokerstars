package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import org.jetbrains.annotations.NotNull;

public abstract class j extends a {
    public j(d<Object> dVar) {
        super(dVar);
        boolean z10;
        if (dVar != null) {
            if (dVar.getContext() == g.f39114a) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
            }
        }
    }

    @NotNull
    public CoroutineContext getContext() {
        return g.f39114a;
    }
}
