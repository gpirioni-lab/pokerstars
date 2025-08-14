package com.sumsub.ml.core.pipeline;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/sumsub/ml/core/pipeline/c;", "Lcom/sumsub/ml/core/pipeline/core/c;", "Landroid/graphics/Bitmap;", "input", "a", "", "I", "targetWidth", "b", "targetHeight", "", "c", "Z", "filter", "d", "keepAspectRatio", "<init>", "(IIZZ)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c extends com.sumsub.ml.core.pipeline.core.c<Bitmap, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final int f32559a;

    /* renamed from: b  reason: collision with root package name */
    private final int f32560b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f32561c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f32562d;

    public c(int i10, int i11, boolean z10, boolean z11) {
        this.f32559a = i10;
        this.f32560b = i11;
        this.f32561c = z10;
        this.f32562d = z11;
    }

    @NotNull
    /* renamed from: a */
    public Bitmap b(@NotNull Bitmap bitmap) {
        if (!this.f32562d) {
            return Bitmap.createScaledBitmap(bitmap, this.f32559a, this.f32560b, this.f32561c);
        }
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight()), new RectF(0.0f, 0.0f, (float) this.f32559a, (float) this.f32560b), Matrix.ScaleToFit.CENTER);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, this.f32561c);
    }
}
