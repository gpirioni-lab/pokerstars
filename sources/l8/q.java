package l8;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.n0;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import k8.a;
import l9.e;
import y7.r;
import y7.s;
import y7.t;
import y7.y;

public class q extends e {

    /* renamed from: o  reason: collision with root package name */
    private ImageView f18680o;

    /* renamed from: p  reason: collision with root package name */
    protected a f18681p;

    public q(View view, a aVar) {
        super(view);
        this.f18681p = aVar;
        this.f18680o = (ImageView) view.findViewById(t.lpui_brand_bubbleAvatar);
        T();
    }

    public void Q() {
        Context context = getContext();
        if (context != null) {
            String string = context.getResources().getString(y.lp_accessibility_agent);
            String string2 = context.getResources().getString(y.lp_accessibility_received);
            C(string + ": " + this.f26483d.getText().toString() + ", " + string2 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f26477n);
        }
    }

    public void T() {
        m9.a.c(this.f26483d, y7.q.brand_bubble_stroke_color, r.brand_bubble_stroke_width);
        m9.a.b(this.f26483d, y7.q.brand_bubble_background_color);
        m9.a.d(this.f26483d, y7.q.brand_bubble_message_text_color);
        m9.a.d(this.f26484e, y7.q.brand_bubble_timestamp_text_color);
        m9.a.e(this.f26483d, y7.q.brand_bubble_message_link_text_color);
        this.f18680o.setImageResource(s.lp_messaging_ui_brand_logo);
    }

    public void U(String str, boolean z10) {
        this.f26483d.setLinksClickable(z10);
        if (z10) {
            this.f26483d.setMovementMethod(new j8.a(this.f18681p));
            I(str);
            if (w(this.f26483d)) {
                n0.l(this.f26483d);
                return;
            }
            return;
        }
        I(str);
    }
}
