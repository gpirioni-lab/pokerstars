package com.sumsub.sns.core.presentation.base;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel$updateState$1", f = "SNSViewModel.kt", l = {304}, m = "invokeSuspend")
final class SNSViewModel$updateState$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ T $current;
    final /* synthetic */ Function2<T, d<? super T>, Object> $update;
    Object L$0;
    int label;
    final /* synthetic */ SNSViewModel<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSViewModel$updateState$1(SNSViewModel<T> sNSViewModel, Function2<? super T, ? super d<? super T>, ? extends Object> function2, T t10, d<? super SNSViewModel$updateState$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSViewModel;
        this.$update = function2;
        this.$current = t10;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSViewModel$updateState$1(this.this$0, this.$update, this.$current, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSViewModel$updateState$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        w wVar;
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            w access$get_viewState$p = this.this$0._viewState;
            Function2<T, d<? super T>, Object> function2 = this.$update;
            T t10 = this.$current;
            this.L$0 = access$get_viewState$p;
            this.label = 1;
            Object invoke = function2.invoke(t10, this);
            if (invoke == f10) {
                return f10;
            }
            wVar = access$get_viewState$p;
            obj = invoke;
        } else if (i10 == 1) {
            wVar = (w) this.L$0;
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wVar.a(obj);
        return Unit.f39065a;
    }
}
