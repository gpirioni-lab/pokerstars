package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class m3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19864a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19865b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19866c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f19867d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19868e;

    private m3(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2) {
        this.f19864a = constraintLayout;
        this.f19865b = textView;
        this.f19866c = imageView;
        this.f19867d = constraintLayout2;
        this.f19868e = textView2;
    }

    @NonNull
    public static m3 a(@NonNull View view) {
        int i10 = m1.f26674p3;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.f26671f6;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = m1.Eg;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    return new m3(constraintLayout, textView, imageView, constraintLayout, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
