package coil.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.lifecycle.f;
import androidx.lifecycle.g;
import androidx.lifecycle.v;
import h4.a;
import j4.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0012\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010\u0014\u001a\u00020\u0007H\u0014J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016R\u0016\u0010\u001e\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u001a\u0010\"\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcoil/target/ImageViewTarget;", "Lh4/a;", "Landroid/widget/ImageView;", "Lj4/c;", "Landroidx/lifecycle/g;", "Landroid/graphics/drawable/Drawable;", "placeholder", "", "b", "error", "c", "result", "a", "d", "Landroidx/lifecycle/v;", "owner", "onStart", "onStop", "drawable", "f", "g", "", "other", "", "equals", "", "hashCode", "", "toString", "Z", "isStarted", "Landroid/widget/ImageView;", "e", "()Landroid/widget/ImageView;", "view", "<init>", "(Landroid/widget/ImageView;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public class ImageViewTarget implements a<ImageView>, c, g {

    /* renamed from: a  reason: collision with root package name */
    private boolean f8557a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ImageView f8558b;

    public ImageViewTarget(@NotNull ImageView imageView) {
        this.f8558b = imageView;
    }

    public void a(@NotNull Drawable drawable) {
        f(drawable);
    }

    public void b(Drawable drawable) {
        f(drawable);
    }

    public void c(Drawable drawable) {
        f(drawable);
    }

    public void d() {
        f((Drawable) null);
    }

    @NotNull
    /* renamed from: e */
    public ImageView getView() {
        return this.f8558b;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ImageViewTarget) && Intrinsics.a(getView(), ((ImageViewTarget) obj).getView()));
    }

    /* access modifiers changed from: protected */
    public void f(Drawable drawable) {
        Drawable drawable2 = getView().getDrawable();
        if (!(drawable2 instanceof Animatable)) {
            drawable2 = null;
        }
        Animatable animatable = (Animatable) drawable2;
        if (animatable != null) {
            animatable.stop();
        }
        getView().setImageDrawable(drawable);
        g();
    }

    /* access modifiers changed from: protected */
    public void g() {
        Drawable drawable = getView().getDrawable();
        if (!(drawable instanceof Animatable)) {
            drawable = null;
        }
        Animatable animatable = (Animatable) drawable;
        if (animatable == null) {
            return;
        }
        if (this.f8557a) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    public int hashCode() {
        return getView().hashCode();
    }

    public /* synthetic */ void onCreate(v vVar) {
        f.a(this, vVar);
    }

    public /* synthetic */ void onDestroy(v vVar) {
        f.b(this, vVar);
    }

    public /* synthetic */ void onPause(v vVar) {
        f.c(this, vVar);
    }

    public /* synthetic */ void onResume(v vVar) {
        f.d(this, vVar);
    }

    public void onStart(@NotNull v vVar) {
        this.f8557a = true;
        g();
    }

    public void onStop(@NotNull v vVar) {
        this.f8557a = false;
        g();
    }

    @NotNull
    public String toString() {
        return "ImageViewTarget(view=" + getView() + ')';
    }
}
