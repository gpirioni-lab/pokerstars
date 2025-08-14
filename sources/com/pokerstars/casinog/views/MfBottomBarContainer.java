package com.pokerstars.casinog.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.k1;
import ld.m1;
import ld.o1;
import le.a0;
import le.r;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.o0;
import ze.n;

public final class MfBottomBarContainer extends LinearLayout {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final b f30567e = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static int f30568f;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<a> f30569a = new ArrayList<>();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f30570b = "";

    /* renamed from: c  reason: collision with root package name */
    private int f30571c = 8;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final b f30572d = new b(this);

    public static final class a extends a0 {
        @NotNull
        public static final C0473a A = new C0473a((DefaultConstructorMarker) null);

        /* renamed from: s  reason: collision with root package name */
        private final String f30573s;
        @NotNull

        /* renamed from: t  reason: collision with root package name */
        private final String f30574t;

        /* renamed from: u  reason: collision with root package name */
        private final ColorStateList f30575u;

        /* renamed from: v  reason: collision with root package name */
        private final ColorStateList f30576v;

        /* renamed from: w  reason: collision with root package name */
        private final Integer f30577w;

        /* renamed from: x  reason: collision with root package name */
        private boolean f30578x;
        @NotNull

        /* renamed from: y  reason: collision with root package name */
        private final Function0<Unit> f30579y;

        /* renamed from: z  reason: collision with root package name */
        private View f30580z;

        /* renamed from: com.pokerstars.casinog.views.MfBottomBarContainer$a$a  reason: collision with other inner class name */
        public static final class C0473a {
            private C0473a() {
            }

            public /* synthetic */ C0473a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final a a(int i10, @NotNull a0 a0Var, @NotNull Function0<Unit> function0, boolean z10) {
                String str;
                d dVar = d.f30691a;
                ColorStateList valueOf = ColorStateList.valueOf(dVar.c0(y7.e().h("tabbar_selected_color")));
                ColorStateList valueOf2 = ColorStateList.valueOf(dVar.c0(y7.e().h("tabbar_base_color")));
                r s10 = a0Var.s();
                if (s10 != null) {
                    str = s10.a();
                } else {
                    str = null;
                }
                String str2 = str;
                String d10 = a0Var.d();
                if (d10 == null) {
                    d10 = "";
                }
                a aVar = new a(str2, d10, valueOf2, valueOf, Integer.valueOf(i10), z10, function0);
                aVar.k(a0Var.d());
                aVar.h(a0Var.a());
                aVar.x(a0Var.n());
                return aVar;
            }
        }

        public a(String str, @NotNull String str2, ColorStateList colorStateList, ColorStateList colorStateList2, Integer num, boolean z10, @NotNull Function0<Unit> function0) {
            this.f30573s = str;
            this.f30574t = str2;
            this.f30575u = colorStateList;
            this.f30576v = colorStateList2;
            this.f30577w = num;
            this.f30578x = z10;
            this.f30579y = function0;
        }

        public final ColorStateList A() {
            return this.f30575u;
        }

        public final String B() {
            return this.f30573s;
        }

        public final ColorStateList C() {
            return this.f30576v;
        }

        public final View D() {
            return this.f30580z;
        }

        public final Integer E() {
            return this.f30577w;
        }

        @NotNull
        public final Function0<Unit> F() {
            return this.f30579y;
        }

        @NotNull
        public final String G() {
            return this.f30574t;
        }

        public final boolean H() {
            return this.f30578x;
        }

        public final void I(View view) {
            this.f30580z = view;
        }

        public final void J(boolean z10) {
            this.f30578x = z10;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return MfBottomBarContainer.f30568f;
        }

        public final void b(int i10) {
            MfBottomBarContainer.f30568f = i10;
        }
    }

