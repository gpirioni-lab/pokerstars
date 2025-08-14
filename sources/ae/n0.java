package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.casinog.views.ScalableTabLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class n0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f19888a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f19889b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CoordinatorLayout f19890c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MfWebView f19891d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f19892e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final CollapsingToolbarLayout f19893f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ScalableTabLayout f19894g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Toolbar f19895h;

    private n0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull MfWebView mfWebView, @NonNull ViewPager2 viewPager2, @NonNull CollapsingToolbarLayout collapsingToolbarLayout, @NonNull ScalableTabLayout scalableTabLayout, @NonNull Toolbar toolbar) {
        this.f19888a = coordinatorLayout;
        this.f19889b = appBarLayout;
        this.f19890c = coordinatorLayout2;
        this.f19891d = mfWebView;
        this.f19892e = viewPager2;
        this.f19893f = collapsingToolbarLayout;
        this.f19894g = scalableTabLayout;
        this.f19895h = toolbar;
    }

    @NonNull
    public static n0 a(@NonNull View view) {
        int i10 = m1.appBarLayout;
        AppBarLayout appBarLayout = (AppBarLayout) b.a(view, i10);
        if (appBarLayout != null) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
            i10 = m1.bannerView;
            MfWebView mfWebView = (MfWebView) b.a(view, i10);
            if (mfWebView != null) {
                i10 = m1.casinoBarPager;
                ViewPager2 viewPager2 = (ViewPager2) b.a(view, i10);
                if (viewPager2 != null) {
                    i10 = m1.collapsingToolbar;
                    CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) b.a(view, i10);
                    if (collapsingToolbarLayout != null) {
                        i10 = m1.tabLayout;
                        ScalableTabLayout scalableTabLayout = (ScalableTabLayout) b.a(view, i10);
                        if (scalableTabLayout != null) {
                            i10 = m1.toolbar;
                            Toolbar toolbar = (Toolbar) b.a(view, i10);
                            if (toolbar != null) {
                                return new n0(coordinatorLayout, appBarLayout, coordinatorLayout, mfWebView, viewPager2, collapsingToolbarLayout, scalableTabLayout, toolbar);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_casino_lobby_bar, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public CoordinatorLayout b() {
        return this.f19888a;
    }
}
