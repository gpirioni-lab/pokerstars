package s0;

import a1.n;
import a1.o;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.i;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.impl.w;
import androidx.camera.core.r1;
import androidx.camera.core.v1;
import java.io.IOException;
import s0.a0;
import v0.c;

@RequiresApi
final class u implements n<a0.b, o<v1>> {
    u() {
    }

    @NonNull
    private static Matrix b(int i10, @NonNull Size size, int i11) {
        Size size2;
        int i12 = i10 - i11;
        if (r.f(r.q(i12))) {
            size2 = new Size(size.getHeight(), size.getWidth());
        } else {
            size2 = size;
        }
        return r.c(new RectF(0.0f, 0.0f, (float) size2.getWidth(), (float) size2.getHeight()), new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight()), i12);
    }

    @NonNull
    private static Rect c(@NonNull Rect rect, @NonNull Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @NonNull
    private static Matrix d(@NonNull Matrix matrix, @NonNull Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    private static boolean e(@NonNull i iVar, @NonNull v1 v1Var) {
        return iVar.u() == v1Var.getWidth() && iVar.p() == v1Var.getHeight();
    }

    @NonNull
    /* renamed from: a */
    public o<v1> apply(@NonNull a0.b bVar) throws r1 {
        i iVar;
        Matrix matrix;
        int i10;
        v1 a10 = bVar.a();
        b0 b10 = bVar.b();
        if (a10.getFormat() == 256) {
            try {
                iVar = i.j(a10);
                a10.m0()[0].c().rewind();
            } catch (IOException e10) {
                throw new r1(1, "Failed to extract EXIF data.", e10);
            }
        } else {
            iVar = null;
        }
        w e11 = ((c) a10.G0()).e();
        Rect a11 = b10.a();
        Matrix e12 = b10.e();
        int d10 = b10.d();
        if (p.f14668g.b(a10)) {
            androidx.core.util.i.h(iVar, "The image must have JPEG exif.");
            androidx.core.util.i.j(e(iVar, a10), "Exif size does not match image size.");
            Matrix b11 = b(b10.d(), new Size(iVar.u(), iVar.p()), iVar.s());
            Rect c10 = c(b10.a(), b11);
            matrix = d(b10.e(), b11);
            Rect rect = c10;
            i10 = iVar.s();
            a11 = rect;
        } else {
            int i11 = d10;
            matrix = e12;
            i10 = i11;
        }
        return o.k(a10, iVar, a11, i10, matrix, e11);
    }
}
