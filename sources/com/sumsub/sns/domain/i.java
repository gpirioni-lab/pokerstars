package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.source.applicant.b;
import com.sumsub.sns.core.data.source.applicant.remote.t;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002HBø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/domain/i;", "", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "questionnaire", "Lsk/t;", "Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "a", "(Lcom/sumsub/sns/core/data/source/applicant/remote/t;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/b;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f34922a;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.domain.SubmitQuestionnaireUseCase", f = "SubmitQuestionnaireUseCase.kt", l = {15}, m = "invoke-gIAlu-s")
    static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34923a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i f34924b;

        /* renamed from: c  reason: collision with root package name */
        int f34925c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(i iVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f34924b = iVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34923a = obj;
            this.f34925c |= Integer.MIN_VALUE;
            Object a10 = this.f34924b.a((t) null, this);
            return a10 == d.f() ? a10 : sk.t.a(a10);
        }
    }

    public i(@NotNull b bVar) {
        this.f34922a = bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.source.applicant.remote.t r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<com.sumsub.sns.core.data.source.applicant.remote.r>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.sumsub.sns.domain.i.a
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.sumsub.sns.domain.i$a r0 = (com.sumsub.sns.domain.i.a) r0
            int r1 = r0.f34925c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34925c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.domain.i$a r0 = new com.sumsub.sns.domain.i$a
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f34923a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34925c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r6)     // Catch:{ Exception -> 0x0046 }
            goto L_0x003f
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            sk.u.b(r6)
            com.sumsub.sns.core.data.source.applicant.b r6 = r4.f34922a     // Catch:{ Exception -> 0x0046 }
            r0.f34925c = r3     // Catch:{ Exception -> 0x0046 }
            java.lang.Object r6 = r6.a(r5, r0)     // Catch:{ Exception -> 0x0046 }
            if (r6 != r1) goto L_0x003f
            return r1
        L_0x003f:
            com.sumsub.sns.core.data.source.applicant.remote.r r6 = (com.sumsub.sns.core.data.source.applicant.remote.r) r6     // Catch:{ Exception -> 0x0046 }
            java.lang.Object r5 = sk.t.b(r6)     // Catch:{ Exception -> 0x0046 }
            goto L_0x0051
        L_0x0046:
            r5 = move-exception
            sk.t$a r6 = sk.t.f39789b
            java.lang.Object r5 = sk.u.a(r5)
            java.lang.Object r5 = sk.t.b(r5)
        L_0x0051:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.i.a(com.sumsub.sns.core.data.source.applicant.remote.t, kotlin.coroutines.d):java.lang.Object");
    }
}
