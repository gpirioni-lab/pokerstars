package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.view.n0;
import androidx.core.widget.k;
import c0.j;
import d0.a;

public class p {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f1430a;

    /* renamed from: b  reason: collision with root package name */
    private g2 f1431b;

    /* renamed from: c  reason: collision with root package name */
    private g2 f1432c;

    /* renamed from: d  reason: collision with root package name */
    private g2 f1433d;

    /* renamed from: e  reason: collision with root package name */
    private int f1434e = 0;

    public p(@NonNull ImageView imageView) {
        this.f1430a = imageView;
    }

    private boolean a(@NonNull Drawable drawable) {
        if (this.f1433d == null) {
            this.f1433d = new g2();
        }
        g2 g2Var = this.f1433d;
        g2Var.a();
        ColorStateList a10 = k.a(this.f1430a);
        if (a10 != null) {
            g2Var.f1297d = true;
            g2Var.f1294a = a10;
        }
        PorterDuff.Mode b10 = k.b(this.f1430a);
        if (b10 != null) {
            g2Var.f1296c = true;
            g2Var.f1295b = b10;
        }
        if (!g2Var.f1297d && !g2Var.f1296c) {
            return false;
        }
        j.i(drawable, g2Var, this.f1430a.getDrawableState());
        return true;
    }

    private boolean l() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 21) {
            if (this.f1431b != null) {
                return true;
            }
            return false;
        } else if (i10 == 21) {
            return true;
        } else {
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (this.f1430a.getDrawable() != null) {
            this.f1430a.getDrawable().setLevel(this.f1434e);
        }
    }

    /* access modifiers changed from: package-private */
    public void c() {
        Drawable drawable = this.f1430a.getDrawable();
        if (drawable != null) {
            j1.b(drawable);
        }
        if (drawable == null) {
            return;
        }
        if (!l() || !a(drawable)) {
            g2 g2Var = this.f1432c;
            if (g2Var != null) {
                j.i(drawable, g2Var, this.f1430a.getDrawableState());
                return;
            }
            g2 g2Var2 = this.f1431b;
            if (g2Var2 != null) {
                j.i(drawable, g2Var2, this.f1430a.getDrawableState());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public ColorStateList d() {
        g2 g2Var = this.f1432c;
        if (g2Var != null) {
            return g2Var.f1294a;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public PorterDuff.Mode e() {
        g2 g2Var = this.f1432c;
        if (g2Var != null) {
            return g2Var.f1295b;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        if (this.f1430a.getBackground() instanceof RippleDrawable) {
            return false;
        }
        return true;
    }

    public void g(AttributeSet attributeSet, int i10) {
        int n10;
        Context context = this.f1430a.getContext();
        int[] iArr = j.P;
        i2 v10 = i2.v(context, attributeSet, iArr, i10, 0);
        ImageView imageView = this.f1430a;
        n0.t0(imageView, imageView.getContext(), iArr, attributeSet, v10.r(), i10, 0);
        try {
            Drawable drawable = this.f1430a.getDrawable();
            if (!(drawable != null || (n10 = v10.n(j.Q, -1)) == -1 || (drawable = a.b(this.f1430a.getContext(), n10)) == null)) {
                this.f1430a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                j1.b(drawable);
            }
            int i11 = j.R;
            if (v10.s(i11)) {
                k.c(this.f1430a, v10.c(i11));
            }
            int i12 = j.S;
            if (v10.s(i12)) {
                k.d(this.f1430a, j1.e(v10.k(i12, -1), (PorterDuff.Mode) null));
            }
        } finally {
            v10.w();
        }
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull Drawable drawable) {
        this.f1434e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable b10 = a.b(this.f1430a.getContext(), i10);
            if (b10 != null) {
                j1.b(b10);
            }
            this.f1430a.setImageDrawable(b10);
        } else {
            this.f1430a.setImageDrawable((Drawable) null);
        }
        c();
    }

    /* access modifiers changed from: package-private */
    public void j(ColorStateList colorStateList) {
        if (this.f1432c == null) {
            this.f1432c = new g2();
        }
        g2 g2Var = this.f1432c;
        g2Var.f1294a = colorStateList;
        g2Var.f1297d = true;
        c();
    }

    /* access modifiers changed from: package-private */
    public void k(PorterDuff.Mode mode) {
        if (this.f1432c == null) {
            this.f1432c = new g2();
        }
        g2 g2Var = this.f1432c;
        g2Var.f1295b = mode;
        g2Var.f1296c = true;
        c();
    }
}
