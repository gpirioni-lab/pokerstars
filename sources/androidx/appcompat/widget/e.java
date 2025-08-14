package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n0;
import c0.j;

class e {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f1277a;

    /* renamed from: b  reason: collision with root package name */
    private final j f1278b;

    /* renamed from: c  reason: collision with root package name */
    private int f1279c = -1;

    /* renamed from: d  reason: collision with root package name */
    private g2 f1280d;

    /* renamed from: e  reason: collision with root package name */
    private g2 f1281e;

    /* renamed from: f  reason: collision with root package name */
    private g2 f1282f;

    e(@NonNull View view) {
        this.f1277a = view;
        this.f1278b = j.b();
    }

    private boolean a(@NonNull Drawable drawable) {
        if (this.f1282f == null) {
            this.f1282f = new g2();
        }
        g2 g2Var = this.f1282f;
        g2Var.a();
        ColorStateList v10 = n0.v(this.f1277a);
        if (v10 != null) {
            g2Var.f1297d = true;
            g2Var.f1294a = v10;
        }
        PorterDuff.Mode w10 = n0.w(this.f1277a);
        if (w10 != null) {
            g2Var.f1296c = true;
            g2Var.f1295b = w10;
        }
        if (!g2Var.f1297d && !g2Var.f1296c) {
            return false;
        }
        j.i(drawable, g2Var, this.f1277a.getDrawableState());
        return true;
    }

    private boolean k() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 21) {
            if (this.f1280d != null) {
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
        Drawable background = this.f1277a.getBackground();
        if (background == null) {
            return;
        }
        if (!k() || !a(background)) {
            g2 g2Var = this.f1281e;
            if (g2Var != null) {
                j.i(background, g2Var, this.f1277a.getDrawableState());
                return;
            }
            g2 g2Var2 = this.f1280d;
            if (g2Var2 != null) {
                j.i(background, g2Var2, this.f1277a.getDrawableState());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public ColorStateList c() {
        g2 g2Var = this.f1281e;
        if (g2Var != null) {
            return g2Var.f1294a;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public PorterDuff.Mode d() {
        g2 g2Var = this.f1281e;
        if (g2Var != null) {
            return g2Var.f1295b;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void e(@Nullable AttributeSet attributeSet, int i10) {
        Context context = this.f1277a.getContext();
        int[] iArr = j.U3;
        i2 v10 = i2.v(context, attributeSet, iArr, i10, 0);
        View view = this.f1277a;
        n0.t0(view, view.getContext(), iArr, attributeSet, v10.r(), i10, 0);
        try {
            int i11 = j.V3;
            if (v10.s(i11)) {
                this.f1279c = v10.n(i11, -1);
                ColorStateList f10 = this.f1278b.f(this.f1277a.getContext(), this.f1279c);
                if (f10 != null) {
                    h(f10);
                }
            }
            int i12 = j.W3;
            if (v10.s(i12)) {
                n0.A0(this.f1277a, v10.c(i12));
            }
            int i13 = j.X3;
            if (v10.s(i13)) {
                n0.B0(this.f1277a, j1.e(v10.k(i13, -1), (PorterDuff.Mode) null));
            }
        } finally {
            v10.w();
        }
    }

    /* access modifiers changed from: package-private */
    public void f(Drawable drawable) {
        this.f1279c = -1;
        h((ColorStateList) null);
        b();
    }

    /* access modifiers changed from: package-private */
    public void g(int i10) {
        ColorStateList colorStateList;
        this.f1279c = i10;
        j jVar = this.f1278b;
        if (jVar != null) {
            colorStateList = jVar.f(this.f1277a.getContext(), i10);
        } else {
            colorStateList = null;
        }
        h(colorStateList);
        b();
    }

    /* access modifiers changed from: package-private */
    public void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1280d == null) {
                this.f1280d = new g2();
            }
            g2 g2Var = this.f1280d;
            g2Var.f1294a = colorStateList;
            g2Var.f1297d = true;
        } else {
            this.f1280d = null;
        }
        b();
    }

    /* access modifiers changed from: package-private */
    public void i(ColorStateList colorStateList) {
        if (this.f1281e == null) {
            this.f1281e = new g2();
        }
        g2 g2Var = this.f1281e;
        g2Var.f1294a = colorStateList;
        g2Var.f1297d = true;
        b();
    }

    /* access modifiers changed from: package-private */
    public void j(PorterDuff.Mode mode) {
        if (this.f1281e == null) {
            this.f1281e = new g2();
        }
        g2 g2Var = this.f1281e;
        g2Var.f1295b = mode;
        g2Var.f1296c = true;
        b();
    }
}
