package com.sumsub.sns.core.data.source.applicant.remote;

import com.sumsub.sns.core.common.u;
import com.sumsub.sns.core.common.z0;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.SNSMessage;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.remote.b;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import on.g;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010E\u001a\u00020C\u0012\u0006\u0010H\u001a\u00020F\u0012\u0006\u0010J\u001a\u00020\u0002¢\u0006\u0004\bO\u0010PJ_\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J?\u0010\u000f\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001b0\n2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001dH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010 JM\u0010\u000f\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u00022\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001d2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001dH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010&J#\u0010\u000f\u001a\u00020)2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010*J+\u0010\u000f\u001a\u00020)2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010-JA\u0010\u000f\u001a\u0002002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u00022\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u00101J\u001b\u00104\u001a\u0002032\u0006\u00102\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b4\u0010\u0017J\u001b\u0010\u000f\u001a\u0002032\u0006\u00106\u001a\u000205H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u00107J/\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010/\u001a\u000208H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u00109J+\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b:\u0010\u0017J#\u0010\u000f\u001a\u00020<2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010/\u001a\u00020;H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010=J+\u0010\u000f\u001a\u00020<2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u00022\u0006\u0010/\u001a\u00020?H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010@J\u001b\u0010B\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\bB\u0010\u0017R\u0014\u0010E\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0014\u0010H\u001a\u00020F8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010GR\u0014\u0010J\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010M\u0002\u0004\n\u0002\b\u0019¨\u0006Q"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/c;", "Lcom/sumsub/sns/core/data/source/applicant/a;", "", "applicantId", "country", "Ljava/io/File;", "file", "identityType", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "side", "", "headers", "Lcom/sumsub/sns/core/data/model/DocumentType;", "idDocSetType", "Lcom/sumsub/sns/core/data/model/remote/k;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/IdentitySide;Ljava/util/Map;Lcom/sumsub/sns/core/data/model/DocumentType;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "imageId", "", "(Ljava/lang/String;ILkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/g$d;", "c", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "accessToken", "Lon/f;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "", "fields", "", "unsetFields", "Lcom/sumsub/sns/core/data/model/g$a;", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "email", "phone", "Lcom/sumsub/sns/core/data/model/remote/e;", "customFields", "Lcom/sumsub/sns/core/data/model/g;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/remote/u;", "requestCode", "Lcom/sumsub/sns/core/data/source/applicant/remote/v;", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/u;Lkotlin/coroutines/d;)Ljava/lang/Object;", "verificationId", "code", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "idDocType", "data", "Lcom/sumsub/sns/core/data/source/applicant/remote/e;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "questionnaireId", "Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "e", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "questionnaireSummary", "(Lcom/sumsub/sns/core/data/source/applicant/remote/t;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "(Ljava/lang/String;[BLkotlin/coroutines/d;)Ljava/lang/Object;", "f", "Lcom/sumsub/sns/core/data/source/applicant/remote/b;", "Lcom/sumsub/sns/core/data/source/applicant/remote/y;", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "confirmationId", "Lcom/sumsub/sns/core/data/source/applicant/remote/a;", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/remote/x;", "b", "Lcom/sumsub/sns/core/data/source/applicant/remote/d;", "Lcom/sumsub/sns/core/data/source/applicant/remote/d;", "service", "Lokhttp3/OkHttpClient;", "Lokhttp3/OkHttpClient;", "httpClient", "Ljava/lang/String;", "baseUrl", "Lzn/a;", "d", "Lzn/a;", "json", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/d;Lokhttp3/OkHttpClient;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c implements com.sumsub.sns.core.data.source.applicant.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d f34163a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final OkHttpClient f34164b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f34165c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final zn.a f34166d = u.a();

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 7, 1})
    public static final class a implements on.f<SNSMessage.ServerMessage> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ on.f f34167a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34168b;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.data.source.applicant.remote.c$a$a  reason: collision with other inner class name */
        public static final class C0568a<T> implements g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g f34169a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ c f34170b;

            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.applicant.remote.ApplicantRemoteDataSource$applicantState$$inlined$map$1$2", f = "ApplicantRemoteDataSource.kt", l = {224}, m = "emit")
            /* renamed from: com.sumsub.sns.core.data.source.applicant.remote.c$a$a$a  reason: collision with other inner class name */
            public static final class C0569a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: a  reason: collision with root package name */
                /* synthetic */ Object f34171a;

                /* renamed from: b  reason: collision with root package name */
                int f34172b;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ C0568a f34173d;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0569a(C0568a aVar, kotlin.coroutines.d dVar) {
                    super(dVar);
                    this.f34173d = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f34171a = obj;
                    this.f34172b |= Integer.MIN_VALUE;
                    return this.f34173d.emit((Object) null, this);
                }
            }

            public C0568a(g gVar, c cVar) {
                this.f34169a = gVar;
                this.f34170b = cVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.sumsub.sns.core.data.source.applicant.remote.c.a.C0568a.C0569a
                    if (r0 == 0) goto L_0x0013
                    r0 = r7
                    com.sumsub.sns.core.data.source.applicant.remote.c$a$a$a r0 = (com.sumsub.sns.core.data.source.applicant.remote.c.a.C0568a.C0569a) r0
                    int r1 = r0.f34172b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f34172b = r1
                    goto L_0x0018
                L_0x0013:
                    com.sumsub.sns.core.data.source.applicant.remote.c$a$a$a r0 = new com.sumsub.sns.core.data.source.applicant.remote.c$a$a$a
                    r0.<init>(r5, r7)
                L_0x0018:
                    java.lang.Object r7 = r0.f34171a
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f34172b
                    r3 = 1
                    if (r2 == 0) goto L_0x0031
                    if (r2 != r3) goto L_0x0029
                    sk.u.b(r7)
                    goto L_0x004d
                L_0x0029:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L_0x0031:
                    sk.u.b(r7)
                    on.g r7 = r5.f34169a
                    java.lang.String r6 = (java.lang.String) r6
                    com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$j r2 = com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.Companion
                    com.sumsub.sns.core.data.source.applicant.remote.c r4 = r5.f34170b
                    zn.a r4 = r4.f34166d
                    com.sumsub.sns.core.data.model.SNSMessage$ServerMessage r6 = r2.a(r4, r6)
                    r0.f34172b = r3
                    java.lang.Object r6 = r7.emit(r6, r0)
                    if (r6 != r1) goto L_0x004d
                    return r1
                L_0x004d:
                    kotlin.Unit r6 = kotlin.Unit.f39065a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.c.a.C0568a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        public a(on.f fVar, c cVar) {
            this.f34167a = fVar;
            this.f34168b = cVar;
        }

        public Object collect(@NotNull g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object collect = this.f34167a.collect(new C0568a(gVar, this.f34168b), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.applicant.remote.ApplicantRemoteDataSource", f = "ApplicantRemoteDataSource.kt", l = {189}, m = "getApplicantAddress")
    /* renamed from: com.sumsub.sns.core.data.source.applicant.remote.c$c  reason: collision with other inner class name */
    static final class C0570c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34174a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34175b;

        /* renamed from: c  reason: collision with root package name */
        int f34176c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0570c(c cVar, kotlin.coroutines.d<? super C0570c> dVar) {
            super(dVar);
            this.f34175b = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34174a = obj;
            this.f34176c |= Integer.MIN_VALUE;
            return this.f34175b.f((String) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.applicant.remote.ApplicantRemoteDataSource", f = "ApplicantRemoteDataSource.kt", l = {141}, m = "setCustomFields")
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34177a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34178b;

        /* renamed from: c  reason: collision with root package name */
        int f34179c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(c cVar, kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
            this.f34178b = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34177a = obj;
            this.f34179c |= Integer.MIN_VALUE;
            return this.f34178b.a((String) null, (String) null, (String) null, (List<com.sumsub.sns.core.data.model.remote.e>) null, (List<String>) null, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.applicant.remote.ApplicantRemoteDataSource", f = "ApplicantRemoteDataSource.kt", l = {127}, m = "setFields")
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34180a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34181b;

        /* renamed from: c  reason: collision with root package name */
        int f34182c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(c cVar, kotlin.coroutines.d<? super e> dVar) {
            super(dVar);
            this.f34181b = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34180a = obj;
            this.f34182c |= Integer.MIN_VALUE;
            return this.f34181b.a((String) null, (Map<String, ? extends Object>) null, (List<String>) null, (kotlin.coroutines.d<? super g.a>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.applicant.remote.ApplicantRemoteDataSource", f = "ApplicantRemoteDataSource.kt", l = {115}, m = "setPending")
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34183a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34184b;

        /* renamed from: c  reason: collision with root package name */
        int f34185c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(c cVar, kotlin.coroutines.d<? super f> dVar) {
            super(dVar);
            this.f34184b = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34183a = obj;
            this.f34185c |= Integer.MIN_VALUE;
            return this.f34184b.c((String) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.applicant.remote.ApplicantRemoteDataSource", f = "ApplicantRemoteDataSource.kt", l = {109}, m = "uploadFile")
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34186a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34187b;

        /* renamed from: c  reason: collision with root package name */
        int f34188c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(c cVar, kotlin.coroutines.d<? super h> dVar) {
            super(dVar);
            this.f34187b = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34186a = obj;
            this.f34188c |= Integer.MIN_VALUE;
            return this.f34187b.a((String) null, (String) null, (File) null, (String) null, (IdentitySide) null, (Map<String, String>) null, (DocumentType) null, this);
        }
    }

    public c(@NotNull d dVar, @NotNull OkHttpClient okHttpClient, @NotNull String str) {
        this.f34163a = dVar;
        this.f34164b = okHttpClient;
        this.f34165c = str;
    }

    public Object b(@NotNull String str, @NotNull kotlin.coroutines.d<? super x> dVar) {
        return this.f34163a.b(str, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object c(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g.d> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.sumsub.sns.core.data.source.applicant.remote.c.f
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.sumsub.sns.core.data.source.applicant.remote.c$f r0 = (com.sumsub.sns.core.data.source.applicant.remote.c.f) r0
            int r1 = r0.f34185c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34185c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.applicant.remote.c$f r0 = new com.sumsub.sns.core.data.source.applicant.remote.c$f
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f34183a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34185c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r6)
            goto L_0x003f
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            sk.u.b(r6)
            com.sumsub.sns.core.data.source.applicant.remote.d r6 = r4.f34163a
            r0.f34185c = r3
            java.lang.Object r6 = r6.c(r5, r0)
            if (r6 != r1) goto L_0x003f
            return r1
        L_0x003f:
            com.sumsub.sns.core.data.model.remote.response.d$c$f r6 = (com.sumsub.sns.core.data.model.remote.response.d.c.f) r6
            com.sumsub.sns.core.data.model.g$d r5 = com.sumsub.sns.core.data.model.remote.response.e.a((com.sumsub.sns.core.data.model.remote.response.d.c.f) r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.c.c(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public Object e(@NotNull String str, @NotNull kotlin.coroutines.d<? super r> dVar) {
        return this.f34163a.f(str, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0054 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object f(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.util.Map<java.lang.String, ? extends java.lang.Object>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.sumsub.sns.core.data.source.applicant.remote.c.C0570c
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.sumsub.sns.core.data.source.applicant.remote.c$c r0 = (com.sumsub.sns.core.data.source.applicant.remote.c.C0570c) r0
            int r1 = r0.f34176c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34176c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.applicant.remote.c$c r0 = new com.sumsub.sns.core.data.source.applicant.remote.c$c
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f34174a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34176c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r6)
            goto L_0x003f
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            sk.u.b(r6)
            com.sumsub.sns.core.data.source.applicant.remote.d r6 = r4.f34163a
            r0.f34176c = r3
            java.lang.Object r6 = r6.e(r5, r0)
            if (r6 != r1) goto L_0x003f
            return r1
        L_0x003f:
            com.sumsub.sns.core.data.model.remote.response.d$c$d r6 = (com.sumsub.sns.core.data.model.remote.response.d.c.C0561d) r6
            com.sumsub.sns.core.data.model.remote.response.d$c$c r5 = r6.J()
            if (r5 == 0) goto L_0x0054
            java.util.List r5 = r5.n()
            if (r5 == 0) goto L_0x0054
            java.lang.Object r5 = kotlin.collections.z.j0(r5)
            java.util.Map r5 = (java.util.Map) r5
            goto L_0x0055
        L_0x0054:
            r5 = 0
        L_0x0055:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.c.f(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r24, @org.jetbrains.annotations.NotNull java.lang.String r25, @org.jetbrains.annotations.NotNull java.io.File r26, java.lang.String r27, com.sumsub.sns.core.data.model.IdentitySide r28, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> r29, com.sumsub.sns.core.data.model.DocumentType r30, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.remote.k> r31) {
        /*
            r23 = this;
            r0 = r23
            r1 = r26
            r2 = r27
            r3 = r31
            boolean r4 = r3 instanceof com.sumsub.sns.core.data.source.applicant.remote.c.h
            if (r4 == 0) goto L_0x001b
            r4 = r3
            com.sumsub.sns.core.data.source.applicant.remote.c$h r4 = (com.sumsub.sns.core.data.source.applicant.remote.c.h) r4
            int r5 = r4.f34188c
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.f34188c = r5
            goto L_0x0020
        L_0x001b:
            com.sumsub.sns.core.data.source.applicant.remote.c$h r4 = new com.sumsub.sns.core.data.source.applicant.remote.c$h
            r4.<init>(r0, r3)
        L_0x0020:
            r11 = r4
            java.lang.Object r3 = r11.f34186a
            java.lang.Object r4 = vk.d.f()
            int r5 = r11.f34188c
            r12 = 0
            r6 = 1
            if (r5 == 0) goto L_0x003c
            if (r5 != r6) goto L_0x0034
            sk.u.b(r3)
            goto L_0x00d9
        L_0x0034:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x003c:
            sk.u.b(r3)
            okhttp3.MultipartBody$Part$Companion r3 = okhttp3.MultipartBody.Part.Companion
            java.lang.String r5 = r26.getName()
            okhttp3.RequestBody$Companion r7 = okhttp3.RequestBody.Companion
            okhttp3.MediaType$Companion r8 = okhttp3.MediaType.Companion
            java.lang.String r9 = "multipart/form-data"
            okhttp3.MediaType r10 = r8.parse(r9)
            okhttp3.RequestBody r10 = r7.create((java.io.File) r1, (okhttp3.MediaType) r10)
            java.lang.String r13 = "content"
            okhttp3.MultipartBody$Part r3 = r3.createFormData(r13, r5, r10)
            if (r2 == 0) goto L_0x0067
            com.sumsub.sns.core.data.model.p$a r5 = com.sumsub.sns.core.data.model.p.f33888b
            java.lang.String r5 = r5.c()
            boolean r5 = kotlin.text.r.B(r5, r2, r6)
            if (r5 == 0) goto L_0x0069
        L_0x0067:
            java.lang.String r2 = "FILE_ATTACHMENT"
        L_0x0069:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r10 = "country"
            r13 = r25
            r5.put(r10, r13)
            java.lang.String r10 = "idDocType"
            r5.put(r10, r2)
            if (r28 == 0) goto L_0x0087
            java.lang.String r2 = r28.getValue()
            if (r2 == 0) goto L_0x0087
            java.lang.String r10 = "idDocSubType"
            r5.put(r10, r2)
        L_0x0087:
            java.lang.String r2 = r5.toString()
            okhttp3.MediaType r8 = r8.parse(r9)
            okhttp3.RequestBody r8 = r7.create((java.lang.String) r2, (okhttp3.MediaType) r8)
            com.sumsub.log.a r13 = com.sumsub.log.a.f32454a
            java.lang.String r14 = com.sumsub.log.c.a(r23)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r7 = "ApplicantRemoteDataSource.uploadFile: meta="
            r2.append(r7)
            r2.append(r5)
            java.lang.String r5 = ", fileName="
            r2.append(r5)
            r2.append(r1)
            java.lang.String r1 = ".name"
            r2.append(r1)
            java.lang.String r15 = r2.toString()
            r16 = 0
            r17 = 4
            r18 = 0
            wg.a.a(r13, r14, r15, r16, r17, r18)
            com.sumsub.sns.core.data.source.applicant.remote.d r5 = r0.f34163a
            if (r30 == 0) goto L_0x00ca
            java.lang.String r1 = r30.c()
            r10 = r1
            goto L_0x00cb
        L_0x00ca:
            r10 = r12
        L_0x00cb:
            r11.f34188c = r6
            r6 = r24
            r7 = r3
            r9 = r29
            java.lang.Object r3 = r5.a(r6, r7, r8, r9, r10, r11)
            if (r3 != r4) goto L_0x00d9
            return r4
        L_0x00d9:
            retrofit2.u r3 = (retrofit2.u) r3
            okhttp3.Headers r1 = r3.e()
            java.lang.String r2 = "X-Image-Id"
            java.lang.String r20 = r1.get(r2)
            if (r20 == 0) goto L_0x0104
            java.lang.Object r1 = r3.a()
            r13 = r1
            com.sumsub.sns.core.data.model.remote.k r13 = (com.sumsub.sns.core.data.model.remote.k) r13
            if (r13 == 0) goto L_0x0102
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 63
            r22 = 0
            com.sumsub.sns.core.data.model.remote.k r12 = com.sumsub.sns.core.data.model.remote.k.a(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
        L_0x0102:
            if (r12 != 0) goto L_0x010b
        L_0x0104:
            java.lang.Object r1 = r3.a()
            r12 = r1
            com.sumsub.sns.core.data.model.remote.k r12 = (com.sumsub.sns.core.data.model.remote.k) r12
        L_0x010b:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.c.a(java.lang.String, java.lang.String, java.io.File, java.lang.String, com.sumsub.sns.core.data.model.IdentitySide, java.util.Map, com.sumsub.sns.core.data.model.DocumentType, kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull String str, int i10, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object a10 = this.f34163a.a(str, i10, dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }

    @NotNull
    public on.f<SNSMessage.ServerMessage> a(@NotNull String str) {
        return new a(z0.a(this.f34164b, this.f34165c + "ws/iframe?token=" + str), this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.lang.Object> r18, java.util.List<java.lang.String> r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g.a> r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r20
            boolean r2 = r1 instanceof com.sumsub.sns.core.data.source.applicant.remote.c.e
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.sumsub.sns.core.data.source.applicant.remote.c$e r2 = (com.sumsub.sns.core.data.source.applicant.remote.c.e) r2
            int r3 = r2.f34182c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f34182c = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.core.data.source.applicant.remote.c$e r2 = new com.sumsub.sns.core.data.source.applicant.remote.c$e
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.f34180a
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f34182c
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L_0x0037
            if (r4 != r6) goto L_0x002f
            sk.u.b(r1)
            goto L_0x00b2
        L_0x002f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0037:
            sk.u.b(r1)
            zn.a r1 = r0.f34166d
            bo.d r4 = r1.a()
            kotlin.reflect.KTypeProjection$a r7 = kotlin.reflect.KTypeProjection.f39176c
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            kotlin.reflect.p r8 = kotlin.jvm.internal.n0.n(r8)
            kotlin.reflect.KTypeProjection r8 = r7.d(r8)
            java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
            kotlin.reflect.p r9 = kotlin.jvm.internal.n0.n(r9)
            kotlin.reflect.KTypeProjection r7 = r7.d(r9)
            java.lang.Class<java.util.Map> r9 = java.util.Map.class
            kotlin.reflect.p r7 = kotlin.jvm.internal.n0.p(r9, r8, r7)
            wn.c r4 = wn.n.c(r4, r7)
            r7 = r18
            java.lang.String r1 = r1.c(r4, r7)
            com.sumsub.log.a r7 = com.sumsub.log.a.f32454a
            java.lang.String r8 = com.sumsub.log.c.a(r16)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r9 = "setFields: "
            r4.append(r9)
            r4.append(r1)
            java.lang.String r9 = r4.toString()
            r10 = 0
            r11 = 4
            r12 = 0
            wg.a.a(r7, r8, r9, r10, r11, r12)
            com.sumsub.sns.core.data.source.applicant.remote.d r4 = r0.f34163a
            okhttp3.RequestBody$Companion r7 = okhttp3.RequestBody.Companion
            okhttp3.MediaType$Companion r8 = okhttp3.MediaType.Companion
            java.lang.String r9 = "application/json; charset=utf-8"
            okhttp3.MediaType r8 = r8.parse(r9)
            okhttp3.RequestBody r1 = r7.create((java.lang.String) r1, (okhttp3.MediaType) r8)
            if (r19 == 0) goto L_0x00a6
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 62
            r15 = 0
            java.lang.String r8 = ","
            r7 = r19
            java.lang.String r7 = kotlin.collections.z.r0(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L_0x00a7
        L_0x00a6:
            r7 = r5
        L_0x00a7:
            r2.f34182c = r6
            r8 = r17
            java.lang.Object r1 = r4.a((java.lang.String) r8, (okhttp3.RequestBody) r1, (java.lang.String) r7, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.remote.response.d.c.C0560c>) r2)
            if (r1 != r3) goto L_0x00b2
            return r3
        L_0x00b2:
            com.sumsub.sns.core.data.model.remote.response.d$c$c r1 = (com.sumsub.sns.core.data.model.remote.response.d.c.C0560c) r1
            com.sumsub.sns.core.data.model.g$a r1 = com.sumsub.sns.core.data.model.remote.response.e.a(r1, r5, r6, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.c.a(java.lang.String, java.util.Map, java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r16, java.lang.String r17, java.lang.String r18, @org.jetbrains.annotations.NotNull java.util.List<com.sumsub.sns.core.data.model.remote.e> r19, java.util.List<java.lang.String> r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g> r21) {
        /*
            r15 = this;
            r0 = r15
            r1 = r21
            boolean r2 = r1 instanceof com.sumsub.sns.core.data.source.applicant.remote.c.d
            if (r2 == 0) goto L_0x0016
            r2 = r1
            com.sumsub.sns.core.data.source.applicant.remote.c$d r2 = (com.sumsub.sns.core.data.source.applicant.remote.c.d) r2
            int r3 = r2.f34179c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0016
            int r3 = r3 - r4
            r2.f34179c = r3
            goto L_0x001b
        L_0x0016:
            com.sumsub.sns.core.data.source.applicant.remote.c$d r2 = new com.sumsub.sns.core.data.source.applicant.remote.c$d
            r2.<init>(r15, r1)
        L_0x001b:
            java.lang.Object r1 = r2.f34177a
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f34179c
            r5 = 1
            if (r4 == 0) goto L_0x0034
            if (r4 != r5) goto L_0x002c
            sk.u.b(r1)
            goto L_0x0063
        L_0x002c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0034:
            sk.u.b(r1)
            com.sumsub.sns.core.data.source.applicant.remote.d r1 = r0.f34163a
            com.sumsub.sns.core.data.model.remote.d r4 = new com.sumsub.sns.core.data.model.remote.d
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r4.<init>(r6, r7, r8, r9)
            if (r20 == 0) goto L_0x0059
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 62
            r14 = 0
            java.lang.String r7 = ","
            r6 = r20
            java.lang.String r6 = kotlin.collections.z.r0(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            goto L_0x005a
        L_0x0059:
            r6 = 0
        L_0x005a:
            r2.f34179c = r5
            java.lang.Object r1 = r1.a((com.sumsub.sns.core.data.model.remote.d) r4, (java.lang.String) r6, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.remote.response.d.c.C0561d>) r2)
            if (r1 != r3) goto L_0x0063
            return r3
        L_0x0063:
            com.sumsub.sns.core.data.model.remote.response.d$c$d r1 = (com.sumsub.sns.core.data.model.remote.response.d.c.C0561d) r1
            com.sumsub.sns.core.data.model.g r1 = com.sumsub.sns.core.data.model.remote.response.e.a((com.sumsub.sns.core.data.model.remote.response.d.c.C0561d) r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.c.a(java.lang.String, java.lang.String, java.lang.String, java.util.List, java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull String str, @NotNull u uVar, @NotNull kotlin.coroutines.d<? super v> dVar) {
        return this.f34163a.a(str, uVar, dVar);
    }

    public Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull kotlin.coroutines.d<? super v> dVar) {
        return this.f34163a.a(str, str2, str3, dVar);
    }

    public Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<String> list, @NotNull kotlin.coroutines.d<? super e> dVar) {
        return this.f34163a.a(str, new b(str2, str3, str4, list), dVar);
    }

    public Object a(@NotNull t tVar, @NotNull kotlin.coroutines.d<? super r> dVar) {
        return this.f34163a.a(tVar, dVar);
    }

    public Object a(@NotNull String str, @NotNull byte[] bArr, @NotNull kotlin.coroutines.d<? super Map<String, ? extends Object>> dVar) {
        return this.f34163a.a(str, RequestBody.Companion.create$default(RequestBody.Companion, bArr, MediaType.Companion.parse("application/json"), 0, 0, 6, (Object) null), dVar);
    }

    public Object a(@NotNull String str, @NotNull b bVar, @NotNull kotlin.coroutines.d<? super y> dVar) {
        return this.f34163a.a(str, bVar, dVar);
    }

    public Object a(@NotNull String str, @NotNull String str2, @NotNull a aVar, @NotNull kotlin.coroutines.d<? super y> dVar) {
        return this.f34163a.a(str, str2, aVar, dVar);
    }
}
