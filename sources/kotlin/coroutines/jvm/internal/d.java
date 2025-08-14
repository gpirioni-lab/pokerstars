package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import org.jetbrains.annotations.NotNull;

public abstract class d extends a {
    private final CoroutineContext _context;
    private transient kotlin.coroutines.d<Object> intercepted;

    public d(kotlin.coroutines.d<Object> dVar, CoroutineContext coroutineContext) {
        super(dVar);
        this._context = coroutineContext;
    }

    @NotNull
    public CoroutineContext getContext() {
        return this._context;
    }

    @NotNull
    public final kotlin.coroutines.d<Object> intercepted() {
        kotlin.coroutines.d<Object> dVar = this.intercepted;
        if (dVar == null) {
            e eVar = (e) getContext().get(e.V);
            if (eVar == null || (dVar = eVar.p(this)) == null) {
                dVar = this;
            }
            this.intercepted = dVar;
        }
        return dVar;
    }

    /* access modifiers changed from: protected */
    public void releaseIntercepted() {
        kotlin.coroutines.d<Object> dVar = this.intercepted;
        if (!(dVar == null || dVar == this)) {
            ((e) getContext().get(e.V)).g(dVar);
        }
        this.intercepted = c.f39118a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public d(kotlin.coroutines.d<Object> dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }
}
