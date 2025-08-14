package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class j4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19718a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final SwitchCompat f19719b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19720c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19721d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f19722e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19723f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19724g;

    private j4(@NonNull ConstraintLayout constraintLayout, @NonNull SwitchCompat switchCompat, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f19718a = constraintLayout;
        this.f19719b = switchCompat;
        this.f19720c = imageView;
        this.f19721d = imageView2;
        this.f19722e = constraintLayout2;
        this.f19723f = textView;
        this.f19724g = textView2;
    }

    @NonNull
    public static j4 a(@NonNull View view) {
        int i10 = m1.cellSwitch;
        SwitchCompat switchCompat = (SwitchCompat) b.a(view, i10);
        if (switchCompat != null) {
            i10 = m1.iconLeft;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                i10 = m1.iconRight;
                ImageView imageView2 = (ImageView) b.a(view, i10);
                if (imageView2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = m1.subtitle;
                    TextView textView = (TextView) b.a(view, i10);
                    if (textView != null) {
                        i10 = m1.Eg;
                        TextView textView2 = (TextView) b.a(view, i10);
                        if (textView2 != null) {
                            return new j4(constraintLayout, switchCompat, imageView, imageView2, constraintLayout, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
