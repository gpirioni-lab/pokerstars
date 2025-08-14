package com.liveperson.infra.ui.view.ui.progress;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import k9.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\u001eB1\b\u0007\u0012\u0006\u0010*\u001a\u00020\u0002\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\b\b\u0002\u0010-\u001a\u00020\u000b\u0012\b\b\u0002\u0010.\u001a\u00020\u000b¢\u0006\u0004\b/\u00100J\u0014\u0010\u0005\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J$\u0010\u000e\u001a\u00020\u0006*\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0014J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0014J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0014J\b\u0010\u0016\u001a\u00020\u0006H\u0014J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0014J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000bH\u0016J\b\u0010\u001d\u001a\u00020\u000bH\u0014R\u0016\u0010 \u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R$\u0010\n\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00038\u0002@BX\u000e¢\u0006\f\n\u0004\b'\u0010\u001f\"\u0004\b(\u0010)¨\u00061"}, d2 = {"Lcom/liveperson/infra/ui/view/ui/progress/LPProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "", "dp", "f", "", "c", "e", "Lcom/liveperson/infra/ui/view/ui/progress/c;", "progress", "", "width", "height", "b", "onAttachedToWindow", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "onDetachedFromWindow", "Landroid/graphics/drawable/Drawable;", "who", "", "verifyDrawable", "visibility", "setVisibility", "getSuggestedMinimumHeight", "a", "F", "progressTrackWeight", "Lcom/liveperson/infra/ui/view/ui/progress/c;", "progressDrawable", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "progressAnimator", "value", "d", "setProgress", "(F)V", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "ui_release"}, k = 1, mv = {1, 6, 0})
public final class LPProgressBar extends View {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f20974e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private float f20975a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f20976b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ValueAnimator f20977c;

    /* renamed from: d  reason: collision with root package name */
    private float f20978d;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/liveperson/infra/ui/view/ui/progress/LPProgressBar$a;", "", "", "DEFAULT_DURATION", "I", "", "DEFAULT_MINIMUM_HEIGHT_IN_DP", "F", "DEFAULT_PROGRESS_TRACK", "<init>", "()V", "ui_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LPProgressBar(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LPProgressBar(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    private final void b(c cVar, float f10, int i10, int i11) {
        float f11 = (float) i10;
        float f12 = this.f20975a * f11;
        float f13 = (f10 * (f11 + f12)) - f12;
        cVar.setBounds((int) f13, 0, (int) (f12 + f13), i11);
    }

    private final void c() {
        boolean z10;
        ValueAnimator valueAnimator = this.f20977c;
        if (valueAnimator.isStarted() || valueAnimator.isRunning()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueAnimator = null;
        }
        if (valueAnimator != null) {
            if (Build.VERSION.SDK_INT >= 22) {
                valueAnimator.setCurrentFraction(this.f20978d);
            }
            valueAnimator.addUpdateListener(new b(this));
            valueAnimator.start();
        }
    }

    /* access modifiers changed from: private */
    public static final void d(LPProgressBar lPProgressBar, ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        lPProgressBar.setProgress(f10 != null ? f10.floatValue() : 0.0f);
    }

    private final void e() {
        boolean z10;
        ValueAnimator valueAnimator = this.f20977c;
        valueAnimator.removeAllUpdateListeners();
        if (valueAnimator.isStarted() || valueAnimator.isRunning()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            valueAnimator = null;
        }
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    private final float f(Context context, float f10) {
        return TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    private final void setProgress(float f10) {
        this.f20978d = f10;
        b(this.f20976b, f10, getMeasuredWidth(), getMeasuredHeight());
    }

    /* access modifiers changed from: protected */
    public int getSuggestedMinimumHeight() {
        return (int) f(getContext(), 4.0f);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f20976b.setCallback(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        this.f20976b.setCallback((Drawable.Callback) null);
        e();
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        super.onDraw(canvas);
        this.f20976b.draw(canvas);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE) {
            size = m.g(getSuggestedMinimumWidth(), size);
        } else if (mode != 1073741824) {
            size = getSuggestedMinimumWidth();
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = m.g(getSuggestedMinimumHeight(), size2);
        } else if (mode2 != 1073741824) {
            size2 = getSuggestedMinimumHeight();
        }
        setMeasuredDimension(size, size2);
        b(this.f20976b, this.f20978d, size, size2);
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 0) {
            c();
        } else {
            e();
        }
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(@NotNull Drawable drawable) {
        return super.verifyDrawable(drawable) || Intrinsics.a(drawable, this.f20976b);
    }

    public LPProgressBar(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f20975a = 0.5f;
        c cVar = new c();
        this.f20976b = cVar;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        this.f20977c = ofFloat;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f26383o0, i10, i11);
        d.a(cVar, obtainStyledAttributes.getColor(j.f26389q0, -16776961));
        cVar.b(obtainStyledAttributes.getDimension(j.f26392r0, 0.0f));
        this.f20975a = obtainStyledAttributes.getFloat(j.f26395s0, 0.5f);
        ofFloat.setDuration((long) obtainStyledAttributes.getInt(j.f26386p0, 1250));
        obtainStyledAttributes.recycle();
    }
}
