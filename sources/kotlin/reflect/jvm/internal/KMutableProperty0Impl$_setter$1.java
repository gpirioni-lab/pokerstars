package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.KMutableProperty0Impl;
import org.jetbrains.annotations.NotNull;

final class KMutableProperty0Impl$_setter$1 extends t implements Function0<KMutableProperty0Impl.a<V>> {
    final /* synthetic */ KMutableProperty0Impl<V> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KMutableProperty0Impl$_setter$1(KMutableProperty0Impl<V> kMutableProperty0Impl) {
        super(0);
        this.this$0 = kMutableProperty0Impl;
    }

    @NotNull
    public final KMutableProperty0Impl.a<V> invoke() {
        return new KMutableProperty0Impl.a<>(this.this$0);
    }
}
