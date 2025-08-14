package com.sumsub.sns.presentation.screen;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lln/m0;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$moveToNextDocument$1", f = "SNSAppViewModel.kt", l = {263, 267, 276, 290, 305, 307}, m = "invokeSuspend")
final class SNSAppViewModel$moveToNextDocument$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$moveToNextDocument$1(SNSAppViewModel sNSAppViewModel, d<? super SNSAppViewModel$moveToNextDocument$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSAppViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSAppViewModel$moveToNextDocument$1(this.this$0, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$moveToNextDocument$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: com.sumsub.sns.core.data.model.e} */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0081, code lost:
        if (sk.t.h(r2) == false) goto L_0x0220;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0087, code lost:
        if (sk.t.g(r2) == false) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0089, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x008b, code lost:
        r5 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x008c, code lost:
        r5 = (com.sumsub.sns.domain.e.a) r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008e, code lost:
        if (r5 == null) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0090, code lost:
        r5 = r5.d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0095, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x009a, code lost:
        if (sk.t.g(r2) == false) goto L_0x009d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009c, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x009d, code lost:
        r2 = (com.sumsub.sns.domain.e.a) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x009f, code lost:
        if (r2 == null) goto L_0x00a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a1, code lost:
        r2 = r2.c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a6, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a7, code lost:
        r7 = r0.this$0.getConfig();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ad, code lost:
        if (r7 != null) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00af, code lost:
        r7 = r0.this$0.dataRepository;
        r0.L$0 = r5;
        r0.L$1 = r2;
        r0.label = 2;
        r6 = r7.a(true, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.dynamic.d<com.sumsub.sns.core.data.model.e>>) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00bf, code lost:
        if (r6 != r1) goto L_0x00c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c1, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00c2, code lost:
        r7 = ((com.sumsub.sns.core.data.source.dynamic.d) r6).e();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00cb, code lost:
        r14 = r5;
        r15 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ce, code lost:
        if (r2 == null) goto L_0x01d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00d0, code lost:
        if (r14 != null) goto L_0x00d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d4, code lost:
        r0.this$0.fireOnStepCompleted(false);
        r16 = com.sumsub.log.a.f32454a;
        r17 = com.sumsub.log.c.a(r0.this$0);
        r12 = new java.lang.StringBuilder();
        r12.append("moveToNextDocument, flowType=");
        r12.append(r15.x());
        r12.append(", documents: ");
        r3 = r12;
        r3.append(kotlin.collections.z.r0(r14, (java.lang.CharSequence) null, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, com.sumsub.sns.presentation.screen.SNSAppViewModel$moveToNextDocument$1.AnonymousClass1.INSTANCE, 31, (java.lang.Object) null));
        wg.a.a(r16, r17, r3.toString(), (java.lang.Throwable) null, 4, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0123, code lost:
        if (r15.x() != com.sumsub.sns.core.data.model.FlowType.Module) goto L_0x01c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0129, code lost:
        if (r2.L() == false) goto L_0x013f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x012b, code lost:
        r2 = r0.this$0;
        r0.L$0 = null;
        r0.L$1 = null;
        r0.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0139, code lost:
        if (r2.onStepComplete(false, r0) != r1) goto L_0x013c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x013b, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x013e, code lost:
        return kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x013f, code lost:
        r3 = false;
        r5 = r14.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0148, code lost:
        if (r5.hasNext() == false) goto L_0x0175;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x014a, code lost:
        r6 = r5.next();
        r7 = (com.sumsub.sns.core.data.model.Document) r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0161, code lost:
        if (kotlin.jvm.internal.Intrinsics.a(r7.getType().c(), r15.y()) == false) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0167, code lost:
        if (r7.isSubmitted() == false) goto L_0x016f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x016d, code lost:
        if (r7.isRejected() == false) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x016f, code lost:
        r13 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0171, code lost:
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0172, code lost:
        if (r13 == false) goto L_0x0144;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0175, code lost:
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0176, code lost:
        r6 = (com.sumsub.sns.core.data.model.Document) r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0178, code lost:
        if (r6 == null) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x017a, code lost:
        r1 = r0.this$0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0184, code lost:
        if (r2.G().k() == false) goto L_0x01ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0186, code lost:
        r4 = r2.G().j();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x018e, code lost:
        if (r4 == null) goto L_0x01a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x019d, code lost:
        if (r4.contains(r6.getType().c()) != true) goto L_0x01a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x019f, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01a0, code lost:
        if (r3 != false) goto L_0x01ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01a2, code lost:
        r1.startVideoIdentification(kotlin.collections.q.e(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01ab, code lost:
        r1.showPreview(r2, r6);
        r1.fireOnStartStep(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01b3, code lost:
        r2 = r0.this$0;
        r0.L$0 = null;
        r0.L$1 = null;
        r0.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01c0, code lost:
        if (r2.onStepComplete(false, r0) != r1) goto L_0x022b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01c2, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01c3, code lost:
        r3 = r0.this$0;
        r0.L$0 = null;
        r0.L$1 = null;
        r0.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01d0, code lost:
        if (r3.moveToNextDocument(r2, r14, r0) != r1) goto L_0x022b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01d2, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01d3, code lost:
        r5 = true;
        r6 = com.sumsub.log.a.f32454a;
        r7 = com.sumsub.log.c.a(r0.this$0);
        r8 = new java.lang.StringBuilder();
        r8.append("moveToNextDocument; applicant==null ? ");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01e7, code lost:
        if (r2 != null) goto L_0x01eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01e9, code lost:
        r13 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01eb, code lost:
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01ec, code lost:
        r8.append(r13);
        r8.append("; documents==null ? ");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01f4, code lost:
        if (r14 != null) goto L_0x01f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01f7, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01f8, code lost:
        r8.append(r5);
        r8.append("; ");
        wg.a.c(r6, r7, r8.toString(), (java.lang.Throwable) null, 4, (java.lang.Object) null);
        r2 = r0.this$0;
        r0.L$0 = null;
        r0.L$1 = null;
        r0.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x021a, code lost:
        if (r2.onStepComplete(false, r0) != r1) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x021c, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x021f, code lost:
        return kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0220, code lost:
        com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r0.this$0, (java.lang.Exception) sk.t.e(r2), (java.lang.Object) null, 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x022d, code lost:
        return kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            switch(r2) {
                case 0: goto L_0x003f;
                case 1: goto L_0x0033;
                case 2: goto L_0x0024;
                case 3: goto L_0x001f;
                case 4: goto L_0x001a;
                case 5: goto L_0x0015;
                case 6: goto L_0x0015;
                default: goto L_0x000d;
            }
        L_0x000d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0015:
            sk.u.b(r21)
            goto L_0x022b
        L_0x001a:
            sk.u.b(r21)
            goto L_0x013c
        L_0x001f:
            sk.u.b(r21)
            goto L_0x021d
        L_0x0024:
            java.lang.Object r2 = r0.L$1
            com.sumsub.sns.core.data.model.g r2 = (com.sumsub.sns.core.data.model.g) r2
            java.lang.Object r5 = r0.L$0
            java.util.List r5 = (java.util.List) r5
            sk.u.b(r21)
            r6 = r21
            goto L_0x00c2
        L_0x0033:
            sk.u.b(r21)
            r2 = r21
            sk.t r2 = (sk.t) r2
            java.lang.Object r2 = r2.j()
            goto L_0x007c
        L_0x003f:
            sk.u.b(r21)
            com.sumsub.log.a r5 = com.sumsub.log.a.f32454a
            com.sumsub.sns.presentation.screen.SNSAppViewModel r2 = r0.this$0
            java.lang.String r6 = com.sumsub.log.c.a(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r7 = "Move to next document..., reload documents = "
            r2.append(r7)
            com.sumsub.sns.presentation.screen.SNSAppViewModel r7 = r0.this$0
            boolean r7 = r7.getVerificationStarted()
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r8 = 0
            r9 = 4
            r10 = 0
            wg.a.c(r5, r6, r7, r8, r9, r10)
            com.sumsub.sns.presentation.screen.SNSAppViewModel r2 = r0.this$0
            com.sumsub.sns.domain.e r2 = r2.getApplicantDataAndUpdateStatusUseCase
            com.sumsub.sns.presentation.screen.SNSAppViewModel r5 = r0.this$0
            boolean r5 = r5.getVerificationStarted()
            r0.label = r3
            java.lang.Object r2 = r2.a(r5, r0)
            if (r2 != r1) goto L_0x007c
            return r1
        L_0x007c:
            boolean r5 = sk.t.h(r2)
            r6 = 2
            if (r5 == 0) goto L_0x0220
            boolean r5 = sk.t.g(r2)
            if (r5 == 0) goto L_0x008b
            r5 = r4
            goto L_0x008c
        L_0x008b:
            r5 = r2
        L_0x008c:
            com.sumsub.sns.domain.e$a r5 = (com.sumsub.sns.domain.e.a) r5
            if (r5 == 0) goto L_0x0095
            java.util.List r5 = r5.d()
            goto L_0x0096
        L_0x0095:
            r5 = r4
        L_0x0096:
            boolean r7 = sk.t.g(r2)
            if (r7 == 0) goto L_0x009d
            r2 = r4
        L_0x009d:
            com.sumsub.sns.domain.e$a r2 = (com.sumsub.sns.domain.e.a) r2
            if (r2 == 0) goto L_0x00a6
            com.sumsub.sns.core.data.model.g r2 = r2.c()
            goto L_0x00a7
        L_0x00a6:
            r2 = r4
        L_0x00a7:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r7 = r0.this$0
            com.sumsub.sns.core.data.model.e r7 = r7.getConfig()
            if (r7 != 0) goto L_0x00cb
            com.sumsub.sns.presentation.screen.SNSAppViewModel r7 = r0.this$0
            com.sumsub.sns.core.data.source.dynamic.b r7 = r7.dataRepository
            r0.L$0 = r5
            r0.L$1 = r2
            r0.label = r6
            java.lang.Object r6 = r7.a((boolean) r3, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.dynamic.d<com.sumsub.sns.core.data.model.e>>) r0)
            if (r6 != r1) goto L_0x00c2
            return r1
        L_0x00c2:
            com.sumsub.sns.core.data.source.dynamic.d r6 = (com.sumsub.sns.core.data.source.dynamic.d) r6
            java.lang.Object r6 = r6.e()
            r7 = r6
            com.sumsub.sns.core.data.model.e r7 = (com.sumsub.sns.core.data.model.e) r7
        L_0x00cb:
            r14 = r5
            r15 = r7
            r13 = 0
            if (r2 == 0) goto L_0x01d3
            if (r14 != 0) goto L_0x00d4
            goto L_0x01d3
        L_0x00d4:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r5 = r0.this$0
            r5.fireOnStepCompleted(r13)
            com.sumsub.log.a r16 = com.sumsub.log.a.f32454a
            com.sumsub.sns.presentation.screen.SNSAppViewModel r5 = r0.this$0
            java.lang.String r17 = com.sumsub.log.c.a(r5)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r5 = "moveToNextDocument, flowType="
            r12.append(r5)
            com.sumsub.sns.core.data.model.FlowType r5 = r15.x()
            r12.append(r5)
            java.lang.String r5 = ", documents: "
            r12.append(r5)
            com.sumsub.sns.presentation.screen.SNSAppViewModel$moveToNextDocument$1$1 r11 = com.sumsub.sns.presentation.screen.SNSAppViewModel$moveToNextDocument$1.AnonymousClass1.INSTANCE
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r18 = 31
            r19 = 0
            r5 = r14
            r3 = r12
            r12 = r18
            r13 = r19
            java.lang.String r5 = kotlin.collections.z.r0(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r3.append(r5)
            java.lang.String r8 = r3.toString()
            r9 = 0
            r10 = 4
            r11 = 0
            r6 = r16
            r7 = r17
            wg.a.a(r6, r7, r8, r9, r10, r11)
            com.sumsub.sns.core.data.model.FlowType r3 = r15.x()
            com.sumsub.sns.core.data.model.FlowType r5 = com.sumsub.sns.core.data.model.FlowType.Module
            if (r3 != r5) goto L_0x01c3
            boolean r3 = r2.L()
            if (r3 == 0) goto L_0x013f
            com.sumsub.sns.presentation.screen.SNSAppViewModel r2 = r0.this$0
            r0.L$0 = r4
            r0.L$1 = r4
            r3 = 4
            r0.label = r3
            r3 = 0
            java.lang.Object r2 = r2.onStepComplete(r3, r0)
            if (r2 != r1) goto L_0x013c
            return r1
        L_0x013c:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x013f:
            r3 = 0
            java.util.Iterator r5 = r14.iterator()
        L_0x0144:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0175
            java.lang.Object r6 = r5.next()
            r7 = r6
            com.sumsub.sns.core.data.model.Document r7 = (com.sumsub.sns.core.data.model.Document) r7
            com.sumsub.sns.core.data.model.DocumentType r8 = r7.getType()
            java.lang.String r8 = r8.c()
            java.lang.String r9 = r15.y()
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r8 == 0) goto L_0x0171
            boolean r8 = r7.isSubmitted()
            if (r8 == 0) goto L_0x016f
            boolean r7 = r7.isRejected()
            if (r7 == 0) goto L_0x0171
        L_0x016f:
            r13 = 1
            goto L_0x0172
        L_0x0171:
            r13 = 0
        L_0x0172:
            if (r13 == 0) goto L_0x0144
            goto L_0x0176
        L_0x0175:
            r6 = r4
        L_0x0176:
            com.sumsub.sns.core.data.model.Document r6 = (com.sumsub.sns.core.data.model.Document) r6
            if (r6 == 0) goto L_0x01b3
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r0.this$0
            com.sumsub.sns.core.data.model.g$c r4 = r2.G()
            boolean r4 = r4.k()
            if (r4 == 0) goto L_0x01ab
            com.sumsub.sns.core.data.model.g$c r4 = r2.G()
            java.util.List r4 = r4.j()
            if (r4 == 0) goto L_0x01a0
            com.sumsub.sns.core.data.model.DocumentType r5 = r6.getType()
            java.lang.String r5 = r5.c()
            boolean r4 = r4.contains(r5)
            r5 = 1
            if (r4 != r5) goto L_0x01a0
            r3 = 1
        L_0x01a0:
            if (r3 != 0) goto L_0x01ab
            java.util.List r2 = kotlin.collections.q.e(r6)
            r1.startVideoIdentification(r2)
            goto L_0x022b
        L_0x01ab:
            r1.showPreview(r2, r6)
            r1.fireOnStartStep(r6)
            goto L_0x022b
        L_0x01b3:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r2 = r0.this$0
            r0.L$0 = r4
            r0.L$1 = r4
            r4 = 5
            r0.label = r4
            java.lang.Object r2 = r2.onStepComplete(r3, r0)
            if (r2 != r1) goto L_0x022b
            return r1
        L_0x01c3:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r3 = r0.this$0
            r0.L$0 = r4
            r0.L$1 = r4
            r4 = 6
            r0.label = r4
            java.lang.Object r2 = r3.moveToNextDocument(r2, r14, r0)
            if (r2 != r1) goto L_0x022b
            return r1
        L_0x01d3:
            r3 = 0
            r5 = 1
            com.sumsub.log.a r6 = com.sumsub.log.a.f32454a
            com.sumsub.sns.presentation.screen.SNSAppViewModel r7 = r0.this$0
            java.lang.String r7 = com.sumsub.log.c.a(r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "moveToNextDocument; applicant==null ? "
            r8.append(r9)
            if (r2 != 0) goto L_0x01eb
            r13 = 1
            goto L_0x01ec
        L_0x01eb:
            r13 = 0
        L_0x01ec:
            r8.append(r13)
            java.lang.String r2 = "; documents==null ? "
            r8.append(r2)
            if (r14 != 0) goto L_0x01f7
            goto L_0x01f8
        L_0x01f7:
            r5 = 0
        L_0x01f8:
            r8.append(r5)
            java.lang.String r2 = "; "
            r8.append(r2)
            java.lang.String r2 = r8.toString()
            r8 = 0
            r9 = 4
            r10 = 0
            r5 = r6
            r6 = r7
            r7 = r2
            wg.a.c(r5, r6, r7, r8, r9, r10)
            com.sumsub.sns.presentation.screen.SNSAppViewModel r2 = r0.this$0
            r0.L$0 = r4
            r0.L$1 = r4
            r4 = 3
            r0.label = r4
            java.lang.Object r2 = r2.onStepComplete(r3, r0)
            if (r2 != r1) goto L_0x021d
            return r1
        L_0x021d:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x0220:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r1 = r0.this$0
            java.lang.Throwable r2 = sk.t.e(r2)
            java.lang.Exception r2 = (java.lang.Exception) r2
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r1, r2, r4, r6, r4)
        L_0x022b:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel$moveToNextDocument$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
