package we;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.webkit.WebView;
import com.pokerstars.mf.a1;
import com.pokerstars.mpsrv.Error;
import ld.f1;
import org.jetbrains.annotations.NotNull;

public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i f28681a = new i();

    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28682a;

        a(a1 a1Var) {
            this.f28682a = a1Var;
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            a1 a1Var = this.f28682a;
            if (a1Var != null) {
                a1Var.a((Object) null, (Object) null, (Error) null);
            }
        }
    }

    private i() {
    }

    public static /* synthetic */ void e(i iVar, View view, a1 a1Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            a1Var = null;
        }
        iVar.d(view, a1Var);
    }

    private final ObjectAnimator f(View view, float f10) {
        return ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("scaleX", new float[]{f10}), PropertyValuesHolder.ofFloat("scaleY", new float[]{f10})});
    }

    public final void a(View view) {
        View view2 = view;
        if (view2 != null) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(150);
            scaleAnimation.setFillAfter(true);
            scaleAnimation.setInterpolator(new DecelerateInterpolator());
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.1f, 1.0f, 1.1f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation2.setDuration(200);
            scaleAnimation2.setFillAfter(true);
            scaleAnimation2.setFillBefore(true);
            scaleAnimation2.setInterpolator(new AccelerateInterpolator());
            AnimationSet animationSet = new AnimationSet(false);
            animationSet.setFillEnabled(true);
            animationSet.addAnimation(scaleAnimation);
            animationSet.addAnimation(scaleAnimation2);
            view2.startAnimation(animationSet);
        }
    }

    public final void b(View view) {
        boolean z10;
        if (view != null) {
            if (view.getVisibility() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                view.setVisibility(0);
                view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), f1.f26654b));
            }
        }
    }

    public final void c(View view) {
        boolean z10;
        if (view != null) {
            if (view.getVisibility() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                view.setVisibility(8);
                view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), f1.f26655c));
            }
        }
    }

    public final void d(View view, a1 a1Var) {
        if (view != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            i iVar = f28681a;
            animatorSet.playSequentially(new Animator[]{iVar.f(view, 1.1f), iVar.f(view, 0.9f), iVar.f(view, 1.0f)});
            animatorSet.setDuration(100);
            animatorSet.addListener(new a(a1Var));
            animatorSet.start();
        }
    }

    public final void g(@NotNull WebView webView) {
        ObjectAnimator.ofInt(webView, "scrollY", new int[]{webView.getScrollY(), 0}).setDuration(250).start();
    }
}
