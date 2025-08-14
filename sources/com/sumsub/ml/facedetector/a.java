package com.sumsub.ml.facedetector;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Size;
import com.sumsub.ml.core.a;
import com.sumsub.ml.core.b;
import com.sumsub.ml.core.pipeline.c;
import com.sumsub.ml.facedetector.models.d;
import com.sumsub.ml.facedetector.models.e;
import com.sumsub.ml.facedetector.models.f;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.tensorflow.lite.InterpreterApi;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 82\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0007B\u0017\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b6\u00107J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0007\u0010\u000bJ\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\fH\u0014J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0014R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\t0\t8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\t0\t8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010-\u001a\u00020(8\u0014X\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u00103\u001a\u00020.8\u0014XD¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00069"}, d2 = {"Lcom/sumsub/ml/facedetector/a;", "Lcom/sumsub/ml/core/b;", "Landroid/graphics/Bitmap;", "Lcom/sumsub/ml/facedetector/models/e;", "Lorg/tensorflow/lite/InterpreterApi;", "interpreterApi", "", "a", "input", "", "", "(Landroid/graphics/Bitmap;)[Ljava/lang/Object;", "", "", "f", "", "executionTimeMs", "Lcom/sumsub/ml/facedetector/models/d;", "h", "Lcom/sumsub/ml/facedetector/models/d;", "options", "", "i", "[[[F", "regressionOutput", "j", "classificationOutput", "", "Lcom/sumsub/ml/facedetector/models/a;", "k", "Ljava/util/List;", "anchors", "Lcom/sumsub/ml/facedetector/models/f;", "l", "Lcom/sumsub/ml/facedetector/models/f;", "detectionsOption", "Lcom/sumsub/ml/facedetector/utils/b;", "m", "Lcom/sumsub/ml/facedetector/utils/b;", "tensorToFaces", "Lcom/sumsub/ml/core/a;", "n", "Lcom/sumsub/ml/core/a;", "e", "()Lcom/sumsub/ml/core/a;", "mlModel", "", "o", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "solutionName", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Lcom/sumsub/ml/facedetector/models/d;)V", "p", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a extends b<Bitmap, e> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final C0510a f32566p = new C0510a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final d f32567h;

    /* renamed from: i  reason: collision with root package name */
    private float[][][] f32568i;

    /* renamed from: j  reason: collision with root package name */
    private float[][][] f32569j;

    /* renamed from: k  reason: collision with root package name */
    private List<com.sumsub.ml.facedetector.models.a> f32570k;

    /* renamed from: l  reason: collision with root package name */
    private f f32571l;

    /* renamed from: m  reason: collision with root package name */
    private com.sumsub.ml.facedetector.utils.b f32572m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final com.sumsub.ml.core.a f32573n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final String f32574o = "Face detector";

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/sumsub/ml/facedetector/a$a;", "", "", "IMAGE_HEIGHT", "I", "IMAGE_WIDTH", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.ml.facedetector.a$a  reason: collision with other inner class name */
    private static final class C0510a {
        private C0510a() {
        }

        public /* synthetic */ C0510a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a(@NotNull Context context, @NotNull d dVar) {
        this.f32567h = dVar;
        this.f32573n = new a.C0503a(context, "face_detection_short_range.tflite");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public com.sumsub.ml.core.a e() {
        return this.f32573n;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Map<Integer, Object> f() {
        Pair[] pairArr = new Pair[2];
        float[][][] fArr = this.f32568i;
        float[][][] fArr2 = null;
        if (fArr == null) {
            fArr = null;
        }
        pairArr[0] = y.a(0, fArr);
        float[][][] fArr3 = this.f32569j;
        if (fArr3 != null) {
            fArr2 = fArr3;
        }
        pairArr[1] = y.a(1, fArr2);
        return n0.l(pairArr);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String g() {
        return this.f32574o;
    }

    /* access modifiers changed from: protected */
    public void a(@NotNull InterpreterApi interpreterApi) {
        int[] shape = interpreterApi.getOutputTensor(0).shape();
        int i10 = shape[0];
        float[][][] fArr = new float[i10][][];
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = shape[1];
            float[][] fArr2 = new float[i12][];
            for (int i13 = 0; i13 < i12; i13++) {
                fArr2[i13] = new float[shape[2]];
            }
            fArr[i11] = fArr2;
        }
        this.f32568i = fArr;
        int[] shape2 = interpreterApi.getOutputTensor(1).shape();
        int i14 = shape2[0];
        float[][][] fArr3 = new float[i14][][];
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = shape2[1];
            float[][] fArr4 = new float[i16][];
            for (int i17 = 0; i17 < i16; i17++) {
                fArr4[i17] = new float[shape2[2]];
            }
            fArr3[i15] = fArr4;
        }
        this.f32569j = fArr3;
        this.f32570k = com.sumsub.ml.facedetector.utils.a.f32621a.a(com.sumsub.ml.facedetector.models.b.f32580o.a());
        this.f32571l = f.f32605o.a((double) this.f32567h.b(), this.f32567h.a());
        this.f32572m = new com.sumsub.ml.facedetector.utils.b();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Object[] a(@NotNull Bitmap bitmap) {
        int max = Math.max(bitmap.getWidth(), bitmap.getHeight());
        return new Object[]{((com.sumsub.ml.core.buffer.a) new com.sumsub.ml.core.pipeline.core.a(new com.sumsub.ml.core.pipeline.b(max, max)).a(new c(128, 128, false, false)).a(new com.sumsub.ml.facedetector.pipeline.a()).a(bitmap)).a()};
    }

    /* access modifiers changed from: protected */
    @NotNull
    public e a(@NotNull Bitmap bitmap, long j10) {
        com.sumsub.ml.facedetector.utils.b bVar = this.f32572m;
        com.sumsub.ml.facedetector.utils.b bVar2 = bVar == null ? null : bVar;
        Size size = new Size(bitmap.getWidth(), bitmap.getHeight());
        f fVar = this.f32571l;
        f fVar2 = fVar == null ? null : fVar;
        float[][][] fArr = this.f32569j;
        float[][][] fArr2 = fArr == null ? null : fArr;
        float[][][] fArr3 = this.f32568i;
        float[][][] fArr4 = fArr3 == null ? null : fArr3;
        List<com.sumsub.ml.facedetector.models.a> list = this.f32570k;
        return new e(bVar2.a(size, fVar2, fArr2, fArr4, list == null ? null : list), j10);
    }
}
