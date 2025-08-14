package ae;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import j3.a;

public final class q3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f20108a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f20109b;

    private q3(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2) {
        this.f20108a = linearLayout;
        this.f20109b = linearLayout2;
    }

    @NonNull
    public static q3 a(@NonNull View view) {
        if (view != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            return new q3(linearLayout, linearLayout);
        }
        throw new NullPointerException("rootView");
    }
}
