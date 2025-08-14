package com.sumsub.sns.presentation.screen;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$launchWithProgress$1", f = "SNSAppViewModel.kt", l = {856}, m = "invokeSuspend")
final class SNSAppViewModel$launchWithProgress$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ Function2<m0, d<? super Unit>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$launchWithProgress$1(Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2, SNSAppViewModel sNSAppViewModel, d<? super SNSAppViewModel$launchWithProgress$1> dVar) {
        super(2, dVar);
        this.$block = function2;
        this.this$0 = sNSAppViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSAppViewModel$launchWithProgress$1 sNSAppViewModel$launchWithProgress$1 = new SNSAppViewModel$launchWithProgress$1(this.$block, this.this$0, dVar);
        sNSAppViewModel$launchWithProgress$1.L$0 = obj;
        return sNSAppViewModel$launchWithProgress$1;
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$launchWithProgress$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0036, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0038, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r10.this$0, r11, (java.lang.Object) null, 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0041, code lost:
        r0 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0054, code lost:
        r10.this$0.onLoadingInternalData(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0059, code lost:
        throw r11;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:4:0x0010, B:9:0x0023, B:16:0x0039] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0038 A[ExcHandler: Exception (r11v1 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:4:0x0010] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r10.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x001c
            if (r1 != r2) goto L_0x0014
            java.lang.Object r0 = r10.L$0
            ln.m0 r0 = (ln.m0) r0
            sk.u.b(r11)     // Catch:{ CancellationException -> 0x0042, Exception -> 0x0038 }
            goto L_0x0030
        L_0x0014:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x001c:
            sk.u.b(r11)
            java.lang.Object r11 = r10.L$0
            ln.m0 r11 = (ln.m0) r11
            kotlin.jvm.functions.Function2<ln.m0, kotlin.coroutines.d<? super kotlin.Unit>, java.lang.Object> r1 = r10.$block     // Catch:{ CancellationException -> 0x0041, Exception -> 0x0038 }
            r10.L$0 = r11     // Catch:{ CancellationException -> 0x0041, Exception -> 0x0038 }
            r10.label = r2     // Catch:{ CancellationException -> 0x0041, Exception -> 0x0038 }
            java.lang.Object r11 = r1.invoke(r11, r10)     // Catch:{ CancellationException -> 0x0041, Exception -> 0x0038 }
            if (r11 != r0) goto L_0x0030
            return r0
        L_0x0030:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r11 = r10.this$0
            r11.onLoadingInternalData(r3)
            goto L_0x0051
        L_0x0036:
            r11 = move-exception
            goto L_0x0054
        L_0x0038:
            r11 = move-exception
            com.sumsub.sns.presentation.screen.SNSAppViewModel r0 = r10.this$0     // Catch:{ all -> 0x0036 }
            r1 = 2
            r2 = 0
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0, r11, r2, r1, r2)     // Catch:{ all -> 0x0036 }
            goto L_0x0030
        L_0x0041:
            r0 = r11
        L_0x0042:
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x0036 }
            java.lang.String r5 = com.sumsub.log.c.a(r0)     // Catch:{ all -> 0x0036 }
            java.lang.String r6 = "CancellationException happened"
            r7 = 0
            r8 = 4
            r9 = 0
            wg.a.a(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0036 }
            goto L_0x0030
        L_0x0051:
            kotlin.Unit r11 = kotlin.Unit.f39065a
            return r11
        L_0x0054:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r0 = r10.this$0
            r0.onLoadingInternalData(r3)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel$launchWithProgress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
