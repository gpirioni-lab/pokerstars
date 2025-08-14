package ae;

import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import j3.a;

public final class l2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19809a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f19810b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FrameLayout f19811c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19812d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final i1 f19813e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final CoordinatorLayout f19814f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final FrameLayout f19815g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f19816h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TabLayout f19817i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Toolbar f19818j;

    private l2(@NonNull RelativeLayout relativeLayout, @NonNull AppBarLayout appBarLayout, @NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull i1 i1Var, @NonNull CoordinatorLayout coordinatorLayout, @NonNull FrameLayout frameLayout2, @NonNull Button button, @NonNull TabLayout tabLayout, @NonNull Toolbar toolbar) {
        this.f19809a = relativeLayout;
        this.f19810b = appBarLayout;
        this.f19811c = frameLayout;
        this.f19812d = imageView;
        this.f19813e = i1Var;
        this.f19814f = coordinatorLayout;
        this.f19815g = frameLayout2;
        this.f19816h = button;
        this.f19817i = tabLayout;
        this.f19818j = toolbar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = ld.m1.includeMaintenance;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.l2 a(@androidx.annotation.NonNull android.view.View r13) {
        /*
            int r0 = ld.m1.appBar
            android.view.View r1 = j3.b.a(r13, r0)
            r4 = r1
            com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
            if (r4 == 0) goto L_0x006e
            int r0 = ld.m1.detailsContainerFrameLayout
            android.view.View r1 = j3.b.a(r13, r0)
            r5 = r1
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            if (r5 == 0) goto L_0x006e
            int r0 = ld.m1.f26675s6
            android.view.View r1 = j3.b.a(r13, r0)
            r6 = r1
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            if (r6 == 0) goto L_0x006e
            int r0 = ld.m1.includeMaintenance
            android.view.View r1 = j3.b.a(r13, r0)
            if (r1 == 0) goto L_0x006e
            ae.i1 r7 = ae.i1.a(r1)
            int r0 = ld.m1.mainLayout
            android.view.View r1 = j3.b.a(r13, r0)
            r8 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout r8 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r8
            if (r8 == 0) goto L_0x006e
            int r0 = ld.m1.registerContainer
            android.view.View r1 = j3.b.a(r13, r0)
            r9 = r1
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            if (r9 == 0) goto L_0x006e
            int r0 = ld.m1.registerDetailsWrapper
            android.view.View r1 = j3.b.a(r13, r0)
            r10 = r1
            android.widget.Button r10 = (android.widget.Button) r10
            if (r10 == 0) goto L_0x006e
            int r0 = ld.m1.tabLayout
            android.view.View r1 = j3.b.a(r13, r0)
            r11 = r1
            com.google.android.material.tabs.TabLayout r11 = (com.google.android.material.tabs.TabLayout) r11
            if (r11 == 0) goto L_0x006e
            int r0 = ld.m1.toolbar
            android.view.View r1 = j3.b.a(r13, r0)
            r12 = r1
            androidx.appcompat.widget.Toolbar r12 = (androidx.appcompat.widget.Toolbar) r12
            if (r12 == 0) goto L_0x006e
            ae.l2 r0 = new ae.l2
            r3 = r13
            android.widget.RelativeLayout r3 = (android.widget.RelativeLayout) r3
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
        throw new UnsupportedOperationException("Method not decompiled: ae.l2.a(android.view.View):ae.l2");
    }
}
