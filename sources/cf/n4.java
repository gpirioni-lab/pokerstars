package cf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.C;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import le.a0;
import org.jetbrains.annotations.NotNull;

public final class n4 extends u4 {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final String f29903g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public AnimatorSet f29904h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f29905i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final String f29906j;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final String f29907k;

    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n4 f29908a;

        a(n4 n4Var) {
            this.f29908a = n4Var;
        }

        /* access modifiers changed from: private */
        public static final void b(n4 n4Var) {
            AnimatorSet H;
            if (n4Var.f29904h != null) {
                Fragment u10 = n4Var.u();
                boolean z10 = true;
                if (u10 == null || !u10.isVisible()) {
                    z10 = false;
                }
                if (z10 && (H = n4Var.f29904h) != null) {
                    H.start();
                }
            }
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            String str;
            TextView G = this.f29908a.f29905i;
            if (Intrinsics.a(this.f29908a.f29906j, this.f29908a.f29905i.getText().toString())) {
                str = this.f29908a.f29907k;
            } else {
                str = this.f29908a.f29906j;
            }
            G.setText(str);
            f0.M.postDelayed(new m4(this.f29908a), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    public n4(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment, false, 8, (DefaultConstructorMarker) null);
        this.f29903g = str;
        this.f29905i = (TextView) view;
        z2 z2Var = z2.f31909a;
        this.f29906j = z2Var.f();
        this.f29907k = z2Var.m();
    }

    private final void J(boolean z10) {
        if (!z10) {
            AnimatorSet animatorSet = this.f29904h;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.f29904h = null;
            this.f29905i.setScaleY(1.0f);
            this.f29905i.setText(this.f29906j);
        } else if (this.f29904h == null) {
            this.f29904h = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f29905i, "scaleY", new float[]{0.9f});
            ofFloat.setDuration(100);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f29905i, "scaleY", new float[]{1.0f});
            ofFloat2.setDuration(200);
            AnimatorSet animatorSet2 = this.f29904h;
            if (animatorSet2 != null) {
                animatorSet2.playSequentially(new Animator[]{ofFloat, ofFloat2});
            }
            AnimatorSet animatorSet3 = this.f29904h;
            if (animatorSet3 != null) {
                animatorSet3.addListener(new a(this));
            }
            AnimatorSet animatorSet4 = this.f29904h;
            if (animatorSet4 != null) {
                animatorSet4.start();
            }
        }
    }

    public void n(@NotNull a0 a0Var) {
        super.n(a0Var);
        TextView textView = this.f29905i;
        boolean z10 = false;
        if (w1.p(y7.f(this.f29903g), "disableAnimation", false)) {
            textView.setText(this.f29906j);
            return;
        }
        textView.setText(this.f29907k);
        textView.measure(0, 0);
        int measuredWidth = this.f29905i.getMeasuredWidth();
        textView.setText(this.f29906j);
        textView.measure(0, 0);
        textView.setMinWidth(m.d(measuredWidth, this.f29905i.getMeasuredWidth()));
        if (0 == f4.f31157e.a().n("mfprefs_app_login_counter")) {
            z10 = true;
        }
        J(z10);
    }
}
