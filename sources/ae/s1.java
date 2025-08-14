package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.ViewSwitcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.pokerstars.casinog.views.MfBottomBarContainer;
import com.pokerstars.casinog.views.ResponsibleGamingMessageView;
import j3.a;
import ld.o1;

public final class s1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f20162a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final BottomNavigationView f20163b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MfBottomBarContainer f20164c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final q2 f20165d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final e3 f20166e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final f3 f20167f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RelativeLayout f20168g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final FrameLayout f20169h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ViewPager2 f20170i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ViewSwitcher f20171j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ResponsibleGamingMessageView f20172k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final FrameLayout f20173l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final RecyclerView f20174m;

    private s1(@NonNull RelativeLayout relativeLayout, @NonNull BottomNavigationView bottomNavigationView, @NonNull MfBottomBarContainer mfBottomBarContainer, @NonNull q2 q2Var, @NonNull e3 e3Var, @NonNull f3 f3Var, @NonNull RelativeLayout relativeLayout2, @NonNull FrameLayout frameLayout, @NonNull ViewPager2 viewPager2, @NonNull ViewSwitcher viewSwitcher, @NonNull ResponsibleGamingMessageView responsibleGamingMessageView, @NonNull FrameLayout frameLayout2, @NonNull RecyclerView recyclerView) {
        this.f20162a = relativeLayout;
        this.f20163b = bottomNavigationView;
        this.f20164c = mfBottomBarContainer;
        this.f20165d = q2Var;
        this.f20166e = e3Var;
        this.f20167f = f3Var;
        this.f20168g = relativeLayout2;
        this.f20169h = frameLayout;
        this.f20170i = viewPager2;
        this.f20171j = viewSwitcher;
        this.f20172k = responsibleGamingMessageView;
        this.f20173l = frameLayout2;
        this.f20174m = recyclerView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0018, code lost:
        r1 = ld.m1.icons_container;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.s1 a(@androidx.annotation.NonNull android.view.View r17) {
        /*
            r0 = r17
            int r1 = ld.m1.bottomTabbar
            android.view.View r2 = j3.b.a(r0, r1)
            r5 = r2
            com.google.android.material.bottomnavigation.BottomNavigationView r5 = (com.google.android.material.bottomnavigation.BottomNavigationView) r5
            if (r5 == 0) goto L_0x008a
            int r1 = ld.m1.bottomTabbarContainer
            android.view.View r2 = j3.b.a(r0, r1)
            r6 = r2
            com.pokerstars.casinog.views.MfBottomBarContainer r6 = (com.pokerstars.casinog.views.MfBottomBarContainer) r6
            if (r6 == 0) goto L_0x008a
            int r1 = ld.m1.icons_container
            android.view.View r2 = j3.b.a(r0, r1)
            if (r2 == 0) goto L_0x008a
            ae.q2 r7 = ae.q2.a(r2)
            int r1 = ld.m1.overlayLayout
            android.view.View r2 = j3.b.a(r0, r1)
            if (r2 == 0) goto L_0x008a
            ae.e3 r8 = ae.e3.a(r2)
            int r1 = ld.m1.overlayLayoutCz
            android.view.View r2 = j3.b.a(r0, r1)
            if (r2 == 0) goto L_0x008a
            ae.f3 r9 = ae.f3.a(r2)
            r10 = r0
            android.widget.RelativeLayout r10 = (android.widget.RelativeLayout) r10
            int r1 = ld.m1.poker_tab_more
            android.view.View r2 = j3.b.a(r0, r1)
            r11 = r2
            android.widget.FrameLayout r11 = (android.widget.FrameLayout) r11
            if (r11 == 0) goto L_0x008a
            int r1 = ld.m1.pokerTabsPager
            android.view.View r2 = j3.b.a(r0, r1)
            r12 = r2
            androidx.viewpager2.widget.ViewPager2 r12 = (androidx.viewpager2.widget.ViewPager2) r12
            if (r12 == 0) goto L_0x008a
            int r1 = ld.m1.pokerViewSwitcher
            android.view.View r2 = j3.b.a(r0, r1)
            r13 = r2
            android.widget.ViewSwitcher r13 = (android.widget.ViewSwitcher) r13
            if (r13 == 0) goto L_0x008a
            int r1 = ld.m1.responsibleGamingMessage
            android.view.View r2 = j3.b.a(r0, r1)
            r14 = r2
            com.pokerstars.casinog.views.ResponsibleGamingMessageView r14 = (com.pokerstars.casinog.views.ResponsibleGamingMessageView) r14
            if (r14 == 0) goto L_0x008a
            int r1 = ld.m1.runningTablesLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r15 = r2
            android.widget.FrameLayout r15 = (android.widget.FrameLayout) r15
            if (r15 == 0) goto L_0x008a
            int r1 = ld.m1.runningTablesView
            android.view.View r2 = j3.b.a(r0, r1)
            r16 = r2
            androidx.recyclerview.widget.RecyclerView r16 = (androidx.recyclerview.widget.RecyclerView) r16
            if (r16 == 0) goto L_0x008a
            ae.s1 r0 = new ae.s1
            r3 = r0
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
        L_0x008a:
            android.content.res.Resources r0 = r17.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.s1.a(android.view.View):ae.s1");
    }

    @NonNull
    public static s1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_poker_main, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public RelativeLayout b() {
        return this.f20162a;
    }
}
