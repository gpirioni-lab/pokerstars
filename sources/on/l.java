package on;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.y1;
import nn.a;
import org.jetbrains.annotations.NotNull;
import pn.h;
import pn.p;

final /* synthetic */ class l {
    @NotNull
    public static final <T> f<T> a(@NotNull f<? extends T> fVar, int i10, @NotNull a aVar) {
        boolean z10;
        a aVar2;
        int i11;
        boolean z11 = true;
        if (i10 >= 0 || i10 == -2 || i10 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 == -1 && aVar != a.SUSPEND) {
                z11 = false;
            }
            if (z11) {
                if (i10 == -1) {
                    aVar2 = a.DROP_OLDEST;
                    i11 = 0;
                } else {
                    i11 = i10;
                    aVar2 = aVar;
                }
                if (fVar instanceof p) {
                    return p.a.a((p) fVar, (CoroutineContext) null, i11, aVar2, 1, (Object) null);
                }
                return new h(fVar, (CoroutineContext) null, i11, aVar2, 2, (DefaultConstructorMarker) null);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
        throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i10).toString());
    }

    public static /* synthetic */ f b(f fVar, int i10, a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        return h.c(fVar, i10, aVar);
    }

    private static final void c(CoroutineContext coroutineContext) {
        boolean z10;
        if (coroutineContext.get(y1.f43843c0) == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext).toString());
        }
    }

    @NotNull
    public static final <T> f<T> d(@NotNull f<? extends T> fVar) {
        return b(fVar, -1, (a) null, 2, (Object) null);
    }

    @NotNull
    public static final <T> f<T> e(@NotNull f<? extends T> fVar, @NotNull CoroutineContext coroutineContext) {
        c(coroutineContext);
        if (Intrinsics.a(coroutineContext, g.f39114a)) {
            return fVar;
        }
        if (fVar instanceof p) {
            return p.a.a((p) fVar, coroutineContext, 0, (a) null, 6, (Object) null);
        }
        return new h(fVar, coroutineContext, 0, (a) null, 12, (DefaultConstructorMarker) null);
    }
}
