package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class j3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19712a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19713b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19714c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19715d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f19716e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19717f;

    private j3(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView3) {
        this.f19712a = constraintLayout;
        this.f19713b = textView;
        this.f19714c = textView2;
        this.f19715d = imageView;
        this.f19716e = constraintLayout2;
        this.f19717f = textView3;
    }

    @NonNull
    public static j3 a(@NonNull View view) {
        int i10 = m1.f26674p3;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.P3;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                i10 = m1.f26671f6;
                ImageView imageView = (ImageView) b.a(view, i10);
                if (imageView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = m1.Eg;
                    TextView textView3 = (TextView) b.a(view, i10);
                    if (textView3 != null) {
                        return new j3(constraintLayout, textView, textView2, imageView, constraintLayout, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
