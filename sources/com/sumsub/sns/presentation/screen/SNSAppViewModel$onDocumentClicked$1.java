package com.sumsub.sns.presentation.screen;

import com.sumsub.sns.core.data.model.Document;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lln/m0;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$onDocumentClicked$1", f = "SNSAppViewModel.kt", l = {328, 329, 343}, m = "invokeSuspend")
final class SNSAppViewModel$onDocumentClicked$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ Document $document;
    Object L$0;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$onDocumentClicked$1(SNSAppViewModel sNSAppViewModel, Document document, d<? super SNSAppViewModel$onDocumentClicked$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSAppViewModel;
        this.$document = document;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSAppViewModel$onDocumentClicked$1(this.this$0, this.$document, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$onDocumentClicked$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.sumsub.sns.core.data.model.g} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d3 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r13.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L_0x002c
            if (r1 == r6) goto L_0x0028
            if (r1 == r4) goto L_0x0020
            if (r1 != r3) goto L_0x0018
            sk.u.b(r14)
            goto L_0x00d4
        L_0x0018:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0020:
            java.lang.Object r1 = r13.L$0
            com.sumsub.sns.core.data.model.g r1 = (com.sumsub.sns.core.data.model.g) r1
            sk.u.b(r14)
            goto L_0x0085
        L_0x0028:
            sk.u.b(r14)
            goto L_0x006b
        L_0x002c:
            sk.u.b(r14)
            com.sumsub.log.a r7 = com.sumsub.log.a.f32454a
            com.sumsub.sns.presentation.screen.SNSAppViewModel r14 = r13.this$0
            java.lang.String r8 = com.sumsub.log.c.a(r14)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r1 = "A user has clicked on document: "
            r14.append(r1)
            com.sumsub.sns.core.data.model.Document r1 = r13.$document
            com.sumsub.sns.core.data.model.DocumentType r1 = r1.getType()
            java.lang.String r1 = r1.c()
            r14.append(r1)
            java.lang.String r9 = r14.toString()
            r10 = 0
            r11 = 4
            r12 = 0
            wg.a.a(r7, r8, r9, r10, r11, r12)
            com.sumsub.sns.presentation.screen.SNSAppViewModel r14 = r13.this$0
            com.sumsub.sns.core.data.source.dynamic.b r7 = r14.dataRepository
            r13.label = r6
            r8 = 0
            r9 = 0
            r11 = 3
            r10 = r13
            java.lang.Object r14 = ih.a.c(r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L_0x006b
            return r0
        L_0x006b:
            com.sumsub.sns.core.data.source.dynamic.d r14 = (com.sumsub.sns.core.data.source.dynamic.d) r14
            java.lang.Object r14 = r14.e()
            r1 = r14
            com.sumsub.sns.core.data.model.g r1 = (com.sumsub.sns.core.data.model.g) r1
            com.sumsub.sns.presentation.screen.SNSAppViewModel r14 = r13.this$0
            com.sumsub.sns.core.data.source.dynamic.b r14 = r14.dataRepository
            r13.L$0 = r1
            r13.label = r4
            java.lang.Object r14 = ih.a.d(r14, r5, r13, r6, r2)
            if (r14 != r0) goto L_0x0085
            return r0
        L_0x0085:
            com.sumsub.sns.core.data.source.dynamic.d r14 = (com.sumsub.sns.core.data.source.dynamic.d) r14
            java.lang.Object r14 = r14.e()
            com.sumsub.sns.core.data.model.s r14 = (com.sumsub.sns.core.data.model.s) r14
            java.util.List r14 = r14.d()
            com.sumsub.sns.core.data.model.g$c r4 = r1.G()
            boolean r4 = r4.k()
            if (r4 == 0) goto L_0x00b9
            com.sumsub.sns.core.data.model.g$c r4 = r1.G()
            java.util.List r4 = r4.j()
            if (r4 == 0) goto L_0x00b4
            com.sumsub.sns.core.data.model.Document r7 = r13.$document
            com.sumsub.sns.core.data.model.DocumentType r7 = r7.getType()
            java.lang.String r7 = r7.c()
            boolean r4 = r4.contains(r7)
            goto L_0x00b5
        L_0x00b4:
            r4 = 0
        L_0x00b5:
            if (r4 == 0) goto L_0x00b8
            goto L_0x00b9
        L_0x00b8:
            r6 = 0
        L_0x00b9:
            if (r6 == 0) goto L_0x00c2
            com.sumsub.sns.core.data.model.Document r14 = r13.$document
            java.util.List r14 = kotlin.collections.q.e(r14)
            goto L_0x00c7
        L_0x00c2:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r4 = r13.this$0
            r4.videoIdentShown = r5
        L_0x00c7:
            com.sumsub.sns.presentation.screen.SNSAppViewModel r4 = r13.this$0
            r13.L$0 = r2
            r13.label = r3
            java.lang.Object r14 = r4.moveToNextDocument(r1, r14, r13)
            if (r14 != r0) goto L_0x00d4
            return r0
        L_0x00d4:
            kotlin.Unit r14 = kotlin.Unit.f39065a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.SNSAppViewModel$onDocumentClicked$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
