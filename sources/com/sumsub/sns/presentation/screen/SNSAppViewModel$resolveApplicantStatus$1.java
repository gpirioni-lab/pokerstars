package com.sumsub.sns.presentation.screen;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel", f = "SNSAppViewModel.kt", l = {666, 667, 690, 711}, m = "resolveApplicantStatus")
final class SNSAppViewModel$resolveApplicantStatus$1 extends d {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$resolveApplicantStatus$1(SNSAppViewModel sNSAppViewModel, kotlin.coroutines.d<? super SNSAppViewModel$resolveApplicantStatus$1> dVar) {
        super(dVar);
        this.this$0 = sNSAppViewModel;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.resolveApplicantStatus(false, this);
    }
}
