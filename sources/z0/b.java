package z0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.v1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

@RequiresApi
public final class b {

    public static final class a extends Exception {

        /* renamed from: a  reason: collision with root package name */
        private C0228a f16350a;

        /* renamed from: z0.b$a$a  reason: collision with other inner class name */
        public enum C0228a {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        a(@NonNull String str, @NonNull C0228a aVar) {
            super(str);
            this.f16350a = aVar;
        }

        @NonNull
        public C0228a a() {
            return this.f16350a;
        }
    }

    @Nullable
    public static Rect a(@NonNull Size size, @NonNull Rational rational) {
        int i10;
        if (!f(rational)) {
            e2.l("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f10 = (float) width;
        float f11 = (float) height;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i11 = 0;
        if (rational.floatValue() > f10 / f11) {
            int round = Math.round((f10 / ((float) numerator)) * ((float) denominator));
            int i12 = round;
            i10 = (height - round) / 2;
            height = i12;
        } else {
            int round2 = Math.round((f11 / ((float) denominator)) * ((float) numerator));
            i11 = (width - round2) / 2;
            width = round2;
            i10 = 0;
        }
        return new Rect(i11, i10, width + i11, height + i10);
    }

    @NonNull
    public static Rect b(@NonNull Rect rect, int i10, @NonNull Size size, int i11) {
        Matrix matrix = new Matrix();
        matrix.setRotate((float) (i11 - i10));
        float[] o10 = o(size);
        matrix.mapPoints(o10);
        matrix.postTranslate(-k(o10[0], o10[2], o10[4], o10[6]), -k(o10[1], o10[3], o10[5], o10[7]));
        matrix.invert(matrix);
        RectF rectF = new RectF();
        matrix.mapRect(rectF, new RectF(rect));
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @NonNull
    private static byte[] c(@NonNull byte[] bArr, @NonNull Rect rect, int i10) throws a {
        try {
            BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false);
            Bitmap decodeRegion = newInstance.decodeRegion(rect, new BitmapFactory.Options());
            newInstance.recycle();
            if (decodeRegion != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (decodeRegion.compress(Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream)) {
                    decodeRegion.recycle();
                    return byteArrayOutputStream.toByteArray();
                }
                throw new a("Encode bitmap failed.", a.C0228a.ENCODE_FAILED);
            }
            throw new a("Decode byte array failed.", a.C0228a.DECODE_FAILED);
        } catch (IllegalArgumentException e10) {
            throw new a("Decode byte array failed with illegal argument." + e10, a.C0228a.DECODE_FAILED);
        } catch (IOException unused) {
            throw new a("Decode byte array failed.", a.C0228a.DECODE_FAILED);
        }
    }

    @NonNull
    public static Rational d(int i10, @NonNull Rational rational) {
        if (i10 == 90 || i10 == 270) {
            return e(rational);
        }
        return new Rational(rational.getNumerator(), rational.getDenominator());
    }

    private static Rational e(@Nullable Rational rational) {
        if (rational == null) {
            return rational;
        }
        return new Rational(rational.getDenominator(), rational.getNumerator());
    }

    public static boolean f(@Nullable Rational rational) {
        return rational != null && rational.floatValue() > 0.0f && !rational.isNaN();
    }

    public static boolean g(@NonNull Size size, @Nullable Rational rational) {
        if (rational == null || rational.floatValue() <= 0.0f || !h(size, rational) || rational.isNaN()) {
            return false;
        }
        return true;
    }

    private static boolean h(@NonNull Size size, @NonNull Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        float numerator = (float) rational.getNumerator();
        float denominator = (float) rational.getDenominator();
        if (height == Math.round((((float) width) / numerator) * denominator) && width == Math.round((((float) height) / denominator) * numerator)) {
            return false;
        }
        return true;
    }

    @NonNull
    public static byte[] i(@NonNull v1 v1Var) {
        if (v1Var.getFormat() == 256) {
            ByteBuffer c10 = v1Var.m0()[0].c();
            byte[] bArr = new byte[c10.capacity()];
            c10.rewind();
            c10.get(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + v1Var.getFormat());
    }

    @NonNull
    public static byte[] j(@NonNull v1 v1Var, @NonNull Rect rect, int i10) throws a {
        if (v1Var.getFormat() == 256) {
            return c(i(v1Var), rect, i10);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + v1Var.getFormat());
    }

    public static float k(float f10, float f11, float f12, float f13) {
        return Math.min(Math.min(f10, f11), Math.min(f12, f13));
    }

    private static byte[] l(@NonNull byte[] bArr, int i10, int i11, @Nullable Rect rect, int i12) throws a {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        YuvImage yuvImage = new YuvImage(bArr, 17, i10, i11, (int[]) null);
        if (rect == null) {
            rect = new Rect(0, 0, i10, i11);
        }
        if (yuvImage.compressToJpeg(rect, i12, byteArrayOutputStream)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new a("YuvImage failed to encode jpeg.", a.C0228a.ENCODE_FAILED);
    }

    public static boolean m(int i10, int i11, int i12, int i13) {
        return (i10 == i12 && i11 == i13) ? false : true;
    }

    public static boolean n(@NonNull v1 v1Var) {
        return m(v1Var.getWidth(), v1Var.getHeight(), v1Var.t0().width(), v1Var.t0().height());
    }

    @NonNull
    public static float[] o(@NonNull Size size) {
        return new float[]{0.0f, 0.0f, (float) size.getWidth(), 0.0f, (float) size.getWidth(), (float) size.getHeight(), 0.0f, (float) size.getHeight()};
    }

    @NonNull
    public static byte[] p(@NonNull v1 v1Var, @Nullable Rect rect, int i10) throws a {
        if (v1Var.getFormat() == 35) {
            return l(q(v1Var), v1Var.getWidth(), v1Var.getHeight(), rect, i10);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + v1Var.getFormat());
    }

    @NonNull
    public static byte[] q(@NonNull v1 v1Var) {
        v1.a aVar = v1Var.m0()[0];
        v1.a aVar2 = v1Var.m0()[1];
        v1.a aVar3 = v1Var.m0()[2];
        ByteBuffer c10 = aVar.c();
        ByteBuffer c11 = aVar2.c();
        ByteBuffer c12 = aVar3.c();
        c10.rewind();
        c11.rewind();
        c12.rewind();
        int remaining = c10.remaining();
        byte[] bArr = new byte[(((v1Var.getWidth() * v1Var.getHeight()) / 2) + remaining)];
        int i10 = 0;
        for (int i11 = 0; i11 < v1Var.getHeight(); i11++) {
            c10.get(bArr, i10, v1Var.getWidth());
            i10 += v1Var.getWidth();
            c10.position(Math.min(remaining, (c10.position() - v1Var.getWidth()) + aVar.d()));
        }
        int height = v1Var.getHeight() / 2;
        int width = v1Var.getWidth() / 2;
        int d10 = aVar3.d();
        int d11 = aVar2.d();
        int e10 = aVar3.e();
        int e11 = aVar2.e();
        byte[] bArr2 = new byte[d10];
        byte[] bArr3 = new byte[d11];
        for (int i12 = 0; i12 < height; i12++) {
            c12.get(bArr2, 0, Math.min(d10, c12.remaining()));
            c11.get(bArr3, 0, Math.min(d11, c11.remaining()));
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < width; i15++) {
                int i16 = i10 + 1;
                bArr[i10] = bArr2[i13];
                i10 = i16 + 1;
                bArr[i16] = bArr3[i14];
                i13 += e10;
                i14 += e11;
            }
        }
        return bArr;
    }
}
