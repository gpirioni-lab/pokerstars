package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.RangeSlider;
import j3.a;
import ld.o1;

public final class o2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f19961a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f19962b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f19963c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f19964d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f19965e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f19966f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f19967g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19968h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final e f19969i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final LinearLayout f19970j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RecyclerView f19971k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ConstraintLayout f19972l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final NestedScrollView f19973m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final LinearLayout f19974n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final RangeSlider f19975o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ConstraintLayout f19976p;

    private o2(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull Button button, @NonNull Button button2, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull e eVar, @NonNull LinearLayout linearLayout3, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull NestedScrollView nestedScrollView, @NonNull LinearLayout linearLayout4, @NonNull RangeSlider rangeSlider, @NonNull ConstraintLayout constraintLayout3) {
        this.f19961a = frameLayout;
        this.f19962b = linearLayout;
        this.f19963c = linearLayout2;
        this.f19964d = button;
        this.f19965e = button2;
        this.f19966f = imageView;
        this.f19967g = constraintLayout;
        this.f19968h = textView;
        this.f19969i = eVar;
        this.f19970j = linearLayout3;
        this.f19971k = recyclerView;
        this.f19972l = constraintLayout2;
        this.f19973m = nestedScrollView;
        this.f19974n = linearLayout4;
        this.f19975o = rangeSlider;
        this.f19976p = constraintLayout3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r1 = ld.m1.filter;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.o2 a(@androidx.annotation.NonNull android.view.View r20) {
        /*
            r0 = r20
            int r1 = ld.m1.backgroundFrame
            android.view.View r2 = j3.b.a(r0, r1)
            r5 = r2
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            if (r5 == 0) goto L_0x00b6
            int r1 = ld.m1.bodyLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            if (r6 == 0) goto L_0x00b6
            int r1 = ld.m1.btnLoadMore
            android.view.View r2 = j3.b.a(r0, r1)
            r7 = r2
            android.widget.Button r7 = (android.widget.Button) r7
            if (r7 == 0) goto L_0x00b6
            int r1 = ld.m1.emptyFilterClearButton
            android.view.View r2 = j3.b.a(r0, r1)
            r8 = r2
            android.widget.Button r8 = (android.widget.Button) r8
            if (r8 == 0) goto L_0x00b6
            int r1 = ld.m1.emptyFilterImage
            android.view.View r2 = j3.b.a(r0, r1)
            r9 = r2
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L_0x00b6
            int r1 = ld.m1.emptyFilterLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r10 = r2
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            if (r10 == 0) goto L_0x00b6
            int r1 = ld.m1.emptyFilterNoResultsText
            android.view.View r2 = j3.b.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x00b6
            int r1 = ld.m1.filter
            android.view.View r2 = j3.b.a(r0, r1)
            if (r2 == 0) goto L_0x00b6
            ae.e r12 = ae.e.a(r2)
            int r1 = ld.m1.filtersContainer
            android.view.View r2 = j3.b.a(r0, r1)
            r13 = r2
            android.widget.LinearLayout r13 = (android.widget.LinearLayout) r13
            if (r13 == 0) goto L_0x00b6
            int r1 = ld.m1.list
            android.view.View r2 = j3.b.a(r0, r1)
            r14 = r2
            androidx.recyclerview.widget.RecyclerView r14 = (androidx.recyclerview.widget.RecyclerView) r14
            if (r14 == 0) goto L_0x00b6
            int r1 = ld.m1.mainLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r15 = r2
            androidx.constraintlayout.widget.ConstraintLayout r15 = (androidx.constraintlayout.widget.ConstraintLayout) r15
            if (r15 == 0) goto L_0x00b6
            int r1 = ld.m1.scroll
            android.view.View r2 = j3.b.a(r0, r1)
            r16 = r2
            androidx.core.widget.NestedScrollView r16 = (androidx.core.widget.NestedScrollView) r16
            if (r16 == 0) goto L_0x00b6
            int r1 = ld.m1.scrollParent
            android.view.View r2 = j3.b.a(r0, r1)
            r17 = r2
            android.widget.LinearLayout r17 = (android.widget.LinearLayout) r17
            if (r17 == 0) goto L_0x00b6
            int r1 = ld.m1.slider
            android.view.View r2 = j3.b.a(r0, r1)
            r18 = r2
            com.pokerstars.casinog.views.RangeSlider r18 = (com.pokerstars.casinog.views.RangeSlider) r18
            if (r18 == 0) goto L_0x00b6
            int r1 = ld.m1.sliderLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r19 = r2
            androidx.constraintlayout.widget.ConstraintLayout r19 = (androidx.constraintlayout.widget.ConstraintLayout) r19
            if (r19 == 0) goto L_0x00b6
            ae.o2 r1 = new ae.o2
            r3 = r1
            r4 = r0
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r1
        L_0x00b6:
            android.content.res.Resources r0 = r20.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.o2.a(android.view.View):ae.o2");
    }

    @NonNull
    public static o2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_uncoming_trn_poker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public FrameLayout b() {
        return this.f19961a;
    }
}
