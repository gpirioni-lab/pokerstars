package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.i2;
import androidx.core.view.n0;
import c0.a;
import c0.f;
import c0.g;
import c0.j;

public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a  reason: collision with root package name */
    private i f829a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f830b;

    /* renamed from: c  reason: collision with root package name */
    private RadioButton f831c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f832d;

    /* renamed from: e  reason: collision with root package name */
    private CheckBox f833e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f834f;

    /* renamed from: g  reason: collision with root package name */
    private ImageView f835g;

    /* renamed from: h  reason: collision with root package name */
    private ImageView f836h;

    /* renamed from: i  reason: collision with root package name */
    private LinearLayout f837i;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f838j;

    /* renamed from: k  reason: collision with root package name */
    private int f839k;

    /* renamed from: l  reason: collision with root package name */
    private Context f840l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f841m;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f842n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f843o;

    /* renamed from: p  reason: collision with root package name */
    private LayoutInflater f844p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f845q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.G);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i10) {
        LinearLayout linearLayout = this.f837i;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private void c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(g.f8318h, this, false);
        this.f833e = checkBox;
        a(checkBox);
    }

    private void d() {
        ImageView imageView = (ImageView) getInflater().inflate(g.f8319i, this, false);
        this.f830b = imageView;
        b(imageView, 0);
    }

    private void e() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(g.f8321k, this, false);
        this.f831c = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f844p == null) {
            this.f844p = LayoutInflater.from(getContext());
        }
        return this.f844p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        int i10;
        ImageView imageView = this.f835g;
        if (imageView != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f836h;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f836h.getLayoutParams();
            rect.top += this.f836h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
        }
    }

    public void f(boolean z10, char c10) {
        int i10;
        if (!z10 || !this.f829a.A()) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        if (i10 == 0) {
            this.f834f.setText(this.f829a.h());
        }
        if (this.f834f.getVisibility() != i10) {
            this.f834f.setVisibility(i10);
        }
    }

    public i getItemData() {
        return this.f829a;
    }

    public void initialize(i iVar, int i10) {
        int i11;
        this.f829a = iVar;
        if (iVar.isVisible()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        setVisibility(i11);
        setTitle(iVar.i(this));
        setCheckable(iVar.isCheckable());
        f(iVar.A(), iVar.g());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        n0.z0(this, this.f838j);
        TextView textView = (TextView) findViewById(f.M);
        this.f832d = textView;
        int i10 = this.f839k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f840l, i10);
        }
        this.f834f = (TextView) findViewById(f.F);
        ImageView imageView = (ImageView) findViewById(f.I);
        this.f835g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f842n);
        }
        this.f836h = (ImageView) findViewById(f.f8302r);
        this.f837i = (LinearLayout) findViewById(f.f8296l);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        if (this.f830b != null && this.f841m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f830b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public boolean prefersCondensedTitle() {
        return false;
    }

    public void setCheckable(boolean z10) {
        View view;
        CompoundButton compoundButton;
        if (z10 || this.f831c != null || this.f833e != null) {
            if (this.f829a.m()) {
                if (this.f831c == null) {
                    e();
                }
                compoundButton = this.f831c;
                view = this.f833e;
            } else {
                if (this.f833e == null) {
                    c();
                }
                compoundButton = this.f833e;
                view = this.f831c;
            }
            if (z10) {
                compoundButton.setChecked(this.f829a.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.f833e;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f831c;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f829a.m()) {
            if (this.f831c == null) {
                e();
            }
            compoundButton = this.f831c;
        } else {
            if (this.f833e == null) {
                c();
            }
            compoundButton = this.f833e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f845q = z10;
        this.f841m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        int i10;
        ImageView imageView = this.f836h;
        if (imageView != null) {
            if (this.f843o || !z10) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            imageView.setVisibility(i10);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10;
        if (this.f829a.z() || this.f845q) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || this.f841m) {
            ImageView imageView = this.f830b;
            if (imageView != null || drawable != null || this.f841m) {
                if (imageView == null) {
                    d();
                }
                if (drawable != null || this.f841m) {
                    ImageView imageView2 = this.f830b;
                    if (!z10) {
                        drawable = null;
                    }
                    imageView2.setImageDrawable(drawable);
                    if (this.f830b.getVisibility() != 0) {
                        this.f830b.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.f830b.setVisibility(8);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f832d.setText(charSequence);
            if (this.f832d.getVisibility() != 0) {
                this.f832d.setVisibility(0);
            }
        } else if (this.f832d.getVisibility() != 8) {
            this.f832d.setVisibility(8);
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        i2 v10 = i2.v(getContext(), attributeSet, j.f8360b2, i10, 0);
        this.f838j = v10.g(j.f8371d2);
        this.f839k = v10.n(j.f8366c2, -1);
        this.f841m = v10.a(j.f8376e2, false);
        this.f840l = context;
        this.f842n = v10.g(j.f8381f2);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes((AttributeSet) null, new int[]{16843049}, a.C, 0);
        this.f843o = obtainStyledAttributes.hasValue(0);
        v10.w();
        obtainStyledAttributes.recycle();
    }
}
