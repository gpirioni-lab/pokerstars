package nd;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import cf.s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import le.a0;
import le.b;
import le.b0;
import we.p1;
import ze.m;

public class x extends RecyclerView.h<s> {
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final SparseArray<String> f27455f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final WeakReference<Fragment> f27456g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    List<b0> f27457h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    List<b0> f27458i;

    public x(@NonNull Fragment fragment) {
        this.f27455f = new SparseArray<>();
        this.f27457h = new ArrayList();
        this.f27456g = new WeakReference<>(fragment);
    }

    private static void E(@NonNull List<b0> list) {
        a0 a0Var;
        for (int i10 = 0; i10 < list.size(); i10++) {
            b0 b0Var = list.get(i10);
            ArrayList arrayList = new ArrayList();
            a0 a0Var2 = new a0();
            if (p1.u(b0Var.d())) {
                a0Var2.k(b0Var.d());
                a0Var2.l("section-separator");
                a0Var2.j(b0Var.c());
            } else {
                a0Var2.l("widget-cell-divider-line");
                a0Var2.j("hide-line-divider-widget-style");
            }
            arrayList.add(a0Var2);
            List<b> n10 = b0Var.n();
            a0 a0Var3 = null;
            if (n10 == null || n10.size() < 2) {
                a0Var = null;
            } else {
                a0Var3 = new a0();
                a0Var3.l(n10.get(0).b());
                a0Var3.j(n10.get(0).a());
                a0Var = new a0();
                a0Var.l(n10.get(n10.size() - 1).b());
                a0Var.j(n10.get(n10.size() - 1).a());
            }
            for (int i11 = 0; i11 < b0Var.b().size(); i11++) {
                a0 a0Var4 = b0Var.b().get(i11);
                if (a0Var3 == null || i11 < b0Var.o().intValue()) {
                    arrayList.add(a0Var4);
                } else {
                    if (i11 == b0Var.o().intValue()) {
                        arrayList.add(a0Var3);
                    }
                    arrayList.add(a0Var4);
                    if (i11 == b0Var.b().size() - 1) {
                        arrayList.add(a0Var3);
                    } else {
                        arrayList.add(a0Var);
                    }
                }
            }
            if (i10 == list.size() - 1) {
                a0 a0Var5 = new a0();
                a0Var5.l("section-separator");
                a0Var5.j(b0Var.c());
                arrayList.add(a0Var5);
            }
            b0Var.i(arrayList);
        }
    }

    @NonNull
    static List<b0> F(@NonNull List<b0> list) {
        ArrayList<b0> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < list.size(); i10++) {
            b0 b0Var = list.get(i10);
            if (b0Var.g()) {
                arrayList.add(new b0(b0Var));
            }
        }
        for (b0 b0Var2 : arrayList) {
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < b0Var2.b().size(); i11++) {
                a0 a0Var = b0Var2.b().get(i11);
                if (a0Var.g()) {
                    arrayList2.add(a0Var);
                }
            }
            b0Var2.i(arrayList2);
        }
        return arrayList;
    }

    @Nullable
    public a0 G(int i10) {
        int i11 = 0;
        for (b0 b10 : this.f27457h) {
            Iterator<a0> it = b10.b().iterator();
            while (true) {
                if (it.hasNext()) {
                    a0 next = it.next();
                    if (i11 == i10) {
                        return next;
                    }
                    i11++;
                }
            }
        }
        return null;
    }

    /* renamed from: H */
    public void onBindViewHolder(@NonNull s sVar, int i10) {
        a0 G = G(i10);
        if (G != null) {
            m.f40873a.d(sVar, G, this.f27456g.get());
        }
    }

    @NonNull
    /* renamed from: I */
    public s onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return m.f40873a.g(this.f27455f.get(i10), viewGroup);
    }

    /* renamed from: J */
    public void onViewAttachedToWindow(@NonNull s sVar) {
        sVar.q();
    }

    /* renamed from: K */
    public void onViewDetachedFromWindow(@NonNull s sVar) {
        sVar.r();
    }

    public void L(@NonNull List<b0> list) {
        List<b0> list2 = this.f27458i;
        if (list2 == null) {
            this.f27458i = list;
        } else if (list2.equals(list)) {
            return;
        }
        List<b0> F = F(list);
        E(F);
        this.f27457h = F;
        this.f27458i = list;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        int i10 = 0;
        for (b0 b10 : this.f27457h) {
            i10 += b10.b().size();
        }
        return i10;
    }

    public int getItemViewType(int i10) {
        String f10 = G(i10).f();
        String str = f10 + G(i10).c();
        if (this.f27455f.get(str.hashCode()) == null) {
            this.f27455f.put(str.hashCode(), f10);
        }
        return str.hashCode();
    }

    public x(@NonNull List<b0> list, @NonNull Fragment fragment) {
        this(fragment);
        L(list);
    }
}
