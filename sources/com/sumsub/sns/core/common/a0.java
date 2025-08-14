package com.sumsub.sns.core.common;

import android.graphics.Bitmap;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetector;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import ln.o;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/core/common/a0;", "Lcom/sumsub/sns/core/common/l0;", "Landroid/graphics/Bitmap;", "bitmap", "", "a", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
final class a0 implements l0 {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.common.MLKitDocumentRotationDetector", f = "DocumentRotationUtils.kt", l = {75}, m = "detectRotation")
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f33417a;

        /* renamed from: b  reason: collision with root package name */
        Object f33418b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f33419c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ a0 f33420d;

        /* renamed from: e  reason: collision with root package name */
        int f33421e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(a0 a0Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f33420d = a0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33419c = obj;
            this.f33421e |= Integer.MIN_VALUE;
            return this.f33420d.a((Bitmap) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onCanceled"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b implements OnCanceledListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FaceDetector f33422a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o<Integer> f33423b;

        b(FaceDetector faceDetector, o<? super Integer> oVar) {
            this.f33422a = faceDetector;
            this.f33423b = oVar;
        }

        public final void onCanceled() {
            this.f33422a.close();
            this.f33423b.h(0, (Function1<? super Throwable, Unit>) null);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;", "onFailure"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class c implements OnFailureListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FaceDetector f33424a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o<Integer> f33425b;

        c(FaceDetector faceDetector, o<? super Integer> oVar) {
            this.f33424a = faceDetector;
            this.f33425b = oVar;
        }

        public final void onFailure(@NotNull Exception exc) {
            this.f33424a.close();
            o<Integer> oVar = this.f33425b;
            t.a aVar = t.f39789b;
            oVar.resumeWith(t.b(u.a(exc)));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcom/google/mlkit/vision/face/Face;", "kotlin.jvm.PlatformType", "", "faces", "", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
    static final class d<TResult> implements OnSuccessListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FaceDetector f33426a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o<Integer> f33427b;

        d(FaceDetector faceDetector, o<? super Integer> oVar) {
            this.f33426a = faceDetector;
            this.f33427b = oVar;
        }

        /* renamed from: a */
        public final void onSuccess(List<Face> list) {
            Face face = (Face) z.j0(list);
            this.f33426a.close();
            if (face == null) {
                this.f33427b.h(0, (Function1<? super Throwable, Unit>) null);
                this.f33426a.close();
                return;
            }
            this.f33427b.h(Integer.valueOf((int) face.getHeadEulerAngleZ()), (Function1<? super Throwable, Unit>) null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull android.graphics.Bitmap r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Integer> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.sumsub.sns.core.common.a0.a
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.sumsub.sns.core.common.a0$a r0 = (com.sumsub.sns.core.common.a0.a) r0
            int r1 = r0.f33421e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f33421e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.common.a0$a r0 = new com.sumsub.sns.core.common.a0$a
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f33419c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f33421e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r4) goto L_0x0032
            java.lang.Object r7 = r0.f33418b
            com.google.mlkit.vision.common.InputImage r7 = (com.google.mlkit.vision.common.InputImage) r7
            java.lang.Object r7 = r0.f33417a
            com.google.mlkit.vision.face.FaceDetector r7 = (com.google.mlkit.vision.face.FaceDetector) r7
            sk.u.b(r8)     // Catch:{ all -> 0x00a1 }
            goto L_0x009b
        L_0x0032:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003a:
            sk.u.b(r8)
            com.google.mlkit.vision.face.FaceDetectorOptions$Builder r8 = new com.google.mlkit.vision.face.FaceDetectorOptions$Builder     // Catch:{ all -> 0x00a1 }
            r8.<init>()     // Catch:{ all -> 0x00a1 }
            r2 = 2
            com.google.mlkit.vision.face.FaceDetectorOptions$Builder r8 = r8.setPerformanceMode(r2)     // Catch:{ all -> 0x00a1 }
            com.google.mlkit.vision.face.FaceDetectorOptions$Builder r8 = r8.setLandmarkMode(r2)     // Catch:{ all -> 0x00a1 }
            com.google.mlkit.vision.face.FaceDetectorOptions$Builder r8 = r8.setClassificationMode(r2)     // Catch:{ all -> 0x00a1 }
            com.google.mlkit.vision.face.FaceDetectorOptions r8 = r8.build()     // Catch:{ all -> 0x00a1 }
            com.google.mlkit.vision.face.FaceDetector r8 = com.google.mlkit.vision.face.FaceDetection.getClient(r8)     // Catch:{ all -> 0x00a1 }
            com.google.mlkit.vision.common.InputImage r7 = com.google.mlkit.vision.common.InputImage.fromBitmap(r7, r3)     // Catch:{ all -> 0x00a1 }
            r0.f33417a = r8     // Catch:{ all -> 0x00a1 }
            r0.f33418b = r7     // Catch:{ all -> 0x00a1 }
            r0.f33421e = r4     // Catch:{ all -> 0x00a1 }
            ln.p r2 = new ln.p     // Catch:{ all -> 0x00a1 }
            kotlin.coroutines.d r5 = vk.c.d(r0)     // Catch:{ all -> 0x00a1 }
            r2.<init>(r5, r4)     // Catch:{ all -> 0x00a1 }
            r2.C()     // Catch:{ all -> 0x00a1 }
            com.google.android.gms.tasks.Task r7 = r8.process(r7)     // Catch:{ all -> 0x00a1 }
            com.sumsub.sns.core.common.a0$b r4 = new com.sumsub.sns.core.common.a0$b     // Catch:{ all -> 0x00a1 }
            r4.<init>(r8, r2)     // Catch:{ all -> 0x00a1 }
            com.google.android.gms.tasks.Task r7 = r7.addOnCanceledListener(r4)     // Catch:{ all -> 0x00a1 }
            com.sumsub.sns.core.common.a0$c r4 = new com.sumsub.sns.core.common.a0$c     // Catch:{ all -> 0x00a1 }
            r4.<init>(r8, r2)     // Catch:{ all -> 0x00a1 }
            com.google.android.gms.tasks.Task r7 = r7.addOnFailureListener(r4)     // Catch:{ all -> 0x00a1 }
            com.sumsub.sns.core.common.a0$d r4 = new com.sumsub.sns.core.common.a0$d     // Catch:{ all -> 0x00a1 }
            r4.<init>(r8, r2)     // Catch:{ all -> 0x00a1 }
            r7.addOnSuccessListener(r4)     // Catch:{ all -> 0x00a1 }
            java.lang.Object r8 = r2.z()     // Catch:{ all -> 0x00a1 }
            java.lang.Object r7 = vk.d.f()     // Catch:{ all -> 0x00a1 }
            if (r8 != r7) goto L_0x0098
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch:{ all -> 0x00a1 }
        L_0x0098:
            if (r8 != r1) goto L_0x009b
            return r1
        L_0x009b:
            java.lang.Number r8 = (java.lang.Number) r8     // Catch:{ all -> 0x00a1 }
            int r3 = r8.intValue()     // Catch:{ all -> 0x00a1 }
        L_0x00a1:
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.b.c(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.a0.a(android.graphics.Bitmap, kotlin.coroutines.d):java.lang.Object");
    }
}
