package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class g4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19577a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f19578b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19579c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19580d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f19581e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f19582f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19583g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19584h;

    private g4(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f19577a = constraintLayout;
        this.f19578b = constraintLayout2;
        this.f19579c = imageView;
        this.f19580d = imageView2;
        this.f19581e = constraintLayout3;
        this.f19582f = constraintLayout4;
        this.f19583g = textView;
        this.f19584h = textView2;
    }

    @NonNull
    public static g4 a(@NonNull View view) {
        int i10 = m1.exchange_layout;
        ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
        if (constraintLayout != null) {
            i10 = m1.image_exchange;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                i10 = m1.image_sports;
                ImageView imageView2 = (ImageView) b.a(view, i10);
                if (imageView2 != null) {
                    i10 = m1.sportsbook_layout;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view, i10);
                    if (constraintLayout2 != null) {
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) view;
                        i10 = m1.text_exchange;
                        TextView textView = (TextView) b.a(view, i10);
                        if (textView != null) {
                            i10 = m1.text_sports;
                            TextView textView2 = (TextView) b.a(view, i10);
                            if (textView2 != null) {
                                return new g4(constraintLayout3, constraintLayout, imageView, imageView2, constraintLayout2, constraintLayout3, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
