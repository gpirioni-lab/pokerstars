package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.LinearLayoutCompat;

public class ActionMenuView extends LinearLayoutCompat implements g.b, n {

    /* renamed from: a  reason: collision with root package name */
    private g f1066a;

    /* renamed from: b  reason: collision with root package name */
    private Context f1067b;

    /* renamed from: c  reason: collision with root package name */
    private int f1068c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1069d;

    /* renamed from: e  reason: collision with root package name */
    private c f1070e;

    /* renamed from: f  reason: collision with root package name */
    private m.a f1071f;

    /* renamed from: g  reason: collision with root package name */
    g.a f1072g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1073h;

    /* renamed from: i  reason: collision with root package name */
    private int f1074i;

    /* renamed from: j  reason: collision with root package name */
    private int f1075j;

    /* renamed from: k  reason: collision with root package name */
    private int f1076k;

    /* renamed from: l  reason: collision with root package name */
    e f1077l;

    public interface a {
        boolean a();

        boolean b();
    }

    private static class b implements m.a {
        b() {
        }

        public boolean a(@NonNull g gVar) {
            return false;
        }

        public void onCloseMenu(@NonNull g gVar, boolean z10) {
        }
    }

    public static class c extends LinearLayoutCompat.a {
        @ViewDebug.ExportedProperty

        /* renamed from: a  reason: collision with root package name */
        public boolean f1078a;
        @ViewDebug.ExportedProperty

        /* renamed from: b  reason: collision with root package name */
        public int f1079b;
        @ViewDebug.ExportedProperty

        /* renamed from: c  reason: collision with root package name */
        public int f1080c;
        @ViewDebug.ExportedProperty

        /* renamed from: d  reason: collision with root package name */
        public boolean f1081d;
        @ViewDebug.ExportedProperty

        /* renamed from: e  reason: collision with root package name */
        public boolean f1082e;

        /* renamed from: f  reason: collision with root package name */
        boolean f1083f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f1078a = cVar.f1078a;
        }

