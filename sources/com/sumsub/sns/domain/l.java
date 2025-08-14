package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.remote.k;
import com.sumsub.sns.domain.l.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\nB'\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\u0006\u0010\u001b\u001a\u00020\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#J3\u0010\n\u001a\u001a\u0012\b\u0012\u00060\bj\u0002`\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00072\u0006\u0010\u0006\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00118\u0004X\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0004X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u001c8\u0004X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/sumsub/sns/domain/l;", "Lcom/sumsub/sns/domain/l$a;", "P", "Lcom/sumsub/sns/core/domain/base/b;", "", "Lcom/sumsub/sns/core/data/model/remote/k;", "params", "Lcom/sumsub/sns/core/domain/model/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "(Lcom/sumsub/sns/domain/l$a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "", "country", "(Lcom/sumsub/sns/domain/l$a;Lcom/sumsub/sns/core/data/model/g;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "b", "Lcom/sumsub/sns/core/data/source/applicant/b;", "()Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/data/source/settings/b;", "c", "Lcom/sumsub/sns/core/data/source/settings/b;", "d", "()Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "()Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/applicant/b;Lcom/sumsub/sns/core/data/source/settings/b;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class l<P extends a> extends com.sumsub.sns.core.domain.base.b<List<? extends k>, P> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.applicant.b f34943b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.settings.b f34944c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.dynamic.b f34945d;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.domain.UploadBaseDocumentDataUseCase", f = "UploadBaseDocumentDataUseCase.kt", l = {24, 25, 31, 32, 35}, m = "run$suspendImpl")
    static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34948a;

        /* renamed from: b  reason: collision with root package name */
        Object f34949b;

        /* renamed from: c  reason: collision with root package name */
        Object f34950c;

        /* renamed from: d  reason: collision with root package name */
        Object f34951d;

        /* renamed from: e  reason: collision with root package name */
        Object f34952e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f34953f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ l<P> f34954g;

        /* renamed from: h  reason: collision with root package name */
        int f34955h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(l<P> lVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f34954g = lVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34953f = obj;
            this.f34955h |= Integer.MIN_VALUE;
            return l.a(this.f34954g, (a) null, this);
        }
    }

    public l(@NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.applicant.b bVar, @NotNull com.sumsub.sns.core.data.source.settings.b bVar2, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar3) {
        super(aVar);
        this.f34943b = bVar;
        this.f34944c = bVar2;
        this.f34945d = bVar3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x01aa A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x00fc A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0134 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0178 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00c2 A[Catch:{ Exception -> 0x0196 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c3 A[Catch:{ Exception -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00d8 A[Catch:{ Exception -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x011a A[Catch:{ Exception -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0155 A[Catch:{ Exception -> 0x0065 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object a(com.sumsub.sns.domain.l r17, com.sumsub.sns.domain.l.a r18, kotlin.coroutines.d r19) {
        /*
            r1 = r17
            r0 = r19
            boolean r2 = r0 instanceof com.sumsub.sns.domain.l.b
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.sumsub.sns.domain.l$b r2 = (com.sumsub.sns.domain.l.b) r2
            int r3 = r2.f34955h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f34955h = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.domain.l$b r2 = new com.sumsub.sns.domain.l$b
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.f34953f
            java.lang.Object r9 = vk.d.f()
            int r3 = r2.f34955h
            r10 = 5
            r11 = 4
            r12 = 3
            r13 = 2
            r14 = 1
            r15 = 0
            if (r3 == 0) goto L_0x0097
            if (r3 == r14) goto L_0x0081
            if (r3 == r13) goto L_0x0068
            if (r3 == r12) goto L_0x004c
            if (r3 == r11) goto L_0x0043
            if (r3 != r10) goto L_0x003b
            sk.u.b(r0)
            goto L_0x01ab
        L_0x003b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0043:
            java.lang.Object r1 = r2.f34948a
            com.sumsub.sns.domain.l r1 = (com.sumsub.sns.domain.l) r1
            sk.u.b(r0)     // Catch:{ Exception -> 0x0196 }
            goto L_0x018c
        L_0x004c:
            java.lang.Object r1 = r2.f34952e
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r2.f34951d
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r2.f34950c
            com.sumsub.sns.core.data.model.g r4 = (com.sumsub.sns.core.data.model.g) r4
            java.lang.Object r5 = r2.f34949b
            com.sumsub.sns.domain.l$a r5 = (com.sumsub.sns.domain.l.a) r5
            java.lang.Object r6 = r2.f34948a
            com.sumsub.sns.domain.l r6 = (com.sumsub.sns.domain.l) r6
            sk.u.b(r0)     // Catch:{ Exception -> 0x0065 }
            goto L_0x014f
        L_0x0065:
            r0 = move-exception
            goto L_0x0194
        L_0x0068:
            java.lang.Object r1 = r2.f34950c
            com.sumsub.sns.core.data.model.g r1 = (com.sumsub.sns.core.data.model.g) r1
            java.lang.Object r3 = r2.f34949b
            com.sumsub.sns.domain.l$a r3 = (com.sumsub.sns.domain.l.a) r3
            java.lang.Object r4 = r2.f34948a
            com.sumsub.sns.domain.l r4 = (com.sumsub.sns.domain.l) r4
            sk.u.b(r0)     // Catch:{ Exception -> 0x007e }
            r5 = r3
            r16 = r4
            r4 = r1
            r1 = r16
            goto L_0x00c6
        L_0x007e:
            r0 = move-exception
            goto L_0x0198
        L_0x0081:
            java.lang.Object r1 = r2.f34949b
            com.sumsub.sns.domain.l$a r1 = (com.sumsub.sns.domain.l.a) r1
            java.lang.Object r3 = r2.f34948a
            com.sumsub.sns.domain.l r3 = (com.sumsub.sns.domain.l) r3
            sk.u.b(r0)     // Catch:{ Exception -> 0x0093 }
            r16 = r3
            r3 = r0
            r0 = r1
            r1 = r16
            goto L_0x00b0
        L_0x0093:
            r0 = move-exception
            r1 = r3
            goto L_0x0197
        L_0x0097:
            sk.u.b(r0)
            com.sumsub.sns.core.data.source.dynamic.b r3 = r1.f34945d     // Catch:{ Exception -> 0x0196 }
            r4 = 0
            r5 = 0
            r7 = 3
            r8 = 0
            r2.f34948a = r1     // Catch:{ Exception -> 0x0196 }
            r0 = r18
            r2.f34949b = r0     // Catch:{ Exception -> 0x0196 }
            r2.f34955h = r14     // Catch:{ Exception -> 0x0196 }
            r6 = r2
            java.lang.Object r3 = ih.a.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0196 }
            if (r3 != r9) goto L_0x00b0
            return r9
        L_0x00b0:
            com.sumsub.sns.core.data.model.g r3 = (com.sumsub.sns.core.data.model.g) r3     // Catch:{ Exception -> 0x0196 }
            com.sumsub.sns.core.data.source.dynamic.b r4 = r1.f34945d     // Catch:{ Exception -> 0x0196 }
            r2.f34948a = r1     // Catch:{ Exception -> 0x0196 }
            r2.f34949b = r0     // Catch:{ Exception -> 0x0196 }
            r2.f34950c = r3     // Catch:{ Exception -> 0x0196 }
            r2.f34955h = r13     // Catch:{ Exception -> 0x0196 }
            java.lang.Object r4 = r4.b(r14, r2)     // Catch:{ Exception -> 0x0196 }
            if (r4 != r9) goto L_0x00c3
            return r9
        L_0x00c3:
            r5 = r0
            r0 = r4
            r4 = r3
        L_0x00c6:
            com.sumsub.sns.core.data.source.dynamic.d r0 = (com.sumsub.sns.core.data.source.dynamic.d) r0     // Catch:{ Exception -> 0x0196 }
            java.lang.Object r0 = r0.e()     // Catch:{ Exception -> 0x0196 }
            com.sumsub.sns.core.data.model.s r0 = (com.sumsub.sns.core.data.model.s) r0     // Catch:{ Exception -> 0x0196 }
            java.util.List r0 = r0.d()     // Catch:{ Exception -> 0x0196 }
            java.lang.String r3 = r5.a()     // Catch:{ Exception -> 0x0196 }
            if (r3 != 0) goto L_0x0110
            java.util.Iterator r3 = r0.iterator()     // Catch:{ Exception -> 0x0196 }
        L_0x00dc:
            boolean r6 = r3.hasNext()     // Catch:{ Exception -> 0x0196 }
            if (r6 == 0) goto L_0x00fd
            java.lang.Object r6 = r3.next()     // Catch:{ Exception -> 0x0196 }
            r7 = r6
            com.sumsub.sns.core.data.model.Document r7 = (com.sumsub.sns.core.data.model.Document) r7     // Catch:{ Exception -> 0x0196 }
            java.lang.String r7 = r7.getCountry()     // Catch:{ Exception -> 0x0196 }
            if (r7 == 0) goto L_0x00f8
            int r7 = r7.length()     // Catch:{ Exception -> 0x0196 }
            if (r7 != 0) goto L_0x00f6
            goto L_0x00f8
        L_0x00f6:
            r7 = 0
            goto L_0x00f9
        L_0x00f8:
            r7 = 1
        L_0x00f9:
            r7 = r7 ^ r14
            if (r7 == 0) goto L_0x00dc
            goto L_0x00fe
        L_0x00fd:
            r6 = r15
        L_0x00fe:
            com.sumsub.sns.core.data.model.Document r6 = (com.sumsub.sns.core.data.model.Document) r6     // Catch:{ Exception -> 0x0196 }
            if (r6 == 0) goto L_0x0108
            java.lang.String r3 = r6.getCountry()     // Catch:{ Exception -> 0x0196 }
            if (r3 != 0) goto L_0x0110
        L_0x0108:
            java.lang.String r3 = r4.s()     // Catch:{ Exception -> 0x0196 }
            if (r3 != 0) goto L_0x0110
            java.lang.String r3 = "ATA"
        L_0x0110:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x0196 }
        L_0x0114:
            boolean r6 = r0.hasNext()     // Catch:{ Exception -> 0x0196 }
            if (r6 == 0) goto L_0x0134
            java.lang.Object r6 = r0.next()     // Catch:{ Exception -> 0x0196 }
            r7 = r6
            com.sumsub.sns.core.data.model.Document r7 = (com.sumsub.sns.core.data.model.Document) r7     // Catch:{ Exception -> 0x0196 }
            com.sumsub.sns.core.data.model.DocumentType r7 = r7.getType()     // Catch:{ Exception -> 0x0196 }
            com.sumsub.sns.core.data.model.Document r8 = r5.b()     // Catch:{ Exception -> 0x0196 }
            com.sumsub.sns.core.data.model.DocumentType r8 = r8.getType()     // Catch:{ Exception -> 0x0196 }
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r8)     // Catch:{ Exception -> 0x0196 }
            if (r7 == 0) goto L_0x0114
            goto L_0x0135
        L_0x0134:
            r6 = r15
        L_0x0135:
            com.sumsub.sns.core.data.model.Document r6 = (com.sumsub.sns.core.data.model.Document) r6     // Catch:{ Exception -> 0x0196 }
            if (r6 == 0) goto L_0x0145
            com.sumsub.sns.core.data.model.Document$b r0 = r6.getResult()     // Catch:{ Exception -> 0x0196 }
            if (r0 == 0) goto L_0x0145
            java.util.List r0 = r0.h()     // Catch:{ Exception -> 0x0196 }
            if (r0 != 0) goto L_0x0149
        L_0x0145:
            java.util.List r0 = kotlin.collections.r.j()     // Catch:{ Exception -> 0x0196 }
        L_0x0149:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x0196 }
            r6 = r1
            r1 = r0
        L_0x014f:
            boolean r0 = r1.hasNext()     // Catch:{ Exception -> 0x0065 }
            if (r0 == 0) goto L_0x0178
            java.lang.Object r0 = r1.next()     // Catch:{ Exception -> 0x0065 }
            java.lang.Number r0 = (java.lang.Number) r0     // Catch:{ Exception -> 0x0065 }
            int r0 = r0.intValue()     // Catch:{ Exception -> 0x0065 }
            com.sumsub.sns.core.data.source.applicant.b r7 = r6.f34943b     // Catch:{ Exception -> 0x0065 }
            java.lang.String r8 = r4.z()     // Catch:{ Exception -> 0x0065 }
            r2.f34948a = r6     // Catch:{ Exception -> 0x0065 }
            r2.f34949b = r5     // Catch:{ Exception -> 0x0065 }
            r2.f34950c = r4     // Catch:{ Exception -> 0x0065 }
            r2.f34951d = r3     // Catch:{ Exception -> 0x0065 }
            r2.f34952e = r1     // Catch:{ Exception -> 0x0065 }
            r2.f34955h = r12     // Catch:{ Exception -> 0x0065 }
            java.lang.Object r0 = r7.a((java.lang.String) r8, (int) r0, (kotlin.coroutines.d<? super kotlin.Unit>) r2)     // Catch:{ Exception -> 0x0065 }
            if (r0 != r9) goto L_0x014f
            return r9
        L_0x0178:
            r2.f34948a = r6     // Catch:{ Exception -> 0x0065 }
            r2.f34949b = r15     // Catch:{ Exception -> 0x0065 }
            r2.f34950c = r15     // Catch:{ Exception -> 0x0065 }
            r2.f34951d = r15     // Catch:{ Exception -> 0x0065 }
            r2.f34952e = r15     // Catch:{ Exception -> 0x0065 }
            r2.f34955h = r11     // Catch:{ Exception -> 0x0065 }
            java.lang.Object r0 = r6.a(r5, r4, r3, r2)     // Catch:{ Exception -> 0x0065 }
            if (r0 != r9) goto L_0x018b
            return r9
        L_0x018b:
            r1 = r6
        L_0x018c:
            java.util.List r0 = (java.util.List) r0     // Catch:{ Exception -> 0x0196 }
            com.sumsub.sns.core.domain.model.a$b r3 = new com.sumsub.sns.core.domain.model.a$b     // Catch:{ Exception -> 0x0196 }
            r3.<init>(r0)     // Catch:{ Exception -> 0x0196 }
            return r3
        L_0x0194:
            r4 = r6
            goto L_0x0198
        L_0x0196:
            r0 = move-exception
        L_0x0197:
            r4 = r1
        L_0x0198:
            r2.f34948a = r15
            r2.f34949b = r15
            r2.f34950c = r15
            r2.f34951d = r15
            r2.f34952e = r15
            r2.f34955h = r10
            java.lang.Object r0 = r4.a((java.lang.Exception) r0, (kotlin.coroutines.d<? super java.lang.Exception>) r2)
            if (r0 != r9) goto L_0x01ab
            return r9
        L_0x01ab:
            com.sumsub.sns.core.domain.model.a$a r1 = new com.sumsub.sns.core.domain.model.a$a
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.l.a(com.sumsub.sns.domain.l, com.sumsub.sns.domain.l$a, kotlin.coroutines.d):java.lang.Object");
    }

    public abstract Object a(@NotNull P p10, @NotNull g gVar, @NotNull String str, @NotNull kotlin.coroutines.d<? super List<k>> dVar);

    /* renamed from: a */
    public Object b(@NotNull P p10, @NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.domain.model.a<? extends Exception, ? extends List<k>>> dVar) {
        return a(this, p10, dVar);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final com.sumsub.sns.core.data.source.settings.b d() {
        return this.f34944c;
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/domain/l$a;", "", "Lcom/sumsub/sns/core/data/model/Document;", "a", "Lcom/sumsub/sns/core/data/model/Document;", "b", "()Lcom/sumsub/sns/core/data/model/Document;", "document", "", "Ljava/lang/String;", "()Ljava/lang/String;", "country", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Document f34946a;

        /* renamed from: b  reason: collision with root package name */
        private final String f34947b;

        public a(@NotNull Document document, String str) {
            this.f34946a = document;
            this.f34947b = str;
        }

        public final String a() {
            return this.f34947b;
        }

        @NotNull
        public final Document b() {
            return this.f34946a;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(Document document, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(document, (i10 & 2) != 0 ? null : str);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final com.sumsub.sns.core.data.source.applicant.b b() {
        return this.f34943b;
    }
}
