package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

public final class k0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private final View f4769a;

    /* renamed from: b  reason: collision with root package name */
    private ViewTreeObserver f4770b;

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f4771c;

    private k0(View view, Runnable runnable) {
        this.f4769a = view;
        this.f4770b = view.getViewTreeObserver();
        this.f4771c = runnable;
    }

    @NonNull
    public static k0 a(@NonNull View view, @NonNull Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        } else if (runnable != null) {
            k0 k0Var = new k0(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(k0Var);
            view.addOnAttachStateChangeListener(k0Var);
            return k0Var;
        } else {
            throw new NullPointerException("runnable == null");
        }
    }

    public void b() {
        if (this.f4770b.isAlive()) {
            this.f4770b.removeOnPreDrawListener(this);
        } else {
            this.f4769a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f4769a.removeOnAttachStateChangeListener(this);
    }

    public boolean onPreDraw() {
        b();
        this.f4771c.run();
        return true;
    }

    public void onViewAttachedToWindow(@NonNull View view) {
        this.f4770b = view.getViewTreeObserver();
    }

    public void onViewDetachedFromWindow(@NonNull View view) {
        b();
    }
}
