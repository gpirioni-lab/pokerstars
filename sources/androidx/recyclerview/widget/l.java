package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

class l {

    /* renamed from: a  reason: collision with root package name */
    boolean f6505a = true;

    /* renamed from: b  reason: collision with root package name */
    int f6506b;

    /* renamed from: c  reason: collision with root package name */
    int f6507c;

    /* renamed from: d  reason: collision with root package name */
    int f6508d;

    /* renamed from: e  reason: collision with root package name */
    int f6509e;

    /* renamed from: f  reason: collision with root package name */
    int f6510f = 0;

    /* renamed from: g  reason: collision with root package name */
    int f6511g = 0;

    /* renamed from: h  reason: collision with root package name */
    boolean f6512h;

    /* renamed from: i  reason: collision with root package name */
    boolean f6513i;

    l() {
    }

    /* access modifiers changed from: package-private */
    public boolean a(RecyclerView.b0 b0Var) {
        int i10 = this.f6507c;
        return i10 >= 0 && i10 < b0Var.b();
    }

    /* access modifiers changed from: package-private */
    public View b(RecyclerView.w wVar) {
        View p10 = wVar.p(this.f6507c);
        this.f6507c += this.f6508d;
        return p10;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f6506b + ", mCurrentPosition=" + this.f6507c + ", mItemDirection=" + this.f6508d + ", mLayoutDirection=" + this.f6509e + ", mStartLine=" + this.f6510f + ", mEndLine=" + this.f6511g + '}';
    }
}
