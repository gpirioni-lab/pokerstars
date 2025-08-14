package k8;

import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import gb.u3;
import java.util.ArrayList;
import k8.b;
import l9.b;
import y7.t;
import y7.w;

public class o extends a {
    public o(ArrayList<Integer> arrayList, boolean z10) {
        super(arrayList, z10);
    }

    private void s(b bVar, u3 u3Var) {
        bVar.itemView.setOnCreateContextMenuListener(new k(this, bVar, u3Var));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean t(u3 u3Var, MenuItem menuItem) {
        this.f18543c.n(u3Var.f(), b.a.SHARE);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean u(u3 u3Var, MenuItem menuItem) {
        this.f18543c.o(u3Var.f());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean v(String str, MenuItem menuItem) {
        this.f18543c.m(str);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(l9.b bVar, u3 u3Var, ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (this.f18541a != null) {
            String q10 = bVar.q();
            this.f18541a.getActivity().getMenuInflater().inflate(w.lpmessaging_ui_item_copy_menu, contextMenu);
            if (u3Var == null) {
                int i10 = t.context_menu_copy;
                contextMenu.findItem(i10).setOnMenuItemClickListener(new n(this, q10));
                contextMenu.findItem(i10).setVisible(true);
                contextMenu.findItem(t.context_menu_share).setVisible(false);
                contextMenu.findItem(t.context_menu_save).setVisible(false);
            } else if (g(u3Var)) {
                int i11 = t.context_menu_share;
                contextMenu.findItem(i11).setVisible(true);
                contextMenu.findItem(i11).setOnMenuItemClickListener(new l(this, u3Var));
                int i12 = t.context_menu_save;
                contextMenu.findItem(i12).setVisible(true);
                contextMenu.findItem(i12).setOnMenuItemClickListener(new m(this, u3Var));
                contextMenu.findItem(t.context_menu_copy).setVisible(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean x(View view) {
        return false;
    }

    public void a(int i10, l9.b bVar, u3 u3Var) {
        s(bVar, u3Var);
    }

    public boolean c() {
        return false;
    }

    public ArrayList<Integer> d() {
        return null;
    }

    public View.OnClickListener e(int i10, l9.b bVar, u3 u3Var) {
        return null;
    }

    public View.OnLongClickListener f(int i10, l9.b bVar, u3 u3Var) {
        s(bVar, u3Var);
        return new j();
    }

    public boolean h() {
        return false;
    }

    public void i(RecyclerView.f0 f0Var) {
    }

    public void j() {
    }
}
