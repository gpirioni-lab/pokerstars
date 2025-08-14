package nd;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import org.jetbrains.annotations.NotNull;

public abstract class y extends FragmentStateAdapter {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final Fragment f27459o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final String f27460p = "f";

    public y(@NotNull Fragment fragment) {
        super(fragment);
        this.f27459o = fragment;
    }

    public final Fragment Y(int i10) {
        Fragment fragment;
        if (getItemCount() > i10) {
            fragment = this.f27459o.getChildFragmentManager().n0(this.f27460p + getItemId(i10));
        } else {
            fragment = null;
        }
        if (fragment != null) {
            return fragment;
        }
        return null;
    }

    public abstract int getItemCount();
}
