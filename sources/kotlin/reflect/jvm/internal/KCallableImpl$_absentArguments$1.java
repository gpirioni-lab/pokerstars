package kotlin.reflect.jvm.internal;

import java.util.List;
import jl.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.k;

final class KCallableImpl$_absentArguments$1 extends t implements Function0<Object[]> {
    final /* synthetic */ KCallableImpl<R> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KCallableImpl$_absentArguments$1(KCallableImpl<? extends R> kCallableImpl) {
        super(0);
        this.this$0 = kCallableImpl;
    }

    public final Object[] invoke() {
        int size = this.this$0.getParameters().size() + (this.this$0.isSuspend() ? 1 : 0);
        int size2 = ((this.this$0.getParameters().size() + 32) - 1) / 32;
        Object[] objArr = new Object[(size + size2 + 1)];
        List<k> parameters = this.this$0.getParameters();
        KCallableImpl<R> kCallableImpl = this.this$0;
        for (k kVar : parameters) {
            if (kVar.o() && !g0.k(kVar.getType())) {
                objArr[kVar.getIndex()] = g0.g(c.f(kVar.getType()));
            } else if (kVar.b()) {
                objArr[kVar.getIndex()] = kCallableImpl.t(kVar.getType());
            }
        }
        for (int i10 = 0; i10 < size2; i10++) {
            objArr[size + i10] = 0;
        }
        return objArr;
    }
}
