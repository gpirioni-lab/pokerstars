package com.sumsub.sns.core.presentation.base;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel", f = "SNSViewModel.kt", l = {327}, m = "awaitViewModelPrepared")
final class SNSViewModel$awaitViewModelPrepared$1 extends d {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SNSViewModel<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSViewModel$awaitViewModelPrepared$1(SNSViewModel<T> sNSViewModel, kotlin.coroutines.d<? super SNSViewModel$awaitViewModelPrepared$1> dVar) {
        super(dVar);
        this.this$0 = sNSViewModel;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.awaitViewModelPrepared(this);
    }
}
