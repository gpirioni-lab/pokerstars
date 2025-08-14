package b6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import n6.j;
import u5.r;
import u5.v;

public final class t implements v<BitmapDrawable>, r {

    /* renamed from: a  reason: collision with root package name */
    private final Resources f8188a;

    /* renamed from: b  reason: collision with root package name */
    private final v<Bitmap> f8189b;

    private t(@NonNull Resources resources, @NonNull v<Bitmap> vVar) {
        this.f8188a = (Resources) j.d(resources);
        this.f8189b = (v) j.d(vVar);
    }

    @Nullable
    public static v<BitmapDrawable> d(@NonNull Resources resources, @Nullable v<Bitmap> vVar) {
        if (vVar == null) {
            return null;
        }
        return new t(resources, vVar);
    }

    public void a() {
        this.f8189b.a();
    }

    @NonNull
    public Class<BitmapDrawable> b() {
        return BitmapDrawable.class;
    }

    @NonNull
    /* renamed from: c */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f8188a, this.f8189b.get());
    }

    public int getSize() {
        return this.f8189b.getSize();
    }

    public void initialize() {
        v<Bitmap> vVar = this.f8189b;
        if (vVar instanceof r) {
            ((r) vVar).initialize();
        }
    }
}
