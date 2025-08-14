package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import androidx.collection.g;
import java.util.ArrayList;

public class f extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    final Context f763a;

    /* renamed from: b  reason: collision with root package name */
    final b f764b;

    public static class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final ActionMode.Callback f765a;

        /* renamed from: b  reason: collision with root package name */
        final Context f766b;

        /* renamed from: c  reason: collision with root package name */
        final ArrayList<f> f767c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        final g<Menu, Menu> f768d = new g<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f766b = context;
            this.f765a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f768d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f766b, (u1.a) menu);
            this.f768d.put(menu, oVar);
            return oVar;
        }

        public void a(b bVar) {
            this.f765a.onDestroyActionMode(e(bVar));
        }

        public boolean b(b bVar, Menu menu) {
            return this.f765a.onCreateActionMode(e(bVar), f(menu));
        }

        public boolean c(b bVar, MenuItem menuItem) {
            return this.f765a.onActionItemClicked(e(bVar), new j(this.f766b, (u1.b) menuItem));
        }

        public boolean d(b bVar, Menu menu) {
            return this.f765a.onPrepareActionMode(e(bVar), f(menu));
        }

        public ActionMode e(b bVar) {
            int size = this.f767c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = this.f767c.get(i10);
                if (fVar != null && fVar.f764b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f766b, bVar);
            this.f767c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f763a = context;
        this.f764b = bVar;
    }

    public void finish() {
        this.f764b.a();
    }

    public View getCustomView() {
        return this.f764b.b();
    }

    public Menu getMenu() {
        return new o(this.f763a, (u1.a) this.f764b.c());
    }

    public MenuInflater getMenuInflater() {
        return this.f764b.d();
    }

    public CharSequence getSubtitle() {
        return this.f764b.e();
    }

    public Object getTag() {
        return this.f764b.f();
    }

    public CharSequence getTitle() {
        return this.f764b.g();
    }

    public boolean getTitleOptionalHint() {
        return this.f764b.h();
    }

    public void invalidate() {
        this.f764b.i();
    }

    public boolean isTitleOptional() {
        return this.f764b.j();
    }

    public void setCustomView(View view) {
        this.f764b.k(view);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f764b.m(charSequence);
    }

    public void setTag(Object obj) {
        this.f764b.n(obj);
    }

    public void setTitle(CharSequence charSequence) {
        this.f764b.p(charSequence);
    }

    public void setTitleOptionalHint(boolean z10) {
        this.f764b.q(z10);
    }

    public void setSubtitle(int i10) {
        this.f764b.l(i10);
    }

    public void setTitle(int i10) {
        this.f764b.o(i10);
    }
}
