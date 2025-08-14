package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import j3.a;
import ld.o1;

public final class m0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f19843a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f19844b;

    private m0(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.f19843a = frameLayout;
        this.f19844b = frameLayout2;
    }

    @NonNull
    public static m0 a(@NonNull View view) {
        if (view != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            return new m0(frameLayout, frameLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static m0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_casino_filter, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public FrameLayout b() {
        return this.f19843a;
    }
}
