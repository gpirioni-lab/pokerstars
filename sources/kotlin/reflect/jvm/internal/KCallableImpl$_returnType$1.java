package kotlin.reflect.jvm.internal;

import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;

final class KCallableImpl$_returnType$1 extends t implements Function0<u> {
    final /* synthetic */ KCallableImpl<R> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KCallableImpl$_returnType$1(KCallableImpl<? extends R> kCallableImpl) {
        super(0);
        this.this$0 = kCallableImpl;
    }

    public final u invoke() {
        g0 returnType = this.this$0.A().getReturnType();
        final KCallableImpl<R> kCallableImpl = this.this$0;
        return new u(returnType, new Function0<Type>() {
            @NotNull
            public final Type invoke() {
                Type q10 = kCallableImpl.v();
                return q10 == null ? kCallableImpl.x().getReturnType() : q10;
            }
        });
    }
}
