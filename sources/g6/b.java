package g6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b6.t;
import n6.j;
import r5.h;
import u5.v;

public class b implements e<Bitmap, BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final Resources f11525a;

    public b(@NonNull Resources resources) {
        this.f11525a = (Resources) j.d(resources);
    }

    @Nullable
    public v<BitmapDrawable> a(@NonNull v<Bitmap> vVar, @NonNull h hVar) {
        return t.d(this.f11525a, vVar);
    }
}
