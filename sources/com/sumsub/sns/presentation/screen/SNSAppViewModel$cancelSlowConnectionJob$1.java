package com.sumsub.sns.presentation.screen;

import com.sumsub.sns.presentation.screen.SNSAppViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$ViewState;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$cancelSlowConnectionJob$1", f = "SNSAppViewModel.kt", l = {}, m = "invokeSuspend")
final class SNSAppViewModel$cancelSlowConnectionJob$1 extends l implements Function2<SNSAppViewModel.ViewState, d<? super SNSAppViewModel.ViewState>, Object> {
    /* synthetic */ Object L$0;
    int label;

    SNSAppViewModel$cancelSlowConnectionJob$1(d<? super SNSAppViewModel$cancelSlowConnectionJob$1> dVar) {
        super(2, dVar);
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSAppViewModel$cancelSlowConnectionJob$1 sNSAppViewModel$cancelSlowConnectionJob$1 = new SNSAppViewModel$cancelSlowConnectionJob$1(dVar);
        sNSAppViewModel$cancelSlowConnectionJob$1.L$0 = obj;
        return sNSAppViewModel$cancelSlowConnectionJob$1;
    }

    public final Object invoke(@NotNull SNSAppViewModel.ViewState viewState, d<? super SNSAppViewModel.ViewState> dVar) {
        return ((SNSAppViewModel$cancelSlowConnectionJob$1) create(viewState, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            return SNSAppViewModel.ViewState.copy$default((SNSAppViewModel.ViewState) this.L$0, false, (Boolean) null, false, (CharSequence) null, (CharSequence) null, 27, (Object) null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
