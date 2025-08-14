package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.RangeSlider;
import j3.a;
import ld.o1;

public final class r0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20112a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f20113b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f20114c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f20115d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f20116e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f20117f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f20118g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f20119h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f20120i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final e f20121j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final LinearLayout f20122k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final RecyclerView f20123l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ConstraintLayout f20124m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final RangeSlider f20125n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ConstraintLayout f20126o;

    private r0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout3, @NonNull e eVar, @NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout4, @NonNull RangeSlider rangeSlider, @NonNull ConstraintLayout constraintLayout5) {
        this.f20112a = constraintLayout;
        this.f20113b = button;
        this.f20114c = imageView;
        this.f20115d = constraintLayout2;
        this.f20116e = textView;
        this.f20117f = imageView2;
        this.f20118g = textView2;
        this.f20119h = textView3;
        this.f20120i = constraintLayout3;
        this.f20121j = eVar;
        this.f20122k = linearLayout;
        this.f20123l = recyclerView;
        this.f20124m = constraintLayout4;
        this.f20125n = rangeSlider;
        this.f20126o = constraintLayout5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005a, code lost:
        r1 = ld.m1.filter;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.r0 a(@androidx.annotation.NonNull android.view.View r19) {
        /*
            r0 = r19
            int r1 = ld.m1.emptyFilterClearButton
            android.view.View r2 = j3.b.a(r0, r1)
            r5 = r2
            android.widget.Button r5 = (android.widget.Button) r5
            if (r5 == 0) goto L_0x00a1
            int r1 = ld.m1.emptyFilterImage
            android.view.View r2 = j3.b.a(r0, r1)
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            if (r6 == 0) goto L_0x00a1
            int r1 = ld.m1.emptyFilterLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r7 = r2
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            if (r7 == 0) goto L_0x00a1
            int r1 = ld.m1.emptyFilterNoResultsText
            android.view.View r2 = j3.b.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x00a1
            int r1 = ld.m1.emptyHomeGameImage
            android.view.View r2 = j3.b.a(r0, r1)
            r9 = r2
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L_0x00a1
            int r1 = ld.m1.emptyHomeGameSubtitleText
            android.view.View r2 = j3.b.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x00a1
            int r1 = ld.m1.emptyHomeGameTitleText
            android.view.View r2 = j3.b.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x00a1
            int r1 = ld.m1.emptyHomeGamesLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r12 = r2
            androidx.constraintlayout.widget.ConstraintLayout r12 = (androidx.constraintlayout.widget.ConstraintLayout) r12
            if (r12 == 0) goto L_0x00a1
            int r1 = ld.m1.filter
            android.view.View r2 = j3.b.a(r0, r1)
            if (r2 == 0) goto L_0x00a1
            ae.e r13 = ae.e.a(r2)
            int r1 = ld.m1.filtersContainer
            android.view.View r2 = j3.b.a(r0, r1)
            r14 = r2
            android.widget.LinearLayout r14 = (android.widget.LinearLayout) r14
            if (r14 == 0) goto L_0x00a1
            int r1 = ld.m1.list
            android.view.View r2 = j3.b.a(r0, r1)
            r15 = r2
            androidx.recyclerview.widget.RecyclerView r15 = (androidx.recyclerview.widget.RecyclerView) r15
            if (r15 == 0) goto L_0x00a1
            r16 = r0
            androidx.constraintlayout.widget.ConstraintLayout r16 = (androidx.constraintlayout.widget.ConstraintLayout) r16
            int r1 = ld.m1.slider
            android.view.View r2 = j3.b.a(r0, r1)
            r17 = r2
            com.pokerstars.casinog.views.RangeSlider r17 = (com.pokerstars.casinog.views.RangeSlider) r17
            if (r17 == 0) goto L_0x00a1
            int r1 = ld.m1.sliderLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r18 = r2
            androidx.constraintlayout.widget.ConstraintLayout r18 = (androidx.constraintlayout.widget.ConstraintLayout) r18
            if (r18 == 0) goto L_0x00a1
            ae.r0 r0 = new ae.r0
            r3 = r0
            r4 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r0
        L_0x00a1:
            android.content.res.Resources r0 = r19.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.r0.a(android.view.View):ae.r0");
    }

    @NonNull
    public static r0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_category_poker_tab, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20112a;
    }
}
