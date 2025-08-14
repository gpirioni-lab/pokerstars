package com.sumsub.sns.core.domain;

import com.sumsub.sns.core.data.model.b;
import com.sumsub.sns.core.data.model.g;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011J2\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004HBø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0007\u0010\u000b\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/domain/o;", "", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/b;", "agreement", "Lsk/t;", "a", "(Lcom/sumsub/sns/core/data/model/g;Lcom/sumsub/sns/core/data/model/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/common/a;", "Lcom/sumsub/sns/core/data/source/common/a;", "()Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;)V", "Lcom/sumsub/sns/core/a;", "serviceLocator", "(Lcom/sumsub/sns/core/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f34580a;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.domain.SendAgreementUseCase", f = "SendAgreementUseCase.kt", l = {19}, m = "invoke-0E7RQCE")
    static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34581a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34582b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ o f34583c;

        /* renamed from: d  reason: collision with root package name */
        int f34584d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(o oVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f34583c = oVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34582b = obj;
            this.f34584d |= Integer.MIN_VALUE;
            Object a10 = this.f34583c.a((g) null, (b) null, this);
            return a10 == d.f() ? a10 : t.a(a10);
        }
    }

    public o(@NotNull com.sumsub.sns.core.data.source.common.a aVar) {
        this.f34580a = aVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: com.sumsub.sns.core.data.model.g} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.g r6, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.b r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<com.sumsub.sns.core.data.model.g>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.sumsub.sns.core.domain.o.a
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.sumsub.sns.core.domain.o$a r0 = (com.sumsub.sns.core.domain.o.a) r0
            int r1 = r0.f34584d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34584d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.domain.o$a r0 = new com.sumsub.sns.core.domain.o$a
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f34582b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34584d
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r6 = r0.f34581a
            com.sumsub.sns.core.domain.o r6 = (com.sumsub.sns.core.domain.o) r6
            sk.u.b(r8)     // Catch:{ Exception -> 0x002d }
            goto L_0x0050
        L_0x002d:
            r7 = move-exception
            goto L_0x0064
        L_0x002f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0037:
            sk.u.b(r8)
            sk.t$a r8 = sk.t.f39789b     // Catch:{ Exception -> 0x0062 }
            com.sumsub.sns.core.data.model.b r8 = r6.q()     // Catch:{ Exception -> 0x0062 }
            if (r8 != 0) goto L_0x0057
            com.sumsub.sns.core.data.source.common.a r8 = r5.f34580a     // Catch:{ Exception -> 0x0062 }
            r0.f34581a = r5     // Catch:{ Exception -> 0x0062 }
            r0.f34584d = r3     // Catch:{ Exception -> 0x0062 }
            java.lang.Object r8 = r8.a((com.sumsub.sns.core.data.model.g) r6, (com.sumsub.sns.core.data.model.b) r7, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g>) r0)     // Catch:{ Exception -> 0x0062 }
            if (r8 != r1) goto L_0x004f
            return r1
        L_0x004f:
            r6 = r5
        L_0x0050:
            r7 = r8
            com.sumsub.sns.core.data.model.g r7 = (com.sumsub.sns.core.data.model.g) r7     // Catch:{ Exception -> 0x002d }
            r4 = r7
            r7 = r6
            r6 = r4
            goto L_0x0058
        L_0x0057:
            r7 = r5
        L_0x0058:
            java.lang.Object r6 = sk.t.b(r6)     // Catch:{ Exception -> 0x005d }
            goto L_0x0074
        L_0x005d:
            r6 = move-exception
            r4 = r7
            r7 = r6
            r6 = r4
            goto L_0x0064
        L_0x0062:
            r7 = move-exception
            r6 = r5
        L_0x0064:
            sk.t$a r8 = sk.t.f39789b
            com.sumsub.sns.core.data.source.common.a r6 = r6.f34580a
            java.lang.Exception r6 = com.sumsub.sns.core.domain.base.d.a(r6, r7)
            java.lang.Object r6 = sk.u.a(r6)
            java.lang.Object r6 = sk.t.b(r6)
        L_0x0074:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.o.a(com.sumsub.sns.core.data.model.g, com.sumsub.sns.core.data.model.b, kotlin.coroutines.d):java.lang.Object");
    }

    public o(@NotNull com.sumsub.sns.core.a aVar) {
        this(aVar.k());
    }
}
