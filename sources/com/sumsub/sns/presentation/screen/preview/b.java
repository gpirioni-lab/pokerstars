package com.sumsub.sns.presentation.screen.preview;

import androidx.lifecycle.v0;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.p;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.presentation.screen.preview.b.d;
import com.urbanairship.util.Attributes;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.y;
import kotlin.reflect.l;
import ln.c1;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 A*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0004\b\u001f$&B/\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010\"\u001a\u00020\u001e\u0012\u0006\u0010(\u001a\u00020#\u0012\u0006\u0010+\u001a\u00020)¢\u0006\u0004\b?\u0010@J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&J1\u0010\b\u001a\u00020\u00042\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u000fJ0\u0010\b\u001a\u00020\u00042\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH\u0004ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0010J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0014J'\u0010\b\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0017J\u001c\u0010\b\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\rH\u0004R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\u001e8\u0004X\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\b\u0010!R\u001a\u0010(\u001a\u00020#8\u0004X\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010*R/\u00101\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8D@DX\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010.\u001a\u0004\b$\u0010/\"\u0004\b\b\u00100R6\u00108\u001a\u0016\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,\u0018\u000102j\u0004\u0018\u0001`38\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b\u001f\u00106\"\u0004\b\b\u00107R6\u0010:\u001a\u0016\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,\u0018\u000102j\u0004\u0018\u0001`38\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b9\u00105\u001a\u0004\b9\u00106\"\u0004\b\u001f\u00107R+\u0010<\u001a\u00020,2\u0006\u0010-\u001a\u00020,8D@DX\u0002¢\u0006\u0012\n\u0004\b;\u0010.\u001a\u0004\b4\u0010/\"\u0004\b\u001f\u00100\u0002\u0004\n\u0002\b\u0019¨\u0006B"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/b;", "Lcom/sumsub/sns/presentation/screen/preview/b$d;", "S", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "", "onLoad", "Lcom/sumsub/sns/core/data/model/Document;", "document", "a", "", "show", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "", "block", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/d;)Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/sumsub/sns/core/domain/b;", "countriesResultData", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/e;", "config", "(Lcom/sumsub/sns/core/data/model/g;Lcom/sumsub/sns/core/data/model/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "exception", "payload", "Lcom/sumsub/sns/core/data/model/Document;", "e", "()Lcom/sumsub/sns/core/data/model/Document;", "Lcom/sumsub/sns/core/data/source/common/a;", "b", "Lcom/sumsub/sns/core/data/source/common/a;", "()Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "c", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "d", "()Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/domain/a;", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "", "<set-?>", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "country", "", "Lcom/sumsub/sns/core/data/model/CountryCodeToNameMap;", "f", "Ljava/util/Map;", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "countries", "g", "includedCountries", "h", "idDocType", "Landroidx/lifecycle/n0;", "savedStateHandle", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Landroidx/lifecycle/n0;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/domain/a;)V", "i", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class b<S extends d> extends SNSViewModel<S> {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f35390i = new a((DefaultConstructorMarker) null);

    /* renamed from: j  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35391j;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Document f35392a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f35393b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.dynamic.b f35394c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final com.sumsub.sns.core.domain.a f35395d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35396e;

    /* renamed from: f  reason: collision with root package name */
    private Map<String, String> f35397f;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, String> f35398g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final com.sumsub.sns.core.presentation.screen.base.a f35399h;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/b$a;", "", "", "KEY_COUNTRY", "Ljava/lang/String;", "KEY_ID_DOC_TYPE", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/b$b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/Document;", "a", "Lcom/sumsub/sns/core/data/model/Document;", "b", "()Lcom/sumsub/sns/core/data/model/Document;", "document", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.preview.b$b  reason: collision with other inner class name */
    public static final class C0612b implements SNSViewModel.SNSViewModelEvent {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Document f35400a;

        public C0612b(@NotNull Document document) {
            this.f35400a = document;
        }

        @NotNull
        public final Document b() {
            return this.f35400a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0612b) && Intrinsics.a(this.f35400a, ((C0612b) obj).f35400a);
        }

        public int hashCode() {
            return this.f35400a.hashCode();
        }

        @NotNull
        public String toString() {
            return "DocumentUploaded(document=" + this.f35400a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/b$c;", "", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static class c {
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/b$d;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static class d implements SNSViewModel.SNSViewModelState {
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/b$d;", "S", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.SNSBaseDocumentPreviewViewModel$launchIOWithProgress$1", f = "SNSBaseDocumentPreviewViewModel.kt", l = {75}, m = "invokeSuspend")
    static final class e extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35401a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b<S> f35402b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Function1<kotlin.coroutines.d<? super Unit>, Object> f35403c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(b<S> bVar, Function1<? super kotlin.coroutines.d<? super Unit>, ? extends Object> function1, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f35402b = bVar;
            this.f35403c = function1;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f35402b, this.f35403c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35401a;
            if (i10 == 0) {
                u.b(obj);
                b<S> bVar = this.f35402b;
                Function1<kotlin.coroutines.d<? super Unit>, Object> function1 = this.f35403c;
                this.f35401a = 1;
                if (bVar.a((Function1<? super kotlin.coroutines.d<? super Unit>, ? extends Object>) function1, (kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/b$d;", "S", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.SNSBaseDocumentPreviewViewModel$onLoad$1", f = "SNSBaseDocumentPreviewViewModel.kt", l = {40, 43, 51}, m = "invokeSuspend")
    static final class f extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35404a;

        /* renamed from: b  reason: collision with root package name */
        int f35405b;

        /* renamed from: c  reason: collision with root package name */
        private /* synthetic */ Object f35406c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b<S> f35407d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(b<S> bVar, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f35407d = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            f fVar = new f(this.f35407d, dVar);
            fVar.f35406c = obj;
            return fVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:34:0x00b4 A[Catch:{ all -> 0x0018 }] */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x00f4 A[Catch:{ all -> 0x0018 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r14.f35405b
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L_0x003e
                if (r1 == r5) goto L_0x0036
                if (r1 == r4) goto L_0x0023
                if (r1 != r3) goto L_0x001b
                sk.u.b(r15)     // Catch:{ all -> 0x0018 }
                goto L_0x0104
            L_0x0018:
                r15 = move-exception
                goto L_0x00ff
            L_0x001b:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L_0x0023:
                java.lang.Object r1 = r14.f35404a
                com.sumsub.sns.core.data.model.g r1 = (com.sumsub.sns.core.data.model.g) r1
                java.lang.Object r5 = r14.f35406c
                ln.m0 r5 = (ln.m0) r5
                sk.u.b(r15)     // Catch:{ all -> 0x0018 }
                sk.t r15 = (sk.t) r15     // Catch:{ all -> 0x0018 }
                java.lang.Object r15 = r15.j()     // Catch:{ all -> 0x0018 }
                goto L_0x00ae
            L_0x0036:
                java.lang.Object r1 = r14.f35406c
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r15)     // Catch:{ all -> 0x0018 }
                goto L_0x0068
            L_0x003e:
                sk.u.b(r15)
                java.lang.Object r15 = r14.f35406c
                ln.m0 r15 = (ln.m0) r15
                com.sumsub.sns.presentation.screen.preview.b<S> r1 = r14.f35407d     // Catch:{ all -> 0x0018 }
                r1.showProgress(r5)     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.presentation.screen.preview.b<S> r1 = r14.f35407d     // Catch:{ all -> 0x0018 }
                r1.a((boolean) r2)     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.presentation.screen.preview.b<S> r1 = r14.f35407d     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.core.data.source.dynamic.b r7 = r1.d()     // Catch:{ all -> 0x0018 }
                r8 = 0
                r9 = 0
                r11 = 3
                r12 = 0
                r14.f35406c = r15     // Catch:{ all -> 0x0018 }
                r14.f35405b = r5     // Catch:{ all -> 0x0018 }
                r10 = r14
                java.lang.Object r1 = ih.a.c(r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0018 }
                if (r1 != r0) goto L_0x0065
                return r0
            L_0x0065:
                r13 = r1
                r1 = r15
                r15 = r13
            L_0x0068:
                com.sumsub.sns.core.data.source.dynamic.d r15 = (com.sumsub.sns.core.data.source.dynamic.d) r15     // Catch:{ all -> 0x0018 }
                java.lang.Object r15 = r15.e()     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.core.data.model.g r15 = (com.sumsub.sns.core.data.model.g) r15     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.presentation.screen.preview.b<S> r7 = r14.f35407d     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.core.data.model.Document r8 = r7.e()     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.core.data.model.DocumentType r8 = r8.getType()     // Catch:{ all -> 0x0018 }
                java.util.List r8 = r15.b(r8)     // Catch:{ all -> 0x0018 }
                java.lang.Object r8 = kotlin.collections.z.j0(r8)     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.core.data.model.p r8 = (com.sumsub.sns.core.data.model.p) r8     // Catch:{ all -> 0x0018 }
                if (r8 == 0) goto L_0x008b
                java.lang.String r8 = r8.h()     // Catch:{ all -> 0x0018 }
                goto L_0x008c
            L_0x008b:
                r8 = r6
            L_0x008c:
                if (r8 != 0) goto L_0x0094
                com.sumsub.sns.core.data.model.p$a r8 = com.sumsub.sns.core.data.model.p.f33888b     // Catch:{ all -> 0x0018 }
                java.lang.String r8 = r8.c()     // Catch:{ all -> 0x0018 }
            L_0x0094:
                r7.b((java.lang.String) r8)     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.presentation.screen.preview.b<S> r7 = r14.f35407d     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.core.domain.a r7 = r7.f35395d     // Catch:{ all -> 0x0018 }
                r14.f35406c = r1     // Catch:{ all -> 0x0018 }
                r14.f35404a = r15     // Catch:{ all -> 0x0018 }
                r14.f35405b = r4     // Catch:{ all -> 0x0018 }
                java.lang.Object r5 = r7.a(r5, r14)     // Catch:{ all -> 0x0018 }
                if (r5 != r0) goto L_0x00aa
                return r0
            L_0x00aa:
                r13 = r1
                r1 = r15
                r15 = r5
                r5 = r13
            L_0x00ae:
                boolean r7 = sk.t.g(r15)     // Catch:{ all -> 0x0018 }
                if (r7 != 0) goto L_0x00e2
                boolean r7 = sk.t.g(r15)     // Catch:{ all -> 0x0018 }
                if (r7 == 0) goto L_0x00bc
                r7 = r6
                goto L_0x00bd
            L_0x00bc:
                r7 = r15
            L_0x00bd:
                if (r7 != 0) goto L_0x00c0
                goto L_0x00e2
            L_0x00c0:
                com.sumsub.sns.presentation.screen.preview.b<S> r5 = r14.f35407d     // Catch:{ all -> 0x0018 }
                sk.u.b(r15)     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.core.domain.b r15 = (com.sumsub.sns.core.domain.b) r15     // Catch:{ all -> 0x0018 }
                r5.a((com.sumsub.sns.core.domain.b) r15)     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.presentation.screen.preview.b<S> r15 = r14.f35407d     // Catch:{ all -> 0x0018 }
                r15.showProgress(r2)     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.presentation.screen.preview.b<S> r15 = r14.f35407d     // Catch:{ all -> 0x0018 }
                com.sumsub.sns.core.data.model.e r2 = r15.getConfig()     // Catch:{ all -> 0x0018 }
                r14.f35406c = r6     // Catch:{ all -> 0x0018 }
                r14.f35404a = r6     // Catch:{ all -> 0x0018 }
                r14.f35405b = r3     // Catch:{ all -> 0x0018 }
                java.lang.Object r15 = r15.a(r1, r2, r14)     // Catch:{ all -> 0x0018 }
                if (r15 != r0) goto L_0x0104
                return r0
            L_0x00e2:
                java.lang.Throwable r15 = sk.t.e(r15)     // Catch:{ all -> 0x0018 }
                java.lang.Exception r15 = (java.lang.Exception) r15     // Catch:{ all -> 0x0018 }
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x0018 }
                java.lang.String r1 = com.sumsub.log.c.a(r5)     // Catch:{ all -> 0x0018 }
                java.lang.String r2 = r15.getMessage()     // Catch:{ all -> 0x0018 }
                if (r2 != 0) goto L_0x00f6
                java.lang.String r2 = ""
            L_0x00f6:
                r0.e(r1, r2, r15)     // Catch:{ all -> 0x0018 }
                java.lang.Exception r0 = new java.lang.Exception     // Catch:{ all -> 0x0018 }
                r0.<init>(r15)     // Catch:{ all -> 0x0018 }
                throw r0     // Catch:{ all -> 0x0018 }
            L_0x00ff:
                com.sumsub.sns.presentation.screen.preview.b<S> r0 = r14.f35407d
                com.sumsub.sns.presentation.screen.preview.b.a(r0, r15, r6, r4, r6)
            L_0x0104:
                kotlin.Unit r15 = kotlin.Unit.f39065a
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.b.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.SNSBaseDocumentPreviewViewModel", f = "SNSBaseDocumentPreviewViewModel.kt", l = {69}, m = "withProgress")
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35408a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f35409b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b<S> f35410c;

        /* renamed from: d  reason: collision with root package name */
        int f35411d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(b<S> bVar, kotlin.coroutines.d<? super g> dVar) {
            super(dVar);
            this.f35410c = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35409b = obj;
            this.f35411d |= Integer.MIN_VALUE;
            return this.f35410c.a((Function1<? super kotlin.coroutines.d<? super Unit>, ? extends Object>) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    static {
        Class<b> cls = b.class;
        f35391j = new l[]{n0.f(new y(cls, Attributes.COUNTRY, "getCountry()Ljava/lang/String;", 0)), n0.f(new y(cls, "idDocType", "getIdDocType()Ljava/lang/String;", 0))};
    }

    public b(@NotNull Document document, @NotNull androidx.lifecycle.n0 n0Var, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull com.sumsub.sns.core.domain.a aVar2) {
        super(aVar, bVar);
        this.f35392a = document;
        this.f35393b = aVar;
        this.f35394c = bVar;
        this.f35395d = aVar2;
        this.f35396e = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_COUNTRY", null);
        this.f35399h = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "KEY_ID_DOC_TYPE", p.f33888b.c());
    }

    /* access modifiers changed from: protected */
    public Object a(com.sumsub.sns.core.data.model.g gVar, com.sumsub.sns.core.data.model.e eVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        return Unit.f39065a;
    }

    public abstract void a(boolean z10);

    /* access modifiers changed from: protected */
    public final String c() {
        return (String) this.f35396e.a(this, f35391j[0]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final com.sumsub.sns.core.data.source.dynamic.b d() {
        return this.f35394c;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Document e() {
        return this.f35392a;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String f() {
        return (String) this.f35399h.a(this, f35391j[1]);
    }

    /* access modifiers changed from: protected */
    public final Map<String, String> g() {
        return this.f35398g;
    }

    /* access modifiers changed from: protected */
    public void onLoad() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new f(this, (kotlin.coroutines.d<? super f>) null), 3, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final void a(String str) {
        this.f35396e.a(this, f35391j[0], str);
    }

    /* access modifiers changed from: protected */
    public final Map<String, String> b() {
        return this.f35397f;
    }

    /* access modifiers changed from: protected */
    public final void a(Map<String, String> map) {
        this.f35397f = map;
    }

    /* access modifiers changed from: protected */
    public final void b(@NotNull String str) {
        this.f35399h.a(this, f35391j[1], str);
    }

    public final void a(@NotNull Document document) {
        fireEvent(new C0612b(document));
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.coroutines.d<? super kotlin.Unit>, ? extends java.lang.Object> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.sumsub.sns.presentation.screen.preview.b.g
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.sumsub.sns.presentation.screen.preview.b$g r0 = (com.sumsub.sns.presentation.screen.preview.b.g) r0
            int r1 = r0.f35411d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35411d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.b$g r0 = new com.sumsub.sns.presentation.screen.preview.b$g
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f35409b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35411d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r4) goto L_0x002e
            java.lang.Object r6 = r0.f35408a
            com.sumsub.sns.presentation.screen.preview.b r6 = (com.sumsub.sns.presentation.screen.preview.b) r6
            sk.u.b(r7)
            goto L_0x004b
        L_0x002e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0036:
            sk.u.b(r7)
            r5.showProgress(r4)
            r5.a((boolean) r3)
            r0.f35408a = r5
            r0.f35411d = r4
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L_0x004a
            return r1
        L_0x004a:
            r6 = r5
        L_0x004b:
            r6.showProgress(r3)
            r6.a((boolean) r4)
            kotlin.Unit r6 = kotlin.Unit.f39065a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.b.a(kotlin.jvm.functions.Function1, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    public final void a(@NotNull Function1<? super kotlin.coroutines.d<? super Unit>, ? extends Object> function1) {
        y1 unused = k.d(v0.a(this), c1.b(), (o0) null, new e(this, function1, (kotlin.coroutines.d<? super e>) null), 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void a(@NotNull com.sumsub.sns.core.domain.b bVar) {
        a(bVar.i());
        this.f35397f = bVar.l();
        this.f35398g = bVar.j();
    }

    public static /* synthetic */ void a(b bVar, Throwable th2, Object obj, int i10, Object obj2) {
        if (obj2 == null) {
            if ((i10 & 2) != 0) {
                obj = null;
            }
            bVar.a(th2, obj);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDataError");
    }

    /* access modifiers changed from: protected */
    public final void a(@NotNull Throwable th2, Object obj) {
        com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Exception while getting a data", th2);
        showProgress(false);
        throwError(th2, obj);
    }
}
