package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    protected final RecyclerView.p f6518a;

    /* renamed from: b  reason: collision with root package name */
    private int f6519b;

    /* renamed from: c  reason: collision with root package name */
    final Rect f6520c;

    class a extends r {
        a(RecyclerView.p pVar) {
            super(pVar, (a) null);
        }

        public int d(View view) {
            return this.f6518a.getDecoratedRight(view) + ((RecyclerView.q) view.getLayoutParams()).rightMargin;
        }

        public int e(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f6518a.getDecoratedMeasuredWidth(view) + qVar.leftMargin + qVar.rightMargin;
        }

        public int f(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f6518a.getDecoratedMeasuredHeight(view) + qVar.topMargin + qVar.bottomMargin;
        }

        public int g(View view) {
            return this.f6518a.getDecoratedLeft(view) - ((RecyclerView.q) view.getLayoutParams()).leftMargin;
        }

        public int h() {
            return this.f6518a.getWidth();
        }

        public int i() {
            return this.f6518a.getWidth() - this.f6518a.getPaddingRight();
        }

        public int j() {
            return this.f6518a.getPaddingRight();
        }

        public int k() {
            return this.f6518a.getWidthMode();
        }

        public int l() {
            return this.f6518a.getHeightMode();
        }

        public int m() {
            return this.f6518a.getPaddingLeft();
        }

        public int n() {
            return (this.f6518a.getWidth() - this.f6518a.getPaddingLeft()) - this.f6518a.getPaddingRight();
        }

        public int p(View view) {
            this.f6518a.getTransformedBoundingBox(view, true, this.f6520c);
            return this.f6520c.right;
        }

        public int q(View view) {
            this.f6518a.getTransformedBoundingBox(view, true, this.f6520c);
            return this.f6520c.left;
        }

        public void r(int i10) {
            this.f6518a.offsetChildrenHorizontal(i10);
        }
    }

    class b extends r {
        b(RecyclerView.p pVar) {
            super(pVar, (a) null);
        }

        public int d(View view) {
            return this.f6518a.getDecoratedBottom(view) + ((RecyclerView.q) view.getLayoutParams()).bottomMargin;
        }

        public int e(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f6518a.getDecoratedMeasuredHeight(view) + qVar.topMargin + qVar.bottomMargin;
        }

        public int f(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f6518a.getDecoratedMeasuredWidth(view) + qVar.leftMargin + qVar.rightMargin;
        }

        public int g(View view) {
            return this.f6518a.getDecoratedTop(view) - ((RecyclerView.q) view.getLayoutParams()).topMargin;
        }

        public int h() {
            return this.f6518a.getHeight();
        }

        public int i() {
            return this.f6518a.getHeight() - this.f6518a.getPaddingBottom();
        }

        public int j() {
            return this.f6518a.getPaddingBottom();
        }

        public int k() {
            return this.f6518a.getHeightMode();
        }

        public int l() {
            return this.f6518a.getWidthMode();
        }

        public int m() {
            return this.f6518a.getPaddingTop();
        }

        public int n() {
            return (this.f6518a.getHeight() - this.f6518a.getPaddingTop()) - this.f6518a.getPaddingBottom();
        }

        public int p(View view) {
            this.f6518a.getTransformedBoundingBox(view, true, this.f6520c);
            return this.f6520c.bottom;
        }

        public int q(View view) {
            this.f6518a.getTransformedBoundingBox(view, true, this.f6520c);
            return this.f6520c.top;
        }

        public void r(int i10) {
            this.f6518a.offsetChildrenVertical(i10);
        }
    }

    /* synthetic */ r(RecyclerView.p pVar, a aVar) {
        this(pVar);
    }

    public static r a(RecyclerView.p pVar) {
        return new a(pVar);
    }

    public static r b(RecyclerView.p pVar, int i10) {
        if (i10 == 0) {
            return a(pVar);
        }
        if (i10 == 1) {
            return c(pVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static r c(RecyclerView.p pVar) {
        return new b(pVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f6519b) {
            return 0;
        }
        return n() - this.f6519b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i10);

    public void s() {
        this.f6519b = n();
    }

    private r(RecyclerView.p pVar) {
        this.f6519b = Integer.MIN_VALUE;
        this.f6520c = new Rect();
        this.f6518a = pVar;
    }
}
