package com.sumsub.sns.core.presentation;

import androidx.fragment.app.Fragment;
import com.sumsub.sns.core.common.i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002*\u00020\u0004H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "S", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "VM", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.BaseFragment$navigateTo$1", f = "BaseFragment.kt", l = {}, m = "invokeSuspend")
final class BaseFragment$navigateTo$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ Fragment $fragment;
    final /* synthetic */ String $tag;
    int label;
    final /* synthetic */ BaseFragment<S, VM> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseFragment$navigateTo$1(BaseFragment<S, VM> baseFragment, Fragment fragment, String str, d<? super BaseFragment$navigateTo$1> dVar) {
        super(2, dVar);
        this.this$0 = baseFragment;
        this.$fragment = fragment;
        this.$tag = str;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new BaseFragment$navigateTo$1(this.this$0, this.$fragment, this.$tag, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((BaseFragment$navigateTo$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            if (!this.this$0.isAdded()) {
                return Unit.f39065a;
            }
            i0 access$getNavigation = this.this$0.getNavigation();
            if (access$getNavigation != null) {
                access$getNavigation.a(this.$fragment, this.$tag);
            }
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
