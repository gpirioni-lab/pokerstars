package com.sumsub.sns.presentation.screen;

import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.presentation.screen.SNSAppViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import ln.n0;
import ln.w0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$scheduleSlowConnectionTimer$1", f = "SNSAppViewModel.kt", l = {155}, m = "invokeSuspend")
final class SNSAppViewModel$scheduleSlowConnectionTimer$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$ViewState;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$scheduleSlowConnectionTimer$1$1", f = "SNSAppViewModel.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.presentation.screen.SNSAppViewModel$scheduleSlowConnectionTimer$1$1  reason: invalid class name */
    static final class AnonymousClass1 extends l implements Function2<SNSAppViewModel.ViewState, d<? super SNSAppViewModel.ViewState>, Object> {
        /* synthetic */ Object L$0;
        int label;

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            AnonymousClass1 r02 = new AnonymousClass1(dVar);
            r02.L$0 = obj;
            return r02;
        }

        public final Object invoke(@NotNull SNSAppViewModel.ViewState viewState, d<? super SNSAppViewModel.ViewState> dVar) {
            return ((AnonymousClass1) create(viewState, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.label == 0) {
                u.b(obj);
                return SNSAppViewModel.ViewState.copy$default((SNSAppViewModel.ViewState) this.L$0, false, (Boolean) null, true, (CharSequence) null, (CharSequence) null, 27, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$scheduleSlowConnectionTimer$1(SNSAppViewModel sNSAppViewModel, d<? super SNSAppViewModel$scheduleSlowConnectionTimer$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSAppViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSAppViewModel$scheduleSlowConnectionTimer$1 sNSAppViewModel$scheduleSlowConnectionTimer$1 = new SNSAppViewModel$scheduleSlowConnectionTimer$1(this.this$0, dVar);
        sNSAppViewModel$scheduleSlowConnectionTimer$1.L$0 = obj;
        return sNSAppViewModel$scheduleSlowConnectionTimer$1;
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$scheduleSlowConnectionTimer$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        m0 m0Var;
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            m0 m0Var2 = (m0) this.L$0;
            this.L$0 = m0Var2;
            this.label = 1;
            if (w0.a(7000, this) == f10) {
                return f10;
            }
            m0Var = m0Var2;
        } else if (i10 == 1) {
            m0Var = (m0) this.L$0;
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (n0.h(m0Var)) {
            SNSViewModel.updateState$default(this.this$0, false, new AnonymousClass1((d<? super AnonymousClass1>) null), 1, (Object) null);
        }
        return Unit.f39065a;
    }
}
