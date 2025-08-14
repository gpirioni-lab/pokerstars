package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

public class s extends w {
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private r f6521d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private r f6522e;

    class a extends m {
        a(Context context) {
            super(context);
        }

        /* access modifiers changed from: protected */
        public float calculateSpeedPerPixel(@NonNull DisplayMetrics displayMetrics) {
            return 100.0f / ((float) displayMetrics.densityDpi);
        }

        /* access modifiers changed from: protected */
        public int calculateTimeForScrolling(int i10) {
            return Math.min(100, super.calculateTimeForScrolling(i10));
        }

        /* access modifiers changed from: protected */
        public void onTargetFound(@NonNull View view, @NonNull RecyclerView.b0 b0Var, @NonNull RecyclerView.a0.a aVar) {
            s sVar = s.this;
            int[] c10 = sVar.c(sVar.f6527a.getLayoutManager(), view);
            int i10 = c10[0];
            int i11 = c10[1];
            int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
            if (calculateTimeForDeceleration > 0) {
                aVar.d(i10, i11, calculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    private int m(@NonNull View view, r rVar) {
        return (rVar.g(view) + (rVar.e(view) / 2)) - (rVar.m() + (rVar.n() / 2));
    }

    @Nullable
    private View n(RecyclerView.p pVar, r rVar) {
        int childCount = pVar.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int m10 = rVar.m() + (rVar.n() / 2);
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = pVar.getChildAt(i11);
            int abs = Math.abs((rVar.g(childAt) + (rVar.e(childAt) / 2)) - m10);
            if (abs < i10) {
                view = childAt;
                i10 = abs;
            }
        }
        return view;
    }

    @NonNull
    private r o(@NonNull RecyclerView.p pVar) {
        r rVar = this.f6522e;
        if (rVar == null || rVar.f6518a != pVar) {
            this.f6522e = r.a(pVar);
        }
        return this.f6522e;
    }

    @Nullable
    private r p(RecyclerView.p pVar) {
        if (pVar.canScrollVertically()) {
            return q(pVar);
        }
        if (pVar.canScrollHorizontally()) {
            return o(pVar);
        }
        return null;
    }

    @NonNull
    private r q(@NonNull RecyclerView.p pVar) {
        r rVar = this.f6521d;
        if (rVar == null || rVar.f6518a != pVar) {
            this.f6521d = r.c(pVar);
        }
        return this.f6521d;
    }

    private boolean r(RecyclerView.p pVar, int i10, int i11) {
        return pVar.canScrollHorizontally() ? i10 > 0 : i11 > 0;
    }

    private boolean s(RecyclerView.p pVar) {
        PointF computeScrollVectorForPosition;
        int itemCount = pVar.getItemCount();
        if (!(pVar instanceof RecyclerView.a0.b) || (computeScrollVectorForPosition = ((RecyclerView.a0.b) pVar).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        if (computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f) {
            return true;
        }
        return false;
    }

    @Nullable
    public int[] c(@NonNull RecyclerView.p pVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (pVar.canScrollHorizontally()) {
            iArr[0] = m(view, o(pVar));
        } else {
            iArr[0] = 0;
        }
        if (pVar.canScrollVertically()) {
            iArr[1] = m(view, q(pVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public RecyclerView.a0 e(@NonNull RecyclerView.p pVar) {
        if (!(pVar instanceof RecyclerView.a0.b)) {
            return null;
        }
        return new a(this.f6527a.getContext());
    }

    @SuppressLint({"UnknownNullness"})
    @Nullable
    public View h(RecyclerView.p pVar) {
        if (pVar.canScrollVertically()) {
            return n(pVar, q(pVar));
        }
        if (pVar.canScrollHorizontally()) {
            return n(pVar, o(pVar));
        }
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    public int i(RecyclerView.p pVar, int i10, int i11) {
        r p10;
        int i12;
        int itemCount = pVar.getItemCount();
        if (itemCount == 0 || (p10 = p(pVar)) == null) {
            return -1;
        }
        int i13 = Integer.MIN_VALUE;
        int i14 = Integer.MAX_VALUE;
        int childCount = pVar.getChildCount();
        View view = null;
        View view2 = null;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = pVar.getChildAt(i15);
            if (childAt != null) {
                int m10 = m(childAt, p10);
                if (m10 <= 0 && m10 > i13) {
                    view2 = childAt;
                    i13 = m10;
                }
                if (m10 >= 0 && m10 < i14) {
                    view = childAt;
                    i14 = m10;
                }
            }
        }
        boolean r10 = r(pVar, i10, i11);
        if (r10 && view != null) {
            return pVar.getPosition(view);
        }
        if (!r10 && view2 != null) {
            return pVar.getPosition(view2);
        }
        if (r10) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = pVar.getPosition(view);
        if (s(pVar) == r10) {
            i12 = -1;
        } else {
            i12 = 1;
        }
        int i16 = position + i12;
        if (i16 < 0 || i16 >= itemCount) {
            return -1;
        }
        return i16;
    }
}
