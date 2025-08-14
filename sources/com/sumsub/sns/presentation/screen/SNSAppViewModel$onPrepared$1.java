package com.sumsub.sns.presentation.screen;

import com.sumsub.sns.presentation.screen.SNSAppViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/SNSAppViewModel$ViewState;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$onPrepared$1", f = "SNSAppViewModel.kt", l = {146, 147}, m = "invokeSuspend")
final class SNSAppViewModel$onPrepared$1 extends l implements Function2<SNSAppViewModel.ViewState, d<? super SNSAppViewModel.ViewState>, Object> {
    int I$0;
    int I$1;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$onPrepared$1(SNSAppViewModel sNSAppViewModel, d<? super SNSAppViewModel$onPrepared$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSAppViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSAppViewModel$onPrepared$1 sNSAppViewModel$onPrepared$1 = new SNSAppViewModel$onPrepared$1(this.this$0, dVar);
        sNSAppViewModel$onPrepared$1.L$0 = obj;
        return sNSAppViewModel$onPrepared$1;
    }

    public final Object invoke(@NotNull SNSAppViewModel.ViewState viewState, d<? super SNSAppViewModel.ViewState> dVar) {
        return ((SNSAppViewModel$onPrepared$1) create(viewState, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0078  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r13.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0034
            if (r1 == r3) goto L_0x0028
            if (r1 != r2) goto L_0x0020
            int r0 = r13.I$1
            int r1 = r13.I$0
            java.lang.Object r2 = r13.L$1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.Object r5 = r13.L$0
            com.sumsub.sns.presentation.screen.SNSAppViewModel$ViewState r5 = (com.sumsub.sns.presentation.screen.SNSAppViewModel.ViewState) r5
            sk.u.b(r14)
            r9 = r2
            goto L_0x006e
        L_0x0020:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0028:
            int r1 = r13.I$1
            int r5 = r13.I$0
            java.lang.Object r6 = r13.L$0
            com.sumsub.sns.presentation.screen.SNSAppViewModel$ViewState r6 = (com.sumsub.sns.presentation.screen.SNSAppViewModel.ViewState) r6
            sk.u.b(r14)
            goto L_0x0052
        L_0x0034:
            sk.u.b(r14)
            java.lang.Object r14 = r13.L$0
            com.sumsub.sns.presentation.screen.SNSAppViewModel$ViewState r14 = (com.sumsub.sns.presentation.screen.SNSAppViewModel.ViewState) r14
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r13.this$0
            r13.L$0 = r14
            r13.I$0 = r4
            r13.I$1 = r4
            r13.label = r3
            java.lang.String r5 = "sns_general_progress_text"
            java.lang.Object r1 = r1.getString(r5, r13)
            if (r1 != r0) goto L_0x004e
            return r0
        L_0x004e:
            r6 = r14
            r14 = r1
            r1 = 0
            r5 = 0
        L_0x0052:
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            com.sumsub.sns.presentation.screen.SNSAppViewModel r7 = r13.this$0
            r13.L$0 = r6
            r13.L$1 = r14
            r13.I$0 = r5
            r13.I$1 = r1
            r13.label = r2
            java.lang.String r2 = "sns_general_loadingTakesTooLong"
            java.lang.Object r2 = r7.getString(r2, r13)
            if (r2 != r0) goto L_0x0069
            return r0
        L_0x0069:
            r9 = r14
            r0 = r1
            r14 = r2
            r1 = r5
            r5 = r6
        L_0x006e:
            r7 = 0
            if (r1 == 0) goto L_0x0073
            r6 = 1
            goto L_0x0074
        L_0x0073:
            r6 = 0
        L_0x0074:
            if (r0 == 0) goto L_0x0078
            r8 = 1
            goto L_0x0079
        L_0x0078:
            r8 = 0
        L_0x0079:
            r10 = r14
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            r11 = 7
            r12 = 0
            com.sumsub.sns.presentation.screen.SNSAppViewModel$ViewState r14 = com.sumsub.sns.presentation.screen.SNSAppViewModel.ViewState.copy$default(r5, r6, r7, r8, r9, r10, r11, r12)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel$onPrepared$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
