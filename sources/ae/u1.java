package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import j3.a;
import ld.o1;

public final class u1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20233a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f20234b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final i1 f20235c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TabLayout f20236d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f20237e;

    private u1(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull i1 i1Var, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2) {
        this.f20233a = constraintLayout;
        this.f20234b = button;
        this.f20235c = i1Var;
        this.f20236d = tabLayout;
        this.f20237e = viewPager2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = ld.m1.fragment_maintenance;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.u1 a(@androidx.annotation.NonNull android.view.View r8) {
        /*
            int r0 = ld.m1.btnRegister
            android.view.View r1 = j3.b.a(r8, r0)
            r4 = r1
            android.widget.Button r4 = (android.widget.Button) r4
            if (r4 == 0) goto L_0x0037
            int r0 = ld.m1.fragment_maintenance
            android.view.View r1 = j3.b.a(r8, r0)
            if (r1 == 0) goto L_0x0037
            ae.i1 r5 = ae.i1.a(r1)
            int r0 = ld.m1.tabLayout
            android.view.View r1 = j3.b.a(r8, r0)
            r6 = r1
            com.google.android.material.tabs.TabLayout r6 = (com.google.android.material.tabs.TabLayout) r6
            if (r6 == 0) goto L_0x0037
            int r0 = ld.m1.viewPager
            android.view.View r1 = j3.b.a(r8, r0)
            r7 = r1
            androidx.viewpager2.widget.ViewPager2 r7 = (androidx.viewpager2.widget.ViewPager2) r7
            if (r7 == 0) goto L_0x0037
            ae.u1 r0 = new ae.u1
            r3 = r8
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return r0
        L_0x0037:
            android.content.res.Resources r8 = r8.getResources()
            java.lang.String r8 = r8.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r8 = r1.concat(r8)
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.u1.a(android.view.View):ae.u1");
    }

    @NonNull
    public static u1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_poker_tournament_inplay_root, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20233a;
    }
}
