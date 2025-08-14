package com.sumsub.sns.core.presentation;

import android.os.Bundle;
import android.widget.TextView;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "S", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "VM", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelInternalState;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.BaseFragment$onViewCreated$2", f = "BaseFragment.kt", l = {}, m = "invokeSuspend")
final class BaseFragment$onViewCreated$2 extends l implements Function2<SNSViewModel.SNSViewModelInternalState, d<? super Unit>, Object> {
    final /* synthetic */ TextView $progressTextView;
    final /* synthetic */ Bundle $savedInstanceState;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BaseFragment<S, VM> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseFragment$onViewCreated$2(BaseFragment<S, VM> baseFragment, TextView textView, Bundle bundle, d<? super BaseFragment$onViewCreated$2> dVar) {
        super(2, dVar);
        this.this$0 = baseFragment;
        this.$progressTextView = textView;
        this.$savedInstanceState = bundle;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        BaseFragment$onViewCreated$2 baseFragment$onViewCreated$2 = new BaseFragment$onViewCreated$2(this.this$0, this.$progressTextView, this.$savedInstanceState, dVar);
        baseFragment$onViewCreated$2.L$0 = obj;
        return baseFragment$onViewCreated$2;
    }

    public final Object invoke(@NotNull SNSViewModel.SNSViewModelInternalState sNSViewModelInternalState, d<? super Unit> dVar) {
        return ((BaseFragment$onViewCreated$2) create(sNSViewModelInternalState, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            SNSViewModel.SNSViewModelInternalState sNSViewModelInternalState = (SNSViewModel.SNSViewModelInternalState) this.L$0;
            this.this$0.updatePoweredByVisibility(sNSViewModelInternalState.getHideLogo());
            TextView poweredByText = this.this$0.getPoweredByText();
            if (poweredByText != null) {
                h.a(poweredByText, sNSViewModelInternalState.getPoweredByText());
            }
            TextView textView = this.$progressTextView;
            if (textView != null) {
                h.a(textView, sNSViewModelInternalState.getProgressText());
            }
            if (this.this$0.isPrepared() != sNSViewModelInternalState.isPrepared()) {
                this.this$0.isPrepared = sNSViewModelInternalState.isPrepared();
                this.this$0.onViewReady(this.$savedInstanceState);
            }
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
