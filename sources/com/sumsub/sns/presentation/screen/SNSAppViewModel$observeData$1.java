package com.sumsub.sns.presentation.screen;

import cl.n;
import com.sumsub.log.c;
import com.sumsub.sns.core.data.model.SNSMessage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import on.g;
import org.jetbrains.annotations.NotNull;
import sk.u;
import wg.a;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H@"}, d2 = {"Lon/g;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$observeData$1", f = "SNSAppViewModel.kt", l = {}, m = "invokeSuspend")
final class SNSAppViewModel$observeData$1 extends l implements n<g<? super SNSMessage.ServerMessage>, Throwable, d<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$observeData$1(SNSAppViewModel sNSAppViewModel, d<? super SNSAppViewModel$observeData$1> dVar) {
        super(3, dVar);
        this.this$0 = sNSAppViewModel;
    }

    public final Object invoke(@NotNull g<? super SNSMessage.ServerMessage> gVar, @NotNull Throwable th2, d<? super Unit> dVar) {
        SNSAppViewModel$observeData$1 sNSAppViewModel$observeData$1 = new SNSAppViewModel$observeData$1(this.this$0, dVar);
        sNSAppViewModel$observeData$1.L$0 = th2;
        return sNSAppViewModel$observeData$1.invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            a.b(com.sumsub.log.a.f32454a, c.a(this.this$0), String.valueOf(((Throwable) this.L$0).getMessage()), (Throwable) null, 4, (Object) null);
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
