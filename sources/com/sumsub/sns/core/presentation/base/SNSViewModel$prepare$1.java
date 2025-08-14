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
@f(c = "com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1", f = "SNSViewModel.kt", l = {123, 137, 141, 145, 146, 150, 158, 159, 167}, m = "invokeSuspend")
final class SNSViewModel$prepare$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SNSViewModel<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSViewModel$prepare$1(SNSViewModel<T> sNSViewModel, d<? super SNSViewModel$prepare$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSViewModel$prepare$1 sNSViewModel$prepare$1 = new SNSViewModel$prepare$1(this.this$0, dVar);
        sNSViewModel$prepare$1.L$0 = obj;
        return sNSViewModel$prepare$1;
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSViewModel$prepare$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:123|124|126|127) */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0278, code lost:
        r10 = (java.lang.String) r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x027a, code lost:
        if (r10 != null) goto L_0x027d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x027d, code lost:
        r9 = r9.getValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0283, code lost:
        if ((r9 instanceof java.lang.Object) != false) goto L_0x0286;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0285, code lost:
        r9 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0286, code lost:
        if (r9 != null) goto L_0x028a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0288, code lost:
        r9 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x028a, code lost:
        r9 = sk.y.a(r10, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x028e, code lost:
        if (r9 == null) goto L_0x0263;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0290, code lost:
        r8.add(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0294, code lost:
        r4 = kotlin.collections.n0.t(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0298, code lost:
        if (r4 != null) goto L_0x029b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x029b, code lost:
        r7.f39149a = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x029e, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x02a0, code lost:
        r0 = ((java.util.Map) r7.f39149a).get(kotlin.collections.z.v0(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x02ae, code lost:
        if ((r0 instanceof java.lang.Boolean) != false) goto L_0x02b1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x02b0, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x02b1, code lost:
        r0 = (java.lang.Boolean) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0033, code lost:
        r15 = r8;
        r12 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x02b3, code lost:
        if (r0 == null) goto L_0x02b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x02b5, code lost:
        r5 = r0.booleanValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x02b9, code lost:
        com.sumsub.sns.core.common.x.a(r1.this$0._viewModelInternalState, new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1.AnonymousClass6());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:?, code lost:
        com.sumsub.sns.core.common.x.a(r1.this$0._viewModelInternalState, com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1.AnonymousClass7.INSTANCE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x02db, code lost:
        return kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0086, code lost:
        r7 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00af, code lost:
        if (((com.sumsub.sns.core.data.model.SNSSDKState) r7) != null) goto L_0x00c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b1, code lost:
        r1.this$0.onCancel(new com.sumsub.sns.core.data.model.SNSCompletionResult.AbnormalTermination(new java.lang.Exception("SDK init timeout exception")));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c4, code lost:
        return kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c5, code lost:
        r7 = r1.this$0.dataRepository;
        r1.L$0 = r2;
        r1.label = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d3, code lost:
        if (r7.d(r1) != r0) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d5, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00d6, code lost:
        r2 = ln.k.b(r7, (kotlin.coroutines.CoroutineContext) null, (ln.o0) null, new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$featureFlagsRequest$1(r1.this$0, (kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$featureFlagsRequest$1>) null), 3, (java.lang.Object) null);
        r8 = com.sumsub.ff.a.f32415a;
        r1.L$0 = r7;
        r1.L$1 = r8;
        r1.label = 3;
        r2 = r2.L(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00f3, code lost:
        if (r2 != r0) goto L_0x00f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00f5, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00f6, code lost:
        r8.a((com.sumsub.sns.core.data.source.dynamic.b.C0575b) r2);
        r2 = ln.k.b(r7, (kotlin.coroutines.CoroutineContext) null, (ln.o0) null, new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$stringsRequest$1(r1.this$0, (kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$stringsRequest$1>) null), 3, (java.lang.Object) null);
        r7 = ln.k.b(r7, (kotlin.coroutines.CoroutineContext) null, (ln.o0) null, new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$configRequest$1(r1.this$0, (kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$configRequest$1>) null), 3, (java.lang.Object) null);
        r8 = r1.this$0;
        r1.L$0 = r7;
        r1.L$1 = r8;
        r1.label = 4;
        r2 = r2.L(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0128, code lost:
        if (r2 != r0) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x012a, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x012b, code lost:
        r8._strings = (com.sumsub.sns.core.data.source.dynamic.b.c) r2;
        r2 = r1.this$0;
        r1.L$0 = r2;
        r1.L$1 = null;
        r1.label = 5;
        r7 = r7.L(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x013d, code lost:
        if (r7 != r0) goto L_0x0140;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x013f, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0140, code lost:
        r2.config = (com.sumsub.sns.core.data.model.e) r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0153, code lost:
        if (kotlin.collections.z.j0(r1.this$0._viewState.b()) != null) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0155, code lost:
        r2 = r1.this$0.getDefaultState();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x015b, code lost:
        if (r2 == null) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x015d, code lost:
        r7 = r1.this$0._viewState;
        r1.L$0 = null;
        r1.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x016c, code lost:
        if (r7.emit(r2, r1) != r0) goto L_0x016f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x016e, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x016f, code lost:
        r2 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0171, code lost:
        com.sumsub.sns.core.common.x.a(r1.this$0._viewModelInternalState, com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1.AnonymousClass4.INSTANCE);
        r2 = r1.this$0._viewModelInternalState;
        r7 = (com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelInternalState) r1.this$0._viewModelInternalState.getValue();
        r8 = r1.this$0;
        r1.L$0 = r2;
        r1.L$1 = r7;
        r1.I$0 = 0;
        r1.I$1 = 0;
        r1.label = 7;
        r8 = r8.getString("sns_general_poweredBy", r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01a1, code lost:
        if (r8 != r0) goto L_0x01a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01a3, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01a4, code lost:
        r10 = r2;
        r9 = r7;
        r2 = 0;
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01a8, code lost:
        r8 = (java.lang.CharSequence) r8;
        r11 = r1.this$0;
        r1.L$0 = r10;
        r1.L$1 = r9;
        r1.L$2 = r8;
        r1.I$0 = r7;
        r1.I$1 = r2;
        r1.label = 8;
        r11 = r11.getString("sns_general_progress_text", r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01c0, code lost:
        if (r11 != r0) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01c2, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01c3, code lost:
        if (r7 == 0) goto L_0x01c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01c5, code lost:
        r13 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01c7, code lost:
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01c8, code lost:
        if (r2 == 0) goto L_0x01cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01ca, code lost:
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01cc, code lost:
        r14 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01cd, code lost:
        r10.setValue(com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelInternalState.copy$default(r12, r13, r14, r15, (java.lang.CharSequence) r11, 3, (java.lang.Object) null));
        r7 = androidx.lifecycle.v0.a(r1.this$0);
        r8 = ln.c1.c();
        r2 = r1.this$0;
        ln.y1 unused = ln.k.d(r7, r8, (ln.o0) null, new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1.AnonymousClass5((kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1.AnonymousClass5>) null), 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:?, code lost:
        r2 = r1.this$0.commonRepository;
        r1.L$0 = null;
        r1.L$1 = null;
        r1.L$2 = null;
        r1.label = 9;
        r2 = r2.a((kotlin.coroutines.d<? super java.util.Map<java.lang.String, ? extends java.lang.Object>>) r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0207, code lost:
        if (r2 != r0) goto L_0x020a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0209, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x020a, code lost:
        r2 = (java.util.Map) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x020c, code lost:
        if (r2 == null) goto L_0x02b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x020e, code lost:
        r0 = kotlin.text.s.N0("minimalisticUi", new char[]{(char) 47}, false, 0, 6, (java.lang.Object) null);
        r7 = new kotlin.jvm.internal.m0();
        r7.f39149a = r2;
        r2 = hl.m.r(0, r0.size() - 1).iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0237, code lost:
        if (r2.hasNext() == false) goto L_0x02a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0239, code lost:
        r4 = ((java.util.Map) r7.f39149a).get(r0.get(((kotlin.collections.h0) r2).nextInt()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x024e, code lost:
        if ((r4 instanceof java.util.Map) == false) goto L_0x0253;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0250, code lost:
        r4 = (java.util.Map) r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0253, code lost:
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0254, code lost:
        if (r4 == null) goto L_0x029e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0256, code lost:
        r8 = new java.util.ArrayList();
        r4 = r4.entrySet().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0267, code lost:
        if (r4.hasNext() == false) goto L_0x0294;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0269, code lost:
        r9 = (java.util.Map.Entry) r4.next();
        r10 = r9.getKey();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0275, code lost:
        if ((r10 instanceof java.lang.String) != false) goto L_0x0278;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0277, code lost:
        r10 = null;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:123:0x02c8 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
        /*
            r19 = this;
            r1 = r19
            java.lang.Object r0 = vk.d.f()
            int r2 = r1.label
            r3 = 2
            r4 = 1
            r5 = 0
            r6 = 0
            switch(r2) {
                case 0: goto L_0x0092;
                case 1: goto L_0x0088;
                case 2: goto L_0x007f;
                case 3: goto L_0x006f;
                case 4: goto L_0x005f;
                case 5: goto L_0x0054;
                case 6: goto L_0x004c;
                case 7: goto L_0x0037;
                case 8: goto L_0x001e;
                case 9: goto L_0x0017;
                default: goto L_0x000f;
            }
        L_0x000f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0017:
            sk.u.b(r20)     // Catch:{ Exception -> 0x02c8 }
            r2 = r20
            goto L_0x020a
        L_0x001e:
            int r2 = r1.I$1
            int r7 = r1.I$0
            java.lang.Object r8 = r1.L$2
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            java.lang.Object r9 = r1.L$1
            com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelInternalState r9 = (com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelInternalState) r9
            java.lang.Object r10 = r1.L$0
            on.x r10 = (on.x) r10
            sk.u.b(r20)     // Catch:{ all -> 0x0051 }
            r11 = r20
        L_0x0033:
            r15 = r8
            r12 = r9
            goto L_0x01c3
        L_0x0037:
            int r2 = r1.I$1
            int r7 = r1.I$0
            java.lang.Object r8 = r1.L$1
            com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelInternalState r8 = (com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelInternalState) r8
            java.lang.Object r9 = r1.L$0
            on.x r9 = (on.x) r9
            sk.u.b(r20)     // Catch:{ all -> 0x0051 }
            r10 = r9
            r9 = r8
            r8 = r20
            goto L_0x01a8
        L_0x004c:
            sk.u.b(r20)     // Catch:{ all -> 0x0051 }
            goto L_0x016f
        L_0x0051:
            r0 = move-exception
            goto L_0x02d4
        L_0x0054:
            java.lang.Object r2 = r1.L$0
            com.sumsub.sns.core.presentation.base.SNSViewModel r2 = (com.sumsub.sns.core.presentation.base.SNSViewModel) r2
            sk.u.b(r20)     // Catch:{ all -> 0x0051 }
            r7 = r20
            goto L_0x0140
        L_0x005f:
            java.lang.Object r2 = r1.L$1
            com.sumsub.sns.core.presentation.base.SNSViewModel r2 = (com.sumsub.sns.core.presentation.base.SNSViewModel) r2
            java.lang.Object r7 = r1.L$0
            ln.t0 r7 = (ln.t0) r7
            sk.u.b(r20)     // Catch:{ all -> 0x0051 }
            r8 = r2
            r2 = r20
            goto L_0x012b
        L_0x006f:
            java.lang.Object r2 = r1.L$1
            com.sumsub.ff.a r2 = (com.sumsub.ff.a) r2
            java.lang.Object r7 = r1.L$0
            ln.m0 r7 = (ln.m0) r7
            sk.u.b(r20)     // Catch:{ all -> 0x0051 }
            r8 = r2
            r2 = r20
            goto L_0x00f6
        L_0x007f:
            java.lang.Object r2 = r1.L$0
            ln.m0 r2 = (ln.m0) r2
            sk.u.b(r20)     // Catch:{ all -> 0x0051 }
        L_0x0086:
            r7 = r2
            goto L_0x00d6
        L_0x0088:
            java.lang.Object r2 = r1.L$0
            ln.m0 r2 = (ln.m0) r2
            sk.u.b(r20)     // Catch:{ all -> 0x0051 }
            r7 = r20
            goto L_0x00ad
        L_0x0092:
            sk.u.b(r20)
            java.lang.Object r2 = r1.L$0
            ln.m0 r2 = (ln.m0) r2
            r7 = 25000(0x61a8, double:1.23516E-319)
            com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$1 r9 = new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$1     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r10 = r1.this$0     // Catch:{ all -> 0x0051 }
            r9.<init>(r10, r6)     // Catch:{ all -> 0x0051 }
            r1.L$0 = r2     // Catch:{ all -> 0x0051 }
            r1.label = r4     // Catch:{ all -> 0x0051 }
            java.lang.Object r7 = ln.c3.d(r7, r9, r1)     // Catch:{ all -> 0x0051 }
            if (r7 != r0) goto L_0x00ad
            return r0
        L_0x00ad:
            com.sumsub.sns.core.data.model.SNSSDKState r7 = (com.sumsub.sns.core.data.model.SNSSDKState) r7     // Catch:{ all -> 0x0051 }
            if (r7 != 0) goto L_0x00c5
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r0 = r1.this$0     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.data.model.SNSCompletionResult$AbnormalTermination r2 = new com.sumsub.sns.core.data.model.SNSCompletionResult$AbnormalTermination     // Catch:{ all -> 0x0051 }
            java.lang.Exception r4 = new java.lang.Exception     // Catch:{ all -> 0x0051 }
            java.lang.String r5 = "SDK init timeout exception"
            r4.<init>(r5)     // Catch:{ all -> 0x0051 }
            r2.<init>(r4)     // Catch:{ all -> 0x0051 }
            r0.onCancel(r2)     // Catch:{ all -> 0x0051 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0051 }
            return r0
        L_0x00c5:
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r7 = r1.this$0     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.data.source.dynamic.b r7 = r7.dataRepository     // Catch:{ all -> 0x0051 }
            r1.L$0 = r2     // Catch:{ all -> 0x0051 }
            r1.label = r3     // Catch:{ all -> 0x0051 }
            java.lang.Object r7 = r7.d(r1)     // Catch:{ all -> 0x0051 }
            if (r7 != r0) goto L_0x0086
            return r0
        L_0x00d6:
            r9 = 0
            r10 = 0
            com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$featureFlagsRequest$1 r11 = new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$featureFlagsRequest$1     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0     // Catch:{ all -> 0x0051 }
            r11.<init>(r2, r6)     // Catch:{ all -> 0x0051 }
            r12 = 3
            r13 = 0
            r8 = r7
            ln.t0 r2 = ln.k.b(r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x0051 }
            com.sumsub.ff.a r8 = com.sumsub.ff.a.f32415a     // Catch:{ all -> 0x0051 }
            r1.L$0 = r7     // Catch:{ all -> 0x0051 }
            r1.L$1 = r8     // Catch:{ all -> 0x0051 }
            r9 = 3
            r1.label = r9     // Catch:{ all -> 0x0051 }
            java.lang.Object r2 = r2.L(r1)     // Catch:{ all -> 0x0051 }
            if (r2 != r0) goto L_0x00f6
            return r0
        L_0x00f6:
            com.sumsub.sns.core.data.source.dynamic.b$b r2 = (com.sumsub.sns.core.data.source.dynamic.b.C0575b) r2     // Catch:{ all -> 0x0051 }
            r8.a((com.sumsub.sns.core.data.source.dynamic.b.C0575b) r2)     // Catch:{ all -> 0x0051 }
            r10 = 0
            r11 = 0
            com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$stringsRequest$1 r12 = new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$stringsRequest$1     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0     // Catch:{ all -> 0x0051 }
            r12.<init>(r2, r6)     // Catch:{ all -> 0x0051 }
            r13 = 3
            r14 = 0
            r9 = r7
            ln.t0 r2 = ln.k.b(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0051 }
            r10 = 0
            r11 = 0
            com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$configRequest$1 r12 = new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$configRequest$1     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r8 = r1.this$0     // Catch:{ all -> 0x0051 }
            r12.<init>(r8, r6)     // Catch:{ all -> 0x0051 }
            r13 = 3
            r14 = 0
            r9 = r7
            ln.t0 r7 = ln.k.b(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r8 = r1.this$0     // Catch:{ all -> 0x0051 }
            r1.L$0 = r7     // Catch:{ all -> 0x0051 }
            r1.L$1 = r8     // Catch:{ all -> 0x0051 }
            r9 = 4
            r1.label = r9     // Catch:{ all -> 0x0051 }
            java.lang.Object r2 = r2.L(r1)     // Catch:{ all -> 0x0051 }
            if (r2 != r0) goto L_0x012b
            return r0
        L_0x012b:
            com.sumsub.sns.core.data.source.dynamic.b$c r2 = (com.sumsub.sns.core.data.source.dynamic.b.c) r2     // Catch:{ all -> 0x0051 }
            r8._strings = r2     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0     // Catch:{ all -> 0x0051 }
            r1.L$0 = r2     // Catch:{ all -> 0x0051 }
            r1.L$1 = r6     // Catch:{ all -> 0x0051 }
            r8 = 5
            r1.label = r8     // Catch:{ all -> 0x0051 }
            java.lang.Object r7 = r7.L(r1)     // Catch:{ all -> 0x0051 }
            if (r7 != r0) goto L_0x0140
            return r0
        L_0x0140:
            com.sumsub.sns.core.data.model.e r7 = (com.sumsub.sns.core.data.model.e) r7     // Catch:{ all -> 0x0051 }
            r2.config = r7     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0     // Catch:{ all -> 0x0051 }
            on.w r2 = r2._viewState     // Catch:{ all -> 0x0051 }
            java.util.List r2 = r2.b()     // Catch:{ all -> 0x0051 }
            java.lang.Object r2 = kotlin.collections.z.j0(r2)     // Catch:{ all -> 0x0051 }
            if (r2 != 0) goto L_0x0171
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelState r2 = r2.getDefaultState()     // Catch:{ all -> 0x0051 }
            if (r2 == 0) goto L_0x0171
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r7 = r1.this$0     // Catch:{ all -> 0x0051 }
            on.w r7 = r7._viewState     // Catch:{ all -> 0x0051 }
            r1.L$0 = r6     // Catch:{ all -> 0x0051 }
            r8 = 6
            r1.label = r8     // Catch:{ all -> 0x0051 }
            java.lang.Object r2 = r7.emit(r2, r1)     // Catch:{ all -> 0x0051 }
            if (r2 != r0) goto L_0x016f
            return r0
        L_0x016f:
            kotlin.Unit r2 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0051 }
        L_0x0171:
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0     // Catch:{ all -> 0x0051 }
            on.x r2 = r2._viewModelInternalState     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$4 r7 = com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1.AnonymousClass4.INSTANCE     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.common.x.a(r2, r7)     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0     // Catch:{ all -> 0x0051 }
            on.x r2 = r2._viewModelInternalState     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r7 = r1.this$0     // Catch:{ all -> 0x0051 }
            on.x r7 = r7._viewModelInternalState     // Catch:{ all -> 0x0051 }
            java.lang.Object r7 = r7.getValue()     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelInternalState r7 = (com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelInternalState) r7     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r8 = r1.this$0     // Catch:{ all -> 0x0051 }
            java.lang.String r9 = "sns_general_poweredBy"
            r1.L$0 = r2     // Catch:{ all -> 0x0051 }
            r1.L$1 = r7     // Catch:{ all -> 0x0051 }
            r1.I$0 = r5     // Catch:{ all -> 0x0051 }
            r1.I$1 = r5     // Catch:{ all -> 0x0051 }
            r10 = 7
            r1.label = r10     // Catch:{ all -> 0x0051 }
            java.lang.Object r8 = r8.getString(r9, r1)     // Catch:{ all -> 0x0051 }
            if (r8 != r0) goto L_0x01a4
            return r0
        L_0x01a4:
            r10 = r2
            r9 = r7
            r2 = 0
            r7 = 0
        L_0x01a8:
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r11 = r1.this$0     // Catch:{ all -> 0x0051 }
            java.lang.String r12 = "sns_general_progress_text"
            r1.L$0 = r10     // Catch:{ all -> 0x0051 }
            r1.L$1 = r9     // Catch:{ all -> 0x0051 }
            r1.L$2 = r8     // Catch:{ all -> 0x0051 }
            r1.I$0 = r7     // Catch:{ all -> 0x0051 }
            r1.I$1 = r2     // Catch:{ all -> 0x0051 }
            r13 = 8
            r1.label = r13     // Catch:{ all -> 0x0051 }
            java.lang.Object r11 = r11.getString(r12, r1)     // Catch:{ all -> 0x0051 }
            if (r11 != r0) goto L_0x0033
            return r0
        L_0x01c3:
            if (r7 == 0) goto L_0x01c7
            r13 = 1
            goto L_0x01c8
        L_0x01c7:
            r13 = 0
        L_0x01c8:
            if (r2 == 0) goto L_0x01cc
            r14 = 1
            goto L_0x01cd
        L_0x01cc:
            r14 = 0
        L_0x01cd:
            r16 = r11
            java.lang.CharSequence r16 = (java.lang.CharSequence) r16     // Catch:{ all -> 0x0051 }
            r17 = 3
            r18 = 0
            com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelInternalState r2 = com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelInternalState.copy$default(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0051 }
            r10.setValue(r2)     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0     // Catch:{ all -> 0x0051 }
            ln.m0 r7 = androidx.lifecycle.v0.a(r2)     // Catch:{ all -> 0x0051 }
            ln.k2 r8 = ln.c1.c()     // Catch:{ all -> 0x0051 }
            r9 = 0
            com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$5 r10 = new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$5     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0     // Catch:{ all -> 0x0051 }
            r10.<init>(r2, r6)     // Catch:{ all -> 0x0051 }
            r11 = 2
            r12 = 0
            ln.y1 unused = ln.k.d(r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0     // Catch:{ Exception -> 0x02c8 }
            com.sumsub.sns.core.data.source.common.a r2 = r2.commonRepository     // Catch:{ Exception -> 0x02c8 }
            r1.L$0 = r6     // Catch:{ Exception -> 0x02c8 }
            r1.L$1 = r6     // Catch:{ Exception -> 0x02c8 }
            r1.L$2 = r6     // Catch:{ Exception -> 0x02c8 }
            r7 = 9
            r1.label = r7     // Catch:{ Exception -> 0x02c8 }
            java.lang.Object r2 = r2.a((kotlin.coroutines.d<? super java.util.Map<java.lang.String, ? extends java.lang.Object>>) r1)     // Catch:{ Exception -> 0x02c8 }
            if (r2 != r0) goto L_0x020a
            return r0
        L_0x020a:
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ Exception -> 0x02c8 }
            if (r2 == 0) goto L_0x02b9
            java.lang.String r7 = "minimalisticUi"
            r0 = 47
            char[] r8 = new char[r4]     // Catch:{ Exception -> 0x02c8 }
            char r0 = (char) r0     // Catch:{ Exception -> 0x02c8 }
            r8[r5] = r0     // Catch:{ Exception -> 0x02c8 }
            r9 = 0
            r10 = 0
            r11 = 6
            r12 = 0
            java.util.List r0 = kotlin.text.s.N0(r7, r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x02c8 }
            kotlin.jvm.internal.m0 r7 = new kotlin.jvm.internal.m0     // Catch:{ Exception -> 0x02c8 }
            r7.<init>()     // Catch:{ Exception -> 0x02c8 }
            r7.f39149a = r2     // Catch:{ Exception -> 0x02c8 }
            int r2 = r0.size()     // Catch:{ Exception -> 0x02c8 }
            int r2 = r2 - r4
            kotlin.ranges.IntRange r2 = hl.m.r(r5, r2)     // Catch:{ Exception -> 0x02c8 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x02c8 }
        L_0x0233:
            boolean r4 = r2.hasNext()     // Catch:{ Exception -> 0x02c8 }
            if (r4 == 0) goto L_0x02a0
            r4 = r2
            kotlin.collections.h0 r4 = (kotlin.collections.h0) r4     // Catch:{ Exception -> 0x02c8 }
            int r4 = r4.nextInt()     // Catch:{ Exception -> 0x02c8 }
            T r8 = r7.f39149a     // Catch:{ Exception -> 0x02c8 }
            java.util.Map r8 = (java.util.Map) r8     // Catch:{ Exception -> 0x02c8 }
            java.lang.Object r4 = r0.get(r4)     // Catch:{ Exception -> 0x02c8 }
            java.lang.Object r4 = r8.get(r4)     // Catch:{ Exception -> 0x02c8 }
            boolean r8 = r4 instanceof java.util.Map     // Catch:{ Exception -> 0x02c8 }
            if (r8 == 0) goto L_0x0253
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ Exception -> 0x02c8 }
            goto L_0x0254
        L_0x0253:
            r4 = r6
        L_0x0254:
            if (r4 == 0) goto L_0x029e
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ Exception -> 0x02c8 }
            r8.<init>()     // Catch:{ Exception -> 0x02c8 }
            java.util.Set r4 = r4.entrySet()     // Catch:{ Exception -> 0x02c8 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x02c8 }
        L_0x0263:
            boolean r9 = r4.hasNext()     // Catch:{ Exception -> 0x02c8 }
            if (r9 == 0) goto L_0x0294
            java.lang.Object r9 = r4.next()     // Catch:{ Exception -> 0x02c8 }
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9     // Catch:{ Exception -> 0x02c8 }
            java.lang.Object r10 = r9.getKey()     // Catch:{ Exception -> 0x02c8 }
            boolean r11 = r10 instanceof java.lang.String     // Catch:{ Exception -> 0x02c8 }
            if (r11 != 0) goto L_0x0278
            r10 = r6
        L_0x0278:
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ Exception -> 0x02c8 }
            if (r10 != 0) goto L_0x027d
            goto L_0x0288
        L_0x027d:
            java.lang.Object r9 = r9.getValue()     // Catch:{ Exception -> 0x02c8 }
            boolean r11 = r9 instanceof java.lang.Object     // Catch:{ Exception -> 0x02c8 }
            if (r11 != 0) goto L_0x0286
            r9 = r6
        L_0x0286:
            if (r9 != 0) goto L_0x028a
        L_0x0288:
            r9 = r6
            goto L_0x028e
        L_0x028a:
            kotlin.Pair r9 = sk.y.a(r10, r9)     // Catch:{ Exception -> 0x02c8 }
        L_0x028e:
            if (r9 == 0) goto L_0x0263
            r8.add(r9)     // Catch:{ Exception -> 0x02c8 }
            goto L_0x0263
        L_0x0294:
            java.util.Map r4 = kotlin.collections.n0.t(r8)     // Catch:{ Exception -> 0x02c8 }
            if (r4 != 0) goto L_0x029b
            goto L_0x029e
        L_0x029b:
            r7.f39149a = r4     // Catch:{ Exception -> 0x02c8 }
            goto L_0x0233
        L_0x029e:
            r0 = r6
            goto L_0x02b3
        L_0x02a0:
            T r2 = r7.f39149a     // Catch:{ Exception -> 0x02c8 }
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ Exception -> 0x02c8 }
            java.lang.Object r0 = kotlin.collections.z.v0(r0)     // Catch:{ Exception -> 0x02c8 }
            java.lang.Object r0 = r2.get(r0)     // Catch:{ Exception -> 0x02c8 }
            boolean r2 = r0 instanceof java.lang.Boolean     // Catch:{ Exception -> 0x02c8 }
            if (r2 != 0) goto L_0x02b1
            r0 = r6
        L_0x02b1:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ Exception -> 0x02c8 }
        L_0x02b3:
            if (r0 == 0) goto L_0x02b9
            boolean r5 = r0.booleanValue()     // Catch:{ Exception -> 0x02c8 }
        L_0x02b9:
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r0 = r1.this$0     // Catch:{ Exception -> 0x02c8 }
            on.x r0 = r0._viewModelInternalState     // Catch:{ Exception -> 0x02c8 }
            com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$6 r2 = new com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$6     // Catch:{ Exception -> 0x02c8 }
            r2.<init>(r5)     // Catch:{ Exception -> 0x02c8 }
            com.sumsub.sns.core.common.x.a(r0, r2)     // Catch:{ Exception -> 0x02c8 }
            goto L_0x02d9
        L_0x02c8:
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r0 = r1.this$0     // Catch:{ all -> 0x0051 }
            on.x r0 = r0._viewModelInternalState     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1$7 r2 = com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1.AnonymousClass7.INSTANCE     // Catch:{ all -> 0x0051 }
            com.sumsub.sns.core.common.x.a(r0, r2)     // Catch:{ all -> 0x0051 }
            goto L_0x02d9
        L_0x02d4:
            com.sumsub.sns.core.presentation.base.SNSViewModel<T> r2 = r1.this$0
            com.sumsub.sns.core.presentation.base.SNSViewModel.throwError$default(r2, r0, r6, r3, r6)
        L_0x02d9:
            kotlin.Unit r0 = kotlin.Unit.f39065a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.base.SNSViewModel$prepare$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
