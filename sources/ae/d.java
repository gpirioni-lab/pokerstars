package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class d implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19329a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f19330b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19331c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f19332d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NestedScrollView f19333e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19334f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19335g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19336h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f19337i;

    private d(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f19329a = constraintLayout;
        this.f19330b = button;
        this.f19331c = imageView;
        this.f19332d = constraintLayout2;
        this.f19333e = nestedScrollView;
        this.f19334f = textView;
        this.f19335g = textView2;
        this.f19336h = textView3;
        this.f19337i = textView4;
    }

    @NonNull
    public static d a(@NonNull View view) {
        int i10 = m1.btnContinue;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            i10 = m1.ivBanner;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = m1.nsvBonusTerms;
                NestedScrollView nestedScrollView = (NestedScrollView) b.a(view, i10);
                if (nestedScrollView != null) {
                    i10 = m1.tvBonusInfo;
                    TextView textView = (TextView) b.a(view, i10);
                    if (textView != null) {
                        i10 = m1.tvBonusName;
                        TextView textView2 = (TextView) b.a(view, i10);
                        if (textView2 != null) {
                            i10 = m1.tvBonusTerms;
                            TextView textView3 = (TextView) b.a(view, i10);
                            if (textView3 != null) {
                                i10 = m1.tvBonusTermsTitle;
                                TextView textView4 = (TextView) b.a(view, i10);
                                if (textView4 != null) {
                                    return new d(constraintLayout, button, imageView, constraintLayout, nestedScrollView, textView, textView2, textView3, textView4);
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
    public static d c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.bonus_summary_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19329a;
    }
}
