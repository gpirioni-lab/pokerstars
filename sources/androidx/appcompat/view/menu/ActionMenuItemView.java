package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.n1;
import androidx.appcompat.widget.o2;
import c0.j;

public class ActionMenuItemView extends AppCompatTextView implements n.a, View.OnClickListener, ActionMenuView.a {

    /* renamed from: a  reason: collision with root package name */
    i f814a;

    /* renamed from: b  reason: collision with root package name */
    private CharSequence f815b;

    /* renamed from: c  reason: collision with root package name */
    private Drawable f816c;

    /* renamed from: d  reason: collision with root package name */
    g.b f817d;

    /* renamed from: e  reason: collision with root package name */
    private n1 f818e;

    /* renamed from: f  reason: collision with root package name */
    b f819f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f820g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f821h;

    /* renamed from: i  reason: collision with root package name */
    private int f822i;

    /* renamed from: j  reason: collision with root package name */
    private int f823j;

    /* renamed from: k  reason: collision with root package name */
    private int f824k;

    private class a extends n1 {
        public a() {
            super(ActionMenuItemView.this);
        }

        public p b() {
            b bVar = ActionMenuItemView.this.f819f;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        /* access modifiers changed from: protected */
        public boolean c() {
            p b10;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            g.b bVar = actionMenuItemView.f817d;
            if (bVar == null || !bVar.a(actionMenuItemView.f814a) || (b10 = b()) == null || !b10.a()) {
                return false;
            }
            return true;
        }
    }

    public static abstract class b {
        public abstract p a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean d() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 >= 480 || ((i10 >= 640 && i11 >= 480) || configuration.orientation == 2)) {
            return true;
        }
        return false;
    }

    private void e() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f815b);
        if (this.f816c != null && (!this.f814a.B() || (!this.f820g && !this.f821h))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        CharSequence charSequence3 = null;
        if (z12) {
            charSequence = this.f815b;
        } else {
            charSequence = null;
        }
        setText(charSequence);
        CharSequence contentDescription = this.f814a.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            if (z12) {
                charSequence2 = null;
            } else {
                charSequence2 = this.f814a.getTitle();
            }
            setContentDescription(charSequence2);
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f814a.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            if (!z12) {
                charSequence3 = this.f814a.getTitle();
            }
            o2.a(this, charSequence3);
            return;
        }
        o2.a(this, tooltipText);
    }

    public boolean a() {
        return c();
    }

    public boolean b() {
        return c() && this.f814a.getIcon() == null;
    }

    public boolean c() {
        return !TextUtils.isEmpty(getText());
    }

    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    public i getItemData() {
        return this.f814a;
    }

    public void initialize(i iVar, int i10) {
        int i11;
        this.f814a = iVar;
        setIcon(iVar.getIcon());
        setTitle(iVar.i(this));
        setId(iVar.getItemId());
        if (iVar.isVisible()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        setVisibility(i11);
        setEnabled(iVar.isEnabled());
        if (iVar.hasSubMenu() && this.f818e == null) {
            this.f818e = new a();
        }
    }

    public void onClick(View view) {
        g.b bVar = this.f817d;
        if (bVar != null) {
            bVar.a(this.f814a);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f820g = d();
        e();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        boolean c10 = c();
        if (c10 && (i13 = this.f823j) >= 0) {
            super.setPadding(i13, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        if (mode == Integer.MIN_VALUE) {
            i12 = Math.min(size, this.f822i);
        } else {
            i12 = this.f822i;
        }
        if (mode != 1073741824 && this.f822i > 0 && measuredWidth < i12) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
        }
        if (!c10 && this.f816c != null) {
            super.setPadding((getMeasuredWidth() - this.f816c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState((Parcelable) null);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        n1 n1Var;
        if (!this.f814a.hasSubMenu() || (n1Var = this.f818e) == null || !n1Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public boolean prefersCondensedTitle() {
        return true;
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f821h != z10) {
            this.f821h = z10;
            i iVar = this.f814a;
            if (iVar != null) {
                iVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f816c = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f824k;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (((float) intrinsicHeight) * (((float) i10) / ((float) intrinsicWidth)));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (((float) intrinsicWidth) * (((float) i10) / ((float) intrinsicHeight)));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        e();
    }

    public void setItemInvoker(g.b bVar) {
        this.f817d = bVar;
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f823j = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(b bVar) {
        this.f819f = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f815b = charSequence;
        e();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f820g = d();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f8458v, i10, 0);
        this.f822i = obtainStyledAttributes.getDimensionPixelSize(j.f8463w, 0);
        obtainStyledAttributes.recycle();
        this.f824k = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f823j = -1;
        setSaveEnabled(false);
    }
}