    public MfBottomBarContainer(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: private */
    public static final void e(a aVar, View view) {
        aVar.F().invoke();
    }

    public final void d(@NotNull a aVar, Integer num) {
        boolean z10;
        int i10;
        TextView textView;
        float f10;
        ColorStateList colorStateList;
        float f11;
        ColorStateList colorStateList2;
        View inflate = LayoutInflater.from(getContext()).inflate(o1.bottom_bar_item, (ViewGroup) null, false);
        if (this.f30570b.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f30570b = aVar.G();
            aVar.J(true);
        } else if (Intrinsics.a(this.f30570b, aVar.G())) {
            aVar.J(true);
        }
        ImageButton imageButton = (ImageButton) inflate.findViewById(m1.bottom_bar_icon);
        TextView textView2 = (TextView) inflate.findViewById(m1.bottom_bar_text);
        TextView textView3 = (TextView) inflate.findViewById(m1.bottom_bar_item_badge);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        layoutParams.gravity = 17;
        setBackground(androidx.core.content.a.getDrawable(getContext(), k1.bottom_bar_background));
        if (Build.VERSION.SDK_INT >= 29) {
            setForceDarkAllowed(false);
        }
        inflate.setPadding(0, 0, 0, g0.e(getContext(), 6.0f));
        inflate.setLayoutParams(layoutParams);
        if (imageButton != null) {
            Context context = getContext();
            String B = aVar.B();
            if (B == null) {
                B = "";
            }
            imageButton.setBackground(androidx.core.content.a.getDrawable(context, o0.m(B)));
        }
        if (imageButton != null) {
            if (aVar.H()) {
                colorStateList2 = aVar.C();
            } else {
                colorStateList2 = aVar.A();
            }
            imageButton.setBackgroundTintList(colorStateList2);
        }
        if (imageButton != null) {
            imageButton.setSelected(aVar.H());
        }
        if (textView2 != null) {
            if (aVar.H()) {
                f11 = 11.0f;
            } else {
                f11 = 10.0f;
            }
            textView2.setTextSize(f11);
        }
        if (textView2 != null) {
            if (aVar.H()) {
                colorStateList = aVar.C();
            } else {
                colorStateList = aVar.A();
            }
            textView2.setTextColor(colorStateList);
        }
        if (textView2 != null) {
            textView2.setText(aVar.G());
        }
        inflate.setOnClickListener(new n(aVar));
        aVar.I(inflate);
        if (aVar.H()) {
            setItemSelected(aVar.G());
        }
        Integer E = aVar.E();
        if (E != null && E.intValue() == 7 && this.f30571c == 0 && textView3 != null) {
            textView3.setVisibility(0);
        }
        this.f30569a.add(aVar);
        if (this.f30569a.size() > 5) {
            for (a aVar2 : this.f30569a) {
                View D = aVar2.D();
                if (!(D == null || (textView = (TextView) D.findViewById(m1.bottom_bar_text)) == null)) {
                    if (aVar2.H()) {
                        f10 = 9.0f;
                    } else {
                        f10 = 8.0f;
                    }
                    textView.setTextSize(f10);
                }
            }
        }
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = View.generateViewId();
        }
        inflate.setId(i10);
        addView(inflate);
        invalidate();
    }

    public final boolean f(@NotNull a0 a0Var) {
        ArrayList<a> arrayList = this.f30569a;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        for (a d10 : arrayList) {
            if (Intrinsics.a(d10.d(), a0Var.d())) {
                return true;
            }
        }
        return false;
    }

    public final View g(int i10) {
        for (a aVar : this.f30569a) {
            Integer E = aVar.E();
            if (E != null && i10 == E.intValue()) {
                return aVar.D();
            }
        }
        return null;
    }

    @NotNull
    public final ArrayList<a> getChildViews() {
        return this.f30569a;
    }

    public final int getMyStarsBadgeVisibility() {
        return this.f30571c;
    }

