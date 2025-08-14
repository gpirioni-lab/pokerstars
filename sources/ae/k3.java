package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class k3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19771a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayoutCompat f19772b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19773c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19774d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19775e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f19776f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f19777g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19778h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f19779i;

    private k3(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayoutCompat linearLayoutCompat, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout2) {
        this.f19771a = constraintLayout;
        this.f19772b = linearLayoutCompat;
        this.f19773c = textView;
        this.f19774d = textView2;
        this.f19775e = textView3;
        this.f19776f = imageView;
        this.f19777g = imageView2;
        this.f19778h = textView4;
        this.f19779i = constraintLayout2;
    }

    @NonNull
    public static k3 a(@NonNull View view) {
        int i10 = m1.bottom_info_view;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) b.a(view, i10);
        if (linearLayoutCompat != null) {
            i10 = m1.jackpot_amount_text;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.jackpot_small_info_text_end;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    i10 = m1.jackpot_small_info_text_start;
                    TextView textView3 = (TextView) b.a(view, i10);
                    if (textView3 != null) {
                        i10 = m1.jackpot_timer_img;
                        ImageView imageView = (ImageView) b.a(view, i10);
                        if (imageView != null) {
                            i10 = m1.jackpot_top_image;
                            ImageView imageView2 = (ImageView) b.a(view, i10);
                            if (imageView2 != null) {
                                i10 = m1.jackpot_won_text;
                                TextView textView4 = (TextView) b.a(view, i10);
                                if (textView4 != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                    return new k3(constraintLayout, linearLayoutCompat, textView, textView2, textView3, imageView, imageView2, textView4, constraintLayout);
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
    public static k3 b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.must_go_jackpot_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
