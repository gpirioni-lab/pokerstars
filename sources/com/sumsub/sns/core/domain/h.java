package com.sumsub.sns.core.domain;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import com.sumsub.ml.core.c;
import com.sumsub.ml.facedetector.models.d;
import com.sumsub.ml.facedetector.models.e;
import com.sumsub.sns.core.domain.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u0000  2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J,\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u0010H\u0016R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0016XD¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/sumsub/sns/core/domain/h;", "Lcom/sumsub/sns/core/domain/g;", "Landroid/graphics/RectF;", "capturingBox", "Lcom/sumsub/ml/facedetector/models/c;", "face", "Landroid/graphics/Bitmap;", "image", "Landroid/util/Size;", "trackSize", "Lcom/sumsub/sns/core/domain/g$a;", "a", "", "b", "imageBitmap", "capturingRect", "Lkotlin/Function1;", "onResult", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lcom/sumsub/ml/facedetector/a;", "Lcom/sumsub/ml/facedetector/a;", "detector", "", "c", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "<init>", "(Landroid/content/Context;)V", "d", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class h implements g {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f34537d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f34538a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public com.sumsub.ml.facedetector.a f34539b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f34540c = "TensorFlow";

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/domain/h$a;", "", "", "DEBUG_DRAW", "Z", "", "MAX_FACES", "I", "", "SCORE_THRESHOLD", "F", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/sumsub/ml/core/c$a;", "Lcom/sumsub/ml/facedetector/models/e;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.domain.TensorflowFaceDetector$processImage$detectResult$1", f = "TensorflowFaceDetector.kt", l = {54}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, d<? super c.a<e>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34541a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f34542b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Bitmap f34543c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(h hVar, Bitmap bitmap, d<? super b> dVar) {
            super(2, dVar);
            this.f34542b = hVar;
            this.f34543c = bitmap;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super c.a<e>> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f34542b, this.f34543c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34541a;
            if (i10 == 0) {
                u.b(obj);
                com.sumsub.ml.facedetector.a a10 = this.f34542b.f34539b;
                if (a10 == null) {
                    return null;
                }
                Bitmap bitmap = this.f34543c;
                this.f34541a = 1;
                obj = a10.a(bitmap, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (c.a) obj;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.domain.TensorflowFaceDetector$stop$1", f = "TensorflowFaceDetector.kt", l = {40}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34544a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f34545b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(h hVar, d<? super c> dVar) {
            super(2, dVar);
            this.f34545b = hVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new c(this.f34545b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34544a;
            if (i10 == 0) {
                u.b(obj);
                com.sumsub.ml.facedetector.a a10 = this.f34545b.f34539b;
                if (a10 == null) {
                    return null;
                }
                this.f34544a = 1;
                if (a10.a((d<? super Unit>) this) == f10) {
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

    public h(@NotNull Context context) {
        this.f34538a = context;
    }

    public void b() {
        com.sumsub.ml.facedetector.b bVar = com.sumsub.ml.facedetector.b.f32575a;
        com.sumsub.ml.facedetector.b.a(bVar, "TensorflowFaceDetector", "TensorflowFaceDetector@stop()", (Throwable) null, 4, (Object) null);
        Object unused = j.b((CoroutineContext) null, new c(this, (d<? super c>) null), 1, (Object) null);
        this.f34539b = null;
        com.sumsub.ml.facedetector.b.a(bVar, "TensorflowFaceDetector", "TensorflowFaceDetector@stop(), detector destroyed", (Throwable) null, 4, (Object) null);
    }

    @NotNull
    public String getName() {
        return this.f34540c;
    }

    public void a() {
        com.sumsub.ml.facedetector.b bVar = com.sumsub.ml.facedetector.b.f32575a;
        com.sumsub.ml.facedetector.b.a(bVar, "TensorflowFaceDetector", "TensorflowFaceDetector@start()", (Throwable) null, 4, (Object) null);
        this.f34539b = new com.sumsub.ml.facedetector.a(this.f34538a, new d.a().a(1).a(0.4f).a());
        com.sumsub.ml.facedetector.b.a(bVar, "TensorflowFaceDetector", "TensorflowFaceDetector@start(), detector created", (Throwable) null, 4, (Object) null);
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [com.sumsub.ml.core.c$a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(@org.jetbrains.annotations.NotNull android.graphics.Bitmap r18, @org.jetbrains.annotations.NotNull android.graphics.RectF r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.sumsub.sns.core.domain.g.a, kotlin.Unit> r20) {
        /*
            r17 = this;
            r1 = r17
            r2 = r18
            r3 = r20
            java.lang.String r4 = "TensorflowFaceDetector"
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x0139 }
            com.sumsub.sns.core.domain.h$b r0 = new com.sumsub.sns.core.domain.h$b     // Catch:{ Exception -> 0x0139 }
            r7 = 0
            r0.<init>(r1, r2, r7)     // Catch:{ Exception -> 0x0139 }
            r8 = 1
            java.lang.Object r0 = ln.j.b(r7, r0, r8, r7)     // Catch:{ Exception -> 0x0139 }
            com.sumsub.ml.core.c$a r0 = (com.sumsub.ml.core.c.a) r0     // Catch:{ Exception -> 0x0139 }
            long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x0139 }
            long r9 = r9 - r5
            boolean r5 = r0 instanceof com.sumsub.ml.core.c.a.C0507c     // Catch:{ Exception -> 0x0139 }
            r6 = 0
            if (r5 == 0) goto L_0x006b
            r5 = r0
            com.sumsub.ml.core.c$a$c r5 = (com.sumsub.ml.core.c.a.C0507c) r5     // Catch:{ Exception -> 0x0139 }
            java.lang.Object r5 = r5.c()     // Catch:{ Exception -> 0x0139 }
            com.sumsub.ml.facedetector.models.e r5 = (com.sumsub.ml.facedetector.models.e) r5     // Catch:{ Exception -> 0x0139 }
            java.util.List r5 = r5.b()     // Catch:{ Exception -> 0x0139 }
            int r5 = r5.size()     // Catch:{ Exception -> 0x0139 }
            if (r5 == 0) goto L_0x0065
            if (r5 == r8) goto L_0x003e
            com.sumsub.sns.core.domain.g$a$e r5 = new com.sumsub.sns.core.domain.g$a$e     // Catch:{ Exception -> 0x0139 }
            r5.<init>(r2)     // Catch:{ Exception -> 0x0139 }
            goto L_0x00a3
        L_0x003e:
            r5 = r0
            com.sumsub.ml.core.c$a$c r5 = (com.sumsub.ml.core.c.a.C0507c) r5     // Catch:{ Exception -> 0x0139 }
            java.lang.Object r5 = r5.c()     // Catch:{ Exception -> 0x0139 }
            com.sumsub.ml.facedetector.models.e r5 = (com.sumsub.ml.facedetector.models.e) r5     // Catch:{ Exception -> 0x0139 }
            java.util.List r5 = r5.b()     // Catch:{ Exception -> 0x0139 }
            java.lang.Object r5 = r5.get(r6)     // Catch:{ Exception -> 0x0139 }
            com.sumsub.ml.facedetector.models.c r5 = (com.sumsub.ml.facedetector.models.c) r5     // Catch:{ Exception -> 0x0139 }
            android.util.Size r8 = new android.util.Size     // Catch:{ Exception -> 0x0139 }
            int r11 = r18.getWidth()     // Catch:{ Exception -> 0x0139 }
            int r12 = r18.getHeight()     // Catch:{ Exception -> 0x0139 }
            r8.<init>(r11, r12)     // Catch:{ Exception -> 0x0139 }
            r11 = r19
            com.sumsub.sns.core.domain.g$a r5 = r1.a(r11, r5, r2, r8)     // Catch:{ Exception -> 0x0139 }
            goto L_0x00a3
        L_0x0065:
            com.sumsub.sns.core.domain.g$a$c r5 = new com.sumsub.sns.core.domain.g$a$c     // Catch:{ Exception -> 0x0139 }
            r5.<init>(r2)     // Catch:{ Exception -> 0x0139 }
            goto L_0x00a3
        L_0x006b:
            boolean r5 = r0 instanceof com.sumsub.ml.core.c.a.C0506a     // Catch:{ Exception -> 0x0139 }
            if (r5 == 0) goto L_0x008a
            com.sumsub.ml.facedetector.b r5 = com.sumsub.ml.facedetector.b.f32575a     // Catch:{ Exception -> 0x0139 }
            java.lang.String r8 = "TensorflowFaceDetector@processImage(), result error"
            r11 = r0
            com.sumsub.ml.core.c$a$a r11 = (com.sumsub.ml.core.c.a.C0506a) r11     // Catch:{ Exception -> 0x0139 }
            java.lang.Throwable r11 = r11.c()     // Catch:{ Exception -> 0x0139 }
            r5.a(r4, r8, r11)     // Catch:{ Exception -> 0x0139 }
            com.sumsub.sns.core.domain.g$a$a r5 = new com.sumsub.sns.core.domain.g$a$a     // Catch:{ Exception -> 0x0139 }
            r8 = r0
            com.sumsub.ml.core.c$a$a r8 = (com.sumsub.ml.core.c.a.C0506a) r8     // Catch:{ Exception -> 0x0139 }
            java.lang.Throwable r8 = r8.c()     // Catch:{ Exception -> 0x0139 }
            r5.<init>(r2, r8)     // Catch:{ Exception -> 0x0139 }
            goto L_0x00a3
        L_0x008a:
            boolean r5 = r0 instanceof com.sumsub.ml.core.c.a.b     // Catch:{ Exception -> 0x0139 }
            if (r5 == 0) goto L_0x0094
            com.sumsub.sns.core.domain.g$a$c r5 = new com.sumsub.sns.core.domain.g$a$c     // Catch:{ Exception -> 0x0139 }
            r5.<init>(r2)     // Catch:{ Exception -> 0x0139 }
            goto L_0x00a3
        L_0x0094:
            boolean r5 = r0 instanceof com.sumsub.ml.core.c.a.d     // Catch:{ Exception -> 0x0139 }
            if (r5 == 0) goto L_0x009e
            com.sumsub.sns.core.domain.g$a$c r5 = new com.sumsub.sns.core.domain.g$a$c     // Catch:{ Exception -> 0x0139 }
            r5.<init>(r2)     // Catch:{ Exception -> 0x0139 }
            goto L_0x00a3
        L_0x009e:
            com.sumsub.sns.core.domain.g$a$c r5 = new com.sumsub.sns.core.domain.g$a$c     // Catch:{ Exception -> 0x0139 }
            r5.<init>(r2)     // Catch:{ Exception -> 0x0139 }
        L_0x00a3:
            boolean r8 = r0 instanceof com.sumsub.ml.core.c.a.C0507c     // Catch:{ Exception -> 0x0139 }
            if (r8 == 0) goto L_0x00ab
            r8 = r0
            com.sumsub.ml.core.c$a$c r8 = (com.sumsub.ml.core.c.a.C0507c) r8     // Catch:{ Exception -> 0x0139 }
            goto L_0x00ac
        L_0x00ab:
            r8 = r7
        L_0x00ac:
            if (r8 == 0) goto L_0x00c0
            java.lang.Object r8 = r8.c()     // Catch:{ Exception -> 0x0139 }
            com.sumsub.ml.facedetector.models.e r8 = (com.sumsub.ml.facedetector.models.e) r8     // Catch:{ Exception -> 0x0139 }
            if (r8 == 0) goto L_0x00c0
            java.util.List r8 = r8.b()     // Catch:{ Exception -> 0x0139 }
            if (r8 == 0) goto L_0x00c0
            int r6 = r8.size()     // Catch:{ Exception -> 0x0139 }
        L_0x00c0:
            boolean r8 = r0 instanceof com.sumsub.ml.core.c.a.C0507c     // Catch:{ Exception -> 0x0139 }
            if (r8 == 0) goto L_0x00c7
            r7 = r0
            com.sumsub.ml.core.c$a$c r7 = (com.sumsub.ml.core.c.a.C0507c) r7     // Catch:{ Exception -> 0x0139 }
        L_0x00c7:
            if (r7 == 0) goto L_0x00e4
            java.lang.Object r0 = r7.c()     // Catch:{ Exception -> 0x0139 }
            com.sumsub.ml.facedetector.models.e r0 = (com.sumsub.ml.facedetector.models.e) r0     // Catch:{ Exception -> 0x0139 }
            if (r0 == 0) goto L_0x00e4
            java.util.List r0 = r0.b()     // Catch:{ Exception -> 0x0139 }
            if (r0 == 0) goto L_0x00e4
            java.lang.Object r0 = kotlin.collections.z.j0(r0)     // Catch:{ Exception -> 0x0139 }
            com.sumsub.ml.facedetector.models.c r0 = (com.sumsub.ml.facedetector.models.c) r0     // Catch:{ Exception -> 0x0139 }
            if (r0 == 0) goto L_0x00e4
            float r0 = r0.c()     // Catch:{ Exception -> 0x0139 }
            goto L_0x00e5
        L_0x00e4:
            r0 = 0
        L_0x00e5:
            com.sumsub.ml.facedetector.b r11 = com.sumsub.ml.facedetector.b.f32575a     // Catch:{ Exception -> 0x0139 }
            java.lang.String r12 = "TensorflowFaceDetector"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0139 }
            r7.<init>()     // Catch:{ Exception -> 0x0139 }
            java.lang.String r8 = "processImage(), frame="
            r7.append(r8)     // Catch:{ Exception -> 0x0139 }
            int r8 = r18.getWidth()     // Catch:{ Exception -> 0x0139 }
            r7.append(r8)     // Catch:{ Exception -> 0x0139 }
            r8 = 120(0x78, float:1.68E-43)
            r7.append(r8)     // Catch:{ Exception -> 0x0139 }
            int r8 = r18.getHeight()     // Catch:{ Exception -> 0x0139 }
            r7.append(r8)     // Catch:{ Exception -> 0x0139 }
            java.lang.String r8 = ", time="
            r7.append(r8)     // Catch:{ Exception -> 0x0139 }
            r7.append(r9)     // Catch:{ Exception -> 0x0139 }
            java.lang.String r8 = " ms, faces="
            r7.append(r8)     // Catch:{ Exception -> 0x0139 }
            r7.append(r6)     // Catch:{ Exception -> 0x0139 }
            java.lang.String r6 = ", faceScore="
            r7.append(r6)     // Catch:{ Exception -> 0x0139 }
            r7.append(r0)     // Catch:{ Exception -> 0x0139 }
            java.lang.String r0 = ", result="
            r7.append(r0)     // Catch:{ Exception -> 0x0139 }
            java.lang.String r0 = com.sumsub.sns.core.common.h.a((java.lang.Object) r5)     // Catch:{ Exception -> 0x0139 }
            r7.append(r0)     // Catch:{ Exception -> 0x0139 }
            java.lang.String r13 = r7.toString()     // Catch:{ Exception -> 0x0139 }
            r14 = 0
            r15 = 4
            r16 = 0
            com.sumsub.ml.facedetector.b.a(r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x0139 }
            r3.invoke(r5)     // Catch:{ Exception -> 0x0139 }
            goto L_0x0149
        L_0x0139:
            r0 = move-exception
            com.sumsub.ml.facedetector.b r5 = com.sumsub.ml.facedetector.b.f32575a
            java.lang.String r6 = "TensorflowFaceDetector@processImage(), error"
            r5.a(r4, r6, r0)
            com.sumsub.sns.core.domain.g$a$a r4 = new com.sumsub.sns.core.domain.g$a$a
            r4.<init>(r2, r0)
            r3.invoke(r4)
        L_0x0149:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.h.a(android.graphics.Bitmap, android.graphics.RectF, kotlin.jvm.functions.Function1):void");
    }

    private final g.a a(RectF rectF, com.sumsub.ml.facedetector.models.c cVar, Bitmap bitmap, Size size) {
        if (cVar.c() < 0.3f) {
            return new g.a.c(bitmap);
        }
        if (rectF.contains(cVar.a())) {
            return new g.a.b(bitmap, size, cVar.a());
        }
        return new g.a.d(bitmap, cVar.a());
    }
}
