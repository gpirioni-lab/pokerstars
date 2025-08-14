package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.source.dynamic.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J6\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HBø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0006\u0010\u0014\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/domain/d;", "", "", "", "imageIds", "Lsk/t;", "a", "(Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "c", "()Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "b", "Lcom/sumsub/sns/core/data/source/common/a;", "()Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/applicant/b;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "()Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/applicant/b;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f34853a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f34854b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.applicant.b f34855c;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.domain.DeleteDocumentImagesUseCase", f = "DeleteDocumentImagesUseCase.kt", l = {17, 21}, m = "invoke-gIAlu-s")
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34856a;

        /* renamed from: b  reason: collision with root package name */
        Object f34857b;

        /* renamed from: c  reason: collision with root package name */
        Object f34858c;

        /* renamed from: d  reason: collision with root package name */
        Object f34859d;

        /* renamed from: e  reason: collision with root package name */
        Object f34860e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f34861f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ d f34862g;

        /* renamed from: h  reason: collision with root package name */
        int f34863h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d dVar, kotlin.coroutines.d<? super a> dVar2) {
            super(dVar2);
            this.f34862g = dVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34861f = obj;
            this.f34863h |= Integer.MIN_VALUE;
            Object a10 = this.f34862g.a((List<String>) null, this);
            return a10 == d.f() ? a10 : t.a(a10);
        }
    }

    public d(@NotNull b bVar, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.applicant.b bVar2) {
        this.f34853a = bVar;
        this.f34854b = aVar;
        this.f34855c = bVar2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008e A[Catch:{ Exception -> 0x00b9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b4 A[SYNTHETIC, Splitter:B:40:0x00b4] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<? extends java.util.List<java.lang.String>>> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.sumsub.sns.domain.d.a
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.sumsub.sns.domain.d$a r0 = (com.sumsub.sns.domain.d.a) r0
            int r1 = r0.f34863h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34863h = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.domain.d$a r0 = new com.sumsub.sns.domain.d$a
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f34861f
            java.lang.Object r7 = vk.d.f()
            int r1 = r0.f34863h
            r8 = 2
            r2 = 1
            if (r1 == 0) goto L_0x005c
            if (r1 == r2) goto L_0x004c
            if (r1 != r8) goto L_0x0044
            java.lang.Object r11 = r0.f34860e
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r1 = r0.f34859d
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r2 = r0.f34858c
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r3 = r0.f34857b
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r0.f34856a
            com.sumsub.sns.domain.d r4 = (com.sumsub.sns.domain.d) r4
            sk.u.b(r12)     // Catch:{ Exception -> 0x0041 }
            goto L_0x00af
        L_0x0041:
            r11 = move-exception
            goto L_0x00bf
        L_0x0044:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x004c:
            java.lang.Object r11 = r0.f34857b
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r1 = r0.f34856a
            com.sumsub.sns.domain.d r1 = (com.sumsub.sns.domain.d) r1
            sk.u.b(r12)     // Catch:{ Exception -> 0x0058 }
            goto L_0x0075
        L_0x0058:
            r11 = move-exception
            r4 = r1
            goto L_0x00bf
        L_0x005c:
            sk.u.b(r12)
            com.sumsub.sns.core.data.source.dynamic.b r1 = r10.f34853a     // Catch:{ Exception -> 0x00bd }
            r12 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r0.f34856a = r10     // Catch:{ Exception -> 0x00bd }
            r0.f34857b = r11     // Catch:{ Exception -> 0x00bd }
            r0.f34863h = r2     // Catch:{ Exception -> 0x00bd }
            r2 = r12
            r4 = r0
            java.lang.Object r12 = ih.a.a(r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x00bd }
            if (r12 != r7) goto L_0x0074
            return r7
        L_0x0074:
            r1 = r10
        L_0x0075:
            com.sumsub.sns.core.data.model.g r12 = (com.sumsub.sns.core.data.model.g) r12     // Catch:{ Exception -> 0x0058 }
            java.lang.String r12 = r12.z()     // Catch:{ Exception -> 0x0058 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ Exception -> 0x0058 }
            r2.<init>()     // Catch:{ Exception -> 0x0058 }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ Exception -> 0x0058 }
            r3 = r12
            r9 = r1
            r1 = r11
            r11 = r9
        L_0x0088:
            boolean r12 = r1.hasNext()     // Catch:{ Exception -> 0x00b9 }
            if (r12 == 0) goto L_0x00b4
            java.lang.Object r12 = r1.next()     // Catch:{ Exception -> 0x00b9 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x00b9 }
            com.sumsub.sns.core.data.source.applicant.b r4 = r11.f34855c     // Catch:{ Exception -> 0x00b9 }
            int r5 = java.lang.Integer.parseInt(r12)     // Catch:{ Exception -> 0x00b9 }
            r0.f34856a = r11     // Catch:{ Exception -> 0x00b9 }
            r0.f34857b = r3     // Catch:{ Exception -> 0x00b9 }
            r0.f34858c = r2     // Catch:{ Exception -> 0x00b9 }
            r0.f34859d = r1     // Catch:{ Exception -> 0x00b9 }
            r0.f34860e = r12     // Catch:{ Exception -> 0x00b9 }
            r0.f34863h = r8     // Catch:{ Exception -> 0x00b9 }
            java.lang.Object r4 = r4.a((java.lang.String) r3, (int) r5, (kotlin.coroutines.d<? super kotlin.Unit>) r0)     // Catch:{ Exception -> 0x00b9 }
            if (r4 != r7) goto L_0x00ad
            return r7
        L_0x00ad:
            r4 = r11
            r11 = r12
        L_0x00af:
            r2.add(r11)     // Catch:{ Exception -> 0x0041 }
            r11 = r4
            goto L_0x0088
        L_0x00b4:
            java.lang.Object r11 = sk.t.b(r2)     // Catch:{ Exception -> 0x00b9 }
            return r11
        L_0x00b9:
            r12 = move-exception
            r4 = r11
            r11 = r12
            goto L_0x00bf
        L_0x00bd:
            r11 = move-exception
            r4 = r10
        L_0x00bf:
            sk.t$a r12 = sk.t.f39789b
            com.sumsub.sns.core.data.source.common.a r12 = r4.f34854b
            java.lang.Exception r11 = com.sumsub.sns.core.domain.base.d.a(r12, r11)
            java.lang.Object r11 = sk.u.a(r11)
            java.lang.Object r11 = sk.t.b(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.d.a(java.util.List, kotlin.coroutines.d):java.lang.Object");
    }
}
