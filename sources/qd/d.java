package qd;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.jetbrains.annotations.NotNull;

public class d extends RecyclerView.o {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final int[] f27743b;

    public d(@NotNull int... iArr) {
        this.f27743b = iArr;
    }

    public void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        super.getItemOffsets(rect, view, recyclerView, b0Var);
        int length = this.f27743b.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 == 0) {
                rect.left = this.f27743b[i10];
            } else if (i10 == 1) {
                rect.top = this.f27743b[i10];
            } else if (i10 == 2) {
                rect.right = this.f27743b[i10];
            } else if (i10 == 3) {
                rect.bottom = this.f27743b[i10];
            }
        }
    }
}
