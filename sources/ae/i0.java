package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class i0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19635a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f19636b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FrameLayout f19637c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager f19638d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f19639e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f19640f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ProgressBar f19641g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TabLayout f19642h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f19643i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19644j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f19645k;

    private i0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull ViewPager viewPager, @NonNull ImageView imageView2, @NonNull ConstraintLayout constraintLayout2, @NonNull ProgressBar progressBar, @NonNull TabLayout tabLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout3) {
        this.f19635a = constraintLayout;
        this.f19636b = imageView;
        this.f19637c = frameLayout;
        this.f19638d = viewPager;
        this.f19639e = imageView2;
        this.f19640f = constraintLayout2;
        this.f19641g = progressBar;
        this.f19642h = tabLayout;
        this.f19643i = textView;
        this.f19644j = textView2;
        this.f19645k = constraintLayout3;
    }

    @NonNull
    public static i0 a(@NonNull View view) {
        int i10 = m1.avatarImage;
        ImageView imageView = (ImageView) b.a(view, i10);
        if (imageView != null) {
            i10 = m1.avatarPanelFragmentHolder;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i10);
            if (frameLayout != null) {
                i10 = m1.avatarViewPager;
                ViewPager viewPager = (ViewPager) b.a(view, i10);
                if (viewPager != null) {
                    i10 = m1.ivAvatarEllipseBackground;
                    ImageView imageView2 = (ImageView) b.a(view, i10);
                    if (imageView2 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = m1.progressCircle;
                        ProgressBar progressBar = (ProgressBar) b.a(view, i10);
                        if (progressBar != null) {
                            i10 = m1.tabs;
                            TabLayout tabLayout = (TabLayout) b.a(view, i10);
                            if (tabLayout != null) {
                                i10 = m1.tvBalance;
                                TextView textView = (TextView) b.a(view, i10);
                                if (textView != null) {
                                    i10 = m1.tvUsername;
                                    TextView textView2 = (TextView) b.a(view, i10);
                                    if (textView2 != null) {
                                        i10 = m1.user_info;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view, i10);
                                        if (constraintLayout2 != null) {
                                            return new i0(constraintLayout, imageView, frameLayout, viewPager, imageView2, constraintLayout, progressBar, tabLayout, textView, textView2, constraintLayout2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_avatar_main, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19635a;
    }
}
