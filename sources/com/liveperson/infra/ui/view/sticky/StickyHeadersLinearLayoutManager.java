package com.liveperson.infra.ui.view.sticky;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.l;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.h;
import com.liveperson.infra.ui.view.sticky.a;
import java.util.ArrayList;
import java.util.List;

public class StickyHeadersLinearLayoutManager<T extends RecyclerView.h<l9.b> & a> extends LinearLayoutManager {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public T f20900a;

    /* renamed from: b  reason: collision with root package name */
    private float f20901b;

    /* renamed from: c  reason: collision with root package name */
    private float f20902c;

    /* renamed from: d  reason: collision with root package name */
    private int f20903d = 0;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public List<Integer> f20904e = new ArrayList(0);

    /* renamed from: f  reason: collision with root package name */
    private RecyclerView.j f20905f = new b(this, (a) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public View f20906g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f20907h = -1;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f20908i = -1;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f20909j = 0;

    /* renamed from: k  reason: collision with root package name */
    private c f20910k;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewTreeObserver f20911a;

        a(ViewTreeObserver viewTreeObserver) {
            this.f20911a = viewTreeObserver;
        }

        public void onGlobalLayout() {
            this.f20911a.removeOnGlobalLayoutListener(this);
            if (StickyHeadersLinearLayoutManager.this.f20908i != -1) {
                StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager = StickyHeadersLinearLayoutManager.this;
                stickyHeadersLinearLayoutManager.scrollToPositionWithOffset(stickyHeadersLinearLayoutManager.f20908i, StickyHeadersLinearLayoutManager.this.f20909j);
                StickyHeadersLinearLayoutManager.this.B(-1, Integer.MIN_VALUE);
            }
        }
    }

    private class b extends RecyclerView.j {
        private b() {
        }

        private void a(int i10) {
            int intValue = ((Integer) StickyHeadersLinearLayoutManager.this.f20904e.remove(i10)).intValue();
            int c10 = StickyHeadersLinearLayoutManager.this.r(intValue);
            if (c10 != -1) {
                StickyHeadersLinearLayoutManager.this.f20904e.add(c10, Integer.valueOf(intValue));
            } else {
                StickyHeadersLinearLayoutManager.this.f20904e.add(Integer.valueOf(intValue));
            }
        }

        public void onChanged() {
            StickyHeadersLinearLayoutManager.this.f20904e.clear();
            int itemCount = StickyHeadersLinearLayoutManager.this.f20900a.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                if (((a) StickyHeadersLinearLayoutManager.this.f20900a).o(i10)) {
                    StickyHeadersLinearLayoutManager.this.f20904e.add(Integer.valueOf(i10));
                }
            }
            if (StickyHeadersLinearLayoutManager.this.f20906g != null && !StickyHeadersLinearLayoutManager.this.f20904e.contains(Integer.valueOf(StickyHeadersLinearLayoutManager.this.f20907h))) {
                StickyHeadersLinearLayoutManager.this.x((RecyclerView.w) null);
            }
        }

        public void onItemRangeInserted(int i10, int i11) {
            int size = StickyHeadersLinearLayoutManager.this.f20904e.size();
            if (size > 0) {
                int c10 = StickyHeadersLinearLayoutManager.this.r(i10);
                while (c10 != -1 && c10 < size) {
                    StickyHeadersLinearLayoutManager.this.f20904e.set(c10, Integer.valueOf(((Integer) StickyHeadersLinearLayoutManager.this.f20904e.get(c10)).intValue() + i11));
                    c10++;
                }
            }
            for (int i12 = i10; i12 < i10 + i11; i12++) {
                if (((a) StickyHeadersLinearLayoutManager.this.f20900a).o(i12)) {
                    int c11 = StickyHeadersLinearLayoutManager.this.r(i12);
                    if (c11 != -1) {
                        StickyHeadersLinearLayoutManager.this.f20904e.add(c11, Integer.valueOf(i12));
                    } else {
                        StickyHeadersLinearLayoutManager.this.f20904e.add(Integer.valueOf(i12));
                    }
                }
            }
        }

