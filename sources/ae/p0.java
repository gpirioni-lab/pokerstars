package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class p0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f20001a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final q2 f20002b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TabLayout f20003c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2 f20004d;

    private p0(@NonNull LinearLayout linearLayout, @NonNull q2 q2Var, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2) {
        this.f20001a = linearLayout;
        this.f20002b = q2Var;
        this.f20003c = tabLayout;
        this.f20004d = viewPager2;
    }

    @NonNull
    public static p0 a(@NonNull View view) {
        int i10 = m1.icons_container;
        View a10 = b.a(view, i10);
        if (a10 != null) {
            q2 a11 = q2.a(a10);
            int i11 = m1.tabLayout;
            TabLayout tabLayout = (TabLayout) b.a(view, i11);
            if (tabLayout != null) {
                i11 = m1.viewPagerRacesMain;
                ViewPager2 viewPager2 = (ViewPager2) b.a(view, i11);
                if (viewPager2 != null) {
                    return new p0((LinearLayout) view, a11, tabLayout, viewPager2);
                }
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_casino_races_main, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public LinearLayout b() {
        return this.f20001a;
    }
}
