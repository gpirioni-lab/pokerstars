package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;

public final class p2 {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<View> f4814a;

    /* renamed from: b  reason: collision with root package name */
    Runnable f4815b = null;

    /* renamed from: c  reason: collision with root package name */
    Runnable f4816c = null;

    /* renamed from: d  reason: collision with root package name */
    int f4817d = -1;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q2 f4818a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f4819b;

        a(q2 q2Var, View view) {
            this.f4818a = q2Var;
            this.f4819b = view;
        }

        public void onAnimationCancel(Animator animator) {
            this.f4818a.a(this.f4819b);
        }

        public void onAnimationEnd(Animator animator) {
            this.f4818a.b(this.f4819b);
        }

        public void onAnimationStart(Animator animator) {
            this.f4818a.c(this.f4819b);
        }
    }

    @RequiresApi
    static class b {
        static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
            return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
        }
    }

    p2(View view) {
        this.f4814a = new WeakReference<>(view);
    }

    private void i(View view, q2 q2Var) {
        if (q2Var != null) {
            view.animate().setListener(new a(q2Var, view));
        } else {
            view.animate().setListener((Animator.AnimatorListener) null);
        }
    }

    @NonNull
    public p2 b(float f10) {
        View view = this.f4814a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public void c() {
        View view = this.f4814a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = this.f4814a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0;
    }

    @NonNull
    public p2 f(long j10) {
        View view = this.f4814a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    @NonNull
    public p2 g(@Nullable Interpolator interpolator) {
        View view = this.f4814a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    @NonNull
    public p2 h(@Nullable q2 q2Var) {
        View view = this.f4814a.get();
        if (view != null) {
            i(view, q2Var);
        }
        return this;
    }

    @NonNull
    public p2 j(long j10) {
        View view = this.f4814a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    @NonNull
    public p2 k(@Nullable s2 s2Var) {
        View view = this.f4814a.get();
        if (view != null) {
            o2 o2Var = null;
            if (s2Var != null) {
                o2Var = new o2(s2Var, view);
            }
            b.a(view.animate(), o2Var);
        }
        return this;
    }

    public void l() {
        View view = this.f4814a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    @NonNull
    public p2 m(float f10) {
        View view = this.f4814a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
