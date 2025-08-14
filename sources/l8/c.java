package l8;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.res.h;
import androidx.core.util.d;
import f7.e;
import gb.v3;
import gb.z3;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import sa.j0;
import sa.n0;
import y7.q;
import y7.r;
import y7.s;
import y7.t;
import y7.y;

public class c extends p {
    private static final String D = c.class.getSimpleName();
    private String A;
    private String B;
    private HashMap<String, d> C;

    /* renamed from: s  reason: collision with root package name */
    private z3.b f18589s;

    /* renamed from: t  reason: collision with root package name */
    private ImageView f18590t;

    /* renamed from: u  reason: collision with root package name */
    private ImageView f18591u;

    /* renamed from: v  reason: collision with root package name */
    private Button f18592v;

    /* renamed from: w  reason: collision with root package name */
    private RelativeLayout f18593w;

    /* renamed from: x  reason: collision with root package name */
    private ImageView f18594x;

    /* renamed from: y  reason: collision with root package name */
    private TextView f18595y;

    /* renamed from: z  reason: collision with root package name */
    private String f18596z;

    class a extends View.AccessibilityDelegate {
        a() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setAccessibilityFocused(false);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18598a;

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
                gb.z3$b[] r0 = gb.z3.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18598a = r0
                gb.z3$b r1 = gb.z3.b.VIEWED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18598a     // Catch:{ NoSuchFieldError -> 0x001d }
                gb.z3$b r1 = gb.z3.b.SUBMITTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18598a     // Catch:{ NoSuchFieldError -> 0x0028 }
                gb.z3$b r1 = gb.z3.b.EXPIRED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18598a     // Catch:{ NoSuchFieldError -> 0x0033 }
                gb.z3$b r1 = gb.z3.b.ERROR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f18598a     // Catch:{ NoSuchFieldError -> 0x003e }
                gb.z3$b r1 = gb.z3.b.PENDING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: l8.c.b.<clinit>():void");
        }
    }

    public c(View view, String str) {
        super(view);
        this.f18590t = (ImageView) view.findViewById(t.lpui_message_form_icon);
        this.f18591u = (ImageView) view.findViewById(t.lpui_message_form_image);
        this.f18593w = (RelativeLayout) view.findViewById(t.lpui_message_form_wrapper);
        this.f18594x = (ImageView) view.findViewById(t.lpui_message_form_progressbar);
        this.f18595y = (TextView) view.findViewById(t.lpui_message_text_title);
        Button button = (Button) view.findViewById(t.lpui_message_form_btn);
        this.f18592v = button;
        button.setOnClickListener(new b(this, str));
        HashMap<String, d> hashMap = new HashMap<>();
        this.C = hashMap;
        hashMap.put(v3.a.READY.name(), new d(this.f18592v.getResources().getString(y.lpmessaging_ui_secure_form_to_fill_in_message), -1));
        HashMap<String, d> hashMap2 = this.C;
        String name = v3.a.ABORTED.name();
        Resources resources = this.f18592v.getResources();
        int i10 = y.lpmessaging_ui_secure_form_error_message;
        String string = resources.getString(i10);
        int i11 = s.lpmessaging_ui_ic_pci_form_error;
        hashMap2.put(name, new d(string, Integer.valueOf(i11)));
        this.C.put(v3.a.ERROR.name(), new d(this.f18592v.getResources().getString(i10), Integer.valueOf(i11)));
        HashMap<String, d> hashMap3 = this.C;
        String name2 = v3.a.VIEWED.name();
        String string2 = this.f18592v.getResources().getString(y.lpmessaging_ui_secure_form_viewed_message);
        int i12 = s.lpmessaging_ui_ic_pci_form_no_access;
        hashMap3.put(name2, new d(string2, Integer.valueOf(i12)));
        this.C.put(v3.a.EXPIRED.name(), new d(this.f18592v.getResources().getString(y.lpmessaging_ui_secure_form_expired_message), Integer.valueOf(i12)));
        this.C.put(v3.a.SUBMITTED.name(), new d(this.f18592v.getResources().getString(y.lpmessaging_ui_secure_form_submitted_message), Integer.valueOf(s.lpmessaging_ui_ic_pci_form_submitted)));
        o0();
    }

    private void j0(v3 v3Var) {
        q0(v3.a.ABORTED);
        n0.b().a().f28012c.T2(v3Var, e.ABORTED);
    }

    private void k0(int i10) {
        v3.a aVar;
        int i11 = b.f18598a[z3.b.values()[i10].ordinal()];
        if (i11 == 1) {
            aVar = v3.a.VIEWED;
        } else if (i11 == 2) {
            aVar = v3.a.SUBMITTED;
        } else if (i11 == 3) {
            aVar = v3.a.EXPIRED;
        } else if (i11 == 4) {
            aVar = v3.a.ERROR;
        } else if (i11 != 5) {
            aVar = v3.a.ABORTED;
        } else {
            aVar = v3.a.READY;
        }
        u7.c cVar = u7.c.f17176a;
        String str = D;
        cVar.a(str, "convertState state: " + i10 + " formState: " + aVar.name());
        q0(aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(String str, View view) {
        m0(view.getContext(), str);
    }

    private void m0(Context context, String str) {
        j0 a10 = n0.b().a();
        if (!a10.f28010a.p(str) || !a10.f28010a.q(str)) {
            Toast.makeText(context, y.G0, 1).show();
            return;
        }
        v0(false);
        v3 b10 = a10.f28012c.f25830e.b(this.A);
        if (b10 == null) {
            u7.c.f17176a.p(D, "form not found");
            Toast.makeText(context, y.M0, 1).show();
            j0(b10);
        } else if (a10.a0(b10.b())) {
            Toast.makeText(context, y.M0, 1).show();
            j0(b10);
        } else {
            a10.y(this.B, str, this.A);
        }
    }

    private void n0(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        this.B = jSONObject.optString("formId");
        this.A = jSONObject.getString("invitationId");
        this.f18596z = jSONObject.getString("title");
        o0();
    }

    private void o0() {
        v3 b10 = n0.b().a().f28012c.f25830e.b(this.A);
        if (b10 != null) {
            q0(b10.d());
        }
        this.f18595y.setText(this.f18596z);
        p0(this.f18595y);
        this.f18595y.setOnClickListener((View.OnClickListener) null);
    }

    private void p0(View view) {
        view.setAccessibilityDelegate(new a());
    }

    private void q0(v3.a aVar) {
        if (aVar != null) {
            String name = aVar.name();
            if (!this.C.containsKey(name)) {
                u7.c.f17176a.p(D, "No such state!");
                this.f18593w.setVisibility(8);
            } else if (aVar.equals(v3.a.READY)) {
                s0();
            } else {
                r0(name);
            }
        }
    }

    private void r0(String str) {
        this.f26483d.setText((String) this.C.get(str).f4668a);
        this.f18591u.setImageDrawable(h.f(this.f18590t.getResources(), s.lpmessaging_ui_ic_pci_form_form_without_status, this.f18590t.getContext().getTheme()));
        this.f18591u.setColorFilter(androidx.core.content.a.getColor(this.itemView.getContext(), q.agent_bubble_pci_form_invitation_icon_tint_color));
        ImageView imageView = this.f18590t;
        imageView.setImageDrawable(h.f(imageView.getResources(), ((Integer) this.C.get(str).f4669b).intValue(), this.f18590t.getContext().getTheme()));
        this.f18590t.setVisibility(0);
        this.f18593w.setVisibility(8);
    }

    private void s0() {
        this.f26483d.setText((String) this.C.get(v3.a.READY.name()).f4668a);
        p0(this.f26483d);
        this.f18591u.setImageDrawable(this.f18590t.getResources().getDrawable(s.lpmessaging_ui_ic_pci_form_form));
        this.f18591u.setColorFilter(androidx.core.content.a.getColor(this.itemView.getContext(), q.agent_bubble_pci_form_invitation_icon_tint_color));
        this.f18590t.setVisibility(8);
        v0(true);
    }

    private void v0(boolean z10) {
        int i10;
        int i11 = 0;
        this.f18593w.setVisibility(0);
        Button button = this.f18592v;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 4;
        }
        button.setVisibility(i10);
        ImageView imageView = this.f18594x;
        if (z10) {
            i11 = 4;
        }
        imageView.setVisibility(i11);
        if (!z10) {
            p9.c.e(this.f18594x, s.lpmessaging_ui_secure_form_progress_bar);
        }
    }

    public void Q() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String string = this.itemView.getContext().getString(y.lp_accessibility_agent);
        String W = W();
        sb2.append(string);
        sb2.append(". ");
        if (!TextUtils.isEmpty(this.f18669p)) {
            str = this.f18669p;
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(". ");
        sb2.append(this.f18596z);
        sb2.append(". ");
        sb2.append(this.f26483d.getText());
        sb2.append(". ");
        z3.b bVar = this.f18589s;
        if (bVar == z3.b.READ || bVar == z3.b.RECEIVED) {
            String string2 = this.itemView.getContext().getString(y.lpmessaging_ui_fill_in_form_text_button);
            String string3 = this.itemView.getContext().getString(y.f18966y);
            sb2.append(string2);
            sb2.append(". ");
            sb2.append(string3);
            sb2.append(". ");
        }
        sb2.append(W);
        sb2.append(". ");
        sb2.append(this.f26477n);
        C(sb2.toString());
    }

    public void V() {
        m9.a.c(this.f26483d, q.agent_bubble_pci_form_invitation_stroke_color, r.agent_bubble_stroke_width);
        m9.a.b(this.f26483d, q.agent_bubble_pci_form_invitation_background_color);
        m9.a.b(this.f18591u, q.agent_bubble_pci_form_invitation_icon_tint_color);
        m9.a.d(this.f18595y, q.agent_bubble_pci_form_invitation_title_text_color);
        m9.a.e(this.f26483d, q.agent_bubble_pci_form_invitation_description_text_color);
        m9.a.d(this.f26484e, q.agent_bubble_timestamp_text_color);
        m9.a.d(this.f18592v, q.agent_bubble_pci_form_invitation_button_text_color);
        m9.a.b(this.f18592v, q.agent_bubble_pci_form_invitation_background_btn_color);
    }

    public void g0(String str, boolean z10) {
        try {
            n0(str);
        } catch (JSONException e10) {
            u7.c.f17176a.q(D, "cannot parse form data", e10);
        }
    }

    public void m(Bundle bundle, n8.d dVar) {
        int intValue;
        super.m(bundle, dVar);
        if (bundle != null && bundle.getSerializable("EXTRA_MESSAGE_STATE") != null && (intValue = ((Integer) bundle.getSerializable("EXTRA_MESSAGE_STATE")).intValue()) != z3.b.READ.ordinal()) {
            k0(intValue);
            this.f18589s = z3.b.values()[intValue];
            Q();
        }
    }

    public String q() {
        return this.f18596z;
    }

    public void t0(z3.b bVar) {
        this.f18589s = bVar;
    }

    public void u0(z3.b bVar) {
        if (bVar == z3.b.READ || bVar == z3.b.RECEIVED) {
            s0();
        } else {
            k0(bVar.ordinal());
        }
    }
}
