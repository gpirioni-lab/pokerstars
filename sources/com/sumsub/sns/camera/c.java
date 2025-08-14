package com.sumsub.sns.camera;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.v0;
import com.sumsub.log.LoggerType;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.m;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.m2;
import ln.o0;
import ln.y1;
import on.l0;
import on.n0;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\bB?\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u000e\u001a\u00020\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u001c\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0014J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J \u0010\b\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000fR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00178\u0000X\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/sumsub/sns/camera/c;", "Lcom/sumsub/sns/camera/d;", "", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "a", "onPrepared", "Ljava/io/File;", "file", "Landroid/content/Context;", "context", "type", "Landroid/net/Uri;", "uri", "Lln/y1;", "Lon/x;", "Lcom/sumsub/sns/camera/c$a;", "g", "Lon/x;", "_state", "Lon/l0;", "h", "Lon/l0;", "j", "()Lon/l0;", "state", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/model/DocumentType;", "identityType", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "side", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/data/model/DocumentType;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/IdentitySide;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class c extends d {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final x<a> f33050g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final l0<a> f33051h;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.camera.SNSCameraPhotoViewModel$onGalleryImagePicked$1", f = "SNSCameraPhotoViewModel.kt", l = {62}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33055a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f33056b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f33057c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f33058d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Uri f33059e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ c f33060f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Context context, String str, Uri uri, c cVar, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f33057c = context;
            this.f33058d = str;
            this.f33059e = uri;
            this.f33060f = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            b bVar = new b(this.f33057c, this.f33058d, this.f33059e, this.f33060f, dVar);
            bVar.f33056b = obj;
            return bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            m0 m0Var;
            boolean z10;
            Object f10 = d.f();
            int i10 = this.f33055a;
            boolean z11 = true;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var2 = (m0) this.f33056b;
                Context context = this.f33057c;
                String str = this.f33058d;
                Uri uri = this.f33059e;
                this.f33056b = m0Var2;
                this.f33055a = 1;
                Object a10 = h.a(context, str, uri, this);
                if (a10 == f10) {
                    return f10;
                }
                m0Var = m0Var2;
                obj = a10;
            } else if (i10 == 1) {
                m0Var = (m0) this.f33056b;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Uri uri2 = (Uri) obj;
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a11 = com.sumsub.log.c.a(m0Var);
            wg.a.b(aVar, a11, "onGalleryImagePicked: temp file uri - " + uri2, (Throwable) null, 4, (Object) null);
            if (uri2 == null) {
                return Unit.f39065a;
            }
            String path = uri2.getPath();
            if (path == null || path.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                String scheme = uri2.getScheme();
                if (scheme == null || !r.R(scheme, "file", false, 2, (Object) null)) {
                    z11 = false;
                }
                if (z11) {
                    try {
                        File file = new File(r.L(uri2.toString(), "file://", "", false, 4, (Object) null));
                        SNSViewModel.finish$default(this.f33060f, (o) null, new m(file, file, (String) null, (String) null, this.f33060f.d(), false, 44, (DefaultConstructorMarker) null), (Long) null, 5, (Object) null);
                    } catch (Exception e10) {
                        com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
                        String a12 = com.sumsub.log.c.a(m0Var);
                        String message = e10.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        aVar2.e(a12, message, e10);
                        this.f33060f.a("Can't copy gallery file", e10);
                    }
                    return Unit.f39065a;
                }
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/camera/c$a;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.camera.SNSCameraPhotoViewModel$onPrepared$1", f = "SNSCameraPhotoViewModel.kt", l = {46, 47, 48}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.camera.c$c  reason: collision with other inner class name */
    static final class C0518c extends l implements Function2<a, kotlin.coroutines.d<? super a>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f33061a;

        /* renamed from: b  reason: collision with root package name */
        Object f33062b;

        /* renamed from: c  reason: collision with root package name */
        int f33063c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f33064d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f33065e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0518c(c cVar, kotlin.coroutines.d<? super C0518c> dVar) {
            super(2, dVar);
            this.f33065e = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull a aVar, kotlin.coroutines.d<? super a> dVar) {
            return ((C0518c) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            C0518c cVar = new C0518c(this.f33065e, dVar);
            cVar.f33064d = obj;
            return cVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.sumsub.sns.camera.c$a} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x007f A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0080  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f33063c
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x003d
                if (r1 == r4) goto L_0x0035
                if (r1 == r3) goto L_0x0029
                if (r1 != r2) goto L_0x0021
                java.lang.Object r0 = r6.f33062b
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                java.lang.Object r1 = r6.f33061a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r2 = r6.f33064d
                com.sumsub.sns.camera.c$a r2 = (com.sumsub.sns.camera.c.a) r2
                sk.u.b(r7)
                goto L_0x0083
            L_0x0021:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x0029:
                java.lang.Object r1 = r6.f33061a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.lang.Object r3 = r6.f33064d
                com.sumsub.sns.camera.c$a r3 = (com.sumsub.sns.camera.c.a) r3
                sk.u.b(r7)
                goto L_0x006b
            L_0x0035:
                java.lang.Object r1 = r6.f33064d
                com.sumsub.sns.camera.c$a r1 = (com.sumsub.sns.camera.c.a) r1
                sk.u.b(r7)
                goto L_0x0054
            L_0x003d:
                sk.u.b(r7)
                java.lang.Object r7 = r6.f33064d
                r1 = r7
                com.sumsub.sns.camera.c$a r1 = (com.sumsub.sns.camera.c.a) r1
                com.sumsub.sns.camera.c r7 = r6.f33065e
                r6.f33064d = r1
                r6.f33063c = r4
                java.lang.String r4 = "sns_alert_lackOfPhotoLibraryPermissions"
                java.lang.Object r7 = r7.getString(r4, r6)
                if (r7 != r0) goto L_0x0054
                return r0
            L_0x0054:
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                com.sumsub.sns.camera.c r4 = r6.f33065e
                r6.f33064d = r1
                r6.f33061a = r7
                r6.f33063c = r3
                java.lang.String r3 = "sns_alert_action_ok"
                java.lang.Object r3 = r4.getString(r3, r6)
                if (r3 != r0) goto L_0x0067
                return r0
            L_0x0067:
                r5 = r1
                r1 = r7
                r7 = r3
                r3 = r5
            L_0x006b:
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                com.sumsub.sns.camera.c r4 = r6.f33065e
                r6.f33064d = r3
                r6.f33061a = r1
                r6.f33062b = r7
                r6.f33063c = r2
                java.lang.String r2 = "sns_alert_action_settings"
                java.lang.Object r2 = r4.getString(r2, r6)
                if (r2 != r0) goto L_0x0080
                return r0
            L_0x0080:
                r0 = r7
                r7 = r2
                r2 = r3
            L_0x0083:
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                com.sumsub.sns.camera.c$a r7 = r2.a(r1, r0, r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.camera.c.C0518c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.camera.SNSCameraPhotoViewModel$sendLog$1", f = "SNSCameraPhotoViewModel.kt", l = {}, m = "invokeSuspend")
    static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33066a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f33067b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f33068c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Exception f33069d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, Exception exc, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f33068c = str;
            this.f33069d = exc;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            d dVar2 = new d(this.f33068c, this.f33069d, dVar);
            dVar2.f33067b = obj;
            return dVar2;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33066a == 0) {
                u.b(obj);
                com.sumsub.log.a.f32454a.a(LoggerType.KIBANA).e(com.sumsub.log.c.a((m0) this.f33067b), this.f33068c, this.f33069d);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(com.sumsub.sns.core.data.source.extensions.a aVar, DocumentType documentType, String str, IdentitySide identitySide, com.sumsub.sns.core.data.source.common.a aVar2, com.sumsub.sns.core.data.source.dynamic.b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, documentType, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : identitySide, aVar2, bVar);
    }

    @NotNull
    public final l0<a> j() {
        return this.f33051h;
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        super.onPrepared();
        com.sumsub.sns.core.common.x.a(this.f33050g, v0.a(this), new C0518c(this, (kotlin.coroutines.d<? super C0518c>) null));
    }

    public c(@NotNull com.sumsub.sns.core.data.source.extensions.a aVar, @NotNull DocumentType documentType, String str, IdentitySide identitySide, @NotNull com.sumsub.sns.core.data.source.common.a aVar2, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        super(aVar, documentType, str, identitySide, aVar2, bVar);
        x<a> a10 = n0.a(new a((CharSequence) null, (CharSequence) null, (CharSequence) null, 7, (DefaultConstructorMarker) null));
        this.f33050g = a10;
        this.f33051h = on.h.b(a10);
    }

    public void a(File file) {
        super.a(file);
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Picture is taken", (Throwable) null, 4, (Object) null);
        SNSViewModel.finish$default(this, (o) null, new m(file, file, (String) null, (String) null, d(), false, 44, (DefaultConstructorMarker) null), (Long) null, 5, (Object) null);
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/camera/c$a;", "", "", "permissionsTitle", "permissionsPositive", "permissionNegative", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/CharSequence;", "f", "()Ljava/lang/CharSequence;", "b", "e", "c", "d", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f33052a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f33053b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f33054c;

        public a() {
            this((CharSequence) null, (CharSequence) null, (CharSequence) null, 7, (DefaultConstructorMarker) null);
        }

        public a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
            this.f33052a = charSequence;
            this.f33053b = charSequence2;
            this.f33054c = charSequence3;
        }

        @NotNull
        public final a a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
            return new a(charSequence, charSequence2, charSequence3);
        }

        public final CharSequence d() {
            return this.f33054c;
        }

        public final CharSequence e() {
            return this.f33053b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f33052a, aVar.f33052a) && Intrinsics.a(this.f33053b, aVar.f33053b) && Intrinsics.a(this.f33054c, aVar.f33054c);
        }

        public final CharSequence f() {
            return this.f33052a;
        }

        public int hashCode() {
            CharSequence charSequence = this.f33052a;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.f33053b;
            int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.f33054c;
            if (charSequence3 != null) {
                i10 = charSequence3.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "ViewState(permissionsTitle=" + this.f33052a + ", permissionsPositive=" + this.f33053b + ", permissionNegative=" + this.f33054c + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : charSequence, (i10 & 2) != 0 ? null : charSequence2, (i10 & 4) != 0 ? null : charSequence3);
        }
    }

    @NotNull
    public final y1 a(@NotNull Context context, String str, @NotNull Uri uri) {
        return k.d(v0.a(this), (CoroutineContext) null, (o0) null, new b(context, str, uri, this, (kotlin.coroutines.d<? super b>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void a(String str, Exception exc) {
        y1 unused = k.d(v0.a(this), m2.f43810a, (o0) null, new d(str, exc, (kotlin.coroutines.d<? super d>) null), 2, (Object) null);
    }
}
