package com.sumsub.sns.core.presentation.support;

import androidx.lifecycle.x0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "invoke", "()Landroidx/lifecycle/x0$b;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class SNSSupportFragment$viewModel$2 extends t implements Function0<x0.b> {
    final /* synthetic */ SNSSupportFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSSupportFragment$viewModel$2(SNSSupportFragment sNSSupportFragment) {
        super(0);
        this.this$0 = sNSSupportFragment;
    }

    @NotNull
    public final x0.b invoke() {
        return new SNSSupportViewModelFactory(this.this$0.getServiceLocator());
    }
}
