package com.sumsub.sns.core.presentation.base;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$3", f = "SNSViewModel.kt", l = {185, 186, 190, 191}, m = "invokeSuspend")
final class SNSViewModel$prepare$3 extends l implements Function2<m0, d<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SNSViewModel<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSViewModel$prepare$3(SNSViewModel<T> sNSViewModel, d<? super SNSViewModel$prepare$3> dVar) {
        super(2, dVar);
        this.this$0 = sNSViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSViewModel$prepare$3(this.this$0, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSViewModel$prepare$3) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0065 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d1 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r11.label
            r2 = 0
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L_0x004b
            if (r1 == r6) goto L_0x0040
            if (r1 == r5) goto L_0x0031
            if (r1 == r4) goto L_0x0025
            if (r1 != r3) goto L_0x001d
            java.lang.Object r1 = r11.L$0
            nn.f r1 = (nn.f) r1
            sk.u.b(r12)
            goto L_0x0058
        L_0x001d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0025:
            java.lang.Object r1 = r11.L$0
            nn.f r1 = (nn.f) r1
            sk.u.b(r12)
            r7 = r1
            r1 = r0
            r0 = r11
            goto L_0x00bf
        L_0x0031:
            java.lang.Object r1 = r11.L$1
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r7 = r11.L$0
            nn.f r7 = (nn.f) r7
            sk.u.b(r12)
            r8 = r1
            r1 = r0
            r0 = r11
            goto L_0x008b
        L_0x0040:
            java.lang.Object r1 = r11.L$0
            nn.f r1 = (nn.f) r1
            sk.u.b(r12)
            r7 = r1
            r1 = r0
            r0 = r11
            goto L_0x006b
        L_0x004b:
            sk.u.b(r12)
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r12 = r11.this$0
            nn.d r12 = r12.updateStateQueue
            nn.f r1 = r12.iterator()
        L_0x0058:
            r12 = r11
        L_0x0059:
            r12.L$0 = r1
            r12.L$1 = r2
            r12.label = r6
            java.lang.Object r7 = r1.a(r12)
            if (r7 != r0) goto L_0x0066
            return r0
        L_0x0066:
            r10 = r0
            r0 = r12
            r12 = r7
            r7 = r1
            r1 = r10
        L_0x006b:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L_0x00d6
            java.lang.Object r12 = r7.next()
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r8 = r0.this$0
            r0.L$0 = r7
            r0.L$1 = r12
            r0.label = r5
            java.lang.Object r8 = r8.awaitViewModelPrepared(r0)
            if (r8 != r1) goto L_0x0088
            return r1
        L_0x0088:
            r10 = r8
            r8 = r12
            r12 = r10
        L_0x008b:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L_0x00d2
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r12 = r0.this$0
            on.w r12 = r12._viewState
            java.util.List r12 = r12.b()
            java.lang.Object r12 = kotlin.collections.z.j0(r12)
            com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelState r12 = (com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelState) r12
            if (r12 != 0) goto L_0x00ab
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r12 = r0.this$0
            com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelState r12 = r12.getDefaultState()
        L_0x00ab:
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r9 = r0.this$0
            r9.assertStateNotNull(r12)
            if (r12 == 0) goto L_0x00d2
            r0.L$0 = r7
            r0.L$1 = r2
            r0.label = r4
            java.lang.Object r12 = r8.invoke(r12, r0)
            if (r12 != r1) goto L_0x00bf
            return r1
        L_0x00bf:
            com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelState r12 = (com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelState) r12
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r8 = r0.this$0
            on.w r8 = r8._viewState
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r12 = r8.emit(r12, r0)
            if (r12 != r1) goto L_0x00d2
            return r1
        L_0x00d2:
            r12 = r0
            r0 = r1
            r1 = r7
            goto L_0x0059
        L_0x00d6:
            kotlin.Unit r12 = kotlin.Unit.f39065a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
