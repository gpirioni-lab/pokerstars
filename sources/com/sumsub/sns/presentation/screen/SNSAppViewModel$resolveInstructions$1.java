package com.sumsub.sns.presentation.screen;

import com.sumsub.sns.core.domain.model.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$resolveInstructions$1", f = "SNSAppViewModel.kt", l = {462, 463, 465, 480}, m = "invokeSuspend")
final class SNSAppViewModel$resolveInstructions$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ c $introParams;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$resolveInstructions$1(SNSAppViewModel sNSAppViewModel, c cVar, d<? super SNSAppViewModel$resolveInstructions$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSAppViewModel;
        this.$introParams = cVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSAppViewModel$resolveInstructions$1(this.this$0, this.$introParams, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$resolveInstructions$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00e9, code lost:
        if (r11 == null) goto L_0x00eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00ff, code lost:
        if (com.sumsub.sns.core.data.model.f.a(r1, r13.$introParams.g(), com.sumsub.sns.core.presentation.intro.SNSIntroHelperKt.isBackScene(r13.$introParams.f())) != false) goto L_0x0101;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0081 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00a8 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r6 = vk.d.f()
            int r0 = r13.label
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = 0
            r11 = 0
            r12 = 1
            if (r0 == 0) goto L_0x0058
            if (r0 == r12) goto L_0x0053
            if (r0 == r9) goto L_0x0049
            if (r0 == r8) goto L_0x0037
            if (r0 != r7) goto L_0x002f
            int r0 = r13.I$0
            java.lang.Object r1 = r13.L$3
            com.sumsub.sns.core.presentation.intro.SNSStepInfo r1 = (com.sumsub.sns.core.presentation.intro.SNSStepInfo) r1
            java.lang.Object r2 = r13.L$2
            com.sumsub.sns.core.presentation.intro.SNSIntroResource r2 = (com.sumsub.sns.core.presentation.intro.SNSIntroResource) r2
            java.lang.Object r3 = r13.L$1
            com.sumsub.sns.core.presentation.intro.SNSStepInfo r3 = (com.sumsub.sns.core.presentation.intro.SNSStepInfo) r3
            java.lang.Object r4 = r13.L$0
            java.lang.String r4 = (java.lang.String) r4
            sk.u.b(r14)
            r10 = r0
            r0 = r14
            goto L_0x0131
        L_0x002f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0037:
            java.lang.Object r0 = r13.L$2
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r13.L$1
            com.sumsub.sns.core.data.model.e r1 = (com.sumsub.sns.core.data.model.e) r1
            java.lang.Object r2 = r13.L$0
            com.sumsub.sns.core.data.model.g r2 = (com.sumsub.sns.core.data.model.g) r2
            sk.u.b(r14)
            r3 = r14
        L_0x0047:
            r4 = r0
            goto L_0x00a9
        L_0x0049:
            java.lang.Object r0 = r13.L$0
            com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0
            sk.u.b(r14)
            r1 = r14
        L_0x0051:
            r2 = r0
            goto L_0x0082
        L_0x0053:
            sk.u.b(r14)
            r0 = r14
            goto L_0x006f
        L_0x0058:
            sk.u.b(r14)
            com.sumsub.sns.presentation.screen.SNSAppViewModel r0 = r13.this$0
            com.sumsub.sns.core.data.source.dynamic.b r0 = r0.dataRepository
            r13.label = r12
            r1 = 0
            r2 = 0
            r4 = 3
            r5 = 0
            r3 = r13
            java.lang.Object r0 = ih.a.a(r0, r1, r2, r3, r4, r5)
            if (r0 != r6) goto L_0x006f
            return r6
        L_0x006f:
            com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r13.this$0
            com.sumsub.sns.core.data.source.dynamic.b r1 = r1.dataRepository
            r13.L$0 = r0
            r13.label = r9
            java.lang.Object r1 = ih.a.b(r1, r10, r13, r12, r11)
            if (r1 != r6) goto L_0x0051
            return r6
        L_0x0082:
            com.sumsub.sns.core.data.model.e r1 = (com.sumsub.sns.core.data.model.e) r1
            com.sumsub.sns.presentation.screen.SNSAppViewModel r0 = r13.this$0
            com.sumsub.sns.core.data.source.common.a r0 = r0.commonRepository
            java.lang.String r0 = r0.a()
            if (r0 != 0) goto L_0x0094
            java.lang.String r0 = r2.s()
        L_0x0094:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r3 = r13.this$0
            com.sumsub.sns.core.data.source.dynamic.b r3 = r3.dataRepository
            r13.L$0 = r2
            r13.L$1 = r1
            r13.L$2 = r0
            r13.label = r8
            java.lang.Object r3 = ih.a.d(r3, r10, r13, r12, r11)
            if (r3 != r6) goto L_0x0047
            return r6
        L_0x00a9:
            com.sumsub.sns.core.data.source.dynamic.d r3 = (com.sumsub.sns.core.data.source.dynamic.d) r3
            java.lang.Object r0 = r3.d()
            com.sumsub.sns.core.data.model.s r0 = (com.sumsub.sns.core.data.model.s) r0
            if (r0 == 0) goto L_0x00b8
            java.util.List r0 = r0.d()
            goto L_0x00b9
        L_0x00b8:
            r0 = r11
        L_0x00b9:
            com.sumsub.sns.core.domain.model.c r3 = r13.$introParams
            java.lang.String r3 = r3.g()
            java.lang.String r5 = "VIDEO_IDENT"
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r5)
            if (r3 == 0) goto L_0x00eb
            boolean r2 = r2.y()
            if (r2 == 0) goto L_0x0101
            if (r0 == 0) goto L_0x00e9
            java.util.Iterator r0 = r0.iterator()
        L_0x00d3:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00e7
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.sumsub.sns.core.data.model.Document r3 = (com.sumsub.sns.core.data.model.Document) r3
            boolean r3 = r3.isRejected()
            if (r3 == 0) goto L_0x00d3
            r11 = r2
        L_0x00e7:
            com.sumsub.sns.core.data.model.Document r11 = (com.sumsub.sns.core.data.model.Document) r11
        L_0x00e9:
            if (r11 != 0) goto L_0x0101
        L_0x00eb:
            com.sumsub.sns.core.domain.model.c r0 = r13.$introParams
            java.lang.String r0 = r0.g()
            com.sumsub.sns.core.domain.model.c r2 = r13.$introParams
            java.lang.String r2 = r2.f()
            boolean r2 = com.sumsub.sns.core.presentation.intro.SNSIntroHelperKt.isBackScene(r2)
            boolean r0 = com.sumsub.sns.core.data.model.f.a(r1, r0, r2)
            if (r0 == 0) goto L_0x0102
        L_0x0101:
            r10 = 1
        L_0x0102:
            com.sumsub.sns.core.presentation.intro.SNSStepInfo r1 = new com.sumsub.sns.core.presentation.intro.SNSStepInfo
            com.sumsub.sns.core.domain.model.c r0 = r13.$introParams
            java.lang.String r0 = r0.g()
            com.sumsub.sns.core.domain.model.c r2 = r13.$introParams
            java.lang.String r2 = r2.f()
            com.sumsub.sns.core.domain.model.c r3 = r13.$introParams
            java.lang.String r3 = r3.e()
            r1.<init>(r0, r2, r3)
            com.sumsub.sns.core.presentation.intro.SNSIntroResource r2 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.INSTANCE
            com.sumsub.sns.presentation.screen.SNSAppViewModel r0 = r13.this$0
            r13.L$0 = r4
            r13.L$1 = r1
            r13.L$2 = r2
            r13.L$3 = r1
            r13.I$0 = r10
            r13.label = r7
            java.lang.Object r0 = r0.getStrings(r13)
            if (r0 != r6) goto L_0x0130
            return r6
        L_0x0130:
            r3 = r1
        L_0x0131:
            com.sumsub.sns.core.data.source.dynamic.b$c r0 = (com.sumsub.sns.core.data.source.dynamic.b.c) r0
            com.sumsub.sns.core.presentation.intro.SNSIntroScreenInfo r0 = r2.buildIntroViewInfo(r1, r0)
            com.sumsub.sns.core.presentation.intro.SNSIntro r1 = new com.sumsub.sns.core.presentation.intro.SNSIntro
            r1.<init>(r3, r0)
            com.sumsub.sns.presentation.screen.SNSAppViewModel r0 = r13.this$0
            java.util.Set r0 = r0.shownInstructions
            com.sumsub.sns.presentation.screen.SNSAppViewModel r2 = r13.this$0
            com.sumsub.sns.core.domain.model.c r3 = r13.$introParams
            java.lang.String r2 = r2.prepareInstructionsKey(r3)
            boolean r0 = r0.contains(r2)
            com.sumsub.sns.core.presentation.intro.SNSIntroHelper r2 = new com.sumsub.sns.core.presentation.intro.SNSIntroHelper
            com.sumsub.sns.presentation.screen.SNSAppViewModel r3 = r13.this$0
            com.sumsub.sns.core.data.source.extensions.a r3 = r3.extensionProvider
            r2.<init>(r3, r1)
            if (r10 == 0) goto L_0x0179
            if (r0 != 0) goto L_0x0179
            boolean r0 = r2.hasResources()
            if (r0 == 0) goto L_0x0179
            com.sumsub.sns.presentation.screen.SNSAppViewModel r0 = r13.this$0
            com.sumsub.sns.presentation.screen.SNSAppViewModel$Event$ShowInstructions r2 = new com.sumsub.sns.presentation.screen.SNSAppViewModel$Event$ShowInstructions
            com.sumsub.sns.core.domain.model.c r3 = r13.$introParams
            boolean r3 = r3.h()
            com.sumsub.sns.core.presentation.intro.SNSIntroHelper$Companion$Instructions r5 = new com.sumsub.sns.core.presentation.intro.SNSIntroHelper$Companion$Instructions
            r5.<init>(r1, r4, r3)
            r2.<init>(r5)
            r0.fireEvent(r2)
            goto L_0x017e
        L_0x0179:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r0 = r13.this$0
            r0.executeAfterInstructionsAction(r12)
        L_0x017e:
            kotlin.Unit r0 = kotlin.Unit.f39065a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel$resolveInstructions$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
