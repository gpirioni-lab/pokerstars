package com.sumsub.ml.facedetector.pipeline;

import android.graphics.Bitmap;
import com.sumsub.ml.core.pipeline.core.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00052\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/sumsub/ml/facedetector/pipeline/a;", "Lcom/sumsub/ml/core/pipeline/core/c;", "Landroid/graphics/Bitmap;", "Lcom/sumsub/ml/core/buffer/a;", "input", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a extends c<Bitmap, com.sumsub.ml.core.buffer.a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0512a f32620a = new C0512a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/sumsub/ml/facedetector/pipeline/a$a;", "", "", "IMAGE_MEAN", "F", "IMAGE_STD", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.ml.facedetector.pipeline.a$a  reason: collision with other inner class name */
    public static final class C0512a {
        private C0512a() {
        }

        public /* synthetic */ C0512a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    /* renamed from: a */
    public com.sumsub.ml.core.buffer.a b(@NotNull Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i10 = width * height;
        int[] iArr = new int[i10];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        float[] fArr = new float[(i10 * 3)];
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = iArr[i11];
            int i14 = i12 + 1;
            fArr[i12] = (((float) ((i13 >> 16) & 255)) - 127.5f) / 127.5f;
            int i15 = i14 + 1;
            fArr[i14] = (((float) ((i13 >> 8) & 255)) - 127.5f) / 127.5f;
            fArr[i15] = (((float) (i13 & 255)) - 127.5f) / 127.5f;
            i11++;
            i12 = i15 + 1;
        }
        return new com.sumsub.ml.core.buffer.a(fArr, new int[]{height, width, 3});
    }
}
