package d6;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import f6.c;
import n6.j;
import u5.r;
import u5.v;

public abstract class b<T extends Drawable> implements v<T>, r {

    /* renamed from: a  reason: collision with root package name */
    protected final T f10977a;

    public b(T t10) {
        this.f10977a = (Drawable) j.d(t10);
    }

    @NonNull
    /* renamed from: c */
    public final T get() {
        Drawable.ConstantState constantState = this.f10977a.getConstantState();
        if (constantState == null) {
            return this.f10977a;
        }
        return constantState.newDrawable();
    }

    public void initialize() {
        T t10 = this.f10977a;
        if (t10 instanceof BitmapDrawable) {
            ((BitmapDrawable) t10).getBitmap().prepareToDraw();
        } else if (t10 instanceof c) {
            ((c) t10).e().prepareToDraw();
        }
    }
}