        public c(int i10, int i11) {
            super(i10, i11);
            this.f1078a = false;
        }
    }

    private class d implements g.a {
        d() {
        }

        public boolean onMenuItemSelected(@NonNull g gVar, @NonNull MenuItem menuItem) {
            e eVar = ActionMenuView.this.f1077l;
            if (eVar == null || !eVar.onMenuItemClick(menuItem)) {
                return false;
            }
            return true;
        }

        public void onMenuModeChange(@NonNull g gVar) {
            g.a aVar = ActionMenuView.this.f1072g;
            if (aVar != null) {
                aVar.onMenuModeChange(gVar);
            }
        }
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    static int l(View view, int i10, int i11, int i12, int i13) {
        ActionMenuItemView actionMenuItemView;
        boolean z10;
        c cVar = (c) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12) - i13, View.MeasureSpec.getMode(i12));
        if (view instanceof ActionMenuItemView) {
            actionMenuItemView = (ActionMenuItemView) view;
        } else {
            actionMenuItemView = null;
        }
        boolean z11 = true;
        if (actionMenuItemView == null || !actionMenuItemView.c()) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i14 = 2;
        if (i11 <= 0 || (z10 && i11 < 2)) {
            i14 = 0;
        } else {
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 * i10, Integer.MIN_VALUE), makeMeasureSpec);
            int measuredWidth = view.getMeasuredWidth();
            int i15 = measuredWidth / i10;
            if (measuredWidth % i10 != 0) {
                i15++;
            }
            if (!z10 || i15 >= 2) {
                i14 = i15;
            }
        }
        if (cVar.f1078a || !z10) {
            z11 = false;
        }
        cVar.f1081d = z11;
        cVar.f1079b = i14;
        view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i14, 1073741824), makeMeasureSpec);
        return i14;
    }

    private void m(int i10, int i11) {
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        boolean z12;
        boolean z13;
        int i15;
        int i16;
        boolean z14;
        int i17;
        boolean z15;
        boolean z16;
        int i18;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingTop, -2);
        int i19 = size - paddingLeft;
        int i20 = this.f1075j;
        int i21 = i19 / i20;
        int i22 = i19 % i20;
        if (i21 == 0) {
            setMeasuredDimension(i19, 0);
            return;
        }
        int i23 = i20 + (i22 / i21);
        int childCount = getChildCount();
        int i24 = 0;
        int i25 = 0;
        boolean z17 = false;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        long j10 = 0;
        while (i25 < childCount) {
            View childAt = getChildAt(i25);
            int i29 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z18 = childAt instanceof ActionMenuItemView;
                int i30 = i26 + 1;
                if (z18) {
                    int i31 = this.f1076k;
                    i17 = i30;
                    z15 = false;
                    childAt.setPadding(i31, 0, i31, 0);
                } else {
                    i17 = i30;
                    z15 = false;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f1083f = z15;
                cVar.f1080c = z15 ? 1 : 0;
                cVar.f1079b = z15;
                cVar.f1081d = z15;
                cVar.leftMargin = z15;
                cVar.rightMargin = z15;
                if (!z18 || !((ActionMenuItemView) childAt).c()) {
                    z16 = false;
                } else {
                    z16 = true;
                }
                cVar.f1082e = z16;
                if (cVar.f1078a) {
                    i18 = 1;
                } else {
                    i18 = i21;
                }
                int l10 = l(childAt, i23, i18, childMeasureSpec, paddingTop);
                i27 = Math.max(i27, l10);
                if (cVar.f1081d) {
                    i28++;
                }
                if (cVar.f1078a) {
                    z17 = true;
                }
                i21 -= l10;
                i24 = Math.max(i24, childAt.getMeasuredHeight());
                if (l10 == 1) {
                    j10 |= (long) (1 << i25);
                    i24 = i24;
                } else {
                    int i32 = i24;
                }
                i26 = i17;
            }
            i25++;
            size2 = i29;
        }
        int i33 = size2;
        if (!z17 || i26 != 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean z19 = false;
        while (true) {
            if (i28 <= 0 || i21 <= 0) {
                i14 = mode;
                i12 = i19;
                z11 = z19;
                i13 = i24;
            } else {
                int i34 = 0;
                int i35 = 0;
                int i36 = Integer.MAX_VALUE;
                long j11 = 0;
                while (i35 < childCount) {
                    boolean z20 = z19;
                    c cVar2 = (c) getChildAt(i35).getLayoutParams();
                    int i37 = i24;
                    if (cVar2.f1081d) {
                        int i38 = cVar2.f1079b;
                        if (i38 < i36) {
                            j11 = 1 << i35;
                            i36 = i38;
                            i34 = 1;
                        } else if (i38 == i36) {
                            i34++;
                            j11 |= 1 << i35;
                        }
                    }
                    i35++;
                    i24 = i37;
                    z19 = z20;
                }
                z11 = z19;
                i13 = i24;
                j10 |= j11;
                if (i34 > i21) {
                    i14 = mode;
                    i12 = i19;
                    break;
                }
                int i39 = i36 + 1;
                int i40 = 0;
                while (i40 < childCount) {
                    View childAt2 = getChildAt(i40);
                    c cVar3 = (c) childAt2.getLayoutParams();
                    int i41 = i19;
                    int i42 = mode;
                    long j12 = (long) (1 << i40);
                    if ((j11 & j12) == 0) {
                        if (cVar3.f1079b == i39) {
                            j10 |= j12;
                        }
                        z14 = z10;
                    } else {
                        if (!z10 || !cVar3.f1082e || i21 != 1) {
                            z14 = z10;
                        } else {
                            int i43 = this.f1076k;
                            z14 = z10;
                            childAt2.setPadding(i43 + i23, 0, i43, 0);
                        }
                        cVar3.f1079b++;
                        cVar3.f1083f = true;
                        i21--;
                    }
                    i40++;
                    mode = i42;
                    i19 = i41;
                    z10 = z14;
                }
                i24 = i13;
                z19 = true;
            }
        }
        if (z17 || i26 != 1) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (i21 <= 0 || j10 == 0 || (i21 >= i26 - 1 && !z12 && i27 <= 1)) {
            z13 = z11;
        } else {
            float bitCount = (float) Long.bitCount(j10);
            if (!z12) {
                if ((j10 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f1082e) {
                    bitCount -= 0.5f;
                }
                int i44 = childCount - 1;
                if ((j10 & ((long) (1 << i44))) != 0 && !((c) getChildAt(i44).getLayoutParams()).f1082e) {
                    bitCount -= 0.5f;
                }
            }
            if (bitCount > 0.0f) {
                i16 = (int) (((float) (i21 * i23)) / bitCount);
            } else {
                i16 = 0;
            }
            z13 = z11;
            for (int i45 = 0; i45 < childCount; i45++) {
                if ((j10 & ((long) (1 << i45))) != 0) {
                    View childAt3 = getChildAt(i45);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f1080c = i16;
                        cVar4.f1083f = true;
                        if (i45 == 0 && !cVar4.f1082e) {
                            cVar4.leftMargin = (-i16) / 2;
                        }
                    } else if (cVar4.f1078a) {
                        cVar4.f1080c = i16;
                        cVar4.f1083f = true;
                        cVar4.rightMargin = (-i16) / 2;
                    } else {
                        if (i45 != 0) {
                            cVar4.leftMargin = i16 / 2;
                        }
                        if (i45 != childCount - 1) {
                            cVar4.rightMargin = i16 / 2;
                        }
                    }
                    z13 = true;
                }
            }
        }
        if (z13) {
            for (int i46 = 0; i46 < childCount; i46++) {
                View childAt4 = getChildAt(i46);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f1083f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f1079b * i23) + cVar5.f1080c, 1073741824), childMeasureSpec);
                }
            }
        }
        if (i14 != 1073741824) {
            i15 = i13;
        } else {
            i15 = i33;
        }
        setMeasuredDimension(i12, i15);
    }

    public boolean a(i iVar) {
        return this.f1066a.performItemAction(iVar, 0);
    }

    public void b() {
        c cVar = this.f1070e;
        if (cVar != null) {
            cVar.q();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: c */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        cVar.gravity = 16;
        return cVar;
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    /* renamed from: d */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    /* access modifiers changed from: protected */
    /* renamed from: e */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        c cVar;
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        if (layoutParams instanceof c) {
            cVar = new c((c) layoutParams);
        } else {
            cVar = new c(layoutParams);
        }
        if (cVar.gravity <= 0) {
            cVar.gravity = 16;
        }
        return cVar;
    }

    public c f() {
        c c10 = generateDefaultLayoutParams();
        c10.f1078a = true;
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean g(int i10) {
        boolean z10 = false;
        if (i10 == 0) {
            return false;
        }
        View childAt = getChildAt(i10 - 1);
        View childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof a)) {
            z10 = false | ((a) childAt).a();
        }
        if (i10 <= 0 || !(childAt2 instanceof a)) {
            return z10;
        }
        return z10 | ((a) childAt2).b();
    }

    public Menu getMenu() {
        if (this.f1066a == null) {
            Context context = getContext();
            g gVar = new g(context);
            this.f1066a = gVar;
            gVar.setCallback(new d());
            c cVar = new c(context);
            this.f1070e = cVar;
            cVar.B(true);
            c cVar2 = this.f1070e;
            m.a aVar = this.f1071f;
            if (aVar == null) {
                aVar = new b();
            }
            cVar2.setCallback(aVar);
            this.f1066a.addMenuPresenter(this.f1070e, this.f1067b);
            this.f1070e.z(this);
        }
        return this.f1066a;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        getMenu();
        return this.f1070e.s();
    }

    public int getPopupTheme() {
        return this.f1068c;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public boolean h() {
        c cVar = this.f1070e;
        return cVar != null && cVar.t();
    }

    public boolean i() {
        c cVar = this.f1070e;
        return cVar != null && cVar.v();
    }

    public void initialize(g gVar) {
        this.f1066a = gVar;
    }

    public boolean j() {
        c cVar = this.f1070e;
        return cVar != null && cVar.w();
    }

    public boolean k() {
        return this.f1069d;
    }

    public g n() {
        return this.f1066a;
    }

    public void o(m.a aVar, g.a aVar2) {
        this.f1071f = aVar;
        this.f1072g = aVar2;
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c cVar = this.f1070e;
        if (cVar != null) {
            cVar.updateMenuView(false);
            if (this.f1070e.w()) {
                this.f1070e.t();
                this.f1070e.C();
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        if (!this.f1073h) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i17 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i18 = i12 - i10;
        int paddingRight = (i18 - getPaddingRight()) - getPaddingLeft();
        boolean b10 = u2.b(this);
        int i19 = 0;
        int i20 = 0;
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt = getChildAt(i21);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f1078a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (g(i21)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b10) {
                        i15 = getPaddingLeft() + cVar.leftMargin;
                        i16 = i15 + measuredWidth;
                    } else {
                        i16 = (getWidth() - getPaddingRight()) - cVar.rightMargin;
                        i15 = i16 - measuredWidth;
                    }
                    int i22 = i17 - (measuredHeight / 2);
                    childAt.layout(i15, i22, i16, measuredHeight + i22);
                    paddingRight -= measuredWidth;
                    i19 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + cVar.leftMargin) + cVar.rightMargin;
                    g(i21);
                    i20++;
                }
            }
        }
        if (childCount == 1 && i19 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i23 = (i18 / 2) - (measuredWidth2 / 2);
            int i24 = i17 - (measuredHeight2 / 2);
            childAt2.layout(i23, i24, measuredWidth2 + i23, measuredHeight2 + i24);
            return;
        }
        int i25 = i20 - (i19 ^ 1);
        if (i25 > 0) {
            i14 = paddingRight / i25;
        } else {
            i14 = 0;
        }
        int max = Math.max(0, i14);
        if (b10) {
            int width = getWidth() - getPaddingRight();
            for (int i26 = 0; i26 < childCount; i26++) {
                View childAt3 = getChildAt(i26);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f1078a) {
                    int i27 = width - cVar2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i28 = i17 - (measuredHeight3 / 2);
                    childAt3.layout(i27 - measuredWidth3, i28, i27, measuredHeight3 + i28);
                    width = i27 - ((measuredWidth3 + cVar2.leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i29 = 0; i29 < childCount; i29++) {
            View childAt4 = getChildAt(i29);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f1078a) {
                int i30 = paddingLeft + cVar3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i31 = i17 - (measuredHeight4 / 2);
                childAt4.layout(i30, i31, i30 + measuredWidth4, measuredHeight4 + i31);
                paddingLeft = i30 + measuredWidth4 + cVar3.rightMargin + max;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        boolean z10;
        g gVar;
        boolean z11 = this.f1073h;
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f1073h = z10;
        if (z11 != z10) {
            this.f1074i = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (!(!this.f1073h || (gVar = this.f1066a) == null || size == this.f1074i)) {
            this.f1074i = size;
            gVar.onItemsChanged(true);
        }
        int childCount = getChildCount();
        if (!this.f1073h || childCount <= 0) {
            for (int i12 = 0; i12 < childCount; i12++) {
                c cVar = (c) getChildAt(i12).getLayoutParams();
                cVar.rightMargin = 0;
                cVar.leftMargin = 0;
            }
            super.onMeasure(i10, i11);
            return;
        }
        m(i10, i11);
    }

    public boolean p() {
        c cVar = this.f1070e;
        return cVar != null && cVar.C();
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.f1070e.y(z10);
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.f1077l = eVar;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        getMenu();
        this.f1070e.A(drawable);
    }

    public void setOverflowReserved(boolean z10) {
        this.f1069d = z10;
    }

    public void setPopupTheme(int i10) {
        if (this.f1068c != i10) {
            this.f1068c = i10;
            if (i10 == 0) {
                this.f1067b = getContext();
            } else {
                this.f1067b = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(c cVar) {
        this.f1070e = cVar;
        cVar.z(this);
    }

    public ActionMenuView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f1075j = (int) (56.0f * f10);
        this.f1076k = (int) (f10 * 4.0f);
        this.f1067b = context;
        this.f1068c = 0;
    }
}
