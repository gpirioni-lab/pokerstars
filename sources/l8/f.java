package l8;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ea.e;
import gb.x3;
import h7.g;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s9.c0;
import s9.i0;
import sa.n0;
import u7.c;
import y7.q;
import y7.r;
import y7.s;
import y7.t;
import y7.v;
import y7.y;

public class f extends p implements e {

    /* renamed from: s  reason: collision with root package name */
    private ConstraintLayout f18608s;

    /* renamed from: t  reason: collision with root package name */
    private ConstraintLayout f18609t;

    /* renamed from: u  reason: collision with root package name */
    private u9.a f18610u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f18611v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public String f18612w;

    class a implements com.squareup.picasso.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f18613a;

        a(String str) {
            this.f18613a = str;
        }

        public void onError(Exception exc) {
            String str;
            k7.a i10 = n0.b().a().f28011b.i(f.this.f18612w);
            if (i10 != null) {
                g.b bVar = g.b.f11616c;
                k7.b c10 = i10.c();
                String f10 = c0.b().f();
                String str2 = this.f18613a;
                if (exc != null) {
                    str = exc.getMessage();
                } else {
                    str = "";
                }
                bVar.b(c10, f10, str2, str);
                return;
            }
            c cVar = c.f17176a;
            cVar.a("AmsAgentStructuredContentViewHolder", "getLPAuthenticationParams: getLPAuthenticationParams returns null for brand with id: " + f.this.f18612w);
        }

