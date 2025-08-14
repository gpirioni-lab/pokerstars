package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.q;
import org.jetbrains.annotations.NotNull;

final class KMutableProperty2Impl$_setter$1 extends t implements Function0<q.a<Object, Object, Object>> {
    final /* synthetic */ q<Object, Object, Object> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KMutableProperty2Impl$_setter$1(q<Object, Object, Object> qVar) {
        super(0);
        this.this$0 = qVar;
    }

    @NotNull
    public final q.a<Object, Object, Object> invoke() {
        return new q.a<>(this.this$0);
    }
}
