package com.pokerstars.casinog.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.k;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.p1;
import ze.d;

public final class EditTextAnimatedHint extends k {

    /* renamed from: a  reason: collision with root package name */
    private TextView f30516a;

    /* renamed from: b  reason: collision with root package name */
    private ViewGroup f30517b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f30518c;

    /* renamed from: d  reason: collision with root package name */
    private ObjectAnimator f30519d;

    /* renamed from: e  reason: collision with root package name */
    private ObjectAnimator f30520e;

    private static class a implements TextWatcher {
        public void afterTextChanged(@NotNull Editable editable) {
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final class b extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EditTextAnimatedHint f30521a;

        b(EditTextAnimatedHint editTextAnimatedHint) {
            this.f30521a = editTextAnimatedHint;
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            int length = charSequence.length();
            boolean z10 = false;
            boolean z11 = true;
            if (!(i10 == 0 && i11 == 0 && length == 0) && (length == 0 || (length == 1 && i11 == 0))) {
                EditTextAnimatedHint editTextAnimatedHint = this.f30521a;
                if (length > 0) {
                    z10 = true;
                }
                editTextAnimatedHint.h(z10, true);
            } else if (!this.f30521a.f30518c) {
                this.f30521a.f30518c = true;
                EditTextAnimatedHint editTextAnimatedHint2 = this.f30521a;
                if (length <= 0) {
                    z11 = false;
                }
                editTextAnimatedHint2.h(z11, false);
            }
        }
    }

    public static final class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f30522a;

        c(TextView textView) {
            this.f30522a = textView;
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            this.f30522a.setVisibility(4);
        }
    }

    public EditTextAnimatedHint(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        if (!isInEditMode()) {
            f();
        }
    }

    /* access modifiers changed from: private */
    public static final void g(EditTextAnimatedHint editTextAnimatedHint, View view, boolean z10) {
        TextView textView = editTextAnimatedHint.f30516a;
        if (textView != null) {
            textView.setPressed(z10);
        }
        TextView textView2 = editTextAnimatedHint.f30516a;
        if (textView2 != null) {
            textView2.invalidate();
        }
    }

