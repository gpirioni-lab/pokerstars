package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.KProperty0Impl;
import org.jetbrains.annotations.NotNull;

final class KProperty0Impl$_getter$1 extends t implements Function0<KProperty0Impl.a<? extends V>> {
    final /* synthetic */ KProperty0Impl<V> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KProperty0Impl$_getter$1(KProperty0Impl<? extends V> kProperty0Impl) {
        super(0);
        this.this$0 = kProperty0Impl;
    }

    @NotNull
    public final KProperty0Impl.a<V> invoke() {
        return new KProperty0Impl.a<>(this.this$0);
    }
}
