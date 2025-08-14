package b6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import java.io.File;
import r5.c;
import r5.h;
import r5.k;
import u5.v;
import v5.d;

public class b implements k<BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final d f8136a;

    /* renamed from: b  reason: collision with root package name */
    private final k<Bitmap> f8137b;

    public b(d dVar, k<Bitmap> kVar) {
        this.f8136a = dVar;
        this.f8137b = kVar;
    }

    @NonNull
    public c b(@NonNull h hVar) {
        return this.f8137b.b(hVar);
    }

    /* renamed from: c */
    public boolean a(@NonNull v<BitmapDrawable> vVar, @NonNull File file, @NonNull h hVar) {
        return this.f8137b.a(new e(vVar.get().getBitmap(), this.f8136a), file, hVar);
    }
}
