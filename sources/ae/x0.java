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
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class x0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20305a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f20306b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CoordinatorLayout f20307c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RelativeLayout f20308d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f20309e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayoutCompat f20310f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final LinearLayoutCompat f20311g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f20312h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f20313i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f20314j;

    private x0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull CoordinatorLayout coordinatorLayout, @NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull LinearLayoutCompat linearLayoutCompat, @NonNull LinearLayoutCompat linearLayoutCompat2, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f20305a = constraintLayout;
        this.f20306b = button;
        this.f20307c = coordinatorLayout;
        this.f20308d = relativeLayout;
        this.f20309e = imageView;
        this.f20310f = linearLayoutCompat;
        this.f20311g = linearLayoutCompat2;
        this.f20312h = constraintLayout2;
        this.f20313i = recyclerView;
        this.f20314j = textView;
    }

    @NonNull
    public static x0 a(@NonNull View view) {
        int i10 = m1.btnContinue;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            i10 = m1.clContainer;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) b.a(view, i10);
            if (coordinatorLayout != null) {
                i10 = m1.F2;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i10);
                if (relativeLayout != null) {
                    i10 = m1.ivBanner;
                    ImageView imageView = (ImageView) b.a(view, i10);
                    if (imageView != null) {
                        i10 = m1.llBottomContainer;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) b.a(view, i10);
                        if (linearLayoutCompat != null) {
                            i10 = m1.llViewContainer;
                            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) b.a(view, i10);
                            if (linearLayoutCompat2 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                i10 = m1.rvDetailsList;
                                RecyclerView recyclerView = (RecyclerView) b.a(view, i10);
                                if (recyclerView != null) {
                                    i10 = m1.tvTitle;
                                    TextView textView = (TextView) b.a(view, i10);
                                    if (textView != null) {
                                        return new x0(constraintLayout, button, coordinatorLayout, relativeLayout, imageView, linearLayoutCompat, linearLayoutCompat2, constraintLayout, recyclerView, textView);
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
    public static x0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_desposit_limits_explained, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20305a;
    }
}
