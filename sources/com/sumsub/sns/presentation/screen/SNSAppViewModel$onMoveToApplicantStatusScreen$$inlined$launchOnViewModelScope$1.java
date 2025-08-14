package com.sumsub.sns.presentation.screen;

import com.sumsub.sns.core.presentation.base.SNSViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1", f = "SNSAppViewModel.kt", l = {409, 411}, m = "invokeSuspend")
public final class SNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ boolean $isCancelled$inlined;
    final /* synthetic */ boolean $reload$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;
    final /* synthetic */ SNSViewModel this$0$inline_fun;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1(SNSViewModel sNSViewModel, d dVar, SNSAppViewModel sNSAppViewModel, boolean z10, boolean z11) {
        super(2, dVar);
        this.this$0$inline_fun = sNSViewModel;
        this.this$0 = sNSAppViewModel;
        this.$isCancelled$inlined = z10;
        this.$reload$inlined = z11;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1 sNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1 = new SNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1(this.this$0$inline_fun, dVar, this.this$0, this.$isCancelled$inlined, this.$reload$inlined);
        sNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1.L$0 = obj;
        return sNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1;
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002d, code lost:
        r0 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0080, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0081, code lost:
        com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r10.this$0$inline_fun, r11, (java.lang.Object) null, 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0088, code lost:
        r0 = r11;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:5:0x0012, B:10:0x0023] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:5:0x0012, B:16:0x0036] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0080 A[ExcHandler: Exception (r11v2 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:5:0x0012] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r10.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L_0x002f
            if (r1 == r2) goto L_0x001f
            if (r1 != r3) goto L_0x0017
            java.lang.Object r0 = r10.L$0
            ln.m0 r0 = (ln.m0) r0
            sk.u.b(r11)     // Catch:{ CancellationException -> 0x0089, Exception -> 0x0080 }
            goto L_0x0097
        L_0x0017:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x001f:
            java.lang.Object r1 = r10.L$0
            ln.m0 r1 = (ln.m0) r1
            sk.u.b(r11)     // Catch:{ CancellationException -> 0x002d, Exception -> 0x0080 }
            sk.t r11 = (sk.t) r11     // Catch:{ CancellationException -> 0x002d, Exception -> 0x0080 }
            r11.j()     // Catch:{ CancellationException -> 0x002d, Exception -> 0x0080 }
            r11 = r1
            goto L_0x006a
        L_0x002d:
            r0 = r1
            goto L_0x0089
        L_0x002f:
            sk.u.b(r11)
            java.lang.Object r11 = r10.L$0
            ln.m0 r11 = (ln.m0) r11
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r10.this$0     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            java.lang.String r5 = com.sumsub.log.c.a(r1)     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            r1.<init>()     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            java.lang.String r6 = "Show applicant status screen: isCancelled="
            r1.append(r6)     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            boolean r6 = r10.$isCancelled$inlined     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            r1.append(r6)     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            java.lang.String r6 = r1.toString()     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            r7 = 0
            r8 = 4
            r9 = 0
            wg.a.c(r4, r5, r6, r7, r8, r9)     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r10.this$0     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            com.sumsub.sns.domain.e r1 = r1.getApplicantDataAndUpdateStatusUseCase     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            boolean r4 = r10.$reload$inlined     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            r10.L$0 = r11     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            r10.label = r2     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            java.lang.Object r1 = r1.a(r4, r10)     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            if (r1 != r0) goto L_0x006a
            return r0
        L_0x006a:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r10.this$0     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            boolean r2 = r10.$isCancelled$inlined     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            r1.fireOnStepCompleted(r2)     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r10.this$0     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            boolean r2 = r10.$isCancelled$inlined     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            r10.L$0 = r11     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            r10.label = r3     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            java.lang.Object r11 = r1.onStepComplete(r2, r10)     // Catch:{ CancellationException -> 0x0088, Exception -> 0x0080 }
            if (r11 != r0) goto L_0x0097
            return r0
        L_0x0080:
            r11 = move-exception
            com.sumsub.sns.core.presentation.base.SNSViewModel r0 = r10.this$0$inline_fun
            r1 = 0
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r11, r1, r3, r1)
            goto L_0x0097
        L_0x0088:
            r0 = r11
        L_0x0089:
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            java.lang.String r2 = com.sumsub.log.c.a(r0)
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r3 = "CancellationException happened"
            wg.a.a(r1, r2, r3, r4, r5, r6)
        L_0x0097:
            kotlin.Unit r11 = kotlin.Unit.f39065a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel$onMoveToApplicantStatusScreen$$inlined$launchOnViewModelScope$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
