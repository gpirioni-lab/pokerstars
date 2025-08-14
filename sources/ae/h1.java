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
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class h1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19599a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19600b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19601c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19602d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f19603e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f19604f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final o3 f19605g;

    private h1(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull Button button, @NonNull ConstraintLayout constraintLayout2, @NonNull o3 o3Var) {
        this.f19599a = constraintLayout;
        this.f19600b = textView;
        this.f19601c = textView2;
        this.f19602d = imageView;
        this.f19603e = button;
        this.f19604f = constraintLayout2;
        this.f19605g = o3Var;
    }

    @NonNull
    public static h1 a(@NonNull View view) {
        int i10 = m1.descLabel;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.forgotPinButton;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                i10 = m1.loginBadges;
                ImageView imageView = (ImageView) b.a(view, i10);
                if (imageView != null) {
                    i10 = m1.loginButton;
                    Button button = (Button) b.a(view, i10);
                    if (button != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = m1.stars_pin_digits_layout;
                        View a10 = b.a(view, i10);
                        if (a10 != null) {
                            return new h1(constraintLayout, textView, textView2, imageView, button, constraintLayout, o3.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_login_pin, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19599a;
    }
}
