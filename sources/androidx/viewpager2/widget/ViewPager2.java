package androidx.viewpager2.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.accessibility.l;
import androidx.core.view.accessibility.o;
import androidx.core.view.n0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;

public final class ViewPager2 extends ViewGroup {

    /* renamed from: u  reason: collision with root package name */
    static boolean f7247u = true;

    /* renamed from: a  reason: collision with root package name */
    private final Rect f7248a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    private final Rect f7249b = new Rect();

    /* renamed from: c  reason: collision with root package name */
    private b f7250c = new b(3);

    /* renamed from: d  reason: collision with root package name */
    int f7251d;

    /* renamed from: e  reason: collision with root package name */
    boolean f7252e = false;

    /* renamed from: f  reason: collision with root package name */
    private RecyclerView.j f7253f = new a();

    /* renamed from: g  reason: collision with root package name */
    LinearLayoutManager f7254g;

    /* renamed from: h  reason: collision with root package name */
    private int f7255h = -1;

    /* renamed from: i  reason: collision with root package name */
    private Parcelable f7256i;

    /* renamed from: j  reason: collision with root package name */
    RecyclerView f7257j;

    /* renamed from: k  reason: collision with root package name */
    private s f7258k;

    /* renamed from: l  reason: collision with root package name */
    e f7259l;

    /* renamed from: m  reason: collision with root package name */
    private b f7260m;

    /* renamed from: n  reason: collision with root package name */
    private c f7261n;

    /* renamed from: o  reason: collision with root package name */
    private d f7262o;

    /* renamed from: p  reason: collision with root package name */
    private RecyclerView.m f7263p = null;

    /* renamed from: q  reason: collision with root package name */
    private boolean f7264q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f7265r = true;

    /* renamed from: s  reason: collision with root package name */
    private int f7266s = -1;

    /* renamed from: t  reason: collision with root package name */
    e f7267t;

    class a extends g {
        a() {
            super((a) null);
        }

