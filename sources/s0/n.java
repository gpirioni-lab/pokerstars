package s0;

import a1.o;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.i;
import androidx.camera.core.impl.utils.k;
import androidx.camera.core.impl.utils.l;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.r1;
import androidx.camera.core.v1;
import com.google.auto.value.AutoValue;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;
import z0.b;

@RequiresApi
final class n implements a1.n<a, o<byte[]>> {

    @AutoValue
    static abstract class a {
        a() {
        }

        @NonNull
        static a c(@NonNull o<v1> oVar, int i10) {
            return new d(oVar, i10);
        }

        /* access modifiers changed from: package-private */
        public abstract int a();

        /* access modifiers changed from: package-private */
        public abstract o<v1> b();
    }

    n() {
    }

    private static byte[] b(@NonNull ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        byte[] bArr = new byte[position];
        byteBuffer.rewind();
        byteBuffer.get(bArr, 0, position);
        return bArr;
    }

    private static i c(@NonNull byte[] bArr) throws r1 {
        try {
            return i.k(new ByteArrayInputStream(bArr));
        } catch (IOException e10) {
            throw new r1(0, "Failed to extract Exif from YUV-generated JPEG", e10);
        }
    }

    private o<byte[]> d(@NonNull a aVar) {
        o<v1> b10 = aVar.b();
        byte[] i10 = b.i(b10.c());
        i d10 = b10.d();
        Objects.requireNonNull(d10);
        return o.l(i10, d10, 256, b10.h(), b10.b(), b10.f(), b10.g(), b10.a());
    }

    private o<byte[]> e(@NonNull a aVar) throws r1 {
        o<v1> b10 = aVar.b();
        v1 c10 = b10.c();
        Rect b11 = b10.b();
        YuvImage yuvImage = new YuvImage(b.q(c10), 17, c10.getWidth(), c10.getHeight(), (int[]) null);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(b11.width() * b11.height() * 2);
        yuvImage.compressToJpeg(b11, aVar.a(), new l(new v0.b(allocateDirect), k.b(c10, b10.f())));
        byte[] b12 = b(allocateDirect);
        return o.l(b12, c(b12), 256, new Size(b11.width(), b11.height()), new Rect(0, 0, b11.width(), b11.height()), b10.f(), r.p(b10.g(), b11), b10.a());
    }

    @NonNull
    /* renamed from: a */
    public o<byte[]> apply(@NonNull a aVar) throws r1 {
        o<byte[]> e10;
        try {
            int e11 = aVar.b().e();
            if (e11 == 35) {
                e10 = e(aVar);
            } else if (e11 == 256) {
                e10 = d(aVar);
            } else {
                throw new IllegalArgumentException("Unexpected format: " + e11);
            }
            return e10;
        } finally {
            aVar.b().c().close();
        }
    }
}
