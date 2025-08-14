package com.pokerstars.casinog.views;

import ae.c4;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.h;
import com.pokerstars.casinog.views.BaseSlider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.j1;
import ld.k1;
import org.jetbrains.annotations.NotNull;

public final class RangeSlider extends ConstraintLayout {
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private float G;
    private b H;
    private Drawable I;
    private boolean K;
    private int L;
    private float O;

    /* renamed from: l  reason: collision with root package name */
    private final int f30633l;

    /* renamed from: m  reason: collision with root package name */
    private final int f30634m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final String f30635n;

    /* renamed from: o  reason: collision with root package name */
    private final int f30636o;

    /* renamed from: p  reason: collision with root package name */
    private final int f30637p;

    /* renamed from: q  reason: collision with root package name */
    private final int f30638q;

    /* renamed from: r  reason: collision with root package name */
    private final int f30639r;

    /* renamed from: s  reason: collision with root package name */
    private final int f30640s;

    /* renamed from: t  reason: collision with root package name */
    private final float f30641t;

    /* renamed from: u  reason: collision with root package name */
    private final Drawable f30642u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final c4 f30643v;

    /* renamed from: w  reason: collision with root package name */
    private int f30644w;

    /* renamed from: x  reason: collision with root package name */
    private int f30645x;

    /* renamed from: y  reason: collision with root package name */
    private int f30646y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private CharSequence f30647z;

    public static final class a extends BaseSlider.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RangeSlider f30648a;

        a(RangeSlider rangeSlider) {
            this.f30648a = rangeSlider;
        }

        public void b(@NotNull BaseSlider baseSlider, @NotNull BaseSlider.d dVar, int i10, int i11) {
            if (i10 == 0) {
                this.f30648a.setStart(i11);
            } else {
                this.f30648a.setEnd(i11);
            }
            b rangeChangeListener = this.f30648a.getRangeChangeListener();
            if (rangeChangeListener != null) {
                rangeChangeListener.a(this.f30648a.getStart(), this.f30648a.getEnd());
            }
        }

