package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class v3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f20270a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f20271b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f20272c;

    private v3(@NonNull View view, @Nullable ImageView imageView, @NonNull LinearLayout linearLayout) {
        this.f20270a = view;
        this.f20271b = imageView;
        this.f20272c = linearLayout;
    }

    @NonNull
    public static v3 a(@NonNull View view) {
        ImageView imageView = (ImageView) b.a(view, m1.background);
        int i10 = m1.widgetsLayout;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
        if (linearLayout != null) {
            return new v3(view, imageView, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v3 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.poker_pp_stats, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public View b() {
        return this.f20270a;
    }
}
