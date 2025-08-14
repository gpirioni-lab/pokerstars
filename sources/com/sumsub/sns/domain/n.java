package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.remote.k;
import com.sumsub.sns.domain.l;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB'\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0018J3\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/domain/n;", "Lcom/sumsub/sns/domain/l;", "Lcom/sumsub/sns/domain/n$a;", "params", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "", "country", "", "Lcom/sumsub/sns/core/data/model/remote/k;", "a", "(Lcom/sumsub/sns/domain/n$a;Lcom/sumsub/sns/core/data/model/g;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/applicant/b;Lcom/sumsub/sns/core/data/source/settings/b;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "Lcom/sumsub/sns/core/a;", "serviceLocator", "(Lcom/sumsub/sns/core/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class n extends l<a> {

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/domain/n$a;", "Lcom/sumsub/sns/domain/l$a;", "Ljava/io/File;", "c", "Ljava/io/File;", "()Ljava/io/File;", "file", "", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "phrase", "Lcom/sumsub/sns/core/data/model/Document;", "document", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Ljava/io/File;Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends l.a {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final File f34969c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final String f34970d;

        public a(@NotNull Document document, @NotNull File file, @NotNull String str) {
            super(document, (String) null, 2, (DefaultConstructorMarker) null);
            this.f34969c = file;
            this.f34970d = str;
        }

        @NotNull
        public final File c() {
            return this.f34969c;
        }

        @NotNull
        public final String d() {
            return this.f34970d;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.domain.UploadDocumentVideoSelfieUseCase", f = "UploadDocumentVideoSelfieUseCase.kt", l = {48}, m = "upload")
    static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34971a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ n f34972b;

        /* renamed from: c  reason: collision with root package name */
        int f34973c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(n nVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f34972b = nVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34971a = obj;
            this.f34973c |= Integer.MIN_VALUE;
            return this.f34972b.a((a) null, (g) null, (String) null, (kotlin.coroutines.d<? super List<k>>) this);
        }
    }

    public n(@NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.applicant.b bVar, @NotNull com.sumsub.sns.core.data.source.settings.b bVar2, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar3) {
        super(aVar, bVar, bVar2, bVar3);
    }

    public n(@NotNull com.sumsub.sns.core.a aVar) {
        this(aVar.k(), aVar.e(), aVar.w(), aVar.m());
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.sumsub.sns.domain.n.a r15, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.g r16, @org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.util.List<com.sumsub.sns.core.data.model.remote.k>> r18) {
        /*
            r14 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.sumsub.sns.domain.n.b
            if (r1 == 0) goto L_0x0016
            r1 = r0
            com.sumsub.sns.domain.n$b r1 = (com.sumsub.sns.domain.n.b) r1
            int r2 = r1.f34973c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0016
            int r2 = r2 - r3
            r1.f34973c = r2
            r2 = r14
            goto L_0x001c
        L_0x0016:
            com.sumsub.sns.domain.n$b r1 = new com.sumsub.sns.domain.n$b
            r2 = r14
            r1.<init>(r14, r0)
        L_0x001c:
            r11 = r1
            java.lang.Object r0 = r11.f34971a
            java.lang.Object r1 = vk.d.f()
            int r3 = r11.f34973c
            r4 = 1
            if (r3 == 0) goto L_0x0036
            if (r3 != r4) goto L_0x002e
            sk.u.b(r0)
            goto L_0x0091
        L_0x002e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0036:
            sk.u.b(r0)
            com.sumsub.sns.core.data.source.settings.b r0 = r14.d()
            java.lang.String r0 = r0.d()
            com.sumsub.sns.core.data.model.Document r3 = r15.b()
            com.sumsub.sns.core.data.model.DocumentType r3 = r3.getType()
            r5 = r16
            java.util.List r3 = r5.b(r3)
            java.lang.Object r3 = kotlin.collections.z.j0(r3)
            com.sumsub.sns.core.data.model.p r3 = (com.sumsub.sns.core.data.model.p) r3
            if (r3 == 0) goto L_0x005c
            java.lang.String r3 = r3.h()
            goto L_0x005d
        L_0x005c:
            r3 = 0
        L_0x005d:
            if (r3 != 0) goto L_0x0065
            com.sumsub.sns.core.data.model.p$a r3 = com.sumsub.sns.core.data.model.p.f33888b
            java.lang.String r3 = r3.f()
        L_0x0065:
            r7 = r3
            java.lang.String r3 = r15.d()
            java.lang.String r3 = com.sumsub.sns.core.common.h.a((java.lang.String) r3)
            java.lang.String r5 = "X-Video-Selfie-Phrase"
            kotlin.Pair r3 = sk.y.a(r5, r3)
            java.util.Map r9 = kotlin.collections.m0.f(r3)
            com.sumsub.sns.core.data.source.applicant.b r3 = r14.b()
            java.io.File r6 = r15.c()
            r11.f34973c = r4
            r8 = 0
            r10 = 0
            r12 = 80
            r13 = 0
            r4 = r0
            r5 = r17
            java.lang.Object r0 = gh.a.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r0 != r1) goto L_0x0091
            return r1
        L_0x0091:
            java.util.List r0 = kotlin.collections.q.e(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.n.a(com.sumsub.sns.domain.n$a, com.sumsub.sns.core.data.model.g, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }
}
