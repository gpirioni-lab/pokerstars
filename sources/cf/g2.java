package cf;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import ld.m1;
import org.jetbrains.annotations.NotNull;

public final class g2 extends s {
    public g2(@NotNull View view) {
        super(view);
    }

    public void u(Fragment fragment) {
        String d10;
        TextView textView = (TextView) this.itemView.findViewById(m1.Eg);
        if (textView != null && (d10 = p().d()) != null) {
            if (!(!r.E(d10))) {
                d10 = null;
            }
            if (d10 != null) {
                textView.setVisibility(0);
                textView.setText(d10);
            }
        }
    }
}
