package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.n0;
import androidx.core.view.p2;
import androidx.core.view.r2;
import c0.e;
import c0.f;
import c0.h;
import c0.j;

public class m2 implements i1 {

    /* renamed from: a  reason: collision with root package name */
    Toolbar f1364a;

    /* renamed from: b  reason: collision with root package name */
    private int f1365b;

    /* renamed from: c  reason: collision with root package name */
    private View f1366c;

    /* renamed from: d  reason: collision with root package name */
    private View f1367d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f1368e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f1369f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f1370g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1371h;

    /* renamed from: i  reason: collision with root package name */
    CharSequence f1372i;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f1373j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f1374k;

    /* renamed from: l  reason: collision with root package name */
    Window.Callback f1375l;

    /* renamed from: m  reason: collision with root package name */
    boolean f1376m;

    /* renamed from: n  reason: collision with root package name */
    private c f1377n;

    /* renamed from: o  reason: collision with root package name */
    private int f1378o;

    /* renamed from: p  reason: collision with root package name */
    private int f1379p;

    /* renamed from: q  reason: collision with root package name */
    private Drawable f1380q;

    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final androidx.appcompat.view.menu.a f1381a;

        a() {
            this.f1381a = new androidx.appcompat.view.menu.a(m2.this.f1364a.getContext(), 0, 16908332, 0, 0, m2.this.f1372i);
        }

