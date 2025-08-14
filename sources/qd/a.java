package qd;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.d;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.f0;
import nd.u;
import org.jetbrains.annotations.NotNull;

public class a<VH extends RecyclerView.f0> extends RecyclerView.o {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final u<VH> f27734b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27735c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d<VH> f27736d = new d<>();

    public a(@NotNull u<VH> uVar, int i10) {
        this.f27734b = uVar;
        this.f27735c = i10;
    }

    private final boolean i(int i10) {
        return this.f27734b.k(i10) != -1;
    }

    public final void d() {
        this.f27736d.b();
    }

    @NotNull
    public final VH e(@NotNull RecyclerView recyclerView, int i10) {
        long k10 = this.f27734b.k(i10);
        VH h10 = this.f27736d.h(k10);
        if (h10 == null) {
            h10 = this.f27734b.h(recyclerView);
            View view = h10.itemView;
            this.f27734b.i(h10, i10);
            view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getMeasuredWidth(), 1073741824), recyclerView.getPaddingLeft() + recyclerView.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getMeasuredHeight(), 0), recyclerView.getPaddingTop() + recyclerView.getPaddingBottom(), view.getLayoutParams().height));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            this.f27736d.m(k10, h10);
        }
        return (RecyclerView.f0) h10;
    }

    public int f(@NotNull RecyclerView recyclerView, @NotNull View view, @NotNull View view2, int i10, int i11) {
        return ((int) view.getY()) - view2.getHeight();
    }

    @NotNull
    public final u<VH> g() {
        return this.f27734b;
    }

    public void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        int i10;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == -1 || !i(childAdapterPosition) || !j(childAdapterPosition)) {
            i10 = 0;
        } else {
            i10 = e(recyclerView, childAdapterPosition).itemView.getHeight();
        }
        rect.set(0, i10, 0, 0);
    }

    public final int h() {
        return this.f27735c;
    }

    public boolean j(int i10) {
        int i11 = this.f27735c;
        if ((i11 > i10 || i10 >= i11 * 2) && this.f27734b.k(i10 - i11) == this.f27734b.k(i10)) {
            return false;
        }
        return true;
    }

    public void onDrawOver(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        int childCount = recyclerView.getChildCount();
        long j10 = -1;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (childAdapterPosition != -1 && i(childAdapterPosition)) {
                long k10 = this.f27734b.k(childAdapterPosition);
                if (k10 != j10) {
                    View view = e(recyclerView, childAdapterPosition).itemView;
                    canvas.save();
                    float f10 = (float) f(recyclerView, childAt, view, childAdapterPosition, i10);
                    canvas.translate(0.0f, f10);
                    view.setTranslationY(f10);
                    view.draw(canvas);
                    canvas.restore();
                    j10 = k10;
                }
            }
        }
    }
}
