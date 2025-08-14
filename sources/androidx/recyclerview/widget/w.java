package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

public abstract class w extends RecyclerView.s {

    /* renamed from: a  reason: collision with root package name */
    RecyclerView f6527a;

    /* renamed from: b  reason: collision with root package name */
    private Scroller f6528b;

    /* renamed from: c  reason: collision with root package name */
    private final RecyclerView.u f6529c = new a();

    class a extends RecyclerView.u {

        /* renamed from: a  reason: collision with root package name */
        boolean f6530a = false;

        a() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 == 0 && this.f6530a) {
                this.f6530a = false;
                w.this.l();
            }
        }

        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            if (i10 != 0 || i11 != 0) {
                this.f6530a = true;
            }
        }
    }

    class b extends m {
        b(Context context) {
            super(context);
        }

        /* access modifiers changed from: protected */
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / ((float) displayMetrics.densityDpi);
        }

        /* access modifiers changed from: protected */
        public void onTargetFound(View view, RecyclerView.b0 b0Var, RecyclerView.a0.a aVar) {
            w wVar = w.this;
            RecyclerView recyclerView = wVar.f6527a;
            if (recyclerView != null) {
                int[] c10 = wVar.c(recyclerView.getLayoutManager(), view);
                int i10 = c10[0];
                int i11 = c10[1];
                int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
                if (calculateTimeForDeceleration > 0) {
                    aVar.d(i10, i11, calculateTimeForDeceleration, this.mDecelerateInterpolator);
                }
            }
        }
    }

    private void g() {
        this.f6527a.removeOnScrollListener(this.f6529c);
        this.f6527a.setOnFlingListener((RecyclerView.s) null);
    }

    private void j() throws IllegalStateException {
        if (this.f6527a.getOnFlingListener() == null) {
            this.f6527a.addOnScrollListener(this.f6529c);
            this.f6527a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    private boolean k(@NonNull RecyclerView.p pVar, int i10, int i11) {
        RecyclerView.a0 e10;
        int i12;
        if (!(pVar instanceof RecyclerView.a0.b) || (e10 = e(pVar)) == null || (i12 = i(pVar, i10, i11)) == -1) {
            return false;
        }
        e10.setTargetPosition(i12);
        pVar.startSmoothScroll(e10);
        return true;
    }

    public boolean a(int i10, int i11) {
        RecyclerView.p layoutManager = this.f6527a.getLayoutManager();
        if (layoutManager == null || this.f6527a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f6527a.getMinFlingVelocity();
        if ((Math.abs(i11) > minFlingVelocity || Math.abs(i10) > minFlingVelocity) && k(layoutManager, i10, i11)) {
            return true;
        }
        return false;
    }

    public void b(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f6527a;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                g();
            }
            this.f6527a = recyclerView;
            if (recyclerView != null) {
                j();
                this.f6528b = new Scroller(this.f6527a.getContext(), new DecelerateInterpolator());
                l();
            }
        }
    }

    @Nullable
    public abstract int[] c(@NonNull RecyclerView.p pVar, @NonNull View view);

    @SuppressLint({"UnknownNullness"})
    public int[] d(int i10, int i11) {
        this.f6528b.fling(0, 0, i10, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.f6528b.getFinalX(), this.f6528b.getFinalY()};
    }

    /* access modifiers changed from: protected */
    @Nullable
    public RecyclerView.a0 e(@NonNull RecyclerView.p pVar) {
        return f(pVar);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    @Nullable
    public m f(@NonNull RecyclerView.p pVar) {
        if (!(pVar instanceof RecyclerView.a0.b)) {
            return null;
        }
        return new b(this.f6527a.getContext());
    }

    @SuppressLint({"UnknownNullness"})
    @Nullable
    public abstract View h(RecyclerView.p pVar);

    @SuppressLint({"UnknownNullness"})
    public abstract int i(RecyclerView.p pVar, int i10, int i11);

    /* access modifiers changed from: package-private */
    public void l() {
        RecyclerView.p layoutManager;
        View h10;
        RecyclerView recyclerView = this.f6527a;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (h10 = h(layoutManager)) != null) {
            int[] c10 = c(layoutManager, h10);
            int i10 = c10[0];
            if (i10 != 0 || c10[1] != 0) {
                this.f6527a.smoothScrollBy(i10, c10[1]);
            }
        }
    }
}
