package l8;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.n0;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import gb.u3;
import k8.a;
import l9.e;
import m7.b;
import n8.d;
import p9.c;
import s9.i0;
import y7.q;
import y7.r;
import y7.s;
import y7.t;
import y7.y;

public class p extends e {

    /* renamed from: o  reason: collision with root package name */
    protected ImageView f18668o;

    /* renamed from: p  reason: collision with root package name */
    protected String f18669p;

    /* renamed from: q  reason: collision with root package name */
    protected a f18670q;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f18671r;

    public p(View view) {
        super(view);
        ImageView imageView = (ImageView) view.findViewById(t.lpui_agent_bubbleAvatar);
        this.f18668o = imageView;
        imageView.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
        h0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(View view) {
        a0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean Y(View view) {
        o();
        return Z();
    }

    private void f0(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f18668o.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
            this.f18668o.setColorFilter(androidx.core.content.a.getColor(this.itemView.getContext(), q.agent_avatar_icon_color), PorterDuff.Mode.MULTIPLY);
            return;
        }
        this.f18668o.setColorFilter((ColorFilter) null);
        this.f18668o.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
        i0.a(this.f18668o.getContext()).p(str).p().x(new r9.a()).k(this.f18668o);
    }

    public void Q() {
        String str;
        Context context = getContext();
        if (context != null) {
            String string = context.getResources().getString(y.lp_accessibility_agent);
            String W = W();
            String str2 = "";
            if (this.f18671r) {
                str = context.getResources().getString(y.lp_accessibility_link);
                TextView textView = this.f26483d;
                textView.setContentDescription(q() + ", " + str + ", " + W + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f26477n);
            } else {
                str = str2;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            if (!TextUtils.isEmpty(this.f18669p)) {
                str2 = this.f18669p;
            }
            sb2.append(str2);
            sb2.append(": ");
            sb2.append(this.f26483d.getText().toString());
            sb2.append(", ");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(W);
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(this.f26477n);
            C(sb2.toString());
        }
    }

    public void V() {
        m9.a.c(this.f26483d, q.agent_bubble_stroke_color, r.agent_bubble_stroke_width);
        m9.a.b(this.f26483d, q.agent_bubble_background_color);
        m9.a.d(this.f26483d, q.agent_bubble_message_text_color);
        m9.a.d(this.f26484e, q.agent_bubble_timestamp_text_color);
        m9.a.e(this.f26483d, q.agent_bubble_message_link_text_color);
    }

    /* access modifiers changed from: protected */
    public String W() {
        Context context = getContext();
        if (context != null && !u()) {
            return context.getResources().getString(y.lp_accessibility_received);
        }
        return "";
    }

    public boolean Z() {
        a aVar = this.f18670q;
        if (aVar == null) {
            return false;
        }
        return E(aVar.f(s(), this, (u3) null));
    }

    /* access modifiers changed from: protected */
    public void a0() {
        a aVar = this.f18670q;
        if (aVar != null && aVar.h()) {
            D(aVar.e(s(), this, (u3) null));
        }
    }

    public void b0(String str) {
        f0(str);
    }

    public void c0() {
        this.f18668o.setImageResource(s.lp_messaging_ui_brand_logo);
    }

    public void d0(String str) {
        this.f18669p = str;
    }

    public void e0(a aVar) {
        this.f18670q = aVar;
    }

    public void g0(String str, boolean z10) {
        float f10;
        int i10;
        this.f26483d.setAutoLinkMask(0);
        this.f26483d.setLinksClickable(z10);
        if (z10) {
            this.f26483d.setMovementMethod(new j8.a(this.f18670q));
            I(str);
            B();
            if (w(this.f26483d)) {
                n0.l(this.f26483d);
                this.f18671r = true;
                i10 = 1;
            } else {
                this.f18671r = false;
                i10 = 2;
            }
            this.f26483d.setImportantForAccessibility(i10);
        } else {
            I(str);
        }
        if (b.b(y7.p.is_enable_enlarge_emojis)) {
            int c10 = c.c(str);
            if (c10 == 1) {
                f10 = this.f26483d.getContext().getResources().getDimension(r.xxxxlarge_text_size);
            } else if (c10 != 2) {
                f10 = this.f26483d.getContext().getResources().getDimension(r.f18959g);
            } else {
                f10 = this.f26483d.getContext().getResources().getDimension(r.xxxlarge_text_size);
            }
            this.f26483d.setTextSize(0, (float) ((int) f10));
        }
    }

    /* access modifiers changed from: protected */
    public void h0() {
        if (this.f26483d != null) {
            G(new n(this));
            H(new o(this));
        }
    }

    public void m(Bundle bundle, d dVar) {
        super.m(bundle, dVar);
        String string = bundle.getString("EXTRA_AGENT_AVATAR", (String) null);
        if (string != null) {
            b0(string);
        }
    }

    public void y() {
        super.y();
        V();
    }
}
