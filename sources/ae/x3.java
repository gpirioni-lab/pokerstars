package ae;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import j3.a;
import j3.b;
import ld.m1;

public final class x3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ScrollView f20320a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f20321b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ScrollView f20322c;

    private x3(@NonNull ScrollView scrollView, @NonNull LinearLayout linearLayout, @NonNull ScrollView scrollView2) {
        this.f20320a = scrollView;
        this.f20321b = linearLayout;
        this.f20322c = scrollView2;
    }

    @NonNull
    public static x3 a(@NonNull View view) {
        int i10 = m1.linearLayout;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
        if (linearLayout != null) {
            ScrollView scrollView = (ScrollView) view;
            return new x3(scrollView, linearLayout, scrollView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
