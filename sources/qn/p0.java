package qn;

import kotlin.coroutines.CoroutineContext;
import ln.w2;
import org.jetbrains.annotations.NotNull;

final class p0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineContext f45882a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f45883b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final w2<Object>[] f45884c;

    /* renamed from: d  reason: collision with root package name */
    private int f45885d;

    public p0(@NotNull CoroutineContext coroutineContext, int i10) {
        this.f45882a = coroutineContext;
        this.f45883b = new Object[i10];
        this.f45884c = new w2[i10];
    }

    public final void a(@NotNull w2<?> w2Var, Object obj) {
        Object[] objArr = this.f45883b;
        int i10 = this.f45885d;
        objArr[i10] = obj;
        w2<Object>[] w2VarArr = this.f45884c;
        this.f45885d = i10 + 1;
        w2VarArr[i10] = w2Var;
    }

    public final void b(@NotNull CoroutineContext coroutineContext) {
        int length = this.f45884c.length - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                this.f45884c[length].a0(coroutineContext, this.f45883b[length]);
                if (i10 >= 0) {
                    length = i10;
                } else {
                    return;
                }
            }
        }
    }
}
