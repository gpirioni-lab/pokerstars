package ae;

import android.view.View;
import androidx.annotation.NonNull;
import j3.a;

public final class e implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f19389a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f19390b;

    private e(@NonNull View view, @NonNull View view2) {
        this.f19389a = view;
        this.f19390b = view2;
    }

    @NonNull
    public static e a(@NonNull View view) {
        if (view != null) {
            return new e(view, view);
        }
        throw new NullPointerException("rootView");
    }
}
