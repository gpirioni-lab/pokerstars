package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class f1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f19454a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f19455b;

    private f1(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout) {
        this.f19454a = frameLayout;
        this.f19455b = linearLayout;
    }

    @NonNull
    public static f1 a(@NonNull View view) {
        int i10 = m1.bodyLayout;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
        if (linearLayout != null) {
            return new f1((FrameLayout) view, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_live_dealer, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public FrameLayout b() {
        return this.f19454a;
    }
}
