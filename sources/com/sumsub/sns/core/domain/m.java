package com.sumsub.sns.core.domain;

import com.sumsub.sns.core.data.model.e;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J+\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/core/domain/m;", "Lcom/sumsub/sns/core/domain/base/b;", "Lcom/sumsub/sns/core/data/model/e;", "Lcom/sumsub/sns/core/domain/m$a;", "params", "Lcom/sumsub/sns/core/domain/model/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "(Lcom/sumsub/sns/core/domain/m$a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "b", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "Lcom/sumsub/sns/core/a;", "serviceLocator", "(Lcom/sumsub/sns/core/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class m extends com.sumsub.sns.core.domain.base.b<e, a> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.dynamic.b f34564b;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/core/domain/m$a;", "", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.domain.GetConfigUseCase", f = "GetConfigUseCase.kt", l = {23, 26}, m = "run")
    static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34565a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34566b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ m f34567c;

        /* renamed from: d  reason: collision with root package name */
        int f34568d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(m mVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f34567c = mVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34566b = obj;
            this.f34568d |= Integer.MIN_VALUE;
            return this.f34567c.b((a) null, this);
        }
    }

    public m(@NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        super(aVar);
        this.f34564b = bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.domain.m.a r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.domain.model.a<? extends java.lang.Exception, com.sumsub.sns.core.data.model.e>> r7) {
        /*
            r5 = this;
            boolean r6 = r7 instanceof com.sumsub.sns.core.domain.m.b
            if (r6 == 0) goto L_0x0013
            r6 = r7
            com.sumsub.sns.core.domain.m$b r6 = (com.sumsub.sns.core.domain.m.b) r6
            int r0 = r6.f34568d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L_0x0013
            int r0 = r0 - r1
            r6.f34568d = r0
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.domain.m$b r6 = new com.sumsub.sns.core.domain.m$b
            r6.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r6.f34566b
            java.lang.Object r0 = vk.d.f()
            int r1 = r6.f34568d
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x003f
            if (r1 == r4) goto L_0x0035
            if (r1 != r3) goto L_0x002d
            sk.u.b(r7)
            goto L_0x0066
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            java.lang.Object r1 = r6.f34565a
            com.sumsub.sns.core.domain.m r1 = (com.sumsub.sns.core.domain.m) r1
            sk.u.b(r7)     // Catch:{ Exception -> 0x003d }
            goto L_0x0051
        L_0x003d:
            r7 = move-exception
            goto L_0x005b
        L_0x003f:
            sk.u.b(r7)
            com.sumsub.sns.core.data.source.dynamic.b r7 = r5.f34564b     // Catch:{ Exception -> 0x0059 }
            r1 = 0
            r6.f34565a = r5     // Catch:{ Exception -> 0x0059 }
            r6.f34568d = r4     // Catch:{ Exception -> 0x0059 }
            java.lang.Object r7 = ih.a.b(r7, r1, r6, r4, r2)     // Catch:{ Exception -> 0x0059 }
            if (r7 != r0) goto L_0x0050
            return r0
        L_0x0050:
            r1 = r5
        L_0x0051:
            com.sumsub.sns.core.data.model.e r7 = (com.sumsub.sns.core.data.model.e) r7     // Catch:{ Exception -> 0x003d }
            com.sumsub.sns.core.domain.model.a$b r4 = new com.sumsub.sns.core.domain.model.a$b     // Catch:{ Exception -> 0x003d }
            r4.<init>(r7)     // Catch:{ Exception -> 0x003d }
            return r4
        L_0x0059:
            r7 = move-exception
            r1 = r5
        L_0x005b:
            r6.f34565a = r2
            r6.f34568d = r3
            java.lang.Object r7 = r1.a((java.lang.Exception) r7, (kotlin.coroutines.d<? super java.lang.Exception>) r6)
            if (r7 != r0) goto L_0x0066
            return r0
        L_0x0066:
            com.sumsub.sns.core.domain.model.a$a r6 = new com.sumsub.sns.core.domain.model.a$a
            r6.<init>(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.m.b(com.sumsub.sns.core.domain.m$a, kotlin.coroutines.d):java.lang.Object");
    }

    public m(@NotNull com.sumsub.sns.core.a aVar) {
        this(aVar.k(), aVar.m());
    }
}
