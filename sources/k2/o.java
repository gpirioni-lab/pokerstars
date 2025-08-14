package k2;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import org.jetbrains.annotations.NotNull;

public final class o extends n {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ViewGroup f11845b;

    public o(@NotNull Fragment fragment, @NotNull ViewGroup viewGroup) {
        super(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView");
        this.f11845b = viewGroup;
    }
}
