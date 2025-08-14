package a1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.i;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.impl.w;
import androidx.camera.core.v1;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class o<T> {
    @NonNull
    public static o<Bitmap> j(@NonNull Bitmap bitmap, @NonNull i iVar, @NonNull Rect rect, int i10, @NonNull Matrix matrix, @NonNull w wVar) {
        return new b(bitmap, iVar, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i10, matrix, wVar);
    }

    @NonNull
    public static o<v1> k(@NonNull v1 v1Var, @Nullable i iVar, @NonNull Rect rect, int i10, @NonNull Matrix matrix, @NonNull w wVar) {
        if (v1Var.getFormat() == 256) {
            androidx.core.util.i.h(iVar, "JPEG image must have Exif.");
        }
        return new b(v1Var, iVar, v1Var.getFormat(), new Size(v1Var.getWidth(), v1Var.getHeight()), rect, i10, matrix, wVar);
    }

    @NonNull
    public static o<byte[]> l(@NonNull byte[] bArr, @NonNull i iVar, int i10, @NonNull Size size, @NonNull Rect rect, int i11, @NonNull Matrix matrix, @NonNull w wVar) {
        return new b(bArr, iVar, i10, size, rect, i11, matrix, wVar);
    }

    @NonNull
    public abstract w a();

    @NonNull
    public abstract Rect b();

    @NonNull
    public abstract T c();

    @Nullable
    public abstract i d();

    public abstract int e();

    public abstract int f();

    @NonNull
    public abstract Matrix g();

    @NonNull
    public abstract Size h();

    public boolean i() {
        return r.e(b(), h());
    }
}
