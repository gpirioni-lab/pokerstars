package qd;

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import cf.b0;
import ld.m1;
import org.jetbrains.annotations.NotNull;

public final class c extends RecyclerView.o {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final od.c f27740b;

    /* renamed from: c  reason: collision with root package name */
    private int f27741c = -1;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SparseArray<View> f27742d = new SparseArray<>();

    public c(@NotNull od.c cVar) {
        this.f27740b = cVar;
    }

    private final void d(ViewGroup viewGroup, View view) {
        if (view.getWidth() == 0 && view.getHeight() == 0) {
            view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824), viewGroup.getPaddingLeft() + viewGroup.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), 0), viewGroup.getPaddingTop() + viewGroup.getPaddingBottom(), view.getLayoutParams().height));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private final View e(RecyclerView recyclerView, int i10, int i11) {
        int childCount = recyclerView.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = recyclerView.getChildAt(i12);
            ViewGroup viewGroup = (ViewGroup) childAt.findViewById(m1.regionHeaderLayout);
            if (viewGroup != null) {
                int top = childAt.getTop() + viewGroup.getBottom();
                int top2 = childAt.getTop();
                if (top > i10 && top2 <= i10 + i11) {
                    return childAt;
                }
            }
        }
        return null;
    }

    private final int f(int i10) {
        while (i10 >= 0) {
            if (this.f27740b.U(i10)) {
                return i10;
            }
            i10--;
        }
        return -1;
    }

    private final View g(int i10, RecyclerView recyclerView) {
        int T = this.f27740b.T(i10);
        View view = this.f27742d.get(T);
        if (view != null) {
            return view;
        }
        b0 b0Var = (b0) this.f27740b.createViewHolder(recyclerView, 0);
        this.f27740b.onBindViewHolder(b0Var, i10);
        ViewGroup viewGroup = (ViewGroup) b0Var.itemView.findViewById(m1.regionHeaderLayout);
        d(recyclerView, viewGroup);
        this.f27742d.put(T, viewGroup);
        return viewGroup;
    }

    public void onDrawOver(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        int childAdapterPosition;
        int f10;
        boolean z10;
        float f11;
        if (recyclerView.getChildCount() != 0 && (childAdapterPosition = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(0))) != -1 && (f10 = f(childAdapterPosition)) != -1) {
            View g10 = g(f10, recyclerView);
            d(recyclerView, g10);
            View e10 = e(recyclerView, recyclerView.getPaddingTop() + g10.getHeight(), g10.getHeight());
            if (e10 == null || !this.f27740b.U(recyclerView.getChildAdapterPosition(e10))) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10 || e10 == null) {
                f11 = 0.0f;
            } else {
                f11 = (float) m.g(e10.getTop() - g10.getHeight(), 0);
            }
            canvas.save();
            canvas.translate(0.0f, f11);
            g10.draw(canvas);
            canvas.restore();
            if (this.f27741c != f10) {
                this.f27741c = f10;
            }
        }
    }
}
