package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.KProperty1Impl;
import org.jetbrains.annotations.NotNull;

final class KProperty1Impl$_getter$1 extends t implements Function0<KProperty1Impl.a<T, ? extends V>> {
    final /* synthetic */ KProperty1Impl<T, V> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KProperty1Impl$_getter$1(KProperty1Impl<T, ? extends V> kProperty1Impl) {
        super(0);
        this.this$0 = kProperty1Impl;
    }

    @NotNull
    public final KProperty1Impl.a<T, V> invoke() {
        return new KProperty1Impl.a<>(this.this$0);
    }
}
