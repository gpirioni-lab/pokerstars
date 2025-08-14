package l8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.plaid.internal.f;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.squareup.picasso.e;
import gb.u3;
import gb.z3;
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

public class c0 extends i0 {
    private LinearLayout A;
    /* access modifiers changed from: private */
    public TextView B;
    /* access modifiers changed from: private */
    public TextView C;
    /* access modifiers changed from: private */
    public TextView D;
    /* access modifiers changed from: private */
    public String E;
    /* access modifiers changed from: private */
    public ProgressBar F;
    /* access modifiers changed from: private */
    public String G;
    /* access modifiers changed from: private */
    public String H;
    private boolean I = true;
    private x K = new b(this, (a) null);
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public ImageView f18599z;

    class a implements e {
        a() {
        }

        public void onError(Exception exc) {
            c0.this.f18599z.setVisibility(8);
        }

        public void onSuccess() {
            c0.this.f18599z.setVisibility(0);
        }
    }

    public c0(View view, z3.c cVar, k8.a aVar) {
        super(view, cVar);
        this.f18599z = (ImageView) view.findViewById(t.lpui_message_image);
        this.F = (ProgressBar) view.findViewById(t.lpui_message_progress_bar_general);
        this.B = (TextView) view.findViewById(t.lpui_message_description);
        this.C = (TextView) view.findViewById(t.lpui_title_message);
        this.D = (TextView) view.findViewById(t.lpui_message_site_name);
        this.A = (LinearLayout) view.findViewById(t.lpui_image_message_view);
        this.F.setVisibility(0);
        this.f18632t = aVar;
        this.A.setOnClickListener(new x(this));
        this.A.setOnLongClickListener(new y(this));
        G(new z(this));
        this.I = m7.b.b(p.link_preview_enable_feature);
    }

    private void L0() {
        ConstraintLayout.b bVar = (ConstraintLayout.b) this.f26483d.getLayoutParams();
        bVar.T = -2;
        bVar.V = 0.75f;
        this.f26483d.setLayoutParams(bVar);
        this.f26483d.requestLayout();
    }

    /* access modifiers changed from: private */
    public void M0() {
        int i10;
        if (this.I) {
            i10 = 0;
        } else {
            i10 = -2;
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) this.f26483d.getLayoutParams();
        bVar.T = i10;
        bVar.V = 0.75f;
        this.f26483d.setLayoutParams(bVar);
        this.f26483d.requestLayout();
    }

