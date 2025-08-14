package com.sumsub.ml.core.pipeline;

import android.graphics.Bitmap;
import com.sumsub.ml.core.pipeline.core.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/sumsub/ml/core/pipeline/a;", "Lcom/sumsub/ml/core/pipeline/core/c;", "Landroid/graphics/Bitmap;", "Lcom/sumsub/ml/core/pipeline/a$a;", "input", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a extends c<Bitmap, C0508a> {

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/sumsub/ml/core/pipeline/a$a;", "", "", "a", "I", "c", "()I", "width", "b", "height", "", "[I", "()[I", "pixels", "<init>", "(II[I)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.ml.core.pipeline.a$a  reason: collision with other inner class name */
    public static final class C0508a {

        /* renamed from: a  reason: collision with root package name */
        private final int f32554a;

        /* renamed from: b  reason: collision with root package name */
        private final int f32555b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final int[] f32556c;

        public C0508a(int i10, int i11, @NotNull int[] iArr) {
            this.f32554a = i10;
            this.f32555b = i11;
            this.f32556c = iArr;
        }

        public final int a() {
            return this.f32555b;
        }

        @NotNull
        public final int[] b() {
            return this.f32556c;
        }

        public final int c() {
            return this.f32554a;
        }
    }

    @NotNull
    /* renamed from: a */
    public C0508a b(@NotNull Bitmap bitmap) {
        int[] iArr = new int[(bitmap.getWidth() * bitmap.getHeight())];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        return new C0508a(bitmap.getWidth(), bitmap.getHeight(), iArr);
    }
}
