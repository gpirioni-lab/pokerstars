package k2;

import androidx.fragment.app.Fragment;
import org.jetbrains.annotations.NotNull;

public final class p extends n {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Fragment f11846b;

    /* renamed from: c  reason: collision with root package name */
    private final int f11847c;

    public p(@NotNull Fragment fragment, @NotNull Fragment fragment2, int i10) {
        super(fragment, "Attempting to nest fragment " + fragment + " within the view of parent fragment " + fragment2 + " via container with ID " + i10 + " without using parent's childFragmentManager");
        this.f11846b = fragment2;
        this.f11847c = i10;
    }
}
