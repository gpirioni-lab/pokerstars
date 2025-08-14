package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.b;
import androidx.core.view.n0;
import androidx.core.view.p2;
import c0.f;
import c0.g;
import c0.j;

public class ActionBarContextView extends a {

    /* renamed from: i  reason: collision with root package name */
    private CharSequence f1023i;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f1024j;

    /* renamed from: k  reason: collision with root package name */
    private View f1025k;

    /* renamed from: l  reason: collision with root package name */
    private View f1026l;

    /* renamed from: m  reason: collision with root package name */
    private View f1027m;

    /* renamed from: n  reason: collision with root package name */
    private LinearLayout f1028n;

    /* renamed from: o  reason: collision with root package name */
    private TextView f1029o;

    /* renamed from: p  reason: collision with root package name */
    private TextView f1030p;

    /* renamed from: q  reason: collision with root package name */
    private int f1031q;

    /* renamed from: r  reason: collision with root package name */
    private int f1032r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f1033s;

    /* renamed from: t  reason: collision with root package name */
    private int f1034t;

    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f1035a;

        a(b bVar) {
            this.f1035a = bVar;
        }

        public void onClick(View view) {
            this.f1035a.a();
        }
    }

    public ActionBarContextView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    private void i() {
        int i10;
        if (this.f1028n == null) {
            LayoutInflater.from(getContext()).inflate(g.f8311a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1028n = linearLayout;
            this.f1029o = (TextView) linearLayout.findViewById(f.f8289e);
            this.f1030p = (TextView) this.f1028n.findViewById(f.f8288d);
            if (this.f1031q != 0) {
                this.f1029o.setTextAppearance(getContext(), this.f1031q);
            }
            if (this.f1032r != 0) {
                this.f1030p.setTextAppearance(getContext(), this.f1032r);
            }
        }
        this.f1029o.setText(this.f1023i);
        this.f1030p.setText(this.f1024j);
        boolean z10 = !TextUtils.isEmpty(this.f1023i);
        boolean z11 = !TextUtils.isEmpty(this.f1024j);
        TextView textView = this.f1030p;
        int i11 = 0;
        if (z11) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        textView.setVisibility(i10);
        LinearLayout linearLayout2 = this.f1028n;
        if (!z10 && !z11) {
            i11 = 8;
        }
        linearLayout2.setVisibility(i11);
        if (this.f1028n.getParent() == null) {
            addView(this.f1028n);
        }
    }

    public /* bridge */ /* synthetic */ p2 f(int i10, long j10) {
        return super.f(i10, j10);
    }

    public void g() {
        if (this.f1025k == null) {
            k();
        }
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f1024j;
    }

    public CharSequence getTitle() {
        return this.f1023i;
    }

    public void h(b bVar) {
        View view = this.f1025k;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f1034t, this, false);
            this.f1025k = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f1025k);
        }
        View findViewById = this.f1025k.findViewById(f.f8293i);
        this.f1026l = findViewById;
        findViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) bVar.c();
        c cVar = this.f1179d;
        if (cVar != null) {
            cVar.q();
        }
        c cVar2 = new c(getContext());
        this.f1179d = cVar2;
        cVar2.B(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        gVar.addMenuPresenter(this.f1179d, this.f1177b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f1179d.g(this);
        this.f1178c = actionMenuView;
        n0.z0(actionMenuView, (Drawable) null);
        addView(this.f1178c, layoutParams);
    }

    public boolean j() {
        return this.f1033s;
    }

    public void k() {
        removeAllViews();
        this.f1027m = null;
        this.f1178c = null;
        this.f1179d = null;
        View view = this.f1026l;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) null);
        }
    }

    public boolean l() {
        c cVar = this.f1179d;
        if (cVar != null) {
            return cVar.C();
        }
        return false;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f1179d;
        if (cVar != null) {
            cVar.t();
            this.f1179d.u();
        }
    }

    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        boolean b10 = u2.b(this);
        if (b10) {
            i14 = (i12 - i10) - getPaddingRight();
        } else {
            i14 = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1025k;
        if (!(view == null || view.getVisibility() == 8)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1025k.getLayoutParams();
            if (b10) {
                i16 = marginLayoutParams.rightMargin;
            } else {
                i16 = marginLayoutParams.leftMargin;
            }
            if (b10) {
                i17 = marginLayoutParams.leftMargin;
            } else {
                i17 = marginLayoutParams.rightMargin;
            }
            int d10 = a.d(i14, i16, b10);
            i14 = a.d(d10 + e(this.f1025k, d10, paddingTop, paddingTop2, b10), i17, b10);
        }
        int i18 = i14;
        LinearLayout linearLayout = this.f1028n;
        if (!(linearLayout == null || this.f1027m != null || linearLayout.getVisibility() == 8)) {
            i18 += e(this.f1028n, i18, paddingTop, paddingTop2, b10);
        }
        int i19 = i18;
        View view2 = this.f1027m;
        if (view2 != null) {
            e(view2, i19, paddingTop, paddingTop2, b10);
        }
        if (b10) {
            i15 = getPaddingLeft();
        } else {
            i15 = (i12 - i10) - getPaddingRight();
        }
        ActionMenuView actionMenuView = this.f1178c;
        if (actionMenuView != null) {
            e(actionMenuView, i15, paddingTop, paddingTop2, !b10);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        boolean z10;
        int i13;
        int i14 = 1073741824;
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        } else if (View.MeasureSpec.getMode(i11) != 0) {
            int size = View.MeasureSpec.getSize(i10);
            int i15 = this.f1180e;
            if (i15 <= 0) {
                i15 = View.MeasureSpec.getSize(i11);
            }
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i16 = i15 - paddingTop;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, Integer.MIN_VALUE);
            View view = this.f1025k;
            if (view != null) {
                int c10 = c(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1025k.getLayoutParams();
                paddingLeft = c10 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f1178c;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = c(this.f1178c, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.f1028n;
            if (linearLayout != null && this.f1027m == null) {
                if (this.f1033s) {
                    this.f1028n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f1028n.getMeasuredWidth();
                    if (measuredWidth <= paddingLeft) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        paddingLeft -= measuredWidth;
                    }
                    LinearLayout linearLayout2 = this.f1028n;
                    if (z10) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    linearLayout2.setVisibility(i13);
                } else {
                    paddingLeft = c(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.f1027m;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i17 = layoutParams.width;
                if (i17 != -2) {
                    i12 = 1073741824;
                } else {
                    i12 = Integer.MIN_VALUE;
                }
                if (i17 >= 0) {
                    paddingLeft = Math.min(i17, paddingLeft);
                }
                int i18 = layoutParams.height;
                if (i18 == -2) {
                    i14 = Integer.MIN_VALUE;
                }
                if (i18 >= 0) {
                    i16 = Math.min(i18, i16);
                }
                this.f1027m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i12), View.MeasureSpec.makeMeasureSpec(i16, i14));
            }
            if (this.f1180e <= 0) {
                int childCount = getChildCount();
                int i19 = 0;
                for (int i20 = 0; i20 < childCount; i20++) {
                    int measuredHeight = getChildAt(i20).getMeasuredHeight() + paddingTop;
                    if (measuredHeight > i19) {
                        i19 = measuredHeight;
                    }
                }
                setMeasuredDimension(size, i19);
                return;
            }
            setMeasuredDimension(size, i15);
        } else {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
    }

    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setContentHeight(int i10) {
        this.f1180e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1027m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1027m = view;
        if (!(view == null || (linearLayout = this.f1028n) == null)) {
            removeView(linearLayout);
            this.f1028n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1024j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1023i = charSequence;
        i();
        n0.y0(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f1033s) {
            requestLayout();
        }
        this.f1033s = z10;
    }

    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, c0.a.f8218j);
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i2 v10 = i2.v(context, attributeSet, j.f8473y, i10, 0);
        n0.z0(this, v10.g(j.f8478z));
        this.f1031q = v10.n(j.D, 0);
        this.f1032r = v10.n(j.C, 0);
        this.f1180e = v10.m(j.B, 0);
        this.f1034t = v10.n(j.A, g.f8314d);
        v10.w();
    }
}
