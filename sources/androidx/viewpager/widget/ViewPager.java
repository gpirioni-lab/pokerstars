package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.h0;
import androidx.core.view.n0;
import androidx.core.view.x2;
import com.google.logging.type.LogSeverity;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ViewPager extends ViewGroup {

    /* renamed from: r0  reason: collision with root package name */
    static final int[] f7154r0 = {16842931};

    /* renamed from: s0  reason: collision with root package name */
    private static final Comparator<f> f7155s0 = new a();

    /* renamed from: t0  reason: collision with root package name */
    private static final Interpolator f7156t0 = new b();

    /* renamed from: u0  reason: collision with root package name */
    private static final o f7157u0 = new o();
    private int A;
    private int B;
    private int C;
    private float D;
    private float E;
    private float F;
    private float G;
    private int H = -1;
    private VelocityTracker I;
    private int K;
    private int L;
    private int O;
    private int P;
    private boolean Q;
    private EdgeEffect R;
    private EdgeEffect S;
    private boolean T = true;

    /* renamed from: a  reason: collision with root package name */
    private int f7158a;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f7159a0 = false;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<f> f7160b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final f f7161c = new f();

    /* renamed from: d  reason: collision with root package name */
    private final Rect f7162d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    a f7163e;

    /* renamed from: f  reason: collision with root package name */
    int f7164f;

    /* renamed from: f0  reason: collision with root package name */
    private boolean f7165f0;

    /* renamed from: g  reason: collision with root package name */
    private int f7166g = -1;

    /* renamed from: g0  reason: collision with root package name */
    private int f7167g0;

    /* renamed from: h  reason: collision with root package name */
    private Parcelable f7168h = null;

    /* renamed from: h0  reason: collision with root package name */
    private List<j> f7169h0;

    /* renamed from: i  reason: collision with root package name */
    private ClassLoader f7170i = null;

    /* renamed from: i0  reason: collision with root package name */
    private j f7171i0;

    /* renamed from: j  reason: collision with root package name */
    private Scroller f7172j;

    /* renamed from: j0  reason: collision with root package name */
    private j f7173j0;

    /* renamed from: k  reason: collision with root package name */
    private boolean f7174k;

    /* renamed from: k0  reason: collision with root package name */
    private List<i> f7175k0;

    /* renamed from: l  reason: collision with root package name */
    private l f7176l;

    /* renamed from: l0  reason: collision with root package name */
    private k f7177l0;

    /* renamed from: m  reason: collision with root package name */
    private int f7178m;

    /* renamed from: m0  reason: collision with root package name */
    private int f7179m0;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f7180n;

    /* renamed from: n0  reason: collision with root package name */
    private int f7181n0;

    /* renamed from: o  reason: collision with root package name */
    private int f7182o;

    /* renamed from: o0  reason: collision with root package name */
    private ArrayList<View> f7183o0;

    /* renamed from: p  reason: collision with root package name */
    private int f7184p;

    /* renamed from: p0  reason: collision with root package name */
    private final Runnable f7185p0 = new c();

    /* renamed from: q  reason: collision with root package name */
    private float f7186q = -3.4028235E38f;

    /* renamed from: q0  reason: collision with root package name */
    private int f7187q0 = 0;

    /* renamed from: r  reason: collision with root package name */
    private float f7188r = Float.MAX_VALUE;

    /* renamed from: s  reason: collision with root package name */
    private int f7189s;

    /* renamed from: t  reason: collision with root package name */
    private int f7190t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f7191u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f7192v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f7193w;

    /* renamed from: x  reason: collision with root package name */
    private int f7194x = 1;

    /* renamed from: y  reason: collision with root package name */
    private boolean f7195y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f7196z;

    static class a implements Comparator<f> {
        a() {
        }

        /* renamed from: a */
        public int compare(f fVar, f fVar2) {
            return fVar.f7201b - fVar2.f7201b;
        }
    }

    static class b implements Interpolator {
        b() {
        }

        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.E();
        }
    }

    class d implements h0 {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f7198a = new Rect();

        d() {
        }

        public x2 onApplyWindowInsets(View view, x2 x2Var) {
            x2 h02 = n0.h0(view, x2Var);
            if (h02.p()) {
                return h02;
            }
            Rect rect = this.f7198a;
            rect.left = h02.j();
            rect.top = h02.l();
            rect.right = h02.k();
            rect.bottom = h02.i();
            int childCount = ViewPager.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                x2 i11 = n0.i(ViewPager.this.getChildAt(i10), h02);
                rect.left = Math.min(i11.j(), rect.left);
                rect.top = Math.min(i11.l(), rect.top);
                rect.right = Math.min(i11.k(), rect.right);
                rect.bottom = Math.min(i11.i(), rect.bottom);
            }
            return h02.q(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Inherited
    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {
    }

    static class f {

        /* renamed from: a  reason: collision with root package name */
        Object f7200a;

        /* renamed from: b  reason: collision with root package name */
        int f7201b;

        /* renamed from: c  reason: collision with root package name */
        boolean f7202c;

        /* renamed from: d  reason: collision with root package name */
        float f7203d;

        /* renamed from: e  reason: collision with root package name */
        float f7204e;

        f() {
        }
    }

    class h extends androidx.core.view.a {
        h() {
        }

        private boolean a() {
            a aVar = ViewPager.this.f7163e;
            return aVar != null && aVar.e() > 1;
        }

        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            a aVar;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(a());
            if (accessibilityEvent.getEventType() == 4096 && (aVar = ViewPager.this.f7163e) != null) {
                accessibilityEvent.setItemCount(aVar.e());
                accessibilityEvent.setFromIndex(ViewPager.this.f7164f);
                accessibilityEvent.setToIndex(ViewPager.this.f7164f);
            }
        }

        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.l lVar) {
            super.onInitializeAccessibilityNodeInfo(view, lVar);
            lVar.b0(ViewPager.class.getName());
            lVar.w0(a());
            if (ViewPager.this.canScrollHorizontally(1)) {
                lVar.a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                lVar.a(8192);
            }
        }

        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            if (i10 != 4096) {
                if (i10 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f7164f - 1);
                return true;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                ViewPager viewPager2 = ViewPager.this;
                viewPager2.setCurrentItem(viewPager2.f7164f + 1);
                return true;
            }
        }
    }

    public interface i {
        void onAdapterChanged(@NonNull ViewPager viewPager, @Nullable a aVar, @Nullable a aVar2);
    }

    public interface j {
        void onPageScrollStateChanged(int i10);

        void onPageScrolled(int i10, float f10, int i11);

        void onPageSelected(int i10);
    }

    public interface k {
        void a(@NonNull View view, float f10);
    }

    private class l extends DataSetObserver {
        l() {
        }

        public void onChanged() {
            ViewPager.this.h();
        }

        public void onInvalidated() {
            ViewPager.this.h();
        }
    }

    public static class m extends androidx.customview.view.a {
        public static final Parcelable.Creator<m> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f7213a;

        /* renamed from: b  reason: collision with root package name */
        Parcelable f7214b;

        /* renamed from: c  reason: collision with root package name */
        ClassLoader f7215c;

        static class a implements Parcelable.ClassLoaderCreator<m> {
            a() {
            }

            /* renamed from: a */
            public m createFromParcel(Parcel parcel) {
                return new m(parcel, (ClassLoader) null);
            }

            /* renamed from: b */
            public m createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new m(parcel, classLoader);
            }

            /* renamed from: c */
            public m[] newArray(int i10) {
                return new m[i10];
            }
        }

        public m(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f7213a + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f7213a);
            parcel.writeParcelable(this.f7214b, i10);
        }

        m(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f7213a = parcel.readInt();
            this.f7214b = parcel.readParcelable(classLoader);
            this.f7215c = classLoader;
        }
    }

    public static class n implements j {
        public void onPageScrollStateChanged(int i10) {
        }

        public void onPageScrolled(int i10, float f10, int i11) {
        }

        public void onPageSelected(int i10) {
        }
    }

    static class o implements Comparator<View> {
        o() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            g gVar = (g) view.getLayoutParams();
            g gVar2 = (g) view2.getLayoutParams();
            boolean z10 = gVar.f7205a;
            if (z10 == gVar2.f7205a) {
                return gVar.f7209e - gVar2.f7209e;
            }
            if (z10) {
                return 1;
            }
            return -1;
        }
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        v();
    }

    private boolean C(int i10) {
        if (this.f7160b.size() != 0) {
            f t10 = t();
            int clientWidth = getClientWidth();
            int i11 = this.f7178m;
            int i12 = clientWidth + i11;
            float f10 = (float) clientWidth;
            int i13 = t10.f7201b;
            float f11 = ((((float) i10) / f10) - t10.f7204e) / (t10.f7203d + (((float) i11) / f10));
            this.f7165f0 = false;
            y(i13, f11, (int) (((float) i12) * f11));
            if (this.f7165f0) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.T) {
            return false;
        } else {
            this.f7165f0 = false;
            y(0, 0.0f, 0);
            if (this.f7165f0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    private boolean D(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.D - f10;
        this.D = f10;
        float scrollX = ((float) getScrollX()) + f11;
        float clientWidth = (float) getClientWidth();
        float f12 = this.f7186q * clientWidth;
        float f13 = this.f7188r * clientWidth;
        boolean z12 = false;
        f fVar = this.f7160b.get(0);
        ArrayList<f> arrayList = this.f7160b;
        f fVar2 = arrayList.get(arrayList.size() - 1);
        if (fVar.f7201b != 0) {
            f12 = fVar.f7204e * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (fVar2.f7201b != this.f7163e.e() - 1) {
            f13 = fVar2.f7204e * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.R.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.S.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.D += scrollX - ((float) i10);
        scrollTo(i10, getScrollY());
        C(i10);
        return z12;
    }

    private void G(int i10, int i11, int i12, int i13) {
        float f10;
        if (i11 <= 0 || this.f7160b.isEmpty()) {
            f u10 = u(this.f7164f);
            if (u10 != null) {
                f10 = Math.min(u10.f7204e, this.f7188r);
            } else {
                f10 = 0.0f;
            }
            int paddingLeft = (int) (f10 * ((float) ((i10 - getPaddingLeft()) - getPaddingRight())));
            if (paddingLeft != getScrollX()) {
                g(false);
                scrollTo(paddingLeft, getScrollY());
            }
        } else if (!this.f7172j.isFinished()) {
            this.f7172j.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((((float) getScrollX()) / ((float) (((i11 - getPaddingLeft()) - getPaddingRight()) + i13))) * ((float) (((i10 - getPaddingLeft()) - getPaddingRight()) + i12))), getScrollY());
        }
    }

    private void H() {
        int i10 = 0;
        while (i10 < getChildCount()) {
            if (!((g) getChildAt(i10).getLayoutParams()).f7205a) {
                removeViewAt(i10);
                i10--;
            }
            i10++;
        }
    }

    private void K(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    private boolean L() {
        this.H = -1;
        o();
        this.R.onRelease();
        this.S.onRelease();
        if (this.R.isFinished() || this.S.isFinished()) {
            return true;
        }
        return false;
    }

    private void M(int i10, boolean z10, int i11, boolean z11) {
        int i12;
        f u10 = u(i10);
        if (u10 != null) {
            i12 = (int) (((float) getClientWidth()) * Math.max(this.f7186q, Math.min(u10.f7204e, this.f7188r)));
        } else {
            i12 = 0;
        }
        if (z10) {
            Q(i12, 0, i11);
            if (z11) {
                k(i10);
                return;
            }
            return;
        }
        if (z11) {
            k(i10);
        }
        g(false);
        scrollTo(i12, 0);
        C(i12);
    }

    private void R() {
        if (this.f7181n0 != 0) {
            ArrayList<View> arrayList = this.f7183o0;
            if (arrayList == null) {
                this.f7183o0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.f7183o0.add(getChildAt(i10));
            }
            Collections.sort(this.f7183o0, f7157u0);
        }
    }

    private void e(f fVar, int i10, f fVar2) {
        float f10;
        float f11;
        float f12;
        int i11;
        int i12;
        f fVar3;
        f fVar4;
        int e10 = this.f7163e.e();
        int clientWidth = getClientWidth();
        if (clientWidth > 0) {
            f10 = ((float) this.f7178m) / ((float) clientWidth);
        } else {
            f10 = 0.0f;
        }
        if (fVar2 != null) {
            int i13 = fVar2.f7201b;
            int i14 = fVar.f7201b;
            if (i13 < i14) {
                float f13 = fVar2.f7204e + fVar2.f7203d + f10;
                int i15 = i13 + 1;
                int i16 = 0;
                while (i15 <= fVar.f7201b && i16 < this.f7160b.size()) {
                    Object obj = this.f7160b.get(i16);
                    while (true) {
                        fVar4 = (f) obj;
                        if (i15 > fVar4.f7201b && i16 < this.f7160b.size() - 1) {
                            i16++;
                            obj = this.f7160b.get(i16);
                        }
                    }
                    while (i15 < fVar4.f7201b) {
                        f13 += this.f7163e.h(i15) + f10;
                        i15++;
                    }
                    fVar4.f7204e = f13;
                    f13 += fVar4.f7203d + f10;
                    i15++;
                }
            } else if (i13 > i14) {
                int size = this.f7160b.size() - 1;
                float f14 = fVar2.f7204e;
                while (true) {
                    i13--;
                    if (i13 < fVar.f7201b || size < 0) {
                        break;
                    }
                    Object obj2 = this.f7160b.get(size);
                    while (true) {
                        fVar3 = (f) obj2;
                        if (i13 < fVar3.f7201b && size > 0) {
                            size--;
                            obj2 = this.f7160b.get(size);
                        }
                    }
                    while (i13 > fVar3.f7201b) {
                        f14 -= this.f7163e.h(i13) + f10;
                        i13--;
                    }
                    f14 -= fVar3.f7203d + f10;
                    fVar3.f7204e = f14;
                }
            }
        }
        int size2 = this.f7160b.size();
        float f15 = fVar.f7204e;
        int i17 = fVar.f7201b;
        int i18 = i17 - 1;
        if (i17 == 0) {
            f11 = f15;
        } else {
            f11 = -3.4028235E38f;
        }
        this.f7186q = f11;
        int i19 = e10 - 1;
        if (i17 == i19) {
            f12 = (fVar.f7203d + f15) - 1.0f;
        } else {
            f12 = Float.MAX_VALUE;
        }
        this.f7188r = f12;
        int i20 = i10 - 1;
        while (i20 >= 0) {
            f fVar5 = this.f7160b.get(i20);
            while (true) {
                i12 = fVar5.f7201b;
                if (i18 <= i12) {
                    break;
                }
                f15 -= this.f7163e.h(i18) + f10;
                i18--;
            }
            f15 -= fVar5.f7203d + f10;
            fVar5.f7204e = f15;
            if (i12 == 0) {
                this.f7186q = f15;
            }
            i20--;
            i18--;
        }
        float f16 = fVar.f7204e + fVar.f7203d + f10;
        int i21 = fVar.f7201b + 1;
        int i22 = i10 + 1;
        while (i22 < size2) {
            f fVar6 = this.f7160b.get(i22);
            while (true) {
                i11 = fVar6.f7201b;
                if (i21 >= i11) {
                    break;
                }
                f16 += this.f7163e.h(i21) + f10;
                i21++;
            }
            if (i11 == i19) {
                this.f7188r = (fVar6.f7203d + f16) - 1.0f;
            }
            fVar6.f7204e = f16;
            f16 += fVar6.f7203d + f10;
            i22++;
            i21++;
        }
        this.f7159a0 = false;
    }

    private void g(boolean z10) {
        boolean z11;
        if (this.f7187q0 == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f7172j.isFinished()) {
                this.f7172j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f7172j.getCurrX();
                int currY = this.f7172j.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        C(currX);
                    }
                }
            }
        }
        this.f7193w = false;
        for (int i10 = 0; i10 < this.f7160b.size(); i10++) {
            f fVar = this.f7160b.get(i10);
            if (fVar.f7202c) {
                fVar.f7202c = false;
                z11 = true;
            }
        }
        if (!z11) {
            return;
        }
        if (z10) {
            n0.n0(this, this.f7185p0);
        } else {
            this.f7185p0.run();
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int i(int i10, float f10, int i11, int i12) {
        float f11;
        if (Math.abs(i12) <= this.O || Math.abs(i11) <= this.K) {
            if (i10 >= this.f7164f) {
                f11 = 0.4f;
            } else {
                f11 = 0.6f;
            }
            i10 += (int) (f10 + f11);
        } else if (i11 <= 0) {
            i10++;
        }
        if (this.f7160b.size() <= 0) {
            return i10;
        }
        ArrayList<f> arrayList = this.f7160b;
        return Math.max(this.f7160b.get(0).f7201b, Math.min(i10, arrayList.get(arrayList.size() - 1).f7201b));
    }

    private void j(int i10, float f10, int i11) {
        j jVar = this.f7171i0;
        if (jVar != null) {
            jVar.onPageScrolled(i10, f10, i11);
        }
        List<j> list = this.f7169h0;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                j jVar2 = this.f7169h0.get(i12);
                if (jVar2 != null) {
                    jVar2.onPageScrolled(i10, f10, i11);
                }
            }
        }
        j jVar3 = this.f7173j0;
        if (jVar3 != null) {
            jVar3.onPageScrolled(i10, f10, i11);
        }
    }

    private void k(int i10) {
        j jVar = this.f7171i0;
        if (jVar != null) {
            jVar.onPageSelected(i10);
        }
        List<j> list = this.f7169h0;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = this.f7169h0.get(i11);
                if (jVar2 != null) {
                    jVar2.onPageSelected(i10);
                }
            }
        }
        j jVar3 = this.f7173j0;
        if (jVar3 != null) {
            jVar3.onPageSelected(i10);
        }
    }

    private void l(int i10) {
        j jVar = this.f7171i0;
        if (jVar != null) {
            jVar.onPageScrollStateChanged(i10);
        }
        List<j> list = this.f7169h0;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = this.f7169h0.get(i11);
                if (jVar2 != null) {
                    jVar2.onPageScrollStateChanged(i10);
                }
            }
        }
        j jVar3 = this.f7173j0;
        if (jVar3 != null) {
            jVar3.onPageScrollStateChanged(i10);
        }
    }

    private void n(boolean z10) {
        int i10;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (z10) {
                i10 = this.f7179m0;
            } else {
                i10 = 0;
            }
            getChildAt(i11).setLayerType(i10, (Paint) null);
        }
    }

    private void o() {
        this.f7195y = false;
        this.f7196z = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
    }

    private Rect q(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.f7192v != z10) {
            this.f7192v = z10;
        }
    }

    private f t() {
        float f10;
        float f11;
        int i10;
        int clientWidth = getClientWidth();
        float f12 = 0.0f;
        if (clientWidth > 0) {
            f10 = ((float) getScrollX()) / ((float) clientWidth);
        } else {
            f10 = 0.0f;
        }
        if (clientWidth > 0) {
            f11 = ((float) this.f7178m) / ((float) clientWidth);
        } else {
            f11 = 0.0f;
        }
        f fVar = null;
        float f13 = 0.0f;
        int i11 = -1;
        int i12 = 0;
        boolean z10 = true;
        while (i12 < this.f7160b.size()) {
            f fVar2 = this.f7160b.get(i12);
            if (!z10 && fVar2.f7201b != (i10 = i11 + 1)) {
                fVar2 = this.f7161c;
                fVar2.f7204e = f12 + f13 + f11;
                fVar2.f7201b = i10;
                fVar2.f7203d = this.f7163e.h(i10);
                i12--;
            }
            f12 = fVar2.f7204e;
            float f14 = fVar2.f7203d + f12 + f11;
            if (!z10 && f10 < f12) {
                return fVar;
            }
            if (f10 < f14 || i12 == this.f7160b.size() - 1) {
                return fVar2;
            }
            i11 = fVar2.f7201b;
            f13 = fVar2.f7203d;
            i12++;
            fVar = fVar2;
            z10 = false;
        }
        return fVar;
    }

    private static boolean w(@NonNull View view) {
        if (view.getClass().getAnnotation(e.class) != null) {
            return true;
        }
        return false;
    }

    private boolean x(float f10, float f11) {
        return (f10 < ((float) this.B) && f11 > 0.0f) || (f10 > ((float) (getWidth() - this.B)) && f11 < 0.0f);
    }

    private void z(MotionEvent motionEvent) {
        int i10;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.H) {
            if (actionIndex == 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.D = motionEvent.getX(i10);
            this.H = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean A() {
        int i10 = this.f7164f;
        if (i10 <= 0) {
            return false;
        }
        N(i10 - 1, true);
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean B() {
        a aVar = this.f7163e;
        if (aVar == null || this.f7164f >= aVar.e() - 1) {
            return false;
        }
        N(this.f7164f + 1, true);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void E() {
        F(this.f7164f);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0060, code lost:
        if (r9 == r10) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0066, code lost:
        r8 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F(int r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.f7164f
            if (r2 == r1) goto L_0x000f
            androidx.viewpager.widget.ViewPager$f r2 = r0.u(r2)
            r0.f7164f = r1
            goto L_0x0010
        L_0x000f:
            r2 = 0
        L_0x0010:
            androidx.viewpager.widget.a r1 = r0.f7163e
            if (r1 != 0) goto L_0x0018
            r17.R()
            return
        L_0x0018:
            boolean r1 = r0.f7193w
            if (r1 == 0) goto L_0x0020
            r17.R()
            return
        L_0x0020:
            android.os.IBinder r1 = r17.getWindowToken()
            if (r1 != 0) goto L_0x0027
            return
        L_0x0027:
            androidx.viewpager.widget.a r1 = r0.f7163e
            r1.s(r0)
            int r1 = r0.f7194x
            int r4 = r0.f7164f
            int r4 = r4 - r1
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
            androidx.viewpager.widget.a r6 = r0.f7163e
            int r6 = r6.e()
            int r7 = r6 + -1
            int r8 = r0.f7164f
            int r8 = r8 + r1
            int r1 = java.lang.Math.min(r7, r8)
            int r7 = r0.f7158a
            if (r6 != r7) goto L_0x020e
            r7 = 0
        L_0x004a:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r8 = r0.f7160b
            int r8 = r8.size()
            if (r7 >= r8) goto L_0x0066
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r8 = r0.f7160b
            java.lang.Object r8 = r8.get(r7)
            androidx.viewpager.widget.ViewPager$f r8 = (androidx.viewpager.widget.ViewPager.f) r8
            int r9 = r8.f7201b
            int r10 = r0.f7164f
            if (r9 < r10) goto L_0x0063
            if (r9 != r10) goto L_0x0066
            goto L_0x0067
        L_0x0063:
            int r7 = r7 + 1
            goto L_0x004a
        L_0x0066:
            r8 = 0
        L_0x0067:
            if (r8 != 0) goto L_0x0071
            if (r6 <= 0) goto L_0x0071
            int r8 = r0.f7164f
            androidx.viewpager.widget.ViewPager$f r8 = r0.a(r8, r7)
        L_0x0071:
            r9 = 0
            if (r8 == 0) goto L_0x019b
            int r10 = r7 + -1
            if (r10 < 0) goto L_0x0081
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r11 = r0.f7160b
            java.lang.Object r11 = r11.get(r10)
            androidx.viewpager.widget.ViewPager$f r11 = (androidx.viewpager.widget.ViewPager.f) r11
            goto L_0x0082
        L_0x0081:
            r11 = 0
        L_0x0082:
            int r12 = r17.getClientWidth()
            r13 = 1073741824(0x40000000, float:2.0)
            if (r12 > 0) goto L_0x008c
            r14 = 0
            goto L_0x0098
        L_0x008c:
            float r14 = r8.f7203d
            float r14 = r13 - r14
            int r15 = r17.getPaddingLeft()
            float r15 = (float) r15
            float r3 = (float) r12
            float r15 = r15 / r3
            float r14 = r14 + r15
        L_0x0098:
            int r3 = r0.f7164f
            int r3 = r3 + -1
            r15 = 0
        L_0x009d:
            if (r3 < 0) goto L_0x00fd
            int r16 = (r15 > r14 ? 1 : (r15 == r14 ? 0 : -1))
            if (r16 < 0) goto L_0x00cb
            if (r3 >= r4) goto L_0x00cb
            if (r11 != 0) goto L_0x00a8
            goto L_0x00fd
        L_0x00a8:
            int r5 = r11.f7201b
            if (r3 != r5) goto L_0x00f9
            boolean r5 = r11.f7202c
            if (r5 != 0) goto L_0x00f9
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            r5.remove(r10)
            androidx.viewpager.widget.a r5 = r0.f7163e
            java.lang.Object r11 = r11.f7200a
            r5.b(r0, r3, r11)
            int r10 = r10 + -1
            int r7 = r7 + -1
            if (r10 < 0) goto L_0x00f7
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            java.lang.Object r5 = r5.get(r10)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            goto L_0x00f8
        L_0x00cb:
            if (r11 == 0) goto L_0x00e1
            int r5 = r11.f7201b
            if (r3 != r5) goto L_0x00e1
            float r5 = r11.f7203d
            float r15 = r15 + r5
            int r10 = r10 + -1
            if (r10 < 0) goto L_0x00f7
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            java.lang.Object r5 = r5.get(r10)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            goto L_0x00f8
        L_0x00e1:
            int r5 = r10 + 1
            androidx.viewpager.widget.ViewPager$f r5 = r0.a(r3, r5)
            float r5 = r5.f7203d
            float r15 = r15 + r5
            int r7 = r7 + 1
            if (r10 < 0) goto L_0x00f7
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            java.lang.Object r5 = r5.get(r10)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            goto L_0x00f8
        L_0x00f7:
            r5 = 0
        L_0x00f8:
            r11 = r5
        L_0x00f9:
            int r3 = r3 + -1
            r5 = 0
            goto L_0x009d
        L_0x00fd:
            float r3 = r8.f7203d
            int r4 = r7 + 1
            int r5 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r5 >= 0) goto L_0x018f
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0116
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            java.lang.Object r5 = r5.get(r4)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            goto L_0x0117
        L_0x0116:
            r5 = 0
        L_0x0117:
            if (r12 > 0) goto L_0x011b
            r10 = 0
            goto L_0x0123
        L_0x011b:
            int r10 = r17.getPaddingRight()
            float r10 = (float) r10
            float r11 = (float) r12
            float r10 = r10 / r11
            float r10 = r10 + r13
        L_0x0123:
            int r11 = r0.f7164f
        L_0x0125:
            int r11 = r11 + 1
            if (r11 >= r6) goto L_0x018f
            int r12 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r12 < 0) goto L_0x0159
            if (r11 <= r1) goto L_0x0159
            if (r5 != 0) goto L_0x0132
            goto L_0x018f
        L_0x0132:
            int r12 = r5.f7201b
            if (r11 != r12) goto L_0x018e
            boolean r12 = r5.f7202c
            if (r12 != 0) goto L_0x018e
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r12 = r0.f7160b
            r12.remove(r4)
            androidx.viewpager.widget.a r12 = r0.f7163e
            java.lang.Object r5 = r5.f7200a
            r12.b(r0, r11, r5)
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0157
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            java.lang.Object r5 = r5.get(r4)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            goto L_0x018e
        L_0x0157:
            r5 = 0
            goto L_0x018e
        L_0x0159:
            if (r5 == 0) goto L_0x0175
            int r12 = r5.f7201b
            if (r11 != r12) goto L_0x0175
            float r5 = r5.f7203d
            float r3 = r3 + r5
            int r4 = r4 + 1
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0157
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            java.lang.Object r5 = r5.get(r4)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            goto L_0x018e
        L_0x0175:
            androidx.viewpager.widget.ViewPager$f r5 = r0.a(r11, r4)
            int r4 = r4 + 1
            float r5 = r5.f7203d
            float r3 = r3 + r5
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0157
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            java.lang.Object r5 = r5.get(r4)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
        L_0x018e:
            goto L_0x0125
        L_0x018f:
            r0.e(r8, r7, r2)
            androidx.viewpager.widget.a r1 = r0.f7163e
            int r2 = r0.f7164f
            java.lang.Object r3 = r8.f7200a
            r1.p(r0, r2, r3)
        L_0x019b:
            androidx.viewpager.widget.a r1 = r0.f7163e
            r1.d(r0)
            int r1 = r17.getChildCount()
            r2 = 0
        L_0x01a5:
            if (r2 >= r1) goto L_0x01ce
            android.view.View r3 = r0.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r4 = (androidx.viewpager.widget.ViewPager.g) r4
            r4.f7210f = r2
            boolean r5 = r4.f7205a
            if (r5 != 0) goto L_0x01cb
            float r5 = r4.f7207c
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 != 0) goto L_0x01cb
            androidx.viewpager.widget.ViewPager$f r3 = r0.s(r3)
            if (r3 == 0) goto L_0x01cb
            float r5 = r3.f7203d
            r4.f7207c = r5
            int r3 = r3.f7201b
            r4.f7209e = r3
        L_0x01cb:
            int r2 = r2 + 1
            goto L_0x01a5
        L_0x01ce:
            r17.R()
            boolean r1 = r17.hasFocus()
            if (r1 == 0) goto L_0x020d
            android.view.View r1 = r17.findFocus()
            if (r1 == 0) goto L_0x01e2
            androidx.viewpager.widget.ViewPager$f r3 = r0.r(r1)
            goto L_0x01e3
        L_0x01e2:
            r3 = 0
        L_0x01e3:
            if (r3 == 0) goto L_0x01eb
            int r1 = r3.f7201b
            int r2 = r0.f7164f
            if (r1 == r2) goto L_0x020d
        L_0x01eb:
            r5 = 0
        L_0x01ec:
            int r1 = r17.getChildCount()
            if (r5 >= r1) goto L_0x020d
            android.view.View r1 = r0.getChildAt(r5)
            androidx.viewpager.widget.ViewPager$f r2 = r0.s(r1)
            if (r2 == 0) goto L_0x020a
            int r2 = r2.f7201b
            int r3 = r0.f7164f
            if (r2 != r3) goto L_0x020a
            r2 = 2
            boolean r1 = r1.requestFocus(r2)
            if (r1 == 0) goto L_0x020a
            goto L_0x020d
        L_0x020a:
            int r5 = r5 + 1
            goto L_0x01ec
        L_0x020d:
            return
        L_0x020e:
            android.content.res.Resources r1 = r17.getResources()     // Catch:{ NotFoundException -> 0x021b }
            int r2 = r17.getId()     // Catch:{ NotFoundException -> 0x021b }
            java.lang.String r1 = r1.getResourceName(r2)     // Catch:{ NotFoundException -> 0x021b }
            goto L_0x0223
        L_0x021b:
            int r1 = r17.getId()
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
        L_0x0223:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: "
            r3.append(r4)
            int r4 = r0.f7158a
            r3.append(r4)
            java.lang.String r4 = ", found: "
            r3.append(r4)
            r3.append(r6)
            java.lang.String r4 = " Pager id: "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = " Pager class: "
            r3.append(r1)
            java.lang.Class r1 = r17.getClass()
            r3.append(r1)
            java.lang.String r1 = " Problematic adapter: "
            r3.append(r1)
            androidx.viewpager.widget.a r1 = r0.f7163e
            java.lang.Class r1 = r1.getClass()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.F(int):void");
    }

    public void I(@NonNull i iVar) {
        List<i> list = this.f7175k0;
        if (list != null) {
            list.remove(iVar);
        }
    }

    public void J(@NonNull j jVar) {
        List<j> list = this.f7169h0;
        if (list != null) {
            list.remove(jVar);
        }
    }

    public void N(int i10, boolean z10) {
        this.f7193w = false;
        O(i10, z10, false);
    }

    /* access modifiers changed from: package-private */
    public void O(int i10, boolean z10, boolean z11) {
        P(i10, z10, z11, 0);
    }

    /* access modifiers changed from: package-private */
    public void P(int i10, boolean z10, boolean z11, int i11) {
        a aVar = this.f7163e;
        boolean z12 = false;
        if (aVar == null || aVar.e() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z11 || this.f7164f != i10 || this.f7160b.size() == 0) {
            if (i10 < 0) {
                i10 = 0;
            } else if (i10 >= this.f7163e.e()) {
                i10 = this.f7163e.e() - 1;
            }
            int i12 = this.f7194x;
            int i13 = this.f7164f;
            if (i10 > i13 + i12 || i10 < i13 - i12) {
                for (int i14 = 0; i14 < this.f7160b.size(); i14++) {
                    this.f7160b.get(i14).f7202c = true;
                }
            }
            if (this.f7164f != i10) {
                z12 = true;
            }
            if (this.T) {
                this.f7164f = i10;
                if (z12) {
                    k(i10);
                }
                requestLayout();
                return;
            }
            F(i10);
            M(i10, z10, i11, z12);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* access modifiers changed from: package-private */
    public void Q(int i10, int i11, int i12) {
        boolean z10;
        int i13;
        int i14;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f7172j;
        if (scroller == null || scroller.isFinished()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (this.f7174k) {
                i13 = this.f7172j.getCurrX();
            } else {
                i13 = this.f7172j.getStartX();
            }
            this.f7172j.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i13 = getScrollX();
        }
        int i15 = i13;
        int scrollY = getScrollY();
        int i16 = i10 - i15;
        int i17 = i11 - scrollY;
        if (i16 == 0 && i17 == 0) {
            g(false);
            E();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i18 = clientWidth / 2;
        float f10 = (float) clientWidth;
        float f11 = (float) i18;
        float m10 = f11 + (m(Math.min(1.0f, (((float) Math.abs(i16)) * 1.0f) / f10)) * f11);
        int abs = Math.abs(i12);
        if (abs > 0) {
            i14 = Math.round(Math.abs(m10 / ((float) abs)) * 1000.0f) * 4;
        } else {
            i14 = (int) (((((float) Math.abs(i16)) / ((f10 * this.f7163e.h(this.f7164f)) + ((float) this.f7178m))) + 1.0f) * 100.0f);
        }
        int min = Math.min(i14, LogSeverity.CRITICAL_VALUE);
        this.f7174k = false;
        this.f7172j.startScroll(i15, scrollY, i16, i17, min);
        n0.m0(this);
    }

    /* access modifiers changed from: package-private */
    public f a(int i10, int i11) {
        f fVar = new f();
        fVar.f7201b = i10;
        fVar.f7200a = this.f7163e.i(this, i10);
        fVar.f7203d = this.f7163e.h(i10);
        if (i11 < 0 || i11 >= this.f7160b.size()) {
            this.f7160b.add(fVar);
        } else {
            this.f7160b.add(i11, fVar);
        }
        return fVar;
    }

    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        f s10;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (s10 = s(childAt)) != null && s10.f7201b == this.f7164f) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i11 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) {
            arrayList.add(this);
        }
    }

    public void addTouchables(ArrayList<View> arrayList) {
        f s10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (s10 = s(childAt)) != null && s10.f7201b == this.f7164f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        g gVar = (g) layoutParams;
        boolean w10 = gVar.f7205a | w(view);
        gVar.f7205a = w10;
        if (!this.f7191u) {
            super.addView(view, i10, layoutParams);
        } else if (!w10) {
            gVar.f7208d = true;
            addViewInLayout(view, i10, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    public void b(@NonNull i iVar) {
        if (this.f7175k0 == null) {
            this.f7175k0 = new ArrayList();
        }
        this.f7175k0.add(iVar);
    }

    public void c(@NonNull j jVar) {
        if (this.f7169h0 == null) {
            this.f7169h0 = new ArrayList();
        }
        this.f7169h0.add(jVar);
    }

    public boolean canScrollHorizontally(int i10) {
        if (this.f7163e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i10 < 0) {
            if (scrollX > ((int) (((float) clientWidth) * this.f7186q))) {
                return true;
            }
            return false;
        } else if (i10 <= 0 || scrollX >= ((int) (((float) clientWidth) * this.f7188r))) {
            return false;
        } else {
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    public void computeScroll() {
        this.f7174k = true;
        if (this.f7172j.isFinished() || !this.f7172j.computeScrollOffset()) {
            g(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f7172j.getCurrX();
        int currY = this.f7172j.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!C(currX)) {
                this.f7172j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        n0.m0(this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00cf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.findFocus()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != r6) goto L_0x000b
        L_0x0009:
            r0 = r3
            goto L_0x0069
        L_0x000b:
            if (r0 == 0) goto L_0x0069
            android.view.ViewParent r4 = r0.getParent()
        L_0x0011:
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x001e
            if (r4 != r6) goto L_0x0019
            r4 = 1
            goto L_0x001f
        L_0x0019:
            android.view.ViewParent r4 = r4.getParent()
            goto L_0x0011
        L_0x001e:
            r4 = 0
        L_0x001f:
            if (r4 != 0) goto L_0x0069
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
        L_0x0035:
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x004e
            java.lang.String r5 = " => "
            r4.append(r5)
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x0035
        L_0x004e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.append(r5)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "ViewPager"
            android.util.Log.e(r4, r0)
            goto L_0x0009
        L_0x0069:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r3.findNextFocus(r6, r0, r7)
            r4 = 66
            r5 = 17
            if (r3 == 0) goto L_0x00ba
            if (r3 == r0) goto L_0x00ba
            if (r7 != r5) goto L_0x009a
            android.graphics.Rect r1 = r6.f7162d
            android.graphics.Rect r1 = r6.q(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f7162d
            android.graphics.Rect r2 = r6.q(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L_0x0094
            if (r1 < r2) goto L_0x0094
            boolean r0 = r6.A()
            goto L_0x0098
        L_0x0094:
            boolean r0 = r3.requestFocus()
        L_0x0098:
            r2 = r0
            goto L_0x00cd
        L_0x009a:
            if (r7 != r4) goto L_0x00cd
            android.graphics.Rect r1 = r6.f7162d
            android.graphics.Rect r1 = r6.q(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f7162d
            android.graphics.Rect r2 = r6.q(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L_0x00b5
            if (r1 > r2) goto L_0x00b5
            boolean r0 = r6.B()
            goto L_0x0098
        L_0x00b5:
            boolean r0 = r3.requestFocus()
            goto L_0x0098
        L_0x00ba:
            if (r7 == r5) goto L_0x00c9
            if (r7 != r1) goto L_0x00bf
            goto L_0x00c9
        L_0x00bf:
            if (r7 == r4) goto L_0x00c4
            r0 = 2
            if (r7 != r0) goto L_0x00cd
        L_0x00c4:
            boolean r2 = r6.B()
            goto L_0x00cd
        L_0x00c9:
            boolean r2 = r6.A()
        L_0x00cd:
            if (r2 == 0) goto L_0x00d6
            int r7 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r7)
        L_0x00d6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.d(int):boolean");
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || p(keyEvent);
    }

    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f s10;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (s10 = s(childAt)) != null && s10.f7201b == this.f7164f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public void draw(Canvas canvas) {
        a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z10 = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f7163e) != null && aVar.e() > 1)) {
            if (!this.R.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((float) ((-height) + getPaddingTop()), this.f7186q * ((float) width));
                this.R.setSize(height, width);
                z10 = false | this.R.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.S.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate((float) (-getPaddingTop()), (-(this.f7188r + 1.0f)) * ((float) width2));
                this.S.setSize(height2, width2);
                z10 |= this.S.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.R.finish();
            this.S.finish();
        }
        if (z10) {
            n0.m0(this);
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f7180n;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* access modifiers changed from: protected */
    public boolean f(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        View view2 = view;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom()) {
                    if (f(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (!z10 || !view.canScrollHorizontally(-i10)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Nullable
    public a getAdapter() {
        return this.f7163e;
    }

    /* access modifiers changed from: protected */
    public int getChildDrawingOrder(int i10, int i11) {
        if (this.f7181n0 == 2) {
            i11 = (i10 - 1) - i11;
        }
        return ((g) this.f7183o0.get(i11).getLayoutParams()).f7210f;
    }

    public int getCurrentItem() {
        return this.f7164f;
    }

    public int getOffscreenPageLimit() {
        return this.f7194x;
    }

    public int getPageMargin() {
        return this.f7178m;
    }

    /* access modifiers changed from: package-private */
    public void h() {
        boolean z10;
        int e10 = this.f7163e.e();
        this.f7158a = e10;
        if (this.f7160b.size() >= (this.f7194x * 2) + 1 || this.f7160b.size() >= e10) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i10 = this.f7164f;
        int i11 = 0;
        boolean z11 = false;
        while (i11 < this.f7160b.size()) {
            f fVar = this.f7160b.get(i11);
            int f10 = this.f7163e.f(fVar.f7200a);
            if (f10 != -1) {
                if (f10 == -2) {
                    this.f7160b.remove(i11);
                    i11--;
                    if (!z11) {
                        this.f7163e.s(this);
                        z11 = true;
                    }
                    this.f7163e.b(this, fVar.f7201b, fVar.f7200a);
                    int i12 = this.f7164f;
                    if (i12 == fVar.f7201b) {
                        i10 = Math.max(0, Math.min(i12, e10 - 1));
                    }
                } else {
                    int i13 = fVar.f7201b;
                    if (i13 != f10) {
                        if (i13 == this.f7164f) {
                            i10 = f10;
                        }
                        fVar.f7201b = f10;
                    }
                }
                z10 = true;
            }
            i11++;
        }
        if (z11) {
            this.f7163e.d(this);
        }
        Collections.sort(this.f7160b, f7155s0);
        if (z10) {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                g gVar = (g) getChildAt(i14).getLayoutParams();
                if (!gVar.f7205a) {
                    gVar.f7207c = 0.0f;
                }
            }
            O(i10, false, true);
            requestLayout();
        }
    }

    /* access modifiers changed from: package-private */
    public float m(float f10) {
        return (float) Math.sin((double) ((f10 - 0.5f) * 0.47123894f));
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        removeCallbacks(this.f7185p0);
        Scroller scroller = this.f7172j;
        if (scroller != null && !scroller.isFinished()) {
            this.f7172j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDraw(android.graphics.Canvas r18) {
        /*
            r17 = this;
            r0 = r17
            super.onDraw(r18)
            int r1 = r0.f7178m
            if (r1 <= 0) goto L_0x00aa
            android.graphics.drawable.Drawable r1 = r0.f7180n
            if (r1 == 0) goto L_0x00aa
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r1 = r0.f7160b
            int r1 = r1.size()
            if (r1 <= 0) goto L_0x00aa
            androidx.viewpager.widget.a r1 = r0.f7163e
            if (r1 == 0) goto L_0x00aa
            int r1 = r17.getScrollX()
            int r2 = r17.getWidth()
            int r3 = r0.f7178m
            float r3 = (float) r3
            float r4 = (float) r2
            float r3 = r3 / r4
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            float r7 = r5.f7204e
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r8 = r0.f7160b
            int r8 = r8.size()
            int r9 = r5.f7201b
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r10 = r0.f7160b
            int r11 = r8 + -1
            java.lang.Object r10 = r10.get(r11)
            androidx.viewpager.widget.ViewPager$f r10 = (androidx.viewpager.widget.ViewPager.f) r10
            int r10 = r10.f7201b
        L_0x0045:
            if (r9 >= r10) goto L_0x00aa
        L_0x0047:
            int r11 = r5.f7201b
            if (r9 <= r11) goto L_0x0058
            if (r6 >= r8) goto L_0x0058
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r5 = r0.f7160b
            int r6 = r6 + 1
            java.lang.Object r5 = r5.get(r6)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            goto L_0x0047
        L_0x0058:
            if (r9 != r11) goto L_0x0065
            float r7 = r5.f7204e
            float r11 = r5.f7203d
            float r12 = r7 + r11
            float r12 = r12 * r4
            float r7 = r7 + r11
            float r7 = r7 + r3
            goto L_0x0071
        L_0x0065:
            androidx.viewpager.widget.a r11 = r0.f7163e
            float r11 = r11.h(r9)
            float r12 = r7 + r11
            float r12 = r12 * r4
            float r11 = r11 + r3
            float r7 = r7 + r11
        L_0x0071:
            int r11 = r0.f7178m
            float r11 = (float) r11
            float r11 = r11 + r12
            float r13 = (float) r1
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 <= 0) goto L_0x0099
            android.graphics.drawable.Drawable r11 = r0.f7180n
            int r13 = java.lang.Math.round(r12)
            int r14 = r0.f7182o
            int r15 = r0.f7178m
            float r15 = (float) r15
            float r15 = r15 + r12
            int r15 = java.lang.Math.round(r15)
            r16 = r3
            int r3 = r0.f7184p
            r11.setBounds(r13, r14, r15, r3)
            android.graphics.drawable.Drawable r3 = r0.f7180n
            r11 = r18
            r3.draw(r11)
            goto L_0x009d
        L_0x0099:
            r11 = r18
            r16 = r3
        L_0x009d:
            int r3 = r1 + r2
            float r3 = (float) r3
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x00a5
            goto L_0x00aa
        L_0x00a5:
            int r9 = r9 + 1
            r3 = r16
            goto L_0x0045
        L_0x00aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onDraw(android.graphics.Canvas):void");
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f10;
        MotionEvent motionEvent2 = motionEvent;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            L();
            return false;
        }
        if (action != 0) {
            if (this.f7195y) {
                return true;
            }
            if (this.f7196z) {
                return false;
            }
        }
        if (action == 0) {
            float x10 = motionEvent.getX();
            this.F = x10;
            this.D = x10;
            float y10 = motionEvent.getY();
            this.G = y10;
            this.E = y10;
            this.H = motionEvent2.getPointerId(0);
            this.f7196z = false;
            this.f7174k = true;
            this.f7172j.computeScrollOffset();
            if (this.f7187q0 != 2 || Math.abs(this.f7172j.getFinalX() - this.f7172j.getCurrX()) <= this.P) {
                g(false);
                this.f7195y = false;
            } else {
                this.f7172j.abortAnimation();
                this.f7193w = false;
                E();
                this.f7195y = true;
                K(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i10 = this.H;
            if (i10 != -1) {
                int findPointerIndex = motionEvent2.findPointerIndex(i10);
                float x11 = motionEvent2.getX(findPointerIndex);
                float f11 = x11 - this.D;
                float abs = Math.abs(f11);
                float y11 = motionEvent2.getY(findPointerIndex);
                float abs2 = Math.abs(y11 - this.G);
                int i11 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
                if (i11 != 0 && !x(this.D, f11)) {
                    if (f(this, false, (int) f11, (int) x11, (int) y11)) {
                        this.D = x11;
                        this.E = y11;
                        this.f7196z = true;
                        return false;
                    }
                }
                int i12 = this.C;
                if (abs > ((float) i12) && abs * 0.5f > abs2) {
                    this.f7195y = true;
                    K(true);
                    setScrollState(1);
                    float f12 = this.F;
                    float f13 = (float) this.C;
                    if (i11 > 0) {
                        f10 = f12 + f13;
                    } else {
                        f10 = f12 - f13;
                    }
                    this.D = f10;
                    this.E = y11;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > ((float) i12)) {
                    this.f7196z = true;
                }
                if (this.f7195y && D(x11)) {
                    n0.m0(this);
                }
            }
        } else if (action == 6) {
            z(motionEvent);
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent2);
        return this.f7195y;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r18.getChildCount()
            int r2 = r22 - r20
            int r3 = r23 - r21
            int r4 = r18.getPaddingLeft()
            int r5 = r18.getPaddingTop()
            int r6 = r18.getPaddingRight()
            int r7 = r18.getPaddingBottom()
            int r8 = r18.getScrollX()
            r10 = 0
            r11 = 0
        L_0x0020:
            r12 = 8
            if (r10 >= r1) goto L_0x00b6
            android.view.View r13 = r0.getChildAt(r10)
            int r14 = r13.getVisibility()
            if (r14 == r12) goto L_0x00b2
            android.view.ViewGroup$LayoutParams r12 = r13.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r12 = (androidx.viewpager.widget.ViewPager.g) r12
            boolean r14 = r12.f7205a
            if (r14 == 0) goto L_0x00b2
            int r12 = r12.f7206b
            r14 = r12 & 7
            r12 = r12 & 112(0x70, float:1.57E-43)
            r15 = 1
            if (r14 == r15) goto L_0x005c
            r15 = 3
            if (r14 == r15) goto L_0x0056
            r15 = 5
            if (r14 == r15) goto L_0x0049
            r14 = r4
            goto L_0x006d
        L_0x0049:
            int r14 = r2 - r6
            int r15 = r13.getMeasuredWidth()
            int r14 = r14 - r15
            int r15 = r13.getMeasuredWidth()
            int r6 = r6 + r15
            goto L_0x0068
        L_0x0056:
            int r14 = r13.getMeasuredWidth()
            int r14 = r14 + r4
            goto L_0x006d
        L_0x005c:
            int r14 = r13.getMeasuredWidth()
            int r14 = r2 - r14
            int r14 = r14 / 2
            int r14 = java.lang.Math.max(r14, r4)
        L_0x0068:
            r17 = r14
            r14 = r4
            r4 = r17
        L_0x006d:
            r15 = 16
            if (r12 == r15) goto L_0x008e
            r15 = 48
            if (r12 == r15) goto L_0x0088
            r15 = 80
            if (r12 == r15) goto L_0x007b
            r12 = r5
            goto L_0x009f
        L_0x007b:
            int r12 = r3 - r7
            int r15 = r13.getMeasuredHeight()
            int r12 = r12 - r15
            int r15 = r13.getMeasuredHeight()
            int r7 = r7 + r15
            goto L_0x009a
        L_0x0088:
            int r12 = r13.getMeasuredHeight()
            int r12 = r12 + r5
            goto L_0x009f
        L_0x008e:
            int r12 = r13.getMeasuredHeight()
            int r12 = r3 - r12
            int r12 = r12 / 2
            int r12 = java.lang.Math.max(r12, r5)
        L_0x009a:
            r17 = r12
            r12 = r5
            r5 = r17
        L_0x009f:
            int r4 = r4 + r8
            int r15 = r13.getMeasuredWidth()
            int r15 = r15 + r4
            int r16 = r13.getMeasuredHeight()
            int r9 = r5 + r16
            r13.layout(r4, r5, r15, r9)
            int r11 = r11 + 1
            r5 = r12
            r4 = r14
        L_0x00b2:
            int r10 = r10 + 1
            goto L_0x0020
        L_0x00b6:
            int r2 = r2 - r4
            int r2 = r2 - r6
            r6 = 0
        L_0x00b9:
            if (r6 >= r1) goto L_0x0108
            android.view.View r8 = r0.getChildAt(r6)
            int r9 = r8.getVisibility()
            if (r9 == r12) goto L_0x0105
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r9 = (androidx.viewpager.widget.ViewPager.g) r9
            boolean r10 = r9.f7205a
            if (r10 != 0) goto L_0x0105
            androidx.viewpager.widget.ViewPager$f r10 = r0.s(r8)
            if (r10 == 0) goto L_0x0105
            float r13 = (float) r2
            float r10 = r10.f7204e
            float r10 = r10 * r13
            int r10 = (int) r10
            int r10 = r10 + r4
            boolean r14 = r9.f7208d
            if (r14 == 0) goto L_0x00f8
            r14 = 0
            r9.f7208d = r14
            float r9 = r9.f7207c
            float r13 = r13 * r9
            int r9 = (int) r13
            r13 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r13)
            int r14 = r3 - r5
            int r14 = r14 - r7
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r13)
            r8.measure(r9, r13)
        L_0x00f8:
            int r9 = r8.getMeasuredWidth()
            int r9 = r9 + r10
            int r13 = r8.getMeasuredHeight()
            int r13 = r13 + r5
            r8.layout(r10, r5, r9, r13)
        L_0x0105:
            int r6 = r6 + 1
            goto L_0x00b9
        L_0x0108:
            r0.f7182o = r5
            int r3 = r3 - r7
            r0.f7184p = r3
            r0.f7167g0 = r11
            boolean r1 = r0.T
            if (r1 == 0) goto L_0x011a
            int r1 = r0.f7164f
            r2 = 0
            r0.M(r1, r2, r2, r2)
            goto L_0x011b
        L_0x011a:
            r2 = 0
        L_0x011b:
            r0.T = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r14, int r15) {
        /*
            r13 = this;
            r0 = 0
            int r14 = android.view.View.getDefaultSize(r0, r14)
            int r15 = android.view.View.getDefaultSize(r0, r15)
            r13.setMeasuredDimension(r14, r15)
            int r14 = r13.getMeasuredWidth()
            int r15 = r14 / 10
            int r1 = r13.A
            int r15 = java.lang.Math.min(r15, r1)
            r13.B = r15
            int r15 = r13.getPaddingLeft()
            int r14 = r14 - r15
            int r15 = r13.getPaddingRight()
            int r14 = r14 - r15
            int r15 = r13.getMeasuredHeight()
            int r1 = r13.getPaddingTop()
            int r15 = r15 - r1
            int r1 = r13.getPaddingBottom()
            int r15 = r15 - r1
            int r1 = r13.getChildCount()
            r2 = 0
        L_0x0037:
            r3 = 8
            r4 = 1
            r5 = 1073741824(0x40000000, float:2.0)
            if (r2 >= r1) goto L_0x00b2
            android.view.View r6 = r13.getChildAt(r2)
            int r7 = r6.getVisibility()
            if (r7 == r3) goto L_0x00af
            android.view.ViewGroup$LayoutParams r3 = r6.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r3 = (androidx.viewpager.widget.ViewPager.g) r3
            if (r3 == 0) goto L_0x00af
            boolean r7 = r3.f7205a
            if (r7 == 0) goto L_0x00af
            int r7 = r3.f7206b
            r8 = r7 & 7
            r7 = r7 & 112(0x70, float:1.57E-43)
            r9 = 48
            if (r7 == r9) goto L_0x0065
            r9 = 80
            if (r7 != r9) goto L_0x0063
            goto L_0x0065
        L_0x0063:
            r7 = 0
            goto L_0x0066
        L_0x0065:
            r7 = 1
        L_0x0066:
            r9 = 3
            if (r8 == r9) goto L_0x006e
            r9 = 5
            if (r8 != r9) goto L_0x006d
            goto L_0x006e
        L_0x006d:
            r4 = 0
        L_0x006e:
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 == 0) goto L_0x0075
            r8 = 1073741824(0x40000000, float:2.0)
            goto L_0x007a
        L_0x0075:
            if (r4 == 0) goto L_0x007a
            r9 = 1073741824(0x40000000, float:2.0)
            goto L_0x007c
        L_0x007a:
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
        L_0x007c:
            int r10 = r3.width
            r11 = -1
            r12 = -2
            if (r10 == r12) goto L_0x0089
            if (r10 == r11) goto L_0x0085
            goto L_0x0086
        L_0x0085:
            r10 = r14
        L_0x0086:
            r8 = 1073741824(0x40000000, float:2.0)
            goto L_0x008a
        L_0x0089:
            r10 = r14
        L_0x008a:
            int r3 = r3.height
            if (r3 == r12) goto L_0x0093
            if (r3 == r11) goto L_0x0091
            goto L_0x0095
        L_0x0091:
            r3 = r15
            goto L_0x0095
        L_0x0093:
            r3 = r15
            r5 = r9
        L_0x0095:
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r8)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r5)
            r6.measure(r8, r3)
            if (r7 == 0) goto L_0x00a8
            int r3 = r6.getMeasuredHeight()
            int r15 = r15 - r3
            goto L_0x00af
        L_0x00a8:
            if (r4 == 0) goto L_0x00af
            int r3 = r6.getMeasuredWidth()
            int r14 = r14 - r3
        L_0x00af:
            int r2 = r2 + 1
            goto L_0x0037
        L_0x00b2:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r5)
            r13.f7189s = r1
            int r15 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r5)
            r13.f7190t = r15
            r13.f7191u = r4
            r13.E()
            r13.f7191u = r0
            int r15 = r13.getChildCount()
        L_0x00c9:
            if (r0 >= r15) goto L_0x00f3
            android.view.View r1 = r13.getChildAt(r0)
            int r2 = r1.getVisibility()
            if (r2 == r3) goto L_0x00f0
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r2 = (androidx.viewpager.widget.ViewPager.g) r2
            if (r2 == 0) goto L_0x00e1
            boolean r4 = r2.f7205a
            if (r4 != 0) goto L_0x00f0
        L_0x00e1:
            float r4 = (float) r14
            float r2 = r2.f7207c
            float r4 = r4 * r2
            int r2 = (int) r4
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r5)
            int r4 = r13.f7190t
            r1.measure(r2, r4)
        L_0x00f0:
            int r0 = r0 + 1
            goto L_0x00c9
        L_0x00f3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onMeasure(int, int):void");
    }

    /* access modifiers changed from: protected */
    public boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        f s10;
        int childCount = getChildCount();
        int i13 = -1;
        if ((i10 & 2) != 0) {
            i13 = childCount;
            i12 = 0;
            i11 = 1;
        } else {
            i12 = childCount - 1;
            i11 = -1;
        }
        while (i12 != i13) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() == 0 && (s10 = s(childAt)) != null && s10.f7201b == this.f7164f && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i12 += i11;
        }
        return false;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof m)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        m mVar = (m) parcelable;
        super.onRestoreInstanceState(mVar.getSuperState());
        a aVar = this.f7163e;
        if (aVar != null) {
            aVar.m(mVar.f7214b, mVar.f7215c);
            O(mVar.f7213a, false, true);
            return;
        }
        this.f7166g = mVar.f7213a;
        this.f7168h = mVar.f7214b;
        this.f7170i = mVar.f7215c;
    }

    public Parcelable onSaveInstanceState() {
        m mVar = new m(super.onSaveInstanceState());
        mVar.f7213a = this.f7164f;
        a aVar = this.f7163e;
        if (aVar != null) {
            mVar.f7214b = aVar.n();
        }
        return mVar;
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.f7178m;
            G(i10, i12, i14, i14);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        float f10;
        if (this.Q) {
            return true;
        }
        boolean z10 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f7163e) == null || aVar.e() == 0) {
            return false;
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f7172j.abortAnimation();
            this.f7193w = false;
            E();
            float x10 = motionEvent.getX();
            this.F = x10;
            this.D = x10;
            float y10 = motionEvent.getY();
            this.G = y10;
            this.E = y10;
            this.H = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.f7195y) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.H);
                    if (findPointerIndex == -1) {
                        z10 = L();
                    } else {
                        float x11 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x11 - this.D);
                        float y11 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y11 - this.E);
                        if (abs > ((float) this.C) && abs > abs2) {
                            this.f7195y = true;
                            K(true);
                            float f11 = this.F;
                            if (x11 - f11 > 0.0f) {
                                f10 = f11 + ((float) this.C);
                            } else {
                                f10 = f11 - ((float) this.C);
                            }
                            this.D = f10;
                            this.E = y11;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.f7195y) {
                    z10 = false | D(motionEvent.getX(motionEvent.findPointerIndex(this.H)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.D = motionEvent.getX(actionIndex);
                    this.H = motionEvent.getPointerId(actionIndex);
                } else if (action == 6) {
                    z(motionEvent);
                    this.D = motionEvent.getX(motionEvent.findPointerIndex(this.H));
                }
            } else if (this.f7195y) {
                M(this.f7164f, true, 0, false);
                z10 = L();
            }
        } else if (this.f7195y) {
            VelocityTracker velocityTracker = this.I;
            velocityTracker.computeCurrentVelocity(1000, (float) this.L);
            int xVelocity = (int) velocityTracker.getXVelocity(this.H);
            this.f7193w = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            f t10 = t();
            float f12 = (float) clientWidth;
            P(i(t10.f7201b, ((((float) scrollX) / f12) - t10.f7204e) / (t10.f7203d + (((float) this.f7178m) / f12)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.H)) - this.F)), true, true, xVelocity);
            z10 = L();
        }
        if (z10) {
            n0.m0(this);
        }
        return true;
    }

    public boolean p(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return d(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return d(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    return B();
                } else {
                    return d(66);
                }
            } else if (keyEvent.hasModifiers(2)) {
                return A();
            } else {
                return d(17);
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public f r(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return s(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public void removeView(View view) {
        if (this.f7191u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* access modifiers changed from: package-private */
    public f s(View view) {
        for (int i10 = 0; i10 < this.f7160b.size(); i10++) {
            f fVar = this.f7160b.get(i10);
            if (this.f7163e.j(view, fVar.f7200a)) {
                return fVar;
            }
        }
        return null;
    }

    public void setAdapter(@Nullable a aVar) {
        a aVar2 = this.f7163e;
        if (aVar2 != null) {
            aVar2.q((DataSetObserver) null);
            this.f7163e.s(this);
            for (int i10 = 0; i10 < this.f7160b.size(); i10++) {
                f fVar = this.f7160b.get(i10);
                this.f7163e.b(this, fVar.f7201b, fVar.f7200a);
            }
            this.f7163e.d(this);
            this.f7160b.clear();
            H();
            this.f7164f = 0;
            scrollTo(0, 0);
        }
        a aVar3 = this.f7163e;
        this.f7163e = aVar;
        this.f7158a = 0;
        if (aVar != null) {
            if (this.f7176l == null) {
                this.f7176l = new l();
            }
            this.f7163e.q(this.f7176l);
            this.f7193w = false;
            boolean z10 = this.T;
            this.T = true;
            this.f7158a = this.f7163e.e();
            if (this.f7166g >= 0) {
                this.f7163e.m(this.f7168h, this.f7170i);
                O(this.f7166g, false, true);
                this.f7166g = -1;
                this.f7168h = null;
                this.f7170i = null;
            } else if (!z10) {
                E();
            } else {
                requestLayout();
            }
        }
        List<i> list = this.f7175k0;
        if (list != null && !list.isEmpty()) {
            int size = this.f7175k0.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f7175k0.get(i11).onAdapterChanged(this, aVar3, aVar);
            }
        }
    }

    public void setCurrentItem(int i10) {
        this.f7193w = false;
        O(i10, !this.T, false);
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i10 + " too small; defaulting to " + 1);
            i10 = 1;
        }
        if (i10 != this.f7194x) {
            this.f7194x = i10;
            E();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.f7171i0 = jVar;
    }

    public void setPageMargin(int i10) {
        int i11 = this.f7178m;
        this.f7178m = i10;
        int width = getWidth();
        G(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f7180n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    /* access modifiers changed from: package-private */
    public void setScrollState(int i10) {
        boolean z10;
        if (this.f7187q0 != i10) {
            this.f7187q0 = i10;
            if (this.f7177l0 != null) {
                if (i10 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                n(z10);
            }
            l(i10);
        }
    }

    /* access modifiers changed from: package-private */
    public f u(int i10) {
        for (int i11 = 0; i11 < this.f7160b.size(); i11++) {
            f fVar = this.f7160b.get(i11);
            if (fVar.f7201b == i10) {
                return fVar;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void v() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f7172j = new Scroller(context, f7156t0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.C = viewConfiguration.getScaledPagingTouchSlop();
        this.K = (int) (400.0f * f10);
        this.L = viewConfiguration.getScaledMaximumFlingVelocity();
        this.R = new EdgeEffect(context);
        this.S = new EdgeEffect(context);
        this.O = (int) (25.0f * f10);
        this.P = (int) (2.0f * f10);
        this.A = (int) (f10 * 16.0f);
        n0.v0(this, new h());
        if (n0.D(this) == 0) {
            n0.G0(this, 1);
        }
        n0.J0(this, new d());
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f7180n;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void y(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.f7167g0
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L_0x006b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = 0
        L_0x001b:
            if (r7 >= r6) goto L_0x006b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r9 = (androidx.viewpager.widget.ViewPager.g) r9
            boolean r10 = r9.f7205a
            if (r10 != 0) goto L_0x002c
            goto L_0x0068
        L_0x002c:
            int r9 = r9.f7206b
            r9 = r9 & 7
            if (r9 == r2) goto L_0x004d
            r10 = 3
            if (r9 == r10) goto L_0x0047
            r10 = 5
            if (r9 == r10) goto L_0x003a
            r9 = r3
            goto L_0x005c
        L_0x003a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
            goto L_0x0059
        L_0x0047:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L_0x005c
        L_0x004d:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L_0x0059:
            r11 = r9
            r9 = r3
            r3 = r11
        L_0x005c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L_0x0067
            r8.offsetLeftAndRight(r3)
        L_0x0067:
            r3 = r9
        L_0x0068:
            int r7 = r7 + 1
            goto L_0x001b
        L_0x006b:
            r12.j(r13, r14, r15)
            androidx.viewpager.widget.ViewPager$k r13 = r12.f7177l0
            if (r13 == 0) goto L_0x009f
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L_0x007a:
            if (r1 >= r14) goto L_0x009f
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r0 = (androidx.viewpager.widget.ViewPager.g) r0
            boolean r0 = r0.f7205a
            if (r0 == 0) goto L_0x008b
            goto L_0x009c
        L_0x008b:
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.ViewPager$k r3 = r12.f7177l0
            r3.a(r15, r0)
        L_0x009c:
            int r1 = r1 + 1
            goto L_0x007a
        L_0x009f:
            r12.f7165f0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.y(int, float, int):void");
    }

    public static class g extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public boolean f7205a;

        /* renamed from: b  reason: collision with root package name */
        public int f7206b;

        /* renamed from: c  reason: collision with root package name */
        float f7207c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        boolean f7208d;

        /* renamed from: e  reason: collision with root package name */
        int f7209e;

        /* renamed from: f  reason: collision with root package name */
        int f7210f;

        public g() {
            super(-1, -1);
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f7154r0);
            this.f7206b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i10) {
        setPageMarginDrawable(androidx.core.content.a.getDrawable(getContext(), i10));
    }
}
