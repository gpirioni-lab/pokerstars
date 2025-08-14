package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class u0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20216a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f20217b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CoordinatorLayout f20218c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f20219d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RelativeLayout f20220e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialCardView f20221f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f20222g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f20223h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayoutCompat f20224i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final LinearLayoutCompat f20225j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f20226k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final RecyclerView f20227l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f20228m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f20229n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f20230o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f20231p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f20232q;

    private u0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull CoordinatorLayout coordinatorLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull RelativeLayout relativeLayout, @NonNull MaterialCardView materialCardView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearLayoutCompat linearLayoutCompat, @NonNull LinearLayoutCompat linearLayoutCompat2, @NonNull ConstraintLayout constraintLayout3, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f20216a = constraintLayout;
        this.f20217b = button;
        this.f20218c = coordinatorLayout;
        this.f20219d = constraintLayout2;
        this.f20220e = relativeLayout;
        this.f20221f = materialCardView;
        this.f20222g = imageView;
        this.f20223h = imageView2;
        this.f20224i = linearLayoutCompat;
        this.f20225j = linearLayoutCompat2;
        this.f20226k = constraintLayout3;
        this.f20227l = recyclerView;
        this.f20228m = textView;
        this.f20229n = textView2;
        this.f20230o = textView3;
        this.f20231p = textView4;
        this.f20232q = textView5;
    }

    @NonNull
    public static u0 a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.btnContinue;
        Button button = (Button) b.a(view2, i10);
        if (button != null) {
            i10 = m1.clContainer;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) b.a(view2, i10);
            if (coordinatorLayout != null) {
                i10 = m1.clEnteredAddress;
                ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view2, i10);
                if (constraintLayout != null) {
                    i10 = m1.F2;
                    RelativeLayout relativeLayout = (RelativeLayout) b.a(view2, i10);
                    if (relativeLayout != null) {
                        i10 = m1.cvEnteredAddress;
                        MaterialCardView materialCardView = (MaterialCardView) b.a(view2, i10);
                        if (materialCardView != null) {
                            i10 = m1.ivBanner;
                            ImageView imageView = (ImageView) b.a(view2, i10);
                            if (imageView != null) {
                                i10 = m1.ivIcon;
                                ImageView imageView2 = (ImageView) b.a(view2, i10);
                                if (imageView2 != null) {
                                    i10 = m1.llBottomContainer;
                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) b.a(view2, i10);
                                    if (linearLayoutCompat != null) {
                                        i10 = m1.llViewContainer;
                                        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) b.a(view2, i10);
                                        if (linearLayoutCompat2 != null) {
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) view2;
                                            i10 = m1.rvAddressList;
                                            RecyclerView recyclerView = (RecyclerView) b.a(view2, i10);
                                            if (recyclerView != null) {
                                                i10 = m1.tvEditAddress;
                                                TextView textView = (TextView) b.a(view2, i10);
                                                if (textView != null) {
                                                    i10 = m1.tvEnteredTitle;
                                                    TextView textView2 = (TextView) b.a(view2, i10);
                                                    if (textView2 != null) {
                                                        i10 = m1.tvEnteredValue;
                                                        TextView textView3 = (TextView) b.a(view2, i10);
                                                        if (textView3 != null) {
                                                            i10 = m1.tvSuggestedTitle;
                                                            TextView textView4 = (TextView) b.a(view2, i10);
                                                            if (textView4 != null) {
                                                                i10 = m1.tvTitle;
                                                                TextView textView5 = (TextView) b.a(view2, i10);
                                                                if (textView5 != null) {
                                                                    return new u0(constraintLayout2, button, coordinatorLayout, constraintLayout, relativeLayout, materialCardView, imageView, imageView2, linearLayoutCompat, linearLayoutCompat2, constraintLayout2, recyclerView, textView, textView2, textView3, textView4, textView5);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_confirm_address, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20216a;
    }
}
