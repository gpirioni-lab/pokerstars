package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import pl.u0;

final class KPropertyImpl$_descriptor$1 extends t implements Function0<u0> {
    final /* synthetic */ KPropertyImpl<V> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KPropertyImpl$_descriptor$1(KPropertyImpl<? extends V> kPropertyImpl) {
        super(0);
        this.this$0 = kPropertyImpl;
    }

    public final u0 invoke() {
        return this.this$0.y().w(this.this$0.getName(), this.this$0.J());
    }
}
