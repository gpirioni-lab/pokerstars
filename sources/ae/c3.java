package ae;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j3.a;
import j3.b;
import ld.m1;

public final class c3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f19319a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f19320b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19321c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageButton f19322d;

    private c3(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull ImageButton imageButton) {
        this.f19319a = linearLayout;
        this.f19320b = linearLayout2;
        this.f19321c = textView;
        this.f19322d = imageButton;
    }

    @NonNull
    public static c3 a(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = m1.navbar_icon_text;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.navbar_icon_view;
            ImageButton imageButton = (ImageButton) b.a(view, i10);
            if (imageButton != null) {
                return new c3(linearLayout, linearLayout, textView, imageButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
