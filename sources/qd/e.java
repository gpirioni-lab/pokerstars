package qd;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import ld.f0;
import nd.u;
import org.jetbrains.annotations.NotNull;
import we.g0;

public final class e extends RecyclerView.o {

    /* renamed from: b  reason: collision with root package name */
    private final int f27744b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27745c;

    public e(int i10, int i11) {
        this.f27744b = i11;
        this.f27745c = g0.e(f0.y0(), (float) i10);
    }

    public void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        int i10;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter instanceof u) {
            u uVar = (u) adapter;
            if (adapter.getItemCount() - this.f27744b <= childAdapterPosition || uVar.k(childAdapterPosition) != uVar.k(childAdapterPosition + this.f27744b)) {
                i10 = this.f27745c;
            } else {
                i10 = 0;
            }
            rect.bottom = i10;
        }
    }
}
