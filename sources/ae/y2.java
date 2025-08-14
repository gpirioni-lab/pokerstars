package ae;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class y2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f20352a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2 f20353b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TabLayout f20354c;

    private y2(@NonNull RelativeLayout relativeLayout, @NonNull ViewPager2 viewPager2, @NonNull TabLayout tabLayout) {
        this.f20352a = relativeLayout;
        this.f20353b = viewPager2;
        this.f20354c = tabLayout;
    }

    @NonNull
    public static y2 a(@NonNull View view) {
        int i10 = m1.menuViewPager;
        ViewPager2 viewPager2 = (ViewPager2) b.a(view, i10);
        if (viewPager2 != null) {
            i10 = m1.tabLayout;
            TabLayout tabLayout = (TabLayout) b.a(view, i10);
            if (tabLayout != null) {
                return new y2((RelativeLayout) view, viewPager2, tabLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