        public void c() {
            b rangeChangeListener = this.f30648a.getRangeChangeListener();
            if (rangeChangeListener != null) {
                rangeChangeListener.b();
            }
        }
    }

    public interface b {
        void a(int i10, int i11);

        void b();
    }

    public RangeSlider(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RangeSlider(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void e() {
        setValueSeparator(this.f30635n);
        setMin(this.f30633l);
        setMax(this.f30634m);
        setStart(getMin());
        setEnd(getMax());
        setStep(this.f30636o);
        setTrackColor(this.f30637p);
        setThumbsColor(this.f30639r);
        setRangeColor(this.f30638q);
        setTextColor(this.f30640s);
        setTextSize(this.f30641t);
        setThumb(this.f30642u);
        setSingleMode(false);
    }

    private final int getRangeColor() {
        return this.f30643v.f19325c.getRangeColor();
    }

    private final void setRangeColor(int i10) {
        this.f30645x = i10;
        this.f30643v.f19325c.setRangeColor(i10);
    }

    private final void setSingleMode(boolean z10) {
        this.K = z10;
        c4 c4Var = this.f30643v;
        int start = getStart();
        int end = getEnd();
        if (z10) {
            c4Var.f19325c.f(new int[]{getStart()});
            TextView textView = c4Var.f19328f;
            if (textView != null) {
                textView.setVisibility(8);
            }
            c4Var.f19326d.setVisibility(8);
            return;
        }
        c4Var.f19325c.f(new int[]{start, end});
        TextView textView2 = c4Var.f19328f;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        c4Var.f19326d.setVisibility(0);
    }

    private final void setTrackColor(int i10) {
        this.f30644w = i10;
        this.f30643v.f19325c.setTrackColor(i10);
    }

    public final void f(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2) {
        this.f30643v.f19327e.setText(charSequence);
        this.f30643v.f19326d.setText(charSequence2);
    }

    public final void g() {
        b bVar = this.H;
        if (bVar != null) {
            bVar.a(getStart(), getEnd());
        }
    }

    public final int getEnd() {
        if (this.f30643v.f19325c.getThumbs().size() > 1) {
            return this.f30643v.f19325c.l(1).i();
        }
        return this.f30634m;
    }

    public final int getMax() {
        return this.f30643v.f19325c.getMax();
    }

    public final int getMin() {
        return this.f30643v.f19325c.getMin();
    }

    public final b getRangeChangeListener() {
        return this.H;
    }

    public final int getStart() {
        return this.f30643v.f19325c.l(0).i();
    }

    public final int getStep() {
        return this.f30643v.f19325c.getStep();
    }

    public final int getStepsApart() {
        return this.f30643v.f19325c.getStepsThumbsApart();
    }

    public final int getTextColor() {
        return this.F;
    }

    public final float getTextSize() {
        return this.G;
    }

    public final float getThickness() {
        return this.f30643v.f19325c.getThickness();
    }

    public final Drawable getThumb() {
        return this.f30643v.f19325c.getThumbDrawable();
    }

    public final int getThumbsColor() {
        return this.f30643v.f19325c.getThumbsColor();
    }

    @NotNull
    public final CharSequence getValueSeparator() {
        return this.f30647z;
    }

    public final void setEnd(int i10) {
        this.E = i10;
        if (this.f30643v.f19325c.getThumbs().size() > 1) {
            this.f30643v.f19325c.l(1).r(i10);
        }
    }

    public final void setMax(int i10) {
        this.B = i10;
        this.f30643v.f19325c.setMax(i10);
    }

    public final void setMin(int i10) {
        this.A = i10;
        this.f30643v.f19325c.setMin(i10);
    }

    public final void setRangeChangeListener(b bVar) {
        this.H = bVar;
    }

    public final void setStart(int i10) {
        this.D = i10;
        this.f30643v.f19325c.l(0).r(i10);
    }

    public final void setStep(int i10) {
        this.C = i10;
        this.f30643v.f19325c.setStep(i10);
    }

    public final void setStepsApart(int i10) {
        this.L = i10;
        this.f30643v.f19325c.setStepsThumbsApart(i10);
    }

    public final void setTextColor(int i10) {
        this.F = i10;
        c4 c4Var = this.f30643v;
        c4Var.f19327e.setTextColor(i10);
        c4Var.f19326d.setTextColor(i10);
        TextView textView = c4Var.f19328f;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public final void setTextSize(float f10) {
        this.G = f10;
        c4 c4Var = this.f30643v;
        c4Var.f19327e.setTextSize(2, f10);
        c4Var.f19326d.setTextSize(2, f10);
        TextView textView = c4Var.f19328f;
        if (textView != null) {
            textView.setTextSize(2, f10);
        }
    }

    public final void setThickness(float f10) {
        this.O = f10;
        this.f30643v.f19325c.setThickness(f10);
    }

    public final void setThumb(Drawable drawable) {
        this.I = drawable;
        this.f30643v.f19325c.setThumbDrawable(drawable);
    }

    public final void setThumbsColor(int i10) {
        this.f30646y = i10;
        this.f30643v.f19325c.setThumbsColor(i10);
    }

    public final void setValueSeparator(@NotNull CharSequence charSequence) {
        this.f30647z = charSequence;
        TextView textView = this.f30643v.f19328f;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public RangeSlider(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30634m = 100;
        this.f30635n = " - ";
        this.f30636o = 1;
        int d10 = h.d(getResources(), j1.starsGreyLight, (Resources.Theme) null);
        this.f30637p = d10;
        Resources resources = getResources();
        int i11 = j1.f26666b;
        int d11 = h.d(resources, i11, (Resources.Theme) null);
        this.f30638q = d11;
        int d12 = h.d(getResources(), i11, (Resources.Theme) null);
        this.f30639r = d12;
        int d13 = h.d(getResources(), j1.starsGrey, (Resources.Theme) null);
        this.f30640s = d13;
        this.f30641t = 16.0f;
        Drawable f10 = h.f(getResources(), k1.ic_thumb, (Resources.Theme) null);
        this.f30642u = f10;
        c4 b10 = c4.b(LayoutInflater.from(context), this);
        this.f30643v = b10;
        this.f30644w = d10;
        this.f30645x = d11;
        this.f30646y = d12;
        this.f30647z = " - ";
        this.A = this.f30633l;
        this.B = 100;
        this.C = 1;
        this.D = getMin();
        this.E = getMax();
        this.F = d13;
        this.G = 16.0f;
        this.I = f10;
        this.O = 10.0f;
        e();
        b10.f19325c.setOnThumbValueChangeListener(new a(this));
    }
}