        public void onClick(View view) {
            m2 m2Var = m2.this;
            Window.Callback callback = m2Var.f1375l;
            if (callback != null && m2Var.f1376m) {
                callback.onMenuItemSelected(0, this.f1381a);
            }
        }
    }

    class b extends r2 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1383a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f1384b;

        b(int i10) {
            this.f1384b = i10;
        }

        public void a(View view) {
            this.f1383a = true;
        }

        public void b(View view) {
            if (!this.f1383a) {
                m2.this.f1364a.setVisibility(this.f1384b);
            }
        }

        public void c(View view) {
            m2.this.f1364a.setVisibility(0);
        }
    }

    public m2(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, h.f8331a, e.f8272n);
    }

    private void G(CharSequence charSequence) {
        this.f1372i = charSequence;
        if ((this.f1365b & 8) != 0) {
            this.f1364a.setTitle(charSequence);
            if (this.f1371h) {
                n0.y0(this.f1364a.getRootView(), charSequence);
            }
        }
    }

    private void H() {
        if ((this.f1365b & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.f1374k)) {
            this.f1364a.setNavigationContentDescription(this.f1379p);
        } else {
            this.f1364a.setNavigationContentDescription(this.f1374k);
        }
    }

    private void I() {
        if ((this.f1365b & 4) != 0) {
            Toolbar toolbar = this.f1364a;
            Drawable drawable = this.f1370g;
            if (drawable == null) {
                drawable = this.f1380q;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f1364a.setNavigationIcon((Drawable) null);
    }

    private void J() {
        Drawable drawable;
        int i10 = this.f1365b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) != 0) {
            drawable = this.f1369f;
            if (drawable == null) {
                drawable = this.f1368e;
            }
        } else {
            drawable = this.f1368e;
        }
        this.f1364a.setLogo(drawable);
    }

    private int z() {
        if (this.f1364a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1380q = this.f1364a.getNavigationIcon();
        return 15;
    }

    public void A(View view) {
        View view2 = this.f1367d;
        if (!(view2 == null || (this.f1365b & 16) == 0)) {
            this.f1364a.removeView(view2);
        }
        this.f1367d = view;
        if (view != null && (this.f1365b & 16) != 0) {
            this.f1364a.addView(view);
        }
    }

    public void B(int i10) {
        if (i10 != this.f1379p) {
            this.f1379p = i10;
            if (TextUtils.isEmpty(this.f1364a.getNavigationContentDescription())) {
                o(this.f1379p);
            }
        }
    }

    public void C(Drawable drawable) {
        this.f1369f = drawable;
        J();
    }

    public void D(CharSequence charSequence) {
        this.f1374k = charSequence;
        H();
    }

    public void E(CharSequence charSequence) {
        this.f1373j = charSequence;
        if ((this.f1365b & 8) != 0) {
            this.f1364a.setSubtitle(charSequence);
        }
    }

    public void F(CharSequence charSequence) {
        this.f1371h = true;
        G(charSequence);
    }

    public boolean a() {
        return this.f1364a.canShowOverflowMenu();
    }

    public boolean b() {
        return this.f1364a.hideOverflowMenu();
    }

    public boolean c() {
        return this.f1364a.showOverflowMenu();
    }

    public void collapseActionView() {
        this.f1364a.collapseActionView();
    }

    public void d(Menu menu, m.a aVar) {
        if (this.f1377n == null) {
            c cVar = new c(this.f1364a.getContext());
            this.f1377n = cVar;
            cVar.h(f.f8291g);
        }
        this.f1377n.setCallback(aVar);
        this.f1364a.setMenu((g) menu, this.f1377n);
    }

    public boolean e() {
        return this.f1364a.isOverflowMenuShowing();
    }

    public void f() {
        this.f1376m = true;
    }

    public boolean g() {
        return this.f1364a.isOverflowMenuShowPending();
    }

    public Context getContext() {
        return this.f1364a.getContext();
    }

    public CharSequence getTitle() {
        return this.f1364a.getTitle();
    }

    public boolean h() {
        return this.f1364a.hasExpandedActionView();
    }

    public void i(int i10) {
        View view;
        int i11 = this.f1365b ^ i10;
        this.f1365b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    H();
                }
                I();
            }
            if ((i11 & 3) != 0) {
                J();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f1364a.setTitle(this.f1372i);
                    this.f1364a.setSubtitle(this.f1373j);
                } else {
                    this.f1364a.setTitle((CharSequence) null);
                    this.f1364a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) != 0 && (view = this.f1367d) != null) {
                if ((i10 & 16) != 0) {
                    this.f1364a.addView(view);
                } else {
                    this.f1364a.removeView(view);
                }
            }
        }
    }

    public Menu j() {
        return this.f1364a.getMenu();
    }

    public int k() {
        return this.f1378o;
    }

    public p2 l(int i10, long j10) {
        float f10;
        p2 e10 = n0.e(this.f1364a);
        if (i10 == 0) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        return e10.b(f10).f(j10).h(new b(i10));
    }

    public ViewGroup m() {
        return this.f1364a;
    }

    public void n(boolean z10) {
    }

    public void o(int i10) {
        D(i10 == 0 ? null : getContext().getString(i10));
    }

    public void p() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    public void q(boolean z10) {
        this.f1364a.setCollapsible(z10);
    }

    public void r() {
        this.f1364a.dismissPopupMenus();
    }

    public void s(a2 a2Var) {
        Toolbar toolbar;
        View view = this.f1366c;
        if (view != null && view.getParent() == (toolbar = this.f1364a)) {
            toolbar.removeView(this.f1366c);
        }
        this.f1366c = a2Var;
        if (a2Var != null && this.f1378o == 2) {
            this.f1364a.addView(a2Var, 0);
            Toolbar.g gVar = (Toolbar.g) this.f1366c.getLayoutParams();
            gVar.width = -2;
            gVar.height = -2;
            gVar.f555a = 8388691;
            a2Var.setAllowCollapse(true);
        }
    }

    public void setIcon(int i10) {
        setIcon(i10 != 0 ? d0.a.b(getContext(), i10) : null);
    }

    public void setWindowCallback(Window.Callback callback) {
        this.f1375l = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f1371h) {
            G(charSequence);
        }
    }

    public void t(int i10) {
        C(i10 != 0 ? d0.a.b(getContext(), i10) : null);
    }

    public void u(m.a aVar, g.a aVar2) {
        this.f1364a.setMenuCallbacks(aVar, aVar2);
    }

    public void v(int i10) {
        this.f1364a.setVisibility(i10);
    }

    public int w() {
        return this.f1365b;
    }

    public void x() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    public void y(Drawable drawable) {
        this.f1370g = drawable;
        I();
    }

    public m2(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f1378o = 0;
        this.f1379p = 0;
        this.f1364a = toolbar;
        this.f1372i = toolbar.getTitle();
        this.f1373j = toolbar.getSubtitle();
        this.f1371h = this.f1372i != null;
        this.f1370g = toolbar.getNavigationIcon();
        i2 v10 = i2.v(toolbar.getContext(), (AttributeSet) null, j.f8351a, c0.a.f8211c, 0);
        this.f1380q = v10.g(j.f8408l);
        if (z10) {
            CharSequence p10 = v10.p(j.f8438r);
            if (!TextUtils.isEmpty(p10)) {
                F(p10);
            }
            CharSequence p11 = v10.p(j.f8428p);
            if (!TextUtils.isEmpty(p11)) {
                E(p11);
            }
            Drawable g10 = v10.g(j.f8418n);
            if (g10 != null) {
                C(g10);
            }
            Drawable g11 = v10.g(j.f8413m);
            if (g11 != null) {
                setIcon(g11);
            }
            if (this.f1370g == null && (drawable = this.f1380q) != null) {
                y(drawable);
            }
            i(v10.k(j.f8388h, 0));
            int n10 = v10.n(j.f8383g, 0);
            if (n10 != 0) {
                A(LayoutInflater.from(this.f1364a.getContext()).inflate(n10, this.f1364a, false));
                i(this.f1365b | 16);
            }
            int m10 = v10.m(j.f8398j, 0);
            if (m10 > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1364a.getLayoutParams();
                layoutParams.height = m10;
                this.f1364a.setLayoutParams(layoutParams);
            }
            int e10 = v10.e(j.f8378f, -1);
            int e11 = v10.e(j.f8373e, -1);
            if (e10 >= 0 || e11 >= 0) {
                this.f1364a.setContentInsetsRelative(Math.max(e10, 0), Math.max(e11, 0));
            }
            int n11 = v10.n(j.f8443s, 0);
            if (n11 != 0) {
                Toolbar toolbar2 = this.f1364a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), n11);
            }
            int n12 = v10.n(j.f8433q, 0);
            if (n12 != 0) {
                Toolbar toolbar3 = this.f1364a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), n12);
            }
            int n13 = v10.n(j.f8423o, 0);
            if (n13 != 0) {
                this.f1364a.setPopupTheme(n13);
            }
        } else {
            this.f1365b = z();
        }
        v10.w();
        B(i10);
        this.f1374k = this.f1364a.getNavigationContentDescription();
        this.f1364a.setNavigationOnClickListener(new a());
    }

    public void setIcon(Drawable drawable) {
        this.f1368e = drawable;
        J();
    }
}
