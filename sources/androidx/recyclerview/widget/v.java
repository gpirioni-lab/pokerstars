package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

public abstract class v extends RecyclerView.m {

    /* renamed from: g  reason: collision with root package name */
    boolean f6526g = true;

    @SuppressLint({"UnknownNullness"})
    public final void A(RecyclerView.f0 f0Var) {
        I(f0Var);
        h(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void B(RecyclerView.f0 f0Var) {
        J(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void C(RecyclerView.f0 f0Var, boolean z10) {
        K(f0Var, z10);
        h(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void D(RecyclerView.f0 f0Var, boolean z10) {
        L(f0Var, z10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void E(RecyclerView.f0 f0Var) {
        M(f0Var);
        h(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void F(RecyclerView.f0 f0Var) {
        N(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void G(RecyclerView.f0 f0Var) {
        O(f0Var);
        h(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void H(RecyclerView.f0 f0Var) {
        P(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public void I(RecyclerView.f0 f0Var) {
    }

    @SuppressLint({"UnknownNullness"})
    public void J(RecyclerView.f0 f0Var) {
    }

    @SuppressLint({"UnknownNullness"})
    public void K(RecyclerView.f0 f0Var, boolean z10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void L(RecyclerView.f0 f0Var, boolean z10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void M(RecyclerView.f0 f0Var) {
    }

    @SuppressLint({"UnknownNullness"})
    public void N(RecyclerView.f0 f0Var) {
    }

    @SuppressLint({"UnknownNullness"})
    public void O(RecyclerView.f0 f0Var) {
    }

    @SuppressLint({"UnknownNullness"})
    public void P(RecyclerView.f0 f0Var) {
    }

    public void Q(boolean z10) {
        this.f6526g = z10;
    }

    public boolean a(@NonNull RecyclerView.f0 f0Var, @Nullable RecyclerView.m.c cVar, @NonNull RecyclerView.m.c cVar2) {
        int i10;
        int i11;
        if (cVar == null || ((i10 = cVar.f6248a) == (i11 = cVar2.f6248a) && cVar.f6249b == cVar2.f6249b)) {
            return w(f0Var);
        }
        return y(f0Var, i10, cVar.f6249b, i11, cVar2.f6249b);
    }

    public boolean b(@NonNull RecyclerView.f0 f0Var, @NonNull RecyclerView.f0 f0Var2, @NonNull RecyclerView.m.c cVar, @NonNull RecyclerView.m.c cVar2) {
        int i10;
        int i11;
        int i12 = cVar.f6248a;
        int i13 = cVar.f6249b;
        if (f0Var2.shouldIgnore()) {
            int i14 = cVar.f6248a;
            i10 = cVar.f6249b;
            i11 = i14;
        } else {
            i11 = cVar2.f6248a;
            i10 = cVar2.f6249b;
        }
        return x(f0Var, f0Var2, i12, i13, i11, i10);
    }

    public boolean c(@NonNull RecyclerView.f0 f0Var, @NonNull RecyclerView.m.c cVar, @Nullable RecyclerView.m.c cVar2) {
        int i10;
        int i11;
        int i12 = cVar.f6248a;
        int i13 = cVar.f6249b;
        View view = f0Var.itemView;
        if (cVar2 == null) {
            i10 = view.getLeft();
        } else {
            i10 = cVar2.f6248a;
        }
        int i14 = i10;
        if (cVar2 == null) {
            i11 = view.getTop();
        } else {
            i11 = cVar2.f6249b;
        }
        int i15 = i11;
        if (f0Var.isRemoved() || (i12 == i14 && i13 == i15)) {
            return z(f0Var);
        }
        view.layout(i14, i15, view.getWidth() + i14, view.getHeight() + i15);
        return y(f0Var, i12, i13, i14, i15);
    }

    public boolean d(@NonNull RecyclerView.f0 f0Var, @NonNull RecyclerView.m.c cVar, @NonNull RecyclerView.m.c cVar2) {
        int i10 = cVar.f6248a;
        int i11 = cVar2.f6248a;
        if (i10 == i11 && cVar.f6249b == cVar2.f6249b) {
            E(f0Var);
            return false;
        }
        return y(f0Var, i10, cVar.f6249b, i11, cVar2.f6249b);
    }

    public boolean f(@NonNull RecyclerView.f0 f0Var) {
        return !this.f6526g || f0Var.isInvalid();
    }

    @SuppressLint({"UnknownNullness"})
    public abstract boolean w(RecyclerView.f0 f0Var);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean x(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i10, int i11, int i12, int i13);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean y(RecyclerView.f0 f0Var, int i10, int i11, int i12, int i13);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean z(RecyclerView.f0 f0Var);
}
