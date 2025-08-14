package com.sumsub.sns.presentation.screen;

import com.sumsub.sns.core.common.o;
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
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1", f = "SNSAppViewModel.kt", l = {409, 410}, m = "invokeSuspend")
public final class SNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ long $delayMs$inlined;
    final /* synthetic */ o $reason$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;
    final /* synthetic */ SNSViewModel this$0$inline_fun;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1(SNSViewModel sNSViewModel, d dVar, SNSAppViewModel sNSAppViewModel, long j10, o oVar) {
        super(2, dVar);
        this.this$0$inline_fun = sNSViewModel;
        this.this$0 = sNSAppViewModel;
        this.$delayMs$inlined = j10;
        this.$reason$inlined = oVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1 sNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1 = new SNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1(this.this$0$inline_fun, dVar, this.this$0, this.$delayMs$inlined, this.$reason$inlined);
        sNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1.L$0 = obj;
        return sNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1;
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0027, code lost:
        r0 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0088, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0089, code lost:
        com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r10.this$0$inline_fun, r11, (java.lang.Object) null, 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0090, code lost:
        r0 = r11;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:5:0x0012, B:10:0x0022] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:5:0x0012, B:16:0x0030] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0088 A[ExcHandler: Exception (r11v2 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:5:0x0012] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r10.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L_0x0029
            if (r1 == r2) goto L_0x001e
            if (r1 != r3) goto L_0x0016
            java.lang.Object r0 = r10.L$0
            ln.m0 r0 = (ln.m0) r0
            sk.u.b(r11)     // Catch:{ CancellationException -> 0x0091, Exception -> 0x0088 }
            goto L_0x007c
        L_0x0016:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x001e:
            java.lang.Object r1 = r10.L$0
            ln.m0 r1 = (ln.m0) r1
            sk.u.b(r11)     // Catch:{ CancellationException -> 0x0027, Exception -> 0x0088 }
            r11 = r1
            goto L_0x006e
        L_0x0027:
            r0 = r1
            goto L_0x0091
        L_0x0029:
            sk.u.b(r11)
            java.lang.Object r11 = r10.L$0
            ln.m0 r11 = (ln.m0) r11
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r10.this$0     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            java.lang.String r5 = com.sumsub.log.c.a(r1)     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            r1.<init>()     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            java.lang.String r6 = "Delayed finish for "
            r1.append(r6)     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            long r6 = r10.$delayMs$inlined     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            r1.append(r6)     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            java.lang.String r6 = " ms requested with reason "
            r1.append(r6)     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            com.sumsub.sns.core.common.o r6 = r10.$reason$inlined     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            r1.append(r6)     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            java.lang.String r6 = r1.toString()     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            r7 = 0
            r8 = 4
            r9 = 0
            wg.a.c(r4, r5, r6, r7, r8, r9)     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r10.this$0     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            ln.y1 r1 = r1.waitForLevelChangeJob     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            if (r1 == 0) goto L_0x006e
            r10.L$0 = r11     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            r10.label = r2     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            java.lang.Object r1 = r1.q0(r10)     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            if (r1 != r0) goto L_0x006e
            return r0
        L_0x006e:
            long r1 = r10.$delayMs$inlined     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            r10.L$0 = r11     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            r10.label = r3     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            java.lang.Object r1 = ln.w0.a(r1, r10)     // Catch:{ CancellationException -> 0x0090, Exception -> 0x0088 }
            if (r1 != r0) goto L_0x007b
            return r0
        L_0x007b:
            r0 = r11
        L_0x007c:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r4 = r10.this$0     // Catch:{ CancellationException -> 0x0091, Exception -> 0x0088 }
            com.sumsub.sns.core.common.o r5 = r10.$reason$inlined     // Catch:{ CancellationException -> 0x0091, Exception -> 0x0088 }
            r6 = 0
            r7 = 0
            r8 = 6
            r9 = 0
            com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r4, r5, r6, r7, r8, r9)     // Catch:{ CancellationException -> 0x0091, Exception -> 0x0088 }
            goto L_0x009f
        L_0x0088:
            r11 = move-exception
            com.sumsub.sns.core.presentation.base.SNSViewModel r0 = r10.this$0$inline_fun
            r1 = 0
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r11, r1, r3, r1)
            goto L_0x009f
        L_0x0090:
            r0 = r11
        L_0x0091:
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            java.lang.String r2 = com.sumsub.log.c.a(r0)
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r3 = "CancellationException happened"
            wg.a.a(r1, r2, r3, r4, r5, r6)
        L_0x009f:
            kotlin.Unit r11 = kotlin.Unit.f39065a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel$delayedFinish$$inlined$launchOnViewModelScope$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
