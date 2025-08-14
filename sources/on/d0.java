package on;

import kotlin.coroutines.CoroutineContext;
import nn.a;
import org.jetbrains.annotations.NotNull;
import pn.h;
import qn.h0;

public final class d0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f44397a = new h0("NO_VALUE");

    @NotNull
    public static final <T> w<T> a(int i10, int i11, @NotNull a aVar) {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i11 >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i10 <= 0 && i11 <= 0 && aVar != a.SUSPEND) {
                    z12 = false;
                }
                if (z12) {
                    int i12 = i11 + i10;
                    if (i12 < 0) {
                        i12 = Integer.MAX_VALUE;
                    }
                    return new c0(i10, i12, aVar);
                }
                throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + aVar).toString());
            }
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i11).toString());
        }
        throw new IllegalArgumentException(("replay cannot be negative, but was " + i10).toString());
    }

    public static /* synthetic */ w b(int i10, int i11, a aVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            aVar = a.SUSPEND;
        }
        return a(i10, i11, aVar);
    }

    @NotNull
    public static final <T> f<T> e(@NotNull b0<? extends T> b0Var, @NotNull CoroutineContext coroutineContext, int i10, @NotNull a aVar) {
        if ((i10 == 0 || i10 == -3) && aVar == a.SUSPEND) {
            return b0Var;
        }
        return new h(b0Var, coroutineContext, i10, aVar);
    }

    /* access modifiers changed from: private */
    public static final Object f(Object[] objArr, long j10) {
        return objArr[(objArr.length - 1) & ((int) j10)];
    }

    /* access modifiers changed from: private */
    public static final void g(Object[] objArr, long j10, Object obj) {
        objArr[(objArr.length - 1) & ((int) j10)] = obj;
    }
}
