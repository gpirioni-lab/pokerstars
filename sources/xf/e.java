package xf;

import android.widget.TextView;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;

public final class e implements Runnable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<TextView> f40798a;

    public e(@NotNull TextView textView) {
        this.f40798a = new WeakReference<>(textView);
    }

    public void run() {
        TextView textView = this.f40798a.get();
        if (textView != null) {
            boolean z10 = false;
            textView.setText(d.i(false));
            if (textView.getText().length() > 0) {
                z10 = true;
            }
            if (z10) {
                d.g().postDelayed(this, 1000);
            }
        }
    }
}
