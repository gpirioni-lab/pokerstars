package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.a;
import androidx.appcompat.app.h;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.i1;
import androidx.appcompat.widget.m2;
import androidx.core.util.i;
import androidx.core.view.n0;
import java.util.ArrayList;

class v extends a {

    /* renamed from: a  reason: collision with root package name */
    final i1 f688a;

    /* renamed from: b  reason: collision with root package name */
    final Window.Callback f689b;

    /* renamed from: c  reason: collision with root package name */
    final h.g f690c;

    /* renamed from: d  reason: collision with root package name */
    boolean f691d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f692e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f693f;

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<a.b> f694g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private final Runnable f695h = new a();

    /* renamed from: i  reason: collision with root package name */
    private final Toolbar.h f696i;

    class a implements Runnable {
        a() {
        }

        public void run() {
            v.this.A();
        }
    }

    class b implements Toolbar.h {
        b() {
        }

        public boolean onMenuItemClick(MenuItem menuItem) {
            return v.this.f689b.onMenuItemSelected(0, menuItem);
        }
    }

    private final class c implements m.a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f699a;

        c() {
        }

        public boolean a(@NonNull g gVar) {
            v.this.f689b.onMenuOpened(108, gVar);
            return true;
        }

        public void onCloseMenu(@NonNull g gVar, boolean z10) {
            if (!this.f699a) {
                this.f699a = true;
                v.this.f688a.r();
                v.this.f689b.onPanelClosed(108, gVar);
                this.f699a = false;
            }
        }
    }

    private final class d implements g.a {
        d() {
        }

        public boolean onMenuItemSelected(@NonNull g gVar, @NonNull MenuItem menuItem) {
            return false;
        }

        public void onMenuModeChange(@NonNull g gVar) {
            if (v.this.f688a.e()) {
                v.this.f689b.onPanelClosed(108, gVar);
            } else if (v.this.f689b.onPreparePanel(0, (View) null, gVar)) {
                v.this.f689b.onMenuOpened(108, gVar);
            }
        }
    }

    private class e implements h.g {
        e() {
        }

        public boolean a(int i10) {
            if (i10 != 0) {
                return false;
            }
            v vVar = v.this;
            if (vVar.f691d) {
                return false;
            }
            vVar.f688a.f();
            v.this.f691d = true;
            return false;
        }

        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(v.this.f688a.getContext());
            }
            return null;
        }
    }

    v(@NonNull Toolbar toolbar, @Nullable CharSequence charSequence, @NonNull Window.Callback callback) {
        b bVar = new b();
        this.f696i = bVar;
        i.g(toolbar);
        m2 m2Var = new m2(toolbar, false);
        this.f688a = m2Var;
        this.f689b = (Window.Callback) i.g(callback);
        m2Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        m2Var.setWindowTitle(charSequence);
        this.f690c = new e();
    }

    private Menu z() {
        if (!this.f692e) {
            this.f688a.u(new c(), new d());
            this.f692e = true;
        }
        return this.f688a.j();
    }

    /* access modifiers changed from: package-private */
    public void A() {
        g gVar;
        Menu z10 = z();
        if (z10 instanceof g) {
            gVar = (g) z10;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            gVar.stopDispatchingItemsChanged();
        }
        try {
            z10.clear();
            if (!this.f689b.onCreatePanelMenu(0, z10) || !this.f689b.onPreparePanel(0, (View) null, z10)) {
                z10.clear();
            }
        } finally {
            if (gVar != null) {
                gVar.startDispatchingItemsChanged();
            }
        }
    }

    public void B(int i10, int i11) {
        this.f688a.i((i10 & i11) | ((~i11) & this.f688a.w()));
    }

    public boolean f() {
        return this.f688a.b();
    }

    public boolean g() {
        if (!this.f688a.h()) {
            return false;
        }
        this.f688a.collapseActionView();
        return true;
    }

    public void h(boolean z10) {
        if (z10 != this.f693f) {
            this.f693f = z10;
            int size = this.f694g.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f694g.get(i10).onMenuVisibilityChanged(z10);
            }
        }
    }

    public int i() {
        return this.f688a.w();
    }

    public Context j() {
        return this.f688a.getContext();
    }

    public boolean k() {
        this.f688a.m().removeCallbacks(this.f695h);
        n0.n0(this.f688a.m(), this.f695h);
        return true;
    }

    public void l(Configuration configuration) {
        super.l(configuration);
    }

    /* access modifiers changed from: package-private */
    public void m() {
        this.f688a.m().removeCallbacks(this.f695h);
    }

    public boolean n(int i10, KeyEvent keyEvent) {
        int i11;
        Menu z10 = z();
        if (z10 == null) {
            return false;
        }
        if (keyEvent != null) {
            i11 = keyEvent.getDeviceId();
        } else {
            i11 = -1;
        }
        boolean z11 = true;
        if (KeyCharacterMap.load(i11).getKeyboardType() == 1) {
            z11 = false;
        }
        z10.setQwertyMode(z11);
        return z10.performShortcut(i10, keyEvent, 0);
    }

    public boolean o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            p();
        }
        return true;
    }

    public boolean p() {
        return this.f688a.c();
    }

    public void q(boolean z10) {
    }

    public void r(boolean z10) {
        B(z10 ? 4 : 0, 4);
    }

    public void s(boolean z10) {
        B(z10 ? 8 : 0, 8);
    }

    public void t(int i10) {
        this.f688a.o(i10);
    }

    public void u(Drawable drawable) {
        this.f688a.y(drawable);
    }

    public void v(boolean z10) {
    }

    public void w(boolean z10) {
    }

    public void x(CharSequence charSequence) {
        this.f688a.setWindowTitle(charSequence);
    }
}
