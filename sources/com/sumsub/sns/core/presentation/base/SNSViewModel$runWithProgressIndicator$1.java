package com.sumsub.sns.core.presentation.base;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel", f = "SNSViewModel.kt", l = {248}, m = "runWithProgressIndicator")
final class SNSViewModel$runWithProgressIndicator$1<T> extends d {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SNSViewModel<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSViewModel$runWithProgressIndicator$1(SNSViewModel<T> sNSViewModel, kotlin.coroutines.d<? super SNSViewModel$runWithProgressIndicator$1> dVar) {
        super(dVar);
        this.this$0 = sNSViewModel;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.runWithProgressIndicator(0, (Function1) null, this);
    }
}
