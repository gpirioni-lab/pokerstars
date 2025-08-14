package com.sumsub.sns.core.domain;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.media.FaceDetector;
import android.util.Size;
import com.sumsub.sns.core.common.e;
import com.sumsub.sns.core.domain.g;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b%\u0010&J\u001c\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J,\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u00060\tR\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u0006\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J,\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0012H\u0017R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010$\u001a\u00020\u001f8\u0016XD¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/sumsub/sns/core/domain/f;", "Lcom/sumsub/sns/core/domain/g;", "Landroid/graphics/Bitmap;", "imageBitmap", "Lkotlin/Pair;", "Landroid/media/FaceDetector;", "a", "Landroid/graphics/RectF;", "capturingBox", "Landroid/media/FaceDetector$Face;", "face", "image", "Landroid/util/Size;", "trackSize", "Lcom/sumsub/sns/core/domain/g$a;", "", "b", "capturingRect", "Lkotlin/Function1;", "onResult", "Landroid/media/FaceDetector;", "detector", "", "I", "detectorWidth", "c", "detectorHeight", "Lcom/sumsub/sns/core/common/e;", "d", "Lcom/sumsub/sns/core/common/e;", "bufferBitmap", "", "e", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "<init>", "()V", "f", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class f implements g {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f34523f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private FaceDetector f34524a;

    /* renamed from: b  reason: collision with root package name */
    private int f34525b;

    /* renamed from: c  reason: collision with root package name */
    private int f34526c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final e f34527d = new e(Bitmap.Config.RGB_565);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f34528e = "Native";

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/domain/f$a;", "", "", "MAX_FACES", "I", "", "SCORE_THRESHOLD", "F", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public void a() {
        d.a(d.f34519a, "NativeFaceDetector", "@start()", (Throwable) null, 4, (Object) null);
    }

    public void b() {
        d.a(d.f34519a, "NativeFaceDetector", "@stop()", (Throwable) null, 4, (Object) null);
        this.f34524a = null;
        this.f34525b = 0;
        this.f34526c = 0;
        this.f34527d.a();
    }

    @NotNull
    public String getName() {
        return this.f34528e;
    }

    private final Pair<Bitmap, FaceDetector> a(Bitmap bitmap) {
        d dVar = d.f34519a;
        d.a(dVar, "NativeFaceDetector", "@prepareDetector()", (Throwable) null, 4, (Object) null);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        d.a(dVar, "NativeFaceDetector", "@prepareDetector(), got bitmap of size " + width + 'x' + height, (Throwable) null, 4, (Object) null);
        FaceDetector faceDetector = this.f34524a;
        if (faceDetector != null && this.f34525b == width && this.f34526c == height) {
            d.a(dVar, "NativeFaceDetector", "@prepareDetector(), reuse old FaceDetector", (Throwable) null, 4, (Object) null);
        } else {
            d.a(dVar, "NativeFaceDetector", "@prepareDetector(), create FaceDetector", (Throwable) null, 4, (Object) null);
            this.f34525b = width;
            this.f34526c = height;
            faceDetector = new FaceDetector(width, height, 1);
        }
        this.f34524a = faceDetector;
        d.a(dVar, "NativeFaceDetector", "@prepareDetector(), making RGB565 copy of Bitmap", (Throwable) null, 4, (Object) null);
        Bitmap a10 = this.f34527d.a(width, height);
        new Canvas(a10).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        d.a(dVar, "NativeFaceDetector", "@prepareDetector(), RGB565 copy made", (Throwable) null, 4, (Object) null);
        return new Pair<>(a10, faceDetector);
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public void a(@NotNull Bitmap bitmap, @NotNull RectF rectF, @NotNull Function1<? super g.a, Unit> function1) {
        Object obj;
        try {
            d dVar = d.f34519a;
            d.a(dVar, "NativeFaceDetector", "@processImage(), got " + bitmap.getWidth() + 'x' + bitmap.getHeight() + " frame", (Throwable) null, 4, (Object) null);
            FaceDetector.Face[] faceArr = new FaceDetector.Face[1];
            Pair<Bitmap, FaceDetector> a10 = a(bitmap);
            d.a(dVar, "NativeFaceDetector", "@processImage(), detector prepared, trying to find faces", (Throwable) null, 4, (Object) null);
            a10.d().findFaces(a10.c(), faceArr);
            int size = m.C(faceArr).size();
            d.a(dVar, "NativeFaceDetector", "@processImage(), " + size + " found", (Throwable) null, 4, (Object) null);
            if (size == 0) {
                obj = new g.a.c(bitmap);
            } else if (size != 1) {
                obj = new g.a.e(bitmap);
            } else {
                int i10 = 0;
                while (i10 < 1) {
                    FaceDetector.Face face = faceArr[i10];
                    if (face != null) {
                        obj = a(rectF, face, bitmap, new Size(bitmap.getWidth(), bitmap.getHeight()));
                    } else {
                        i10++;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
        } catch (Exception e10) {
            d dVar2 = d.f34519a;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            dVar2.a("NativeFaceDetector", message, e10);
            obj = new g.a.c(bitmap);
        }
        function1.invoke(obj);
    }

    private final g.a a(RectF rectF, FaceDetector.Face face, Bitmap bitmap, Size size) {
        if (face.confidence() < 0.3f) {
            d dVar = d.f34519a;
            d.a(dVar, "NativeFaceDetector", "@processFace(), face confidence is too low (" + face.confidence() + ')', (Throwable) null, 4, (Object) null);
            return new g.a.c(bitmap);
        }
        PointF pointF = new PointF();
        face.getMidPoint(pointF);
        RectF rectF2 = new RectF(pointF.x - face.eyesDistance(), ((float) ((int) pointF.y)) - (face.eyesDistance() * 1.5f), ((float) ((int) pointF.x)) + face.eyesDistance(), ((float) ((int) pointF.y)) + (face.eyesDistance() * 1.5f));
        RectF rectF3 = new RectF((((float) size.getWidth()) - rectF2.right) / ((float) size.getWidth()), rectF2.top / ((float) size.getHeight()), (((float) size.getWidth()) - rectF2.left) / ((float) size.getWidth()), rectF2.bottom / ((float) size.getHeight()));
        if (rectF.contains(rectF3)) {
            d.a(d.f34519a, "NativeFaceDetector", "@processFace(), face is in capture box", (Throwable) null, 4, (Object) null);
            return new g.a.b(bitmap, size, rectF3);
        }
        d.a(d.f34519a, "NativeFaceDetector", "@processFace(), face is NOT in capture box", (Throwable) null, 4, (Object) null);
        return new g.a.d(bitmap, rectF3);
    }
}
