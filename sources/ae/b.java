package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import ld.m1;

public final class b implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19227a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f19228b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19229c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19230d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f19231e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f19232f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19233g;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView) {
        this.f19227a = constraintLayout;
        this.f19228b = imageView;
        this.f19229c = imageView2;
        this.f19230d = imageView3;
        this.f19231e = imageView4;
        this.f19232f = constraintLayout2;
        this.f19233g = textView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = m1.back;
        ImageView imageView = (ImageView) j3.b.a(view, i10);
        if (imageView != null) {
            i10 = m1.backgroundView;
            ImageView imageView2 = (ImageView) j3.b.a(view, i10);
            if (imageView2 != null) {
                i10 = m1.f26671f6;
                ImageView imageView3 = (ImageView) j3.b.a(view, i10);
                if (imageView3 != null) {
                    i10 = m1.iconOverlay;
                    ImageView imageView4 = (ImageView) j3.b.a(view, i10);
                    if (imageView4 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = m1.Eg;
                        TextView textView = (TextView) j3.b.a(view, i10);
                        if (textView != null) {
                            return new b(constraintLayout, imageView, imageView2, imageView3, imageView4, constraintLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
