package com.sumsub.sns.core.presentation.base;

import com.sumsub.log.LoggerType;
import com.sumsub.log.a;
import com.sumsub.log.c;
import com.sumsub.log.logger.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel$throwError$1$1", f = "SNSViewModel.kt", l = {}, m = "invokeSuspend")
final class SNSViewModel$throwError$1$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ Throwable $it;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSViewModel$throwError$1$1(Throwable th2, d<? super SNSViewModel$throwError$1$1> dVar) {
        super(2, dVar);
        this.$it = th2;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSViewModel$throwError$1$1 sNSViewModel$throwError$1$1 = new SNSViewModel$throwError$1$1(this.$it, dVar);
        sNSViewModel$throwError$1$1.L$0 = obj;
        return sNSViewModel$throwError$1$1;
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSViewModel$throwError$1$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            Logger a10 = a.f32454a.a(LoggerType.KIBANA);
            String a11 = c.a((m0) this.L$0);
            String message = this.$it.getMessage();
            if (message == null) {
                message = "";
            }
            a10.e(a11, message, this.$it);
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
