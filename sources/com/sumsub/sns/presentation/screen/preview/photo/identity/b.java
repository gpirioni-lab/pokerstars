package com.sumsub.sns.presentation.screen.preview.photo.identity;

import android.graphics.Bitmap;
import androidx.lifecycle.d0;
import androidx.lifecycle.v0;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.sumsub.log.LoggerType;
import com.sumsub.sns.core.analytics.GlobalStatePayload;
import com.sumsub.sns.core.common.l0;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.SNSDocumentDefinition;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.data.model.p;
import com.sumsub.sns.core.presentation.base.Event;
import com.sumsub.sns.domain.m;
import com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.y;
import kotlin.reflect.l;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0006B[\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010D\u001a\u00020C\u0012\u0006\u0010F\u001a\u00020E\u0012\u0006\u0010H\u001a\u00020G\u0012\u0006\u0010J\u001a\u00020I\u0012\u0006\u0010,\u001a\u00020)\u0012\u0006\u0010L\u001a\u00020K\u0012\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020O0M\u0012\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TJ)\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\b\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\nJ\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0014J\u0013\u0010\u000f\u001a\u00020\u000eH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0006\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0015J\b\u0010\u0016\u001a\u00020\u000bH\u0016J\u0006\u0010\u0018\u001a\u00020\u0017J&\u0010\u0006\u001a\u00020\u00032\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u0003H\u0014J\u0016\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003J\u0013\u0010\u001c\u001a\u00020\u000bH@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\u0018\u0010\u0006\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!H\u0016J\u0012\u0010\u0006\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016J\u0006\u0010&\u001a\u00020\u000bJ\u0006\u0010'\u001a\u00020\u001dJ\u0006\u0010(\u001a\u00020\u000bR\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R#\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0-8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R+\u0010;\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u001d8B@BX\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b\u001c\u0010:R\u0016\u0010>\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020\u001d8@X\u0004¢\u0006\u0006\u001a\u0004\b?\u00109\u0002\u0004\n\u0002\b\u0019¨\u0006U"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/identity/b;", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel;", "", "", "Lcom/sumsub/sns/core/data/model/SNSDocumentDefinition;", "definitions", "a", "(Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "countryKey", "", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "t", "onPrepared", "", "b", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/e;", "config", "(Lcom/sumsub/sns/core/data/model/g;Lcom/sumsub/sns/core/data/model/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "q", "Lln/y1;", "A", "map", "sourceKey", "idDocType", "d", "", "hasBack", "retake", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel$e;", "Lcom/sumsub/sns/core/data/model/n;", "error", "onHandleError", "Lcom/sumsub/sns/core/data/model/m;", "result", "y", "x", "z", "Lcom/sumsub/sns/core/data/source/extensions/a;", "D", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensions", "Landroidx/lifecycle/d0;", "Lcom/sumsub/sns/core/presentation/base/Event;", "Lcom/sumsub/sns/presentation/screen/preview/photo/identity/b$a;", "E", "Landroidx/lifecycle/d0;", "v", "()Landroidx/lifecycle/d0;", "showSelector", "<set-?>", "F", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "w", "()Z", "(Z)V", "showSelectorOnStart", "G", "Z", "showDocumentSelectorAfterWarningAccepted", "u", "shouldSkipSelector", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Landroidx/lifecycle/n0;", "savedStateHandle", "Lcom/sumsub/sns/domain/m;", "uploadDocumentImagesUseCase", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/common/l0;", "rotationDetector", "Lcom/sumsub/ml/core/c;", "Landroid/graphics/Bitmap;", "Lcom/sumsub/ml/badphotos/models/a;", "badPhotoDetector", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Landroidx/lifecycle/n0;Lcom/sumsub/sns/domain/m;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/common/l0;Lcom/sumsub/ml/core/c;Lcom/sumsub/sns/core/domain/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends SNSPreviewPhotoDocumentViewModel {
    static final /* synthetic */ l<Object>[] H = {n0.f(new y(b.class, "showSelectorOnStart", "getShowSelectorOnStart()Z", 0))};
    @NotNull
    private final com.sumsub.sns.core.data.source.extensions.a D;
    @NotNull
    private final d0<Event<a>> E = new d0<>();
    @NotNull
    private final com.sumsub.sns.core.presentation.screen.base.a F;
    private boolean G;

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/identity/b$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "documentType", "<init>", "(Ljava/lang/String;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f35803a;

        public a(@NotNull String str) {
            this.f35803a = str;
        }

        @NotNull
        public final String b() {
            return this.f35803a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.a(this.f35803a, ((a) obj).f35803a);
        }

        public int hashCode() {
            return this.f35803a.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectorRequest(documentType=" + this.f35803a + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.identity.SNSPreviewIdentityDocumentViewModel", f = "SNSPreviewIdentityDocumentViewModel.kt", l = {139}, m = "findPreferredDocumentInSelector")
    /* renamed from: com.sumsub.sns.presentation.screen.preview.photo.identity.b$b  reason: collision with other inner class name */
    static final class C0623b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35804a;

        /* renamed from: b  reason: collision with root package name */
        Object f35805b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f35806c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f35807d;

        /* renamed from: e  reason: collision with root package name */
        int f35808e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0623b(b bVar, kotlin.coroutines.d<? super C0623b> dVar) {
            super(dVar);
            this.f35807d = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35806c = obj;
            this.f35808e |= Integer.MIN_VALUE;
            return this.f35807d.a((Map<String, SNSDocumentDefinition>) null, (kotlin.coroutines.d<? super SNSDocumentDefinition>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.identity.SNSPreviewIdentityDocumentViewModel", f = "SNSPreviewIdentityDocumentViewModel.kt", l = {152}, m = "idDocList")
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35809a;

        /* renamed from: b  reason: collision with root package name */
        Object f35810b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f35811c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f35812d;

        /* renamed from: e  reason: collision with root package name */
        int f35813e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(b bVar, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f35812d = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35811c = obj;
            this.f35813e |= Integer.MIN_VALUE;
            return this.f35812d.a((String) null, (kotlin.coroutines.d<? super List<String>>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.identity.SNSPreviewIdentityDocumentViewModel", f = "SNSPreviewIdentityDocumentViewModel.kt", l = {88, 115, 123}, m = "onDataLoaded")
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35814a;

        /* renamed from: b  reason: collision with root package name */
        Object f35815b;

        /* renamed from: c  reason: collision with root package name */
        Object f35816c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f35817d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f35818e;

        /* renamed from: f  reason: collision with root package name */
        int f35819f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(b bVar, kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
            this.f35818e = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35817d = obj;
            this.f35819f |= Integer.MIN_VALUE;
            return this.f35818e.a((com.sumsub.sns.core.data.model.g) null, (com.sumsub.sns.core.data.model.e) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.identity.SNSPreviewIdentityDocumentViewModel$onDocumentAndCountrySelected$1", f = "SNSPreviewIdentityDocumentViewModel.kt", l = {211}, m = "invokeSuspend")
    static final class e extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35820a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f35821b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(b bVar, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f35821b = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f35821b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f35820a;
            if (i10 == 0) {
                u.b(obj);
                b bVar = this.f35821b;
                this.f35820a = 1;
                if (bVar.a(false, (kotlin.coroutines.d<? super Unit>) this) == f10) {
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

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.identity.SNSPreviewIdentityDocumentViewModel$onDocumentSideAnswerClicked$1", f = "SNSPreviewIdentityDocumentViewModel.kt", l = {250}, m = "invokeSuspend")
    static final class f extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f35822a;

        /* renamed from: b  reason: collision with root package name */
        Object f35823b;

        /* renamed from: c  reason: collision with root package name */
        boolean f35824c;

        /* renamed from: d  reason: collision with root package name */
        int f35825d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b f35826e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Map<String, Object> f35827f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ boolean f35828g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(b bVar, Map<String, ? extends Object> map, boolean z10, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f35826e = bVar;
            this.f35827f = map;
            this.f35828g = z10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new f(this.f35826e, this.f35827f, this.f35828g, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:40:0x00d7  */
        /* JADX WARNING: Removed duplicated region for block: B:67:0x00aa A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r14.f35825d
                r2 = 1
                if (r1 == 0) goto L_0x0021
                if (r1 != r2) goto L_0x0019
                boolean r0 = r14.f35824c
                java.lang.Object r1 = r14.f35823b
                java.util.Map r1 = (java.util.Map) r1
                java.lang.Object r3 = r14.f35822a
                com.sumsub.sns.presentation.screen.preview.photo.identity.b r3 = (com.sumsub.sns.presentation.screen.preview.photo.identity.b) r3
                sk.u.b(r15)
                goto L_0x0042
            L_0x0019:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L_0x0021:
                sk.u.b(r15)
                com.sumsub.sns.presentation.screen.preview.photo.identity.b r15 = r14.f35826e
                java.lang.String r15 = r15.c()
                if (r15 == 0) goto L_0x0146
                com.sumsub.sns.presentation.screen.preview.photo.identity.b r3 = r14.f35826e
                java.util.Map<java.lang.String, java.lang.Object> r1 = r14.f35827f
                boolean r4 = r14.f35828g
                r14.f35822a = r3
                r14.f35823b = r1
                r14.f35824c = r4
                r14.f35825d = r2
                java.lang.Object r15 = r3.a((java.lang.String) r15, (kotlin.coroutines.d<? super java.util.List<java.lang.String>>) r14)
                if (r15 != r0) goto L_0x0041
                return r0
            L_0x0041:
                r0 = r4
            L_0x0042:
                java.lang.Iterable r15 = (java.lang.Iterable) r15
                java.util.Iterator r15 = r15.iterator()
            L_0x0048:
                boolean r4 = r15.hasNext()
                r5 = 0
                if (r4 == 0) goto L_0x0104
                java.lang.Object r4 = r15.next()
                r6 = r4
                java.lang.String r6 = (java.lang.String) r6
                if (r1 == 0) goto L_0x00f9
                r7 = 2
                java.lang.String[] r7 = new java.lang.String[r7]
                r8 = 0
                r7[r8] = r6
                java.lang.String r6 = "doubleSided"
                r7[r2] = r6
                java.util.List r6 = kotlin.collections.r.m(r7)
                kotlin.jvm.internal.m0 r7 = new kotlin.jvm.internal.m0
                r7.<init>()
                r7.f39149a = r1
                int r9 = r6.size()
                int r9 = r9 - r2
                kotlin.ranges.IntRange r8 = hl.m.r(r8, r9)
                java.util.Iterator r8 = r8.iterator()
            L_0x007a:
                boolean r9 = r8.hasNext()
                if (r9 == 0) goto L_0x00e5
                r9 = r8
                kotlin.collections.h0 r9 = (kotlin.collections.h0) r9
                int r9 = r9.nextInt()
                T r10 = r7.f39149a
                java.util.Map r10 = (java.util.Map) r10
                java.lang.Object r9 = r6.get(r9)
                java.lang.Object r9 = r10.get(r9)
                boolean r10 = r9 instanceof java.util.Map
                if (r10 == 0) goto L_0x009a
                java.util.Map r9 = (java.util.Map) r9
                goto L_0x009b
            L_0x009a:
                r9 = r5
            L_0x009b:
                if (r9 == 0) goto L_0x00f9
                java.util.ArrayList r10 = new java.util.ArrayList
                r10.<init>()
                java.util.Set r9 = r9.entrySet()
                java.util.Iterator r9 = r9.iterator()
            L_0x00aa:
                boolean r11 = r9.hasNext()
                if (r11 == 0) goto L_0x00db
                java.lang.Object r11 = r9.next()
                java.util.Map$Entry r11 = (java.util.Map.Entry) r11
                java.lang.Object r12 = r11.getKey()
                boolean r13 = r12 instanceof java.lang.String
                if (r13 != 0) goto L_0x00bf
                r12 = r5
            L_0x00bf:
                java.lang.String r12 = (java.lang.String) r12
                if (r12 != 0) goto L_0x00c4
                goto L_0x00cf
            L_0x00c4:
                java.lang.Object r11 = r11.getValue()
                boolean r13 = r11 instanceof java.lang.Object
                if (r13 != 0) goto L_0x00cd
                r11 = r5
            L_0x00cd:
                if (r11 != 0) goto L_0x00d1
            L_0x00cf:
                r11 = r5
                goto L_0x00d5
            L_0x00d1:
                kotlin.Pair r11 = sk.y.a(r12, r11)
            L_0x00d5:
                if (r11 == 0) goto L_0x00aa
                r10.add(r11)
                goto L_0x00aa
            L_0x00db:
                java.util.Map r9 = kotlin.collections.n0.t(r10)
                if (r9 != 0) goto L_0x00e2
                goto L_0x00f9
            L_0x00e2:
                r7.f39149a = r9
                goto L_0x007a
            L_0x00e5:
                T r7 = r7.f39149a
                java.util.Map r7 = (java.util.Map) r7
                java.lang.Object r6 = kotlin.collections.z.v0(r6)
                java.lang.Object r6 = r7.get(r6)
                boolean r7 = r6 instanceof java.lang.Boolean
                if (r7 != 0) goto L_0x00f6
                goto L_0x00f7
            L_0x00f6:
                r5 = r6
            L_0x00f7:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
            L_0x00f9:
                java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r0)
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r6)
                if (r5 == 0) goto L_0x0048
                r5 = r4
            L_0x0104:
                java.lang.String r5 = (java.lang.String) r5
                if (r5 == 0) goto L_0x0146
                r3.b((java.lang.String) r5)
                java.util.List r15 = r3.m()
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 10
                int r1 = kotlin.collections.s.u(r15, r1)
                r0.<init>(r1)
                java.util.Iterator r15 = r15.iterator()
            L_0x011e:
                boolean r1 = r15.hasNext()
                if (r1 == 0) goto L_0x013f
                java.lang.Object r1 = r15.next()
                r4 = r1
                com.sumsub.sns.core.data.model.m r4 = (com.sumsub.sns.core.data.model.m) r4
                java.lang.String r8 = r3.f()
                r5 = 0
                r6 = 0
                r7 = 0
                r9 = 0
                r10 = 0
                r11 = 55
                r12 = 0
                com.sumsub.sns.core.data.model.m r1 = com.sumsub.sns.core.data.model.m.a(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                r0.add(r1)
                goto L_0x011e
            L_0x013f:
                java.util.List r15 = kotlin.collections.z.V0(r0)
                r3.a((java.util.List<com.sumsub.sns.core.data.model.m>) r15)
            L_0x0146:
                kotlin.Unit r15 = kotlin.Unit.f39065a
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.identity.b.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.identity.SNSPreviewIdentityDocumentViewModel", f = "SNSPreviewIdentityDocumentViewModel.kt", l = {222, 235}, m = "resolveBackSide")
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f35829a;

        /* renamed from: b  reason: collision with root package name */
        Object f35830b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f35831c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f35832d;

        /* renamed from: e  reason: collision with root package name */
        int f35833e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(b bVar, kotlin.coroutines.d<? super g> dVar) {
            super(dVar);
            this.f35832d = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35831c = obj;
            this.f35833e |= Integer.MIN_VALUE;
            return this.f35832d.d((kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.presentation.screen.preview.photo.identity.SNSPreviewIdentityDocumentViewModel$showDocumentTypeSelector$1", f = "SNSPreviewIdentityDocumentViewModel.kt", l = {184}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f35834a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f35835b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f35836c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(b bVar, kotlin.coroutines.d<? super h> dVar) {
            super(2, dVar);
            this.f35836c = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((h) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            h hVar = new h(this.f35836c, dVar);
            hVar.f35835b = obj;
            return hVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            m0 m0Var;
            Object f10 = d.f();
            int i10 = this.f35834a;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var2 = (m0) this.f35835b;
                wg.a.a(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(m0Var2), "showDocumentTypeSelector", (Throwable) null, 4, (Object) null);
                com.sumsub.sns.core.data.source.dynamic.b b10 = this.f35836c.d();
                this.f35835b = m0Var2;
                this.f35834a = 1;
                Object c10 = ih.a.c(b10, (String) null, false, this, 3, (Object) null);
                if (c10 == f10) {
                    return f10;
                }
                m0Var = m0Var2;
                obj = c10;
            } else if (i10 == 1) {
                m0Var = (m0) this.f35835b;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (((com.sumsub.sns.core.data.model.g) ((com.sumsub.sns.core.data.source.dynamic.d) obj).d()) == null) {
                wg.a.b(com.sumsub.log.a.f32454a.a(LoggerType.KIBANA), com.sumsub.log.c.a(m0Var), "applicant null!", (Throwable) null, 4, (Object) null);
                return Unit.f39065a;
            }
            this.f35836c.v().postValue(new Event(new a(this.f35836c.e().getType().c())));
            return Unit.f39065a;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull Document document, @NotNull androidx.lifecycle.n0 n0Var, @NotNull m mVar, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull com.sumsub.sns.core.data.source.extensions.a aVar2, @NotNull l0 l0Var, @NotNull com.sumsub.ml.core.c<Bitmap, com.sumsub.ml.badphotos.models.a> cVar, @NotNull com.sumsub.sns.core.domain.a aVar3) {
        super(document, n0Var, aVar, bVar, aVar2, mVar, l0Var, cVar, aVar3);
        this.D = aVar2;
        androidx.lifecycle.n0 n0Var2 = n0Var;
        this.F = new com.sumsub.sns.core.presentation.screen.base.a(n0Var, "showSelectorOnStart", Boolean.TRUE);
    }

    private final void t() {
        com.sumsub.sns.core.analytics.b.f33346a.a(GlobalStatePayload.IdDocSubType, o().getValue());
    }

    private final boolean w() {
        return ((Boolean) this.F.a(this, H[0])).booleanValue();
    }

    @NotNull
    public final y1 A() {
        return k.d(v0.a(this), (CoroutineContext) null, (o0) null, new h(this, (kotlin.coroutines.d<? super h>) null), 3, (Object) null);
    }

    public void onHandleError(@NotNull n nVar) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.a(aVar, a10, "Preview photo error handling... " + nVar, (Throwable) null, 4, (Object) null);
        if (nVar instanceof n.c) {
            a(0);
        } else {
            super.onHandleError(nVar);
        }
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        super.onPrepared();
        onLoad();
    }

    public void q() {
        if (this.G) {
            s();
            A();
            return;
        }
        super.q();
    }

    public final boolean u() {
        com.sumsub.sns.core.data.model.e config = getConfig();
        if (config != null) {
            return com.sumsub.sns.core.data.model.f.d(config, e().getType().c());
        }
        return false;
    }

    @NotNull
    public final d0<Event<a>> v() {
        return this.E;
    }

    public final boolean x() {
        if (o() == IdentitySide.Front) {
            if (!m().isEmpty()) {
                return true;
            }
        } else if (m().size() > 1) {
            return true;
        }
        return false;
    }

    public final void y() {
        s();
        a((com.sumsub.sns.core.data.model.m) null);
    }

    public final void z() {
        if (o() == IdentitySide.Front) {
            A();
        } else {
            super.a((com.sumsub.sns.core.data.model.m) null);
        }
    }

    private final void d(boolean z10) {
        this.F.a(this, H[0], Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    public Object b(@NotNull kotlin.coroutines.d<? super CharSequence> dVar) {
        return this.D.a(p.a(p.b(f()), getStrings(), (CharSequence) null, 2, (Object) null));
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0063 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(boolean r10) {
        /*
            r9 = this;
            boolean r0 = r9.u()
            if (r0 == 0) goto L_0x00c3
            java.lang.String r0 = r9.c()
            r1 = 0
            if (r0 == 0) goto L_0x00b2
            com.sumsub.sns.core.data.model.e r2 = r9.getConfig()
            if (r2 == 0) goto L_0x00b2
            java.util.Map r2 = r2.u()
            if (r2 == 0) goto L_0x00b2
            java.util.List r0 = kotlin.collections.q.e(r0)
            kotlin.jvm.internal.m0 r3 = new kotlin.jvm.internal.m0
            r3.<init>()
            r3.f39149a = r2
            int r2 = r0.size()
            int r2 = r2 + -1
            r4 = 0
            kotlin.ranges.IntRange r2 = hl.m.r(r4, r2)
            java.util.Iterator r2 = r2.iterator()
        L_0x0033:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x009e
            r4 = r2
            kotlin.collections.h0 r4 = (kotlin.collections.h0) r4
            int r4 = r4.nextInt()
            T r5 = r3.f39149a
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r4 = r0.get(r4)
            java.lang.Object r4 = r5.get(r4)
            boolean r5 = r4 instanceof java.util.Map
            if (r5 == 0) goto L_0x0053
            java.util.Map r4 = (java.util.Map) r4
            goto L_0x0054
        L_0x0053:
            r4 = r1
        L_0x0054:
            if (r4 == 0) goto L_0x00b2
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x0063:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x0094
            java.lang.Object r6 = r4.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            boolean r8 = r7 instanceof java.lang.String
            if (r8 != 0) goto L_0x0078
            r7 = r1
        L_0x0078:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L_0x007d
            goto L_0x0088
        L_0x007d:
            java.lang.Object r6 = r6.getValue()
            boolean r8 = r6 instanceof java.lang.Object
            if (r8 != 0) goto L_0x0086
            r6 = r1
        L_0x0086:
            if (r6 != 0) goto L_0x008a
        L_0x0088:
            r6 = r1
            goto L_0x008e
        L_0x008a:
            kotlin.Pair r6 = sk.y.a(r7, r6)
        L_0x008e:
            if (r6 == 0) goto L_0x0063
            r5.add(r6)
            goto L_0x0063
        L_0x0094:
            java.util.Map r4 = kotlin.collections.n0.t(r5)
            if (r4 != 0) goto L_0x009b
            goto L_0x00b2
        L_0x009b:
            r3.f39149a = r4
            goto L_0x0033
        L_0x009e:
            T r2 = r3.f39149a
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r0 = kotlin.collections.z.v0(r0)
            java.lang.Object r0 = r2.get(r0)
            boolean r2 = r0 instanceof java.util.Map
            if (r2 != 0) goto L_0x00af
            r0 = r1
        L_0x00af:
            java.util.Map r0 = (java.util.Map) r0
            goto L_0x00b3
        L_0x00b2:
            r0 = r1
        L_0x00b3:
            ln.m0 r2 = androidx.lifecycle.v0.a(r9)
            com.sumsub.sns.presentation.screen.preview.photo.identity.b$f r5 = new com.sumsub.sns.presentation.screen.preview.photo.identity.b$f
            r5.<init>(r9, r0, r10, r1)
            r3 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            ln.y1 unused = ln.k.d(r2, r3, r4, r5, r6, r7)
        L_0x00c3:
            super.b((boolean) r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.identity.b.b(boolean):void");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x01e9  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01f0  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x01f8  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x027c  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x02a3  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x02b5  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x00a6 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x01ae A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x024f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01ab  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object d(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof com.sumsub.sns.presentation.screen.preview.photo.identity.b.g
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.sumsub.sns.presentation.screen.preview.photo.identity.b$g r2 = (com.sumsub.sns.presentation.screen.preview.photo.identity.b.g) r2
            int r3 = r2.f35833e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f35833e = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.presentation.screen.preview.photo.identity.b$g r2 = new com.sumsub.sns.presentation.screen.preview.photo.identity.b$g
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.f35831c
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f35833e
            java.lang.String r5 = "doubleSided"
            r6 = 2
            r7 = 0
            r8 = 1
            if (r4 == 0) goto L_0x0049
            if (r4 == r8) goto L_0x003c
            if (r4 != r6) goto L_0x0034
            sk.u.b(r1)
            goto L_0x02b2
        L_0x0034:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x003c:
            java.lang.Object r4 = r2.f35830b
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r10 = r2.f35829a
            com.sumsub.sns.presentation.screen.preview.photo.identity.b r10 = (com.sumsub.sns.presentation.screen.preview.photo.identity.b) r10
            sk.u.b(r1)
            goto L_0x0111
        L_0x0049:
            sk.u.b(r1)
            java.lang.String r1 = r17.c()
            if (r1 == 0) goto L_0x00f6
            com.sumsub.sns.core.data.model.e r4 = r17.getConfig()
            if (r4 == 0) goto L_0x00f6
            java.util.Map r4 = r4.u()
            if (r4 == 0) goto L_0x00f6
            java.util.List r1 = kotlin.collections.q.e(r1)
            kotlin.jvm.internal.m0 r10 = new kotlin.jvm.internal.m0
            r10.<init>()
            r10.f39149a = r4
            int r4 = r1.size()
            int r4 = r4 - r8
            kotlin.ranges.IntRange r4 = hl.m.r(r7, r4)
            java.util.Iterator r4 = r4.iterator()
        L_0x0076:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L_0x00e1
            r11 = r4
            kotlin.collections.h0 r11 = (kotlin.collections.h0) r11
            int r11 = r11.nextInt()
            T r12 = r10.f39149a
            java.util.Map r12 = (java.util.Map) r12
            java.lang.Object r11 = r1.get(r11)
            java.lang.Object r11 = r12.get(r11)
            boolean r12 = r11 instanceof java.util.Map
            if (r12 == 0) goto L_0x0096
            java.util.Map r11 = (java.util.Map) r11
            goto L_0x0097
        L_0x0096:
            r11 = 0
        L_0x0097:
            if (r11 == 0) goto L_0x00f6
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L_0x00a6:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L_0x00d7
            java.lang.Object r13 = r11.next()
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13
            java.lang.Object r14 = r13.getKey()
            boolean r15 = r14 instanceof java.lang.String
            if (r15 != 0) goto L_0x00bb
            r14 = 0
        L_0x00bb:
            java.lang.String r14 = (java.lang.String) r14
            if (r14 != 0) goto L_0x00c0
            goto L_0x00cb
        L_0x00c0:
            java.lang.Object r13 = r13.getValue()
            boolean r15 = r13 instanceof java.lang.Object
            if (r15 != 0) goto L_0x00c9
            r13 = 0
        L_0x00c9:
            if (r13 != 0) goto L_0x00cd
        L_0x00cb:
            r13 = 0
            goto L_0x00d1
        L_0x00cd:
            kotlin.Pair r13 = sk.y.a(r14, r13)
        L_0x00d1:
            if (r13 == 0) goto L_0x00a6
            r12.add(r13)
            goto L_0x00a6
        L_0x00d7:
            java.util.Map r11 = kotlin.collections.n0.t(r12)
            if (r11 != 0) goto L_0x00de
            goto L_0x00f6
        L_0x00de:
            r10.f39149a = r11
            goto L_0x0076
        L_0x00e1:
            T r4 = r10.f39149a
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r1 = kotlin.collections.z.v0(r1)
            java.lang.Object r1 = r4.get(r1)
            boolean r4 = r1 instanceof java.util.Map
            if (r4 != 0) goto L_0x00f2
            r1 = 0
        L_0x00f2:
            java.util.Map r1 = (java.util.Map) r1
            r4 = r1
            goto L_0x00f7
        L_0x00f6:
            r4 = 0
        L_0x00f7:
            boolean r1 = r17.u()
            if (r1 == 0) goto L_0x01f8
            java.lang.String r1 = r17.c()
            if (r1 == 0) goto L_0x029f
            r2.f35829a = r0
            r2.f35830b = r4
            r2.f35833e = r8
            java.lang.Object r1 = r0.a((java.lang.String) r1, (kotlin.coroutines.d<? super java.util.List<java.lang.String>>) r2)
            if (r1 != r3) goto L_0x0110
            return r3
        L_0x0110:
            r10 = r0
        L_0x0111:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 10
            int r12 = kotlin.collections.s.u(r1, r12)
            r11.<init>(r12)
            java.util.Iterator r1 = r1.iterator()
        L_0x0122:
            boolean r12 = r1.hasNext()
            if (r12 == 0) goto L_0x01dc
            java.lang.Object r12 = r1.next()
            java.lang.String r12 = (java.lang.String) r12
            if (r4 == 0) goto L_0x01d3
            java.lang.String[] r13 = new java.lang.String[r6]
            r13[r7] = r12
            r13[r8] = r5
            java.util.List r12 = kotlin.collections.r.m(r13)
            kotlin.jvm.internal.m0 r13 = new kotlin.jvm.internal.m0
            r13.<init>()
            r13.f39149a = r4
            int r14 = r12.size()
            int r14 = r14 - r8
            kotlin.ranges.IntRange r14 = hl.m.r(r7, r14)
            java.util.Iterator r14 = r14.iterator()
        L_0x014e:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L_0x01bf
            r15 = r14
            kotlin.collections.h0 r15 = (kotlin.collections.h0) r15
            int r15 = r15.nextInt()
            T r9 = r13.f39149a
            java.util.Map r9 = (java.util.Map) r9
            java.lang.Object r15 = r12.get(r15)
            java.lang.Object r9 = r9.get(r15)
            boolean r15 = r9 instanceof java.util.Map
            if (r15 == 0) goto L_0x016e
            java.util.Map r9 = (java.util.Map) r9
            goto L_0x016f
        L_0x016e:
            r9 = 0
        L_0x016f:
            if (r9 == 0) goto L_0x01d3
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.Set r9 = r9.entrySet()
            java.util.Iterator r9 = r9.iterator()
        L_0x017e:
            boolean r16 = r9.hasNext()
            if (r16 == 0) goto L_0x01b2
            java.lang.Object r16 = r9.next()
            java.util.Map$Entry r16 = (java.util.Map.Entry) r16
            java.lang.Object r7 = r16.getKey()
            boolean r6 = r7 instanceof java.lang.String
            if (r6 != 0) goto L_0x0193
            r7 = 0
        L_0x0193:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L_0x0198
            goto L_0x01a3
        L_0x0198:
            java.lang.Object r6 = r16.getValue()
            boolean r8 = r6 instanceof java.lang.Object
            if (r8 != 0) goto L_0x01a1
            r6 = 0
        L_0x01a1:
            if (r6 != 0) goto L_0x01a5
        L_0x01a3:
            r6 = 0
            goto L_0x01a9
        L_0x01a5:
            kotlin.Pair r6 = sk.y.a(r7, r6)
        L_0x01a9:
            if (r6 == 0) goto L_0x01ae
            r15.add(r6)
        L_0x01ae:
            r6 = 2
            r7 = 0
            r8 = 1
            goto L_0x017e
        L_0x01b2:
            java.util.Map r6 = kotlin.collections.n0.t(r15)
            if (r6 != 0) goto L_0x01b9
            goto L_0x01d3
        L_0x01b9:
            r13.f39149a = r6
            r6 = 2
            r7 = 0
            r8 = 1
            goto L_0x014e
        L_0x01bf:
            T r6 = r13.f39149a
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r7 = kotlin.collections.z.v0(r12)
            java.lang.Object r6 = r6.get(r7)
            boolean r7 = r6 instanceof java.lang.Boolean
            if (r7 != 0) goto L_0x01d0
            r6 = 0
        L_0x01d0:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            goto L_0x01d4
        L_0x01d3:
            r6 = 0
        L_0x01d4:
            r11.add(r6)
            r6 = 2
            r7 = 0
            r8 = 1
            goto L_0x0122
        L_0x01dc:
            java.util.Set r1 = kotlin.collections.z.X0(r11)
            int r4 = r1.size()
            r5 = 1
            if (r4 != r5) goto L_0x01e9
            r7 = 1
            goto L_0x01ea
        L_0x01e9:
            r7 = 0
        L_0x01ea:
            if (r7 == 0) goto L_0x01ed
            goto L_0x01ee
        L_0x01ed:
            r1 = 0
        L_0x01ee:
            if (r1 == 0) goto L_0x02a0
            java.lang.Object r1 = kotlin.collections.z.g0(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            goto L_0x02a1
        L_0x01f8:
            if (r4 == 0) goto L_0x029f
            r1 = 2
            java.lang.String[] r6 = new java.lang.String[r1]
            java.lang.String r1 = r17.f()
            r7 = 0
            r6[r7] = r1
            r1 = 1
            r6[r1] = r5
            java.util.List r5 = kotlin.collections.r.m(r6)
            kotlin.jvm.internal.m0 r6 = new kotlin.jvm.internal.m0
            r6.<init>()
            r6.f39149a = r4
            int r4 = r5.size()
            int r4 = r4 - r1
            kotlin.ranges.IntRange r1 = hl.m.r(r7, r4)
            java.util.Iterator r1 = r1.iterator()
        L_0x021f:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x028a
            r4 = r1
            kotlin.collections.h0 r4 = (kotlin.collections.h0) r4
            int r4 = r4.nextInt()
            T r7 = r6.f39149a
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r4 = r5.get(r4)
            java.lang.Object r4 = r7.get(r4)
            boolean r7 = r4 instanceof java.util.Map
            if (r7 == 0) goto L_0x023f
            java.util.Map r4 = (java.util.Map) r4
            goto L_0x0240
        L_0x023f:
            r4 = 0
        L_0x0240:
            if (r4 == 0) goto L_0x029f
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x024f:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L_0x0280
            java.lang.Object r8 = r4.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getKey()
            boolean r10 = r9 instanceof java.lang.String
            if (r10 != 0) goto L_0x0264
            r9 = 0
        L_0x0264:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L_0x0269
            goto L_0x0274
        L_0x0269:
            java.lang.Object r8 = r8.getValue()
            boolean r10 = r8 instanceof java.lang.Object
            if (r10 != 0) goto L_0x0272
            r8 = 0
        L_0x0272:
            if (r8 != 0) goto L_0x0276
        L_0x0274:
            r8 = 0
            goto L_0x027a
        L_0x0276:
            kotlin.Pair r8 = sk.y.a(r9, r8)
        L_0x027a:
            if (r8 == 0) goto L_0x024f
            r7.add(r8)
            goto L_0x024f
        L_0x0280:
            java.util.Map r4 = kotlin.collections.n0.t(r7)
            if (r4 != 0) goto L_0x0287
            goto L_0x029f
        L_0x0287:
            r6.f39149a = r4
            goto L_0x021f
        L_0x028a:
            T r1 = r6.f39149a
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r4 = kotlin.collections.z.v0(r5)
            java.lang.Object r1 = r1.get(r4)
            boolean r4 = r1 instanceof java.lang.Boolean
            if (r4 != 0) goto L_0x029b
            r1 = 0
        L_0x029b:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r10 = r0
            goto L_0x02a1
        L_0x029f:
            r10 = r0
        L_0x02a0:
            r1 = 0
        L_0x02a1:
            if (r1 != 0) goto L_0x02b5
            r4 = 0
            r2.f35829a = r4
            r2.f35830b = r4
            r1 = 2
            r2.f35833e = r1
            java.lang.Object r1 = super.d((kotlin.coroutines.d<? super kotlin.Unit>) r2)
            if (r1 != r3) goto L_0x02b2
            return r3
        L_0x02b2:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x02b5:
            boolean r1 = r1.booleanValue()
            r10.b((boolean) r1)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.identity.b.d(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.lang.String} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x017c  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0199  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01ae  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(com.sumsub.sns.core.data.model.g r21, com.sumsub.sns.core.data.model.e r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r23
            boolean r2 = r1 instanceof com.sumsub.sns.presentation.screen.preview.photo.identity.b.d
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.sumsub.sns.presentation.screen.preview.photo.identity.b$d r2 = (com.sumsub.sns.presentation.screen.preview.photo.identity.b.d) r2
            int r3 = r2.f35819f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f35819f = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.presentation.screen.preview.photo.identity.b$d r2 = new com.sumsub.sns.presentation.screen.preview.photo.identity.b$d
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.f35817d
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f35819f
            r5 = 3
            r6 = 2
            r7 = 0
            r8 = 1
            r9 = 0
            if (r4 == 0) goto L_0x0068
            if (r4 == r8) goto L_0x0053
            if (r4 == r6) goto L_0x0046
            if (r4 != r5) goto L_0x003e
            java.lang.Object r3 = r2.f35815b
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.f35814a
            com.sumsub.sns.presentation.screen.preview.photo.identity.b r2 = (com.sumsub.sns.presentation.screen.preview.photo.identity.b) r2
            sk.u.b(r1)
            goto L_0x018e
        L_0x003e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0046:
            java.lang.Object r4 = r2.f35815b
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r7 = r2.f35814a
            com.sumsub.sns.presentation.screen.preview.photo.identity.b r7 = (com.sumsub.sns.presentation.screen.preview.photo.identity.b) r7
            sk.u.b(r1)
            goto L_0x0161
        L_0x0053:
            java.lang.Object r4 = r2.f35816c
            com.sumsub.sns.core.data.model.e r4 = (com.sumsub.sns.core.data.model.e) r4
            java.lang.Object r10 = r2.f35815b
            com.sumsub.sns.core.data.model.g r10 = (com.sumsub.sns.core.data.model.g) r10
            java.lang.Object r11 = r2.f35814a
            com.sumsub.sns.presentation.screen.preview.photo.identity.b r11 = (com.sumsub.sns.presentation.screen.preview.photo.identity.b) r11
            sk.u.b(r1)
            r19 = r10
            r10 = r4
            r4 = r19
            goto L_0x0091
        L_0x0068:
            sk.u.b(r1)
            com.sumsub.sns.core.common.b0 r1 = com.sumsub.sns.core.common.b0.f33428a
            java.util.Map r1 = r1.getPreferredDocumentsDefinitions()
            if (r1 == 0) goto L_0x0114
            com.sumsub.sns.core.data.model.Document r4 = r20.e()
            boolean r4 = r4.isSubmitted()
            if (r4 != 0) goto L_0x0114
            r2.f35814a = r0
            r4 = r21
            r2.f35815b = r4
            r10 = r22
            r2.f35816c = r10
            r2.f35819f = r8
            java.lang.Object r1 = r0.a((java.util.Map<java.lang.String, com.sumsub.sns.core.data.model.SNSDocumentDefinition>) r1, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.SNSDocumentDefinition>) r2)
            if (r1 != r3) goto L_0x0090
            return r3
        L_0x0090:
            r11 = r0
        L_0x0091:
            com.sumsub.sns.core.data.model.SNSDocumentDefinition r1 = (com.sumsub.sns.core.data.model.SNSDocumentDefinition) r1
            if (r1 == 0) goto L_0x009b
            java.lang.String r12 = r1.getCountry()
            if (r12 != 0) goto L_0x00a3
        L_0x009b:
            if (r4 == 0) goto L_0x00a2
            java.lang.String r12 = r4.s()
            goto L_0x00a3
        L_0x00a2:
            r12 = r9
        L_0x00a3:
            if (r12 == 0) goto L_0x0117
            if (r1 == 0) goto L_0x00ac
            java.lang.String r4 = r1.getIdDocType()
            goto L_0x00ad
        L_0x00ac:
            r4 = r9
        L_0x00ad:
            if (r4 == 0) goto L_0x00b8
            int r4 = r4.length()
            if (r4 != 0) goto L_0x00b6
            goto L_0x00b8
        L_0x00b6:
            r4 = 0
            goto L_0x00b9
        L_0x00b8:
            r4 = 1
        L_0x00b9:
            if (r4 != 0) goto L_0x0117
            if (r10 == 0) goto L_0x00c8
            java.util.Map r4 = r10.u()
            if (r4 == 0) goto L_0x00c8
            java.lang.Object r4 = r4.get(r12)
            goto L_0x00c9
        L_0x00c8:
            r4 = r9
        L_0x00c9:
            if (r4 == 0) goto L_0x00cd
            r4 = 1
            goto L_0x00ce
        L_0x00cd:
            r4 = 0
        L_0x00ce:
            if (r4 == 0) goto L_0x0117
            com.sumsub.log.a r13 = com.sumsub.log.a.f32454a
            java.lang.String r14 = com.sumsub.log.c.a(r11)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "picked preferred document: "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r3 = ", country="
            r2.append(r3)
            r2.append(r12)
            java.lang.String r15 = r2.toString()
            r16 = 0
            r17 = 4
            r18 = 0
            wg.a.a(r13, r14, r15, r16, r17, r18)
            r11.G = r8
            if (r1 == 0) goto L_0x0100
            java.lang.String r9 = r1.getIdDocType()
        L_0x0100:
            if (r9 == 0) goto L_0x0108
            r11.a((java.lang.String) r12, (java.lang.String) r9)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x0108:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Required value was null."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0114:
            r10 = r22
            r11 = r0
        L_0x0117:
            boolean r1 = r11.u()
            if (r1 == 0) goto L_0x01ae
            com.sumsub.log.a r12 = com.sumsub.log.a.f32454a
            java.lang.String r13 = com.sumsub.log.c.a(r11)
            r15 = 0
            r16 = 4
            r17 = 0
            java.lang.String r14 = "Should skip selector"
            wg.a.a(r12, r13, r14, r15, r16, r17)
            if (r10 == 0) goto L_0x0134
            java.util.Map r1 = r10.u()
            goto L_0x0135
        L_0x0134:
            r1 = r9
        L_0x0135:
            if (r1 == 0) goto L_0x0144
            java.util.Set r4 = r1.keySet()
            if (r4 == 0) goto L_0x0144
            int r4 = r4.size()
            if (r4 != r8) goto L_0x0144
            r7 = 1
        L_0x0144:
            if (r7 == 0) goto L_0x0175
            java.util.Set r1 = r1.keySet()
            java.lang.Object r1 = kotlin.collections.z.g0(r1)
            r4 = r1
            java.lang.String r4 = (java.lang.String) r4
            r2.f35814a = r11
            r2.f35815b = r4
            r2.f35816c = r9
            r2.f35819f = r6
            java.lang.Object r1 = r11.a((java.lang.String) r4, (kotlin.coroutines.d<? super java.util.List<java.lang.String>>) r2)
            if (r1 != r3) goto L_0x0160
            return r3
        L_0x0160:
            r7 = r11
        L_0x0161:
            java.util.List r1 = (java.util.List) r1
            int r10 = r1.size()
            if (r10 != r8) goto L_0x0176
            java.lang.Object r1 = kotlin.collections.z.h0(r1)
            java.lang.String r1 = (java.lang.String) r1
            r7.a((java.lang.String) r4, (java.lang.String) r1)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x0175:
            r7 = r11
        L_0x0176:
            java.lang.String r1 = r7.c()
            if (r1 == 0) goto L_0x01a0
            r2.f35814a = r7
            r2.f35815b = r1
            r2.f35816c = r9
            r2.f35819f = r5
            java.lang.Object r2 = r7.a((java.lang.String) r1, (kotlin.coroutines.d<? super java.util.List<java.lang.String>>) r2)
            if (r2 != r3) goto L_0x018b
            return r3
        L_0x018b:
            r3 = r1
            r1 = r2
            r2 = r7
        L_0x018e:
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = kotlin.collections.z.j0(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x0199
            goto L_0x019c
        L_0x0199:
            r2.a((java.lang.String) r3, (java.lang.String) r1)
        L_0x019c:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            r7 = r2
            goto L_0x01a1
        L_0x01a0:
            r1 = r9
        L_0x01a1:
            if (r1 != 0) goto L_0x01ba
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Country is null"
            r1.<init>(r2)
            com.sumsub.sns.presentation.screen.preview.b.a(r7, r1, r9, r6, r9)
            goto L_0x01ba
        L_0x01ae:
            boolean r1 = r11.w()
            if (r1 == 0) goto L_0x01ba
            r11.d((boolean) r7)
            r11.A()
        L_0x01ba:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.identity.b.a(com.sumsub.sns.core.data.model.g, com.sumsub.sns.core.data.model.e, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0089 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.util.Map<java.lang.String, com.sumsub.sns.core.data.model.SNSDocumentDefinition> r6, kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.SNSDocumentDefinition> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.sumsub.sns.presentation.screen.preview.photo.identity.b.C0623b
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.sumsub.sns.presentation.screen.preview.photo.identity.b$b r0 = (com.sumsub.sns.presentation.screen.preview.photo.identity.b.C0623b) r0
            int r1 = r0.f35808e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35808e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.photo.identity.b$b r0 = new com.sumsub.sns.presentation.screen.preview.photo.identity.b$b
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f35806c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f35808e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r6 = r0.f35805b
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r0 = r0.f35804a
            com.sumsub.sns.core.data.model.SNSDocumentDefinition r0 = (com.sumsub.sns.core.data.model.SNSDocumentDefinition) r0
            sk.u.b(r7)
            goto L_0x006f
        L_0x0032:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003a:
            sk.u.b(r7)
            com.sumsub.sns.core.data.model.Document r7 = r5.e()
            com.sumsub.sns.core.data.model.DocumentType r7 = r7.getType()
            java.lang.String r7 = r7.c()
            java.lang.Object r6 = r6.get(r7)
            com.sumsub.sns.core.data.model.SNSDocumentDefinition r6 = (com.sumsub.sns.core.data.model.SNSDocumentDefinition) r6
            if (r6 != 0) goto L_0x0052
            return r4
        L_0x0052:
            java.lang.String r7 = r6.getCountry()
            if (r7 != 0) goto L_0x0059
            return r4
        L_0x0059:
            java.lang.String r2 = r6.getIdDocType()
            if (r2 != 0) goto L_0x0060
            return r4
        L_0x0060:
            r0.f35804a = r6
            r0.f35805b = r2
            r0.f35808e = r3
            java.lang.Object r7 = r5.a((java.lang.String) r7, (kotlin.coroutines.d<? super java.util.List<java.lang.String>>) r0)
            if (r7 != r1) goto L_0x006d
            return r1
        L_0x006d:
            r0 = r6
            r6 = r2
        L_0x006f:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L_0x0075:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L_0x0089
            java.lang.Object r1 = r7.next()
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r6)
            if (r2 == 0) goto L_0x0075
            goto L_0x008a
        L_0x0089:
            r1 = r4
        L_0x008a:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x008f
            r4 = r0
        L_0x008f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.identity.b.a(java.util.Map, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00c2, code lost:
        r0 = r0.u();
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r10, kotlin.coroutines.d<? super java.util.List<java.lang.String>> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.sumsub.sns.presentation.screen.preview.photo.identity.b.c
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.sumsub.sns.presentation.screen.preview.photo.identity.b$c r0 = (com.sumsub.sns.presentation.screen.preview.photo.identity.b.c) r0
            int r1 = r0.f35813e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f35813e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.presentation.screen.preview.photo.identity.b$c r0 = new com.sumsub.sns.presentation.screen.preview.photo.identity.b$c
            r0.<init>(r9, r11)
        L_0x0018:
            r4 = r0
            java.lang.Object r11 = r4.f35811c
            java.lang.Object r0 = vk.d.f()
            int r1 = r4.f35813e
            r7 = 1
            if (r1 == 0) goto L_0x003a
            if (r1 != r7) goto L_0x0032
            java.lang.Object r10 = r4.f35810b
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r0 = r4.f35809a
            com.sumsub.sns.presentation.screen.preview.photo.identity.b r0 = (com.sumsub.sns.presentation.screen.preview.photo.identity.b) r0
            sk.u.b(r11)
            goto L_0x0053
        L_0x0032:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003a:
            sk.u.b(r11)
            com.sumsub.sns.core.data.source.dynamic.b r1 = r9.d()
            r4.f35809a = r9
            r4.f35810b = r10
            r4.f35813e = r7
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            java.lang.Object r11 = ih.a.c(r1, r2, r3, r4, r5, r6)
            if (r11 != r0) goto L_0x0052
            return r0
        L_0x0052:
            r0 = r9
        L_0x0053:
            com.sumsub.sns.core.data.source.dynamic.d r11 = (com.sumsub.sns.core.data.source.dynamic.d) r11
            java.lang.Object r11 = r11.d()
            com.sumsub.sns.core.data.model.g r11 = (com.sumsub.sns.core.data.model.g) r11
            if (r11 != 0) goto L_0x007b
            com.sumsub.log.a r10 = com.sumsub.log.a.f32454a
            com.sumsub.log.LoggerType[] r11 = new com.sumsub.log.LoggerType[r7]
            com.sumsub.log.LoggerType r1 = com.sumsub.log.LoggerType.KIBANA
            r2 = 0
            r11[r2] = r1
            com.sumsub.log.logger.Logger r3 = r10.a((com.sumsub.log.LoggerType[]) r11)
            java.lang.String r4 = com.sumsub.log.c.a(r0)
            r6 = 0
            r7 = 4
            r8 = 0
            java.lang.String r5 = "applicant null!"
            wg.a.b(r3, r4, r5, r6, r7, r8)
            java.util.List r10 = kotlin.collections.r.j()
            return r10
        L_0x007b:
            com.sumsub.sns.core.data.model.DocumentType r1 = new com.sumsub.sns.core.data.model.DocumentType
            com.sumsub.sns.core.data.model.Document r2 = r0.e()
            com.sumsub.sns.core.data.model.DocumentType r2 = r2.getType()
            java.lang.String r2 = r2.c()
            r1.<init>(r2)
            java.util.List r11 = r11.b(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.s.u(r11, r2)
            r1.<init>(r2)
            java.util.Iterator r11 = r11.iterator()
        L_0x009f:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L_0x00b3
            java.lang.Object r2 = r11.next()
            com.sumsub.sns.core.data.model.p r2 = (com.sumsub.sns.core.data.model.p) r2
            java.lang.String r2 = r2.h()
            r1.add(r2)
            goto L_0x009f
        L_0x00b3:
            java.util.List r11 = kotlin.collections.z.T0(r1)
            java.util.Set r1 = kotlin.collections.z.X0(r11)
            com.sumsub.sns.core.data.model.e r0 = r0.getConfig()
            r2 = 0
            if (r0 == 0) goto L_0x00cd
            java.util.Map r0 = r0.u()
            if (r0 == 0) goto L_0x00cd
            java.lang.Object r10 = r0.get(r10)
            goto L_0x00ce
        L_0x00cd:
            r10 = r2
        L_0x00ce:
            boolean r0 = r10 instanceof java.util.Map
            if (r0 == 0) goto L_0x00d5
            java.util.Map r10 = (java.util.Map) r10
            goto L_0x00d6
        L_0x00d5:
            r10 = r2
        L_0x00d6:
            if (r10 == 0) goto L_0x00f5
            java.util.Set r10 = r10.keySet()
            if (r10 == 0) goto L_0x00f5
            java.util.Set r10 = kotlin.collections.z.n0(r10, r1)
            if (r10 == 0) goto L_0x00f5
            boolean r0 = r10.isEmpty()
            r0 = r0 ^ r7
            if (r0 == 0) goto L_0x00ec
            r2 = r10
        L_0x00ec:
            if (r2 == 0) goto L_0x00f5
            java.util.List r10 = kotlin.collections.z.T0(r2)
            if (r10 == 0) goto L_0x00f5
            r11 = r10
        L_0x00f5:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.preview.photo.identity.b.a(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String a(Map<String, String> map, @NotNull String str) {
        if (!u()) {
            return super.a(map, str);
        }
        String str2 = str + "_noSelector";
        String str3 = null;
        if ((map != null ? map.get(str2) : null) != null) {
            return str2;
        }
        if ((map != null ? map.get(str) : null) != null) {
            return str;
        }
        if (map != null) {
            str3 = map.get("default_noSelector");
        }
        if (str3 != null) {
            return "default_noSelector";
        }
        return StyleConstants.SystemFontNames.DEFAULT;
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.d(aVar, a10, "onDocumentAndCountrySelected: c=" + str + ", t=" + str2, (Throwable) null, 4, (Object) null);
        a(str);
        b(str2);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new e(this, (kotlin.coroutines.d<? super e>) null), 3, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public SNSPreviewPhotoDocumentViewModel.e a(boolean z10, @NotNull com.sumsub.sns.core.data.model.g gVar) {
        Document e10 = e();
        IdentitySide o10 = o();
        com.sumsub.sns.core.data.model.e config = getConfig();
        boolean z11 = false;
        if ((config != null && com.sumsub.sns.core.data.model.f.a(config, e().getType().c())) || e().getType().h()) {
            z11 = true;
        }
        return new SNSPreviewPhotoDocumentViewModel.e(e10, o10, z11, !u() ? f() : null, z10);
    }

    public void a(com.sumsub.sns.core.data.model.m mVar) {
        if (mVar != null || u()) {
            super.a(mVar);
            return;
        }
        List V0 = z.V0(m());
        V0.clear();
        a((List<com.sumsub.sns.core.data.model.m>) V0);
        a(IdentitySide.Front);
        t();
        A();
    }
}
