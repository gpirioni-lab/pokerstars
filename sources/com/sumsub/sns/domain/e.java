package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B'\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002HBø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/domain/e;", "", "", "reload", "Lsk/t;", "Lcom/sumsub/sns/domain/e$a;", "a", "(ZLkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/common/a;", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/applicant/b;", "b", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "c", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "", "d", "Ljava/lang/String;", "logTag", "logTagSuffix", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/applicant/b;Lcom/sumsub/sns/core/data/source/dynamic/b;Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f34864a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.applicant.b f34865b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.dynamic.b f34866c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f34867d;

    @Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/domain/e$a;", "", "Lcom/sumsub/sns/core/data/model/g;", "a", "", "Lcom/sumsub/sns/core/data/model/Document;", "b", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/g;", "c", "()Lcom/sumsub/sns/core/data/model/g;", "applicant", "Ljava/util/List;", "d", "()Ljava/util/List;", "documents", "<init>", "(Lcom/sumsub/sns/core/data/model/g;Ljava/util/List;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final g f34868a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<Document> f34869b;

        public a(@NotNull g gVar, @NotNull List<Document> list) {
            this.f34868a = gVar;
            this.f34869b = list;
        }

        @NotNull
        public final g a() {
            return this.f34868a;
        }

        @NotNull
        public final List<Document> b() {
            return this.f34869b;
        }

        @NotNull
        public final g c() {
            return this.f34868a;
        }

        @NotNull
        public final List<Document> d() {
            return this.f34869b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f34868a, aVar.f34868a) && Intrinsics.a(this.f34869b, aVar.f34869b);
        }

        public int hashCode() {
            return (this.f34868a.hashCode() * 31) + this.f34869b.hashCode();
        }

        @NotNull
        public String toString() {
            return "SNSApplicantData(applicant=" + this.f34868a + ", documents=" + this.f34869b + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.domain.GetApplicantDataAndUpdateStatusIfNeededUseCase", f = "GetApplicantDataAndUpdateStatusIfNeededUseCase.kt", l = {29, 30, 34, 37, 42, 50}, m = "invoke-gIAlu-s")
    static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34870a;

        /* renamed from: b  reason: collision with root package name */
        Object f34871b;

        /* renamed from: c  reason: collision with root package name */
        Object f34872c;

        /* renamed from: d  reason: collision with root package name */
        Object f34873d;

        /* renamed from: e  reason: collision with root package name */
        boolean f34874e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f34875f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ e f34876g;

        /* renamed from: h  reason: collision with root package name */
        int f34877h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(e eVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f34876g = eVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34875f = obj;
            this.f34877h |= Integer.MIN_VALUE;
            Object a10 = this.f34876g.a(false, this);
            return a10 == d.f() ? a10 : t.a(a10);
        }
    }

    public e(@NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.applicant.b bVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar2, @NotNull String str) {
        this.f34864a = aVar;
        this.f34865b = bVar;
        this.f34866c = bVar2;
        this.f34867d = "GetApplUptStat_" + str;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0079, code lost:
        r2 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0091, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        r3 = (com.sumsub.sns.core.data.model.g) r3;
        r5 = r4.f34866c;
        r2.f34870a = r4;
        r2.f34871b = r3;
        r2.f34877h = 2;
        r0 = r5.b(r0, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00dc, code lost:
        if (r0 != r9) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00de, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00df, code lost:
        r0 = ((com.sumsub.sns.core.data.model.s) ((com.sumsub.sns.core.data.source.dynamic.d) r0).e()).d();
        r12 = com.sumsub.log.a.f32454a;
        r13 = com.sumsub.log.c.a(r4);
        wg.a.d(r12, r13, r4.f34867d + ": running with applicant=" + com.sumsub.sns.core.common.h.a((java.lang.Object) r3), (java.lang.Throwable) null, 4, (java.lang.Object) null);
        r5 = r3.z();
        r6 = r4.f34864a;
        r2.f34870a = r4;
        r2.f34871b = r3;
        r2.f34872c = r0;
        r2.f34873d = r5;
        r2.f34877h = 3;
        r6 = r6.c(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0128, code lost:
        if (r6 != r9) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x012a, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x012b, code lost:
        r18 = r4;
        r4 = r0;
        r0 = r6;
        r6 = r18;
        r19 = r5;
        r5 = r3;
        r3 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        r0 = ((java.util.Locale) r0).getLanguage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0144, code lost:
        if (kotlin.text.r.B(r0, r5.C(), true) != false) goto L_0x015e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0146, code lost:
        r7 = r6.f34864a;
        r8 = r5.z();
        r2.f34870a = r6;
        r2.f34871b = r5;
        r2.f34872c = r4;
        r2.f34873d = r3;
        r2.f34877h = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x015b, code lost:
        if (r7.a(r8, r0, (kotlin.coroutines.d<? super kotlin.Unit>) r2) != r9) goto L_0x015e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x015d, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x015e, code lost:
        r0 = kotlin.collections.z.L0(r4, new com.sumsub.sns.core.data.model.l(r5));
        r4 = r6.f34866c;
        r2.f34870a = r6;
        r2.f34871b = r5;
        r2.f34872c = r3;
        r2.f34873d = r0;
        r2.f34877h = 5;
        r4 = ih.a.b(r4, false, r2, 1, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0179, code lost:
        if (r4 != r9) goto L_0x017c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x017b, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x017c, code lost:
        r18 = r4;
        r4 = r0;
        r0 = r18;
        r19 = r5;
        r5 = r3;
        r3 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x018e, code lost:
        if (((com.sumsub.sns.core.data.model.e) r0).x() != com.sumsub.sns.core.data.model.FlowType.Standalone) goto L_0x0192;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0190, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0192, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0199, code lost:
        if (r3.I() != com.sumsub.sns.core.data.model.ReviewStatusType.Init) goto L_0x01ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x019d, code lost:
        if ((r4 instanceof java.util.Collection) == false) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01a3, code lost:
        if (r4.isEmpty() == false) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01a6, code lost:
        r7 = r4.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01ae, code lost:
        if (r7.hasNext() == false) goto L_0x01bd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01ba, code lost:
        if (((com.sumsub.sns.core.data.model.Document) r7.next()).isSubmitted() != false) goto L_0x01aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01bd, code lost:
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01be, code lost:
        if (r10 == false) goto L_0x01ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01c0, code lost:
        if (r0 == false) goto L_0x01ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01c2, code lost:
        r11 = com.sumsub.log.a.f32454a;
        r12 = com.sumsub.log.c.a(r6);
        wg.a.d(r11, r12, r6.f34867d + ": setting to 'pending'", (java.lang.Throwable) null, 4, (java.lang.Object) null);
        r0 = r6.f34865b;
        r2.f34870a = r6;
        r2.f34871b = r3;
        r2.f34872c = r4;
        r2.f34873d = r3;
        r2.f34877h = 6;
        r0 = r0.c(r5, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01f3, code lost:
        if (r0 != r9) goto L_0x01f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01f5, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01f6, code lost:
        r5 = r3;
        r2 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:?, code lost:
        r3.a((com.sumsub.sns.core.data.model.g.d) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01fd, code lost:
        r6 = r2;
        r3 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:?, code lost:
        r0 = com.sumsub.sns.core.data.model.k.a(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0203, code lost:
        if (r0 == null) goto L_0x020a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0205, code lost:
        r6.f34864a.a(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x020a, code lost:
        r7 = com.sumsub.log.a.f32454a;
        r8 = com.sumsub.log.c.a(r6);
        wg.a.d(r7, r8, r6.f34867d + ": finished", (java.lang.Throwable) null, 4, (java.lang.Object) null);
        r0 = sk.t.f39789b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:?, code lost:
        return sk.t.b(new com.sumsub.sns.domain.e.a(r3, r4));
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(boolean r21, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<com.sumsub.sns.domain.e.a>> r22) {
        /*
            r20 = this;
            r1 = r20
            r0 = r22
            boolean r2 = r0 instanceof com.sumsub.sns.domain.e.b
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.sumsub.sns.domain.e$b r2 = (com.sumsub.sns.domain.e.b) r2
            int r3 = r2.f34877h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f34877h = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.domain.e$b r2 = new com.sumsub.sns.domain.e$b
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.f34875f
            java.lang.Object r9 = vk.d.f()
            int r3 = r2.f34877h
            r10 = 0
            r11 = 1
            switch(r3) {
                case 0: goto L_0x00b2;
                case 1: goto L_0x00a3;
                case 2: goto L_0x0093;
                case 3: goto L_0x007c;
                case 4: goto L_0x0064;
                case 5: goto L_0x0049;
                case 6: goto L_0x0031;
                default: goto L_0x0029;
            }
        L_0x0029:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0031:
            java.lang.Object r3 = r2.f34873d
            com.sumsub.sns.core.data.model.g r3 = (com.sumsub.sns.core.data.model.g) r3
            java.lang.Object r4 = r2.f34872c
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r2.f34871b
            com.sumsub.sns.core.data.model.g r5 = (com.sumsub.sns.core.data.model.g) r5
            java.lang.Object r2 = r2.f34870a
            com.sumsub.sns.domain.e r2 = (com.sumsub.sns.domain.e) r2
            sk.u.b(r0)     // Catch:{ Exception -> 0x0046 }
            goto L_0x01f8
        L_0x0046:
            r0 = move-exception
            goto L_0x0237
        L_0x0049:
            java.lang.Object r3 = r2.f34873d
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r4 = r2.f34872c
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r2.f34871b
            com.sumsub.sns.core.data.model.g r5 = (com.sumsub.sns.core.data.model.g) r5
            java.lang.Object r6 = r2.f34870a
            com.sumsub.sns.domain.e r6 = (com.sumsub.sns.domain.e) r6
            sk.u.b(r0)     // Catch:{ Exception -> 0x0091 }
            r18 = r4
            r4 = r3
            r3 = r5
            r5 = r18
            goto L_0x0186
        L_0x0064:
            java.lang.Object r3 = r2.f34873d
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r2.f34872c
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r2.f34871b
            com.sumsub.sns.core.data.model.g r5 = (com.sumsub.sns.core.data.model.g) r5
            java.lang.Object r6 = r2.f34870a
            com.sumsub.sns.domain.e r6 = (com.sumsub.sns.domain.e) r6
            sk.u.b(r0)     // Catch:{ Exception -> 0x0091 }
            goto L_0x015e
        L_0x0079:
            r2 = r6
            goto L_0x0237
        L_0x007c:
            java.lang.Object r3 = r2.f34873d
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r2.f34872c
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r2.f34871b
            com.sumsub.sns.core.data.model.g r5 = (com.sumsub.sns.core.data.model.g) r5
            java.lang.Object r6 = r2.f34870a
            com.sumsub.sns.domain.e r6 = (com.sumsub.sns.domain.e) r6
            sk.u.b(r0)     // Catch:{ Exception -> 0x0091 }
            goto L_0x0136
        L_0x0091:
            r0 = move-exception
            goto L_0x0079
        L_0x0093:
            java.lang.Object r3 = r2.f34871b
            com.sumsub.sns.core.data.model.g r3 = (com.sumsub.sns.core.data.model.g) r3
            java.lang.Object r4 = r2.f34870a
            com.sumsub.sns.domain.e r4 = (com.sumsub.sns.domain.e) r4
            sk.u.b(r0)     // Catch:{ Exception -> 0x009f }
            goto L_0x00df
        L_0x009f:
            r0 = move-exception
            r2 = r4
            goto L_0x0237
        L_0x00a3:
            boolean r3 = r2.f34874e
            java.lang.Object r4 = r2.f34870a
            com.sumsub.sns.domain.e r4 = (com.sumsub.sns.domain.e) r4
            sk.u.b(r0)     // Catch:{ Exception -> 0x009f }
            r18 = r3
            r3 = r0
            r0 = r18
            goto L_0x00cd
        L_0x00b2:
            sk.u.b(r0)
            com.sumsub.sns.core.data.source.dynamic.b r3 = r1.f34866c     // Catch:{ Exception -> 0x0235 }
            r4 = 0
            r7 = 1
            r8 = 0
            r2.f34870a = r1     // Catch:{ Exception -> 0x0235 }
            r0 = r21
            r2.f34874e = r0     // Catch:{ Exception -> 0x0235 }
            r2.f34877h = r11     // Catch:{ Exception -> 0x0235 }
            r5 = r21
            r6 = r2
            java.lang.Object r3 = ih.a.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0235 }
            if (r3 != r9) goto L_0x00cc
            return r9
        L_0x00cc:
            r4 = r1
        L_0x00cd:
            com.sumsub.sns.core.data.model.g r3 = (com.sumsub.sns.core.data.model.g) r3     // Catch:{ Exception -> 0x009f }
            com.sumsub.sns.core.data.source.dynamic.b r5 = r4.f34866c     // Catch:{ Exception -> 0x009f }
            r2.f34870a = r4     // Catch:{ Exception -> 0x009f }
            r2.f34871b = r3     // Catch:{ Exception -> 0x009f }
            r6 = 2
            r2.f34877h = r6     // Catch:{ Exception -> 0x009f }
            java.lang.Object r0 = r5.b(r0, r2)     // Catch:{ Exception -> 0x009f }
            if (r0 != r9) goto L_0x00df
            return r9
        L_0x00df:
            com.sumsub.sns.core.data.source.dynamic.d r0 = (com.sumsub.sns.core.data.source.dynamic.d) r0     // Catch:{ Exception -> 0x009f }
            java.lang.Object r0 = r0.e()     // Catch:{ Exception -> 0x009f }
            com.sumsub.sns.core.data.model.s r0 = (com.sumsub.sns.core.data.model.s) r0     // Catch:{ Exception -> 0x009f }
            java.util.List r0 = r0.d()     // Catch:{ Exception -> 0x009f }
            com.sumsub.log.a r12 = com.sumsub.log.a.f32454a     // Catch:{ Exception -> 0x009f }
            java.lang.String r13 = com.sumsub.log.c.a(r4)     // Catch:{ Exception -> 0x009f }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009f }
            r5.<init>()     // Catch:{ Exception -> 0x009f }
            java.lang.String r6 = r4.f34867d     // Catch:{ Exception -> 0x009f }
            r5.append(r6)     // Catch:{ Exception -> 0x009f }
            java.lang.String r6 = ": running with applicant="
            r5.append(r6)     // Catch:{ Exception -> 0x009f }
            java.lang.String r6 = com.sumsub.sns.core.common.h.a((java.lang.Object) r3)     // Catch:{ Exception -> 0x009f }
            r5.append(r6)     // Catch:{ Exception -> 0x009f }
            java.lang.String r14 = r5.toString()     // Catch:{ Exception -> 0x009f }
            r15 = 0
            r16 = 4
            r17 = 0
            wg.a.d(r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x009f }
            java.lang.String r5 = r3.z()     // Catch:{ Exception -> 0x009f }
            com.sumsub.sns.core.data.source.common.a r6 = r4.f34864a     // Catch:{ Exception -> 0x009f }
            r2.f34870a = r4     // Catch:{ Exception -> 0x009f }
            r2.f34871b = r3     // Catch:{ Exception -> 0x009f }
            r2.f34872c = r0     // Catch:{ Exception -> 0x009f }
            r2.f34873d = r5     // Catch:{ Exception -> 0x009f }
            r7 = 3
            r2.f34877h = r7     // Catch:{ Exception -> 0x009f }
            java.lang.Object r6 = r6.c(r2)     // Catch:{ Exception -> 0x009f }
            if (r6 != r9) goto L_0x012b
            return r9
        L_0x012b:
            r18 = r4
            r4 = r0
            r0 = r6
            r6 = r18
            r19 = r5
            r5 = r3
            r3 = r19
        L_0x0136:
            java.util.Locale r0 = (java.util.Locale) r0     // Catch:{ Exception -> 0x0091 }
            java.lang.String r0 = r0.getLanguage()     // Catch:{ Exception -> 0x0091 }
            java.lang.String r7 = r5.C()     // Catch:{ Exception -> 0x0091 }
            boolean r7 = kotlin.text.r.B(r0, r7, r11)     // Catch:{ Exception -> 0x0091 }
            if (r7 != 0) goto L_0x015e
            com.sumsub.sns.core.data.source.common.a r7 = r6.f34864a     // Catch:{ Exception -> 0x0091 }
            java.lang.String r8 = r5.z()     // Catch:{ Exception -> 0x0091 }
            r2.f34870a = r6     // Catch:{ Exception -> 0x0091 }
            r2.f34871b = r5     // Catch:{ Exception -> 0x0091 }
            r2.f34872c = r4     // Catch:{ Exception -> 0x0091 }
            r2.f34873d = r3     // Catch:{ Exception -> 0x0091 }
            r12 = 4
            r2.f34877h = r12     // Catch:{ Exception -> 0x0091 }
            java.lang.Object r0 = r7.a((java.lang.String) r8, (java.lang.String) r0, (kotlin.coroutines.d<? super kotlin.Unit>) r2)     // Catch:{ Exception -> 0x0091 }
            if (r0 != r9) goto L_0x015e
            return r9
        L_0x015e:
            com.sumsub.sns.core.data.model.l r0 = new com.sumsub.sns.core.data.model.l     // Catch:{ Exception -> 0x0091 }
            r0.<init>(r5)     // Catch:{ Exception -> 0x0091 }
            java.util.List r0 = kotlin.collections.z.L0(r4, r0)     // Catch:{ Exception -> 0x0091 }
            com.sumsub.sns.core.data.source.dynamic.b r4 = r6.f34866c     // Catch:{ Exception -> 0x0091 }
            r7 = 0
            r2.f34870a = r6     // Catch:{ Exception -> 0x0091 }
            r2.f34871b = r5     // Catch:{ Exception -> 0x0091 }
            r2.f34872c = r3     // Catch:{ Exception -> 0x0091 }
            r2.f34873d = r0     // Catch:{ Exception -> 0x0091 }
            r8 = 5
            r2.f34877h = r8     // Catch:{ Exception -> 0x0091 }
            java.lang.Object r4 = ih.a.b(r4, r10, r2, r11, r7)     // Catch:{ Exception -> 0x0091 }
            if (r4 != r9) goto L_0x017c
            return r9
        L_0x017c:
            r18 = r4
            r4 = r0
            r0 = r18
            r19 = r5
            r5 = r3
            r3 = r19
        L_0x0186:
            com.sumsub.sns.core.data.model.e r0 = (com.sumsub.sns.core.data.model.e) r0     // Catch:{ Exception -> 0x0091 }
            com.sumsub.sns.core.data.model.FlowType r0 = r0.x()     // Catch:{ Exception -> 0x0091 }
            com.sumsub.sns.core.data.model.FlowType r7 = com.sumsub.sns.core.data.model.FlowType.Standalone     // Catch:{ Exception -> 0x0091 }
            if (r0 != r7) goto L_0x0192
            r0 = 1
            goto L_0x0193
        L_0x0192:
            r0 = 0
        L_0x0193:
            com.sumsub.sns.core.data.model.ReviewStatusType r7 = r3.I()     // Catch:{ Exception -> 0x0091 }
            com.sumsub.sns.core.data.model.ReviewStatusType r8 = com.sumsub.sns.core.data.model.ReviewStatusType.Init     // Catch:{ Exception -> 0x0091 }
            if (r7 != r8) goto L_0x01ff
            boolean r7 = r4 instanceof java.util.Collection     // Catch:{ Exception -> 0x0091 }
            if (r7 == 0) goto L_0x01a6
            boolean r7 = r4.isEmpty()     // Catch:{ Exception -> 0x0091 }
            if (r7 == 0) goto L_0x01a6
            goto L_0x01bd
        L_0x01a6:
            java.util.Iterator r7 = r4.iterator()     // Catch:{ Exception -> 0x0091 }
        L_0x01aa:
            boolean r8 = r7.hasNext()     // Catch:{ Exception -> 0x0091 }
            if (r8 == 0) goto L_0x01bd
            java.lang.Object r8 = r7.next()     // Catch:{ Exception -> 0x0091 }
            com.sumsub.sns.core.data.model.Document r8 = (com.sumsub.sns.core.data.model.Document) r8     // Catch:{ Exception -> 0x0091 }
            boolean r8 = r8.isSubmitted()     // Catch:{ Exception -> 0x0091 }
            if (r8 != 0) goto L_0x01aa
            goto L_0x01be
        L_0x01bd:
            r10 = 1
        L_0x01be:
            if (r10 == 0) goto L_0x01ff
            if (r0 == 0) goto L_0x01ff
            com.sumsub.log.a r11 = com.sumsub.log.a.f32454a     // Catch:{ Exception -> 0x0091 }
            java.lang.String r12 = com.sumsub.log.c.a(r6)     // Catch:{ Exception -> 0x0091 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0091 }
            r0.<init>()     // Catch:{ Exception -> 0x0091 }
            java.lang.String r7 = r6.f34867d     // Catch:{ Exception -> 0x0091 }
            r0.append(r7)     // Catch:{ Exception -> 0x0091 }
            java.lang.String r7 = ": setting to 'pending'"
            r0.append(r7)     // Catch:{ Exception -> 0x0091 }
            java.lang.String r13 = r0.toString()     // Catch:{ Exception -> 0x0091 }
            r14 = 0
            r15 = 4
            r16 = 0
            wg.a.d(r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x0091 }
            com.sumsub.sns.core.data.source.applicant.b r0 = r6.f34865b     // Catch:{ Exception -> 0x0091 }
            r2.f34870a = r6     // Catch:{ Exception -> 0x0091 }
            r2.f34871b = r3     // Catch:{ Exception -> 0x0091 }
            r2.f34872c = r4     // Catch:{ Exception -> 0x0091 }
            r2.f34873d = r3     // Catch:{ Exception -> 0x0091 }
            r7 = 6
            r2.f34877h = r7     // Catch:{ Exception -> 0x0091 }
            java.lang.Object r0 = r0.c(r5, r2)     // Catch:{ Exception -> 0x0091 }
            if (r0 != r9) goto L_0x01f6
            return r9
        L_0x01f6:
            r5 = r3
            r2 = r6
        L_0x01f8:
            com.sumsub.sns.core.data.model.g$d r0 = (com.sumsub.sns.core.data.model.g.d) r0     // Catch:{ Exception -> 0x0046 }
            r3.a((com.sumsub.sns.core.data.model.g.d) r0)     // Catch:{ Exception -> 0x0046 }
            r6 = r2
            r3 = r5
        L_0x01ff:
            com.sumsub.sns.core.data.model.SNSSDKState r0 = com.sumsub.sns.core.data.model.k.a(r3, r4)     // Catch:{ Exception -> 0x0091 }
            if (r0 == 0) goto L_0x020a
            com.sumsub.sns.core.data.source.common.a r2 = r6.f34864a     // Catch:{ Exception -> 0x0091 }
            r2.a((com.sumsub.sns.core.data.model.SNSSDKState) r0)     // Catch:{ Exception -> 0x0091 }
        L_0x020a:
            com.sumsub.log.a r7 = com.sumsub.log.a.f32454a     // Catch:{ Exception -> 0x0091 }
            java.lang.String r8 = com.sumsub.log.c.a(r6)     // Catch:{ Exception -> 0x0091 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0091 }
            r0.<init>()     // Catch:{ Exception -> 0x0091 }
            java.lang.String r2 = r6.f34867d     // Catch:{ Exception -> 0x0091 }
            r0.append(r2)     // Catch:{ Exception -> 0x0091 }
            java.lang.String r2 = ": finished"
            r0.append(r2)     // Catch:{ Exception -> 0x0091 }
            java.lang.String r9 = r0.toString()     // Catch:{ Exception -> 0x0091 }
            r10 = 0
            r11 = 4
            r12 = 0
            wg.a.d(r7, r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x0091 }
            sk.t$a r0 = sk.t.f39789b     // Catch:{ Exception -> 0x0091 }
            com.sumsub.sns.domain.e$a r0 = new com.sumsub.sns.domain.e$a     // Catch:{ Exception -> 0x0091 }
            r0.<init>(r3, r4)     // Catch:{ Exception -> 0x0091 }
            java.lang.Object r0 = sk.t.b(r0)     // Catch:{ Exception -> 0x0091 }
            goto L_0x0263
        L_0x0235:
            r0 = move-exception
            r2 = r1
        L_0x0237:
            com.sumsub.log.a r3 = com.sumsub.log.a.f32454a
            java.lang.String r4 = com.sumsub.log.c.a(r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r2.f34867d
            r5.append(r6)
            java.lang.String r6 = ": finished with error"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r3.v(r4, r5, r0)
            sk.t$a r3 = sk.t.f39789b
            com.sumsub.sns.core.data.source.common.a r2 = r2.f34864a
            java.lang.Exception r0 = com.sumsub.sns.core.domain.base.d.a(r2, r0)
            java.lang.Object r0 = sk.u.a(r0)
            java.lang.Object r0 = sk.t.b(r0)
        L_0x0263:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.e.a(boolean, kotlin.coroutines.d):java.lang.Object");
    }

    public static /* synthetic */ Object a(e eVar, boolean z10, kotlin.coroutines.d dVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return eVar.a(z10, dVar);
    }
}
