package l8;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import l9.d;
import m9.a;
import y7.q;
import y7.t;

public class t0 extends d {

    /* renamed from: o  reason: collision with root package name */
    private View f18690o;

    public t0(View view) {
        super(view);
        this.f18690o = view.findViewById(t.lpui_conversation_separator_line);
        T();
    }

    public void Q() {
        C(this.f26483d.getText().toString());
    }

    public void T() {
        TextView textView = this.f26483d;
        int i10 = q.conversation_separator_text_color;
        a.d(textView, i10);
        a.a(this.f18690o, i10);
    }

    public void U(boolean z10, boolean z11) {
        if (!z10 || !z11) {
            if (z10) {
                this.f26483d.setVisibility(8);
            }
            if (z11) {
                this.f18690o.setVisibility(8);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        this.itemView.setVisibility(8);
        layoutParams.height = 0;
        layoutParams.width = 0;
        this.itemView.setLayoutParams(layoutParams);
        this.f26483d.setVisibility(8);
        this.f18690o.setVisibility(8);
    }
}
