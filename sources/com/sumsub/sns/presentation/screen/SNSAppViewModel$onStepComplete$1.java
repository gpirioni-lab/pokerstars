package com.sumsub.sns.presentation.screen;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel", f = "SNSAppViewModel.kt", l = {614, 624}, m = "onStepComplete")
final class SNSAppViewModel$onStepComplete$1 extends d {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$onStepComplete$1(SNSAppViewModel sNSAppViewModel, kotlin.coroutines.d<? super SNSAppViewModel$onStepComplete$1> dVar) {
        super(dVar);
        this.this$0 = sNSAppViewModel;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onStepComplete(false, this);
    }
}
