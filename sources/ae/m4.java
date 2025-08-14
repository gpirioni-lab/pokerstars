package ae;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j3.a;
import j3.b;
import ld.m1;

public final class m4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19869a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f19870b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19871c;

    private m4(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView) {
        this.f19869a = relativeLayout;
        this.f19870b = relativeLayout2;
        this.f19871c = textView;
    }

    @NonNull
    public static m4 a(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i10 = m1.Eg;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            return new m4(relativeLayout, relativeLayout, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