        public void onItemRangeMoved(int i10, int i11, int i12) {
            int size = StickyHeadersLinearLayoutManager.this.f20904e.size();
            if (size <= 0) {
                return;
            }
            if (i10 < i11) {
                int c10 = StickyHeadersLinearLayoutManager.this.r(i10);
                while (c10 != -1 && c10 < size) {
                    int intValue = ((Integer) StickyHeadersLinearLayoutManager.this.f20904e.get(c10)).intValue();
                    if (intValue >= i10 && intValue < i10 + i12) {
                        StickyHeadersLinearLayoutManager.this.f20904e.set(c10, Integer.valueOf(intValue - (i11 - i10)));
                        a(c10);
                    } else if (intValue >= i10 + i12 && intValue <= i11) {
                        StickyHeadersLinearLayoutManager.this.f20904e.set(c10, Integer.valueOf(intValue - i12));
                        a(c10);
                    } else {
                        return;
                    }
                    c10++;
                }
                return;
            }
            int c11 = StickyHeadersLinearLayoutManager.this.r(i11);
            while (c11 != -1 && c11 < size) {
                int intValue2 = ((Integer) StickyHeadersLinearLayoutManager.this.f20904e.get(c11)).intValue();
                if (intValue2 >= i10 && intValue2 < i10 + i12) {
                    StickyHeadersLinearLayoutManager.this.f20904e.set(c11, Integer.valueOf(intValue2 + (i11 - i10)));
                    a(c11);
                } else if (intValue2 >= i11 && intValue2 <= i10) {
                    StickyHeadersLinearLayoutManager.this.f20904e.set(c11, Integer.valueOf(intValue2 + i12));
                    a(c11);
                } else {
                    return;
                }
                c11++;
            }
        }

        public void onItemRangeRemoved(int i10, int i11) {
            int size = StickyHeadersLinearLayoutManager.this.f20904e.size();
            if (size > 0) {
                int i12 = i10 + i11;
                for (int i13 = i12 - 1; i13 >= i10; i13--) {
                    int d10 = StickyHeadersLinearLayoutManager.this.p(i13);
                    if (d10 != -1) {
                        StickyHeadersLinearLayoutManager.this.f20904e.remove(d10);
                        size--;
                    }
                }
                if (StickyHeadersLinearLayoutManager.this.f20906g != null && !StickyHeadersLinearLayoutManager.this.f20904e.contains(Integer.valueOf(StickyHeadersLinearLayoutManager.this.f20907h))) {
                    StickyHeadersLinearLayoutManager.this.x((RecyclerView.w) null);
                }
                int c10 = StickyHeadersLinearLayoutManager.this.r(i12);
                while (c10 != -1 && c10 < size) {
                    StickyHeadersLinearLayoutManager.this.f20904e.set(c10, Integer.valueOf(((Integer) StickyHeadersLinearLayoutManager.this.f20904e.get(c10)).intValue() - i11));
                    c10++;
                }
            }
        }

