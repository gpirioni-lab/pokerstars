package k2;

import androidx.fragment.app.Fragment;
import org.jetbrains.annotations.NotNull;

public final class k extends m {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Fragment f11841b;

    /* renamed from: c  reason: collision with root package name */
    private final int f11842c;

    public k(@NotNull Fragment fragment, @NotNull Fragment fragment2, int i10) {
        super(fragment, "Attempting to set target fragment " + fragment2 + " with request code " + i10 + " for fragment " + fragment);
        this.f11841b = fragment2;
        this.f11842c = i10;
    }
}
