package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class w implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20273a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f20274b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f20275c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20276d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f20277e;

    private w(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView) {
        this.f20273a = constraintLayout;
        this.f20274b = constraintLayout2;
        this.f20275c = textView;
        this.f20276d = textView2;
        this.f20277e = imageView;
    }

    @NonNull
    public static w a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = m1.prize;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.Eg;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                i10 = m1.trophy;
                ImageView imageView = (ImageView) b.a(view, i10);
                if (imageView != null) {
                    return new w(constraintLayout, constraintLayout, textView, textView2, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
