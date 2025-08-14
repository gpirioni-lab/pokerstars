package ae;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import j3.a;

public final class w3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f20299a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f20300b;

    private w3(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2) {
        this.f20299a = linearLayout;
        this.f20300b = linearLayout2;
    }

    @NonNull
    public static w3 a(@NonNull View view) {
        if (view != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            return new w3(linearLayout, linearLayout);
        }
        throw new NullPointerException("rootView");
    }
}
