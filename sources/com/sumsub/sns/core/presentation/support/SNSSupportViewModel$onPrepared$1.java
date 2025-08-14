package com.sumsub.sns.core.presentation.support;

import com.sumsub.sns.core.presentation.support.SNSSupportViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/support/SNSSupportViewModel$ViewState;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.support.SNSSupportViewModel$onPrepared$1", f = "SNSSupportViewModel.kt", l = {41, 42}, m = "invokeSuspend")
final class SNSSupportViewModel$onPrepared$1 extends l implements Function2<SNSSupportViewModel.ViewState, d<? super SNSSupportViewModel.ViewState>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SNSSupportViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSSupportViewModel$onPrepared$1(SNSSupportViewModel sNSSupportViewModel, d<? super SNSSupportViewModel$onPrepared$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSSupportViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSSupportViewModel$onPrepared$1 sNSSupportViewModel$onPrepared$1 = new SNSSupportViewModel$onPrepared$1(this.this$0, dVar);
        sNSSupportViewModel$onPrepared$1.L$0 = obj;
        return sNSSupportViewModel$onPrepared$1;
    }

    public final Object invoke(@NotNull SNSSupportViewModel.ViewState viewState, d<? super SNSSupportViewModel.ViewState> dVar) {
        return ((SNSSupportViewModel$onPrepared$1) create(viewState, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ab, code lost:
        if (r1 == null) goto L_0x00ad;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r14.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0034
            if (r1 == r3) goto L_0x0027
            if (r1 != r2) goto L_0x001f
            java.lang.Object r0 = r14.L$2
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.Object r1 = r14.L$1
            com.sumsub.sns.core.presentation.support.SNSSupportViewModel$ViewState r1 = (com.sumsub.sns.core.presentation.support.SNSSupportViewModel.ViewState) r1
            java.lang.Object r2 = r14.L$0
            java.util.List r2 = (java.util.List) r2
            sk.u.b(r15)
            goto L_0x00de
        L_0x001f:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0027:
            java.lang.Object r1 = r14.L$1
            com.sumsub.sns.core.presentation.support.SNSSupportViewModel$ViewState r1 = (com.sumsub.sns.core.presentation.support.SNSSupportViewModel.ViewState) r1
            java.lang.Object r3 = r14.L$0
            java.util.List r3 = (java.util.List) r3
            sk.u.b(r15)
            goto L_0x00c6
        L_0x0034:
            sk.u.b(r15)
            java.lang.Object r15 = r14.L$0
            com.sumsub.sns.core.presentation.support.SNSSupportViewModel$ViewState r15 = (com.sumsub.sns.core.presentation.support.SNSSupportViewModel.ViewState) r15
            com.sumsub.sns.core.common.b0 r1 = com.sumsub.sns.core.common.b0.f33428a
            java.util.List r1 = r1.getSupportItems()
            if (r1 == 0) goto L_0x00ad
            com.sumsub.sns.core.presentation.support.SNSSupportViewModel r4 = r14.this$0
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.s.u(r1, r6)
            r5.<init>(r6)
            java.util.Iterator r1 = r1.iterator()
        L_0x0054:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x00a7
            java.lang.Object r6 = r1.next()
            r8 = r6
            com.sumsub.sns.core.data.model.SNSSupportItem r8 = (com.sumsub.sns.core.data.model.SNSSupportItem) r8
            java.lang.String r6 = r8.isValid()
            if (r6 == 0) goto L_0x0070
            int r6 = r6.length()
            if (r6 != 0) goto L_0x006e
            goto L_0x0070
        L_0x006e:
            r6 = 0
            goto L_0x0071
        L_0x0070:
            r6 = 1
        L_0x0071:
            r7 = 0
            if (r6 != 0) goto L_0x0075
            goto L_0x00a3
        L_0x0075:
            com.sumsub.sns.core.widget.SNSStepState r9 = com.sumsub.sns.core.widget.SNSStepState.INIT
            android.graphics.drawable.Drawable r10 = r8.getIconDrawable()
            java.lang.String r6 = r8.getTitle()
            if (r6 == 0) goto L_0x008b
            com.sumsub.sns.core.data.source.extensions.a r11 = r4.extensionProvider
            android.text.Spanned r6 = r11.a(r6)
            r11 = r6
            goto L_0x008c
        L_0x008b:
            r11 = r7
        L_0x008c:
            java.lang.String r6 = r8.getSubtitle()
            if (r6 == 0) goto L_0x009c
            com.sumsub.sns.core.data.source.extensions.a r7 = r4.extensionProvider
            android.text.Spanned r6 = r7.a(r6)
            r12 = r6
            goto L_0x009d
        L_0x009c:
            r12 = r7
        L_0x009d:
            com.sumsub.sns.core.presentation.support.SNSSupportViewModel$SupportItem r6 = new com.sumsub.sns.core.presentation.support.SNSSupportViewModel$SupportItem
            r7 = r6
            r7.<init>(r8, r9, r10, r11, r12)
        L_0x00a3:
            r5.add(r7)
            goto L_0x0054
        L_0x00a7:
            java.util.List r1 = kotlin.collections.z.e0(r5)
            if (r1 != 0) goto L_0x00b1
        L_0x00ad:
            java.util.List r1 = kotlin.collections.r.j()
        L_0x00b1:
            com.sumsub.sns.core.presentation.support.SNSSupportViewModel r4 = r14.this$0
            r14.L$0 = r1
            r14.L$1 = r15
            r14.label = r3
            java.lang.String r3 = "sns_support_title"
            java.lang.Object r3 = r4.getString(r3, r14)
            if (r3 != r0) goto L_0x00c2
            return r0
        L_0x00c2:
            r13 = r1
            r1 = r15
            r15 = r3
            r3 = r13
        L_0x00c6:
            java.lang.CharSequence r15 = (java.lang.CharSequence) r15
            com.sumsub.sns.core.presentation.support.SNSSupportViewModel r4 = r14.this$0
            r14.L$0 = r3
            r14.L$1 = r1
            r14.L$2 = r15
            r14.label = r2
            java.lang.String r2 = "sns_support_subtitle"
            java.lang.Object r2 = r4.getString(r2, r14)
            if (r2 != r0) goto L_0x00db
            return r0
        L_0x00db:
            r0 = r15
            r15 = r2
            r2 = r3
        L_0x00de:
            java.lang.CharSequence r15 = (java.lang.CharSequence) r15
            com.sumsub.sns.core.presentation.support.SNSSupportViewModel$ViewState r15 = r1.copy(r0, r15, r2)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.support.SNSSupportViewModel$onPrepared$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
