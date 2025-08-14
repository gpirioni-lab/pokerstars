package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.remote.e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\bB\u001f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0018J+\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/domain/k;", "Lcom/sumsub/sns/core/domain/base/b;", "Lcom/sumsub/sns/core/data/model/g;", "Lcom/sumsub/sns/domain/k$a;", "params", "Lcom/sumsub/sns/core/domain/model/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "(Lcom/sumsub/sns/domain/k$a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "b", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "c", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/applicant/b;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "Lcom/sumsub/sns/core/a;", "serviceLocator", "(Lcom/sumsub/sns/core/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class k extends com.sumsub.sns.core.domain.base.b<g, a> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.applicant.b f34930b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.dynamic.b f34931c;

    @Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001BI\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\t\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/domain/k$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "fields", "", "b", "Ljava/util/List;", "h", "()Ljava/util/List;", "unsetFields", "Lcom/sumsub/sns/core/data/model/remote/e;", "c", "e", "customFields", "d", "g", "unsetCoreFields", "<init>", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, Object> f34932a;

        /* renamed from: b  reason: collision with root package name */
        private final List<String> f34933b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final List<e> f34934c;

        /* renamed from: d  reason: collision with root package name */
        private final List<String> f34935d;

        public a(@NotNull Map<String, ? extends Object> map, List<String> list, @NotNull List<e> list2, List<String> list3) {
            this.f34932a = map;
            this.f34933b = list;
            this.f34934c = list2;
            this.f34935d = list3;
        }

        @NotNull
        public final List<e> e() {
            return this.f34934c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f34932a, aVar.f34932a) && Intrinsics.a(this.f34933b, aVar.f34933b) && Intrinsics.a(this.f34934c, aVar.f34934c) && Intrinsics.a(this.f34935d, aVar.f34935d);
        }

        @NotNull
        public final Map<String, Object> f() {
            return this.f34932a;
        }

        public final List<String> g() {
            return this.f34935d;
        }

        public final List<String> h() {
            return this.f34933b;
        }

        public int hashCode() {
            int hashCode = this.f34932a.hashCode() * 31;
            List<String> list = this.f34933b;
            int i10 = 0;
            int hashCode2 = (((hashCode + (list == null ? 0 : list.hashCode())) * 31) + this.f34934c.hashCode()) * 31;
            List<String> list2 = this.f34935d;
            if (list2 != null) {
                i10 = list2.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "Params(fields=" + this.f34932a + ", unsetFields=" + this.f34933b + ", customFields=" + this.f34934c + ", unsetCoreFields=" + this.f34935d + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.domain.UploadApplicantDataUseCase", f = "UploadApplicantDataUseCase.kt", l = {30, 45, 52}, m = "run")
    static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34936a;

        /* renamed from: b  reason: collision with root package name */
        Object f34937b;

        /* renamed from: c  reason: collision with root package name */
        Object f34938c;

        /* renamed from: d  reason: collision with root package name */
        Object f34939d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f34940e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ k f34941f;

        /* renamed from: g  reason: collision with root package name */
        int f34942g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(k kVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f34941f = kVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34940e = obj;
            this.f34942g |= Integer.MIN_VALUE;
            return this.f34941f.b((a) null, this);
        }
    }

    public k(@NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.applicant.b bVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar2) {
        super(aVar);
        this.f34930b = bVar;
        this.f34931c = bVar2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a1 A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00cc A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00cf A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d2 A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x012e A[Catch:{ Exception -> 0x0038 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x012f A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x013c A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0178 A[Catch:{ Exception -> 0x0038 }, LOOP:3: B:67:0x0172->B:69:0x0178, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01c3 A[Catch:{ Exception -> 0x0038 }, LOOP:4: B:71:0x01bd->B:73:0x01c3, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01f8 A[Catch:{ Exception -> 0x0038 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(@org.jetbrains.annotations.NotNull com.sumsub.sns.domain.k.a r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.domain.model.a<? extends java.lang.Exception, com.sumsub.sns.core.data.model.g>> r19) {
        /*
            r17 = this;
            r1 = r17
            r0 = r19
            java.lang.String r2 = "addresses"
            boolean r3 = r0 instanceof com.sumsub.sns.domain.k.b
            if (r3 == 0) goto L_0x0019
            r3 = r0
            com.sumsub.sns.domain.k$b r3 = (com.sumsub.sns.domain.k.b) r3
            int r4 = r3.f34942g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f34942g = r4
            goto L_0x001e
        L_0x0019:
            com.sumsub.sns.domain.k$b r3 = new com.sumsub.sns.domain.k$b
            r3.<init>(r1, r0)
        L_0x001e:
            r10 = r3
            java.lang.Object r0 = r10.f34940e
            java.lang.Object r3 = vk.d.f()
            int r4 = r10.f34942g
            r11 = 3
            r12 = 2
            r13 = 1
            r14 = 0
            if (r4 == 0) goto L_0x006a
            if (r4 == r13) goto L_0x0058
            if (r4 == r12) goto L_0x0043
            if (r4 != r11) goto L_0x003b
            sk.u.b(r0)     // Catch:{ Exception -> 0x0038 }
            goto L_0x01f9
        L_0x0038:
            r0 = move-exception
            goto L_0x0201
        L_0x003b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0043:
            java.lang.Object r2 = r10.f34939d
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r10.f34938c
            com.sumsub.sns.core.data.model.g r4 = (com.sumsub.sns.core.data.model.g) r4
            java.lang.Object r5 = r10.f34937b
            com.sumsub.sns.domain.k$a r5 = (com.sumsub.sns.domain.k.a) r5
            java.lang.Object r6 = r10.f34936a
            com.sumsub.sns.domain.k r6 = (com.sumsub.sns.domain.k) r6
            sk.u.b(r0)     // Catch:{ Exception -> 0x0038 }
            goto L_0x0131
        L_0x0058:
            java.lang.Object r4 = r10.f34937b
            com.sumsub.sns.domain.k$a r4 = (com.sumsub.sns.domain.k.a) r4
            java.lang.Object r5 = r10.f34936a
            com.sumsub.sns.domain.k r5 = (com.sumsub.sns.domain.k) r5
            sk.u.b(r0)     // Catch:{ Exception -> 0x0038 }
            r6 = r5
            r16 = r4
            r4 = r0
            r0 = r16
            goto L_0x0084
        L_0x006a:
            sk.u.b(r0)
            com.sumsub.sns.core.data.source.dynamic.b r4 = r1.f34931c     // Catch:{ Exception -> 0x0038 }
            r5 = 0
            r6 = 0
            r8 = 3
            r9 = 0
            r10.f34936a = r1     // Catch:{ Exception -> 0x0038 }
            r0 = r18
            r10.f34937b = r0     // Catch:{ Exception -> 0x0038 }
            r10.f34942g = r13     // Catch:{ Exception -> 0x0038 }
            r7 = r10
            java.lang.Object r4 = ih.a.a(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x0038 }
            if (r4 != r3) goto L_0x0083
            return r3
        L_0x0083:
            r6 = r1
        L_0x0084:
            com.sumsub.sns.core.data.model.g r4 = (com.sumsub.sns.core.data.model.g) r4     // Catch:{ Exception -> 0x0038 }
            java.lang.String r5 = r4.z()     // Catch:{ Exception -> 0x0038 }
            java.util.Map r7 = r0.f()     // Catch:{ Exception -> 0x0038 }
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap     // Catch:{ Exception -> 0x0038 }
            r8.<init>()     // Catch:{ Exception -> 0x0038 }
            java.util.Set r7 = r7.entrySet()     // Catch:{ Exception -> 0x0038 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ Exception -> 0x0038 }
        L_0x009b:
            boolean r9 = r7.hasNext()     // Catch:{ Exception -> 0x0038 }
            if (r9 == 0) goto L_0x00c0
            java.lang.Object r9 = r7.next()     // Catch:{ Exception -> 0x0038 }
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r15 = r9.getKey()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r15 = (java.lang.String) r15     // Catch:{ Exception -> 0x0038 }
            boolean r15 = com.sumsub.sns.core.data.model.i.a(r15)     // Catch:{ Exception -> 0x0038 }
            r15 = r15 ^ r13
            if (r15 == 0) goto L_0x009b
            java.lang.Object r15 = r9.getKey()     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r9 = r9.getValue()     // Catch:{ Exception -> 0x0038 }
            r8.put(r15, r9)     // Catch:{ Exception -> 0x0038 }
            goto L_0x009b
        L_0x00c0:
            java.util.Map r7 = kotlin.collections.n0.z(r8)     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r8 = r7.get(r2)     // Catch:{ Exception -> 0x0038 }
            boolean r9 = r8 instanceof java.util.List     // Catch:{ Exception -> 0x0038 }
            if (r9 == 0) goto L_0x00cf
            java.util.List r8 = (java.util.List) r8     // Catch:{ Exception -> 0x0038 }
            goto L_0x00d0
        L_0x00cf:
            r8 = r14
        L_0x00d0:
            if (r8 == 0) goto L_0x0118
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ Exception -> 0x0038 }
            r9.<init>()     // Catch:{ Exception -> 0x0038 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ Exception -> 0x0038 }
        L_0x00db:
            boolean r15 = r8.hasNext()     // Catch:{ Exception -> 0x0038 }
            if (r15 == 0) goto L_0x00ee
            java.lang.Object r15 = r8.next()     // Catch:{ Exception -> 0x0038 }
            boolean r11 = r15 instanceof java.util.Map     // Catch:{ Exception -> 0x0038 }
            if (r11 == 0) goto L_0x00ec
            r9.add(r15)     // Catch:{ Exception -> 0x0038 }
        L_0x00ec:
            r11 = 3
            goto L_0x00db
        L_0x00ee:
            java.lang.Object r8 = kotlin.collections.z.j0(r9)     // Catch:{ Exception -> 0x0038 }
            java.util.Map r8 = (java.util.Map) r8     // Catch:{ Exception -> 0x0038 }
            if (r8 == 0) goto L_0x0118
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ Exception -> 0x0038 }
            r9.<init>()     // Catch:{ Exception -> 0x0038 }
            r9.add(r8)     // Catch:{ Exception -> 0x0038 }
            com.sumsub.sns.core.data.model.g$a r8 = r4.A()     // Catch:{ Exception -> 0x0038 }
            if (r8 == 0) goto L_0x0115
            java.util.List r8 = r8.n()     // Catch:{ Exception -> 0x0038 }
            if (r8 == 0) goto L_0x0115
            java.util.List r8 = kotlin.collections.z.Z(r8, r13)     // Catch:{ Exception -> 0x0038 }
            boolean r8 = r9.addAll(r8)     // Catch:{ Exception -> 0x0038 }
            kotlin.coroutines.jvm.internal.b.a(r8)     // Catch:{ Exception -> 0x0038 }
        L_0x0115:
            r7.put(r2, r9)     // Catch:{ Exception -> 0x0038 }
        L_0x0118:
            com.sumsub.sns.core.data.source.applicant.b r2 = r6.f34930b     // Catch:{ Exception -> 0x0038 }
            java.util.List r8 = r0.h()     // Catch:{ Exception -> 0x0038 }
            r10.f34936a = r6     // Catch:{ Exception -> 0x0038 }
            r10.f34937b = r0     // Catch:{ Exception -> 0x0038 }
            r10.f34938c = r4     // Catch:{ Exception -> 0x0038 }
            r10.f34939d = r5     // Catch:{ Exception -> 0x0038 }
            r10.f34942g = r12     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r2 = r2.a((java.lang.String) r5, (java.util.Map<java.lang.String, ? extends java.lang.Object>) r7, (java.util.List<java.lang.String>) r8, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g.a>) r10)     // Catch:{ Exception -> 0x0038 }
            if (r2 != r3) goto L_0x012f
            return r3
        L_0x012f:
            r2 = r5
            r5 = r0
        L_0x0131:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch:{ Exception -> 0x0038 }
            r0.<init>()     // Catch:{ Exception -> 0x0038 }
            java.util.List r4 = r4.D()     // Catch:{ Exception -> 0x0038 }
            if (r4 == 0) goto L_0x016a
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ Exception -> 0x0038 }
            r8 = 10
            int r8 = kotlin.collections.s.u(r4, r8)     // Catch:{ Exception -> 0x0038 }
            r7.<init>(r8)     // Catch:{ Exception -> 0x0038 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x0038 }
        L_0x014b:
            boolean r8 = r4.hasNext()     // Catch:{ Exception -> 0x0038 }
            if (r8 == 0) goto L_0x0167
            java.lang.Object r8 = r4.next()     // Catch:{ Exception -> 0x0038 }
            com.sumsub.sns.core.data.model.g$b r8 = (com.sumsub.sns.core.data.model.g.b) r8     // Catch:{ Exception -> 0x0038 }
            java.lang.String r9 = r8.c()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r8 = r8.d()     // Catch:{ Exception -> 0x0038 }
            kotlin.Pair r8 = sk.y.a(r9, r8)     // Catch:{ Exception -> 0x0038 }
            r7.add(r8)     // Catch:{ Exception -> 0x0038 }
            goto L_0x014b
        L_0x0167:
            java.util.Map unused = kotlin.collections.n0.u(r7, r0)     // Catch:{ Exception -> 0x0038 }
        L_0x016a:
            java.util.List r4 = r5.e()     // Catch:{ Exception -> 0x0038 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x0038 }
        L_0x0172:
            boolean r7 = r4.hasNext()     // Catch:{ Exception -> 0x0038 }
            if (r7 == 0) goto L_0x018a
            java.lang.Object r7 = r4.next()     // Catch:{ Exception -> 0x0038 }
            com.sumsub.sns.core.data.model.remote.e r7 = (com.sumsub.sns.core.data.model.remote.e) r7     // Catch:{ Exception -> 0x0038 }
            java.lang.String r8 = r7.c()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r7 = r7.e()     // Catch:{ Exception -> 0x0038 }
            r0.put(r8, r7)     // Catch:{ Exception -> 0x0038 }
            goto L_0x0172
        L_0x018a:
            com.sumsub.sns.core.data.source.applicant.b r4 = r6.f34930b     // Catch:{ Exception -> 0x0038 }
            java.util.Map r6 = r5.f()     // Catch:{ Exception -> 0x0038 }
            com.sumsub.sns.core.data.model.FieldName r7 = com.sumsub.sns.core.data.model.FieldName.email     // Catch:{ Exception -> 0x0038 }
            java.lang.String r7 = r7.getValue()     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r6 = r6.get(r7)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0038 }
            java.util.Map r7 = r5.f()     // Catch:{ Exception -> 0x0038 }
            com.sumsub.sns.core.data.model.FieldName r8 = com.sumsub.sns.core.data.model.FieldName.phone     // Catch:{ Exception -> 0x0038 }
            java.lang.String r8 = r8.getValue()     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r7 = r7.get(r8)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0038 }
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ Exception -> 0x0038 }
            int r9 = r0.size()     // Catch:{ Exception -> 0x0038 }
            r8.<init>(r9)     // Catch:{ Exception -> 0x0038 }
            java.util.Set r0 = r0.entrySet()     // Catch:{ Exception -> 0x0038 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x0038 }
        L_0x01bd:
            boolean r9 = r0.hasNext()     // Catch:{ Exception -> 0x0038 }
            if (r9 == 0) goto L_0x01de
            java.lang.Object r9 = r0.next()     // Catch:{ Exception -> 0x0038 }
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9     // Catch:{ Exception -> 0x0038 }
            com.sumsub.sns.core.data.model.remote.e r11 = new com.sumsub.sns.core.data.model.remote.e     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r12 = r9.getKey()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r9 = r9.getValue()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x0038 }
            r11.<init>(r12, r9)     // Catch:{ Exception -> 0x0038 }
            r8.add(r11)     // Catch:{ Exception -> 0x0038 }
            goto L_0x01bd
        L_0x01de:
            java.util.List r8 = kotlin.collections.z.T0(r8)     // Catch:{ Exception -> 0x0038 }
            java.util.List r9 = r5.g()     // Catch:{ Exception -> 0x0038 }
            r10.f34936a = r14     // Catch:{ Exception -> 0x0038 }
            r10.f34937b = r14     // Catch:{ Exception -> 0x0038 }
            r10.f34938c = r14     // Catch:{ Exception -> 0x0038 }
            r10.f34939d = r14     // Catch:{ Exception -> 0x0038 }
            r0 = 3
            r10.f34942g = r0     // Catch:{ Exception -> 0x0038 }
            r5 = r2
            java.lang.Object r0 = r4.a((java.lang.String) r5, (java.lang.String) r6, (java.lang.String) r7, (java.util.List<com.sumsub.sns.core.data.model.remote.e>) r8, (java.util.List<java.lang.String>) r9, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g>) r10)     // Catch:{ Exception -> 0x0038 }
            if (r0 != r3) goto L_0x01f9
            return r3
        L_0x01f9:
            com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0     // Catch:{ Exception -> 0x0038 }
            com.sumsub.sns.core.domain.model.a$b r2 = new com.sumsub.sns.core.domain.model.a$b     // Catch:{ Exception -> 0x0038 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0038 }
            goto L_0x0206
        L_0x0201:
            com.sumsub.sns.core.domain.model.a$a r2 = new com.sumsub.sns.core.domain.model.a$a
            r2.<init>(r0)
        L_0x0206:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.k.b(com.sumsub.sns.domain.k$a, kotlin.coroutines.d):java.lang.Object");
    }

    public k(@NotNull com.sumsub.sns.core.a aVar) {
        this(aVar.k(), aVar.e(), aVar.m());
    }
}
