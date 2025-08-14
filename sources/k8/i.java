package k8;

import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import gb.u3;
import java.io.File;
import java.util.ArrayList;
import k8.b;
import l9.b;
import u7.c;
import y7.t;
import y7.w;

public class i extends a implements ActionMode.Callback, MenuItem.OnMenuItemClickListener {

    /* renamed from: k  reason: collision with root package name */
    private static final String f18562k = i.class.getSimpleName();

    /* renamed from: f  reason: collision with root package name */
    private SparseArray<Object> f18563f = new SparseArray<>();

    /* renamed from: g  reason: collision with root package name */
    private boolean f18564g = false;

    /* renamed from: h  reason: collision with root package name */
    private ActionMode f18565h;

    /* renamed from: i  reason: collision with root package name */
    private MenuItem f18566i;

    /* renamed from: j  reason: collision with root package name */
    private MenuItem f18567j;

    public i(ArrayList<Integer> arrayList, boolean z10) {
        super(arrayList, z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean A(int i10, b bVar, u3 u3Var, View view) {
        return C(i10, bVar, u3Var);
    }

    private void B(int i10, b bVar, u3 u3Var) {
        if (!h()) {
            return;
        }
        if (u3Var == null || g(u3Var)) {
            View view = bVar.itemView;
            view.setSelected(!view.isSelected());
            r(i10, bVar, u3Var);
        }
    }

    private boolean C(int i10, b bVar, u3 u3Var) {
        if (h()) {
            return false;
        }
        if (u3Var != null && !g(u3Var)) {
            return false;
        }
        F(true);
        bVar.itemView.setSelected(true);
        r(i10, bVar, u3Var);
        return true;
    }

    private void E(int i10, b bVar, u3 u3Var) {
        bVar.K(new f(this, i10, bVar, u3Var));
    }

    private void F(boolean z10) {
        if (this.f18564g != z10) {
            this.f18564g = z10;
            if (z10) {
                this.f18541a.getActivity().startActionMode(this);
            } else {
                ActionMode actionMode = this.f18565h;
                if (actionMode != null) {
                    actionMode.finish();
                }
            }
            c cVar = c.f17176a;
            String str = f18562k;
            cVar.a(str, "set Selectable : " + z10);
        }
    }

    private void G(int i10, b bVar, u3 u3Var) {
        ArrayList<Integer> arrayList = this.f18544d;
        if (!(arrayList == null || arrayList.size() == 0)) {
            if (this.f18544d.contains(Integer.valueOf(i10))) {
                bVar.itemView.setSelected(true);
                r(i10, bVar, u3Var);
                return;
            }
            t();
        }
        bVar.itemView.setSelected(w(i10));
    }

    private void r(int i10, b bVar, u3 u3Var) {
        Object obj;
        boolean isSelected = bVar.itemView.isSelected();
        if (g(u3Var)) {
            obj = new File(u3Var.f());
        } else {
            obj = bVar.q();
        }
        if (isSelected) {
            this.f18563f.put(i10, obj);
            if (!this.f18544d.contains(Integer.valueOf(i10))) {
                this.f18544d.add(Integer.valueOf(i10));
            }
        } else {
            this.f18563f.delete(i10);
            this.f18544d.remove(Integer.valueOf(i10));
        }
        t();
    }

    private void s() {
        this.f18563f.clear();
        this.f18544d.clear();
        F(false);
    }

    private void t() {
        if (this.f18565h == null) {
            return;
        }
        if (this.f18544d.size() == 0) {
            F(false);
        } else if (this.f18544d.size() == 1 && v()) {
            this.f18566i.setVisible(false);
            this.f18567j.setVisible(true);
        } else if (this.f18544d.size() <= 1 || !v()) {
            this.f18566i.setVisible(true);
            this.f18567j.setVisible(false);
        } else {
            this.f18566i.setVisible(false);
            this.f18567j.setVisible(false);
        }
    }

    private String u() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < this.f18563f.size(); i10++) {
            c cVar = c.f17176a;
            String str = f18562k;
            cVar.a(str, "mSelectedPositions.keyAt(i) = " + this.f18563f.keyAt(i10));
            SparseArray<Object> sparseArray = this.f18563f;
            sb2.append(sparseArray.get(sparseArray.keyAt(i10)));
            if (i10 < this.f18563f.size() - 1) {
                sb2.append(10);
            }
        }
        return sb2.toString();
    }

