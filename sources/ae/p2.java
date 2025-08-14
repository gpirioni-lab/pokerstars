package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class p2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20020a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f20021b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f20022c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20023d;

    private p2(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView) {
        this.f20020a = constraintLayout;
        this.f20021b = imageView;
        this.f20022c = constraintLayout2;
        this.f20023d = textView;
    }

    @NonNull
    public static p2 a(@NonNull View view) {
        int i10 = m1.ivGender;
        ImageView imageView = (ImageView) b.a(view, i10);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i11 = m1.tvGender;
            TextView textView = (TextView) b.a(view, i11);
            if (textView != null) {
                return new p2(constraintLayout, imageView, constraintLayout, textView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p2 b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.gender_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
