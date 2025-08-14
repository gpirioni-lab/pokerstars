package com.sumsub.sns.core.presentation;

import android.os.Bundle;
import com.sumsub.log.a;
import com.sumsub.log.c;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "S", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "VM", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.BaseFragment$onViewReady$1", f = "BaseFragment.kt", l = {}, m = "invokeSuspend")
final class BaseFragment$onViewReady$1 extends l implements Function2<S, d<? super Unit>, Object> {
    final /* synthetic */ Bundle $savedInstanceState;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BaseFragment<S, VM> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseFragment$onViewReady$1(BaseFragment<S, VM> baseFragment, Bundle bundle, d<? super BaseFragment$onViewReady$1> dVar) {
        super(2, dVar);
        this.this$0 = baseFragment;
        this.$savedInstanceState = bundle;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        BaseFragment$onViewReady$1 baseFragment$onViewReady$1 = new BaseFragment$onViewReady$1(this.this$0, this.$savedInstanceState, dVar);
        baseFragment$onViewReady$1.L$0 = obj;
        return baseFragment$onViewReady$1;
    }

    public final Object invoke(@NotNull S s10, d<? super Unit> dVar) {
        return ((BaseFragment$onViewReady$1) create(s10, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            SNSViewModel.SNSViewModelState sNSViewModelState = (SNSViewModel.SNSViewModelState) this.L$0;
            a aVar = a.f32454a;
            String a10 = c.a(this.this$0);
            wg.a.c(aVar, a10, "New state: " + sNSViewModelState, (Throwable) null, 4, (Object) null);
            BaseFragment<S, VM> baseFragment = this.this$0;
            baseFragment.handleState(sNSViewModelState, baseFragment.lastViewState, this.$savedInstanceState);
            this.this$0.lastViewState = sNSViewModelState;
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
