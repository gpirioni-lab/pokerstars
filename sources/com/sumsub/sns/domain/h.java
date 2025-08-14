package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.source.applicant.remote.r;
import com.sumsub.sns.core.data.source.applicant.remote.t;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HBø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/domain/h;", "", "Lsk/t;", "Lcom/sumsub/sns/domain/h$a;", "a", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "b", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/b;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "Lcom/sumsub/sns/core/a;", "serviceLocator", "(Lcom/sumsub/sns/core/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.applicant.b f34913a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.dynamic.b f34914b;

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/domain/h$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "a", "Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "c", "()Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "questionnaireResponse", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "b", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "d", "()Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "questionnaireSubmitModel", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/r;Lcom/sumsub/sns/core/data/source/applicant/remote/t;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final r f34915a;

        /* renamed from: b  reason: collision with root package name */
        private final t f34916b;

        public a(@NotNull r rVar, t tVar) {
            this.f34915a = rVar;
            this.f34916b = tVar;
        }

        @NotNull
        public final r c() {
            return this.f34915a;
        }

        public final t d() {
            return this.f34916b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f34915a, aVar.f34915a) && Intrinsics.a(this.f34916b, aVar.f34916b);
        }

        public int hashCode() {
            int hashCode = this.f34915a.hashCode() * 31;
            t tVar = this.f34916b;
            return hashCode + (tVar == null ? 0 : tVar.hashCode());
        }

        @NotNull
        public String toString() {
            return "QuestionnaireInfo(questionnaireResponse=" + this.f34915a + ", questionnaireSubmitModel=" + this.f34916b + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.domain.RequestQuestionnaireUseCase", f = "RequestQuestionnaireUseCase.kt", l = {25, 32}, m = "invoke-IoAF18A")
    static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34917a;

        /* renamed from: b  reason: collision with root package name */
        Object f34918b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f34919c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ h f34920d;

        /* renamed from: e  reason: collision with root package name */
        int f34921e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(h hVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f34920d = hVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34919c = obj;
            this.f34921e |= Integer.MIN_VALUE;
            Object a10 = this.f34920d.a(this);
            return a10 == d.f() ? a10 : sk.t.a(a10);
        }
    }

    public h(@NotNull com.sumsub.sns.core.data.source.applicant.b bVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar2) {
        this.f34913a = bVar;
        this.f34914b = bVar2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0076 A[Catch:{ Exception -> 0x00c1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007b A[Catch:{ Exception -> 0x00c1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007e A[Catch:{ Exception -> 0x00c1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x008b A[Catch:{ Exception -> 0x00c1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b5 A[Catch:{ Exception -> 0x00c1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<com.sumsub.sns.domain.h.a>> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.sumsub.sns.domain.h.b
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.sumsub.sns.domain.h$b r0 = (com.sumsub.sns.domain.h.b) r0
            int r1 = r0.f34921e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34921e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.domain.h$b r0 = new com.sumsub.sns.domain.h$b
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f34919c
            java.lang.Object r7 = vk.d.f()
            int r1 = r0.f34921e
            r8 = 2
            r9 = 1
            if (r1 == 0) goto L_0x0045
            if (r1 == r9) goto L_0x003d
            if (r1 != r8) goto L_0x0035
            java.lang.Object r1 = r0.f34918b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f34917a
            com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0
            sk.u.b(r12)     // Catch:{ Exception -> 0x00c1 }
            goto L_0x009e
        L_0x0035:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x003d:
            java.lang.Object r1 = r0.f34917a
            com.sumsub.sns.domain.h r1 = (com.sumsub.sns.domain.h) r1
            sk.u.b(r12)     // Catch:{ Exception -> 0x00c1 }
            goto L_0x005b
        L_0x0045:
            sk.u.b(r12)
            com.sumsub.sns.core.data.source.dynamic.b r1 = r11.f34914b     // Catch:{ Exception -> 0x00c1 }
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r0.f34917a = r11     // Catch:{ Exception -> 0x00c1 }
            r0.f34921e = r9     // Catch:{ Exception -> 0x00c1 }
            r4 = r0
            java.lang.Object r12 = ih.a.a(r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x00c1 }
            if (r12 != r7) goto L_0x005a
            return r7
        L_0x005a:
            r1 = r11
        L_0x005b:
            com.sumsub.sns.core.data.model.g r12 = (com.sumsub.sns.core.data.model.g) r12     // Catch:{ Exception -> 0x00c1 }
            java.lang.String r2 = r12.z()     // Catch:{ Exception -> 0x00c1 }
            com.sumsub.sns.core.data.model.DocumentType r3 = new com.sumsub.sns.core.data.model.DocumentType     // Catch:{ Exception -> 0x00c1 }
            java.lang.String r4 = "QUESTIONNAIRE"
            r3.<init>(r4)     // Catch:{ Exception -> 0x00c1 }
            com.sumsub.sns.core.data.model.g$c$a r3 = r12.a((com.sumsub.sns.core.data.model.DocumentType) r3)     // Catch:{ Exception -> 0x00c1 }
            if (r3 == 0) goto L_0x0074
            java.lang.String r4 = r3.o()     // Catch:{ Exception -> 0x00c1 }
            if (r4 != 0) goto L_0x007c
        L_0x0074:
            if (r3 == 0) goto L_0x007b
            java.lang.String r4 = r3.n()     // Catch:{ Exception -> 0x00c1 }
            goto L_0x007c
        L_0x007b:
            r4 = 0
        L_0x007c:
            if (r4 == 0) goto L_0x0087
            int r3 = r4.length()     // Catch:{ Exception -> 0x00c1 }
            if (r3 != 0) goto L_0x0085
            goto L_0x0087
        L_0x0085:
            r3 = 0
            goto L_0x0088
        L_0x0087:
            r3 = 1
        L_0x0088:
            r3 = r3 ^ r9
            if (r3 == 0) goto L_0x00b5
            com.sumsub.sns.core.data.source.applicant.b r1 = r1.f34913a     // Catch:{ Exception -> 0x00c1 }
            r0.f34917a = r12     // Catch:{ Exception -> 0x00c1 }
            r0.f34918b = r2     // Catch:{ Exception -> 0x00c1 }
            r0.f34921e = r8     // Catch:{ Exception -> 0x00c1 }
            java.lang.Object r0 = r1.e(r4, r0)     // Catch:{ Exception -> 0x00c1 }
            if (r0 != r7) goto L_0x009a
            return r7
        L_0x009a:
            r1 = r2
            r10 = r0
            r0 = r12
            r12 = r10
        L_0x009e:
            com.sumsub.sns.core.data.source.applicant.remote.r r12 = (com.sumsub.sns.core.data.source.applicant.remote.r) r12     // Catch:{ Exception -> 0x00c1 }
            sk.t$a r2 = sk.t.f39789b     // Catch:{ Exception -> 0x00c1 }
            com.sumsub.sns.domain.h$a r2 = new com.sumsub.sns.domain.h$a     // Catch:{ Exception -> 0x00c1 }
            com.sumsub.sns.core.data.source.applicant.remote.t r3 = new com.sumsub.sns.core.data.source.applicant.remote.t     // Catch:{ Exception -> 0x00c1 }
            java.util.List r0 = r0.F()     // Catch:{ Exception -> 0x00c1 }
            r3.<init>(r1, r0)     // Catch:{ Exception -> 0x00c1 }
            r2.<init>(r12, r3)     // Catch:{ Exception -> 0x00c1 }
            java.lang.Object r12 = sk.t.b(r2)     // Catch:{ Exception -> 0x00c1 }
            goto L_0x00cc
        L_0x00b5:
            java.lang.String r12 = "Failed requirement."
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x00c1 }
            java.lang.String r12 = r12.toString()     // Catch:{ Exception -> 0x00c1 }
            r0.<init>(r12)     // Catch:{ Exception -> 0x00c1 }
            throw r0     // Catch:{ Exception -> 0x00c1 }
        L_0x00c1:
            r12 = move-exception
            sk.t$a r0 = sk.t.f39789b
            java.lang.Object r12 = sk.u.a(r12)
            java.lang.Object r12 = sk.t.b(r12)
        L_0x00cc:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.h.a(kotlin.coroutines.d):java.lang.Object");
    }

    public h(@NotNull com.sumsub.sns.core.a aVar) {
        this(aVar.e(), aVar.m());
    }
}
