package cf;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import ld.m1;
import org.jetbrains.annotations.NotNull;

public final class f8 extends s {

    /* renamed from: e  reason: collision with root package name */
    private final TextView f29598e;

    public f8(@NotNull View view) {
        super(view);
        this.f29598e = (TextView) view.findViewById(m1.wizardScreenTitle);
    }

    public void u(Fragment fragment) {
        String d10 = p().d();
        if (d10 != null) {
            TextView textView = this.f29598e;
            if (textView != null) {
                textView.setText(d10);
            }
            TextView textView2 = this.f29598e;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
    }
}
