package com.sumsub.sns.core.domain;

import com.sumsub.sns.core.data.source.settings.b;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002HBø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/domain/i;", "", "", "verificationId", "code", "Lsk/t;", "Lcom/sumsub/sns/core/data/source/applicant/remote/v;", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/settings/b;", "Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lcom/sumsub/sns/core/data/source/applicant/b;", "b", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/settings/b;Lcom/sumsub/sns/core/data/source/applicant/b;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f34546a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.applicant.b f34547b;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.domain.CheckCodeUseCase", f = "CheckCodeUseCase.kt", l = {15}, m = "invoke-0E7RQCE")
    static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34548a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i f34549b;

        /* renamed from: c  reason: collision with root package name */
        int f34550c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(i iVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f34549b = iVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34548a = obj;
            this.f34550c |= Integer.MIN_VALUE;
            Object a10 = this.f34549b.a((String) null, (String) null, this);
            return a10 == d.f() ? a10 : t.a(a10);
        }
    }

    public i(@NotNull b bVar, @NotNull com.sumsub.sns.core.data.source.applicant.b bVar2) {
        this.f34546a = bVar;
        this.f34547b = bVar2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<com.sumsub.sns.core.data.source.applicant.remote.v>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.sumsub.sns.core.domain.i.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.sumsub.sns.core.domain.i$a r0 = (com.sumsub.sns.core.domain.i.a) r0
            int r1 = r0.f34550c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34550c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.domain.i$a r0 = new com.sumsub.sns.core.domain.i$a
            r0.<init>(r4, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f34548a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34550c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r7)     // Catch:{ Exception -> 0x004c }
            goto L_0x0045
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            sk.u.b(r7)
            com.sumsub.sns.core.data.source.settings.b r7 = r4.f34546a     // Catch:{ Exception -> 0x004c }
            java.lang.String r7 = r7.d()     // Catch:{ Exception -> 0x004c }
            com.sumsub.sns.core.data.source.applicant.b r2 = r4.f34547b     // Catch:{ Exception -> 0x004c }
            r0.f34550c = r3     // Catch:{ Exception -> 0x004c }
            java.lang.Object r7 = r2.a((java.lang.String) r7, (java.lang.String) r5, (java.lang.String) r6, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.applicant.remote.v>) r0)     // Catch:{ Exception -> 0x004c }
            if (r7 != r1) goto L_0x0045
            return r1
        L_0x0045:
            com.sumsub.sns.core.data.source.applicant.remote.v r7 = (com.sumsub.sns.core.data.source.applicant.remote.v) r7     // Catch:{ Exception -> 0x004c }
            java.lang.Object r5 = sk.t.b(r7)     // Catch:{ Exception -> 0x004c }
            goto L_0x0057
        L_0x004c:
            r5 = move-exception
            sk.t$a r6 = sk.t.f39789b
            java.lang.Object r5 = sk.u.a(r5)
            java.lang.Object r5 = sk.t.b(r5)
        L_0x0057:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.i.a(java.lang.String, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }
}
