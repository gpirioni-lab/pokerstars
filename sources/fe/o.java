package fe;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import com.pokerstars.casinog.views.PinView;
import com.pokerstars.mpsrv.AcceptanceStatus;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Translation;
import fe.b;
import java.util.List;
import ld.f0;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.i2;

public final class o extends b {

    /* renamed from: g  reason: collision with root package name */
    private View f25371g;

    /* renamed from: h  reason: collision with root package name */
    private EditText f25372h;

    /* renamed from: i  reason: collision with root package name */
    private PinView f25373i;

    /* renamed from: j  reason: collision with root package name */
    private Button f25374j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f25375k;

    public o() {
        super("pin-set-new-pin-style");
    }

    /* access modifiers changed from: private */
    public static final void B(o oVar) {
        View view = oVar.f25371g;
        if (view != null) {
            view.requestFocus();
        }
        PinView pinView = oVar.f25373i;
        if (pinView != null) {
            pinView.r();
        }
        i2.f28687a.t(oVar.f25372h);
    }

    private final void C() {
        Button button = this.f25374j;
        if (button != null) {
            button.setOnClickListener(new n(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void D(o oVar, View view) {
        oVar.G();
    }

    /* access modifiers changed from: private */
    public static final void F(o oVar, View view, boolean z10) {
        PinView pinView;
        if (z10 && (pinView = oVar.f25373i) != null) {
            pinView.r();
        }
    }

    public final void E() {
        PinView pinView = this.f25373i;
        if (pinView != null) {
            pinView.setupViews(6);
            pinView.setListener(new b.a.C0366b(this.f25374j));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0018, code lost:
        if (r4 == true) goto L_0x001c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void G() {
        /*
            r7 = this;
            com.pokerstars.casinog.views.PinView r0 = r7.f25373i
            r1 = 0
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getPin()
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x001b
            int r4 = r0.length()
            if (r4 <= 0) goto L_0x0017
            r4 = 1
            goto L_0x0018
        L_0x0017:
            r4 = 0
        L_0x0018:
            if (r4 != r2) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r2 = 0
        L_0x001c:
            if (r2 == 0) goto L_0x003d
            fe.i$b r2 = fe.i.f25346j0
            r2.d(r0)
            boolean r0 = r7.f25375k
            if (r0 == 0) goto L_0x002d
            fe.b$a r0 = fe.b.f25326c
            r0.d(r7)
            goto L_0x0055
        L_0x002d:
            android.widget.EditText r0 = r7.f25372h
            if (r0 == 0) goto L_0x0035
            android.text.Editable r1 = r0.getText()
        L_0x0035:
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r7.q(r0)
            goto L_0x0055
        L_0x003d:
            fe.i r1 = r7.h()
            if (r1 == 0) goto L_0x0055
            java.lang.String r0 = "TXTMOB_Your_PIN_needs_to_be_6_digits__ELL"
            java.lang.String r2 = com.pokerstars.mpsrv.Translation.translate(r0)
            java.lang.String r0 = "TXTMOB_Invalid_PIN"
            java.lang.String r3 = com.pokerstars.mpsrv.Translation.translate(r0)
            r4 = 0
            r5 = 4
            r6 = 0
            fe.i.z1(r1, r2, r3, r4, r5, r6)
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fe.o.G():void");
    }

    public void g(boolean z10) {
        int i10;
        View view = this.f25371g;
        if (view != null) {
            if (z10) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            view.setVisibility(i10);
        }
        this.f25375k = z10;
        if (z10) {
            PinView pinView = this.f25373i;
            if (pinView != null) {
                PinView.u(pinView, 0, 1, (Object) null);
                return;
            }
            return;
        }
        b.v(this, 0, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public EditText i() {
        return this.f25372h;
    }

    public boolean j() {
        PinView pinView = this.f25373i;
        if (pinView != null) {
            return pinView.getPinVisible();
        }
        return false;
    }

    public View m(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        b.a.C0365a b10 = b.f25326c.b();
        if (b10 != null) {
            b10.b(this);
        }
        return layoutInflater.inflate(o1.fragment_set_new_pin, viewGroup, false);
    }

    public void n() {
        this.f25371g = null;
        this.f25372h = null;
        this.f25373i = null;
        this.f25374j = null;
        this.f25375k = false;
    }

    public void p() {
        PinView pinView = this.f25373i;
        if (pinView != null) {
            PinView.u(pinView, 0, 1, (Object) null);
        }
    }

    public void q(String str) {
        i h10;
        if (str != null && (h10 = h()) != null) {
            if (h10.C1(str)) {
                String a10 = i.f25346j0.a();
                if (a10 != null) {
                    AcceptanceStatus checkPinStrength = Authentication.checkPinStrength(a10, Configuration.generateNewRequestId());
                    boolean accepted = checkPinStrength.getAccepted();
                    i h11 = h();
                    if (h11 == null) {
                        return;
                    }
                    if (accepted) {
                        h11.o1(a10);
                    } else {
                        h11.w1(checkPinStrength);
                    }
                }
            } else {
                i.z1(h10, Translation.translate("TXTWCL_Please_enter_the_correct_passw_ELL"), Translation.translate("TXTCLI_Invalid_Password"), (List) null, 4, (Object) null);
            }
        }
    }

    public void u(long j10) {
        f0.M.postDelayed(new m(this), j10);
    }

    public void w(boolean z10) {
        PinView pinView = this.f25373i;
        if (pinView != null) {
            pinView.I(z10);
        }
    }

    public void x(@NotNull View view) {
        this.f25371g = view.findViewById(m1.current_password_layout);
        this.f25372h = (EditText) view.findViewById(m1.current_password_edit_text);
        this.f25373i = (PinView) view.findViewById(m1.stars_pin_digits_layout);
        this.f25374j = (Button) view.findViewById(m1.submit_button);
        E();
        C();
        View view2 = this.f25371g;
        boolean z10 = false;
        if (view2 != null && view2.getVisibility() == 0) {
            z10 = true;
        }
        if (z10) {
            View view3 = this.f25371g;
            if (view3 != null) {
                view3.requestFocus();
            }
            PinView pinView = this.f25373i;
            if (pinView != null) {
                pinView.r();
            }
        } else {
            PinView pinView2 = this.f25373i;
            if (pinView2 != null) {
                PinView.u(pinView2, 0, 1, (Object) null);
            }
        }
        EditText editText = this.f25372h;
        if (editText != null) {
            editText.setOnFocusChangeListener(new l(this));
        }
    }
}
