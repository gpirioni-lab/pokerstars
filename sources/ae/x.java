package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class x implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20301a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f20302b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f20303c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20304d;

    private x(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView) {
        this.f20301a = constraintLayout;
        this.f20302b = imageView;
        this.f20303c = constraintLayout2;
        this.f20304d = textView;
    }

    @NonNull
    public static x a(@NonNull View view) {
        int i10 = m1.check;
        ImageView imageView = (ImageView) b.a(view, i10);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i11 = m1.Eg;
            TextView textView = (TextView) b.a(view, i11);
            if (textView != null) {
                return new x(constraintLayout, imageView, constraintLayout, textView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