    public final void h() {
        String G;
        this.f30570b = "";
        a aVar = (a) z.j0(this.f30569a);
        if (aVar != null && (G = aVar.G()) != null) {
            setItemSelected(G);
        }
    }

    public final a0 i(int i10) {
        String G;
        a aVar = null;
        for (a aVar2 : this.f30569a) {
            Integer E = aVar2.E();
            if (E != null && E.intValue() == i10) {
                aVar = aVar2;
            }
        }
        if (!(aVar == null || (G = aVar.G()) == null)) {
            setItemSelected(G);
        }
        return aVar;
    }

    public final void j(int i10) {
        TextView textView;
        Integer E;
        this.f30571c = i10;
        for (a aVar : this.f30569a) {
            Integer E2 = aVar.E();
            if ((E2 != null && E2.intValue() == 7) || ((E = aVar.E()) != null && E.intValue() == 16)) {
                View D = aVar.D();
                if (D != null) {
                    textView = (TextView) D.findViewById(m1.bottom_bar_item_badge);
                } else {
                    textView = null;
                }
                if (textView != null) {
                    textView.setVisibility(i10);
                }
            }
        }
    }

    public final void k() {
        boolean z10;
        TextView textView;
        int i10 = 0;
        if (z.f31853c.z().getCurrentAllowed() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || !MfRAMService.R1().B3() || (!MfRAMService.R1().P3() && !MfRAMService.R1().Q3())) {
            i10 = 8;
        }
        for (a aVar : this.f30569a) {
            Integer E = aVar.E();
            if (E != null && E.intValue() == 11) {
                View D = aVar.D();
                if (D != null) {
                    textView = (TextView) D.findViewById(m1.bottom_bar_item_badge);
                } else {
                    textView = null;
                }
                if (textView != null) {
                    textView.setVisibility(i10);
                }
            }
        }
        z.H();
    }

    public void removeAllViews() {
        super.removeAllViews();
        this.f30569a.clear();
    }

    public final void setItemSelected(@NotNull String str) {
        float f10;
        int i10;
        float f11;
        for (a aVar : this.f30569a) {
            View D = aVar.D();
            if (D != null) {
                if (Intrinsics.a(aVar.G(), str)) {
                    ViewGroup viewGroup = (ViewGroup) D;
                    int childCount = viewGroup.getChildCount();
                    for (int i11 = 0; i11 < childCount; i11++) {
                        View childAt = viewGroup.getChildAt(i11);
                        if (childAt instanceof TextView) {
                            TextView textView = (TextView) childAt;
                            textView.setTextColor(aVar.C());
                            if (this.f30569a.size() > 5) {
                                f11 = 9.0f;
                            } else {
                                f11 = 11.0f;
                            }
                            textView.setTextSize(f11);
                        } else {
                            childAt.setSelected(true);
                            childAt.setBackgroundTintList(aVar.C());
                        }
                        Integer E = aVar.E();
                        if (E != null) {
                            i10 = E.intValue();
                        } else {
                            i10 = 0;
                        }
                        f30568f = i10;
                        this.f30570b = aVar.G();
                    }
                } else {
                    ViewGroup viewGroup2 = (ViewGroup) D;
                    int childCount2 = viewGroup2.getChildCount();
                    for (int i12 = 0; i12 < childCount2; i12++) {
                        View childAt2 = viewGroup2.getChildAt(i12);
                        if (childAt2 instanceof TextView) {
                            TextView textView2 = (TextView) childAt2;
                            textView2.setTextColor(aVar.A());
                            if (this.f30569a.size() > 5) {
                                f10 = 8.0f;
                            } else {
                                f10 = 10.0f;
                            }
                            textView2.setTextSize(f10);
                        } else {
                            childAt2.setSelected(false);
                            childAt2.setBackgroundTintList(aVar.A());
                        }
                    }
                }
            }
        }
    }

    public final void setMyStarsBadgeVisibility(int i10) {
        this.f30571c = i10;
    }
}
