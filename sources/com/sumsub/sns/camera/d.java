package com.sumsub.sns.camera;

import androidx.lifecycle.v0;
import com.sumsub.sns.core.analytics.GlobalStatePayload;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.p;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.helper.camera.SNSCameraHelperStateFactory;
import com.sumsub.sns.core.presentation.helper.camera.SNSHelperViewState;
import com.sumsub.sns.core.presentation.intro.SNSIntro;
import com.sumsub.sns.core.presentation.intro.SNSIntroHelper;
import com.sumsub.sns.core.presentation.intro.SNSIntroResource;
import com.sumsub.sns.core.presentation.intro.SNSStepInfo;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB=\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u0019\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010*\u001a\u00020'\u0012\u0006\u0010-\u001a\u00020+¢\u0006\u0004\b.\u0010/J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0014J\b\u0010\f\u001a\u00020\u0003H\u0014J\"\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0003J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0006\u0010\u0015\u001a\u00020\u0003R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u001a\u0010\u001d\u001a\u00020\u00198\u0004X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010!\u001a\u0004\u0018\u00010\u00078\u0004X\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001c\u0010&\u001a\u0004\u0018\u00010\"8\u0004X\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010*\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b\n\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010,¨\u00060"}, d2 = {"Lcom/sumsub/sns/camera/d;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/camera/d$b;", "", "f", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "intro", "", "countryCode", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "a", "b", "onPrepared", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "stepInfo", "h", "i", "Ljava/io/File;", "file", "g", "Lcom/sumsub/sns/core/data/source/extensions/a;", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/model/DocumentType;", "Lcom/sumsub/sns/core/data/model/DocumentType;", "e", "()Lcom/sumsub/sns/core/data/model/DocumentType;", "type", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "identityType", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "d", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "()Lcom/sumsub/sns/core/data/model/IdentitySide;", "side", "Lcom/sumsub/sns/core/data/source/common/a;", "Lcom/sumsub/sns/core/data/source/common/a;", "()Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/data/model/DocumentType;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/IdentitySide;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class d extends SNSViewModel<b> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.extensions.a f33070a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final DocumentType f33071b;

    /* renamed from: c  reason: collision with root package name */
    private final String f33072c;

    /* renamed from: d  reason: collision with root package name */
    private final IdentitySide f33073d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.common.a f33074e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.dynamic.b f33075f;

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/camera/d$a;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "<init>", "()V", "a", "Lcom/sumsub/sns/camera/d$a$a;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class a implements SNSViewModel.SNSViewModelEvent {

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/camera/d$a$a;", "Lcom/sumsub/sns/camera/d$a;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.camera.d$a$a  reason: collision with other inner class name */
        public static final class C0519a extends a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final C0519a f33076a = new C0519a();

            private C0519a() {
                super((DefaultConstructorMarker) null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.SNSCameraViewModel$initHelper$1", f = "SNSCameraViewModel.kt", l = {50}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33081a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f33082b;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/d$b;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.SNSCameraViewModel$initHelper$1$2", f = "SNSCameraViewModel.kt", l = {}, m = "invokeSuspend")
        static final class a extends l implements Function2<b, kotlin.coroutines.d<? super b>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f33083a;

            /* renamed from: b  reason: collision with root package name */
            /* synthetic */ Object f33084b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ d f33085c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ String f33086d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f33087e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ com.sumsub.sns.core.data.model.g f33088f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(d dVar, String str, String str2, com.sumsub.sns.core.data.model.g gVar, kotlin.coroutines.d<? super a> dVar2) {
                super(2, dVar2);
                this.f33085c = dVar;
                this.f33086d = str;
                this.f33087e = str2;
                this.f33088f = gVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull b bVar, kotlin.coroutines.d<? super b> dVar) {
                return ((a) create(bVar, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f33085c, this.f33086d, this.f33087e, this.f33088f, dVar);
                aVar.f33084b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                SNSHelperViewState sNSHelperViewState;
                Object unused = d.f();
                if (this.f33083a == 0) {
                    u.b(obj);
                    b bVar = (b) this.f33084b;
                    com.sumsub.sns.core.data.model.e a10 = this.f33085c.getConfig();
                    boolean z10 = false;
                    if (a10 != null) {
                        String str = this.f33086d;
                        if (this.f33085c.d() == IdentitySide.Back) {
                            z10 = true;
                        }
                        z10 = com.sumsub.sns.core.data.model.f.a(a10, str, z10);
                    }
                    SNSStepInfo sNSStepInfo = new SNSStepInfo(this.f33086d, this.f33087e, this.f33085c.c());
                    SNSIntro sNSIntro = new SNSIntro(sNSStepInfo, SNSIntroResource.INSTANCE.buildIntroViewInfo(sNSStepInfo, this.f33085c.getStrings()));
                    SNSIntroHelper sNSIntroHelper = new SNSIntroHelper(this.f33085c.f33070a, sNSIntro);
                    String a11 = this.f33085c.a().a();
                    if (a11 == null) {
                        a11 = this.f33088f.s();
                    }
                    if (!z10 || !sNSIntroHelper.hasResources()) {
                        sNSHelperViewState = this.f33085c.a(this.f33088f, sNSStepInfo, a11);
                    } else {
                        sNSHelperViewState = this.f33085c.a(sNSIntro, a11);
                    }
                    return b.a(bVar, false, false, false, sNSHelperViewState, 7, (Object) null);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(d dVar, kotlin.coroutines.d<? super c> dVar2) {
            super(2, dVar2);
            this.f33082b = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f33082b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z10;
            boolean z11;
            String sceneName;
            String value;
            Object f10 = d.f();
            int i10 = this.f33081a;
            if (i10 == 0) {
                u.b(obj);
                this.f33082b.showProgress(true);
                com.sumsub.sns.core.analytics.b bVar = com.sumsub.sns.core.analytics.b.f33346a;
                bVar.a(GlobalStatePayload.IdDocType, this.f33082b.e().c());
                IdentitySide d10 = this.f33082b.d();
                if (!(d10 == null || (value = d10.getValue()) == null)) {
                    bVar.a(GlobalStatePayload.IdDocSubType, value);
                }
                com.sumsub.sns.core.data.source.dynamic.b b10 = this.f33082b.f33075f;
                this.f33081a = 1;
                obj = ih.a.a(b10, (String) null, false, this, 3, (Object) null);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.sumsub.sns.core.data.model.g gVar = (com.sumsub.sns.core.data.model.g) obj;
            String c10 = this.f33082b.e().c();
            g.c.a a10 = gVar.a(this.f33082b.e());
            if (a10 == null || !a10.u()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                sceneName = SNSIntroHelper.Companion.IntroScene.PHOTOSELFIE.getSceneName();
            } else {
                if (a10 == null || !a10.t()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    sceneName = SNSIntroHelper.Companion.IntroScene.PORTRAIT_SELFIE.getSceneName();
                } else if (this.f33082b.d() == IdentitySide.Back) {
                    sceneName = SNSIntroHelper.Companion.IntroScene.SCAN_BACKSIDE.getSceneName();
                } else {
                    sceneName = SNSIntroHelper.Companion.IntroScene.SCAN_FRONTSIDE.getSceneName();
                }
            }
            String str = sceneName;
            d dVar = this.f33082b;
            SNSViewModel.updateState$default(dVar, false, new a(dVar, c10, str, gVar, (kotlin.coroutines.d<? super a>) null), 1, (Object) null);
            this.f33082b.showProgress(false);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.SNSCameraViewModel$onCameraPermissionDenied$1", f = "SNSCameraViewModel.kt", l = {131, 132, 133}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.camera.d$d  reason: collision with other inner class name */
    static final class C0520d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f33089a;

        /* renamed from: b  reason: collision with root package name */
        Object f33090b;

        /* renamed from: c  reason: collision with root package name */
        Object f33091c;

        /* renamed from: d  reason: collision with root package name */
        int f33092d;

        /* renamed from: e  reason: collision with root package name */
        int f33093e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ d f33094f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0520d(d dVar, kotlin.coroutines.d<? super C0520d> dVar2) {
            super(2, dVar2);
            this.f33094f = dVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((C0520d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new C0520d(this.f33094f, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x008d A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x008e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r9.f33093e
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0047
                if (r1 == r4) goto L_0x003d
                if (r1 == r3) goto L_0x002f
                if (r1 != r2) goto L_0x0027
                int r0 = r9.f33092d
                java.lang.Object r1 = r9.f33091c
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r9.f33090b
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                java.lang.Object r3 = r9.f33089a
                com.sumsub.sns.camera.d r3 = (com.sumsub.sns.camera.d) r3
                sk.u.b(r10)
                r7 = r3
                r3 = r1
                r1 = r0
                goto L_0x0093
            L_0x0027:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L_0x002f:
                int r1 = r9.f33092d
                java.lang.Object r3 = r9.f33090b
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                java.lang.Object r4 = r9.f33089a
                com.sumsub.sns.camera.d r4 = (com.sumsub.sns.camera.d) r4
                sk.u.b(r10)
                goto L_0x0077
            L_0x003d:
                int r1 = r9.f33092d
                java.lang.Object r4 = r9.f33089a
                com.sumsub.sns.camera.d r4 = (com.sumsub.sns.camera.d) r4
                sk.u.b(r10)
                goto L_0x005f
            L_0x0047:
                sk.u.b(r10)
                com.sumsub.sns.camera.d r10 = r9.f33094f
                r1 = 0
                r9.f33089a = r10
                r9.f33092d = r1
                r9.f33093e = r4
                java.lang.String r4 = "sns_alert_lackOfCameraPermissions"
                java.lang.Object r4 = r10.getString(r4, r9)
                if (r4 != r0) goto L_0x005c
                return r0
            L_0x005c:
                r8 = r4
                r4 = r10
                r10 = r8
            L_0x005f:
                java.lang.CharSequence r10 = (java.lang.CharSequence) r10
                com.sumsub.sns.camera.d r5 = r9.f33094f
                r9.f33089a = r4
                r9.f33090b = r10
                r9.f33092d = r1
                r9.f33093e = r3
                java.lang.String r3 = "sns_alert_action_settings"
                java.lang.Object r3 = r5.getString(r3, r9)
                if (r3 != r0) goto L_0x0074
                return r0
            L_0x0074:
                r8 = r3
                r3 = r10
                r10 = r8
            L_0x0077:
                java.lang.CharSequence r10 = (java.lang.CharSequence) r10
                com.sumsub.sns.camera.d r5 = r9.f33094f
                r9.f33089a = r4
                r9.f33090b = r3
                r9.f33091c = r10
                r9.f33092d = r1
                r9.f33093e = r2
                java.lang.String r2 = "sns_alert_action_cancel"
                java.lang.Object r2 = r5.getString(r2, r9)
                if (r2 != r0) goto L_0x008e
                return r0
            L_0x008e:
                r7 = r4
                r8 = r3
                r3 = r10
                r10 = r2
                r2 = r8
            L_0x0093:
                r4 = r10
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                com.sumsub.sns.core.presentation.base.SNSViewModel$ShowPermissionDialog r10 = new com.sumsub.sns.core.presentation.base.SNSViewModel$ShowPermissionDialog
                r5 = 1
                r6 = 0
                r0 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r7.fireEvent(r10)
                kotlin.Unit r10 = kotlin.Unit.f39065a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.d.C0520d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/d$b;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.SNSCameraViewModel$onPictureTaken$1", f = "SNSCameraViewModel.kt", l = {}, m = "invokeSuspend")
    static final class e extends l implements Function2<b, kotlin.coroutines.d<? super b>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33095a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33096b;

        e(kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull b bVar, kotlin.coroutines.d<? super b> dVar) {
            return ((e) create(bVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            e eVar = new e(dVar);
            eVar.f33096b = obj;
            return eVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33095a == 0) {
                u.b(obj);
                return b.a((b) this.f33096b, false, false, false, (SNSHelperViewState) null, 13, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/d$b;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.SNSCameraViewModel$onTakePictureClicked$1", f = "SNSCameraViewModel.kt", l = {}, m = "invokeSuspend")
    static final class f extends l implements Function2<b, kotlin.coroutines.d<? super b>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33097a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33098b;

        f(kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull b bVar, kotlin.coroutines.d<? super b> dVar) {
            return ((f) create(bVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            f fVar = new f(dVar);
            fVar.f33098b = obj;
            return fVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33097a == 0) {
                u.b(obj);
                return b.a((b) this.f33098b, false, false, false, (SNSHelperViewState) null, 13, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/d$b;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.camera.SNSCameraViewModel$onToggleFlashClicked$1", f = "SNSCameraViewModel.kt", l = {}, m = "invokeSuspend")
    static final class g extends l implements Function2<b, kotlin.coroutines.d<? super b>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33099a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33100b;

        g(kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull b bVar, kotlin.coroutines.d<? super b> dVar) {
            return ((g) create(bVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            g gVar = new g(dVar);
            gVar.f33100b = obj;
            return gVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33099a == 0) {
                u.b(obj);
                b bVar = (b) this.f33100b;
                return b.a(bVar, false, false, !bVar.e(), (SNSHelperViewState) null, 11, (Object) null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public d(@NotNull com.sumsub.sns.core.data.source.extensions.a aVar, @NotNull DocumentType documentType, String str, IdentitySide identitySide, @NotNull com.sumsub.sns.core.data.source.common.a aVar2, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        super(aVar2, bVar);
        this.f33070a = aVar;
        this.f33071b = documentType;
        this.f33072c = str;
        this.f33073d = identitySide;
        this.f33074e = aVar2;
        this.f33075f = bVar;
    }

    private final void f() {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.c(aVar, a10, "Camera is started. Side - " + this.f33073d, (Throwable) null, 4, (Object) null);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new c(this, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final DocumentType e() {
        return this.f33071b;
    }

    public final void g() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new C0520d(this, (kotlin.coroutines.d<? super C0520d>) null), 3, (Object) null);
    }

    public final void h() {
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "On take picture is clicked", (Throwable) null, 4, (Object) null);
        fireEvent(a.C0519a.f33076a);
        SNSViewModel.updateState$default(this, false, new f((kotlin.coroutines.d<? super f>) null), 1, (Object) null);
    }

    public final void i() {
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "On Toggle Flash is clicked", (Throwable) null, 4, (Object) null);
        SNSViewModel.updateState$default(this, false, new g((kotlin.coroutines.d<? super g>) null), 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        super.onPrepared();
        f();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b */
    public b getDefaultState() {
        return new b(false, false, false, (SNSHelperViewState) null, 15, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public final String c() {
        return this.f33072c;
    }

    /* access modifiers changed from: protected */
    public final IdentitySide d() {
        return this.f33073d;
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/camera/d$b;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "showCamera", "showTakePicture", "flash", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "helperState", "a", "", "toString", "", "hashCode", "", "other", "equals", "Z", "g", "()Z", "b", "h", "c", "e", "d", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "f", "()Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "<init>", "(ZZZLcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SNSViewModel.SNSViewModelState {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f33077a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f33078b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f33079c;

        /* renamed from: d  reason: collision with root package name */
        private final SNSHelperViewState f33080d;

        public b() {
            this(false, false, false, (SNSHelperViewState) null, 15, (DefaultConstructorMarker) null);
        }

        public b(boolean z10, boolean z11, boolean z12, SNSHelperViewState sNSHelperViewState) {
            this.f33077a = z10;
            this.f33078b = z11;
            this.f33079c = z12;
            this.f33080d = sNSHelperViewState;
        }

        public static /* synthetic */ b a(b bVar, boolean z10, boolean z11, boolean z12, SNSHelperViewState sNSHelperViewState, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = bVar.f33077a;
            }
            if ((i10 & 2) != 0) {
                z11 = bVar.f33078b;
            }
            if ((i10 & 4) != 0) {
                z12 = bVar.f33079c;
            }
            if ((i10 & 8) != 0) {
                sNSHelperViewState = bVar.f33080d;
            }
            return bVar.a(z10, z11, z12, sNSHelperViewState);
        }

        @NotNull
        public final b a(boolean z10, boolean z11, boolean z12, SNSHelperViewState sNSHelperViewState) {
            return new b(z10, z11, z12, sNSHelperViewState);
        }

        public final boolean e() {
            return this.f33079c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f33077a == bVar.f33077a && this.f33078b == bVar.f33078b && this.f33079c == bVar.f33079c && Intrinsics.a(this.f33080d, bVar.f33080d);
        }

        public final SNSHelperViewState f() {
            return this.f33080d;
        }

        public final boolean g() {
            return this.f33077a;
        }

        public final boolean h() {
            return this.f33078b;
        }

        public int hashCode() {
            boolean z10 = this.f33077a;
            boolean z11 = true;
            if (z10) {
                z10 = true;
            }
            int i10 = (z10 ? 1 : 0) * true;
            boolean z12 = this.f33078b;
            if (z12) {
                z12 = true;
            }
            int i11 = (i10 + (z12 ? 1 : 0)) * 31;
            boolean z13 = this.f33079c;
            if (!z13) {
                z11 = z13;
            }
            int i12 = (i11 + (z11 ? 1 : 0)) * 31;
            SNSHelperViewState sNSHelperViewState = this.f33080d;
            return i12 + (sNSHelperViewState == null ? 0 : sNSHelperViewState.hashCode());
        }

        @NotNull
        public String toString() {
            return "ViewState(showCamera=" + this.f33077a + ", showTakePicture=" + this.f33078b + ", flash=" + this.f33079c + ", helperState=" + this.f33080d + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(boolean z10, boolean z11, boolean z12, SNSHelperViewState sNSHelperViewState, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? null : sNSHelperViewState);
        }
    }

    @NotNull
    public final com.sumsub.sns.core.data.source.common.a a() {
        return this.f33074e;
    }

    /* access modifiers changed from: private */
    public final SNSHelperViewState a(SNSIntro sNSIntro, String str) {
        return new SNSHelperViewState.Intro(sNSIntro, str);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public SNSHelperViewState a(@NotNull com.sumsub.sns.core.data.model.g gVar, @NotNull SNSStepInfo sNSStepInfo, String str) {
        List<p> list;
        String value;
        String str2 = this.f33072c;
        if (str2 == null || (list = q.e(p.a(p.b(str2)))) == null) {
            list = gVar.b(this.f33071b);
        }
        List<p> list2 = list;
        IdentitySide identitySide = this.f33073d;
        if (!(identitySide == null || (value = identitySide.getValue()) == null)) {
            com.sumsub.sns.core.analytics.b.f33346a.a(GlobalStatePayload.IdDocSubType, value);
        }
        return SNSCameraHelperStateFactory.INSTANCE.prepareBriefDetails(getStrings(), this.f33071b, gVar.a(this.f33071b), sNSStepInfo, str, list2, this.f33073d);
    }

    public void a(File file) {
        showProgress(true);
        SNSViewModel.updateState$default(this, false, new e((kotlin.coroutines.d<? super e>) null), 1, (Object) null);
    }
}