    private boolean v() {
        if (this.f18563f.size() != this.f18544d.size()) {
            return this.f18545e;
        }
        if (this.f18563f != null) {
            for (int i10 = 0; i10 < this.f18563f.size(); i10++) {
                SparseArray<Object> sparseArray = this.f18563f;
                if (sparseArray.get(sparseArray.keyAt(i10)) instanceof File) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean w(int i10) {
        return this.f18563f.get(i10) != null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(int i10, b bVar, u3 u3Var, View view) {
        B(i10, bVar, u3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean y(int i10, b bVar, u3 u3Var, View view) {
        return C(i10, bVar, u3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(int i10, b bVar, u3 u3Var, View view) {
        B(i10, bVar, u3Var);
    }

    public void D(int i10, b bVar, u3 u3Var) {
        bVar.J(new h(this, i10, bVar, u3Var));
    }

    public void a(int i10, b bVar, u3 u3Var) {
        E(i10, bVar, u3Var);
        D(i10, bVar, u3Var);
        G(i10, bVar, u3Var);
    }

    public boolean c() {
        return v();
    }

    public ArrayList<Integer> d() {
        return this.f18544d;
    }

    public View.OnClickListener e(int i10, b bVar, u3 u3Var) {
        return new e(this, i10, bVar, u3Var);
    }

    public View.OnLongClickListener f(int i10, b bVar, u3 u3Var) {
        return new g(this, i10, bVar, u3Var);
    }

    public boolean h() {
        return this.f18564g;
    }

    public void i(RecyclerView.f0 f0Var) {
        f0Var.itemView.setLongClickable(false);
    }

    public void j() {
        if (this.f18544d.size() > 0) {
            F(true);
        }
    }

    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        if (menuItem.getItemId() == t.action_mode_menu_copy) {
            this.f18543c.m(u());
            actionMode.finish();
            return true;
        } else if (menuItem.getItemId() == t.action_mode_menu_more) {
            return true;
        } else {
            return false;
        }
    }

    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        if (!h()) {
            return false;
        }
        this.f18565h = actionMode;
        this.f18542b.b();
        this.f18541a.getActivity().getMenuInflater().inflate(w.lpmessaging_ui_action_mode_item_menu, menu);
        this.f18566i = menu.findItem(t.action_mode_menu_copy);
        MenuItem findItem = menu.findItem(t.action_mode_menu_more);
        this.f18567j = findItem;
        findItem.getSubMenu().findItem(t.action_mode_more_menu_share).setOnMenuItemClickListener(this);
        this.f18567j.getSubMenu().findItem(t.action_mode_more_menu_save).setOnMenuItemClickListener(this);
        return true;
    }

    public void onDestroyActionMode(ActionMode actionMode) {
        s();
        this.f18542b.a();
        this.f18565h = null;
    }

    public boolean onMenuItemClick(MenuItem menuItem) {
        SparseArray<Object> sparseArray = this.f18563f;
        File file = (File) sparseArray.get(sparseArray.keyAt(0));
        if (file != null) {
            if (menuItem.getItemId() == t.action_mode_more_menu_share) {
                this.f18543c.n(file.getPath(), b.a.SHARE);
                return true;
            } else if (menuItem.getItemId() == t.action_mode_more_menu_save) {
                this.f18543c.o(file.getPath());
                return true;
            }
        }
        return false;
    }

    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }
}
