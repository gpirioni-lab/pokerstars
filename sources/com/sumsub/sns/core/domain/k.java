package com.sumsub.sns.core.domain;

import com.sumsub.sns.core.data.model.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0005\u0010B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000fJ\u001b\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u0005\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/domain/k;", "Lcom/sumsub/sns/core/domain/base/a;", "Lcom/sumsub/sns/core/domain/k$b;", "Lcom/sumsub/sns/core/domain/k$a;", "params", "a", "(Lcom/sumsub/sns/core/domain/k$a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "()Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "Lcom/sumsub/sns/core/a;", "serviceLocator", "(Lcom/sumsub/sns/core/a;)V", "b", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class k extends com.sumsub.sns.core.domain.base.a<b, a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.dynamic.b f34553a;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/domain/k$a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "countryKey", "b", "extraDocumentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f34554a;

        /* renamed from: b  reason: collision with root package name */
        private final String f34555b;

        public a(String str, String str2) {
            this.f34554a = str;
            this.f34555b = str2;
        }

        public final String a() {
            return this.f34554a;
        }

        public final String b() {
            return this.f34555b;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.domain.DocumentsUseCase", f = "DocumentsUseCase.kt", l = {17, 22}, m = "run")
    static final class c extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34558a;

        /* renamed from: b  reason: collision with root package name */
        Object f34559b;

        /* renamed from: c  reason: collision with root package name */
        Object f34560c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f34561d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ k f34562e;

        /* renamed from: f  reason: collision with root package name */
        int f34563f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(k kVar, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f34562e = kVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34561d = obj;
            this.f34563f |= Integer.MIN_VALUE;
            return this.f34562e.a((a) null, this);
        }
    }

    public k(@NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        this.f34553a = bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0136, code lost:
        if (r15 == null) goto L_0x0139;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00f6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0124 A[LOOP:1: B:64:0x011e->B:66:0x0124, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.domain.k.a r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.domain.k.b> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.sumsub.sns.core.domain.k.c
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.sumsub.sns.core.domain.k$c r0 = (com.sumsub.sns.core.domain.k.c) r0
            int r1 = r0.f34563f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34563f = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.domain.k$c r0 = new com.sumsub.sns.core.domain.k$c
            r0.<init>(r13, r15)
        L_0x0018:
            r4 = r0
            java.lang.Object r15 = r4.f34561d
            java.lang.Object r0 = vk.d.f()
            int r1 = r4.f34563f
            r2 = 2
            r3 = 0
            r5 = 1
            r7 = 0
            if (r1 == 0) goto L_0x0050
            if (r1 == r5) goto L_0x0044
            if (r1 != r2) goto L_0x003c
            java.lang.Object r14 = r4.f34560c
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r0 = r4.f34559b
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r4.f34558a
            com.sumsub.sns.core.domain.k$a r1 = (com.sumsub.sns.core.domain.k.a) r1
            sk.u.b(r15)
            goto L_0x00fc
        L_0x003c:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x0044:
            java.lang.Object r14 = r4.f34559b
            com.sumsub.sns.core.domain.k$a r14 = (com.sumsub.sns.core.domain.k.a) r14
            java.lang.Object r1 = r4.f34558a
            com.sumsub.sns.core.domain.k r1 = (com.sumsub.sns.core.domain.k) r1
            sk.u.b(r15)
            goto L_0x0063
        L_0x0050:
            sk.u.b(r15)
            com.sumsub.sns.core.data.source.dynamic.b r15 = r13.f34553a
            r4.f34558a = r13
            r4.f34559b = r14
            r4.f34563f = r5
            java.lang.Object r15 = ih.a.b(r15, r3, r4, r5, r7)
            if (r15 != r0) goto L_0x0062
            return r0
        L_0x0062:
            r1 = r13
        L_0x0063:
            com.sumsub.sns.core.data.model.e r15 = (com.sumsub.sns.core.data.model.e) r15
            java.util.Map r8 = r15.u()
            java.lang.String r6 = r14.a()
            if (r6 == 0) goto L_0x00e1
            java.util.Map r15 = r15.B()
            if (r15 == 0) goto L_0x007c
            java.lang.String r9 = "countries"
            java.lang.Object r15 = r15.get(r9)
            goto L_0x007d
        L_0x007c:
            r15 = r7
        L_0x007d:
            boolean r9 = r15 instanceof java.util.Map
            if (r9 == 0) goto L_0x0084
            java.util.Map r15 = (java.util.Map) r15
            goto L_0x0085
        L_0x0084:
            r15 = r7
        L_0x0085:
            if (r15 == 0) goto L_0x00c1
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            java.util.Set r15 = r15.entrySet()
            java.util.Iterator r15 = r15.iterator()
        L_0x0094:
            boolean r10 = r15.hasNext()
            if (r10 == 0) goto L_0x00c2
            java.lang.Object r10 = r15.next()
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            java.lang.Object r11 = r10.getKey()
            boolean r11 = r11 instanceof java.lang.String
            if (r11 == 0) goto L_0x00b2
            java.lang.Object r11 = r10.getValue()
            boolean r11 = r11 instanceof java.lang.String
            if (r11 == 0) goto L_0x00b2
            r11 = 1
            goto L_0x00b3
        L_0x00b2:
            r11 = 0
        L_0x00b3:
            if (r11 == 0) goto L_0x0094
            java.lang.Object r11 = r10.getKey()
            java.lang.Object r10 = r10.getValue()
            r9.put(r11, r10)
            goto L_0x0094
        L_0x00c1:
            r9 = r7
        L_0x00c2:
            if (r9 == 0) goto L_0x00cc
            boolean r15 = r9.isEmpty()
            r15 = r15 ^ r5
            if (r15 != r5) goto L_0x00cc
            goto L_0x00cd
        L_0x00cc:
            r5 = 0
        L_0x00cd:
            if (r5 == 0) goto L_0x00d0
            goto L_0x00d1
        L_0x00d0:
            r9 = r7
        L_0x00d1:
            boolean r15 = r9 instanceof java.util.Map
            if (r15 == 0) goto L_0x00d6
            goto L_0x00d7
        L_0x00d6:
            r9 = r7
        L_0x00d7:
            if (r9 == 0) goto L_0x00dd
            boolean r3 = r9.containsKey(r6)
        L_0x00dd:
            if (r3 == 0) goto L_0x00e1
            r15 = r6
            goto L_0x00e2
        L_0x00e1:
            r15 = r7
        L_0x00e2:
            com.sumsub.sns.core.data.source.dynamic.b r1 = r1.f34553a
            r4.f34558a = r14
            r4.f34559b = r8
            r4.f34560c = r15
            r4.f34563f = r2
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            java.lang.Object r1 = ih.a.a(r1, r2, r3, r4, r5, r6)
            if (r1 != r0) goto L_0x00f7
            return r0
        L_0x00f7:
            r0 = r8
            r12 = r1
            r1 = r14
            r14 = r15
            r15 = r12
        L_0x00fc:
            com.sumsub.sns.core.data.model.g r15 = (com.sumsub.sns.core.data.model.g) r15
            java.lang.String r1 = r1.b()
            r2 = 10
            if (r1 == 0) goto L_0x0139
            com.sumsub.sns.core.data.model.DocumentType r3 = new com.sumsub.sns.core.data.model.DocumentType
            r3.<init>(r1)
            java.util.List r15 = r15.b(r3)
            if (r15 == 0) goto L_0x0139
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = kotlin.collections.s.u(r15, r2)
            r1.<init>(r3)
            java.util.Iterator r15 = r15.iterator()
        L_0x011e:
            boolean r3 = r15.hasNext()
            if (r3 == 0) goto L_0x0132
            java.lang.Object r3 = r15.next()
            com.sumsub.sns.core.data.model.p r3 = (com.sumsub.sns.core.data.model.p) r3
            java.lang.String r3 = r3.h()
            r1.add(r3)
            goto L_0x011e
        L_0x0132:
            java.util.Set r15 = kotlin.collections.z.X0(r1)
            if (r15 == 0) goto L_0x0139
            goto L_0x013d
        L_0x0139:
            java.util.Set r15 = kotlin.collections.t0.e()
        L_0x013d:
            if (r0 == 0) goto L_0x0144
            java.lang.Object r0 = r0.get(r14)
            goto L_0x0145
        L_0x0144:
            r0 = r7
        L_0x0145:
            boolean r1 = r0 instanceof java.util.Map
            if (r1 == 0) goto L_0x014c
            r7 = r0
            java.util.Map r7 = (java.util.Map) r7
        L_0x014c:
            if (r7 == 0) goto L_0x019a
            java.util.Set r0 = r7.keySet()
            if (r0 == 0) goto L_0x019a
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x015d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x016f
            java.lang.Object r3 = r0.next()
            boolean r4 = r3 instanceof java.lang.String
            if (r4 == 0) goto L_0x015d
            r1.add(r3)
            goto L_0x015d
        L_0x016f:
            java.util.Set r15 = kotlin.collections.z.n0(r1, r15)
            if (r15 == 0) goto L_0x019a
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = kotlin.collections.s.u(r15, r2)
            r0.<init>(r1)
            java.util.Iterator r15 = r15.iterator()
        L_0x0182:
            boolean r1 = r15.hasNext()
            if (r1 == 0) goto L_0x019e
            java.lang.Object r1 = r15.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = com.sumsub.sns.core.data.model.p.b(r1)
            com.sumsub.sns.core.data.model.p r1 = com.sumsub.sns.core.data.model.p.a(r1)
            r0.add(r1)
            goto L_0x0182
        L_0x019a:
            java.util.List r0 = kotlin.collections.r.j()
        L_0x019e:
            com.sumsub.sns.core.domain.k$b r15 = new com.sumsub.sns.core.domain.k$b
            r15.<init>(r14, r0)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.k.a(com.sumsub.sns.core.domain.k$a, kotlin.coroutines.d):java.lang.Object");
    }

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B&\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/domain/k$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "currentCountryKey", "", "Lcom/sumsub/sns/core/data/model/p;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "documents", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f34556a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<p> f34557b;

        public b() {
            this((String) null, (List) null, 3, (DefaultConstructorMarker) null);
        }

        public b(String str, @NotNull List<p> list) {
            this.f34556a = str;
            this.f34557b = list;
        }

        public final String c() {
            return this.f34556a;
        }

        @NotNull
        public final List<p> d() {
            return this.f34557b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f34556a, bVar.f34556a) && Intrinsics.a(this.f34557b, bVar.f34557b);
        }

        public int hashCode() {
            String str = this.f34556a;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.f34557b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(currentCountryKey=" + this.f34556a + ", documents=" + this.f34557b + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? r.j() : list);
        }
    }

    public k(@NotNull com.sumsub.sns.core.a aVar) {
        this(aVar.m());
    }
}
