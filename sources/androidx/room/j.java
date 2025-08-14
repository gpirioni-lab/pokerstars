package androidx.room;

import c3.n;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0004\u001a\u00020\u0003H$J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u001d\u0010\u0010\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0010\u0010\u0012¨\u0006\u0017"}, d2 = {"Landroidx/room/j;", "T", "Landroidx/room/s0;", "", "createQuery", "Lc3/n;", "statement", "entity", "", "bind", "(Lc3/n;Ljava/lang/Object;)V", "", "handle", "(Ljava/lang/Object;)I", "", "entities", "handleMultiple", "", "([Ljava/lang/Object;)I", "Landroidx/room/m0;", "database", "<init>", "(Landroidx/room/m0;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public abstract class j<T> extends s0 {
    public j(@NotNull m0 m0Var) {
        super(m0Var);
    }

    /* access modifiers changed from: protected */
    public abstract void bind(@NotNull n nVar, T t10);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String createQuery();

    public final int handle(T t10) {
        n acquire = acquire();
        try {
            bind(acquire, t10);
            return acquire.v();
        } finally {
            release(acquire);
        }
    }

    public final int handleMultiple(@NotNull Iterable<? extends T> iterable) {
        n acquire = acquire();
        int i10 = 0;
        try {
            for (Object bind : iterable) {
                bind(acquire, bind);
                i10 += acquire.v();
            }
            return i10;
        } finally {
            release(acquire);
        }
    }

    public final int handleMultiple(@NotNull T[] tArr) {
        n acquire = acquire();
        try {
            int i10 = 0;
            for (T bind : tArr) {
                bind(acquire, bind);
                i10 += acquire.v();
            }
            return i10;
        } finally {
            release(acquire);
        }
    }
}
