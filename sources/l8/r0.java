package l8;

import android.view.View;
import android.view.ViewGroup;
import l9.d;
import m9.a;
import y7.q;
import y7.t;

public class r0 extends d {

    /* renamed from: o  reason: collision with root package name */
    private View f18685o;

    public r0(View view) {
        super(view);
        this.f18685o = view.findViewById(t.lpui_dialog_separator_line);
        this.f26483d.setVisibility(8);
        T();
    }

    public void Q() {
    }

    public void T() {
        a.a(this.f18685o, q.conversation_separator_text_color);
    }

    public void U(boolean z10) {
        if (z10) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            layoutParams.height = 0;
            this.itemView.setLayoutParams(layoutParams);
            this.f18685o.setVisibility(8);
        }
    }
}