        public void onChanged() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f7252e = true;
            viewPager2.f7259l.j();
        }
    }

    class b extends i {
        b() {
        }

        public void onPageScrollStateChanged(int i10) {
            if (i10 == 0) {
                ViewPager2.this.o();
            }
        }

        public void onPageSelected(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f7251d != i10) {
                viewPager2.f7251d = i10;
                viewPager2.f7267t.r();
            }
        }
    }

    class c extends i {
        c() {
        }

        public void onPageSelected(int i10) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f7257j.requestFocus(2);
            }
        }
    }

    class d implements RecyclerView.r {
        d() {
        }

        public void a(@NonNull View view) {
        }

        public void b(@NonNull View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            if (qVar.width != -1 || qVar.height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }
    }

    private abstract class e {
        private e() {
        }

        /* access modifiers changed from: package-private */
        public boolean a() {
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean b(int i10) {
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean c(int i10, Bundle bundle) {
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean d() {
            return false;
        }

        /* access modifiers changed from: package-private */
        public void e(@Nullable RecyclerView.h<?> hVar) {
        }

        /* access modifiers changed from: package-private */
        public void f(@Nullable RecyclerView.h<?> hVar) {
        }

        /* access modifiers changed from: package-private */
        public String g() {
            throw new IllegalStateException("Not implemented.");
        }

        /* access modifiers changed from: package-private */
        public void h(@NonNull b bVar, @NonNull RecyclerView recyclerView) {
        }

        /* access modifiers changed from: package-private */
        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* access modifiers changed from: package-private */
        public void j(@NonNull androidx.core.view.accessibility.l lVar) {
        }

        /* access modifiers changed from: package-private */
        public void k(@NonNull View view, @NonNull androidx.core.view.accessibility.l lVar) {
        }

        /* access modifiers changed from: package-private */
        public boolean l(int i10) {
            throw new IllegalStateException("Not implemented.");
        }

        /* access modifiers changed from: package-private */
        public boolean m(int i10, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* access modifiers changed from: package-private */
        public void n() {
        }

        /* access modifiers changed from: package-private */
        public CharSequence o() {
            throw new IllegalStateException("Not implemented.");
        }

        /* access modifiers changed from: package-private */
        public void p(@NonNull AccessibilityEvent accessibilityEvent) {
        }

        /* access modifiers changed from: package-private */
        public void q() {
        }

        /* access modifiers changed from: package-private */
        public void r() {
        }

        /* access modifiers changed from: package-private */
        public void s() {
        }

        /* access modifiers changed from: package-private */
        public void t() {
        }

        /* synthetic */ e(ViewPager2 viewPager2, a aVar) {
            this();
        }
    }

    class f extends e {
        f() {
            super(ViewPager2.this, (a) null);
        }

        public boolean b(int i10) {
            if ((i10 == 8192 || i10 == 4096) && !ViewPager2.this.e()) {
                return true;
            }
            return false;
        }

        public boolean d() {
            return true;
        }

        public void j(@NonNull androidx.core.view.accessibility.l lVar) {
            if (!ViewPager2.this.e()) {
                lVar.T(l.a.f4707r);
                lVar.T(l.a.f4706q);
                lVar.w0(false);
            }
        }

        public boolean l(int i10) {
            if (b(i10)) {
                return false;
            }
            throw new IllegalStateException();
        }

        public CharSequence o() {
            if (d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    private static abstract class g extends RecyclerView.j {
        private g() {
        }

        public abstract void onChanged();

        public final void onItemRangeChanged(int i10, int i11) {
            onChanged();
        }

        public final void onItemRangeInserted(int i10, int i11) {
            onChanged();
        }

        public final void onItemRangeMoved(int i10, int i11, int i12) {
            onChanged();
        }

        public final void onItemRangeRemoved(int i10, int i11) {
            onChanged();
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        public final void onItemRangeChanged(int i10, int i11, @Nullable Object obj) {
            onChanged();
        }
    }

    private class h extends LinearLayoutManager {
        h(Context context) {
            super(context);
        }

        /* access modifiers changed from: protected */
        public void calculateExtraLayoutSpace(@NonNull RecyclerView.b0 b0Var, @NonNull int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(b0Var, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        public void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.w wVar, @NonNull RecyclerView.b0 b0Var, @NonNull androidx.core.view.accessibility.l lVar) {
            super.onInitializeAccessibilityNodeInfo(wVar, b0Var, lVar);
            ViewPager2.this.f7267t.j(lVar);
        }

        public void onInitializeAccessibilityNodeInfoForItem(@NonNull RecyclerView.w wVar, @NonNull RecyclerView.b0 b0Var, @NonNull View view, @NonNull androidx.core.view.accessibility.l lVar) {
            ViewPager2.this.f7267t.k(view, lVar);
        }

        public boolean performAccessibilityAction(@NonNull RecyclerView.w wVar, @NonNull RecyclerView.b0 b0Var, int i10, @Nullable Bundle bundle) {
            if (ViewPager2.this.f7267t.b(i10)) {
                return ViewPager2.this.f7267t.l(i10);
            }
            return super.performAccessibilityAction(wVar, b0Var, i10, bundle);
        }

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
            return false;
        }
    }

    public static abstract class i {
        public void onPageScrollStateChanged(int i10) {
        }

        public void onPageScrolled(int i10, float f10, int i11) {
        }

        public void onPageSelected(int i10) {
        }
    }

    class j extends e {

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.view.accessibility.o f7275b = new a();

        /* renamed from: c  reason: collision with root package name */
        private final androidx.core.view.accessibility.o f7276c = new b();

        /* renamed from: d  reason: collision with root package name */
        private RecyclerView.j f7277d;

        class a implements androidx.core.view.accessibility.o {
            a() {
            }

            public boolean perform(@NonNull View view, @Nullable o.a aVar) {
                j.this.x(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        class b implements androidx.core.view.accessibility.o {
            b() {
            }

            public boolean perform(@NonNull View view, @Nullable o.a aVar) {
                j.this.x(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        class c extends g {
            c() {
                super((a) null);
            }

            public void onChanged() {
                j.this.y();
            }
        }

        j() {
            super(ViewPager2.this, (a) null);
        }

        private void u(androidx.core.view.accessibility.l lVar) {
            int i10;
            int i11 = 1;
            if (ViewPager2.this.getAdapter() == null) {
                i10 = 0;
                i11 = 0;
            } else if (ViewPager2.this.getOrientation() == 1) {
                i11 = ViewPager2.this.getAdapter().getItemCount();
                i10 = 1;
            } else {
                i10 = ViewPager2.this.getAdapter().getItemCount();
            }
            lVar.d0(l.b.b(i11, i10, false, 0));
        }

        private void v(View view, androidx.core.view.accessibility.l lVar) {
            int i10;
            int i11;
            if (ViewPager2.this.getOrientation() == 1) {
                i10 = ViewPager2.this.f7254g.getPosition(view);
            } else {
                i10 = 0;
            }
            if (ViewPager2.this.getOrientation() == 0) {
                i11 = ViewPager2.this.f7254g.getPosition(view);
            } else {
                i11 = 0;
            }
            lVar.e0(l.c.a(i10, 1, i11, 1, false, false));
        }

        private void w(androidx.core.view.accessibility.l lVar) {
            int itemCount;
            RecyclerView.h adapter = ViewPager2.this.getAdapter();
            if (adapter != null && (itemCount = adapter.getItemCount()) != 0 && ViewPager2.this.e()) {
                if (ViewPager2.this.f7251d > 0) {
                    lVar.a(8192);
                }
                if (ViewPager2.this.f7251d < itemCount - 1) {
                    lVar.a(4096);
                }
                lVar.w0(true);
            }
        }

        public boolean a() {
            return true;
        }

        public boolean c(int i10, Bundle bundle) {
            return i10 == 8192 || i10 == 4096;
        }

        public void e(@Nullable RecyclerView.h<?> hVar) {
            y();
            if (hVar != null) {
                hVar.registerAdapterDataObserver(this.f7277d);
            }
        }

        public void f(@Nullable RecyclerView.h<?> hVar) {
            if (hVar != null) {
                hVar.unregisterAdapterDataObserver(this.f7277d);
            }
        }

        public String g() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        public void h(@NonNull b bVar, @NonNull RecyclerView recyclerView) {
            n0.G0(recyclerView, 2);
            this.f7277d = new c();
            if (n0.D(ViewPager2.this) == 0) {
                n0.G0(ViewPager2.this, 1);
            }
        }

        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
            androidx.core.view.accessibility.l G0 = androidx.core.view.accessibility.l.G0(accessibilityNodeInfo);
            u(G0);
            w(G0);
        }

        /* access modifiers changed from: package-private */
        public void k(@NonNull View view, @NonNull androidx.core.view.accessibility.l lVar) {
            v(view, lVar);
        }

        public boolean m(int i10, Bundle bundle) {
            int i11;
            if (c(i10, bundle)) {
                if (i10 == 8192) {
                    i11 = ViewPager2.this.getCurrentItem() - 1;
                } else {
                    i11 = ViewPager2.this.getCurrentItem() + 1;
                }
                x(i11);
                return true;
            }
            throw new IllegalStateException();
        }

        public void n() {
            y();
        }

        public void p(@NonNull AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(g());
        }

        public void q() {
            y();
        }

        public void r() {
            y();
        }

        public void s() {
            y();
        }

        public void t() {
            y();
        }

        /* access modifiers changed from: package-private */
        public void x(int i10) {
            if (ViewPager2.this.e()) {
                ViewPager2.this.k(i10, true);
            }
        }

        /* access modifiers changed from: package-private */
        public void y() {
            int itemCount;
            int i10;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i11 = 16908360;
            n0.p0(viewPager2, 16908360);
            n0.p0(viewPager2, 16908361);
            n0.p0(viewPager2, 16908358);
            n0.p0(viewPager2, 16908359);
            if (ViewPager2.this.getAdapter() != null && (itemCount = ViewPager2.this.getAdapter().getItemCount()) != 0 && ViewPager2.this.e()) {
                if (ViewPager2.this.getOrientation() == 0) {
                    boolean d10 = ViewPager2.this.d();
                    if (d10) {
                        i10 = 16908360;
                    } else {
                        i10 = 16908361;
                    }
                    if (d10) {
                        i11 = 16908361;
                    }
                    if (ViewPager2.this.f7251d < itemCount - 1) {
                        n0.r0(viewPager2, new l.a(i10, (CharSequence) null), (CharSequence) null, this.f7275b);
                    }
                    if (ViewPager2.this.f7251d > 0) {
                        n0.r0(viewPager2, new l.a(i11, (CharSequence) null), (CharSequence) null, this.f7276c);
                        return;
                    }
                    return;
                }
                if (ViewPager2.this.f7251d < itemCount - 1) {
                    n0.r0(viewPager2, new l.a(16908359, (CharSequence) null), (CharSequence) null, this.f7275b);
                }
                if (ViewPager2.this.f7251d > 0) {
                    n0.r0(viewPager2, new l.a(16908358, (CharSequence) null), (CharSequence) null, this.f7276c);
                }
            }
        }
    }

    public interface k {
        void a(@NonNull View view, float f10);
    }

    private class l extends s {
        l() {
        }

        @Nullable
        public View h(RecyclerView.p pVar) {
            if (ViewPager2.this.c()) {
                return null;
            }
            return super.h(pVar);
        }
    }

    private class m extends RecyclerView {
        m(@NonNull Context context) {
            super(context);
        }

        @RequiresApi
        public CharSequence getAccessibilityClassName() {
            if (ViewPager2.this.f7267t.d()) {
                return ViewPager2.this.f7267t.o();
            }
            return super.getAccessibilityClassName();
        }

        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f7251d);
            accessibilityEvent.setToIndex(ViewPager2.this.f7251d);
            ViewPager2.this.f7267t.p(accessibilityEvent);
        }

        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.e() && super.onInterceptTouchEvent(motionEvent);
        }

        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.e() && super.onTouchEvent(motionEvent);
        }
    }

    private static class o implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final int f7287a;

        /* renamed from: b  reason: collision with root package name */
        private final RecyclerView f7288b;

        o(int i10, RecyclerView recyclerView) {
            this.f7287a = i10;
            this.f7288b = recyclerView;
        }

        public void run() {
            this.f7288b.smoothScrollToPosition(this.f7287a);
        }
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }

    private RecyclerView.r a() {
        return new d();
    }

    private void b(Context context, AttributeSet attributeSet) {
        e eVar;
        if (f7247u) {
            eVar = new j();
        } else {
            eVar = new f();
        }
        this.f7267t = eVar;
        m mVar = new m(context);
        this.f7257j = mVar;
        mVar.setId(n0.n());
        this.f7257j.setDescendantFocusability(131072);
        h hVar = new h(context);
        this.f7254g = hVar;
        this.f7257j.setLayoutManager(hVar);
        this.f7257j.setScrollingTouchSlop(1);
        l(context, attributeSet);
        this.f7257j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f7257j.addOnChildAttachStateChangeListener(a());
        e eVar2 = new e(this);
        this.f7259l = eVar2;
        this.f7261n = new c(this, eVar2, this.f7257j);
        l lVar = new l();
        this.f7258k = lVar;
        lVar.b(this.f7257j);
        this.f7257j.addOnScrollListener(this.f7259l);
        b bVar = new b(3);
        this.f7260m = bVar;
        this.f7259l.m(bVar);
        b bVar2 = new b();
        c cVar = new c();
        this.f7260m.a(bVar2);
        this.f7260m.a(cVar);
        this.f7267t.h(this.f7260m, this.f7257j);
        this.f7260m.a(this.f7250c);
        d dVar = new d(this.f7254g);
        this.f7262o = dVar;
        this.f7260m.a(dVar);
        RecyclerView recyclerView = this.f7257j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    private void f(@Nullable RecyclerView.h<?> hVar) {
        if (hVar != null) {
            hVar.registerAdapterDataObserver(this.f7253f);
        }
    }

    private void i() {
        RecyclerView.h adapter;
        if (this.f7255h != -1 && (adapter = getAdapter()) != null) {
            Parcelable parcelable = this.f7256i;
            if (parcelable != null) {
                if (adapter instanceof androidx.viewpager2.adapter.b) {
                    ((androidx.viewpager2.adapter.b) adapter).q(parcelable);
                }
                this.f7256i = null;
            }
            int max = Math.max(0, Math.min(this.f7255h, adapter.getItemCount() - 1));
            this.f7251d = max;
            this.f7255h = -1;
            this.f7257j.scrollToPosition(max);
            this.f7267t.n();
        }
    }

    private void l(Context context, AttributeSet attributeSet) {
        int[] iArr = k3.a.f11848a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        n0.t0(this, context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        try {
            setOrientation(obtainStyledAttributes.getInt(k3.a.f11849b, 0));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private void m(@Nullable RecyclerView.h<?> hVar) {
        if (hVar != null) {
            hVar.unregisterAdapterDataObserver(this.f7253f);
        }
    }

    public boolean c() {
        return this.f7261n.a();
    }

    public boolean canScrollHorizontally(int i10) {
        return this.f7257j.canScrollHorizontally(i10);
    }

    public boolean canScrollVertically(int i10) {
        return this.f7257j.canScrollVertically(i10);
    }

    /* access modifiers changed from: package-private */
    public boolean d() {
        return this.f7254g.getLayoutDirection() == 1;
    }

    /* access modifiers changed from: protected */
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof n) {
            int i10 = ((n) parcelable).f7284a;
            sparseArray.put(this.f7257j.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        i();
    }

    public boolean e() {
        return this.f7265r;
    }

    public void g(@NonNull i iVar) {
        this.f7250c.a(iVar);
    }

    @RequiresApi
    public CharSequence getAccessibilityClassName() {
        if (this.f7267t.a()) {
            return this.f7267t.g();
        }
        return super.getAccessibilityClassName();
    }

    @Nullable
    public RecyclerView.h getAdapter() {
        return this.f7257j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f7251d;
    }

    public int getItemDecorationCount() {
        return this.f7257j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f7266s;
    }

    public int getOrientation() {
        return this.f7254g.getOrientation() == 1 ? 1 : 0;
    }

    /* access modifiers changed from: package-private */
    public int getPageSize() {
        int i10;
        int i11;
        RecyclerView recyclerView = this.f7257j;
        if (getOrientation() == 0) {
            i10 = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            i11 = recyclerView.getPaddingRight();
        } else {
            i10 = recyclerView.getHeight() - recyclerView.getPaddingTop();
            i11 = recyclerView.getPaddingBottom();
        }
        return i10 - i11;
    }

    public int getScrollState() {
        return this.f7259l.f();
    }

    public void h() {
        if (this.f7262o.a() != null) {
            double e10 = this.f7259l.e();
            int i10 = (int) e10;
            float f10 = (float) (e10 - ((double) i10));
            this.f7262o.onPageScrolled(i10, f10, Math.round(((float) getPageSize()) * f10));
        }
    }

    public void j(int i10, boolean z10) {
        if (!c()) {
            k(i10, z10);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    /* access modifiers changed from: package-private */
    public void k(int i10, boolean z10) {
        int i11;
        RecyclerView.h adapter = getAdapter();
        if (adapter == null) {
            if (this.f7255h != -1) {
                this.f7255h = Math.max(i10, 0);
            }
        } else if (adapter.getItemCount() > 0) {
            int min = Math.min(Math.max(i10, 0), adapter.getItemCount() - 1);
            if (min != this.f7251d || !this.f7259l.h()) {
                int i12 = this.f7251d;
                if (min != i12 || !z10) {
                    double d10 = (double) i12;
                    this.f7251d = min;
                    this.f7267t.r();
                    if (!this.f7259l.h()) {
                        d10 = this.f7259l.e();
                    }
                    this.f7259l.k(min, z10);
                    if (!z10) {
                        this.f7257j.scrollToPosition(min);
                        return;
                    }
                    double d11 = (double) min;
                    if (Math.abs(d11 - d10) > 3.0d) {
                        RecyclerView recyclerView = this.f7257j;
                        if (d11 > d10) {
                            i11 = min - 3;
                        } else {
                            i11 = min + 3;
                        }
                        recyclerView.scrollToPosition(i11);
                        RecyclerView recyclerView2 = this.f7257j;
                        recyclerView2.post(new o(min, recyclerView2));
                        return;
                    }
                    this.f7257j.smoothScrollToPosition(min);
                }
            }
        }
    }

    public void n(@NonNull i iVar) {
        this.f7250c.b(iVar);
    }

    /* access modifiers changed from: package-private */
    public void o() {
        s sVar = this.f7258k;
        if (sVar != null) {
            View h10 = sVar.h(this.f7254g);
            if (h10 != null) {
                int position = this.f7254g.getPosition(h10);
                if (position != this.f7251d && getScrollState() == 0) {
                    this.f7260m.onPageSelected(position);
                }
                this.f7252e = false;
                return;
            }
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f7267t.i(accessibilityNodeInfo);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f7257j.getMeasuredWidth();
        int measuredHeight = this.f7257j.getMeasuredHeight();
        this.f7248a.left = getPaddingLeft();
        this.f7248a.right = (i12 - i10) - getPaddingRight();
        this.f7248a.top = getPaddingTop();
        this.f7248a.bottom = (i13 - i11) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f7248a, this.f7249b);
        RecyclerView recyclerView = this.f7257j;
        Rect rect = this.f7249b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f7252e) {
            o();
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        measureChild(this.f7257j, i10, i11);
        int measuredWidth = this.f7257j.getMeasuredWidth();
        int measuredHeight = this.f7257j.getMeasuredHeight();
        int measuredState = this.f7257j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        n nVar = (n) parcelable;
        super.onRestoreInstanceState(nVar.getSuperState());
        this.f7255h = nVar.f7285b;
        this.f7256i = nVar.f7286c;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Parcelable onSaveInstanceState() {
        n nVar = new n(super.onSaveInstanceState());
        nVar.f7284a = this.f7257j.getId();
        int i10 = this.f7255h;
        if (i10 == -1) {
            i10 = this.f7251d;
        }
        nVar.f7285b = i10;
        Parcelable parcelable = this.f7256i;
        if (parcelable != null) {
            nVar.f7286c = parcelable;
        } else {
            RecyclerView.h adapter = this.f7257j.getAdapter();
            if (adapter instanceof androidx.viewpager2.adapter.b) {
                nVar.f7286c = ((androidx.viewpager2.adapter.b) adapter).a();
            }
        }
        return nVar;
    }

    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @RequiresApi
    public boolean performAccessibilityAction(int i10, @Nullable Bundle bundle) {
        if (this.f7267t.c(i10, bundle)) {
            return this.f7267t.m(i10, bundle);
        }
        return super.performAccessibilityAction(i10, bundle);
    }

    public void setAdapter(@Nullable RecyclerView.h hVar) {
        RecyclerView.h adapter = this.f7257j.getAdapter();
        this.f7267t.f(adapter);
        m(adapter);
        this.f7257j.setAdapter(hVar);
        this.f7251d = 0;
        i();
        this.f7267t.e(hVar);
        f(hVar);
    }

    public void setCurrentItem(int i10) {
        j(i10, true);
    }

    @RequiresApi
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.f7267t.q();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 >= 1 || i10 == -1) {
            this.f7266s = i10;
            this.f7257j.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i10) {
        this.f7254g.setOrientation(i10);
        this.f7267t.s();
    }

    public void setPageTransformer(@Nullable k kVar) {
        if (kVar != null) {
            if (!this.f7264q) {
                this.f7263p = this.f7257j.getItemAnimator();
                this.f7264q = true;
            }
            this.f7257j.setItemAnimator((RecyclerView.m) null);
        } else if (this.f7264q) {
            this.f7257j.setItemAnimator(this.f7263p);
            this.f7263p = null;
            this.f7264q = false;
        }
        if (kVar != this.f7262o.a()) {
            this.f7262o.b(kVar);
            h();
        }
    }

    public void setUserInputEnabled(boolean z10) {
        this.f7265r = z10;
        this.f7267t.t();
    }

    static class n extends View.BaseSavedState {
        public static final Parcelable.Creator<n> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f7284a;

        /* renamed from: b  reason: collision with root package name */
        int f7285b;

        /* renamed from: c  reason: collision with root package name */
        Parcelable f7286c;

        class a implements Parcelable.ClassLoaderCreator<n> {
            a() {
            }

            /* renamed from: a */
            public n createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, (ClassLoader) null);
            }

            /* renamed from: b */
            public n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                if (Build.VERSION.SDK_INT >= 24) {
                    return new n(parcel, classLoader);
                }
                return new n(parcel);
            }

            /* renamed from: c */
            public n[] newArray(int i10) {
                return new n[i10];
            }
        }

        @RequiresApi
        @SuppressLint({"ClassVerificationFailure"})
        n(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel, classLoader);
        }

        private void a(Parcel parcel, ClassLoader classLoader) {
            this.f7284a = parcel.readInt();
            this.f7285b = parcel.readInt();
            this.f7286c = parcel.readParcelable(classLoader);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f7284a);
            parcel.writeInt(this.f7285b);
            parcel.writeParcelable(this.f7286c, i10);
        }

        n(Parcel parcel) {
            super(parcel);
            a(parcel, (ClassLoader) null);
        }

        n(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
