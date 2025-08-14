package com.sumsub.sns.geo.domain;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b \u0010!J#\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007JH\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bHBø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"Lcom/sumsub/sns/geo/domain/b;", "", "", "applicantId", "documentType", "", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "latitude", "longitude", "", "accuracy", "Lsk/t;", "", "Lcom/sumsub/sns/geo/model/a;", "(Ljava/lang/String;DDFLkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "b", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "c", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lzn/a;", "d", "Lzn/a;", "json", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/b;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lzn/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.applicant.b f34975a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f34976b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.dynamic.b f34977c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final zn.a f34978d;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.geo.domain.GetLocationUseCase", f = "GetLocationUseCase.kt", l = {65, 67}, m = "clearImagesIfNeeded")
    static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34979a;

        /* renamed from: b  reason: collision with root package name */
        Object f34980b;

        /* renamed from: c  reason: collision with root package name */
        Object f34981c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f34982d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f34983e;

        /* renamed from: f  reason: collision with root package name */
        int f34984f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(b bVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f34983e = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34982d = obj;
            this.f34984f |= Integer.MIN_VALUE;
            return this.f34983e.a((String) null, (String) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.geo.domain.GetLocationUseCase", f = "GetLocationUseCase.kt", l = {31, 47, 49}, m = "invoke-yxL6bBk")
    /* renamed from: com.sumsub.sns.geo.domain.b$b  reason: collision with other inner class name */
    static final class C0589b extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34985a;

        /* renamed from: b  reason: collision with root package name */
        Object f34986b;

        /* renamed from: c  reason: collision with root package name */
        Object f34987c;

        /* renamed from: d  reason: collision with root package name */
        Object f34988d;

        /* renamed from: e  reason: collision with root package name */
        double f34989e;

        /* renamed from: f  reason: collision with root package name */
        double f34990f;

        /* renamed from: g  reason: collision with root package name */
        float f34991g;

        /* renamed from: h  reason: collision with root package name */
        /* synthetic */ Object f34992h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ b f34993i;

        /* renamed from: j  reason: collision with root package name */
        int f34994j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0589b(b bVar, kotlin.coroutines.d<? super C0589b> dVar) {
            super(dVar);
            this.f34993i = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34992h = obj;
            this.f34994j |= Integer.MIN_VALUE;
            Object a10 = this.f34993i.a((String) null, 0.0d, 0.0d, 0.0f, this);
            return a10 == d.f() ? a10 : t.a(a10);
        }
    }

    public b(@NotNull com.sumsub.sns.core.data.source.applicant.b bVar, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar2, @NotNull zn.a aVar2) {
        this.f34975a = bVar;
        this.f34976b = aVar;
        this.f34977c = bVar2;
        this.f34978d = aVar2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c5 A[Catch:{ Exception -> 0x01f6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0199 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01b4 A[Catch:{ Exception -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r20, double r21, double r23, float r25, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<? extends java.util.List<com.sumsub.sns.geo.model.a>>> r26) {
        /*
            r19 = this;
            r1 = r19
            r0 = r26
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            boolean r3 = r0 instanceof com.sumsub.sns.geo.domain.b.C0589b
            if (r3 == 0) goto L_0x0019
            r3 = r0
            com.sumsub.sns.geo.domain.b$b r3 = (com.sumsub.sns.geo.domain.b.C0589b) r3
            int r4 = r3.f34994j
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f34994j = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.sns.geo.domain.b$b r3 = new com.sumsub.sns.geo.domain.b$b
            r3.<init>(r1, r0)
        L_0x001e:
            java.lang.Object r0 = r3.f34992h
            java.lang.Object r10 = vk.d.f()
            int r4 = r3.f34994j
            r11 = 3
            r5 = 1
            r13 = 2
            if (r4 == 0) goto L_0x0082
            if (r4 == r5) goto L_0x0066
            if (r4 == r13) goto L_0x004e
            if (r4 != r11) goto L_0x0046
            java.lang.Object r2 = r3.f34987c
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r4 = r3.f34986b
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r3 = r3.f34985a
            com.sumsub.sns.geo.domain.b r3 = (com.sumsub.sns.geo.domain.b) r3
            sk.u.b(r0)     // Catch:{ Exception -> 0x0043 }
            r8 = 0
            goto L_0x019d
        L_0x0043:
            r0 = move-exception
            goto L_0x01fb
        L_0x0046:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x004e:
            java.lang.Object r2 = r3.f34988d
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r3.f34987c
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r3.f34986b
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r3.f34985a
            com.sumsub.sns.geo.domain.b r6 = (com.sumsub.sns.geo.domain.b) r6
            sk.u.b(r0)     // Catch:{ Exception -> 0x01f6 }
            goto L_0x0185
        L_0x0063:
            r3 = r6
            goto L_0x01fb
        L_0x0066:
            float r4 = r3.f34991g
            double r5 = r3.f34990f
            double r7 = r3.f34989e
            java.lang.Object r9 = r3.f34986b
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r14 = r3.f34985a
            com.sumsub.sns.geo.domain.b r14 = (com.sumsub.sns.geo.domain.b) r14
            sk.u.b(r0)     // Catch:{ Exception -> 0x007e }
            r11 = r7
            r17 = r5
            r6 = r14
            r13 = r17
            goto L_0x00ad
        L_0x007e:
            r0 = move-exception
            r3 = r14
            goto L_0x01fb
        L_0x0082:
            sk.u.b(r0)
            com.sumsub.sns.core.data.source.dynamic.b r4 = r1.f34977c     // Catch:{ Exception -> 0x01f9 }
            r0 = 0
            r6 = 0
            r8 = 3
            r9 = 0
            r3.f34985a = r1     // Catch:{ Exception -> 0x01f9 }
            r14 = r20
            r3.f34986b = r14     // Catch:{ Exception -> 0x01f9 }
            r11 = r21
            r3.f34989e = r11     // Catch:{ Exception -> 0x01f9 }
            r13 = r23
            r3.f34990f = r13     // Catch:{ Exception -> 0x01f9 }
            r7 = r25
            r3.f34991g = r7     // Catch:{ Exception -> 0x01f9 }
            r3.f34994j = r5     // Catch:{ Exception -> 0x01f9 }
            r5 = r0
            r7 = r3
            java.lang.Object r0 = ih.a.a(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x01f9 }
            if (r0 != r10) goto L_0x00a8
            return r10
        L_0x00a8:
            r9 = r20
            r4 = r25
            r6 = r1
        L_0x00ad:
            com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0     // Catch:{ Exception -> 0x01f6 }
            java.lang.String r5 = r0.z()     // Catch:{ Exception -> 0x01f6 }
            com.sumsub.sns.core.data.model.g$c r0 = r0.G()     // Catch:{ Exception -> 0x01f6 }
            java.util.List r0 = r0.g()     // Catch:{ Exception -> 0x01f6 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x01f6 }
        L_0x00bf:
            boolean r7 = r0.hasNext()     // Catch:{ Exception -> 0x01f6 }
            if (r7 == 0) goto L_0x01ee
            java.lang.Object r7 = r0.next()     // Catch:{ Exception -> 0x01f6 }
            r8 = r7
            com.sumsub.sns.core.data.model.g$c$a r8 = (com.sumsub.sns.core.data.model.g.c.a) r8     // Catch:{ Exception -> 0x01f6 }
            com.sumsub.sns.core.data.model.DocumentType r8 = r8.m()     // Catch:{ Exception -> 0x01f6 }
            java.lang.String r8 = r8.c()     // Catch:{ Exception -> 0x01f6 }
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r9)     // Catch:{ Exception -> 0x01f6 }
            if (r8 == 0) goto L_0x01eb
            com.sumsub.sns.core.data.model.g$c$a r7 = (com.sumsub.sns.core.data.model.g.c.a) r7     // Catch:{ Exception -> 0x01f6 }
            java.util.List r0 = r7.l()     // Catch:{ Exception -> 0x01f6 }
            if (r0 != 0) goto L_0x00f4
            sk.t$a r0 = sk.t.f39789b     // Catch:{ Exception -> 0x01f6 }
            com.sumsub.sns.core.data.model.SNSInvalidCofigurationException r0 = new com.sumsub.sns.core.data.model.SNSInvalidCofigurationException     // Catch:{ Exception -> 0x01f6 }
            java.lang.String r2 = "Configuration error: no fields found"
            r0.<init>(r2)     // Catch:{ Exception -> 0x01f6 }
            java.lang.Object r0 = sk.u.a(r0)     // Catch:{ Exception -> 0x01f6 }
            java.lang.Object r0 = sk.t.b(r0)     // Catch:{ Exception -> 0x01f6 }
            return r0
        L_0x00f4:
            com.sumsub.sns.geo.model.b r7 = new com.sumsub.sns.geo.model.b     // Catch:{ Exception -> 0x01f6 }
            r20 = r7
            r21 = r11
            r23 = r13
            r25 = r4
            r20.<init>(r21, r23, r25)     // Catch:{ Exception -> 0x01f6 }
            zn.a r4 = r6.f34978d     // Catch:{ Exception -> 0x01f6 }
            bo.d r8 = r4.a()     // Catch:{ Exception -> 0x01f6 }
            java.lang.Class<com.sumsub.sns.geo.model.b> r11 = com.sumsub.sns.geo.model.b.class
            kotlin.reflect.p r11 = kotlin.jvm.internal.n0.n(r11)     // Catch:{ Exception -> 0x01f6 }
            wn.c r8 = wn.n.c(r8, r11)     // Catch:{ Exception -> 0x01f6 }
            java.lang.String r4 = r4.c(r8, r7)     // Catch:{ Exception -> 0x01f6 }
            r7 = 16
            java.lang.String r7 = kotlin.text.u.C1(r5, r7)     // Catch:{ Exception -> 0x01f6 }
            java.nio.charset.Charset r8 = kotlin.text.b.f43366b     // Catch:{ Exception -> 0x01f6 }
            byte[] r7 = r7.getBytes(r8)     // Catch:{ Exception -> 0x01f6 }
            byte[] r4 = r4.getBytes(r8)     // Catch:{ Exception -> 0x01f6 }
            byte[] r4 = com.sumsub.sns.core.common.j.b(r4, r7)     // Catch:{ Exception -> 0x01f6 }
            r7 = 2
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r7)     // Catch:{ Exception -> 0x01f6 }
            java.lang.String r7 = "data"
            kotlin.Pair r4 = sk.y.a(r7, r4)     // Catch:{ Exception -> 0x01f6 }
            java.util.Map r4 = kotlin.collections.m0.f(r4)     // Catch:{ Exception -> 0x01f6 }
            zn.a r7 = r6.f34978d     // Catch:{ Exception -> 0x01f6 }
            bo.d r11 = r7.a()     // Catch:{ Exception -> 0x01f6 }
            java.lang.Class<java.util.Map> r12 = java.util.Map.class
            kotlin.reflect.KTypeProjection$a r13 = kotlin.reflect.KTypeProjection.f39176c     // Catch:{ Exception -> 0x01f6 }
            kotlin.reflect.p r14 = kotlin.jvm.internal.n0.n(r2)     // Catch:{ Exception -> 0x01f6 }
            kotlin.reflect.KTypeProjection r14 = r13.d(r14)     // Catch:{ Exception -> 0x01f6 }
            kotlin.reflect.p r15 = kotlin.jvm.internal.n0.n(r2)     // Catch:{ Exception -> 0x01f6 }
            kotlin.reflect.p r2 = kotlin.jvm.internal.n0.g(r2)     // Catch:{ Exception -> 0x01f6 }
            kotlin.reflect.p r2 = kotlin.jvm.internal.n0.h(r15, r2)     // Catch:{ Exception -> 0x01f6 }
            kotlin.reflect.KTypeProjection r2 = r13.d(r2)     // Catch:{ Exception -> 0x01f6 }
            kotlin.reflect.p r2 = kotlin.jvm.internal.n0.p(r12, r14, r2)     // Catch:{ Exception -> 0x01f6 }
            wn.c r2 = wn.n.c(r11, r2)     // Catch:{ Exception -> 0x01f6 }
            java.lang.String r2 = r7.c(r2, r4)     // Catch:{ Exception -> 0x01f6 }
            com.sumsub.sns.core.data.source.applicant.b r4 = r6.f34975a     // Catch:{ Exception -> 0x01f6 }
            byte[] r2 = r2.getBytes(r8)     // Catch:{ Exception -> 0x01f6 }
            r3.f34985a = r6     // Catch:{ Exception -> 0x01f6 }
            r3.f34986b = r9     // Catch:{ Exception -> 0x01f6 }
            r3.f34987c = r5     // Catch:{ Exception -> 0x01f6 }
            r3.f34988d = r0     // Catch:{ Exception -> 0x01f6 }
            r7 = 2
            r3.f34994j = r7     // Catch:{ Exception -> 0x01f6 }
            java.lang.Object r2 = r4.a((java.lang.String) r5, (byte[]) r2, (kotlin.coroutines.d<? super java.util.Map<java.lang.String, ? extends java.lang.Object>>) r3)     // Catch:{ Exception -> 0x01f6 }
            if (r2 != r10) goto L_0x017e
            return r10
        L_0x017e:
            r4 = r5
            r5 = r9
            r17 = r2
            r2 = r0
            r0 = r17
        L_0x0185:
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ Exception -> 0x01f6 }
            r3.f34985a = r6     // Catch:{ Exception -> 0x01f6 }
            r3.f34986b = r2     // Catch:{ Exception -> 0x01f6 }
            r3.f34987c = r0     // Catch:{ Exception -> 0x01f6 }
            r8 = 0
            r3.f34988d = r8     // Catch:{ Exception -> 0x01f6 }
            r15 = 3
            r3.f34994j = r15     // Catch:{ Exception -> 0x01f6 }
            java.lang.Object r3 = r6.a(r4, r5, r3)     // Catch:{ Exception -> 0x01f6 }
            if (r3 != r10) goto L_0x019a
            return r10
        L_0x019a:
            r4 = r2
            r3 = r6
            r2 = r0
        L_0x019d:
            sk.t$a r0 = sk.t.f39789b     // Catch:{ Exception -> 0x0043 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ Exception -> 0x0043 }
            r5 = 10
            int r5 = kotlin.collections.s.u(r4, r5)     // Catch:{ Exception -> 0x0043 }
            r0.<init>(r5)     // Catch:{ Exception -> 0x0043 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x0043 }
        L_0x01ae:
            boolean r5 = r4.hasNext()     // Catch:{ Exception -> 0x0043 }
            if (r5 == 0) goto L_0x01e6
            java.lang.Object r5 = r4.next()     // Catch:{ Exception -> 0x0043 }
            com.sumsub.sns.core.data.model.h$d r5 = (com.sumsub.sns.core.data.model.h.d) r5     // Catch:{ Exception -> 0x0043 }
            com.sumsub.sns.core.data.model.FieldName r6 = r5.q()     // Catch:{ Exception -> 0x0043 }
            if (r6 == 0) goto L_0x01c7
            java.lang.String r16 = r6.getValue()     // Catch:{ Exception -> 0x0043 }
            r6 = r16
            goto L_0x01c8
        L_0x01c7:
            r6 = r8
        L_0x01c8:
            java.lang.Object r6 = r2.get(r6)     // Catch:{ Exception -> 0x0043 }
            boolean r7 = r6 instanceof java.lang.String     // Catch:{ Exception -> 0x0043 }
            if (r7 == 0) goto L_0x01d5
            r16 = r6
            java.lang.String r16 = (java.lang.String) r16     // Catch:{ Exception -> 0x0043 }
            goto L_0x01d7
        L_0x01d5:
            r16 = r8
        L_0x01d7:
            if (r16 != 0) goto L_0x01db
            java.lang.String r16 = ""
        L_0x01db:
            r6 = r16
            com.sumsub.sns.geo.model.a r7 = new com.sumsub.sns.geo.model.a     // Catch:{ Exception -> 0x0043 }
            r7.<init>(r5, r6)     // Catch:{ Exception -> 0x0043 }
            r0.add(r7)     // Catch:{ Exception -> 0x0043 }
            goto L_0x01ae
        L_0x01e6:
            java.lang.Object r0 = sk.t.b(r0)     // Catch:{ Exception -> 0x0043 }
            goto L_0x020b
        L_0x01eb:
            r8 = 0
            goto L_0x00bf
        L_0x01ee:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException     // Catch:{ Exception -> 0x01f6 }
            java.lang.String r2 = "Collection contains no element matching the predicate."
            r0.<init>(r2)     // Catch:{ Exception -> 0x01f6 }
            throw r0     // Catch:{ Exception -> 0x01f6 }
        L_0x01f6:
            r0 = move-exception
            goto L_0x0063
        L_0x01f9:
            r0 = move-exception
            r3 = r1
        L_0x01fb:
            sk.t$a r2 = sk.t.f39789b
            com.sumsub.sns.core.data.source.common.a r2 = r3.f34976b
            java.lang.Exception r0 = com.sumsub.sns.core.domain.base.d.a(r2, r0)
            java.lang.Object r0 = sk.u.a(r0)
            java.lang.Object r0 = sk.t.b(r0)
        L_0x020b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.domain.b.a(java.lang.String, double, double, float, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: java.lang.String} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0082 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b9 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0098 A[EDGE_INSN: B:50:0x0098->B:32:0x0098 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r9, java.lang.String r10, kotlin.coroutines.d<? super kotlin.Unit> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.sumsub.sns.geo.domain.b.a
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.sumsub.sns.geo.domain.b$a r0 = (com.sumsub.sns.geo.domain.b.a) r0
            int r1 = r0.f34984f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34984f = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.geo.domain.b$a r0 = new com.sumsub.sns.geo.domain.b$a
            r0.<init>(r8, r11)
        L_0x0018:
            java.lang.Object r11 = r0.f34982d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34984f
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0056
            if (r2 == r5) goto L_0x0045
            if (r2 != r4) goto L_0x003d
            java.lang.Object r9 = r0.f34981c
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r10 = r0.f34980b
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r2 = r0.f34979a
            com.sumsub.sns.geo.domain.b r2 = (com.sumsub.sns.geo.domain.b) r2
            sk.u.b(r11)     // Catch:{ Exception -> 0x003a }
            goto L_0x00b3
        L_0x003a:
            r9 = move-exception
            goto L_0x00d6
        L_0x003d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0045:
            java.lang.Object r9 = r0.f34981c
            r10 = r9
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r0.f34980b
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r2 = r0.f34979a
            com.sumsub.sns.geo.domain.b r2 = (com.sumsub.sns.geo.domain.b) r2
            sk.u.b(r11)     // Catch:{ Exception -> 0x003a }
            goto L_0x006c
        L_0x0056:
            sk.u.b(r11)
            com.sumsub.sns.core.data.source.dynamic.b r11 = r8.f34977c     // Catch:{ Exception -> 0x00d4 }
            r2 = 0
            r0.f34979a = r8     // Catch:{ Exception -> 0x00d4 }
            r0.f34980b = r9     // Catch:{ Exception -> 0x00d4 }
            r0.f34981c = r10     // Catch:{ Exception -> 0x00d4 }
            r0.f34984f = r5     // Catch:{ Exception -> 0x00d4 }
            java.lang.Object r11 = ih.a.d(r11, r2, r0, r5, r3)     // Catch:{ Exception -> 0x00d4 }
            if (r11 != r1) goto L_0x006b
            return r1
        L_0x006b:
            r2 = r8
        L_0x006c:
            com.sumsub.sns.core.data.source.dynamic.d r11 = (com.sumsub.sns.core.data.source.dynamic.d) r11     // Catch:{ Exception -> 0x003a }
            java.lang.Object r11 = r11.e()     // Catch:{ Exception -> 0x003a }
            com.sumsub.sns.core.data.model.s r11 = (com.sumsub.sns.core.data.model.s) r11     // Catch:{ Exception -> 0x003a }
            java.util.List r11 = r11.d()     // Catch:{ Exception -> 0x003a }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ Exception -> 0x003a }
        L_0x007c:
            boolean r5 = r11.hasNext()     // Catch:{ Exception -> 0x003a }
            if (r5 == 0) goto L_0x0098
            java.lang.Object r5 = r11.next()     // Catch:{ Exception -> 0x003a }
            r6 = r5
            com.sumsub.sns.core.data.model.Document r6 = (com.sumsub.sns.core.data.model.Document) r6     // Catch:{ Exception -> 0x003a }
            com.sumsub.sns.core.data.model.DocumentType r6 = r6.getType()     // Catch:{ Exception -> 0x003a }
            java.lang.String r6 = r6.c()     // Catch:{ Exception -> 0x003a }
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r10)     // Catch:{ Exception -> 0x003a }
            if (r6 == 0) goto L_0x007c
            r3 = r5
        L_0x0098:
            com.sumsub.sns.core.data.model.Document r3 = (com.sumsub.sns.core.data.model.Document) r3     // Catch:{ Exception -> 0x003a }
            if (r3 == 0) goto L_0x00a8
            com.sumsub.sns.core.data.model.Document$b r10 = r3.getResult()     // Catch:{ Exception -> 0x003a }
            if (r10 == 0) goto L_0x00a8
            java.util.List r10 = r10.h()     // Catch:{ Exception -> 0x003a }
            if (r10 != 0) goto L_0x00ac
        L_0x00a8:
            java.util.List r10 = kotlin.collections.r.j()     // Catch:{ Exception -> 0x003a }
        L_0x00ac:
            java.util.Iterator r10 = r10.iterator()     // Catch:{ Exception -> 0x003a }
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x00b3:
            boolean r11 = r9.hasNext()     // Catch:{ Exception -> 0x003a }
            if (r11 == 0) goto L_0x00e1
            java.lang.Object r11 = r9.next()     // Catch:{ Exception -> 0x003a }
            java.lang.Number r11 = (java.lang.Number) r11     // Catch:{ Exception -> 0x003a }
            int r11 = r11.intValue()     // Catch:{ Exception -> 0x003a }
            com.sumsub.sns.core.data.source.applicant.b r3 = r2.f34975a     // Catch:{ Exception -> 0x003a }
            r0.f34979a = r2     // Catch:{ Exception -> 0x003a }
            r0.f34980b = r10     // Catch:{ Exception -> 0x003a }
            r0.f34981c = r9     // Catch:{ Exception -> 0x003a }
            r0.f34984f = r4     // Catch:{ Exception -> 0x003a }
            java.lang.Object r11 = r3.a((java.lang.String) r10, (int) r11, (kotlin.coroutines.d<? super kotlin.Unit>) r0)     // Catch:{ Exception -> 0x003a }
            if (r11 != r1) goto L_0x00b3
            return r1
        L_0x00d4:
            r9 = move-exception
            r2 = r8
        L_0x00d6:
            com.sumsub.log.a r10 = com.sumsub.log.a.f32454a
            java.lang.String r11 = com.sumsub.log.c.a(r2)
            java.lang.String r0 = "can't clear images"
            r10.e(r11, r0, r9)
        L_0x00e1:
            kotlin.Unit r9 = kotlin.Unit.f39065a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.domain.b.a(java.lang.String, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }
}
