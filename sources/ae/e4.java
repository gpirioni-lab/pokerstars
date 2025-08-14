package ae;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j3.a;

public final class e4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f19422a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19423b;

    private e4(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f19422a = textView;
        this.f19423b = textView2;
    }

    @NonNull
    public static e4 a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new e4(textView, textView);
        }
        throw new NullPointerException("rootView");
    }
}
