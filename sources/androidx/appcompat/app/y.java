package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.appcompat.app.a;
import androidx.appcompat.view.b;
import androidx.appcompat.view.h;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a2;
import androidx.appcompat.widget.i1;
import androidx.core.view.n0;
import androidx.core.view.p2;
import androidx.core.view.q2;
import androidx.core.view.r2;
import androidx.core.view.s2;
import c0.f;
import c0.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public class y extends a implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;
    final q2 B = new a();
    final q2 C = new b();
    final s2 D = new c();

    /* renamed from: a  reason: collision with root package name */
    Context f713a;

    /* renamed from: b  reason: collision with root package name */
    private Context f714b;

    /* renamed from: c  reason: collision with root package name */
    private Activity f715c;

    /* renamed from: d  reason: collision with root package name */
    ActionBarOverlayLayout f716d;

    /* renamed from: e  reason: collision with root package name */
    ActionBarContainer f717e;

    /* renamed from: f  reason: collision with root package name */
    i1 f718f;

    /* renamed from: g  reason: collision with root package name */
    ActionBarContextView f719g;

    /* renamed from: h  reason: collision with root package name */
    View f720h;

    /* renamed from: i  reason: collision with root package name */
    a2 f721i;

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<Object> f722j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private int f723k = -1;

    /* renamed from: l  reason: collision with root package name */
    private boolean f724l;

    /* renamed from: m  reason: collision with root package name */
    d f725m;

    /* renamed from: n  reason: collision with root package name */
    androidx.appcompat.view.b f726n;

    /* renamed from: o  reason: collision with root package name */
    b.a f727o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f728p;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<a.b> f729q = new ArrayList<>();

    /* renamed from: r  reason: collision with root package name */
    private boolean f730r;

    /* renamed from: s  reason: collision with root package name */
    private int f731s = 0;

    /* renamed from: t  reason: collision with root package name */
    boolean f732t = true;

    /* renamed from: u  reason: collision with root package name */
    boolean f733u;

    /* renamed from: v  reason: collision with root package name */
    boolean f734v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f735w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f736x = true;

    /* renamed from: y  reason: collision with root package name */
    h f737y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f738z;

    class a extends r2 {
        a() {
        }

        public void b(View view) {
            View view2;
            y yVar = y.this;
            if (yVar.f732t && (view2 = yVar.f720h) != null) {
                view2.setTranslationY(0.0f);
                y.this.f717e.setTranslationY(0.0f);
            }
            y.this.f717e.setVisibility(8);
            y.this.f717e.setTransitioning(false);
            y yVar2 = y.this;
            yVar2.f737y = null;
            yVar2.B();
            ActionBarOverlayLayout actionBarOverlayLayout = y.this.f716d;
            if (actionBarOverlayLayout != null) {
                n0.s0(actionBarOverlayLayout);
            }
        }
    }

    class b extends r2 {
        b() {
        }

        public void b(View view) {
            y yVar = y.this;
            yVar.f737y = null;
            yVar.f717e.requestLayout();
        }
    }

    class c implements s2 {
        c() {
        }

        public void a(View view) {
            ((View) y.this.f717e.getParent()).invalidate();
        }
    }

    public class d extends androidx.appcompat.view.b implements g.a {

        /* renamed from: c  reason: collision with root package name */
        private final Context f742c;

        /* renamed from: d  reason: collision with root package name */
        private final g f743d;

        /* renamed from: e  reason: collision with root package name */
        private b.a f744e;

        /* renamed from: f  reason: collision with root package name */
        private WeakReference<View> f745f;

        public d(Context context, b.a aVar) {
            this.f742c = context;
            this.f744e = aVar;
            g defaultShowAsAction = new g(context).setDefaultShowAsAction(1);
            this.f743d = defaultShowAsAction;
            defaultShowAsAction.setCallback(this);
        }

        public void a() {
            y yVar = y.this;
            if (yVar.f725m == this) {
                if (!y.A(yVar.f733u, yVar.f734v, false)) {
                    y yVar2 = y.this;
                    yVar2.f726n = this;
                    yVar2.f727o = this.f744e;
                } else {
                    this.f744e.a(this);
                }
                this.f744e = null;
                y.this.z(false);
                y.this.f719g.g();
                y yVar3 = y.this;
                yVar3.f716d.setHideOnContentScrollEnabled(yVar3.A);
                y.this.f725m = null;
            }
        }

        public View b() {
            WeakReference<View> weakReference = this.f745f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        public Menu c() {
            return this.f743d;
        }

        public MenuInflater d() {
            return new androidx.appcompat.view.g(this.f742c);
        }

        public CharSequence e() {
            return y.this.f719g.getSubtitle();
        }

        public CharSequence g() {
            return y.this.f719g.getTitle();
        }

        public void i() {
            if (y.this.f725m == this) {
                this.f743d.stopDispatchingItemsChanged();
                try {
                    this.f744e.d(this, this.f743d);
                } finally {
                    this.f743d.startDispatchingItemsChanged();
                }
            }
        }

        public boolean j() {
            return y.this.f719g.j();
        }

        public void k(View view) {
            y.this.f719g.setCustomView(view);
            this.f745f = new WeakReference<>(view);
        }

        public void l(int i10) {
            m(y.this.f713a.getResources().getString(i10));
        }

        public void m(CharSequence charSequence) {
            y.this.f719g.setSubtitle(charSequence);
        }

        public void o(int i10) {
            p(y.this.f713a.getResources().getString(i10));
        }

        public boolean onMenuItemSelected(@NonNull g gVar, @NonNull MenuItem menuItem) {
            b.a aVar = this.f744e;
            if (aVar != null) {
                return aVar.c(this, menuItem);
            }
            return false;
        }

        public void onMenuModeChange(@NonNull g gVar) {
            if (this.f744e != null) {
                i();
                y.this.f719g.l();
            }
        }

        public void p(CharSequence charSequence) {
            y.this.f719g.setTitle(charSequence);
        }

        public void q(boolean z10) {
            super.q(z10);
            y.this.f719g.setTitleOptional(z10);
        }

        public boolean r() {
            this.f743d.stopDispatchingItemsChanged();
            try {
                return this.f744e.b(this, this.f743d);
            } finally {
                this.f743d.startDispatchingItemsChanged();
            }
        }
    }

    public y(Activity activity, boolean z10) {
        this.f715c = activity;
        View decorView = activity.getWindow().getDecorView();
        H(decorView);
        if (!z10) {
            this.f720h = decorView.findViewById(16908290);
        }
    }

    static boolean A(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return !z10 && !z11;
    }

    private i1 E(View view) {
        String str;
        if (view instanceof i1) {
            return (i1) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        if (view != null) {
            str = view.getClass().getSimpleName();
        } else {
            str = "null";
        }
        sb2.append(str);
        throw new IllegalStateException(sb2.toString());
    }

    private void G() {
        if (this.f735w) {
            this.f735w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f716d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            O(false);
        }
    }

    private void H(View view) {
        boolean z10;
        boolean z11;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(f.f8300p);
        this.f716d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f718f = E(view.findViewById(f.f8285a));
        this.f719g = (ActionBarContextView) view.findViewById(f.f8290f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(f.f8287c);
        this.f717e = actionBarContainer;
        i1 i1Var = this.f718f;
        if (i1Var == null || this.f719g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f713a = i1Var.getContext();
        if ((this.f718f.w() & 4) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f724l = true;
        }
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(this.f713a);
        if (b10.a() || z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        v(z11);
        K(b10.g());
        TypedArray obtainStyledAttributes = this.f713a.obtainStyledAttributes((AttributeSet) null, j.f8351a, c0.a.f8211c, 0);
        if (obtainStyledAttributes.getBoolean(j.f8403k, false)) {
            L(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(j.f8393i, 0);
        if (dimensionPixelSize != 0) {
            J((float) dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    private void K(boolean z10) {
        boolean z11;
        boolean z12;
        this.f730r = z10;
        if (!z10) {
            this.f718f.s((a2) null);
            this.f717e.setTabContainer(this.f721i);
        } else {
            this.f717e.setTabContainer((a2) null);
            this.f718f.s(this.f721i);
        }
        boolean z13 = true;
        if (F() == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        a2 a2Var = this.f721i;
        if (a2Var != null) {
            if (z11) {
                a2Var.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f716d;
                if (actionBarOverlayLayout != null) {
                    n0.s0(actionBarOverlayLayout);
                }
            } else {
                a2Var.setVisibility(8);
            }
        }
        i1 i1Var = this.f718f;
        if (this.f730r || !z11) {
            z12 = false;
        } else {
            z12 = true;
        }
        i1Var.q(z12);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f716d;
        if (this.f730r || !z11) {
            z13 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z13);
    }

    private boolean M() {
        return n0.Z(this.f717e);
    }

    private void N() {
        if (!this.f735w) {
            this.f735w = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f716d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            O(false);
        }
    }

    private void O(boolean z10) {
        if (A(this.f733u, this.f734v, this.f735w)) {
            if (!this.f736x) {
                this.f736x = true;
                D(z10);
            }
        } else if (this.f736x) {
            this.f736x = false;
            C(z10);
        }
    }

    /* access modifiers changed from: package-private */
    public void B() {
        b.a aVar = this.f727o;
        if (aVar != null) {
            aVar.a(this.f726n);
            this.f726n = null;
            this.f727o = null;
        }
    }

    public void C(boolean z10) {
        View view;
        h hVar = this.f737y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f731s != 0 || (!this.f738z && !z10)) {
            this.B.b((View) null);
            return;
        }
        this.f717e.setAlpha(1.0f);
        this.f717e.setTransitioning(true);
        h hVar2 = new h();
        float f10 = (float) (-this.f717e.getHeight());
        if (z10) {
            int[] iArr = {0, 0};
            this.f717e.getLocationInWindow(iArr);
            f10 -= (float) iArr[1];
        }
        p2 m10 = n0.e(this.f717e).m(f10);
        m10.k(this.D);
        hVar2.c(m10);
        if (this.f732t && (view = this.f720h) != null) {
            hVar2.c(n0.e(view).m(f10));
        }
        hVar2.f(E);
        hVar2.e(250);
        hVar2.g(this.B);
        this.f737y = hVar2;
        hVar2.h();
    }

    public void D(boolean z10) {
        View view;
        View view2;
        h hVar = this.f737y;
        if (hVar != null) {
            hVar.a();
        }
        this.f717e.setVisibility(0);
        if (this.f731s != 0 || (!this.f738z && !z10)) {
            this.f717e.setAlpha(1.0f);
            this.f717e.setTranslationY(0.0f);
            if (this.f732t && (view = this.f720h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b((View) null);
        } else {
            this.f717e.setTranslationY(0.0f);
            float f10 = (float) (-this.f717e.getHeight());
            if (z10) {
                int[] iArr = {0, 0};
                this.f717e.getLocationInWindow(iArr);
                f10 -= (float) iArr[1];
            }
            this.f717e.setTranslationY(f10);
            h hVar2 = new h();
            p2 m10 = n0.e(this.f717e).m(0.0f);
            m10.k(this.D);
            hVar2.c(m10);
            if (this.f732t && (view2 = this.f720h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(n0.e(this.f720h).m(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250);
            hVar2.g(this.C);
            this.f737y = hVar2;
            hVar2.h();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f716d;
        if (actionBarOverlayLayout != null) {
            n0.s0(actionBarOverlayLayout);
        }
    }

    public int F() {
        return this.f718f.k();
    }

    public void I(int i10, int i11) {
        int w10 = this.f718f.w();
        if ((i11 & 4) != 0) {
            this.f724l = true;
        }
        this.f718f.i((i10 & i11) | ((~i11) & w10));
    }

    public void J(float f10) {
        n0.D0(this.f717e, f10);
    }

    public void L(boolean z10) {
        if (!z10 || this.f716d.q()) {
            this.A = z10;
            this.f716d.setHideOnContentScrollEnabled(z10);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    public void a() {
        if (this.f734v) {
            this.f734v = false;
            O(true);
        }
    }

    public void b() {
    }

    public void c(boolean z10) {
        this.f732t = z10;
    }

    public void d() {
        if (!this.f734v) {
            this.f734v = true;
            O(true);
        }
    }

    public void e() {
        h hVar = this.f737y;
        if (hVar != null) {
            hVar.a();
            this.f737y = null;
        }
    }

    public boolean g() {
        i1 i1Var = this.f718f;
        if (i1Var == null || !i1Var.h()) {
            return false;
        }
        this.f718f.collapseActionView();
        return true;
    }

    public void h(boolean z10) {
        if (z10 != this.f728p) {
            this.f728p = z10;
            int size = this.f729q.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f729q.get(i10).onMenuVisibilityChanged(z10);
            }
        }
    }

    public int i() {
        return this.f718f.w();
    }

    public Context j() {
        if (this.f714b == null) {
            TypedValue typedValue = new TypedValue();
            this.f713a.getTheme().resolveAttribute(c0.a.f8215g, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f714b = new ContextThemeWrapper(this.f713a, i10);
            } else {
                this.f714b = this.f713a;
            }
        }
        return this.f714b;
    }

    public void l(Configuration configuration) {
        K(androidx.appcompat.view.a.b(this.f713a).g());
    }

    public boolean n(int i10, KeyEvent keyEvent) {
        Menu c10;
        int i11;
        d dVar = this.f725m;
        if (dVar == null || (c10 = dVar.c()) == null) {
            return false;
        }
        if (keyEvent != null) {
            i11 = keyEvent.getDeviceId();
        } else {
            i11 = -1;
        }
        boolean z10 = true;
        if (KeyCharacterMap.load(i11).getKeyboardType() == 1) {
            z10 = false;
        }
        c10.setQwertyMode(z10);
        return c10.performShortcut(i10, keyEvent, 0);
    }

    public void onWindowVisibilityChanged(int i10) {
        this.f731s = i10;
    }

    public void q(boolean z10) {
        if (!this.f724l) {
            r(z10);
        }
    }

    public void r(boolean z10) {
        I(z10 ? 4 : 0, 4);
    }

    public void s(boolean z10) {
        I(z10 ? 8 : 0, 8);
    }

    public void t(int i10) {
        this.f718f.o(i10);
    }

    public void u(Drawable drawable) {
        this.f718f.y(drawable);
    }

    public void v(boolean z10) {
        this.f718f.n(z10);
    }

    public void w(boolean z10) {
        h hVar;
        this.f738z = z10;
        if (!z10 && (hVar = this.f737y) != null) {
            hVar.a();
        }
    }

    public void x(CharSequence charSequence) {
        this.f718f.setWindowTitle(charSequence);
    }

    public androidx.appcompat.view.b y(b.a aVar) {
        d dVar = this.f725m;
        if (dVar != null) {
            dVar.a();
        }
        this.f716d.setHideOnContentScrollEnabled(false);
        this.f719g.k();
        d dVar2 = new d(this.f719g.getContext(), aVar);
        if (!dVar2.r()) {
            return null;
        }
        this.f725m = dVar2;
        dVar2.i();
        this.f719g.h(dVar2);
        z(true);
        return dVar2;
    }

    public void z(boolean z10) {
        p2 p2Var;
        p2 p2Var2;
        if (z10) {
            N();
        } else {
            G();
        }
        if (M()) {
            if (z10) {
                p2Var = this.f718f.l(4, 100);
                p2Var2 = this.f719g.f(0, 200);
            } else {
                p2Var2 = this.f718f.l(0, 200);
                p2Var = this.f719g.f(8, 100);
            }
            h hVar = new h();
            hVar.d(p2Var, p2Var2);
            hVar.h();
        } else if (z10) {
            this.f718f.v(4);
            this.f719g.setVisibility(0);
        } else {
            this.f718f.v(0);
            this.f719g.setVisibility(8);
        }
    }

    public y(Dialog dialog) {
        H(dialog.getWindow().getDecorView());
    }
}
