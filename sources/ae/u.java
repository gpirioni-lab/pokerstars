package ae;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.flexbox.FlexboxLayout;
import j3.a;

public final class u implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FlexboxLayout f20214a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FlexboxLayout f20215b;

    private u(@NonNull FlexboxLayout flexboxLayout, @NonNull FlexboxLayout flexboxLayout2) {
        this.f20214a = flexboxLayout;
        this.f20215b = flexboxLayout2;
    }

    @NonNull
    public static u a(@NonNull View view) {
        if (view != null) {
            FlexboxLayout flexboxLayout = (FlexboxLayout) view;
            return new u(flexboxLayout, flexboxLayout);
        }
        throw new NullPointerException("rootView");
    }
}
