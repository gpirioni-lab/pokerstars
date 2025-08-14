package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewpager2.widget.ViewPager2;
import com.pokerstars.casinog.views.SwipeMaterialCardView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class z0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final SwipeMaterialCardView f20376a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatImageView f20377b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final AppCompatImageView f20378c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f20379d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final SwipeMaterialCardView f20380e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RelativeLayout f20381f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RelativeLayout f20382g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RelativeLayout f20383h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RelativeLayout f20384i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final AppCompatTextView f20385j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final AppCompatTextView f20386k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ViewPager2 f20387l;

    private z0(@NonNull SwipeMaterialCardView swipeMaterialCardView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull LinearLayout linearLayout, @NonNull SwipeMaterialCardView swipeMaterialCardView2, @NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull RelativeLayout relativeLayout3, @NonNull RelativeLayout relativeLayout4, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull ViewPager2 viewPager2) {
        this.f20376a = swipeMaterialCardView;
        this.f20377b = appCompatImageView;
        this.f20378c = appCompatImageView2;
        this.f20379d = linearLayout;
        this.f20380e = swipeMaterialCardView2;
        this.f20381f = relativeLayout;
        this.f20382g = relativeLayout2;
        this.f20383h = relativeLayout3;
        this.f20384i = relativeLayout4;
        this.f20385j = appCompatTextView;
        this.f20386k = appCompatTextView2;
        this.f20387l = viewPager2;
    }

    @NonNull
    public static z0 a(@NonNull View view) {
        int i10 = m1.ivPlayNowIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view, i10);
        if (appCompatImageView != null) {
            i10 = m1.ivShareIcon;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) b.a(view, i10);
            if (appCompatImageView2 != null) {
                i10 = m1.llBottomContainer;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
                if (linearLayout != null) {
                    SwipeMaterialCardView swipeMaterialCardView = (SwipeMaterialCardView) view;
                    i10 = m1.rlContentContainer;
                    RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i10);
                    if (relativeLayout != null) {
                        i10 = m1.rlOutsideContainer;
                        RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view, i10);
                        if (relativeLayout2 != null) {
                            i10 = m1.rlPlayNow;
                            RelativeLayout relativeLayout3 = (RelativeLayout) b.a(view, i10);
                            if (relativeLayout3 != null) {
                                i10 = m1.rlShare;
                                RelativeLayout relativeLayout4 = (RelativeLayout) b.a(view, i10);
                                if (relativeLayout4 != null) {
                                    i10 = m1.tvPlayNowLabel;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) b.a(view, i10);
                                    if (appCompatTextView != null) {
                                        i10 = m1.tvShareLabel;
                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) b.a(view, i10);
                                        if (appCompatTextView2 != null) {
                                            i10 = m1.vpContentPager;
                                            ViewPager2 viewPager2 = (ViewPager2) b.a(view, i10);
                                            if (viewPager2 != null) {
                                                return new z0(swipeMaterialCardView, appCompatImageView, appCompatImageView2, linearLayout, swipeMaterialCardView, relativeLayout, relativeLayout2, relativeLayout3, relativeLayout4, appCompatTextView, appCompatTextView2, viewPager2);
                                            }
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
    public static z0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_game_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public SwipeMaterialCardView b() {
        return this.f20376a;
    }
}
