package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class w0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20278a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final DatePicker f20279b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f20280c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f20281d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f20282e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f20283f;

    private w0(@NonNull ConstraintLayout constraintLayout, @NonNull DatePicker datePicker, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull Button button, @NonNull ConstraintLayout constraintLayout2) {
        this.f20278a = constraintLayout;
        this.f20279b = datePicker;
        this.f20280c = textView;
        this.f20281d = imageView;
        this.f20282e = button;
        this.f20283f = constraintLayout2;
    }

    @NonNull
    public static w0 a(@NonNull View view) {
        int i10 = m1.datePicker;
        DatePicker datePicker = (DatePicker) b.a(view, i10);
        if (datePicker != null) {
            i10 = m1.descLabel;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.loginBadges;
                ImageView imageView = (ImageView) b.a(view, i10);
                if (imageView != null) {
                    i10 = m1.loginButton;
                    Button button = (Button) b.a(view, i10);
                    if (button != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        return new w0(constraintLayout, datePicker, textView, imageView, button, constraintLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_date_of_birth, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20278a;
    }
}
