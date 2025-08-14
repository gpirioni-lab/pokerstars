package com.sumsub.sns.core.presentation.base;

import com.sumsub.sns.core.data.model.e;
import com.sumsub.sns.core.data.source.dynamic.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lcom/sumsub/sns/core/data/source/dynamic/b$a;", "data", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$2", f = "SNSViewModel.kt", l = {}, m = "invokeSuspend")
final class SNSViewModel$prepare$2 extends l implements Function2<b.a, d<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SNSViewModel<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSViewModel$prepare$2(SNSViewModel<T> sNSViewModel, d<? super SNSViewModel$prepare$2> dVar) {
        super(2, dVar);
        this.this$0 = sNSViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSViewModel$prepare$2 sNSViewModel$prepare$2 = new SNSViewModel$prepare$2(this.this$0, dVar);
        sNSViewModel$prepare$2.L$0 = obj;
        return sNSViewModel$prepare$2;
    }

    public final Object invoke(b.a aVar, d<? super Unit> dVar) {
        return ((SNSViewModel$prepare$2) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        e eVar;
        com.sumsub.sns.core.data.source.dynamic.d<e> g10;
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            b.a aVar = (b.a) this.L$0;
            SNSViewModel<T> sNSViewModel = this.this$0;
            if (aVar == null || (g10 = aVar.g()) == null) {
                eVar = null;
            } else {
                eVar = g10.d();
            }
            sNSViewModel.config = eVar;
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