    /* access modifiers changed from: private */
    public final void h(boolean z10, boolean z11) {
        ObjectAnimator duration;
        ObjectAnimator duration2;
        float f10;
        TextView textView = this.f30516a;
        if (textView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
            int height = (getHeight() - textView.getHeight()) / 2;
            float f11 = 1.0f;
            ObjectAnimator objectAnimator = null;
            int i10 = 0;
            if (!z11) {
                ObjectAnimator objectAnimator2 = this.f30519d;
                if (objectAnimator2 != null) {
                    if (!objectAnimator2.isRunning()) {
                        objectAnimator2 = null;
                    }
                    if (objectAnimator2 != null) {
                        objectAnimator2.end();
                    }
                }
                ObjectAnimator objectAnimator3 = this.f30520e;
                if (objectAnimator3 != null) {
                    if (objectAnimator3.isRunning()) {
                        objectAnimator = objectAnimator3;
                    }
                    if (objectAnimator != null) {
                        objectAnimator.end();
                    }
                }
                if (z10) {
                    f10 = (float) layoutParams.topMargin;
                } else {
                    f10 = (float) height;
                }
                textView.setY(f10);
                if (!z10) {
                    f11 = 0.0f;
                }
                textView.setAlpha(f11);
                if (!z10) {
                    i10 = 4;
                }
                textView.setVisibility(i10);
                return;
            }
            ObjectAnimator objectAnimator4 = this.f30519d;
            if (objectAnimator4 != null) {
                if (!objectAnimator4.isRunning()) {
                    objectAnimator4 = null;
                }
                if (objectAnimator4 != null) {
                    objectAnimator4.end();
                }
            }
            ObjectAnimator objectAnimator5 = this.f30520e;
            if (objectAnimator5 != null) {
                if (objectAnimator5.isRunning()) {
                    objectAnimator = objectAnimator5;
                }
                if (objectAnimator != null) {
                    objectAnimator.end();
                }
            }
            if (z10) {
                textView.setY((float) height);
                textView.setVisibility(0);
                this.f30520e = ObjectAnimator.ofFloat(textView, "alpha", new float[]{1.0f});
                this.f30519d = ObjectAnimator.ofFloat(textView, "y", new float[]{(float) layoutParams.topMargin});
            } else {
                this.f30519d = ObjectAnimator.ofFloat(textView, "y", new float[]{(float) height});
                this.f30520e = ObjectAnimator.ofFloat(textView, "alpha", new float[]{0.0f});
                ObjectAnimator objectAnimator6 = this.f30519d;
                if (objectAnimator6 != null) {
                    objectAnimator6.addListener(new c(textView));
                }
            }
            ObjectAnimator objectAnimator7 = this.f30519d;
            if (objectAnimator7 != null) {
                objectAnimator7.setInterpolator(new AccelerateDecelerateInterpolator());
            }
            ObjectAnimator objectAnimator8 = this.f30519d;
            if (objectAnimator8 != null) {
                objectAnimator8.addUpdateListener(new d(this));
            }
            ObjectAnimator objectAnimator9 = this.f30519d;
            if (!(objectAnimator9 == null || (duration2 = objectAnimator9.setDuration(250)) == null)) {
                duration2.start();
            }
            ObjectAnimator objectAnimator10 = this.f30520e;
            if (objectAnimator10 != null && (duration = objectAnimator10.setDuration(250)) != null) {
                duration.start();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void i(EditTextAnimatedHint editTextAnimatedHint, ValueAnimator valueAnimator) {
        editTextAnimatedHint.invalidate();
    }

    public void draw(@NotNull Canvas canvas) {
        super.draw(canvas);
        if (!isInEditMode() && this.f30517b != null) {
            canvas.save();
            canvas.translate(((float) getCompoundPaddingLeft()) + ((float) getScrollX()), 0.0f);
            ViewGroup viewGroup = this.f30517b;
            if (viewGroup != null) {
                viewGroup.draw(canvas);
            }
            canvas.restore();
        }
    }

    public final void f() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(o1.edit_text_hint, (ViewGroup) null).findViewById(m1.edit_text_hint_layout);
        this.f30517b = viewGroup;
        if (viewGroup != null) {
            TextView textView = (TextView) viewGroup.findViewById(m1.edit_text_hint);
            this.f30516a = textView;
            if (textView != null) {
                textView.setText(getHint());
            }
            TextView textView2 = this.f30516a;
            if (textView2 != null) {
                textView2.setTextAlignment(viewGroup.getTextAlignment());
            }
            TextView textView3 = this.f30516a;
            if (textView3 != null) {
                textView3.setGravity(getGravity());
            }
            addTextChangedListener(new b(this));
            viewGroup.setOnFocusChangeListener(new ze.c(this));
        }
    }

    public final TextView getHintView() {
        return this.f30516a;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!isInEditMode()) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            ViewGroup viewGroup = this.f30517b;
            if (viewGroup != null) {
                viewGroup.measure(measuredWidth, measuredHeight);
            }
            ViewGroup viewGroup2 = this.f30517b;
            if (viewGroup2 != null) {
                viewGroup2.layout(0, 0, measuredWidth, measuredHeight);
            }
        }
    }

    public final void setHintFontSize(float f10) {
        TextView textView = this.f30516a;
        if (textView != null) {
            textView.setTextSize(f10);
        }
    }

    public final void setHintText(@NotNull CharSequence charSequence) {
        setHint(p1.n("<small>" + charSequence + "</small>"));
        TextView textView = this.f30516a;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setHintView(TextView textView) {
        this.f30516a = textView;
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f30518c = false;
        super.setText(charSequence, bufferType);
    }
}
