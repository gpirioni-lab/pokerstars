package k6;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import l6.b;

public abstract class e<Z> extends i<ImageView, Z> implements b.a {
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Animatable f11870h;

    public e(ImageView imageView) {
        super(imageView);
    }

    private void l(@Nullable Z z10) {
        if (z10 instanceof Animatable) {
            Animatable animatable = (Animatable) z10;
            this.f11870h = animatable;
            animatable.start();
            return;
        }
        this.f11870h = null;
    }

    private void o(@Nullable Z z10) {
        n(z10);
        l(z10);
    }

    public void a(@Nullable Drawable drawable) {
        super.a(drawable);
        o((Object) null);
        m(drawable);
    }

    public void b(@NonNull Z z10, @Nullable b<? super Z> bVar) {
        if (bVar == null || !bVar.a(z10, this)) {
            o(z10);
        } else {
            l(z10);
        }
    }

    public void c(@Nullable Drawable drawable) {
        super.c(drawable);
        Animatable animatable = this.f11870h;
        if (animatable != null) {
            animatable.stop();
        }
        o((Object) null);
        m(drawable);
    }

    public void f(@Nullable Drawable drawable) {
        super.f(drawable);
        o((Object) null);
        m(drawable);
    }

    public void m(Drawable drawable) {
        ((ImageView) this.f11873a).setImageDrawable(drawable);
    }

    /* access modifiers changed from: protected */
    public abstract void n(@Nullable Z z10);

    public void onStart() {
        Animatable animatable = this.f11870h;
        if (animatable != null) {
            animatable.start();
        }
    }

    public void onStop() {
        Animatable animatable = this.f11870h;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
