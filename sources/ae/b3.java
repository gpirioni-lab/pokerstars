package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j3.a;
import j3.b;
import ld.m1;

public final class b3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19276a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f19277b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RelativeLayout f19278c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19279d;

    private b3(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView) {
        this.f19276a = relativeLayout;
        this.f19277b = imageView;
        this.f19278c = relativeLayout2;
        this.f19279d = textView;
    }

    @NonNull
    public static b3 a(@NonNull View view) {
        int i10 = m1.backgroundView;
        ImageView imageView = (ImageView) b.a(view, i10);
        if (imageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            int i11 = m1.Eg;
            TextView textView = (TextView) b.a(view, i11);
            if (textView != null) {
                return new b3(relativeLayout, imageView, relativeLayout, textView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
