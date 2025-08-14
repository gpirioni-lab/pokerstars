package com.sumsub.sns.core.presentation.base;

import cl.n;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.b;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import on.g;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lon/g;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel$events$2", f = "SNSViewModel.kt", l = {}, m = "invokeSuspend")
final class SNSViewModel$events$2 extends l implements n<g<? super SNSViewModel.SNSViewModelEvent>, Throwable, d<? super Unit>, Object> {
    int label;
    final /* synthetic */ SNSViewModel<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSViewModel$events$2(SNSViewModel<T> sNSViewModel, d<? super SNSViewModel$events$2> dVar) {
        super(3, dVar);
        this.this$0 = sNSViewModel;
    }

    public final Object invoke(@NotNull g<? super SNSViewModel.SNSViewModelEvent> gVar, Throwable th2, d<? super Unit> dVar) {
        return new SNSViewModel$events$2(this.this$0, dVar).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            this.this$0.isAttachedToFragment = b.a(false);
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
