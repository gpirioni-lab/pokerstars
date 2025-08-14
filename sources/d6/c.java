package d6;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import u5.v;

final class c extends b<Drawable> {
    private c(Drawable drawable) {
        super(drawable);
    }

    @Nullable
    static v<Drawable> d(@Nullable Drawable drawable) {
        if (drawable != null) {
            return new c(drawable);
        }
        return null;
    }

    public void a() {
    }

    @NonNull
    public Class<Drawable> b() {
        return this.f10977a.getClass();
    }

    public int getSize() {
        return Math.max(1, this.f10977a.getIntrinsicWidth() * this.f10977a.getIntrinsicHeight() * 4);
    }
}
