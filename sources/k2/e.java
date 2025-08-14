package k2;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import org.jetbrains.annotations.NotNull;

public final class e extends n {

    /* renamed from: b  reason: collision with root package name */
    private final ViewGroup f11840b;

    public e(@NotNull Fragment fragment, ViewGroup viewGroup) {
        super(fragment, "Attempting to use <fragment> tag to add fragment " + fragment + " to container " + viewGroup);
        this.f11840b = viewGroup;
    }
}
