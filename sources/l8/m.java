package l8;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.res.h;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.plaid.internal.f;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.squareup.picasso.e;
import gb.u3;
import org.json.JSONException;
import org.json.JSONObject;
import s9.i0;
import s9.l0;
import s9.r0;
import s9.x;
import u7.c;
import y7.p;
import y7.q;
import y7.r;
import y7.s;
import y7.t;
import y7.y;

public class m extends p {
    private LinearLayout A;
    private boolean B = true;
    private x C = new b(this, (a) null);
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public ImageView f18648s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public TextView f18649t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public TextView f18650u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public TextView f18651v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public String f18652w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public String f18653x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public String f18654y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public ProgressBar f18655z;

    class a implements e {
        a() {
        }

        public void onError(Exception exc) {
            m.this.f18648s.setVisibility(8);
        }

        public void onSuccess() {
            m.this.f18648s.setVisibility(0);
        }
    }

    public m(View view, k8.a aVar) {
        super(view);
        this.f18648s = (ImageView) view.findViewById(t.lpui_message_image);
        this.f18655z = (ProgressBar) view.findViewById(t.lpui_message_progress_bar_general);
        this.f18649t = (TextView) view.findViewById(t.lpui_message_description);
        this.f18650u = (TextView) view.findViewById(t.lpui_title_message);
        this.A = (LinearLayout) view.findViewById(t.lpui_image_message_view);
        this.f18651v = (TextView) view.findViewById(t.lpui_message_site_name);
        this.f18655z.setVisibility(0);
        this.f18670q = aVar;
        this.A.setOnClickListener(new h(this));
        this.A.setOnLongClickListener(new i(this));
        G(new j(this));
        this.B = m7.b.b(p.link_preview_enable_feature);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean A0(View view) {
        return Z();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(View view) {
        a0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0() {
        String a10 = p9.b.a(this.f18654y, this.f18652w);
        this.f18652w = a10;
        if (!a10.isEmpty()) {
            i0.a(this.f18648s.getContext()).p(this.f18652w).t(f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_SEARCH_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_SEARCH_VALUE).q().a().l(this.f18648s, new a());
        }
    }

    private void D0() {
        if (this.f18670q.h()) {
            D(this.f18670q.e(s(), this, (u3) null));
            return;
        }
        String str = this.f18654y;
        if (str != null) {
            this.f18670q.b().s(str, false, p());
        }
    }

    private void E0() {
        if (!this.B) {
            this.f18655z.setVisibility(8);
            this.A.setVisibility(8);
            this.f26483d.setBackground(h.f(this.A.getResources(), s.lpinfra_ui_chat_bubble_start, (Resources.Theme) null));
        }
    }

    /* access modifiers changed from: private */
    public void F0(String str) {
        super.g0(str, true);
        this.f18655z.setVisibility(8);
        this.A.setVisibility(8);
        this.f26483d.setBackground(h.f(this.A.getResources(), s.lpinfra_ui_chat_bubble_start, (Resources.Theme) null));
    }

    private void G0(l0 l0Var) {
        int i10;
        int i11;
        int i12;
        this.f18650u.setText(Html.fromHtml(l0Var.f()));
        TextView textView = this.f18650u;
        if (textView.getText().length() > 0) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        textView.setVisibility(i10);
        if (this.B) {
            this.f18649t.setText(Html.fromHtml(l0Var.a()));
            TextView textView2 = this.f18649t;
            if (textView2.getText().length() > 0) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView2.setVisibility(i11);
            this.f18651v.setText(Html.fromHtml(l0Var.e()));
            TextView textView3 = this.f18651v;
            if (textView3.getText().length() > 0) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            textView3.setVisibility(i12);
            this.A.setVisibility(0);
            ProgressBar progressBar = this.f18655z;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            this.f18654y = l0Var.g();
            String d10 = l0Var.d();
            this.f18652w = d10;
            if (!d10.isEmpty()) {
                J0();
            } else {
                z0();
            }
        }
    }

    private void H0(String str) {
        r0 r0Var = new r0();
        b bVar = new b(this, (a) null);
        this.C = bVar;
        bVar.e(str);
        r0Var.j(this.C, str);
    }

    private void I0(String str) throws JSONException {
        int i10;
        int i11;
        JSONObject jSONObject = new JSONObject(str).getJSONObject("message_with_url");
        String string = jSONObject.getString("title");
        String string2 = jSONObject.getString(OTUXParamsKeys.OT_UX_DESCRIPTION);
        this.f18652w = jSONObject.getString("image_url");
        this.f18654y = jSONObject.getString("original_url_to_parse");
        this.f18653x = jSONObject.getString("original_message");
        String string3 = jSONObject.getString("site_name_url_to_parse");
        ProgressBar progressBar = this.f18655z;
        int i12 = 8;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        if (!this.f18652w.isEmpty()) {
            J0();
        } else {
            z0();
        }
        this.f18649t.setText(Html.fromHtml(string2));
        TextView textView = this.f18649t;
        if (textView.getText().length() > 0) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        textView.setVisibility(i10);
        this.f18650u.setText(Html.fromHtml(string));
        TextView textView2 = this.f18650u;
        if (textView2.getText().length() > 0) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView2.setVisibility(i11);
        this.f18651v.setText(Html.fromHtml(string3));
        TextView textView3 = this.f18651v;
        if (textView3.getText().length() > 0) {
            i12 = 0;
        }
        textView3.setVisibility(i12);
        K0();
    }

    /* access modifiers changed from: private */
    public void J0() {
        if (this.f18652w.isEmpty()) {
            this.f18648s.post(new k(this));
        } else {
            this.f18648s.post(new l(this));
        }
    }

    private void K0() {
        super.g0(this.f18653x, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        D0();
    }

    /* access modifiers changed from: private */
    public void z0() {
        this.f18648s.setVisibility(8);
        this.f18648s.setImageDrawable((Drawable) null);
        ProgressBar progressBar = this.f18655z;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    public void A() {
        int i10;
        int i11;
        super.A();
        x xVar = this.C;
        if (xVar != null) {
            ((b) xVar).d(true);
        }
        this.f18648s.setImageDrawable((Drawable) null);
        int i12 = 8;
        this.f18648s.setVisibility(8);
        this.f18655z.setVisibility(0);
        this.f26483d.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f26483d.setBackground(h.f(this.A.getResources(), s.lpinfra_ui_chat_url_bubble_top_start, (Resources.Theme) null));
        this.A.setVisibility(0);
        this.f18650u.setText("");
        TextView textView = this.f18650u;
        if (textView.getText().length() > 0) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        textView.setVisibility(i10);
        this.f18649t.setText("");
        TextView textView2 = this.f18649t;
        if (textView2.getText().length() > 0) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView2.setVisibility(i11);
        this.f18651v.setText("");
        TextView textView3 = this.f18651v;
        if (textView3.getText().length() > 0) {
            i12 = 0;
        }
        textView3.setVisibility(i12);
    }

    public void Q() {
        String str;
        Context context = getContext();
        if (context != null) {
            String string = context.getResources().getString(y.lp_accessibility_agent);
            String W = W();
            String string2 = context.getResources().getString(y.lp_accessibility_link);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            if (!TextUtils.isEmpty(this.f18669p)) {
                str = this.f18669p;
            } else {
                str = "";
            }
            sb2.append(str);
            sb2.append(": ");
            sb2.append(q());
            sb2.append(", ");
            sb2.append(string2);
            sb2.append(", ");
            sb2.append(W);
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(this.f26477n);
            C(sb2.toString());
            TextView textView = this.f26483d;
            textView.setContentDescription(q() + ", " + string2 + ", " + W + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f26477n);
        }
    }

    public void V() {
        m9.a.d(this.f18649t, q.agent_bubble_link_preview_description_text_color);
        m9.a.d(this.f18650u, q.agent_bubble_link_preview_title_text_color);
        m9.a.c(this.A, q.agent_bubble_link_preview_background_stroke_color, r.agent_bubble_link_preview_background_stroke_width);
        m9.a.b(this.A, q.agent_bubble_link_preview_background_color);
    }

    public void g0(String str, boolean z10) {
        if (!this.B) {
            E0();
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                I0(str);
            } catch (JSONException unused) {
                super.g0(str, true);
                l0 c10 = s9.y.b().c(r0.o(str));
                if (c10 == null) {
                    H0(str);
                } else if (c10.h()) {
                    G0(c10);
                } else {
                    F0(str);
                }
            } catch (Throwable unused2) {
                super.g0(str, true);
                H0(str);
            }
            this.f26483d.setVisibility(0);
            return;
        }
        this.f26483d.setVisibility(8);
    }

    private class b implements x {

        /* renamed from: a  reason: collision with root package name */
        boolean f18657a;

        /* renamed from: b  reason: collision with root package name */
        private String f18658b;

        private b() {
            this.f18657a = false;
        }

        private boolean f(l0 l0Var) {
            int i10;
            int i11;
            int i12;
            int i13;
            if (l0Var.e().isEmpty()) {
                i10 = -1;
            } else {
                i10 = 1;
            }
            if (l0Var.a().isEmpty()) {
                i11 = i10 - 1;
            } else {
                i11 = i10 + 1;
            }
            if (l0Var.f().isEmpty()) {
                i12 = i11 - 1;
            } else {
                i12 = i11 + 1;
            }
            if (l0Var.d().isEmpty()) {
                i13 = i12 - 1;
            } else {
                i13 = i12 + 1;
            }
            if (i13 >= 0) {
                return true;
            }
            return false;
        }

        public void a() {
        }

        public void b() {
        }

        public void c(l0 l0Var, boolean z10) {
            int i10;
            int i11;
            if (!this.f18657a) {
                if (z10 || l0Var.b().equals("")) {
                    c.f17176a.d("AmsAgentURLViewHolder", r7.a.ERR_0000010E, "Could not parse malformed JSON nor from history");
                    m.this.F0(this.f18658b);
                    return;
                }
                int i12 = 0;
                if (f(l0Var)) {
                    if (m.this.f18655z != null) {
                        m.this.f18655z.setVisibility(8);
                    }
                    String unused = m.this.f18652w = l0Var.d();
                    m.this.f18650u.setText(Html.fromHtml(l0Var.f()));
                    TextView t02 = m.this.f18650u;
                    if (m.this.f18650u.getText().length() > 0) {
                        i10 = 0;
                    } else {
                        i10 = 8;
                    }
                    t02.setVisibility(i10);
                    m.this.f18649t.setText(Html.fromHtml(l0Var.a()));
                    TextView u02 = m.this.f18649t;
                    if (m.this.f18649t.getText().length() > 0) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    u02.setVisibility(i11);
                    m.this.f18651v.setText(Html.fromHtml(l0Var.e()));
                    TextView v02 = m.this.f18651v;
                    if (m.this.f18651v.getText().length() <= 0) {
                        i12 = 8;
                    }
                    v02.setVisibility(i12);
                    m mVar = m.this;
                    String unused2 = mVar.f18653x = mVar.f18654y = l0Var.g();
                    if (m.this.f18652w.isEmpty()) {
                        m.this.z0();
                    } else {
                        m.this.J0();
                    }
                    s9.y.b().a(l0Var);
                    return;
                }
                c.f17176a.d("AmsAgentURLViewHolder", r7.a.ERR_0000010F, "not null but insufficient to parse");
                l0Var.p(false);
                s9.y.b().a(l0Var);
                m.this.F0(this.f18658b);
            }
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            this.f18657a = z10;
        }

        public void e(String str) {
            this.f18658b = str;
        }

        /* synthetic */ b(m mVar, a aVar) {
            this();
        }
    }
}
