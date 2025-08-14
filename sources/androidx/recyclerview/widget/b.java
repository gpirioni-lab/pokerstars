package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public final class b implements p {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RecyclerView.h f6344a;

    public b(@NonNull RecyclerView.h hVar) {
        this.f6344a = hVar;
    }

    public void a(int i10, int i11) {
        this.f6344a.notifyItemRangeInserted(i10, i11);
    }

    public void b(int i10, int i11) {
        this.f6344a.notifyItemRangeRemoved(i10, i11);
    }

    @SuppressLint({"UnknownNullness"})
    public void c(int i10, int i11, Object obj) {
        this.f6344a.notifyItemRangeChanged(i10, i11, obj);
    }

    public void d(int i10, int i11) {
        this.f6344a.notifyItemMoved(i10, i11);
    }
}
