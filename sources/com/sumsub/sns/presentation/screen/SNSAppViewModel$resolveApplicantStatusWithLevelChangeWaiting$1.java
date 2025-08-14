package com.sumsub.sns.presentation.screen;

import com.sumsub.log.c;
import com.sumsub.sns.core.data.model.e;
import com.sumsub.sns.core.data.model.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import ln.w0;
import org.jetbrains.annotations.NotNull;
import sk.u;
import wg.a;

@Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$resolveApplicantStatusWithLevelChangeWaiting$1", f = "SNSAppViewModel.kt", l = {743}, m = "invokeSuspend")
final class SNSAppViewModel$resolveApplicantStatusWithLevelChangeWaiting$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ g $applicant;
    final /* synthetic */ e $config;
    final /* synthetic */ boolean $isCancelled;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$resolveApplicantStatusWithLevelChangeWaiting$1(SNSAppViewModel sNSAppViewModel, g gVar, e eVar, boolean z10, d<? super SNSAppViewModel$resolveApplicantStatusWithLevelChangeWaiting$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSAppViewModel;
        this.$applicant = gVar;
        this.$config = eVar;
        this.$isCancelled = z10;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSAppViewModel$resolveApplicantStatusWithLevelChangeWaiting$1(this.this$0, this.$applicant, this.$config, this.$isCancelled, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$resolveApplicantStatusWithLevelChangeWaiting$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            long access$getLevelChangeTimeout$p = this.this$0.levelChangeTimeout;
            this.label = 1;
            if (w0.a(access$getLevelChangeTimeout$p, this) == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.c(com.sumsub.log.a.f32454a, c.a(this.this$0), "level change did not happen", (Throwable) null, 4, (Object) null);
        this.this$0.cancelWaitForLevelChange();
        this.this$0.resolveApplicantStatus(this.$applicant, this.$config, false, this.$isCancelled);
        return Unit.f39065a;
    }
}
