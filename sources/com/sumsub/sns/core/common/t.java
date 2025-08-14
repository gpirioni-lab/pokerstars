package com.sumsub.sns.core.common;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import androidx.camera.core.v1;
import com.sumsub.log.b;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a$\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u001a\u001c\u0010\t\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007\u001a\u001c\u0010\u0005\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Landroidx/camera/core/v1;", "Lkotlin/Function2;", "", "Landroid/graphics/Bitmap;", "frameBufferProvider", "a", "degrees", "", "recycleOriginal", "b", "orientation", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class t {

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/graphics/Bitmap;", "a", "()Landroid/graphics/Bitmap;"}, k = 3, mv = {1, 7, 1})
    static final class a extends kotlin.jvm.internal.t implements Function0<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v1 f33526a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function2<Integer, Integer, Bitmap> f33527b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(v1 v1Var, Function2<? super Integer, ? super Integer, Bitmap> function2) {
            super(0);
            this.f33526a = v1Var;
            this.f33527b = function2;
        }

        @NotNull
        /* renamed from: a */
        public final Bitmap invoke() {
            int d10 = this.f33526a.m0()[0].d() / 4;
            try {
                Bitmap invoke = this.f33527b.invoke(Integer.valueOf(d10), Integer.valueOf(this.f33526a.getHeight()));
                ByteBuffer c10 = this.f33526a.m0()[0].c();
                c10.rewind();
                invoke.copyPixelsFromBuffer(c10);
                return t.b(invoke, this.f33526a.G0().c(), false);
            } catch (Throwable th2) {
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                b.b(aVar, "ImageExtensions", "Failed to copyPixelsFromBuffer. Reported width: " + this.f33526a.getWidth() + ", real width: " + d10, (Throwable) null, 4, (Object) null);
                throw th2;
            }
        }
    }

    @NotNull
    public static final Bitmap a(@NotNull v1 v1Var, @NotNull Function2<? super Integer, ? super Integer, Bitmap> function2) {
        a aVar = new a(v1Var, function2);
        try {
            return (Bitmap) aVar.invoke();
        } catch (OutOfMemoryError unused) {
            b.b(com.sumsub.log.a.f32454a, "ImageExtensions", "Caught OutOfMemoryError while converting ImageProxy to Bitmap", (Throwable) null, 4, (Object) null);
            q$a.f33523a.a();
            return (Bitmap) aVar.invoke();
        }
    }

    @NotNull
    public static final Bitmap b(@NotNull Bitmap bitmap, int i10, boolean z10) {
        if (i10 == 90) {
            return a(bitmap, 6, z10);
        }
        if (i10 == 180) {
            return a(bitmap, 3, z10);
        }
        if (i10 == 270) {
            return a(bitmap, 8, z10);
        }
        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, bitmap.isMutable());
        if (!z10) {
            return copy;
        }
        bitmap.recycle();
        return copy;
    }

    @NotNull
    public static final Bitmap a(@NotNull Bitmap bitmap, int i10, boolean z10) {
        Matrix matrix = new Matrix();
        switch (i10) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            if (z10) {
                bitmap.recycle();
            }
            return createBitmap;
        } catch (Exception e10) {
            com.sumsub.log.a.f32454a.e("ImageExtensions", "Rotate bitmap", e10);
            return bitmap;
        }
    }
}
