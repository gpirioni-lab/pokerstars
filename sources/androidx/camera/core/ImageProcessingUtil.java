package androidx.camera.core;

import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.p1;
import androidx.core.util.i;
import java.nio.ByteBuffer;
import java.util.Locale;

@RequiresApi
public final class ImageProcessingUtil {

    /* renamed from: a  reason: collision with root package name */
    private static int f2114a;

    enum a {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static boolean c(@NonNull v1 v1Var) {
        if (!i(v1Var)) {
            e2.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        } else if (d(v1Var) != a.ERROR_CONVERSION) {
            return true;
        } else {
            e2.c("ImageProcessingUtil", "One pixel shift for YUV failure");
            return false;
        }
    }

    @NonNull
    private static a d(@NonNull v1 v1Var) {
        int width = v1Var.getWidth();
        int height = v1Var.getHeight();
        int d10 = v1Var.m0()[0].d();
        int d11 = v1Var.m0()[1].d();
        int d12 = v1Var.m0()[2].d();
        int e10 = v1Var.m0()[0].e();
        int e11 = v1Var.m0()[1].e();
        if (nativeShiftPixel(v1Var.m0()[0].c(), d10, v1Var.m0()[1].c(), d11, v1Var.m0()[2].c(), d12, e10, e11, width, height, e10, e11, e11) != 0) {
            return a.ERROR_CONVERSION;
        }
        return a.SUCCESS;
    }

