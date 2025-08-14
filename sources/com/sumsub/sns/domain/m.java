package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.remote.k;
import com.sumsub.sns.domain.l;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.j0;
import ln.m0;
import ln.n0;
import ln.o0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB'\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0018J3\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/domain/m;", "Lcom/sumsub/sns/domain/l;", "Lcom/sumsub/sns/domain/m$a;", "params", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "", "country", "", "Lcom/sumsub/sns/core/data/model/remote/k;", "a", "(Lcom/sumsub/sns/domain/m$a;Lcom/sumsub/sns/core/data/model/g;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/applicant/b;Lcom/sumsub/sns/core/data/source/settings/b;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "Lcom/sumsub/sns/core/a;", "serviceLocator", "(Lcom/sumsub/sns/core/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class m extends l<a> {

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/domain/m$a;", "Lcom/sumsub/sns/domain/l$a;", "", "Lcom/sumsub/sns/core/data/model/m;", "c", "Ljava/util/List;", "()Ljava/util/List;", "results", "Lcom/sumsub/sns/core/data/model/Document;", "document", "", "country", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Ljava/lang/String;Ljava/util/List;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends l.a {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final List<com.sumsub.sns.core.data.model.m> f34956c;

        public a(@NotNull Document document, String str, @NotNull List<com.sumsub.sns.core.data.model.m> list) {
            super(document, str);
            this.f34956c = list;
        }

        @NotNull
        public final List<com.sumsub.sns.core.data.model.m> c() {
            return this.f34956c;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "Lcom/sumsub/sns/core/data/model/remote/k;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.domain.UploadDocumentImagesUseCase$upload$2", f = "UploadDocumentImagesUseCase.kt", l = {55}, m = "invokeSuspend")
    static final class b extends kotlin.coroutines.jvm.internal.l implements Function2<m0, d<? super List<? extends k>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34957a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f34958b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a f34959c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ m f34960d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ g f34961e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f34962f;

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/sumsub/sns/core/data/model/remote/k;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.domain.UploadDocumentImagesUseCase$upload$2$2$1", f = "UploadDocumentImagesUseCase.kt", l = {46}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<m0, d<? super k>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f34963a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ m f34964b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ g f34965c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ String f34966d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ com.sumsub.sns.core.data.model.m f34967e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ a f34968f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(m mVar, g gVar, String str, com.sumsub.sns.core.data.model.m mVar2, a aVar, d<? super a> dVar) {
                super(2, dVar);
                this.f34964b = mVar;
                this.f34965c = gVar;
                this.f34966d = str;
                this.f34967e = mVar2;
                this.f34968f = aVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, d<? super k> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new a(this.f34964b, this.f34965c, this.f34966d, this.f34967e, this.f34968f, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f34963a;
                if (i10 == 0) {
                    u.b(obj);
                    com.sumsub.sns.core.data.source.applicant.b b10 = this.f34964b.b();
                    String z10 = this.f34965c.z();
                    String str = this.f34966d;
                    File i11 = this.f34967e.i();
                    String l10 = this.f34967e.l();
                    IdentitySide k10 = this.f34967e.k();
                    DocumentType type = this.f34968f.b().getType();
                    this.f34963a = 1;
                    obj = gh.a.a(b10, z10, str, i11, l10, k10, (Map) null, type, this, 32, (Object) null);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a aVar, m mVar, g gVar, String str, d<? super b> dVar) {
            super(2, dVar);
            this.f34959c = aVar;
            this.f34960d = mVar;
            this.f34961e = gVar;
            this.f34962f = str;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super List<k>> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            b bVar = new b(this.f34959c, this.f34960d, this.f34961e, this.f34962f, dVar);
            bVar.f34958b = obj;
            return bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34957a;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var = (m0) this.f34958b;
                List<com.sumsub.sns.core.data.model.m> c10 = this.f34959c.c();
                ArrayList<com.sumsub.sns.core.data.model.m> arrayList = new ArrayList<>();
                for (T next : c10) {
                    if (!((com.sumsub.sns.core.data.model.m) next).j()) {
                        arrayList.add(next);
                    }
                }
                m mVar = this.f34960d;
                g gVar = this.f34961e;
                String str = this.f34962f;
                a aVar = this.f34959c;
                ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
                for (com.sumsub.sns.core.data.model.m aVar2 : arrayList) {
                    j0 b10 = c1.b();
                    ArrayList arrayList3 = arrayList2;
                    a aVar3 = new a(mVar, gVar, str, aVar2, aVar, (d<? super a>) null);
                    arrayList3.add(k.b(m0Var, b10, (o0) null, aVar3, 2, (Object) null));
                    arrayList2 = arrayList3;
                    aVar = aVar;
                    str = str;
                    gVar = gVar;
                }
                this.f34957a = 1;
                Object a10 = ln.f.a(arrayList2, this);
                if (a10 == f10) {
                    return f10;
                }
                return a10;
            } else if (i10 == 1) {
                u.b(obj);
                return obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public m(@NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.applicant.b bVar, @NotNull com.sumsub.sns.core.data.source.settings.b bVar2, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar3) {
        super(aVar, bVar, bVar2, bVar3);
    }

    public m(@NotNull com.sumsub.sns.core.a aVar) {
        this(aVar.k(), aVar.e(), aVar.w(), aVar.m());
    }

    public Object a(@NotNull a aVar, @NotNull g gVar, @NotNull String str, @NotNull d<? super List<k>> dVar) {
        return n0.f(new b(aVar, this, gVar, str, (d<? super b>) null), dVar);
    }
}
