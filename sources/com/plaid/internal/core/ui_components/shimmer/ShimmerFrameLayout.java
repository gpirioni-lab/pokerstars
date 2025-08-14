package com.plaid.internal.core.ui_components.shimmer;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.plaid.internal.Cif;
import com.plaid.internal.hf;
import com.plaid.link.R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u0012B+\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/plaid/internal/core/ui_components/shimmer/ShimmerFrameLayout;", "Landroid/widget/FrameLayout;", "", "visibility", "", "setVisibility", "Lcom/plaid/internal/hf;", "getShimmer", "()Lcom/plaid/internal/hf;", "shimmer", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "ui-components_release"}, k = 1, mv = {1, 6, 0})
public final class ShimmerFrameLayout extends FrameLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Paint f21993a = new Paint();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Cif f21994b = new Cif();

    /* renamed from: c  reason: collision with root package name */
    public boolean f21995c = true;

    public ShimmerFrameLayout(@NotNull Context context) {
        super(context);
        a(context, (AttributeSet) null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        setWillNotDraw(false);
        this.f21994b.setCallback(this);
        if (attributeSet == null) {
            a(new hf.a().a());
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ShimmerFrameLayout, 0, 0);
        try {
            int i10 = R.styleable.ShimmerFrameLayout_shimmer_colored;
            a(((!obtainStyledAttributes.hasValue(i10) || !obtainStyledAttributes.getBoolean(i10, false)) ? new hf.a() : new hf.c()).a(obtainStyledAttributes).a());
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public void dispatchDraw(@NotNull Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f21995c) {
            this.f21994b.draw(canvas);
        }
    }

    public final hf getShimmer() {
        return this.f21994b.f22393f;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f21994b.a();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f21994b.setBounds(0, 0, getWidth(), getHeight());
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 0) {
            this.f21994b.a();
        } else {
            a();
        }
    }

    public boolean verifyDrawable(@NotNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f21994b;
    }

    public ShimmerFrameLayout(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    @NotNull
    public final ShimmerFrameLayout a(hf hfVar) {
        boolean z10;
        ValueAnimator valueAnimator;
        Cif ifVar = this.f21994b;
        ifVar.f22393f = hfVar;
        if (hfVar != null) {
            ifVar.f22389b.setXfermode(new PorterDuffXfermode(hfVar.f22293p ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        ifVar.b();
        if (ifVar.f22393f != null) {
            ValueAnimator valueAnimator2 = ifVar.f22392e;
            if (valueAnimator2 == null) {
                z10 = false;
            } else {
                z10 = valueAnimator2.isStarted();
                valueAnimator2.cancel();
                valueAnimator2.removeAllUpdateListeners();
            }
            hf hfVar2 = ifVar.f22393f;
            if (hfVar2 != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, ((float) (hfVar2.f22297t / hfVar2.f22296s)) + 1.0f});
                ofFloat.setRepeatMode(hfVar2.f22295r);
                ofFloat.setStartDelay(hfVar2.f22298u);
                ofFloat.setRepeatCount(hfVar2.f22294q);
                ofFloat.setDuration(hfVar2.f22296s + hfVar2.f22297t);
                ofFloat.addUpdateListener(ifVar.f22388a);
                ifVar.f22392e = ofFloat;
            }
            if (z10 && (valueAnimator = ifVar.f22392e) != null) {
                valueAnimator.start();
            }
        }
        ifVar.invalidateSelf();
        if (hfVar == null || !hfVar.f22291n) {
            setLayerType(0, (Paint) null);
        } else {
            setLayerType(2, this.f21993a);
        }
        return this;
    }

    public ShimmerFrameLayout(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet);
    }

    @TargetApi(21)
    public ShimmerFrameLayout(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(context, attributeSet);
    }

    public final void a() {
        ValueAnimator valueAnimator;
        Cif ifVar = this.f21994b;
        ValueAnimator valueAnimator2 = ifVar.f22392e;
        if ((valueAnimator2 == null ? false : valueAnimator2.isStarted()) && (valueAnimator = ifVar.f22392e) != null) {
            valueAnimator.cancel();
        }
    }
}
