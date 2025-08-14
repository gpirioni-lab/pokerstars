package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

public class e extends b implements g.a {

    /* renamed from: c  reason: collision with root package name */
    private Context f756c;

    /* renamed from: d  reason: collision with root package name */
    private ActionBarContextView f757d;

    /* renamed from: e  reason: collision with root package name */
    private b.a f758e;

    /* renamed from: f  reason: collision with root package name */
    private WeakReference<View> f759f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f760g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f761h;

    /* renamed from: i  reason: collision with root package name */
    private g f762i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f756c = context;
        this.f757d = actionBarContextView;
        this.f758e = aVar;
        g defaultShowAsAction = new g(actionBarContextView.getContext()).setDefaultShowAsAction(1);
        this.f762i = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
        this.f761h = z10;
    }

    public void a() {
        if (!this.f760g) {
            this.f760g = true;
            this.f758e.a(this);
        }
    }

    public View b() {
        WeakReference<View> weakReference = this.f759f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public Menu c() {
        return this.f762i;
    }

    public MenuInflater d() {
        return new g(this.f757d.getContext());
    }

    public CharSequence e() {
        return this.f757d.getSubtitle();
    }

    public CharSequence g() {
        return this.f757d.getTitle();
    }

    public void i() {
        this.f758e.d(this, this.f762i);
    }

    public boolean j() {
        return this.f757d.j();
    }

    public void k(View view) {
        WeakReference<View> weakReference;
        this.f757d.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference<>(view);
        } else {
            weakReference = null;
        }
        this.f759f = weakReference;
    }

    public void l(int i10) {
        m(this.f756c.getString(i10));
    }

    public void m(CharSequence charSequence) {
        this.f757d.setSubtitle(charSequence);
    }

    public void o(int i10) {
        p(this.f756c.getString(i10));
    }

    public boolean onMenuItemSelected(@NonNull g gVar, @NonNull MenuItem menuItem) {
        return this.f758e.c(this, menuItem);
    }

    public void onMenuModeChange(@NonNull g gVar) {
        i();
        this.f757d.l();
    }

    public void p(CharSequence charSequence) {
        this.f757d.setTitle(charSequence);
    }

    public void q(boolean z10) {
        super.q(z10);
        this.f757d.setTitleOptional(z10);
    }
}
