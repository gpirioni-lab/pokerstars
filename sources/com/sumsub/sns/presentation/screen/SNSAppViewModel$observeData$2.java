package com.sumsub.sns.presentation.screen;

import com.sumsub.sns.core.data.source.dynamic.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$a;", "data", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$observeData$2", f = "SNSAppViewModel.kt", l = {}, m = "invokeSuspend")
final class SNSAppViewModel$observeData$2 extends l implements Function2<b.a, d<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$observeData$2(SNSAppViewModel sNSAppViewModel, d<? super SNSAppViewModel$observeData$2> dVar) {
        super(2, dVar);
        this.this$0 = sNSAppViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSAppViewModel$observeData$2 sNSAppViewModel$observeData$2 = new SNSAppViewModel$observeData$2(this.this$0, dVar);
        sNSAppViewModel$observeData$2.L$0 = obj;
        return sNSAppViewModel$observeData$2;
    }

    public final Object invoke(b.a aVar, d<? super Unit> dVar) {
        return ((SNSAppViewModel$observeData$2) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            this.this$0.handleDataUpdated((b.a) this.L$0);
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
