package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.KProperty2Impl;
import org.jetbrains.annotations.NotNull;

final class KProperty2Impl$_getter$1 extends t implements Function0<KProperty2Impl.a<D, E, ? extends V>> {
    final /* synthetic */ KProperty2Impl<D, E, V> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KProperty2Impl$_getter$1(KProperty2Impl<D, E, ? extends V> kProperty2Impl) {
        super(0);
        this.this$0 = kProperty2Impl;
    }

    @NotNull
    public final KProperty2Impl.a<D, E, V> invoke() {
        return new KProperty2Impl.a<>(this.this$0);
    }
}
