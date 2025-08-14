package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class n3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19911a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19912b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19913c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19914d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f19915e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19916f;

    private n3(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView3) {
        this.f19911a = constraintLayout;
        this.f19912b = textView;
        this.f19913c = textView2;
        this.f19914d = imageView;
        this.f19915e = constraintLayout2;
        this.f19916f = textView3;
    }

    @NonNull
    public static n3 a(@NonNull View view) {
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
                        return new n3(constraintLayout, textView, textView2, imageView, constraintLayout, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
