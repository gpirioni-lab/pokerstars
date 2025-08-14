package ae;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import j3.a;

public final class x2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f20319a;

    private x2(@NonNull FrameLayout frameLayout) {
        this.f20319a = frameLayout;
    }

    @NonNull
    public static x2 a(@NonNull View view) {
        if (view != null) {
            return new x2((FrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public FrameLayout b() {
        return this.f20319a;
    }
}
