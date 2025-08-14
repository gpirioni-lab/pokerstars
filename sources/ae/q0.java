package ae;

import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.pokerstars.casinog.views.ExoPlayerView;
import j3.a;

public final class q0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f20067a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f20068b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f20069c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ExoPlayerView f20070d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f20071e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final i1 f20072f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final CoordinatorLayout f20073g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TabLayout f20074h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Toolbar f20075i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ViewPager2 f20076j;

    private q0(@NonNull FrameLayout frameLayout, @NonNull AppBarLayout appBarLayout, @NonNull Button button, @NonNull ExoPlayerView exoPlayerView, @NonNull ImageView imageView, @NonNull i1 i1Var, @NonNull CoordinatorLayout coordinatorLayout, @NonNull TabLayout tabLayout, @NonNull Toolbar toolbar, @NonNull ViewPager2 viewPager2) {
        this.f20067a = frameLayout;
        this.f20068b = appBarLayout;
        this.f20069c = button;
        this.f20070d = exoPlayerView;
        this.f20071e = imageView;
        this.f20072f = i1Var;
        this.f20073g = coordinatorLayout;
        this.f20074h = tabLayout;
        this.f20075i = toolbar;
        this.f20076j = viewPager2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = ld.m1.includeMaintenance;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.q0 a(@androidx.annotation.NonNull android.view.View r13) {
        /*
            int r0 = ld.m1.appBar
            android.view.View r1 = j3.b.a(r13, r0)
            r4 = r1
            com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
            if (r4 == 0) goto L_0x006e
            int r0 = ld.m1.btnJoinClub
            android.view.View r1 = j3.b.a(r13, r0)
            r5 = r1
            android.widget.Button r5 = (android.widget.Button) r5
            if (r5 == 0) goto L_0x006e
            int r0 = ld.m1.epvVideoBanner
            android.view.View r1 = j3.b.a(r13, r0)
            r6 = r1
            com.pokerstars.casinog.views.ExoPlayerView r6 = (com.pokerstars.casinog.views.ExoPlayerView) r6
            if (r6 == 0) goto L_0x006e
            int r0 = ld.m1.f26675s6
            android.view.View r1 = j3.b.a(r13, r0)
            r7 = r1
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L_0x006e
            int r0 = ld.m1.includeMaintenance
            android.view.View r1 = j3.b.a(r13, r0)
            if (r1 == 0) goto L_0x006e
            ae.i1 r8 = ae.i1.a(r1)
            int r0 = ld.m1.mainLayout
            android.view.View r1 = j3.b.a(r13, r0)
            r9 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout r9 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r9
            if (r9 == 0) goto L_0x006e
            int r0 = ld.m1.tabLayout
            android.view.View r1 = j3.b.a(r13, r0)
            r10 = r1
            com.google.android.material.tabs.TabLayout r10 = (com.google.android.material.tabs.TabLayout) r10
            if (r10 == 0) goto L_0x006e
            int r0 = ld.m1.toolbar
            android.view.View r1 = j3.b.a(r13, r0)
            r11 = r1
            androidx.appcompat.widget.Toolbar r11 = (androidx.appcompat.widget.Toolbar) r11
            if (r11 == 0) goto L_0x006e
            int r0 = ld.m1.viewPager
            android.view.View r1 = j3.b.a(r13, r0)
            r12 = r1
            androidx.viewpager2.widget.ViewPager2 r12 = (androidx.viewpager2.widget.ViewPager2) r12
            if (r12 == 0) goto L_0x006e
            ae.q0 r0 = new ae.q0
            r3 = r13
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
        L_0x006e:
            android.content.res.Resources r13 = r13.getResources()
            java.lang.String r13 = r13.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r13 = r1.concat(r13)
            r0.<init>(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.q0.a(android.view.View):ae.q0");
    }
}
