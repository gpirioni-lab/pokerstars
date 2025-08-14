package sf;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.gson.JsonPrimitive;
import com.plaid.internal.f;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.impl.components.BaseWebScreen;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class e {

    public static final class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f39698a;

        a(Function0<Unit> function0) {
            this.f39698a = function0;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            this.f39698a.invoke();
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
        }

        public void onAnimationStart(@NotNull Animator animator) {
        }
    }

    @NotNull
    public static final Animation d(@NotNull View view, long j10) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.4f);
        alphaAnimation.setDuration(j10);
        return alphaAnimation;
    }

    public static /* synthetic */ Animation e(View view, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 100;
        }
        return d(view, j10);
    }

    @NotNull
    public static final y6.b f(Bundle bundle) {
        String str;
        boolean z10;
        if (bundle != null) {
            str = bundle.getString(y6.f31843b);
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return y6.b.MODAL;
        }
        return y6.b.from(str);
    }

    @NotNull
    public static final String g(Bundle bundle, @NotNull String str) {
        if (bundle == null) {
            return str;
        }
        String str2 = null;
        String string = bundle.getString(BaseWebScreen.STYLE_NAME, (String) null);
        if (string == null) {
            return str;
        }
        if (string.length() > 0) {
            str2 = string;
        }
        return str2 == null ? str : str2;
    }

    public static final boolean h(@NotNull JsonPrimitive jsonPrimitive) {
        if (!jsonPrimitive.isString()) {
            return false;
        }
        String asString = jsonPrimitive.getAsString();
        if (!r.R(asString, StyleConstants.SpecialSymbols.PLACEHOLDER_START, false, 2, (Object) null) || !r.A(asString, StyleConstants.SpecialSymbols.PLACEHOLDER_END, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @NotNull
    public static final CharSequence i(@NotNull CharSequence charSequence) {
        if (s.b0(charSequence, 10, false, 2, (Object) null)) {
            return u.t1(charSequence, 1);
        }
        return charSequence;
    }

    public static final void j(Dialog dialog) {
        if (dialog != null && dialog.isShowing()) {
            Context baseContext = ((ContextWrapper) dialog.getContext()).getBaseContext();
            if (baseContext instanceof Activity) {
                Activity activity = (Activity) baseContext;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
            }
            k(dialog);
        }
    }

    private static final void k(Dialog dialog) {
        try {
            dialog.dismiss();
        } catch (IllegalArgumentException e10) {
            String message = e10.getMessage();
            LogUtils.logExceptionWithMessage(false, "Dismiss dialog failed " + message, e10);
        } catch (Exception e11) {
            String message2 = e11.getMessage();
            LogUtils.logExceptionWithMessage(false, "Dismiss dialog failed " + message2, e11);
        }
    }

    @NotNull
    public static final AnimatorSet l(@NotNull View view, @NotNull Function0<Unit> function0) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(new Animator[]{n(view, 80, 0.0f, 2, 1, 4, (Object) null), m(view, 80, 0.9f, 2, 1)});
        animatorSet.addListener(new a(function0));
        return animatorSet;
    }

    private static final Animator m(View view, long j10, float f10, int i10, int i11) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("scaleX", new float[]{f10}), PropertyValuesHolder.ofFloat("scaleY", new float[]{f10})});
        ofPropertyValuesHolder.setDuration(j10);
        ofPropertyValuesHolder.setRepeatCount(i11);
        ofPropertyValuesHolder.setRepeatMode(i10);
        return ofPropertyValuesHolder;
    }

    static /* synthetic */ Animator n(View view, long j10, float f10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            j10 = 100;
        }
        return m(view, j10, (i12 & 4) != 0 ? 1.1f : f10, (i12 & 8) != 0 ? 1 : i10, (i12 & 16) != 0 ? 0 : i11);
    }

    public static final void o(@NotNull View view, @NotNull Function0<Unit> function0) {
        view.setOnLongClickListener(new c(view, function0));
    }

    /* access modifiers changed from: private */
    public static final boolean p(View view, Function0 function0, View view2) {
        Object obj;
        Context context = view.getContext();
        if (context != null) {
            obj = context.getSystemService("vibrator");
        } else {
            obj = null;
        }
        Vibrator vibrator = (Vibrator) obj;
        if (vibrator == null) {
            view.setHapticFeedbackEnabled(true);
            view.performHapticFeedback(0, 2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            vibrator.vibrate(VibrationEffect.createOneShot(200, f.SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE));
        } else {
            vibrator.vibrate(200);
        }
        function0.invoke();
        return true;
    }

    public static final void q(@NotNull View view, long j10, @NotNull Function0<Unit> function0) {
        view.setOnClickListener(new b(function0, view, j10));
    }

    public static /* synthetic */ void r(View view, long j10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        }
        q(view, j10, function0);
    }

    /* access modifiers changed from: private */
    public static final void s(Function0 function0, View view, long j10, View view2) {
        function0.invoke();
        view.setEnabled(false);
        f0.M.postDelayed(new d(view), j10);
    }

    /* access modifiers changed from: private */
    public static final void t(View view) {
        view.setEnabled(true);
    }

    public static final int u(int i10) {
        return (int) (((float) i10) * Resources.getSystem().getDisplayMetrics().density);
    }
}
