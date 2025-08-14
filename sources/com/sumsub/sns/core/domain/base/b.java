package com.sumsub.sns.core.domain.base;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u00002\u00020\u0003B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0004\u001a\u00028\u0001H¦@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ+\u0010\n\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0004\u001a\u00028\u0001HBø\u0001\u0000¢\u0006\u0004\b\n\u0010\tJ#\u0010\n\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u000b\u001a\u00060\u0006j\u0002`\u0007H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\fR\u001a\u0010\u0010\u001a\u00020\r8\u0004X\u0004¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\n\u0010\u000f\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/core/domain/base/b;", "Type", "Params", "", "params", "Lcom/sumsub/sns/core/domain/model/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "b", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "a", "exception", "(Ljava/lang/Exception;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/common/a;", "Lcom/sumsub/sns/core/data/source/common/a;", "()Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class b<Type, Params> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f34491a;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.domain.base.BaseUseCase", f = "BaseUseCase.kt", l = {12, 14}, m = "invoke$suspendImpl")
    static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34492a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34493b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b<Type, Params> f34494c;

        /* renamed from: d  reason: collision with root package name */
        int f34495d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(b<? extends Type, ? super Params> bVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f34494c = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34493b = obj;
            this.f34495d |= Integer.MIN_VALUE;
            return b.a(this.f34494c, (Object) null, this);
        }
    }

    public b(@NotNull com.sumsub.sns.core.data.source.common.a aVar) {
        this.f34491a = aVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final com.sumsub.sns.core.data.source.common.a a() {
        return this.f34491a;
    }

    public Object a(Params params, @NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.domain.model.a<? extends Exception, ? extends Type>> dVar) {
        return a(this, params, dVar);
    }

    public abstract Object b(Params params, @NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.domain.model.a<? extends Exception, ? extends Type>> dVar);

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object a(com.sumsub.sns.core.domain.base.b r5, java.lang.Object r6, kotlin.coroutines.d r7) {
        /*
            boolean r0 = r7 instanceof com.sumsub.sns.core.domain.base.b.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.sumsub.sns.core.domain.base.b$a r0 = (com.sumsub.sns.core.domain.base.b.a) r0
            int r1 = r0.f34495d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34495d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.domain.base.b$a r0 = new com.sumsub.sns.core.domain.base.b$a
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f34493b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34495d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            sk.u.b(r7)
            goto L_0x005a
        L_0x002c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0034:
            java.lang.Object r5 = r0.f34492a
            com.sumsub.sns.core.domain.base.b r5 = (com.sumsub.sns.core.domain.base.b) r5
            sk.u.b(r7)     // Catch:{ Exception -> 0x004d }
            goto L_0x004a
        L_0x003c:
            sk.u.b(r7)
            r0.f34492a = r5     // Catch:{ Exception -> 0x004d }
            r0.f34495d = r4     // Catch:{ Exception -> 0x004d }
            java.lang.Object r7 = r5.b(r6, r0)     // Catch:{ Exception -> 0x004d }
            if (r7 != r1) goto L_0x004a
            return r1
        L_0x004a:
            com.sumsub.sns.core.domain.model.a r7 = (com.sumsub.sns.core.domain.model.a) r7     // Catch:{ Exception -> 0x004d }
            goto L_0x0060
        L_0x004d:
            r6 = move-exception
            r7 = 0
            r0.f34492a = r7
            r0.f34495d = r3
            java.lang.Object r7 = r5.a((java.lang.Exception) r6, (kotlin.coroutines.d<? super java.lang.Exception>) r0)
            if (r7 != r1) goto L_0x005a
            return r1
        L_0x005a:
            com.sumsub.sns.core.domain.model.a$a r5 = new com.sumsub.sns.core.domain.model.a$a
            r5.<init>(r7)
            r7 = r5
        L_0x0060:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.base.b.a(com.sumsub.sns.core.domain.base.b, java.lang.Object, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    public final Object a(@NotNull Exception exc, @NotNull kotlin.coroutines.d<? super Exception> dVar) {
        return d.a(this.f34491a, exc);
    }
}