    /* access modifiers changed from: private */
    public void N0() {
        int i10;
        if (this.I) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        this.A.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public void O0() {
        this.f18599z.setVisibility(8);
        this.f18599z.setImageDrawable((Drawable) null);
        ProgressBar progressBar = this.F;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean P0(View view) {
        return j0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q0(View view) {
        k0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R0() {
        String a10 = p9.b.a(this.H, this.E);
        this.E = a10;
        if (!a10.isEmpty()) {
            i0.a(this.f18599z.getContext()).p(this.E).f(s.lp_messaging_ui_icon_image_broken).t(f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_SEARCH_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_SEARCH_VALUE).q().a().l(this.f18599z, new a());
        }
    }

    private void T0() {
        if (!this.I) {
            this.A.setVisibility(8);
            this.f26483d.setBackgroundResource(s.lpmessaging_ui_consumer_bubble_background);
            this.f26483d.invalidate();
        }
    }

    /* access modifiers changed from: private */
    public void U0(String str) {
        super.n0(str, true);
        this.F.setVisibility(8);
        this.A.setVisibility(8);
        this.f26483d.setBackgroundResource(s.lpmessaging_ui_consumer_bubble_background);
        this.f26483d.invalidate();
    }

    private void V0(l0 l0Var) {
        int i10;
        int i11;
        int i12;
        if (Z0(l0Var)) {
            this.C.setText(Html.fromHtml(l0Var.f()));
            TextView textView = this.C;
            if (textView.getText().length() > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            textView.setVisibility(i10);
            if (this.I) {
                this.B.setText(Html.fromHtml(l0Var.a()));
                TextView textView2 = this.B;
                if (textView2.getText().length() > 0) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                textView2.setVisibility(i11);
                this.D.setText(Html.fromHtml(l0Var.e()));
                TextView textView3 = this.D;
                if (textView3.getText().length() > 0) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                textView3.setVisibility(i12);
                this.A.setVisibility(0);
                ProgressBar progressBar = this.F;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                this.H = l0Var.g();
                String d10 = l0Var.d();
                this.E = d10;
                if (!d10.isEmpty()) {
                    Y0();
                } else {
                    O0();
                }
                M0();
                this.A.setVisibility(0);
            }
        }
    }

    private void W0(String str) {
        r0 r0Var = new r0();
        b bVar = new b(this, (a) null);
        this.K = bVar;
        bVar.e(str);
        r0Var.j(this.K, str);
    }

    private void X0(String str) throws JSONException {
        int i10;
        int i11;
        JSONObject jSONObject = new JSONObject(str).getJSONObject("message_with_url");
        String string = jSONObject.getString("title");
        String string2 = jSONObject.getString(OTUXParamsKeys.OT_UX_DESCRIPTION);
        this.E = jSONObject.getString("image_url");
        this.G = jSONObject.getString("original_message");
        this.H = jSONObject.getString("original_url_to_parse");
        String string3 = jSONObject.getString("site_name_url_to_parse");
        ProgressBar progressBar = this.F;
        int i12 = 8;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        if (!this.E.isEmpty()) {
            Y0();
        } else {
            O0();
        }
        this.B.setText(Html.fromHtml(string2));
        TextView textView = this.B;
        if (textView.getText().length() > 0) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        textView.setVisibility(i10);
        this.C.setText(Html.fromHtml(string));
        TextView textView2 = this.C;
        if (textView2.getText().length() > 0) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView2.setVisibility(i11);
        this.D.setText(Html.fromHtml(string3));
        TextView textView3 = this.D;
        if (textView3.getText().length() > 0) {
            i12 = 0;
        }
        textView3.setVisibility(i12);
        if (this.I) {
            this.A.setVisibility(0);
        }
        M0();
        N0();
        super.n0(this.G, true);
    }

    /* access modifiers changed from: private */
    public void Y0() {
        Handler handler = new Handler();
        if (this.E.isEmpty()) {
            handler.post(new a0(this));
        } else {
            this.f18599z.post(new b0(this));
        }
    }

    /* access modifiers changed from: private */
    public boolean Z0(l0 l0Var) {
        int i10;
        int i11;
        int i12;
        int i13;
        c.f17176a.a("AmsConsumerURLViewHolder", "validateSufficientConditionsToDisplayPreview");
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

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        S0();
    }

    public void A() {
        int i10;
        int i11;
        super.A();
        x xVar = this.K;
        if (xVar != null) {
            ((b) xVar).d(true);
        }
        L0();
        this.f26483d.setBackgroundResource(s.lpmessaging_ui_consumer_url_bubble_button_background);
        this.f18599z.setImageDrawable((Drawable) null);
        int i12 = 8;
        this.f18599z.setVisibility(8);
        this.F.setVisibility(0);
        this.A.setVisibility(0);
        this.C.setText("");
        TextView textView = this.C;
        if (textView.getText().length() > 0) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        textView.setVisibility(i10);
        this.B.setText("");
        TextView textView2 = this.B;
        if (textView2.getText().length() > 0) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView2.setVisibility(i11);
        this.D.setText("");
        TextView textView3 = this.D;
        if (textView3.getText().length() > 0) {
            i12 = 0;
        }
        textView3.setVisibility(i12);
    }

    public void Q() {
        Context context = getContext();
        if (context != null) {
            String string = context.getResources().getString(y.lp_accessibility_you);
            String string2 = context.getResources().getString(y.lp_accessibility_link);
            C(string + ": " + q() + ", " + string2 + ", " + this.f26477n + ", " + d0());
            TextView textView = this.f26483d;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(q());
            sb2.append(", ");
            sb2.append(string2);
            sb2.append(", ");
            sb2.append(this.f26477n);
            textView.setContentDescription(sb2.toString());
            this.f18629q.setContentDescription(context.getResources().getString(y.lp_accessibility_resend) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + string2);
        }
    }

    public void S0() {
        if (this.f18632t.h()) {
            D(this.f18632t.e(s(), this, (u3) null));
            return;
        }
        String str = this.H;
        if (str != null) {
            this.f18632t.b().s(str, false, p());
        }
    }

    public void Y() {
        m9.a.d(this.B, q.consumer_bubble_link_preview_description_text_color);
        m9.a.e(this.f26483d, q.consumer_bubble_message_link_text_color);
        m9.a.d(this.C, q.consumer_bubble_link_preview_title_text_color);
        m9.a.c(this.A, q.consumer_bubble_link_preview_background_stroke_color, r.consumer_bubble_link_preview_background_stroke_width);
        m9.a.b(this.A, q.consumer_bubble_link_preview_background_color);
    }

    public void n0(String str, boolean z10) {
        if (!this.I) {
            T0();
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                X0(str);
            } catch (JSONException unused) {
                super.n0(str, z10);
                l0 c10 = s9.y.b().c(r0.o(str));
                if (c10 == null) {
                    W0(str);
                } else if (c10.h()) {
                    V0(c10);
                } else {
                    U0(str);
                }
            } catch (Throwable unused2) {
                super.n0(str, z10);
                W0(str);
            }
            this.f26483d.setVisibility(0);
            return;
        }
        this.f26483d.setVisibility(8);
    }

    private class b implements x {

        /* renamed from: a  reason: collision with root package name */
        boolean f18601a;

        /* renamed from: b  reason: collision with root package name */
        private String f18602b;

        private b() {
            this.f18601a = false;
        }

        public void a() {
        }

        public void b() {
        }

        public void c(l0 l0Var, boolean z10) {
            int i10;
            int i11;
            if (!this.f18601a) {
                if (z10 || l0Var.b().equals("")) {
                    c.f17176a.d("AmsConsumerURLViewHolder", r7.a.ERR_00000110, "Could not parse malformed JSON nor from history");
                    c0.this.U0(this.f18602b);
                    return;
                }
                int i12 = 0;
                if (c0.this.Z0(l0Var)) {
                    if (c0.this.F != null) {
                        c0.this.F.setVisibility(8);
                    }
                    String unused = c0.this.E = l0Var.d();
                    c0.this.C.setText(Html.fromHtml(l0Var.f()));
                    TextView G0 = c0.this.C;
                    if (c0.this.C.getText().length() > 0) {
                        i10 = 0;
                    } else {
                        i10 = 8;
                    }
                    G0.setVisibility(i10);
                    c0.this.B.setText(Html.fromHtml(l0Var.a()));
                    TextView H0 = c0.this.B;
                    if (c0.this.B.getText().length() > 0) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    H0.setVisibility(i11);
                    c0.this.D.setText(Html.fromHtml(l0Var.e()));
                    TextView I0 = c0.this.D;
                    if (c0.this.D.getText().length() <= 0) {
                        i12 = 8;
                    }
                    I0.setVisibility(i12);
                    c0 c0Var = c0.this;
                    String unused2 = c0Var.G = c0Var.H = l0Var.g();
                    if (c0.this.E.isEmpty()) {
                        c0.this.O0();
                    } else {
                        c0.this.Y0();
                    }
                    s9.y.b().a(l0Var);
                    c0.this.M0();
                    c0.this.N0();
                    return;
                }
                c.f17176a.d("AmsConsumerURLViewHolder", r7.a.ERR_00000111, "not null but insufficient to parse");
                l0Var.p(false);
                s9.y.b().a(l0Var);
                c0.this.U0(this.f18602b);
            }
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            this.f18601a = z10;
        }

        public void e(String str) {
            this.f18602b = str;
        }

        /* synthetic */ b(c0 c0Var, a aVar) {
            this();
        }
    }
}
