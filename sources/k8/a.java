package k8;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import gb.u3;
import java.util.ArrayList;
import l9.b;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected c f18541a;

    /* renamed from: b  reason: collision with root package name */
    protected d f18542b;

    /* renamed from: c  reason: collision with root package name */
    protected b f18543c;

    /* renamed from: d  reason: collision with root package name */
    protected ArrayList<Integer> f18544d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f18545e;

    a(ArrayList<Integer> arrayList, boolean z10) {
        this.f18545e = z10;
        if (arrayList != null) {
            this.f18544d = arrayList;
        } else {
            this.f18544d = new ArrayList<>();
        }
    }

    public abstract void a(int i10, b bVar, u3 u3Var);

    public b b() {
        return this.f18543c;
    }

    public abstract boolean c();

    public abstract ArrayList<Integer> d();

    public abstract View.OnClickListener e(int i10, b bVar, u3 u3Var);

    public abstract View.OnLongClickListener f(int i10, b bVar, u3 u3Var);

    /* access modifiers changed from: protected */
    public boolean g(u3 u3Var) {
        return u3Var != null && !TextUtils.isEmpty(u3Var.d()) && !TextUtils.isEmpty(u3Var.f()) && !u3Var.f().contains("VOICE");
    }

    public abstract boolean h();

    public abstract void i(RecyclerView.f0 f0Var);

    public abstract void j();

    public void k(c cVar) {
        this.f18541a = cVar;
    }

    public void l(b bVar) {
        this.f18543c = bVar;
    }

    public void m(d dVar) {
        this.f18542b = dVar;
    }
}
