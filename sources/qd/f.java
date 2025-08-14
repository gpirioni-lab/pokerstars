package qd;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.f0;
import nd.u;
import org.jetbrains.annotations.NotNull;

public final class f<VH extends RecyclerView.f0> extends a<VH> {
    public f(@NotNull u<VH> uVar, int i10) {
        super(uVar, i10);
    }

    public int f(@NotNull RecyclerView recyclerView, @NotNull View view, @NotNull View view2, int i10, int i11) {
        int height = view2.getHeight();
        int y10 = ((int) view.getY()) - height;
        if (i11 != 0) {
            return y10;
        }
        int childCount = recyclerView.getChildCount();
        long k10 = g().k(i10);
        int i12 = 1;
        while (true) {
            if (i12 >= childCount) {
                break;
            }
            int childAdapterPosition = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i12));
            if (childAdapterPosition == -1 || g().k(childAdapterPosition) == k10) {
                i12++;
            } else {
                int y11 = ((int) recyclerView.getChildAt(i12).getY()) - (height + e(recyclerView, childAdapterPosition).itemView.getHeight());
                if (y11 < 0) {
                    return y11;
                }
            }
        }
        return Math.max(0, y10);
    }

    public boolean j(int i10) {
        if (i10 < h() || g().k(i10 - h()) != g().k(i10)) {
            return true;
        }
        return false;
    }
}
