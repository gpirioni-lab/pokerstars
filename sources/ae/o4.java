package ae;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j3.a;

public final class o4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f19982a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19983b;

    private o4(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f19982a = textView;
        this.f19983b = textView2;
    }

    @NonNull
    public static o4 a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new o4(textView, textView);
        }
        throw new NullPointerException("rootView");
    }
}
