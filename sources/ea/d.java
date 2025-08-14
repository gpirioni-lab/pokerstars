package ea;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import ca.a;
import ca.b;
import java.util.List;
import u9.g;
import u9.h;
import u9.j;
import x9.c;
import x9.e;

public class d extends b {

    /* renamed from: g  reason: collision with root package name */
    private View f25171g = null;

    /* renamed from: h  reason: collision with root package name */
    private ViewGroup f25172h;

    /* renamed from: i  reason: collision with root package name */
    private int f25173i;

    /* renamed from: j  reason: collision with root package name */
    private int f25174j;

    /* renamed from: k  reason: collision with root package name */
    private int f25175k;

    public d(Context context, ViewGroup viewGroup, a aVar, b bVar, int i10, int i11, e eVar, f fVar) {
        super(context, aVar, eVar, fVar);
        this.f25172h = viewGroup;
        this.f25169f = bVar;
        this.f25173i = context.getResources().getInteger(g.lp_quick_replies_button_text_limit);
        this.f25174j = i10;
        this.f25175k = i11;
    }

    public void a(c cVar) {
    }

    public void b(e eVar) {
    }

    public void c(y9.c cVar) {
    }

    public void d(x9.d dVar) {
    }

    public void e(y9.a aVar) {
    }

    public void f(y9.d dVar) {
    }

    public void g(x9.a aVar) {
        Button button = (Button) LayoutInflater.from(this.f25164a).inflate(h.lp_structured_content_bubble_quick_reply_button, this.f25172h, false);
        String q10 = aVar.q();
        if (q10.length() > this.f25173i) {
            q10 = q10.substring(0, this.f25173i - 3) + "...";
        }
        button.setText(q10);
        o(button, aVar.p(), true);
        m(aVar, button);
        aVar.f();
        button.setContentDescription(k(button, this.f25164a.getString(j.f28418c), "", aVar.q()));
        this.f25171g = button;
    }

    /* access modifiers changed from: protected */
    public void i(List<v9.a> list, w9.b bVar) {
        super.i(list, bVar);
        if (this.f25169f != null) {
            try {
                ba.a aVar = ba.a.f20422b;
                aVar.b("QuickRepliesViewBuilderVisitor: QUICK_REPLIES", "Button '" + ((x9.a) bVar).q() + "' was clicked");
            } catch (Exception e10) {
                ba.a aVar2 = ba.a.f20422b;
                aVar2.e("QuickRepliesViewBuilderVisitor: QUICK_REPLIES", "activateActions: QuickReplies element is not a button. Cannot log: " + e10);
            }
            this.f25169f.a();
        }
    }

    /* access modifiers changed from: protected */
    public String k(View view, String str, String str2, String str3) {
        String string = this.f25164a.getResources().getString(j.lpmessaging_ui_quick_replies_button_content_description);
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(this.f25174j);
        objArr[1] = Integer.valueOf(this.f25175k);
        if (str3 == null) {
            str3 = "";
        }
        objArr[2] = str3;
        String format = String.format(string, objArr);
        view.setContentDescription(format);
        this.f25165b.append(format);
        return this.f25165b.toString();
    }

    /* access modifiers changed from: protected */
    public void o(TextView textView, x9.b bVar, boolean z10) {
        super.o(textView, bVar, true);
        int dimension = (int) this.f25164a.getResources().getDimension(u9.d.lpui_quick_reply_button_border_width);
        boolean z11 = textView.getResources().getBoolean(u9.b.f28415b);
        GradientDrawable gradientDrawable = (GradientDrawable) textView.getBackground();
        gradientDrawable.mutate();
        if (!z11 || !textView.getResources().getBoolean(u9.b.darkMode_SC_QR_override_colors_from_LE)) {
            if (bVar.e() != null) {
                textView.setTextColor(bVar.e().intValue());
            } else {
                textView.setTextColor(textView.getResources().getColor(u9.c.quick_reply_button_text_color));
            }
            if (bVar.a() != null) {
                gradientDrawable.setColor(bVar.a().intValue());
            } else {
                gradientDrawable.setColor(textView.getResources().getColor(u9.c.quick_reply_button_background_color));
            }
            if (bVar.b() != null) {
                gradientDrawable.setStroke(dimension, bVar.b().intValue());
            } else {
                gradientDrawable.setStroke(dimension, textView.getResources().getColor(u9.c.quick_reply_button_stroke_color));
            }
            if (bVar.c() != null) {
                gradientDrawable.setCornerRadius((float) bVar.c().intValue());
            }
        } else {
            textView.setTextColor(textView.getResources().getColor(u9.c.quick_reply_button_text_color));
            gradientDrawable.setColor(textView.getResources().getColor(u9.c.quick_reply_button_background_color));
            gradientDrawable.setStroke(dimension, textView.getResources().getColor(u9.c.quick_reply_button_stroke_color));
        }
        textView.setBackground(gradientDrawable);
    }

    public View p() {
        return this.f25171g;
    }
}
