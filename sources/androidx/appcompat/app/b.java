package androidx.appcompat.app;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

public class b implements DrawerLayout.e {

    /* renamed from: a  reason: collision with root package name */
    private final C0014b f556a;

    /* renamed from: b  reason: collision with root package name */
    private final DrawerLayout f557b;

    /* renamed from: c  reason: collision with root package name */
    private e0.d f558c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f559d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f560e;

    /* renamed from: f  reason: collision with root package name */
    boolean f561f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f562g;

    /* renamed from: h  reason: collision with root package name */
    private final int f563h;

    /* renamed from: i  reason: collision with root package name */
    private final int f564i;

    /* renamed from: j  reason: collision with root package name */
    View.OnClickListener f565j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f566k;

    class a implements View.OnClickListener {
        a() {
        }

        public void onClick(View view) {
            b bVar = b.this;
            if (bVar.f561f) {
                bVar.o();
                return;
            }
            View.OnClickListener onClickListener = bVar.f565j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.b$b  reason: collision with other inner class name */
    public interface C0014b {
        Context a();

        boolean b();

        void c(Drawable drawable, int i10);

        Drawable d();

        void e(int i10);
    }

    public interface c {
        @Nullable
        C0014b getDrawerToggleDelegate();
    }

    private static class d implements C0014b {

        /* renamed from: a  reason: collision with root package name */
        private final Activity f568a;

        @RequiresApi
        static class a {
            static void a(ActionBar actionBar, int i10) {
                actionBar.setHomeActionContentDescription(i10);
            }

            static void b(ActionBar actionBar, Drawable drawable) {
                actionBar.setHomeAsUpIndicator(drawable);
            }
        }

        d(Activity activity) {
            this.f568a = activity;
        }

        public Context a() {
            ActionBar actionBar = this.f568a.getActionBar();
            if (actionBar != null) {
                return actionBar.getThemedContext();
            }
            return this.f568a;
        }

        public boolean b() {
            ActionBar actionBar = this.f568a.getActionBar();
            if (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) {
                return false;
            }
            return true;
        }

        public void c(Drawable drawable, int i10) {
            ActionBar actionBar = this.f568a.getActionBar();
            if (actionBar != null) {
                a.b(actionBar, drawable);
                a.a(actionBar, i10);
            }
        }

        public Drawable d() {
            TypedArray obtainStyledAttributes = a().obtainStyledAttributes((AttributeSet) null, new int[]{16843531}, 16843470, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            return drawable;
        }

        public void e(int i10) {
            ActionBar actionBar = this.f568a.getActionBar();
            if (actionBar != null) {
                a.a(actionBar, i10);
            }
        }
    }

    static class e implements C0014b {

        /* renamed from: a  reason: collision with root package name */
        final Toolbar f569a;

        /* renamed from: b  reason: collision with root package name */
        final Drawable f570b;

        /* renamed from: c  reason: collision with root package name */
        final CharSequence f571c;

        e(Toolbar toolbar) {
            this.f569a = toolbar;
            this.f570b = toolbar.getNavigationIcon();
            this.f571c = toolbar.getNavigationContentDescription();
        }

        public Context a() {
            return this.f569a.getContext();
        }

        public boolean b() {
            return true;
        }

        public void c(Drawable drawable, int i10) {
            this.f569a.setNavigationIcon(drawable);
            e(i10);
        }

        public Drawable d() {
            return this.f570b;
        }

        public void e(int i10) {
            if (i10 == 0) {
                this.f569a.setNavigationContentDescription(this.f571c);
            } else {
                this.f569a.setNavigationContentDescription(i10);
            }
        }
    }

    public b(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, int i10, int i11) {
        this(activity, toolbar, drawerLayout, (e0.d) null, i10, i11);
    }

    private void l(float f10) {
        if (f10 == 1.0f) {
            this.f558c.setVerticalMirror(true);
        } else if (f10 == 0.0f) {
            this.f558c.setVerticalMirror(false);
        }
        this.f558c.setProgress(f10);
    }

    public void a(View view) {
        l(1.0f);
        if (this.f561f) {
            g(this.f564i);
        }
    }

    public void b(View view) {
        l(0.0f);
        if (this.f561f) {
            g(this.f563h);
        }
    }

    public void c(int i10) {
    }

    public void d(View view, float f10) {
        if (this.f559d) {
            l(Math.min(1.0f, Math.max(0.0f, f10)));
        } else {
            l(0.0f);
        }
    }

    /* access modifiers changed from: package-private */
    public Drawable e() {
        return this.f556a.d();
    }

    public View.OnClickListener f() {
        return this.f565j;
    }

    /* access modifiers changed from: package-private */
    public void g(int i10) {
        this.f556a.e(i10);
    }

    /* access modifiers changed from: package-private */
    public void h(Drawable drawable, int i10) {
        if (!this.f566k && !this.f556a.b()) {
            Log.w("ActionBarDrawerToggle", "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);");
            this.f566k = true;
        }
        this.f556a.c(drawable, i10);
    }

    public void i(@NonNull e0.d dVar) {
        this.f558c = dVar;
        n();
    }

    public void j(boolean z10) {
        int i10;
        if (z10 != this.f561f) {
            if (z10) {
                e0.d dVar = this.f558c;
                if (this.f557b.isDrawerOpen(8388611)) {
                    i10 = this.f564i;
                } else {
                    i10 = this.f563h;
                }
                h(dVar, i10);
            } else {
                h(this.f560e, 0);
            }
            this.f561f = z10;
        }
    }

    public void k(Drawable drawable) {
        if (drawable == null) {
            this.f560e = e();
            this.f562g = false;
        } else {
            this.f560e = drawable;
            this.f562g = true;
        }
        if (!this.f561f) {
            h(this.f560e, 0);
        }
    }

    public void m(View.OnClickListener onClickListener) {
        this.f565j = onClickListener;
    }

    public void n() {
        int i10;
        if (this.f557b.isDrawerOpen(8388611)) {
            l(1.0f);
        } else {
            l(0.0f);
        }
        if (this.f561f) {
            e0.d dVar = this.f558c;
            if (this.f557b.isDrawerOpen(8388611)) {
                i10 = this.f564i;
            } else {
                i10 = this.f563h;
            }
            h(dVar, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void o() {
        int drawerLockMode = this.f557b.getDrawerLockMode(8388611);
        if (this.f557b.isDrawerVisible(8388611) && drawerLockMode != 2) {
            this.f557b.closeDrawer(8388611);
        } else if (drawerLockMode != 1) {
            this.f557b.openDrawer(8388611);
        }
    }

    b(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, e0.d dVar, int i10, int i11) {
        this.f559d = true;
        this.f561f = true;
        this.f566k = false;
        if (toolbar != null) {
            this.f556a = new e(toolbar);
            toolbar.setNavigationOnClickListener(new a());
        } else if (activity instanceof c) {
            this.f556a = ((c) activity).getDrawerToggleDelegate();
        } else {
            this.f556a = new d(activity);
        }
        this.f557b = drawerLayout;
        this.f563h = i10;
        this.f564i = i11;
        if (dVar == null) {
            this.f558c = new e0.d(this.f556a.a());
        } else {
            this.f558c = dVar;
        }
        this.f560e = e();
    }
}
