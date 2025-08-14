package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import u1.c;

class s extends o implements SubMenu {

    /* renamed from: e  reason: collision with root package name */
    private final c f1012e;

    s(Context context, c cVar) {
        super(context, cVar);
        this.f1012e = cVar;
    }

    public void clearHeader() {
        this.f1012e.clearHeader();
    }

    public MenuItem getItem() {
        return c(this.f1012e.getItem());
    }

    public SubMenu setHeaderIcon(int i10) {
        this.f1012e.setHeaderIcon(i10);
        return this;
    }

    public SubMenu setHeaderTitle(int i10) {
        this.f1012e.setHeaderTitle(i10);
        return this;
    }

    public SubMenu setHeaderView(View view) {
        this.f1012e.setHeaderView(view);
        return this;
    }

    public SubMenu setIcon(int i10) {
        this.f1012e.setIcon(i10);
        return this;
    }

    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f1012e.setHeaderIcon(drawable);
        return this;
    }

    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f1012e.setHeaderTitle(charSequence);
        return this;
    }

    public SubMenu setIcon(Drawable drawable) {
        this.f1012e.setIcon(drawable);
        return this;
    }
}
