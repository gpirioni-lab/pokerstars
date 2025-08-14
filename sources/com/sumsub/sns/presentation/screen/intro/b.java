package com.sumsub.sns.presentation.screen.intro;

import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentItem;
import com.sumsub.sns.core.presentation.intro.SNSIntro;
import com.sumsub.sns.core.presentation.intro.SNSStepInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B)\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0014R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/presentation/screen/intro/b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "onPrepared", "Lcom/sumsub/sns/presentation/screen/intro/b$a;", "a", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "intro", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "b", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/data/source/extensions/a;", "c", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Lcom/sumsub/sns/core/presentation/intro/SNSIntro;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/data/source/extensions/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends SNSViewModel<SNSViewModel.SNSViewModelState> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final SNSIntro f35281a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.dynamic.b f35282b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.extensions.a f35283c;

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.presentation.screen.intro.SNSIntroViewModel$onPrepared$1", f = "SNSIntroViewModel.kt", l = {34, 35, 44, 49, 63}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.presentation.screen.intro.b$b  reason: collision with other inner class name */
    static final class C0606b extends l implements Function2<SNSViewModel.SNSViewModelState, d<? super SNSViewModel.SNSViewModelState>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35286a;

        /* renamed from: b  reason: collision with root package name */
        Object f35287b;

        /* renamed from: c  reason: collision with root package name */
        Object f35288c;

        /* renamed from: d  reason: collision with root package name */
        Object f35289d;

        /* renamed from: e  reason: collision with root package name */
        int f35290e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ b f35291f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0606b(b bVar, d<? super C0606b> dVar) {
            super(2, dVar);
            this.f35291f = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull SNSViewModel.SNSViewModelState sNSViewModelState, d<? super SNSViewModel.SNSViewModelState> dVar) {
            return ((C0606b) create(sNSViewModelState, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new C0606b(this.f35291f, dVar);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00e8, code lost:
            if (r3 == null) goto L_0x00ea;
         */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x00b1  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x00b6  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x00df  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x0108 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x0109  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x0124  */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0160 A[LOOP:1: B:53:0x015a->B:55:0x0160, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:58:0x01a0 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:59:0x01a1  */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x01a6  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r24) {
            /*
                r23 = this;
                r6 = r23
                java.lang.Object r7 = vk.d.f()
                int r0 = r6.f35290e
                r8 = 0
                r9 = 5
                r10 = 4
                r11 = 3
                r12 = 2
                r13 = 1
                r14 = 0
                if (r0 == 0) goto L_0x0076
                if (r0 == r13) goto L_0x0070
                if (r0 == r12) goto L_0x0066
                if (r0 == r11) goto L_0x004e
                if (r0 == r10) goto L_0x0033
                if (r0 != r9) goto L_0x002b
                java.lang.Object r0 = r6.f35287b
                java.util.ArrayList r0 = (java.util.ArrayList) r0
                java.lang.Object r1 = r6.f35286a
                java.util.ArrayList r1 = (java.util.ArrayList) r1
                sk.u.b(r24)
                r2 = r0
                r0 = r24
                goto L_0x01a2
            L_0x002b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0033:
                java.lang.Object r0 = r6.f35289d
                java.util.ArrayList r0 = (java.util.ArrayList) r0
                java.lang.Object r1 = r6.f35288c
                java.util.ArrayList r1 = (java.util.ArrayList) r1
                java.lang.Object r2 = r6.f35287b
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r3 = r6.f35286a
                com.sumsub.sns.core.data.model.g r3 = (com.sumsub.sns.core.data.model.g) r3
                sk.u.b(r24)
                r4 = r3
                r3 = r2
                r2 = r1
                r1 = r0
                r0 = r24
                goto L_0x010b
            L_0x004e:
                java.lang.Object r0 = r6.f35289d
                java.util.ArrayList r0 = (java.util.ArrayList) r0
                java.lang.Object r1 = r6.f35288c
                java.util.ArrayList r1 = (java.util.ArrayList) r1
                java.lang.Object r2 = r6.f35287b
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r3 = r6.f35286a
                com.sumsub.sns.core.data.model.g r3 = (com.sumsub.sns.core.data.model.g) r3
                sk.u.b(r24)
                r4 = r3
                r3 = r24
                goto L_0x00db
            L_0x0066:
                java.lang.Object r0 = r6.f35286a
                com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0
                sk.u.b(r24)
                r1 = r24
                goto L_0x00a7
            L_0x0070:
                sk.u.b(r24)
                r0 = r24
                goto L_0x008e
            L_0x0076:
                sk.u.b(r24)
                com.sumsub.sns.presentation.screen.intro.b r0 = r6.f35291f
                com.sumsub.sns.core.data.source.dynamic.b r0 = r0.f35282b
                r6.f35290e = r13
                r1 = 0
                r2 = 0
                r4 = 3
                r5 = 0
                r3 = r23
                java.lang.Object r0 = ih.a.c(r0, r1, r2, r3, r4, r5)
                if (r0 != r7) goto L_0x008e
                return r7
            L_0x008e:
                com.sumsub.sns.core.data.source.dynamic.d r0 = (com.sumsub.sns.core.data.source.dynamic.d) r0
                java.lang.Object r0 = r0.d()
                com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0
                com.sumsub.sns.presentation.screen.intro.b r1 = r6.f35291f
                com.sumsub.sns.core.data.source.dynamic.b r1 = r1.f35282b
                r6.f35286a = r0
                r6.f35290e = r12
                java.lang.Object r1 = ih.a.d(r1, r8, r6, r13, r14)
                if (r1 != r7) goto L_0x00a7
                return r7
            L_0x00a7:
                com.sumsub.sns.core.data.source.dynamic.d r1 = (com.sumsub.sns.core.data.source.dynamic.d) r1
                java.lang.Object r1 = r1.d()
                com.sumsub.sns.core.data.model.s r1 = (com.sumsub.sns.core.data.model.s) r1
                if (r1 == 0) goto L_0x00b6
                java.util.List r1 = r1.d()
                goto L_0x00b7
            L_0x00b6:
                r1 = r14
            L_0x00b7:
                if (r0 == 0) goto L_0x01c4
                if (r1 != 0) goto L_0x00bd
                goto L_0x01c4
            L_0x00bd:
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                com.sumsub.sns.presentation.screen.intro.b r3 = r6.f35291f
                r6.f35286a = r0
                r6.f35287b = r1
                r6.f35288c = r2
                r6.f35289d = r2
                r6.f35290e = r11
                java.lang.String r4 = "sns_step_VIDEO_IDENT_videoident_instructions_image"
                java.lang.Object r3 = r3.getString(r4, r6)
                if (r3 != r7) goto L_0x00d7
                return r7
            L_0x00d7:
                r4 = r0
                r0 = r2
                r2 = r1
                r1 = r0
            L_0x00db:
                java.lang.String r3 = (java.lang.String) r3
                if (r3 == 0) goto L_0x00ea
                boolean r5 = kotlin.text.r.E(r3)
                r5 = r5 ^ r13
                if (r5 == 0) goto L_0x00e7
                goto L_0x00e8
            L_0x00e7:
                r3 = r14
            L_0x00e8:
                if (r3 != 0) goto L_0x00ec
            L_0x00ea:
                java.lang.String r3 = "default/videoident"
            L_0x00ec:
                com.sumsub.sns.core.presentation.base.adapter.SNSHugeIconViewItem r5 = new com.sumsub.sns.core.presentation.base.adapter.SNSHugeIconViewItem
                r5.<init>(r3)
                r0.add(r5)
                com.sumsub.sns.presentation.screen.intro.b r0 = r6.f35291f
                r6.f35286a = r4
                r6.f35287b = r2
                r6.f35288c = r1
                r6.f35289d = r1
                r6.f35290e = r10
                java.lang.String r3 = "sns_step_VIDEO_IDENT_videoident_instructions_header"
                java.lang.Object r0 = r0.getString(r3, r6)
                if (r0 != r7) goto L_0x0109
                return r7
            L_0x0109:
                r3 = r2
                r2 = r1
            L_0x010b:
                java.lang.String r0 = (java.lang.String) r0
                com.sumsub.sns.core.presentation.base.adapter.SNSTitleViewItem r5 = new com.sumsub.sns.core.presentation.base.adapter.SNSTitleViewItem
                r5.<init>(r0)
                r1.add(r5)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r1 = r3.iterator()
            L_0x011e:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L_0x0149
                java.lang.Object r5 = r1.next()
                r10 = r5
                com.sumsub.sns.core.data.model.Document r10 = (com.sumsub.sns.core.data.model.Document) r10
                com.sumsub.sns.core.data.model.DocumentType r11 = r10.getType()
                boolean r11 = r11.g()
                if (r11 != 0) goto L_0x0142
                com.sumsub.sns.core.data.model.DocumentType r10 = r10.getType()
                boolean r10 = r10.h()
                if (r10 == 0) goto L_0x0140
                goto L_0x0142
            L_0x0140:
                r10 = 0
                goto L_0x0143
            L_0x0142:
                r10 = 1
            L_0x0143:
                if (r10 == 0) goto L_0x011e
                r0.add(r5)
                goto L_0x011e
            L_0x0149:
                com.sumsub.sns.presentation.screen.intro.b r1 = r6.f35291f
                java.util.ArrayList r5 = new java.util.ArrayList
                r8 = 10
                int r8 = kotlin.collections.s.u(r0, r8)
                r5.<init>(r8)
                java.util.Iterator r0 = r0.iterator()
            L_0x015a:
                boolean r8 = r0.hasNext()
                if (r8 == 0) goto L_0x0189
                java.lang.Object r8 = r0.next()
                com.sumsub.sns.core.data.model.Document r8 = (com.sumsub.sns.core.data.model.Document) r8
                com.sumsub.sns.core.data.source.dynamic.b$c r15 = r1.getStrings()
                com.sumsub.sns.core.data.model.Document r16 = com.sumsub.sns.core.data.model.Document.copy$default(r8, r14, r14, r13, r14)
                com.sumsub.sns.core.data.model.ApplicantStatus r8 = com.sumsub.sns.core.data.model.ApplicantStatus.None
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r10 = new com.sumsub.sns.core.presentation.helper.DocumentItemsParams
                r10.<init>(r8, r4, r3)
                r18 = 0
                r21 = 8
                r22 = 0
                java.lang.String r20 = "videoident"
                r17 = r8
                r19 = r10
                com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r8 = com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(r15, r16, r17, r18, r19, r20, r21, r22)
                r5.add(r8)
                goto L_0x015a
            L_0x0189:
                r2.addAll(r5)
                com.sumsub.sns.presentation.screen.intro.b r0 = r6.f35291f
                r6.f35286a = r2
                r6.f35287b = r2
                r6.f35288c = r14
                r6.f35289d = r14
                r6.f35290e = r9
                java.lang.String r1 = "sns_step_VIDEO_IDENT_videoident_instructions_text"
                java.lang.Object r0 = r0.getString(r1, r6)
                if (r0 != r7) goto L_0x01a1
                return r7
            L_0x01a1:
                r1 = r2
            L_0x01a2:
                java.lang.String r0 = (java.lang.String) r0
                if (r0 == 0) goto L_0x01b0
                com.sumsub.sns.presentation.screen.intro.b r3 = r6.f35291f
                com.sumsub.sns.core.data.source.extensions.a r3 = r3.f35283c
                android.text.Spanned r14 = r3.a(r0)
            L_0x01b0:
                com.sumsub.sns.core.presentation.base.adapter.SNSTextViewItem r0 = new com.sumsub.sns.core.presentation.base.adapter.SNSTextViewItem
                r0.<init>(r14)
                r2.add(r0)
                com.sumsub.sns.presentation.screen.intro.b$a r0 = new com.sumsub.sns.presentation.screen.intro.b$a
                com.sumsub.sns.presentation.screen.intro.b r2 = r6.f35291f
                com.sumsub.sns.core.presentation.intro.SNSIntro r2 = r2.f35281a
                r0.<init>(r2, r1)
                return r0
            L_0x01c4:
                com.sumsub.sns.presentation.screen.intro.b r7 = r6.f35291f
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 7
                r12 = 0
                com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r7, r8, r9, r10, r11, r12)
                com.sumsub.sns.presentation.screen.intro.b r0 = r6.f35291f
                com.sumsub.sns.presentation.screen.intro.b$a r0 = r0.getDefaultState()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.intro.b.C0606b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.presentation.screen.intro.SNSIntroViewModel$onPrepared$2", f = "SNSIntroViewModel.kt", l = {}, m = "invokeSuspend")
    static final class c extends l implements Function2<SNSViewModel.SNSViewModelState, d<? super SNSViewModel.SNSViewModelState>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35292a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f35293b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(b bVar, d<? super c> dVar) {
            super(2, dVar);
            this.f35293b = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull SNSViewModel.SNSViewModelState sNSViewModelState, d<? super SNSViewModel.SNSViewModelState> dVar) {
            return ((c) create(sNSViewModelState, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new c(this.f35293b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f35292a == 0) {
                u.b(obj);
                return new a(this.f35293b.f35281a, (List) null, 2, (DefaultConstructorMarker) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public b(SNSIntro sNSIntro, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull com.sumsub.sns.core.data.source.extensions.a aVar2) {
        super(aVar, bVar);
        this.f35281a = sNSIntro;
        this.f35282b = bVar;
        this.f35283c = aVar2;
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        String str;
        SNSStepInfo stepInfo;
        SNSIntro sNSIntro = this.f35281a;
        if (sNSIntro == null || (stepInfo = sNSIntro.getStepInfo()) == null) {
            str = null;
        } else {
            str = stepInfo.getStep();
        }
        if (Intrinsics.a(str, "VIDEO_IDENT")) {
            SNSViewModel.updateState$default(this, false, new C0606b(this, (d<? super C0606b>) null), 1, (Object) null);
        } else {
            SNSViewModel.updateState$default(this, false, new c(this, (d<? super c>) null), 1, (Object) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/presentation/screen/intro/b$a;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "a", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "c", "()Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "intro", "", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "items", "<init>", "(Lcom/sumsub/sns/core/presentation/intro/SNSIntro;Ljava/util/List;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SNSViewModel.SNSViewModelState {

        /* renamed from: a  reason: collision with root package name */
        private final SNSIntro f35284a;

        /* renamed from: b  reason: collision with root package name */
        private final List<SNSDocumentItem> f35285b;

        public a() {
            this((SNSIntro) null, (List) null, 3, (DefaultConstructorMarker) null);
        }

        public a(SNSIntro sNSIntro, List<? extends SNSDocumentItem> list) {
            this.f35284a = sNSIntro;
            this.f35285b = list;
        }

        public final SNSIntro c() {
            return this.f35284a;
        }

        public final List<SNSDocumentItem> d() {
            return this.f35285b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f35284a, aVar.f35284a) && Intrinsics.a(this.f35285b, aVar.f35285b);
        }

        public int hashCode() {
            SNSIntro sNSIntro = this.f35284a;
            int i10 = 0;
            int hashCode = (sNSIntro == null ? 0 : sNSIntro.hashCode()) * 31;
            List<SNSDocumentItem> list = this.f35285b;
            if (list != null) {
                i10 = list.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "IntroViewState(intro=" + this.f35284a + ", items=" + this.f35285b + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(SNSIntro sNSIntro, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : sNSIntro, (i10 & 2) != 0 ? null : list);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a */
    public a getDefaultState() {
        return new a((SNSIntro) null, (List) null, 3, (DefaultConstructorMarker) null);
    }
}
