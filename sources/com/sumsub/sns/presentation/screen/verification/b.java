package com.sumsub.sns.presentation.screen.verification;

import androidx.lifecycle.v0;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.x;
import com.sumsub.sns.core.data.listener.SNSEvent;
import com.sumsub.sns.core.data.listener.SNSEventHandler;
import com.sumsub.sns.core.data.model.ApplicantStatus;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.ReviewStatusType;
import com.sumsub.sns.core.data.model.s;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem;
import com.sumsub.sns.core.presentation.helper.DocumentItemsParams;
import com.sumsub.sns.presentation.screen.verification.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.m2;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\nB'\u0012\u0006\u0010\"\u001a\u00020 \u0012\u0006\u0010%\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020&\u0012\u0006\u0010,\u001a\u00020)¢\u0006\u0004\b3\u00104J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u0004J=\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000fH@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0011J4\u0010\u0003\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000fH\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u001b\u0010\n\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0012H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0016J#\u0010\u0003\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u001aJ!\u0010\u0003\u001a\u00020\u001b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u001cJ\u0010\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0012H@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0016J\u0013\u0010\u0003\u001a\u00020\u001dH@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u001fJ \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f*\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002R\u0014\u0010\"\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102\u0002\u0004\n\u0002\b\u0019¨\u00066"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/presentation/screen/verification/d;", "a", "", "onPrepared", "Lcom/sumsub/sns/core/data/model/Document;", "document", "", "type", "b", "Lcom/sumsub/sns/core/data/model/e;", "config", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "", "documents", "(Lcom/sumsub/sns/core/data/model/e;Lcom/sumsub/sns/core/data/model/g;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/presentation/helper/DocumentItemsParams;", "", "exception", "params", "(Lcom/sumsub/sns/core/presentation/helper/DocumentItemsParams;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/ApplicantStatus;", "applicantStatus", "Lcom/sumsub/sns/presentation/screen/verification/d$e;", "(Lcom/sumsub/sns/core/presentation/helper/DocumentItemsParams;Lcom/sumsub/sns/core/data/model/ApplicantStatus;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewItem;", "(Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "c", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/common/a;", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/domain/o;", "Lcom/sumsub/sns/core/domain/o;", "sendAgreementUseCase", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/data/source/extensions/a;", "d", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "e", "Lcom/sumsub/sns/core/data/model/g;", "f", "Ljava/util/List;", "g", "Lcom/sumsub/sns/core/data/model/ApplicantStatus;", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/domain/o;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/data/source/extensions/a;)V", "h", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends SNSViewModel<d> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f36077h = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f36078a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final com.sumsub.sns.core.domain.o f36079b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.dynamic.b f36080c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.extensions.a f36081d;

    /* renamed from: e  reason: collision with root package name */
    private com.sumsub.sns.core.data.model.g f36082e;

    /* renamed from: f  reason: collision with root package name */
    private List<Document> f36083f;

    /* renamed from: g  reason: collision with root package name */
    private ApplicantStatus f36084g;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/b$a;", "", "", "DEFAULT_AUTO_CLOSE_ON_APPROVE_IN_SECS", "I", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/b$b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "text", "<init>", "(Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.verification.b$b  reason: collision with other inner class name */
    public static final class C0634b implements SNSViewModel.SNSViewModelEvent {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f36085a;

        public C0634b(@NotNull String str) {
            this.f36085a = str;
        }

        @NotNull
        public final String b() {
            return this.f36085a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0634b) && Intrinsics.a(this.f36085a, ((C0634b) obj).f36085a);
        }

        public int hashCode() {
            return this.f36085a.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowAgreementEvent(text=" + this.f36085a + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f36086a;

        static {
            int[] iArr = new int[ReviewStatusType.values().length];
            iArr[ReviewStatusType.Completed.ordinal()] = 1;
            iArr[ReviewStatusType.Queued.ordinal()] = 2;
            iArr[ReviewStatusType.Pending.ordinal()] = 3;
            f36086a = iArr;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel", f = "SNSApplicantStatusViewModel.kt", l = {338, 342, 357, 361, 362, 364, 368, 369, 372}, m = "buildVideoIdentState")
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f36087a;

        /* renamed from: b  reason: collision with root package name */
        Object f36088b;

        /* renamed from: c  reason: collision with root package name */
        Object f36089c;

        /* renamed from: d  reason: collision with root package name */
        Object f36090d;

        /* renamed from: e  reason: collision with root package name */
        Object f36091e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f36092f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ b f36093g;

        /* renamed from: h  reason: collision with root package name */
        int f36094h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(b bVar, kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
            this.f36093g = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36092f = obj;
            this.f36094h |= Integer.MIN_VALUE;
            return this.f36093g.a((DocumentItemsParams) null, (ApplicantStatus) null, (kotlin.coroutines.d<? super d.e>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel", f = "SNSApplicantStatusViewModel.kt", l = {109, 112}, m = "checkDocuments")
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f36095a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f36096b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f36097c;

        /* renamed from: d  reason: collision with root package name */
        int f36098d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(b bVar, kotlin.coroutines.d<? super e> dVar) {
            super(dVar);
            this.f36097c = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36096b = obj;
            this.f36098d |= Integer.MIN_VALUE;
            return this.f36097c.a((com.sumsub.sns.core.data.model.e) null, (com.sumsub.sns.core.data.model.g) null, (List<Document>) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel", f = "SNSApplicantStatusViewModel.kt", l = {381, 382}, m = "createVideoIdentificationViewItem")
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f36099a;

        /* renamed from: b  reason: collision with root package name */
        Object f36100b;

        /* renamed from: c  reason: collision with root package name */
        Object f36101c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f36102d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f36103e;

        /* renamed from: f  reason: collision with root package name */
        int f36104f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(b bVar, kotlin.coroutines.d<? super f> dVar) {
            super(dVar);
            this.f36103e = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36102d = obj;
            this.f36104f |= Integer.MIN_VALUE;
            return this.f36103e.a((List<Document>) null, (kotlin.coroutines.d<? super SNSDocumentViewItem>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel$onContinueClicked$1", f = "SNSApplicantStatusViewModel.kt", l = {523, 524, 525, 527}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f36105a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f36106b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.sumsub.sns.core.data.model.g f36107c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(b bVar, com.sumsub.sns.core.data.model.g gVar, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f36106b = bVar;
            this.f36107c = gVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f36106b, this.f36107c, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x006b  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0082  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0087  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x0096  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f36105a
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L_0x0033
                if (r1 == r5) goto L_0x002f
                if (r1 == r4) goto L_0x002b
                if (r1 == r3) goto L_0x0021
                if (r1 != r2) goto L_0x0019
                sk.u.b(r7)
                goto L_0x0099
            L_0x0019:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x0021:
                sk.u.b(r7)
                sk.t r7 = (sk.t) r7
                java.lang.Object r7 = r7.j()
                goto L_0x007c
            L_0x002b:
                sk.u.b(r7)
                goto L_0x0054
            L_0x002f:
                sk.u.b(r7)
                goto L_0x0041
            L_0x0033:
                sk.u.b(r7)
                com.sumsub.sns.presentation.screen.verification.b r7 = r6.f36106b
                r6.f36105a = r5
                java.lang.Object r7 = r7.a((kotlin.coroutines.d<? super java.lang.Boolean>) r6)
                if (r7 != r0) goto L_0x0041
                return r0
            L_0x0041:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 != 0) goto L_0x0099
                com.sumsub.sns.presentation.screen.verification.b r7 = r6.f36106b
                r6.f36105a = r4
                java.lang.Object r7 = r7.getStrings(r6)
                if (r7 != r0) goto L_0x0054
                return r0
            L_0x0054:
                com.sumsub.sns.core.data.source.dynamic.b$c r7 = (com.sumsub.sns.core.data.source.dynamic.b.c) r7
                java.util.List r7 = r7.c()
                if (r7 == 0) goto L_0x0096
                java.lang.Object r7 = kotlin.collections.z.h0(r7)
                com.sumsub.sns.core.data.model.d r7 = (com.sumsub.sns.core.data.model.d) r7
                if (r7 == 0) goto L_0x0096
                com.sumsub.sns.core.data.model.b r7 = r7.c()
                if (r7 != 0) goto L_0x006b
                goto L_0x0096
            L_0x006b:
                com.sumsub.sns.presentation.screen.verification.b r1 = r6.f36106b
                com.sumsub.sns.core.domain.o r1 = r1.f36079b
                com.sumsub.sns.core.data.model.g r4 = r6.f36107c
                r6.f36105a = r3
                java.lang.Object r7 = r1.a(r4, r7, r6)
                if (r7 != r0) goto L_0x007c
                return r0
            L_0x007c:
                boolean r1 = sk.t.g(r7)
                if (r1 == 0) goto L_0x0083
                r7 = 0
            L_0x0083:
                com.sumsub.sns.core.data.model.g r7 = (com.sumsub.sns.core.data.model.g) r7
                if (r7 == 0) goto L_0x0099
                com.sumsub.sns.presentation.screen.verification.b r1 = r6.f36106b
                com.sumsub.sns.core.data.source.dynamic.b r1 = r1.f36080c
                r6.f36105a = r2
                java.lang.Object r7 = r1.a((com.sumsub.sns.core.data.model.g) r7, (kotlin.coroutines.d<? super kotlin.Unit>) r6)
                if (r7 != r0) goto L_0x0099
                return r0
            L_0x0096:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            L_0x0099:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/Document;", "it", "", "a", "(Lcom/sumsub/sns/core/data/model/Document;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 1})
    static final class h extends t implements Function1<Document, CharSequence> {

        /* renamed from: a  reason: collision with root package name */
        public static final h f36108a = new h();

        h() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull Document document) {
            return document.getType().c();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel$onPrepared$1", f = "SNSApplicantStatusViewModel.kt", l = {}, m = "invokeSuspend")
    static final class i extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f36109a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f36110b;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$a;", "data", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel$onPrepared$1$1", f = "SNSApplicantStatusViewModel.kt", l = {82}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<b.a, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f36111a;

            /* renamed from: b  reason: collision with root package name */
            /* synthetic */ Object f36112b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ b f36113c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(b bVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f36113c = bVar;
            }

            /* renamed from: a */
            public final Object invoke(b.a aVar, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f36113c, dVar);
                aVar.f36112b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Throwable th2;
                List<Document> d10;
                Object f10 = d.f();
                int i10 = this.f36111a;
                if (i10 == 0) {
                    u.b(obj);
                    b.a aVar = (b.a) this.f36112b;
                    wg.a.d(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this.f36113c), "Data repo updated", (Throwable) null, 4, (Object) null);
                    List<Document> list = null;
                    if (aVar != null) {
                        th2 = aVar.i();
                    } else {
                        th2 = null;
                    }
                    if (th2 != null) {
                        this.f36113c.a(th2);
                        return Unit.f39065a;
                    } else if (aVar == null) {
                        return Unit.f39065a;
                    } else {
                        com.sumsub.sns.core.data.model.g d11 = aVar.f().d();
                        b bVar = this.f36113c;
                        com.sumsub.sns.core.data.model.e d12 = aVar.g().d();
                        s d13 = aVar.h().d();
                        if (!(d13 == null || (d10 = d13.d()) == null || (d11 != null && (list = z.L0(d10, new com.sumsub.sns.core.data.model.l(d11))) != null))) {
                            list = d10;
                        }
                        this.f36111a = 1;
                        if (bVar.a(d12, d11, list, (kotlin.coroutines.d<? super Unit>) this) == f10) {
                            return f10;
                        }
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(b bVar, kotlin.coroutines.d<? super i> dVar) {
            super(2, dVar);
            this.f36110b = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((i) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new i(this.f36110b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f36109a == 0) {
                u.b(obj);
                x.b(this.f36110b.f36080c.b(), v0.a(this.f36110b), new a(this.f36110b, (kotlin.coroutines.d<? super a>) null));
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel$onTermsLinksClicked$1", f = "SNSApplicantStatusViewModel.kt", l = {485, 486, 495, 496}, m = "invokeSuspend")
    static final class j extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f36114a;

        /* renamed from: b  reason: collision with root package name */
        int f36115b;

        /* renamed from: c  reason: collision with root package name */
        private /* synthetic */ Object f36116c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f36117d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f36118e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(String str, b bVar, kotlin.coroutines.d<? super j> dVar) {
            super(2, dVar);
            this.f36117d = str;
            this.f36118e = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((j) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            j jVar = new j(this.f36117d, this.f36118e, dVar);
            jVar.f36116c = obj;
            return jVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:101:0x0146 A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:102:0x014c A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x00a3 A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00a4 A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x00ab A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x00ad A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:52:0x00b0 A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x00bc A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:78:0x0113  */
        /* JADX WARNING: Removed duplicated region for block: B:81:0x0119 A[SYNTHETIC, Splitter:B:81:0x0119] */
        /* JADX WARNING: Removed duplicated region for block: B:88:0x0132 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x0133  */
        /* JADX WARNING: Removed duplicated region for block: B:93:0x0138 A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:94:0x0139 A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:98:0x0141 A[Catch:{ Exception -> 0x0162 }] */
        /* JADX WARNING: Removed duplicated region for block: B:99:0x0143 A[Catch:{ Exception -> 0x0162 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r11.f36115b
                r2 = 4
                r3 = 3
                r4 = 2
                java.lang.String r5 = ""
                r6 = 0
                r7 = 1
                if (r1 == 0) goto L_0x0050
                if (r1 == r7) goto L_0x0048
                if (r1 == r4) goto L_0x003c
                if (r1 == r3) goto L_0x002c
                if (r1 != r2) goto L_0x0024
                java.lang.Object r0 = r11.f36114a
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r1 = r11.f36116c
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r12)     // Catch:{ Exception -> 0x0162 }
                goto L_0x0134
            L_0x0024:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L_0x002c:
                java.lang.Object r1 = r11.f36114a
                com.sumsub.sns.core.data.model.b r1 = (com.sumsub.sns.core.data.model.b) r1
                java.lang.Object r3 = r11.f36116c
                ln.m0 r3 = (ln.m0) r3
                sk.u.b(r12)     // Catch:{ Exception -> 0x0039 }
                goto L_0x010f
            L_0x0039:
                r12 = move-exception
                goto L_0x0166
            L_0x003c:
                java.lang.Object r0 = r11.f36114a
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r1 = r11.f36116c
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r12)     // Catch:{ Exception -> 0x0162 }
                goto L_0x009f
            L_0x0048:
                java.lang.Object r1 = r11.f36116c
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r12)     // Catch:{ Exception -> 0x0162 }
                goto L_0x0087
            L_0x0050:
                sk.u.b(r12)
                java.lang.Object r12 = r11.f36116c
                r1 = r12
                ln.m0 r1 = (ln.m0) r1
                java.lang.String r12 = r11.f36117d     // Catch:{ Exception -> 0x0162 }
                int r8 = r12.hashCode()     // Catch:{ Exception -> 0x0162 }
                r9 = -1854767153(0xffffffff91727fcf, float:-1.9129818E-28)
                if (r8 == r9) goto L_0x0168
                r9 = 3584(0xe00, float:5.022E-42)
                if (r8 == r9) goto L_0x00ce
                r2 = 102678(0x19116, float:1.43883E-40)
                if (r8 == r2) goto L_0x006e
                goto L_0x0178
            L_0x006e:
                java.lang.String r2 = "gtc"
                boolean r12 = r12.equals(r2)     // Catch:{ Exception -> 0x0162 }
                if (r12 != 0) goto L_0x0078
                goto L_0x0178
            L_0x0078:
                com.sumsub.sns.presentation.screen.verification.b r12 = r11.f36118e     // Catch:{ Exception -> 0x0162 }
                java.lang.String r2 = "sns_tos_GTC_html"
                r11.f36116c = r1     // Catch:{ Exception -> 0x0162 }
                r11.f36115b = r7     // Catch:{ Exception -> 0x0162 }
                java.lang.Object r12 = r12.getString(r2, r11)     // Catch:{ Exception -> 0x0162 }
                if (r12 != r0) goto L_0x0087
                return r0
            L_0x0087:
                java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x0162 }
                if (r12 != 0) goto L_0x008c
                r12 = r5
            L_0x008c:
                com.sumsub.sns.presentation.screen.verification.b r2 = r11.f36118e     // Catch:{ Exception -> 0x0162 }
                java.lang.String r3 = "sns_tos_GTC_url"
                r11.f36116c = r1     // Catch:{ Exception -> 0x0162 }
                r11.f36114a = r12     // Catch:{ Exception -> 0x0162 }
                r11.f36115b = r4     // Catch:{ Exception -> 0x0162 }
                java.lang.Object r2 = r2.getString(r3, r11)     // Catch:{ Exception -> 0x0162 }
                if (r2 != r0) goto L_0x009d
                return r0
            L_0x009d:
                r0 = r12
                r12 = r2
            L_0x009f:
                java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x0162 }
                if (r12 != 0) goto L_0x00a4
                goto L_0x00a5
            L_0x00a4:
                r5 = r12
            L_0x00a5:
                int r12 = r0.length()     // Catch:{ Exception -> 0x0162 }
                if (r12 <= 0) goto L_0x00ad
                r12 = 1
                goto L_0x00ae
            L_0x00ad:
                r12 = 0
            L_0x00ae:
                if (r12 == 0) goto L_0x00bc
                com.sumsub.sns.presentation.screen.verification.b r12 = r11.f36118e     // Catch:{ Exception -> 0x0162 }
                com.sumsub.sns.presentation.screen.verification.b$b r2 = new com.sumsub.sns.presentation.screen.verification.b$b     // Catch:{ Exception -> 0x0162 }
                r2.<init>(r0)     // Catch:{ Exception -> 0x0162 }
                r12.fireEvent(r2)     // Catch:{ Exception -> 0x0162 }
                goto L_0x019c
            L_0x00bc:
                int r12 = r5.length()     // Catch:{ Exception -> 0x0162 }
                if (r12 <= 0) goto L_0x00c4
                r12 = 1
                goto L_0x00c5
            L_0x00c4:
                r12 = 0
            L_0x00c5:
                if (r12 == 0) goto L_0x019c
                com.sumsub.sns.presentation.screen.verification.b r12 = r11.f36118e     // Catch:{ Exception -> 0x0162 }
                r12.onLinkClicked(r5)     // Catch:{ Exception -> 0x0162 }
                goto L_0x019c
            L_0x00ce:
                java.lang.String r4 = "pp"
                boolean r12 = r12.equals(r4)     // Catch:{ Exception -> 0x0162 }
                if (r12 != 0) goto L_0x00d8
                goto L_0x0178
            L_0x00d8:
                com.sumsub.sns.presentation.screen.verification.b r12 = r11.f36118e     // Catch:{ Exception -> 0x0162 }
                com.sumsub.sns.core.data.source.dynamic.b$c r12 = r12.getStrings()     // Catch:{ Exception -> 0x0162 }
                java.util.List r12 = r12.c()     // Catch:{ Exception -> 0x0162 }
                if (r12 == 0) goto L_0x00f1
                java.lang.Object r12 = kotlin.collections.z.h0(r12)     // Catch:{ Exception -> 0x0162 }
                com.sumsub.sns.core.data.model.d r12 = (com.sumsub.sns.core.data.model.d) r12     // Catch:{ Exception -> 0x0162 }
                if (r12 == 0) goto L_0x00f1
                com.sumsub.sns.core.data.model.b r12 = r12.c()     // Catch:{ Exception -> 0x0162 }
                goto L_0x00f2
            L_0x00f1:
                r12 = 0
            L_0x00f2:
                if (r12 == 0) goto L_0x00fa
                java.lang.String r4 = r12.g()     // Catch:{ Exception -> 0x0162 }
                if (r4 != 0) goto L_0x0117
            L_0x00fa:
                com.sumsub.sns.presentation.screen.verification.b r4 = r11.f36118e     // Catch:{ Exception -> 0x0162 }
                java.lang.String r8 = "sns_tos_PP_html"
                r11.f36116c = r1     // Catch:{ Exception -> 0x0162 }
                r11.f36114a = r12     // Catch:{ Exception -> 0x0162 }
                r11.f36115b = r3     // Catch:{ Exception -> 0x0162 }
                java.lang.Object r3 = r4.getString(r8, r11)     // Catch:{ Exception -> 0x0162 }
                if (r3 != r0) goto L_0x010b
                return r0
            L_0x010b:
                r10 = r1
                r1 = r12
                r12 = r3
                r3 = r10
            L_0x010f:
                java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x0039 }
                if (r12 != 0) goto L_0x0114
                r12 = r5
            L_0x0114:
                r4 = r12
                r12 = r1
                r1 = r3
            L_0x0117:
                if (r12 == 0) goto L_0x0122
                java.lang.String r12 = r12.k()     // Catch:{ Exception -> 0x0164 }
                if (r12 != 0) goto L_0x0120
                goto L_0x0122
            L_0x0120:
                r5 = r12
                goto L_0x013b
            L_0x0122:
                com.sumsub.sns.presentation.screen.verification.b r12 = r11.f36118e     // Catch:{ Exception -> 0x0164 }
                java.lang.String r3 = "sns_tos_PP_url"
                r11.f36116c = r1     // Catch:{ Exception -> 0x0164 }
                r11.f36114a = r4     // Catch:{ Exception -> 0x0164 }
                r11.f36115b = r2     // Catch:{ Exception -> 0x0164 }
                java.lang.Object r12 = r12.getString(r3, r11)     // Catch:{ Exception -> 0x0164 }
                if (r12 != r0) goto L_0x0133
                return r0
            L_0x0133:
                r0 = r4
            L_0x0134:
                java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x0162 }
                if (r12 != 0) goto L_0x0139
                goto L_0x013a
            L_0x0139:
                r5 = r12
            L_0x013a:
                r4 = r0
            L_0x013b:
                int r12 = r5.length()     // Catch:{ Exception -> 0x0162 }
                if (r12 <= 0) goto L_0x0143
                r12 = 1
                goto L_0x0144
            L_0x0143:
                r12 = 0
            L_0x0144:
                if (r12 == 0) goto L_0x014c
                com.sumsub.sns.presentation.screen.verification.b r12 = r11.f36118e     // Catch:{ Exception -> 0x0162 }
                r12.onLinkClicked(r5)     // Catch:{ Exception -> 0x0162 }
                goto L_0x019c
            L_0x014c:
                int r12 = r4.length()     // Catch:{ Exception -> 0x0162 }
                if (r12 <= 0) goto L_0x0154
                r12 = 1
                goto L_0x0155
            L_0x0154:
                r12 = 0
            L_0x0155:
                if (r12 == 0) goto L_0x019c
                com.sumsub.sns.presentation.screen.verification.b r12 = r11.f36118e     // Catch:{ Exception -> 0x0162 }
                com.sumsub.sns.presentation.screen.verification.b$b r0 = new com.sumsub.sns.presentation.screen.verification.b$b     // Catch:{ Exception -> 0x0162 }
                r0.<init>(r4)     // Catch:{ Exception -> 0x0162 }
                r12.fireEvent(r0)     // Catch:{ Exception -> 0x0162 }
                goto L_0x019c
            L_0x0162:
                r12 = move-exception
                goto L_0x0180
            L_0x0164:
                r12 = move-exception
                r3 = r1
            L_0x0166:
                r1 = r3
                goto L_0x0180
            L_0x0168:
                java.lang.String r0 = "support"
                boolean r12 = r12.equals(r0)     // Catch:{ Exception -> 0x0162 }
                if (r12 == 0) goto L_0x0178
                com.sumsub.sns.presentation.screen.verification.b r12 = r11.f36118e     // Catch:{ Exception -> 0x0162 }
                com.sumsub.sns.core.presentation.base.SNSViewModel$ShowSupportEvent r0 = com.sumsub.sns.core.presentation.base.SNSViewModel.ShowSupportEvent.INSTANCE     // Catch:{ Exception -> 0x0162 }
                r12.fireEvent(r0)     // Catch:{ Exception -> 0x0162 }
                goto L_0x019c
            L_0x0178:
                com.sumsub.sns.presentation.screen.verification.b r12 = r11.f36118e     // Catch:{ Exception -> 0x0162 }
                java.lang.String r0 = r11.f36117d     // Catch:{ Exception -> 0x0162 }
                r12.onLinkClicked(r0)     // Catch:{ Exception -> 0x0162 }
                goto L_0x019c
            L_0x0180:
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
                com.sumsub.log.LoggerType[] r2 = new com.sumsub.log.LoggerType[r7]
                com.sumsub.log.LoggerType r3 = com.sumsub.log.LoggerType.KIBANA
                r2[r6] = r3
                com.sumsub.log.logger.Logger r2 = r0.a((com.sumsub.log.LoggerType[]) r2)
                java.lang.String r3 = com.sumsub.log.c.a(r1)
                java.lang.String r4 = "An error when a user clicks on terms links..."
                r2.e(r3, r4, r12)
                java.lang.String r1 = com.sumsub.log.c.a(r1)
                r0.e(r1, r4, r12)
            L_0x019c:
                kotlin.Unit r12 = kotlin.Unit.f39065a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel$showInitialStatus$2", f = "SNSApplicantStatusViewModel.kt", l = {446, 449, 450, 451, 452, 454, 459}, m = "invokeSuspend")
    static final class k extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f36119a;

        /* renamed from: b  reason: collision with root package name */
        Object f36120b;

        /* renamed from: c  reason: collision with root package name */
        Object f36121c;

        /* renamed from: d  reason: collision with root package name */
        Object f36122d;

        /* renamed from: e  reason: collision with root package name */
        int f36123e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ DocumentItemsParams f36124f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ b f36125g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(DocumentItemsParams documentItemsParams, b bVar, kotlin.coroutines.d<? super k> dVar) {
            super(2, dVar);
            this.f36124f = documentItemsParams;
            this.f36125g = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((k) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new k(this.f36124f, this.f36125g, dVar);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:20:0x00a2, code lost:
            r2 = (java.lang.CharSequence) r2;
            r3 = r0.f36125g;
            r0.f36119a = r2;
            r0.f36123e = 3;
            r3 = com.sumsub.sns.presentation.screen.verification.b.a(r3, "sns_status_INITIAL_subtitle", (kotlin.coroutines.d) r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x00b1, code lost:
            if (r3 != r1) goto L_0x00b4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x00b3, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x00b4, code lost:
            r3 = (java.lang.CharSequence) r3;
            r4 = r0.f36125g;
            r0.f36119a = r2;
            r0.f36120b = r3;
            r0.f36123e = 4;
            r4 = com.sumsub.sns.presentation.screen.verification.b.b(r4, (kotlin.coroutines.d) r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x00c3, code lost:
            if (r4 != r1) goto L_0x00c6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x00c5, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x00c6, code lost:
            r17 = r3;
            r3 = r2;
            r2 = r17;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00d1, code lost:
            if (((java.lang.Boolean) r4).booleanValue() == false) goto L_0x00ee;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00d3, code lost:
            r4 = r0.f36125g;
            r0.f36119a = r3;
            r0.f36120b = r2;
            r0.f36123e = 5;
            r4 = com.sumsub.sns.presentation.screen.verification.b.a(r4, "sns_status_INITIAL_footerHtml_noAgreement", (kotlin.coroutines.d) r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x00e2, code lost:
            if (r4 != r1) goto L_0x00e5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x00e4, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x00e5, code lost:
            r4 = (java.lang.String) r4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00e7, code lost:
            r17 = r3;
            r3 = r2;
            r2 = r4;
            r4 = r17;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ee, code lost:
            r4 = r0.f36125g;
            r0.f36119a = r3;
            r0.f36120b = r2;
            r0.f36123e = 6;
            r4 = com.sumsub.sns.presentation.screen.verification.b.a(r4, "sns_status_INITIAL_footerHtml", (kotlin.coroutines.d) r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00fd, code lost:
            if (r4 != r1) goto L_0x0100;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ff, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x0100, code lost:
            r4 = (java.lang.String) r4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x0103, code lost:
            r5 = com.sumsub.sns.presentation.screen.verification.b.a(r0.f36125g, (java.util.List) r0.f36124f.getDocuments(), r0.f36124f.getApplicant());
            r6 = r0.f36125g;
            r15 = r0.f36124f;
            r14 = new java.util.ArrayList(kotlin.collections.s.u(r5, 10));
            r5 = r5.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x012c, code lost:
            if (r5.hasNext() == false) goto L_0x0152;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x012e, code lost:
            r19 = r5;
            r5 = r14;
            r5.add(com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(com.sumsub.sns.presentation.screen.verification.b.c(r6), (com.sumsub.sns.core.data.model.Document) r5.next(), com.sumsub.sns.core.data.model.ApplicantStatus.None, false, r15, (java.lang.String) null, 40, (java.lang.Object) null));
            r14 = r5;
            r5 = r19;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x0152, code lost:
            r5 = r14;
            r6 = r0.f36125g;
            r0.f36119a = r4;
            r0.f36120b = r3;
            r0.f36121c = r2;
            r0.f36122d = r5;
            r0.f36123e = 7;
            r6 = com.sumsub.sns.presentation.screen.verification.b.a(r6, "sns_status_INITIAL_action_continue", (kotlin.coroutines.d) r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x0166, code lost:
            if (r6 != r1) goto L_0x0169;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x0168, code lost:
            return r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x0169, code lost:
            r10 = r2;
            r9 = r3;
            r8 = r4;
            r11 = r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
            return new com.sumsub.sns.presentation.screen.verification.d.b(r8, r9, r10, r11, (java.lang.CharSequence) r6);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
            return (com.sumsub.sns.presentation.screen.verification.d) r2;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r19) {
            /*
                r18 = this;
                r0 = r18
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f36123e
                switch(r2) {
                    case 0: goto L_0x0071;
                    case 1: goto L_0x006b;
                    case 2: goto L_0x0065;
                    case 3: goto L_0x005b;
                    case 4: goto L_0x004c;
                    case 5: goto L_0x003d;
                    case 6: goto L_0x002e;
                    case 7: goto L_0x0013;
                    default: goto L_0x000b;
                }
            L_0x000b:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x0013:
                java.lang.Object r1 = r0.f36122d
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r2 = r0.f36121c
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r0.f36120b
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                java.lang.Object r4 = r0.f36119a
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                sk.u.b(r19)
                r6 = r19
                r11 = r1
                r10 = r2
                r9 = r3
                r8 = r4
                goto L_0x016d
            L_0x002e:
                java.lang.Object r2 = r0.f36120b
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r0.f36119a
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                sk.u.b(r19)
                r4 = r19
                goto L_0x0100
            L_0x003d:
                java.lang.Object r2 = r0.f36120b
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r0.f36119a
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                sk.u.b(r19)
                r4 = r19
                goto L_0x00e5
            L_0x004c:
                java.lang.Object r2 = r0.f36120b
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r0.f36119a
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                sk.u.b(r19)
                r4 = r19
                goto L_0x00cb
            L_0x005b:
                java.lang.Object r2 = r0.f36119a
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                sk.u.b(r19)
                r3 = r19
                goto L_0x00b4
            L_0x0065:
                sk.u.b(r19)
                r2 = r19
                goto L_0x00a2
            L_0x006b:
                sk.u.b(r19)
                r2 = r19
                goto L_0x0090
            L_0x0071:
                sk.u.b(r19)
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r2 = r0.f36124f
                com.sumsub.sns.core.data.model.g r2 = r2.getApplicant()
                boolean r2 = r2.y()
                if (r2 == 0) goto L_0x0094
                com.sumsub.sns.presentation.screen.verification.b r2 = r0.f36125g
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r3 = r0.f36124f
                com.sumsub.sns.core.data.model.ApplicantStatus r4 = com.sumsub.sns.core.data.model.ApplicantStatus.None
                r5 = 1
                r0.f36123e = r5
                java.lang.Object r2 = r2.a((com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r3, (com.sumsub.sns.core.data.model.ApplicantStatus) r4, (kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.verification.d.e>) r0)
                if (r2 != r1) goto L_0x0090
                return r1
            L_0x0090:
                com.sumsub.sns.presentation.screen.verification.d r2 = (com.sumsub.sns.presentation.screen.verification.d) r2
                goto L_0x0176
            L_0x0094:
                com.sumsub.sns.presentation.screen.verification.b r2 = r0.f36125g
                r3 = 2
                r0.f36123e = r3
                java.lang.String r3 = "sns_status_INITIAL_title"
                java.lang.Object r2 = r2.getString(r3, r0)
                if (r2 != r1) goto L_0x00a2
                return r1
            L_0x00a2:
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                com.sumsub.sns.presentation.screen.verification.b r3 = r0.f36125g
                r0.f36119a = r2
                r4 = 3
                r0.f36123e = r4
                java.lang.String r4 = "sns_status_INITIAL_subtitle"
                java.lang.Object r3 = r3.getString(r4, r0)
                if (r3 != r1) goto L_0x00b4
                return r1
            L_0x00b4:
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                com.sumsub.sns.presentation.screen.verification.b r4 = r0.f36125g
                r0.f36119a = r2
                r0.f36120b = r3
                r5 = 4
                r0.f36123e = r5
                java.lang.Object r4 = r4.a((kotlin.coroutines.d<? super java.lang.Boolean>) r0)
                if (r4 != r1) goto L_0x00c6
                return r1
            L_0x00c6:
                r17 = r3
                r3 = r2
                r2 = r17
            L_0x00cb:
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L_0x00ee
                com.sumsub.sns.presentation.screen.verification.b r4 = r0.f36125g
                r0.f36119a = r3
                r0.f36120b = r2
                r5 = 5
                r0.f36123e = r5
                java.lang.String r5 = "sns_status_INITIAL_footerHtml_noAgreement"
                java.lang.Object r4 = r4.getString(r5, r0)
                if (r4 != r1) goto L_0x00e5
                return r1
            L_0x00e5:
                java.lang.String r4 = (java.lang.String) r4
            L_0x00e7:
                r17 = r3
                r3 = r2
                r2 = r4
                r4 = r17
                goto L_0x0103
            L_0x00ee:
                com.sumsub.sns.presentation.screen.verification.b r4 = r0.f36125g
                r0.f36119a = r3
                r0.f36120b = r2
                r5 = 6
                r0.f36123e = r5
                java.lang.String r5 = "sns_status_INITIAL_footerHtml"
                java.lang.Object r4 = r4.getString(r5, r0)
                if (r4 != r1) goto L_0x0100
                return r1
            L_0x0100:
                java.lang.String r4 = (java.lang.String) r4
                goto L_0x00e7
            L_0x0103:
                com.sumsub.sns.presentation.screen.verification.b r5 = r0.f36125g
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r6 = r0.f36124f
                java.util.List r6 = r6.getDocuments()
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r7 = r0.f36124f
                com.sumsub.sns.core.data.model.g r7 = r7.getApplicant()
                java.util.List r5 = r5.a((java.util.List<com.sumsub.sns.core.data.model.Document>) r6, (com.sumsub.sns.core.data.model.g) r7)
                com.sumsub.sns.presentation.screen.verification.b r6 = r0.f36125g
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r15 = r0.f36124f
                java.util.ArrayList r14 = new java.util.ArrayList
                r7 = 10
                int r7 = kotlin.collections.s.u(r5, r7)
                r14.<init>(r7)
                java.util.Iterator r5 = r5.iterator()
            L_0x0128:
                boolean r7 = r5.hasNext()
                if (r7 == 0) goto L_0x0152
                java.lang.Object r7 = r5.next()
                r8 = r7
                com.sumsub.sns.core.data.model.Document r8 = (com.sumsub.sns.core.data.model.Document) r8
                com.sumsub.sns.core.data.source.dynamic.b$c r7 = r6.getStrings()
                com.sumsub.sns.core.data.model.ApplicantStatus r9 = com.sumsub.sns.core.data.model.ApplicantStatus.None
                r10 = 0
                r12 = 0
                r13 = 40
                r16 = 0
                r11 = r15
                r19 = r5
                r5 = r14
                r14 = r16
                com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r7 = com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(r7, r8, r9, r10, r11, r12, r13, r14)
                r5.add(r7)
                r14 = r5
                r5 = r19
                goto L_0x0128
            L_0x0152:
                r5 = r14
                com.sumsub.sns.presentation.screen.verification.b r6 = r0.f36125g
                r0.f36119a = r4
                r0.f36120b = r3
                r0.f36121c = r2
                r0.f36122d = r5
                r7 = 7
                r0.f36123e = r7
                java.lang.String r7 = "sns_status_INITIAL_action_continue"
                java.lang.Object r6 = r6.getString(r7, r0)
                if (r6 != r1) goto L_0x0169
                return r1
            L_0x0169:
                r10 = r2
                r9 = r3
                r8 = r4
                r11 = r5
            L_0x016d:
                r12 = r6
                java.lang.CharSequence r12 = (java.lang.CharSequence) r12
                com.sumsub.sns.presentation.screen.verification.d$b r2 = new com.sumsub.sns.presentation.screen.verification.d$b
                r7 = r2
                r7.<init>(r8, r9, r10, r11, r12)
            L_0x0176:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel", f = "SNSApplicantStatusViewModel.kt", l = {189, 190, 193, 200, 204, 213, 217, 221, 225, 226, 227, 265, 290, 291, 292, 300, 301, 302}, m = "showReviewedStatus")
    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f36126a;

        /* renamed from: b  reason: collision with root package name */
        Object f36127b;

        /* renamed from: c  reason: collision with root package name */
        Object f36128c;

        /* renamed from: d  reason: collision with root package name */
        Object f36129d;

        /* renamed from: e  reason: collision with root package name */
        Object f36130e;

        /* renamed from: f  reason: collision with root package name */
        Object f36131f;

        /* renamed from: g  reason: collision with root package name */
        Object f36132g;

        /* renamed from: h  reason: collision with root package name */
        Object f36133h;

        /* renamed from: i  reason: collision with root package name */
        /* synthetic */ Object f36134i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ b f36135j;

        /* renamed from: k  reason: collision with root package name */
        int f36136k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(b bVar, kotlin.coroutines.d<? super l> dVar) {
            super(dVar);
            this.f36135j = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36134i = obj;
            this.f36136k |= Integer.MIN_VALUE;
            return this.f36135j.b((DocumentItemsParams) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel$showReviewedStatus$2", f = "SNSApplicantStatusViewModel.kt", l = {}, m = "invokeSuspend")
    static final class m extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f36137a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f36138b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(d dVar, kotlin.coroutines.d<? super m> dVar2) {
            super(2, dVar2);
            this.f36138b = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((m) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new m(this.f36138b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f36137a == 0) {
                u.b(obj);
                return this.f36138b;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel$showReviewingStatus$1", f = "SNSApplicantStatusViewModel.kt", l = {406, 409, 410, 411}, m = "invokeSuspend")
    static final class n extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f36139a;

        /* renamed from: b  reason: collision with root package name */
        Object f36140b;

        /* renamed from: c  reason: collision with root package name */
        int f36141c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ DocumentItemsParams f36142d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f36143e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(DocumentItemsParams documentItemsParams, b bVar, kotlin.coroutines.d<? super n> dVar) {
            super(2, dVar);
            this.f36142d = documentItemsParams;
            this.f36143e = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((n) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new n(this.f36142d, this.f36143e, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x008e A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x00a1 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x00a2  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00d2 A[LOOP:0: B:31:0x00cc->B:33:0x00d2, LOOP_END] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
            /*
                r16 = this;
                r0 = r16
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f36141c
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L_0x0045
                if (r2 == r6) goto L_0x003f
                if (r2 == r5) goto L_0x0039
                if (r2 == r4) goto L_0x002f
                if (r2 != r3) goto L_0x0027
                java.lang.Object r1 = r0.f36140b
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r0.f36139a
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                sk.u.b(r17)
                r3 = r17
                r6 = r1
                r5 = r2
                goto L_0x00a4
            L_0x0027:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x002f:
                java.lang.Object r2 = r0.f36139a
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                sk.u.b(r17)
                r4 = r17
                goto L_0x008f
            L_0x0039:
                sk.u.b(r17)
                r2 = r17
                goto L_0x007e
            L_0x003f:
                sk.u.b(r17)
                r2 = r17
                goto L_0x006d
            L_0x0045:
                sk.u.b(r17)
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r2 = r0.f36142d
                com.sumsub.sns.core.data.model.g r2 = r2.getApplicant()
                boolean r2 = r2.y()
                if (r2 == 0) goto L_0x0071
                com.sumsub.sns.presentation.screen.verification.b r2 = r0.f36143e
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r7 = r0.f36142d
                boolean r2 = r2.a((com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r7)
                if (r2 == 0) goto L_0x0071
                com.sumsub.sns.presentation.screen.verification.b r2 = r0.f36143e
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r3 = r0.f36142d
                com.sumsub.sns.core.data.model.ApplicantStatus r4 = com.sumsub.sns.core.data.model.ApplicantStatus.None
                r0.f36141c = r6
                java.lang.Object r2 = r2.a((com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r3, (com.sumsub.sns.core.data.model.ApplicantStatus) r4, (kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.verification.d.e>) r0)
                if (r2 != r1) goto L_0x006d
                return r1
            L_0x006d:
                com.sumsub.sns.presentation.screen.verification.d r2 = (com.sumsub.sns.presentation.screen.verification.d) r2
                goto L_0x00f6
            L_0x0071:
                com.sumsub.sns.presentation.screen.verification.b r2 = r0.f36143e
                r0.f36141c = r5
                java.lang.String r5 = "sns_status_PENDING_title"
                java.lang.Object r2 = r2.getString(r5, r0)
                if (r2 != r1) goto L_0x007e
                return r1
            L_0x007e:
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                com.sumsub.sns.presentation.screen.verification.b r5 = r0.f36143e
                r0.f36139a = r2
                r0.f36141c = r4
                java.lang.String r4 = "sns_status_PENDING_subtitle"
                java.lang.Object r4 = r5.getString(r4, r0)
                if (r4 != r1) goto L_0x008f
                return r1
            L_0x008f:
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                com.sumsub.sns.presentation.screen.verification.b r5 = r0.f36143e
                r0.f36139a = r2
                r0.f36140b = r4
                r0.f36141c = r3
                java.lang.String r3 = "sns_status_PENDING_footerHtml"
                java.lang.Object r3 = r5.getString(r3, r0)
                if (r3 != r1) goto L_0x00a2
                return r1
            L_0x00a2:
                r5 = r2
                r6 = r4
            L_0x00a4:
                r7 = r3
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                com.sumsub.sns.presentation.screen.verification.b r1 = r0.f36143e
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r2 = r0.f36142d
                java.util.List r2 = r2.getDocuments()
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r3 = r0.f36142d
                com.sumsub.sns.core.data.model.g r3 = r3.getApplicant()
                java.util.List r1 = r1.a((java.util.List<com.sumsub.sns.core.data.model.Document>) r2, (com.sumsub.sns.core.data.model.g) r3)
                com.sumsub.sns.presentation.screen.verification.b r2 = r0.f36143e
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r3 = r0.f36142d
                java.util.ArrayList r4 = new java.util.ArrayList
                r8 = 10
                int r8 = kotlin.collections.s.u(r1, r8)
                r4.<init>(r8)
                java.util.Iterator r1 = r1.iterator()
            L_0x00cc:
                boolean r8 = r1.hasNext()
                if (r8 == 0) goto L_0x00ed
                java.lang.Object r8 = r1.next()
                r9 = r8
                com.sumsub.sns.core.data.model.Document r9 = (com.sumsub.sns.core.data.model.Document) r9
                com.sumsub.sns.core.data.source.dynamic.b$c r8 = r2.getStrings()
                com.sumsub.sns.core.data.model.ApplicantStatus r10 = com.sumsub.sns.core.data.model.ApplicantStatus.Reviewing
                r11 = 0
                r13 = 0
                r14 = 40
                r15 = 0
                r12 = r3
                com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r8 = com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(r8, r9, r10, r11, r12, r13, r14, r15)
                r4.add(r8)
                goto L_0x00cc
            L_0x00ed:
                com.sumsub.sns.presentation.screen.verification.d$b r2 = new com.sumsub.sns.presentation.screen.verification.d$b
                r9 = 0
                r1 = r4
                r4 = r2
                r8 = r1
                r4.<init>(r5, r6, r7, r8, r9)
            L_0x00f6:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.n.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/verification/d;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel$showSubmittingStatus$1", f = "SNSApplicantStatusViewModel.kt", l = {426, 429, 430, 431, 435}, m = "invokeSuspend")
    static final class o extends kotlin.coroutines.jvm.internal.l implements Function2<d, kotlin.coroutines.d<? super d>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f36144a;

        /* renamed from: b  reason: collision with root package name */
        Object f36145b;

        /* renamed from: c  reason: collision with root package name */
        Object f36146c;

        /* renamed from: d  reason: collision with root package name */
        Object f36147d;

        /* renamed from: e  reason: collision with root package name */
        int f36148e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ DocumentItemsParams f36149f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ b f36150g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(DocumentItemsParams documentItemsParams, b bVar, kotlin.coroutines.d<? super o> dVar) {
            super(2, dVar);
            this.f36149f = documentItemsParams;
            this.f36150g = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull d dVar, kotlin.coroutines.d<? super d> dVar2) {
            return ((o) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new o(this.f36149f, this.f36150g, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x00a1 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x00b4 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x00b5  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00e7 A[LOOP:0: B:31:0x00e1->B:33:0x00e7, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x0124 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x0125  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
            /*
                r19 = this;
                r0 = r19
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f36148e
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 1
                if (r2 == 0) goto L_0x0062
                if (r2 == r7) goto L_0x005c
                if (r2 == r6) goto L_0x0056
                if (r2 == r5) goto L_0x004c
                if (r2 == r4) goto L_0x003c
                if (r2 != r3) goto L_0x0034
                java.lang.Object r1 = r0.f36147d
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r2 = r0.f36146c
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r0.f36145b
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                java.lang.Object r4 = r0.f36144a
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                sk.u.b(r20)
                r6 = r20
                r11 = r1
                r10 = r2
                r9 = r3
                r8 = r4
                goto L_0x0129
            L_0x0034:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x003c:
                java.lang.Object r2 = r0.f36145b
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r4 = r0.f36144a
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                sk.u.b(r20)
                r5 = r4
                r4 = r20
                goto L_0x00ba
            L_0x004c:
                java.lang.Object r2 = r0.f36144a
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                sk.u.b(r20)
                r5 = r20
                goto L_0x00a2
            L_0x0056:
                sk.u.b(r20)
                r2 = r20
                goto L_0x0091
            L_0x005c:
                sk.u.b(r20)
                r2 = r20
                goto L_0x0080
            L_0x0062:
                sk.u.b(r20)
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r2 = r0.f36149f
                com.sumsub.sns.core.data.model.g r2 = r2.getApplicant()
                boolean r2 = r2.y()
                if (r2 == 0) goto L_0x0084
                com.sumsub.sns.presentation.screen.verification.b r2 = r0.f36150g
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r3 = r0.f36149f
                com.sumsub.sns.core.data.model.ApplicantStatus r4 = com.sumsub.sns.core.data.model.ApplicantStatus.Submitting
                r0.f36148e = r7
                java.lang.Object r2 = r2.a((com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r3, (com.sumsub.sns.core.data.model.ApplicantStatus) r4, (kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.verification.d.e>) r0)
                if (r2 != r1) goto L_0x0080
                return r1
            L_0x0080:
                com.sumsub.sns.presentation.screen.verification.d r2 = (com.sumsub.sns.presentation.screen.verification.d) r2
                goto L_0x0132
            L_0x0084:
                com.sumsub.sns.presentation.screen.verification.b r2 = r0.f36150g
                r0.f36148e = r6
                java.lang.String r6 = "sns_status_INCOMPLETE_title"
                java.lang.Object r2 = r2.getString(r6, r0)
                if (r2 != r1) goto L_0x0091
                return r1
            L_0x0091:
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                com.sumsub.sns.presentation.screen.verification.b r6 = r0.f36150g
                r0.f36144a = r2
                r0.f36148e = r5
                java.lang.String r5 = "sns_status_INCOMPLETE_subtitle"
                java.lang.Object r5 = r6.getString(r5, r0)
                if (r5 != r1) goto L_0x00a2
                return r1
            L_0x00a2:
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                com.sumsub.sns.presentation.screen.verification.b r6 = r0.f36150g
                r0.f36144a = r2
                r0.f36145b = r5
                r0.f36148e = r4
                java.lang.String r4 = "sns_status_INCOMPLETE_footerHtml"
                java.lang.Object r4 = r6.getString(r4, r0)
                if (r4 != r1) goto L_0x00b5
                return r1
            L_0x00b5:
                r18 = r5
                r5 = r2
                r2 = r18
            L_0x00ba:
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                com.sumsub.sns.presentation.screen.verification.b r6 = r0.f36150g
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r7 = r0.f36149f
                java.util.List r7 = r7.getDocuments()
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r8 = r0.f36149f
                com.sumsub.sns.core.data.model.g r8 = r8.getApplicant()
                java.util.List r6 = r6.a((java.util.List<com.sumsub.sns.core.data.model.Document>) r7, (com.sumsub.sns.core.data.model.g) r8)
                com.sumsub.sns.presentation.screen.verification.b r7 = r0.f36150g
                com.sumsub.sns.core.presentation.helper.DocumentItemsParams r15 = r0.f36149f
                java.util.ArrayList r14 = new java.util.ArrayList
                r8 = 10
                int r8 = kotlin.collections.s.u(r6, r8)
                r14.<init>(r8)
                java.util.Iterator r6 = r6.iterator()
            L_0x00e1:
                boolean r8 = r6.hasNext()
                if (r8 == 0) goto L_0x010e
                java.lang.Object r8 = r6.next()
                r9 = r8
                com.sumsub.sns.core.data.model.Document r9 = (com.sumsub.sns.core.data.model.Document) r9
                com.sumsub.sns.core.data.source.dynamic.b$c r8 = r7.getStrings()
                com.sumsub.sns.core.data.model.ApplicantStatus r10 = com.sumsub.sns.core.data.model.ApplicantStatus.Submitting
                r11 = 0
                r13 = 0
                r16 = 40
                r17 = 0
                r12 = r15
                r3 = r14
                r14 = r16
                r16 = r15
                r15 = r17
                com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r8 = com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(r8, r9, r10, r11, r12, r13, r14, r15)
                r3.add(r8)
                r14 = r3
                r15 = r16
                r3 = 5
                goto L_0x00e1
            L_0x010e:
                r3 = r14
                com.sumsub.sns.presentation.screen.verification.b r6 = r0.f36150g
                r0.f36144a = r5
                r0.f36145b = r2
                r0.f36146c = r4
                r0.f36147d = r3
                r7 = 5
                r0.f36148e = r7
                java.lang.String r7 = "sns_status_INITIAL_action_continue"
                java.lang.Object r6 = r6.getString(r7, r0)
                if (r6 != r1) goto L_0x0125
                return r1
            L_0x0125:
                r9 = r2
                r11 = r3
                r10 = r4
                r8 = r5
            L_0x0129:
                r12 = r6
                java.lang.CharSequence r12 = (java.lang.CharSequence) r12
                com.sumsub.sns.presentation.screen.verification.d$b r2 = new com.sumsub.sns.presentation.screen.verification.d$b
                r7 = r2
                r7.<init>(r8, r9, r10, r11, r12)
            L_0x0132:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.verification.SNSApplicantStatusViewModel", f = "SNSApplicantStatusViewModel.kt", l = {467, 468}, m = "skipAgreementSigning")
    static final class p extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f36151a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f36152b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f36153c;

        /* renamed from: d  reason: collision with root package name */
        int f36154d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(b bVar, kotlin.coroutines.d<? super p> dVar) {
            super(dVar);
            this.f36153c = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36152b = obj;
            this.f36154d |= Integer.MIN_VALUE;
            return this.f36153c.a((kotlin.coroutines.d<? super Boolean>) this);
        }
    }

    public b(@NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.domain.o oVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull com.sumsub.sns.core.data.source.extensions.a aVar2) {
        super(aVar, bVar);
        this.f36078a = aVar;
        this.f36079b = oVar;
        this.f36080c = bVar;
        this.f36081d = aVar2;
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new i(this, (kotlin.coroutines.d<? super i>) null), 3, (Object) null);
    }

    private final void c(DocumentItemsParams documentItemsParams) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.c(aVar, a10, "ShowSubmittingStatus " + documentItemsParams, (Throwable) null, 4, (Object) null);
        showProgress(false);
        SNSViewModel.updateState$default(this, false, new o(documentItemsParams, this, (kotlin.coroutines.d<? super o>) null), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x02cc, code lost:
        r1 = r1.H().o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02d4, code lost:
        if (r1 == null) goto L_0x02f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x02d6, code lost:
        r1 = r1.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x02da, code lost:
        if (r1 == null) goto L_0x02f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x02e0, code lost:
        if (r1.length() != 0) goto L_0x02e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x02e2, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x02e4, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x02e6, code lost:
        if ((!r6) == false) goto L_0x02e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x02e9, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x02ea, code lost:
        if (r1 == null) goto L_0x02f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x02ec, code lost:
        r1 = r5.f36081d.a(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x02f2, code lost:
        if (r1 == null) goto L_0x02f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x02f5, code lost:
        r3.f36126a = r5;
        r3.f36127b = r2;
        r3.f36136k = 7;
        r1 = r5.getString("sns_status_REJECT_subtitle", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0300, code lost:
        if (r1 != r4) goto L_0x0303;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0302, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0303, code lost:
        r27 = r2;
        r2 = r1;
        r1 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0308, code lost:
        r2 = (java.lang.String) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x030a, code lost:
        if (r2 == null) goto L_0x0318;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x030c, code lost:
        r27 = r5.f36081d.a(r2);
        r2 = r1;
        r1 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0318, code lost:
        r2 = r1;
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x031a, code lost:
        r7 = new com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem(r2, r1, com.sumsub.sns.core.widget.SNSStepState.REJECTED);
        r3.f36126a = r5;
        r3.f36127b = r7;
        r3.f36136k = 8;
        r2 = r5.getString("sns_status_REJECT_footerHtml", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x032d, code lost:
        if (r2 != r4) goto L_0x0330;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x032f, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0330, code lost:
        r3 = r5;
        r1 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0332, code lost:
        r4 = new com.sumsub.sns.presentation.screen.verification.d.C0635d(r1, (java.lang.CharSequence) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x034d, code lost:
        r2 = (java.lang.CharSequence) r2;
        r3.f36126a = r8;
        r3.f36127b = r1;
        r3.f36128c = r5;
        r3.f36129d = r2;
        r3.f36136k = 10;
        r6 = r8.getString("sns_status_REJECT_subtitle", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x035d, code lost:
        if (r6 != r4) goto L_0x0360;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x035f, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0360, code lost:
        r7 = r1;
        r1 = r2;
        r2 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0363, code lost:
        r2 = (java.lang.CharSequence) r2;
        r3.f36126a = r8;
        r3.f36127b = r7;
        r3.f36128c = r5;
        r3.f36129d = r1;
        r3.f36130e = r2;
        r3.f36136k = 11;
        r6 = r8.getString("sns_status_REJECT_footerHtml", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0377, code lost:
        if (r6 != r4) goto L_0x037a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0379, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x037a, code lost:
        r17 = r1;
        r18 = r2;
        r10 = r5;
        r2 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0380, code lost:
        r16 = new com.sumsub.sns.presentation.screen.verification.d.b(r17, r18, (java.lang.CharSequence) r2, kotlin.collections.r.j(), (java.lang.CharSequence) null);
        r1 = r8.a(r7.getDocuments(), r10);
        r2 = new java.util.ArrayList(kotlin.collections.s.u(r1, 10));
        r1 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x03aa, code lost:
        if (r1.hasNext() == false) goto L_0x03cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x03ac, code lost:
        r2.add(com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(r8.getStrings(), (com.sumsub.sns.core.data.model.Document) r1.next(), com.sumsub.sns.core.data.model.ApplicantStatus.Reviewed, true, r7, (java.lang.String) null, 32, (java.lang.Object) null));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x03cc, code lost:
        r1 = new java.util.ArrayList();
        r6 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x03d9, code lost:
        if (r6.hasNext() == false) goto L_0x0417;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x03db, code lost:
        r7 = r6.next();
        r9 = (com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x03ea, code lost:
        if (r10.G().k() == false) goto L_0x0410;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x03ec, code lost:
        r12 = r10.G().j();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x03f4, code lost:
        if (r12 == null) goto L_0x040b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x03f6, code lost:
        r9 = r12.contains(r9.getTypeInfo().getDocument().getType().c());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x040b, code lost:
        r9 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x040c, code lost:
        if (r9 != false) goto L_0x0410;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x040e, code lost:
        r9 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0410, code lost:
        r9 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0411, code lost:
        if (r9 == false) goto L_0x03d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0413, code lost:
        r1.add(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x041c, code lost:
        if ((!r1.isEmpty()) == false) goto L_0x04ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0422, code lost:
        if (r1.isEmpty() == false) goto L_0x0425;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0425, code lost:
        r6 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x042d, code lost:
        if (r6.hasNext() == false) goto L_0x0446;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0442, code lost:
        if ((!((com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r6.next()).getTypeInfo().getDocument().isApproved()) == false) goto L_0x0429;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x0444, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x0446, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0447, code lost:
        if (r6 == false) goto L_0x04ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x044d, code lost:
        if (r1.isEmpty() == false) goto L_0x0450;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x0450, code lost:
        r6 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x0458, code lost:
        if (r6.hasNext() == false) goto L_0x046f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x0466, code lost:
        if (((com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r6.next()).getState() != com.sumsub.sns.core.widget.SNSStepState.REJECTED) goto L_0x046a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x0468, code lost:
        r7 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x046a, code lost:
        r7 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x046b, code lost:
        if (r7 != false) goto L_0x0454;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x046d, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x046f, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x0470, code lost:
        if (r6 == false) goto L_0x04ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x0476, code lost:
        if (r1.isEmpty() == false) goto L_0x0479;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x0479, code lost:
        r6 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x0481, code lost:
        if (r6.hasNext() == false) goto L_0x04c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x0483, code lost:
        r7 = (com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r6.next();
        r9 = r7.getTypeInfo().getDocument().getReview();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x0495, code lost:
        if (r9 == null) goto L_0x049c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x0497, code lost:
        r9 = r9.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x049c, code lost:
        r9 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x049d, code lost:
        if (r9 == null) goto L_0x04a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x04a3, code lost:
        if (r9.length() != 0) goto L_0x04a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x04a6, code lost:
        r9 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x04a8, code lost:
        r9 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x04a9, code lost:
        if (r9 != false) goto L_0x04c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x04bb, code lost:
        if (r7.getTypeInfo().getDocument().getType().d() == false) goto L_0x04be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x04be, code lost:
        r7 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x04c0, code lost:
        r7 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x04c1, code lost:
        if (r7 != false) goto L_0x047d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x04c3, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x04c5, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x04c6, code lost:
        if (r6 == false) goto L_0x04ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x04c8, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x04ca, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x04cb, code lost:
        if (r6 == false) goto L_0x04ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x04ce, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x04cf, code lost:
        if (r1 == null) goto L_0x0549;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x04d1, code lost:
        r6 = new java.util.ArrayList();
        r7 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x04de, code lost:
        if (r7.hasNext() == false) goto L_0x04f2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x04e0, code lost:
        r9 = r7.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x04ec, code lost:
        if ((!r1.contains((com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r9)) == false) goto L_0x04da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x04ee, code lost:
        r6.add(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x04f2, code lost:
        r6 = kotlin.collections.z.V0(r6);
        r7 = new java.util.ArrayList(kotlin.collections.s.u(r1, 10));
        r1 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:0x0507, code lost:
        if (r1.hasNext() == false) goto L_0x051b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x0509, code lost:
        r7.add(((com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r1.next()).getTypeInfo().getDocument());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x051b, code lost:
        r3.f36126a = r8;
        r3.f36127b = r10;
        r3.f36128c = r16;
        r3.f36129d = r16;
        r3.f36130e = r6;
        r3.f36131f = r16;
        r3.f36132g = r6;
        r3.f36133h = r2;
        r3.f36136k = 12;
        r1 = r8.a((java.util.List<com.sumsub.sns.core.data.model.Document>) r7, (kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem>) r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x0533, code lost:
        if (r1 != r4) goto L_0x0536;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x0535, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x0536, code lost:
        r9 = r16;
        r4 = r6;
        r7 = r4;
        r3 = r8;
        r8 = r9;
        r27 = r2;
        r2 = r1;
        r1 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x0540, code lost:
        r4.add(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x0543, code lost:
        if (r7 == null) goto L_0x0547;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x0545, code lost:
        r4 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x0547, code lost:
        r2 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x0549, code lost:
        r9 = r16;
        r3 = r8;
        r8 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x054c, code lost:
        r7 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x054e, code lost:
        r5.a(r7);
        r1 = r10.H().o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x0559, code lost:
        if (r1 == null) goto L_0x06da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x055b, code lost:
        r1 = r1.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x055f, code lost:
        if (r1 == null) goto L_0x06da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x0561, code lost:
        r2 = kotlin.collections.z.V0(r8.b());
        r2.add(0, new com.sumsub.sns.core.presentation.base.adapter.SNSDocumentsModeratorCommentViewItem(r1));
        r1 = kotlin.Unit.f39065a;
        r8.a(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x05ae, code lost:
        r6 = (java.lang.CharSequence) r6;
        r3.f36126a = r10;
        r3.f36127b = r1;
        r3.f36128c = r5;
        r3.f36129d = r2;
        r3.f36130e = r6;
        r3.f36136k = 14;
        r8 = r10.getString("sns_status_APPROVED_subtitle", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x05c2, code lost:
        if (r8 != r4) goto L_0x05c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x05c4, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x05c5, code lost:
        r9 = r1;
        r1 = r6;
        r27 = r5;
        r5 = r2;
        r2 = r8;
        r8 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x05cd, code lost:
        r2 = (java.lang.CharSequence) r2;
        r3.f36126a = r10;
        r3.f36127b = r9;
        r3.f36128c = r8;
        r3.f36129d = r5;
        r3.f36130e = r1;
        r3.f36131f = r2;
        r3.f36136k = 15;
        r3 = r10.getString("sns_status_APPROVED_footerHtml", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x05e3, code lost:
        if (r3 != r4) goto L_0x05e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x05e5, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x05e6, code lost:
        r4 = r1;
        r7 = r5;
        r27 = r3;
        r3 = r2;
        r2 = r27;
        r28 = r9;
        r9 = r8;
        r8 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x05f2, code lost:
        r1 = new com.sumsub.sns.presentation.screen.verification.d.b(r4, r3, (java.lang.CharSequence) r2, kotlin.collections.r.j(), (java.lang.CharSequence) null);
        r2 = r7;
        r1 = r8;
        r5 = r9;
        r3 = r10;
        r4 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x0641, code lost:
        r6 = (java.lang.CharSequence) r6;
        r3.f36126a = r8;
        r3.f36127b = r1;
        r3.f36128c = r5;
        r3.f36129d = r2;
        r3.f36130e = r6;
        r3.f36136k = 17;
        r7 = r8.getString("sns_status_REJECT_subtitle", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:273:0x0655, code lost:
        if (r7 != r4) goto L_0x0658;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x0657, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:275:0x0658, code lost:
        r27 = r6;
        r6 = r1;
        r1 = r27;
        r28 = r5;
        r5 = r2;
        r2 = r7;
        r7 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:0x0663, code lost:
        r2 = (java.lang.CharSequence) r2;
        r3.f36126a = r8;
        r3.f36127b = r6;
        r3.f36128c = r7;
        r3.f36129d = r5;
        r3.f36130e = r1;
        r3.f36131f = r2;
        r3.f36136k = 18;
        r3 = r8.getString("sns_status_REJECT_footerHtml", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:0x0679, code lost:
        if (r3 != r4) goto L_0x067c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x067b, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x067c, code lost:
        r17 = r1;
        r18 = r2;
        r2 = r3;
        r3 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x0682, code lost:
        r4 = new com.sumsub.sns.presentation.screen.verification.d.b(r17, r18, (java.lang.CharSequence) r2, kotlin.collections.r.j(), (java.lang.CharSequence) null);
        r2 = r5;
        r1 = r6;
        r5 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:282:0x06a0, code lost:
        r2 = r3.a(r2, r5);
        r5 = new java.util.ArrayList(kotlin.collections.s.u(r2, 10));
        r2 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x06b5, code lost:
        if (r2.hasNext() == false) goto L_0x06d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x06b7, code lost:
        r5.add(com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(r3.getStrings(), (com.sumsub.sns.core.data.model.Document) r2.next(), com.sumsub.sns.core.data.model.ApplicantStatus.Reviewed, false, r1, (java.lang.String) null, 40, (java.lang.Object) null));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x06d7, code lost:
        r4.a(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x06dc, code lost:
        if ((r4 instanceof com.sumsub.sns.presentation.screen.verification.d.C0635d) == false) goto L_0x0737;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:289:0x06de, code lost:
        r1 = r4.b();
        r2 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x06ef, code lost:
        if (r1.hasNext() == false) goto L_0x06fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:292:0x06f1, code lost:
        r5 = r1.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x06f7, code lost:
        if ((r5 instanceof com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem) == false) goto L_0x06eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x06f9, code lost:
        r2.add(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:295:0x06fd, code lost:
        r1 = (com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem) kotlin.collections.z.j0(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:296:0x0703, code lost:
        if (r1 == null) goto L_0x070a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x0705, code lost:
        r1 = r1.getState();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x070a, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x070b, code lost:
        r2 = com.sumsub.sns.core.common.b0.f33428a.getAutoCloseOnApproveTimeout();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x0711, code lost:
        if (r2 == null) goto L_0x0718;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x0713, code lost:
        r6 = r2.intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x0718, code lost:
        r6 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x071b, code lost:
        if (r1 != com.sumsub.sns.core.widget.SNSStepState.APPROVED) goto L_0x0737;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x071d, code lost:
        if (r6 <= 0) goto L_0x0737;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x071f, code lost:
        com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r3, new com.sumsub.sns.core.common.o.d((com.sumsub.sns.core.data.model.SNSCompletionResult) null, 1, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, kotlin.coroutines.jvm.internal.b.d(java.util.concurrent.TimeUnit.SECONDS.toMillis((long) r6)), 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x0737, code lost:
        com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r3, false, new com.sumsub.sns.presentation.screen.verification.b.m(r4, (kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.verification.b.m>) null), 1, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x0742, code lost:
        return kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x01dd, code lost:
        r2 = (java.lang.String) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x01df, code lost:
        if (r2 == null) goto L_0x01e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x01e1, code lost:
        r2 = r1.f36081d.a(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x01e8, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x01e9, code lost:
        r3.f36126a = r1;
        r3.f36127b = r2;
        r3.f36136k = 2;
        r5 = r1.getString("sns_status_APPROVED_subtitle", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x01f4, code lost:
        if (r5 != r4) goto L_0x01f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01f6, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01f7, code lost:
        r27 = r5;
        r5 = r1;
        r1 = r2;
        r2 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01fd, code lost:
        r2 = (java.lang.String) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01ff, code lost:
        if (r2 == null) goto L_0x0208;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0201, code lost:
        r2 = r5.f36081d.a(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0208, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0209, code lost:
        r9 = new com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem(r1, r2, com.sumsub.sns.core.widget.SNSStepState.APPROVED);
        r3.f36126a = r5;
        r3.f36127b = r9;
        r3.f36136k = 3;
        r2 = r5.getString("sns_status_APPROVED_footerHtml", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x021a, code lost:
        if (r2 != r4) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x021c, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x021d, code lost:
        r3 = r5;
        r1 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x021f, code lost:
        r4 = new com.sumsub.sns.presentation.screen.verification.d.C0635d(r1, (java.lang.CharSequence) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0240, code lost:
        r2 = (java.lang.String) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0242, code lost:
        if (r2 == null) goto L_0x024b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0244, code lost:
        r2 = r5.f36081d.a(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x024b, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x024c, code lost:
        r1 = r1.H().o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0254, code lost:
        if (r1 == null) goto L_0x0263;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0256, code lost:
        r1 = r1.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x025a, code lost:
        if (r1 == null) goto L_0x0263;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x025c, code lost:
        r1 = r5.f36081d.a(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0263, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0264, code lost:
        r8 = new com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem(r2, r1, com.sumsub.sns.core.widget.SNSStepState.REJECTED);
        r3.f36126a = r5;
        r3.f36127b = r8;
        r3.f36136k = 5;
        r2 = r5.getString("sns_status_FINAL_REJECT_footerHtml", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0278, code lost:
        if (r2 != r4) goto L_0x027b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x027a, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x027b, code lost:
        r3 = r5;
        r1 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x027d, code lost:
        r4 = new com.sumsub.sns.presentation.screen.verification.d.C0635d(r1, (java.lang.CharSequence) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x02c0, code lost:
        r2 = (java.lang.String) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x02c2, code lost:
        if (r2 == null) goto L_0x02cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x02c4, code lost:
        r2 = r5.f36081d.a(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02cb, code lost:
        r2 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0170  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x01a4  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x01b0  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.sumsub.sns.core.presentation.helper.DocumentItemsParams r30, kotlin.coroutines.d<? super kotlin.Unit> r31) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            boolean r3 = r2 instanceof com.sumsub.sns.presentation.screen.verification.b.l
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.sumsub.sns.presentation.screen.verification.b$l r3 = (com.sumsub.sns.presentation.screen.verification.b.l) r3
            int r4 = r3.f36136k
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f36136k = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.sns.presentation.screen.verification.b$l r3 = new com.sumsub.sns.presentation.screen.verification.b$l
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f36134i
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f36136k
            r6 = 3
            java.lang.String r7 = "sns_status_APPROVED_footerHtml"
            java.lang.String r8 = "sns_status_APPROVED_subtitle"
            java.lang.String r9 = "sns_status_REJECT_footerHtml"
            java.lang.String r10 = "sns_status_REJECT_subtitle"
            r11 = 10
            r13 = 0
            r14 = 1
            switch(r5) {
                case 0: goto L_0x01b8;
                case 1: goto L_0x01b0;
                case 2: goto L_0x01a4;
                case 3: goto L_0x0197;
                case 4: goto L_0x018a;
                case 5: goto L_0x017d;
                case 6: goto L_0x0170;
                case 7: goto L_0x0163;
                case 8: goto L_0x0156;
                case 9: goto L_0x013f;
                case 10: goto L_0x012a;
                case 11: goto L_0x010a;
                case 12: goto L_0x00e5;
                case 13: goto L_0x00cd;
                case 14: goto L_0x00b4;
                case 15: goto L_0x0093;
                case 16: goto L_0x007b;
                case 17: goto L_0x0060;
                case 18: goto L_0x003e;
                default: goto L_0x0036;
            }
        L_0x0036:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x003e:
            java.lang.Object r1 = r3.f36131f
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r4 = r3.f36130e
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.Object r5 = r3.f36129d
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r7 = r3.f36128c
            com.sumsub.sns.core.data.model.g r7 = (com.sumsub.sns.core.data.model.g) r7
            java.lang.Object r8 = r3.f36127b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r8 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r8
            java.lang.Object r3 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r3 = (com.sumsub.sns.presentation.screen.verification.b) r3
            sk.u.b(r2)
            r18 = r1
            r17 = r4
            r6 = r8
            goto L_0x0682
        L_0x0060:
            java.lang.Object r1 = r3.f36130e
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r5 = r3.f36129d
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r7 = r3.f36128c
            com.sumsub.sns.core.data.model.g r7 = (com.sumsub.sns.core.data.model.g) r7
            java.lang.Object r8 = r3.f36127b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r8 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r8
            java.lang.Object r10 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r10 = (com.sumsub.sns.presentation.screen.verification.b) r10
            sk.u.b(r2)
            r6 = r8
            r8 = r10
            goto L_0x0663
        L_0x007b:
            java.lang.Object r1 = r3.f36129d
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r5 = r3.f36128c
            com.sumsub.sns.core.data.model.g r5 = (com.sumsub.sns.core.data.model.g) r5
            java.lang.Object r7 = r3.f36127b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r7 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r7
            java.lang.Object r8 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r8 = (com.sumsub.sns.presentation.screen.verification.b) r8
            sk.u.b(r2)
            r6 = r2
            r2 = r1
            r1 = r7
            goto L_0x0641
        L_0x0093:
            java.lang.Object r1 = r3.f36131f
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r4 = r3.f36130e
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.Object r5 = r3.f36129d
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r7 = r3.f36128c
            com.sumsub.sns.core.data.model.g r7 = (com.sumsub.sns.core.data.model.g) r7
            java.lang.Object r8 = r3.f36127b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r8 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r8
            java.lang.Object r3 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r3 = (com.sumsub.sns.presentation.screen.verification.b) r3
            sk.u.b(r2)
            r10 = r3
            r9 = r7
            r3 = r1
            r7 = r5
            goto L_0x05f2
        L_0x00b4:
            java.lang.Object r1 = r3.f36130e
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r5 = r3.f36129d
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r8 = r3.f36128c
            com.sumsub.sns.core.data.model.g r8 = (com.sumsub.sns.core.data.model.g) r8
            java.lang.Object r9 = r3.f36127b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r9 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r9
            java.lang.Object r10 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r10 = (com.sumsub.sns.presentation.screen.verification.b) r10
            sk.u.b(r2)
            goto L_0x05cd
        L_0x00cd:
            java.lang.Object r1 = r3.f36129d
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r5 = r3.f36128c
            com.sumsub.sns.core.data.model.g r5 = (com.sumsub.sns.core.data.model.g) r5
            java.lang.Object r9 = r3.f36127b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r9 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r9
            java.lang.Object r10 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r10 = (com.sumsub.sns.presentation.screen.verification.b) r10
            sk.u.b(r2)
            r6 = r2
            r2 = r1
            r1 = r9
            goto L_0x05ae
        L_0x00e5:
            java.lang.Object r1 = r3.f36133h
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r4 = r3.f36132g
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r3.f36131f
            com.sumsub.sns.presentation.screen.verification.d$b r5 = (com.sumsub.sns.presentation.screen.verification.d.b) r5
            java.lang.Object r7 = r3.f36130e
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r3.f36129d
            com.sumsub.sns.presentation.screen.verification.d$b r8 = (com.sumsub.sns.presentation.screen.verification.d.b) r8
            java.lang.Object r9 = r3.f36128c
            com.sumsub.sns.presentation.screen.verification.d$b r9 = (com.sumsub.sns.presentation.screen.verification.d.b) r9
            java.lang.Object r10 = r3.f36127b
            com.sumsub.sns.core.data.model.g r10 = (com.sumsub.sns.core.data.model.g) r10
            java.lang.Object r3 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r3 = (com.sumsub.sns.presentation.screen.verification.b) r3
            sk.u.b(r2)
            goto L_0x0540
        L_0x010a:
            java.lang.Object r1 = r3.f36130e
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r5 = r3.f36129d
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.Object r7 = r3.f36128c
            com.sumsub.sns.core.data.model.g r7 = (com.sumsub.sns.core.data.model.g) r7
            java.lang.Object r8 = r3.f36127b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r8 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r8
            java.lang.Object r9 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r9 = (com.sumsub.sns.presentation.screen.verification.b) r9
            sk.u.b(r2)
            r18 = r1
            r17 = r5
            r10 = r7
            r7 = r8
            r8 = r9
            goto L_0x0380
        L_0x012a:
            java.lang.Object r1 = r3.f36129d
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r5 = r3.f36128c
            com.sumsub.sns.core.data.model.g r5 = (com.sumsub.sns.core.data.model.g) r5
            java.lang.Object r7 = r3.f36127b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r7 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r7
            java.lang.Object r8 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r8 = (com.sumsub.sns.presentation.screen.verification.b) r8
            sk.u.b(r2)
            goto L_0x0363
        L_0x013f:
            java.lang.Object r1 = r3.f36128c
            com.sumsub.sns.core.data.model.g r1 = (com.sumsub.sns.core.data.model.g) r1
            java.lang.Object r5 = r3.f36127b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r5 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r5
            java.lang.Object r7 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r7 = (com.sumsub.sns.presentation.screen.verification.b) r7
            sk.u.b(r2)
            r8 = r7
            r27 = r5
            r5 = r1
            r1 = r27
            goto L_0x034d
        L_0x0156:
            java.lang.Object r1 = r3.f36127b
            com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem r1 = (com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem) r1
            java.lang.Object r3 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r3 = (com.sumsub.sns.presentation.screen.verification.b) r3
            sk.u.b(r2)
            goto L_0x0332
        L_0x0163:
            java.lang.Object r1 = r3.f36127b
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r5 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r5 = (com.sumsub.sns.presentation.screen.verification.b) r5
            sk.u.b(r2)
            goto L_0x0308
        L_0x0170:
            java.lang.Object r1 = r3.f36127b
            com.sumsub.sns.core.data.model.g r1 = (com.sumsub.sns.core.data.model.g) r1
            java.lang.Object r5 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r5 = (com.sumsub.sns.presentation.screen.verification.b) r5
            sk.u.b(r2)
            goto L_0x02c0
        L_0x017d:
            java.lang.Object r1 = r3.f36127b
            com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem r1 = (com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem) r1
            java.lang.Object r3 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r3 = (com.sumsub.sns.presentation.screen.verification.b) r3
            sk.u.b(r2)
            goto L_0x027d
        L_0x018a:
            java.lang.Object r1 = r3.f36127b
            com.sumsub.sns.core.data.model.g r1 = (com.sumsub.sns.core.data.model.g) r1
            java.lang.Object r5 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r5 = (com.sumsub.sns.presentation.screen.verification.b) r5
            sk.u.b(r2)
            goto L_0x0240
        L_0x0197:
            java.lang.Object r1 = r3.f36127b
            com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem r1 = (com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem) r1
            java.lang.Object r3 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r3 = (com.sumsub.sns.presentation.screen.verification.b) r3
            sk.u.b(r2)
            goto L_0x021f
        L_0x01a4:
            java.lang.Object r1 = r3.f36127b
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.Object r5 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r5 = (com.sumsub.sns.presentation.screen.verification.b) r5
            sk.u.b(r2)
            goto L_0x01fd
        L_0x01b0:
            java.lang.Object r1 = r3.f36126a
            com.sumsub.sns.presentation.screen.verification.b r1 = (com.sumsub.sns.presentation.screen.verification.b) r1
            sk.u.b(r2)
            goto L_0x01dd
        L_0x01b8:
            sk.u.b(r2)
            com.sumsub.sns.core.data.model.g r5 = r0.f36082e
            if (r5 != 0) goto L_0x01c2
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x01c2:
            java.util.List<com.sumsub.sns.core.data.model.Document> r2 = r0.f36083f
            if (r2 != 0) goto L_0x01c9
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x01c9:
            boolean r15 = r5.K()
            java.lang.String r12 = "sns_status_APPROVED_title"
            if (r15 == 0) goto L_0x0228
            r3.f36126a = r0
            r3.f36136k = r14
            java.lang.Object r2 = r0.getString(r12, r3)
            if (r2 != r4) goto L_0x01dc
            return r4
        L_0x01dc:
            r1 = r0
        L_0x01dd:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L_0x01e8
            com.sumsub.sns.core.data.source.extensions.a r5 = r1.f36081d
            android.text.Spanned r2 = r5.a(r2)
            goto L_0x01e9
        L_0x01e8:
            r2 = 0
        L_0x01e9:
            r3.f36126a = r1
            r3.f36127b = r2
            r5 = 2
            r3.f36136k = r5
            java.lang.Object r5 = r1.getString(r8, r3)
            if (r5 != r4) goto L_0x01f7
            return r4
        L_0x01f7:
            r27 = r5
            r5 = r1
            r1 = r2
            r2 = r27
        L_0x01fd:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L_0x0208
            com.sumsub.sns.core.data.source.extensions.a r8 = r5.f36081d
            android.text.Spanned r2 = r8.a(r2)
            goto L_0x0209
        L_0x0208:
            r2 = 0
        L_0x0209:
            com.sumsub.sns.core.widget.SNSStepState r8 = com.sumsub.sns.core.widget.SNSStepState.APPROVED
            com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem r9 = new com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem
            r9.<init>(r1, r2, r8)
            r3.f36126a = r5
            r3.f36127b = r9
            r3.f36136k = r6
            java.lang.Object r2 = r5.getString(r7, r3)
            if (r2 != r4) goto L_0x021d
            return r4
        L_0x021d:
            r3 = r5
            r1 = r9
        L_0x021f:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            com.sumsub.sns.presentation.screen.verification.d$d r4 = new com.sumsub.sns.presentation.screen.verification.d$d
            r4.<init>(r1, r2)
            goto L_0x06da
        L_0x0228:
            boolean r15 = r5.L()
            if (r15 == 0) goto L_0x0286
            r3.f36126a = r0
            r3.f36127b = r5
            r1 = 4
            r3.f36136k = r1
            java.lang.String r1 = "sns_status_FINAL_REJECT_subtitle"
            java.lang.Object r2 = r0.getString(r1, r3)
            if (r2 != r4) goto L_0x023e
            return r4
        L_0x023e:
            r1 = r5
            r5 = r0
        L_0x0240:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L_0x024b
            com.sumsub.sns.core.data.source.extensions.a r7 = r5.f36081d
            android.text.Spanned r2 = r7.a(r2)
            goto L_0x024c
        L_0x024b:
            r2 = 0
        L_0x024c:
            com.sumsub.sns.core.data.model.g$d r1 = r1.H()
            com.sumsub.sns.core.data.model.g$d$a r1 = r1.o()
            if (r1 == 0) goto L_0x0263
            java.lang.String r1 = r1.g()
            if (r1 == 0) goto L_0x0263
            com.sumsub.sns.core.data.source.extensions.a r7 = r5.f36081d
            android.text.Spanned r1 = r7.a(r1)
            goto L_0x0264
        L_0x0263:
            r1 = 0
        L_0x0264:
            com.sumsub.sns.core.widget.SNSStepState r7 = com.sumsub.sns.core.widget.SNSStepState.REJECTED
            com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem r8 = new com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem
            r8.<init>(r2, r1, r7)
            r3.f36126a = r5
            r3.f36127b = r8
            r1 = 5
            r3.f36136k = r1
            java.lang.String r1 = "sns_status_FINAL_REJECT_footerHtml"
            java.lang.Object r2 = r5.getString(r1, r3)
            if (r2 != r4) goto L_0x027b
            return r4
        L_0x027b:
            r3 = r5
            r1 = r8
        L_0x027d:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            com.sumsub.sns.presentation.screen.verification.d$d r4 = new com.sumsub.sns.presentation.screen.verification.d$d
            r4.<init>(r1, r2)
            goto L_0x06da
        L_0x0286:
            boolean r15 = r5.M()
            java.lang.String r6 = "sns_status_REJECT_title"
            if (r15 == 0) goto L_0x0578
            boolean r7 = r2.isEmpty()
            if (r7 == 0) goto L_0x0295
            goto L_0x02ad
        L_0x0295:
            java.util.Iterator r2 = r2.iterator()
        L_0x0299:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L_0x02ad
            java.lang.Object r7 = r2.next()
            com.sumsub.sns.core.data.model.Document r7 = (com.sumsub.sns.core.data.model.Document) r7
            boolean r7 = r7.isApproved()
            if (r7 != 0) goto L_0x0299
            r2 = 0
            goto L_0x02ae
        L_0x02ad:
            r2 = 1
        L_0x02ae:
            if (r2 == 0) goto L_0x033b
            r3.f36126a = r0
            r3.f36127b = r5
            r1 = 6
            r3.f36136k = r1
            java.lang.Object r2 = r0.getString(r6, r3)
            if (r2 != r4) goto L_0x02be
            return r4
        L_0x02be:
            r1 = r5
            r5 = r0
        L_0x02c0:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L_0x02cb
            com.sumsub.sns.core.data.source.extensions.a r6 = r5.f36081d
            android.text.Spanned r2 = r6.a(r2)
            goto L_0x02cc
        L_0x02cb:
            r2 = 0
        L_0x02cc:
            com.sumsub.sns.core.data.model.g$d r1 = r1.H()
            com.sumsub.sns.core.data.model.g$d$a r1 = r1.o()
            if (r1 == 0) goto L_0x02f5
            java.lang.String r1 = r1.g()
            if (r1 == 0) goto L_0x02f5
            int r6 = r1.length()
            if (r6 != 0) goto L_0x02e4
            r6 = 1
            goto L_0x02e5
        L_0x02e4:
            r6 = 0
        L_0x02e5:
            r6 = r6 ^ r14
            if (r6 == 0) goto L_0x02e9
            goto L_0x02ea
        L_0x02e9:
            r1 = 0
        L_0x02ea:
            if (r1 == 0) goto L_0x02f5
            com.sumsub.sns.core.data.source.extensions.a r6 = r5.f36081d
            android.text.Spanned r1 = r6.a(r1)
            if (r1 == 0) goto L_0x02f5
            goto L_0x031a
        L_0x02f5:
            r3.f36126a = r5
            r3.f36127b = r2
            r1 = 7
            r3.f36136k = r1
            java.lang.Object r1 = r5.getString(r10, r3)
            if (r1 != r4) goto L_0x0303
            return r4
        L_0x0303:
            r27 = r2
            r2 = r1
            r1 = r27
        L_0x0308:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L_0x0318
            com.sumsub.sns.core.data.source.extensions.a r6 = r5.f36081d
            android.text.Spanned r2 = r6.a(r2)
            r27 = r2
            r2 = r1
            r1 = r27
            goto L_0x031a
        L_0x0318:
            r2 = r1
            r1 = 0
        L_0x031a:
            com.sumsub.sns.core.widget.SNSStepState r6 = com.sumsub.sns.core.widget.SNSStepState.REJECTED
            com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem r7 = new com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem
            r7.<init>(r2, r1, r6)
            r3.f36126a = r5
            r3.f36127b = r7
            r1 = 8
            r3.f36136k = r1
            java.lang.Object r2 = r5.getString(r9, r3)
            if (r2 != r4) goto L_0x0330
            return r4
        L_0x0330:
            r3 = r5
            r1 = r7
        L_0x0332:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            com.sumsub.sns.presentation.screen.verification.d$d r4 = new com.sumsub.sns.presentation.screen.verification.d$d
            r4.<init>(r1, r2)
            goto L_0x06da
        L_0x033b:
            r3.f36126a = r0
            r3.f36127b = r1
            r3.f36128c = r5
            r2 = 9
            r3.f36136k = r2
            java.lang.Object r2 = r0.getString(r6, r3)
            if (r2 != r4) goto L_0x034c
            return r4
        L_0x034c:
            r8 = r0
        L_0x034d:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.f36126a = r8
            r3.f36127b = r1
            r3.f36128c = r5
            r3.f36129d = r2
            r3.f36136k = r11
            java.lang.Object r6 = r8.getString(r10, r3)
            if (r6 != r4) goto L_0x0360
            return r4
        L_0x0360:
            r7 = r1
            r1 = r2
            r2 = r6
        L_0x0363:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.f36126a = r8
            r3.f36127b = r7
            r3.f36128c = r5
            r3.f36129d = r1
            r3.f36130e = r2
            r6 = 11
            r3.f36136k = r6
            java.lang.Object r6 = r8.getString(r9, r3)
            if (r6 != r4) goto L_0x037a
            return r4
        L_0x037a:
            r17 = r1
            r18 = r2
            r10 = r5
            r2 = r6
        L_0x0380:
            r19 = r2
            java.lang.CharSequence r19 = (java.lang.CharSequence) r19
            java.util.List r20 = kotlin.collections.r.j()
            com.sumsub.sns.presentation.screen.verification.d$b r5 = new com.sumsub.sns.presentation.screen.verification.d$b
            r21 = 0
            r16 = r5
            r16.<init>(r17, r18, r19, r20, r21)
            java.util.List r1 = r7.getDocuments()
            java.util.List r1 = r8.a((java.util.List<com.sumsub.sns.core.data.model.Document>) r1, (com.sumsub.sns.core.data.model.g) r10)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r6 = kotlin.collections.s.u(r1, r11)
            r2.<init>(r6)
            java.util.Iterator r1 = r1.iterator()
        L_0x03a6:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x03cc
            java.lang.Object r6 = r1.next()
            r20 = r6
            com.sumsub.sns.core.data.model.Document r20 = (com.sumsub.sns.core.data.model.Document) r20
            com.sumsub.sns.core.data.source.dynamic.b$c r19 = r8.getStrings()
            com.sumsub.sns.core.data.model.ApplicantStatus r21 = com.sumsub.sns.core.data.model.ApplicantStatus.Reviewed
            r22 = 1
            r24 = 0
            r25 = 32
            r26 = 0
            r23 = r7
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r6 = com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(r19, r20, r21, r22, r23, r24, r25, r26)
            r2.add(r6)
            goto L_0x03a6
        L_0x03cc:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r6 = r2.iterator()
        L_0x03d5:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0417
            java.lang.Object r7 = r6.next()
            r9 = r7
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r9 = (com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r9
            com.sumsub.sns.core.data.model.g$c r12 = r10.G()
            boolean r12 = r12.k()
            if (r12 == 0) goto L_0x0410
            com.sumsub.sns.core.data.model.g$c r12 = r10.G()
            java.util.List r12 = r12.j()
            if (r12 == 0) goto L_0x040b
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo r9 = r9.getTypeInfo()
            com.sumsub.sns.core.data.model.Document r9 = r9.getDocument()
            com.sumsub.sns.core.data.model.DocumentType r9 = r9.getType()
            java.lang.String r9 = r9.c()
            boolean r9 = r12.contains(r9)
            goto L_0x040c
        L_0x040b:
            r9 = 0
        L_0x040c:
            if (r9 != 0) goto L_0x0410
            r9 = 1
            goto L_0x0411
        L_0x0410:
            r9 = 0
        L_0x0411:
            if (r9 == 0) goto L_0x03d5
            r1.add(r7)
            goto L_0x03d5
        L_0x0417:
            boolean r6 = r1.isEmpty()
            r6 = r6 ^ r14
            if (r6 == 0) goto L_0x04ca
            boolean r6 = r1.isEmpty()
            if (r6 == 0) goto L_0x0425
            goto L_0x0446
        L_0x0425:
            java.util.Iterator r6 = r1.iterator()
        L_0x0429:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0446
            java.lang.Object r7 = r6.next()
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r7 = (com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r7
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo r7 = r7.getTypeInfo()
            com.sumsub.sns.core.data.model.Document r7 = r7.getDocument()
            boolean r7 = r7.isApproved()
            r7 = r7 ^ r14
            if (r7 == 0) goto L_0x0429
            r6 = 1
            goto L_0x0447
        L_0x0446:
            r6 = 0
        L_0x0447:
            if (r6 == 0) goto L_0x04ca
            boolean r6 = r1.isEmpty()
            if (r6 == 0) goto L_0x0450
            goto L_0x046f
        L_0x0450:
            java.util.Iterator r6 = r1.iterator()
        L_0x0454:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x046f
            java.lang.Object r7 = r6.next()
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r7 = (com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r7
            com.sumsub.sns.core.widget.SNSStepState r7 = r7.getState()
            com.sumsub.sns.core.widget.SNSStepState r9 = com.sumsub.sns.core.widget.SNSStepState.REJECTED
            if (r7 != r9) goto L_0x046a
            r7 = 1
            goto L_0x046b
        L_0x046a:
            r7 = 0
        L_0x046b:
            if (r7 != 0) goto L_0x0454
            r6 = 0
            goto L_0x0470
        L_0x046f:
            r6 = 1
        L_0x0470:
            if (r6 == 0) goto L_0x04ca
            boolean r6 = r1.isEmpty()
            if (r6 == 0) goto L_0x0479
            goto L_0x04c5
        L_0x0479:
            java.util.Iterator r6 = r1.iterator()
        L_0x047d:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x04c5
            java.lang.Object r7 = r6.next()
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r7 = (com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r7
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo r9 = r7.getTypeInfo()
            com.sumsub.sns.core.data.model.Document r9 = r9.getDocument()
            com.sumsub.sns.core.data.model.Document$b$b r9 = r9.getReview()
            if (r9 == 0) goto L_0x049c
            java.lang.String r9 = r9.g()
            goto L_0x049d
        L_0x049c:
            r9 = 0
        L_0x049d:
            if (r9 == 0) goto L_0x04a8
            int r9 = r9.length()
            if (r9 != 0) goto L_0x04a6
            goto L_0x04a8
        L_0x04a6:
            r9 = 0
            goto L_0x04a9
        L_0x04a8:
            r9 = 1
        L_0x04a9:
            if (r9 != 0) goto L_0x04c0
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo r7 = r7.getTypeInfo()
            com.sumsub.sns.core.data.model.Document r7 = r7.getDocument()
            com.sumsub.sns.core.data.model.DocumentType r7 = r7.getType()
            boolean r7 = r7.d()
            if (r7 == 0) goto L_0x04be
            goto L_0x04c0
        L_0x04be:
            r7 = 0
            goto L_0x04c1
        L_0x04c0:
            r7 = 1
        L_0x04c1:
            if (r7 != 0) goto L_0x047d
            r6 = 0
            goto L_0x04c6
        L_0x04c5:
            r6 = 1
        L_0x04c6:
            if (r6 == 0) goto L_0x04ca
            r6 = 1
            goto L_0x04cb
        L_0x04ca:
            r6 = 0
        L_0x04cb:
            if (r6 == 0) goto L_0x04ce
            goto L_0x04cf
        L_0x04ce:
            r1 = 0
        L_0x04cf:
            if (r1 == 0) goto L_0x0549
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r2.iterator()
        L_0x04da:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x04f2
            java.lang.Object r9 = r7.next()
            r12 = r9
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r12 = (com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r12
            boolean r12 = r1.contains(r12)
            r12 = r12 ^ r14
            if (r12 == 0) goto L_0x04da
            r6.add(r9)
            goto L_0x04da
        L_0x04f2:
            java.util.List r6 = kotlin.collections.z.V0(r6)
            java.util.ArrayList r7 = new java.util.ArrayList
            int r9 = kotlin.collections.s.u(r1, r11)
            r7.<init>(r9)
            java.util.Iterator r1 = r1.iterator()
        L_0x0503:
            boolean r9 = r1.hasNext()
            if (r9 == 0) goto L_0x051b
            java.lang.Object r9 = r1.next()
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r9 = (com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem) r9
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo r9 = r9.getTypeInfo()
            com.sumsub.sns.core.data.model.Document r9 = r9.getDocument()
            r7.add(r9)
            goto L_0x0503
        L_0x051b:
            r3.f36126a = r8
            r3.f36127b = r10
            r3.f36128c = r5
            r3.f36129d = r5
            r3.f36130e = r6
            r3.f36131f = r5
            r3.f36132g = r6
            r3.f36133h = r2
            r1 = 12
            r3.f36136k = r1
            java.lang.Object r1 = r8.a((java.util.List<com.sumsub.sns.core.data.model.Document>) r7, (kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem>) r3)
            if (r1 != r4) goto L_0x0536
            return r4
        L_0x0536:
            r9 = r5
            r4 = r6
            r7 = r4
            r3 = r8
            r8 = r9
            r27 = r2
            r2 = r1
            r1 = r27
        L_0x0540:
            r4.add(r2)
            if (r7 == 0) goto L_0x0547
        L_0x0545:
            r4 = r9
            goto L_0x054e
        L_0x0547:
            r2 = r1
            goto L_0x054c
        L_0x0549:
            r9 = r5
            r3 = r8
            r8 = r9
        L_0x054c:
            r7 = r2
            goto L_0x0545
        L_0x054e:
            r5.a(r7)
            com.sumsub.sns.core.data.model.g$d r1 = r10.H()
            com.sumsub.sns.core.data.model.g$d$a r1 = r1.o()
            if (r1 == 0) goto L_0x06da
            java.lang.String r1 = r1.g()
            if (r1 == 0) goto L_0x06da
            java.util.List r2 = r8.b()
            java.util.List r2 = kotlin.collections.z.V0(r2)
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentsModeratorCommentViewItem r5 = new com.sumsub.sns.core.presentation.base.adapter.SNSDocumentsModeratorCommentViewItem
            r5.<init>(r1)
            r2.add(r13, r5)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            r8.a(r2)
            goto L_0x06da
        L_0x0578:
            boolean r15 = r2.isEmpty()
            if (r15 == 0) goto L_0x057f
            goto L_0x0597
        L_0x057f:
            java.util.Iterator r15 = r2.iterator()
        L_0x0583:
            boolean r16 = r15.hasNext()
            if (r16 == 0) goto L_0x0597
            java.lang.Object r16 = r15.next()
            com.sumsub.sns.core.data.model.Document r16 = (com.sumsub.sns.core.data.model.Document) r16
            boolean r16 = r16.isApproved()
            if (r16 != 0) goto L_0x0583
            r15 = 0
            goto L_0x0598
        L_0x0597:
            r15 = 1
        L_0x0598:
            if (r15 == 0) goto L_0x060b
            r3.f36126a = r0
            r3.f36127b = r1
            r3.f36128c = r5
            r3.f36129d = r2
            r6 = 13
            r3.f36136k = r6
            java.lang.Object r6 = r0.getString(r12, r3)
            if (r6 != r4) goto L_0x05ad
            return r4
        L_0x05ad:
            r10 = r0
        L_0x05ae:
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r3.f36126a = r10
            r3.f36127b = r1
            r3.f36128c = r5
            r3.f36129d = r2
            r3.f36130e = r6
            r9 = 14
            r3.f36136k = r9
            java.lang.Object r8 = r10.getString(r8, r3)
            if (r8 != r4) goto L_0x05c5
            return r4
        L_0x05c5:
            r9 = r1
            r1 = r6
            r27 = r5
            r5 = r2
            r2 = r8
            r8 = r27
        L_0x05cd:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.f36126a = r10
            r3.f36127b = r9
            r3.f36128c = r8
            r3.f36129d = r5
            r3.f36130e = r1
            r3.f36131f = r2
            r6 = 15
            r3.f36136k = r6
            java.lang.Object r3 = r10.getString(r7, r3)
            if (r3 != r4) goto L_0x05e6
            return r4
        L_0x05e6:
            r4 = r1
            r7 = r5
            r27 = r3
            r3 = r2
            r2 = r27
            r28 = r9
            r9 = r8
            r8 = r28
        L_0x05f2:
            r5 = r2
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.util.List r6 = kotlin.collections.r.j()
            com.sumsub.sns.presentation.screen.verification.d$b r12 = new com.sumsub.sns.presentation.screen.verification.d$b
            r15 = 0
            r1 = r12
            r2 = r4
            r4 = r5
            r5 = r6
            r6 = r15
            r1.<init>(r2, r3, r4, r5, r6)
            r2 = r7
            r1 = r8
            r5 = r9
            r3 = r10
            r4 = r12
            goto L_0x06a0
        L_0x060b:
            boolean r7 = r2.isEmpty()
            if (r7 == 0) goto L_0x0612
            goto L_0x062a
        L_0x0612:
            java.util.Iterator r7 = r2.iterator()
        L_0x0616:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x062a
            java.lang.Object r8 = r7.next()
            com.sumsub.sns.core.data.model.Document r8 = (com.sumsub.sns.core.data.model.Document) r8
            boolean r8 = r8.isRejected()
            if (r8 == 0) goto L_0x0616
            r7 = 1
            goto L_0x062b
        L_0x062a:
            r7 = 0
        L_0x062b:
            if (r7 == 0) goto L_0x0698
            r3.f36126a = r0
            r3.f36127b = r1
            r3.f36128c = r5
            r3.f36129d = r2
            r7 = 16
            r3.f36136k = r7
            java.lang.Object r6 = r0.getString(r6, r3)
            if (r6 != r4) goto L_0x0640
            return r4
        L_0x0640:
            r8 = r0
        L_0x0641:
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r3.f36126a = r8
            r3.f36127b = r1
            r3.f36128c = r5
            r3.f36129d = r2
            r3.f36130e = r6
            r7 = 17
            r3.f36136k = r7
            java.lang.Object r7 = r8.getString(r10, r3)
            if (r7 != r4) goto L_0x0658
            return r4
        L_0x0658:
            r27 = r6
            r6 = r1
            r1 = r27
            r28 = r5
            r5 = r2
            r2 = r7
            r7 = r28
        L_0x0663:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.f36126a = r8
            r3.f36127b = r6
            r3.f36128c = r7
            r3.f36129d = r5
            r3.f36130e = r1
            r3.f36131f = r2
            r10 = 18
            r3.f36136k = r10
            java.lang.Object r3 = r8.getString(r9, r3)
            if (r3 != r4) goto L_0x067c
            return r4
        L_0x067c:
            r17 = r1
            r18 = r2
            r2 = r3
            r3 = r8
        L_0x0682:
            r19 = r2
            java.lang.CharSequence r19 = (java.lang.CharSequence) r19
            java.util.List r20 = kotlin.collections.r.j()
            com.sumsub.sns.presentation.screen.verification.d$b r1 = new com.sumsub.sns.presentation.screen.verification.d$b
            r21 = 0
            r16 = r1
            r16.<init>(r17, r18, r19, r20, r21)
            r4 = r1
            r2 = r5
            r1 = r6
            r5 = r7
            goto L_0x06a0
        L_0x0698:
            com.sumsub.sns.presentation.screen.verification.d$a r3 = com.sumsub.sns.presentation.screen.verification.d.f36156f
            com.sumsub.sns.presentation.screen.verification.d r3 = r3.a()
            r4 = r3
            r3 = r0
        L_0x06a0:
            java.util.List r2 = r3.a((java.util.List<com.sumsub.sns.core.data.model.Document>) r2, (com.sumsub.sns.core.data.model.g) r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = kotlin.collections.s.u(r2, r11)
            r5.<init>(r6)
            java.util.Iterator r2 = r2.iterator()
        L_0x06b1:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L_0x06d7
            java.lang.Object r6 = r2.next()
            r17 = r6
            com.sumsub.sns.core.data.model.Document r17 = (com.sumsub.sns.core.data.model.Document) r17
            com.sumsub.sns.core.data.source.dynamic.b$c r16 = r3.getStrings()
            com.sumsub.sns.core.data.model.ApplicantStatus r18 = com.sumsub.sns.core.data.model.ApplicantStatus.Reviewed
            r19 = 0
            r21 = 0
            r22 = 40
            r23 = 0
            r20 = r1
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r6 = com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(r16, r17, r18, r19, r20, r21, r22, r23)
            r5.add(r6)
            goto L_0x06b1
        L_0x06d7:
            r4.a(r5)
        L_0x06da:
            boolean r1 = r4 instanceof com.sumsub.sns.presentation.screen.verification.d.C0635d
            if (r1 == 0) goto L_0x0737
            java.util.List r1 = r4.b()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x06eb:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x06fd
            java.lang.Object r5 = r1.next()
            boolean r6 = r5 instanceof com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem
            if (r6 == 0) goto L_0x06eb
            r2.add(r5)
            goto L_0x06eb
        L_0x06fd:
            java.lang.Object r1 = kotlin.collections.z.j0(r2)
            com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem r1 = (com.sumsub.sns.core.presentation.base.adapter.SNSModeratorCommentViewItem) r1
            if (r1 == 0) goto L_0x070a
            com.sumsub.sns.core.widget.SNSStepState r1 = r1.getState()
            goto L_0x070b
        L_0x070a:
            r1 = 0
        L_0x070b:
            com.sumsub.sns.core.common.b0 r2 = com.sumsub.sns.core.common.b0.f33428a
            java.lang.Integer r2 = r2.getAutoCloseOnApproveTimeout()
            if (r2 == 0) goto L_0x0718
            int r6 = r2.intValue()
            goto L_0x0719
        L_0x0718:
            r6 = 3
        L_0x0719:
            com.sumsub.sns.core.widget.SNSStepState r2 = com.sumsub.sns.core.widget.SNSStepState.APPROVED
            if (r1 != r2) goto L_0x0737
            if (r6 <= 0) goto L_0x0737
            com.sumsub.sns.core.common.o$d r8 = new com.sumsub.sns.core.common.o$d
            r1 = 0
            r8.<init>(r1, r14, r1)
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            long r5 = (long) r6
            long r1 = r1.toMillis(r5)
            java.lang.Long r10 = kotlin.coroutines.jvm.internal.b.d(r1)
            r9 = 0
            r11 = 2
            r12 = 0
            r7 = r3
            com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r7, r8, r9, r10, r11, r12)
        L_0x0737:
            com.sumsub.sns.presentation.screen.verification.b$m r1 = new com.sumsub.sns.presentation.screen.verification.b$m
            r2 = 0
            r1.<init>(r4, r2)
            com.sumsub.sns.core.presentation.base.SNSViewModel.updateState$default(r3, r13, r1, r14, r2)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.b(com.sumsub.sns.core.presentation.helper.DocumentItemsParams, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a */
    public d getDefaultState() {
        return d.f36156f.a();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.sumsub.sns.core.data.model.e r12, com.sumsub.sns.core.data.model.g r13, java.util.List<com.sumsub.sns.core.data.model.Document> r14, kotlin.coroutines.d<? super kotlin.Unit> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.sumsub.sns.presentation.screen.verification.b.e
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.sumsub.sns.presentation.screen.verification.b$e r0 = (com.sumsub.sns.presentation.screen.verification.b.e) r0
            int r1 = r0.f36098d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36098d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.verification.b$e r0 = new com.sumsub.sns.presentation.screen.verification.b$e
            r0.<init>(r11, r15)
        L_0x0018:
            java.lang.Object r15 = r0.f36096b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36098d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 == r4) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            goto L_0x0031
        L_0x0029:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0031:
            java.lang.Object r12 = r0.f36095a
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r12 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r12
            sk.u.b(r15)
            goto L_0x00ec
        L_0x003a:
            sk.u.b(r15)
            r15 = 0
            if (r14 == 0) goto L_0x0057
            if (r13 == 0) goto L_0x0047
            com.sumsub.sns.core.data.model.ReviewStatusType r2 = r13.I()
            goto L_0x0048
        L_0x0047:
            r2 = r15
        L_0x0048:
            com.sumsub.sns.core.data.model.ReviewStatusType r5 = com.sumsub.sns.core.data.model.ReviewStatusType.Completed
            if (r2 != r5) goto L_0x0057
            com.sumsub.sns.core.data.model.SNSSDKState r2 = com.sumsub.sns.core.data.model.k.a(r13, r14)
            if (r2 == 0) goto L_0x0057
            com.sumsub.sns.core.data.source.common.a r5 = r11.f36078a
            r5.a((com.sumsub.sns.core.data.model.SNSSDKState) r2)
        L_0x0057:
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r12 = r11.a((com.sumsub.sns.core.data.model.e) r12, (com.sumsub.sns.core.data.model.g) r13, (java.util.List<com.sumsub.sns.core.data.model.Document>) r14)
            if (r12 == 0) goto L_0x00ec
            r11.f36082e = r13
            r11.f36083f = r14
            com.sumsub.sns.core.data.model.ApplicantStatus r14 = r12.getStatus()
            r11.f36084g = r14
            com.sumsub.log.a r5 = com.sumsub.log.a.f32454a
            java.lang.String r6 = com.sumsub.log.c.a(r11)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r2 = "showApplicantStatus: "
            r14.append(r2)
            com.sumsub.sns.core.data.model.ApplicantStatus r2 = r12.getStatus()
            r14.append(r2)
            java.lang.String r7 = r14.toString()
            r8 = 0
            r9 = 4
            r10 = 0
            wg.a.d(r5, r6, r7, r8, r9, r10)
            com.sumsub.sns.core.data.model.ApplicantStatus r14 = r12.getStatus()
            com.sumsub.sns.core.data.model.ApplicantStatus r2 = com.sumsub.sns.core.data.model.ApplicantStatus.None
            if (r14 != r2) goto L_0x009b
            r0.f36095a = r12
            r0.f36098d = r4
            java.lang.Object r12 = r11.a((com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r12, (kotlin.coroutines.d<? super kotlin.Unit>) r0)
            if (r12 != r1) goto L_0x00ec
            return r1
        L_0x009b:
            com.sumsub.sns.core.data.model.ApplicantStatus r14 = r12.getStatus()
            com.sumsub.sns.core.data.model.ApplicantStatus r2 = com.sumsub.sns.core.data.model.ApplicantStatus.Submitting
            if (r14 != r2) goto L_0x00a7
            r11.c((com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r12)
            goto L_0x00ec
        L_0x00a7:
            com.sumsub.sns.core.data.model.ApplicantStatus r14 = r12.getStatus()
            com.sumsub.sns.core.data.model.ApplicantStatus r2 = com.sumsub.sns.core.data.model.ApplicantStatus.Reviewing
            if (r14 != r2) goto L_0x00b3
            r11.b((com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r12)
            goto L_0x00ec
        L_0x00b3:
            com.sumsub.sns.core.data.model.ApplicantStatus r14 = r12.getStatus()
            com.sumsub.sns.core.data.model.ApplicantStatus r2 = com.sumsub.sns.core.data.model.ApplicantStatus.Reviewed
            if (r14 != r2) goto L_0x00c6
            r0.f36095a = r12
            r0.f36098d = r3
            java.lang.Object r12 = r11.b((com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r12, (kotlin.coroutines.d<? super kotlin.Unit>) r0)
            if (r12 != r1) goto L_0x00ec
            return r1
        L_0x00c6:
            com.sumsub.sns.core.data.model.ApplicantStatus r12 = r12.getStatus()
            com.sumsub.sns.core.data.model.ApplicantStatus r14 = com.sumsub.sns.core.data.model.ApplicantStatus.Skip
            if (r12 != r14) goto L_0x00e9
            if (r13 == 0) goto L_0x00d8
            boolean r12 = r13.y()
            if (r12 != 0) goto L_0x00d8
            r12 = 1
            goto L_0x00d9
        L_0x00d8:
            r12 = 0
        L_0x00d9:
            if (r12 == 0) goto L_0x00e9
            com.sumsub.sns.core.common.o$d r6 = new com.sumsub.sns.core.common.o$d
            r6.<init>(r15, r4, r15)
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            r5 = r11
            com.sumsub.sns.core.presentation.base.SNSViewModel.finish$default(r5, r6, r7, r8, r9, r10)
            goto L_0x00ec
        L_0x00e9:
            kotlin.Unit r12 = kotlin.Unit.f39065a
            return r12
        L_0x00ec:
            kotlin.Unit r12 = kotlin.Unit.f39065a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.a(com.sumsub.sns.core.data.model.e, com.sumsub.sns.core.data.model.g, java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d5 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.sumsub.sns.core.presentation.helper.DocumentItemsParams a(com.sumsub.sns.core.data.model.e r18, com.sumsub.sns.core.data.model.g r19, java.util.List<com.sumsub.sns.core.data.model.Document> r20) {
        /*
            r17 = this;
            r0 = r19
            r10 = r20
            r1 = 0
            if (r18 == 0) goto L_0x01b6
            if (r0 == 0) goto L_0x01b6
            r2 = 0
            r3 = 1
            if (r10 == 0) goto L_0x0016
            boolean r4 = r20.isEmpty()
            if (r4 == 0) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            r4 = 0
            goto L_0x0017
        L_0x0016:
            r4 = 1
        L_0x0017:
            if (r4 == 0) goto L_0x001b
            goto L_0x01b6
        L_0x001b:
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
            java.lang.String r12 = com.sumsub.log.c.a(r17)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "On Load Data Success for applicant: "
            r5.append(r6)
            java.lang.String r6 = r19.z()
            r5.append(r6)
            java.lang.String r13 = r5.toString()
            r14 = 0
            r15 = 4
            r16 = 0
            r11 = r4
            wg.a.a(r11, r12, r13, r14, r15, r16)
            java.lang.String r12 = com.sumsub.log.c.a(r17)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Review status: "
            r5.append(r6)
            com.sumsub.sns.core.data.model.g$d r6 = r19.H()
            com.sumsub.sns.core.data.model.ReviewStatusType r6 = r6.p()
            r5.append(r6)
            java.lang.String r6 = " result="
            r5.append(r6)
            com.sumsub.sns.core.data.model.g$d r6 = r19.H()
            com.sumsub.sns.core.data.model.g$d$a r6 = r6.o()
            r5.append(r6)
            java.lang.String r13 = r5.toString()
            wg.a.a(r11, r12, r13, r14, r15, r16)
            com.sumsub.sns.core.data.model.g$d r4 = r19.H()
            com.sumsub.sns.core.data.model.ReviewStatusType r4 = r4.p()
            int[] r5 = com.sumsub.sns.presentation.screen.verification.b.c.f36086a
            int r4 = r4.ordinal()
            r4 = r5[r4]
            if (r4 == r3) goto L_0x0111
            r1 = 2
            if (r4 == r1) goto L_0x00fd
            r1 = 3
            if (r4 == r1) goto L_0x00fd
            boolean r1 = r10 instanceof java.util.Collection
            if (r1 == 0) goto L_0x0091
            boolean r4 = r20.isEmpty()
            if (r4 == 0) goto L_0x0091
            goto L_0x00aa
        L_0x0091:
            java.util.Iterator r4 = r20.iterator()
        L_0x0095:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00aa
            java.lang.Object r5 = r4.next()
            com.sumsub.sns.core.data.model.Document r5 = (com.sumsub.sns.core.data.model.Document) r5
            boolean r5 = r5.isSubmitted()
            r5 = r5 ^ r3
            if (r5 != 0) goto L_0x0095
            r4 = 0
            goto L_0x00ab
        L_0x00aa:
            r4 = 1
        L_0x00ab:
            if (r4 == 0) goto L_0x00b0
            com.sumsub.sns.core.data.model.ApplicantStatus r1 = com.sumsub.sns.core.data.model.ApplicantStatus.None
            goto L_0x010e
        L_0x00b0:
            if (r1 == 0) goto L_0x00b9
            boolean r4 = r20.isEmpty()
            if (r4 == 0) goto L_0x00b9
            goto L_0x00d2
        L_0x00b9:
            java.util.Iterator r4 = r20.iterator()
        L_0x00bd:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00d2
            java.lang.Object r5 = r4.next()
            com.sumsub.sns.core.data.model.Document r5 = (com.sumsub.sns.core.data.model.Document) r5
            boolean r5 = r5.isSubmitted()
            r5 = r5 ^ r3
            if (r5 == 0) goto L_0x00bd
            r4 = 1
            goto L_0x00d3
        L_0x00d2:
            r4 = 0
        L_0x00d3:
            if (r4 == 0) goto L_0x00fa
            if (r1 == 0) goto L_0x00de
            boolean r1 = r20.isEmpty()
            if (r1 == 0) goto L_0x00de
            goto L_0x00f5
        L_0x00de:
            java.util.Iterator r1 = r20.iterator()
        L_0x00e2:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x00f5
            java.lang.Object r4 = r1.next()
            com.sumsub.sns.core.data.model.Document r4 = (com.sumsub.sns.core.data.model.Document) r4
            boolean r4 = r4.isSubmitted()
            if (r4 == 0) goto L_0x00e2
            r2 = 1
        L_0x00f5:
            if (r2 == 0) goto L_0x00fa
            com.sumsub.sns.core.data.model.ApplicantStatus r1 = com.sumsub.sns.core.data.model.ApplicantStatus.Submitting
            goto L_0x010e
        L_0x00fa:
            com.sumsub.sns.core.data.model.ApplicantStatus r1 = com.sumsub.sns.core.data.model.ApplicantStatus.Reviewing
            goto L_0x010e
        L_0x00fd:
            boolean r1 = com.sumsub.sns.core.data.model.f.d(r18)
            if (r1 == 0) goto L_0x010c
            boolean r1 = r19.y()
            if (r1 != 0) goto L_0x010c
            com.sumsub.sns.core.data.model.ApplicantStatus r1 = com.sumsub.sns.core.data.model.ApplicantStatus.Skip
            goto L_0x010e
        L_0x010c:
            com.sumsub.sns.core.data.model.ApplicantStatus r1 = com.sumsub.sns.core.data.model.ApplicantStatus.Reviewing
        L_0x010e:
            r11 = r1
            goto L_0x0178
        L_0x0111:
            com.sumsub.sns.core.data.model.g$d r4 = r19.H()
            com.sumsub.sns.core.data.model.g$d$a r4 = r4.o()
            if (r4 == 0) goto L_0x0120
            com.sumsub.sns.core.data.model.ReviewAnswerType r4 = r4.i()
            goto L_0x0121
        L_0x0120:
            r4 = r1
        L_0x0121:
            com.sumsub.sns.core.data.model.ReviewAnswerType r5 = com.sumsub.sns.core.data.model.ReviewAnswerType.Green
            if (r4 == r5) goto L_0x016c
            com.sumsub.sns.core.data.model.g$d r4 = r19.H()
            com.sumsub.sns.core.data.model.g$d$a r4 = r4.o()
            if (r4 == 0) goto L_0x0133
            com.sumsub.sns.core.data.model.ReviewRejectType r1 = r4.j()
        L_0x0133:
            com.sumsub.sns.core.data.model.ReviewRejectType r4 = com.sumsub.sns.core.data.model.ReviewRejectType.Final
            if (r1 != r4) goto L_0x0138
            goto L_0x016c
        L_0x0138:
            boolean r1 = r10 instanceof java.util.Collection
            if (r1 == 0) goto L_0x0143
            boolean r1 = r20.isEmpty()
            if (r1 == 0) goto L_0x0143
            goto L_0x015a
        L_0x0143:
            java.util.Iterator r1 = r20.iterator()
        L_0x0147:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x015a
            java.lang.Object r4 = r1.next()
            com.sumsub.sns.core.data.model.Document r4 = (com.sumsub.sns.core.data.model.Document) r4
            boolean r4 = r4.isReviewing()
            if (r4 != 0) goto L_0x0147
            goto L_0x015b
        L_0x015a:
            r2 = 1
        L_0x015b:
            if (r2 == 0) goto L_0x0160
            com.sumsub.sns.core.data.model.ApplicantStatus r1 = com.sumsub.sns.core.data.model.ApplicantStatus.Reviewing
            goto L_0x010e
        L_0x0160:
            boolean r1 = com.sumsub.sns.core.data.model.f.h(r18)
            if (r1 == 0) goto L_0x0169
            com.sumsub.sns.core.data.model.ApplicantStatus r1 = com.sumsub.sns.core.data.model.ApplicantStatus.Skip
            goto L_0x010e
        L_0x0169:
            com.sumsub.sns.core.data.model.ApplicantStatus r1 = com.sumsub.sns.core.data.model.ApplicantStatus.Reviewed
            goto L_0x010e
        L_0x016c:
            boolean r1 = com.sumsub.sns.core.data.model.f.b(r18)
            if (r1 == 0) goto L_0x0175
            com.sumsub.sns.core.data.model.ApplicantStatus r1 = com.sumsub.sns.core.data.model.ApplicantStatus.Skip
            goto L_0x010e
        L_0x0175:
            com.sumsub.sns.core.data.model.ApplicantStatus r1 = com.sumsub.sns.core.data.model.ApplicantStatus.Reviewed
            goto L_0x010e
        L_0x0178:
            com.sumsub.log.a r12 = com.sumsub.log.a.f32454a
            java.lang.String r13 = com.sumsub.log.c.a(r17)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r1 = "Show screen for the following documents: "
            r14.append(r1)
            com.sumsub.sns.presentation.screen.verification.b$h r7 = com.sumsub.sns.presentation.screen.verification.b.h.f36108a
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 31
            r9 = 0
            r1 = r20
            java.lang.String r1 = kotlin.collections.z.r0(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r14.append(r1)
            java.lang.String r1 = ". Status: "
            r14.append(r1)
            java.lang.String r1 = r11.name()
            r14.append(r1)
            java.lang.String r3 = r14.toString()
            r5 = 4
            r1 = r12
            r2 = r13
            wg.a.a(r1, r2, r3, r4, r5, r6)
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r1 = new com.sumsub.sns.core.presentation.helper.DocumentItemsParams
            r1.<init>(r11, r0, r10)
        L_0x01b6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.a(com.sumsub.sns.core.data.model.e, com.sumsub.sns.core.data.model.g, java.util.List):com.sumsub.sns.core.presentation.helper.DocumentItemsParams");
    }

    /* access modifiers changed from: private */
    public final void a(Throwable th2) {
        com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error when getting data...", th2);
        SNSViewModel.throwError$default(this, th2, (Object) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x010c, code lost:
        r8 = (java.lang.String) r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x010e, code lost:
        if (r8 == null) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0115, code lost:
        if ((!kotlin.text.r.E(r8)) == false) goto L_0x0118;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0118, code lost:
        r8 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0119, code lost:
        if (r8 != null) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x011b, code lost:
        r8 = "default/videoident";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x011d, code lost:
        r4.add(new com.sumsub.sns.core.presentation.base.adapter.SNSHugeIconViewItem(r8));
        r2.f36087a = r10;
        r2.f36088b = r1;
        r2.f36089c = r7;
        r2.f36090d = r9;
        r2.f36091e = r9;
        r2.f36094h = 2;
        r4 = r10.getString("sns_status_VIDEO_IDENT_header_title", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0138, code lost:
        if (r4 != r3) goto L_0x013b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x013a, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x013b, code lost:
        r8 = r7;
        r7 = r9;
        r9 = r1;
        r1 = r4;
        r4 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0140, code lost:
        r4.add(new com.sumsub.sns.core.presentation.base.adapter.SNSTitleViewItem((java.lang.String) r1));
        r1 = r9.getDocuments();
        r4 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x015b, code lost:
        if (r1.hasNext() == false) goto L_0x0182;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x015d, code lost:
        r11 = r1.next();
        r12 = (com.sumsub.sns.core.data.model.Document) r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x016c, code lost:
        if (r12.getType().g() != false) goto L_0x017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0176, code lost:
        if (r12.getType().h() == false) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0179, code lost:
        r12 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x017b, code lost:
        r12 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x017c, code lost:
        if (r12 == false) goto L_0x0157;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x017e, code lost:
        r4.add(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0182, code lost:
        r1 = new java.util.ArrayList(kotlin.collections.s.u(r4, 10));
        r4 = r4.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0195, code lost:
        if (r4.hasNext() == false) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0197, code lost:
        r1.add(com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(r10.getStrings(), com.sumsub.sns.core.data.model.Document.copy$default((com.sumsub.sns.core.data.model.Document) r4.next(), (com.sumsub.sns.core.data.model.DocumentType) null, (com.sumsub.sns.core.data.model.Document.b) null, 1, (java.lang.Object) null), r8, false, r9, "videoident", 8, (java.lang.Object) null));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01b8, code lost:
        r7.addAll(r1);
        r2.f36087a = r10;
        r2.f36088b = r7;
        r2.f36089c = r7;
        r2.f36090d = null;
        r2.f36091e = null;
        r2.f36094h = 3;
        r1 = r10.getString("sns_status_VIDEO_IDENT_instructions_text", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01ce, code lost:
        if (r1 != r3) goto L_0x01d1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01d0, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x01d1, code lost:
        r4 = r7;
        r5 = r4;
        r7 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x01d4, code lost:
        r1 = (java.lang.String) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01d6, code lost:
        if (r1 == null) goto L_0x01df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01d8, code lost:
        r1 = r7.f36081d.a(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01df, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01e0, code lost:
        r4.add(new com.sumsub.sns.core.presentation.base.adapter.SNSTextViewItem(r1));
        r2.f36087a = r7;
        r2.f36088b = r5;
        r2.f36089c = null;
        r2.f36094h = 4;
        r1 = r7.a((kotlin.coroutines.d<? super java.lang.Boolean>) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01f5, code lost:
        if (r1 != r3) goto L_0x01f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x01f7, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x01f8, code lost:
        r4 = r5;
        r5 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0200, code lost:
        if (((java.lang.Boolean) r1).booleanValue() == false) goto L_0x021a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0202, code lost:
        r2.f36087a = r5;
        r2.f36088b = r4;
        r2.f36094h = 5;
        r1 = r5.getString("sns_status_VIDEO_IDENT_footerHtml_noAgreement", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x020f, code lost:
        if (r1 != r3) goto L_0x0212;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0211, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0212, code lost:
        r1 = (java.lang.String) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0214, code lost:
        r19 = r4;
        r4 = r1;
        r1 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x021a, code lost:
        r2.f36087a = r5;
        r2.f36088b = r4;
        r2.f36094h = 6;
        r1 = r5.getString("sns_status_VIDEO_IDENT_footerHtml", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0227, code lost:
        if (r1 != r3) goto L_0x022a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0229, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x022a, code lost:
        r1 = (java.lang.String) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x022d, code lost:
        r2.f36087a = r5;
        r2.f36088b = r1;
        r2.f36089c = r4;
        r2.f36094h = 7;
        r6 = r5.getString("sns_status_VIDEO_IDENT_title", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x023c, code lost:
        if (r6 != r3) goto L_0x023f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x023e, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x023f, code lost:
        r7 = r5;
        r5 = r1;
        r1 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0242, code lost:
        r1 = (java.lang.CharSequence) r1;
        r2.f36087a = r7;
        r2.f36088b = r5;
        r2.f36089c = r4;
        r2.f36090d = r1;
        r2.f36094h = 8;
        r6 = r7.getString("sns_status_VIDEO_IDENT_subtitle", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0256, code lost:
        if (r6 != r3) goto L_0x0259;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0258, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0259, code lost:
        r19 = r4;
        r4 = r1;
        r1 = r6;
        r6 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x025f, code lost:
        r1 = (java.lang.CharSequence) r1;
        r2.f36087a = r4;
        r2.f36088b = r1;
        r2.f36089c = r6;
        r2.f36090d = r5;
        r2.f36094h = 9;
        r2 = r7.getString("sns_status_VIDEO_IDENT_action_continue", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0273, code lost:
        if (r2 != r3) goto L_0x0276;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0275, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0276, code lost:
        r3 = r4;
        r4 = r1;
        r1 = r2;
        r19 = r6;
        r6 = r5;
        r5 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0287, code lost:
        return new com.sumsub.sns.presentation.screen.verification.d.e(r3, r4, r5, r6, (java.lang.CharSequence) r1);
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.sumsub.sns.core.presentation.helper.DocumentItemsParams r21, com.sumsub.sns.core.data.model.ApplicantStatus r22, kotlin.coroutines.d<? super com.sumsub.sns.presentation.screen.verification.d.e> r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r23
            boolean r2 = r1 instanceof com.sumsub.sns.presentation.screen.verification.b.d
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.sumsub.sns.presentation.screen.verification.b$d r2 = (com.sumsub.sns.presentation.screen.verification.b.d) r2
            int r3 = r2.f36094h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f36094h = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.presentation.screen.verification.b$d r2 = new com.sumsub.sns.presentation.screen.verification.b$d
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.f36092f
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f36094h
            r5 = 1
            r6 = 0
            switch(r4) {
                case 0: goto L_0x00e9;
                case 1: goto L_0x00ca;
                case 2: goto L_0x00b1;
                case 3: goto L_0x00a0;
                case 4: goto L_0x0093;
                case 5: goto L_0x0086;
                case 6: goto L_0x0079;
                case 7: goto L_0x0067;
                case 8: goto L_0x004d;
                case 9: goto L_0x0031;
                default: goto L_0x0029;
            }
        L_0x0029:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0031:
            java.lang.Object r3 = r2.f36090d
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r4 = r2.f36089c
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.Object r5 = r2.f36088b
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.Object r2 = r2.f36087a
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            sk.u.b(r1)
            r6 = r3
            r3 = r2
            r19 = r5
            r5 = r4
            r4 = r19
            goto L_0x027e
        L_0x004d:
            java.lang.Object r4 = r2.f36090d
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.Object r5 = r2.f36089c
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r2.f36088b
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r7 = r2.f36087a
            com.sumsub.sns.presentation.screen.verification.b r7 = (com.sumsub.sns.presentation.screen.verification.b) r7
            sk.u.b(r1)
            r19 = r6
            r6 = r5
            r5 = r19
            goto L_0x025f
        L_0x0067:
            java.lang.Object r4 = r2.f36089c
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r2.f36088b
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.lang.Object r6 = r2.f36087a
            com.sumsub.sns.presentation.screen.verification.b r6 = (com.sumsub.sns.presentation.screen.verification.b) r6
            sk.u.b(r1)
            r7 = r6
            goto L_0x0242
        L_0x0079:
            java.lang.Object r4 = r2.f36088b
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.Object r5 = r2.f36087a
            com.sumsub.sns.presentation.screen.verification.b r5 = (com.sumsub.sns.presentation.screen.verification.b) r5
            sk.u.b(r1)
            goto L_0x022a
        L_0x0086:
            java.lang.Object r4 = r2.f36088b
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.Object r5 = r2.f36087a
            com.sumsub.sns.presentation.screen.verification.b r5 = (com.sumsub.sns.presentation.screen.verification.b) r5
            sk.u.b(r1)
            goto L_0x0212
        L_0x0093:
            java.lang.Object r4 = r2.f36088b
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.Object r5 = r2.f36087a
            com.sumsub.sns.presentation.screen.verification.b r5 = (com.sumsub.sns.presentation.screen.verification.b) r5
            sk.u.b(r1)
            goto L_0x01fa
        L_0x00a0:
            java.lang.Object r4 = r2.f36089c
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.Object r5 = r2.f36088b
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.lang.Object r7 = r2.f36087a
            com.sumsub.sns.presentation.screen.verification.b r7 = (com.sumsub.sns.presentation.screen.verification.b) r7
            sk.u.b(r1)
            goto L_0x01d4
        L_0x00b1:
            java.lang.Object r4 = r2.f36091e
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.Object r7 = r2.f36090d
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            java.lang.Object r8 = r2.f36089c
            com.sumsub.sns.core.data.model.ApplicantStatus r8 = (com.sumsub.sns.core.data.model.ApplicantStatus) r8
            java.lang.Object r9 = r2.f36088b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r9 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r9
            java.lang.Object r10 = r2.f36087a
            com.sumsub.sns.presentation.screen.verification.b r10 = (com.sumsub.sns.presentation.screen.verification.b) r10
            sk.u.b(r1)
            goto L_0x0140
        L_0x00ca:
            java.lang.Object r4 = r2.f36091e
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.Object r7 = r2.f36090d
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            java.lang.Object r8 = r2.f36089c
            com.sumsub.sns.core.data.model.ApplicantStatus r8 = (com.sumsub.sns.core.data.model.ApplicantStatus) r8
            java.lang.Object r9 = r2.f36088b
            com.sumsub.sns.core.presentation.helper.DocumentItemsParams r9 = (com.sumsub.sns.core.presentation.helper.DocumentItemsParams) r9
            java.lang.Object r10 = r2.f36087a
            com.sumsub.sns.presentation.screen.verification.b r10 = (com.sumsub.sns.presentation.screen.verification.b) r10
            sk.u.b(r1)
            r19 = r8
            r8 = r1
            r1 = r9
            r9 = r7
            r7 = r19
            goto L_0x010c
        L_0x00e9:
            sk.u.b(r1)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r2.f36087a = r0
            r1 = r21
            r2.f36088b = r1
            r7 = r22
            r2.f36089c = r7
            r2.f36090d = r4
            r2.f36091e = r4
            r2.f36094h = r5
            java.lang.String r8 = "sns_status_VIDEO_IDENT_header_image"
            java.lang.Object r8 = r0.getString(r8, r2)
            if (r8 != r3) goto L_0x010a
            return r3
        L_0x010a:
            r10 = r0
            r9 = r4
        L_0x010c:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L_0x011b
            boolean r11 = kotlin.text.r.E(r8)
            r11 = r11 ^ r5
            if (r11 == 0) goto L_0x0118
            goto L_0x0119
        L_0x0118:
            r8 = r6
        L_0x0119:
            if (r8 != 0) goto L_0x011d
        L_0x011b:
            java.lang.String r8 = "default/videoident"
        L_0x011d:
            com.sumsub.sns.core.presentation.base.adapter.SNSHugeIconViewItem r11 = new com.sumsub.sns.core.presentation.base.adapter.SNSHugeIconViewItem
            r11.<init>(r8)
            r4.add(r11)
            r2.f36087a = r10
            r2.f36088b = r1
            r2.f36089c = r7
            r2.f36090d = r9
            r2.f36091e = r9
            r4 = 2
            r2.f36094h = r4
            java.lang.String r4 = "sns_status_VIDEO_IDENT_header_title"
            java.lang.Object r4 = r10.getString(r4, r2)
            if (r4 != r3) goto L_0x013b
            return r3
        L_0x013b:
            r8 = r7
            r7 = r9
            r9 = r1
            r1 = r4
            r4 = r7
        L_0x0140:
            java.lang.String r1 = (java.lang.String) r1
            com.sumsub.sns.core.presentation.base.adapter.SNSTitleViewItem r11 = new com.sumsub.sns.core.presentation.base.adapter.SNSTitleViewItem
            r11.<init>(r1)
            r4.add(r11)
            java.util.List r1 = r9.getDocuments()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x0157:
            boolean r11 = r1.hasNext()
            if (r11 == 0) goto L_0x0182
            java.lang.Object r11 = r1.next()
            r12 = r11
            com.sumsub.sns.core.data.model.Document r12 = (com.sumsub.sns.core.data.model.Document) r12
            com.sumsub.sns.core.data.model.DocumentType r13 = r12.getType()
            boolean r13 = r13.g()
            if (r13 != 0) goto L_0x017b
            com.sumsub.sns.core.data.model.DocumentType r12 = r12.getType()
            boolean r12 = r12.h()
            if (r12 == 0) goto L_0x0179
            goto L_0x017b
        L_0x0179:
            r12 = 0
            goto L_0x017c
        L_0x017b:
            r12 = 1
        L_0x017c:
            if (r12 == 0) goto L_0x0157
            r4.add(r11)
            goto L_0x0157
        L_0x0182:
            java.util.ArrayList r1 = new java.util.ArrayList
            r11 = 10
            int r11 = kotlin.collections.s.u(r4, r11)
            r1.<init>(r11)
            java.util.Iterator r4 = r4.iterator()
        L_0x0191:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L_0x01b8
            java.lang.Object r11 = r4.next()
            com.sumsub.sns.core.data.model.Document r11 = (com.sumsub.sns.core.data.model.Document) r11
            com.sumsub.sns.core.data.source.dynamic.b$c r12 = r10.getStrings()
            com.sumsub.sns.core.data.model.Document r13 = com.sumsub.sns.core.data.model.Document.copy$default(r11, r6, r6, r5, r6)
            r14 = 0
            r17 = 8
            r18 = 0
            java.lang.String r16 = "videoident"
            r11 = r12
            r12 = r13
            r13 = r8
            r15 = r9
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r11 = com.sumsub.sns.core.presentation.helper.DocumentItemsHelperKt.viewItemForDocument$default(r11, r12, r13, r14, r15, r16, r17, r18)
            r1.add(r11)
            goto L_0x0191
        L_0x01b8:
            r7.addAll(r1)
            r2.f36087a = r10
            r2.f36088b = r7
            r2.f36089c = r7
            r2.f36090d = r6
            r2.f36091e = r6
            r1 = 3
            r2.f36094h = r1
            java.lang.String r1 = "sns_status_VIDEO_IDENT_instructions_text"
            java.lang.Object r1 = r10.getString(r1, r2)
            if (r1 != r3) goto L_0x01d1
            return r3
        L_0x01d1:
            r4 = r7
            r5 = r4
            r7 = r10
        L_0x01d4:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x01df
            com.sumsub.sns.core.data.source.extensions.a r8 = r7.f36081d
            android.text.Spanned r1 = r8.a(r1)
            goto L_0x01e0
        L_0x01df:
            r1 = r6
        L_0x01e0:
            com.sumsub.sns.core.presentation.base.adapter.SNSTextViewItem r8 = new com.sumsub.sns.core.presentation.base.adapter.SNSTextViewItem
            r8.<init>(r1)
            r4.add(r8)
            r2.f36087a = r7
            r2.f36088b = r5
            r2.f36089c = r6
            r1 = 4
            r2.f36094h = r1
            java.lang.Object r1 = r7.a((kotlin.coroutines.d<? super java.lang.Boolean>) r2)
            if (r1 != r3) goto L_0x01f8
            return r3
        L_0x01f8:
            r4 = r5
            r5 = r7
        L_0x01fa:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x021a
            r2.f36087a = r5
            r2.f36088b = r4
            r1 = 5
            r2.f36094h = r1
            java.lang.String r1 = "sns_status_VIDEO_IDENT_footerHtml_noAgreement"
            java.lang.Object r1 = r5.getString(r1, r2)
            if (r1 != r3) goto L_0x0212
            return r3
        L_0x0212:
            java.lang.String r1 = (java.lang.String) r1
        L_0x0214:
            r19 = r4
            r4 = r1
            r1 = r19
            goto L_0x022d
        L_0x021a:
            r2.f36087a = r5
            r2.f36088b = r4
            r1 = 6
            r2.f36094h = r1
            java.lang.String r1 = "sns_status_VIDEO_IDENT_footerHtml"
            java.lang.Object r1 = r5.getString(r1, r2)
            if (r1 != r3) goto L_0x022a
            return r3
        L_0x022a:
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x0214
        L_0x022d:
            r2.f36087a = r5
            r2.f36088b = r1
            r2.f36089c = r4
            r6 = 7
            r2.f36094h = r6
            java.lang.String r6 = "sns_status_VIDEO_IDENT_title"
            java.lang.Object r6 = r5.getString(r6, r2)
            if (r6 != r3) goto L_0x023f
            return r3
        L_0x023f:
            r7 = r5
            r5 = r1
            r1 = r6
        L_0x0242:
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2.f36087a = r7
            r2.f36088b = r5
            r2.f36089c = r4
            r2.f36090d = r1
            r6 = 8
            r2.f36094h = r6
            java.lang.String r6 = "sns_status_VIDEO_IDENT_subtitle"
            java.lang.Object r6 = r7.getString(r6, r2)
            if (r6 != r3) goto L_0x0259
            return r3
        L_0x0259:
            r19 = r4
            r4 = r1
            r1 = r6
            r6 = r19
        L_0x025f:
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2.f36087a = r4
            r2.f36088b = r1
            r2.f36089c = r6
            r2.f36090d = r5
            r8 = 9
            r2.f36094h = r8
            java.lang.String r8 = "sns_status_VIDEO_IDENT_action_continue"
            java.lang.Object r2 = r7.getString(r8, r2)
            if (r2 != r3) goto L_0x0276
            return r3
        L_0x0276:
            r3 = r4
            r4 = r1
            r1 = r2
            r19 = r6
            r6 = r5
            r5 = r19
        L_0x027e:
            r7 = r1
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            com.sumsub.sns.presentation.screen.verification.d$e r1 = new com.sumsub.sns.presentation.screen.verification.d$e
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.a(com.sumsub.sns.core.presentation.helper.DocumentItemsParams, com.sumsub.sns.core.data.model.ApplicantStatus, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.util.List<com.sumsub.sns.core.data.model.Document> r11, kotlin.coroutines.d<? super com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.sumsub.sns.presentation.screen.verification.b.f
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.sumsub.sns.presentation.screen.verification.b$f r0 = (com.sumsub.sns.presentation.screen.verification.b.f) r0
            int r1 = r0.f36104f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36104f = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.verification.b$f r0 = new com.sumsub.sns.presentation.screen.verification.b$f
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f36102d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36104f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0055
            if (r2 == r4) goto L_0x0042
            if (r2 != r3) goto L_0x003a
            java.lang.Object r11 = r0.f36101c
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            java.lang.Object r1 = r0.f36100b
            com.sumsub.sns.core.widget.SNSStepState r1 = (com.sumsub.sns.core.widget.SNSStepState) r1
            java.lang.Object r0 = r0.f36099a
            java.util.List r0 = (java.util.List) r0
            sk.u.b(r12)
            r5 = r11
            r4 = r1
            goto L_0x008a
        L_0x003a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0042:
            java.lang.Object r11 = r0.f36101c
            com.sumsub.sns.core.widget.SNSStepState r11 = (com.sumsub.sns.core.widget.SNSStepState) r11
            java.lang.Object r2 = r0.f36100b
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.f36099a
            com.sumsub.sns.presentation.screen.verification.b r4 = (com.sumsub.sns.presentation.screen.verification.b) r4
            sk.u.b(r12)
            r9 = r2
            r2 = r11
            r11 = r9
            goto L_0x006f
        L_0x0055:
            sk.u.b(r12)
            com.sumsub.sns.core.widget.SNSStepState r12 = com.sumsub.sns.core.widget.SNSStepState.REJECTED
            r0.f36099a = r10
            r0.f36100b = r11
            r0.f36101c = r12
            r0.f36104f = r4
            java.lang.String r2 = "sns_step_VIDEO_IDENT_title"
            java.lang.Object r2 = r10.getString(r2, r0)
            if (r2 != r1) goto L_0x006b
            return r1
        L_0x006b:
            r4 = r10
            r9 = r2
            r2 = r12
            r12 = r9
        L_0x006f:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 != 0) goto L_0x0075
            java.lang.String r12 = ""
        L_0x0075:
            r0.f36099a = r11
            r0.f36100b = r2
            r0.f36101c = r12
            r0.f36104f = r3
            java.lang.String r3 = "sns_iddoc_status_notSubmitted"
            java.lang.Object r0 = r4.getString(r3, r0)
            if (r0 != r1) goto L_0x0086
            return r1
        L_0x0086:
            r5 = r12
            r12 = r0
            r4 = r2
            r0 = r11
        L_0x008a:
            r6 = r12
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo r8 = new com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo$Type r11 = com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo.Type.VIDEO_IDENTIFICATION
            java.lang.Object r12 = kotlin.collections.z.h0(r0)
            com.sumsub.sns.core.data.model.Document r12 = (com.sumsub.sns.core.data.model.Document) r12
            r8.<init>(r11, r12)
            com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem r11 = new com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem
            r7 = 1
            r3 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.a(java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final boolean a(DocumentItemsParams documentItemsParams) {
        boolean z10;
        List<Document> documents = documentItemsParams.getDocuments();
        ArrayList<Document> arrayList = new ArrayList<>();
        Iterator<T> it = documents.iterator();
        while (true) {
            boolean z11 = false;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            Document document = (Document) next;
            if (documentItemsParams.getApplicant().G().k()) {
                List<String> j10 = documentItemsParams.getApplicant().G().j();
                if (!(j10 != null && j10.contains(document.getType().c()))) {
                    z11 = true;
                }
            }
            if (z11) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        for (Document document2 : arrayList) {
            if (!document2.isSubmitted() || document2.isRejected()) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    private final Object a(DocumentItemsParams documentItemsParams, kotlin.coroutines.d<? super Unit> dVar) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.c(aVar, a10, "ShowInitialStatus " + documentItemsParams, (Throwable) null, 4, (Object) null);
        showProgress(false);
        SNSViewModel.updateState$default(this, false, new k(documentItemsParams, this, (kotlin.coroutines.d<? super k>) null), 1, (Object) null);
        return Unit.f39065a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008b, code lost:
        if ((r12 == null ? r12.size() : 0) <= 1) goto L_0x008e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(kotlin.coroutines.d<? super java.lang.Boolean> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.sumsub.sns.presentation.screen.verification.b.p
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.sumsub.sns.presentation.screen.verification.b$p r0 = (com.sumsub.sns.presentation.screen.verification.b.p) r0
            int r1 = r0.f36154d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36154d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.verification.b$p r0 = new com.sumsub.sns.presentation.screen.verification.b$p
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f36152b
            java.lang.Object r7 = vk.d.f()
            int r1 = r0.f36154d
            r8 = 0
            r9 = 2
            r10 = 1
            if (r1 == 0) goto L_0x003d
            if (r1 == r10) goto L_0x0035
            if (r1 != r9) goto L_0x002d
            sk.u.b(r12)
            goto L_0x007d
        L_0x002d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0035:
            java.lang.Object r1 = r0.f36151a
            com.sumsub.sns.presentation.screen.verification.b r1 = (com.sumsub.sns.presentation.screen.verification.b) r1
            sk.u.b(r12)
            goto L_0x005f
        L_0x003d:
            sk.u.b(r12)
            com.sumsub.ff.a r12 = com.sumsub.ff.a.f32415a
            com.sumsub.ff.core.a r12 = r12.k()
            boolean r12 = r12.g()
            if (r12 != 0) goto L_0x008d
            com.sumsub.sns.core.data.source.dynamic.b r1 = r11.f36080c
            r0.f36151a = r11
            r0.f36154d = r10
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r4 = r0
            java.lang.Object r12 = ih.a.c(r1, r2, r3, r4, r5, r6)
            if (r12 != r7) goto L_0x005e
            return r7
        L_0x005e:
            r1 = r11
        L_0x005f:
            com.sumsub.sns.core.data.source.dynamic.d r12 = (com.sumsub.sns.core.data.source.dynamic.d) r12
            java.lang.Object r12 = r12.d()
            com.sumsub.sns.core.data.model.g r12 = (com.sumsub.sns.core.data.model.g) r12
            r2 = 0
            if (r12 == 0) goto L_0x006f
            com.sumsub.sns.core.data.model.b r12 = r12.q()
            goto L_0x0070
        L_0x006f:
            r12 = r2
        L_0x0070:
            if (r12 != 0) goto L_0x008d
            r0.f36151a = r2
            r0.f36154d = r9
            java.lang.Object r12 = r1.getStrings(r0)
            if (r12 != r7) goto L_0x007d
            return r7
        L_0x007d:
            com.sumsub.sns.core.data.source.dynamic.b$c r12 = (com.sumsub.sns.core.data.source.dynamic.b.c) r12
            java.util.List r12 = r12.c()
            if (r12 == 0) goto L_0x008a
            int r12 = r12.size()
            goto L_0x008b
        L_0x008a:
            r12 = 0
        L_0x008b:
            if (r12 <= r10) goto L_0x008e
        L_0x008d:
            r8 = 1
        L_0x008e:
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.b.a(r8)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.verification.b.a(kotlin.coroutines.d):java.lang.Object");
    }

    private final void b(DocumentItemsParams documentItemsParams) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.c(aVar, a10, "ShowReviewingStatus " + documentItemsParams, (Throwable) null, 4, (Object) null);
        showProgress(false);
        SNSViewModel.updateState$default(this, false, new n(documentItemsParams, this, (kotlin.coroutines.d<? super n>) null), 1, (Object) null);
    }

    public final void a(@NotNull Document document) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.d(aVar, a10, "onDocumentClick: " + document, (Throwable) null, 4, (Object) null);
        fireEvent(new SNSViewModel.ShowDocumentEvent(document));
    }

    public final void a(@NotNull String str) {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new j(str, this, (kotlin.coroutines.d<? super j>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final List<Document> a(List<Document> list, com.sumsub.sns.core.data.model.g gVar) {
        ArrayList arrayList = new ArrayList();
        Document document = null;
        for (Document next : list) {
            if (!gVar.a(next.getType().c())) {
                arrayList.add(next);
            } else if (document == null) {
                document = new Document(new DocumentType("VIDEO_IDENT"), next.getResult());
            } else {
                if (!next.isRejected()) {
                    boolean z10 = false;
                    if (!(document.isReviewing()) || next.isReviewing()) {
                        if (document.isApproved()) {
                            z10 = true;
                        }
                        if (z10) {
                            if (next.isApproved()) {
                            }
                        }
                    }
                }
                document = Document.copy$default(document, (DocumentType) null, next.getResult(), 1, (Object) null);
            }
        }
        if (document != null) {
            arrayList.add(document);
        }
        return arrayList;
    }

    public final void b() {
        ApplicantStatus applicantStatus = this.f36084g;
        if (applicantStatus != null) {
            if (applicantStatus == ApplicantStatus.Submitting) {
                SNSViewModel.finish$default(this, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
                return;
            }
            SNSEventHandler eventHandler = b0.f33428a.getEventHandler();
            if (eventHandler != null) {
                eventHandler.onEvent(SNSEvent.UserStartedVerification.INSTANCE);
            }
            com.sumsub.sns.core.data.model.g gVar = this.f36082e;
            if (gVar != null) {
                SNSViewModel.finish$default(this, new o.b(false, 1, (DefaultConstructorMarker) null), (Object) null, (Long) null, 6, (Object) null);
                y1 unused = k.d(v0.a(this), m2.f43810a, (o0) null, new g(this, gVar, (kotlin.coroutines.d<? super g>) null), 2, (Object) null);
            }
        }
    }
}
