package b6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import n6.j;
import n6.k;
import u5.r;
import u5.v;
import v5.d;

public class e implements v<Bitmap>, r {

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap f8142a;

    /* renamed from: b  reason: collision with root package name */
    private final d f8143b;

    public e(@NonNull Bitmap bitmap, @NonNull d dVar) {
        this.f8142a = (Bitmap) j.e(bitmap, "Bitmap must not be null");
        this.f8143b = (d) j.e(dVar, "BitmapPool must not be null");
    }

    @Nullable
    public static e d(@Nullable Bitmap bitmap, @NonNull d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, dVar);
    }

    public void a() {
        this.f8143b.b(this.f8142a);
    }

    @NonNull
    public Class<Bitmap> b() {
        return Bitmap.class;
    }

    @NonNull
    /* renamed from: c */
    public Bitmap get() {
        return this.f8142a;
    }

    public int getSize() {
        return k.g(this.f8142a);
    }

    public void initialize() {
        this.f8142a.prepareToDraw();
    }
}
