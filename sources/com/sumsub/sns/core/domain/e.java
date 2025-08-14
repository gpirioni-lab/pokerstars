package com.sumsub.sns.core.domain;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.google.mlkit.vision.face.FaceDetectorOptions;
import com.sumsub.sns.core.domain.g;
import java.util.List;
import jh.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J,\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u0010H\u0017R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00158\u0016XD¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/core/domain/e;", "Lcom/sumsub/sns/core/domain/g;", "Landroid/graphics/RectF;", "capturingBox", "Lcom/google/mlkit/vision/face/Face;", "face", "Landroid/graphics/Bitmap;", "image", "Landroid/util/Size;", "trackSize", "Lcom/sumsub/sns/core/domain/g$a;", "a", "", "b", "imageBitmap", "capturingRect", "Lkotlin/Function1;", "onResult", "Lcom/google/mlkit/vision/face/FaceDetector;", "Lcom/google/mlkit/vision/face/FaceDetector;", "detector", "", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "<init>", "()V", "c", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class e implements g {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final a f34520c = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private FaceDetector f34521a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f34522b = "MLKit";

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/domain/e$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public void a() {
        d dVar = d.f34519a;
        d.a(dVar, "MLKitFaceDetector", "@start()", (Throwable) null, 4, (Object) null);
        b();
        this.f34521a = FaceDetection.getClient(new FaceDetectorOptions.Builder().setPerformanceMode(1).setLandmarkMode(1).setClassificationMode(1).setMinFaceSize(0.4f).build());
        d.a(dVar, "MLKitFaceDetector", "@start(), started", (Throwable) null, 4, (Object) null);
    }

    public void b() {
        d dVar = d.f34519a;
        d.a(dVar, "MLKitFaceDetector", "@stop()", (Throwable) null, 4, (Object) null);
        FaceDetector faceDetector = this.f34521a;
        if (faceDetector != null) {
            faceDetector.close();
        }
        this.f34521a = null;
        d.a(dVar, "MLKitFaceDetector", "@stop(), stopped", (Throwable) null, 4, (Object) null);
    }

    @NotNull
    public String getName() {
        return this.f34522b;
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public void a(@NotNull Bitmap bitmap, @NotNull RectF rectF, @NotNull Function1<? super g.a, Unit> function1) {
        Task process;
        Task addOnSuccessListener;
        d dVar = d.f34519a;
        d.a(dVar, "MLKitFaceDetector", "@processImage()", (Throwable) null, 4, (Object) null);
        if (this.f34521a == null) {
            d.a(dVar, "MLKitFaceDetector", "@processImage(), detector is null", (Throwable) null, 4, (Object) null);
            function1.invoke(new g.a.c(bitmap));
            return;
        }
        d.a(dVar, "MLKitFaceDetector", "@processImage(), creating InputImage from Bitmap", (Throwable) null, 4, (Object) null);
        InputImage fromBitmap = InputImage.fromBitmap(bitmap, 0);
        d dVar2 = dVar;
        d.a(dVar2, "MLKitFaceDetector", "@processImage(), InputImage created", (Throwable) null, 4, (Object) null);
        d.a(dVar2, "MLKitFaceDetector", "@processImage(), starting analyzing frame", (Throwable) null, 4, (Object) null);
        FaceDetector faceDetector = this.f34521a;
        if (faceDetector != null && (process = faceDetector.process(fromBitmap)) != null && (addOnSuccessListener = process.addOnSuccessListener(new jh.a(function1, bitmap, this, rectF))) != null) {
            addOnSuccessListener.addOnFailureListener(new b(function1, bitmap));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(Function1 function1, Bitmap bitmap, e eVar, RectF rectF, List list) {
        Object obj;
        d dVar = d.f34519a;
        d.a(dVar, "MLKitFaceDetector", "@processImage(), success", (Throwable) null, 4, (Object) null);
        if (list.isEmpty()) {
            d.a(dVar, "MLKitFaceDetector", "@processImage(), no faces found", (Throwable) null, 4, (Object) null);
            obj = new g.a.c(bitmap);
        } else if (list.size() > 1) {
            d.a(dVar, "MLKitFaceDetector", "@processImage(), more than 1 faces found", (Throwable) null, 4, (Object) null);
            obj = new g.a.e(bitmap);
        } else {
            obj = eVar.a(rectF, (Face) z.h0(list), bitmap, new Size(bitmap.getWidth(), bitmap.getHeight()));
        }
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void a(Function1 function1, Bitmap bitmap, Exception exc) {
        d.f34519a.a("MLKitFaceDetector", "@processImage(), failed to analyze", exc);
        function1.invoke(new g.a.C0580a(bitmap, exc));
    }

    private final g.a a(RectF rectF, Face face, Bitmap bitmap, Size size) {
        d dVar = d.f34519a;
        d.a(dVar, "MLKitFaceDetector", "@processFace(), got " + bitmap.getWidth() + 'x' + bitmap.getHeight() + " frame", (Throwable) null, 4, (Object) null);
        Rect boundingBox = face.getBoundingBox();
        RectF rectF2 = new RectF((((float) size.getWidth()) - ((float) boundingBox.right)) / ((float) size.getWidth()), ((float) boundingBox.top) / ((float) size.getHeight()), (((float) size.getWidth()) - ((float) boundingBox.left)) / ((float) size.getWidth()), ((float) boundingBox.bottom) / ((float) size.getHeight()));
        if (rectF.contains(rectF2)) {
            d.a(dVar, "MLKitFaceDetector", "@processFace(), face is in capture box", (Throwable) null, 4, (Object) null);
            return new g.a.b(bitmap, size, rectF2);
        }
        d.a(dVar, "MLKitFaceDetector", "@processFace(), face is NOT in capture box", (Throwable) null, 4, (Object) null);
        return new g.a.d(bitmap, rectF2);
    }
}
