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
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class y1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20345a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f20346b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f20347c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f20348d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f20349e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextInputEditText f20350f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextInputLayout f20351g;

    private y1(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull Button button, @NonNull ConstraintLayout constraintLayout2, @NonNull TextInputEditText textInputEditText, @NonNull TextInputLayout textInputLayout) {
        this.f20345a = constraintLayout;
        this.f20346b = textView;
        this.f20347c = imageView;
        this.f20348d = button;
        this.f20349e = constraintLayout2;
        this.f20350f = textInputEditText;
        this.f20351g = textInputLayout;
    }

    @NonNull
    public static y1 a(@NonNull View view) {
        int i10 = m1.descLabel;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.loginBadges;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                i10 = m1.loginButton;
                Button button = (Button) b.a(view, i10);
                if (button != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = m1.pinText;
                    TextInputEditText textInputEditText = (TextInputEditText) b.a(view, i10);
                    if (textInputEditText != null) {
                        i10 = m1.stars_rsa_pin_layout;
                        TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i10);
                        if (textInputLayout != null) {
                            return new y1(constraintLayout, textView, imageView, button, constraintLayout, textInputEditText, textInputLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_rsa, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20345a;
    }
}
