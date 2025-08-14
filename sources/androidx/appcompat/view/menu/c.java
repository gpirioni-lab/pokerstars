package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.g;
import u1.b;

abstract class c {

    /* renamed from: a  reason: collision with root package name */
    final Context f876a;

    /* renamed from: b  reason: collision with root package name */
    private g<b, MenuItem> f877b;

    /* renamed from: c  reason: collision with root package name */
    private g<u1.c, SubMenu> f878c;

    c(Context context) {
        this.f876a = context;
    }

    /* access modifiers changed from: package-private */
    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof b)) {
            return menuItem;
        }
        b bVar = (b) menuItem;
        if (this.f877b == null) {
            this.f877b = new g<>();
        }
        MenuItem menuItem2 = this.f877b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f876a, bVar);
        this.f877b.put(bVar, jVar);
        return jVar;
    }

    /* access modifiers changed from: package-private */
    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof u1.c)) {
            return subMenu;
        }
        u1.c cVar = (u1.c) subMenu;
        if (this.f878c == null) {
            this.f878c = new g<>();
        }
        SubMenu subMenu2 = this.f878c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.f876a, cVar);
        this.f878c.put(cVar, sVar);
        return sVar;
    }

    /* access modifiers changed from: package-private */
    public final void e() {
        g<b, MenuItem> gVar = this.f877b;
        if (gVar != null) {
            gVar.clear();
        }
        g<u1.c, SubMenu> gVar2 = this.f878c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    /* access modifiers changed from: package-private */
    public final void f(int i10) {
        if (this.f877b != null) {
            int i11 = 0;
            while (i11 < this.f877b.size()) {
                if (this.f877b.i(i11).getGroupId() == i10) {
                    this.f877b.k(i11);
                    i11--;
                }
                i11++;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final void g(int i10) {
        if (this.f877b != null) {
            for (int i11 = 0; i11 < this.f877b.size(); i11++) {
                if (this.f877b.i(i11).getItemId() == i10) {
                    this.f877b.k(i11);
                    return;
                }
            }
        }
    }
}
