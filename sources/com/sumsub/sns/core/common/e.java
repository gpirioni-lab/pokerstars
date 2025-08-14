package com.sumsub.sns.core.common;

import android.graphics.Bitmap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/common/e;", "", "", "width", "height", "Landroid/graphics/Bitmap;", "a", "", "Landroid/graphics/Bitmap$Config;", "Landroid/graphics/Bitmap$Config;", "config", "b", "Landroid/graphics/Bitmap;", "bitmapBuffer", "<init>", "(Landroid/graphics/Bitmap$Config;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap.Config f33458a;

    /* renamed from: b  reason: collision with root package name */
    private Bitmap f33459b;

    public e(@NotNull Bitmap.Config config) {
        this.f33458a = config;
    }

    @NotNull
    public final synchronized Bitmap a(int i10, int i11) {
        Bitmap bitmap;
        bitmap = this.f33459b;
        if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() != i10 || bitmap.getHeight() != i11) {
            if (bitmap != null) {
                bitmap.recycle();
            }
            bitmap = Bitmap.createBitmap(i10, i11, this.f33458a);
        }
        this.f33459b = bitmap;
        return bitmap;
    }

    public final synchronized void a() {
        Bitmap bitmap = this.f33459b;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f33459b = null;
    }
}
