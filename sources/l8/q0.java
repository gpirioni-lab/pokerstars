package l8;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ProgressBar;
import l9.d;
import u7.c;
import y7.s;
import y7.t;

public class q0 extends d {

    /* renamed from: o  reason: collision with root package name */
    private static final String f18682o = q0.class.getSimpleName();

    public q0(View view) {
        super(view);
        ProgressBar progressBar = (ProgressBar) view.findViewById(t.progressBar);
        try {
            Drawable drawable = view.getResources().getDrawable(s.lp_progress_bar_image);
            c.f17176a.a(f18682o, "AmsLoadMoreViewHolder: lp_progress_bar_image provided by host app. Replacing...");
            progressBar.setIndeterminateDrawable(drawable);
        } catch (Resources.NotFoundException unused) {
        }
        T();
    }

    public void Q() {
        C(this.f26483d.getText().toString());
    }

    public void T() {
    }
}
