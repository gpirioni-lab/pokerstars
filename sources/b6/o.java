package b6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.b;
import java.security.MessageDigest;
import r5.l;
import u5.v;
import v5.d;

public class o implements l<Drawable> {

    /* renamed from: b  reason: collision with root package name */
    private final l<Bitmap> f8177b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f8178c;

    public o(l<Bitmap> lVar, boolean z10) {
        this.f8177b = lVar;
        this.f8178c = z10;
    }

    private v<Drawable> d(Context context, v<Bitmap> vVar) {
        return t.d(context.getResources(), vVar);
    }

    @NonNull
    public v<Drawable> a(@NonNull Context context, @NonNull v<Drawable> vVar, int i10, int i11) {
        d f10 = b.c(context).f();
        Drawable drawable = vVar.get();
        v<Bitmap> a10 = n.a(f10, drawable, i10, i11);
        if (a10 != null) {
            v<Bitmap> a11 = this.f8177b.a(context, a10, i10, i11);
            if (!a11.equals(a10)) {
                return d(context, a11);
            }
            a11.a();
            return vVar;
        } else if (!this.f8178c) {
            return vVar;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    public void b(@NonNull MessageDigest messageDigest) {
        this.f8177b.b(messageDigest);
    }

    public l<BitmapDrawable> c() {
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f8177b.equals(((o) obj).f8177b);
        }
        return false;
    }

    public int hashCode() {
        return this.f8177b.hashCode();
    }
}
