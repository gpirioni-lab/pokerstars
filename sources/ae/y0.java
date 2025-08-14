package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class y0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20337a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f20338b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f20339c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f20340d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final AppCompatImageView f20341e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f20342f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f20343g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f20344h;

    private y0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull AppCompatImageView appCompatImageView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView2) {
        this.f20337a = constraintLayout;
        this.f20338b = textView;
        this.f20339c = linearLayout;
        this.f20340d = constraintLayout2;
        this.f20341e = appCompatImageView;
        this.f20342f = imageView;
        this.f20343g = imageView2;
        this.f20344h = textView2;
    }

    @NonNull
    public static y0 a(@NonNull View view) {
        int i10 = m1.disclaimer;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.disclaimerLayout;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
            if (linearLayout != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = m1.iconView;
                AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view, i10);
                if (appCompatImageView != null) {
                    i10 = m1.loginBadges;
                    ImageView imageView = (ImageView) b.a(view, i10);
                    if (imageView != null) {
                        i10 = m1.rgIcon;
                        ImageView imageView2 = (ImageView) b.a(view, i10);
                        if (imageView2 != null) {
                            i10 = m1.statusView;
                            TextView textView2 = (TextView) b.a(view, i10);
                            if (textView2 != null) {
                                return new y0(constraintLayout, textView, linearLayout, constraintLayout, appCompatImageView, imageView, imageView2, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_fingerprint_authentication, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20337a;
    }
}
