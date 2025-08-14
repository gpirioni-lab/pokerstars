package com.sumsub.sns.core.domain;

import com.sumsub.sns.core.data.source.dynamic.b;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002HBø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u0006\u0010\nR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/core/domain/a;", "", "", "filterCountriesByDocuments", "Lsk/t;", "Lcom/sumsub/sns/core/domain/b;", "a", "(ZLkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/common/a;", "Lcom/sumsub/sns/core/data/source/common/a;", "()Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "b", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "()Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f34473a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b f34474b;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.domain.CountriesUseCase", f = "CountriesUseCase.kt", l = {24, 32, 33, 43}, m = "invoke-gIAlu-s")
    /* renamed from: com.sumsub.sns.core.domain.a$a  reason: collision with other inner class name */
    static final class C0579a extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34475a;

        /* renamed from: b  reason: collision with root package name */
        Object f34476b;

        /* renamed from: c  reason: collision with root package name */
        Object f34477c;

        /* renamed from: d  reason: collision with root package name */
        Object f34478d;

        /* renamed from: e  reason: collision with root package name */
        Object f34479e;

        /* renamed from: f  reason: collision with root package name */
        Object f34480f;

        /* renamed from: g  reason: collision with root package name */
        boolean f34481g;

        /* renamed from: h  reason: collision with root package name */
        /* synthetic */ Object f34482h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ a f34483i;

        /* renamed from: j  reason: collision with root package name */
        int f34484j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0579a(a aVar, kotlin.coroutines.d<? super C0579a> dVar) {
            super(dVar);
            this.f34483i = aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34482h = obj;
            this.f34484j |= Integer.MIN_VALUE;
            Object a10 = this.f34483i.a(false, this);
            return a10 == d.f() ? a10 : t.a(a10);
        }
    }

    public a(@NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull b bVar) {
        this.f34473a = aVar;
        this.f34474b = bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:0x0218 A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x022b A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0238 A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x023a A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x023d A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0277 A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0101 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x01e7 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ba A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00e5 A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f5 A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0105 A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0128 A[Catch:{ Exception -> 0x028e }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0129 A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x013b A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0140 A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0143 A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x015c A[Catch:{ Exception -> 0x028e }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01e4 A[Catch:{ Exception -> 0x028e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(boolean r26, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<com.sumsub.sns.core.domain.b>> r27) {
        /*
            r25 = this;
            r1 = r25
            r0 = r27
            boolean r2 = r0 instanceof com.sumsub.sns.core.domain.a.C0579a
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.sumsub.sns.core.domain.a$a r2 = (com.sumsub.sns.core.domain.a.C0579a) r2
            int r3 = r2.f34484j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f34484j = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.core.domain.a$a r2 = new com.sumsub.sns.core.domain.a$a
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.f34482h
            java.lang.Object r9 = vk.d.f()
            int r3 = r2.f34484j
            r10 = 4
            r11 = 3
            r4 = 2
            r12 = 0
            r13 = 1
            r14 = 0
            if (r3 == 0) goto L_0x0097
            if (r3 == r13) goto L_0x0087
            if (r3 == r4) goto L_0x0070
            if (r3 == r11) goto L_0x0059
            if (r3 != r10) goto L_0x0051
            java.lang.Object r3 = r2.f34480f
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r4 = r2.f34479e
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r5 = r2.f34478d
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r2.f34477c
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r7 = r2.f34476b
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r2 = r2.f34475a
            java.lang.String r2 = (java.lang.String) r2
            sk.u.b(r0)     // Catch:{ Exception -> 0x028e }
            goto L_0x0264
        L_0x0051:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0059:
            boolean r3 = r2.f34481g
            java.lang.Object r4 = r2.f34478d
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r5 = r2.f34477c
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r2.f34476b
            com.sumsub.sns.core.data.model.e r6 = (com.sumsub.sns.core.data.model.e) r6
            java.lang.Object r7 = r2.f34475a
            com.sumsub.sns.core.domain.a r7 = (com.sumsub.sns.core.domain.a) r7
            sk.u.b(r0)     // Catch:{ Exception -> 0x028e }
            goto L_0x0158
        L_0x0070:
            boolean r3 = r2.f34481g
            java.lang.Object r4 = r2.f34478d
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r5 = r2.f34477c
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r2.f34476b
            com.sumsub.sns.core.data.model.e r6 = (com.sumsub.sns.core.data.model.e) r6
            java.lang.Object r7 = r2.f34475a
            com.sumsub.sns.core.domain.a r7 = (com.sumsub.sns.core.domain.a) r7
            sk.u.b(r0)     // Catch:{ Exception -> 0x028e }
            goto L_0x0133
        L_0x0087:
            boolean r3 = r2.f34481g
            java.lang.Object r5 = r2.f34475a
            com.sumsub.sns.core.domain.a r5 = (com.sumsub.sns.core.domain.a) r5
            sk.u.b(r0)     // Catch:{ Exception -> 0x028e }
            r15 = r5
        L_0x0091:
            r24 = r3
            r3 = r0
            r0 = r24
            goto L_0x00ad
        L_0x0097:
            sk.u.b(r0)
            com.sumsub.sns.core.data.source.dynamic.b r0 = r1.f34474b     // Catch:{ Exception -> 0x028e }
            r2.f34475a = r1     // Catch:{ Exception -> 0x028e }
            r3 = r26
            r2.f34481g = r3     // Catch:{ Exception -> 0x028e }
            r2.f34484j = r13     // Catch:{ Exception -> 0x028e }
            java.lang.Object r0 = ih.a.b(r0, r12, r2, r13, r14)     // Catch:{ Exception -> 0x028e }
            if (r0 != r9) goto L_0x00ab
            return r9
        L_0x00ab:
            r15 = r1
            goto L_0x0091
        L_0x00ad:
            r8 = r3
            com.sumsub.sns.core.data.model.e r8 = (com.sumsub.sns.core.data.model.e) r8     // Catch:{ Exception -> 0x028e }
            java.util.Map r3 = r8.u()     // Catch:{ Exception -> 0x028e }
            java.util.Map r7 = com.sumsub.sns.core.data.model.f.a((com.sumsub.sns.core.data.model.e) r8)     // Catch:{ Exception -> 0x028e }
            if (r7 == 0) goto L_0x0105
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap     // Catch:{ Exception -> 0x028e }
            r5.<init>()     // Catch:{ Exception -> 0x028e }
            java.util.Set r6 = r7.entrySet()     // Catch:{ Exception -> 0x028e }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ Exception -> 0x028e }
        L_0x00c7:
            boolean r16 = r6.hasNext()     // Catch:{ Exception -> 0x028e }
            if (r16 == 0) goto L_0x0103
            java.lang.Object r16 = r6.next()     // Catch:{ Exception -> 0x028e }
            java.util.Map$Entry r16 = (java.util.Map.Entry) r16     // Catch:{ Exception -> 0x028e }
            if (r0 == 0) goto L_0x00f2
            if (r3 == 0) goto L_0x00e1
            boolean r17 = r3.isEmpty()     // Catch:{ Exception -> 0x028e }
            if (r17 == 0) goto L_0x00de
            goto L_0x00e1
        L_0x00de:
            r17 = 0
            goto L_0x00e3
        L_0x00e1:
            r17 = 1
        L_0x00e3:
            if (r17 != 0) goto L_0x00f2
            java.lang.Object r14 = r16.getKey()     // Catch:{ Exception -> 0x028e }
            boolean r14 = r3.containsKey(r14)     // Catch:{ Exception -> 0x028e }
            if (r14 == 0) goto L_0x00f0
            goto L_0x00f2
        L_0x00f0:
            r14 = 0
            goto L_0x00f3
        L_0x00f2:
            r14 = 1
        L_0x00f3:
            if (r14 == 0) goto L_0x0101
            java.lang.Object r14 = r16.getKey()     // Catch:{ Exception -> 0x028e }
            java.lang.Object r10 = r16.getValue()     // Catch:{ Exception -> 0x028e }
            r5.put(r14, r10)     // Catch:{ Exception -> 0x028e }
            r10 = 4
        L_0x0101:
            r14 = 0
            goto L_0x00c7
        L_0x0103:
            r10 = r5
            goto L_0x0106
        L_0x0105:
            r10 = 0
        L_0x0106:
            com.sumsub.sns.core.data.source.dynamic.b r3 = r15.f34474b     // Catch:{ Exception -> 0x028e }
            r5 = 0
            r6 = 0
            r14 = 3
            r16 = 0
            r2.f34475a = r15     // Catch:{ Exception -> 0x028e }
            r2.f34476b = r8     // Catch:{ Exception -> 0x028e }
            r2.f34477c = r7     // Catch:{ Exception -> 0x028e }
            r2.f34478d = r10     // Catch:{ Exception -> 0x028e }
            r2.f34481g = r0     // Catch:{ Exception -> 0x028e }
            r2.f34484j = r4     // Catch:{ Exception -> 0x028e }
            r4 = r5
            r5 = r6
            r6 = r2
            r18 = r7
            r7 = r14
            r14 = r8
            r8 = r16
            java.lang.Object r3 = ih.a.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x028e }
            if (r3 != r9) goto L_0x0129
            return r9
        L_0x0129:
            r4 = r10
            r6 = r14
            r7 = r15
            r5 = r18
            r24 = r3
            r3 = r0
            r0 = r24
        L_0x0133:
            com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0     // Catch:{ Exception -> 0x028e }
            com.sumsub.sns.core.data.model.g$a r0 = r0.A()     // Catch:{ Exception -> 0x028e }
            if (r0 == 0) goto L_0x0140
            java.lang.String r0 = r0.o()     // Catch:{ Exception -> 0x028e }
            goto L_0x0141
        L_0x0140:
            r0 = 0
        L_0x0141:
            if (r0 != 0) goto L_0x020e
            com.sumsub.sns.core.data.source.common.a r0 = r7.f34473a     // Catch:{ Exception -> 0x028e }
            r2.f34475a = r7     // Catch:{ Exception -> 0x028e }
            r2.f34476b = r6     // Catch:{ Exception -> 0x028e }
            r2.f34477c = r5     // Catch:{ Exception -> 0x028e }
            r2.f34478d = r4     // Catch:{ Exception -> 0x028e }
            r2.f34481g = r3     // Catch:{ Exception -> 0x028e }
            r2.f34484j = r11     // Catch:{ Exception -> 0x028e }
            java.lang.Object r0 = r0.a((kotlin.coroutines.d<? super java.util.Map<java.lang.String, ? extends java.lang.Object>>) r2)     // Catch:{ Exception -> 0x028e }
            if (r0 != r9) goto L_0x0158
            return r9
        L_0x0158:
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ Exception -> 0x028e }
            if (r0 == 0) goto L_0x020a
            java.lang.String r18 = "geoIpCountry"
            r8 = 47
            char[] r10 = new char[r13]     // Catch:{ Exception -> 0x028e }
            char r8 = (char) r8     // Catch:{ Exception -> 0x028e }
            r10[r12] = r8     // Catch:{ Exception -> 0x028e }
            r20 = 0
            r21 = 0
            r22 = 6
            r23 = 0
            r19 = r10
            java.util.List r8 = kotlin.text.s.N0(r18, r19, r20, r21, r22, r23)     // Catch:{ Exception -> 0x028e }
            kotlin.jvm.internal.m0 r10 = new kotlin.jvm.internal.m0     // Catch:{ Exception -> 0x028e }
            r10.<init>()     // Catch:{ Exception -> 0x028e }
            r10.f39149a = r0     // Catch:{ Exception -> 0x028e }
            int r0 = r8.size()     // Catch:{ Exception -> 0x028e }
            int r0 = r0 - r13
            kotlin.ranges.IntRange r0 = hl.m.r(r12, r0)     // Catch:{ Exception -> 0x028e }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x028e }
        L_0x0187:
            boolean r11 = r0.hasNext()     // Catch:{ Exception -> 0x028e }
            if (r11 == 0) goto L_0x01f6
            r11 = r0
            kotlin.collections.h0 r11 = (kotlin.collections.h0) r11     // Catch:{ Exception -> 0x028e }
            int r11 = r11.nextInt()     // Catch:{ Exception -> 0x028e }
            T r14 = r10.f39149a     // Catch:{ Exception -> 0x028e }
            java.util.Map r14 = (java.util.Map) r14     // Catch:{ Exception -> 0x028e }
            java.lang.Object r11 = r8.get(r11)     // Catch:{ Exception -> 0x028e }
            java.lang.Object r11 = r14.get(r11)     // Catch:{ Exception -> 0x028e }
            boolean r14 = r11 instanceof java.util.Map     // Catch:{ Exception -> 0x028e }
            if (r14 == 0) goto L_0x01a7
            java.util.Map r11 = (java.util.Map) r11     // Catch:{ Exception -> 0x028e }
            goto L_0x01a8
        L_0x01a7:
            r11 = 0
        L_0x01a8:
            if (r11 == 0) goto L_0x020a
            java.util.ArrayList r14 = new java.util.ArrayList     // Catch:{ Exception -> 0x028e }
            r14.<init>()     // Catch:{ Exception -> 0x028e }
            java.util.Set r11 = r11.entrySet()     // Catch:{ Exception -> 0x028e }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ Exception -> 0x028e }
        L_0x01b7:
            boolean r15 = r11.hasNext()     // Catch:{ Exception -> 0x028e }
            if (r15 == 0) goto L_0x01ea
            java.lang.Object r15 = r11.next()     // Catch:{ Exception -> 0x028e }
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15     // Catch:{ Exception -> 0x028e }
            java.lang.Object r12 = r15.getKey()     // Catch:{ Exception -> 0x028e }
            boolean r13 = r12 instanceof java.lang.String     // Catch:{ Exception -> 0x028e }
            if (r13 != 0) goto L_0x01cc
            r12 = 0
        L_0x01cc:
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x028e }
            if (r12 != 0) goto L_0x01d1
            goto L_0x01dc
        L_0x01d1:
            java.lang.Object r13 = r15.getValue()     // Catch:{ Exception -> 0x028e }
            boolean r15 = r13 instanceof java.lang.Object     // Catch:{ Exception -> 0x028e }
            if (r15 != 0) goto L_0x01da
            r13 = 0
        L_0x01da:
            if (r13 != 0) goto L_0x01de
        L_0x01dc:
            r12 = 0
            goto L_0x01e2
        L_0x01de:
            kotlin.Pair r12 = sk.y.a(r12, r13)     // Catch:{ Exception -> 0x028e }
        L_0x01e2:
            if (r12 == 0) goto L_0x01e7
            r14.add(r12)     // Catch:{ Exception -> 0x028e }
        L_0x01e7:
            r12 = 0
            r13 = 1
            goto L_0x01b7
        L_0x01ea:
            java.util.Map r11 = kotlin.collections.n0.t(r14)     // Catch:{ Exception -> 0x028e }
            if (r11 != 0) goto L_0x01f1
            goto L_0x020a
        L_0x01f1:
            r10.f39149a = r11     // Catch:{ Exception -> 0x028e }
            r12 = 0
            r13 = 1
            goto L_0x0187
        L_0x01f6:
            T r0 = r10.f39149a     // Catch:{ Exception -> 0x028e }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ Exception -> 0x028e }
            java.lang.Object r8 = kotlin.collections.z.v0(r8)     // Catch:{ Exception -> 0x028e }
            java.lang.Object r0 = r0.get(r8)     // Catch:{ Exception -> 0x028e }
            boolean r8 = r0 instanceof java.lang.String     // Catch:{ Exception -> 0x028e }
            if (r8 != 0) goto L_0x0207
            r0 = 0
        L_0x0207:
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x028e }
            goto L_0x020e
        L_0x020a:
            r11 = r4
            r10 = r5
            r0 = 0
            goto L_0x0210
        L_0x020e:
            r11 = r4
            r10 = r5
        L_0x0210:
            com.sumsub.sns.core.data.source.common.a r4 = r7.f34473a     // Catch:{ Exception -> 0x028e }
            java.lang.String r4 = r4.a()     // Catch:{ Exception -> 0x028e }
            if (r4 != 0) goto L_0x022b
            if (r0 == 0) goto L_0x0229
            if (r11 == 0) goto L_0x0225
            boolean r4 = r11.containsKey(r0)     // Catch:{ Exception -> 0x028e }
            r5 = 1
            if (r4 != r5) goto L_0x0225
            r12 = 1
            goto L_0x0226
        L_0x0225:
            r12 = 0
        L_0x0226:
            if (r12 == 0) goto L_0x0229
            goto L_0x022c
        L_0x0229:
            r0 = 0
            goto L_0x022c
        L_0x022b:
            r0 = r4
        L_0x022c:
            sk.t$a r4 = sk.t.f39789b     // Catch:{ Exception -> 0x028e }
            java.util.Map r12 = com.sumsub.sns.core.data.model.f.a((com.sumsub.sns.core.data.model.e) r6)     // Catch:{ Exception -> 0x028e }
            java.util.Map r13 = com.sumsub.sns.core.data.model.f.n(r6)     // Catch:{ Exception -> 0x028e }
            if (r3 == 0) goto L_0x023a
            r14 = r10
            goto L_0x023b
        L_0x023a:
            r14 = 0
        L_0x023b:
            if (r10 == 0) goto L_0x0277
            com.sumsub.sns.core.data.source.dynamic.b r3 = r7.f34474b     // Catch:{ Exception -> 0x028e }
            r4 = 0
            r5 = 0
            r7 = 3
            r8 = 0
            r2.f34475a = r0     // Catch:{ Exception -> 0x028e }
            r2.f34476b = r12     // Catch:{ Exception -> 0x028e }
            r2.f34477c = r13     // Catch:{ Exception -> 0x028e }
            r2.f34478d = r11     // Catch:{ Exception -> 0x028e }
            r2.f34479e = r14     // Catch:{ Exception -> 0x028e }
            r2.f34480f = r10     // Catch:{ Exception -> 0x028e }
            r6 = 4
            r2.f34484j = r6     // Catch:{ Exception -> 0x028e }
            r6 = r2
            java.lang.Object r2 = ih.a.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x028e }
            if (r2 != r9) goto L_0x025a
            return r9
        L_0x025a:
            r3 = r10
            r5 = r11
            r7 = r12
            r6 = r13
            r4 = r14
            r24 = r2
            r2 = r0
            r0 = r24
        L_0x0264:
            com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0     // Catch:{ Exception -> 0x028e }
            java.util.Map r14 = com.sumsub.sns.core.data.model.f.a((java.util.Map<java.lang.String, java.lang.String>) r3, (com.sumsub.sns.core.data.model.g) r0)     // Catch:{ Exception -> 0x028e }
            r21 = r2
            r19 = r4
            r18 = r5
            r17 = r6
            r16 = r7
            r20 = r14
            goto L_0x0283
        L_0x0277:
            r21 = r0
            r18 = r11
            r16 = r12
            r17 = r13
            r19 = r14
            r20 = 0
        L_0x0283:
            com.sumsub.sns.core.domain.b r0 = new com.sumsub.sns.core.domain.b     // Catch:{ Exception -> 0x028e }
            r15 = r0
            r15.<init>(r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x028e }
            java.lang.Object r0 = sk.t.b(r0)     // Catch:{ Exception -> 0x028e }
            return r0
        L_0x028e:
            r0 = move-exception
            sk.t$a r2 = sk.t.f39789b
            java.lang.Object r0 = sk.u.a(r0)
            java.lang.Object r0 = sk.t.b(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.a.a(boolean, kotlin.coroutines.d):java.lang.Object");
    }
}
