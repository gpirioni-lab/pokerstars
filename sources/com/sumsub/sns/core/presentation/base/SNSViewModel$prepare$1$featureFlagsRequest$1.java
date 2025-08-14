package com.sumsub.sns.core.presentation.base;

import com.sumsub.sns.core.data.source.dynamic.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lln/m0;", "Lcom/sumsub/sns/core/data/source/dynamic/b$b;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$featureFlagsRequest$1", f = "SNSViewModel.kt", l = {140}, m = "invokeSuspend")
final class SNSViewModel$prepare$1$featureFlagsRequest$1 extends l implements Function2<m0, d<? super b.C0575b>, Object> {
    int label;
    final /* synthetic */ SNSViewModel<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSViewModel$prepare$1$featureFlagsRequest$1(SNSViewModel<T> sNSViewModel, d<? super SNSViewModel$prepare$1$featureFlagsRequest$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSViewModel$prepare$1$featureFlagsRequest$1(this.this$0, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super b.C0575b> dVar) {
        return ((SNSViewModel$prepare$1$featureFlagsRequest$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            b access$getDataRepository$p = this.this$0.dataRepository;
            this.label = 1;
            obj = access$getDataRepository$p.c(this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}
