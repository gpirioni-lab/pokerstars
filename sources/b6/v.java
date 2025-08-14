package b6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import d6.d;
import r5.h;
import r5.j;

public class v implements j<Uri, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final d f8196a;

    /* renamed from: b  reason: collision with root package name */
    private final v5.d f8197b;

    public v(d dVar, v5.d dVar2) {
        this.f8196a = dVar;
        this.f8197b = dVar2;
    }

    @Nullable
    /* renamed from: c */
    public u5.v<Bitmap> a(@NonNull Uri uri, int i10, int i11, @NonNull h hVar) {
        u5.v<Drawable> c10 = this.f8196a.a(uri, i10, i11, hVar);
        if (c10 == null) {
            return null;
        }
        return n.a(this.f8197b, c10.get(), i10, i11);
    }

    /* renamed from: d */
    public boolean b(@NonNull Uri uri, @NonNull h hVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
