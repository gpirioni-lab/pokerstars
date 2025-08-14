package com.sumsub.sns.geo.domain;

import com.sumsub.sns.core.data.source.applicant.b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J6\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002HBø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/geo/domain/c;", "", "", "", "fields", "Lsk/t;", "Lcom/sumsub/sns/core/data/model/g$a;", "a", "(Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/data/source/settings/b;", "b", "Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "c", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/b;Lcom/sumsub/sns/core/data/source/settings/b;Lcom/sumsub/sns/core/data/source/common/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f34995a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.settings.b f34996b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f34997c;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.geo.domain.SendAddressUseCase", f = "SendAddressUseCase.kt", l = {21, 27}, m = "invoke-gIAlu-s")
    static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34998a;

        /* renamed from: b  reason: collision with root package name */
        Object f34999b;

        /* renamed from: c  reason: collision with root package name */
        Object f35000c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f35001d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f35002e;

        /* renamed from: f  reason: collision with root package name */
        int f35003f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(c cVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f35002e = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35001d = obj;
            this.f35003f |= Integer.MIN_VALUE;
            Object a10 = this.f35002e.a((Map<String, ? extends Object>) null, this);
            return a10 == d.f() ? a10 : t.a(a10);
        }
    }

    public c(@NotNull b bVar, @NotNull com.sumsub.sns.core.data.source.settings.b bVar2, @NotNull com.sumsub.sns.core.data.source.common.a aVar) {
        this.f34995a = bVar;
        this.f34996b = bVar2;
        this.f34997c = aVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0087 A[Catch:{ Exception -> 0x00fe }, LOOP:0: B:33:0x0081->B:35:0x0087, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a7 A[Catch:{ Exception -> 0x00fe }, LOOP:1: B:37:0x00a1->B:39:0x00a7, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d0 A[Catch:{ Exception -> 0x00fe }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f7 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.lang.Object> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<com.sumsub.sns.core.data.model.g.a>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.sumsub.sns.geo.domain.c.a
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.sumsub.sns.geo.domain.c$a r0 = (com.sumsub.sns.geo.domain.c.a) r0
            int r1 = r0.f35003f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35003f = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.geo.domain.c$a r0 = new com.sumsub.sns.geo.domain.c$a
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.f35001d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35003f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0053
            if (r2 == r4) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r13 = r0.f34998a
            com.sumsub.sns.geo.domain.c r13 = (com.sumsub.sns.geo.domain.c) r13
            sk.u.b(r14)     // Catch:{ Exception -> 0x0031 }
            goto L_0x00f9
        L_0x0031:
            r14 = move-exception
            goto L_0x0103
        L_0x0034:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x003c:
            java.lang.Object r13 = r0.f35000c
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r2 = r0.f34999b
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r5 = r0.f34998a
            com.sumsub.sns.geo.domain.c r5 = (com.sumsub.sns.geo.domain.c) r5
            sk.u.b(r14)     // Catch:{ Exception -> 0x0050 }
            r11 = r14
            r14 = r13
            r13 = r2
            r2 = r11
            goto L_0x006e
        L_0x0050:
            r13 = move-exception
            goto L_0x0105
        L_0x0053:
            sk.u.b(r14)
            com.sumsub.sns.core.data.source.settings.b r14 = r12.f34996b     // Catch:{ Exception -> 0x0101 }
            java.lang.String r14 = r14.d()     // Catch:{ Exception -> 0x0101 }
            com.sumsub.sns.core.data.source.applicant.b r2 = r12.f34995a     // Catch:{ Exception -> 0x0101 }
            r0.f34998a = r12     // Catch:{ Exception -> 0x0101 }
            r0.f34999b = r13     // Catch:{ Exception -> 0x0101 }
            r0.f35000c = r14     // Catch:{ Exception -> 0x0101 }
            r0.f35003f = r4     // Catch:{ Exception -> 0x0101 }
            java.lang.Object r2 = r2.f(r14, r0)     // Catch:{ Exception -> 0x0101 }
            if (r2 != r1) goto L_0x006d
            return r1
        L_0x006d:
            r5 = r12
        L_0x006e:
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ Exception -> 0x00fe }
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap     // Catch:{ Exception -> 0x00fe }
            r6.<init>()     // Catch:{ Exception -> 0x00fe }
            if (r2 == 0) goto L_0x0099
            java.util.Set r2 = r2.entrySet()     // Catch:{ Exception -> 0x00fe }
            if (r2 == 0) goto L_0x0099
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x00fe }
        L_0x0081:
            boolean r7 = r2.hasNext()     // Catch:{ Exception -> 0x00fe }
            if (r7 == 0) goto L_0x0099
            java.lang.Object r7 = r2.next()     // Catch:{ Exception -> 0x00fe }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ Exception -> 0x00fe }
            java.lang.Object r8 = r7.getKey()     // Catch:{ Exception -> 0x00fe }
            java.lang.Object r7 = r7.getValue()     // Catch:{ Exception -> 0x00fe }
            r6.put(r8, r7)     // Catch:{ Exception -> 0x00fe }
            goto L_0x0081
        L_0x0099:
            java.util.Set r2 = r13.entrySet()     // Catch:{ Exception -> 0x00fe }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x00fe }
        L_0x00a1:
            boolean r7 = r2.hasNext()     // Catch:{ Exception -> 0x00fe }
            if (r7 == 0) goto L_0x00b9
            java.lang.Object r7 = r2.next()     // Catch:{ Exception -> 0x00fe }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ Exception -> 0x00fe }
            java.lang.Object r8 = r7.getKey()     // Catch:{ Exception -> 0x00fe }
            java.lang.Object r7 = r7.getValue()     // Catch:{ Exception -> 0x00fe }
            r6.put(r8, r7)     // Catch:{ Exception -> 0x00fe }
            goto L_0x00a1
        L_0x00b9:
            sk.t$a r2 = sk.t.f39789b     // Catch:{ Exception -> 0x00fe }
            com.sumsub.sns.core.data.source.applicant.b r2 = r5.f34995a     // Catch:{ Exception -> 0x00fe }
            kotlin.Pair[] r7 = new kotlin.Pair[r3]     // Catch:{ Exception -> 0x00fe }
            r8 = 0
            com.sumsub.sns.core.data.model.FieldName r9 = com.sumsub.sns.core.data.model.FieldName.country     // Catch:{ Exception -> 0x00fe }
            java.lang.String r10 = r9.getValue()     // Catch:{ Exception -> 0x00fe }
            java.lang.String r9 = r9.getValue()     // Catch:{ Exception -> 0x00fe }
            java.lang.Object r13 = r13.get(r9)     // Catch:{ Exception -> 0x00fe }
            if (r13 != 0) goto L_0x00d2
            java.lang.String r13 = ""
        L_0x00d2:
            kotlin.Pair r13 = sk.y.a(r10, r13)     // Catch:{ Exception -> 0x00fe }
            r7[r8] = r13     // Catch:{ Exception -> 0x00fe }
            java.lang.String r13 = "addresses"
            java.util.List r6 = kotlin.collections.q.e(r6)     // Catch:{ Exception -> 0x00fe }
            kotlin.Pair r13 = sk.y.a(r13, r6)     // Catch:{ Exception -> 0x00fe }
            r7[r4] = r13     // Catch:{ Exception -> 0x00fe }
            java.util.Map r13 = kotlin.collections.n0.l(r7)     // Catch:{ Exception -> 0x00fe }
            r0.f34998a = r5     // Catch:{ Exception -> 0x00fe }
            r4 = 0
            r0.f34999b = r4     // Catch:{ Exception -> 0x00fe }
            r0.f35000c = r4     // Catch:{ Exception -> 0x00fe }
            r0.f35003f = r3     // Catch:{ Exception -> 0x00fe }
            java.lang.Object r14 = r2.a((java.lang.String) r14, (java.util.Map<java.lang.String, ? extends java.lang.Object>) r13, (java.util.List<java.lang.String>) r4, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g.a>) r0)     // Catch:{ Exception -> 0x00fe }
            if (r14 != r1) goto L_0x00f8
            return r1
        L_0x00f8:
            r13 = r5
        L_0x00f9:
            java.lang.Object r13 = sk.t.b(r14)     // Catch:{ Exception -> 0x0031 }
            goto L_0x0115
        L_0x00fe:
            r14 = move-exception
            r13 = r5
            goto L_0x0103
        L_0x0101:
            r14 = move-exception
            r13 = r12
        L_0x0103:
            r5 = r13
            r13 = r14
        L_0x0105:
            sk.t$a r14 = sk.t.f39789b
            com.sumsub.sns.core.data.source.common.a r14 = r5.f34997c
            java.lang.Exception r13 = com.sumsub.sns.core.domain.base.d.a(r14, r13)
            java.lang.Object r13 = sk.u.a(r13)
            java.lang.Object r13 = sk.t.b(r13)
        L_0x0115:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.domain.c.a(java.util.Map, kotlin.coroutines.d):java.lang.Object");
    }
}