    @Nullable
    public static v1 e(@NonNull p1 p1Var, @NonNull byte[] bArr) {
        boolean z10;
        if (p1Var.c() == 256) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.a(z10);
        i.g(bArr);
        Surface surface = p1Var.getSurface();
        i.g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            e2.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        v1 b10 = p1Var.b();
        if (b10 == null) {
            e2.c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return b10;
    }

    @Nullable
    public static v1 f(@NonNull v1 v1Var, @NonNull p1 p1Var, @Nullable ByteBuffer byteBuffer, int i10, boolean z10) {
        if (!i(v1Var)) {
            e2.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (!h(i10)) {
            e2.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        } else if (g(v1Var, p1Var.getSurface(), byteBuffer, i10, z10) == a.ERROR_CONVERSION) {
            e2.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        } else {
            if (Log.isLoggable("MH", 3)) {
                e2.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", new Object[]{Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Integer.valueOf(f2114a)}));
                f2114a++;
            }
            v1 b10 = p1Var.b();
            if (b10 == null) {
                e2.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
                return null;
            }
            d3 d3Var = new d3(b10);
            d3Var.a(new t1(b10, v1Var));
            return d3Var;
        }
    }

    @NonNull
    private static a g(@NonNull v1 v1Var, @NonNull Surface surface, @Nullable ByteBuffer byteBuffer, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int width = v1Var.getWidth();
        int height = v1Var.getHeight();
        int d10 = v1Var.m0()[0].d();
        int d11 = v1Var.m0()[1].d();
        int d12 = v1Var.m0()[2].d();
        int e10 = v1Var.m0()[0].e();
        int e11 = v1Var.m0()[1].e();
        if (z10) {
            i11 = e10;
        } else {
            i11 = 0;
        }
        if (z10) {
            i12 = e11;
        } else {
            i12 = 0;
        }
        if (z10) {
            i13 = e11;
        } else {
            i13 = 0;
        }
        if (nativeConvertAndroid420ToABGR(v1Var.m0()[0].c(), d10, v1Var.m0()[1].c(), d11, v1Var.m0()[2].c(), d12, e10, e11, surface, byteBuffer, width, height, i11, i12, i13, i10) != 0) {
            return a.ERROR_CONVERSION;
        }
        return a.SUCCESS;
    }

    private static boolean h(int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    private static boolean i(@NonNull v1 v1Var) {
        if (v1Var.getFormat() == 35 && v1Var.m0().length == 3) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void j(v1 v1Var, v1 v1Var2, v1 v1Var3) {
        if (v1Var != null && v1Var2 != null) {
            v1Var2.close();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void k(v1 v1Var, v1 v1Var2, v1 v1Var3) {
        if (v1Var != null && v1Var2 != null) {
            v1Var2.close();
        }
    }

    @Nullable
    public static v1 l(@NonNull v1 v1Var, @NonNull p1 p1Var, @NonNull ImageWriter imageWriter, @NonNull ByteBuffer byteBuffer, @NonNull ByteBuffer byteBuffer2, @NonNull ByteBuffer byteBuffer3, int i10) {
        a aVar;
        if (!i(v1Var)) {
            e2.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        } else if (!h(i10)) {
            e2.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        } else {
            a aVar2 = a.ERROR_CONVERSION;
            if (Build.VERSION.SDK_INT < 23 || i10 <= 0) {
                aVar = aVar2;
            } else {
                aVar = m(v1Var, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10);
            }
            if (aVar == aVar2) {
                e2.c("ImageProcessingUtil", "rotate YUV failure");
                return null;
            }
            v1 b10 = p1Var.b();
            if (b10 == null) {
                e2.c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
                return null;
            }
            d3 d3Var = new d3(b10);
            d3Var.a(new u1(b10, v1Var));
            return d3Var;
        }
    }

    @RequiresApi
    @Nullable
    private static a m(@NonNull v1 v1Var, @NonNull ImageWriter imageWriter, @NonNull ByteBuffer byteBuffer, @NonNull ByteBuffer byteBuffer2, @NonNull ByteBuffer byteBuffer3, int i10) {
        int width = v1Var.getWidth();
        int height = v1Var.getHeight();
        int d10 = v1Var.m0()[0].d();
        int d11 = v1Var.m0()[1].d();
        int d12 = v1Var.m0()[2].d();
        int e10 = v1Var.m0()[1].e();
        Image b10 = w0.a.b(imageWriter);
        if (b10 == null) {
            return a.ERROR_CONVERSION;
        }
        Image image = b10;
        Image image2 = image;
        if (nativeRotateYUV(v1Var.m0()[0].c(), d10, v1Var.m0()[1].c(), d11, v1Var.m0()[2].c(), d12, e10, b10.getPlanes()[0].getBuffer(), b10.getPlanes()[0].getRowStride(), b10.getPlanes()[0].getPixelStride(), b10.getPlanes()[1].getBuffer(), b10.getPlanes()[1].getRowStride(), b10.getPlanes()[1].getPixelStride(), b10.getPlanes()[2].getBuffer(), b10.getPlanes()[2].getRowStride(), image.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) != 0) {
            return a.ERROR_CONVERSION;
        }
        w0.a.e(imageWriter, image2);
        return a.SUCCESS;
    }

    private static native int nativeConvertAndroid420ToABGR(@NonNull ByteBuffer byteBuffer, int i10, @NonNull ByteBuffer byteBuffer2, int i11, @NonNull ByteBuffer byteBuffer3, int i12, int i13, int i14, @NonNull Surface surface, @Nullable ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeRotateYUV(@NonNull ByteBuffer byteBuffer, int i10, @NonNull ByteBuffer byteBuffer2, int i11, @NonNull ByteBuffer byteBuffer3, int i12, int i13, @NonNull ByteBuffer byteBuffer4, int i14, int i15, @NonNull ByteBuffer byteBuffer5, int i16, int i17, @NonNull ByteBuffer byteBuffer6, int i18, int i19, @NonNull ByteBuffer byteBuffer7, @NonNull ByteBuffer byteBuffer8, @NonNull ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(@NonNull ByteBuffer byteBuffer, int i10, @NonNull ByteBuffer byteBuffer2, int i11, @NonNull ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(@NonNull byte[] bArr, @NonNull Surface surface);
}
