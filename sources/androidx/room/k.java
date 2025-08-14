package androidx.room;

import c3.n;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Landroidx/room/k;", "T", "Landroidx/room/s0;", "Lc3/n;", "statement", "entity", "", "bind", "(Lc3/n;Ljava/lang/Object;)V", "a", "(Ljava/lang/Object;)V", "Landroidx/room/m0;", "database", "<init>", "(Landroidx/room/m0;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public abstract class k<T> extends s0 {
    public k(@NotNull m0 m0Var) {
        super(m0Var);
    }

    public final void a(T t10) {
        n acquire = acquire();
        try {
            bind(acquire, t10);
            acquire.l0();
        } finally {
            release(acquire);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void bind(n nVar, T t10);
}
