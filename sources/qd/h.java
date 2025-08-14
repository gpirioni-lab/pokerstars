package qd;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.g0;

public final class h extends RecyclerView.o {

    /* renamed from: b  reason: collision with root package name */
    private final int f27747b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27748c;

    public h(int i10, int i11) {
        this.f27747b = i11;
        this.f27748c = g0.e(f0.y0(), (float) i10);
    }

    public void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        if (recyclerView.getChildAdapterPosition(view) < this.f27747b) {
            rect.top = this.f27748c;
        }
    }
}
