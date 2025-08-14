package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import j3.a;
import ld.o1;

public final class l implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f19793a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f19794b;

    private l(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2) {
        this.f19793a = linearLayout;
        this.f19794b = linearLayout2;
    }

    @NonNull
    public static l a(@NonNull View view) {
        if (view != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            return new l(linearLayout, linearLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.cell_game_casino_footer, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public LinearLayout b() {
        return this.f19793a;
    }
}
