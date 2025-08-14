package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;
import ld.o1;

public final class c1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19294a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatImageView f19295b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RelativeLayout f19296c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RelativeLayout f19297d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RelativeLayout f19298e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RelativeLayout f19299f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f19300g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f19301h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f19302i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ScrollView f19303j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f19304k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f19305l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f19306m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f19307n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final View f19308o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final View f19309p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final View f19310q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final View f19311r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final View f19312s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final View f19313t;

    private c1(@NonNull RelativeLayout relativeLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull RelativeLayout relativeLayout2, @NonNull RelativeLayout relativeLayout3, @NonNull RelativeLayout relativeLayout4, @NonNull RelativeLayout relativeLayout5, @NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2, @NonNull RecyclerView recyclerView3, @NonNull ScrollView scrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull View view4, @NonNull View view5, @NonNull View view6) {
        this.f19294a = relativeLayout;
        this.f19295b = appCompatImageView;
        this.f19296c = relativeLayout2;
        this.f19297d = relativeLayout3;
        this.f19298e = relativeLayout4;
        this.f19299f = relativeLayout5;
        this.f19300g = recyclerView;
        this.f19301h = recyclerView2;
        this.f19302i = recyclerView3;
        this.f19303j = scrollView;
        this.f19304k = textView;
        this.f19305l = textView2;
        this.f19306m = textView3;
        this.f19307n = textView4;
        this.f19308o = view;
        this.f19309p = view2;
        this.f19310q = view3;
        this.f19311r = view4;
        this.f19312s = view5;
        this.f19313t = view6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008b, code lost:
        r1 = ld.m1.vDivider;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0093, code lost:
        r1 = ld.m1.vDivider2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009b, code lost:
        r1 = ld.m1.vDivider3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a3, code lost:
        r1 = ld.m1.vDivider4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ab, code lost:
        r1 = ld.m1.vDivider5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b3, code lost:
        r1 = ld.m1.vDivider6;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.c1 a(@androidx.annotation.NonNull android.view.View r24) {
        /*
            r0 = r24
            int r1 = ld.m1.ivClose
            android.view.View r2 = j3.b.a(r0, r1)
            r5 = r2
            androidx.appcompat.widget.AppCompatImageView r5 = (androidx.appcompat.widget.AppCompatImageView) r5
            if (r5 == 0) goto L_0x00c3
            r6 = r0
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            int r1 = ld.m1.rlActiveContainer
            android.view.View r2 = j3.b.a(r0, r1)
            r7 = r2
            android.widget.RelativeLayout r7 = (android.widget.RelativeLayout) r7
            if (r7 == 0) goto L_0x00c3
            int r1 = ld.m1.rlOpenContainer
            android.view.View r2 = j3.b.a(r0, r1)
            r8 = r2
            android.widget.RelativeLayout r8 = (android.widget.RelativeLayout) r8
            if (r8 == 0) goto L_0x00c3
            int r1 = ld.m1.rlUpcomingContainer
            android.view.View r2 = j3.b.a(r0, r1)
            r9 = r2
            android.widget.RelativeLayout r9 = (android.widget.RelativeLayout) r9
            if (r9 == 0) goto L_0x00c3
            int r1 = ld.m1.rvActiveGamesList
            android.view.View r2 = j3.b.a(r0, r1)
            r10 = r2
            androidx.recyclerview.widget.RecyclerView r10 = (androidx.recyclerview.widget.RecyclerView) r10
            if (r10 == 0) goto L_0x00c3
            int r1 = ld.m1.rvOpenGamesList
            android.view.View r2 = j3.b.a(r0, r1)
            r11 = r2
            androidx.recyclerview.widget.RecyclerView r11 = (androidx.recyclerview.widget.RecyclerView) r11
            if (r11 == 0) goto L_0x00c3
            int r1 = ld.m1.rvUpcomingGamesList
            android.view.View r2 = j3.b.a(r0, r1)
            r12 = r2
            androidx.recyclerview.widget.RecyclerView r12 = (androidx.recyclerview.widget.RecyclerView) r12
            if (r12 == 0) goto L_0x00c3
            int r1 = ld.m1.svSections
            android.view.View r2 = j3.b.a(r0, r1)
            r13 = r2
            android.widget.ScrollView r13 = (android.widget.ScrollView) r13
            if (r13 == 0) goto L_0x00c3
            int r1 = ld.m1.tvActiveGamesTitle
            android.view.View r2 = j3.b.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x00c3
            int r1 = ld.m1.tvOpenGameTitle
            android.view.View r2 = j3.b.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x00c3
            int r1 = ld.m1.tvTitle
            android.view.View r2 = j3.b.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x00c3
            int r1 = ld.m1.tvUpcomingGamesTitle
            android.view.View r2 = j3.b.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00c3
            int r1 = ld.m1.vDivider
            android.view.View r18 = j3.b.a(r0, r1)
            if (r18 == 0) goto L_0x00c3
            int r1 = ld.m1.vDivider2
            android.view.View r19 = j3.b.a(r0, r1)
            if (r19 == 0) goto L_0x00c3
            int r1 = ld.m1.vDivider3
            android.view.View r20 = j3.b.a(r0, r1)
            if (r20 == 0) goto L_0x00c3
            int r1 = ld.m1.vDivider4
            android.view.View r21 = j3.b.a(r0, r1)
            if (r21 == 0) goto L_0x00c3
            int r1 = ld.m1.vDivider5
            android.view.View r22 = j3.b.a(r0, r1)
            if (r22 == 0) goto L_0x00c3
            int r1 = ld.m1.vDivider6
            android.view.View r23 = j3.b.a(r0, r1)
            if (r23 == 0) goto L_0x00c3
            ae.c1 r0 = new ae.c1
            r3 = r0
            r4 = r6
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r0
        L_0x00c3:
            android.content.res.Resources r0 = r24.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.c1.a(android.view.View):ae.c1");
    }

    @NonNull
    public static c1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_games_control_center, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public RelativeLayout b() {
        return this.f19294a;
    }
}
