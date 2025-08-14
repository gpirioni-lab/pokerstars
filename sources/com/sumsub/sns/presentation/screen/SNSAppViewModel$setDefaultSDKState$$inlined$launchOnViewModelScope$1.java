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
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1", f = "SNSAppViewModel.kt", l = {408}, m = "invokeSuspend")
public final class SNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;
    final /* synthetic */ SNSViewModel this$0$inline_fun;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1(SNSViewModel sNSViewModel, d dVar, SNSAppViewModel sNSAppViewModel) {
        super(2, dVar);
        this.this$0$inline_fun = sNSViewModel;
        this.this$0 = sNSAppViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1 sNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1 = new SNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1(this.this$0$inline_fun, dVar, this.this$0);
        sNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1.L$0 = obj;
        return sNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1;
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x007b, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007c, code lost:
        com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r6.this$0$inline_fun, r7, (java.lang.Object) null, 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:4:0x0010, B:9:0x0023] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007b A[ExcHandler: Exception (r7v3 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:4:0x0010] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r6.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x001c
            if (r1 != r2) goto L_0x0014
            java.lang.Object r0 = r6.L$0
            ln.m0 r0 = (ln.m0) r0
            sk.u.b(r7)     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            goto L_0x003f
        L_0x0014:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001c:
            sk.u.b(r7)
            java.lang.Object r7 = r6.L$0
            ln.m0 r7 = (ln.m0) r7
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r6.this$0     // Catch:{ CancellationException -> 0x0083, Exception -> 0x007b }
            com.sumsub.sns.core.data.source.dynamic.b r1 = r1.dataRepository     // Catch:{ CancellationException -> 0x0083, Exception -> 0x007b }
            on.l0 r1 = r1.b()     // Catch:{ CancellationException -> 0x0083, Exception -> 0x007b }
            com.sumsub.sns.presentation.screen.SNSAppViewModel$setDefaultSDKState$1$data$1 r4 = new com.sumsub.sns.presentation.screen.SNSAppViewModel$setDefaultSDKState$1$data$1     // Catch:{ CancellationException -> 0x0083, Exception -> 0x007b }
            r4.<init>(r3)     // Catch:{ CancellationException -> 0x0083, Exception -> 0x007b }
            r6.L$0 = r7     // Catch:{ CancellationException -> 0x0083, Exception -> 0x007b }
            r6.label = r2     // Catch:{ CancellationException -> 0x0083, Exception -> 0x007b }
            java.lang.Object r1 = on.h.y(r1, r4, r6)     // Catch:{ CancellationException -> 0x0083, Exception -> 0x007b }
            if (r1 != r0) goto L_0x003d
            return r0
        L_0x003d:
            r0 = r7
            r7 = r1
        L_0x003f:
            com.sumsub.sns.core.data.source.dynamic.b$a r7 = (com.sumsub.sns.core.data.source.dynamic.b.a) r7     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            if (r7 == 0) goto L_0x0050
            com.sumsub.sns.core.data.source.dynamic.d r1 = r7.f()     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            if (r1 == 0) goto L_0x0050
            java.lang.Object r1 = r1.d()     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            com.sumsub.sns.core.data.model.g r1 = (com.sumsub.sns.core.data.model.g) r1     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            goto L_0x0051
        L_0x0050:
            r1 = r3
        L_0x0051:
            if (r7 == 0) goto L_0x0060
            com.sumsub.sns.core.data.source.dynamic.d r7 = r7.h()     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            if (r7 == 0) goto L_0x0060
            java.lang.Object r7 = r7.d()     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            com.sumsub.sns.core.data.model.s r7 = (com.sumsub.sns.core.data.model.s) r7     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            goto L_0x0061
        L_0x0060:
            r7 = r3
        L_0x0061:
            if (r1 == 0) goto L_0x0091
            if (r7 == 0) goto L_0x0091
            java.util.List r7 = r7.d()     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            com.sumsub.sns.core.data.model.SNSSDKState r7 = com.sumsub.sns.core.data.model.k.a(r1, r7)     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            if (r7 == 0) goto L_0x0091
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r6.this$0     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            com.sumsub.sns.core.data.source.common.a r1 = r1.commonRepository     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            r1.a((com.sumsub.sns.core.data.model.SNSSDKState) r7)     // Catch:{ CancellationException -> 0x0079, Exception -> 0x007b }
            goto L_0x0091
        L_0x0079:
            r7 = r0
            goto L_0x0083
        L_0x007b:
            r7 = move-exception
            com.sumsub.sns.core.presentation.base.SNSViewModel r0 = r6.this$0$inline_fun
            r1 = 2
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r7, r3, r1, r3)
            goto L_0x0091
        L_0x0083:
            com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
            java.lang.String r1 = com.sumsub.log.c.a(r7)
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r2 = "CancellationException happened"
            wg.a.a(r0, r1, r2, r3, r4, r5)
        L_0x0091:
            kotlin.Unit r7 = kotlin.Unit.f39065a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel$setDefaultSDKState$$inlined$launchOnViewModelScope$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