        /* synthetic */ b(StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager, a aVar) {
            this();
        }
    }

    public interface c {
        void a();
    }

    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public Parcelable f20914a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f20915b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f20916c;

        class a implements Parcelable.Creator<d> {
            a() {
            }

            /* renamed from: a */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            /* renamed from: b */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.f20914a, i10);
            parcel.writeInt(this.f20915b);
            parcel.writeInt(this.f20916c);
        }

        public d(Parcel parcel) {
            this.f20914a = parcel.readParcelable(d.class.getClassLoader());
            this.f20915b = parcel.readInt();
            this.f20916c = parcel.readInt();
        }
    }

    public StickyHeadersLinearLayoutManager(Context context) {
        super(context);
    }

    /* access modifiers changed from: private */
    public void B(int i10, int i11) {
        this.f20908i = i10;
        this.f20909j = i11;
    }

    private void D(RecyclerView.w wVar, boolean z10) {
        View view;
        View view2;
        int i10;
        int i11;
        int i12;
        View childAt;
        int size = this.f20904e.size();
        int childCount = getChildCount();
        if (size > 0 && childCount > 0) {
            int i13 = 0;
            while (true) {
                view = null;
                if (i13 >= childCount) {
                    view2 = null;
                    i10 = -1;
                    i13 = -1;
                    break;
                }
                view2 = getChildAt(i13);
                RecyclerView.q qVar = (RecyclerView.q) view2.getLayoutParams();
                if (v(view2, qVar)) {
                    i10 = qVar.getViewAdapterPosition();
                    break;
                }
                i13++;
            }
            if (!(view2 == null || i10 == -1)) {
                int q10 = q(i10);
                if (q10 != -1) {
                    i11 = this.f20904e.get(q10).intValue();
                } else {
                    i11 = -1;
                }
                int i14 = q10 + 1;
                if (size > i14) {
                    i12 = this.f20904e.get(i14).intValue();
                } else {
                    i12 = -1;
                }
                if (i11 != -1 && ((i11 != i10 || u(view2)) && i12 != i11 + 1)) {
                    View view3 = this.f20906g;
                    if (!(view3 == null || getItemViewType(view3) == this.f20900a.getItemViewType(i11))) {
                        x(wVar);
                    }
                    if (this.f20906g == null) {
                        n(wVar, i11);
                    }
                    if (z10 || getPosition(this.f20906g) != i11) {
                        l(wVar, i11);
                    }
                    if (!(i12 == -1 || (childAt = getChildAt(i13 + (i12 - i10))) == this.f20906g)) {
                        view = childAt;
                    }
                    View view4 = this.f20906g;
                    view4.setTranslationX(s(view4, view));
                    View view5 = this.f20906g;
                    view5.setTranslationY(t(view5, view));
                    return;
                }
            }
        }
        if (this.f20906g != null) {
            x(wVar);
        }
    }

    private void k() {
        View view = this.f20906g;
        int i10 = this.f20903d + 1;
        this.f20903d = i10;
        if (i10 == 1 && view != null) {
            try {
                attachView(view);
            } catch (IllegalArgumentException e10) {
                u7.c.f17176a.q("StickyHeadersLinearLayoutManager", "Header is already attached", e10);
            } catch (Throwable th2) {
                u7.c.f17176a.q("StickyHeadersLinearLayoutManager", "Unknown error while attaching header", th2);
            }
        }
    }

    private void l(@NonNull RecyclerView.w wVar, int i10) {
        wVar.c(this.f20906g, i10);
        this.f20907h = i10;
        w(this.f20906g);
        if (this.f20908i != -1) {
            ViewTreeObserver viewTreeObserver = this.f20906g.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new a(viewTreeObserver));
        }
    }

    public static <T extends RecyclerView.h<l9.b> & a> StickyHeadersLinearLayoutManager<T> m(Context context, c cVar) {
        StickyHeadersLinearLayoutManager<T> stickyHeadersLinearLayoutManager = new StickyHeadersLinearLayoutManager<>(context);
        stickyHeadersLinearLayoutManager.A(cVar);
        return stickyHeadersLinearLayoutManager;
    }

    private void n(@NonNull RecyclerView.w wVar, int i10) {
        int i11;
        T t10 = this.f20900a;
        if (t10 == null) {
            i11 = 0;
        } else {
            i11 = t10.getItemCount();
        }
        if (i10 >= 0 && i10 < i11 && ((a) t10).o(i10)) {
            View p10 = wVar.p(i10);
            T t11 = this.f20900a;
            if (t11 instanceof a.C0287a) {
                ((a.C0287a) t11).y(p10, i10);
            }
            try {
                addView(p10);
                w(p10);
                ignoreView(p10);
                this.f20906g = p10;
                this.f20907h = i10;
                this.f20903d = 1;
            } catch (Throwable th2) {
                u7.c.f17176a.q("StickyHeadersLinearLayoutManager", "Error creating sticky header", th2);
                T t12 = this.f20900a;
                if (t12 instanceof a.C0287a) {
                    ((a.C0287a) t12).w(p10);
                }
                this.f20906g = null;
                this.f20907h = -1;
                this.f20903d = 0;
            }
        }
    }

    private void o() {
        View view = this.f20906g;
        int i10 = this.f20903d - 1;
        this.f20903d = i10;
        if (i10 == 0 && view != null) {
            detachView(view);
        }
    }

    /* access modifiers changed from: private */
    public int p(int i10) {
        int size = this.f20904e.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (this.f20904e.get(i12).intValue() > i10) {
                size = i12 - 1;
            } else if (this.f20904e.get(i12).intValue() >= i10) {
                return i12;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private int q(int i10) {
        int size = this.f20904e.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (this.f20904e.get(i12).intValue() > i10) {
                size = i12 - 1;
            } else {
                if (i12 < this.f20904e.size() - 1) {
                    int i13 = i12 + 1;
                    if (this.f20904e.get(i13).intValue() <= i10) {
                        i11 = i13;
                    }
                }
                return i12;
            }
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public int r(int i10) {
        int size = this.f20904e.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (i12 > 0) {
                int i13 = i12 - 1;
                if (this.f20904e.get(i13).intValue() >= i10) {
                    size = i13;
                }
            }
            if (this.f20904e.get(i12).intValue() >= i10) {
                return i12;
            }
            i11 = i12 + 1;
        }
        return -1;
    }

    private float s(View view, View view2) {
        if (getOrientation() == 1) {
            return this.f20901b;
        }
        float f10 = this.f20901b;
        if (getReverseLayout()) {
            f10 += (float) (getWidth() - view.getWidth());
        }
        if (view2 == null) {
            return f10;
        }
        if (getReverseLayout()) {
            return Math.max((float) view2.getRight(), f10);
        }
        return Math.min((float) (view2.getLeft() - view.getWidth()), f10);
    }

    private float t(View view, View view2) {
        if (getOrientation() != 1) {
            return this.f20902c;
        }
        float f10 = this.f20902c;
        if (getReverseLayout()) {
            f10 += (float) (getHeight() - view.getHeight());
        }
        if (view2 == null) {
            return f10;
        }
        if (getReverseLayout()) {
            return Math.max((float) view2.getBottom(), f10);
        }
        return Math.min((float) (view2.getTop() - view.getHeight()), f10);
    }

    private boolean u(View view) {
        if (getOrientation() == 1) {
            if (getReverseLayout()) {
                if (((float) view.getBottom()) - view.getTranslationY() > ((float) getHeight()) + this.f20902c) {
                    return true;
                }
                return false;
            } else if (((float) view.getTop()) + view.getTranslationY() < this.f20902c) {
                return true;
            } else {
                return false;
            }
        } else if (getReverseLayout()) {
            if (((float) view.getRight()) - view.getTranslationX() > ((float) getWidth()) + this.f20901b) {
                return true;
            }
            return false;
        } else if (((float) view.getLeft()) + view.getTranslationX() < this.f20901b) {
            return true;
        } else {
            return false;
        }
    }

    private boolean v(View view, RecyclerView.q qVar) {
        if (qVar.isItemRemoved() || qVar.isViewInvalid()) {
            return false;
        }
        if (getOrientation() == 1) {
            if (getReverseLayout()) {
                if (((float) view.getTop()) + view.getTranslationY() <= ((float) getHeight()) + this.f20902c) {
                    return true;
                }
                return false;
            } else if (((float) view.getBottom()) - view.getTranslationY() >= this.f20902c) {
                return true;
            } else {
                return false;
            }
        } else if (getReverseLayout()) {
            if (((float) view.getLeft()) + view.getTranslationX() <= ((float) getWidth()) + this.f20901b) {
                return true;
            }
            return false;
        } else if (((float) view.getRight()) - view.getTranslationX() >= this.f20901b) {
            return true;
        } else {
            return false;
        }
    }

    private void w(View view) {
        measureChildWithMargins(view, 0, 0);
        if (getOrientation() == 1) {
            view.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    /* access modifiers changed from: private */
    public void x(@Nullable RecyclerView.w wVar) {
        View view = this.f20906g;
        this.f20906g = null;
        this.f20907h = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        T t10 = this.f20900a;
        if (t10 instanceof a.C0287a) {
            ((a.C0287a) t10).w(view);
        }
        stopIgnoringView(view);
        removeView(view);
        if (wVar != null) {
            wVar.H(view);
        }
    }

    private void y(int i10, int i11, boolean z10) {
        B(-1, Integer.MIN_VALUE);
        if (!z10) {
            super.scrollToPositionWithOffset(i10, i11);
            return;
        }
        int q10 = q(i10);
        if (q10 == -1 || p(i10) != -1) {
            super.scrollToPositionWithOffset(i10, i11);
            return;
        }
        int i12 = i10 - 1;
        if (p(i12) != -1) {
            super.scrollToPositionWithOffset(i12, i11);
        } else if (this.f20906g == null || q10 != p(this.f20907h)) {
            B(i10, i11);
            super.scrollToPositionWithOffset(i10, i11);
        } else {
            if (i11 == Integer.MIN_VALUE) {
                i11 = 0;
            }
            super.scrollToPositionWithOffset(i10, i11 + this.f20906g.getHeight());
        }
    }

    private void z(RecyclerView.h hVar) {
        T t10 = this.f20900a;
        if (t10 != null) {
            t10.unregisterAdapterDataObserver(this.f20905f);
        }
        if (hVar instanceof a) {
            this.f20900a = hVar;
            hVar.registerAdapterDataObserver(this.f20905f);
            this.f20905f.onChanged();
            return;
        }
        this.f20900a = null;
        this.f20904e.clear();
    }

    public void A(c cVar) {
        this.f20910k = cVar;
    }

    public void C(float f10) {
        this.f20902c = f10;
        requestLayout();
    }

    public int computeHorizontalScrollExtent(RecyclerView.b0 b0Var) {
        o();
        int computeHorizontalScrollExtent = super.computeHorizontalScrollExtent(b0Var);
        k();
        return computeHorizontalScrollExtent;
    }

    public int computeHorizontalScrollOffset(RecyclerView.b0 b0Var) {
        o();
        int computeHorizontalScrollOffset = super.computeHorizontalScrollOffset(b0Var);
        k();
        return computeHorizontalScrollOffset;
    }

    public int computeHorizontalScrollRange(RecyclerView.b0 b0Var) {
        o();
        int computeHorizontalScrollRange = super.computeHorizontalScrollRange(b0Var);
        k();
        return computeHorizontalScrollRange;
    }

    public PointF computeScrollVectorForPosition(int i10) {
        o();
        PointF computeScrollVectorForPosition = super.computeScrollVectorForPosition(i10);
        k();
        return computeScrollVectorForPosition;
    }

    public int computeVerticalScrollExtent(RecyclerView.b0 b0Var) {
        o();
        int computeVerticalScrollExtent = super.computeVerticalScrollExtent(b0Var);
        k();
        return computeVerticalScrollExtent;
    }

    public int computeVerticalScrollOffset(RecyclerView.b0 b0Var) {
        o();
        int computeVerticalScrollOffset = super.computeVerticalScrollOffset(b0Var);
        k();
        return computeVerticalScrollOffset;
    }

    public int computeVerticalScrollRange(RecyclerView.b0 b0Var) {
        o();
        int computeVerticalScrollRange = super.computeVerticalScrollRange(b0Var);
        k();
        return computeVerticalScrollRange;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        o();
        int findFirstCompletelyVisibleItemPosition = super.findFirstCompletelyVisibleItemPosition();
        k();
        return findFirstCompletelyVisibleItemPosition;
    }

    public int findFirstVisibleItemPosition() {
        o();
        int findFirstVisibleItemPosition = super.findFirstVisibleItemPosition();
        k();
        return findFirstVisibleItemPosition;
    }

    public int findLastCompletelyVisibleItemPosition() {
        o();
        int findLastCompletelyVisibleItemPosition = super.findLastCompletelyVisibleItemPosition();
        k();
        return findLastCompletelyVisibleItemPosition;
    }

    public int findLastVisibleItemPosition() {
        o();
        int findLastVisibleItemPosition = super.findLastVisibleItemPosition();
        k();
        return findLastVisibleItemPosition;
    }

    public void onAdapterChanged(RecyclerView.h hVar, RecyclerView.h hVar2) {
        super.onAdapterChanged(hVar, hVar2);
        z(hVar2);
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        z(recyclerView.getAdapter());
    }

    public View onFocusSearchFailed(View view, int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        o();
        View onFocusSearchFailed = super.onFocusSearchFailed(view, i10, wVar, b0Var);
        k();
        return onFocusSearchFailed;
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.w wVar, @NonNull RecyclerView.b0 b0Var, @NonNull l lVar) {
        super.onInitializeAccessibilityNodeInfo(wVar, b0Var, lVar);
    }

    public void onInitializeAccessibilityNodeInfoForItem(@NonNull RecyclerView.w wVar, @NonNull RecyclerView.b0 b0Var, @NonNull View view, @NonNull l lVar) {
        if (view != this.f20906g) {
            super.onInitializeAccessibilityNodeInfoForItem(wVar, b0Var, view, lVar);
        }
    }

    public void onLayoutChildren(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        o();
        try {
            super.onLayoutChildren(wVar, b0Var);
        } catch (IndexOutOfBoundsException unused) {
            if (this.f20910k != null) {
                this.f20910k.a();
            }
        } catch (Throwable th2) {
            u7.c.f17176a.q("StickyHeadersLinearLayoutManager", "Error occurred while layout children", th2);
        }
        k();
        if (!b0Var.e()) {
            D(wVar, true);
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.f20908i = dVar.f20915b;
            this.f20909j = dVar.f20916c;
            parcelable = dVar.f20914a;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public Parcelable onSaveInstanceState() {
        d dVar = new d();
        Parcelable unused = dVar.f20914a = super.onSaveInstanceState();
        int unused2 = dVar.f20915b = this.f20908i;
        int unused3 = dVar.f20916c = this.f20909j;
        return dVar;
    }

    public int scrollHorizontallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        o();
        int scrollHorizontallyBy = super.scrollHorizontallyBy(i10, wVar, b0Var);
        k();
        if (scrollHorizontallyBy != 0) {
            D(wVar, false);
        }
        return scrollHorizontallyBy;
    }

    public void scrollToPosition(int i10) {
        scrollToPositionWithOffset(i10, Integer.MIN_VALUE);
    }

    public void scrollToPositionWithOffset(int i10, int i11) {
        y(i10, i11, true);
    }

    public int scrollVerticallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        o();
        int scrollVerticallyBy = super.scrollVerticallyBy(i10, wVar, b0Var);
        k();
        if (scrollVerticallyBy != 0) {
            D(wVar, false);
        }
        return scrollVerticallyBy;
    }
}