        public void onSuccess() {
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18615a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                ba.b[] r0 = ba.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18615a = r0
                ba.b r1 = ba.b.VERBOSE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18615a     // Catch:{ NoSuchFieldError -> 0x001d }
                ba.b r1 = ba.b.INFO     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18615a     // Catch:{ NoSuchFieldError -> 0x0028 }
                ba.b r1 = ba.b.WARNING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18615a     // Catch:{ NoSuchFieldError -> 0x0033 }
                ba.b r1 = ba.b.ERROR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f18615a     // Catch:{ NoSuchFieldError -> 0x003e }
                ba.b r1 = ba.b.DEBUG     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: l8.f.b.<clinit>():void");
        }
    }

    public f(View view, String str) {
        super(view);
        this.f18608s = (ConstraintLayout) view.findViewById(t.lpui_agent_structured_content_container);
        this.f18609t = (ConstraintLayout) view.findViewById(t.lpui_structure_content_frame);
        this.f18612w = str;
    }

    private void k0() {
        TextView textView = (TextView) LayoutInflater.from(this.f18608s.getContext()).inflate(v.lpmessaging_ui_chat_bubble_sc_element_text_view, this.f18608s, false);
        int i10 = y.lp_structured_content_display_failed;
        textView.setText(i10);
        this.f18608s.setContentDescription(textView.getContext().getString(i10));
        this.f18608s.addView(textView);
        textView.setBackground(this.itemView.getResources().getDrawable(s.T));
    }

    private int l0() {
        return this.f18668o.getLayoutParams().width + ((ConstraintLayout.b) this.f18668o.getLayoutParams()).rightMargin + ((ConstraintLayout.b) this.f18668o.getLayoutParams()).leftMargin;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void m0(ba.b bVar, String str) {
        int i10 = b.f18615a[bVar.ordinal()];
        if (i10 == 1) {
            c.f17176a.n("AmsAgentStructuredContentViewHolder", str);
        } else if (i10 == 2) {
            c.f17176a.i("AmsAgentStructuredContentViewHolder", str);
        } else if (i10 == 3) {
            c.f17176a.p("AmsAgentStructuredContentViewHolder", str);
        } else if (i10 != 4) {
            c.f17176a.a("AmsAgentStructuredContentViewHolder", str);
        } else {
            c.f17176a.d("AmsAgentStructuredContentViewHolder", r7.a.ERR_0000015C, str);
        }
    }

    private void p0(boolean z10) {
        int i10;
        if (!z10 || !v()) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        this.f26484e.setVisibility(i10);
    }

    private void q0() {
        this.f18610u.d(new e());
    }

    public void A() {
        super.A();
        this.f18608s.removeAllViews();
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [java.lang.CharSequence] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Q() {
        /*
            r5 = this;
            android.view.View r0 = r5.itemView
            android.content.Context r0 = r0.getContext()
            int r1 = y7.y.lp_accessibility_agent
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = r5.f18669p
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x0018
            r1 = r2
            goto L_0x002b
        L_0x0018:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r5.f18669p
            r1.append(r3)
            java.lang.String r3 = ","
            r1.append(r3)
            java.lang.String r1 = r1.toString()
        L_0x002b:
            androidx.constraintlayout.widget.ConstraintLayout r3 = r5.f18608s
            java.lang.CharSequence r3 = r3.getContentDescription()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            if (r3 != 0) goto L_0x0036
            goto L_0x0037
        L_0x0036:
            r2 = r3
        L_0x0037:
            r4.<init>(r2)
            boolean r2 = r5.f18611v
            r3 = 0
            if (r2 == 0) goto L_0x005a
            androidx.constraintlayout.widget.ConstraintLayout r0 = r5.f18608s
            android.view.View r0 = r0.getChildAt(r3)
            if (r0 == 0) goto L_0x009d
            java.lang.String r1 = r4.toString()
            r0.setContentDescription(r1)
            android.view.View r0 = r5.itemView
            r1 = 2
            androidx.core.view.n0.G0(r0, r1)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r5.f18608s
            androidx.core.view.n0.G0(r0, r1)
            goto L_0x009d
        L_0x005a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " "
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            r4.insert(r3, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            r4.insert(r3, r0)
            java.lang.String r0 = ", "
            r4.append(r0)
            java.lang.String r0 = r5.W()
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = r5.S()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r5.C(r0)
        L_0x009d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l8.f.Q():void");
    }

    public void V() {
        m9.a.c(this.f26483d, q.agent_bubble_stroke_color, r.agent_bubble_stroke_width);
        m9.a.b(this.f26483d, q.agent_bubble_background_color);
    }

    public void a(@NotNull ImageView imageView, @NotNull String str) {
        i0.a(imageView.getContext()).p(str).f(s.lp_messaging_ui_icon_image_broken).l(imageView, new a(str));
    }

    public void c(int i10, float f10, int i11) {
    }

    public void f() {
    }

    public void g0(String str, boolean z10) {
        this.f26483d.setLinksClickable(z10);
        if (z10) {
            this.f26483d.setMovementMethod(new j8.a(this.f18670q));
            I(str);
            if (w(this.f26483d)) {
                this.f26483d.setImportantForAccessibility(1);
            } else {
                this.f26483d.setImportantForAccessibility(2);
            }
        } else {
            I(str);
        }
    }

    public void j() {
        this.f26484e.setVisibility(4);
        this.f18668o.setVisibility(4);
    }

    public void n0(x3 x3Var, ca.a aVar, ca.b bVar) {
        boolean z10;
        this.f26484e.setPadding(l0(), 0, 0, 0);
        try {
            this.f18610u = new u9.a(this.itemView.getContext(), aVar, bVar, this);
            q0();
            JSONObject jSONObject = new JSONObject(x3Var.j().e());
            if (bVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f18611v = z10;
            if (this.f18610u.a(jSONObject).booleanValue()) {
                o0(false);
                return;
            }
            this.f18610u.c(this.f18608s);
            this.f18610u.b(jSONObject);
            Q();
        } catch (Exception e10) {
            c.f17176a.e("AmsAgentStructuredContentViewHolder", r7.a.ERR_0000015D, "Failed to load Structure Content: ", e10);
            k0();
        }
    }

    public void o0(boolean z10) {
        int i10;
        ConstraintLayout constraintLayout = this.f18609t;
        int i11 = 0;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        constraintLayout.setVisibility(i10);
        p0(z10);
        View view = this.itemView;
        if (!z10) {
            i11 = 8;
        }
        view.setVisibility(i11);
    }
}
