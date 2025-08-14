package g6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b6.e;
import r5.h;
import u5.v;
import v5.d;

public final class c implements e<Drawable, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final d f11526a;

    /* renamed from: b  reason: collision with root package name */
    private final e<Bitmap, byte[]> f11527b;

    /* renamed from: c  reason: collision with root package name */
    private final e<f6.c, byte[]> f11528c;

    public c(@NonNull d dVar, @NonNull e<Bitmap, byte[]> eVar, @NonNull e<f6.c, byte[]> eVar2) {
        this.f11526a = dVar;
        this.f11527b = eVar;
        this.f11528c = eVar2;
    }

    @NonNull
    private static v<f6.c> b(@NonNull v<Drawable> vVar) {
        return vVar;
    }

    @Nullable
    public v<byte[]> a(@NonNull v<Drawable> vVar, @NonNull h hVar) {
        Drawable drawable = vVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f11527b.a(e.d(((BitmapDrawable) drawable).getBitmap(), this.f11526a), hVar);
        }
        if (drawable instanceof f6.c) {
            return this.f11528c.a(b(vVar), hVar);
        }
        return null;
    }
}
