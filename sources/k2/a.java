package k2;

import androidx.fragment.app.Fragment;
import org.jetbrains.annotations.NotNull;

public final class a extends n {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f11828b;

    public a(@NotNull Fragment fragment, @NotNull String str) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str);
        this.f11828b = str;
    }
}
