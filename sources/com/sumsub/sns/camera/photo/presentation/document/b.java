package com.sumsub.sns.camera.photo.presentation.document;

import androidx.lifecycle.v0;
import com.sumsub.sns.camera.c;
import com.sumsub.sns.camera.d;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.p;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.helper.camera.SNSHelperViewState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0014R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/document/b;", "Lcom/sumsub/sns/camera/c;", "", "onPrepared", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "i", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/model/DocumentType;", "type", "", "identityType", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "side", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/data/model/DocumentType;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/IdentitySide;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends c {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.dynamic.b f33210i;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.camera.photo.presentation.document.SNSPhotoDocumentPickerViewModel$onPrepared$1", f = "SNSPhotoDocumentPickerViewModel.kt", l = {42}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33211a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f33212b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f33213c;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/d$b;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.sns.camera.photo.presentation.document.SNSPhotoDocumentPickerViewModel$onPrepared$1$1", f = "SNSPhotoDocumentPickerViewModel.kt", l = {}, m = "invokeSuspend")
        /* renamed from: com.sumsub.sns.camera.photo.presentation.document.b$a$a  reason: collision with other inner class name */
        static final class C0527a extends l implements Function2<d.b, kotlin.coroutines.d<? super d.b>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f33214a;

            /* renamed from: b  reason: collision with root package name */
            /* synthetic */ Object f33215b;

            C0527a(kotlin.coroutines.d<? super C0527a> dVar) {
                super(2, dVar);
            }

            /* renamed from: a */
            public final Object invoke(@NotNull d.b bVar, kotlin.coroutines.d<? super d.b> dVar) {
                return ((C0527a) create(bVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                C0527a aVar = new C0527a(dVar);
                aVar.f33215b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f33214a == 0) {
                    u.b(obj);
                    return d.b.a((d.b) this.f33215b, false, true, false, (SNSHelperViewState) null, 13, (Object) null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(b bVar, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f33213c = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            a aVar = new a(this.f33213c, dVar);
            aVar.f33212b = obj;
            return aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            m0 m0Var;
            String str;
            String str2;
            Object f10 = d.f();
            int i10 = this.f33211a;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var2 = (m0) this.f33212b;
                com.sumsub.sns.core.data.source.dynamic.b a10 = this.f33213c.f33210i;
                this.f33212b = m0Var2;
                this.f33211a = 1;
                Object a11 = ih.a.a(a10, (String) null, false, this, 3, (Object) null);
                if (a11 == f10) {
                    return f10;
                }
                m0Var = m0Var2;
                obj = a11;
            } else if (i10 == 1) {
                m0Var = (m0) this.f33212b;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p pVar = (p) z.j0(((g) obj).b(this.f33213c.e()));
            if (pVar != null) {
                str = pVar.h();
            } else {
                str = null;
            }
            this.f33213c.showProgress(false);
            SNSViewModel.updateState$default(this.f33213c, false, new C0527a((kotlin.coroutines.d<? super C0527a>) null), 1, (Object) null);
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a12 = com.sumsub.log.c.a(m0Var);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SDK is using - ");
            if (str == null) {
                str2 = "null";
            } else {
                str2 = p.d(str);
            }
            sb2.append(str2);
            wg.a.a(aVar, a12, sb2.toString(), (Throwable) null, 4, (Object) null);
            return Unit.f39065a;
        }
    }

    public b(@NotNull com.sumsub.sns.core.data.source.extensions.a aVar, @NotNull DocumentType documentType, String str, IdentitySide identitySide, @NotNull com.sumsub.sns.core.data.source.common.a aVar2, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        super(aVar, documentType, str, identitySide, aVar2, bVar);
        this.f33210i = bVar;
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        super.onPrepared();
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Photo document picker is created", (Throwable) null, 4, (Object) null);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
    }
}
