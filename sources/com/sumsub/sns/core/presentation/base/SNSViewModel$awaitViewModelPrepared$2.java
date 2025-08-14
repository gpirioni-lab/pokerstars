package com.sumsub.sns.core.presentation.base;

import com.sumsub.sns.core.presentation.base.SNSViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.b;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import on.h;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lln/m0;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelInternalState;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel$awaitViewModelPrepared$2", f = "SNSViewModel.kt", l = {328}, m = "invokeSuspend")
final class SNSViewModel$awaitViewModelPrepared$2 extends l implements Function2<m0, d<? super SNSViewModel.SNSViewModelInternalState>, Object> {
    int label;
    final /* synthetic */ SNSViewModel<T> this$0;

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelInternalState;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel$awaitViewModelPrepared$2$1", f = "SNSViewModel.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.core.presentation.base.SNSViewModel$awaitViewModelPrepared$2$1  reason: invalid class name */
    static final class AnonymousClass1 extends l implements Function2<SNSViewModel.SNSViewModelInternalState, d<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            AnonymousClass1 r02 = new AnonymousClass1(dVar);
            r02.L$0 = obj;
            return r02;
        }

        public final Object invoke(@NotNull SNSViewModel.SNSViewModelInternalState sNSViewModelInternalState, d<? super Boolean> dVar) {
            return ((AnonymousClass1) create(sNSViewModelInternalState, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.label == 0) {
                u.b(obj);
                return b.a(((SNSViewModel.SNSViewModelInternalState) this.L$0).isPrepared());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSViewModel$awaitViewModelPrepared$2(SNSViewModel<T> sNSViewModel, d<? super SNSViewModel$awaitViewModelPrepared$2> dVar) {
        super(2, dVar);
        this.this$0 = sNSViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSViewModel$awaitViewModelPrepared$2(this.this$0, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super SNSViewModel.SNSViewModelInternalState> dVar) {
        return ((SNSViewModel$awaitViewModelPrepared$2) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            x access$get_viewModelInternalState$p = this.this$0._viewModelInternalState;
            AnonymousClass1 r12 = new AnonymousClass1((d<? super AnonymousClass1>) null);
            this.label = 1;
            obj = h.y(access$get_viewModelInternalState$p, r12, this);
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
