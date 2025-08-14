package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.n0;

public class d extends p0 {

    class a extends o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f6944a;

        a(View view) {
            this.f6944a = view;
        }

        public void onTransitionEnd(@NonNull n nVar) {
            c0.g(this.f6944a, 1.0f);
            c0.a(this.f6944a);
            nVar.removeListener(this);
        }
    }

    private static class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final View f6946a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f6947b = false;

        b(View view) {
            this.f6946a = view;
        }

        public void onAnimationEnd(Animator animator) {
            c0.g(this.f6946a, 1.0f);
            if (this.f6947b) {
                this.f6946a.setLayerType(0, (Paint) null);
            }
        }

        public void onAnimationStart(Animator animator) {
            if (n0.V(this.f6946a) && this.f6946a.getLayerType() == 0) {
                this.f6947b = true;
                this.f6946a.setLayerType(2, (Paint) null);
            }
        }
    }

    public d(int i10) {
        setMode(i10);
    }

    private Animator a(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        c0.g(view, f10);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, c0.f6942b, new float[]{f11});
        ofFloat.addListener(new b(view));
        addListener(new a(view));
        return ofFloat;
    }

    private static float b(u uVar, float f10) {
        Float f11;
        if (uVar == null || (f11 = (Float) uVar.f7033a.get("android:fade:transitionAlpha")) == null) {
            return f10;
        }
        return f11.floatValue();
    }

    public void captureStartValues(@NonNull u uVar) {
        super.captureStartValues(uVar);
        uVar.f7033a.put("android:fade:transitionAlpha", Float.valueOf(c0.c(uVar.f7034b)));
    }

    public Animator onAppear(ViewGroup viewGroup, View view, u uVar, u uVar2) {
        float f10 = 0.0f;
        float b10 = b(uVar, 0.0f);
        if (b10 != 1.0f) {
            f10 = b10;
        }
        return a(view, f10, 1.0f);
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, u uVar, u uVar2) {
        c0.e(view);
        return a(view, b(uVar, 1.0f), 0.0f);
    }

    public d() {
    }
}
